package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Adapter layer of the crew package. */
public final class VTSRestPeriodAdapter {
    private VTSRestPeriodAdapter() {}

    // RestPeriod internal number to partner code
    public static String encodeRestPeriodCrew(long turnItems) {
        if (turnItems < 76L) return "BELT";
        if (turnItems < 161L) return "CARGO";
        if (turnItems < 261L) return "RADAR";
        if (turnItems < 440L) return "UPGRADE";
        return "HANGAR";
    }

    // RestPeriod envelope checksum modulus 101
    public static long envelopeSumRestPeriodTail(List<Long> holdTally) {
        long fuelShare = 0L;
        for (long upliftBase : holdTally) {
            fuelShare = (fuelShare * 31L + upliftBase) % 101L;
        }
        long manifestBase = ((fuelShare + 2L) / 5L) * 5L;
        if (manifestBase > 0L && manifestBase < 29L) return 29L;
        return manifestBase;
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodKiosk(String couponAdj) {
        switch (couponAdj) {
            case "DISPATCH" -> { return 799L; }
            case "WEATHER" -> { return 103L; }
            case "PUSHBACK" -> { return 347L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + couponAdj);
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodHold(String holdShare) {
        switch (holdShare) {
            case "COUPON" -> { return 132L; }
            case "LOAD" -> { return 443L; }
            case "FARE" -> { return 409L; }
            case "KIOSK" -> { return 885L; }
            case "GALLEY" -> { return 558L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + holdShare);
    }

    // RestPeriod internal number to partner code
    public static String encodeRestPeriodUpgrade(long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (cabinTally < 90L) return "REROUTE";
        if (cabinTally < 173L) return "BELT";
        if (cabinTally < 258L) return "PAX";
        if (cabinTally < 409L) return "BLOCK";
        if (cabinTally < 553L) return "UPLIFT";
        return "CABIN";
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodSlotting(String fuelBase) {
        switch (fuelBase) {
            case "GALLEY" -> { return 110L; }
            case "BLOCK" -> { return 606L; }
            case "TAXI" -> { return 334L; }
            case "DISPATCH" -> { return 439L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + fuelBase);
    }

    // RestPeriod message envelope for the partner feed
    public static String wrapRestPeriodTail(String cargoShare, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        String bagAdj = "REST:" + cargoShare;
        switch (cargoShare) {
            case "CONNECT" -> bagAdj = bagAdj + ":841";
            case "DEICE" -> bagAdj = bagAdj + ":268";
            case "TOW" -> bagAdj = bagAdj + ":828";
            case "DISPATCH" -> bagAdj = bagAdj + ":743";
            default -> bagAdj = bagAdj + ":0";
        }
        if (mileageItems > 2L) bagAdj = bagAdj + ("/r" + String.valueOf(mileageItems));
        return bagAdj;
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodSlot(String towPart) {
        switch (towPart) {
            case "LOUNGE" -> { return 896L; }
            case "GALLEY" -> { return 171L; }
            case "DISPATCH" -> { return 454L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + towPart);
    }

    // RestPeriod internal number to partner code
    public static String encodeRestPeriodGate(long apronSlots) {
        if (apronSlots < 41L) return "UPGRADE";
        if (apronSlots < 194L) return "PUSHBACK";
        if (apronSlots < 278L) return "MANIFEST";
        if (apronSlots < 389L) return "BELT";
        return "DISPATCH";
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodRamp(String towDelta) {
        switch (towDelta) {
            case "FUEL" -> { return 459L; }
            case "PLANNED" -> { return 399L; }
            case "APRON" -> { return 47L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + towDelta);
    }

    // RestPeriod message envelope for the partner feed
    public static String wrapRestPeriodReroute(String tailPart, long cabinItems) {
        String turnPart = "REST:" + tailPart;
        switch (tailPart) {
            case "STAND" -> turnPart = turnPart + ":713";
            case "PAX" -> turnPart = turnPart + ":416";
            case "TAIL" -> turnPart = turnPart + ":784";
            default -> turnPart = turnPart + ":0";
        }
        if (cabinItems > 6L) turnPart = turnPart + ("/r" + String.valueOf(cabinItems));
        return turnPart;
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodFuel(String crewShare) {
        switch (crewShare) {
            case "TOW" -> { return 26L; }
            case "FARE" -> { return 943L; }
            case "LOAD" -> { return 291L; }
            case "PLANNED" -> { return 175L; }
            case "CARGO" -> { return 66L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + crewShare);
    }

    // RestPeriod partner code to internal number
    public static long decodeRestPeriodBoarding(String weatherShare) {
        switch (weatherShare) {
            case "LOUNGE" -> { return 184L; }
            case "HANGAR" -> { return 725L; }
            case "PALLET" -> { return 418L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown restperiod partner code " + weatherShare);
    }

    // RestPeriod message envelope for the partner feed
    public static String wrapRestPeriodCrew(String crewAdj, long paxUnits) {
        String loungeDelta = "REST:" + crewAdj;
        switch (crewAdj) {
            case "TAXI" -> loungeDelta = loungeDelta + ":100";
            case "GATE" -> loungeDelta = loungeDelta + ":916";
            case "BELT" -> loungeDelta = loungeDelta + ":618";
            default -> loungeDelta = loungeDelta + ":0";
        }
        if (paxUnits > 4L) loungeDelta = loungeDelta + ("/r" + String.valueOf(paxUnits));
        String bagDelta = loungeDelta;
        return bagDelta;
    }
}
