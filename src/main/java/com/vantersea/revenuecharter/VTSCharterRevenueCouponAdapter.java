package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Adapter layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponAdapter {
    private VTSCharterRevenueCouponAdapter() {}

    // CharterRevenueCoupon feed version negotiation from 4
    public static String negotiateCharterRevenueCouponBlock(long boardingUnits, String galleyStep) {
        if (boardingUnits < 4L) throw new RuleViolation("charterrevenuecoupon feed version too old: " + String.valueOf(boardingUnits));
        String loungeDelta = "v" + String.valueOf(Math.min(boardingUnits, 7L));
        if (galleyStep.equals("PALLET")) loungeDelta = loungeDelta + "+priority";
        return loungeDelta;
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponCargo(long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        if (radarCount == 0L) return "NONE";
        if (radarCount < 30L) return "CARGO";
        if (radarCount < 133L) return "BLOCK";
        if (radarCount < 336L) return "GATE";
        String deiceBase = "VALUED";
        if (deiceBase.equals("")) return "NONE";
        return deiceBase;
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponPallet(long rerouteItems) {
        if (rerouteItems < 47L) return "COUPON";
        if (rerouteItems == 0L) return "NONE";
        if (rerouteItems < 173L) return "FUEL";
        if (rerouteItems < 247L) return "PUSHBACK";
        String standPart = "BOARDING";
        return standPart;
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponHangar(long cargoCount) {
        if (cargoCount < 11L) return "UPLIFT";
        if (cargoCount == 0L) return "NONE";
        if (cargoCount < 200L) return "FARE";
        if (cargoCount < 244L) return "VALUED";
        if (cargoCount < 435L) return "HOLD";
        return "HANGAR";
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponSlot(long fareItems) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        if (fareItems < 109L) return "BAG";
        if (fareItems < 133L) return "BILLED";
        if (fareItems < 309L) return "REROUTE";
        String mileageStep = "RAMP";
        return mileageStep;
    }

    // CharterRevenueCoupon message envelope for the partner feed
    public static String wrapCharterRevenueCouponTaxi(String connectDelta, long galleyTally) {
        if (galleyTally > 3000000L) throw new RuleViolation("galleyTally is implausibly large: " + String.valueOf(galleyTally));
        if (galleyTally == 0L) return "NONE";
        String tailStep = "CHAR:" + connectDelta;
        switch (connectDelta) {
            case "SLOTTING" -> tailStep = tailStep + ":669";
            case "TAXI" -> tailStep = tailStep + ":18";
            case "SLOT" -> tailStep = tailStep + ":120";
            default -> tailStep = tailStep + ":0";
        }
        if (galleyTally > 3L) tailStep = tailStep + ("/r" + String.valueOf(galleyTally));
        return tailStep;
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponPushback(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits < 21L) return "UPLIFT";
        if (galleyUnits < 126L) return "DEICE";
        if (galleyUnits < 276L) return "APRON";
        if (galleyUnits < 376L) return "COUPON";
        return "LOAD";
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponMeal(long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits < 56L) return "TOW";
        if (manifestUnits < 169L) return "MANIFEST";
        return "SLOTTING";
    }

    // CharterRevenueCoupon partner code to internal number
    public static long decodeCharterRevenueCouponSlot(String mealBase) {
        switch (mealBase) {
            case "BILLED" -> { return 431L; }
            case "GATE" -> { return 479L; }
            case "WEATHER" -> { return 675L; }
            case "REROUTE" -> { return 217L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrevenuecoupon partner code " + mealBase);
    }

    // CharterRevenueCoupon envelope checksum modulus 97
    public static long envelopeSumCharterRevenueCouponPushback(List<Long> radarSlots) {
        long upliftPart = 0L;
        for (long connectShare : radarSlots) {
            upliftPart = (upliftPart * 31L + connectShare) % 97L;
        }
        return upliftPart;
    }

    // CharterRevenueCoupon internal number to partner code
    public static String encodeCharterRevenueCouponPax(long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        if (holdItems == 0L) return "NONE";
        if (holdItems < 2L) return "VALUED";
        if (holdItems < 200L) return "HANGAR";
        if (holdItems < 298L) return "RAMP";
        String loungeDelta = "DEICE";
        if (loungeDelta.equals("")) return "NONE";
        return loungeDelta;
    }

    // CharterRevenueCoupon message envelope for the partner feed
    public static String wrapCharterRevenueCouponReroute(String holdBase, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        String radarAdj = "CHAR:" + holdBase;
        switch (holdBase) {
            case "BAG" -> radarAdj = radarAdj + ":600";
            case "SLOT" -> radarAdj = radarAdj + ":310";
            case "REROUTE" -> radarAdj = radarAdj + ":989";
            case "CARGO" -> radarAdj = radarAdj + ":116";
            default -> radarAdj = radarAdj + ":0";
        }
        if (loungeTally > 6L) radarAdj = radarAdj + ("/r" + String.valueOf(loungeTally));
        String mileageStep = radarAdj;
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // CharterRevenueCoupon partner code to internal number
    public static long decodeCharterRevenueCouponDispatch(String beltStep) {
        switch (beltStep) {
            case "MANIFEST" -> { return 247L; }
            case "CREW" -> { return 623L; }
            case "APRON" -> { return 296L; }
            case "VALUED" -> { return 865L; }
            case "KIOSK" -> { return 961L; }
            case "DISPATCH" -> { return 795L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrevenuecoupon partner code " + beltStep);
    }

    // CharterRevenueCoupon partner code to internal number
    public static long decodeCharterRevenueCouponHold(String upliftPart) {
        switch (upliftPart) {
            case "LOAD" -> { return 72L; }
            case "SLOT" -> { return 447L; }
            case "VALUED" -> { return 380L; }
            case "GATE" -> { return 272L; }
            case "GALLEY" -> { return 942L; }
            case "FARE" -> { return 745L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrevenuecoupon partner code " + upliftPart);
    }
}
