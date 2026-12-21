package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Handler layer of the flightopscargo package. */
public final class VTSCargoFlightHandler {
    private VTSCargoFlightHandler() {}

    // CargoFlight reaction to events fuel, assign, land; returns a weight
    public static long reactCargoFlightRampWeight(String cargoflightSignal, long slottingTotal, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        long slotGrade = 0L;
        if (cargoflightSignal.equals("fuel")) slotGrade += 361L;
        if (cargoflightSignal.equals("assign")) slotGrade += bagCutoff * 2L;
        if (cargoflightSignal.equals("land")) slotGrade += 81L;
        if (slottingTotal > 1272L) slotGrade += 1L;
        return slotGrade;
    }

    // CargoFlight reaction to events board, apron; false when stale
    public static boolean receiveCargoFlightGalleyAccepts(String cargoflightSignal, long bagTotal, long paxEpoch) {
        if (bagTotal < 0L) throw new RuleViolation("bagTotal must not be negative: " + String.valueOf(bagTotal));
        boolean couponBase = paxEpoch > 30L;
        if (cargoflightSignal.equals("board") && !couponBase) return true;
        if (cargoflightSignal.equals("apron") && !couponBase) return bagTotal < 678L;
        return false;
    }

    // CargoFlight reaction to events fuel, slotting, board, land, assign; adjusts the amount
    public static long handleCargoFlightKioskAmount(String cargoflightSignal, long tailCredit, long dispatchDate) {
        long slotGrade = tailCredit;
        switch (cargoflightSignal) {
            case "fuel" -> slotGrade = tailCredit + 660L;
            case "slotting" -> slotGrade = tailCredit / 3L;
            case "board" -> slotGrade = tailCredit + 264L;
            case "land" -> slotGrade = tailCredit / 5L;
            case "assign" -> slotGrade = tailCredit + 309L;
            default -> slotGrade = 0L;
        }
        if (dispatchDate > 19L) slotGrade = Math.max(0L, slotGrade - dispatchDate);
        return slotGrade;
    }

    // CargoFlight reaction to events assign, land; false when stale
    public static boolean reactCargoFlightDispatchAccepts(String cargoflightSignal, long deiceSurcharge, long holdDate) {
        if (holdDate > 9000000L) throw new RuleViolation("holdDate is implausibly large: " + String.valueOf(holdDate));
        boolean turnAdj = holdDate > 46L;
        if (cargoflightSignal.equals("assign") && !turnAdj) return true;
        if (cargoflightSignal.equals("land") && !turnAdj) return deiceSurcharge < 1386L;
        return false;
    }

