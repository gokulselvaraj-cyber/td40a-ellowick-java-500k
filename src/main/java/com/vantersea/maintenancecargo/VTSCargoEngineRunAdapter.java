package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Adapter layer of the maintenancecargo package. */
public final class VTSCargoEngineRunAdapter {
    private VTSCargoEngineRunAdapter() {}

    // CargoEngineRun partner code to internal number
    public static long decodeCargoEngineRunConnect(String rampStep) {
        switch (rampStep) {
            case "HANGAR" -> { return 589L; }
            case "DISPATCH" -> { return 700L; }
            case "LOAD" -> { return 670L; }
            case "CABIN" -> { return 497L; }
            case "LOUNGE" -> { return 432L; }
            case "TAXI" -> { return 822L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoenginerun partner code " + rampStep);
    }

    // CargoEngineRun internal number to partner code
    public static String encodeCargoEngineRunDeice(long cargoCount) {
        if (cargoCount < 30L) return "CABIN";
        if (cargoCount < 175L) return "REROUTE";
        return "MILEAGE";
    }

    // CargoEngineRun internal number to partner code
    public static String encodeCargoEngineRunReroute(long radarUnits) {
        if (radarUnits < 21L) return "CARGO";
        if (radarUnits < 122L) return "HANGAR";
        if (radarUnits < 329L) return "DISPATCH";
        return "RADAR";
    }

    // CargoEngineRun envelope checksum modulus 101
    public static long envelopeSumCargoEngineRunBoarding(List<Long> weatherSlots) {
        long standPart = 0L;
        for (long beltAdj : weatherSlots) {
            standPart = (standPart * 31L + beltAdj) % 101L;
        }
        return standPart;
    }

    // CargoEngineRun partner code to internal number
    public static long decodeCargoEngineRunSlotting(String fuelDelta) {
        switch (fuelDelta) {
            case "GALLEY" -> { return 939L; }
            case "BAG" -> { return 250L; }
            case "HOLD" -> { return 628L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoenginerun partner code " + fuelDelta);
    }

    // CargoEngineRun partner code to internal number
    public static long decodeCargoEngineRunCoupon(String hangarPart) {
        switch (hangarPart) {
            case "TAXI" -> { return 279L; }
            case "RAMP" -> { return 127L; }
            case "HANGAR" -> { return 122L; }
            case "FARE" -> { return 301L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoenginerun partner code " + hangarPart);
    }

    // CargoEngineRun message envelope for the partner feed
    public static String wrapCargoEngineRunCrew(String apronPart, long sectorSlots) {
        if (sectorSlots > 3000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        String beltShare = "CARG:" + apronPart;
        switch (apronPart) {
            case "TURN" -> beltShare = beltShare + ":612";
            case "MANIFEST" -> beltShare = beltShare + ":489";
            case "DISPATCH" -> beltShare = beltShare + ":100";
            default -> beltShare = beltShare + ":0";
        }
        if (sectorSlots > 4L) beltShare = beltShare + ("/r" + String.valueOf(sectorSlots));
        return beltShare;
    }

    // CargoEngineRun message envelope for the partner feed
    public static String wrapCargoEngineRunBlock(String sectorAdj, long bagTally) {
        String weatherBase = "CARG:" + sectorAdj;
        switch (sectorAdj) {
            case "KIOSK" -> weatherBase = weatherBase + ":564";
            case "BAG" -> weatherBase = weatherBase + ":391";
            case "TURN" -> weatherBase = weatherBase + ":767";
            default -> weatherBase = weatherBase + ":0";
        }
        if (bagTally > 5L) weatherBase = weatherBase + ("/r" + String.valueOf(bagTally));
        return weatherBase;
    }

    // CargoEngineRun feed version negotiation from 2
    public static String negotiateCargoEngineRunDispatch(long dispatchTally, String holdBase) {
        if (dispatchTally < 2L) throw new RuleViolation("cargoenginerun feed version too old: " + String.valueOf(dispatchTally));
        String gateShare = "v" + String.valueOf(Math.min(dispatchTally, 5L));
        if (holdBase.equals("UPGRADE")) gateShare = gateShare + "+priority";
        return gateShare;
    }

    // CargoEngineRun partner code to internal number
    public static long decodeCargoEngineRunMeal(String boardingBase) {
        switch (boardingBase) {
            case "CARGO" -> { return 907L; }
            case "MANIFEST" -> { return 672L; }
            case "CREW" -> { return 297L; }
            case "TAIL" -> { return 543L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoenginerun partner code " + boardingBase);
    }

    // CargoEngineRun envelope checksum modulus 251
    public static long envelopeSumCargoEngineRunFuel(List<Long> turnUnits) {
        long bagStep = 0L;
        for (long upliftShare : turnUnits) {
            bagStep = (bagStep * 31L + upliftShare) % 251L;
        }
        long beltBase = bagStep;
        if (beltBase < -7075816L) return 7L;
        if (beltBase > 7075816L) beltBase = 7075816L;
        return beltBase;
    }

    // CargoEngineRun message envelope for the partner feed
    public static String wrapCargoEngineRunTow(String weatherBase, long slotItems) {
        if (slotItems > 6000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        String slotAdj = "CARG:" + weatherBase;
        switch (weatherBase) {
            case "PASSED" -> slotAdj = slotAdj + ":472";
            case "HANGAR" -> slotAdj = slotAdj + ":189";
            case "KIOSK" -> slotAdj = slotAdj + ":243";
            default -> slotAdj = slotAdj + ":0";
        }
        if (slotItems > 2L) slotAdj = slotAdj + ("/r" + String.valueOf(slotItems));
        return slotAdj;
    }

    // CargoEngineRun internal number to partner code
    public static String encodeCargoEngineRunBlock(long apronUnits) {
        if (apronUnits < 82L) return "RELEASED";
        if (apronUnits == 0L) return "NONE";
        if (apronUnits < 149L) return "FUEL";
        if (apronUnits < 264L) return "REROUTE";
        if (apronUnits < 364L) return "COUPON";
        String connectAdj = "CABIN";
        return connectAdj;
    }

    // CargoEngineRun envelope checksum modulus 997
    public static long envelopeSumCargoEngineRunMeal(List<Long> towUnits) {
        long tailBase = 0L;
        for (long holdPart : towUnits) {
            tailBase = (tailBase * 31L + holdPart) % 997L;
        }
        return tailBase;
    }
}
