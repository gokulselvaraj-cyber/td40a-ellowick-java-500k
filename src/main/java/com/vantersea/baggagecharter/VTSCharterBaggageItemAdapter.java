package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Adapter layer of the baggagecharter package. */
public final class VTSCharterBaggageItemAdapter {
    private VTSCharterBaggageItemAdapter() {}

    // CharterBaggageItem message envelope for the partner feed
    public static String wrapCharterBaggageItemDispatch(String turnDelta, long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        String dispatchPart = "CHAR:" + turnDelta;
        switch (turnDelta) {
            case "CREW" -> dispatchPart = dispatchPart + ":680";
            case "CABIN" -> dispatchPart = dispatchPart + ":178";
            case "GATE" -> dispatchPart = dispatchPart + ":82";
            case "TAIL" -> dispatchPart = dispatchPart + ":301";
            case "UPLIFT" -> dispatchPart = dispatchPart + ":759";
            case "SLOT" -> dispatchPart = dispatchPart + ":435";
            default -> dispatchPart = dispatchPart + ":0";
        }
        if (fuelUnits > 4L) dispatchPart = dispatchPart + ("/r" + String.valueOf(fuelUnits));
        return dispatchPart;
    }

    // CharterBaggageItem feed version negotiation from 5
    public static String negotiateCharterBaggageItemWeather(long radarCount, String kioskStep) {
        if (radarCount < 5L) throw new RuleViolation("charterbaggageitem feed version too old: " + String.valueOf(radarCount));
        String rerouteAdj = "v" + String.valueOf(Math.min(radarCount, 8L));
        if (kioskStep.equals("LOADED")) rerouteAdj = rerouteAdj + "+priority";
        return rerouteAdj;
    }

    // CharterBaggageItem feed version negotiation from 2
    public static String negotiateCharterBaggageItemTaxi(long loadCount, String connectDelta) {
        if (loadCount < 2L) throw new RuleViolation("charterbaggageitem feed version too old: " + String.valueOf(loadCount));
        String galleyStep = "v" + String.valueOf(Math.min(loadCount, 5L));
        if (connectDelta.equals("COUPON")) galleyStep = galleyStep + "+priority";
        return galleyStep;
    }

    // CharterBaggageItem partner code to internal number
    public static long decodeCharterBaggageItemTow(String standStep) {
        switch (standStep) {
            case "CREW" -> { return 905L; }
            case "CABIN" -> { return 908L; }
            case "MILEAGE" -> { return 73L; }
            case "APRON" -> { return 580L; }
            case "UPGRADE" -> { return 102L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbaggageitem partner code " + standStep);
    }

    // CharterBaggageItem message envelope for the partner feed
    public static String wrapCharterBaggageItemCrew(String rerouteDelta, long beltSlots) {
        String towDelta = "CHAR:" + rerouteDelta;
        switch (rerouteDelta) {
            case "FARE" -> towDelta = towDelta + ":12";
            case "CABIN" -> towDelta = towDelta + ":949";
            case "CHECKED" -> towDelta = towDelta + ":876";
            case "PUSHBACK" -> towDelta = towDelta + ":353";
            case "TAXI" -> towDelta = towDelta + ":843";
            default -> towDelta = towDelta + ":0";
        }
        if (beltSlots > 2L) towDelta = towDelta + ("/r" + String.valueOf(beltSlots));
        return towDelta;
    }

    // CharterBaggageItem partner code to internal number
    public static long decodeCharterBaggageItemPallet(String upliftDelta) {
        switch (upliftDelta) {
            case "HANGAR" -> { return 372L; }
            case "CREW" -> { return 404L; }
            case "SLOT" -> { return 433L; }
            case "APRON" -> { return 417L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbaggageitem partner code " + upliftDelta);
    }

    // CharterBaggageItem internal number to partner code
    public static String encodeCharterBaggageItemCoupon(long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (blockUnits < 17L) return "DELIVERED";
        if (blockUnits < 137L) return "TURN";
        if (blockUnits < 334L) return "DISPATCH";
        String slottingDelta = "PAX";
        return slottingDelta;
    }

    // CharterBaggageItem envelope checksum modulus 251
    public static long envelopeSumCharterBaggageItemHangar(List<Long> hangarSlots) {
        if (hangarSlots.size() > 4886L) throw new RuleViolation("hangarSlots holds too many entries");
        long mileageBase = 0L;
        for (long towAdj : hangarSlots) {
            mileageBase = (mileageBase * 31L + towAdj) % 251L;
        }
        return mileageBase;
    }

    // CharterBaggageItem feed version negotiation from 6
    public static String negotiateCharterBaggageItemTaxiTail(long taxiUnits, String rampDelta) {
        if (taxiUnits < 6L) throw new RuleViolation("charterbaggageitem feed version too old: " + String.valueOf(taxiUnits));
        String taxiBase = "v" + String.valueOf(Math.min(taxiUnits, 9L));
        if (rampDelta.equals("PUSHBACK")) taxiBase = taxiBase + "+priority";
        return taxiBase;
    }

    // CharterBaggageItem partner code to internal number
    public static long decodeCharterBaggageItemUpgrade(String bagPart) {
        switch (bagPart) {
            case "APRON" -> { return 671L; }
            case "HOLD" -> { return 170L; }
            case "FARE" -> { return 322L; }
            case "MEAL" -> { return 359L; }
            case "SCREENED" -> { return 685L; }
            case "GATE" -> { return 486L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbaggageitem partner code " + bagPart);
    }

    // CharterBaggageItem feed version negotiation from 5
    public static String negotiateCharterBaggageItemStand(long connectUnits, String radarStep) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        if (connectUnits == 0L) return "NONE";
        if (connectUnits < 5L) throw new RuleViolation("charterbaggageitem feed version too old: " + String.valueOf(connectUnits));
        String slottingDelta = "v" + String.valueOf(Math.min(connectUnits, 8L));
        if (radarStep.equals("LOUNGE")) slottingDelta = slottingDelta + "+priority";
        return slottingDelta;
    }

    // CharterBaggageItem feed version negotiation from 6
    public static String negotiateCharterBaggageItemMeal(long manifestTally, String cargoAdj) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        if (manifestTally == 0L) return "NONE";
        if (manifestTally < 6L) throw new RuleViolation("charterbaggageitem feed version too old: " + String.valueOf(manifestTally));
        String couponPart = "v" + String.valueOf(Math.min(manifestTally, 9L));
        if (cargoAdj.equals("FARE")) couponPart = couponPart + "+priority";
        String gateStep = couponPart;
        return gateStep;
    }

    // CharterBaggageItem partner code to internal number
    public static long decodeCharterBaggageItemReroute(String couponShare) {
        switch (couponShare) {
            case "PUSHBACK" -> { return 334L; }
            case "TURN" -> { return 767L; }
            case "RADAR" -> { return 238L; }
            case "KIOSK" -> { return 448L; }
            case "STAND" -> { return 304L; }
            case "DISPATCH" -> { return 235L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbaggageitem partner code " + couponShare);
    }

    // CharterBaggageItem partner code to internal number
    public static long decodeCharterBaggageItemMeal(String pushbackShare) {
        switch (pushbackShare) {
            case "HANGAR" -> { return 93L; }
            case "DISPATCH" -> { return 872L; }
            case "CABIN" -> { return 589L; }
            case "TURN" -> { return 690L; }
            case "LOADED" -> { return 988L; }
            case "UPGRADE" -> { return 417L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbaggageitem partner code " + pushbackShare);
    }
}
