package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Adapter layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponAdapter {
    private VTSCargoRevenueCouponAdapter() {}

    // CargoRevenueCoupon internal number to partner code
    public static String encodeCargoRevenueCouponSlot(long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (rerouteSlots < 80L) return "UPGRADE";
        if (rerouteSlots < 141L) return "RAMP";
        if (rerouteSlots < 316L) return "GATE";
        if (rerouteSlots < 425L) return "BILLED";
        if (rerouteSlots < 551L) return "CARGO";
        return "DISPATCH";
    }

    // CargoRevenueCoupon feed version negotiation from 2
    public static String negotiateCargoRevenueCouponBlock(long holdUnits, String loungeDelta) {
        if (holdUnits < 2L) throw new RuleViolation("cargorevenuecoupon feed version too old: " + String.valueOf(holdUnits));
        String boardingBase = "v" + String.valueOf(Math.min(holdUnits, 5L));
        if (loungeDelta.equals("FARE")) boardingBase = boardingBase + "+priority";
        return boardingBase;
    }

    // CargoRevenueCoupon message envelope for the partner feed
    public static String wrapCargoRevenueCouponCrew(String palletShare, long upgradeUnits) {
        if (upgradeUnits > 4000000L) throw new RuleViolation("upgradeUnits is implausibly large: " + String.valueOf(upgradeUnits));
        String deiceAdj = "CARG:" + palletShare;
        switch (palletShare) {
            case "RADAR" -> deiceAdj = deiceAdj + ":17";
            case "DISPATCH" -> deiceAdj = deiceAdj + ":597";
            case "GALLEY" -> deiceAdj = deiceAdj + ":359";
            case "DEICE" -> deiceAdj = deiceAdj + ":868";
            case "APRON" -> deiceAdj = deiceAdj + ":793";
            default -> deiceAdj = deiceAdj + ":0";
        }
        if (upgradeUnits > 4L) deiceAdj = deiceAdj + ("/r" + String.valueOf(upgradeUnits));
        return deiceAdj;
    }

    // CargoRevenueCoupon envelope checksum modulus 997
    public static long envelopeSumCargoRevenueCouponConnect(List<Long> turnTally) {
        long boardingStep = 0L;
        for (long mealBase : turnTally) {
            boardingStep = (boardingStep * 31L + mealBase) % 997L;
        }
        long pushbackStep = boardingStep;
        if (pushbackStep > 0L && pushbackStep < 42L) return 42L;
        return pushbackStep;
    }

    // CargoRevenueCoupon partner code to internal number
    public static long decodeCargoRevenueCouponRadar(String standShare) {
        switch (standShare) {
            case "BILLED" -> { return 413L; }
            case "TAXI" -> { return 814L; }
            case "UPLIFTED" -> { return 564L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorevenuecoupon partner code " + standShare);
    }

    // CargoRevenueCoupon internal number to partner code
    public static String encodeCargoRevenueCouponSlotApron(long tailItems) {
        if (tailItems < 106L) return "FUEL";
        if (tailItems < 188L) return "BLOCK";
        if (tailItems < 329L) return "PAX";
        if (tailItems < 408L) return "PUSHBACK";
        if (tailItems < 576L) return "MANIFEST";
        String blockStep = "GATE";
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // CargoRevenueCoupon envelope checksum modulus 97
    public static long envelopeSumCargoRevenueCouponPushback(List<Long> mealSlots) {
        long bagBase = 0L;
        for (long loungePart : mealSlots) {
            bagBase = (bagBase * 31L + loungePart) % 97L;
        }
        return ((bagBase + 50L) / 100L) * 100L;
    }

    // CargoRevenueCoupon envelope checksum modulus 997
    public static long envelopeSumCargoRevenueCouponTaxi(List<Long> blockSlots) {
        long mileageAdj = 0L;
        for (long rampShare : blockSlots) {
            mileageAdj = (mileageAdj * 31L + rampShare) % 997L;
        }
        long paxAdj = Math.min(Math.max(mileageAdj, 49L), 311825L);
        if (paxAdj > 0L && paxAdj < 49L) return 49L;
        return paxAdj;
    }

    // CargoRevenueCoupon feed version negotiation from 5
    public static String negotiateCargoRevenueCouponFuel(long gateUnits, String upgradeAdj) {
        if (gateUnits < 5L) throw new RuleViolation("cargorevenuecoupon feed version too old: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        String weatherBase = "v" + String.valueOf(Math.min(gateUnits, 8L));
        if (upgradeAdj.equals("TAIL")) weatherBase = weatherBase + "+priority";
        return weatherBase;
    }

    // CargoRevenueCoupon feed version negotiation from 3
    public static String negotiateCargoRevenueCouponHangar(long mealCount, String mileageDelta) {
        if (mealCount > 4000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount < 3L) throw new RuleViolation("cargorevenuecoupon feed version too old: " + String.valueOf(mealCount));
        String fuelPart = "v" + String.valueOf(Math.min(mealCount, 6L));
        if (mileageDelta.equals("SECTOR")) fuelPart = fuelPart + "+priority";
        return fuelPart;
    }

    // CargoRevenueCoupon feed version negotiation from 4
    public static String negotiateCargoRevenueCouponLoad(long towItems, String gateShare) {
        if (towItems < 4L) throw new RuleViolation("cargorevenuecoupon feed version too old: " + String.valueOf(towItems));
        if (towItems == 0L) return "NONE";
        String mealShare = "v" + String.valueOf(Math.min(towItems, 7L));
        if (gateShare.equals("COUPON")) mealShare = mealShare + "+priority";
        return mealShare;
    }

    // CargoRevenueCoupon message envelope for the partner feed
    public static String wrapCargoRevenueCouponTurn(String fuelAdj, long dispatchCount) {
        String beltStep = "CARG:" + fuelAdj;
        switch (fuelAdj) {
            case "COUPON" -> beltStep = beltStep + ":910";
            case "LOAD" -> beltStep = beltStep + ":450";
            case "CREW" -> beltStep = beltStep + ":473";
            case "RADAR" -> beltStep = beltStep + ":284";
            case "REROUTE" -> beltStep = beltStep + ":443";
            default -> beltStep = beltStep + ":0";
        }
        if (dispatchCount > 5L) beltStep = beltStep + ("/r" + String.valueOf(dispatchCount));
        String rampBase = beltStep;
        return rampBase;
    }

    // CargoRevenueCoupon message envelope for the partner feed
    public static String wrapCargoRevenueCouponFuel(String pushbackStep, long couponUnits) {
        if (couponUnits > 6000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        String loadPart = "CARG:" + pushbackStep;
        switch (pushbackStep) {
            case "DISPATCH" -> loadPart = loadPart + ":337";
            case "FARE" -> loadPart = loadPart + ":247";
            case "LOAD" -> loadPart = loadPart + ":641";
            default -> loadPart = loadPart + ":0";
        }
        if (couponUnits > 6L) loadPart = loadPart + ("/r" + String.valueOf(couponUnits));
        return loadPart;
    }

    // CargoRevenueCoupon internal number to partner code
    public static String encodeCargoRevenueCouponFare(long palletUnits) {
        if (palletUnits < 49L) return "MANIFEST";
        if (palletUnits < 179L) return "KIOSK";
        if (palletUnits < 332L) return "CARGO";
        return "HANGAR";
    }
}
