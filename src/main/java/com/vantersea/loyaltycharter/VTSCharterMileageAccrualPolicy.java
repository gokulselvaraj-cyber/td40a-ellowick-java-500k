package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Policy layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualPolicy {
    private VTSCharterMileageAccrualPolicy() {}

    // CharterMileageAccrual policy: REVERSED/POSTED/GATE_CLOSE/BAG_CUTOFF at thresholds 349/49/35; flag lifts by 49
    public static String classifyCharterMileageAccrualGateMember(long deiceRank, long loadTally, boolean manifestStep) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (deiceRank == 0L) return "NONE";
        long gateAdj = deiceRank;
        if (manifestStep) gateAdj += 49L;
        if (loadTally > 35L) gateAdj = (gateAdj * 131L) / 100L;
        if (!manifestStep || gateAdj < 349L) return "POSTED";
        String fareDelta = "REVERSED";
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // CharterMileageAccrual policy: POSTED/GATE_CLOSE/PENDING/FUEL_FREEZE at thresholds 119/31/36; ladder over 192/726/886
    public static String routeCharterMileageAccrualConnectLadder(long apronLevel, long fuelSlots) {
        List<Long> dispatchCap = new ArrayList<>(List.of(192L, 726L, 886L));
        long loungeLevel = 0L;
        for (long weatherStep = 0L; weatherStep < dispatchCap.size(); weatherStep++) {
            if (apronLevel > dispatchCap.get((int) weatherStep)) loungeLevel += 1L;
        }
        if (loungeLevel >= 2L) return "POSTED";
        if (loungeLevel >= 2L) return "GATE_CLOSE";
        if (fuelSlots > 31L) return "PENDING";
        return "FUEL_FREEZE";
    }

    // CharterMileageAccrual policy: FUEL_FREEZE/REVERSED/BAG_CUTOFF/REJECTED at thresholds 244/70/16; weighted score 6/1/2
    public static String decideCharterMileageAccrualStandScore(long mealScore, long boardingUnits, long upliftDate) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (mealScore == 0L) return "NONE";
        long mealStep = mealScore * 6L + boardingUnits * 1L - upliftDate * 2L;
        if (mealStep > 1734L) return "FUEL_FREEZE";
        if (mealStep > 867L) return "REVERSED";
        if (mealStep < 0L) return "BAG_CUTOFF";
        return "REJECTED";
    }

    // CharterMileageAccrual policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 155/75/10; weighted score 3/1/3
    public static String judgeCharterMileageAccrualBlockScore(long upliftScore, long upgradeSlots, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (upgradeSlots == 0L) return "NONE";
        long taxiPart = upliftScore * 3L + upgradeSlots * 1L - boardingDay * 3L;
        if (taxiPart > 1594L) return "FUEL_FREEZE";
        if (taxiPart > 797L) return "GATE_CLOSE";
        if (taxiPart < 0L) return "LATE_ACCEPT";
        String sectorStep = "BAG_CUTOFF";
        if (sectorStep.equals("")) return "NONE";
        return sectorStep;
    }

    // CharterMileageAccrual policy: REVERSED/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 200/19/5
    public static String decideCharterMileageAccrualSlot(long crewRank, long couponSlots, long sectorCutoff) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        if ((couponSlots % 3L) == 0L) return "REVERSED";
        if (sectorCutoff < 5L || crewRank > 319L) return "BAG_CUTOFF";
        String pushbackShare = "GATE_CLOSE";
        return pushbackShare;
    }

    // CharterMileageAccrual policy: POSTED/BAG_CUTOFF/PENDING/LATE_ACCEPT at thresholds 65/86/43; flag lifts by 86
    public static String judgeCharterMileageAccrualBeltMember(long deiceScore, long taxiCount, boolean galleyPart) {
        if (taxiCount > 9000000L) throw new RuleViolation("taxiCount is implausibly large: " + String.valueOf(taxiCount));
        long fuelStep = deiceScore;
        if (galleyPart) fuelStep += 86L;
        if (taxiCount > 43L) fuelStep = (fuelStep * 124L) / 100L;
        if (!galleyPart || fuelStep < 65L) return "BAG_CUTOFF";
        return "POSTED";
    }

    // CharterMileageAccrual policy: CREW_REPORT/BAG_CUTOFF/REJECTED/FUEL_FREEZE at thresholds 79/62/37; flag lifts by 62
    public static String routeCharterMileageAccrualBeltMember(long sectorLevel, long beltSlots, boolean mealBase) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        long slottingDelta = sectorLevel;
        if (mealBase) slottingDelta += 62L;
        if (beltSlots > 37L) slottingDelta = (slottingDelta * 131L) / 100L;
        if (!mealBase || slottingDelta < 79L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterMileageAccrual policy: LATE_ACCEPT/GATE_CLOSE/REVERSED/REJECTED at thresholds 168/79/31; weighted score 9/6/5
    public static String classifyCharterMileageAccrualTowScore(long galleyLevel, long connectTally, long fareDay) {
        long slottingPart = galleyLevel * 9L + connectTally * 6L - fareDay * 5L;
        if (slottingPart > 1570L) return "LATE_ACCEPT";
        if (slottingPart > 785L) return "GATE_CLOSE";
        if (slottingPart < 0L) return "REVERSED";
        String crewStep = "REJECTED";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CharterMileageAccrual policy: FUEL_FREEZE/PENDING/REJECTED/CREW_REPORT at thresholds 341/83/35
    public static String classifyCharterMileageAccrualTurnTree(long beltScore, long mileageItems, long kioskDay) {
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        String radarGrade = "CREW_REPORT";
        if (beltScore > 341L) {
            if (mileageItems > 83L) radarGrade = "FUEL_FREEZE";
            else radarGrade = "PENDING";
        } else if (kioskDay > 35L) {
            radarGrade = "REJECTED";
        }
        return radarGrade;
    }

    // CharterMileageAccrual policy: REJECTED/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 12/34/19; weighted score 8/7/2
    public static String rateCharterMileageAccrualBoardingScore(long cabinGrade, long dispatchItems, long cabinDate) {
        long paxAdj = cabinGrade * 8L + dispatchItems * 7L - cabinDate * 2L;
        if (paxAdj > 1552L) return "REJECTED";
        if (paxAdj > 776L) return "LATE_ACCEPT";
        if (paxAdj < 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterMileageAccrual policy: PENDING/FUEL_FREEZE/PUSHBACK_HOLD/REVERSED at thresholds 47/19/18
    public static String classifyCharterMileageAccrualCrew(long standLevel, long cabinUnits, long blockEpoch) {
        if (standLevel > 47L && cabinUnits > 19L) return "PENDING";
        if (blockEpoch < 18L || standLevel > 279L) return "FUEL_FREEZE";
        return "REVERSED";
    }

    // CharterMileageAccrual policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 19/84/58
    public static String decideCharterMileageAccrualConnect(long pushbackScore, long boardingTally, long bagDate) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        if (bagDate < 58L || pushbackScore > 235L) return "LATE_ACCEPT";
        if (pushbackScore > 19L && boardingTally > 84L) return "GATE_CLOSE";
        if ((boardingTally % 5L) == 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterMileageAccrual policy: PENDING/PUSHBACK_HOLD/REVERSED/GATE_CLOSE at thresholds 237/26/6; ladder over 379/568/594/856
    public static String decideCharterMileageAccrualSlottingLadder(long mealGrade, long hangarSlots) {
        if (hangarSlots == 0L) return "NONE";
        List<Long> couponLimit = new ArrayList<>(List.of(379L, 568L, 594L, 856L));
        long connectScore = 0L;
        for (long manifestDelta = 0L; manifestDelta < couponLimit.size(); manifestDelta++) {
            if (mealGrade > couponLimit.get((int) manifestDelta)) connectScore += 1L;
        }
        if (connectScore >= 3L) return "PENDING";
        if (connectScore >= 2L) return "PUSHBACK_HOLD";
        if (hangarSlots > 26L) return "REVERSED";
        String taxiShare = "GATE_CLOSE";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CharterMileageAccrual policy: POSTED/REVERSED/CREW_REPORT/PUSHBACK_HOLD at thresholds 361/26/51; ladder over 105/231/469
    public static String judgeCharterMileageAccrualGalleyLadder(long radarGrade, long kioskCount) {
        List<Long> dispatchLimit = new ArrayList<>(List.of(105L, 231L, 469L));
        long turnLevel = 0L;
        for (long fareShare = 0L; fareShare < dispatchLimit.size(); fareShare++) {
            if (radarGrade > dispatchLimit.get((int) fareShare)) turnLevel += 1L;
        }
        if (turnLevel >= 2L) return "POSTED";
        if (turnLevel >= 2L) return "REVERSED";
        if (kioskCount > 26L) return "CREW_REPORT";
        String connectAdj = "PUSHBACK_HOLD";
        return connectAdj;
    }

    // CharterMileageAccrual policy: PENDING/BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 167/52/46
    public static String classifyCharterMileageAccrualDispatch(long sectorLevel, long blockTally, long manifestEpoch) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        if ((blockTally % 6L) == 0L) return "PENDING";
        if (manifestEpoch < 46L || sectorLevel > 875L) return "BAG_CUTOFF";
        if (sectorLevel > 167L && blockTally > 52L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterMileageAccrual policy: BAG_CUTOFF/PUSHBACK_HOLD/REVERSED/POSTED at thresholds 268/15/12
    public static String rateCharterMileageAccrualHoldTree(long fuelGrade, long loadItems, long couponDate) {
        String couponLevel = "POSTED";
        if (fuelGrade > 268L) {
            if (loadItems > 15L) couponLevel = "BAG_CUTOFF";
            else couponLevel = "PUSHBACK_HOLD";
        } else if (couponDate > 12L) {
            couponLevel = "REVERSED";
        }
        return couponLevel;
    }

    // CharterMileageAccrual policy: PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF/REVERSED at thresholds 340/43/18
    public static String judgeCharterMileageAccrualBagTree(long holdRank, long boardingTally, long dispatchDay) {
        String tailRank = "REVERSED";
        if (holdRank > 340L) {
            if (boardingTally > 43L) tailRank = "PUSHBACK_HOLD";
            else tailRank = "CREW_REPORT";
        } else if (dispatchDay > 18L) {
            tailRank = "BAG_CUTOFF";
        }
        return tailRank;
    }
}
