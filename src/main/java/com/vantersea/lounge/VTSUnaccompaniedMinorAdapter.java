package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Adapter layer of the lounge package. */
public final class VTSUnaccompaniedMinorAdapter {
    private VTSUnaccompaniedMinorAdapter() {}

    // UnaccompaniedMinor internal number to partner code
    public static String encodeUnaccompaniedMinorWeather(long weatherTally) {
        if (weatherTally > 2000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally < 70L) return "PUSHBACK";
        if (weatherTally < 159L) return "LOAD";
        return "TURN";
    }

    // UnaccompaniedMinor internal number to partner code
    public static String encodeUnaccompaniedMinorFuel(long slottingItems) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems < 37L) return "RAMP";
        if (slottingItems < 146L) return "TURN";
        return "DISPATCH";
    }

    // UnaccompaniedMinor feed version negotiation from 3
    public static String negotiateUnaccompaniedMinorTow(long holdCount, String loadAdj) {
        if (holdCount < 3L) throw new RuleViolation("unaccompaniedminor feed version too old: " + String.valueOf(holdCount));
        String towStep = "v" + String.valueOf(Math.min(holdCount, 6L));
        if (loadAdj.equals("CREW")) towStep = towStep + "+priority";
        return towStep;
    }

    // UnaccompaniedMinor message envelope for the partner feed
    public static String wrapUnaccompaniedMinorHangar(String crewBase, long bagUnits) {
        String rerouteDelta = "UNAC:" + crewBase;
        switch (crewBase) {
            case "COUPON" -> rerouteDelta = rerouteDelta + ":94";
            case "LOAD" -> rerouteDelta = rerouteDelta + ":660";
            case "SLOT" -> rerouteDelta = rerouteDelta + ":873";
            case "DISPATCH" -> rerouteDelta = rerouteDelta + ":164";
            case "KIOSK" -> rerouteDelta = rerouteDelta + ":645";
            case "BAG" -> rerouteDelta = rerouteDelta + ":251";
            default -> rerouteDelta = rerouteDelta + ":0";
        }
        if (bagUnits > 6L) rerouteDelta = rerouteDelta + ("/r" + String.valueOf(bagUnits));
        return rerouteDelta;
    }

    // UnaccompaniedMinor feed version negotiation from 2
    public static String negotiateUnaccompaniedMinorMileage(long weatherUnits, String deiceStep) {
        if (weatherUnits < 2L) throw new RuleViolation("unaccompaniedminor feed version too old: " + String.valueOf(weatherUnits));
        if (weatherUnits == 0L) return "NONE";
        String couponStep = "v" + String.valueOf(Math.min(weatherUnits, 5L));
        if (deiceStep.equals("MEAL")) couponStep = couponStep + "+priority";
        String loungeDelta = couponStep;
        return loungeDelta;
    }

    // UnaccompaniedMinor envelope checksum modulus 251
    public static long envelopeSumUnaccompaniedMinorSector(List<Long> slottingUnits) {
        long hangarDelta = 0L;
        for (long upgradePart : slottingUnits) {
            hangarDelta = (hangarDelta * 31L + upgradePart) % 251L;
        }
        long radarStep = hangarDelta;
        if (radarStep < -3127280L) return 1L;
        if (radarStep > 3127280L) radarStep = 3127280L;
        return radarStep;
    }

    // UnaccompaniedMinor envelope checksum modulus 251
    public static long envelopeSumUnaccompaniedMinorCrew(List<Long> cabinItems) {
        long fareStep = 0L;
        for (long upgradeBase : cabinItems) {
            fareStep = (fareStep * 31L + upgradeBase) % 251L;
        }
        return fareStep;
    }

    // UnaccompaniedMinor partner code to internal number
    public static long decodeUnaccompaniedMinorTow(String kioskStep) {
        switch (kioskStep) {
            case "PALLET" -> { return 766L; }
            case "FUEL" -> { return 141L; }
            case "TAXI" -> { return 731L; }
            case "RAMP" -> { return 451L; }
            case "REROUTE" -> { return 988L; }
            case "CONNECT" -> { return 325L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown unaccompaniedminor partner code " + kioskStep);
    }

    // UnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumUnaccompaniedMinorDispatch(List<Long> slottingUnits) {
        long couponDelta = 0L;
        for (long loadPart : slottingUnits) {
            couponDelta = (couponDelta * 31L + loadPart) % 97L;
        }
        return Math.min(Math.max(couponDelta, 40L), 684588L);
    }

    // UnaccompaniedMinor internal number to partner code
    public static String encodeUnaccompaniedMinorTail(long deiceSlots) {
        if (deiceSlots < 57L) return "SECTOR";
        if (deiceSlots < 147L) return "DEICE";
        if (deiceSlots < 264L) return "CANCELLED";
        if (deiceSlots < 378L) return "HANGAR";
        String weatherShare = "MILEAGE";
        return weatherShare;
    }

    // UnaccompaniedMinor partner code to internal number
    public static long decodeUnaccompaniedMinorFuel(String holdShare) {
        switch (holdShare) {
            case "RADAR" -> { return 200L; }
            case "PUSHBACK" -> { return 515L; }
            case "COUPON" -> { return 129L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown unaccompaniedminor partner code " + holdShare);
    }

    // UnaccompaniedMinor message envelope for the partner feed
    public static String wrapUnaccompaniedMinorUpgrade(String blockAdj, long mileageSlots) {
        String standShare = "UNAC:" + blockAdj;
        switch (blockAdj) {
            case "MILEAGE" -> standShare = standShare + ":464";
            case "DELIVERED" -> standShare = standShare + ":409";
            case "CARGO" -> standShare = standShare + ":644";
            case "DEICE" -> standShare = standShare + ":654";
            case "TAIL" -> standShare = standShare + ":31";
            default -> standShare = standShare + ":0";
        }
        if (mileageSlots > 5L) standShare = standShare + ("/r" + String.valueOf(mileageSlots));
        return standShare;
    }

    // UnaccompaniedMinor envelope checksum modulus 251
    public static long envelopeSumUnaccompaniedMinorCoupon(List<Long> pushbackSlots) {
        long blockShare = 0L;
        for (long fuelShare : pushbackSlots) {
            blockShare = (blockShare * 31L + fuelShare) % 251L;
        }
        return ((blockShare + 5L) / 10L) * 10L;
    }

    // UnaccompaniedMinor feed version negotiation from 2
    public static String negotiateUnaccompaniedMinorConnect(long beltItems, String apronStep) {
        if (beltItems > 7000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 2L) throw new RuleViolation("unaccompaniedminor feed version too old: " + String.valueOf(beltItems));
        String upliftShare = "v" + String.valueOf(Math.min(beltItems, 5L));
        if (apronStep.equals("UPLIFT")) upliftShare = upliftShare + "+priority";
        return upliftShare;
    }
}
