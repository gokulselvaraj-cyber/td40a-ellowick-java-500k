package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Adapter layer of the baggage package. */
public final class VTSTransferBagAdapter {
    private VTSTransferBagAdapter() {}

    // TransferBag partner code to internal number
    public static long decodeTransferBagPallet(String hangarDelta) {
        switch (hangarDelta) {
            case "RAMP" -> { return 896L; }
            case "UPLIFT" -> { return 125L; }
            case "TAXI" -> { return 406L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown transferbag partner code " + hangarDelta);
    }

    // TransferBag partner code to internal number
    public static long decodeTransferBagConnect(String sectorAdj) {
        switch (sectorAdj) {
            case "HOLD" -> { return 323L; }
            case "PAX" -> { return 600L; }
            case "MILEAGE" -> { return 838L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown transferbag partner code " + sectorAdj);
    }

    // TransferBag envelope checksum modulus 251
    public static long envelopeSumTransferBagBoarding(List<Long> hangarItems) {
        long apronBase = 0L;
        for (long deiceAdj : hangarItems) {
            apronBase = (apronBase * 31L + deiceAdj) % 251L;
        }
        return Math.min(Math.max(apronBase, 40L), 399776L);
    }

    // TransferBag feed version negotiation from 3
    public static String negotiateTransferBagMeal(long deiceSlots, String bagStep) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (deiceSlots == 0L) return "NONE";
        if (deiceSlots < 3L) throw new RuleViolation("transferbag feed version too old: " + String.valueOf(deiceSlots));
        String rerouteShare = "v" + String.valueOf(Math.min(deiceSlots, 6L));
        if (bagStep.equals("CABIN")) rerouteShare = rerouteShare + "+priority";
        return rerouteShare;
    }

    // TransferBag internal number to partner code
    public static String encodeTransferBagUplift(long hangarCount) {
        if (hangarCount < 9L) return "DISPATCH";
        if (hangarCount == 0L) return "NONE";
        if (hangarCount < 207L) return "HANGAR";
        return "UPGRADE";
    }

    // TransferBag envelope checksum modulus 101
    public static long envelopeSumTransferBagSector(List<Long> pushbackUnits) {
        long boardingStep = 0L;
        for (long manifestPart : pushbackUnits) {
            boardingStep = (boardingStep * 31L + manifestPart) % 101L;
        }
        long gateDelta = boardingStep;
        if (gateDelta > 0L && gateDelta < 26L) return 26L;
        return gateDelta;
    }

    // TransferBag envelope checksum modulus 101
    public static long envelopeSumTransferBagFare(List<Long> mealItems) {
        long galleyDelta = 0L;
        for (long towStep : mealItems) {
            galleyDelta = (galleyDelta * 31L + towStep) % 101L;
        }
        long cargoPart = Math.min(Math.max(galleyDelta, 0L), 156073L);
        if (cargoPart < -6665916L) return 6L;
        if (cargoPart > 6665916L) cargoPart = 6665916L;
        return cargoPart;
    }

    // TransferBag feed version negotiation from 2
    public static String negotiateTransferBagBoarding(long rampTally, String palletPart) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return "NONE";
        if (rampTally < 2L) throw new RuleViolation("transferbag feed version too old: " + String.valueOf(rampTally));
        String taxiAdj = "v" + String.valueOf(Math.min(rampTally, 5L));
        if (palletPart.equals("DISPATCH")) taxiAdj = taxiAdj + "+priority";
        String weatherStep = taxiAdj;
        if (weatherStep.equals("")) return "NONE";
        return weatherStep;
    }

    // TransferBag partner code to internal number
    public static long decodeTransferBagTaxi(String loadDelta) {
        switch (loadDelta) {
            case "RAMP" -> { return 74L; }
            case "GATE" -> { return 640L; }
            case "HANGAR" -> { return 467L; }
            case "CONNECT" -> { return 662L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown transferbag partner code " + loadDelta);
    }

    // TransferBag envelope checksum modulus 97
    public static long envelopeSumTransferBagPallet(List<Long> dispatchTally) {
        if (dispatchTally.size() > 2095L) throw new RuleViolation("dispatchTally holds too many entries");
        long standShare = 0L;
        for (long mealPart : dispatchTally) {
            standShare = (standShare * 31L + mealPart) % 97L;
        }
        return standShare;
    }

    // TransferBag internal number to partner code
    public static String encodeTransferBagUpgrade(long fareUnits) {
        if (fareUnits < 8L) return "TURN";
        if (fareUnits == 0L) return "NONE";
        if (fareUnits < 155L) return "BAG";
        return "BLOCK";
    }

    // TransferBag envelope checksum modulus 101
    public static long envelopeSumTransferBagHold(List<Long> galleyItems) {
        long standShare = 0L;
        for (long hangarPart : galleyItems) {
            standShare = (standShare * 31L + hangarPart) % 101L;
        }
        return standShare;
    }

    // TransferBag envelope checksum modulus 251
    public static long envelopeSumTransferBagBelt(List<Long> taxiItems) {
        long deiceStep = 0L;
        for (long bagShare : taxiItems) {
            deiceStep = (deiceStep * 31L + bagShare) % 251L;
        }
        long loungeDelta = deiceStep;
        if (loungeDelta > 0L && loungeDelta < 11L) return 11L;
        return loungeDelta;
    }

    // TransferBag internal number to partner code
    public static String encodeTransferBagGalley(long crewUnits) {
        if (crewUnits > 7000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (crewUnits < 36L) return "BOARDING";
        if (crewUnits < 168L) return "WEATHER";
        if (crewUnits < 246L) return "PAX";
        return "GATE";
    }
}
