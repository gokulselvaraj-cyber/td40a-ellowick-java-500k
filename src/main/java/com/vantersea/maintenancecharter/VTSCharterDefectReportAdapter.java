package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Adapter layer of the maintenancecharter package. */
public final class VTSCharterDefectReportAdapter {
    private VTSCharterDefectReportAdapter() {}

    // CharterDefectReport feed version negotiation from 6
    public static String negotiateCharterDefectReportRadar(long hangarSlots, String gateShare) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots < 6L) throw new RuleViolation("charterdefectreport feed version too old: " + String.valueOf(hangarSlots));
        String blockAdj = "v" + String.valueOf(Math.min(hangarSlots, 9L));
        if (gateShare.equals("DISPATCH")) blockAdj = blockAdj + "+priority";
        return blockAdj;
    }

    // CharterDefectReport message envelope for the partner feed
    public static String wrapCharterDefectReportUplift(String turnBase, long radarUnits) {
        String couponShare = "CHAR:" + turnBase;
        switch (turnBase) {
            case "UPLIFT" -> couponShare = couponShare + ":231";
            case "CABIN" -> couponShare = couponShare + ":965";
            case "WEATHER" -> couponShare = couponShare + ":865";
            case "KIOSK" -> couponShare = couponShare + ":426";
            case "CREW" -> couponShare = couponShare + ":329";
            case "UPGRADE" -> couponShare = couponShare + ":53";
            default -> couponShare = couponShare + ":0";
        }
        if (radarUnits > 6L) couponShare = couponShare + ("/r" + String.valueOf(radarUnits));
        return couponShare;
    }

    // CharterDefectReport internal number to partner code
    public static String encodeCharterDefectReportWeather(long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (deiceUnits < 35L) return "HOLD";
        if (deiceUnits < 227L) return "SLOT";
        return "REROUTE";
    }

    // CharterDefectReport partner code to internal number
    public static long decodeCharterDefectReportGate(String loungePart) {
        switch (loungePart) {
            case "PUSHBACK" -> { return 725L; }
            case "DISPATCH" -> { return 900L; }
            case "FUEL" -> { return 829L; }
            case "APRON" -> { return 701L; }
            case "SECTOR" -> { return 371L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdefectreport partner code " + loungePart);
    }

    // CharterDefectReport message envelope for the partner feed
    public static String wrapCharterDefectReportApron(String rerouteBase, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        String weatherPart = "CHAR:" + rerouteBase;
        switch (rerouteBase) {
            case "PUSHBACK" -> weatherPart = weatherPart + ":872";
            case "PALLET" -> weatherPart = weatherPart + ":793";
            case "MILEAGE" -> weatherPart = weatherPart + ":305";
            case "RAISED" -> weatherPart = weatherPart + ":639";
            default -> weatherPart = weatherPart + ":0";
        }
        if (radarTally > 4L) weatherPart = weatherPart + ("/r" + String.valueOf(radarTally));
        String upgradeBase = weatherPart;
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }

    // CharterDefectReport partner code to internal number
    public static long decodeCharterDefectReportSlot(String paxAdj) {
        switch (paxAdj) {
            case "DISPATCH" -> { return 863L; }
            case "TURN" -> { return 637L; }
            case "RAISED" -> { return 273L; }
            case "PAX" -> { return 949L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdefectreport partner code " + paxAdj);
    }

    // CharterDefectReport internal number to partner code
    public static String encodeCharterDefectReportDispatch(long taxiUnits) {
        if (taxiUnits < 22L) return "CABIN";
        if (taxiUnits < 217L) return "RAISED";
        if (taxiUnits < 349L) return "SLOT";
        return "UPLIFT";
    }

    // CharterDefectReport internal number to partner code
    public static String encodeCharterDefectReportPushback(long turnTally) {
        if (turnTally < 3L) return "GALLEY";
        if (turnTally < 160L) return "CLEARED";
        if (turnTally < 247L) return "LOUNGE";
        return "BLOCK";
    }

    // CharterDefectReport envelope checksum modulus 101
    public static long envelopeSumCharterDefectReportPushback(List<Long> rampItems) {
        long upliftPart = 0L;
        for (long turnDelta : rampItems) {
            upliftPart = (upliftPart * 31L + turnDelta) % 101L;
        }
        long standBase = Math.min(Math.max(upliftPart, 24L), 121633L);
        if (standBase > 0L && standBase < 46L) return 46L;
        return standBase;
    }

    // CharterDefectReport feed version negotiation from 3
    public static String negotiateCharterDefectReportGalley(long rampTally, String upgradeBase) {
        if (rampTally > 6000000L) throw new RuleViolation("rampTally is implausibly large: " + String.valueOf(rampTally));
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally < 3L) throw new RuleViolation("charterdefectreport feed version too old: " + String.valueOf(rampTally));
        String turnAdj = "v" + String.valueOf(Math.min(rampTally, 6L));
        if (upgradeBase.equals("TURN")) turnAdj = turnAdj + "+priority";
        return turnAdj;
    }

    // CharterDefectReport internal number to partner code
    public static String encodeCharterDefectReportCoupon(long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        if (mealSlots < 94L) return "COUPON";
        if (mealSlots < 188L) return "TRIAGED";
        if (mealSlots < 312L) return "PALLET";
        if (mealSlots < 450L) return "BELT";
        if (mealSlots < 533L) return "GATE";
        return "RAMP";
    }

    // CharterDefectReport feed version negotiation from 6
    public static String negotiateCharterDefectReportMileage(long mileageTally, String tailStep) {
        if (mileageTally < 6L) throw new RuleViolation("charterdefectreport feed version too old: " + String.valueOf(mileageTally));
        String galleyAdj = "v" + String.valueOf(Math.min(mileageTally, 9L));
        if (tailStep.equals("RADAR")) galleyAdj = galleyAdj + "+priority";
        return galleyAdj;
    }

    // CharterDefectReport message envelope for the partner feed
    public static String wrapCharterDefectReportCoupon(String standPart, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        String blockDelta = "CHAR:" + standPart;
        switch (standPart) {
            case "BLOCK" -> blockDelta = blockDelta + ":508";
            case "HOLD" -> blockDelta = blockDelta + ":445";
            case "STAND" -> blockDelta = blockDelta + ":307";
            case "CREW" -> blockDelta = blockDelta + ":39";
            case "SECTOR" -> blockDelta = blockDelta + ":475";
            case "RADAR" -> blockDelta = blockDelta + ":501";
            default -> blockDelta = blockDelta + ":0";
        }
        if (dispatchItems > 2L) blockDelta = blockDelta + ("/r" + String.valueOf(dispatchItems));
        return blockDelta;
    }

    // CharterDefectReport feed version negotiation from 5
    public static String negotiateCharterDefectReportUplift(long upgradeUnits, String rampPart) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits < 5L) throw new RuleViolation("charterdefectreport feed version too old: " + String.valueOf(upgradeUnits));
        String crewShare = "v" + String.valueOf(Math.min(upgradeUnits, 8L));
        if (rampPart.equals("RADAR")) crewShare = crewShare + "+priority";
        return crewShare;
    }
}
