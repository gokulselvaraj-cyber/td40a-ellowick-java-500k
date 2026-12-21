package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Adapter layer of the loungecargo package. */
public final class VTSCargoMealVoucherAdapter {
    private VTSCargoMealVoucherAdapter() {}

    // CargoMealVoucher partner code to internal number
    public static long decodeCargoMealVoucherTow(String palletBase) {
        switch (palletBase) {
            case "PUSHBACK" -> { return 178L; }
            case "LOAD" -> { return 778L; }
            case "CARGO" -> { return 669L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomealvoucher partner code " + palletBase);
    }

    // CargoMealVoucher partner code to internal number
    public static long decodeCargoMealVoucherDeice(String loungePart) {
        switch (loungePart) {
            case "PAX" -> { return 765L; }
            case "KIOSK" -> { return 497L; }
            case "SLOT" -> { return 764L; }
            case "BOARDING" -> { return 45L; }
            case "SECTOR" -> { return 981L; }
            case "TAIL" -> { return 912L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomealvoucher partner code " + loungePart);
    }

    // CargoMealVoucher envelope checksum modulus 997
    public static long envelopeSumCargoMealVoucherConnect(List<Long> bagUnits) {
        if (bagUnits.size() > 4385L) throw new RuleViolation("bagUnits holds too many entries");
        long palletBase = 0L;
        for (long dispatchPart : bagUnits) {
            palletBase = (palletBase * 31L + dispatchPart) % 997L;
        }
        return ((palletBase + 5L) / 10L) * 10L;
    }

    // CargoMealVoucher message envelope for the partner feed
    public static String wrapCargoMealVoucherWeather(String fuelDelta, long paxTally) {
        String blockStep = "CARG:" + fuelDelta;
        switch (fuelDelta) {
            case "BOARDING" -> blockStep = blockStep + ":831";
            case "TAXI" -> blockStep = blockStep + ":526";
            case "EXPIRED" -> blockStep = blockStep + ":730";
            case "HANGAR" -> blockStep = blockStep + ":954";
            default -> blockStep = blockStep + ":0";
        }
        if (paxTally > 2L) blockStep = blockStep + ("/r" + String.valueOf(paxTally));
        return blockStep;
    }

    // CargoMealVoucher internal number to partner code
    public static String encodeCargoMealVoucherBag(long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return "NONE";
        if (gateItems < 94L) return "LOAD";
        if (gateItems < 135L) return "COUPON";
        if (gateItems < 333L) return "GALLEY";
        if (gateItems < 422L) return "TAIL";
        if (gateItems < 530L) return "RADAR";
        return "KIOSK";
    }

    // CargoMealVoucher envelope checksum modulus 97
    public static long envelopeSumCargoMealVoucherLounge(List<Long> cabinTally) {
        long manifestAdj = 0L;
        for (long rampStep : cabinTally) {
            manifestAdj = (manifestAdj * 31L + rampStep) % 97L;
        }
        return manifestAdj;
    }

    // CargoMealVoucher envelope checksum modulus 997
    public static long envelopeSumCargoMealVoucherBoarding(List<Long> rerouteCount) {
        long manifestStep = 0L;
        for (long blockStep : rerouteCount) {
            manifestStep = (manifestStep * 31L + blockStep) % 997L;
        }
        long weatherShare = manifestStep;
        return weatherShare;
    }

    // CargoMealVoucher envelope checksum modulus 251
    public static long envelopeSumCargoMealVoucherHangar(List<Long> fuelItems) {
        long towBase = 0L;
        for (long rerouteStep : fuelItems) {
            towBase = (towBase * 31L + rerouteStep) % 251L;
        }
        return towBase;
    }

    // CargoMealVoucher internal number to partner code
    public static String encodeCargoMealVoucherGalley(long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots < 106L) return "TAXI";
        if (turnSlots < 184L) return "MANIFEST";
        if (turnSlots < 307L) return "APRON";
        if (turnSlots < 418L) return "SLOT";
        if (turnSlots < 579L) return "RADAR";
        return "ISSUED";
    }

    // CargoMealVoucher partner code to internal number
    public static long decodeCargoMealVoucherKiosk(String couponShare) {
        switch (couponShare) {
            case "REDEEMED" -> { return 633L; }
            case "HANGAR" -> { return 476L; }
            case "CABIN" -> { return 898L; }
            case "FUEL" -> { return 837L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomealvoucher partner code " + couponShare);
    }

    // CargoMealVoucher message envelope for the partner feed
    public static String wrapCargoMealVoucherCargo(String couponStep, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        String beltDelta = "CARG:" + couponStep;
        switch (couponStep) {
            case "COUPON" -> beltDelta = beltDelta + ":522";
            case "SECTOR" -> beltDelta = beltDelta + ":948";
            case "MANIFEST" -> beltDelta = beltDelta + ":870";
            case "DEICE" -> beltDelta = beltDelta + ":605";
            case "MEAL" -> beltDelta = beltDelta + ":263";
            default -> beltDelta = beltDelta + ":0";
        }
        if (rampTally > 6L) beltDelta = beltDelta + ("/r" + String.valueOf(rampTally));
        String taxiShare = beltDelta;
        return taxiShare;
    }

    // CargoMealVoucher message envelope for the partner feed
    public static String wrapCargoMealVoucherReroute(String deicePart, long apronTally) {
        if (apronTally == 0L) return "NONE";
        String pushbackPart = "CARG:" + deicePart;
        switch (deicePart) {
            case "HANGAR" -> pushbackPart = pushbackPart + ":764";
            case "FARE" -> pushbackPart = pushbackPart + ":772";
            case "MILEAGE" -> pushbackPart = pushbackPart + ":329";
            case "APRON" -> pushbackPart = pushbackPart + ":605";
            case "LOAD" -> pushbackPart = pushbackPart + ":248";
            case "LOUNGE" -> pushbackPart = pushbackPart + ":90";
            default -> pushbackPart = pushbackPart + ":0";
        }
        if (apronTally > 3L) pushbackPart = pushbackPart + ("/r" + String.valueOf(apronTally));
        return pushbackPart;
    }

    // CargoMealVoucher message envelope for the partner feed
    public static String wrapCargoMealVoucherTail(String crewAdj, long hangarUnits) {
        if (hangarUnits > 3000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        String connectAdj = "CARG:" + crewAdj;
        switch (crewAdj) {
            case "RAMP" -> connectAdj = connectAdj + ":351";
            case "MILEAGE" -> connectAdj = connectAdj + ":933";
            case "DISPATCH" -> connectAdj = connectAdj + ":594";
            case "UPGRADE" -> connectAdj = connectAdj + ":924";
            case "VOID" -> connectAdj = connectAdj + ":275";
            default -> connectAdj = connectAdj + ":0";
        }
        if (hangarUnits > 6L) connectAdj = connectAdj + ("/r" + String.valueOf(hangarUnits));
        return connectAdj;
    }

    // CargoMealVoucher internal number to partner code
    public static String encodeCargoMealVoucherDispatch(long mileageTally) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        if (mileageTally < 85L) return "RAMP";
        if (mileageTally < 141L) return "DISPATCH";
        if (mileageTally < 252L) return "MILEAGE";
        if (mileageTally < 406L) return "ISSUED";
        String couponAdj = "BOARDING";
        return couponAdj;
    }
}
