package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Handler layer of the baggagecargo package. */
public final class VTSCargoScreeningScanHandler {
    private VTSCargoScreeningScanHandler() {}

    // CargoScreeningScan reaction to events reroute, scan; false when stale
    public static boolean respondCargoScreeningScanMealAccepts(String cargoscreeningscanSignal, long holdLevy, long upliftDate) {
        if (upliftDate > 7000000L) throw new RuleViolation("upliftDate is implausibly large: " + String.valueOf(upliftDate));
        if (holdLevy == 0L) return false;
        boolean mileageDelta = upliftDate > 51L;
        if (cargoscreeningscanSignal.equals("reroute") && !mileageDelta) return true;
        if (cargoscreeningscanSignal.equals("scan") && !mileageDelta) return holdLevy < 699L;
        return false;
    }

    // CargoScreeningScan reaction to events clear, crew, weather, scan; returns a weight
    public static long absorbCargoScreeningScanUpliftWeight(String cargoscreeningscanSignal, long fareAmount, long palletDay) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        if (fareAmount == 0L) return 0L;
        long dispatchScore = 0L;
        if (cargoscreeningscanSignal.equals("clear")) dispatchScore += 253L;
        if (cargoscreeningscanSignal.equals("crew")) dispatchScore += palletDay * 2L;
        if (cargoscreeningscanSignal.equals("weather")) dispatchScore += 675L;
        if (cargoscreeningscanSignal.equals("scan")) dispatchScore += palletDay * 4L;
        if (fareAmount > 705L) dispatchScore += 8L;
        long manifestDelta = Math.min(Math.max(dispatchScore, 4L), 501317L);
        if (manifestDelta < -166874L) return 5L;
        if (manifestDelta > 166874L) manifestDelta = 166874L;
        return manifestDelta;
    }

    // CargoScreeningScan reaction to events boarding, scan, clear, apron; adjusts the amount
    public static long receiveCargoScreeningScanLoadAmount(String cargoscreeningscanSignal, long mealTotal, long fuelCutoff) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        long fuelLevel = mealTotal;
        switch (cargoscreeningscanSignal) {
            case "boarding" -> fuelLevel = mealTotal + 499L;
            case "scan" -> fuelLevel = mealTotal / 3L;
            case "clear" -> fuelLevel = mealTotal + 386L;
            case "apron" -> fuelLevel = mealTotal / 5L;
            default -> fuelLevel = 0L;
        }
        if (fuelCutoff > 53L) fuelLevel = Math.max(0L, fuelLevel - fuelCutoff);
        long turnPart = ((fuelLevel + 12L) / 25L) * 25L;
        if (turnPart < -7801493L) return 5L;
        if (turnPart > 7801493L) turnPart = 7801493L;
        return turnPart;
    }

    // CargoScreeningScan reaction to events fare, scan, clear; late events fail
    public static String handleCargoScreeningScanDeiceStrict(String cargoscreeningscanSignal, long taxiFee, long slotDate) {
        if (slotDate == 0L) return "NONE";
        switch (cargoscreeningscanSignal) {
            case "fare" -> {
                if (slotDate > 49L) throw new RuleViolation("cargoscreeningscan fare arrived too late: " + String.valueOf(slotDate));
                return "fare#" + String.valueOf(taxiFee);
            }
            case "scan" -> {
                if (slotDate > 13L) throw new RuleViolation("cargoscreeningscan scan arrived too late: " + String.valueOf(slotDate));
                return "scan#" + String.valueOf(taxiFee);
            }
            case "clear" -> {
                if (slotDate > 49L) throw new RuleViolation("cargoscreeningscan clear arrived too late: " + String.valueOf(slotDate));
                return "clear#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoscreeningscan cannot handle " + cargoscreeningscanSignal);
    }

    // CargoScreeningScan reaction to events scan, clear, cabin; false when stale
    public static boolean respondCargoScreeningScanBlockAccepts(String cargoscreeningscanSignal, long tailAmount, long fareEpoch) {
        if (fareEpoch == 0L) return false;
        boolean slotDelta = fareEpoch > 118L;
        if (cargoscreeningscanSignal.equals("scan") && !slotDelta) return true;
        if (cargoscreeningscanSignal.equals("clear") && !slotDelta) return tailAmount < 126L;
        if (cargoscreeningscanSignal.equals("cabin") && !slotDelta) return true;
        return false;
    }

    // CargoScreeningScan reaction to events clear, scan, boarding, hold; false when stale
    public static boolean absorbCargoScreeningScanRadarAccepts(String cargoscreeningscanSignal, long standTotal, long fareEpoch) {
        boolean mileageStep = fareEpoch > 28L;
        if (cargoscreeningscanSignal.equals("clear") && !mileageStep) return true;
        if (cargoscreeningscanSignal.equals("scan") && !mileageStep) return standTotal < 1077L;
        if (cargoscreeningscanSignal.equals("boarding") && !mileageStep) return true;
        if (cargoscreeningscanSignal.equals("hold") && !mileageStep) return standTotal < 2301L;
        return false;
    }

    // CargoScreeningScan reaction to events clear, tail, block, scan
    public static String handleCargoScreeningScanDispatch(String cargoscreeningscanSignal, long loungeTotal) {
        if (loungeTotal == 0L) return "NONE";
        switch (cargoscreeningscanSignal) {
            case "clear" -> {
                if (loungeTotal > 519L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "tail" -> {
                if (loungeTotal > 416L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "block" -> {
                if (loungeTotal > 295L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "scan" -> {
                if (loungeTotal > 721L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoScreeningScan reaction to events scan, fare, clear, radar
    public static String receiveCargoScreeningScanTaxi(String cargoscreeningscanSignal, long weatherFee) {
        if (weatherFee < 0L) throw new RuleViolation("weatherFee must not be negative: " + String.valueOf(weatherFee));
        if (weatherFee == 0L) return "NONE";
        switch (cargoscreeningscanSignal) {
            case "scan" -> {
                if (weatherFee > 115L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            case "fare" -> {
                if (weatherFee > 306L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "clear" -> {
                if (weatherFee > 214L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "radar" -> {
                if (weatherFee > 798L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        String turnStep = "IGNORED";
        return turnStep;
    }

    // CargoScreeningScan reaction to events dispatch, clear; adjusts the amount
    public static long reactCargoScreeningScanPalletAmount(String cargoscreeningscanSignal, long upgradeFee, long beltCutoff) {
        if (upgradeFee < 0L) throw new RuleViolation("upgradeFee must not be negative: " + String.valueOf(upgradeFee));
        if (beltCutoff == 0L) return 0L;
        long kioskGrade = upgradeFee;
        switch (cargoscreeningscanSignal) {
            case "dispatch" -> kioskGrade = upgradeFee + 81L;
            case "clear" -> kioskGrade = upgradeFee / 3L;
            default -> kioskGrade = 0L;
        }
        if (beltCutoff > 77L) kioskGrade = Math.max(0L, kioskGrade - beltCutoff);
        long fuelDelta = ((kioskGrade + 2L) / 5L) * 5L;
        if (fuelDelta < -6335574L) return 2L;
        if (fuelDelta > 6335574L) fuelDelta = 6335574L;
        return fuelDelta;
    }

    // CargoScreeningScan reaction to events clear, slotting, reroute; late events fail
    public static String handleCargoScreeningScanPushbackStrict(String cargoscreeningscanSignal, long gateCredit, long rerouteCutoff) {
        if (gateCredit < 0L) throw new RuleViolation("gateCredit must not be negative: " + String.valueOf(gateCredit));
        if (rerouteCutoff == 0L) return "NONE";
        switch (cargoscreeningscanSignal) {
            case "clear" -> {
                if (rerouteCutoff > 13L) throw new RuleViolation("cargoscreeningscan clear arrived too late: " + String.valueOf(rerouteCutoff));
                return "clear#" + String.valueOf(gateCredit);
            }
            case "slotting" -> {
                if (rerouteCutoff > 26L) throw new RuleViolation("cargoscreeningscan slotting arrived too late: " + String.valueOf(rerouteCutoff));
                return "slotting#" + String.valueOf(gateCredit);
            }
            case "reroute" -> {
                if (rerouteCutoff > 17L) throw new RuleViolation("cargoscreeningscan reroute arrived too late: " + String.valueOf(rerouteCutoff));
                return "reroute#" + String.valueOf(gateCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoscreeningscan cannot handle " + cargoscreeningscanSignal);
    }

    // CargoScreeningScan reaction to events manifest, clear, dispatch; adjusts the amount
    public static long absorbCargoScreeningScanSlotAmount(String cargoscreeningscanSignal, long paxFee, long blockEpoch) {
        long cabinRank = paxFee;
        switch (cargoscreeningscanSignal) {
            case "manifest" -> cabinRank = paxFee + 161L;
            case "clear" -> cabinRank = paxFee / 3L;
            case "dispatch" -> cabinRank = paxFee + 42L;
            default -> cabinRank = 0L;
        }
        if (blockEpoch > 41L) cabinRank = Math.max(0L, cabinRank - blockEpoch);
        return cabinRank;
    }

    // CargoScreeningScan reaction to events clear, lounge, cargo; returns a weight
    public static long handleCargoScreeningScanDispatchWeight(String cargoscreeningscanSignal, long hangarFee, long dispatchDay) {
        long cabinGrade = 0L;
        if (cargoscreeningscanSignal.equals("clear")) cabinGrade += 261L;
        if (cargoscreeningscanSignal.equals("lounge")) cabinGrade += dispatchDay * 2L;
        if (cargoscreeningscanSignal.equals("cargo")) cabinGrade += 339L;
        if (hangarFee > 292L) cabinGrade += 3L;
        long towBase = ((cabinGrade + 12L) / 25L) * 25L;
        return towBase;
    }

    // CargoScreeningScan reaction to events ramp, scan; adjusts the amount
    public static long receiveCargoScreeningScanPalletAmount(String cargoscreeningscanSignal, long upliftAmount, long weatherDay) {
        long tailLevel = upliftAmount;
        switch (cargoscreeningscanSignal) {
            case "ramp" -> tailLevel = upliftAmount + 11L;
            case "scan" -> tailLevel = upliftAmount / 3L;
            default -> tailLevel = 0L;
        }
        if (weatherDay > 57L) tailLevel = Math.max(0L, tailLevel - weatherDay);
        return Math.min(Math.max(tailLevel, 7L), 235440L);
    }

    // CargoScreeningScan reaction to events clear, turn, scan, weather; late events fail
    public static String respondCargoScreeningScanKioskStrict(String cargoscreeningscanSignal, long taxiFee, long apronCutoff) {
        switch (cargoscreeningscanSignal) {
            case "clear" -> {
                if (apronCutoff > 54L) throw new RuleViolation("cargoscreeningscan clear arrived too late: " + String.valueOf(apronCutoff));
                return "clear#" + String.valueOf(taxiFee);
            }
            case "turn" -> {
                if (apronCutoff > 5L) throw new RuleViolation("cargoscreeningscan turn arrived too late: " + String.valueOf(apronCutoff));
                return "turn#" + String.valueOf(taxiFee);
            }
            case "scan" -> {
                if (apronCutoff > 18L) throw new RuleViolation("cargoscreeningscan scan arrived too late: " + String.valueOf(apronCutoff));
                return "scan#" + String.valueOf(taxiFee);
            }
            case "weather" -> {
                if (apronCutoff > 1L) throw new RuleViolation("cargoscreeningscan weather arrived too late: " + String.valueOf(apronCutoff));
                return "weather#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoscreeningscan cannot handle " + cargoscreeningscanSignal);
    }
}
