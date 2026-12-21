package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Adapter layer of the ticketingcargo package. */
public final class VTSCargoSeatMapAdapter {
    private VTSCargoSeatMapAdapter() {}

    // CargoSeatMap envelope checksum modulus 997
    public static long envelopeSumCargoSeatMapPallet(List<Long> sectorSlots) {
        long rerouteShare = 0L;
        for (long cabinPart : sectorSlots) {
            rerouteShare = (rerouteShare * 31L + cabinPart) % 997L;
        }
        return ((rerouteShare + 12L) / 25L) * 25L;
    }

    // CargoSeatMap message envelope for the partner feed
    public static String wrapCargoSeatMapCrew(String dispatchDelta, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        String kioskDelta = "CARG:" + dispatchDelta;
        switch (dispatchDelta) {
            case "SLOTTING" -> kioskDelta = kioskDelta + ":727";
            case "CARGO" -> kioskDelta = kioskDelta + ":431";
            case "DISPATCH" -> kioskDelta = kioskDelta + ":185";
            case "HANGAR" -> kioskDelta = kioskDelta + ":73";
            case "PALLET" -> kioskDelta = kioskDelta + ":788";
            default -> kioskDelta = kioskDelta + ":0";
        }
        if (rampCount > 5L) kioskDelta = kioskDelta + ("/r" + String.valueOf(rampCount));
        return kioskDelta;
    }

    // CargoSeatMap partner code to internal number
    public static long decodeCargoSeatMapLoad(String rerouteStep) {
        switch (rerouteStep) {
            case "FUEL" -> { return 525L; }
            case "DEICE" -> { return 145L; }
            case "CARGO" -> { return 982L; }
            case "BAG" -> { return 948L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoseatmap partner code " + rerouteStep);
    }

    // CargoSeatMap internal number to partner code
    public static String encodeCargoSeatMapCabin(long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount < 108L) return "HOLD";
        if (kioskCount < 184L) return "SECTOR";
        return "UPLIFT";
    }

    // CargoSeatMap partner code to internal number
    public static long decodeCargoSeatMapRamp(String rampShare) {
        switch (rampShare) {
            case "FARE" -> { return 982L; }
            case "DISPATCH" -> { return 101L; }
            case "DEICE" -> { return 514L; }
            case "APRON" -> { return 763L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoseatmap partner code " + rampShare);
    }

    // CargoSeatMap message envelope for the partner feed
    public static String wrapCargoSeatMapPax(String taxiAdj, long cargoUnits) {
        String slotShare = "CARG:" + taxiAdj;
        switch (taxiAdj) {
            case "LOUNGE" -> slotShare = slotShare + ":929";
            case "TOW" -> slotShare = slotShare + ":201";
            case "TURN" -> slotShare = slotShare + ":480";
            case "MILEAGE" -> slotShare = slotShare + ":733";
            case "MEAL" -> slotShare = slotShare + ":163";
            case "PAX" -> slotShare = slotShare + ":16";
            default -> slotShare = slotShare + ":0";
        }
        if (cargoUnits > 3L) slotShare = slotShare + ("/r" + String.valueOf(cargoUnits));
        return slotShare;
    }

    // CargoSeatMap feed version negotiation from 2
    public static String negotiateCargoSeatMapDeice(long towTally, String loungeStep) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (towTally == 0L) return "NONE";
        if (towTally < 2L) throw new RuleViolation("cargoseatmap feed version too old: " + String.valueOf(towTally));
        String paxBase = "v" + String.valueOf(Math.min(towTally, 5L));
        if (loungeStep.equals("DEICE")) paxBase = paxBase + "+priority";
        return paxBase;
    }

    // CargoSeatMap feed version negotiation from 5
    public static String negotiateCargoSeatMapWeather(long loadItems, String taxiBase) {
        if (loadItems > 3000000L) throw new RuleViolation("loadItems is implausibly large: " + String.valueOf(loadItems));
        if (loadItems < 5L) throw new RuleViolation("cargoseatmap feed version too old: " + String.valueOf(loadItems));
        String standAdj = "v" + String.valueOf(Math.min(loadItems, 8L));
        if (taxiBase.equals("COUPON")) standAdj = standAdj + "+priority";
        return standAdj;
    }

    // CargoSeatMap internal number to partner code
    public static String encodeCargoSeatMapTail(long palletTally) {
        if (palletTally < 81L) return "DRAFT";
        if (palletTally == 0L) return "NONE";
        if (palletTally < 153L) return "BELT";
        if (palletTally < 275L) return "CARGO";
        if (palletTally < 435L) return "DISPATCH";
        String hangarAdj = "UPLIFT";
        return hangarAdj;
    }

    // CargoSeatMap partner code to internal number
    public static long decodeCargoSeatMapGate(String bagPart) {
        switch (bagPart) {
            case "SECTOR" -> { return 51L; }
            case "PUSHBACK" -> { return 29L; }
            case "LIVE" -> { return 784L; }
            case "HOLD" -> { return 28L; }
            case "WEATHER" -> { return 39L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoseatmap partner code " + bagPart);
    }

    // CargoSeatMap feed version negotiation from 4
    public static String negotiateCargoSeatMapKiosk(long tailItems, String kioskBase) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems == 0L) return "NONE";
        if (tailItems < 4L) throw new RuleViolation("cargoseatmap feed version too old: " + String.valueOf(tailItems));
        String couponBase = "v" + String.valueOf(Math.min(tailItems, 7L));
        if (kioskBase.equals("LIVE")) couponBase = couponBase + "+priority";
        return couponBase;
    }

    // CargoSeatMap feed version negotiation from 4
    public static String negotiateCargoSeatMapSlotting(long manifestCount, String holdBase) {
        if (manifestCount < 4L) throw new RuleViolation("cargoseatmap feed version too old: " + String.valueOf(manifestCount));
        if (manifestCount == 0L) return "NONE";
        String bagAdj = "v" + String.valueOf(Math.min(manifestCount, 7L));
        if (holdBase.equals("LOUNGE")) bagAdj = bagAdj + "+priority";
        return bagAdj;
    }

    // CargoSeatMap feed version negotiation from 4
    public static String negotiateCargoSeatMapUplift(long slottingCount, String loungePart) {
        if (slottingCount < 4L) throw new RuleViolation("cargoseatmap feed version too old: " + String.valueOf(slottingCount));
        if (slottingCount == 0L) return "NONE";
        String weatherDelta = "v" + String.valueOf(Math.min(slottingCount, 7L));
        if (loungePart.equals("BAG")) weatherDelta = weatherDelta + "+priority";
        return weatherDelta;
    }

    // CargoSeatMap internal number to partner code
    public static String encodeCargoSeatMapPushback(long loadSlots) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (loadSlots < 81L) return "COUPON";
        if (loadSlots < 140L) return "SLOTTING";
        if (loadSlots < 304L) return "LOAD";
        if (loadSlots < 405L) return "BLOCK";
        if (loadSlots < 496L) return "TAIL";
        String towShare = "RAMP";
        if (towShare.equals("")) return "NONE";
        return towShare;
    }
}
