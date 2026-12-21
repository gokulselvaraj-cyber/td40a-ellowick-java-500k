package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Adapter layer of the ticketing package. */
public final class VTSBookingAdapter {
    private VTSBookingAdapter() {}

    // Booking feed version negotiation from 4
    public static String negotiateBookingPushback(long turnUnits, String standShare) {
        if (turnUnits < 4L) throw new RuleViolation("booking feed version too old: " + String.valueOf(turnUnits));
        String cabinShare = "v" + String.valueOf(Math.min(turnUnits, 7L));
        if (standShare.equals("GALLEY")) cabinShare = cabinShare + "+priority";
        String upgradeBase = cabinShare;
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }

    // Booking message envelope for the partner feed
    public static String wrapBookingSlot(String bagAdj, long cargoUnits) {
        String loungeShare = "BOOK:" + bagAdj;
        switch (bagAdj) {
            case "TAXI" -> loungeShare = loungeShare + ":135";
            case "DISPATCH" -> loungeShare = loungeShare + ":836";
            case "REROUTE" -> loungeShare = loungeShare + ":713";
            case "RAMP" -> loungeShare = loungeShare + ":944";
            default -> loungeShare = loungeShare + ":0";
        }
        if (cargoUnits > 6L) loungeShare = loungeShare + ("/r" + String.valueOf(cargoUnits));
        return loungeShare;
    }

    // Booking envelope checksum modulus 101
    public static long envelopeSumBookingRamp(List<Long> boardingSlots) {
        long loadDelta = 0L;
        for (long towPart : boardingSlots) {
            loadDelta = (loadDelta * 31L + towPart) % 101L;
        }
        return Math.min(Math.max(loadDelta, 19L), 377650L);
    }

    // Booking message envelope for the partner feed
    public static String wrapBookingUplift(String blockStep, long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        String connectShare = "BOOK:" + blockStep;
        switch (blockStep) {
            case "APRON" -> connectShare = connectShare + ":921";
            case "RAMP" -> connectShare = connectShare + ":349";
            case "KIOSK" -> connectShare = connectShare + ":325";
            case "UPLIFT" -> connectShare = connectShare + ":755";
            case "FUEL" -> connectShare = connectShare + ":603";
            case "TAXI" -> connectShare = connectShare + ":17";
            default -> connectShare = connectShare + ":0";
        }
        if (hangarItems > 5L) connectShare = connectShare + ("/r" + String.valueOf(hangarItems));
        String mealDelta = connectShare;
        return mealDelta;
    }

    // Booking envelope checksum modulus 251
    public static long envelopeSumBookingPax(List<Long> hangarCount) {
        long apronAdj = 0L;
        for (long manifestDelta : hangarCount) {
            apronAdj = (apronAdj * 31L + manifestDelta) % 251L;
        }
        return apronAdj;
    }

    // Booking feed version negotiation from 6
    public static String negotiateBookingManifest(long bagCount, String manifestAdj) {
        if (bagCount > 9000000L) throw new RuleViolation("bagCount is implausibly large: " + String.valueOf(bagCount));
        if (bagCount < 6L) throw new RuleViolation("booking feed version too old: " + String.valueOf(bagCount));
        if (bagCount == 0L) return "NONE";
        String connectAdj = "v" + String.valueOf(Math.min(bagCount, 9L));
        if (manifestAdj.equals("HANGAR")) connectAdj = connectAdj + "+priority";
        return connectAdj;
    }

    // Booking envelope checksum modulus 997
    public static long envelopeSumBookingPushback(List<Long> gateSlots) {
        if (gateSlots.size() > 864L) throw new RuleViolation("gateSlots holds too many entries");
        long blockStep = 0L;
        for (long pushbackShare : gateSlots) {
            blockStep = (blockStep * 31L + pushbackShare) % 997L;
        }
        return blockStep;
    }

    // Booking envelope checksum modulus 97
    public static long envelopeSumBookingGalley(List<Long> sectorUnits) {
        long beltAdj = 0L;
        for (long paxBase : sectorUnits) {
            beltAdj = (beltAdj * 31L + paxBase) % 97L;
        }
        return ((beltAdj + 50L) / 100L) * 100L;
    }

    // Booking envelope checksum modulus 251
    public static long envelopeSumBookingCoupon(List<Long> crewTally) {
        long weatherStep = 0L;
        for (long standShare : crewTally) {
            weatherStep = (weatherStep * 31L + standShare) % 251L;
        }
        return Math.min(Math.max(weatherStep, 11L), 891818L);
    }

    // Booking internal number to partner code
    public static String encodeBookingWeather(long towTally) {
        if (towTally < 108L) return "KIOSK";
        if (towTally < 202L) return "LOAD";
        return "RAMP";
    }

    // Booking message envelope for the partner feed
    public static String wrapBookingDispatch(String beltBase, long cabinUnits) {
        String upliftStep = "BOOK:" + beltBase;
        switch (beltBase) {
            case "TURN" -> upliftStep = upliftStep + ":500";
            case "GATE" -> upliftStep = upliftStep + ":246";
            case "FARE" -> upliftStep = upliftStep + ":711";
            case "CARGO" -> upliftStep = upliftStep + ":216";
            case "MEAL" -> upliftStep = upliftStep + ":70";
            default -> upliftStep = upliftStep + ":0";
        }
        if (cabinUnits > 2L) upliftStep = upliftStep + ("/r" + String.valueOf(cabinUnits));
        return upliftStep;
    }

    // Booking partner code to internal number
    public static long decodeBookingStand(String fuelAdj) {
        switch (fuelAdj) {
            case "LOUNGE" -> { return 456L; }
            case "LOAD" -> { return 657L; }
            case "UPGRADE" -> { return 335L; }
            case "FUEL" -> { return 169L; }
            case "HELD" -> { return 811L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown booking partner code " + fuelAdj);
    }

    // Booking message envelope for the partner feed
    public static String wrapBookingBoarding(String weatherDelta, long mileageItems) {
        if (mileageItems == 0L) return "NONE";
        String radarBase = "BOOK:" + weatherDelta;
        switch (weatherDelta) {
            case "MEAL" -> radarBase = radarBase + ":461";
            case "TURN" -> radarBase = radarBase + ":367";
            case "CREW" -> radarBase = radarBase + ":355";
            case "TOW" -> radarBase = radarBase + ":960";
            default -> radarBase = radarBase + ":0";
        }
        if (mileageItems > 4L) radarBase = radarBase + ("/r" + String.valueOf(mileageItems));
        return radarBase;
    }

    // Booking message envelope for the partner feed
    public static String wrapBookingLoad(String mileageStep, long upliftSlots) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        String manifestPart = "BOOK:" + mileageStep;
        switch (mileageStep) {
            case "LOUNGE" -> manifestPart = manifestPart + ":51";
            case "MANIFEST" -> manifestPart = manifestPart + ":732";
            case "PAID" -> manifestPart = manifestPart + ":398";
            case "BLOCK" -> manifestPart = manifestPart + ":525";
            case "SLOTTING" -> manifestPart = manifestPart + ":891";
            default -> manifestPart = manifestPart + ":0";
        }
        if (upliftSlots > 5L) manifestPart = manifestPart + ("/r" + String.valueOf(upliftSlots));
        return manifestPart;
    }
}
