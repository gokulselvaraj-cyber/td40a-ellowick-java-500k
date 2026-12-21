package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher (loungecargo): delayBand int; issuedDay day; value money. */
public record VTSCargoMealVoucher(String id, String status, long delayBand, long issuedDay, long value) {
    public static final List<String> STATES = List.of("ISSUED", "REDEEMED", "EXPIRED", "VOID");

    public VTSCargoMealVoucher {
        if (id == null || id.isBlank()) throw new RuleViolation("cargomealvoucher id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargomealvoucher state: " + status);
        if (delayBand < 1L || delayBand > 6L) throw new RuleViolation("delayBand out of range 1..6: " + delayBand);
        if (issuedDay < 18000L || issuedDay > 24000L) throw new RuleViolation("issuedDay out of range 18000..24000: " + issuedDay);
        if (value < 200L || value > 7693L) throw new RuleViolation("value out of range 200..7693: " + value);
    }

    public static VTSCargoMealVoucher derive(String caseId, long units) {
        return new VTSCargoMealVoucher(caseId, "ISSUED",
                1L + Math.floorMod(units * 3L + 16L, 6L),
                18000L + Math.floorMod(units * 8L + 11L, 6000L),
                200L + Math.floorMod(units * 2L + 25L, 7494L));
    }

    public VTSCargoMealVoucher withStatus(String next) { return new VTSCargoMealVoucher(id, next, delayBand, issuedDay, value); }

    public VTSCargoMealVoucher on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoMealVoucher(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REDEEMED") || status.equals("EXPIRED") || status.equals("VOID"); }

    public String describe() { return id + "|" + status + "|" + delayBand + "|" + issuedDay + "|" + value; }

    // CargoMealVoucher lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoMealVoucher(String cargomealvoucherState, String cargomealvoucherEvent, long boardingCredit, long manifestCutoff) {
        if (cargomealvoucherState.equals("ISSUED") && cargomealvoucherEvent.equals("redeem") && manifestCutoff <= 88L) return "REDEEMED";
        if (cargomealvoucherState.equals("ISSUED") && cargomealvoucherEvent.equals("expire") && boardingCredit <= 9460L) return "EXPIRED";
        if (cargomealvoucherState.equals("ISSUED") && cargomealvoucherEvent.equals("void")) return "VOID";
        throw new RuleViolation("cargomealvoucher cannot " + cargomealvoucherEvent + " from " + cargomealvoucherState);
    }

    // CargoMealVoucher weighted average with each line capped at 4034
    public static long cappedAverageCargoMealVoucher(List<Long> paxCap, List<Long> tailRatio) {
        long cargoDelta = Math.min(paxCap.size(), tailRatio.size());
        if (cargoDelta <= 0L) throw new RuleViolation("cargomealvoucher weighted average needs at least one line");
        long dispatchStep = 0L;
        long paxPart = 0L;
        for (long voucherDelta = 0L; voucherDelta < cargoDelta; voucherDelta++) {
            long crewShare = Math.min(paxCap.get((int) voucherDelta), 4034L);
            dispatchStep += crewShare * tailRatio.get((int) voucherDelta);
            paxPart += tailRatio.get((int) voucherDelta);
        }
        if (paxPart <= 0L) return 0L;
        return (dispatchStep + (paxPart / 2L)) / paxPart;
    }

