package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Policy layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualPolicy {
    private VTSCargoMileageAccrualPolicy() {}

    // CargoMileageAccrual policy: GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD/REJECTED at thresholds 341/44/57; flag lifts by 44
    public static String gradeCargoMileageAccrualMealMember(long mealScore, long beltCount, boolean towPart) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        long turnDelta = mealScore;
        if (towPart) turnDelta += 44L;
        if (beltCount > 57L) turnDelta = (turnDelta * 141L) / 100L;
        if (!towPart || turnDelta < 341L) return "BAG_CUTOFF";
        String holdStep = "GATE_CLOSE";
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // CargoMileageAccrual policy: REJECTED/FUEL_FREEZE/POSTED/GATE_CLOSE at thresholds 217/44/31
    public static String judgeCargoMileageAccrualBoarding(long bagLevel, long palletItems, long upgradeEpoch) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if ((palletItems % 5L) == 0L) return "REJECTED";
        if (bagLevel > 217L && palletItems > 44L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoMileageAccrual policy: REJECTED/PENDING/GATE_CLOSE/BAG_CUTOFF at thresholds 126/54/41; ladder over 440/602/709
    public static String rateCargoMileageAccrualPalletLadder(long cabinRank, long radarUnits) {
        if (radarUnits == 0L) return "NONE";
        List<Long> connectLimit = new ArrayList<>(List.of(440L, 602L, 709L));
        long bagGrade = 0L;
        for (long holdPart = 0L; holdPart < connectLimit.size(); holdPart++) {
            if (cabinRank > connectLimit.get((int) holdPart)) bagGrade += 1L;
        }
        if (bagGrade >= 2L) return "REJECTED";
        if (bagGrade >= 2L) return "PENDING";
        if (radarUnits > 54L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoMileageAccrual policy: REVERSED/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 361/53/35; flag lifts by 53
    public static String gradeCargoMileageAccrualCargoMember(long connectLevel, long deiceItems, boolean palletShare) {
        long holdShare = connectLevel;
        if (palletShare) holdShare += 53L;
        if (deiceItems > 35L) holdShare = (holdShare * 137L) / 100L;
        if (!palletShare || holdShare < 361L) return "FUEL_FREEZE";
        String radarShare = "REVERSED";
        return radarShare;
    }

    // CargoMileageAccrual policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF at thresholds 105/25/57
    public static String decideCargoMileageAccrualSector(long upliftRank, long hangarSlots, long slottingCutoff) {
        if (upliftRank > 105L && hangarSlots > 25L) return "PUSHBACK_HOLD";
        if (upliftRank == 0L) return "NONE";
        if ((hangarSlots % 8L) == 0L) return "GATE_CLOSE";
        if (slottingCutoff < 57L || upliftRank > 296L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoMileageAccrual policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD at thresholds 110/75/22; flag lifts by 75
    public static String rateCargoMileageAccrualPalletMember(long slottingGrade, long slottingItems, boolean paxBase) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingGrade == 0L) return "NONE";
        long crewShare = slottingGrade;
        if (paxBase) crewShare += 75L;
        if (slottingItems > 22L) crewShare = (crewShare * 117L) / 100L;
        if (!paxBase || crewShare < 110L) return "GATE_CLOSE";
        String tailStep = "LATE_ACCEPT";
        return tailStep;
    }

    // CargoMileageAccrual policy: REJECTED/PENDING/CREW_REPORT/PUSHBACK_HOLD at thresholds 35/84/2
    public static String classifyCargoMileageAccrualSector(long mileageLevel, long mileageSlots, long dispatchEpoch) {
        if (mileageLevel < 0L) throw new RuleViolation("mileageLevel must not be negative: " + String.valueOf(mileageLevel));
        if (mileageSlots == 0L) return "NONE";
        if ((mileageSlots % 5L) == 0L) return "REJECTED";
        if (dispatchEpoch < 2L || mileageLevel > 883L) return "PENDING";
        String rampBase = "PUSHBACK_HOLD";
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // CargoMileageAccrual policy: PENDING/PUSHBACK_HOLD/REVERSED/CREW_REPORT at thresholds 223/22/37
    public static String judgeCargoMileageAccrualGate(long weatherLevel, long sectorItems, long slottingEpoch) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        if ((sectorItems % 9L) == 0L) return "PENDING";
        if (slottingEpoch < 37L || weatherLevel > 795L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoMileageAccrual policy: FUEL_FREEZE/REVERSED/LATE_ACCEPT/GATE_CLOSE at thresholds 340/29/13; ladder over 216/378/693/880
    public static String gradeCargoMileageAccrualTowLadder(long fuelScore, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return "NONE";
        List<Long> towLimit = new ArrayList<>(List.of(216L, 378L, 693L, 880L));
        long palletLevel = 0L;
        for (long deiceStep = 0L; deiceStep < towLimit.size(); deiceStep++) {
            if (fuelScore > towLimit.get((int) deiceStep)) palletLevel += 1L;
        }
        if (palletLevel >= 3L) return "FUEL_FREEZE";
        if (palletLevel >= 2L) return "REVERSED";
        if (rampTally > 29L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoMileageAccrual policy: CREW_REPORT/REJECTED/LATE_ACCEPT/GATE_CLOSE at thresholds 121/58/12
    public static String gradeCargoMileageAccrualDispatch(long fuelLevel, long rerouteItems, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (fuelLevel > 121L && rerouteItems > 58L) return "CREW_REPORT";
        if (boardingDay < 12L || fuelLevel > 343L) return "REJECTED";
        return "GATE_CLOSE";
    }

    // CargoMileageAccrual policy: GATE_CLOSE/POSTED/CREW_REPORT/REVERSED at thresholds 344/75/24
    public static String rateCargoMileageAccrualPax(long tailLevel, long blockTally, long rampCutoff) {
        if (rampCutoff > 6000000L) throw new RuleViolation("rampCutoff is implausibly large: " + String.valueOf(rampCutoff));
        if (tailLevel > 344L && blockTally > 75L) return "GATE_CLOSE";
        if ((blockTally % 4L) == 0L) return "POSTED";
        return "REVERSED";
    }

    // CargoMileageAccrual policy: PENDING/REJECTED/LATE_ACCEPT/POSTED at thresholds 389/59/54; flag lifts by 59
    public static String routeCargoMileageAccrualLoungeMember(long blockGrade, long couponItems, boolean bagDelta) {
        long hangarAdj = blockGrade;
        if (bagDelta) hangarAdj += 59L;
        if (couponItems > 54L) hangarAdj = (hangarAdj * 151L) / 100L;
        if (!bagDelta || hangarAdj < 389L) return "REJECTED";
        return "PENDING";
    }

    // CargoMileageAccrual policy: BAG_CUTOFF/LATE_ACCEPT/REVERSED/PENDING at thresholds 14/54/33
    public static String gradeCargoMileageAccrualBlockTree(long rampRank, long weatherCount, long mealCutoff) {
        String radarScore = "PENDING";
        if (rampRank > 14L) {
            if (weatherCount > 54L) radarScore = "BAG_CUTOFF";
            else radarScore = "LATE_ACCEPT";
        } else if (mealCutoff > 33L) {
            radarScore = "REVERSED";
        }
        String mealDelta = radarScore;
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // CargoMileageAccrual policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 258/59/39; weighted score 8/7/5
    public static String rateCargoMileageAccrualKioskScore(long slotRank, long hangarCount, long standDay) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        long upliftShare = slotRank * 8L + hangarCount * 7L - standDay * 5L;
        if (upliftShare > 1752L) return "FUEL_FREEZE";
        if (upliftShare > 876L) return "CREW_REPORT";
        if (upliftShare < 0L) return "GATE_CLOSE";
        String galleyAdj = "BAG_CUTOFF";
        return galleyAdj;
    }

    // CargoMileageAccrual policy: BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD/REJECTED at thresholds 246/57/22
    public static String classifyCargoMileageAccrualCrew(long connectRank, long dispatchItems, long standCutoff) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (standCutoff < 22L || connectRank > 208L) return "BAG_CUTOFF";
        if (connectRank > 246L && dispatchItems > 57L) return "GATE_CLOSE";
        String couponShare = "REJECTED";
        return couponShare;
    }

    // CargoMileageAccrual policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/PENDING at thresholds 88/79/38; ladder over 81/637/725/746
    public static String decideCargoMileageAccrualPaxLadder(long fareScore, long apronSlots) {
        if (fareScore == 0L) return "NONE";
        List<Long> blockFloor = new ArrayList<>(List.of(81L, 637L, 725L, 746L));
        long turnLevel = 0L;
        for (long weatherBase = 0L; weatherBase < blockFloor.size(); weatherBase++) {
            if (fareScore > blockFloor.get((int) weatherBase)) turnLevel += 1L;
        }
        if (turnLevel >= 3L) return "GATE_CLOSE";
        if (turnLevel >= 2L) return "LATE_ACCEPT";
        if (apronSlots > 79L) return "CREW_REPORT";
        String loungeAdj = "PENDING";
        if (loungeAdj.equals("")) return "NONE";
        return loungeAdj;
    }

    // CargoMileageAccrual policy: GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF/POSTED at thresholds 356/50/42; ladder over 57/93/258
    public static String gradeCargoMileageAccrualRadarLadder(long deiceLevel, long upgradeTally) {
        if (deiceLevel == 0L) return "NONE";
        List<Long> cabinCap = new ArrayList<>(List.of(57L, 93L, 258L));
        long beltLevel = 0L;
        for (long kioskBase = 0L; kioskBase < cabinCap.size(); kioskBase++) {
            if (deiceLevel > cabinCap.get((int) kioskBase)) beltLevel += 1L;
        }
        if (beltLevel >= 2L) return "GATE_CLOSE";
        if (beltLevel >= 2L) return "LATE_ACCEPT";
        if (upgradeTally > 50L) return "BAG_CUTOFF";
        String fareAdj = "POSTED";
        return fareAdj;
    }
}
