package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Policy layer of the maintenancecharter package. */
public final class VTSCharterEngineRunPolicy {
    private VTSCharterEngineRunPolicy() {}

    // CharterEngineRun policy: PASSED/PUSHBACK_HOLD/SCHEDULED/GATE_CLOSE at thresholds 74/60/51; flag lifts by 60
    public static String classifyCharterEngineRunBeltMember(long manifestScore, long cabinCount, boolean palletBase) {
        long hangarDelta = manifestScore;
        if (palletBase) hangarDelta += 60L;
        if (cabinCount > 51L) hangarDelta = (hangarDelta * 119L) / 100L;
        if (!palletBase || hangarDelta < 74L) return "PUSHBACK_HOLD";
        String turnStep = "PASSED";
        return turnStep;
    }

    // CharterEngineRun policy: FAILED/SCHEDULED/PASSED/PUSHBACK_HOLD at thresholds 329/58/32
    public static String judgeCharterEngineRunDeiceTree(long cargoLevel, long mealSlots, long connectDay) {
        if (mealSlots == 0L) return "NONE";
        String deiceRank = "PUSHBACK_HOLD";
        if (cargoLevel > 329L) {
            if (mealSlots > 58L) deiceRank = "FAILED";
            else deiceRank = "SCHEDULED";
        } else if (connectDay > 32L) {
            deiceRank = "PASSED";
        }
        return deiceRank;
    }

    // CharterEngineRun policy: SCHEDULED/RELEASED/FAILED/PASSED at thresholds 169/49/2
    public static String judgeCharterEngineRunStandTree(long upliftLevel, long weatherItems, long couponDay) {
        String gateScore = "PASSED";
        if (upliftLevel > 169L) {
            if (weatherItems > 49L) gateScore = "SCHEDULED";
            else gateScore = "RELEASED";
        } else if (couponDay > 2L) {
            gateScore = "FAILED";
        }
        return gateScore;
    }

    // CharterEngineRun policy: CREW_REPORT/FAILED/LATE_ACCEPT/RELEASED at thresholds 127/81/32; weighted score 2/5/5
    public static String rateCharterEngineRunLoungeScore(long towLevel, long standSlots, long beltDate) {
        if (beltDate == 0L) return "NONE";
        long beltPart = towLevel * 2L + standSlots * 5L - beltDate * 5L;
        if (beltPart > 1024L) return "CREW_REPORT";
        if (beltPart > 512L) return "FAILED";
        if (beltPart < 0L) return "LATE_ACCEPT";
        String turnPart = "RELEASED";
        return turnPart;
    }

