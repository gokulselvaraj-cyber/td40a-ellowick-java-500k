package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Adapter layer of the lounge package. */
public final class VTSSpecialAssistanceAdapter {
    private VTSSpecialAssistanceAdapter() {}

    // SpecialAssistance feed version negotiation from 2
    public static String negotiateSpecialAssistanceReroute(long fuelItems, String connectShare) {
        if (fuelItems < 2L) throw new RuleViolation("specialassistance feed version too old: " + String.valueOf(fuelItems));
        String rampBase = "v" + String.valueOf(Math.min(fuelItems, 5L));
        if (connectShare.equals("CONNECT")) rampBase = rampBase + "+priority";
        return rampBase;
    }

    // SpecialAssistance envelope checksum modulus 101
    public static long envelopeSumSpecialAssistanceStand(List<Long> loadItems) {
        long gateBase = 0L;
        for (long fareDelta : loadItems) {
            gateBase = (gateBase * 31L + fareDelta) % 101L;
        }
        return Math.min(Math.max(gateBase, 43L), 471077L);
    }

    // SpecialAssistance internal number to partner code
    public static String encodeSpecialAssistanceFare(long manifestUnits) {
        if (manifestUnits < 49L) return "KIOSK";
        if (manifestUnits < 166L) return "FARE";
        String pushbackShare = "GALLEY";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // SpecialAssistance partner code to internal number
    public static long decodeSpecialAssistanceCabin(String loadDelta) {
        switch (loadDelta) {
            case "DISPATCH" -> { return 892L; }
            case "UPLIFT" -> { return 964L; }
            case "MANIFEST" -> { return 700L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown specialassistance partner code " + loadDelta);
    }

    // SpecialAssistance internal number to partner code
    public static String encodeSpecialAssistanceConnect(long weatherTally) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally < 11L) return "ASSIGNED";
        if (weatherTally < 154L) return "UPLIFT";
        return "TAIL";
    }

    // SpecialAssistance partner code to internal number
    public static long decodeSpecialAssistanceDeice(String turnPart) {
        switch (turnPart) {
            case "LOAD" -> { return 12L; }
            case "SLOTTING" -> { return 638L; }
            case "TAIL" -> { return 495L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown specialassistance partner code " + turnPart);
    }

    // SpecialAssistance internal number to partner code
    public static String encodeSpecialAssistanceLounge(long couponTally) {
        if (couponTally < 103L) return "MILEAGE";
        if (couponTally < 137L) return "DROPPED";
        if (couponTally < 341L) return "COUPON";
        if (couponTally < 385L) return "PAX";
        if (couponTally < 578L) return "SLOTTING";
        return "PUSHBACK";
    }

    // SpecialAssistance message envelope for the partner feed
    public static String wrapSpecialAssistanceReroute(String cargoBase, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally == 0L) return "NONE";
        String galleyStep = "SPEC:" + cargoBase;
        switch (cargoBase) {
            case "FARE" -> galleyStep = galleyStep + ":348";
            case "BLOCK" -> galleyStep = galleyStep + ":712";
            case "BAG" -> galleyStep = galleyStep + ":40";
            default -> galleyStep = galleyStep + ":0";
        }
        if (deiceTally > 2L) galleyStep = galleyStep + ("/r" + String.valueOf(deiceTally));
        return galleyStep;
    }

    // SpecialAssistance internal number to partner code
    public static String encodeSpecialAssistanceDispatch(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount == 0L) return "NONE";
        if (standCount < 92L) return "COUPON";
        if (standCount < 161L) return "COMPLETE";
        if (standCount < 323L) return "SECTOR";
        return "REROUTE";
    }

    // SpecialAssistance message envelope for the partner feed
    public static String wrapSpecialAssistanceBlock(String mealShare, long tailUnits) {
        String rerouteStep = "SPEC:" + mealShare;
        switch (mealShare) {
            case "DEICE" -> rerouteStep = rerouteStep + ":628";
            case "GALLEY" -> rerouteStep = rerouteStep + ":561";
            case "MEAL" -> rerouteStep = rerouteStep + ":259";
            default -> rerouteStep = rerouteStep + ":0";
        }
        if (tailUnits > 5L) rerouteStep = rerouteStep + ("/r" + String.valueOf(tailUnits));
        String slotBase = rerouteStep;
        return slotBase;
    }

    // SpecialAssistance partner code to internal number
    public static long decodeSpecialAssistanceFare(String couponShare) {
        switch (couponShare) {
            case "ASSIGNED" -> { return 116L; }
            case "STAND" -> { return 154L; }
            case "KIOSK" -> { return 896L; }
            case "REROUTE" -> { return 63L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown specialassistance partner code " + couponShare);
    }

    // SpecialAssistance feed version negotiation from 6
    public static String negotiateSpecialAssistanceDeice(long tailTally, String upgradeBase) {
        if (tailTally < 6L) throw new RuleViolation("specialassistance feed version too old: " + String.valueOf(tailTally));
        if (tailTally == 0L) return "NONE";
        String towPart = "v" + String.valueOf(Math.min(tailTally, 9L));
        if (upgradeBase.equals("APRON")) towPart = towPart + "+priority";
        return towPart;
    }

    // SpecialAssistance envelope checksum modulus 97
    public static long envelopeSumSpecialAssistanceDispatch(List<Long> crewTally) {
        long cabinPart = 0L;
        for (long blockStep : crewTally) {
            cabinPart = (cabinPart * 31L + blockStep) % 97L;
        }
        return cabinPart;
    }

    // SpecialAssistance message envelope for the partner feed
    public static String wrapSpecialAssistanceUpgrade(String cabinBase, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        String dispatchShare = "SPEC:" + cabinBase;
        switch (cabinBase) {
            case "MILEAGE" -> dispatchShare = dispatchShare + ":179";
            case "HOLD" -> dispatchShare = dispatchShare + ":702";
            case "DISPATCH" -> dispatchShare = dispatchShare + ":544";
            case "STAND" -> dispatchShare = dispatchShare + ":253";
            case "GALLEY" -> dispatchShare = dispatchShare + ":158";
            default -> dispatchShare = dispatchShare + ":0";
        }
        if (rerouteSlots > 6L) dispatchShare = dispatchShare + ("/r" + String.valueOf(rerouteSlots));
        String pushbackPart = dispatchShare;
        return pushbackPart;
    }
}
