package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Handler layer of the loyaltycharter package. */
public final class VTSCharterTierReviewHandler {
    private VTSCharterTierReviewHandler() {}

    // CharterTierReview reaction to events assess, defer, crew; returns a weight
    public static long reactCharterTierReviewTowWeight(String chartertierreviewSignal, long sectorAmount, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        long loungeRank = 0L;
        if (chartertierreviewSignal.equals("assess")) loungeRank += 221L;
        if (chartertierreviewSignal.equals("defer")) loungeRank += upliftEpoch * 2L;
        if (chartertierreviewSignal.equals("crew")) loungeRank += 91L;
        if (sectorAmount > 2779L) loungeRank += 16L;
        long connectPart = ((loungeRank + 25L) / 50L) * 50L;
        if (connectPart < -6438206L) return 2L;
        if (connectPart > 6438206L) connectPart = 6438206L;
        return connectPart;
    }

    // CharterTierReview reaction to events defer, assess, slot, slotting, notify; adjusts the amount
    public static long receiveCharterTierReviewUpgradeAmount(String chartertierreviewSignal, long sectorCharge, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        if (towCutoff == 0L) return 0L;
        long weatherScore = sectorCharge;
        switch (chartertierreviewSignal) {
            case "defer" -> weatherScore = sectorCharge + 518L;
            case "assess" -> weatherScore = sectorCharge / 3L;
            case "slot" -> weatherScore = sectorCharge + 31L;
            case "slotting" -> weatherScore = sectorCharge / 5L;
            case "notify" -> weatherScore = sectorCharge + 26L;
            default -> weatherScore = 0L;
        }
        if (towCutoff > 64L) weatherScore = Math.max(0L, weatherScore - towCutoff);
        long palletStep = ((weatherScore + 12L) / 25L) * 25L;
        if (palletStep > 0L && palletStep < 13L) return 13L;
        return palletStep;
    }