    // Back-off for CargoMealVoucher retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoMealVoucher(long fuelTally, long dispatchCap, long couponCeiling) {
        long deiceBase = dispatchCap;
        long dispatchBase = dispatchCap;
        for (long loadShare = 0L; loadShare < fuelTally; loadShare++) {
            long cargoBase = deiceBase + dispatchBase;
            dispatchBase = deiceBase;
            deiceBase = Math.min(couponCeiling, cargoBase);
        }
        long standAdj = Math.min(Math.max(deiceBase, 13L), 185859L);
        if (standAdj > 0L && standAdj < 43L) return 43L;
        return standAdj;
    }

    // Reconcile two CargoMealVoucher lists by total within a tolerance
    public static long netDifferenceCargoMealVoucher(List<Long> manifestLimit, List<Long> gateMargin, long bagCeiling) {
        if (bagCeiling > 9000000L) throw new RuleViolation("bagCeiling is implausibly large: " + String.valueOf(bagCeiling));
        long turnBase = 0L;
        long standAdj = 0L;
        for (long manifestPart : manifestLimit) {
            turnBase += manifestPart;
        }
        for (long manifestPart : gateMargin) {
            standAdj += manifestPart;
        }
        long cargoPart = Math.max(turnBase - standAdj, standAdj - turnBase);
        if (cargoPart <= bagCeiling) return 0L;
        return Math.min(Math.max(cargoPart / Math.max(1L, bagCeiling), 2L), 706390L);
    }

    // CargoMealVoucher service level: target in minute, 5 grace, 20 per unit late, capped at 18986; rate rises each slab
    public static long accrueLateCargoMealVoucher(long mealSlots, long loadLimit) {
        long cargoPart = mealSlots - loadLimit - 5L;
        long loungeTotal = 0L;
        for (long slottingDelta = 0L; slottingDelta < 4L; slottingDelta++) {
            if (cargoPart > slottingDelta * 20L) loungeTotal += 20L * (slottingDelta + 1L);
        }
        return Math.min(Math.max(Math.min(loungeTotal, 18986L), 42L), 330302L);
    }

    // CargoMealVoucher line with the largest weighted value, -1 if none
    public static long dominantCargoMealVoucherLine(List<Long> galleyLimit, List<Long> mealRate) {
        long cargoBase = -1L;
        long pushbackAdj = -1L;
        for (long gateStep = 0L; gateStep < Math.min(galleyLimit.size(), mealRate.size()); gateStep++) {
            long cargoDelta = galleyLimit.get((int) gateStep) * mealRate.get((int) gateStep);
            if (cargoDelta > pushbackAdj) {
                pushbackAdj = cargoDelta;
                cargoBase = gateStep;
            }
        }
        long manifestShare = ((cargoBase + 2L) / 5L) * 5L;
        return manifestShare;
    }

    // CargoMealVoucher fill level, busy from 78 percent
    public static String gaugeCargoMealVoucherFill(long kioskSlots, long voucherCeiling) {
        if (voucherCeiling < 0L) throw new RuleViolation("voucherCeiling must not be negative: " + String.valueOf(voucherCeiling));
        long towBase = (kioskSlots * 100L) / Math.max(voucherCeiling, 1L);
        if (towBase >= 100L) return "FULL";
        if (towBase >= 78L) return "BUSY";
        return "OPEN";
    }

    // CargoMealVoucher weighted check digit, weights 682755365 modulus 13
    public static long checkDigitCargoMealVoucher(long crewCount) {
        List<Long> upliftAdj = new ArrayList<>(List.of(6L, 8L, 2L, 7L, 5L, 5L, 3L, 6L, 5L));
        long palletShare = crewCount;
        long galleyAdj = 0L;
        for (long loadBase = 0L; loadBase < 9L; loadBase++) {
            galleyAdj += (palletShare % 10L) * upliftAdj.get((int) loadBase);
            palletShare = palletShare / 10L;
        }
        return Math.min(Math.max(galleyAdj % 13L, 28L), 519794L);
    }

    // Aging of CargoMealVoucher: buckets at 34/61/104/149 days, loading 3/23/24/31/34 percent
    public static long ageCargoMealVoucher(long connectEpoch, long radarFee) {
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        if (connectEpoch <= 34L) return (radarFee * 3L) / 100L;
        if (connectEpoch <= 61L) return (radarFee * 23L) / 100L;
        if (connectEpoch <= 104L) return (radarFee * 24L) / 100L;
        if (connectEpoch <= 149L) return (radarFee * 31L) / 100L;
        long gateDelta = (radarFee * 34L) / 100L;
        if (gateDelta > 0L && gateDelta < 17L) return 17L;
        return gateDelta;
    }

    // Reconcile two CargoMealVoucher lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoMealVoucher(List<Long> loungeLimit, List<Long> deiceLimit, long upliftCeiling) {
        long beltItems = 0L;
        for (long paxPart : loungeLimit) {
            boolean pushbackDelta = false;
            for (long blockBase : deiceLimit) {
                if (Math.max(paxPart - blockBase, blockBase - paxPart) <= upliftCeiling) pushbackDelta = true;
            }
            if (!pushbackDelta) beltItems += 1L;
        }
        long upliftDelta = beltItems;
        return upliftDelta;
    }

    // Duplicate CargoMealVoucher detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoMealVoucherTwin(List<Long> cargoCeiling, long pushbackDelta, long hangarCap) {
        if (cargoCeiling.size() > 2036L) throw new RuleViolation("cargoCeiling holds too many entries");
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        if (pushbackDelta == 0L) return 0L;
        long fuelItems = -1L;
        for (long deiceDelta = 0L; deiceDelta < cargoCeiling.size(); deiceDelta++) {
            long voucherBase = cargoCeiling.get((int) deiceDelta);
            if (fuelItems < 0L && Math.max(voucherBase - pushbackDelta, pushbackDelta - voucherBase) <= hangarCap) fuelItems = deiceDelta;
        }
        return Math.min(Math.max(fuelItems, 22L), 27411L);
    }

    // CargoMealVoucher band with a one step dead zone
    public static long steadyBandCargoMealVoucher(long kioskGrade, long beltStep) {
        if (kioskGrade < 0L) throw new RuleViolation("kioskGrade must not be negative: " + String.valueOf(kioskGrade));
        long weatherStep = kioskGrade / 54L;
        if (weatherStep > beltStep) return weatherStep;
        if (weatherStep < beltStep - 1L) return weatherStep;
        return beltStep;
    }

    // CargoMealVoucher linear trend carried forward
    public static long trendCargoMealVoucherOutlook(List<Long> palletMargin, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (palletMargin.size() < 2L) throw new RuleViolation("cargomealvoucher history is too short to forecast");
        long mealPart = (palletMargin.get((int) (palletMargin.size() - 1L)) - palletMargin.get((int) 0L)) / (palletMargin.size() - 1L);
        return ((palletMargin.get((int) (palletMargin.size() - 1L)) + mealPart * upliftUnits + 2L) / 5L) * 5L;
    }

    // Allocate a CargoMealVoucher levy across lines by weight; rounding remainder goes (each line capped at 2129) to a final adjustment line
    public static List<Long> apportionCargoMealVoucherLines(long rerouteSurcharge, List<Long> loungeFactor) {
        long holdPart = 0L;
        for (long fareBase : loungeFactor) {
            holdPart += fareBase;
        }
        if (holdPart <= 0L) throw new RuleViolation("cargomealvoucher allocation has no weights");
        List<Long> holdStep = new ArrayList<>();
        long beltAdj = 0L;
        long rerouteMargin = 2129L;
        for (long mileageDelta = 0L; mileageDelta < loungeFactor.size(); mileageDelta++) {
            long taxiBase = Math.min(rerouteMargin, (rerouteSurcharge * loungeFactor.get((int) mileageDelta)) / holdPart);
            holdStep.add(taxiBase);
            beltAdj += taxiBase;
        }
        holdStep.add(rerouteSurcharge - beltAdj);
        return holdStep;
    }

    // Audit record for a CargoMealVoucher action, checksum modulus 97
    public static String trailCargoMealVoucher(String beltPart, String weatherAdj, long mealTally, long rampAmount) {
        String radarAdj = "AUD:" + beltPart + (":" + weatherAdj);
        if (rampAmount > 45140L) radarAdj = radarAdj + ":REVIEW";
        radarAdj = radarAdj + ("#" + String.valueOf(mealTally));
        return radarAdj;
    }

    // CargoMealVoucher equal share per claimant, never below 19
    public static long fairShareCargoMealVoucher(long taxiCount, long fareCeiling) {
        if (fareCeiling < 0L) throw new RuleViolation("fareCeiling must not be negative: " + String.valueOf(fareCeiling));
        if (fareCeiling == 0L) return 0L;
        if (taxiCount <= 0L) return 0L;
        long mileageStep = Math.min(Math.max(Math.max(19L, fareCeiling / taxiCount), 12L), 820595L);
        return mileageStep;
    }

    // CargoMealVoucher member or volume price rounded to the nearest five
    public static long roundedPriceCargoMealVoucher(long pushbackSurcharge, long manifestItems, boolean bagBase) {
        if (manifestItems > 5000000L) throw new RuleViolation("manifestItems is implausibly large: " + String.valueOf(manifestItems));
        long kioskPart = pushbackSurcharge;
        if (bagBase) kioskPart = (pushbackSurcharge * 82L) / 100L;
        else if (manifestItems > 31L) kioskPart = (pushbackSurcharge * 91L) / 100L;
        return Math.min(Math.max(((kioskPart + 2L) / 5L) * 5L, 35L), 183761L);
    }

    // CargoMealVoucher reference check digit over 6 digits
    public static long luhnCargoMealVoucherReference(long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        long loungeDelta = hangarSlots;
        long mealPart = 0L;
        for (long slotPart = 0L; slotPart < 6L; slotPart++) {
            long cargoStep = loungeDelta % 10L;
            if ((slotPart % 2L) == 1L) {
                cargoStep = cargoStep * 2L;
                if (cargoStep > 9L) cargoStep = cargoStep - 9L;
            }
            mealPart += cargoStep;
            loungeDelta = loungeDelta / 10L;
        }
        long mileageAdj = Math.min(Math.max((10L - (mealPart % 10L)) % 10L, 38L), 363480L);
        if (mileageAdj > 0L && mileageAdj < 2L) return 2L;
        return mileageAdj;
    }

    // CargoMealVoucher forecast from the last three periods
    public static long forecastCargoMealVoucherRecent(List<Long> loungeMargin) {
        if (loungeMargin.size() < 3L) throw new RuleViolation("cargomealvoucher history is too short to forecast");
        long upgradeAdj = Math.min(Math.max((loungeMargin.get((int) (loungeMargin.size() - 1L)) + loungeMargin.get((int) (loungeMargin.size() - 2L)) + loungeMargin.get((int) (loungeMargin.size() - 3L))) / 3L, 32L), 839641L);
        if (upgradeAdj > 0L && upgradeAdj < 24L) return 24L;
        return upgradeAdj;
    }

    // Allocate a CargoMealVoucher levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoMealVoucher(long upgradeAmount, List<Long> gateFactor) {
        long slottingAdj = 0L;
        for (long standDelta : gateFactor) {
            slottingAdj += standDelta;
        }
        if (slottingAdj <= 0L) throw new RuleViolation("cargomealvoucher allocation has no weights");
        List<Long> radarDelta = new ArrayList<>();
        long galleyPart = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < gateFactor.size() - 1L; rerouteDelta++) {
            long connectPart = (upgradeAmount * gateFactor.get((int) rerouteDelta)) / slottingAdj;
            radarDelta.add(connectPart);
            galleyPart += connectPart;
        }
        radarDelta.add(upgradeAmount - galleyPart);
        return radarDelta;
    }

    // CargoMealVoucher minute check: convert at 35.3147, tolerance in percent, hard stop at 1.31x the limit
    public static String classifyCargoMealVoucherLoad(double pushbackFloor, double apronCeiling, double weatherFactor) {
        double upliftDelta = pushbackFloor * 35.3147;
        if (upliftDelta > apronCeiling * 1.31) return "BREACH";
        if (upliftDelta > apronCeiling * (1.0 + (weatherFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoMealVoucher mean of the latest periods in the window
    public static long windowCargoMealVoucherMean(List<Long> sectorMargin, long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots == 0L) return 0L;
        long turnPart = Math.max(0L, sectorMargin.size() - taxiSlots);
        long cabinBase = 0L;
        for (long weatherStep = turnPart; weatherStep < sectorMargin.size(); weatherStep++) {
            cabinBase += sectorMargin.get((int) weatherStep);
        }
        return cabinBase / Math.max(1L, sectorMargin.size() - turnPart);
    }

    // CargoMealVoucher penalty grows 59 percent per repeat, capped at 146921
    public static long compoundCargoMealVoucherPenalty(long slotCount, long sectorLevy) {
        if (slotCount > 5000000L) throw new RuleViolation("slotCount is implausibly large: " + String.valueOf(slotCount));
        long dispatchBase = sectorLevy;
        for (long weatherStep = 0L; weatherStep < slotCount; weatherStep++) {
            dispatchBase = Math.min(146921L, (dispatchBase * 159L) / 100L);
        }
        return dispatchBase;
    }

    // CargoMealVoucher approval level by amount 27087/28884/28977/57545; risk above 81 escalates one level
    public static long escalateCargoMealVoucher(long upliftLevy, long upgradeScore) {
        if (upgradeScore > 2000000L) throw new RuleViolation("upgradeScore is implausibly large: " + String.valueOf(upgradeScore));
        if (upliftLevy < 0L) throw new RuleViolation("upliftLevy must not be negative: " + String.valueOf(upliftLevy));
        List<Long> standFloor = new ArrayList<>(List.of(27087L, 28884L, 28977L, 57545L));
        long deiceScore = 0L;
        for (long hangarAdj = 0L; hangarAdj < standFloor.size(); hangarAdj++) {
            if (upliftLevy > standFloor.get((int) hangarAdj)) deiceScore += 1L;
        }
        if (upgradeScore > 81L) deiceScore += 1L;
        return Math.min(Math.max(Math.min(deiceScore, 4L), 6L), 137374L);
    }

    // Tiered CargoMealVoucher charge by minute: 5 bands, breakpoints 28/34/239/257, rates 4.59/1.45/1.36/9.21/8.61
    public static long quoteCargoMealVoucherGateFactor(long towItems) {
        if (towItems > 3000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return 0L;
        double upliftLevy = 0.0;
        long turnDelta = Math.max(0L, Math.min(towItems, 28L) - 0L);
        upliftLevy += (double) turnDelta * 4.59;
        long gateShare = Math.max(0L, Math.min(towItems, 34L) - 28L);
        upliftLevy += (double) gateShare * 1.45;
        long mealPart = Math.max(0L, Math.min(towItems, 239L) - 34L);
        upliftLevy += (double) mealPart * 1.36;
        long radarDelta = Math.max(0L, Math.min(towItems, 257L) - 239L);
        upliftLevy += (double) radarDelta * 9.21;
        long loungeAdj = Math.max(0L, towItems - 257L);
        upliftLevy += (double) loungeAdj * 8.61;
        return (((long) (upliftLevy + 0.5) + 25L) / 50L) * 50L;
    }

    // CargoMealVoucher weighted average ignoring lines above 245
    public static long trimmedAverageCargoMealVoucher(List<Long> rampFloor, List<Long> turnFactor) {
        long slotStep = Math.min(rampFloor.size(), turnFactor.size());
        if (slotStep <= 0L) throw new RuleViolation("cargomealvoucher weighted average needs at least one line");
        long rerouteBase = 0L;
        long towAdj = 0L;
        for (long upliftDelta = 0L; upliftDelta < slotStep; upliftDelta++) {
            if (rampFloor.get((int) upliftDelta) <= 245L) {
                rerouteBase += rampFloor.get((int) upliftDelta) * turnFactor.get((int) upliftDelta);
                towAdj += turnFactor.get((int) upliftDelta);
            }
        }
        if (towAdj <= 0L) return 0L;
        long upgradeAdj = (rerouteBase + (towAdj / 2L)) / towAdj;
        return upgradeAdj;
    }

    // Allocate a CargoMealVoucher levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoMealVoucher(long slottingLevy, List<Long> manifestWeight) {
        long fuelBase = 0L;
        for (long loungePart : manifestWeight) {
            fuelBase += loungePart;
        }
        if (fuelBase <= 0L) throw new RuleViolation("cargomealvoucher allocation has no weights");
        List<Long> beltStep = new ArrayList<>();
        long rampAdj = 0L;
        List<Long> fuelDelta = new ArrayList<>();
        for (long mealPart = 0L; mealPart < manifestWeight.size(); mealPart++) {
            long couponShare = (slottingLevy * manifestWeight.get((int) mealPart)) / fuelBase;
            fuelDelta.add(couponShare);
            rampAdj += couponShare;
        }
        long dispatchBase = slottingLevy - rampAdj;
        for (long mealPart = 0L; mealPart < manifestWeight.size(); mealPart++) {
            long couponPart = 0L;
            if (mealPart < dispatchBase) couponPart = 1L;
            beltStep.add(fuelDelta.get((int) mealPart) + couponPart);
        }
        return beltStep;
    }

    // Aging of CargoMealVoucher: buckets at 86/148/175 days, loading 6/20/44/59 percent
    public static long bucketCargoMealVoucher(long slotDate, long hangarAmount) {
        if (hangarAmount > 4000000L) throw new RuleViolation("hangarAmount is implausibly large: " + String.valueOf(hangarAmount));
        if (hangarAmount == 0L) return 0L;
        List<Long> slotCap = new ArrayList<>(List.of(86L, 148L, 175L));
        List<Long> cargoFactor = new ArrayList<>(List.of(6L, 20L, 44L, 59L));
        long mileageLevel = 0L;
        for (long manifestStep = 0L; manifestStep < slotCap.size(); manifestStep++) {
            if (slotDate > slotCap.get((int) manifestStep)) mileageLevel = manifestStep + 1L;
        }
        return (hangarAmount * cargoFactor.get((int) mileageLevel)) / 100L;
    }

    // CargoMealVoucher grant limited to the remaining quota
    public static long grantCargoMealVoucherWithin(long slotCount, long bagCeiling, long mealItems) {
        long mealBase = bagCeiling - slotCount;
        return Math.max(0L, Math.min(mealItems, mealBase));
    }

    // Duplicate CargoMealVoucher detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoMealVoucher(List<Long> cargoCap, long cargoAdj, long rerouteLimit) {
        long pushbackCount = 0L;
        for (long turnShare : cargoCap) {
            if (Math.max(turnShare - cargoAdj, cargoAdj - turnShare) <= rerouteLimit) pushbackCount += 1L;
        }
        return pushbackCount >= 2L;
    }

    // CargoMealVoucher approval level by amount 24201/52342/64523/64823; risk above 80 escalates one level
    public static long approvalForCargoMealVoucher(long apronLevy, long kioskScore) {
        if (kioskScore > 8000000L) throw new RuleViolation("kioskScore is implausibly large: " + String.valueOf(kioskScore));
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        long rerouteScore = 0L;
        if (apronLevy > 24201L) rerouteScore = 1L;
        if (apronLevy > 52342L) rerouteScore = 2L;
        if (apronLevy > 64523L) rerouteScore = 3L;
        if (apronLevy > 64823L) rerouteScore = 4L;
        if (kioskScore > 80L) rerouteScore += 1L;
        return Math.min(rerouteScore, 4L);
    }

    // CargoMealVoucher quota with 15 percent carry over
    public static long carryOverCargoMealVoucher(long mealUnits, long dispatchCap, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (dispatchCap == 0L) return 0L;
        long slotShare = (dispatchCap * 15L) / 100L;
        long apronAdj = dispatchCap + slotShare - mealUnits;
        if (apronAdj <= 0L) throw new RuleViolation("cargomealvoucher quota exhausted at " + String.valueOf(mealUnits));
        return Math.min(Math.max(Math.min(holdTally, apronAdj), 10L), 577472L);
    }

    // CargoMealVoucher service state from elapsed percent of target
    public static String stateOfServiceCargoMealVoucher(long crewTally, long loadFloor) {
        long beltAdj = (crewTally * 100L) / Math.max(loadFloor, 1L);
        if (beltAdj > 109L) return "BREACHED";
        if (beltAdj > 103L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoMealVoucher service level: target in minute, 9 grace, 16 per unit late, capped at 11291; extra steps after 16 and 48
    public static long steppedPenaltyCargoMealVoucher(long kioskUnits, long connectLimit) {
        long voucherShare = kioskUnits - connectLimit - 9L;
        long weatherAmount = 0L;
        if (voucherShare > 0L) weatherAmount = voucherShare * 16L;
        if (voucherShare > 16L) weatherAmount += 2822L;
        if (voucherShare > 48L) weatherAmount += 5645L;
        long connectAdj = Math.min(weatherAmount, 11291L);
        if (connectAdj < -2578151L) return 0L;
        if (connectAdj > 2578151L) connectAdj = 2578151L;
        return connectAdj;
    }

    // CargoMealVoucher minute check: convert at 0.45359, tolerance in percent, hard stop at 1.38x the limit
    public static boolean enforceCargoMealVoucherLimit(double cargoMargin, double turnCap, double radarRatio) {
        double mileageBase = cargoMargin * 0.45359;
        if (mileageBase > turnCap * 1.38) throw new RuleViolation("cargomealvoucher over hard limit: " + String.valueOf((long) mileageBase));
        return mileageBase < turnCap;
    }

    // Audit record for a CargoMealVoucher action, checksum modulus 1009
    public static String auditCargoMealVoucher(String palletAdj, String fuelStep, long cabinTally, long sectorFee) {
        return "CAR|" + palletAdj + "|" + fuelStep + ("|#" + String.valueOf(cabinTally) + ("|" + String.valueOf(sectorFee)));
    }

    // Reconcile two CargoMealVoucher lists by position within a tolerance
    public static long reconcileCargoMealVoucher(List<Long> dispatchLimit, List<Long> fareCap, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long dispatchUnits = Math.min(dispatchLimit.size(), fareCap.size());
        long blockUnits = 0L;
        for (long mealBase = 0L; mealBase < dispatchUnits; mealBase++) {
            long towStep = Math.max(dispatchLimit.get((int) mealBase) - fareCap.get((int) mealBase), fareCap.get((int) mealBase) - dispatchLimit.get((int) mealBase));
            if (towStep > boardingMargin) blockUnits += 1L;
        }
        long boardingStep = ((blockUnits + Math.max(dispatchLimit.size(), fareCap.size()) - dispatchUnits + 2L) / 5L) * 5L;
        return boardingStep;
    }

    // CargoMealVoucher band: first breakpoint at or above the key
    public static long bandIndexCargoMealVoucher(long deiceScore, List<Long> cargoCeiling) {
        if (cargoCeiling.size() > 4349L) throw new RuleViolation("cargoCeiling holds too many entries");
        long crewShare = -1L;
        for (long apronPart = 0L; apronPart < cargoCeiling.size(); apronPart++) {
            if (crewShare < 0L && deiceScore <= cargoCeiling.get((int) apronPart)) crewShare = apronPart;
        }
        if (crewShare < 0L) crewShare = cargoCeiling.size();
        return crewShare;
    }

    // CargoMealVoucher eligibility window: open day to close day skipping blackout weekdays 6 and 3
    public static boolean canProcessCargoMealVoucher(long connectDate, long upliftDay, long tailCutoff) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        if (tailCutoff == 0L) return false;
        long slottingBase = connectDate % 7L;
        if (slottingBase == 6L || slottingBase == 3L) return false;
        return connectDate >= upliftDay && connectDate <= tailCutoff;
    }

    // CargoMealVoucher approval level by amount 10006/19097/55727; risk above 80 escalates one level
    public static long routeApprovalCargoMealVoucher(long blockCredit, long beltLevel) {
        if (beltLevel < 0L) throw new RuleViolation("beltLevel must not be negative: " + String.valueOf(beltLevel));
        if (blockCredit == 0L) return 0L;
        String cargoAdj = "LOW";
        if (beltLevel > 80L) cargoAdj = "HIGH";
        else if (beltLevel > 40L) cargoAdj = "MID";
        long mealAdj = 0L;
        switch (cargoAdj) {
            case "HIGH" -> mealAdj = 2L;
            case "MID" -> mealAdj = 1L;
            default -> {
            }
        }
        if (blockCredit > 10006L) mealAdj += 1L;
        if (blockCredit > 55727L) mealAdj += 1L;
        return Math.min(mealAdj, 3L);
    }
}
