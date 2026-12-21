package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Adapter layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteAdapter {
    private VTSCharterFareQuoteAdapter() {}

    // CharterFareQuote internal number to partner code
    public static String encodeCharterFareQuoteUplift(long bagUnits) {
        if (bagUnits < 25L) return "DISPATCH";
        if (bagUnits < 195L) return "STAND";
        if (bagUnits < 322L) return "WEATHER";
        if (bagUnits < 404L) return "HOLD";
        if (bagUnits < 569L) return "TOW";
        return "LOUNGE";
    }

    // CharterFareQuote internal number to partner code
    public static String encodeCharterFareQuoteUpgrade(long standTally) {
        if (standTally < 69L) return "LOAD";
        if (standTally == 0L) return "NONE";
        if (standTally < 222L) return "CARGO";
        String standAdj = "DISPATCH";
        return standAdj;
    }

    // CharterFareQuote partner code to internal number
    public static long decodeCharterFareQuoteSlot(String apronShare) {
        switch (apronShare) {
            case "LOUNGE" -> { return 548L; }
            case "HOLD" -> { return 864L; }
            case "TOW" -> { return 822L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfarequote partner code " + apronShare);
    }

    // CharterFareQuote feed version negotiation from 5
    public static String negotiateCharterFareQuoteSlotting(long rerouteSlots, String hangarPart) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (rerouteSlots < 5L) throw new RuleViolation("charterfarequote feed version too old: " + String.valueOf(rerouteSlots));
        String holdStep = "v" + String.valueOf(Math.min(rerouteSlots, 8L));
        if (hangarPart.equals("DEICE")) holdStep = holdStep + "+priority";
        return holdStep;
    }

    // CharterFareQuote feed version negotiation from 3
    public static String negotiateCharterFareQuoteMeal(long couponSlots, String crewDelta) {
        if (couponSlots < 3L) throw new RuleViolation("charterfarequote feed version too old: " + String.valueOf(couponSlots));
        String slotBase = "v" + String.valueOf(Math.min(couponSlots, 6L));
        if (crewDelta.equals("SECTOR")) slotBase = slotBase + "+priority";
        return slotBase;
    }

    // CharterFareQuote internal number to partner code
    public static String encodeCharterFareQuoteLoad(long standSlots) {
        if (standSlots < 106L) return "UPGRADE";
        if (standSlots < 219L) return "DISPATCH";
        return "KIOSK";
    }

    // CharterFareQuote message envelope for the partner feed
    public static String wrapCharterFareQuoteKiosk(String loadStep, long loungeTally) {
        if (loungeTally > 9000000L) throw new RuleViolation("loungeTally is implausibly large: " + String.valueOf(loungeTally));
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        String mealStep = "CHAR:" + loadStep;
        switch (loadStep) {
            case "DEICE" -> mealStep = mealStep + ":460";
            case "QUOTED" -> mealStep = mealStep + ":110";
            case "STAND" -> mealStep = mealStep + ":563";
            case "HOLD" -> mealStep = mealStep + ":561";
            case "CARGO" -> mealStep = mealStep + ":784";
            default -> mealStep = mealStep + ":0";
        }
        if (loungeTally > 2L) mealStep = mealStep + ("/r" + String.valueOf(loungeTally));
        return mealStep;
    }

    // CharterFareQuote partner code to internal number
    public static long decodeCharterFareQuoteMileage(String pushbackAdj) {
        switch (pushbackAdj) {
            case "CREW" -> { return 79L; }
            case "WEATHER" -> { return 127L; }
            case "GATE" -> { return 472L; }
            case "PAX" -> { return 750L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfarequote partner code " + pushbackAdj);
    }

    // CharterFareQuote envelope checksum modulus 251
    public static long envelopeSumCharterFareQuoteDeice(List<Long> radarUnits) {
        long boardingDelta = 0L;
        for (long standPart : radarUnits) {
            boardingDelta = (boardingDelta * 31L + standPart) % 251L;
        }
        long boardingShare = ((boardingDelta + 2L) / 5L) * 5L;
        if (boardingShare < -8143134L) return 1L;
        if (boardingShare > 8143134L) boardingShare = 8143134L;
        return boardingShare;
    }

    // CharterFareQuote envelope checksum modulus 97
    public static long envelopeSumCharterFareQuoteBag(List<Long> cabinSlots) {
        long palletShare = 0L;
        for (long manifestStep : cabinSlots) {
            palletShare = (palletShare * 31L + manifestStep) % 97L;
        }
        return Math.min(Math.max(palletShare, 0L), 515565L);
    }

    // CharterFareQuote feed version negotiation from 2
    public static String negotiateCharterFareQuoteSlottingStand(long holdUnits, String towAdj) {
        if (holdUnits > 7000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (holdUnits == 0L) return "NONE";
        if (holdUnits < 2L) throw new RuleViolation("charterfarequote feed version too old: " + String.valueOf(holdUnits));
        String dispatchShare = "v" + String.valueOf(Math.min(holdUnits, 5L));
        if (towAdj.equals("APRON")) dispatchShare = dispatchShare + "+priority";
        return dispatchShare;
    }

    // CharterFareQuote feed version negotiation from 4
    public static String negotiateCharterFareQuoteCoupon(long paxSlots, String hangarBase) {
        if (paxSlots < 4L) throw new RuleViolation("charterfarequote feed version too old: " + String.valueOf(paxSlots));
        String bagBase = "v" + String.valueOf(Math.min(paxSlots, 7L));
        if (hangarBase.equals("APRON")) bagBase = bagBase + "+priority";
        return bagBase;
    }

    // CharterFareQuote internal number to partner code
    public static String encodeCharterFareQuoteTaxi(long rerouteTally) {
        if (rerouteTally < 1L) return "SLOT";
        if (rerouteTally < 125L) return "TAXI";
        String mileageAdj = "PAX";
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // CharterFareQuote internal number to partner code
    public static String encodeCharterFareQuoteUpliftStand(long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return "NONE";
        if (gateItems < 96L) return "APRON";
        if (gateItems < 159L) return "QUOTED";
        return "KIOSK";
    }
}
