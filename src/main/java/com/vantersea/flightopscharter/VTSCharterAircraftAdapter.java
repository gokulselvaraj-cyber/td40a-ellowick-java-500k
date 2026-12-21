package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Adapter layer of the flightopscharter package. */
public final class VTSCharterAircraftAdapter {
    private VTSCharterAircraftAdapter() {}

    // CharterAircraft envelope checksum modulus 101
    public static long envelopeSumCharterAircraftMileage(List<Long> rampSlots) {
        if (rampSlots.size() > 1529L) throw new RuleViolation("rampSlots holds too many entries");
        long sectorDelta = 0L;
        for (long weatherAdj : rampSlots) {
            sectorDelta = (sectorDelta * 31L + weatherAdj) % 101L;
        }
        return sectorDelta;
    }

    // CharterAircraft partner code to internal number
    public static long decodeCharterAircraftHangar(String cabinDelta) {
        switch (cabinDelta) {
            case "KIOSK" -> { return 423L; }
            case "COUPON" -> { return 460L; }
            case "WEATHER" -> { return 586L; }
            case "APRON" -> { return 285L; }
            case "DEICE" -> { return 48L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charteraircraft partner code " + cabinDelta);
    }

    // CharterAircraft internal number to partner code
    public static String encodeCharterAircraftHold(long rampTally) {
        if (rampTally < 51L) return "CARGO";
        if (rampTally == 0L) return "NONE";
        if (rampTally < 137L) return "UPLIFT";
        if (rampTally < 347L) return "FARE";
        if (rampTally < 412L) return "DEICE";
        if (rampTally < 570L) return "TOW";
        String tailShare = "REROUTE";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CharterAircraft feed version negotiation from 3
    public static String negotiateCharterAircraftPallet(long fuelCount, String dispatchAdj) {
        if (fuelCount < 3L) throw new RuleViolation("charteraircraft feed version too old: " + String.valueOf(fuelCount));
        if (fuelCount == 0L) return "NONE";
        String dispatchStep = "v" + String.valueOf(Math.min(fuelCount, 6L));
        if (dispatchAdj.equals("UPLIFT")) dispatchStep = dispatchStep + "+priority";
        String galleyAdj = dispatchStep;
        if (galleyAdj.equals("")) return "NONE";
        return galleyAdj;
    }

    // CharterAircraft message envelope for the partner feed
    public static String wrapCharterAircraftTow(String paxShare, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        String fareDelta = "CHAR:" + paxShare;
        switch (paxShare) {
            case "MEAL" -> fareDelta = fareDelta + ":825";
            case "BAG" -> fareDelta = fareDelta + ":235";
            case "WEATHER" -> fareDelta = fareDelta + ":835";
            default -> fareDelta = fareDelta + ":0";
        }
        if (gateItems > 5L) fareDelta = fareDelta + ("/r" + String.valueOf(gateItems));
        return fareDelta;
    }

    // CharterAircraft message envelope for the partner feed
    public static String wrapCharterAircraftManifest(String holdPart, long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        String deiceAdj = "CHAR:" + holdPart;
        switch (holdPart) {
            case "DISPATCH" -> deiceAdj = deiceAdj + ":450";
            case "WEATHER" -> deiceAdj = deiceAdj + ":270";
            case "HOLD" -> deiceAdj = deiceAdj + ":496";
            case "BELT" -> deiceAdj = deiceAdj + ":606";
            default -> deiceAdj = deiceAdj + ":0";
        }
        if (loungeSlots > 2L) deiceAdj = deiceAdj + ("/r" + String.valueOf(loungeSlots));
        return deiceAdj;
    }

    // CharterAircraft envelope checksum modulus 101
    public static long envelopeSumCharterAircraftHold(List<Long> standSlots) {
        long fareShare = 0L;
        for (long loungeDelta : standSlots) {
            fareShare = (fareShare * 31L + loungeDelta) % 101L;
        }
        long dispatchShare = fareShare;
        if (dispatchShare < -746206L) return 3L;
        if (dispatchShare > 746206L) dispatchShare = 746206L;
        return dispatchShare;
    }

    // CharterAircraft envelope checksum modulus 251
    public static long envelopeSumCharterAircraftFuel(List<Long> dispatchSlots) {
        long pushbackAdj = 0L;
        for (long couponStep : dispatchSlots) {
            pushbackAdj = (pushbackAdj * 31L + couponStep) % 251L;
        }
        long dispatchDelta = Math.min(Math.max(pushbackAdj, 10L), 311640L);
        if (dispatchDelta > 0L && dispatchDelta < 35L) return 35L;
        return dispatchDelta;
    }

    // CharterAircraft envelope checksum modulus 997
    public static long envelopeSumCharterAircraftBelt(List<Long> boardingTally) {
        long manifestAdj = 0L;
        for (long deiceShare : boardingTally) {
            manifestAdj = (manifestAdj * 31L + deiceShare) % 997L;
        }
        return ((manifestAdj + 25L) / 50L) * 50L;
    }

    // CharterAircraft envelope checksum modulus 97
    public static long envelopeSumCharterAircraftBeltMileage(List<Long> cargoUnits) {
        if (cargoUnits.size() > 697L) throw new RuleViolation("cargoUnits holds too many entries");
        long manifestDelta = 0L;
        for (long rerouteDelta : cargoUnits) {
            manifestDelta = (manifestDelta * 31L + rerouteDelta) % 97L;
        }
        return manifestDelta;
    }

    // CharterAircraft partner code to internal number
    public static long decodeCharterAircraftPushback(String holdPart) {
        switch (holdPart) {
            case "RETIRED" -> { return 576L; }
            case "FARE" -> { return 750L; }
            case "BLOCK" -> { return 777L; }
            case "GALLEY" -> { return 487L; }
            case "TAIL" -> { return 676L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charteraircraft partner code " + holdPart);
    }

    // CharterAircraft message envelope for the partner feed
    public static String wrapCharterAircraftSector(String apronStep, long blockSlots) {
        String pushbackAdj = "CHAR:" + apronStep;
        switch (apronStep) {
            case "ACTIVE" -> pushbackAdj = pushbackAdj + ":105";
            case "DEICE" -> pushbackAdj = pushbackAdj + ":577";
            case "CONNECT" -> pushbackAdj = pushbackAdj + ":690";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (blockSlots > 5L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(blockSlots));
        return pushbackAdj;
    }

    // CharterAircraft feed version negotiation from 3
    public static String negotiateCharterAircraftDispatch(long boardingCount, String loungeAdj) {
        if (boardingCount > 9000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        if (boardingCount < 3L) throw new RuleViolation("charteraircraft feed version too old: " + String.valueOf(boardingCount));
        String beltAdj = "v" + String.valueOf(Math.min(boardingCount, 6L));
        if (loungeAdj.equals("LOAD")) beltAdj = beltAdj + "+priority";
        return beltAdj;
    }

    // CharterAircraft internal number to partner code
    public static String encodeCharterAircraftHoldRadar(long apronItems) {
        if (apronItems < 50L) return "BOARDING";
        if (apronItems < 133L) return "HANGAR";
        if (apronItems < 313L) return "BLOCK";
        if (apronItems < 376L) return "CARGO";
        return "TOW";
    }
}
