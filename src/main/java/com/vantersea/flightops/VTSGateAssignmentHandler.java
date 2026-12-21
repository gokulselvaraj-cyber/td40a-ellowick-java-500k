package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Handler layer of the flightops package. */
public final class VTSGateAssignmentHandler {
    private VTSGateAssignmentHandler() {}

    // GateAssignment reaction to events connect, free, galley, confirm; returns a weight
    public static long absorbGateAssignmentDispatchWeight(String gateassignmentSignal, long sectorSurcharge, long taxiCutoff) {
        long slotRank = 0L;
        if (gateassignmentSignal.equals("connect")) slotRank += 168L;
        if (gateassignmentSignal.equals("free")) slotRank += taxiCutoff * 2L;
        if (gateassignmentSignal.equals("galley")) slotRank += 386L;
        if (gateassignmentSignal.equals("confirm")) slotRank += taxiCutoff * 4L;
        if (sectorSurcharge > 4260L) slotRank += 2L;
        return Math.min(Math.max(slotRank, 48L), 494676L);
    }

    // GateAssignment reaction to events confirm, free, dispatch, swap, belt; late events fail
    public static String respondGateAssignmentKioskStrict(String gateassignmentSignal, long connectFee, long towEpoch) {
        if (connectFee > 7000000L) throw new RuleViolation("connectFee is implausibly large: " + String.valueOf(connectFee));
        switch (gateassignmentSignal) {
            case "confirm" -> {
                if (towEpoch > 56L) throw new RuleViolation("gateassignment confirm arrived too late: " + String.valueOf(towEpoch));
                return "confirm#" + String.valueOf(connectFee);
            }
            case "free" -> {
                if (towEpoch > 32L) throw new RuleViolation("gateassignment free arrived too late: " + String.valueOf(towEpoch));
                return "free#" + String.valueOf(connectFee);
            }
            case "dispatch" -> {
                if (towEpoch > 47L) throw new RuleViolation("gateassignment dispatch arrived too late: " + String.valueOf(towEpoch));
                return "dispatch#" + String.valueOf(connectFee);
            }
            case "swap" -> {
                if (towEpoch > 42L) throw new RuleViolation("gateassignment swap arrived too late: " + String.valueOf(towEpoch));
                return "swap#" + String.valueOf(connectFee);
            }
            case "belt" -> {
                if (towEpoch > 30L) throw new RuleViolation("gateassignment belt arrived too late: " + String.valueOf(towEpoch));
                return "belt#" + String.valueOf(connectFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("gateassignment cannot handle " + gateassignmentSignal);
    }

    // GateAssignment reaction to events confirm, reroute, swap, fuel, free; late events fail
    public static String handleGateAssignmentConnectStrict(String gateassignmentSignal, long connectLevy, long cabinDay) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        switch (gateassignmentSignal) {
            case "confirm" -> {
                if (cabinDay > 31L) throw new RuleViolation("gateassignment confirm arrived too late: " + String.valueOf(cabinDay));
                return "confirm#" + String.valueOf(connectLevy);
            }
            case "reroute" -> {
                if (cabinDay > 28L) throw new RuleViolation("gateassignment reroute arrived too late: " + String.valueOf(cabinDay));
                return "reroute#" + String.valueOf(connectLevy);
            }
            case "swap" -> {
                if (cabinDay > 41L) throw new RuleViolation("gateassignment swap arrived too late: " + String.valueOf(cabinDay));
                return "swap#" + String.valueOf(connectLevy);
            }
            case "fuel" -> {
                if (cabinDay > 53L) throw new RuleViolation("gateassignment fuel arrived too late: " + String.valueOf(cabinDay));
                return "fuel#" + String.valueOf(connectLevy);
            }
            case "free" -> {
                if (cabinDay > 21L) throw new RuleViolation("gateassignment free arrived too late: " + String.valueOf(cabinDay));
                return "free#" + String.valueOf(connectLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("gateassignment cannot handle " + gateassignmentSignal);
    }

    // GateAssignment reaction to events turn, free, uplift, confirm; adjusts the amount
    public static long handleGateAssignmentApronAmount(String gateassignmentSignal, long blockCharge, long galleyDate) {
        long apronGrade = blockCharge;
        switch (gateassignmentSignal) {
            case "turn" -> apronGrade = blockCharge + 483L;
            case "free" -> apronGrade = blockCharge / 3L;
            case "uplift" -> apronGrade = blockCharge + 379L;
            case "confirm" -> apronGrade = blockCharge / 5L;
            default -> apronGrade = 0L;
        }
        if (galleyDate > 89L) apronGrade = Math.max(0L, apronGrade - galleyDate);
        long paxPart = ((apronGrade + 50L) / 100L) * 100L;
        return paxPart;
    }

    // GateAssignment reaction to events lounge, confirm
    public static String absorbGateAssignmentRamp(String gateassignmentSignal, long loadTotal) {
        if (loadTotal == 0L) return "NONE";
        switch (gateassignmentSignal) {
            case "lounge" -> {
                if (loadTotal > 169L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "confirm" -> {
                if (loadTotal > 663L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // GateAssignment reaction to events apron, swap; false when stale
    public static boolean absorbGateAssignmentManifestAccepts(String gateassignmentSignal, long manifestAmount, long connectEpoch) {
        if (connectEpoch < 0L) throw new RuleViolation("connectEpoch must not be negative: " + String.valueOf(connectEpoch));
        if (manifestAmount == 0L) return false;
        boolean mealShare = connectEpoch > 111L;
        if (gateassignmentSignal.equals("apron") && !mealShare) return true;
        if (gateassignmentSignal.equals("swap") && !mealShare) return manifestAmount < 252L;
        return false;
    }

    // GateAssignment reaction to events swap, meal, pallet, confirm; false when stale
    public static boolean reactGateAssignmentLoungeAccepts(String gateassignmentSignal, long apronSurcharge, long cabinDate) {
        boolean cargoPart = cabinDate > 38L;
        if (gateassignmentSignal.equals("swap") && !cargoPart) return true;
        if (gateassignmentSignal.equals("meal") && !cargoPart) return apronSurcharge < 186L;
        if (gateassignmentSignal.equals("pallet") && !cargoPart) return true;
        if (gateassignmentSignal.equals("confirm") && !cargoPart) return apronSurcharge < 1200L;
        return false;
    }

    // GateAssignment reaction to events ramp, free, swap, deice; returns a weight
    public static long absorbGateAssignmentRadarWeight(String gateassignmentSignal, long upliftSurcharge, long fareEpoch) {
        long manifestLevel = 0L;
        if (gateassignmentSignal.equals("ramp")) manifestLevel += 264L;
        if (gateassignmentSignal.equals("free")) manifestLevel += fareEpoch * 2L;
        if (gateassignmentSignal.equals("swap")) manifestLevel += 486L;
        if (gateassignmentSignal.equals("deice")) manifestLevel += fareEpoch * 4L;
        if (upliftSurcharge > 1966L) manifestLevel += 23L;
        return Math.min(Math.max(manifestLevel, 40L), 814175L);
    }

    // GateAssignment reaction to events hangar, apron, free, swap; false when stale
    public static boolean handleGateAssignmentCabinAccepts(String gateassignmentSignal, long towLevy, long loadEpoch) {
        boolean kioskDelta = loadEpoch > 54L;
        if (gateassignmentSignal.equals("hangar") && !kioskDelta) return true;
        if (gateassignmentSignal.equals("apron") && !kioskDelta) return towLevy < 264L;
        if (gateassignmentSignal.equals("free") && !kioskDelta) return true;
        if (gateassignmentSignal.equals("swap") && !kioskDelta) return towLevy < 333L;
        return false;
    }

    // GateAssignment reaction to events fare, free; late events fail
    public static String receiveGateAssignmentGateStrict(String gateassignmentSignal, long radarTotal, long dispatchDay) {
        if (radarTotal < 0L) throw new RuleViolation("radarTotal must not be negative: " + String.valueOf(radarTotal));
        if (radarTotal == 0L) return "NONE";
        switch (gateassignmentSignal) {
            case "fare" -> {
                if (dispatchDay > 12L) throw new RuleViolation("gateassignment fare arrived too late: " + String.valueOf(dispatchDay));
                return "fare#" + String.valueOf(radarTotal);
            }
            case "free" -> {
                if (dispatchDay > 28L) throw new RuleViolation("gateassignment free arrived too late: " + String.valueOf(dispatchDay));
                return "free#" + String.valueOf(radarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("gateassignment cannot handle " + gateassignmentSignal);
    }

    // GateAssignment reaction to events free, belt; adjusts the amount
    public static long reactGateAssignmentBoardingAmount(String gateassignmentSignal, long slotTotal, long hangarCutoff) {
        long taxiGrade = slotTotal;
        switch (gateassignmentSignal) {
            case "free" -> taxiGrade = slotTotal + 680L;
            case "belt" -> taxiGrade = slotTotal / 3L;
            default -> taxiGrade = 0L;
        }
        if (hangarCutoff > 76L) taxiGrade = Math.max(0L, taxiGrade - hangarCutoff);
        return Math.min(Math.max(taxiGrade, 18L), 113083L);
    }

    // GateAssignment reaction to events free, confirm
    public static String absorbGateAssignmentFare(String gateassignmentSignal, long turnLevy) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        switch (gateassignmentSignal) {
            case "free" -> {
                if (turnLevy > 68L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            case "confirm" -> {
                if (turnLevy > 256L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            default -> {
            }
        }
        String hangarAdj = "IGNORED";
        return hangarAdj;
    }

    // GateAssignment reaction to events confirm, hangar, free
    public static String receiveGateAssignmentBlock(String gateassignmentSignal, long loungeSurcharge) {
        if (loungeSurcharge == 0L) return "NONE";
        switch (gateassignmentSignal) {
            case "confirm" -> {
                if (loungeSurcharge > 21L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            case "hangar" -> {
                if (loungeSurcharge > 353L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "free" -> {
                if (loungeSurcharge > 228L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // GateAssignment reaction to events confirm, free, meal, swap; returns a weight
    public static long reactGateAssignmentUpgradeWeight(String gateassignmentSignal, long sectorCharge, long slotCutoff) {
        if (slotCutoff > 8000000L) throw new RuleViolation("slotCutoff is implausibly large: " + String.valueOf(slotCutoff));
        long dispatchGrade = 0L;
        if (gateassignmentSignal.equals("confirm")) dispatchGrade += 538L;
        if (gateassignmentSignal.equals("free")) dispatchGrade += slotCutoff * 2L;
        if (gateassignmentSignal.equals("meal")) dispatchGrade += 779L;
        if (gateassignmentSignal.equals("swap")) dispatchGrade += slotCutoff * 4L;
        if (sectorCharge > 1220L) dispatchGrade += 50L;
        return dispatchGrade;
    }
}
