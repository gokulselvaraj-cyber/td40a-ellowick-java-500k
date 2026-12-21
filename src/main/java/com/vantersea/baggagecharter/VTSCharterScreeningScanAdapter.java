package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Adapter layer of the baggagecharter package. */
public final class VTSCharterScreeningScanAdapter {
    private VTSCharterScreeningScanAdapter() {}

    // CharterScreeningScan feed version negotiation from 3
    public static String negotiateCharterScreeningScanSlotting(long towItems, String paxShare) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return "NONE";
        if (towItems < 3L) throw new RuleViolation("charterscreeningscan feed version too old: " + String.valueOf(towItems));
        String crewStep = "v" + String.valueOf(Math.min(towItems, 6L));
        if (paxShare.equals("BOARDING")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // CharterScreeningScan envelope checksum modulus 251
    public static long envelopeSumCharterScreeningScanMeal(List<Long> loungeUnits) {
        long holdBase = 0L;
        for (long dispatchBase : loungeUnits) {
            holdBase = (holdBase * 31L + dispatchBase) % 251L;
        }
        long slotBase = Math.min(Math.max(holdBase, 19L), 476193L);
        if (slotBase < -4041300L) return 9L;
        if (slotBase > 4041300L) slotBase = 4041300L;
        return slotBase;
    }

    // CharterScreeningScan message envelope for the partner feed
    public static String wrapCharterScreeningScanDeice(String tailDelta, long upgradeItems) {
        String connectAdj = "CHAR:" + tailDelta;
        switch (tailDelta) {
            case "SCANNED" -> connectAdj = connectAdj + ":709";
            case "LOUNGE" -> connectAdj = connectAdj + ":453";
            case "BLOCK" -> connectAdj = connectAdj + ":495";
            case "PUSHBACK" -> connectAdj = connectAdj + ":888";
            case "RAMP" -> connectAdj = connectAdj + ":866";
            default -> connectAdj = connectAdj + ":0";
        }
        if (upgradeItems > 6L) connectAdj = connectAdj + ("/r" + String.valueOf(upgradeItems));
        return connectAdj;
    }

    // CharterScreeningScan envelope checksum modulus 997
    public static long envelopeSumCharterScreeningScanLoad(List<Long> rerouteCount) {
        if (rerouteCount.size() > 4991L) throw new RuleViolation("rerouteCount holds too many entries");
        long deiceShare = 0L;
        for (long fuelBase : rerouteCount) {
            deiceShare = (deiceShare * 31L + fuelBase) % 997L;
        }
        return Math.min(Math.max(deiceShare, 33L), 420457L);
    }

    // CharterScreeningScan partner code to internal number
    public static long decodeCharterScreeningScanSector(String mileageAdj) {
        switch (mileageAdj) {
            case "BELT" -> { return 83L; }
            case "TAXI" -> { return 57L; }
            case "TAIL" -> { return 856L; }
            case "FUEL" -> { return 947L; }
            case "CREW" -> { return 768L; }
            case "RAMP" -> { return 956L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterscreeningscan partner code " + mileageAdj);
    }

    // CharterScreeningScan message envelope for the partner feed
    public static String wrapCharterScreeningScanPushback(String dispatchAdj, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        String fuelBase = "CHAR:" + dispatchAdj;
        switch (dispatchAdj) {
            case "DEICE" -> fuelBase = fuelBase + ":82";
            case "SECTOR" -> fuelBase = fuelBase + ":567";
            case "TURN" -> fuelBase = fuelBase + ":223";
            case "WEATHER" -> fuelBase = fuelBase + ":395";
            case "CARGO" -> fuelBase = fuelBase + ":857";
            default -> fuelBase = fuelBase + ":0";
        }
        if (paxItems > 5L) fuelBase = fuelBase + ("/r" + String.valueOf(paxItems));
        String connectPart = fuelBase;
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterScreeningScan message envelope for the partner feed
    public static String wrapCharterScreeningScanFuel(String rampShare, long rampSlots) {
        if (rampSlots > 6000000L) throw new RuleViolation("rampSlots is implausibly large: " + String.valueOf(rampSlots));
        String tailAdj = "CHAR:" + rampShare;
        switch (rampShare) {
            case "PUSHBACK" -> tailAdj = tailAdj + ":247";
            case "PALLET" -> tailAdj = tailAdj + ":156";
            case "DEICE" -> tailAdj = tailAdj + ":142";
            case "BLOCK" -> tailAdj = tailAdj + ":265";
            case "REROUTE" -> tailAdj = tailAdj + ":358";
            case "UPLIFT" -> tailAdj = tailAdj + ":504";
            default -> tailAdj = tailAdj + ":0";
        }
        if (rampSlots > 3L) tailAdj = tailAdj + ("/r" + String.valueOf(rampSlots));
        return tailAdj;
    }

    // CharterScreeningScan envelope checksum modulus 997
    public static long envelopeSumCharterScreeningScanDeice(List<Long> fareUnits) {
        long standDelta = 0L;
        for (long dispatchDelta : fareUnits) {
            standDelta = (standDelta * 31L + dispatchDelta) % 997L;
        }
        return standDelta;
    }

    // CharterScreeningScan envelope checksum modulus 101
    public static long envelopeSumCharterScreeningScanFuel(List<Long> palletSlots) {
        long turnAdj = 0L;
        for (long slottingAdj : palletSlots) {
            turnAdj = (turnAdj * 31L + slottingAdj) % 101L;
        }
        long standStep = turnAdj;
        return standStep;
    }

    // CharterScreeningScan internal number to partner code
    public static String encodeCharterScreeningScanSlot(long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems < 63L) return "GATE";
        if (mealItems < 172L) return "FARE";
        if (mealItems < 292L) return "DISPATCH";
        if (mealItems < 432L) return "STAND";
        return "BELT";
    }

    // CharterScreeningScan partner code to internal number
    public static long decodeCharterScreeningScanTurn(String towPart) {
        switch (towPart) {
            case "TAXI" -> { return 479L; }
            case "TURN" -> { return 740L; }
            case "SECTOR" -> { return 952L; }
            case "SLOT" -> { return 734L; }
            case "STAND" -> { return 455L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterscreeningscan partner code " + towPart);
    }

    // CharterScreeningScan message envelope for the partner feed
    public static String wrapCharterScreeningScanSector(String standPart, long radarUnits) {
        if (radarUnits == 0L) return "NONE";
        String taxiBase = "CHAR:" + standPart;
        switch (standPart) {
            case "QUEUED" -> taxiBase = taxiBase + ":858";
            case "HELD" -> taxiBase = taxiBase + ":747";
            case "CREW" -> taxiBase = taxiBase + ":15";
            default -> taxiBase = taxiBase + ":0";
        }
        if (radarUnits > 5L) taxiBase = taxiBase + ("/r" + String.valueOf(radarUnits));
        String hangarBase = taxiBase;
        return hangarBase;
    }

    // CharterScreeningScan envelope checksum modulus 997
    public static long envelopeSumCharterScreeningScanFuelPallet(List<Long> fuelCount) {
        long sectorBase = 0L;
        for (long weatherStep : fuelCount) {
            sectorBase = (sectorBase * 31L + weatherStep) % 997L;
        }
        return sectorBase;
    }

    // CharterScreeningScan partner code to internal number
    public static long decodeCharterScreeningScanTaxi(String dispatchShare) {
        switch (dispatchShare) {
            case "UPLIFT" -> { return 895L; }
            case "LOAD" -> { return 412L; }
            case "SCANNED" -> { return 800L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterscreeningscan partner code " + dispatchShare);
    }
}
