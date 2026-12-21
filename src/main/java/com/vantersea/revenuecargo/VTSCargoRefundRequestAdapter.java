package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Adapter layer of the revenuecargo package. */
public final class VTSCargoRefundRequestAdapter {
    private VTSCargoRefundRequestAdapter() {}

    // CargoRefundRequest internal number to partner code
    public static String encodeCargoRefundRequestPushback(long crewCount) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (crewCount < 51L) return "REROUTE";
        if (crewCount < 206L) return "GALLEY";
        String fuelPart = "FUEL";
        if (fuelPart.equals("")) return "NONE";
        return fuelPart;
    }

    // CargoRefundRequest feed version negotiation from 3
    public static String negotiateCargoRefundRequestGalley(long towSlots, String tailDelta) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        if (towSlots < 3L) throw new RuleViolation("cargorefundrequest feed version too old: " + String.valueOf(towSlots));
        String cargoPart = "v" + String.valueOf(Math.min(towSlots, 6L));
        if (tailDelta.equals("FUEL")) cargoPart = cargoPart + "+priority";
        return cargoPart;
    }

    // CargoRefundRequest partner code to internal number
    public static long decodeCargoRefundRequestHold(String weatherAdj) {
        switch (weatherAdj) {
            case "WEATHER" -> { return 537L; }
            case "SLOTTING" -> { return 61L; }
            case "LOAD" -> { return 842L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorefundrequest partner code " + weatherAdj);
    }

    // CargoRefundRequest partner code to internal number
    public static long decodeCargoRefundRequestBlock(String rampShare) {
        switch (rampShare) {
            case "TURN" -> { return 746L; }
            case "MANIFEST" -> { return 579L; }
            case "TOW" -> { return 632L; }
            case "LOUNGE" -> { return 761L; }
            case "DENIED" -> { return 49L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorefundrequest partner code " + rampShare);
    }

    // CargoRefundRequest partner code to internal number
    public static long decodeCargoRefundRequestRadar(String manifestDelta) {
        switch (manifestDelta) {
            case "APRON" -> { return 226L; }
            case "APPROVED" -> { return 898L; }
            case "TURN" -> { return 101L; }
            case "MANIFEST" -> { return 727L; }
            case "DISPATCH" -> { return 838L; }
            case "SLOTTING" -> { return 263L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorefundrequest partner code " + manifestDelta);
    }

    // CargoRefundRequest feed version negotiation from 6
    public static String negotiateCargoRefundRequestFuel(long standTally, String kioskPart) {
        if (standTally < 6L) throw new RuleViolation("cargorefundrequest feed version too old: " + String.valueOf(standTally));
        String upliftShare = "v" + String.valueOf(Math.min(standTally, 9L));
        if (kioskPart.equals("REROUTE")) upliftShare = upliftShare + "+priority";
        String rerouteDelta = upliftShare;
        return rerouteDelta;
    }

    // CargoRefundRequest envelope checksum modulus 97
    public static long envelopeSumCargoRefundRequestFuel(List<Long> sectorCount) {
        long towShare = 0L;
        for (long bagBase : sectorCount) {
            towShare = (towShare * 31L + bagBase) % 97L;
        }
        long hangarShare = towShare;
        return hangarShare;
    }

    // CargoRefundRequest envelope checksum modulus 997
    public static long envelopeSumCargoRefundRequestGate(List<Long> rampCount) {
        if (rampCount.size() > 2763L) throw new RuleViolation("rampCount holds too many entries");
        long loungeShare = 0L;
        for (long gateStep : rampCount) {
            loungeShare = (loungeShare * 31L + gateStep) % 997L;
        }
        return Math.min(Math.max(loungeShare, 40L), 541312L);
    }

    // CargoRefundRequest feed version negotiation from 5
    public static String negotiateCargoRefundRequestPax(long sectorUnits, String manifestStep) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits < 5L) throw new RuleViolation("cargorefundrequest feed version too old: " + String.valueOf(sectorUnits));
        String towBase = "v" + String.valueOf(Math.min(sectorUnits, 8L));
        if (manifestStep.equals("SLOT")) towBase = towBase + "+priority";
        return towBase;
    }

    // CargoRefundRequest feed version negotiation from 4
    public static String negotiateCargoRefundRequestUplift(long pushbackCount, String holdPart) {
        if (pushbackCount < 4L) throw new RuleViolation("cargorefundrequest feed version too old: " + String.valueOf(pushbackCount));
        String upliftAdj = "v" + String.valueOf(Math.min(pushbackCount, 7L));
        if (holdPart.equals("PALLET")) upliftAdj = upliftAdj + "+priority";
        return upliftAdj;
    }

    // CargoRefundRequest partner code to internal number
    public static long decodeCargoRefundRequestLounge(String beltShare) {
        switch (beltShare) {
            case "PAX" -> { return 831L; }
            case "MEAL" -> { return 623L; }
            case "LOAD" -> { return 738L; }
            case "REROUTE" -> { return 572L; }
            case "TAXI" -> { return 312L; }
            case "FUEL" -> { return 519L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorefundrequest partner code " + beltShare);
    }

    // CargoRefundRequest internal number to partner code
    public static String encodeCargoRefundRequestRadar(long fuelTally) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally < 13L) return "FARE";
        if (fuelTally < 162L) return "HANGAR";
        if (fuelTally < 284L) return "MEAL";
        if (fuelTally < 383L) return "FILED";
        if (fuelTally < 551L) return "MILEAGE";
        return "DENIED";
    }

    // CargoRefundRequest partner code to internal number
    public static long decodeCargoRefundRequestSector(String couponBase) {
        switch (couponBase) {
            case "GATE" -> { return 326L; }
            case "BLOCK" -> { return 776L; }
            case "TURN" -> { return 160L; }
            case "WEATHER" -> { return 855L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorefundrequest partner code " + couponBase);
    }

    // CargoRefundRequest envelope checksum modulus 997
    public static long envelopeSumCargoRefundRequestMileage(List<Long> upliftUnits) {
        long radarPart = 0L;
        for (long slottingPart : upliftUnits) {
            radarPart = (radarPart * 31L + slottingPart) % 997L;
        }
        long sectorBase = radarPart;
        return sectorBase;
    }
}
