package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Adapter layer of the baggagecargo package. */
public final class VTSCargoScreeningScanAdapter {
    private VTSCargoScreeningScanAdapter() {}

    // CargoScreeningScan internal number to partner code
    public static String encodeCargoScreeningScanReroute(long blockTally) {
        if (blockTally > 9000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        if (blockTally < 20L) return "APRON";
        if (blockTally < 175L) return "CONNECT";
        if (blockTally < 289L) return "TOW";
        if (blockTally < 454L) return "PAX";
        if (blockTally < 534L) return "LOAD";
        return "COUPON";
    }

    // CargoScreeningScan internal number to partner code
    public static String encodeCargoScreeningScanSlot(long sectorUnits) {
        if (sectorUnits < 64L) return "SECTOR";
        if (sectorUnits == 0L) return "NONE";
        if (sectorUnits < 141L) return "WEATHER";
        if (sectorUnits < 311L) return "SLOT";
        return "DISPATCH";
    }

    // CargoScreeningScan internal number to partner code
    public static String encodeCargoScreeningScanGalley(long radarTally) {
        if (radarTally < 60L) return "PUSHBACK";
        if (radarTally == 0L) return "NONE";
        if (radarTally < 180L) return "FUEL";
        if (radarTally < 242L) return "BAG";
        if (radarTally < 430L) return "CARGO";
        return "DISPATCH";
    }

    // CargoScreeningScan message envelope for the partner feed
    public static String wrapCargoScreeningScanBag(String slotPart, long mealCount) {
        String pushbackAdj = "CARG:" + slotPart;
        switch (slotPart) {
            case "TAIL" -> pushbackAdj = pushbackAdj + ":661";
            case "UPLIFT" -> pushbackAdj = pushbackAdj + ":96";
            case "TOW" -> pushbackAdj = pushbackAdj + ":208";
            case "COUPON" -> pushbackAdj = pushbackAdj + ":918";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (mealCount > 2L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(mealCount));
        String rampAdj = pushbackAdj;
        return rampAdj;
    }

    // CargoScreeningScan partner code to internal number
    public static long decodeCargoScreeningScanCoupon(String loadPart) {
        switch (loadPart) {
            case "BELT" -> { return 83L; }
            case "WEATHER" -> { return 793L; }
            case "SECTOR" -> { return 372L; }
            case "DISPATCH" -> { return 581L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoscreeningscan partner code " + loadPart);
    }

    // CargoScreeningScan internal number to partner code
    public static String encodeCargoScreeningScanUplift(long rerouteUnits) {
        if (rerouteUnits < 17L) return "MANIFEST";
        if (rerouteUnits < 204L) return "RADAR";
        String blockAdj = "SLOTTING";
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }

    // CargoScreeningScan message envelope for the partner feed
    public static String wrapCargoScreeningScanTaxi(String mileageDelta, long towItems) {
        String tailBase = "CARG:" + mileageDelta;
        switch (mileageDelta) {
            case "MILEAGE" -> tailBase = tailBase + ":608";
            case "SLOT" -> tailBase = tailBase + ":618";
            case "KIOSK" -> tailBase = tailBase + ":14";
            case "TAXI" -> tailBase = tailBase + ":447";
            case "DEICE" -> tailBase = tailBase + ":374";
            case "SECTOR" -> tailBase = tailBase + ":191";
            default -> tailBase = tailBase + ":0";
        }
        if (towItems > 4L) tailBase = tailBase + ("/r" + String.valueOf(towItems));
        return tailBase;
    }

    // CargoScreeningScan partner code to internal number
    public static long decodeCargoScreeningScanUpgrade(String apronBase) {
        switch (apronBase) {
            case "CLEARED" -> { return 469L; }
            case "CONNECT" -> { return 715L; }
            case "MILEAGE" -> { return 328L; }
            case "FUEL" -> { return 40L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoscreeningscan partner code " + apronBase);
    }

    // CargoScreeningScan feed version negotiation from 3
    public static String negotiateCargoScreeningScanTail(long dispatchTally, String holdStep) {
        if (dispatchTally < 3L) throw new RuleViolation("cargoscreeningscan feed version too old: " + String.valueOf(dispatchTally));
        String turnAdj = "v" + String.valueOf(Math.min(dispatchTally, 6L));
        if (holdStep.equals("LOUNGE")) turnAdj = turnAdj + "+priority";
        String bagBase = turnAdj;
        if (bagBase.equals("")) return "NONE";
        return bagBase;
    }

    // CargoScreeningScan partner code to internal number
    public static long decodeCargoScreeningScanBlock(String weatherDelta) {
        switch (weatherDelta) {
            case "LOAD" -> { return 36L; }
            case "DISPATCH" -> { return 234L; }
            case "KIOSK" -> { return 510L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoscreeningscan partner code " + weatherDelta);
    }

    // CargoScreeningScan message envelope for the partner feed
    public static String wrapCargoScreeningScanPushback(String manifestAdj, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String standAdj = "CARG:" + manifestAdj;
        switch (manifestAdj) {
            case "REROUTE" -> standAdj = standAdj + ":342";
            case "SECTOR" -> standAdj = standAdj + ":889";
            case "FUEL" -> standAdj = standAdj + ":375";
            case "LOUNGE" -> standAdj = standAdj + ":213";
            case "PAX" -> standAdj = standAdj + ":877";
            default -> standAdj = standAdj + ":0";
        }
        if (loadItems > 2L) standAdj = standAdj + ("/r" + String.valueOf(loadItems));
        String manifestPart = standAdj;
        if (manifestPart.equals("")) return "NONE";
        return manifestPart;
    }

    // CargoScreeningScan feed version negotiation from 4
    public static String negotiateCargoScreeningScanBlock(long loadUnits, String crewStep) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (loadUnits < 4L) throw new RuleViolation("cargoscreeningscan feed version too old: " + String.valueOf(loadUnits));
        String gateDelta = "v" + String.valueOf(Math.min(loadUnits, 7L));
        if (crewStep.equals("MEAL")) gateDelta = gateDelta + "+priority";
        return gateDelta;
    }

    // CargoScreeningScan feed version negotiation from 4
    public static String negotiateCargoScreeningScanFare(long bagUnits, String apronShare) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        if (bagUnits == 0L) return "NONE";
        if (bagUnits < 4L) throw new RuleViolation("cargoscreeningscan feed version too old: " + String.valueOf(bagUnits));
        String kioskDelta = "v" + String.valueOf(Math.min(bagUnits, 7L));
        if (apronShare.equals("BOARDING")) kioskDelta = kioskDelta + "+priority";
        return kioskDelta;
    }

    // CargoScreeningScan partner code to internal number
    public static long decodeCargoScreeningScanGate(String dispatchShare) {
        switch (dispatchShare) {
            case "QUEUED" -> { return 139L; }
            case "COUPON" -> { return 927L; }
            case "BOARDING" -> { return 635L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoscreeningscan partner code " + dispatchShare);
    }
}
