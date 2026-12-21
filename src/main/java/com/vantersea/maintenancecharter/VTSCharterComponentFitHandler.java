package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Handler layer of the maintenancecharter package. */
public final class VTSCharterComponentFitHandler {
    private VTSCharterComponentFitHandler() {}

    // CharterComponentFit reaction to events fit, uplift, remove; false when stale
    public static boolean receiveCharterComponentFitCargoAccepts(String chartercomponentfitSignal, long apronTotal, long apronCutoff) {
        boolean weatherShare = apronCutoff > 96L;
        if (chartercomponentfitSignal.equals("fit") && !weatherShare) return true;
        if (chartercomponentfitSignal.equals("uplift") && !weatherShare) return apronTotal < 834L;
        if (chartercomponentfitSignal.equals("remove") && !weatherShare) return true;
        return false;
    }

    // CharterComponentFit reaction to events overhaul, manifest, coupon, fit, remove; late events fail
    public static String absorbCharterComponentFitPalletStrict(String chartercomponentfitSignal, long rampAmount, long standCutoff) {
        if (standCutoff == 0L) return "NONE";
        switch (chartercomponentfitSignal) {
            case "overhaul" -> {
                if (standCutoff > 10L) throw new RuleViolation("chartercomponentfit overhaul arrived too late: " + String.valueOf(standCutoff));
                return "overhaul#" + String.valueOf(rampAmount);
            }
            case "manifest" -> {
                if (standCutoff > 8L) throw new RuleViolation("chartercomponentfit manifest arrived too late: " + String.valueOf(standCutoff));
                return "manifest#" + String.valueOf(rampAmount);
            }
            case "coupon" -> {
                if (standCutoff > 19L) throw new RuleViolation("chartercomponentfit coupon arrived too late: " + String.valueOf(standCutoff));
                return "coupon#" + String.valueOf(rampAmount);
            }
            case "fit" -> {
                if (standCutoff > 28L) throw new RuleViolation("chartercomponentfit fit arrived too late: " + String.valueOf(standCutoff));
                return "fit#" + String.valueOf(rampAmount);
            }
            case "remove" -> {
                if (standCutoff > 58L) throw new RuleViolation("chartercomponentfit remove arrived too late: " + String.valueOf(standCutoff));
                return "remove#" + String.valueOf(rampAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomponentfit cannot handle " + chartercomponentfitSignal);
    }

    // CharterComponentFit reaction to events coupon, overhaul, fit; late events fail
    public static String respondCharterComponentFitRadarStrict(String chartercomponentfitSignal, long upgradeFee, long beltCutoff) {
        switch (chartercomponentfitSignal) {
            case "coupon" -> {
                if (beltCutoff > 10L) throw new RuleViolation("chartercomponentfit coupon arrived too late: " + String.valueOf(beltCutoff));
                return "coupon#" + String.valueOf(upgradeFee);
            }
            case "overhaul" -> {
                if (beltCutoff > 9L) throw new RuleViolation("chartercomponentfit overhaul arrived too late: " + String.valueOf(beltCutoff));
                return "overhaul#" + String.valueOf(upgradeFee);
            }
            case "fit" -> {
                if (beltCutoff > 51L) throw new RuleViolation("chartercomponentfit fit arrived too late: " + String.valueOf(beltCutoff));
                return "fit#" + String.valueOf(upgradeFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomponentfit cannot handle " + chartercomponentfitSignal);
    }

    // CharterComponentFit reaction to events overhaul, fit, block, uplift, remove; returns a weight
    public static long handleCharterComponentFitPaxWeight(String chartercomponentfitSignal, long turnFee, long fuelCutoff) {
        if (fuelCutoff > 4000000L) throw new RuleViolation("fuelCutoff is implausibly large: " + String.valueOf(fuelCutoff));
        long paxGrade = 0L;
        if (chartercomponentfitSignal.equals("overhaul")) paxGrade += 566L;
        if (chartercomponentfitSignal.equals("fit")) paxGrade += fuelCutoff * 2L;
        if (chartercomponentfitSignal.equals("block")) paxGrade += 90L;
        if (chartercomponentfitSignal.equals("uplift")) paxGrade += fuelCutoff * 4L;
        if (chartercomponentfitSignal.equals("remove")) paxGrade += 364L;
        if (turnFee > 2426L) paxGrade += 16L;
        return Math.min(Math.max(paxGrade, 8L), 799986L);
    }

    // CharterComponentFit reaction to events lounge, remove; late events fail
    public static String handleCharterComponentFitTurnStrict(String chartercomponentfitSignal, long connectTotal, long dispatchCutoff) {
        if (connectTotal == 0L) return "NONE";
        switch (chartercomponentfitSignal) {
            case "lounge" -> {
                if (dispatchCutoff > 16L) throw new RuleViolation("chartercomponentfit lounge arrived too late: " + String.valueOf(dispatchCutoff));
                return "lounge#" + String.valueOf(connectTotal);
            }
            case "remove" -> {
                if (dispatchCutoff > 30L) throw new RuleViolation("chartercomponentfit remove arrived too late: " + String.valueOf(dispatchCutoff));
                return "remove#" + String.valueOf(connectTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomponentfit cannot handle " + chartercomponentfitSignal);
    }

    // CharterComponentFit reaction to events tail, remove; adjusts the amount
    public static long absorbCharterComponentFitLoungeAmount(String chartercomponentfitSignal, long standLevy, long fareDate) {
        long palletLevel = standLevy;
        switch (chartercomponentfitSignal) {
            case "tail" -> palletLevel = standLevy + 747L;
            case "remove" -> palletLevel = standLevy / 3L;
            default -> palletLevel = 0L;
        }
        if (fareDate > 37L) palletLevel = Math.max(0L, palletLevel - fareDate);
        return Math.min(Math.max(palletLevel, 11L), 231969L);
    }

    // CharterComponentFit reaction to events block, overhaul; adjusts the amount
    public static long absorbCharterComponentFitRerouteAmount(String chartercomponentfitSignal, long fareSurcharge, long fareCutoff) {
        long crewLevel = fareSurcharge;
        switch (chartercomponentfitSignal) {
            case "block" -> crewLevel = fareSurcharge + 156L;
            case "overhaul" -> crewLevel = fareSurcharge / 3L;
            default -> crewLevel = 0L;
        }
        if (fareCutoff > 62L) crewLevel = Math.max(0L, crewLevel - fareCutoff);
        long apronAdj = Math.min(Math.max(crewLevel, 50L), 128045L);
        if (apronAdj < -5767757L) return 3L;
        if (apronAdj > 5767757L) apronAdj = 5767757L;
        return apronAdj;
    }

    // CharterComponentFit reaction to events fit, overhaul, taxi, remove; late events fail
    public static String respondCharterComponentFitCargoStrict(String chartercomponentfitSignal, long mealAmount, long weatherCutoff) {
        switch (chartercomponentfitSignal) {
            case "fit" -> {
                if (weatherCutoff > 32L) throw new RuleViolation("chartercomponentfit fit arrived too late: " + String.valueOf(weatherCutoff));
                return "fit#" + String.valueOf(mealAmount);
            }
            case "overhaul" -> {
                if (weatherCutoff > 53L) throw new RuleViolation("chartercomponentfit overhaul arrived too late: " + String.valueOf(weatherCutoff));
                return "overhaul#" + String.valueOf(mealAmount);
            }
            case "taxi" -> {
                if (weatherCutoff > 11L) throw new RuleViolation("chartercomponentfit taxi arrived too late: " + String.valueOf(weatherCutoff));
                return "taxi#" + String.valueOf(mealAmount);
            }
            case "remove" -> {
                if (weatherCutoff > 38L) throw new RuleViolation("chartercomponentfit remove arrived too late: " + String.valueOf(weatherCutoff));
                return "remove#" + String.valueOf(mealAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomponentfit cannot handle " + chartercomponentfitSignal);
    }

    // CharterComponentFit reaction to events upgrade, remove, fit, meal; adjusts the amount
    public static long reactCharterComponentFitBlockAmount(String chartercomponentfitSignal, long cabinSurcharge, long apronDate) {
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        long connectRank = cabinSurcharge;
        switch (chartercomponentfitSignal) {
            case "upgrade" -> connectRank = cabinSurcharge + 483L;
            case "remove" -> connectRank = cabinSurcharge / 3L;
            case "fit" -> connectRank = cabinSurcharge + 384L;
            case "meal" -> connectRank = cabinSurcharge / 5L;
            default -> connectRank = 0L;
        }
        if (apronDate > 22L) connectRank = Math.max(0L, connectRank - apronDate);
        return ((connectRank + 25L) / 50L) * 50L;
    }

    // CharterComponentFit reaction to events remove, fit; returns a weight
    public static long reactCharterComponentFitMileageWeight(String chartercomponentfitSignal, long standLevy, long deiceCutoff) {
        long kioskLevel = 0L;
        if (chartercomponentfitSignal.equals("remove")) kioskLevel += 59L;
        if (chartercomponentfitSignal.equals("fit")) kioskLevel += deiceCutoff * 2L;
        if (standLevy > 642L) kioskLevel += 18L;
        long standDelta = Math.min(Math.max(kioskLevel, 23L), 292350L);
        return standDelta;
    }

    // CharterComponentFit reaction to events overhaul, deice, remove; false when stale
    public static boolean reactCharterComponentFitHangarAccepts(String chartercomponentfitSignal, long dispatchFee, long gateCutoff) {
        if (dispatchFee > 2000000L) throw new RuleViolation("dispatchFee is implausibly large: " + String.valueOf(dispatchFee));
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        boolean holdPart = gateCutoff > 20L;
        if (chartercomponentfitSignal.equals("overhaul") && !holdPart) return true;
        if (chartercomponentfitSignal.equals("deice") && !holdPart) return dispatchFee < 2190L;
        if (chartercomponentfitSignal.equals("remove") && !holdPart) return true;
        return false;
    }

    // CharterComponentFit reaction to events fit, overhaul; returns a weight
    public static long reactCharterComponentFitMealWeight(String chartercomponentfitSignal, long gateCharge, long upliftDate) {
        long mealScore = 0L;
        if (chartercomponentfitSignal.equals("fit")) mealScore += 587L;
        if (chartercomponentfitSignal.equals("overhaul")) mealScore += upliftDate * 2L;
        if (gateCharge > 4859L) mealScore += 26L;
        return ((mealScore + 12L) / 25L) * 25L;
    }

    // CharterComponentFit reaction to events remove, overhaul, fuel, boarding; false when stale
    public static boolean handleCharterComponentFitTaxiAccepts(String chartercomponentfitSignal, long dispatchTotal, long boardingEpoch) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        boolean taxiShare = boardingEpoch > 98L;
        if (chartercomponentfitSignal.equals("remove") && !taxiShare) return true;
        if (chartercomponentfitSignal.equals("overhaul") && !taxiShare) return dispatchTotal < 792L;
        if (chartercomponentfitSignal.equals("fuel") && !taxiShare) return true;
        if (chartercomponentfitSignal.equals("boarding") && !taxiShare) return dispatchTotal < 312L;
        return false;
    }

    // CharterComponentFit reaction to events remove, coupon, pallet
    public static String receiveCharterComponentFitTow(String chartercomponentfitSignal, long pushbackAmount) {
        switch (chartercomponentfitSignal) {
            case "remove" -> {
                if (pushbackAmount > 610L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "coupon" -> {
                if (pushbackAmount > 193L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "pallet" -> {
                if (pushbackAmount > 603L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
