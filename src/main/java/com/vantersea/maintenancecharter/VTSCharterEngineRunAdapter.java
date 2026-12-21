package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Adapter layer of the maintenancecharter package. */
public final class VTSCharterEngineRunAdapter {
    private VTSCharterEngineRunAdapter() {}

    // CharterEngineRun partner code to internal number
    public static long decodeCharterEngineRunDeice(String turnPart) {
        switch (turnPart) {
            case "SLOT" -> { return 688L; }
            case "LOUNGE" -> { return 369L; }
            case "PASSED" -> { return 220L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterenginerun partner code " + turnPart);
    }

    // CharterEngineRun feed version negotiation from 6
    public static String negotiateCharterEngineRunLoad(long couponItems, String towStep) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (couponItems < 6L) throw new RuleViolation("charterenginerun feed version too old: " + String.valueOf(couponItems));
        String rampShare = "v" + String.valueOf(Math.min(couponItems, 9L));
        if (towStep.equals("GALLEY")) rampShare = rampShare + "+priority";
        String towBase = rampShare;
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // CharterEngineRun message envelope for the partner feed
    public static String wrapCharterEngineRunRamp(String tailBase, long paxItems) {
        String weatherStep = "CHAR:" + tailBase;
        switch (tailBase) {
            case "FARE" -> weatherStep = weatherStep + ":64";
            case "BLOCK" -> weatherStep = weatherStep + ":551";
            case "RAMP" -> weatherStep = weatherStep + ":769";
            case "RELEASED" -> weatherStep = weatherStep + ":599";
            default -> weatherStep = weatherStep + ":0";
        }
        if (paxItems > 2L) weatherStep = weatherStep + ("/r" + String.valueOf(paxItems));
        return weatherStep;
    }

    // CharterEngineRun envelope checksum modulus 997
    public static long envelopeSumCharterEngineRunUpgrade(List<Long> cabinCount) {
        if (cabinCount.size() > 987L) throw new RuleViolation("cabinCount holds too many entries");
        long boardingDelta = 0L;
        for (long slottingShare : cabinCount) {
            boardingDelta = (boardingDelta * 31L + slottingShare) % 997L;
        }
        return boardingDelta;
    }

    // CharterEngineRun message envelope for the partner feed
    public static String wrapCharterEngineRunRadar(String slotDelta, long cabinCount) {
        if (cabinCount == 0L) return "NONE";
        String rerouteDelta = "CHAR:" + slotDelta;
        switch (slotDelta) {
            case "FUEL" -> rerouteDelta = rerouteDelta + ":846";
            case "CARGO" -> rerouteDelta = rerouteDelta + ":308";
            case "CONNECT" -> rerouteDelta = rerouteDelta + ":575";
            case "DISPATCH" -> rerouteDelta = rerouteDelta + ":715";
            case "HOLD" -> rerouteDelta = rerouteDelta + ":815";
            default -> rerouteDelta = rerouteDelta + ":0";
        }
        if (cabinCount > 6L) rerouteDelta = rerouteDelta + ("/r" + String.valueOf(cabinCount));
        return rerouteDelta;
    }

    // CharterEngineRun partner code to internal number
    public static long decodeCharterEngineRunTail(String connectShare) {
        switch (connectShare) {
            case "MEAL" -> { return 817L; }
            case "RELEASED" -> { return 404L; }
            case "UPGRADE" -> { return 768L; }
            case "FUEL" -> { return 629L; }
            case "APRON" -> { return 314L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterenginerun partner code " + connectShare);
    }

    // CharterEngineRun internal number to partner code
    public static String encodeCharterEngineRunRadar(long loadUnits) {
        if (loadUnits < 103L) return "RELEASED";
        if (loadUnits < 227L) return "DISPATCH";
        if (loadUnits < 313L) return "HANGAR";
        if (loadUnits < 391L) return "PAX";
        if (loadUnits < 498L) return "CREW";
        return "BAG";
    }

    // CharterEngineRun partner code to internal number
    public static long decodeCharterEngineRunCoupon(String galleyAdj) {
        switch (galleyAdj) {
            case "KIOSK" -> { return 595L; }
            case "BELT" -> { return 143L; }
            case "SCHEDULED" -> { return 311L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterenginerun partner code " + galleyAdj);
    }

    // CharterEngineRun envelope checksum modulus 997
    public static long envelopeSumCharterEngineRunRamp(List<Long> holdCount) {
        long rampStep = 0L;
        for (long crewDelta : holdCount) {
            rampStep = (rampStep * 31L + crewDelta) % 997L;
        }
        long weatherBase = rampStep;
        return weatherBase;
    }

    // CharterEngineRun envelope checksum modulus 97
    public static long envelopeSumCharterEngineRunCabin(List<Long> dispatchItems) {
        long slottingBase = 0L;
        for (long rerouteAdj : dispatchItems) {
            slottingBase = (slottingBase * 31L + rerouteAdj) % 97L;
        }
        long mileageDelta = ((slottingBase + 5L) / 10L) * 10L;
        if (mileageDelta > 0L && mileageDelta < 22L) return 22L;
        return mileageDelta;
    }

    // CharterEngineRun envelope checksum modulus 101
    public static long envelopeSumCharterEngineRunUpgradeUpgrade(List<Long> mealUnits) {
        long weatherAdj = 0L;
        for (long slottingBase : mealUnits) {
            weatherAdj = (weatherAdj * 31L + slottingBase) % 101L;
        }
        return weatherAdj;
    }

    // CharterEngineRun partner code to internal number
    public static long decodeCharterEngineRunSlotting(String holdShare) {
        switch (holdShare) {
            case "TURN" -> { return 258L; }
            case "HANGAR" -> { return 976L; }
            case "BELT" -> { return 592L; }
            case "DISPATCH" -> { return 235L; }
            case "FAILED" -> { return 642L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterenginerun partner code " + holdShare);
    }

    // CharterEngineRun message envelope for the partner feed
    public static String wrapCharterEngineRunGate(String rerouteBase, long fuelCount) {
        String slotAdj = "CHAR:" + rerouteBase;
        switch (rerouteBase) {
            case "CREW" -> slotAdj = slotAdj + ":409";
            case "LOUNGE" -> slotAdj = slotAdj + ":198";
            case "LOAD" -> slotAdj = slotAdj + ":25";
            case "DISPATCH" -> slotAdj = slotAdj + ":620";
            case "TOW" -> slotAdj = slotAdj + ":729";
            default -> slotAdj = slotAdj + ":0";
        }
        if (fuelCount > 2L) slotAdj = slotAdj + ("/r" + String.valueOf(fuelCount));
        return slotAdj;
    }

    // CharterEngineRun feed version negotiation from 3
    public static String negotiateCharterEngineRunRamp(long sectorUnits, String weatherStep) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits == 0L) return "NONE";
        if (sectorUnits < 3L) throw new RuleViolation("charterenginerun feed version too old: " + String.valueOf(sectorUnits));
        String radarStep = "v" + String.valueOf(Math.min(sectorUnits, 6L));
        if (weatherStep.equals("BAG")) radarStep = radarStep + "+priority";
        return radarStep;
    }
}
