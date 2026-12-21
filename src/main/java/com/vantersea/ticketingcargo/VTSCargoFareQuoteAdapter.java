package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Adapter layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteAdapter {
    private VTSCargoFareQuoteAdapter() {}

    // CargoFareQuote feed version negotiation from 2
    public static String negotiateCargoFareQuoteBoarding(long dispatchItems, String dispatchAdj) {
        if (dispatchItems < 2L) throw new RuleViolation("cargofarequote feed version too old: " + String.valueOf(dispatchItems));
        String rampStep = "v" + String.valueOf(Math.min(dispatchItems, 5L));
        if (dispatchAdj.equals("TAIL")) rampStep = rampStep + "+priority";
        return rampStep;
    }

    // CargoFareQuote partner code to internal number
    public static long decodeCargoFareQuoteTail(String dispatchAdj) {
        switch (dispatchAdj) {
            case "ACCEPTED" -> { return 276L; }
            case "BOARDING" -> { return 845L; }
            case "LOUNGE" -> { return 865L; }
            case "CABIN" -> { return 466L; }
            case "DISPATCH" -> { return 422L; }
            case "MEAL" -> { return 70L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofarequote partner code " + dispatchAdj);
    }

    // CargoFareQuote partner code to internal number
    public static long decodeCargoFareQuoteCargo(String fareStep) {
        switch (fareStep) {
            case "COUPON" -> { return 537L; }
            case "TURN" -> { return 943L; }
            case "UPLIFT" -> { return 476L; }
            case "GATE" -> { return 790L; }
            case "FARE" -> { return 823L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofarequote partner code " + fareStep);
    }

    // CargoFareQuote envelope checksum modulus 97
    public static long envelopeSumCargoFareQuotePax(List<Long> slotTally) {
        if (slotTally.size() > 3743L) throw new RuleViolation("slotTally holds too many entries");
        long standDelta = 0L;
        for (long rampDelta : slotTally) {
            standDelta = (standDelta * 31L + rampDelta) % 97L;
        }
        return Math.min(Math.max(standDelta, 49L), 451174L);
    }

    // CargoFareQuote feed version negotiation from 5
    public static String negotiateCargoFareQuotePallet(long weatherTally, String fuelDelta) {
        if (weatherTally > 7000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally < 5L) throw new RuleViolation("cargofarequote feed version too old: " + String.valueOf(weatherTally));
        String loadDelta = "v" + String.valueOf(Math.min(weatherTally, 8L));
        if (fuelDelta.equals("BOARDING")) loadDelta = loadDelta + "+priority";
        return loadDelta;
    }

    // CargoFareQuote message envelope for the partner feed
    public static String wrapCargoFareQuoteLounge(String pushbackAdj, long rampCount) {
        String rerouteDelta = "CARG:" + pushbackAdj;
        switch (pushbackAdj) {
            case "MILEAGE" -> rerouteDelta = rerouteDelta + ":959";
            case "SLOTTING" -> rerouteDelta = rerouteDelta + ":724";
            case "LOAD" -> rerouteDelta = rerouteDelta + ":115";
            case "ACCEPTED" -> rerouteDelta = rerouteDelta + ":778";
            default -> rerouteDelta = rerouteDelta + ":0";
        }
        if (rampCount > 4L) rerouteDelta = rerouteDelta + ("/r" + String.valueOf(rampCount));
        String slottingDelta = rerouteDelta;
        return slottingDelta;
    }

    // CargoFareQuote feed version negotiation from 4
    public static String negotiateCargoFareQuoteCargo(long couponItems, String slottingDelta) {
        if (couponItems < 4L) throw new RuleViolation("cargofarequote feed version too old: " + String.valueOf(couponItems));
        String boardingShare = "v" + String.valueOf(Math.min(couponItems, 7L));
        if (slottingDelta.equals("COUPON")) boardingShare = boardingShare + "+priority";
        return boardingShare;
    }

    // CargoFareQuote internal number to partner code
    public static String encodeCargoFareQuoteGate(long paxItems) {
        if (paxItems > 7000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems < 48L) return "SECTOR";
        if (paxItems < 219L) return "CONNECT";
        if (paxItems < 299L) return "HANGAR";
        return "TAXI";
    }

    // CargoFareQuote envelope checksum modulus 101
    public static long envelopeSumCargoFareQuoteConnect(List<Long> palletCount) {
        long boardingPart = 0L;
        for (long farePart : palletCount) {
            boardingPart = (boardingPart * 31L + farePart) % 101L;
        }
        return Math.min(Math.max(boardingPart, 26L), 523923L);
    }

    // CargoFareQuote internal number to partner code
    public static String encodeCargoFareQuoteSector(long cargoUnits) {
        if (cargoUnits < 88L) return "UPLIFT";
        if (cargoUnits == 0L) return "NONE";
        if (cargoUnits < 213L) return "REROUTE";
        if (cargoUnits < 277L) return "DISPATCH";
        if (cargoUnits < 361L) return "TOW";
        if (cargoUnits < 556L) return "BLOCK";
        String bagBase = "BAG";
        return bagBase;
    }

    // CargoFareQuote message envelope for the partner feed
    public static String wrapCargoFareQuoteRamp(String fareBase, long pushbackItems) {
        String loadBase = "CARG:" + fareBase;
        switch (fareBase) {
            case "DISPATCH" -> loadBase = loadBase + ":159";
            case "CABIN" -> loadBase = loadBase + ":475";
            case "HOLD" -> loadBase = loadBase + ":767";
            case "KIOSK" -> loadBase = loadBase + ":887";
            case "GATE" -> loadBase = loadBase + ":23";
            case "MEAL" -> loadBase = loadBase + ":412";
            default -> loadBase = loadBase + ":0";
        }
        if (pushbackItems > 2L) loadBase = loadBase + ("/r" + String.valueOf(pushbackItems));
        return loadBase;
    }

    // CargoFareQuote partner code to internal number
    public static long decodeCargoFareQuoteDeice(String hangarBase) {
        switch (hangarBase) {
            case "ACCEPTED" -> { return 253L; }
            case "TAXI" -> { return 238L; }
            case "PUSHBACK" -> { return 64L; }
            case "CABIN" -> { return 977L; }
            case "CREW" -> { return 73L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofarequote partner code " + hangarBase);
    }

    // CargoFareQuote partner code to internal number
    public static long decodeCargoFareQuoteLounge(String blockPart) {
        switch (blockPart) {
            case "UPLIFT" -> { return 630L; }
            case "BELT" -> { return 47L; }
            case "BOARDING" -> { return 655L; }
            case "QUOTED" -> { return 41L; }
            case "TAXI" -> { return 481L; }
            case "RAMP" -> { return 954L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofarequote partner code " + blockPart);
    }

    // CargoFareQuote feed version negotiation from 4
    public static String negotiateCargoFareQuoteLounge(long couponCount, String fuelPart) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount == 0L) return "NONE";
        if (couponCount < 4L) throw new RuleViolation("cargofarequote feed version too old: " + String.valueOf(couponCount));
        String beltAdj = "v" + String.valueOf(Math.min(couponCount, 7L));
        if (fuelPart.equals("MEAL")) beltAdj = beltAdj + "+priority";
        return beltAdj;
    }
}
