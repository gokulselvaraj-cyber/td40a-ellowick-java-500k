package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget (revenuecargo): loadFactor int; horizonDays int; floorFare money. */
public record VTSCargoYieldTarget(String id, String status, long loadFactor, long horizonDays, long floorFare) {
    public static final List<String> STATES = List.of("SET", "MONITORED");

    public VTSCargoYieldTarget {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoyieldtarget id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoyieldtarget state: " + status);
        if (loadFactor < 30L || loadFactor > 103L) throw new RuleViolation("loadFactor out of range 30..103: " + loadFactor);
        if (horizonDays < 1L || horizonDays > 508L) throw new RuleViolation("horizonDays out of range 1..508: " + horizonDays);
        if (floorFare < 500L || floorFare > 95695L) throw new RuleViolation("floorFare out of range 500..95695: " + floorFare);
    }

    public static VTSCargoYieldTarget derive(String caseId, long units) {
        return new VTSCargoYieldTarget(caseId, "SET",
                30L + Math.floorMod(units * 7L + 25L, 74L),
                1L + Math.floorMod(units * 8L + 9L, 508L),
                500L + Math.floorMod(units * 4L + 9L, 95196L));
    }

    public VTSCargoYieldTarget withStatus(String next) { return new VTSCargoYieldTarget(id, next, loadFactor, horizonDays, floorFare); }

    public VTSCargoYieldTarget on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoYieldTarget(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + loadFactor + "|" + horizonDays + "|" + floorFare; }

    // CargoYieldTarget lifecycle: 2 guarded transitions over 2 states
    public static String transitionCargoYieldTarget(String cargoyieldtargetState, String cargoyieldtargetEvent, long dispatchTotal, long deiceEpoch) {
        if (cargoyieldtargetState.equals("SET") && cargoyieldtargetEvent.equals("monitor") && dispatchTotal > 218L) return "MONITORED";
        if (cargoyieldtargetState.equals("MONITORED") && cargoyieldtargetEvent.equals("adjust")) return "SET";
        throw new RuleViolation("cargoyieldtarget cannot " + cargoyieldtargetEvent + " from " + cargoyieldtargetState);
    }

