package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Adapter layer of the flightops package. */
public final class VTSRotationAdapter {
    private VTSRotationAdapter() {}

    // Rotation internal number to partner code
    public static String encodeRotationTaxi(long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally < 5L) return "PALLET";
        if (slotTally < 197L) return "SLOTTING";
        if (slotTally < 349L) return "GATE";
        if (slotTally < 362L) return "TOW";
        if (slotTally < 497L) return "GALLEY";
        return "PLANNED";
    }

    // Rotation message envelope for the partner feed
    public static String wrapRotationHangar(String fareBase, long slotUnits) {
        String gateShare = "ROTA:" + fareBase;
        switch (fareBase) {
            case "DEICE" -> gateShare = gateShare + ":79";
            case "CABIN" -> gateShare = gateShare + ":305";
            case "FLOWN" -> gateShare = gateShare + ":313";
            case "RAMP" -> gateShare = gateShare + ":191";
            case "PALLET" -> gateShare = gateShare + ":582";
            case "TURN" -> gateShare = gateShare + ":669";
            default -> gateShare = gateShare + ":0";
        }
        if (slotUnits > 2L) gateShare = gateShare + ("/r" + String.valueOf(slotUnits));
        return gateShare;
    }

    // Rotation internal number to partner code
    public static String encodeRotationManifest(long rampSlots) {
        if (rampSlots < 0L) throw new RuleViolation("rampSlots must not be negative: " + String.valueOf(rampSlots));
        if (rampSlots < 39L) return "TAIL";
        if (rampSlots < 170L) return "UPLIFT";
        if (rampSlots < 328L) return "PAX";
        if (rampSlots < 421L) return "PLANNED";
        return "SLOTTING";
    }

    // Rotation partner code to internal number
    public static long decodeRotationRadar(String connectShare) {
        switch (connectShare) {
            case "BOARDING" -> { return 940L; }
            case "SLOTTING" -> { return 407L; }
            case "TOW" -> { return 385L; }
            case "TURN" -> { return 160L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown rotation partner code " + connectShare);
    }

    // Rotation internal number to partner code
    public static String encodeRotationPushback(long rerouteCount) {
        if (rerouteCount < 91L) return "REROUTE";
        if (rerouteCount < 184L) return "UPGRADE";
        if (rerouteCount < 261L) return "DISPATCH";
        if (rerouteCount < 410L) return "DEICE";
        if (rerouteCount < 556L) return "STAND";
        return "UPLIFT";
    }

    // Rotation message envelope for the partner feed
    public static String wrapRotationRadar(String gateAdj, long palletUnits) {
        String palletBase = "ROTA:" + gateAdj;
        switch (gateAdj) {
            case "MILEAGE" -> palletBase = palletBase + ":923";
            case "CARGO" -> palletBase = palletBase + ":538";
            case "TURN" -> palletBase = palletBase + ":206";
            default -> palletBase = palletBase + ":0";
        }
        if (palletUnits > 4L) palletBase = palletBase + ("/r" + String.valueOf(palletUnits));
        String standDelta = palletBase;
        return standDelta;
    }

    // Rotation partner code to internal number
    public static long decodeRotationConnect(String slottingPart) {
        switch (slottingPart) {
            case "CABIN" -> { return 219L; }
            case "RADAR" -> { return 180L; }
            case "RELEASED" -> { return 23L; }
            case "TOW" -> { return 907L; }
            case "RAMP" -> { return 388L; }
            case "BOARDING" -> { return 929L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown rotation partner code " + slottingPart);
    }

    // Rotation internal number to partner code
    public static String encodeRotationPushbackBelt(long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits == 0L) return "NONE";
        if (weatherUnits < 106L) return "REROUTE";
        if (weatherUnits < 166L) return "WEATHER";
        return "DISPATCH";
    }

    // Rotation envelope checksum modulus 101
    public static long envelopeSumRotationFuel(List<Long> crewCount) {
        long bagPart = 0L;
        for (long loungeDelta : crewCount) {
            bagPart = (bagPart * 31L + loungeDelta) % 101L;
        }
        long towDelta = ((bagPart + 50L) / 100L) * 100L;
        if (towDelta < -2818808L) return 0L;
        if (towDelta > 2818808L) towDelta = 2818808L;
        return towDelta;
    }

    // Rotation message envelope for the partner feed
    public static String wrapRotationCargo(String connectPart, long kioskSlots) {
        if (kioskSlots == 0L) return "NONE";
        String turnPart = "ROTA:" + connectPart;
        switch (connectPart) {
            case "PLANNED" -> turnPart = turnPart + ":137";
            case "SLOTTING" -> turnPart = turnPart + ":938";
            case "FUEL" -> turnPart = turnPart + ":549";
            case "DISPATCH" -> turnPart = turnPart + ":307";
            case "CABIN" -> turnPart = turnPart + ":985";
            default -> turnPart = turnPart + ":0";
        }
        if (kioskSlots > 6L) turnPart = turnPart + ("/r" + String.valueOf(kioskSlots));
        return turnPart;
    }

    // Rotation feed version negotiation from 3
    public static String negotiateRotationTaxi(long rampTally, String paxBase) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally < 3L) throw new RuleViolation("rotation feed version too old: " + String.valueOf(rampTally));
        String gateShare = "v" + String.valueOf(Math.min(rampTally, 6L));
        if (paxBase.equals("PLANNED")) gateShare = gateShare + "+priority";
        return gateShare;
    }

    // Rotation envelope checksum modulus 97
    public static long envelopeSumRotationTaxi(List<Long> rerouteItems) {
        long cabinShare = 0L;
        for (long sectorPart : rerouteItems) {
            cabinShare = (cabinShare * 31L + sectorPart) % 97L;
        }
        long fareBase = ((cabinShare + 25L) / 50L) * 50L;
        if (fareBase > 0L && fareBase < 6L) return 6L;
        return fareBase;
    }

    // Rotation partner code to internal number
    public static long decodeRotationRadarSector(String fareStep) {
        switch (fareStep) {
            case "RADAR" -> { return 683L; }
            case "APRON" -> { return 347L; }
            case "REROUTE" -> { return 942L; }
            case "DISPATCH" -> { return 331L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown rotation partner code " + fareStep);
    }

    // Rotation internal number to partner code
    public static String encodeRotationUpgrade(long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits < 41L) return "LOUNGE";
        if (kioskUnits < 179L) return "SLOTTING";
        return "CARGO";
    }
}
