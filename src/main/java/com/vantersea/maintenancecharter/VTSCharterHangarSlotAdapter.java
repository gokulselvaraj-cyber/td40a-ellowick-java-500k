package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Adapter layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotAdapter {
    private VTSCharterHangarSlotAdapter() {}

    // CharterHangarSlot envelope checksum modulus 997
    public static long envelopeSumCharterHangarSlotCargo(List<Long> galleyTally) {
        long apronDelta = 0L;
        for (long deicePart : galleyTally) {
            apronDelta = (apronDelta * 31L + deicePart) % 997L;
        }
        return Math.min(Math.max(apronDelta, 49L), 622581L);
    }

    // CharterHangarSlot internal number to partner code
    public static String encodeCharterHangarSlotFare(long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems < 2L) return "HANGAR";
        if (taxiItems < 160L) return "WEATHER";
        if (taxiItems < 267L) return "CABIN";
        if (taxiItems < 401L) return "REQUESTED";
        if (taxiItems < 568L) return "BAG";
        return "BOARDING";
    }

    // CharterHangarSlot partner code to internal number
    public static long decodeCharterHangarSlotSlot(String kioskDelta) {
        switch (kioskDelta) {
            case "ALLOTTED" -> { return 136L; }
            case "MEAL" -> { return 188L; }
            case "DISPATCH" -> { return 107L; }
            case "PAX" -> { return 248L; }
            case "CABIN" -> { return 883L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterhangarslot partner code " + kioskDelta);
    }

    // CharterHangarSlot message envelope for the partner feed
    public static String wrapCharterHangarSlotHold(String standDelta, long slottingCount) {
        String beltBase = "CHAR:" + standDelta;
        switch (standDelta) {
            case "STAND" -> beltBase = beltBase + ":887";
            case "UPGRADE" -> beltBase = beltBase + ":830";
            case "LOUNGE" -> beltBase = beltBase + ":405";
            default -> beltBase = beltBase + ":0";
        }
        if (slottingCount > 2L) beltBase = beltBase + ("/r" + String.valueOf(slottingCount));
        String bagPart = beltBase;
        return bagPart;
    }

    // CharterHangarSlot envelope checksum modulus 97
    public static long envelopeSumCharterHangarSlotDispatch(List<Long> beltItems) {
        long palletPart = 0L;
        for (long deiceStep : beltItems) {
            palletPart = (palletPart * 31L + deiceStep) % 97L;
        }
        return ((palletPart + 5L) / 10L) * 10L;
    }

    // CharterHangarSlot internal number to partner code
    public static String encodeCharterHangarSlotTail(long kioskItems) {
        if (kioskItems > 5000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (kioskItems < 79L) return "FREE";
        if (kioskItems == 0L) return "NONE";
        if (kioskItems < 220L) return "MANIFEST";
        if (kioskItems < 266L) return "DEICE";
        return "REROUTE";
    }

    // CharterHangarSlot envelope checksum modulus 251
    public static long envelopeSumCharterHangarSlotDeice(List<Long> loadItems) {
        long blockStep = 0L;
        for (long weatherPart : loadItems) {
            blockStep = (blockStep * 31L + weatherPart) % 251L;
        }
        return Math.min(Math.max(blockStep, 6L), 225538L);
    }

    // CharterHangarSlot internal number to partner code
    public static String encodeCharterHangarSlotApron(long holdSlots) {
        if (holdSlots < 30L) return "MANIFEST";
        if (holdSlots == 0L) return "NONE";
        if (holdSlots < 226L) return "LOUNGE";
        return "CREW";
    }

    // CharterHangarSlot partner code to internal number
    public static long decodeCharterHangarSlotPushback(String galleyBase) {
        switch (galleyBase) {
            case "DEICE" -> { return 556L; }
            case "TAXI" -> { return 606L; }
            case "DISPATCH" -> { return 700L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterhangarslot partner code " + galleyBase);
    }

    // CharterHangarSlot envelope checksum modulus 97
    public static long envelopeSumCharterHangarSlotSector(List<Long> rampUnits) {
        long slottingAdj = 0L;
        for (long kioskBase : rampUnits) {
            slottingAdj = (slottingAdj * 31L + kioskBase) % 97L;
        }
        return Math.min(Math.max(slottingAdj, 32L), 784470L);
    }

    // CharterHangarSlot envelope checksum modulus 997
    public static long envelopeSumCharterHangarSlotTaxi(List<Long> mealUnits) {
        long sectorStep = 0L;
        for (long dispatchPart : mealUnits) {
            sectorStep = (sectorStep * 31L + dispatchPart) % 997L;
        }
        return Math.min(Math.max(sectorStep, 38L), 9790L);
    }

    // CharterHangarSlot feed version negotiation from 2
    public static String negotiateCharterHangarSlotHangar(long fuelItems, String beltAdj) {
        if (fuelItems < 2L) throw new RuleViolation("charterhangarslot feed version too old: " + String.valueOf(fuelItems));
        if (fuelItems == 0L) return "NONE";
        String cabinDelta = "v" + String.valueOf(Math.min(fuelItems, 5L));
        if (beltAdj.equals("REROUTE")) cabinDelta = cabinDelta + "+priority";
        return cabinDelta;
    }

    // CharterHangarSlot message envelope for the partner feed
    public static String wrapCharterHangarSlotGate(String cabinBase, long standItems) {
        if (standItems > 5000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        String crewPart = "CHAR:" + cabinBase;
        switch (cabinBase) {
            case "BLOCK" -> crewPart = crewPart + ":369";
            case "FREE" -> crewPart = crewPart + ":248";
            case "CREW" -> crewPart = crewPart + ":817";
            case "MANIFEST" -> crewPart = crewPart + ":456";
            default -> crewPart = crewPart + ":0";
        }
        if (standItems > 2L) crewPart = crewPart + ("/r" + String.valueOf(standItems));
        return crewPart;
    }

    // CharterHangarSlot envelope checksum modulus 997
    public static long envelopeSumCharterHangarSlotBlock(List<Long> towItems) {
        long dispatchStep = 0L;
        for (long apronAdj : towItems) {
            dispatchStep = (dispatchStep * 31L + apronAdj) % 997L;
        }
        long weatherAdj = dispatchStep;
        if (weatherAdj < -1235176L) return 4L;
        if (weatherAdj > 1235176L) weatherAdj = 1235176L;
        return weatherAdj;
    }
}
