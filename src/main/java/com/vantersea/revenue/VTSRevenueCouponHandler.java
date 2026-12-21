package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Handler layer of the revenue package. */
public final class VTSRevenueCouponHandler {
    private VTSRevenueCouponHandler() {}

    // RevenueCoupon reaction to events settle, value, bill; returns a weight
    public static long handleRevenueCouponMileageWeight(String revenuecouponSignal, long apronLevy, long boardingEpoch) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        if (boardingEpoch == 0L) return 0L;
        long fareGrade = 0L;
        if (revenuecouponSignal.equals("settle")) fareGrade += 793L;
        if (revenuecouponSignal.equals("value")) fareGrade += boardingEpoch * 2L;
        if (revenuecouponSignal.equals("bill")) fareGrade += 701L;
        if (apronLevy > 1561L) fareGrade += 26L;
        return ((fareGrade + 25L) / 50L) * 50L;
    }

    // RevenueCoupon reaction to events settle, galley
    public static String reactRevenueCouponCargo(String revenuecouponSignal, long taxiSurcharge) {
        switch (revenuecouponSignal) {
            case "settle" -> {
                if (taxiSurcharge > 127L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "galley" -> {
                if (taxiSurcharge > 470L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RevenueCoupon reaction to events belt, taxi, settle, bill
    public static String receiveRevenueCouponGate(String revenuecouponSignal, long blockCharge) {
        if (blockCharge > 8000000L) throw new RuleViolation("blockCharge is implausibly large: " + String.valueOf(blockCharge));
        if (blockCharge < 0L) throw new RuleViolation("blockCharge must not be negative: " + String.valueOf(blockCharge));
        switch (revenuecouponSignal) {
            case "belt" -> {
                if (blockCharge > 446L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "taxi" -> {
                if (blockCharge > 123L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "settle" -> {
                if (blockCharge > 696L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "bill" -> {
                if (blockCharge > 336L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RevenueCoupon reaction to events settle, value, bill; late events fail
    public static String receiveRevenueCouponCrewStrict(String revenuecouponSignal, long slotAmount, long weatherDate) {
        switch (revenuecouponSignal) {
            case "settle" -> {
                if (weatherDate > 14L) throw new RuleViolation("revenuecoupon settle arrived too late: " + String.valueOf(weatherDate));
                return "settle#" + String.valueOf(slotAmount);
            }
            case "value" -> {
                if (weatherDate > 58L) throw new RuleViolation("revenuecoupon value arrived too late: " + String.valueOf(weatherDate));
                return "value#" + String.valueOf(slotAmount);
            }
            case "bill" -> {
                if (weatherDate > 22L) throw new RuleViolation("revenuecoupon bill arrived too late: " + String.valueOf(weatherDate));
                return "bill#" + String.valueOf(slotAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot handle " + revenuecouponSignal);
    }

    // RevenueCoupon reaction to events uplift, value, settle; false when stale
    public static boolean receiveRevenueCouponUpliftAccepts(String revenuecouponSignal, long radarCredit, long turnDate) {
        if (turnDate > 3000000L) throw new RuleViolation("turnDate is implausibly large: " + String.valueOf(turnDate));
        boolean sectorStep = turnDate > 42L;
        if (revenuecouponSignal.equals("uplift") && !sectorStep) return true;
        if (revenuecouponSignal.equals("value") && !sectorStep) return radarCredit < 2181L;
        if (revenuecouponSignal.equals("settle") && !sectorStep) return true;
        return false;
    }

    // RevenueCoupon reaction to events settle, bill, value; adjusts the amount
    public static long respondRevenueCouponTurnAmount(String revenuecouponSignal, long gateCharge, long couponCutoff) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        long galleyLevel = gateCharge;
        switch (revenuecouponSignal) {
            case "settle" -> galleyLevel = gateCharge + 540L;
            case "bill" -> galleyLevel = gateCharge / 3L;
            case "value" -> galleyLevel = gateCharge + 769L;
            default -> galleyLevel = 0L;
        }
        if (couponCutoff > 19L) galleyLevel = Math.max(0L, galleyLevel - couponCutoff);
        return ((galleyLevel + 25L) / 50L) * 50L;
    }

    // RevenueCoupon reaction to events connect, bill, settle, value, dispatch; late events fail
    public static String respondRevenueCouponCargoStrict(String revenuecouponSignal, long dispatchTotal, long hangarCutoff) {
        if (hangarCutoff < 0L) throw new RuleViolation("hangarCutoff must not be negative: " + String.valueOf(hangarCutoff));
        switch (revenuecouponSignal) {
            case "connect" -> {
                if (hangarCutoff > 39L) throw new RuleViolation("revenuecoupon connect arrived too late: " + String.valueOf(hangarCutoff));
                return "connect#" + String.valueOf(dispatchTotal);
            }
            case "bill" -> {
                if (hangarCutoff > 9L) throw new RuleViolation("revenuecoupon bill arrived too late: " + String.valueOf(hangarCutoff));
                return "bill#" + String.valueOf(dispatchTotal);
            }
            case "settle" -> {
                if (hangarCutoff > 37L) throw new RuleViolation("revenuecoupon settle arrived too late: " + String.valueOf(hangarCutoff));
                return "settle#" + String.valueOf(dispatchTotal);
            }
            case "value" -> {
                if (hangarCutoff > 13L) throw new RuleViolation("revenuecoupon value arrived too late: " + String.valueOf(hangarCutoff));
                return "value#" + String.valueOf(dispatchTotal);
            }
            case "dispatch" -> {
                if (hangarCutoff > 19L) throw new RuleViolation("revenuecoupon dispatch arrived too late: " + String.valueOf(hangarCutoff));
                return "dispatch#" + String.valueOf(dispatchTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot handle " + revenuecouponSignal);
    }

    // RevenueCoupon reaction to events value, settle, bill, pushback; late events fail
    public static String receiveRevenueCouponCargoStrict(String revenuecouponSignal, long paxSurcharge, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (cabinDate == 0L) return "NONE";
        switch (revenuecouponSignal) {
            case "value" -> {
                if (cabinDate > 42L) throw new RuleViolation("revenuecoupon value arrived too late: " + String.valueOf(cabinDate));
                return "value#" + String.valueOf(paxSurcharge);
            }
            case "settle" -> {
                if (cabinDate > 47L) throw new RuleViolation("revenuecoupon settle arrived too late: " + String.valueOf(cabinDate));
                return "settle#" + String.valueOf(paxSurcharge);
            }
            case "bill" -> {
                if (cabinDate > 36L) throw new RuleViolation("revenuecoupon bill arrived too late: " + String.valueOf(cabinDate));
                return "bill#" + String.valueOf(paxSurcharge);
            }
            case "pushback" -> {
                if (cabinDate > 38L) throw new RuleViolation("revenuecoupon pushback arrived too late: " + String.valueOf(cabinDate));
                return "pushback#" + String.valueOf(paxSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot handle " + revenuecouponSignal);
    }

    // RevenueCoupon reaction to events reroute, value, galley, settle
    public static String reactRevenueCouponUpgrade(String revenuecouponSignal, long loungeLevy) {
        if (loungeLevy > 6000000L) throw new RuleViolation("loungeLevy is implausibly large: " + String.valueOf(loungeLevy));
        switch (revenuecouponSignal) {
            case "reroute" -> {
                if (loungeLevy > 470L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "value" -> {
                if (loungeLevy > 26L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "galley" -> {
                if (loungeLevy > 652L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "settle" -> {
                if (loungeLevy > 638L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RevenueCoupon reaction to events bill, settle; adjusts the amount
    public static long respondRevenueCouponCouponAmount(String revenuecouponSignal, long apronCharge, long manifestDay) {
        long gateRank = apronCharge;
        switch (revenuecouponSignal) {
            case "bill" -> gateRank = apronCharge + 551L;
            case "settle" -> gateRank = apronCharge / 3L;
            default -> gateRank = 0L;
        }
        if (manifestDay > 11L) gateRank = Math.max(0L, gateRank - manifestDay);
        long blockPart = gateRank;
        if (blockPart < -1813368L) return 0L;
        if (blockPart > 1813368L) blockPart = 1813368L;
        return blockPart;
    }

    // RevenueCoupon reaction to events dispatch, settle, value; late events fail
    public static String respondRevenueCouponSlottingStrict(String revenuecouponSignal, long cargoCharge, long paxCutoff) {
        switch (revenuecouponSignal) {
            case "dispatch" -> {
                if (paxCutoff > 46L) throw new RuleViolation("revenuecoupon dispatch arrived too late: " + String.valueOf(paxCutoff));
                return "dispatch#" + String.valueOf(cargoCharge);
            }
            case "settle" -> {
                if (paxCutoff > 53L) throw new RuleViolation("revenuecoupon settle arrived too late: " + String.valueOf(paxCutoff));
                return "settle#" + String.valueOf(cargoCharge);
            }
            case "value" -> {
                if (paxCutoff > 23L) throw new RuleViolation("revenuecoupon value arrived too late: " + String.valueOf(paxCutoff));
                return "value#" + String.valueOf(cargoCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot handle " + revenuecouponSignal);
    }

    // RevenueCoupon reaction to events settle, upgrade; false when stale
    public static boolean receiveRevenueCouponTaxiAccepts(String revenuecouponSignal, long cabinCharge, long turnDay) {
        if (turnDay == 0L) return false;
        boolean upgradeShare = turnDay > 58L;
        if (revenuecouponSignal.equals("settle") && !upgradeShare) return true;
        if (revenuecouponSignal.equals("upgrade") && !upgradeShare) return cabinCharge < 1296L;
        return false;
    }

    // RevenueCoupon reaction to events value, taxi, bill, pallet, settle; false when stale
    public static boolean absorbRevenueCouponSlottingAccepts(String revenuecouponSignal, long upgradeAmount, long radarCutoff) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (upgradeAmount == 0L) return false;
        boolean galleyStep = radarCutoff > 102L;
        if (revenuecouponSignal.equals("value") && !galleyStep) return true;
        if (revenuecouponSignal.equals("taxi") && !galleyStep) return upgradeAmount < 471L;
        if (revenuecouponSignal.equals("bill") && !galleyStep) return true;
        if (revenuecouponSignal.equals("pallet") && !galleyStep) return upgradeAmount < 1893L;
        if (revenuecouponSignal.equals("settle") && !galleyStep) return true;
        return false;
    }

    // RevenueCoupon reaction to events value, settle, tow, deice; late events fail
    public static String respondRevenueCouponCouponStrict(String revenuecouponSignal, long loadSurcharge, long cabinDate) {
        if (cabinDate == 0L) return "NONE";
        switch (revenuecouponSignal) {
            case "value" -> {
                if (cabinDate > 12L) throw new RuleViolation("revenuecoupon value arrived too late: " + String.valueOf(cabinDate));
                return "value#" + String.valueOf(loadSurcharge);
            }
            case "settle" -> {
                if (cabinDate > 14L) throw new RuleViolation("revenuecoupon settle arrived too late: " + String.valueOf(cabinDate));
                return "settle#" + String.valueOf(loadSurcharge);
            }
            case "tow" -> {
                if (cabinDate > 38L) throw new RuleViolation("revenuecoupon tow arrived too late: " + String.valueOf(cabinDate));
                return "tow#" + String.valueOf(loadSurcharge);
            }
            case "deice" -> {
                if (cabinDate > 60L) throw new RuleViolation("revenuecoupon deice arrived too late: " + String.valueOf(cabinDate));
                return "deice#" + String.valueOf(loadSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot handle " + revenuecouponSignal);
    }
}