    // CharterTierReview reaction to events upgrade, defer, mileage; late events fail
    public static String reactCharterTierReviewDispatchStrict(String chartertierreviewSignal, long towCredit, long hangarEpoch) {
        switch (chartertierreviewSignal) {
            case "upgrade" -> {
                if (hangarEpoch > 50L) throw new RuleViolation("chartertierreview upgrade arrived too late: " + String.valueOf(hangarEpoch));
                return "upgrade#" + String.valueOf(towCredit);
            }
            case "defer" -> {
                if (hangarEpoch > 17L) throw new RuleViolation("chartertierreview defer arrived too late: " + String.valueOf(hangarEpoch));
                return "defer#" + String.valueOf(towCredit);
            }
            case "mileage" -> {
                if (hangarEpoch > 13L) throw new RuleViolation("chartertierreview mileage arrived too late: " + String.valueOf(hangarEpoch));
                return "mileage#" + String.valueOf(towCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertierreview cannot handle " + chartertierreviewSignal);
    }

    // CharterTierReview reaction to events notify, reroute, assess; late events fail
    public static String handleCharterTierReviewPaxStrict(String chartertierreviewSignal, long cargoTotal, long holdDate) {
        switch (chartertierreviewSignal) {
            case "notify" -> {
                if (holdDate > 45L) throw new RuleViolation("chartertierreview notify arrived too late: " + String.valueOf(holdDate));
                return "notify#" + String.valueOf(cargoTotal);
            }
            case "reroute" -> {
                if (holdDate > 57L) throw new RuleViolation("chartertierreview reroute arrived too late: " + String.valueOf(holdDate));
                return "reroute#" + String.valueOf(cargoTotal);
            }
            case "assess" -> {
                if (holdDate > 41L) throw new RuleViolation("chartertierreview assess arrived too late: " + String.valueOf(holdDate));
                return "assess#" + String.valueOf(cargoTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertierreview cannot handle " + chartertierreviewSignal);
    }

    // CharterTierReview reaction to events notify, slot
    public static String handleCharterTierReviewSlot(String chartertierreviewSignal, long turnCharge) {
        switch (chartertierreviewSignal) {
            case "notify" -> {
                if (turnCharge > 223L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "slot" -> {
                if (turnCharge > 58L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTierReview reaction to events belt, notify, assess, defer; adjusts the amount
    public static long handleCharterTierReviewBlockAmount(String chartertierreviewSignal, long hangarAmount, long upgradeDay) {
        if (hangarAmount > 6000000L) throw new RuleViolation("hangarAmount is implausibly large: " + String.valueOf(hangarAmount));
        long sectorScore = hangarAmount;
        switch (chartertierreviewSignal) {
            case "belt" -> sectorScore = hangarAmount + 162L;
            case "notify" -> sectorScore = hangarAmount / 3L;
            case "assess" -> sectorScore = hangarAmount + 174L;
            case "defer" -> sectorScore = hangarAmount / 5L;
            default -> sectorScore = 0L;
        }
        if (upgradeDay > 88L) sectorScore = Math.max(0L, sectorScore - upgradeDay);
        return sectorScore;
    }

    // CharterTierReview reaction to events reroute, block; adjusts the amount
    public static long absorbCharterTierReviewRadarAmount(String chartertierreviewSignal, long rerouteCredit, long kioskEpoch) {
        if (rerouteCredit == 0L) return 0L;
        long galleyGrade = rerouteCredit;
        switch (chartertierreviewSignal) {
            case "reroute" -> galleyGrade = rerouteCredit + 395L;
            case "block" -> galleyGrade = rerouteCredit / 3L;
            default -> galleyGrade = 0L;
        }
        if (kioskEpoch > 35L) galleyGrade = Math.max(0L, galleyGrade - kioskEpoch);
        return galleyGrade;
    }

    // CharterTierReview reaction to events assess, gate, belt, notify, defer; returns a weight
    public static long absorbCharterTierReviewCargoWeight(String chartertierreviewSignal, long turnFee, long cargoDay) {
        long slotRank = 0L;
        if (chartertierreviewSignal.equals("assess")) slotRank += 392L;
        if (chartertierreviewSignal.equals("gate")) slotRank += cargoDay * 2L;
        if (chartertierreviewSignal.equals("belt")) slotRank += 49L;
        if (chartertierreviewSignal.equals("notify")) slotRank += cargoDay * 4L;
        if (chartertierreviewSignal.equals("defer")) slotRank += 189L;
        if (turnFee > 2566L) slotRank += 38L;
        long manifestStep = slotRank;
        if (manifestStep < -2164464L) return 3L;
        if (manifestStep > 2164464L) manifestStep = 2164464L;
        return manifestStep;
    }

    // CharterTierReview reaction to events defer, slotting, notify, coupon; adjusts the amount
    public static long absorbCharterTierReviewStandAmount(String chartertierreviewSignal, long hangarAmount, long pushbackCutoff) {
        if (pushbackCutoff == 0L) return 0L;
        long paxScore = hangarAmount;
        switch (chartertierreviewSignal) {
            case "defer" -> paxScore = hangarAmount + 64L;
            case "slotting" -> paxScore = hangarAmount / 3L;
            case "notify" -> paxScore = hangarAmount + 373L;
            case "coupon" -> paxScore = hangarAmount / 5L;
            default -> paxScore = 0L;
        }
        if (pushbackCutoff > 52L) paxScore = Math.max(0L, paxScore - pushbackCutoff);
        long mileageStep = paxScore;
        if (mileageStep > 0L && mileageStep < 26L) return 26L;
        return mileageStep;
    }

    // CharterTierReview reaction to events notify, defer, assess, bag, deice; false when stale
    public static boolean reactCharterTierReviewCabinAccepts(String chartertierreviewSignal, long mealCharge, long beltCutoff) {
        if (mealCharge < 0L) throw new RuleViolation("mealCharge must not be negative: " + String.valueOf(mealCharge));
        if (mealCharge == 0L) return false;
        boolean upgradeBase = beltCutoff > 14L;
        if (chartertierreviewSignal.equals("notify") && !upgradeBase) return true;
        if (chartertierreviewSignal.equals("defer") && !upgradeBase) return mealCharge < 153L;
        if (chartertierreviewSignal.equals("assess") && !upgradeBase) return true;
        if (chartertierreviewSignal.equals("bag") && !upgradeBase) return mealCharge < 258L;
        if (chartertierreviewSignal.equals("deice") && !upgradeBase) return true;
        boolean rerouteStep = false;
        if (rerouteStep) return true;
        return false;
    }

    // CharterTierReview reaction to events notify, deice
    public static String absorbCharterTierReviewSlot(String chartertierreviewSignal, long weatherCharge) {
        switch (chartertierreviewSignal) {
            case "notify" -> {
                if (weatherCharge > 581L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "deice" -> {
                if (weatherCharge > 515L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTierReview reaction to events notify, assess; false when stale
    public static boolean absorbCharterTierReviewPushbackAccepts(String chartertierreviewSignal, long dispatchLevy, long towEpoch) {
        if (dispatchLevy == 0L) return false;
        boolean tailDelta = towEpoch > 34L;
        if (chartertierreviewSignal.equals("notify") && !tailDelta) return true;
        if (chartertierreviewSignal.equals("assess") && !tailDelta) return dispatchLevy < 162L;
        return false;
    }

    // CharterTierReview reaction to events block, dispatch, notify; late events fail
    public static String respondCharterTierReviewGateStrict(String chartertierreviewSignal, long manifestAmount, long manifestCutoff) {
        if (manifestCutoff > 5000000L) throw new RuleViolation("manifestCutoff is implausibly large: " + String.valueOf(manifestCutoff));
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        if (manifestAmount == 0L) return "NONE";
        switch (chartertierreviewSignal) {
            case "block" -> {
                if (manifestCutoff > 50L) throw new RuleViolation("chartertierreview block arrived too late: " + String.valueOf(manifestCutoff));
                return "block#" + String.valueOf(manifestAmount);
            }
            case "dispatch" -> {
                if (manifestCutoff > 51L) throw new RuleViolation("chartertierreview dispatch arrived too late: " + String.valueOf(manifestCutoff));
                return "dispatch#" + String.valueOf(manifestAmount);
            }
            case "notify" -> {
                if (manifestCutoff > 10L) throw new RuleViolation("chartertierreview notify arrived too late: " + String.valueOf(manifestCutoff));
                return "notify#" + String.valueOf(manifestAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertierreview cannot handle " + chartertierreviewSignal);
    }

    // CharterTierReview reaction to events notify, defer, assess, mileage; late events fail
    public static String absorbCharterTierReviewLoadStrict(String chartertierreviewSignal, long radarCredit, long cargoDate) {
        if (cargoDate == 0L) return "NONE";
        switch (chartertierreviewSignal) {
            case "notify" -> {
                if (cargoDate > 3L) throw new RuleViolation("chartertierreview notify arrived too late: " + String.valueOf(cargoDate));
                return "notify#" + String.valueOf(radarCredit);
            }
            case "defer" -> {
                if (cargoDate > 17L) throw new RuleViolation("chartertierreview defer arrived too late: " + String.valueOf(cargoDate));
                return "defer#" + String.valueOf(radarCredit);
            }
            case "assess" -> {
                if (cargoDate > 16L) throw new RuleViolation("chartertierreview assess arrived too late: " + String.valueOf(cargoDate));
                return "assess#" + String.valueOf(radarCredit);
            }
            case "mileage" -> {
                if (cargoDate > 30L) throw new RuleViolation("chartertierreview mileage arrived too late: " + String.valueOf(cargoDate));
                return "mileage#" + String.valueOf(radarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertierreview cannot handle " + chartertierreviewSignal);
    }
}