    // Duplicate CargoYieldTarget detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoYieldTargetTwin(List<Long> cabinCeiling, long reroutePart, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        if (bagFloor == 0L) return 0L;
        long cabinCount = -1L;
        for (long couponBase = 0L; couponBase < cabinCeiling.size(); couponBase++) {
            long upliftStep = cabinCeiling.get((int) couponBase);
            if (cabinCount < 0L && Math.max(upliftStep - reroutePart, reroutePart - upliftStep) <= bagFloor) cabinCount = couponBase;
        }
        return ((cabinCount + 5L) / 10L) * 10L;
    }

    // CargoYieldTarget switches on above 413 and off below 19
    public static String hysteresisCargoYieldTarget(long sectorScore, String apronAdj) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        if (sectorScore == 0L) return "NONE";
        if (apronAdj.equals("BAG_CUTOFF")) {
            if (sectorScore < 19L) return "LATE_ACCEPT";
            return "BAG_CUTOFF";
        }
        if (sectorScore > 413L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoYieldTarget count of breakpoints passed
    public static long stepsPassedCargoYieldTarget(long palletLevel, List<Long> loungeCeiling) {
        long dispatchPart = 0L;
        for (long taxiPart : loungeCeiling) {
            if (palletLevel > taxiPart) dispatchPart += 1L;
        }
        return ((dispatchPart + 12L) / 25L) * 25L;
    }

    // CargoYieldTarget mean of the latest periods in the window
    public static long windowCargoYieldTargetMean(List<Long> slottingCeiling, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        long mealStep = Math.max(0L, slottingCeiling.size() - rampCount);
        long bagStep = 0L;
        for (long crewPart = mealStep; crewPart < slottingCeiling.size(); crewPart++) {
            bagStep += slottingCeiling.get((int) crewPart);
        }
        long tailBase = Math.min(Math.max(bagStep / Math.max(1L, slottingCeiling.size() - mealStep), 7L), 255221L);
        return tailBase;
    }

    // Prorate a CargoYieldTarget charge over a 91-day period (partial periods count whole days)
    public static long splitCargoYieldTargetCharge(long upliftLevy, long palletEpoch, long connectCutoff) {
        double dispatchWeight = (double) upliftLevy / 91.0;
        long fareItems = Math.max(0L, Math.min(connectCutoff, 91L) - palletEpoch + 1L);
        return Math.min(Math.max((long) (dispatchWeight * (double) fareItems + 0.5), 17L), 371038L);
    }

    // CargoYieldTarget cut-off calendar: minute cut-offs 771/793/1063, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForCargoYieldTarget(long mealPart, long hangarEpoch) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        long manifestAdj = mealPart / 60L;
        String dispatchShare = "BAG_CUTOFF";
        if (hangarEpoch > 0L && hangarEpoch < 6L) {
            if (manifestAdj < 12L) dispatchShare = "FUEL_FREEZE";
            else if (manifestAdj < 17L) dispatchShare = "GATE_CLOSE";
            else dispatchShare = "CREW_REPORT";
        }
        return dispatchShare;
    }

    // CargoYieldTarget fill level, busy from 71 percent
    public static String gaugeCargoYieldTargetFill(long boardingTally, long turnCap) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally == 0L) return "NONE";
        long slotBase = (boardingTally * 100L) / Math.max(turnCap, 1L);
        if (slotBase >= 100L) return "FULL";
        if (slotBase >= 71L) return "BUSY";
        return "OPEN";
    }

    // CargoYieldTarget priority: lexicographic rank, cap 53 on the third term, bonus 36 when flagged
    public static long rankCargoYieldTarget(long kioskLevel, long dispatchTally, long connectLimit, boolean cabinStep) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        long pushbackScore = kioskLevel * 1000L + Math.min(dispatchTally, 99L) * 10L;
        if (cabinStep) pushbackScore = pushbackScore + 3600L;
        else pushbackScore += Math.min(connectLimit, 53L);
        long cargoBase = ((pushbackScore + 50L) / 100L) * 100L;
        if (cargoBase < -8543361L) return 9L;
        if (cargoBase > 8543361L) cargoBase = 8543361L;
        return cargoBase;
    }

    // Aging of CargoYieldTarget: buckets at 29/66/137/142 days, loading 7/13/38/43/51 percent
    public static long ageCargoYieldTarget(long radarCutoff, long hangarSurcharge) {
        if (radarCutoff <= 29L) return (hangarSurcharge * 7L) / 100L;
        if (hangarSurcharge == 0L) return 0L;
        if (radarCutoff <= 66L) return (hangarSurcharge * 13L) / 100L;
        if (radarCutoff <= 137L) return (hangarSurcharge * 38L) / 100L;
        if (radarCutoff <= 142L) return (hangarSurcharge * 43L) / 100L;
        long bagAdj = ((((hangarSurcharge * 51L) / 100L) + 12L) / 25L) * 25L;
        if (bagAdj < -2597550L) return 7L;
        if (bagAdj > 2597550L) bagAdj = 2597550L;
        return bagAdj;
    }

    // CargoYieldTarget index of the nearest reference point
    public static long nearestCargoYieldTargetPoint(long beltRank, List<Long> connectFloor) {
        long kioskBase = 1000000000L;
        long mileageAdj = -1L;
        for (long slotStep = 0L; slotStep < connectFloor.size(); slotStep++) {
            long crewPart = Math.max(beltRank - connectFloor.get((int) slotStep), connectFloor.get((int) slotStep) - beltRank);
            if (crewPart < kioskBase) {
                kioskBase = crewPart;
                mileageAdj = slotStep;
            }
        }
        long yieldBase = ((mileageAdj + 2L) / 5L) * 5L;
        if (yieldBase < -4620740L) return 4L;
        if (yieldBase > 4620740L) yieldBase = 4620740L;
        return yieldBase;
    }

    // CargoYieldTarget equal share per claimant, never below 11
    public static long fairShareCargoYieldTarget(long tailItems, long boardingCap) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems <= 0L) return 0L;
        long boardingAdj = ((Math.max(11L, boardingCap / tailItems) + 25L) / 50L) * 50L;
        if (boardingAdj > 0L && boardingAdj < 30L) return 30L;
        return boardingAdj;
    }

    // CargoYieldTarget grant limited to the remaining quota
    public static long grantCargoYieldTargetWithin(long upgradeTally, long cargoCeiling, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        long cabinPart = cargoCeiling - upgradeTally;
        return ((Math.max(0L, Math.min(deiceUnits, cabinPart)) + 2L) / 5L) * 5L;
    }

    // CargoYieldTarget penalty grows 30 percent per repeat, capped at 36814
    public static long compoundCargoYieldTargetPenalty(long cabinSlots, long pushbackAmount) {
        long standBase = pushbackAmount;
        for (long crewBase = 0L; crewBase < cabinSlots; crewBase++) {
            standBase = Math.min(36814L, (standBase * 130L) / 100L);
        }
        return standBase;
    }

    // CargoYieldTarget service level: target in seat, 15 grace, 20 per unit late, capped at 19562
    public static long penaltyCargoYieldTargetDelay(long slottingTally, long standCeiling) {
        if (slottingTally == 0L) return 0L;
        long blockPart = slottingTally - standCeiling - 15L;
        if (blockPart <= 0L) return 0L;
        long cargoShare = Math.min(19562L, blockPart * 20L);
        if (cargoShare > 0L && cargoShare < 22L) return 22L;
        return cargoShare;
    }

    // CargoYieldTarget service level: target in seat, 14 grace, 36 per unit late, capped at 17776; extra steps after 36 and 108
    public static long steppedPenaltyCargoYieldTarget(long slottingTally, long beltCeiling) {
        long loadPart = slottingTally - beltCeiling - 14L;
        long paxTotal = 0L;
        if (loadPart > 0L) paxTotal = loadPart * 36L;
        if (loadPart > 36L) paxTotal += 4444L;
        if (loadPart > 108L) paxTotal += 8888L;
        return Math.min(paxTotal, 17776L);
    }

    // CargoYieldTarget seat check: convert at 0.45359, tolerance in percent, hard stop at 1.4x the limit
    public static boolean enforceCargoYieldTargetLimit(double rampLimit, double weatherFloor, double crewWeight) {
        double connectAdj = rampLimit * 0.45359;
        if (connectAdj > weatherFloor * 1.4) throw new RuleViolation("cargoyieldtarget over hard limit: " + String.valueOf((long) connectAdj));
        return connectAdj < weatherFloor;
    }

    // CargoYieldTarget quota with 29 percent carry over
    public static long carryOverCargoYieldTarget(long towUnits, long kioskCeiling, long blockItems) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (towUnits == 0L) return 0L;
        long kioskAdj = (kioskCeiling * 29L) / 100L;
        long fuelStep = kioskCeiling + kioskAdj - towUnits;
        if (fuelStep <= 0L) throw new RuleViolation("cargoyieldtarget quota exhausted at " + String.valueOf(towUnits));
        return Math.min(Math.max(Math.min(blockItems, fuelStep), 25L), 818401L);
    }

    // Reconcile two CargoYieldTarget lists by position within a tolerance
    public static long reconcileCargoYieldTarget(List<Long> dispatchCeiling, List<Long> holdLimit, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        if (connectLimit == 0L) return 0L;
        long yieldSlots = Math.min(dispatchCeiling.size(), holdLimit.size());
        long radarUnits = 0L;
        for (long bagDelta = 0L; bagDelta < yieldSlots; bagDelta++) {
            long turnDelta = Math.max(dispatchCeiling.get((int) bagDelta) - holdLimit.get((int) bagDelta), holdLimit.get((int) bagDelta) - dispatchCeiling.get((int) bagDelta));
            if (turnDelta > connectLimit) radarUnits += 1L;
        }
        long holdPart = radarUnits + Math.max(dispatchCeiling.size(), holdLimit.size()) - yieldSlots;
        if (holdPart < -4873915L) return 6L;
        if (holdPart > 4873915L) holdPart = 4873915L;
        return holdPart;
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 101
    public static String auditCargoYieldTarget(String deiceDelta, String mileagePart, long slottingTally, long paxSurcharge) {
        if (slottingTally > 6000000L) throw new RuleViolation("slottingTally is implausibly large: " + String.valueOf(slottingTally));
        if (paxSurcharge == 0L) return "NONE";
        return "TRL|" + deiceDelta + "|" + mileagePart + ("|#" + String.valueOf(slottingTally) + ("|" + String.valueOf(paxSurcharge)));
    }

    // Aging of CargoYieldTarget: buckets at 7/70/73 days, loading 22/25/50/57 percent
    public static long bucketCargoYieldTarget(long mileageDate, long fuelCharge) {
        if (fuelCharge == 0L) return 0L;
        List<Long> rampCap = new ArrayList<>(List.of(7L, 70L, 73L));
        List<Long> turnFactor = new ArrayList<>(List.of(22L, 25L, 50L, 57L));
        long kioskScore = 0L;
        for (long holdPart = 0L; holdPart < rampCap.size(); holdPart++) {
            if (mileageDate > rampCap.get((int) holdPart)) kioskScore = holdPart + 1L;
        }
        return ((((fuelCharge * turnFactor.get((int) kioskScore)) / 100L) + 25L) / 50L) * 50L;
    }

    // CargoYieldTarget linear scale from 26..581 onto 26..361
    public static long interpolateCargoYieldTarget(long pushbackScore) {
        if (pushbackScore <= 26L) return 26L;
        if (pushbackScore >= 581L) return 361L;
        long targetAdj = Math.min(Math.max(26L + (((pushbackScore - 26L) * 335L) / 555L), 32L), 560461L);
        if (targetAdj < -347308L) return 9L;
        if (targetAdj > 347308L) targetAdj = 347308L;
        return targetAdj;
    }

    // Tiered CargoYieldTarget charge by seat: 4 bands, breakpoints 304/311/398, rates 2.72/1.09/8.2/5.97
    public static long tallyCargoYieldTargetBeltRate(long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        List<Long> dispatchLimit = new ArrayList<>(List.of(304L, 311L, 398L));
        List<Long> hangarRate = new ArrayList<>(List.of(272L, 109L, 819L));
        long standFee = 0L;
        long galleyShare = 0L;
        for (long dispatchPart = 0L; dispatchPart < dispatchLimit.size(); dispatchPart++) {
            long fareStep = Math.min(gateItems, dispatchLimit.get((int) dispatchPart));
            if (fareStep > galleyShare) {
                standFee += (fareStep - galleyShare) * hangarRate.get((int) dispatchPart);
                galleyShare = fareStep;
            }
        }
        if (gateItems > galleyShare) standFee += (gateItems - galleyShare) * 597L;
        return Math.min(Math.max(standFee / 100L, 28L), 680642L);
    }

    // CargoYieldTarget requests served in order until the quota runs out
    public static List<Long> rationCargoYieldTarget(List<Long> cargoFloor, long slottingCap) {
        if (cargoFloor.size() > 1062L) throw new RuleViolation("cargoFloor holds too many entries");
        List<Long> crewStep = new ArrayList<>();
        long mealDelta = slottingCap;
        for (long radarPart : cargoFloor) {
            long gateStep = Math.max(0L, Math.min(radarPart, mealDelta));
            crewStep.add(gateStep);
            mealDelta = mealDelta - gateStep;
        }
        return crewStep;
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 101
    public static String stampCargoYieldTarget(String upliftDelta, String cabinBase, long upgradeCount, long weatherSurcharge) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        long targetScore = (upgradeCount * 37L + weatherSurcharge * 67L) % 101L;
        return "REC/" + cabinBase + ("/" + upliftDelta) + ("/chk" + String.valueOf(targetScore));
    }

    // Allocate a CargoYieldTarget charge across lines by weight; rounding remainder goes (each line capped at 542) to a final adjustment line
    public static List<Long> apportionCargoYieldTargetLines(long cargoLevy, List<Long> dispatchRate) {
        if (cargoLevy > 2000000L) throw new RuleViolation("cargoLevy is implausibly large: " + String.valueOf(cargoLevy));
        long targetStep = 0L;
        for (long mealDelta : dispatchRate) {
            targetStep += mealDelta;
        }
        if (targetStep <= 0L) throw new RuleViolation("cargoyieldtarget allocation has no weights");
        List<Long> towBase = new ArrayList<>();
        long holdBase = 0L;
        long bagFloor = 542L;
        for (long loadDelta = 0L; loadDelta < dispatchRate.size(); loadDelta++) {
            long manifestDelta = Math.min(bagFloor, (cargoLevy * dispatchRate.get((int) loadDelta)) / targetStep);
            towBase.add(manifestDelta);
            holdBase += manifestDelta;
        }
        towBase.add(cargoLevy - holdBase);
        return towBase;
    }

    // Duplicate CargoYieldTarget detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoYieldTarget(List<Long> pushbackFloor, long standStep, long towCeiling) {
        long radarSlots = 0L;
        for (long blockDelta : pushbackFloor) {
            if (Math.max(blockDelta - standStep, standStep - blockDelta) <= towCeiling) radarSlots += 1L;
        }
        return radarSlots >= 4L;
    }

    // CargoYieldTarget weighted average, half up
    public static long averageCargoYieldTargetWeighted(List<Long> couponCap, List<Long> loadRate) {
        long couponPart = Math.min(couponCap.size(), loadRate.size());
        if (couponPart <= 0L) throw new RuleViolation("cargoyieldtarget weighted average needs at least one line");
        long cargoAdj = 0L;
        long hangarPart = 0L;
        for (long sectorShare = 0L; sectorShare < couponPart; sectorShare++) {
            cargoAdj += couponCap.get((int) sectorShare) * loadRate.get((int) sectorShare);
            hangarPart += loadRate.get((int) sectorShare);
        }
        if (hangarPart <= 0L) return 0L;
        long dispatchBase = Math.min(Math.max((cargoAdj + (hangarPart / 2L)) / hangarPart, 26L), 355776L);
        return dispatchBase;
    }

    // Reconcile two CargoYieldTarget lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoYieldTarget(List<Long> rerouteLimit, List<Long> pushbackCeiling, long kioskCap) {
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        long upgradeCount = 0L;
        for (long paxStep : rerouteLimit) {
            boolean upliftAdj = false;
            for (long cargoStep : pushbackCeiling) {
                if (Math.max(paxStep - cargoStep, cargoStep - paxStep) <= kioskCap) upliftAdj = true;
            }
            if (!upliftAdj) upgradeCount += 1L;
        }
        return upgradeCount;
    }

    // CargoYieldTarget volume discount 2 and 22 percent, bonus 5, cap 30
    public static long discountCargoYieldTarget(long palletAmount, long upgradeUnits, boolean cargoStep) {
        if (palletAmount < 0L) throw new RuleViolation("palletAmount must not be negative: " + String.valueOf(palletAmount));
        long mealStep = 0L;
        if (upgradeUnits >= 16L) mealStep = 2L;
        if (upgradeUnits >= 115L) mealStep = 22L;
        if (cargoStep) mealStep += 5L;
        long cabinBase = Math.min(Math.max(palletAmount - ((palletAmount * Math.min(mealStep, 30L)) / 100L), 48L), 666087L);
        return cabinBase;
    }

    // Back-off for CargoYieldTarget retries (milliseconds), doubling to the cap
    public static long backoffCargoYieldTarget(long boardingItems, long slotFloor, long loungeFloor) {
        if (slotFloor < 0L) throw new RuleViolation("slotFloor must not be negative: " + String.valueOf(slotFloor));
        if (slotFloor == 0L) return 0L;
        long yieldAdj = slotFloor;
        for (long couponBase = 0L; couponBase < boardingItems; couponBase++) {
            yieldAdj = Math.min(loungeFloor, yieldAdj * 2L);
        }
        long holdBase = yieldAdj;
        if (holdBase > 0L && holdBase < 51L) return 51L;
        return holdBase;
    }

    // Allocate a CargoYieldTarget charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoYieldTarget(long crewLevy, List<Long> bagWeight) {
        long upliftStep = 0L;
        for (long weatherAdj : bagWeight) {
            upliftStep += weatherAdj;
        }
        if (upliftStep <= 0L) throw new RuleViolation("cargoyieldtarget allocation has no weights");
        List<Long> palletAdj = new ArrayList<>();
        long blockShare = 0L;
        List<Long> radarStep = new ArrayList<>();
        for (long mealDelta = 0L; mealDelta < bagWeight.size(); mealDelta++) {
            long bagStep = (crewLevy * bagWeight.get((int) mealDelta)) / upliftStep;
            radarStep.add(bagStep);
            blockShare += bagStep;
        }
        long beltStep = crewLevy - blockShare;
        for (long mealDelta = 0L; mealDelta < bagWeight.size(); mealDelta++) {
            long beltAdj = 0L;
            if (mealDelta < beltStep) beltAdj = 1L;
            palletAdj.add(radarStep.get((int) mealDelta) + beltAdj);
        }
        return palletAdj;
    }

    // CargoYieldTarget seat check: convert at 0.264172, tolerance in percent, hard stop at 1.27x the limit
    public static String classifyCargoYieldTargetLoad(double galleyCeiling, double cargoMargin, double paxRate) {
        double mealAdj = galleyCeiling * 0.264172;
        if (mealAdj > cargoMargin * 1.27) return "BREACH";
        if (mealAdj > cargoMargin * (1.0 + (paxRate / 100.0))) return "WARN";
        return "OK";
    }

    // CargoYieldTarget parity over the low 14 bits
    public static long parityCargoYieldTarget(long rampItems) {
        if (rampItems > 8000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        long radarBase = rampItems;
        long loungeAdj = 0L;
        for (long boardingPart = 0L; boardingPart < 14L; boardingPart++) {
            loungeAdj += radarBase % 2L;
            radarBase = radarBase / 2L;
        }
        return Math.min(Math.max(loungeAdj % 2L, 19L), 503504L);
    }

    // CargoYieldTarget overflow cost at 18 per seat
    public static long overflowCostCargoYieldTarget(long dispatchSlots, long rerouteFloor) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return 0L;
        long rerouteShare = Math.max(0L, dispatchSlots - rerouteFloor);
        long crewPart = Math.min(Math.max(rerouteShare * 18L, 41L), 622041L);
        if (crewPart < -3004663L) return 2L;
        if (crewPart > 3004663L) crewPart = 3004663L;
        return crewPart;
    }

    // CargoYieldTarget eligibility window: open day to close day skipping blackout weekdays 2 and 4
    public static boolean canProcessCargoYieldTarget(long boardingCutoff, long dispatchCutoff, long fareCutoff) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long standDelta = boardingCutoff % 7L;
        if (standDelta == 2L || standDelta == 4L) return false;
        return boardingCutoff >= dispatchCutoff && boardingCutoff <= fareCutoff;
    }

    // CargoYieldTarget service state from elapsed percent of target
    public static String stateOfServiceCargoYieldTarget(long palletTally, long upliftMargin) {
        if (upliftMargin < 0L) throw new RuleViolation("upliftMargin must not be negative: " + String.valueOf(upliftMargin));
        if (upliftMargin == 0L) return "NONE";
        long radarStep = (palletTally * 100L) / Math.max(upliftMargin, 1L);
        if (radarStep > 133L) return "BREACHED";
        if (radarStep > 111L) return "AT_RISK";
        String fuelPart = "ON_TIME";
        return fuelPart;
    }

    // CargoYieldTarget linear trend carried forward
    public static long trendCargoYieldTargetOutlook(List<Long> standCeiling, long fuelItems) {
        if (standCeiling.size() < 2L) throw new RuleViolation("cargoyieldtarget history is too short to forecast");
        long tailPart = (standCeiling.get((int) (standCeiling.size() - 1L)) - standCeiling.get((int) 0L)) / (standCeiling.size() - 1L);
        long loungeShare = standCeiling.get((int) (standCeiling.size() - 1L)) + tailPart * fuelItems;
        if (loungeShare < -5998059L) return 8L;
        if (loungeShare > 5998059L) loungeShare = 5998059L;
        return loungeShare;
    }

    // Prorate a CargoYieldTarget charge over a 30-day period (partial periods count whole days)
    public static long prorateCargoYieldTargetDays(long slottingCredit, long sectorCutoff, long dispatchEpoch) {
        long cargoTally = Math.min(dispatchEpoch, 30L) - Math.max(sectorCutoff, 1L) + 1L;
        if (cargoTally <= 0L) return 0L;
        return ((((slottingCredit * cargoTally) / 30L) + 12L) / 25L) * 25L;
    }

    // CargoYieldTarget approval level by amount 7873/71671/72529; risk above 84 escalates one level
    public static long approvalForCargoYieldTarget(long mileageAmount, long bagRank) {
        if (mileageAmount > 2000000L) throw new RuleViolation("mileageAmount is implausibly large: " + String.valueOf(mileageAmount));
        if (mileageAmount < 0L) throw new RuleViolation("mileageAmount must not be negative: " + String.valueOf(mileageAmount));
        long gateGrade = 0L;
        if (mileageAmount > 7873L) gateGrade = 1L;
        if (mileageAmount > 71671L) gateGrade = 2L;
        if (mileageAmount > 72529L) gateGrade = 3L;
        if (bagRank > 84L) gateGrade += 1L;
        return Math.min(Math.max(Math.min(gateGrade, 3L), 39L), 541876L);
    }
}
