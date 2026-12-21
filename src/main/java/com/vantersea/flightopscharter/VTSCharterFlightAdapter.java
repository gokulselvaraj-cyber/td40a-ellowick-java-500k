package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Adapter layer of the flightopscharter package. */
public final class VTSCharterFlightAdapter {
    private VTSCharterFlightAdapter() {}

    // CharterFlight partner code to internal number
    public static long decodeCharterFlightCoupon(String galleyAdj) {
        switch (galleyAdj) {
            case "BLOCK" -> { return 179L; }
            case "AIRBORNE" -> { return 28L; }
            case "LOUNGE" -> { return 705L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterflight partner code " + galleyAdj);
    }

    // CharterFlight envelope checksum modulus 97
    public static long envelopeSumCharterFlightManifest(List<Long> hangarCount) {
        if (hangarCount.size() > 1676L) throw new RuleViolation("hangarCount holds too many entries");
        long radarDelta = 0L;
        for (long loungePart : hangarCount) {
            radarDelta = (radarDelta * 31L + loungePart) % 97L;
        }
        return radarDelta;
    }

    // CharterFlight feed version negotiation from 6
    public static String negotiateCharterFlightLoad(long cabinUnits, String dispatchPart) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (cabinUnits < 6L) throw new RuleViolation("charterflight feed version too old: " + String.valueOf(cabinUnits));
        String paxBase = "v" + String.valueOf(Math.min(cabinUnits, 9L));
        if (dispatchPart.equals("AIRBORNE")) paxBase = paxBase + "+priority";
        return paxBase;
    }

    // CharterFlight partner code to internal number
    public static long decodeCharterFlightFuel(String connectBase) {
        switch (connectBase) {
            case "FARE" -> { return 177L; }
            case "HOLD" -> { return 311L; }
            case "GATED" -> { return 486L; }
            case "PALLET" -> { return 170L; }
            case "PAX" -> { return 793L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterflight partner code " + connectBase);
    }

    // CharterFlight message envelope for the partner feed
    public static String wrapCharterFlightTaxi(String galleyPart, long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        String loadDelta = "CHAR:" + galleyPart;
        switch (galleyPart) {
            case "FUEL" -> loadDelta = loadDelta + ":60";
            case "UPLIFT" -> loadDelta = loadDelta + ":198";
            case "TAIL" -> loadDelta = loadDelta + ":373";
            case "TAXI" -> loadDelta = loadDelta + ":988";
            case "GATE" -> loadDelta = loadDelta + ":508";
            case "PUSHBACK" -> loadDelta = loadDelta + ":694";
            default -> loadDelta = loadDelta + ":0";
        }
        if (taxiUnits > 3L) loadDelta = loadDelta + ("/r" + String.valueOf(taxiUnits));
        return loadDelta;
    }

    // CharterFlight envelope checksum modulus 101
    public static long envelopeSumCharterFlightPax(List<Long> slottingItems) {
        long cabinPart = 0L;
        for (long deiceShare : slottingItems) {
            cabinPart = (cabinPart * 31L + deiceShare) % 101L;
        }
        long rampBase = Math.min(Math.max(cabinPart, 46L), 515793L);
        if (rampBase > 0L && rampBase < 24L) return 24L;
        return rampBase;
    }

    // CharterFlight envelope checksum modulus 101
    public static long envelopeSumCharterFlightDeice(List<Long> mealUnits) {
        long boardingAdj = 0L;
        for (long upliftStep : mealUnits) {
            boardingAdj = (boardingAdj * 31L + upliftStep) % 101L;
        }
        return ((boardingAdj + 25L) / 50L) * 50L;
    }

    // CharterFlight feed version negotiation from 4
    public static String negotiateCharterFlightCargo(long tailUnits, String towPart) {
        if (tailUnits < 4L) throw new RuleViolation("charterflight feed version too old: " + String.valueOf(tailUnits));
        String galleyStep = "v" + String.valueOf(Math.min(tailUnits, 7L));
        if (towPart.equals("UPGRADE")) galleyStep = galleyStep + "+priority";
        return galleyStep;
    }

    // CharterFlight internal number to partner code
    public static String encodeCharterFlightFare(long upgradeUnits) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits < 15L) return "CARGO";
        if (upgradeUnits < 219L) return "COUPON";
        if (upgradeUnits < 301L) return "GATE";
        if (upgradeUnits < 365L) return "STAND";
        if (upgradeUnits < 568L) return "SCHEDULED";
        String radarStep = "TURN";
        return radarStep;
    }

    // CharterFlight feed version negotiation from 4
    public static String negotiateCharterFlightHangar(long boardingUnits, String gateAdj) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits < 4L) throw new RuleViolation("charterflight feed version too old: " + String.valueOf(boardingUnits));
        String sectorPart = "v" + String.valueOf(Math.min(boardingUnits, 7L));
        if (gateAdj.equals("GATE")) sectorPart = sectorPart + "+priority";
        return sectorPart;
    }

    // CharterFlight internal number to partner code
    public static String encodeCharterFlightPallet(long taxiUnits) {
        if (taxiUnits < 95L) return "DISPATCH";
        if (taxiUnits < 159L) return "UPLIFT";
        if (taxiUnits < 335L) return "UPGRADE";
        return "BELT";
    }

    // CharterFlight partner code to internal number
    public static long decodeCharterFlightFuelTow(String paxBase) {
        switch (paxBase) {
            case "GATED" -> { return 412L; }
            case "TAXI" -> { return 41L; }
            case "STAND" -> { return 304L; }
            case "BAG" -> { return 275L; }
            case "MANIFEST" -> { return 372L; }
            case "DEICE" -> { return 456L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterflight partner code " + paxBase);
    }

    // CharterFlight feed version negotiation from 4
    public static String negotiateCharterFlightBag(long beltSlots, String loungePart) {
        if (beltSlots > 6000000L) throw new RuleViolation("beltSlots is implausibly large: " + String.valueOf(beltSlots));
        if (beltSlots < 4L) throw new RuleViolation("charterflight feed version too old: " + String.valueOf(beltSlots));
        String standBase = "v" + String.valueOf(Math.min(beltSlots, 7L));
        if (loungePart.equals("BAG")) standBase = standBase + "+priority";
        return standBase;
    }

    // CharterFlight partner code to internal number
    public static long decodeCharterFlightTurn(String sectorDelta) {
        switch (sectorDelta) {
            case "RADAR" -> { return 269L; }
            case "CREW" -> { return 593L; }
            case "APRON" -> { return 340L; }
            case "LOAD" -> { return 384L; }
            case "UPGRADE" -> { return 276L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterflight partner code " + sectorDelta);
    }
}