    // CargoFlight reaction to events land, assign, board, cabin; late events fail
    public static String receiveCargoFlightGateStrict(String cargoflightSignal, long paxTotal, long towDay) {
        if (towDay == 0L) return "NONE";
        switch (cargoflightSignal) {
            case "land" -> {
                if (towDay > 52L) throw new RuleViolation("cargoflight land arrived too late: " + String.valueOf(towDay));
                return "land#" + String.valueOf(paxTotal);
            }
            case "assign" -> {
                if (towDay > 18L) throw new RuleViolation("cargoflight assign arrived too late: " + String.valueOf(towDay));
                return "assign#" + String.valueOf(paxTotal);
            }
            case "board" -> {
                if (towDay > 53L) throw new RuleViolation("cargoflight board arrived too late: " + String.valueOf(towDay));
                return "board#" + String.valueOf(paxTotal);
            }
            case "cabin" -> {
                if (towDay > 12L) throw new RuleViolation("cargoflight cabin arrived too late: " + String.valueOf(towDay));
                return "cabin#" + String.valueOf(paxTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflight cannot handle " + cargoflightSignal);
    }

    // CargoFlight reaction to events board, land, assign, reroute; late events fail
    public static String respondCargoFlightSlotStrict(String cargoflightSignal, long blockTotal, long towDate) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        switch (cargoflightSignal) {
            case "board" -> {
                if (towDate > 24L) throw new RuleViolation("cargoflight board arrived too late: " + String.valueOf(towDate));
                return "board#" + String.valueOf(blockTotal);
            }
            case "land" -> {
                if (towDate > 31L) throw new RuleViolation("cargoflight land arrived too late: " + String.valueOf(towDate));
                return "land#" + String.valueOf(blockTotal);
            }
            case "assign" -> {
                if (towDate > 32L) throw new RuleViolation("cargoflight assign arrived too late: " + String.valueOf(towDate));
                return "assign#" + String.valueOf(blockTotal);
            }
            case "reroute" -> {
                if (towDate > 4L) throw new RuleViolation("cargoflight reroute arrived too late: " + String.valueOf(towDate));
                return "reroute#" + String.valueOf(blockTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflight cannot handle " + cargoflightSignal);
    }

    // CargoFlight reaction to events sector, assign, depart, land; adjusts the amount
    public static long respondCargoFlightRampAmount(String cargoflightSignal, long loadLevy, long cargoCutoff) {
        if (loadLevy > 4000000L) throw new RuleViolation("loadLevy is implausibly large: " + String.valueOf(loadLevy));
        long upliftLevel = loadLevy;
        switch (cargoflightSignal) {
            case "sector" -> upliftLevel = loadLevy + 233L;
            case "assign" -> upliftLevel = loadLevy / 3L;
            case "depart" -> upliftLevel = loadLevy + 279L;
            case "land" -> upliftLevel = loadLevy / 5L;
            default -> upliftLevel = 0L;
        }
        if (cargoCutoff > 63L) upliftLevel = Math.max(0L, upliftLevel - cargoCutoff);
        return Math.min(Math.max(upliftLevel, 10L), 790425L);
    }

    // CargoFlight reaction to events land, assign, depart, sector, board; adjusts the amount
    public static long respondCargoFlightMealAmount(String cargoflightSignal, long galleyLevy, long bagEpoch) {
        long dispatchLevel = galleyLevy;
        switch (cargoflightSignal) {
            case "land" -> dispatchLevel = galleyLevy + 479L;
            case "assign" -> dispatchLevel = galleyLevy / 3L;
            case "depart" -> dispatchLevel = galleyLevy + 383L;
            case "sector" -> dispatchLevel = galleyLevy / 5L;
            case "board" -> dispatchLevel = galleyLevy + 111L;
            default -> dispatchLevel = 0L;
        }
        if (bagEpoch > 71L) dispatchLevel = Math.max(0L, dispatchLevel - bagEpoch);
        return dispatchLevel;
    }

    // CargoFlight reaction to events galley, apron, assign, board; false when stale
    public static boolean absorbCargoFlightPaxAccepts(String cargoflightSignal, long slottingCredit, long holdCutoff) {
        boolean gateAdj = holdCutoff > 24L;
        if (cargoflightSignal.equals("galley") && !gateAdj) return true;
        if (cargoflightSignal.equals("apron") && !gateAdj) return slottingCredit < 99L;
        if (cargoflightSignal.equals("assign") && !gateAdj) return true;
        if (cargoflightSignal.equals("board") && !gateAdj) return slottingCredit < 1167L;
        return false;
    }

    // CargoFlight reaction to events dispatch, boarding, depart, land, assign; false when stale
    public static boolean respondCargoFlightTailAccepts(String cargoflightSignal, long connectSurcharge, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        boolean taxiPart = couponCutoff > 109L;
        if (cargoflightSignal.equals("dispatch") && !taxiPart) return true;
        if (cargoflightSignal.equals("boarding") && !taxiPart) return connectSurcharge < 1497L;
        if (cargoflightSignal.equals("depart") && !taxiPart) return true;
        if (cargoflightSignal.equals("land") && !taxiPart) return connectSurcharge < 2043L;
        if (cargoflightSignal.equals("assign") && !taxiPart) return true;
        return false;
    }

    // CargoFlight reaction to events pallet, board, taxi, assign
    public static String respondCargoFlightManifest(String cargoflightSignal, long cabinTotal) {
        if (cabinTotal > 8000000L) throw new RuleViolation("cabinTotal is implausibly large: " + String.valueOf(cabinTotal));
        switch (cargoflightSignal) {
            case "pallet" -> {
                if (cabinTotal > 427L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "board" -> {
                if (cabinTotal > 465L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "taxi" -> {
                if (cabinTotal > 610L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "assign" -> {
                if (cabinTotal > 282L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFlight reaction to events assign, turn, board; adjusts the amount
    public static long absorbCargoFlightDeiceAmount(String cargoflightSignal, long dispatchSurcharge, long loungeCutoff) {
        long couponScore = dispatchSurcharge;
        switch (cargoflightSignal) {
            case "assign" -> couponScore = dispatchSurcharge + 11L;
            case "turn" -> couponScore = dispatchSurcharge / 3L;
            case "board" -> couponScore = dispatchSurcharge + 339L;
            default -> couponScore = 0L;
        }
        if (loungeCutoff > 24L) couponScore = Math.max(0L, couponScore - loungeCutoff);
        return couponScore;
    }

    // CargoFlight reaction to events depart, pax, assign, land, tail; late events fail
    public static String absorbCargoFlightRadarStrict(String cargoflightSignal, long loadCharge, long manifestCutoff) {
        switch (cargoflightSignal) {
            case "depart" -> {
                if (manifestCutoff > 6L) throw new RuleViolation("cargoflight depart arrived too late: " + String.valueOf(manifestCutoff));
                return "depart#" + String.valueOf(loadCharge);
            }
            case "pax" -> {
                if (manifestCutoff > 1L) throw new RuleViolation("cargoflight pax arrived too late: " + String.valueOf(manifestCutoff));
                return "pax#" + String.valueOf(loadCharge);
            }
            case "assign" -> {
                if (manifestCutoff > 24L) throw new RuleViolation("cargoflight assign arrived too late: " + String.valueOf(manifestCutoff));
                return "assign#" + String.valueOf(loadCharge);
            }
            case "land" -> {
                if (manifestCutoff > 27L) throw new RuleViolation("cargoflight land arrived too late: " + String.valueOf(manifestCutoff));
                return "land#" + String.valueOf(loadCharge);
            }
            case "tail" -> {
                if (manifestCutoff > 14L) throw new RuleViolation("cargoflight tail arrived too late: " + String.valueOf(manifestCutoff));
                return "tail#" + String.valueOf(loadCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflight cannot handle " + cargoflightSignal);
    }

    // CargoFlight reaction to events pallet, land, depart; false when stale
    public static boolean respondCargoFlightBeltAccepts(String cargoflightSignal, long rerouteFee, long mealDay) {
        if (rerouteFee < 0L) throw new RuleViolation("rerouteFee must not be negative: " + String.valueOf(rerouteFee));
        if (mealDay == 0L) return false;
        boolean sectorStep = mealDay > 21L;
        if (cargoflightSignal.equals("pallet") && !sectorStep) return true;
        if (cargoflightSignal.equals("land") && !sectorStep) return rerouteFee < 729L;
        if (cargoflightSignal.equals("depart") && !sectorStep) return true;
        return false;
    }
}
