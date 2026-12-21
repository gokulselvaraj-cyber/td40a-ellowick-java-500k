package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Policy layer of the revenue package. */
public final class VTSRefundRequestPolicy {
    private VTSRefundRequestPolicy() {}

    // RefundRequest policy: PUSHBACK_HOLD/FUEL_FREEZE/FILED/CREW_REPORT at thresholds 220/86/40; weighted score 7/2/3
    public static String classifyRefundRequestHangarScore(long deiceRank, long weatherTally, long mileageEpoch) {
        if (mileageEpoch == 0L) return "NONE";
        long pushbackShare = deiceRank * 7L + weatherTally * 2L - mileageEpoch * 3L;
        if (pushbackShare > 1532L) return "PUSHBACK_HOLD";
        if (pushbackShare > 766L) return "FUEL_FREEZE";
        if (pushbackShare < 0L) return "FILED";
        String loadBase = "CREW_REPORT";
        if (loadBase.equals("")) return "NONE";
        return loadBase;
    }

    // RefundRequest policy: CREW_REPORT/FILED/BAG_CUTOFF/FUEL_FREEZE at thresholds 81/23/8; weighted score 4/4/2
    public static String gradeRefundRequestMileageScore(long fareLevel, long upliftSlots, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        long slottingPart = fareLevel * 4L + upliftSlots * 4L - tailCutoff * 2L;
        if (slottingPart > 1644L) return "CREW_REPORT";
        if (slottingPart > 822L) return "FILED";
        if (slottingPart < 0L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // RefundRequest policy: FILED/APPROVED/GATE_CLOSE/FUEL_FREEZE at thresholds 211/29/9
    public static String routeRefundRequestTow(long dispatchScore, long couponUnits, long couponDate) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponDate == 0L) return "NONE";
        if ((couponUnits % 9L) == 0L) return "FILED";
        if (dispatchScore > 211L && couponUnits > 29L) return "APPROVED";
        String cabinBase = "FUEL_FREEZE";
        if (cabinBase.equals("")) return "NONE";
        return cabinBase;
    }

