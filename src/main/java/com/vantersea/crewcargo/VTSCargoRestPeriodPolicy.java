package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Policy layer of the crewcargo package. */
public final class VTSCargoRestPeriodPolicy {
    private VTSCargoRestPeriodPolicy() {}

    // CargoRestPeriod policy: PUSHBACK_HOLD/BAG_CUTOFF/RUNNING/PLANNED at thresholds 83/20/52
    public static String classifyCargoRestPeriodBeltTree(long paxRank, long radarTally, long slottingCutoff) {
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        String galleyGrade = "PLANNED";
        if (paxRank > 83L) {
            if (radarTally > 20L) galleyGrade = "PUSHBACK_HOLD";
            else galleyGrade = "BAG_CUTOFF";
        } else if (slottingCutoff > 52L) {
            galleyGrade = "RUNNING";
        }
        String upgradeDelta = galleyGrade;
        return upgradeDelta;
    }

    // CargoRestPeriod policy: PLANNED/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 46/71/32
    public static String routeCargoRestPeriodUpgrade(long mileageLevel, long rerouteCount, long turnDate) {
        if (turnDate < 32L || mileageLevel > 639L) return "PLANNED";
        if (turnDate == 0L) return "NONE";
        if ((rerouteCount % 8L) == 0L) return "LATE_ACCEPT";
        if (mileageLevel > 46L && rerouteCount > 71L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoRestPeriod policy: RUNNING/CREW_REPORT/PUSHBACK_HOLD/BROKEN at thresholds 220/72/51
    public static String gradeCargoRestPeriodTowTree(long apronLevel, long holdTally, long rampCutoff) {
        if (holdTally == 0L) return "NONE";
        String paxRank = "BROKEN";
        if (apronLevel > 220L) {
            if (holdTally > 72L) paxRank = "RUNNING";
            else paxRank = "CREW_REPORT";
        } else if (rampCutoff > 51L) {
            paxRank = "PUSHBACK_HOLD";
        }
        return paxRank;
    }

    // CargoRestPeriod policy: CREW_REPORT/BROKEN/PUSHBACK_HOLD/RUNNING at thresholds 244/72/17; ladder over 197/262/397/433
    public static String decideCargoRestPeriodFuelLadder(long mileageScore, long cargoItems) {
        if (mileageScore > 6000000L) throw new RuleViolation("mileageScore is implausibly large: " + String.valueOf(mileageScore));
        List<Long> holdCeiling = new ArrayList<>(List.of(197L, 262L, 397L, 433L));
        long radarScore = 0L;
        for (long kioskPart = 0L; kioskPart < holdCeiling.size(); kioskPart++) {
            if (mileageScore > holdCeiling.get((int) kioskPart)) radarScore += 1L;
        }
        if (radarScore >= 3L) return "CREW_REPORT";
        if (radarScore >= 2L) return "BROKEN";
        if (cargoItems > 72L) return "PUSHBACK_HOLD";
        return "RUNNING";
    }

    // CargoRestPeriod policy: PUSHBACK_HOLD/LOGGED/CREW_REPORT/BAG_CUTOFF at thresholds 96/55/14
    public static String classifyCargoRestPeriodTow(long palletRank, long towCount, long bagDate) {
        if (palletRank < 0L) throw new RuleViolation("palletRank must not be negative: " + String.valueOf(palletRank));
        if (bagDate < 14L || palletRank > 388L) return "PUSHBACK_HOLD";
        if (palletRank > 96L && towCount > 55L) return "LOGGED";
        if ((towCount % 5L) == 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoRestPeriod policy: LOGGED/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 229/86/16
    public static String classifyCargoRestPeriodBelt(long boardingGrade, long sectorTally, long pushbackCutoff) {
        if (boardingGrade < 0L) throw new RuleViolation("boardingGrade must not be negative: " + String.valueOf(boardingGrade));
        if (pushbackCutoff == 0L) return "NONE";
        if (boardingGrade > 229L && sectorTally > 86L) return "LOGGED";
        if (pushbackCutoff < 16L || boardingGrade > 459L) return "PUSHBACK_HOLD";
        if ((sectorTally % 5L) == 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoRestPeriod policy: GATE_CLOSE/RUNNING/LATE_ACCEPT/BAG_CUTOFF at thresholds 217/34/49
    public static String gradeCargoRestPeriodRamp(long kioskLevel, long galleySlots, long dispatchEpoch) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (dispatchEpoch < 49L || kioskLevel > 411L) return "GATE_CLOSE";
        if (kioskLevel > 217L && galleySlots > 34L) return "RUNNING";
        return "BAG_CUTOFF";
    }

    // CargoRestPeriod policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/PLANNED at thresholds 281/55/22; weighted score 2/2/5
    public static String judgeCargoRestPeriodConnectScore(long turnGrade, long blockSlots, long mileageCutoff) {
        long blockDelta = turnGrade * 2L + blockSlots * 2L - mileageCutoff * 5L;
        if (blockDelta > 660L) return "CREW_REPORT";
        if (blockDelta > 330L) return "GATE_CLOSE";
        if (blockDelta < 0L) return "LATE_ACCEPT";
        return "PLANNED";
    }

    // CargoRestPeriod policy: LOGGED/PLANNED/RUNNING/CREW_REPORT at thresholds 200/28/35; ladder over 29/334/423/754/821
    public static String decideCargoRestPeriodRadarLadder(long deiceScore, long rerouteTally) {
        List<Long> fareCeiling = new ArrayList<>(List.of(29L, 334L, 423L, 754L, 821L));
        long tailLevel = 0L;
        for (long slotStep = 0L; slotStep < fareCeiling.size(); slotStep++) {
            if (deiceScore > fareCeiling.get((int) slotStep)) tailLevel += 1L;
        }
        if (tailLevel >= 4L) return "LOGGED";
        if (tailLevel >= 2L) return "PLANNED";
        if (rerouteTally > 28L) return "RUNNING";
        return "CREW_REPORT";
    }

    // CargoRestPeriod policy: CREW_REPORT/LATE_ACCEPT/LOGGED/BAG_CUTOFF at thresholds 267/40/54; flag lifts by 40
    public static String gradeCargoRestPeriodLoadMember(long blockGrade, long rerouteTally, boolean taxiBase) {
        if (rerouteTally == 0L) return "NONE";
        long beltShare = blockGrade;
        if (taxiBase) beltShare += 40L;
        if (rerouteTally > 54L) beltShare = (beltShare * 115L) / 100L;
        if (!taxiBase || beltShare < 267L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoRestPeriod policy: LOGGED/GATE_CLOSE/BROKEN/BAG_CUTOFF at thresholds 135/49/46
    public static String judgeCargoRestPeriodBlock(long blockLevel, long deiceCount, long towDate) {
        if (blockLevel > 135L && deiceCount > 49L) return "LOGGED";
        if ((deiceCount % 8L) == 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoRestPeriod policy: FUEL_FREEZE/BAG_CUTOFF/BROKEN/CREW_REPORT at thresholds 165/84/58; weighted score 8/6/4
    public static String gradeCargoRestPeriodLoungeScore(long mileageScore, long sectorCount, long standEpoch) {
        if (standEpoch == 0L) return "NONE";
        long deicePart = mileageScore * 8L + sectorCount * 6L - standEpoch * 4L;
        if (deicePart > 408L) return "FUEL_FREEZE";
        if (deicePart > 204L) return "BAG_CUTOFF";
        if (deicePart < 0L) return "BROKEN";
        return "CREW_REPORT";
    }

    // CargoRestPeriod policy: PLANNED/FUEL_FREEZE/CREW_REPORT/RUNNING at thresholds 194/17/49; ladder over 100/135/186/658/766
    public static String judgeCargoRestPeriodSectorLadder(long apronLevel, long fuelItems) {
        if (fuelItems > 7000000L) throw new RuleViolation("fuelItems is implausibly large: " + String.valueOf(fuelItems));
        List<Long> crewFloor = new ArrayList<>(List.of(100L, 135L, 186L, 658L, 766L));
        long hangarLevel = 0L;
        for (long fareBase = 0L; fareBase < crewFloor.size(); fareBase++) {
            if (apronLevel > crewFloor.get((int) fareBase)) hangarLevel += 1L;
        }
        if (hangarLevel >= 4L) return "PLANNED";
        if (hangarLevel >= 2L) return "FUEL_FREEZE";
        if (fuelItems > 17L) return "CREW_REPORT";
        return "RUNNING";
    }

    // CargoRestPeriod policy: LATE_ACCEPT/BAG_CUTOFF/PLANNED/LOGGED at thresholds 192/7/27; ladder over 91/308/716/774
    public static String routeCargoRestPeriodUpliftLadder(long cargoLevel, long standItems) {
        if (cargoLevel == 0L) return "NONE";
        List<Long> holdCeiling = new ArrayList<>(List.of(91L, 308L, 716L, 774L));
        long towGrade = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < holdCeiling.size(); dispatchAdj++) {
            if (cargoLevel > holdCeiling.get((int) dispatchAdj)) towGrade += 1L;
        }
        if (towGrade >= 3L) return "LATE_ACCEPT";
        if (towGrade >= 2L) return "BAG_CUTOFF";
        if (standItems > 7L) return "PLANNED";
        return "LOGGED";
    }

    // CargoRestPeriod policy: LOGGED/PUSHBACK_HOLD/FUEL_FREEZE/PLANNED at thresholds 18/50/11
    public static String judgeCargoRestPeriodDispatch(long blockGrade, long fuelItems, long sectorDate) {
        if (sectorDate < 11L || blockGrade > 737L) return "LOGGED";
        if ((fuelItems % 4L) == 0L) return "PUSHBACK_HOLD";
        if (blockGrade > 18L && fuelItems > 50L) return "FUEL_FREEZE";
        return "PLANNED";
    }

    // CargoRestPeriod policy: PLANNED/FUEL_FREEZE/BROKEN/RUNNING at thresholds 83/47/2; ladder over 301/500/517/537/708
    public static String routeCargoRestPeriodSlottingLadder(long cargoRank, long gateCount) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        List<Long> holdCeiling = new ArrayList<>(List.of(301L, 500L, 517L, 537L, 708L));
        long blockGrade = 0L;
        for (long weatherBase = 0L; weatherBase < holdCeiling.size(); weatherBase++) {
            if (cargoRank > holdCeiling.get((int) weatherBase)) blockGrade += 1L;
        }
        if (blockGrade >= 4L) return "PLANNED";
        if (blockGrade >= 2L) return "FUEL_FREEZE";
        if (gateCount > 47L) return "BROKEN";
        return "RUNNING";
    }

    // CargoRestPeriod policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE at thresholds 236/64/59
    public static String gradeCargoRestPeriodDeiceTree(long palletGrade, long upgradeItems, long upliftDate) {
        String crewRank = "GATE_CLOSE";
        if (palletGrade > 236L) {
            if (upgradeItems > 64L) crewRank = "PUSHBACK_HOLD";
            else crewRank = "FUEL_FREEZE";
        } else if (upliftDate > 59L) {
            crewRank = "BAG_CUTOFF";
        }
        return crewRank;
    }
}
