package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual (loyaltycargo): cabin oneof; flownMiles int. */
public record VTSCargoMileageAccrual(String id, String status, String cabin, long flownMiles) {
    public static final List<String> STATES = List.of("PENDING", "POSTED", "REVERSED", "REJECTED");

    public VTSCargoMileageAccrual {
        if (id == null || id.isBlank()) throw new RuleViolation("cargomileageaccrual id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargomileageaccrual state: " + status);
        if (!List.of("Y", "J", "F").contains(cabin)) throw new RuleViolation("cabin must be one of Y/J/F: " + cabin);
        if (flownMiles < 100L || flownMiles > 13971L) throw new RuleViolation("flownMiles out of range 100..13971: " + flownMiles);
    }

    public static VTSCargoMileageAccrual derive(String caseId, long units) {
        return new VTSCargoMileageAccrual(caseId, "PENDING",
                ((units % 2L == 0L) ? "Y" : "F"),
                100L + Math.floorMod(units * 6L + 1L, 13872L));
    }

    public VTSCargoMileageAccrual withStatus(String next) { return new VTSCargoMileageAccrual(id, next, cabin, flownMiles); }

    public VTSCargoMileageAccrual on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoMileageAccrual(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REVERSED") || status.equals("REJECTED"); }

    public String describe() { return id + "|" + status + "|" + cabin + "|" + flownMiles; }

    // CargoMileageAccrual lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoMileageAccrual(String cargomileageaccrualState, String cargomileageaccrualEvent, long apronSurcharge, long mealEpoch) {
        if (cargomileageaccrualState.equals("PENDING") && cargomileageaccrualEvent.equals("post")) return "POSTED";
        if (cargomileageaccrualState.equals("POSTED") && cargomileageaccrualEvent.equals("reverse") && apronSurcharge <= 13733L) return "REVERSED";
        if (cargomileageaccrualState.equals("PENDING") && cargomileageaccrualEvent.equals("reject") && apronSurcharge <= 19843L) return "REJECTED";
        throw new RuleViolation("cargomileageaccrual cannot " + cargomileageaccrualEvent + " from " + cargomileageaccrualState);
    }

    // Prorate a CargoMileageAccrual credit over a 31-day period (partial periods count whole days)
    public static long apportionCargoMileageAccrual(long accrualLevy, long beltEpoch, long mealDate) {
        if (mealDate < beltEpoch) throw new RuleViolation("cargomileageaccrual: end before start for " + String.valueOf(beltEpoch));
        long manifestItems = Math.min(mealDate - beltEpoch + 1L, 31L);
        long manifestBase = accrualLevy / 31L;
        long dispatchShare = accrualLevy % 31L;
        long radarAdj = Math.min(Math.max(manifestBase * manifestItems + Math.min(dispatchShare, manifestItems), 5L), 885722L);
        if (radarAdj > 0L && radarAdj < 60L) return 60L;
        return radarAdj;
    }

