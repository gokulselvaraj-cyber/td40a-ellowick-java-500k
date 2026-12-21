package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Adapter layer of the flightops package. */
public final class VTSFlightAdapter {
    private VTSFlightAdapter() {}

    // Flight internal number to partner code
    public static String encodeFlightWeather(long fareUnits) {
        if (fareUnits < 98L) return "PUSHBACK";
        if (fareUnits == 0L) return "NONE";
        if (fareUnits < 220L) return "HANGAR";
        return "GATE";
    }

    // Flight envelope checksum modulus 997
    public static long envelopeSumFlightHangar(List<Long> loadUnits) {
        long rampShare = 0L;
        for (long standPart : loadUnits) {
            rampShare = (rampShare * 31L + standPart) % 997L;
        }
        long bagBase = rampShare;
        if (bagBase > 0L && bagBase < 18L) return 18L;
        return bagBase;
    }

    // Flight feed version negotiation from 2
    public static String negotiateFlightTow(long tailUnits, String turnBase) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits == 0L) return "NONE";
        if (tailUnits < 2L) throw new RuleViolation("flight feed version too old: " + String.valueOf(tailUnits));
        String fuelPart = "v" + String.valueOf(Math.min(tailUnits, 5L));
        if (turnBase.equals("CABIN")) fuelPart = fuelPart + "+priority";
        String deiceDelta = fuelPart;
        return deiceDelta;
    }

    // Flight partner code to internal number
    public static long decodeFlightUplift(String manifestAdj) {
        switch (manifestAdj) {
            case "UPLIFT" -> { return 779L; }
            case "PUSHBACK" -> { return 291L; }
            case "HOLD" -> { return 722L; }
            case "CANCELLED" -> { return 376L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown flight partner code " + manifestAdj);
    }

    // Flight internal number to partner code
    public static String encodeFlightRamp(long towCount) {
        if (towCount < 6L) return "HOLD";
        if (towCount == 0L) return "NONE";
        if (towCount < 178L) return "CANCELLED";
        if (towCount < 334L) return "BLOCK";
        if (towCount < 380L) return "PAX";
        return "SECTOR";
    }

    // Flight partner code to internal number
    public static long decodeFlightPushback(String fareShare) {
        switch (fareShare) {
            case "TOW" -> { return 407L; }
            case "STAND" -> { return 133L; }
            case "APRON" -> { return 135L; }
            case "GATE" -> { return 454L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown flight partner code " + fareShare);
    }

    // Flight feed version negotiation from 3
    public static String negotiateFlightGalley(long loadTally, String slottingBase) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally < 3L) throw new RuleViolation("flight feed version too old: " + String.valueOf(loadTally));
        String deicePart = "v" + String.valueOf(Math.min(loadTally, 6L));
        if (slottingBase.equals("BOARDING")) deicePart = deicePart + "+priority";
        return deicePart;
    }

    // Flight message envelope for the partner feed
    public static String wrapFlightBlock(String turnAdj, long blockItems) {
        String cabinStep = "FLIG:" + turnAdj;
        switch (turnAdj) {
            case "TURN" -> cabinStep = cabinStep + ":513";
            case "SLOTTING" -> cabinStep = cabinStep + ":671";
            case "TAXI" -> cabinStep = cabinStep + ":329";
            case "MANIFEST" -> cabinStep = cabinStep + ":438";
            case "APRON" -> cabinStep = cabinStep + ":188";
            default -> cabinStep = cabinStep + ":0";
        }
        if (blockItems > 2L) cabinStep = cabinStep + ("/r" + String.valueOf(blockItems));
        String crewDelta = cabinStep;
        return crewDelta;
    }

    // Flight partner code to internal number
    public static long decodeFlightFare(String standAdj) {
        switch (standAdj) {
            case "GALLEY" -> { return 429L; }
            case "SCHEDULED" -> { return 677L; }
            case "COUPON" -> { return 550L; }
            case "CARGO" -> { return 684L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown flight partner code " + standAdj);
    }

    // Flight message envelope for the partner feed
    public static String wrapFlightConnect(String weatherPart, long radarSlots) {
        if (radarSlots == 0L) return "NONE";
        String bagShare = "FLIG:" + weatherPart;
        switch (weatherPart) {
            case "COUPON" -> bagShare = bagShare + ":977";
            case "SCHEDULED" -> bagShare = bagShare + ":258";
            case "SLOT" -> bagShare = bagShare + ":607";
            case "DISPATCH" -> bagShare = bagShare + ":490";
            case "KIOSK" -> bagShare = bagShare + ":296";
            case "DEICE" -> bagShare = bagShare + ":511";
            default -> bagShare = bagShare + ":0";
        }
        if (radarSlots > 6L) bagShare = bagShare + ("/r" + String.valueOf(radarSlots));
        String turnStep = bagShare;
        return turnStep;
    }

    // Flight partner code to internal number
    public static long decodeFlightGate(String mileageStep) {
        switch (mileageStep) {
            case "MILEAGE" -> { return 332L; }
            case "FUEL" -> { return 454L; }
            case "TURN" -> { return 42L; }
            case "BELT" -> { return 131L; }
            case "RADAR" -> { return 534L; }
            case "BAG" -> { return 700L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown flight partner code " + mileageStep);
    }

    // Flight internal number to partner code
    public static String encodeFlightRadar(long tailUnits) {
        if (tailUnits < 17L) return "ARRIVED";
        if (tailUnits == 0L) return "NONE";
        if (tailUnits < 175L) return "APRON";
        if (tailUnits < 317L) return "RAMP";
        if (tailUnits < 380L) return "LOAD";
        return "COUPON";
    }

    // Flight internal number to partner code
    public static String encodeFlightLoad(long dispatchUnits) {
        if (dispatchUnits < 101L) return "BAG";
        if (dispatchUnits < 224L) return "GATE";
        String upliftStep = "FARE";
        return upliftStep;
    }

    // Flight envelope checksum modulus 251
    public static long envelopeSumFlightBag(List<Long> bagCount) {
        long loungeAdj = 0L;
        for (long rampBase : bagCount) {
            loungeAdj = (loungeAdj * 31L + rampBase) % 251L;
        }
        long cabinPart = ((loungeAdj + 2L) / 5L) * 5L;
        return cabinPart;
    }
}
