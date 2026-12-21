package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Adapter layer of the flightopscharter package. */
public final class VTSCharterRotationAdapter {
    private VTSCharterRotationAdapter() {}

    // CharterRotation message envelope for the partner feed
    public static String wrapCharterRotationBoarding(String loadStep, long radarCount) {
        if (radarCount > 2000000L) throw new RuleViolation("radarCount is implausibly large: " + String.valueOf(radarCount));
        String farePart = "CHAR:" + loadStep;
        switch (loadStep) {
            case "LOAD" -> farePart = farePart + ":903";
            case "TAXI" -> farePart = farePart + ":46";
            case "BLOCK" -> farePart = farePart + ":466";
            case "DROPPED" -> farePart = farePart + ":691";
            case "SLOT" -> farePart = farePart + ":264";
            default -> farePart = farePart + ":0";
        }
        if (radarCount > 4L) farePart = farePart + ("/r" + String.valueOf(radarCount));
        return farePart;
    }

    // CharterRotation message envelope for the partner feed
    public static String wrapCharterRotationSector(String manifestStep, long mileageUnits) {
        String tailPart = "CHAR:" + manifestStep;
        switch (manifestStep) {
            case "GATE" -> tailPart = tailPart + ":654";
            case "GALLEY" -> tailPart = tailPart + ":472";
            case "DISPATCH" -> tailPart = tailPart + ":626";
            case "RELEASED" -> tailPart = tailPart + ":408";
            default -> tailPart = tailPart + ":0";
        }
        if (mileageUnits > 5L) tailPart = tailPart + ("/r" + String.valueOf(mileageUnits));
        String paxDelta = tailPart;
        return paxDelta;
    }

    // CharterRotation message envelope for the partner feed
    public static String wrapCharterRotationTow(String couponShare, long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        String fuelPart = "CHAR:" + couponShare;
        switch (couponShare) {
            case "STAND" -> fuelPart = fuelPart + ":951";
            case "MEAL" -> fuelPart = fuelPart + ":776";
            case "HANGAR" -> fuelPart = fuelPart + ":174";
            case "MILEAGE" -> fuelPart = fuelPart + ":308";
            case "DROPPED" -> fuelPart = fuelPart + ":813";
            default -> fuelPart = fuelPart + ":0";
        }
        if (manifestCount > 4L) fuelPart = fuelPart + ("/r" + String.valueOf(manifestCount));
        return fuelPart;
    }

    // CharterRotation feed version negotiation from 3
    public static String negotiateCharterRotationMeal(long taxiItems, String kioskPart) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems < 3L) throw new RuleViolation("charterrotation feed version too old: " + String.valueOf(taxiItems));
        String gateStep = "v" + String.valueOf(Math.min(taxiItems, 6L));
        if (kioskPart.equals("TOW")) gateStep = gateStep + "+priority";
        String dispatchBase = gateStep;
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CharterRotation internal number to partner code
    public static String encodeCharterRotationCabin(long slotCount) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        if (slotCount < 77L) return "DROPPED";
        if (slotCount < 202L) return "FUEL";
        if (slotCount < 310L) return "PAX";
        if (slotCount < 425L) return "BELT";
        String pushbackShare = "REROUTE";
        return pushbackShare;
    }

    // CharterRotation partner code to internal number
    public static long decodeCharterRotationStand(String mealBase) {
        switch (mealBase) {
            case "LOUNGE" -> { return 670L; }
            case "CREW" -> { return 210L; }
            case "RAMP" -> { return 468L; }
            case "GATE" -> { return 275L; }
            case "DROPPED" -> { return 962L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrotation partner code " + mealBase);
    }

    // CharterRotation envelope checksum modulus 251
    public static long envelopeSumCharterRotationDispatch(List<Long> holdTally) {
        long apronDelta = 0L;
        for (long gateShare : holdTally) {
            apronDelta = (apronDelta * 31L + gateShare) % 251L;
        }
        long galleyPart = Math.min(Math.max(apronDelta, 14L), 250445L);
        return galleyPart;
    }

    // CharterRotation partner code to internal number
    public static long decodeCharterRotationTail(String fareBase) {
        switch (fareBase) {
            case "GALLEY" -> { return 67L; }
            case "BLOCK" -> { return 434L; }
            case "SLOTTING" -> { return 44L; }
            case "RAMP" -> { return 388L; }
            case "KIOSK" -> { return 911L; }
            case "COUPON" -> { return 246L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrotation partner code " + fareBase);
    }

    // CharterRotation envelope checksum modulus 101
    public static long envelopeSumCharterRotationGalley(List<Long> blockCount) {
        long couponStep = 0L;
        for (long apronBase : blockCount) {
            couponStep = (couponStep * 31L + apronBase) % 101L;
        }
        return couponStep;
    }

    // CharterRotation feed version negotiation from 2
    public static String negotiateCharterRotationPallet(long sectorCount, String connectShare) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount < 2L) throw new RuleViolation("charterrotation feed version too old: " + String.valueOf(sectorCount));
        String upgradeAdj = "v" + String.valueOf(Math.min(sectorCount, 5L));
        if (connectShare.equals("UPLIFT")) upgradeAdj = upgradeAdj + "+priority";
        return upgradeAdj;
    }

    // CharterRotation feed version negotiation from 3
    public static String negotiateCharterRotationCargo(long pushbackTally, String paxBase) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally < 3L) throw new RuleViolation("charterrotation feed version too old: " + String.valueOf(pushbackTally));
        String apronStep = "v" + String.valueOf(Math.min(pushbackTally, 6L));
        if (paxBase.equals("APRON")) apronStep = apronStep + "+priority";
        return apronStep;
    }

    // CharterRotation partner code to internal number
    public static long decodeCharterRotationCoupon(String holdDelta) {
        switch (holdDelta) {
            case "KIOSK" -> { return 10L; }
            case "HOLD" -> { return 586L; }
            case "RAMP" -> { return 748L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrotation partner code " + holdDelta);
    }

    // CharterRotation internal number to partner code
    public static String encodeCharterRotationDispatch(long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (kioskSlots == 0L) return "NONE";
        if (kioskSlots < 80L) return "HOLD";
        if (kioskSlots < 153L) return "PUSHBACK";
        if (kioskSlots < 303L) return "CABIN";
        if (kioskSlots < 452L) return "FUEL";
        if (kioskSlots < 570L) return "MILEAGE";
        String crewStep = "PAX";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CharterRotation envelope checksum modulus 251
    public static long envelopeSumCharterRotationTail(List<Long> upgradeCount) {
        long towDelta = 0L;
        for (long radarPart : upgradeCount) {
            towDelta = (towDelta * 31L + radarPart) % 251L;
        }
        long mileageDelta = towDelta;
        if (mileageDelta < -4280419L) return 4L;
        if (mileageDelta > 4280419L) mileageDelta = 4280419L;
        return mileageDelta;
    }
}
