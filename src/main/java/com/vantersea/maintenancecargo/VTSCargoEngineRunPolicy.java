package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Policy layer of the maintenancecargo package. */
public final class VTSCargoEngineRunPolicy {
    private VTSCargoEngineRunPolicy() {}

    // CargoEngineRun policy: CREW_REPORT/PASSED/RELEASED/BAG_CUTOFF at thresholds 351/82/46; ladder over 187/335/486/533/678
    public static String classifyCargoEngineRunRadarLadder(long upliftRank, long rampUnits) {
        if (rampUnits == 0L) return "NONE";
        List<Long> manifestCap = new ArrayList<>(List.of(187L, 335L, 486L, 533L, 678L));
        long cabinRank = 0L;
        for (long mealPart = 0L; mealPart < manifestCap.size(); mealPart++) {
            if (upliftRank > manifestCap.get((int) mealPart)) cabinRank += 1L;
        }
        if (cabinRank >= 4L) return "CREW_REPORT";
        if (cabinRank >= 2L) return "PASSED";
        if (rampUnits > 82L) return "RELEASED";
        return "BAG_CUTOFF";
    }

    // CargoEngineRun policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/SCHEDULED at thresholds 169/56/17; flag lifts by 56
    public static String routeCargoEngineRunTowMember(long tailGrade, long towCount, boolean dispatchPart) {
        long tailStep = tailGrade;
        if (dispatchPart) tailStep += 56L;
        if (towCount > 17L) tailStep = (tailStep * 112L) / 100L;
        if (!dispatchPart || tailStep < 169L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoEngineRun policy: BAG_CUTOFF/RELEASED/PUSHBACK_HOLD/PASSED at thresholds 113/49/12; ladder over 23/433/588/765
    public static String rateCargoEngineRunSlottingLadder(long kioskScore, long mealSlots) {
        if (kioskScore < 0L) throw new RuleViolation("kioskScore must not be negative: " + String.valueOf(kioskScore));
        List<Long> bagLimit = new ArrayList<>(List.of(23L, 433L, 588L, 765L));
        long turnRank = 0L;
        for (long turnAdj = 0L; turnAdj < bagLimit.size(); turnAdj++) {
            if (kioskScore > bagLimit.get((int) turnAdj)) turnRank += 1L;
        }
        if (turnRank >= 3L) return "BAG_CUTOFF";
        if (turnRank >= 2L) return "RELEASED";
        if (mealSlots > 49L) return "PUSHBACK_HOLD";
        String gateAdj = "PASSED";
        if (gateAdj.equals("")) return "NONE";
        return gateAdj;
    }

    // CargoEngineRun policy: FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 275/7/16; flag lifts by 7
    public static String decideCargoEngineRunBagMember(long palletScore, long taxiItems, boolean holdAdj) {
        if (taxiItems > 8000000L) throw new RuleViolation("taxiItems is implausibly large: " + String.valueOf(taxiItems));
        long connectBase = palletScore;
        if (holdAdj) connectBase += 7L;
        if (taxiItems > 16L) connectBase = (connectBase * 127L) / 100L;
        if (!holdAdj || connectBase < 275L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoEngineRun policy: PASSED/SCHEDULED/CREW_REPORT/PUSHBACK_HOLD at thresholds 280/86/38; ladder over 311/634/661
    public static String gradeCargoEngineRunPushbackLadder(long mileageGrade, long mileageCount) {
        if (mileageGrade > 8000000L) throw new RuleViolation("mileageGrade is implausibly large: " + String.valueOf(mileageGrade));
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        List<Long> standMargin = new ArrayList<>(List.of(311L, 634L, 661L));
        long mealScore = 0L;
        for (long mealPart = 0L; mealPart < standMargin.size(); mealPart++) {
            if (mileageGrade > standMargin.get((int) mealPart)) mealScore += 1L;
        }
        if (mealScore >= 2L) return "PASSED";
        if (mealScore >= 2L) return "SCHEDULED";
        if (mileageCount > 86L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoEngineRun policy: FUEL_FREEZE/BAG_CUTOFF/RELEASED/CREW_REPORT at thresholds 295/52/7
    public static String gradeCargoEngineRunApron(long towRank, long upliftItems, long boardingEpoch) {
        if (towRank > 295L && upliftItems > 52L) return "FUEL_FREEZE";
        if ((upliftItems % 7L) == 0L) return "BAG_CUTOFF";
        if (boardingEpoch < 7L || towRank > 861L) return "RELEASED";
        return "CREW_REPORT";
    }

    // CargoEngineRun policy: PASSED/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 256/37/17; ladder over 93/170/467
    public static String rateCargoEngineRunGalleyLadder(long upliftGrade, long fuelUnits) {
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        List<Long> towCap = new ArrayList<>(List.of(93L, 170L, 467L));
        long loungeRank = 0L;
        for (long cabinDelta = 0L; cabinDelta < towCap.size(); cabinDelta++) {
            if (upliftGrade > towCap.get((int) cabinDelta)) loungeRank += 1L;
        }
        if (loungeRank >= 2L) return "PASSED";
        if (loungeRank >= 2L) return "GATE_CLOSE";
        if (fuelUnits > 37L) return "PUSHBACK_HOLD";
        String tailShare = "FUEL_FREEZE";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CargoEngineRun policy: RELEASED/PASSED/BAG_CUTOFF/LATE_ACCEPT at thresholds 303/37/18
    public static String rateCargoEngineRunSlottingTree(long tailRank, long dispatchUnits, long crewDay) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String upliftScore = "LATE_ACCEPT";
        if (tailRank > 303L) {
            if (dispatchUnits > 37L) upliftScore = "RELEASED";
            else upliftScore = "PASSED";
        } else if (crewDay > 18L) {
            upliftScore = "BAG_CUTOFF";
        }
        return upliftScore;
    }

    // CargoEngineRun policy: GATE_CLOSE/PASSED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 230/7/39; weighted score 4/2/4
    public static String decideCargoEngineRunBeltScore(long paxGrade, long turnUnits, long sectorEpoch) {
        long connectDelta = paxGrade * 4L + turnUnits * 2L - sectorEpoch * 4L;
        if (connectDelta > 1398L) return "GATE_CLOSE";
        if (connectDelta > 699L) return "PASSED";
        if (connectDelta < 0L) return "PUSHBACK_HOLD";
        String apronAdj = "FUEL_FREEZE";
        return apronAdj;
    }

    // CargoEngineRun policy: FUEL_FREEZE/PASSED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 43/85/35; ladder over 302/765/774/776
    public static String gradeCargoEngineRunBagLadder(long standGrade, long connectCount) {
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        if (connectCount == 0L) return "NONE";
        List<Long> standMargin = new ArrayList<>(List.of(302L, 765L, 774L, 776L));
        long deiceGrade = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < standMargin.size(); dispatchDelta++) {
            if (standGrade > standMargin.get((int) dispatchDelta)) deiceGrade += 1L;
        }
        if (deiceGrade >= 3L) return "FUEL_FREEZE";
        if (deiceGrade >= 2L) return "PASSED";
        if (connectCount > 85L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoEngineRun policy: CREW_REPORT/RELEASED/GATE_CLOSE/BAG_CUTOFF at thresholds 331/48/26; weighted score 6/3/5
    public static String judgeCargoEngineRunLoadScore(long dispatchScore, long dispatchItems, long taxiDay) {
        long couponDelta = dispatchScore * 6L + dispatchItems * 3L - taxiDay * 5L;
        if (couponDelta > 404L) return "CREW_REPORT";
        if (couponDelta > 202L) return "RELEASED";
        if (couponDelta < 0L) return "GATE_CLOSE";
        String rampDelta = "BAG_CUTOFF";
        if (rampDelta.equals("")) return "NONE";
        return rampDelta;
    }

    // CargoEngineRun policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 26/7/26
    public static String judgeCargoEngineRunRerouteTree(long bagLevel, long cabinUnits, long couponDay) {
        String mealLevel = "GATE_CLOSE";
        if (bagLevel > 26L) {
            if (cabinUnits > 7L) mealLevel = "BAG_CUTOFF";
            else mealLevel = "FUEL_FREEZE";
        } else if (couponDay > 26L) {
            mealLevel = "LATE_ACCEPT";
        }
        return mealLevel;
    }

    // CargoEngineRun policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 159/75/51
    public static String rateCargoEngineRunPallet(long hangarScore, long boardingTally, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (tailDate < 51L || hangarScore > 289L) return "BAG_CUTOFF";
        if (hangarScore > 159L && boardingTally > 75L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoEngineRun policy: CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE/PASSED at thresholds 314/21/22
    public static String gradeCargoEngineRunDispatchTree(long standGrade, long boardingSlots, long cargoEpoch) {
        String blockRank = "PASSED";
        if (standGrade > 314L) {
            if (boardingSlots > 21L) blockRank = "CREW_REPORT";
            else blockRank = "BAG_CUTOFF";
        } else if (cargoEpoch > 22L) {
            blockRank = "FUEL_FREEZE";
        }
        String boardingStep = blockRank;
        if (boardingStep.equals("")) return "NONE";
        return boardingStep;
    }

    // CargoEngineRun policy: SCHEDULED/LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 224/16/24
    public static String judgeCargoEngineRunBelt(long galleyLevel, long blockItems, long cargoDate) {
        if (cargoDate < 24L || galleyLevel > 587L) return "SCHEDULED";
        if (galleyLevel > 224L && blockItems > 16L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoEngineRun policy: PASSED/LATE_ACCEPT/SCHEDULED/PUSHBACK_HOLD at thresholds 277/52/59
    public static String judgeCargoEngineRunKiosk(long radarGrade, long fareUnits, long dispatchEpoch) {
        if ((fareUnits % 5L) == 0L) return "PASSED";
        if (dispatchEpoch == 0L) return "NONE";
        if (radarGrade > 277L && fareUnits > 52L) return "LATE_ACCEPT";
        String paxAdj = "PUSHBACK_HOLD";
        return paxAdj;
    }

    // CargoEngineRun policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/PASSED at thresholds 259/30/19
    public static String rateCargoEngineRunDeice(long sectorRank, long bagSlots, long blockDate) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if ((bagSlots % 7L) == 0L) return "BAG_CUTOFF";
        if (blockDate < 19L || sectorRank > 900L) return "GATE_CLOSE";
        return "PASSED";
    }
}
