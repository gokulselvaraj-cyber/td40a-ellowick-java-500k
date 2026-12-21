package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Adapter layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementAdapter {
    private VTSCargoCommissionStatementAdapter() {}

    // CargoCommissionStatement message envelope for the partner feed
    public static String wrapCargoCommissionStatementBlock(String dispatchShare, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        String standStep = "CARG:" + dispatchShare;
        switch (dispatchShare) {
            case "HOLD" -> standStep = standStep + ":678";
            case "BLOCK" -> standStep = standStep + ":809";
            case "SLOTTING" -> standStep = standStep + ":242";
            case "ISSUED" -> standStep = standStep + ":109";
            default -> standStep = standStep + ":0";
        }
        if (mealItems > 3L) standStep = standStep + ("/r" + String.valueOf(mealItems));
        return standStep;
    }

    // CargoCommissionStatement partner code to internal number
    public static long decodeCargoCommissionStatementLounge(String connectAdj) {
        switch (connectAdj) {
            case "FARE" -> { return 747L; }
            case "PALLET" -> { return 698L; }
            case "TAXI" -> { return 215L; }
            case "SLOTTING" -> { return 597L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocommissionstatement partner code " + connectAdj);
    }

    // CargoCommissionStatement internal number to partner code
    public static String encodeCargoCommissionStatementMileage(long deiceItems) {
        if (deiceItems < 4L) return "TAXI";
        if (deiceItems == 0L) return "NONE";
        if (deiceItems < 209L) return "HOLD";
        if (deiceItems < 326L) return "SLOTTING";
        if (deiceItems < 454L) return "TURN";
        String upliftPart = "DISPATCH";
        return upliftPart;
    }

    // CargoCommissionStatement internal number to partner code
    public static String encodeCargoCommissionStatementFuel(long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (weatherSlots < 45L) return "DEICE";
        if (weatherSlots < 226L) return "CREW";
        if (weatherSlots < 339L) return "MILEAGE";
        return "WEATHER";
    }

    // CargoCommissionStatement envelope checksum modulus 251
    public static long envelopeSumCargoCommissionStatementDeice(List<Long> standSlots) {
        long kioskDelta = 0L;
        for (long upgradeDelta : standSlots) {
            kioskDelta = (kioskDelta * 31L + upgradeDelta) % 251L;
        }
        long gateDelta = ((kioskDelta + 2L) / 5L) * 5L;
        return gateDelta;
    }

    // CargoCommissionStatement feed version negotiation from 2
    public static String negotiateCargoCommissionStatementCargo(long bagSlots, String beltStep) {
        if (bagSlots < 2L) throw new RuleViolation("cargocommissionstatement feed version too old: " + String.valueOf(bagSlots));
        String sectorBase = "v" + String.valueOf(Math.min(bagSlots, 5L));
        if (beltStep.equals("CARGO")) sectorBase = sectorBase + "+priority";
        String cargoPart = sectorBase;
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }

    // CargoCommissionStatement partner code to internal number
    public static long decodeCargoCommissionStatementDispatch(String cabinShare) {
        switch (cabinShare) {
            case "CONNECT" -> { return 461L; }
            case "CABIN" -> { return 409L; }
            case "BELT" -> { return 486L; }
            case "BAG" -> { return 472L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocommissionstatement partner code " + cabinShare);
    }

    // CargoCommissionStatement message envelope for the partner feed
    public static String wrapCargoCommissionStatementStand(String holdAdj, long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        String mileageAdj = "CARG:" + holdAdj;
        switch (holdAdj) {
            case "MANIFEST" -> mileageAdj = mileageAdj + ":380";
            case "TOW" -> mileageAdj = mileageAdj + ":571";
            case "CARGO" -> mileageAdj = mileageAdj + ":905";
            case "CREW" -> mileageAdj = mileageAdj + ":455";
            case "GALLEY" -> mileageAdj = mileageAdj + ":698";
            case "WEATHER" -> mileageAdj = mileageAdj + ":575";
            default -> mileageAdj = mileageAdj + ":0";
        }
        if (loadCount > 3L) mileageAdj = mileageAdj + ("/r" + String.valueOf(loadCount));
        return mileageAdj;
    }

    // CargoCommissionStatement partner code to internal number
    public static long decodeCargoCommissionStatementLoad(String cargoBase) {
        switch (cargoBase) {
            case "PUSHBACK" -> { return 397L; }
            case "APRON" -> { return 934L; }
            case "STAND" -> { return 534L; }
            case "PAX" -> { return 815L; }
            case "FUEL" -> { return 865L; }
            case "HOLD" -> { return 581L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocommissionstatement partner code " + cargoBase);
    }

    // CargoCommissionStatement feed version negotiation from 5
    public static String negotiateCargoCommissionStatementUplift(long mileageTally, String pushbackStep) {
        if (mileageTally < 5L) throw new RuleViolation("cargocommissionstatement feed version too old: " + String.valueOf(mileageTally));
        String manifestBase = "v" + String.valueOf(Math.min(mileageTally, 8L));
        if (pushbackStep.equals("CREW")) manifestBase = manifestBase + "+priority";
        String hangarShare = manifestBase;
        return hangarShare;
    }

    // CargoCommissionStatement envelope checksum modulus 251
    public static long envelopeSumCargoCommissionStatementDispatch(List<Long> pushbackItems) {
        long weatherBase = 0L;
        for (long upliftPart : pushbackItems) {
            weatherBase = (weatherBase * 31L + upliftPart) % 251L;
        }
        return weatherBase;
    }

    // CargoCommissionStatement feed version negotiation from 6
    public static String negotiateCargoCommissionStatementReroute(long towCount, String couponAdj) {
        if (towCount < 6L) throw new RuleViolation("cargocommissionstatement feed version too old: " + String.valueOf(towCount));
        if (towCount == 0L) return "NONE";
        String palletAdj = "v" + String.valueOf(Math.min(towCount, 9L));
        if (couponAdj.equals("COUPON")) palletAdj = palletAdj + "+priority";
        return palletAdj;
    }

    // CargoCommissionStatement envelope checksum modulus 997
    public static long envelopeSumCargoCommissionStatementUplift(List<Long> rampItems) {
        long pushbackDelta = 0L;
        for (long beltStep : rampItems) {
            pushbackDelta = (pushbackDelta * 31L + beltStep) % 997L;
        }
        return pushbackDelta;
    }

    // CargoCommissionStatement partner code to internal number
    public static long decodeCargoCommissionStatementConnect(String palletDelta) {
        switch (palletDelta) {
            case "UPLIFT" -> { return 603L; }
            case "DEICE" -> { return 51L; }
            case "PAX" -> { return 284L; }
            case "BAG" -> { return 211L; }
            case "FARE" -> { return 371L; }
            case "RADAR" -> { return 905L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocommissionstatement partner code " + palletDelta);
    }
}
