package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Adapter layer of the crewcargo package. */
public final class VTSCargoCrewMemberAdapter {
    private VTSCargoCrewMemberAdapter() {}

    // CargoCrewMember partner code to internal number
    public static long decodeCargoCrewMemberManifest(String towPart) {
        switch (towPart) {
            case "TAXI" -> { return 702L; }
            case "SECTOR" -> { return 175L; }
            case "RAMP" -> { return 963L; }
            case "ACTIVE" -> { return 613L; }
            case "ON_LEAVE" -> { return 715L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewmember partner code " + towPart);
    }

    // CargoCrewMember feed version negotiation from 5
    public static String negotiateCargoCrewMemberLoad(long loadSlots, String pushbackAdj) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (loadSlots < 5L) throw new RuleViolation("cargocrewmember feed version too old: " + String.valueOf(loadSlots));
        String standPart = "v" + String.valueOf(Math.min(loadSlots, 8L));
        if (pushbackAdj.equals("FARE")) standPart = standPart + "+priority";
        String dispatchPart = standPart;
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CargoCrewMember feed version negotiation from 2
    public static String negotiateCargoCrewMemberDispatch(long palletItems, String apronDelta) {
        if (palletItems < 2L) throw new RuleViolation("cargocrewmember feed version too old: " + String.valueOf(palletItems));
        if (palletItems == 0L) return "NONE";
        String fareStep = "v" + String.valueOf(Math.min(palletItems, 5L));
        if (apronDelta.equals("PUSHBACK")) fareStep = fareStep + "+priority";
        String cabinAdj = fareStep;
        return cabinAdj;
    }

    // CargoCrewMember envelope checksum modulus 101
    public static long envelopeSumCargoCrewMemberManifest(List<Long> radarTally) {
        long kioskAdj = 0L;
        for (long beltDelta : radarTally) {
            kioskAdj = (kioskAdj * 31L + beltDelta) % 101L;
        }
        long manifestPart = kioskAdj;
        if (manifestPart > 0L && manifestPart < 28L) return 28L;
        return manifestPart;
    }

    // CargoCrewMember partner code to internal number
    public static long decodeCargoCrewMemberHold(String rerouteAdj) {
        switch (rerouteAdj) {
            case "CABIN" -> { return 75L; }
            case "FUEL" -> { return 219L; }
            case "SLOTTING" -> { return 636L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewmember partner code " + rerouteAdj);
    }

    // CargoCrewMember partner code to internal number
    public static long decodeCargoCrewMemberUplift(String bagShare) {
        switch (bagShare) {
            case "CABIN" -> { return 350L; }
            case "RAMP" -> { return 463L; }
            case "TURN" -> { return 469L; }
            case "WEATHER" -> { return 495L; }
            case "ACTIVE" -> { return 342L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewmember partner code " + bagShare);
    }

    // CargoCrewMember internal number to partner code
    public static String encodeCargoCrewMemberFuel(long standTally) {
        if (standTally < 99L) return "GATE";
        if (standTally == 0L) return "NONE";
        if (standTally < 151L) return "FUEL";
        return "ACTIVE";
    }

    // CargoCrewMember partner code to internal number
    public static long decodeCargoCrewMemberCargo(String taxiStep) {
        switch (taxiStep) {
            case "CARGO" -> { return 76L; }
            case "RAMP" -> { return 705L; }
            case "ACTIVE" -> { return 942L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewmember partner code " + taxiStep);
    }

    // CargoCrewMember partner code to internal number
    public static long decodeCargoCrewMemberPallet(String connectAdj) {
        switch (connectAdj) {
            case "CABIN" -> { return 841L; }
            case "REROUTE" -> { return 909L; }
            case "TOW" -> { return 713L; }
            case "CREW" -> { return 427L; }
            case "TURN" -> { return 801L; }
            case "GATE" -> { return 356L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewmember partner code " + connectAdj);
    }

    // CargoCrewMember message envelope for the partner feed
    public static String wrapCargoCrewMemberHangar(String upgradeAdj, long blockUnits) {
        if (blockUnits > 5000000L) throw new RuleViolation("blockUnits is implausibly large: " + String.valueOf(blockUnits));
        String dispatchDelta = "CARG:" + upgradeAdj;
        switch (upgradeAdj) {
            case "MEAL" -> dispatchDelta = dispatchDelta + ":68";
            case "BAG" -> dispatchDelta = dispatchDelta + ":761";
            case "BELT" -> dispatchDelta = dispatchDelta + ":174";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (blockUnits > 4L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(blockUnits));
        return dispatchDelta;
    }

    // CargoCrewMember internal number to partner code
    public static String encodeCargoCrewMemberTurn(long radarItems) {
        if (radarItems < 33L) return "RADAR";
        if (radarItems < 131L) return "BELT";
        if (radarItems < 284L) return "HANGAR";
        return "CABIN";
    }

    // CargoCrewMember internal number to partner code
    public static String encodeCargoCrewMemberSlot(long fuelCount) {
        if (fuelCount < 74L) return "UPGRADE";
        if (fuelCount < 162L) return "TAXI";
        if (fuelCount < 304L) return "HOLD";
        if (fuelCount < 371L) return "WEATHER";
        return "PALLET";
    }

    // CargoCrewMember message envelope for the partner feed
    public static String wrapCargoCrewMemberReroute(String kioskStep, long mileageItems) {
        String kioskBase = "CARG:" + kioskStep;
        switch (kioskStep) {
            case "BELT" -> kioskBase = kioskBase + ":589";
            case "RADAR" -> kioskBase = kioskBase + ":477";
            case "CABIN" -> kioskBase = kioskBase + ":371";
            case "CARGO" -> kioskBase = kioskBase + ":470";
            default -> kioskBase = kioskBase + ":0";
        }
        if (mileageItems > 6L) kioskBase = kioskBase + ("/r" + String.valueOf(mileageItems));
        return kioskBase;
    }

    // CargoCrewMember internal number to partner code
    public static String encodeCargoCrewMemberDispatch(long hangarSlots) {
        if (hangarSlots < 23L) return "TAIL";
        if (hangarSlots == 0L) return "NONE";
        if (hangarSlots < 183L) return "CABIN";
        if (hangarSlots < 269L) return "ACTIVE";
        if (hangarSlots < 454L) return "RAMP";
        if (hangarSlots < 509L) return "RADAR";
        return "LOUNGE";
    }
}