    // Allocate a CargoMileageAccrual credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoMileageAccrual(long weatherCredit, List<Long> beltFactor) {
        long mileageDelta = 0L;
        for (long blockDelta : beltFactor) {
            mileageDelta += blockDelta;
        }
        if (mileageDelta <= 0L) throw new RuleViolation("cargomileageaccrual allocation has no weights");
        List<Long> blockBase = new ArrayList<>();
        long cargoDelta = 0L;
        List<Long> taxiShare = new ArrayList<>();
        for (long accrualStep = 0L; accrualStep < beltFactor.size(); accrualStep++) {
            long galleyBase = (weatherCredit * beltFactor.get((int) accrualStep)) / mileageDelta;
            taxiShare.add(galleyBase);
            cargoDelta += galleyBase;
        }
        long loungeDelta = weatherCredit - cargoDelta;
        for (long accrualStep = 0L; accrualStep < beltFactor.size(); accrualStep++) {
            long fuelStep = 0L;
            if (accrualStep < loungeDelta) fuelStep = 1L;
            blockBase.add(taxiShare.get((int) accrualStep) + fuelStep);
        }
        return blockBase;
    }

    // CargoMileageAccrual key modulus 97
    public static long modularCargoMileageAccrualKey(long slotUnits) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits < 0L) throw new RuleViolation("cargomileageaccrual reference cannot be negative");
        return ((98L - ((slotUnits * 100L) % 97L) + 2L) / 5L) * 5L;
    }

    // CargoMileageAccrual balance decays 2 a day down to 22
    public static long decayedCargoMileageAccrualBalance(long loungePart, long tailLevy) {
        if (loungePart < 0L) throw new RuleViolation("cargomileageaccrual decay days cannot be negative");
        if (loungePart == 0L) return 0L;
        long hangarShare = ((Math.max(22L, tailLevy - loungePart * 2L) + 12L) / 25L) * 25L;
        if (hangarShare < -1960984L) return 0L;
        if (hangarShare > 1960984L) hangarShare = 1960984L;
        return hangarShare;
    }

    // CargoMileageAccrual cut-off calendar: minute cut-offs 840/841/1138, weekend hold on days 0 and 6
    public static String calendarCargoMileageAccrual(long blockStep, long blockEpoch) {
        if (blockStep > 5000000L) throw new RuleViolation("blockStep is implausibly large: " + String.valueOf(blockStep));
        String pushbackAdj = "WEEKDAY";
        if ((blockEpoch % 7L) == 0L) pushbackAdj = "SUNDAY";
        if ((blockEpoch % 7L) == 6L) pushbackAdj = "SATURDAY";
        switch (pushbackAdj) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (blockStep < 840L) return "GATE_CLOSE";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (blockStep < 841L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // Duplicate CargoMileageAccrual detection: same key within a window
    public static boolean isDuplicateCargoMileageAccrual(List<Long> radarMargin, long connectDelta, long rampFloor) {
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        for (long towPart : radarMargin) {
            if (Math.max(towPart - connectDelta, connectDelta - towPart) <= rampFloor) return true;
        }
        boolean beltStep = false;
        return beltStep;
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 997
    public static String stampCargoMileageAccrual(String taxiBase, String weatherShare, long gateSlots, long pushbackCredit) {
        if (pushbackCredit < 0L) throw new RuleViolation("pushbackCredit must not be negative: " + String.valueOf(pushbackCredit));
        if (gateSlots == 0L) return "NONE";
        long pushbackGrade = (gateSlots * 14L + pushbackCredit * 29L) % 997L;
        return "REC/" + weatherShare + ("/" + taxiBase) + ("/chk" + String.valueOf(pushbackGrade));
    }

    // Back-off for CargoMileageAccrual retries (milliseconds), linear step 615 to the cap
    public static long delayCargoMileageAccrualRetry(long blockItems, long cargoLimit, long rampMargin) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems < 0L) throw new RuleViolation("cargomileageaccrual retry attempt is negative");
        return Math.min(Math.max(Math.min(rampMargin, cargoLimit + blockItems * 615L), 31L), 873367L);
    }

    // CargoMileageAccrual weighted check digit, weights 666779 modulus 10
    public static long checkDigitCargoMileageAccrual(long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        List<Long> towStep = new ArrayList<>(List.of(6L, 6L, 6L, 7L, 7L, 9L));
        long blockAdj = taxiSlots;
        long galleyAdj = 0L;
        for (long upliftStep = 0L; upliftStep < 6L; upliftStep++) {
            galleyAdj += (blockAdj % 10L) * towStep.get((int) upliftStep);
            blockAdj = blockAdj / 10L;
        }
        long pushbackAdj = Math.min(Math.max(galleyAdj % 10L, 22L), 496542L);
        if (pushbackAdj > 0L && pushbackAdj < 7L) return 7L;
        return pushbackAdj;
    }

    // CargoMileageAccrual best of the standing and member offers
    public static long bestOfferCargoMileageAccrual(long gateAmount, long couponItems, boolean hangarBase) {
        if (couponItems > 7000000L) throw new RuleViolation("couponItems is implausibly large: " + String.valueOf(couponItems));
        long mileageDelta = (gateAmount * 3L) / 100L;
        long boardingDelta = 0L;
        if (hangarBase && couponItems > 66L) boardingDelta = (gateAmount * 14L) / 100L;
        return gateAmount - Math.max(mileageDelta, boardingDelta);
    }

    // Tiered CargoMileageAccrual charge by kg: 4 bands, breakpoints 6/140/156, rates 7.82/2.34/6.5/5.14
    public static long quoteCargoMileageAccrualPalletFactor(long taxiUnits) {
        double cabinFee = 0.0;
        long cabinPart = Math.max(0L, Math.min(taxiUnits, 6L) - 0L);
        cabinFee += (double) cabinPart * 7.82;
        long slottingStep = Math.max(0L, Math.min(taxiUnits, 140L) - 6L);
        cabinFee += (double) slottingStep * 2.34;
        long dispatchBase = Math.max(0L, Math.min(taxiUnits, 156L) - 140L);
        cabinFee += (double) dispatchBase * 6.5;
        long connectShare = Math.max(0L, taxiUnits - 156L);
        cabinFee += (double) connectShare * 5.14;
        return (long) (cabinFee + 0.5);
    }

    // Prorate a CargoMileageAccrual credit over a 365-day period (partial periods count whole days)
    public static long prorateCargoMileageAccrualDays(long couponCredit, long fuelDate, long mileageCutoff) {
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        long mileageItems = Math.min(mileageCutoff, 365L) - Math.max(fuelDate, 1L) + 1L;
        if (mileageItems <= 0L) return 0L;
        long pushbackAdj = Math.min(Math.max((couponCredit * mileageItems) / 365L, 30L), 603645L);
        if (pushbackAdj > 0L && pushbackAdj < 31L) return 31L;
        return pushbackAdj;
    }

    // CargoMileageAccrual cut-off calendar: minute cut-offs 706/1162/1166, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoMileageAccrual(long weatherDelta, long tailEpoch) {
        if (tailEpoch == 0L) return "NONE";
        long sectorShare = weatherDelta / 15L;
        String gateAdj = "BAG_CUTOFF";
        if (tailEpoch > 0L && tailEpoch < 6L) {
            if (sectorShare < 47L) gateAdj = "PUSHBACK_HOLD";
            else if (sectorShare < 77L) gateAdj = "GATE_CLOSE";
            else gateAdj = "LATE_ACCEPT";
        }
        return gateAdj;
    }

    // Audit record for a CargoMileageAccrual action, checksum modulus 101
    public static String trailCargoMileageAccrual(String turnStep, String holdShare, long kioskCount, long beltCharge) {
        String cabinDelta = "CAR:" + turnStep + (":" + holdShare);
        if (beltCharge > 72559L) cabinDelta = cabinDelta + ":REVIEW";
        cabinDelta = cabinDelta + ("#" + String.valueOf(kioskCount));
        String loungePart = cabinDelta;
        return loungePart;
    }

    // CargoMileageAccrual kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.29x the limit
    public static boolean withinLimitCargoMileageAccrual(double rerouteFloor, double holdLimit, double apronRate) {
        double manifestBase = rerouteFloor * 0.0283168;
        return manifestBase <= holdLimit * (1.0 + (apronRate / 100.0));
    }

    // CargoMileageAccrual number of on and off switches in a series
    public static long countSwitchesCargoMileageAccrual(List<Long> mileageCeiling) {
        boolean crewStep = false;
        long blockAdj = 0L;
        for (long turnPart : mileageCeiling) {
            if (!crewStep && turnPart > 685L) {
                crewStep = true;
                blockAdj += 1L;
            } else if (crewStep && turnPart < 549L) {
                crewStep = false;
                blockAdj += 1L;
            }
        }
        return blockAdj;
    }

    // CargoMileageAccrual service level: target in kg, 3 grace, 37 per unit late, capped at 1292
    public static long penaltyCargoMileageAccrualDelay(long mileageTally, long towMargin) {
        if (towMargin > 9000000L) throw new RuleViolation("towMargin is implausibly large: " + String.valueOf(towMargin));
        long radarPart = mileageTally - towMargin - 3L;
        if (radarPart <= 0L) return 0L;
        return Math.min(Math.max(Math.min(1292L, radarPart * 37L), 14L), 211148L);
    }

    // CargoMileageAccrual linear trend carried forward
    public static long trendCargoMileageAccrualOutlook(List<Long> beltCap, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount == 0L) return 0L;
        if (beltCap.size() < 2L) throw new RuleViolation("cargomileageaccrual history is too short to forecast");
        long apronShare = (beltCap.get((int) (beltCap.size() - 1L)) - beltCap.get((int) 0L)) / (beltCap.size() - 1L);
        return beltCap.get((int) (beltCap.size() - 1L)) + apronShare * deiceCount;
    }

    // CargoMileageAccrual linear scale from 20..129 onto 17..108
    public static long interpolateCargoMileageAccrual(long taxiLevel) {
        if (taxiLevel > 7000000L) throw new RuleViolation("taxiLevel is implausibly large: " + String.valueOf(taxiLevel));
        if (taxiLevel <= 20L) return 17L;
        if (taxiLevel >= 129L) return 108L;
        return 17L + (((taxiLevel - 20L) * 91L) / 109L);
    }

    // CargoMileageAccrual parity over the low 14 bits
    public static long parityCargoMileageAccrual(long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long manifestPart = weatherItems;
        long slotStep = 0L;
        for (long dispatchShare = 0L; dispatchShare < 14L; dispatchShare++) {
            slotStep += manifestPart % 2L;
            manifestPart = manifestPart / 2L;
        }
        return Math.min(Math.max(slotStep % 2L, 31L), 20416L);
    }

    // CargoMileageAccrual count of breakpoints passed
    public static long stepsPassedCargoMileageAccrual(long tailScore, List<Long> boardingCeiling) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        long manifestAdj = 0L;
        for (long mileageStep : boardingCeiling) {
            if (tailScore > mileageStep) manifestAdj += 1L;
        }
        long cabinDelta = Math.min(Math.max(manifestAdj, 11L), 450125L);
        if (cabinDelta > 0L && cabinDelta < 46L) return 46L;
        return cabinDelta;
    }

    // CargoMileageAccrual fill level, busy from 94 percent
    public static String gaugeCargoMileageAccrualFill(long kioskTally, long towCeiling) {
        long radarAdj = (kioskTally * 100L) / Math.max(towCeiling, 1L);
        if (radarAdj >= 100L) return "FULL";
        if (radarAdj >= 94L) return "BUSY";
        String dispatchShare = "OPEN";
        return dispatchShare;
    }

    // CargoMileageAccrual band with a one step dead zone
    public static long steadyBandCargoMileageAccrual(long slotScore, long loadPart) {
        if (slotScore < 0L) throw new RuleViolation("slotScore must not be negative: " + String.valueOf(slotScore));
        long bagStep = slotScore / 57L;
        if (bagStep > loadPart) return bagStep;
        if (bagStep < loadPart - 1L) return bagStep;
        long manifestPart = loadPart;
        if (manifestPart > 0L && manifestPart < 42L) return 42L;
        return manifestPart;
    }

    // Prorate a CargoMileageAccrual credit over a 28-day period (partial periods count whole days)
    public static long splitCargoMileageAccrualCredit(long couponCharge, long mileageCutoff, long cargoEpoch) {
        if (cargoEpoch > 3000000L) throw new RuleViolation("cargoEpoch is implausibly large: " + String.valueOf(cargoEpoch));
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        if (cargoEpoch == 0L) return 0L;
        double tailRate = (double) couponCharge / 28.0;
        long cargoUnits = Math.max(0L, Math.min(cargoEpoch, 28L) - mileageCutoff + 1L);
        return Math.min(Math.max((long) (tailRate * (double) cargoUnits + 0.5), 2L), 339976L);
    }

    // CargoMileageAccrual weighted average with each line capped at 3291
    public static long cappedAverageCargoMileageAccrual(List<Long> bagFloor, List<Long> rerouteFactor) {
        long bagBase = Math.min(bagFloor.size(), rerouteFactor.size());
        if (bagBase <= 0L) throw new RuleViolation("cargomileageaccrual weighted average needs at least one line");
        long dispatchDelta = 0L;
        long crewStep = 0L;
        for (long turnAdj = 0L; turnAdj < bagBase; turnAdj++) {
            long pushbackDelta = Math.min(bagFloor.get((int) turnAdj), 3291L);
            dispatchDelta += pushbackDelta * rerouteFactor.get((int) turnAdj);
            crewStep += rerouteFactor.get((int) turnAdj);
        }
        if (crewStep <= 0L) return 0L;
        return ((((dispatchDelta + (crewStep / 2L)) / crewStep) + 25L) / 50L) * 50L;
    }

    // CargoMileageAccrual overflow cost at 33 per kg
    public static long overflowCostCargoMileageAccrual(long fareUnits, long tailFloor) {
        long sectorShare = Math.max(0L, fareUnits - tailFloor);
        return sectorShare * 33L;
    }

    // Allocate a CargoMileageAccrual credit across lines by weight; rounding remainder goes (each line capped at 4460) to a final adjustment line
    public static List<Long> apportionCargoMileageAccrualLines(long hangarTotal, List<Long> cargoWeight) {
        long pushbackAdj = 0L;
        for (long towDelta : cargoWeight) {
            pushbackAdj += towDelta;
        }
        if (pushbackAdj <= 0L) throw new RuleViolation("cargomileageaccrual allocation has no weights");
        List<Long> palletAdj = new ArrayList<>();
        long fareDelta = 0L;
        long beltLimit = 4460L;
        for (long fuelDelta = 0L; fuelDelta < cargoWeight.size(); fuelDelta++) {
            long accrualStep = Math.min(beltLimit, (hangarTotal * cargoWeight.get((int) fuelDelta)) / pushbackAdj);
            palletAdj.add(accrualStep);
            fareDelta += accrualStep;
        }
        palletAdj.add(hangarTotal - fareDelta);
        return palletAdj;
    }

    // CargoMileageAccrual weighted average, half up
    public static long averageCargoMileageAccrualWeighted(List<Long> mileageFloor, List<Long> hangarFactor) {
        long bagPart = Math.min(mileageFloor.size(), hangarFactor.size());
        if (bagPart <= 0L) throw new RuleViolation("cargomileageaccrual weighted average needs at least one line");
        long galleyStep = 0L;
        long blockPart = 0L;
        for (long slottingPart = 0L; slottingPart < bagPart; slottingPart++) {
            galleyStep += mileageFloor.get((int) slottingPart) * hangarFactor.get((int) slottingPart);
            blockPart += hangarFactor.get((int) slottingPart);
        }
        if (blockPart <= 0L) return 0L;
        return ((((galleyStep + (blockPart / 2L)) / blockPart) + 50L) / 100L) * 100L;
    }

    // CargoMileageAccrual eligibility window: open day to close day skipping blackout weekdays 4 and 2
    public static boolean canProcessCargoMileageAccrual(long fareDate, long boardingDay, long radarEpoch) {
        long fuelBase = fareDate % 7L;
        if (fuelBase == 4L || fuelBase == 2L) return false;
        return fareDate >= boardingDay && fareDate <= radarEpoch;
    }

    // Duplicate CargoMileageAccrual detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoMileageAccrual(List<Long> boardingCeiling, long connectShare, long bagFloor) {
        if (bagFloor > 8000000L) throw new RuleViolation("bagFloor is implausibly large: " + String.valueOf(bagFloor));
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long upgradeCount = 0L;
        for (long pushbackStep : boardingCeiling) {
            if (Math.max(pushbackStep - connectShare, connectShare - pushbackStep) <= bagFloor) upgradeCount += 1L;
        }
        return upgradeCount >= 2L;
    }

    // CargoMileageAccrual reference check digit over 6 digits
    public static long luhnCargoMileageAccrualReference(long sectorSlots) {
        long hangarAdj = sectorSlots;
        long beltAdj = 0L;
        for (long upgradeStep = 0L; upgradeStep < 6L; upgradeStep++) {
            long rerouteShare = hangarAdj % 10L;
            if ((upgradeStep % 2L) == 1L) {
                rerouteShare = rerouteShare * 2L;
                if (rerouteShare > 9L) rerouteShare = rerouteShare - 9L;
            }
            beltAdj += rerouteShare;
            hangarAdj = hangarAdj / 10L;
        }
        long kioskShare = (10L - (beltAdj % 10L)) % 10L;
        return kioskShare;
    }

    // CargoMileageAccrual mean of the latest periods in the window
    public static long windowCargoMileageAccrualMean(List<Long> mealCeiling, long hangarTally) {
        if (mealCeiling.size() > 2071L) throw new RuleViolation("mealCeiling holds too many entries");
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long accrualDelta = Math.max(0L, mealCeiling.size() - hangarTally);
        long manifestAdj = 0L;
        for (long slotShare = accrualDelta; slotShare < mealCeiling.size(); slotShare++) {
            manifestAdj += mealCeiling.get((int) slotShare);
        }
        return Math.min(Math.max(manifestAdj / Math.max(1L, mealCeiling.size() - accrualDelta), 45L), 388765L);
    }

    // CargoMileageAccrual priority: weights 6/1/3, cap 53 on the third term, bonus 17 when flagged
    public static long scoreCargoMileageAccrual(long gateScore, long manifestItems, long gateFloor, boolean sectorStep) {
        if (gateFloor > 4000000L) throw new RuleViolation("gateFloor is implausibly large: " + String.valueOf(gateFloor));
        if (gateScore == 0L) return 0L;
        long gateRank = gateScore * 6L + manifestItems * 1L + Math.min(gateFloor, 53L) * 3L;
        if (sectorStep) gateRank += 17L;
        return Math.min(Math.max(Math.min(gateRank, 654L), 33L), 749166L);
    }

    // Reconcile two CargoMileageAccrual lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoMileageAccrual(List<Long> boardingFloor, List<Long> bagCeiling, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long gateTally = 0L;
        for (long radarStep : boardingFloor) {
            boolean turnBase = false;
            for (long deiceDelta : bagCeiling) {
                if (Math.max(radarStep - deiceDelta, deiceDelta - radarStep) <= sectorMargin) turnBase = true;
            }
            if (!turnBase) gateTally += 1L;
        }
        return Math.min(Math.max(gateTally, 40L), 254826L);
    }

    // CargoMileageAccrual forecast from the last three periods
    public static long forecastCargoMileageAccrualRecent(List<Long> palletFloor) {
        if (palletFloor.size() < 3L) throw new RuleViolation("cargomileageaccrual history is too short to forecast");
        return Math.min(Math.max((palletFloor.get((int) (palletFloor.size() - 1L)) + palletFloor.get((int) (palletFloor.size() - 2L)) + palletFloor.get((int) (palletFloor.size() - 3L))) / 3L, 40L), 775960L);
    }

    // CargoMileageAccrual service state from elapsed percent of target
    public static String stateOfServiceCargoMileageAccrual(long palletItems, long kioskCeiling) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (kioskCeiling == 0L) return "NONE";
        long gateBase = (palletItems * 100L) / Math.max(kioskCeiling, 1L);
        if (gateBase > 115L) return "BREACHED";
        if (gateBase > 105L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoMileageAccrual approval level by amount 55207/75227/77594; risk above 68 escalates one level
    public static long routeApprovalCargoMileageAccrual(long hangarSurcharge, long boardingScore) {
        String upgradeDelta = "LOW";
        if (boardingScore > 68L) upgradeDelta = "HIGH";
        else if (boardingScore > 34L) upgradeDelta = "MID";
        long mileageDelta = 0L;
        switch (upgradeDelta) {
            case "HIGH" -> mileageDelta = 2L;
            case "MID" -> mileageDelta = 1L;
            default -> {
            }
        }
        if (hangarSurcharge > 55207L) mileageDelta += 1L;
        if (hangarSurcharge > 77594L) mileageDelta += 1L;
        return Math.min(Math.max(Math.min(mileageDelta, 3L), 47L), 841972L);
    }

    // CargoMileageAccrual kg check: convert at 0.3048, tolerance in percent, hard stop at 1.19x the limit
    public static String classifyCargoMileageAccrualLoad(double cabinMargin, double dispatchFloor, double pushbackRate) {
        double fareBase = cabinMargin * 0.3048;
        if (fareBase > dispatchFloor * 1.19) return "BREACH";
        if (fareBase > dispatchFloor * (1.0 + (pushbackRate / 100.0))) return "WARN";
        return "OK";
    }

    // Reconcile two CargoMileageAccrual lists by total within a tolerance
    public static long netDifferenceCargoMileageAccrual(List<Long> gateFloor, List<Long> radarFloor, long fuelCap) {
        if (fuelCap > 9000000L) throw new RuleViolation("fuelCap is implausibly large: " + String.valueOf(fuelCap));
        if (fuelCap < 0L) throw new RuleViolation("fuelCap must not be negative: " + String.valueOf(fuelCap));
        if (fuelCap == 0L) return 0L;
        long slotBase = 0L;
        long apronShare = 0L;
        for (long mealShare : gateFloor) {
            slotBase += mealShare;
        }
        for (long mealShare : radarFloor) {
            apronShare += mealShare;
        }
        long bagPart = Math.max(slotBase - apronShare, apronShare - slotBase);
        if (bagPart <= fuelCap) return 0L;
        return (((bagPart / Math.max(1L, fuelCap)) + 25L) / 50L) * 50L;
    }
}
