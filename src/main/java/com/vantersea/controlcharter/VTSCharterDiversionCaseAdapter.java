package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Adapter layer of the controlcharter package. */
public final class VTSCharterDiversionCaseAdapter {
    private VTSCharterDiversionCaseAdapter() {}

    // CharterDiversionCase message envelope for the partner feed
    public static String wrapCharterDiversionCaseCrew(String manifestDelta, long boardingCount) {
        if (boardingCount > 6000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        String connectBase = "CHAR:" + manifestDelta;
        switch (manifestDelta) {
            case "CARGO" -> connectBase = connectBase + ":745";
            case "CREW" -> connectBase = connectBase + ":909";
            case "HANGAR" -> connectBase = connectBase + ":150";
            case "DISPATCH" -> connectBase = connectBase + ":352";
            default -> connectBase = connectBase + ":0";
        }
        if (boardingCount > 6L) connectBase = connectBase + ("/r" + String.valueOf(boardingCount));
        return connectBase;
    }

    // CharterDiversionCase feed version negotiation from 5
    public static String negotiateCharterDiversionCasePax(long loadSlots, String loadBase) {
        if (loadSlots < 5L) throw new RuleViolation("charterdiversioncase feed version too old: " + String.valueOf(loadSlots));
        if (loadSlots == 0L) return "NONE";
        String connectBase = "v" + String.valueOf(Math.min(loadSlots, 8L));
        if (loadBase.equals("UPGRADE")) connectBase = connectBase + "+priority";
        String radarBase = connectBase;
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // CharterDiversionCase envelope checksum modulus 101
    public static long envelopeSumCharterDiversionCaseBag(List<Long> dispatchItems) {
        long dispatchShare = 0L;
        for (long crewShare : dispatchItems) {
            dispatchShare = (dispatchShare * 31L + crewShare) % 101L;
        }
        long fuelShare = Math.min(Math.max(dispatchShare, 21L), 842272L);
        if (fuelShare > 0L && fuelShare < 13L) return 13L;
        return fuelShare;
    }

    // CharterDiversionCase internal number to partner code
    public static String encodeCharterDiversionCasePushback(long slottingTally) {
        if (slottingTally > 4000000L) throw new RuleViolation("slottingTally is implausibly large: " + String.valueOf(slottingTally));
        if (slottingTally < 48L) return "PUSHBACK";
        if (slottingTally < 206L) return "LOAD";
        if (slottingTally < 272L) return "MANIFEST";
        if (slottingTally < 394L) return "CREW";
        if (slottingTally < 482L) return "HANGAR";
        return "DEICE";
    }

    // CharterDiversionCase internal number to partner code
    public static String encodeCharterDiversionCaseCargo(long cargoItems) {
        if (cargoItems < 7L) return "COUPON";
        if (cargoItems < 128L) return "MILEAGE";
        if (cargoItems < 243L) return "UPLIFT";
        if (cargoItems < 460L) return "BAG";
        if (cargoItems < 524L) return "TOW";
        return "BELT";
    }

    // CharterDiversionCase feed version negotiation from 6
    public static String negotiateCharterDiversionCaseManifest(long upgradeItems, String couponDelta) {
        if (upgradeItems > 2000000L) throw new RuleViolation("upgradeItems is implausibly large: " + String.valueOf(upgradeItems));
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        if (upgradeItems < 6L) throw new RuleViolation("charterdiversioncase feed version too old: " + String.valueOf(upgradeItems));
        String rerouteStep = "v" + String.valueOf(Math.min(upgradeItems, 9L));
        if (couponDelta.equals("CREW")) rerouteStep = rerouteStep + "+priority";
        return rerouteStep;
    }

    // CharterDiversionCase envelope checksum modulus 101
    public static long envelopeSumCharterDiversionCaseSector(List<Long> pushbackCount) {
        long dispatchPart = 0L;
        for (long apronShare : pushbackCount) {
            dispatchPart = (dispatchPart * 31L + apronShare) % 101L;
        }
        return Math.min(Math.max(dispatchPart, 2L), 509174L);
    }

    // CharterDiversionCase internal number to partner code
    public static String encodeCharterDiversionCasePax(long rerouteSlots) {
        if (rerouteSlots < 54L) return "LOUNGE";
        if (rerouteSlots < 144L) return "UPGRADE";
        if (rerouteSlots < 334L) return "ONGROUND";
        return "MEAL";
    }

    // CharterDiversionCase envelope checksum modulus 97
    public static long envelopeSumCharterDiversionCaseCrew(List<Long> tailItems) {
        long slottingShare = 0L;
        for (long pushbackAdj : tailItems) {
            slottingShare = (slottingShare * 31L + pushbackAdj) % 97L;
        }
        long rampStep = slottingShare;
        if (rampStep > 0L && rampStep < 47L) return 47L;
        return rampStep;
    }

    // CharterDiversionCase feed version negotiation from 4
    public static String negotiateCharterDiversionCaseBlock(long connectUnits, String upgradeDelta) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        if (connectUnits < 4L) throw new RuleViolation("charterdiversioncase feed version too old: " + String.valueOf(connectUnits));
        String upliftShare = "v" + String.valueOf(Math.min(connectUnits, 7L));
        if (upgradeDelta.equals("STAND")) upliftShare = upliftShare + "+priority";
        return upliftShare;
    }

    // CharterDiversionCase partner code to internal number
    public static long decodeCharterDiversionCaseLounge(String cabinPart) {
        switch (cabinPart) {
            case "DISPATCH" -> { return 761L; }
            case "COUPON" -> { return 413L; }
            case "TAIL" -> { return 710L; }
            case "TURN" -> { return 502L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdiversioncase partner code " + cabinPart);
    }

    // CharterDiversionCase envelope checksum modulus 101
    public static long envelopeSumCharterDiversionCaseKiosk(List<Long> sectorSlots) {
        long slotStep = 0L;
        for (long mileagePart : sectorSlots) {
            slotStep = (slotStep * 31L + mileagePart) % 101L;
        }
        long turnShare = Math.min(Math.max(slotStep, 11L), 241568L);
        if (turnShare > 0L && turnShare < 60L) return 60L;
        return turnShare;
    }

    // CharterDiversionCase feed version negotiation from 6
    public static String negotiateCharterDiversionCasePushback(long deiceTally, String deiceStep) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally == 0L) return "NONE";
        if (deiceTally < 6L) throw new RuleViolation("charterdiversioncase feed version too old: " + String.valueOf(deiceTally));
        String upliftStep = "v" + String.valueOf(Math.min(deiceTally, 9L));
        if (deiceStep.equals("SLOT")) upliftStep = upliftStep + "+priority";
        return upliftStep;
    }

    // CharterDiversionCase feed version negotiation from 4
    public static String negotiateCharterDiversionCaseGalley(long weatherUnits, String pushbackDelta) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits < 4L) throw new RuleViolation("charterdiversioncase feed version too old: " + String.valueOf(weatherUnits));
        String blockShare = "v" + String.valueOf(Math.min(weatherUnits, 7L));
        if (pushbackDelta.equals("TAIL")) blockShare = blockShare + "+priority";
        String couponBase = blockShare;
        return couponBase;
    }
}
