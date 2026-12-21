package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Handler layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponHandler {
    private VTSCharterRevenueCouponHandler() {}

    // CharterRevenueCoupon reaction to events settle, value, tow, bill
    public static String handleCharterRevenueCouponTurn(String charterrevenuecouponSignal, long upliftFee) {
        switch (charterrevenuecouponSignal) {
            case "settle" -> {
                if (upliftFee > 139L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "value" -> {
                if (upliftFee > 247L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "tow" -> {
                if (upliftFee > 53L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "bill" -> {
                if (upliftFee > 663L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRevenueCoupon reaction to events bill, upgrade, value, coupon, settle
    public static String respondCharterRevenueCouponPallet(String charterrevenuecouponSignal, long rerouteFee) {
        if (rerouteFee < 0L) throw new RuleViolation("rerouteFee must not be negative: " + String.valueOf(rerouteFee));
        switch (charterrevenuecouponSignal) {
            case "bill" -> {
                if (rerouteFee > 446L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            case "upgrade" -> {
                if (rerouteFee > 489L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "value" -> {
                if (rerouteFee > 30L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "coupon" -> {
                if (rerouteFee > 430L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "settle" -> {
                if (rerouteFee > 799L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            default -> {
            }
        }
        String connectPart = "IGNORED";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterRevenueCoupon reaction to events deice, settle, gate; returns a weight
    public static long absorbCharterRevenueCouponCargoWeight(String charterrevenuecouponSignal, long mealLevy, long slottingDay) {
        long weatherGrade = 0L;
        if (charterrevenuecouponSignal.equals("deice")) weatherGrade += 560L;
        if (charterrevenuecouponSignal.equals("settle")) weatherGrade += slottingDay * 2L;
        if (charterrevenuecouponSignal.equals("gate")) weatherGrade += 120L;
        if (mealLevy > 3246L) weatherGrade += 26L;
        long radarStep = Math.min(Math.max(weatherGrade, 15L), 577490L);
        return radarStep;
    }

    // CharterRevenueCoupon reaction to events slot, bill, value, dispatch, settle; adjusts the amount
    public static long absorbCharterRevenueCouponCargoAmount(String charterrevenuecouponSignal, long blockLevy, long mileageEpoch) {
        if (mileageEpoch == 0L) return 0L;
        long turnRank = blockLevy;
        switch (charterrevenuecouponSignal) {
            case "slot" -> turnRank = blockLevy + 239L;
            case "bill" -> turnRank = blockLevy / 3L;
            case "value" -> turnRank = blockLevy + 20L;
            case "dispatch" -> turnRank = blockLevy / 5L;
            case "settle" -> turnRank = blockLevy + 380L;
            default -> turnRank = 0L;
        }
        if (mileageEpoch > 33L) turnRank = Math.max(0L, turnRank - mileageEpoch);
        return ((turnRank + 12L) / 25L) * 25L;
    }

    // CharterRevenueCoupon reaction to events value, bill, dispatch, settle; adjusts the amount
    public static long handleCharterRevenueCouponWeatherAmount(String charterrevenuecouponSignal, long bagLevy, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        long slottingLevel = bagLevy;
        switch (charterrevenuecouponSignal) {
            case "value" -> slottingLevel = bagLevy + 407L;
            case "bill" -> slottingLevel = bagLevy / 3L;
            case "dispatch" -> slottingLevel = bagLevy + 446L;
            case "settle" -> slottingLevel = bagLevy / 5L;
            default -> slottingLevel = 0L;
        }
        if (kioskDay > 76L) slottingLevel = Math.max(0L, slottingLevel - kioskDay);
        return slottingLevel;
    }

    // CharterRevenueCoupon reaction to events cabin, reroute, value; returns a weight
    public static long receiveCharterRevenueCouponMealWeight(String charterrevenuecouponSignal, long boardingSurcharge, long mealDate) {
        if (mealDate == 0L) return 0L;
        long galleyScore = 0L;
        if (charterrevenuecouponSignal.equals("cabin")) galleyScore += 620L;
        if (charterrevenuecouponSignal.equals("reroute")) galleyScore += mealDate * 2L;
        if (charterrevenuecouponSignal.equals("value")) galleyScore += 721L;
        if (boardingSurcharge > 127L) galleyScore += 21L;
        return ((galleyScore + 5L) / 10L) * 10L;
    }

    // CharterRevenueCoupon reaction to events dispatch, value, belt
    public static String respondCharterRevenueCouponGalley(String charterrevenuecouponSignal, long upliftCharge) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        switch (charterrevenuecouponSignal) {
            case "dispatch" -> {
                if (upliftCharge > 120L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "value" -> {
                if (upliftCharge > 16L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "belt" -> {
                if (upliftCharge > 598L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRevenueCoupon reaction to events galley, settle, value; adjusts the amount
    public static long handleCharterRevenueCouponPushbackAmount(String charterrevenuecouponSignal, long palletFee, long standEpoch) {
        if (palletFee < 0L) throw new RuleViolation("palletFee must not be negative: " + String.valueOf(palletFee));
        long kioskLevel = palletFee;
        switch (charterrevenuecouponSignal) {
            case "galley" -> kioskLevel = palletFee + 66L;
            case "settle" -> kioskLevel = palletFee / 3L;
            case "value" -> kioskLevel = palletFee + 638L;
            default -> kioskLevel = 0L;
        }
        if (standEpoch > 61L) kioskLevel = Math.max(0L, kioskLevel - standEpoch);
        long fareDelta = kioskLevel;
        return fareDelta;
    }

    // CharterRevenueCoupon reaction to events settle, deice, bill, meal, value; false when stale
    public static boolean handleCharterRevenueCouponGateAccepts(String charterrevenuecouponSignal, long radarCredit, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        if (radarCredit == 0L) return false;
        boolean bagDelta = beltDay > 42L;
        if (charterrevenuecouponSignal.equals("settle") && !bagDelta) return true;
        if (charterrevenuecouponSignal.equals("deice") && !bagDelta) return radarCredit < 1176L;
        if (charterrevenuecouponSignal.equals("bill") && !bagDelta) return true;
        if (charterrevenuecouponSignal.equals("meal") && !bagDelta) return radarCredit < 2352L;
        if (charterrevenuecouponSignal.equals("value") && !bagDelta) return true;
        return false;
    }

    // CharterRevenueCoupon reaction to events pushback, settle, apron; adjusts the amount
    public static long absorbCharterRevenueCouponTaxiAmount(String charterrevenuecouponSignal, long fuelCredit, long blockCutoff) {
        if (fuelCredit < 0L) throw new RuleViolation("fuelCredit must not be negative: " + String.valueOf(fuelCredit));
        long dispatchLevel = fuelCredit;
        switch (charterrevenuecouponSignal) {
            case "pushback" -> dispatchLevel = fuelCredit + 735L;
            case "settle" -> dispatchLevel = fuelCredit / 3L;
            case "apron" -> dispatchLevel = fuelCredit + 29L;
            default -> dispatchLevel = 0L;
        }
        if (blockCutoff > 73L) dispatchLevel = Math.max(0L, dispatchLevel - blockCutoff);
        long gateAdj = dispatchLevel;
        if (gateAdj > 0L && gateAdj < 50L) return 50L;
        return gateAdj;
    }

    // CharterRevenueCoupon reaction to events value, settle, bill, sector
    public static String respondCharterRevenueCouponTaxi(String charterrevenuecouponSignal, long rampTotal) {
        if (rampTotal < 0L) throw new RuleViolation("rampTotal must not be negative: " + String.valueOf(rampTotal));
        switch (charterrevenuecouponSignal) {
            case "value" -> {
                if (rampTotal > 131L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "settle" -> {
                if (rampTotal > 717L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "bill" -> {
                if (rampTotal > 54L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            case "sector" -> {
                if (rampTotal > 335L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRevenueCoupon reaction to events belt, value, tow, bill; adjusts the amount
    public static long respondCharterRevenueCouponManifestAmount(String charterrevenuecouponSignal, long slottingSurcharge, long deiceEpoch) {
        long dispatchScore = slottingSurcharge;
        switch (charterrevenuecouponSignal) {
            case "belt" -> dispatchScore = slottingSurcharge + 34L;
            case "value" -> dispatchScore = slottingSurcharge / 3L;
            case "tow" -> dispatchScore = slottingSurcharge + 736L;
            case "bill" -> dispatchScore = slottingSurcharge / 5L;
            default -> dispatchScore = 0L;
        }
        if (deiceEpoch > 31L) dispatchScore = Math.max(0L, dispatchScore - deiceEpoch);
        long turnBase = dispatchScore;
        if (turnBase < -5479917L) return 8L;
        if (turnBase > 5479917L) turnBase = 5479917L;
        return turnBase;
    }

    // CharterRevenueCoupon reaction to events bill, coupon, settle, dispatch; returns a weight
    public static long absorbCharterRevenueCouponRadarWeight(String charterrevenuecouponSignal, long upgradeSurcharge, long tailEpoch) {
        if (upgradeSurcharge < 0L) throw new RuleViolation("upgradeSurcharge must not be negative: " + String.valueOf(upgradeSurcharge));
        if (tailEpoch == 0L) return 0L;
        long upgradeRank = 0L;
        if (charterrevenuecouponSignal.equals("bill")) upgradeRank += 750L;
        if (charterrevenuecouponSignal.equals("coupon")) upgradeRank += tailEpoch * 2L;
        if (charterrevenuecouponSignal.equals("settle")) upgradeRank += 599L;
        if (charterrevenuecouponSignal.equals("dispatch")) upgradeRank += tailEpoch * 4L;
        if (upgradeSurcharge > 1548L) upgradeRank += 7L;
        long pushbackDelta = ((upgradeRank + 5L) / 10L) * 10L;
        if (pushbackDelta > 0L && pushbackDelta < 23L) return 23L;
        return pushbackDelta;
    }

    // CharterRevenueCoupon reaction to events settle, bill; returns a weight
    public static long absorbCharterRevenueCouponPushbackWeight(String charterrevenuecouponSignal, long sectorCredit, long palletDate) {
        if (sectorCredit > 3000000L) throw new RuleViolation("sectorCredit is implausibly large: " + String.valueOf(sectorCredit));
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (palletDate == 0L) return 0L;
        long mealLevel = 0L;
        if (charterrevenuecouponSignal.equals("settle")) mealLevel += 642L;
        if (charterrevenuecouponSignal.equals("bill")) mealLevel += palletDate * 2L;
        if (sectorCredit > 2080L) mealLevel += 13L;
        return ((mealLevel + 5L) / 10L) * 10L;
    }
}
