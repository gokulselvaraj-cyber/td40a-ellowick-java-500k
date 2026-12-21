package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption (loyaltycargo): surchargeFee money; partner flag. */
public record VTSCargoAwardRedemption(String id, String status, long surchargeFee, boolean partner) {
    public static final List<String> STATES = List.of("HELD", "ISSUED", "USED", "RELEASED");

    public VTSCargoAwardRedemption {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoawardredemption id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoawardredemption state: " + status);
        if (surchargeFee < 0L || surchargeFee > 73190L) throw new RuleViolation("surchargeFee out of range 0..73190: " + surchargeFee);
    }

    public static VTSCargoAwardRedemption derive(String caseId, long units) {
        return new VTSCargoAwardRedemption(caseId, "HELD",
                0L + Math.floorMod(units * 3L + 28L, 73191L),
                units % 2L == 0L);
    }

    public VTSCargoAwardRedemption withStatus(String next) { return new VTSCargoAwardRedemption(id, next, surchargeFee, partner); }

    public VTSCargoAwardRedemption on(String event, long amount, long ageDays) {
        return withStatus(applyCargoAwardRedemptionEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("USED") || status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + surchargeFee + "|" + partner; }

    // CargoAwardRedemption lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoAwardRedemptionEvent(String cargoawardredemptionState, String cargoawardredemptionEvent, long rampAmount, long fuelDate) {
        if (fuelDate > 48L) throw new RuleViolation("cargoawardredemption expired after 48 days in " + cargoawardredemptionState);
        switch (cargoawardredemptionEvent) {
            case "ticket" -> {
                if (cargoawardredemptionState.equals("HELD")) {
                    if (rampAmount > 17942L) return "ISSUED";
                    else throw new RuleViolation("cargoawardredemption guard failed for " + cargoawardredemptionEvent);
                }
            }
            case "fly" -> {
                if (cargoawardredemptionState.equals("ISSUED")) {
                    if (rampAmount > 19213L) return "USED";
                    else throw new RuleViolation("cargoawardredemption guard failed for " + cargoawardredemptionEvent);
                }
            }
            case "release" -> {
                if (cargoawardredemptionState.equals("HELD")) {
                    if (rampAmount <= 2605L) return "RELEASED";
                    else throw new RuleViolation("cargoawardredemption guard failed for " + cargoawardredemptionEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoawardredemption cannot " + cargoawardredemptionEvent + " from " + cargoawardredemptionState);
    }

    // CargoAwardRedemption approval level by amount 14264/19037/81912/88075; risk above 50 escalates one level
    public static long approvalForCargoAwardRedemption(long deiceSurcharge, long galleyLevel) {
        if (galleyLevel < 0L) throw new RuleViolation("galleyLevel must not be negative: " + String.valueOf(galleyLevel));
        if (galleyLevel == 0L) return 0L;
        long pushbackLevel = 0L;
        if (deiceSurcharge > 14264L) pushbackLevel = 1L;
        if (deiceSurcharge > 19037L) pushbackLevel = 2L;
        if (deiceSurcharge > 81912L) pushbackLevel = 3L;
        if (deiceSurcharge > 88075L) pushbackLevel = 4L;
        if (galleyLevel > 50L) pushbackLevel += 1L;
        return Math.min(pushbackLevel, 4L);
    }

    // CargoAwardRedemption switches on above 384 and off below 348
    public static String hysteresisCargoAwardRedemption(long upliftLevel, String paxDelta) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        if (paxDelta.equals("BAG_CUTOFF")) {
            if (upliftLevel < 348L) return "PUSHBACK_HOLD";
            return "BAG_CUTOFF";
        }
        if (upliftLevel > 384L) return "BAG_CUTOFF";
        String blockShare = "PUSHBACK_HOLD";
        return blockShare;
    }

    // CargoAwardRedemption approval level by amount 55257/61185/70293/83270; risk above 63 escalates one level
    public static long escalateCargoAwardRedemption(long awardAmount, long towScore) {
        if (towScore == 0L) return 0L;
        List<Long> redemptionCap = new ArrayList<>(List.of(55257L, 61185L, 70293L, 83270L));
        long cargoLevel = 0L;
        for (long beltShare = 0L; beltShare < redemptionCap.size(); beltShare++) {
            if (awardAmount > redemptionCap.get((int) beltShare)) cargoLevel += 1L;
        }
        if (towScore > 63L) cargoLevel += 1L;
        long gateDelta = Math.min(cargoLevel, 4L);
        if (gateDelta < -3467078L) return 8L;
        if (gateDelta > 3467078L) gateDelta = 3467078L;
        return gateDelta;
    }

    // CargoAwardRedemption weighted average with each line capped at 600
    public static long cappedAverageCargoAwardRedemption(List<Long> holdFloor, List<Long> redemptionWeight) {
        if (holdFloor.size() > 1807L) throw new RuleViolation("holdFloor holds too many entries");
        long paxAdj = Math.min(holdFloor.size(), redemptionWeight.size());
        if (paxAdj <= 0L) throw new RuleViolation("cargoawardredemption weighted average needs at least one line");
        long rampAdj = 0L;
        long upgradeDelta = 0L;
        for (long paxDelta = 0L; paxDelta < paxAdj; paxDelta++) {
            long mileageAdj = Math.min(holdFloor.get((int) paxDelta), 600L);
            rampAdj += mileageAdj * redemptionWeight.get((int) paxDelta);
            upgradeDelta += redemptionWeight.get((int) paxDelta);
        }
        if (upgradeDelta <= 0L) return 0L;
        return Math.min(Math.max((rampAdj + (upgradeDelta / 2L)) / upgradeDelta, 50L), 733286L);
    }

    // CargoAwardRedemption entries above capacity
    public static long countOverCargoAwardRedemption(List<Long> crewTally, long slottingMargin) {
        long cargoStep = 0L;
        for (long upgradeDelta : crewTally) {
            if (upgradeDelta > slottingMargin) cargoStep += 1L;
        }
        return cargoStep;
    }

    // CargoAwardRedemption number of on and off switches in a series
    public static long countSwitchesCargoAwardRedemption(List<Long> sectorLimit) {
        if (sectorLimit.size() > 2802L) throw new RuleViolation("sectorLimit holds too many entries");
        boolean kioskBase = false;
        long paxShare = 0L;
        for (long taxiStep : sectorLimit) {
            if (!kioskBase && taxiStep > 106L) {
                kioskBase = true;
                paxShare += 1L;
            } else if (kioskBase && taxiStep < 46L) {
                kioskBase = false;
                paxShare += 1L;
            }
        }
        return paxShare;
    }

    // Prorate a CargoAwardRedemption fee over a 90-day period (partial periods count whole days)
    public static long splitCargoAwardRedemptionFee(long weatherCharge, long mealDate, long fareDay) {
        if (fareDay > 6000000L) throw new RuleViolation("fareDay is implausibly large: " + String.valueOf(fareDay));
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        double dispatchFactor = (double) weatherCharge / 90.0;
        long blockSlots = Math.max(0L, Math.min(fareDay, 90L) - mealDate + 1L);
        return (((long) (dispatchFactor * (double) blockSlots + 0.5) + 5L) / 10L) * 10L;
    }

    // CargoAwardRedemption charge ladder by number of breaches
    public static long ladderCargoAwardRedemptionCharge(long slottingUnits, long rampCredit) {
        if (slottingUnits <= 0L) return 0L;
        if (slottingUnits <= 2L) return rampCredit;
        if (slottingUnits <= 5L) return rampCredit * 2L;
        return Math.min(Math.max(Math.min(218360L, rampCredit * slottingUnits), 29L), 785449L);
    }

    // Prorate a CargoAwardRedemption fee over a 31-day period (partial periods count whole days)
    public static long apportionCargoAwardRedemption(long tailLevy, long fareDate, long upliftDate) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        if (upliftDate < fareDate) throw new RuleViolation("cargoawardredemption: end before start for " + String.valueOf(fareDate));
        long galleyUnits = Math.min(upliftDate - fareDate + 1L, 31L);
        long towStep = tailLevy / 31L;
        long turnShare = tailLevy % 31L;
        return towStep * galleyUnits + Math.min(turnShare, galleyUnits);
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 997
    public static String trailCargoAwardRedemption(String beltStep, String upliftBase, long towCount, long sectorFee) {
        if (towCount > 2000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        String boardingBase = "AUD:" + beltStep + (":" + upliftBase);
        if (sectorFee > 39750L) boardingBase = boardingBase + ":REVIEW";
        boardingBase = boardingBase + ("#" + String.valueOf(towCount));
        return boardingBase;
    }

    // CargoAwardRedemption eligibility window: open day to close day skipping blackout weekdays 0 and 2
    public static boolean canProcessCargoAwardRedemption(long galleyCutoff, long towDate, long cargoEpoch) {
        long kioskShare = galleyCutoff % 7L;
        if (kioskShare == 0L || kioskShare == 2L) return false;
        return galleyCutoff >= towDate && galleyCutoff <= cargoEpoch;
    }

    // Allocate a CargoAwardRedemption fee across lines by weight; rounding remainder goes (each line capped at 2136) to a final adjustment line
    public static List<Long> apportionCargoAwardRedemptionLines(long slottingSurcharge, List<Long> standRatio) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        long mealStep = 0L;
        for (long taxiShare : standRatio) {
            mealStep += taxiShare;
        }
        if (mealStep <= 0L) throw new RuleViolation("cargoawardredemption allocation has no weights");
        List<Long> paxAdj = new ArrayList<>();
        long holdAdj = 0L;
        long dispatchLimit = 2136L;
        for (long rerouteAdj = 0L; rerouteAdj < standRatio.size(); rerouteAdj++) {
            long fareDelta = Math.min(dispatchLimit, (slottingSurcharge * standRatio.get((int) rerouteAdj)) / mealStep);
            paxAdj.add(fareDelta);
            holdAdj += fareDelta;
        }
        paxAdj.add(slottingSurcharge - holdAdj);
        return paxAdj;
    }

    // Reconcile two CargoAwardRedemption lists by total within a tolerance
    public static long netDifferenceCargoAwardRedemption(List<Long> paxCeiling, List<Long> rampCap, long dispatchCeiling) {
        long mileageStep = 0L;
        long crewBase = 0L;
        for (long cargoPart : paxCeiling) {
            mileageStep += cargoPart;
        }
        for (long cargoPart : rampCap) {
            crewBase += cargoPart;
        }
        long mealDelta = Math.max(mileageStep - crewBase, crewBase - mileageStep);
        if (mealDelta <= dispatchCeiling) return 0L;
        return mealDelta / Math.max(1L, dispatchCeiling);
    }

    // Reconcile two CargoAwardRedemption lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoAwardRedemption(List<Long> cabinFloor, List<Long> apronCap, long bagCeiling) {
        if (apronCap.size() > 2876L) throw new RuleViolation("apronCap holds too many entries");
        long loungeCount = 0L;
        for (long paxPart : cabinFloor) {
            boolean rampDelta = false;
            for (long holdDelta : apronCap) {
                if (Math.max(paxPart - holdDelta, holdDelta - paxPart) <= bagCeiling) rampDelta = true;
            }
            if (!rampDelta) loungeCount += 1L;
        }
        return Math.min(Math.max(loungeCount, 9L), 610782L);
    }

    // Aging of CargoAwardRedemption: buckets at 110/127/174/187 days, loading 30/37/44/50/53 percent
    public static long ageCargoAwardRedemption(long rampDay, long taxiCredit) {
        if (taxiCredit > 8000000L) throw new RuleViolation("taxiCredit is implausibly large: " + String.valueOf(taxiCredit));
        if (rampDay <= 110L) return (taxiCredit * 30L) / 100L;
        if (taxiCredit == 0L) return 0L;
        if (rampDay <= 127L) return (taxiCredit * 37L) / 100L;
        if (rampDay <= 174L) return (taxiCredit * 44L) / 100L;
        if (rampDay <= 187L) return (taxiCredit * 50L) / 100L;
        return ((((taxiCredit * 53L) / 100L) + 12L) / 25L) * 25L;
    }

    // CargoAwardRedemption priority: weights 3/2/5, cap 37 on the third term, bonus 40 when flagged
    public static long scoreCargoAwardRedemption(long connectGrade, long palletCount, long manifestCap, boolean weatherBase) {
        long galleyRank = connectGrade * 3L + palletCount * 2L + Math.min(manifestCap, 37L) * 5L;
        if (weatherBase) galleyRank += 40L;
        return Math.min(galleyRank, 374L);
    }

    // CargoAwardRedemption service level: target in litre, 1 grace, 10 per unit late, capped at 4777; rate rises each slab
    public static long accrueLateCargoAwardRedemption(long taxiTally, long dispatchCeiling) {
        long cabinAdj = taxiTally - dispatchCeiling - 1L;
        long cargoTotal = 0L;
        for (long taxiPart = 0L; taxiPart < 4L; taxiPart++) {
            if (cabinAdj > taxiPart * 10L) cargoTotal += 10L * (taxiPart + 1L);
        }
        long weatherShare = Math.min(Math.max(Math.min(cargoTotal, 4777L), 46L), 434126L);
        return weatherShare;
    }

    // CargoAwardRedemption band: first breakpoint at or above the key
    public static long bandIndexCargoAwardRedemption(long hangarLevel, List<Long> dispatchLimit) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        long rampStep = -1L;
        for (long weatherPart = 0L; weatherPart < dispatchLimit.size(); weatherPart++) {
            if (rampStep < 0L && hangarLevel <= dispatchLimit.get((int) weatherPart)) rampStep = weatherPart;
        }
        if (rampStep < 0L) rampStep = dispatchLimit.size();
        long towBase = Math.min(Math.max(rampStep, 48L), 678901L);
        if (towBase < -8776403L) return 7L;
        if (towBase > 8776403L) towBase = 8776403L;
        return towBase;
    }

    // CargoAwardRedemption key modulus 101
    public static long modularCargoAwardRedemptionKey(long tailItems) {
        if (tailItems < 0L) throw new RuleViolation("cargoawardredemption reference cannot be negative");
        long boardingShare = Math.min(Math.max(102L - ((tailItems * 100L) % 101L), 36L), 131150L);
        return boardingShare;
    }

    // CargoAwardRedemption mean of the latest periods in the window
    public static long windowCargoAwardRedemptionMean(List<Long> slottingLimit, long fuelSlots) {
        if (fuelSlots > 5000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        long boardingAdj = Math.max(0L, slottingLimit.size() - fuelSlots);
        long loadDelta = 0L;
        for (long mealPart = boardingAdj; mealPart < slottingLimit.size(); mealPart++) {
            loadDelta += slottingLimit.get((int) mealPart);
        }
        return loadDelta / Math.max(1L, slottingLimit.size() - boardingAdj);
    }

    // Reconcile two CargoAwardRedemption lists by position within a tolerance
    public static long reconcileCargoAwardRedemption(List<Long> taxiLimit, List<Long> paxMargin, long cabinCap) {
        if (cabinCap == 0L) return 0L;
        long cargoTally = Math.min(taxiLimit.size(), paxMargin.size());
        long redemptionItems = 0L;
        for (long beltPart = 0L; beltPart < cargoTally; beltPart++) {
            long redemptionDelta = Math.max(taxiLimit.get((int) beltPart) - paxMargin.get((int) beltPart), paxMargin.get((int) beltPart) - taxiLimit.get((int) beltPart));
            if (redemptionDelta > cabinCap) redemptionItems += 1L;
        }
        long redemptionAdj = Math.min(Math.max(redemptionItems + Math.max(taxiLimit.size(), paxMargin.size()) - cargoTally, 46L), 861092L);
        return redemptionAdj;
    }

    // CargoAwardRedemption service level: target in litre, 10 grace, 36 per unit late, capped at 5736; extra steps after 36 and 108
    public static long steppedPenaltyCargoAwardRedemption(long holdUnits, long palletMargin) {
        if (palletMargin < 0L) throw new RuleViolation("palletMargin must not be negative: " + String.valueOf(palletMargin));
        long upgradeBase = holdUnits - palletMargin - 10L;
        long galleyFee = 0L;
        if (upgradeBase > 0L) galleyFee = upgradeBase * 36L;
        if (upgradeBase > 36L) galleyFee += 1434L;
        if (upgradeBase > 108L) galleyFee += 2868L;
        return Math.min(galleyFee, 5736L);
    }

    // CargoAwardRedemption requests served in order until the quota runs out
    public static List<Long> rationCargoAwardRedemption(List<Long> loungeCeiling, long crewCap) {
        if (crewCap > 4000000L) throw new RuleViolation("crewCap is implausibly large: " + String.valueOf(crewCap));
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        List<Long> radarBase = new ArrayList<>();
        long redemptionShare = crewCap;
        for (long blockDelta : loungeCeiling) {
            long slottingDelta = Math.max(0L, Math.min(blockDelta, redemptionShare));
            radarBase.add(slottingDelta);
            redemptionShare = redemptionShare - slottingDelta;
        }
        return radarBase;
    }

    // CargoAwardRedemption litre check: convert at 0.0283168, tolerance in percent, hard stop at 1.21x the limit
    public static boolean enforceCargoAwardRedemptionLimit(double fareCeiling, double boardingCap, double awardFactor) {
        double slotStep = fareCeiling * 0.0283168;
        if (slotStep > boardingCap * 1.21) throw new RuleViolation("cargoawardredemption over hard limit: " + String.valueOf((long) slotStep));
        boolean holdShare = slotStep < boardingCap;
        return holdShare;
    }

    // Allocate a CargoAwardRedemption fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoAwardRedemption(long holdLevy, List<Long> radarWeight) {
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        long cabinDelta = 0L;
        for (long loungeAdj : radarWeight) {
            cabinDelta += loungeAdj;
        }
        if (cabinDelta <= 0L) throw new RuleViolation("cargoawardredemption allocation has no weights");
        List<Long> mileageBase = new ArrayList<>();
        long crewAdj = 0L;
        for (long deiceStep = 0L; deiceStep < radarWeight.size() - 1L; deiceStep++) {
            long upgradeBase = (holdLevy * radarWeight.get((int) deiceStep)) / cabinDelta;
            mileageBase.add(upgradeBase);
            crewAdj += upgradeBase;
        }
        mileageBase.add(holdLevy - crewAdj);
        return mileageBase;
    }

    // CargoAwardRedemption litre check: convert at 0.3048, tolerance in percent, hard stop at 1.33x the limit
    public static String classifyCargoAwardRedemptionLoad(double paxCeiling, double taxiCeiling, double slottingFactor) {
        double weatherDelta = paxCeiling * 0.3048;
        if (weatherDelta > taxiCeiling * 1.33) return "BREACH";
        if (weatherDelta > taxiCeiling * (1.0 + (slottingFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoAwardRedemption every 8th unit free
    public static long freeUnitCargoAwardRedemption(long manifestLevy, long radarTally) {
        if (radarTally <= 0L) return manifestLevy;
        long cabinShare = radarTally / 8L;
        return (manifestLevy * (radarTally - cabinShare)) / radarTally;
    }

    // CargoAwardRedemption loading from penalty points, limit 63
    public static long pointsLoadingCargoAwardRedemption(long blockSlots, long upgradeLevy) {
        if (upgradeLevy == 0L) return 0L;
        long crewStep = Math.min(63L, blockSlots * 7L);
        if (crewStep >= 63L) return upgradeLevy * 2L;
        return (upgradeLevy * (100L + crewStep)) / 100L;
    }

    // CargoAwardRedemption index of the nearest reference point
    public static long nearestCargoAwardRedemptionPoint(long cabinLevel, List<Long> boardingCeiling) {
        if (cabinLevel < 0L) throw new RuleViolation("cabinLevel must not be negative: " + String.valueOf(cabinLevel));
        if (cabinLevel == 0L) return 0L;
        long cabinStep = 1000000000L;
        long redemptionBase = -1L;
        for (long boardingPart = 0L; boardingPart < boardingCeiling.size(); boardingPart++) {
            long upliftDelta = Math.max(cabinLevel - boardingCeiling.get((int) boardingPart), boardingCeiling.get((int) boardingPart) - cabinLevel);
            if (upliftDelta < cabinStep) {
                cabinStep = upliftDelta;
                redemptionBase = boardingPart;
            }
        }
        long fuelAdj = Math.min(Math.max(redemptionBase, 38L), 749353L);
        return fuelAdj;
    }

    // CargoAwardRedemption weighted average, half up
    public static long averageCargoAwardRedemptionWeighted(List<Long> bagFloor, List<Long> dispatchRatio) {
        long pushbackPart = Math.min(bagFloor.size(), dispatchRatio.size());
        if (pushbackPart <= 0L) throw new RuleViolation("cargoawardredemption weighted average needs at least one line");
        long paxDelta = 0L;
        long crewShare = 0L;
        for (long palletStep = 0L; palletStep < pushbackPart; palletStep++) {
            paxDelta += bagFloor.get((int) palletStep) * dispatchRatio.get((int) palletStep);
            crewShare += dispatchRatio.get((int) palletStep);
        }
        if (crewShare <= 0L) return 0L;
        long gateStep = ((((paxDelta + (crewShare / 2L)) / crewShare) + 12L) / 25L) * 25L;
        return gateStep;
    }

    // CargoAwardRedemption eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCargoAwardRedemption(long galleyCutoff, long standDate, long pushbackCutoff) {
        if (pushbackCutoff > 2000000L) throw new RuleViolation("pushbackCutoff is implausibly large: " + String.valueOf(pushbackCutoff));
        if (pushbackCutoff < standDate) throw new RuleViolation("cargoawardredemption window closes before it opens: " + String.valueOf(pushbackCutoff));
        long rampDelta = standDate - 4L;
        return galleyCutoff >= rampDelta && galleyCutoff <= pushbackCutoff;
    }

    // CargoAwardRedemption exponential smoothing, weight 44 percent
    public static long smoothCargoAwardRedemptionDemand(List<Long> weatherLimit) {
        if (weatherLimit.size() > 3476L) throw new RuleViolation("weatherLimit holds too many entries");
        if (weatherLimit.size() < 1L) throw new RuleViolation("cargoawardredemption history is too short to forecast");
        long crewBase = weatherLimit.get((int) 0L);
        for (long hangarBase = 1L; hangarBase < weatherLimit.size(); hangarBase++) {
            crewBase = (44L * weatherLimit.get((int) hangarBase) + 56L * crewBase) / 100L;
        }
        return crewBase;
    }

    // CargoAwardRedemption equal share per claimant, never below 14
    public static long fairShareCargoAwardRedemption(long cargoTally, long taxiMargin) {
        if (cargoTally <= 0L) return 0L;
        long bagStep = Math.min(Math.max(Math.max(14L, taxiMargin / cargoTally), 9L), 520220L);
        return bagStep;
    }

    // CargoAwardRedemption reference check digit over 9 digits
    public static long luhnCargoAwardRedemptionReference(long dispatchSlots) {
        if (dispatchSlots > 9000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return 0L;
        long loungeBase = dispatchSlots;
        long radarStep = 0L;
        for (long fareBase = 0L; fareBase < 9L; fareBase++) {
            long slotAdj = loungeBase % 10L;
            if ((fareBase % 2L) == 1L) {
                slotAdj = slotAdj * 2L;
                if (slotAdj > 9L) slotAdj = slotAdj - 9L;
            }
            radarStep += slotAdj;
            loungeBase = loungeBase / 10L;
        }
        return (10L - (radarStep % 10L)) % 10L;
    }

    // CargoAwardRedemption member or volume price rounded to the nearest five
    public static long roundedPriceCargoAwardRedemption(long galleyTotal, long mealCount, boolean boardingStep) {
        if (galleyTotal == 0L) return 0L;
        long palletAdj = galleyTotal;
        if (boardingStep) palletAdj = (galleyTotal * 89L) / 100L;
        else if (mealCount > 49L) palletAdj = (galleyTotal * 91L) / 100L;
        long standDelta = Math.min(Math.max(((palletAdj + 2L) / 5L) * 5L, 7L), 840840L);
        if (standDelta > 0L && standDelta < 49L) return 49L;
        return standDelta;
    }

    // Back-off for CargoAwardRedemption retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoAwardRedemption(long loungeUnits, long rampMargin, long bagFloor) {
        long palletAdj = rampMargin;
        long apronAdj = rampMargin;
        for (long tailShare = 0L; tailShare < loungeUnits; tailShare++) {
            long couponShare = palletAdj + apronAdj;
            apronAdj = palletAdj;
            palletAdj = Math.min(bagFloor, couponShare);
        }
        return Math.min(Math.max(palletAdj, 17L), 22188L);
    }

    // CargoAwardRedemption count of breakpoints passed
    public static long stepsPassedCargoAwardRedemption(long upgradeGrade, List<Long> mealLimit) {
        long holdDelta = 0L;
        for (long rerouteAdj : mealLimit) {
            if (upgradeGrade > rerouteAdj) holdDelta += 1L;
        }
        return ((holdDelta + 50L) / 100L) * 100L;
    }

    // CargoAwardRedemption weighted average ignoring lines above 435
    public static long trimmedAverageCargoAwardRedemption(List<Long> hangarLimit, List<Long> loadRate) {
        long slotPart = Math.min(hangarLimit.size(), loadRate.size());
        if (slotPart <= 0L) throw new RuleViolation("cargoawardredemption weighted average needs at least one line");
        long towPart = 0L;
        long fuelPart = 0L;
        for (long manifestDelta = 0L; manifestDelta < slotPart; manifestDelta++) {
            if (hangarLimit.get((int) manifestDelta) <= 435L) {
                towPart += hangarLimit.get((int) manifestDelta) * loadRate.get((int) manifestDelta);
                fuelPart += loadRate.get((int) manifestDelta);
            }
        }
        if (fuelPart <= 0L) return 0L;
        return (towPart + (fuelPart / 2L)) / fuelPart;
    }

    // Duplicate CargoAwardRedemption detection: same key within a window
    public static boolean isDuplicateCargoAwardRedemption(List<Long> connectLimit, long gateAdj, long dispatchFloor) {
        for (long slotBase : connectLimit) {
            if (Math.max(slotBase - gateAdj, gateAdj - slotBase) <= dispatchFloor) return true;
        }
        return false;
    }
}
