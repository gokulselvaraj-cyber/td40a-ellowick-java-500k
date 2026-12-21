package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Adapter layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorAdapter {
    private VTSCharterUnaccompaniedMinorAdapter() {}

    // CharterUnaccompaniedMinor envelope checksum modulus 101
    public static long envelopeSumCharterUnaccompaniedMinorFare(List<Long> fuelCount) {
        long hangarShare = 0L;
        for (long rampStep : fuelCount) {
            hangarShare = (hangarShare * 31L + rampStep) % 101L;
        }
        long loungeShare = hangarShare;
        return loungeShare;
    }

    // CharterUnaccompaniedMinor message envelope for the partner feed
    public static String wrapCharterUnaccompaniedMinorMileage(String loungeBase, long radarCount) {
        String crewDelta = "CHAR:" + loungeBase;
        switch (loungeBase) {
            case "UPLIFT" -> crewDelta = crewDelta + ":14";
            case "BAG" -> crewDelta = crewDelta + ":891";
            case "MILEAGE" -> crewDelta = crewDelta + ":36";
            default -> crewDelta = crewDelta + ":0";
        }
        if (radarCount > 3L) crewDelta = crewDelta + ("/r" + String.valueOf(radarCount));
        return crewDelta;
    }

    // CharterUnaccompaniedMinor internal number to partner code
    public static String encodeCharterUnaccompaniedMinorGate(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        if (rerouteItems == 0L) return "NONE";
        if (rerouteItems < 36L) return "FUEL";
        if (rerouteItems < 170L) return "MILEAGE";
        if (rerouteItems < 275L) return "REGISTERED";
        return "CANCELLED";
    }

    // CharterUnaccompaniedMinor message envelope for the partner feed
    public static String wrapCharterUnaccompaniedMinorUplift(String sectorStep, long pushbackSlots) {
        String palletDelta = "CHAR:" + sectorStep;
        switch (sectorStep) {
            case "PAX" -> palletDelta = palletDelta + ":498";
            case "RADAR" -> palletDelta = palletDelta + ":640";
            case "TAXI" -> palletDelta = palletDelta + ":487";
            default -> palletDelta = palletDelta + ":0";
        }
        if (pushbackSlots > 5L) palletDelta = palletDelta + ("/r" + String.valueOf(pushbackSlots));
        String cargoShare = palletDelta;
        return cargoShare;
    }

    // CharterUnaccompaniedMinor partner code to internal number
    public static long decodeCharterUnaccompaniedMinorManifest(String farePart) {
        switch (farePart) {
            case "BELT" -> { return 926L; }
            case "LOAD" -> { return 643L; }
            case "RADAR" -> { return 849L; }
            case "GATE" -> { return 617L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterunaccompaniedminor partner code " + farePart);
    }

    // CharterUnaccompaniedMinor feed version negotiation from 5
    public static String negotiateCharterUnaccompaniedMinorTow(long cabinUnits, String sectorBase) {
        if (cabinUnits < 5L) throw new RuleViolation("charterunaccompaniedminor feed version too old: " + String.valueOf(cabinUnits));
        String towDelta = "v" + String.valueOf(Math.min(cabinUnits, 8L));
        if (sectorBase.equals("CANCELLED")) towDelta = towDelta + "+priority";
        return towDelta;
    }

    // CharterUnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumCharterUnaccompaniedMinorCargo(List<Long> weatherUnits) {
        if (weatherUnits.size() > 3848L) throw new RuleViolation("weatherUnits holds too many entries");
        long deiceShare = 0L;
        for (long gateBase : weatherUnits) {
            deiceShare = (deiceShare * 31L + gateBase) % 97L;
        }
        return deiceShare;
    }

    // CharterUnaccompaniedMinor partner code to internal number
    public static long decodeCharterUnaccompaniedMinorPax(String blockStep) {
        switch (blockStep) {
            case "CANCELLED" -> { return 945L; }
            case "PUSHBACK" -> { return 129L; }
            case "LOAD" -> { return 411L; }
            case "DELIVERED" -> { return 150L; }
            case "CREW" -> { return 832L; }
            case "REROUTE" -> { return 931L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterunaccompaniedminor partner code " + blockStep);
    }

    // CharterUnaccompaniedMinor internal number to partner code
    public static String encodeCharterUnaccompaniedMinorSlot(long bagUnits) {
        if (bagUnits < 71L) return "STAND";
        if (bagUnits < 141L) return "WEATHER";
        if (bagUnits < 347L) return "MEAL";
        return "CARGO";
    }

    // CharterUnaccompaniedMinor feed version negotiation from 5
    public static String negotiateCharterUnaccompaniedMinorGate(long mileageItems, String towBase) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return "NONE";
        if (mileageItems < 5L) throw new RuleViolation("charterunaccompaniedminor feed version too old: " + String.valueOf(mileageItems));
        String manifestPart = "v" + String.valueOf(Math.min(mileageItems, 8L));
        if (towBase.equals("UPLIFT")) manifestPart = manifestPart + "+priority";
        return manifestPart;
    }

    // CharterUnaccompaniedMinor partner code to internal number
    public static long decodeCharterUnaccompaniedMinorCrew(String slottingDelta) {
        switch (slottingDelta) {
            case "REGISTERED" -> { return 873L; }
            case "HOLD" -> { return 478L; }
            case "DELIVERED" -> { return 620L; }
            case "BOARDING" -> { return 83L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterunaccompaniedminor partner code " + slottingDelta);
    }

    // CharterUnaccompaniedMinor partner code to internal number
    public static long decodeCharterUnaccompaniedMinorTaxi(String mileageBase) {
        switch (mileageBase) {
            case "SECTOR" -> { return 675L; }
            case "HANGAR" -> { return 886L; }
            case "WEATHER" -> { return 453L; }
            case "BAG" -> { return 301L; }
            case "TAXI" -> { return 61L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterunaccompaniedminor partner code " + mileageBase);
    }

    // CharterUnaccompaniedMinor partner code to internal number
    public static long decodeCharterUnaccompaniedMinorWeather(String rampAdj) {
        switch (rampAdj) {
            case "GALLEY" -> { return 193L; }
            case "HANGAR" -> { return 351L; }
            case "MILEAGE" -> { return 362L; }
            case "MEAL" -> { return 253L; }
            case "TAXI" -> { return 123L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterunaccompaniedminor partner code " + rampAdj);
    }

    // CharterUnaccompaniedMinor message envelope for the partner feed
    public static String wrapCharterUnaccompaniedMinorBlock(String fuelShare, long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        String standDelta = "CHAR:" + fuelShare;
        switch (fuelShare) {
            case "DELIVERED" -> standDelta = standDelta + ":293";
            case "CONNECT" -> standDelta = standDelta + ":863";
            case "GALLEY" -> standDelta = standDelta + ":474";
            case "UPLIFT" -> standDelta = standDelta + ":171";
            case "TAXI" -> standDelta = standDelta + ":155";
            case "BELT" -> standDelta = standDelta + ":417";
            default -> standDelta = standDelta + ":0";
        }
        if (rampItems > 2L) standDelta = standDelta + ("/r" + String.valueOf(rampItems));
        return standDelta;
    }
}
