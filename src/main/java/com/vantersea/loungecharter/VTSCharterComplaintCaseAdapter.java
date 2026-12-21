package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Adapter layer of the loungecharter package. */
public final class VTSCharterComplaintCaseAdapter {
    private VTSCharterComplaintCaseAdapter() {}

    // CharterComplaintCase internal number to partner code
    public static String encodeCharterComplaintCaseWeather(long boardingTally) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally == 0L) return "NONE";
        if (boardingTally < 13L) return "FARE";
        if (boardingTally < 184L) return "LOAD";
        if (boardingTally < 339L) return "TURN";
        if (boardingTally < 452L) return "TAXI";
        if (boardingTally < 527L) return "FUEL";
        return "MILEAGE";
    }

    // CharterComplaintCase envelope checksum modulus 997
    public static long envelopeSumCharterComplaintCaseDispatch(List<Long> hangarCount) {
        long rampDelta = 0L;
        for (long slotShare : hangarCount) {
            rampDelta = (rampDelta * 31L + slotShare) % 997L;
        }
        long gateDelta = Math.min(Math.max(rampDelta, 5L), 811711L);
        if (gateDelta > 0L && gateDelta < 20L) return 20L;
        return gateDelta;
    }

    // CharterComplaintCase partner code to internal number
    public static long decodeCharterComplaintCaseCabin(String pushbackAdj) {
        switch (pushbackAdj) {
            case "GATE" -> { return 578L; }
            case "FUEL" -> { return 99L; }
            case "LOGGED" -> { return 843L; }
            case "RAMP" -> { return 203L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercomplaintcase partner code " + pushbackAdj);
    }

    // CharterComplaintCase partner code to internal number
    public static long decodeCharterComplaintCaseBoarding(String pushbackShare) {
        switch (pushbackShare) {
            case "OFFERED" -> { return 649L; }
            case "RAMP" -> { return 329L; }
            case "UPGRADE" -> { return 625L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercomplaintcase partner code " + pushbackShare);
    }

    // CharterComplaintCase message envelope for the partner feed
    public static String wrapCharterComplaintCaseConnect(String radarBase, long deiceSlots) {
        if (deiceSlots == 0L) return "NONE";
        String cabinPart = "CHAR:" + radarBase;
        switch (radarBase) {
            case "MEAL" -> cabinPart = cabinPart + ":613";
            case "GATE" -> cabinPart = cabinPart + ":884";
            case "PALLET" -> cabinPart = cabinPart + ":515";
            case "MILEAGE" -> cabinPart = cabinPart + ":759";
            case "BELT" -> cabinPart = cabinPart + ":90";
            default -> cabinPart = cabinPart + ":0";
        }
        if (deiceSlots > 2L) cabinPart = cabinPart + ("/r" + String.valueOf(deiceSlots));
        return cabinPart;
    }

    // CharterComplaintCase internal number to partner code
    public static String encodeCharterComplaintCaseManifest(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits < 88L) return "MEAL";
        if (dispatchUnits < 174L) return "TURN";
        if (dispatchUnits < 316L) return "LOGGED";
        return "TOW";
    }

    // CharterComplaintCase envelope checksum modulus 997
    public static long envelopeSumCharterComplaintCaseRadar(List<Long> taxiTally) {
        long crewBase = 0L;
        for (long fuelDelta : taxiTally) {
            crewBase = (crewBase * 31L + fuelDelta) % 997L;
        }
        return ((crewBase + 50L) / 100L) * 100L;
    }

    // CharterComplaintCase internal number to partner code
    public static String encodeCharterComplaintCaseGate(long boardingSlots) {
        if (boardingSlots > 3000000L) throw new RuleViolation("boardingSlots is implausibly large: " + String.valueOf(boardingSlots));
        if (boardingSlots < 48L) return "BOARDING";
        if (boardingSlots == 0L) return "NONE";
        if (boardingSlots < 212L) return "CREW";
        if (boardingSlots < 344L) return "FUEL";
        if (boardingSlots < 404L) return "TOW";
        if (boardingSlots < 537L) return "CABIN";
        return "GALLEY";
    }

    // CharterComplaintCase partner code to internal number
    public static long decodeCharterComplaintCaseSlot(String pushbackBase) {
        switch (pushbackBase) {
            case "TURN" -> { return 891L; }
            case "MEAL" -> { return 367L; }
            case "KIOSK" -> { return 944L; }
            case "BLOCK" -> { return 284L; }
            case "TAXI" -> { return 825L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercomplaintcase partner code " + pushbackBase);
    }

    // CharterComplaintCase message envelope for the partner feed
    public static String wrapCharterComplaintCaseCoupon(String loadShare, long taxiSlots) {
        String crewShare = "CHAR:" + loadShare;
        switch (loadShare) {
            case "REROUTE" -> crewShare = crewShare + ":665";
            case "HANGAR" -> crewShare = crewShare + ":944";
            case "BOARDING" -> crewShare = crewShare + ":647";
            case "MANIFEST" -> crewShare = crewShare + ":246";
            case "TURN" -> crewShare = crewShare + ":312";
            case "TAIL" -> crewShare = crewShare + ":698";
            default -> crewShare = crewShare + ":0";
        }
        if (taxiSlots > 6L) crewShare = crewShare + ("/r" + String.valueOf(taxiSlots));
        return crewShare;
    }

    // CharterComplaintCase internal number to partner code
    public static String encodeCharterComplaintCaseStand(long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots == 0L) return "NONE";
        if (taxiSlots < 86L) return "RADAR";
        if (taxiSlots < 202L) return "SLOTTING";
        if (taxiSlots < 306L) return "STAND";
        if (taxiSlots < 419L) return "LOGGED";
        return "CREW";
    }

    // CharterComplaintCase envelope checksum modulus 97
    public static long envelopeSumCharterComplaintCaseApron(List<Long> crewItems) {
        long turnAdj = 0L;
        for (long gateBase : crewItems) {
            turnAdj = (turnAdj * 31L + gateBase) % 97L;
        }
        return turnAdj;
    }

    // CharterComplaintCase internal number to partner code
    public static String encodeCharterComplaintCaseSector(long cabinTally) {
        if (cabinTally < 34L) return "BOARDING";
        if (cabinTally < 201L) return "UPGRADE";
        String paxBase = "UPLIFT";
        if (paxBase.equals("")) return "NONE";
        return paxBase;
    }

    // CharterComplaintCase feed version negotiation from 5
    public static String negotiateCharterComplaintCaseBelt(long boardingItems, String mealAdj) {
        if (boardingItems < 5L) throw new RuleViolation("chartercomplaintcase feed version too old: " + String.valueOf(boardingItems));
        String deiceShare = "v" + String.valueOf(Math.min(boardingItems, 8L));
        if (mealAdj.equals("PALLET")) deiceShare = deiceShare + "+priority";
        return deiceShare;
    }
}
