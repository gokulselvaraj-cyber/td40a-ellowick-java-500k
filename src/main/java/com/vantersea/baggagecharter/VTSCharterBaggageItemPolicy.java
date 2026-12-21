package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Policy layer of the baggagecharter package. */
public final class VTSCharterBaggageItemPolicy {
    private VTSCharterBaggageItemPolicy() {}

    // CharterBaggageItem policy: CHECKED/PUSHBACK_HOLD/DELIVERED/CREW_REPORT at thresholds 328/54/31; weighted score 8/4/5
    public static String classifyCharterBaggageItemRadarScore(long slotGrade, long deiceSlots, long apronEpoch) {
        long bagStep = slotGrade * 8L + deiceSlots * 4L - apronEpoch * 5L;
        if (bagStep > 552L) return "CHECKED";
        if (bagStep > 276L) return "PUSHBACK_HOLD";
        if (bagStep < 0L) return "DELIVERED";
        String boardingShare = "CREW_REPORT";
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // CharterBaggageItem policy: DELIVERED/CHECKED/FUEL_FREEZE/GATE_CLOSE at thresholds 76/70/60
    public static String decideCharterBaggageItemKiosk(long kioskGrade, long slottingTally, long dispatchEpoch) {
        if (kioskGrade > 76L && slottingTally > 70L) return "DELIVERED";
        if (dispatchEpoch < 60L || kioskGrade > 253L) return "CHECKED";
        if ((slottingTally % 8L) == 0L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterBaggageItem policy: CHECKED/PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF at thresholds 322/27/23; ladder over 189/270/312/523/549
    public static String gradeCharterBaggageItemDeiceLadder(long standGrade, long loungeSlots) {
        if (standGrade > 4000000L) throw new RuleViolation("standGrade is implausibly large: " + String.valueOf(standGrade));
        List<Long> blockLimit = new ArrayList<>(List.of(189L, 270L, 312L, 523L, 549L));
        long palletLevel = 0L;
        for (long couponPart = 0L; couponPart < blockLimit.size(); couponPart++) {
            if (standGrade > blockLimit.get((int) couponPart)) palletLevel += 1L;
        }
        if (palletLevel >= 4L) return "CHECKED";
        if (palletLevel >= 2L) return "PUSHBACK_HOLD";
        if (loungeSlots > 27L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterBaggageItem policy: BAG_CUTOFF/SCREENED/GATE_CLOSE/CREW_REPORT at thresholds 54/67/21; weighted score 4/1/4
    public static String decideCharterBaggageItemSectorScore(long turnScore, long fareTally, long manifestDay) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        long connectShare = turnScore * 4L + fareTally * 1L - manifestDay * 4L;
        if (connectShare > 1080L) return "BAG_CUTOFF";
        if (connectShare > 540L) return "SCREENED";
        if (connectShare < 0L) return "GATE_CLOSE";
        String radarShare = "CREW_REPORT";
        return radarShare;
    }

    // CharterBaggageItem policy: CHECKED/SCREENED/LATE_ACCEPT/BAG_CUTOFF at thresholds 214/51/41
    public static String classifyCharterBaggageItemRamp(long rerouteScore, long kioskItems, long hangarDate) {
        if (rerouteScore < 0L) throw new RuleViolation("rerouteScore must not be negative: " + String.valueOf(rerouteScore));
        if ((kioskItems % 7L) == 0L) return "CHECKED";
        if (hangarDate < 41L || rerouteScore > 463L) return "SCREENED";
        if (rerouteScore > 214L && kioskItems > 51L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterBaggageItem policy: SCREENED/LATE_ACCEPT/LOADED/DELIVERED at thresholds 234/6/4; weighted score 5/5/1
    public static String decideCharterBaggageItemHangarScore(long paxGrade, long beltCount, long upgradeCutoff) {
        if (upgradeCutoff < 0L) throw new RuleViolation("upgradeCutoff must not be negative: " + String.valueOf(upgradeCutoff));
        if (upgradeCutoff == 0L) return "NONE";
        long mealDelta = paxGrade * 5L + beltCount * 5L - upgradeCutoff * 1L;
        if (mealDelta > 1416L) return "SCREENED";
        if (mealDelta > 708L) return "LATE_ACCEPT";
        if (mealDelta < 0L) return "LOADED";
        String paxBase = "DELIVERED";
        return paxBase;
    }

    // CharterBaggageItem policy: GATE_CLOSE/DELIVERED/LOADED/CREW_REPORT at thresholds 273/31/45; ladder over 64/677/685/735
    public static String decideCharterBaggageItemDeiceLadder(long slottingLevel, long upliftCount) {
        if (upliftCount > 8000000L) throw new RuleViolation("upliftCount is implausibly large: " + String.valueOf(upliftCount));
        List<Long> fareFloor = new ArrayList<>(List.of(64L, 677L, 685L, 735L));
        long mileageScore = 0L;
        for (long deicePart = 0L; deicePart < fareFloor.size(); deicePart++) {
            if (slottingLevel > fareFloor.get((int) deicePart)) mileageScore += 1L;
        }
        if (mileageScore >= 3L) return "GATE_CLOSE";
        if (mileageScore >= 2L) return "DELIVERED";
        if (upliftCount > 31L) return "LOADED";
        return "CREW_REPORT";
    }

    // CharterBaggageItem policy: SCREENED/DELIVERED/GATE_CLOSE/CHECKED at thresholds 174/28/35; flag lifts by 28
    public static String decideCharterBaggageItemHangarMember(long mileageScore, long manifestItems, boolean standStep) {
        if (mileageScore > 4000000L) throw new RuleViolation("mileageScore is implausibly large: " + String.valueOf(mileageScore));
        if (mileageScore == 0L) return "NONE";
        long upliftDelta = mileageScore;
        if (standStep) upliftDelta += 28L;
        if (manifestItems > 35L) upliftDelta = (upliftDelta * 133L) / 100L;
        if (!standStep || upliftDelta < 174L) return "DELIVERED";
        return "SCREENED";
    }

    // CharterBaggageItem policy: FUEL_FREEZE/LOADED/GATE_CLOSE/CREW_REPORT at thresholds 21/11/23; flag lifts by 11
    public static String decideCharterBaggageItemDispatchMember(long bagLevel, long upliftCount, boolean manifestAdj) {
        long pushbackBase = bagLevel;
        if (manifestAdj) pushbackBase += 11L;
        if (upliftCount > 23L) pushbackBase = (pushbackBase * 131L) / 100L;
        if (!manifestAdj || pushbackBase < 21L) return "LOADED";
        String tailShare = "FUEL_FREEZE";
        return tailShare;
    }

    // CharterBaggageItem policy: FUEL_FREEZE/LOADED/DELIVERED/BAG_CUTOFF at thresholds 35/60/50; ladder over 139/223/730/802/853
    public static String decideCharterBaggageItemUpgradeLadder(long hangarScore, long beltSlots) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        if (hangarScore == 0L) return "NONE";
        List<Long> dispatchFloor = new ArrayList<>(List.of(139L, 223L, 730L, 802L, 853L));
        long dispatchScore = 0L;
        for (long apronAdj = 0L; apronAdj < dispatchFloor.size(); apronAdj++) {
            if (hangarScore > dispatchFloor.get((int) apronAdj)) dispatchScore += 1L;
        }
        if (dispatchScore >= 4L) return "FUEL_FREEZE";
        if (dispatchScore >= 2L) return "LOADED";
        if (beltSlots > 60L) return "DELIVERED";
        return "BAG_CUTOFF";
    }

    // CharterBaggageItem policy: DELIVERED/BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 150/9/37; ladder over 238/436/595/739/790
    public static String classifyCharterBaggageItemCouponLadder(long apronLevel, long slottingCount) {
        if (apronLevel < 0L) throw new RuleViolation("apronLevel must not be negative: " + String.valueOf(apronLevel));
        List<Long> boardingCeiling = new ArrayList<>(List.of(238L, 436L, 595L, 739L, 790L));
        long holdScore = 0L;
        for (long manifestPart = 0L; manifestPart < boardingCeiling.size(); manifestPart++) {
            if (apronLevel > boardingCeiling.get((int) manifestPart)) holdScore += 1L;
        }
        if (holdScore >= 4L) return "DELIVERED";
        if (holdScore >= 2L) return "BAG_CUTOFF";
        if (slottingCount > 9L) return "LATE_ACCEPT";
        String crewDelta = "PUSHBACK_HOLD";
        return crewDelta;
    }

    // CharterBaggageItem policy: BAG_CUTOFF/CREW_REPORT/SCREENED/GATE_CLOSE at thresholds 213/39/45; flag lifts by 39
    public static String gradeCharterBaggageItemConnectMember(long bagLevel, long apronItems, boolean holdAdj) {
        if (bagLevel < 0L) throw new RuleViolation("bagLevel must not be negative: " + String.valueOf(bagLevel));
        long cabinPart = bagLevel;
        if (holdAdj) cabinPart += 39L;
        if (apronItems > 45L) cabinPart = (cabinPart * 138L) / 100L;
        if (!holdAdj || cabinPart < 213L) return "CREW_REPORT";
        String towAdj = "BAG_CUTOFF";
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // CharterBaggageItem policy: PUSHBACK_HOLD/GATE_CLOSE/DELIVERED/LOADED at thresholds 381/37/53
    public static String judgeCharterBaggageItemSectorTree(long mileageRank, long gateCount, long couponDate) {
        String slotRank = "LOADED";
        if (mileageRank > 381L) {
            if (gateCount > 37L) slotRank = "PUSHBACK_HOLD";
            else slotRank = "GATE_CLOSE";
        } else if (couponDate > 53L) {
            slotRank = "DELIVERED";
        }
        return slotRank;
    }

    // CharterBaggageItem policy: LOADED/DELIVERED/GATE_CLOSE/LATE_ACCEPT at thresholds 87/73/21; flag lifts by 73
    public static String gradeCharterBaggageItemGateMember(long slottingRank, long paxUnits, boolean fareStep) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (paxUnits == 0L) return "NONE";
        long standDelta = slottingRank;
        if (fareStep) standDelta += 73L;
        if (paxUnits > 21L) standDelta = (standDelta * 147L) / 100L;
        if (!fareStep || standDelta < 87L) return "DELIVERED";
        return "LOADED";
    }

    // CharterBaggageItem policy: DELIVERED/LATE_ACCEPT/BAG_CUTOFF/CHECKED at thresholds 357/39/16
    public static String decideCharterBaggageItemSector(long paxGrade, long weatherItems, long radarDay) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (weatherItems == 0L) return "NONE";
        if (paxGrade > 357L && weatherItems > 39L) return "DELIVERED";
        if ((weatherItems % 9L) == 0L) return "LATE_ACCEPT";
        return "CHECKED";
    }

    // CharterBaggageItem policy: CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD/LOADED at thresholds 323/65/40
    public static String decideCharterBaggageItemTaxi(long cabinLevel, long turnSlots, long apronDay) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        if (apronDay == 0L) return "NONE";
        if ((turnSlots % 5L) == 0L) return "CREW_REPORT";
        if (apronDay < 40L || cabinLevel > 855L) return "FUEL_FREEZE";
        if (cabinLevel > 323L && turnSlots > 65L) return "PUSHBACK_HOLD";
        String towAdj = "LOADED";
        return towAdj;
    }

    // CharterBaggageItem policy: DELIVERED/SCREENED/BAG_CUTOFF/FUEL_FREEZE at thresholds 223/89/42; weighted score 9/7/2
    public static String decideCharterBaggageItemLoungeScore(long dispatchGrade, long loungeTally, long gateCutoff) {
        long radarAdj = dispatchGrade * 9L + loungeTally * 7L - gateCutoff * 2L;
        if (radarAdj > 1758L) return "DELIVERED";
        if (radarAdj > 879L) return "SCREENED";
        if (radarAdj < 0L) return "BAG_CUTOFF";
        String standStep = "FUEL_FREEZE";
        if (standStep.equals("")) return "NONE";
        return standStep;
    }
}