    // CharterEngineRun policy: PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE at thresholds 93/86/28
    public static String routeCharterEngineRunCargoTree(long rerouteLevel, long slottingCount, long slottingDay) {
        if (slottingDay == 0L) return "NONE";
        String fuelScore = "GATE_CLOSE";
        if (rerouteLevel > 93L) {
            if (slottingCount > 86L) fuelScore = "PUSHBACK_HOLD";
            else fuelScore = "LATE_ACCEPT";
        } else if (slottingDay > 28L) {
            fuelScore = "BAG_CUTOFF";
        }
        String couponBase = fuelScore;
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // CharterEngineRun policy: RELEASED/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 69/31/32
    public static String rateCharterEngineRunGate(long paxGrade, long turnCount, long blockEpoch) {
        if (blockEpoch > 2000000L) throw new RuleViolation("blockEpoch is implausibly large: " + String.valueOf(blockEpoch));
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        if ((turnCount % 8L) == 0L) return "RELEASED";
        if (blockEpoch < 32L || paxGrade > 682L) return "FUEL_FREEZE";
        if (paxGrade > 69L && turnCount > 31L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterEngineRun policy: RELEASED/LATE_ACCEPT/FAILED/GATE_CLOSE at thresholds 379/23/43; flag lifts by 23
    public static String decideCharterEngineRunSlotMember(long weatherLevel, long pushbackItems, boolean bagDelta) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        long tailAdj = weatherLevel;
        if (bagDelta) tailAdj += 23L;
        if (pushbackItems > 43L) tailAdj = (tailAdj * 107L) / 100L;
        if (!bagDelta || tailAdj < 379L) return "LATE_ACCEPT";
        return "RELEASED";
    }

    // CharterEngineRun policy: FUEL_FREEZE/FAILED/LATE_ACCEPT/SCHEDULED at thresholds 19/73/36; ladder over 59/232/843
    public static String decideCharterEngineRunPalletLadder(long galleyRank, long rerouteSlots) {
        if (galleyRank < 0L) throw new RuleViolation("galleyRank must not be negative: " + String.valueOf(galleyRank));
        if (galleyRank == 0L) return "NONE";
        List<Long> cabinFloor = new ArrayList<>(List.of(59L, 232L, 843L));
        long slottingLevel = 0L;
        for (long apronShare = 0L; apronShare < cabinFloor.size(); apronShare++) {
            if (galleyRank > cabinFloor.get((int) apronShare)) slottingLevel += 1L;
        }
        if (slottingLevel >= 2L) return "FUEL_FREEZE";
        if (slottingLevel >= 2L) return "FAILED";
        if (rerouteSlots > 73L) return "LATE_ACCEPT";
        return "SCHEDULED";
    }

    // CharterEngineRun policy: BAG_CUTOFF/FAILED/GATE_CLOSE/CREW_REPORT at thresholds 319/87/15; flag lifts by 87
    public static String decideCharterEngineRunStandMember(long fareRank, long gateTally, boolean dispatchAdj) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        long galleyDelta = fareRank;
        if (dispatchAdj) galleyDelta += 87L;
        if (gateTally > 15L) galleyDelta = (galleyDelta * 149L) / 100L;
        if (!dispatchAdj || galleyDelta < 319L) return "FAILED";
        return "BAG_CUTOFF";
    }

    // CharterEngineRun policy: RELEASED/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 352/69/58
    public static String routeCharterEngineRunPushbackTree(long palletRank, long fuelSlots, long loadCutoff) {
        if (fuelSlots == 0L) return "NONE";
        String paxGrade = "PUSHBACK_HOLD";
        if (palletRank > 352L) {
            if (fuelSlots > 69L) paxGrade = "RELEASED";
            else paxGrade = "LATE_ACCEPT";
        } else if (loadCutoff > 58L) {
            paxGrade = "GATE_CLOSE";
        }
        String taxiPart = paxGrade;
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CharterEngineRun policy: GATE_CLOSE/PUSHBACK_HOLD/FAILED/FUEL_FREEZE at thresholds 292/9/3; ladder over 242/336/814/835/885
    public static String gradeCharterEngineRunRampLadder(long bagGrade, long paxItems) {
        if (bagGrade > 5000000L) throw new RuleViolation("bagGrade is implausibly large: " + String.valueOf(bagGrade));
        List<Long> galleyCap = new ArrayList<>(List.of(242L, 336L, 814L, 835L, 885L));
        long dispatchScore = 0L;
        for (long standPart = 0L; standPart < galleyCap.size(); standPart++) {
            if (bagGrade > galleyCap.get((int) standPart)) dispatchScore += 1L;
        }
        if (dispatchScore >= 4L) return "GATE_CLOSE";
        if (dispatchScore >= 2L) return "PUSHBACK_HOLD";
        if (paxItems > 9L) return "FAILED";
        return "FUEL_FREEZE";
    }

    // CharterEngineRun policy: BAG_CUTOFF/SCHEDULED/LATE_ACCEPT/PASSED at thresholds 10/90/32; ladder over 147/533/655
    public static String judgeCharterEngineRunTurnLadder(long blockRank, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        List<Long> taxiCeiling = new ArrayList<>(List.of(147L, 533L, 655L));
        long manifestLevel = 0L;
        for (long mealStep = 0L; mealStep < taxiCeiling.size(); mealStep++) {
            if (blockRank > taxiCeiling.get((int) mealStep)) manifestLevel += 1L;
        }
        if (manifestLevel >= 2L) return "BAG_CUTOFF";
        if (manifestLevel >= 2L) return "SCHEDULED";
        if (slottingTally > 90L) return "LATE_ACCEPT";
        String blockStep = "PASSED";
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // CharterEngineRun policy: PASSED/GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT at thresholds 109/52/19
    public static String gradeCharterEngineRunDispatchTree(long hangarGrade, long rampUnits, long gateDay) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        String tailRank = "CREW_REPORT";
        if (hangarGrade > 109L) {
            if (rampUnits > 52L) tailRank = "PASSED";
            else tailRank = "GATE_CLOSE";
        } else if (gateDay > 19L) {
            tailRank = "PUSHBACK_HOLD";
        }
        String loungePart = tailRank;
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // CharterEngineRun policy: FUEL_FREEZE/FAILED/PUSHBACK_HOLD/SCHEDULED at thresholds 118/9/44
    public static String decideCharterEngineRunSlot(long mealRank, long boardingTally, long deiceCutoff) {
        if (deiceCutoff < 44L || mealRank > 859L) return "FUEL_FREEZE";
        if (deiceCutoff == 0L) return "NONE";
        if ((boardingTally % 5L) == 0L) return "FAILED";
        return "SCHEDULED";
    }

    // CharterEngineRun policy: PUSHBACK_HOLD/SCHEDULED/FAILED/LATE_ACCEPT at thresholds 29/69/54; ladder over 202/719/766/892
    public static String classifyCharterEngineRunTurnLadder(long mealGrade, long mealCount) {
        List<Long> gateCeiling = new ArrayList<>(List.of(202L, 719L, 766L, 892L));
        long fareRank = 0L;
        for (long connectShare = 0L; connectShare < gateCeiling.size(); connectShare++) {
            if (mealGrade > gateCeiling.get((int) connectShare)) fareRank += 1L;
        }
        if (fareRank >= 3L) return "PUSHBACK_HOLD";
        if (fareRank >= 2L) return "SCHEDULED";
        if (mealCount > 69L) return "FAILED";
        String rerouteDelta = "LATE_ACCEPT";
        if (rerouteDelta.equals("")) return "NONE";
        return rerouteDelta;
    }

    // CharterEngineRun policy: FAILED/SCHEDULED/FUEL_FREEZE/BAG_CUTOFF at thresholds 330/6/3; ladder over 279/333/604/780
    public static String routeCharterEngineRunDispatchLadder(long boardingRank, long boardingItems) {
        if (boardingRank < 0L) throw new RuleViolation("boardingRank must not be negative: " + String.valueOf(boardingRank));
        if (boardingRank == 0L) return "NONE";
        List<Long> taxiCap = new ArrayList<>(List.of(279L, 333L, 604L, 780L));
        long couponRank = 0L;
        for (long manifestAdj = 0L; manifestAdj < taxiCap.size(); manifestAdj++) {
            if (boardingRank > taxiCap.get((int) manifestAdj)) couponRank += 1L;
        }
        if (couponRank >= 3L) return "FAILED";
        if (couponRank >= 2L) return "SCHEDULED";
        if (boardingItems > 6L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterEngineRun policy: BAG_CUTOFF/RELEASED/FAILED/FUEL_FREEZE at thresholds 246/48/58
    public static String routeCharterEngineRunTurn(long slotLevel, long connectTally, long gateEpoch) {
        if (slotLevel > 246L && connectTally > 48L) return "BAG_CUTOFF";
        if (connectTally == 0L) return "NONE";
        if (gateEpoch < 58L || slotLevel > 379L) return "RELEASED";
        String dispatchAdj = "FUEL_FREEZE";
        return dispatchAdj;
    }
}
