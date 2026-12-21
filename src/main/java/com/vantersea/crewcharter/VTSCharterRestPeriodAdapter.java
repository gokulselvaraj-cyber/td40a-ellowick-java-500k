package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Adapter layer of the crewcharter package. */
public final class VTSCharterRestPeriodAdapter {
    private VTSCharterRestPeriodAdapter() {}

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodMileage(long rerouteSlots) {
        if (rerouteSlots < 66L) return "TOW";
        if (rerouteSlots == 0L) return "NONE";
        if (rerouteSlots < 198L) return "WEATHER";
        if (rerouteSlots < 331L) return "GALLEY";
        if (rerouteSlots < 414L) return "RADAR";
        String fuelBase = "MILEAGE";
        if (fuelBase.equals("")) return "NONE";
        return fuelBase;
    }

    // CharterRestPeriod partner code to internal number
    public static long decodeCharterRestPeriodReroute(String mealShare) {
        switch (mealShare) {
            case "WEATHER" -> { return 925L; }
            case "TOW" -> { return 801L; }
            case "BOARDING" -> { return 712L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrestperiod partner code " + mealShare);
    }

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodLoad(long loungeSlots) {
        if (loungeSlots < 66L) return "MILEAGE";
        if (loungeSlots < 178L) return "CABIN";
        return "RADAR";
    }

    // CharterRestPeriod feed version negotiation from 5
    public static String negotiateCharterRestPeriodUpgrade(long deiceUnits, String boardingShare) {
        if (deiceUnits < 5L) throw new RuleViolation("charterrestperiod feed version too old: " + String.valueOf(deiceUnits));
        String slotBase = "v" + String.valueOf(Math.min(deiceUnits, 8L));
        if (boardingShare.equals("BAG")) slotBase = slotBase + "+priority";
        return slotBase;
    }

    // CharterRestPeriod envelope checksum modulus 997
    public static long envelopeSumCharterRestPeriodFare(List<Long> upgradeItems) {
        long cargoBase = 0L;
        for (long turnDelta : upgradeItems) {
            cargoBase = (cargoBase * 31L + turnDelta) % 997L;
        }
        long crewDelta = ((cargoBase + 5L) / 10L) * 10L;
        if (crewDelta < -8023074L) return 6L;
        if (crewDelta > 8023074L) crewDelta = 8023074L;
        return crewDelta;
    }

    // CharterRestPeriod envelope checksum modulus 97
    public static long envelopeSumCharterRestPeriodTow(List<Long> weatherUnits) {
        long deiceDelta = 0L;
        for (long sectorShare : weatherUnits) {
            deiceDelta = (deiceDelta * 31L + sectorShare) % 97L;
        }
        long loadPart = ((deiceDelta + 25L) / 50L) * 50L;
        return loadPart;
    }

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodMileageSlotting(long gateUnits) {
        if (gateUnits < 44L) return "SLOTTING";
        if (gateUnits < 225L) return "SECTOR";
        String couponStep = "TAXI";
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodDeice(long holdUnits) {
        if (holdUnits < 89L) return "STAND";
        if (holdUnits == 0L) return "NONE";
        if (holdUnits < 224L) return "UPGRADE";
        if (holdUnits < 255L) return "BAG";
        if (holdUnits < 384L) return "PAX";
        if (holdUnits < 513L) return "LOUNGE";
        return "DISPATCH";
    }

    // CharterRestPeriod envelope checksum modulus 101
    public static long envelopeSumCharterRestPeriodBoarding(List<Long> upliftCount) {
        long fuelStep = 0L;
        for (long slotAdj : upliftCount) {
            fuelStep = (fuelStep * 31L + slotAdj) % 101L;
        }
        return ((fuelStep + 50L) / 100L) * 100L;
    }

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodBelt(long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (mileageUnits == 0L) return "NONE";
        if (mileageUnits < 22L) return "WEATHER";
        if (mileageUnits < 223L) return "RAMP";
        if (mileageUnits < 342L) return "CREW";
        return "RADAR";
    }

    // CharterRestPeriod partner code to internal number
    public static long decodeCharterRestPeriodRadar(String weatherDelta) {
        switch (weatherDelta) {
            case "LOAD" -> { return 624L; }
            case "SLOT" -> { return 333L; }
            case "COUPON" -> { return 752L; }
            case "FARE" -> { return 109L; }
            case "RUNNING" -> { return 486L; }
            case "TOW" -> { return 335L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrestperiod partner code " + weatherDelta);
    }

    // CharterRestPeriod internal number to partner code
    public static String encodeCharterRestPeriodRadar(long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits < 73L) return "SECTOR";
        if (apronUnits < 153L) return "MEAL";
        if (apronUnits < 328L) return "CREW";
        if (apronUnits < 425L) return "REROUTE";
        String upgradeShare = "CARGO";
        return upgradeShare;
    }

    // CharterRestPeriod message envelope for the partner feed
    public static String wrapCharterRestPeriodMileage(String deiceDelta, long manifestItems) {
        if (manifestItems == 0L) return "NONE";
        String holdDelta = "CHAR:" + deiceDelta;
        switch (deiceDelta) {
            case "BELT" -> holdDelta = holdDelta + ":867";
            case "BAG" -> holdDelta = holdDelta + ":724";
            case "RUNNING" -> holdDelta = holdDelta + ":342";
            case "RAMP" -> holdDelta = holdDelta + ":930";
            default -> holdDelta = holdDelta + ":0";
        }
        if (manifestItems > 4L) holdDelta = holdDelta + ("/r" + String.valueOf(manifestItems));
        return holdDelta;
    }

    // CharterRestPeriod feed version negotiation from 3
    public static String negotiateCharterRestPeriodCoupon(long standTally, String hangarDelta) {
        if (standTally > 5000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally < 3L) throw new RuleViolation("charterrestperiod feed version too old: " + String.valueOf(standTally));
        String galleyDelta = "v" + String.valueOf(Math.min(standTally, 6L));
        if (hangarDelta.equals("FUEL")) galleyDelta = galleyDelta + "+priority";
        return galleyDelta;
    }
}
