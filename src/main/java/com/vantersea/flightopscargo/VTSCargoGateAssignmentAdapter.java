package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Adapter layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentAdapter {
    private VTSCargoGateAssignmentAdapter() {}

    // CargoGateAssignment internal number to partner code
    public static String encodeCargoGateAssignmentGate(long deiceCount) {
        if (deiceCount < 99L) return "CONNECT";
        if (deiceCount < 122L) return "BELT";
        String radarAdj = "PAX";
        return radarAdj;
    }

    // CargoGateAssignment partner code to internal number
    public static long decodeCargoGateAssignmentTow(String palletBase) {
        switch (palletBase) {
            case "TURN" -> { return 780L; }
            case "GALLEY" -> { return 466L; }
            case "RAMP" -> { return 661L; }
            case "APRON" -> { return 626L; }
            case "REROUTE" -> { return 127L; }
            case "FARE" -> { return 813L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogateassignment partner code " + palletBase);
    }

    // CargoGateAssignment partner code to internal number
    public static long decodeCargoGateAssignmentSlot(String mileagePart) {
        switch (mileagePart) {
            case "FARE" -> { return 876L; }
            case "BLOCK" -> { return 541L; }
            case "RELEASED" -> { return 16L; }
            case "GATE" -> { return 647L; }
            case "SECTOR" -> { return 258L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogateassignment partner code " + mileagePart);
    }

    // CargoGateAssignment partner code to internal number
    public static long decodeCargoGateAssignmentStand(String farePart) {
        switch (farePart) {
            case "LOUNGE" -> { return 772L; }
            case "TAXI" -> { return 472L; }
            case "BOARDING" -> { return 855L; }
            case "UPLIFT" -> { return 132L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogateassignment partner code " + farePart);
    }

    // CargoGateAssignment feed version negotiation from 6
    public static String negotiateCargoGateAssignmentCoupon(long couponSlots, String connectAdj) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        if (couponSlots < 6L) throw new RuleViolation("cargogateassignment feed version too old: " + String.valueOf(couponSlots));
        String mileageStep = "v" + String.valueOf(Math.min(couponSlots, 9L));
        if (connectAdj.equals("LOAD")) mileageStep = mileageStep + "+priority";
        String hangarAdj = mileageStep;
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // CargoGateAssignment message envelope for the partner feed
    public static String wrapCargoGateAssignmentDispatch(String fuelAdj, long upliftSlots) {
        if (upliftSlots > 5000000L) throw new RuleViolation("upliftSlots is implausibly large: " + String.valueOf(upliftSlots));
        String gateShare = "CARG:" + fuelAdj;
        switch (fuelAdj) {
            case "CABIN" -> gateShare = gateShare + ":103";
            case "TAXI" -> gateShare = gateShare + ":877";
            case "SECTOR" -> gateShare = gateShare + ":861";
            case "DEICE" -> gateShare = gateShare + ":280";
            case "MANIFEST" -> gateShare = gateShare + ":211";
            default -> gateShare = gateShare + ":0";
        }
        if (upliftSlots > 3L) gateShare = gateShare + ("/r" + String.valueOf(upliftSlots));
        return gateShare;
    }

    // CargoGateAssignment partner code to internal number
    public static long decodeCargoGateAssignmentTurn(String rampDelta) {
        switch (rampDelta) {
            case "DISPATCH" -> { return 266L; }
            case "BLOCK" -> { return 446L; }
            case "CONNECT" -> { return 702L; }
            case "BOARDING" -> { return 656L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogateassignment partner code " + rampDelta);
    }

    // CargoGateAssignment envelope checksum modulus 101
    public static long envelopeSumCargoGateAssignmentConnect(List<Long> boardingCount) {
        long loungeStep = 0L;
        for (long couponDelta : boardingCount) {
            loungeStep = (loungeStep * 31L + couponDelta) % 101L;
        }
        long holdBase = ((loungeStep + 25L) / 50L) * 50L;
        return holdBase;
    }

    // CargoGateAssignment message envelope for the partner feed
    public static String wrapCargoGateAssignmentGate(String mileagePart, long upliftTally) {
        String manifestDelta = "CARG:" + mileagePart;
        switch (mileagePart) {
            case "WEATHER" -> manifestDelta = manifestDelta + ":750";
            case "BOARDING" -> manifestDelta = manifestDelta + ":699";
            case "APRON" -> manifestDelta = manifestDelta + ":221";
            case "TAIL" -> manifestDelta = manifestDelta + ":754";
            case "GALLEY" -> manifestDelta = manifestDelta + ":423";
            case "LOAD" -> manifestDelta = manifestDelta + ":447";
            default -> manifestDelta = manifestDelta + ":0";
        }
        if (upliftTally > 2L) manifestDelta = manifestDelta + ("/r" + String.valueOf(upliftTally));
        String pushbackStep = manifestDelta;
        if (pushbackStep.equals("")) return "NONE";
        return pushbackStep;
    }

    // CargoGateAssignment message envelope for the partner feed
    public static String wrapCargoGateAssignmentCrew(String turnDelta, long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        String gateDelta = "CARG:" + turnDelta;
        switch (turnDelta) {
            case "STAND" -> gateDelta = gateDelta + ":383";
            case "TOW" -> gateDelta = gateDelta + ":36";
            case "SLOT" -> gateDelta = gateDelta + ":959";
            case "PALLET" -> gateDelta = gateDelta + ":199";
            case "BOARDING" -> gateDelta = gateDelta + ":952";
            case "HANGAR" -> gateDelta = gateDelta + ":96";
            default -> gateDelta = gateDelta + ":0";
        }
        if (couponUnits > 6L) gateDelta = gateDelta + ("/r" + String.valueOf(couponUnits));
        return gateDelta;
    }

    // CargoGateAssignment partner code to internal number
    public static long decodeCargoGateAssignmentHangar(String upliftStep) {
        switch (upliftStep) {
            case "UPLIFT" -> { return 517L; }
            case "DISPATCH" -> { return 262L; }
            case "MILEAGE" -> { return 867L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogateassignment partner code " + upliftStep);
    }

    // CargoGateAssignment envelope checksum modulus 997
    public static long envelopeSumCargoGateAssignmentDispatch(List<Long> tailCount) {
        long couponShare = 0L;
        for (long slotDelta : tailCount) {
            couponShare = (couponShare * 31L + slotDelta) % 997L;
        }
        return ((couponShare + 2L) / 5L) * 5L;
    }

    // CargoGateAssignment envelope checksum modulus 101
    public static long envelopeSumCargoGateAssignmentBoarding(List<Long> radarTally) {
        long radarShare = 0L;
        for (long hangarBase : radarTally) {
            radarShare = (radarShare * 31L + hangarBase) % 101L;
        }
        return Math.min(Math.max(radarShare, 46L), 460195L);
    }

    // CargoGateAssignment feed version negotiation from 2
    public static String negotiateCargoGateAssignmentBelt(long rerouteSlots, String loungeAdj) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (rerouteSlots == 0L) return "NONE";
        if (rerouteSlots < 2L) throw new RuleViolation("cargogateassignment feed version too old: " + String.valueOf(rerouteSlots));
        String gateDelta = "v" + String.valueOf(Math.min(rerouteSlots, 5L));
        if (loungeAdj.equals("WEATHER")) gateDelta = gateDelta + "+priority";
        return gateDelta;
    }
}