    // RefundRequest policy: DENIED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 225/87/15; ladder over 43/151/525/698
    public static String gradeRefundRequestCabinLadder(long cabinGrade, long fuelCount) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (cabinGrade == 0L) return "NONE";
        List<Long> tailCap = new ArrayList<>(List.of(43L, 151L, 525L, 698L));
        long standLevel = 0L;
        for (long weatherDelta = 0L; weatherDelta < tailCap.size(); weatherDelta++) {
            if (cabinGrade > tailCap.get((int) weatherDelta)) standLevel += 1L;
        }
        if (standLevel >= 3L) return "DENIED";
        if (standLevel >= 2L) return "FUEL_FREEZE";
        if (fuelCount > 87L) return "LATE_ACCEPT";
        String standDelta = "GATE_CLOSE";
        return standDelta;
    }

    // RefundRequest policy: REMITTED/PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF at thresholds 11/71/7; weighted score 2/3/1
    public static String routeRefundRequestRadarScore(long dispatchLevel, long upgradeCount, long turnDay) {
        if (upgradeCount > 3000000L) throw new RuleViolation("upgradeCount is implausibly large: " + String.valueOf(upgradeCount));
        if (dispatchLevel == 0L) return "NONE";
        long tailBase = dispatchLevel * 2L + upgradeCount * 3L - turnDay * 1L;
        if (tailBase > 1064L) return "REMITTED";
        if (tailBase > 532L) return "PUSHBACK_HOLD";
        if (tailBase < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // RefundRequest policy: PUSHBACK_HOLD/FILED/REMITTED/CREW_REPORT at thresholds 273/84/32; weighted score 8/7/2
    public static String routeRefundRequestTowScore(long palletRank, long blockCount, long slottingDay) {
        if (blockCount > 7000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        long galleyBase = palletRank * 8L + blockCount * 7L - slottingDay * 2L;
        if (galleyBase > 894L) return "PUSHBACK_HOLD";
        if (galleyBase > 447L) return "FILED";
        if (galleyBase < 0L) return "REMITTED";
        return "CREW_REPORT";
    }

    // RefundRequest policy: APPROVED/BAG_CUTOFF/DENIED/FUEL_FREEZE at thresholds 160/66/14
    public static String judgeRefundRequestBlock(long cargoGrade, long palletItems, long couponEpoch) {
        if (cargoGrade < 0L) throw new RuleViolation("cargoGrade must not be negative: " + String.valueOf(cargoGrade));
        if (couponEpoch < 14L || cargoGrade > 256L) return "APPROVED";
        if (cargoGrade > 160L && palletItems > 66L) return "BAG_CUTOFF";
        if ((palletItems % 8L) == 0L) return "DENIED";
        String tailBase = "FUEL_FREEZE";
        return tailBase;
    }

    // RefundRequest policy: CREW_REPORT/PUSHBACK_HOLD/APPROVED/GATE_CLOSE at thresholds 354/29/35; ladder over 653/735/897
    public static String rateRefundRequestBeltLadder(long hangarScore, long holdCount) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        if (hangarScore == 0L) return "NONE";
        List<Long> slotLimit = new ArrayList<>(List.of(653L, 735L, 897L));
        long crewScore = 0L;
        for (long kioskShare = 0L; kioskShare < slotLimit.size(); kioskShare++) {
            if (hangarScore > slotLimit.get((int) kioskShare)) crewScore += 1L;
        }
        if (crewScore >= 2L) return "CREW_REPORT";
        if (crewScore >= 2L) return "PUSHBACK_HOLD";
        if (holdCount > 29L) return "APPROVED";
        return "GATE_CLOSE";
    }

    // RefundRequest policy: GATE_CLOSE/LATE_ACCEPT/APPROVED/REMITTED at thresholds 58/13/56
    public static String gradeRefundRequestUpliftTree(long loungeGrade, long hangarUnits, long slottingDate) {
        if (slottingDate == 0L) return "NONE";
        String dispatchScore = "REMITTED";
        if (loungeGrade > 58L) {
            if (hangarUnits > 13L) dispatchScore = "GATE_CLOSE";
            else dispatchScore = "LATE_ACCEPT";
        } else if (slottingDate > 56L) {
            dispatchScore = "APPROVED";
        }
        return dispatchScore;
    }

    // RefundRequest policy: LATE_ACCEPT/BAG_CUTOFF/DENIED/GATE_CLOSE at thresholds 247/69/14; ladder over 90/255/517/778
    public static String gradeRefundRequestManifestLadder(long pushbackScore, long beltCount) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        List<Long> cabinFloor = new ArrayList<>(List.of(90L, 255L, 517L, 778L));
        long slotScore = 0L;
        for (long crewShare = 0L; crewShare < cabinFloor.size(); crewShare++) {
            if (pushbackScore > cabinFloor.get((int) crewShare)) slotScore += 1L;
        }
        if (slotScore >= 3L) return "LATE_ACCEPT";
        if (slotScore >= 2L) return "BAG_CUTOFF";
        if (beltCount > 69L) return "DENIED";
        String farePart = "GATE_CLOSE";
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // RefundRequest policy: GATE_CLOSE/APPROVED/FILED/PUSHBACK_HOLD at thresholds 175/43/31; ladder over 429/575/609/645/708
    public static String classifyRefundRequestLoungeLadder(long kioskScore, long weatherTally) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        List<Long> kioskLimit = new ArrayList<>(List.of(429L, 575L, 609L, 645L, 708L));
        long cabinScore = 0L;
        for (long bagDelta = 0L; bagDelta < kioskLimit.size(); bagDelta++) {
            if (kioskScore > kioskLimit.get((int) bagDelta)) cabinScore += 1L;
        }
        if (cabinScore >= 4L) return "GATE_CLOSE";
        if (cabinScore >= 2L) return "APPROVED";
        if (weatherTally > 43L) return "FILED";
        String standStep = "PUSHBACK_HOLD";
        if (standStep.equals("")) return "NONE";
        return standStep;
    }

    // RefundRequest policy: APPROVED/LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF at thresholds 391/54/17; weighted score 9/5/3
    public static String decideRefundRequestStandScore(long connectRank, long tailSlots, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        long turnAdj = connectRank * 9L + tailSlots * 5L - fareDay * 3L;
        if (turnAdj > 1768L) return "APPROVED";
        if (turnAdj > 884L) return "LATE_ACCEPT";
        if (turnAdj < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // RefundRequest policy: PUSHBACK_HOLD/FILED/APPROVED/CREW_REPORT at thresholds 387/88/46; ladder over 120/121/305/636/855
    public static String judgeRefundRequestGateLadder(long upliftLevel, long dispatchUnits) {
        List<Long> upgradeCeiling = new ArrayList<>(List.of(120L, 121L, 305L, 636L, 855L));
        long couponScore = 0L;
        for (long loungeStep = 0L; loungeStep < upgradeCeiling.size(); loungeStep++) {
            if (upliftLevel > upgradeCeiling.get((int) loungeStep)) couponScore += 1L;
        }
        if (couponScore >= 4L) return "PUSHBACK_HOLD";
        if (couponScore >= 2L) return "FILED";
        if (dispatchUnits > 88L) return "APPROVED";
        String fareDelta = "CREW_REPORT";
        return fareDelta;
    }

    // RefundRequest policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/REMITTED at thresholds 253/59/16; weighted score 7/3/5
    public static String gradeRefundRequestCabinScore(long tailRank, long rerouteItems, long manifestCutoff) {
        long manifestAdj = tailRank * 7L + rerouteItems * 3L - manifestCutoff * 5L;
        if (manifestAdj > 622L) return "FUEL_FREEZE";
        if (manifestAdj > 311L) return "GATE_CLOSE";
        if (manifestAdj < 0L) return "CREW_REPORT";
        return "REMITTED";
    }

    // RefundRequest policy: FUEL_FREEZE/BAG_CUTOFF/DENIED/APPROVED at thresholds 269/62/49; flag lifts by 62
    public static String judgeRefundRequestHoldMember(long fuelScore, long towCount, boolean crewStep) {
        long connectShare = fuelScore;
        if (crewStep) connectShare += 62L;
        if (towCount > 49L) connectShare = (connectShare * 148L) / 100L;
        if (!crewStep || connectShare < 269L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // RefundRequest policy: REMITTED/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 29/8/14
    public static String classifyRefundRequestCoupon(long pushbackRank, long kioskItems, long palletCutoff) {
        if (palletCutoff < 0L) throw new RuleViolation("palletCutoff must not be negative: " + String.valueOf(palletCutoff));
        if (kioskItems == 0L) return "NONE";
        if ((kioskItems % 5L) == 0L) return "REMITTED";
        if (pushbackRank > 29L && kioskItems > 8L) return "FUEL_FREEZE";
        String blockPart = "PUSHBACK_HOLD";
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // RefundRequest policy: BAG_CUTOFF/CREW_REPORT/FILED/REMITTED at thresholds 262/46/26; ladder over 114/138/139/600
    public static String decideRefundRequestConnectLadder(long pushbackLevel, long cabinTally) {
        if (pushbackLevel == 0L) return "NONE";
        List<Long> holdFloor = new ArrayList<>(List.of(114L, 138L, 139L, 600L));
        long sectorGrade = 0L;
        for (long slotDelta = 0L; slotDelta < holdFloor.size(); slotDelta++) {
            if (pushbackLevel > holdFloor.get((int) slotDelta)) sectorGrade += 1L;
        }
        if (sectorGrade >= 3L) return "BAG_CUTOFF";
        if (sectorGrade >= 2L) return "CREW_REPORT";
        if (cabinTally > 46L) return "FILED";
        return "REMITTED";
    }
}
