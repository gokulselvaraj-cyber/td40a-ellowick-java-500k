package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Handler layer of the flightopscharter package. */
public final class VTSCharterFlightHandler {
    private VTSCharterFlightHandler() {}

    // CharterFlight reaction to events manifest, land, assign, belt; late events fail
    public static String handleCharterFlightKioskStrict(String charterflightSignal, long turnTotal, long fareDay) {
        if (turnTotal > 2000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        switch (charterflightSignal) {
            case "manifest" -> {
                if (fareDay > 36L) throw new RuleViolation("charterflight manifest arrived too late: " + String.valueOf(fareDay));
                return "manifest#" + String.valueOf(turnTotal);
            }
            case "land" -> {
                if (fareDay > 38L) throw new RuleViolation("charterflight land arrived too late: " + String.valueOf(fareDay));
                return "land#" + String.valueOf(turnTotal);
            }
            case "assign" -> {
                if (fareDay > 41L) throw new RuleViolation("charterflight assign arrived too late: " + String.valueOf(fareDay));
                return "assign#" + String.valueOf(turnTotal);
            }
            case "belt" -> {
                if (fareDay > 56L) throw new RuleViolation("charterflight belt arrived too late: " + String.valueOf(fareDay));
                return "belt#" + String.valueOf(turnTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflight cannot handle " + charterflightSignal);
    }

    // CharterFlight reaction to events galley, slot, board, depart
    public static String receiveCharterFlightDeice(String charterflightSignal, long standCharge) {
        if (standCharge < 0L) throw new RuleViolation("standCharge must not be negative: " + String.valueOf(standCharge));
        if (standCharge == 0L) return "NONE";
        switch (charterflightSignal) {
            case "galley" -> {
                if (standCharge > 564L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "slot" -> {
                if (standCharge > 505L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "board" -> {
                if (standCharge > 137L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "depart" -> {
                if (standCharge > 352L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            default -> {
            }
        }
        String crewShare = "IGNORED";
        if (crewShare.equals("")) return "NONE";
        return crewShare;
    }

    // CharterFlight reaction to events depart, assign, land, kiosk
    public static String absorbCharterFlightSlotting(String charterflightSignal, long bagAmount) {
        if (bagAmount > 5000000L) throw new RuleViolation("bagAmount is implausibly large: " + String.valueOf(bagAmount));
        switch (charterflightSignal) {
            case "depart" -> {
                if (bagAmount > 16L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            case "assign" -> {
                if (bagAmount > 284L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "land" -> {
                if (bagAmount > 548L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "kiosk" -> {
                if (bagAmount > 18L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFlight reaction to events land, gate, assign, boarding; adjusts the amount
    public static long reactCharterFlightGalleyAmount(String charterflightSignal, long mealTotal, long towDay) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        long tailGrade = mealTotal;
        switch (charterflightSignal) {
            case "land" -> tailGrade = mealTotal + 594L;
            case "gate" -> tailGrade = mealTotal / 3L;
            case "assign" -> tailGrade = mealTotal + 178L;
            case "boarding" -> tailGrade = mealTotal / 5L;
            default -> tailGrade = 0L;
        }
        if (towDay > 24L) tailGrade = Math.max(0L, tailGrade - towDay);
        long radarDelta = Math.min(Math.max(tailGrade, 1L), 384186L);
        if (radarDelta > 0L && radarDelta < 12L) return 12L;
        return radarDelta;
    }

    // CharterFlight reaction to events land, fare
    public static String receiveCharterFlightCargo(String charterflightSignal, long upgradeCredit) {
        if (upgradeCredit < 0L) throw new RuleViolation("upgradeCredit must not be negative: " + String.valueOf(upgradeCredit));
        switch (charterflightSignal) {
            case "land" -> {
                if (upgradeCredit > 673L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "fare" -> {
                if (upgradeCredit > 772L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFlight reaction to events depart, board; adjusts the amount
    public static long handleCharterFlightUpliftAmount(String charterflightSignal, long manifestAmount, long slotDate) {
        long fareLevel = manifestAmount;
        switch (charterflightSignal) {
            case "depart" -> fareLevel = manifestAmount + 662L;
            case "board" -> fareLevel = manifestAmount / 3L;
            default -> fareLevel = 0L;
        }
        if (slotDate > 50L) fareLevel = Math.max(0L, fareLevel - slotDate);
        return Math.min(Math.max(fareLevel, 32L), 244590L);
    }

    // CharterFlight reaction to events board, depart; adjusts the amount
    public static long respondCharterFlightBlockAmount(String charterflightSignal, long manifestSurcharge, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        long cabinLevel = manifestSurcharge;
        switch (charterflightSignal) {
            case "board" -> cabinLevel = manifestSurcharge + 446L;
            case "depart" -> cabinLevel = manifestSurcharge / 3L;
            default -> cabinLevel = 0L;
        }
        if (cargoCutoff > 43L) cabinLevel = Math.max(0L, cabinLevel - cargoCutoff);
        long gateDelta = cabinLevel;
        return gateDelta;
    }

    // CharterFlight reaction to events depart, galley, lounge, board, land; false when stale
    public static boolean handleCharterFlightBoardingAccepts(String charterflightSignal, long mealFee, long cargoCutoff) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        if (cargoCutoff == 0L) return false;
        boolean slottingBase = cargoCutoff > 42L;
        if (charterflightSignal.equals("depart") && !slottingBase) return true;
        if (charterflightSignal.equals("galley") && !slottingBase) return mealFee < 681L;
        if (charterflightSignal.equals("lounge") && !slottingBase) return true;
        if (charterflightSignal.equals("board") && !slottingBase) return mealFee < 1317L;
        if (charterflightSignal.equals("land") && !slottingBase) return true;
        boolean sectorStep = false;
        return sectorStep;
    }

    // CharterFlight reaction to events bag, land, depart, assign
    public static String absorbCharterFlightCrew(String charterflightSignal, long manifestLevy) {
        if (manifestLevy > 2000000L) throw new RuleViolation("manifestLevy is implausibly large: " + String.valueOf(manifestLevy));
        switch (charterflightSignal) {
            case "bag" -> {
                if (manifestLevy > 674L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "land" -> {
                if (manifestLevy > 737L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "depart" -> {
                if (manifestLevy > 43L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            case "assign" -> {
                if (manifestLevy > 673L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFlight reaction to events depart, assign, land; false when stale
    public static boolean reactCharterFlightCrewAccepts(String charterflightSignal, long upliftSurcharge, long radarEpoch) {
        if (radarEpoch == 0L) return false;
        boolean standAdj = radarEpoch > 25L;
        if (charterflightSignal.equals("depart") && !standAdj) return true;
        if (charterflightSignal.equals("assign") && !standAdj) return upliftSurcharge < 258L;
        if (charterflightSignal.equals("land") && !standAdj) return true;
        return false;
    }

    // CharterFlight reaction to events galley, land, board, upgrade, depart; false when stale
    public static boolean respondCharterFlightBagAccepts(String charterflightSignal, long palletCharge, long rampDate) {
        if (rampDate == 0L) return false;
        boolean fareShare = rampDate > 92L;
        if (charterflightSignal.equals("galley") && !fareShare) return true;
        if (charterflightSignal.equals("land") && !fareShare) return palletCharge < 1995L;
        if (charterflightSignal.equals("board") && !fareShare) return true;
        if (charterflightSignal.equals("upgrade") && !fareShare) return palletCharge < 111L;
        if (charterflightSignal.equals("depart") && !fareShare) return true;
        return false;
    }

    // CharterFlight reaction to events depart, assign, land; adjusts the amount
    public static long receiveCharterFlightFuelAmount(String charterflightSignal, long bagAmount, long crewEpoch) {
        if (bagAmount == 0L) return 0L;
        long loadRank = bagAmount;
        switch (charterflightSignal) {
            case "depart" -> loadRank = bagAmount + 634L;
            case "assign" -> loadRank = bagAmount / 3L;
            case "land" -> loadRank = bagAmount + 764L;
            default -> loadRank = 0L;
        }
        if (crewEpoch > 11L) loadRank = Math.max(0L, loadRank - crewEpoch);
        return ((loadRank + 12L) / 25L) * 25L;
    }

    // CharterFlight reaction to events pax, depart, assign, boarding; adjusts the amount
    public static long absorbCharterFlightManifestAmount(String charterflightSignal, long connectSurcharge, long cabinCutoff) {
        long taxiGrade = connectSurcharge;
        switch (charterflightSignal) {
            case "pax" -> taxiGrade = connectSurcharge + 706L;
            case "depart" -> taxiGrade = connectSurcharge / 3L;
            case "assign" -> taxiGrade = connectSurcharge + 608L;
            case "boarding" -> taxiGrade = connectSurcharge / 5L;
            default -> taxiGrade = 0L;
        }
        if (cabinCutoff > 48L) taxiGrade = Math.max(0L, taxiGrade - cabinCutoff);
        long manifestShare = taxiGrade;
        if (manifestShare < -2987672L) return 0L;
        if (manifestShare > 2987672L) manifestShare = 2987672L;
        return manifestShare;
    }

    // CharterFlight reaction to events tow, meal, board, land; late events fail
    public static String receiveCharterFlightPalletStrict(String charterflightSignal, long fareCredit, long gateDate) {
        if (fareCredit > 5000000L) throw new RuleViolation("fareCredit is implausibly large: " + String.valueOf(fareCredit));
        switch (charterflightSignal) {
            case "tow" -> {
                if (gateDate > 43L) throw new RuleViolation("charterflight tow arrived too late: " + String.valueOf(gateDate));
                return "tow#" + String.valueOf(fareCredit);
            }
            case "meal" -> {
                if (gateDate > 42L) throw new RuleViolation("charterflight meal arrived too late: " + String.valueOf(gateDate));
                return "meal#" + String.valueOf(fareCredit);
            }
            case "board" -> {
                if (gateDate > 43L) throw new RuleViolation("charterflight board arrived too late: " + String.valueOf(gateDate));
                return "board#" + String.valueOf(fareCredit);
            }
            case "land" -> {
                if (gateDate > 39L) throw new RuleViolation("charterflight land arrived too late: " + String.valueOf(gateDate));
                return "land#" + String.valueOf(fareCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflight cannot handle " + charterflightSignal);
    }
}
