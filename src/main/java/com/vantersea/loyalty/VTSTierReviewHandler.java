package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Handler layer of the loyalty package. */
public final class VTSTierReviewHandler {
    private VTSTierReviewHandler() {}

    // TierReview reaction to events assess, notify, defer, cabin, pallet; late events fail
    public static String receiveTierReviewRampStrict(String tierreviewSignal, long pushbackFee, long paxDay) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        if (pushbackFee == 0L) return "NONE";
        switch (tierreviewSignal) {
            case "assess" -> {
                if (paxDay > 20L) throw new RuleViolation("tierreview assess arrived too late: " + String.valueOf(paxDay));
                return "assess#" + String.valueOf(pushbackFee);
            }
            case "notify" -> {
                if (paxDay > 25L) throw new RuleViolation("tierreview notify arrived too late: " + String.valueOf(paxDay));
                return "notify#" + String.valueOf(pushbackFee);
            }
            case "defer" -> {
                if (paxDay > 38L) throw new RuleViolation("tierreview defer arrived too late: " + String.valueOf(paxDay));
                return "defer#" + String.valueOf(pushbackFee);
            }
            case "cabin" -> {
                if (paxDay > 4L) throw new RuleViolation("tierreview cabin arrived too late: " + String.valueOf(paxDay));
                return "cabin#" + String.valueOf(pushbackFee);
            }
            case "pallet" -> {
                if (paxDay > 24L) throw new RuleViolation("tierreview pallet arrived too late: " + String.valueOf(paxDay));
                return "pallet#" + String.valueOf(pushbackFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("tierreview cannot handle " + tierreviewSignal);
    }

    // TierReview reaction to events assess, defer; returns a weight
    public static long receiveTierReviewBoardingWeight(String tierreviewSignal, long blockCharge, long standEpoch) {
        long upliftScore = 0L;
        if (tierreviewSignal.equals("assess")) upliftScore += 533L;
        if (tierreviewSignal.equals("defer")) upliftScore += standEpoch * 2L;
        if (blockCharge > 2657L) upliftScore += 48L;
        return upliftScore;
    }

    // TierReview reaction to events turn, boarding, defer, assess, notify; adjusts the amount
    public static long respondTierReviewTowAmount(String tierreviewSignal, long blockTotal, long towDay) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        long sectorRank = blockTotal;
        switch (tierreviewSignal) {
            case "turn" -> sectorRank = blockTotal + 568L;
            case "boarding" -> sectorRank = blockTotal / 3L;
            case "defer" -> sectorRank = blockTotal + 307L;
            case "assess" -> sectorRank = blockTotal / 5L;
            case "notify" -> sectorRank = blockTotal + 31L;
            default -> sectorRank = 0L;
        }
        if (towDay > 75L) sectorRank = Math.max(0L, sectorRank - towDay);
        return ((sectorRank + 50L) / 100L) * 100L;
    }

    // TierReview reaction to events bag, weather, notify; adjusts the amount
    public static long respondTierReviewFareAmount(String tierreviewSignal, long paxLevy, long taxiDate) {
        if (paxLevy == 0L) return 0L;
        long dispatchGrade = paxLevy;
        switch (tierreviewSignal) {
            case "bag" -> dispatchGrade = paxLevy + 142L;
            case "weather" -> dispatchGrade = paxLevy / 3L;
            case "notify" -> dispatchGrade = paxLevy + 238L;
            default -> dispatchGrade = 0L;
        }
        if (taxiDate > 52L) dispatchGrade = Math.max(0L, dispatchGrade - taxiDate);
        long upliftAdj = ((dispatchGrade + 25L) / 50L) * 50L;
        if (upliftAdj > 0L && upliftAdj < 52L) return 52L;
        return upliftAdj;
    }

    // TierReview reaction to events assess, notify, defer, lounge, crew; adjusts the amount
    public static long receiveTierReviewRampAmount(String tierreviewSignal, long upgradeLevy, long tailEpoch) {
        if (upgradeLevy > 8000000L) throw new RuleViolation("upgradeLevy is implausibly large: " + String.valueOf(upgradeLevy));
        long rampGrade = upgradeLevy;
        switch (tierreviewSignal) {
            case "assess" -> rampGrade = upgradeLevy + 483L;
            case "notify" -> rampGrade = upgradeLevy / 3L;
            case "defer" -> rampGrade = upgradeLevy + 355L;
            case "lounge" -> rampGrade = upgradeLevy / 5L;
            case "crew" -> rampGrade = upgradeLevy + 714L;
            default -> rampGrade = 0L;
        }
        if (tailEpoch > 79L) rampGrade = Math.max(0L, rampGrade - tailEpoch);
        return rampGrade;
    }

    // TierReview reaction to events slotting, assess; false when stale
    public static boolean respondTierReviewSlottingAccepts(String tierreviewSignal, long slotAmount, long hangarDay) {
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        boolean hangarStep = hangarDay > 89L;
        if (tierreviewSignal.equals("slotting") && !hangarStep) return true;
        if (tierreviewSignal.equals("assess") && !hangarStep) return slotAmount < 2043L;
        return false;
    }

    // TierReview reaction to events hold, notify, assess, meal, defer; late events fail
    public static String reactTierReviewPushbackStrict(String tierreviewSignal, long palletCharge, long cabinDay) {
        if (cabinDay == 0L) return "NONE";
        switch (tierreviewSignal) {
            case "hold" -> {
                if (cabinDay > 55L) throw new RuleViolation("tierreview hold arrived too late: " + String.valueOf(cabinDay));
                return "hold#" + String.valueOf(palletCharge);
            }
            case "notify" -> {
                if (cabinDay > 10L) throw new RuleViolation("tierreview notify arrived too late: " + String.valueOf(cabinDay));
                return "notify#" + String.valueOf(palletCharge);
            }
            case "assess" -> {
                if (cabinDay > 15L) throw new RuleViolation("tierreview assess arrived too late: " + String.valueOf(cabinDay));
                return "assess#" + String.valueOf(palletCharge);
            }
            case "meal" -> {
                if (cabinDay > 52L) throw new RuleViolation("tierreview meal arrived too late: " + String.valueOf(cabinDay));
                return "meal#" + String.valueOf(palletCharge);
            }
            case "defer" -> {
                if (cabinDay > 22L) throw new RuleViolation("tierreview defer arrived too late: " + String.valueOf(cabinDay));
                return "defer#" + String.valueOf(palletCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("tierreview cannot handle " + tierreviewSignal);
    }

    // TierReview reaction to events assess, notify, defer; adjusts the amount
    public static long absorbTierReviewUpliftAmount(String tierreviewSignal, long loungeFee, long fareCutoff) {
        long upliftScore = loungeFee;
        switch (tierreviewSignal) {
            case "assess" -> upliftScore = loungeFee + 239L;
            case "notify" -> upliftScore = loungeFee / 3L;
            case "defer" -> upliftScore = loungeFee + 347L;
            default -> upliftScore = 0L;
        }
        if (fareCutoff > 90L) upliftScore = Math.max(0L, upliftScore - fareCutoff);
        return Math.min(Math.max(upliftScore, 48L), 570857L);
    }

    // TierReview reaction to events defer, assess, mileage, notify; false when stale
    public static boolean receiveTierReviewDeiceAccepts(String tierreviewSignal, long slotTotal, long blockDay) {
        boolean towPart = blockDay > 50L;
        if (tierreviewSignal.equals("defer") && !towPart) return true;
        if (tierreviewSignal.equals("assess") && !towPart) return slotTotal < 2355L;
        if (tierreviewSignal.equals("mileage") && !towPart) return true;
        if (tierreviewSignal.equals("notify") && !towPart) return slotTotal < 2379L;
        return false;
    }

    // TierReview reaction to events radar, notify, defer, coupon, assess
    public static String respondTierReviewMileage(String tierreviewSignal, long loadAmount) {
        switch (tierreviewSignal) {
            case "radar" -> {
                if (loadAmount > 164L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "notify" -> {
                if (loadAmount > 101L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "defer" -> {
                if (loadAmount > 80L) return "DEFER_ESCALATE";
                return "DEFER_ACK";
            }
            case "coupon" -> {
                if (loadAmount > 190L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "assess" -> {
                if (loadAmount > 17L) return "ASSESS_ESCALATE";
                return "ASSESS_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TierReview reaction to events boarding, assess, defer; false when stale
    public static boolean handleTierReviewPaxAccepts(String tierreviewSignal, long boardingTotal, long upgradeCutoff) {
        if (upgradeCutoff == 0L) return false;
        boolean couponStep = upgradeCutoff > 100L;
        if (tierreviewSignal.equals("boarding") && !couponStep) return true;
        if (tierreviewSignal.equals("assess") && !couponStep) return boardingTotal < 2052L;
        if (tierreviewSignal.equals("defer") && !couponStep) return true;
        return false;
    }

    // TierReview reaction to events assess, notify, defer, slot, dispatch
    public static String receiveTierReviewSector(String tierreviewSignal, long slottingCredit) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        if (slottingCredit == 0L) return "NONE";
        switch (tierreviewSignal) {
            case "assess" -> {
                if (slottingCredit > 271L) return "ASSESS_ESCALATE";
                return "ASSESS_ACK";
            }
            case "notify" -> {
                if (slottingCredit > 209L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "defer" -> {
                if (slottingCredit > 484L) return "DEFER_ESCALATE";
                return "DEFER_ACK";
            }
            case "slot" -> {
                if (slottingCredit > 197L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "dispatch" -> {
                if (slottingCredit > 256L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TierReview reaction to events defer, apron, assess, notify; late events fail
    public static String absorbTierReviewWeatherStrict(String tierreviewSignal, long cabinLevy, long turnDate) {
        switch (tierreviewSignal) {
            case "defer" -> {
                if (turnDate > 41L) throw new RuleViolation("tierreview defer arrived too late: " + String.valueOf(turnDate));
                return "defer#" + String.valueOf(cabinLevy);
            }
            case "apron" -> {
                if (turnDate > 5L) throw new RuleViolation("tierreview apron arrived too late: " + String.valueOf(turnDate));
                return "apron#" + String.valueOf(cabinLevy);
            }
            case "assess" -> {
                if (turnDate > 48L) throw new RuleViolation("tierreview assess arrived too late: " + String.valueOf(turnDate));
                return "assess#" + String.valueOf(cabinLevy);
            }
            case "notify" -> {
                if (turnDate > 53L) throw new RuleViolation("tierreview notify arrived too late: " + String.valueOf(turnDate));
                return "notify#" + String.valueOf(cabinLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("tierreview cannot handle " + tierreviewSignal);
    }

    // TierReview reaction to events assess, radar, meal, notify, defer; adjusts the amount
    public static long absorbTierReviewBoardingAmount(String tierreviewSignal, long holdSurcharge, long upgradeCutoff) {
        if (holdSurcharge < 0L) throw new RuleViolation("holdSurcharge must not be negative: " + String.valueOf(holdSurcharge));
        if (holdSurcharge == 0L) return 0L;
        long weatherRank = holdSurcharge;
        switch (tierreviewSignal) {
            case "assess" -> weatherRank = holdSurcharge + 352L;
            case "radar" -> weatherRank = holdSurcharge / 3L;
            case "meal" -> weatherRank = holdSurcharge + 132L;
            case "notify" -> weatherRank = holdSurcharge / 5L;
            case "defer" -> weatherRank = holdSurcharge + 83L;
            default -> weatherRank = 0L;
        }
        if (upgradeCutoff > 61L) weatherRank = Math.max(0L, weatherRank - upgradeCutoff);
        return Math.min(Math.max(weatherRank, 5L), 230763L);
    }
}
