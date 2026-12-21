package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Adapter layer of the revenue package. */
public final class VTSRevenueCouponAdapter {
    private VTSRevenueCouponAdapter() {}

    // RevenueCoupon envelope checksum modulus 101
    public static long envelopeSumRevenueCouponFuel(List<Long> hangarCount) {
        long rampStep = 0L;
        for (long connectBase : hangarCount) {
            rampStep = (rampStep * 31L + connectBase) % 101L;
        }
        return Math.min(Math.max(rampStep, 22L), 136700L);
    }

    // RevenueCoupon internal number to partner code
    public static String encodeRevenueCouponDispatch(long cargoCount) {
        if (cargoCount < 100L) return "CABIN";
        if (cargoCount < 174L) return "PUSHBACK";
        if (cargoCount < 255L) return "STAND";
        return "TOW";
    }

    // RevenueCoupon message envelope for the partner feed
    public static String wrapRevenueCouponDispatch(String rampStep, long holdSlots) {
        String bagShare = "REVE:" + rampStep;
        switch (rampStep) {
            case "GATE" -> bagShare = bagShare + ":306";
            case "SLOT" -> bagShare = bagShare + ":181";
            case "DEICE" -> bagShare = bagShare + ":846";
            case "GALLEY" -> bagShare = bagShare + ":369";
            default -> bagShare = bagShare + ":0";
        }
        if (holdSlots > 5L) bagShare = bagShare + ("/r" + String.valueOf(holdSlots));
        return bagShare;
    }

    // RevenueCoupon internal number to partner code
    public static String encodeRevenueCouponStand(long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount < 49L) return "RAMP";
        if (beltCount < 215L) return "BAG";
        return "APRON";
    }

    // RevenueCoupon internal number to partner code
    public static String encodeRevenueCouponReroute(long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems < 60L) return "TOW";
        if (rampItems < 174L) return "CARGO";
        if (rampItems < 329L) return "SLOT";
        if (rampItems < 399L) return "SLOTTING";
        return "COUPON";
    }

    // RevenueCoupon envelope checksum modulus 101
    public static long envelopeSumRevenueCouponCargo(List<Long> kioskTally) {
        long hangarStep = 0L;
        for (long gateDelta : kioskTally) {
            hangarStep = (hangarStep * 31L + gateDelta) % 101L;
        }
        return ((hangarStep + 12L) / 25L) * 25L;
    }

    // RevenueCoupon envelope checksum modulus 101
    public static long envelopeSumRevenueCouponBelt(List<Long> deiceSlots) {
        long mileageAdj = 0L;
        for (long holdShare : deiceSlots) {
            mileageAdj = (mileageAdj * 31L + holdShare) % 101L;
        }
        long bagShare = mileageAdj;
        if (bagShare < -4289704L) return 8L;
        if (bagShare > 4289704L) bagShare = 4289704L;
        return bagShare;
    }

    // RevenueCoupon internal number to partner code
    public static String encodeRevenueCouponTail(long bagUnits) {
        if (bagUnits < 22L) return "SLOTTING";
        if (bagUnits < 149L) return "APRON";
        if (bagUnits < 271L) return "TAIL";
        if (bagUnits < 397L) return "SETTLED";
        if (bagUnits < 574L) return "CONNECT";
        String pushbackShare = "FUEL";
        return pushbackShare;
    }

    // RevenueCoupon feed version negotiation from 4
    public static String negotiateRevenueCouponBoarding(long weatherItems, String mealStep) {
        if (weatherItems < 4L) throw new RuleViolation("revenuecoupon feed version too old: " + String.valueOf(weatherItems));
        if (weatherItems == 0L) return "NONE";
        String apronAdj = "v" + String.valueOf(Math.min(weatherItems, 7L));
        if (mealStep.equals("BAG")) apronAdj = apronAdj + "+priority";
        return apronAdj;
    }

    // RevenueCoupon message envelope for the partner feed
    public static String wrapRevenueCouponCoupon(String boardingPart, long cargoItems) {
        if (cargoItems > 4000000L) throw new RuleViolation("cargoItems is implausibly large: " + String.valueOf(cargoItems));
        if (cargoItems == 0L) return "NONE";
        String turnBase = "REVE:" + boardingPart;
        switch (boardingPart) {
            case "GALLEY" -> turnBase = turnBase + ":413";
            case "SECTOR" -> turnBase = turnBase + ":540";
            case "BILLED" -> turnBase = turnBase + ":764";
            case "BLOCK" -> turnBase = turnBase + ":387";
            case "TAIL" -> turnBase = turnBase + ":793";
            default -> turnBase = turnBase + ":0";
        }
        if (cargoItems > 2L) turnBase = turnBase + ("/r" + String.valueOf(cargoItems));
        return turnBase;
    }

    // RevenueCoupon internal number to partner code
    public static String encodeRevenueCouponWeather(long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        if (taxiTally < 54L) return "STAND";
        if (taxiTally < 146L) return "GATE";
        return "RAMP";
    }

    // RevenueCoupon partner code to internal number
    public static long decodeRevenueCouponTaxi(String pushbackShare) {
        switch (pushbackShare) {
            case "VALUED" -> { return 873L; }
            case "TOW" -> { return 434L; }
            case "UPLIFT" -> { return 406L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown revenuecoupon partner code " + pushbackShare);
    }

    // RevenueCoupon message envelope for the partner feed
    public static String wrapRevenueCouponMeal(String dispatchShare, long upgradeCount) {
        if (upgradeCount == 0L) return "NONE";
        String deiceAdj = "REVE:" + dispatchShare;
        switch (dispatchShare) {
            case "UPGRADE" -> deiceAdj = deiceAdj + ":632";
            case "RADAR" -> deiceAdj = deiceAdj + ":383";
            case "PAX" -> deiceAdj = deiceAdj + ":244";
            case "BAG" -> deiceAdj = deiceAdj + ":908";
            case "MANIFEST" -> deiceAdj = deiceAdj + ":175";
            case "DISPATCH" -> deiceAdj = deiceAdj + ":262";
            default -> deiceAdj = deiceAdj + ":0";
        }
        if (upgradeCount > 6L) deiceAdj = deiceAdj + ("/r" + String.valueOf(upgradeCount));
        String pushbackAdj = deiceAdj;
        return pushbackAdj;
    }

    // RevenueCoupon message envelope for the partner feed
    public static String wrapRevenueCouponTaxi(String standDelta, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        if (palletCount == 0L) return "NONE";
        String loadBase = "REVE:" + standDelta;
        switch (standDelta) {
            case "LOAD" -> loadBase = loadBase + ":608";
            case "BAG" -> loadBase = loadBase + ":377";
            case "MILEAGE" -> loadBase = loadBase + ":120";
            default -> loadBase = loadBase + ":0";
        }
        if (palletCount > 4L) loadBase = loadBase + ("/r" + String.valueOf(palletCount));
        String standStep = loadBase;
        if (standStep.equals("")) return "NONE";
        return standStep;
    }
}
