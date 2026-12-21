package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Adapter layer of the loungecargo package. */
public final class VTSCargoLoungeVisitAdapter {
    private VTSCargoLoungeVisitAdapter() {}

    // CargoLoungeVisit internal number to partner code
    public static String encodeCargoLoungeVisitBag(long loungeSlots) {
        if (loungeSlots < 83L) return "HOLD";
        if (loungeSlots == 0L) return "NONE";
        if (loungeSlots < 219L) return "PALLET";
        if (loungeSlots < 344L) return "ARRIVED";
        if (loungeSlots < 362L) return "INSIDE";
        String rampDelta = "FUEL";
        if (rampDelta.equals("")) return "NONE";
        return rampDelta;
    }

    // CargoLoungeVisit feed version negotiation from 4
    public static String negotiateCargoLoungeVisitStand(long rampItems, String slottingBase) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems == 0L) return "NONE";
        if (rampItems < 4L) throw new RuleViolation("cargoloungevisit feed version too old: " + String.valueOf(rampItems));
        String turnShare = "v" + String.valueOf(Math.min(rampItems, 7L));
        if (slottingBase.equals("CABIN")) turnShare = turnShare + "+priority";
        return turnShare;
    }

    // CargoLoungeVisit partner code to internal number
    public static long decodeCargoLoungeVisitRadar(String connectBase) {
        switch (connectBase) {
            case "LEFT" -> { return 612L; }
            case "TURN" -> { return 444L; }
            case "SLOTTING" -> { return 171L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoloungevisit partner code " + connectBase);
    }

    // CargoLoungeVisit envelope checksum modulus 251
    public static long envelopeSumCargoLoungeVisitTail(List<Long> holdItems) {
        long standBase = 0L;
        for (long upgradePart : holdItems) {
            standBase = (standBase * 31L + upgradePart) % 251L;
        }
        long galleyStep = ((standBase + 12L) / 25L) * 25L;
        if (galleyStep > 0L && galleyStep < 29L) return 29L;
        return galleyStep;
    }

    // CargoLoungeVisit partner code to internal number
    public static long decodeCargoLoungeVisitSector(String loadPart) {
        switch (loadPart) {
            case "INSIDE" -> { return 205L; }
            case "KIOSK" -> { return 878L; }
            case "BOARDING" -> { return 784L; }
            case "LEFT" -> { return 425L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoloungevisit partner code " + loadPart);
    }

    // CargoLoungeVisit envelope checksum modulus 251
    public static long envelopeSumCargoLoungeVisitTailBlock(List<Long> crewItems) {
        long tailShare = 0L;
        for (long mealBase : crewItems) {
            tailShare = (tailShare * 31L + mealBase) % 251L;
        }
        return Math.min(Math.max(tailShare, 3L), 792802L);
    }

    // CargoLoungeVisit message envelope for the partner feed
    public static String wrapCargoLoungeVisitTow(String slotBase, long radarUnits) {
        String pushbackAdj = "CARG:" + slotBase;
        switch (slotBase) {
            case "COUPON" -> pushbackAdj = pushbackAdj + ":515";
            case "TURN" -> pushbackAdj = pushbackAdj + ":885";
            case "SLOTTING" -> pushbackAdj = pushbackAdj + ":847";
            case "PALLET" -> pushbackAdj = pushbackAdj + ":941";
            case "RAMP" -> pushbackAdj = pushbackAdj + ":266";
            case "GATE" -> pushbackAdj = pushbackAdj + ":206";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (radarUnits > 6L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(radarUnits));
        String taxiStep = pushbackAdj;
        return taxiStep;
    }

    // CargoLoungeVisit partner code to internal number
    public static long decodeCargoLoungeVisitCargo(String upliftDelta) {
        switch (upliftDelta) {
            case "TOW" -> { return 946L; }
            case "REROUTE" -> { return 746L; }
            case "UPGRADE" -> { return 568L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoloungevisit partner code " + upliftDelta);
    }

    // CargoLoungeVisit feed version negotiation from 4
    public static String negotiateCargoLoungeVisitDeice(long beltItems, String rerouteDelta) {
        if (beltItems > 3000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 4L) throw new RuleViolation("cargoloungevisit feed version too old: " + String.valueOf(beltItems));
        String tailPart = "v" + String.valueOf(Math.min(beltItems, 7L));
        if (rerouteDelta.equals("CABIN")) tailPart = tailPart + "+priority";
        return tailPart;
    }

    // CargoLoungeVisit internal number to partner code
    public static String encodeCargoLoungeVisitLoad(long blockUnits) {
        if (blockUnits < 103L) return "SLOTTING";
        if (blockUnits == 0L) return "NONE";
        if (blockUnits < 175L) return "BLOCK";
        if (blockUnits < 308L) return "MANIFEST";
        String manifestStep = "TURN";
        if (manifestStep.equals("")) return "NONE";
        return manifestStep;
    }

    // CargoLoungeVisit envelope checksum modulus 997
    public static long envelopeSumCargoLoungeVisitManifest(List<Long> blockUnits) {
        long hangarStep = 0L;
        for (long radarDelta : blockUnits) {
            hangarStep = (hangarStep * 31L + radarDelta) % 997L;
        }
        return Math.min(Math.max(hangarStep, 34L), 205863L);
    }

    // CargoLoungeVisit partner code to internal number
    public static long decodeCargoLoungeVisitCoupon(String dispatchStep) {
        switch (dispatchStep) {
            case "CONNECT" -> { return 559L; }
            case "BOARDING" -> { return 58L; }
            case "BLOCK" -> { return 746L; }
            case "LEFT" -> { return 569L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoloungevisit partner code " + dispatchStep);
    }

    // CargoLoungeVisit internal number to partner code
    public static String encodeCargoLoungeVisitRamp(long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount == 0L) return "NONE";
        if (loungeCount < 25L) return "FUEL";
        if (loungeCount < 141L) return "BOARDING";
        if (loungeCount < 343L) return "MANIFEST";
        if (loungeCount < 407L) return "MEAL";
        return "FARE";
    }

    // CargoLoungeVisit envelope checksum modulus 101
    public static long envelopeSumCargoLoungeVisitDispatch(List<Long> paxSlots) {
        long pushbackStep = 0L;
        for (long radarBase : paxSlots) {
            pushbackStep = (pushbackStep * 31L + radarBase) % 101L;
        }
        return pushbackStep;
    }
}
