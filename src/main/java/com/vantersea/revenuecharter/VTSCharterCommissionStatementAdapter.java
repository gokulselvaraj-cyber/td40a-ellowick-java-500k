package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Adapter layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementAdapter {
    private VTSCharterCommissionStatementAdapter() {}

    // CharterCommissionStatement message envelope for the partner feed
    public static String wrapCharterCommissionStatementCoupon(String radarPart, long loadSlots) {
        if (loadSlots > 6000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        String holdDelta = "CHAR:" + radarPart;
        switch (radarPart) {
            case "CONNECT" -> holdDelta = holdDelta + ":177";
            case "RADAR" -> holdDelta = holdDelta + ":973";
            case "BELT" -> holdDelta = holdDelta + ":379";
            default -> holdDelta = holdDelta + ":0";
        }
        if (loadSlots > 2L) holdDelta = holdDelta + ("/r" + String.valueOf(loadSlots));
        return holdDelta;
    }

    // CharterCommissionStatement message envelope for the partner feed
    public static String wrapCharterCommissionStatementLounge(String upgradeStep, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        String manifestAdj = "CHAR:" + upgradeStep;
        switch (upgradeStep) {
            case "DRAFT" -> manifestAdj = manifestAdj + ":954";
            case "DISPATCH" -> manifestAdj = manifestAdj + ":38";
            case "UPLIFT" -> manifestAdj = manifestAdj + ":215";
            case "SLOT" -> manifestAdj = manifestAdj + ":599";
            case "TURN" -> manifestAdj = manifestAdj + ":320";
            default -> manifestAdj = manifestAdj + ":0";
        }
        if (tailTally > 3L) manifestAdj = manifestAdj + ("/r" + String.valueOf(tailTally));
        return manifestAdj;
    }

    // CharterCommissionStatement message envelope for the partner feed
    public static String wrapCharterCommissionStatementTurn(String rerouteAdj, long galleyTally) {
        String upgradeDelta = "CHAR:" + rerouteAdj;
        switch (rerouteAdj) {
            case "TOW" -> upgradeDelta = upgradeDelta + ":506";
            case "GATE" -> upgradeDelta = upgradeDelta + ":318";
            case "RADAR" -> upgradeDelta = upgradeDelta + ":988";
            case "PALLET" -> upgradeDelta = upgradeDelta + ":969";
            default -> upgradeDelta = upgradeDelta + ":0";
        }
        if (galleyTally > 5L) upgradeDelta = upgradeDelta + ("/r" + String.valueOf(galleyTally));
        String pushbackStep = upgradeDelta;
        return pushbackStep;
    }

    // CharterCommissionStatement feed version negotiation from 4
    public static String negotiateCharterCommissionStatementCoupon(long manifestUnits, String turnShare) {
        if (manifestUnits < 4L) throw new RuleViolation("chartercommissionstatement feed version too old: " + String.valueOf(manifestUnits));
        String rampShare = "v" + String.valueOf(Math.min(manifestUnits, 7L));
        if (turnShare.equals("UPGRADE")) rampShare = rampShare + "+priority";
        return rampShare;
    }

    // CharterCommissionStatement partner code to internal number
    public static long decodeCharterCommissionStatementBelt(String apronShare) {
        switch (apronShare) {
            case "BELT" -> { return 729L; }
            case "WEATHER" -> { return 113L; }
            case "TAXI" -> { return 442L; }
            case "MEAL" -> { return 18L; }
            case "SLOTTING" -> { return 466L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercommissionstatement partner code " + apronShare);
    }

    // CharterCommissionStatement internal number to partner code
    public static String encodeCharterCommissionStatementGalley(long fareUnits) {
        if (fareUnits < 37L) return "PAID";
        if (fareUnits < 132L) return "LOUNGE";
        if (fareUnits < 346L) return "HOLD";
        if (fareUnits < 385L) return "COUPON";
        return "PALLET";
    }

    // CharterCommissionStatement partner code to internal number
    public static long decodeCharterCommissionStatementGalley(String fuelPart) {
        switch (fuelPart) {
            case "LOUNGE" -> { return 175L; }
            case "TOW" -> { return 475L; }
            case "DEICE" -> { return 365L; }
            case "MANIFEST" -> { return 319L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercommissionstatement partner code " + fuelPart);
    }

    // CharterCommissionStatement internal number to partner code
    public static String encodeCharterCommissionStatementCoupon(long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits < 14L) return "CREW";
        if (couponUnits < 198L) return "RAMP";
        if (couponUnits < 257L) return "PUSHBACK";
        if (couponUnits < 456L) return "BLOCK";
        return "STAND";
    }

    // CharterCommissionStatement partner code to internal number
    public static long decodeCharterCommissionStatementRamp(String hangarPart) {
        switch (hangarPart) {
            case "HOLD" -> { return 917L; }
            case "BAG" -> { return 126L; }
            case "CREW" -> { return 99L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercommissionstatement partner code " + hangarPart);
    }

    // CharterCommissionStatement partner code to internal number
    public static long decodeCharterCommissionStatementBoarding(String kioskBase) {
        switch (kioskBase) {
            case "PAID" -> { return 253L; }
            case "HANGAR" -> { return 106L; }
            case "TAIL" -> { return 455L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercommissionstatement partner code " + kioskBase);
    }

    // CharterCommissionStatement feed version negotiation from 5
    public static String negotiateCharterCommissionStatementLounge(long pushbackCount, String sectorAdj) {
        if (pushbackCount < 5L) throw new RuleViolation("chartercommissionstatement feed version too old: " + String.valueOf(pushbackCount));
        String pushbackBase = "v" + String.valueOf(Math.min(pushbackCount, 8L));
        if (sectorAdj.equals("CREW")) pushbackBase = pushbackBase + "+priority";
        String bagDelta = pushbackBase;
        if (bagDelta.equals("")) return "NONE";
        return bagDelta;
    }

    // CharterCommissionStatement feed version negotiation from 2
    public static String negotiateCharterCommissionStatementMeal(long blockUnits, String palletPart) {
        if (blockUnits < 2L) throw new RuleViolation("chartercommissionstatement feed version too old: " + String.valueOf(blockUnits));
        String hangarBase = "v" + String.valueOf(Math.min(blockUnits, 5L));
        if (palletPart.equals("MEAL")) hangarBase = hangarBase + "+priority";
        String slotBase = hangarBase;
        if (slotBase.equals("")) return "NONE";
        return slotBase;
    }

    // CharterCommissionStatement internal number to partner code
    public static String encodeCharterCommissionStatementStand(long connectSlots) {
        if (connectSlots < 55L) return "WEATHER";
        if (connectSlots == 0L) return "NONE";
        if (connectSlots < 190L) return "RAMP";
        if (connectSlots < 330L) return "MILEAGE";
        if (connectSlots < 427L) return "MANIFEST";
        return "PUSHBACK";
    }

    // CharterCommissionStatement internal number to partner code
    public static String encodeCharterCommissionStatementConnect(long dispatchSlots) {
        if (dispatchSlots < 34L) return "MEAL";
        if (dispatchSlots < 141L) return "MILEAGE";
        String rampPart = "PAID";
        return rampPart;
    }
}
