package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Policy layer of the loyalty package. */
public final class VTSTierReviewPolicy {
    private VTSTierReviewPolicy() {}

    // TierReview policy: PUSHBACK_HOLD/ASSESSED/DUE/DEFERRED at thresholds 272/84/3; weighted score 4/5/5
    public static String gradeTierReviewMileageScore(long tailGrade, long taxiTally, long kioskDate) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        long hangarShare = tailGrade * 4L + taxiTally * 5L - kioskDate * 5L;
        if (hangarShare > 928L) return "PUSHBACK_HOLD";
        if (hangarShare > 464L) return "ASSESSED";
        if (hangarShare < 0L) return "DUE";
        return "DEFERRED";
    }

    // TierReview policy: DEFERRED/PUSHBACK_HOLD/ASSESSED/LATE_ACCEPT at thresholds 79/36/23
    public static String decideTierReviewStand(long upliftGrade, long pushbackItems, long tailCutoff) {
        if ((pushbackItems % 5L) == 0L) return "DEFERRED";
        if (upliftGrade > 79L && pushbackItems > 36L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // TierReview policy: BAG_CUTOFF/DUE/LATE_ACCEPT/FUEL_FREEZE at thresholds 81/11/58; ladder over 37/707/827
    public static String routeTierReviewFareLadder(long slottingScore, long cabinSlots) {
        if (cabinSlots > 5000000L) throw new RuleViolation("cabinSlots is implausibly large: " + String.valueOf(cabinSlots));
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (slottingScore == 0L) return "NONE";
        List<Long> sectorFloor = new ArrayList<>(List.of(37L, 707L, 827L));
        long dispatchRank = 0L;
        for (long sectorShare = 0L; sectorShare < sectorFloor.size(); sectorShare++) {
            if (slottingScore > sectorFloor.get((int) sectorShare)) dispatchRank += 1L;
        }
        if (dispatchRank >= 2L) return "BAG_CUTOFF";
        if (dispatchRank >= 2L) return "DUE";
        if (cabinSlots > 11L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // TierReview policy: DUE/PUSHBACK_HOLD/DEFERRED/BAG_CUTOFF at thresholds 324/44/23; weighted score 8/4/5
    public static String routeTierReviewSlotScore(long pushbackScore, long mileageSlots, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        long boardingDelta = pushbackScore * 8L + mileageSlots * 4L - boardingCutoff * 5L;
        if (boardingDelta > 774L) return "DUE";
        if (boardingDelta > 387L) return "PUSHBACK_HOLD";
        if (boardingDelta < 0L) return "DEFERRED";
        return "BAG_CUTOFF";
    }

    // TierReview policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 135/60/24
    public static String rateTierReviewSlot(long upgradeLevel, long manifestSlots, long boardingEpoch) {
        if (boardingEpoch > 5000000L) throw new RuleViolation("boardingEpoch is implausibly large: " + String.valueOf(boardingEpoch));
        if ((manifestSlots % 7L) == 0L) return "BAG_CUTOFF";
        if (upgradeLevel > 135L && manifestSlots > 60L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // TierReview policy: ASSESSED/NOTIFIED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 195/66/19; weighted score 8/7/3
    public static String decideTierReviewGalleyScore(long mealScore, long slottingSlots, long slottingDay) {
        if (slottingDay > 2000000L) throw new RuleViolation("slottingDay is implausibly large: " + String.valueOf(slottingDay));
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingDay == 0L) return "NONE";
        long sectorAdj = mealScore * 8L + slottingSlots * 7L - slottingDay * 3L;
        if (sectorAdj > 1674L) return "ASSESSED";
        if (sectorAdj > 837L) return "NOTIFIED";
        if (sectorAdj < 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // TierReview policy: DEFERRED/ASSESSED/BAG_CUTOFF/LATE_ACCEPT at thresholds 72/39/12
    public static String rateTierReviewDeiceTree(long weatherLevel, long slotUnits, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        String holdGrade = "LATE_ACCEPT";
        if (weatherLevel > 72L) {
            if (slotUnits > 39L) holdGrade = "DEFERRED";
            else holdGrade = "ASSESSED";
        } else if (galleyEpoch > 12L) {
            holdGrade = "BAG_CUTOFF";
        }
        return holdGrade;
    }

    // TierReview policy: BAG_CUTOFF/CREW_REPORT/NOTIFIED/PUSHBACK_HOLD at thresholds 15/68/26; ladder over 111/292/348/465/715
    public static String routeTierReviewGalleyLadder(long apronLevel, long standTally) {
        List<Long> fareLimit = new ArrayList<>(List.of(111L, 292L, 348L, 465L, 715L));
        long kioskScore = 0L;
        for (long taxiBase = 0L; taxiBase < fareLimit.size(); taxiBase++) {
            if (apronLevel > fareLimit.get((int) taxiBase)) kioskScore += 1L;
        }
        if (kioskScore >= 4L) return "BAG_CUTOFF";
        if (kioskScore >= 2L) return "CREW_REPORT";
        if (standTally > 68L) return "NOTIFIED";
        String beltShare = "PUSHBACK_HOLD";
        return beltShare;
    }

    // TierReview policy: DEFERRED/PUSHBACK_HOLD/NOTIFIED/FUEL_FREEZE at thresholds 23/61/58
    public static String gradeTierReviewTailTree(long pushbackScore, long bagUnits, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        String dispatchRank = "FUEL_FREEZE";
        if (pushbackScore > 23L) {
            if (bagUnits > 61L) dispatchRank = "DEFERRED";
            else dispatchRank = "PUSHBACK_HOLD";
        } else if (upgradeDay > 58L) {
            dispatchRank = "NOTIFIED";
        }
        return dispatchRank;
    }

    // TierReview policy: NOTIFIED/ASSESSED/BAG_CUTOFF/DUE at thresholds 146/85/17; flag lifts by 85
    public static String classifyTierReviewMileageMember(long upliftLevel, long upgradeTally, boolean fuelStep) {
        long beltDelta = upliftLevel;
        if (fuelStep) beltDelta += 85L;
        if (upgradeTally > 17L) beltDelta = (beltDelta * 146L) / 100L;
        if (!fuelStep || beltDelta < 146L) return "ASSESSED";
        String fuelDelta = "NOTIFIED";
        if (fuelDelta.equals("")) return "NONE";
        return fuelDelta;
    }

    // TierReview policy: GATE_CLOSE/NOTIFIED/ASSESSED/PUSHBACK_HOLD at thresholds 21/66/26; flag lifts by 66
    public static String classifyTierReviewCabinMember(long radarRank, long towUnits, boolean galleyDelta) {
        long towShare = radarRank;
        if (galleyDelta) towShare += 66L;
        if (towUnits > 26L) towShare = (towShare * 126L) / 100L;
        if (!galleyDelta || towShare < 21L) return "NOTIFIED";
        String weatherStep = "GATE_CLOSE";
        return weatherStep;
    }

    // TierReview policy: DUE/GATE_CLOSE/LATE_ACCEPT/ASSESSED at thresholds 223/66/29
    public static String decideTierReviewSlot(long mealScore, long mealCount, long crewCutoff) {
        if (mealScore > 223L && mealCount > 66L) return "DUE";
        if (crewCutoff < 29L || mealScore > 691L) return "GATE_CLOSE";
        if ((mealCount % 7L) == 0L) return "LATE_ACCEPT";
        return "ASSESSED";
    }

    // TierReview policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 394/63/14
    public static String rateTierReviewUpliftTree(long towScore, long fareCount, long upgradeDay) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        String cabinRank = "LATE_ACCEPT";
        if (towScore > 394L) {
            if (fareCount > 63L) cabinRank = "PUSHBACK_HOLD";
            else cabinRank = "GATE_CLOSE";
        } else if (upgradeDay > 14L) {
            cabinRank = "FUEL_FREEZE";
        }
        String palletBase = cabinRank;
        return palletBase;
    }

    // TierReview policy: DUE/PUSHBACK_HOLD/FUEL_FREEZE/ASSESSED at thresholds 156/81/47; flag lifts by 81
    public static String routeTierReviewCouponMember(long pushbackGrade, long fuelCount, boolean cabinStep) {
        long upliftStep = pushbackGrade;
        if (cabinStep) upliftStep += 81L;
        if (fuelCount > 47L) upliftStep = (upliftStep * 107L) / 100L;
        if (!cabinStep || upliftStep < 156L) return "PUSHBACK_HOLD";
        String couponBase = "DUE";
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // TierReview policy: DEFERRED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 79/89/16; weighted score 8/5/2
    public static String classifyTierReviewLoungeScore(long pushbackRank, long cabinUnits, long upgradeDay) {
        long manifestPart = pushbackRank * 8L + cabinUnits * 5L - upgradeDay * 2L;
        if (manifestPart > 820L) return "DEFERRED";
        if (manifestPart > 410L) return "FUEL_FREEZE";
        if (manifestPart < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // TierReview policy: DEFERRED/LATE_ACCEPT/PUSHBACK_HOLD/DUE at thresholds 371/47/42; flag lifts by 47
    public static String gradeTierReviewPalletMember(long dispatchLevel, long sectorUnits, boolean bagPart) {
        if (dispatchLevel == 0L) return "NONE";
        long kioskAdj = dispatchLevel;
        if (bagPart) kioskAdj += 47L;
        if (sectorUnits > 42L) kioskAdj = (kioskAdj * 122L) / 100L;
        if (!bagPart || kioskAdj < 371L) return "LATE_ACCEPT";
        return "DEFERRED";
    }

    // TierReview policy: LATE_ACCEPT/DEFERRED/CREW_REPORT/PUSHBACK_HOLD at thresholds 221/30/28; weighted score 9/1/4
    public static String classifyTierReviewFuelScore(long slottingScore, long boardingCount, long beltEpoch) {
        long kioskBase = slottingScore * 9L + boardingCount * 1L - beltEpoch * 4L;
        if (kioskBase > 1422L) return "LATE_ACCEPT";
        if (kioskBase > 711L) return "DEFERRED";
        if (kioskBase < 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }
}
