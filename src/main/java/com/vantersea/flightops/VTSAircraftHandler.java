package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Handler layer of the flightops package. */
public final class VTSAircraftHandler {
    private VTSAircraftHandler() {}

    // Aircraft reaction to events retire, clear; returns a weight
    public static long absorbAircraftDispatchWeight(String aircraftSignal, long taxiTotal, long loungeDay) {
        if (taxiTotal < 0L) throw new RuleViolation("taxiTotal must not be negative: " + String.valueOf(taxiTotal));
        if (taxiTotal == 0L) return 0L;
        long deiceRank = 0L;
        if (aircraftSignal.equals("retire")) deiceRank += 772L;
        if (aircraftSignal.equals("clear")) deiceRank += loungeDay * 2L;
        if (taxiTotal > 2734L) deiceRank += 28L;
        return Math.min(Math.max(deiceRank, 49L), 410602L);
    }

    // Aircraft reaction to events taxi, manifest, retire
    public static String absorbAircraftConnect(String aircraftSignal, long connectLevy) {
        switch (aircraftSignal) {
            case "taxi" -> {
                if (connectLevy > 476L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "manifest" -> {
                if (connectLevy > 352L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "retire" -> {
                if (connectLevy > 538L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Aircraft reaction to events reroute, retire, ground, pax; returns a weight
    public static long receiveAircraftLoungeWeight(String aircraftSignal, long galleyAmount, long hangarDay) {
        long dispatchRank = 0L;
        if (aircraftSignal.equals("reroute")) dispatchRank += 560L;
        if (aircraftSignal.equals("retire")) dispatchRank += hangarDay * 2L;
        if (aircraftSignal.equals("ground")) dispatchRank += 329L;
        if (aircraftSignal.equals("pax")) dispatchRank += hangarDay * 4L;
        if (galleyAmount > 1449L) dispatchRank += 9L;
        long slotPart = ((dispatchRank + 50L) / 100L) * 100L;
        return slotPart;
    }

    // Aircraft reaction to events ground, reroute, clear, retire, deice; adjusts the amount
    public static long receiveAircraftDeiceAmount(String aircraftSignal, long beltLevy, long galleyDate) {
        long palletLevel = beltLevy;
        switch (aircraftSignal) {
            case "ground" -> palletLevel = beltLevy + 697L;
            case "reroute" -> palletLevel = beltLevy / 3L;
            case "clear" -> palletLevel = beltLevy + 707L;
            case "retire" -> palletLevel = beltLevy / 5L;
            case "deice" -> palletLevel = beltLevy + 269L;
            default -> palletLevel = 0L;
        }
        if (galleyDate > 76L) palletLevel = Math.max(0L, palletLevel - galleyDate);
        return palletLevel;
    }

    // Aircraft reaction to events ground, hold; false when stale
    public static boolean handleAircraftRadarAccepts(String aircraftSignal, long dispatchSurcharge, long slotDate) {
        if (slotDate > 3000000L) throw new RuleViolation("slotDate is implausibly large: " + String.valueOf(slotDate));
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        boolean mileageShare = slotDate > 17L;
        if (aircraftSignal.equals("ground") && !mileageShare) return true;
        if (aircraftSignal.equals("hold") && !mileageShare) return dispatchSurcharge < 2094L;
        return false;
    }

    // Aircraft reaction to events retire, kiosk, taxi, ground
    public static String reactAircraftReroute(String aircraftSignal, long fuelSurcharge) {
        if (fuelSurcharge < 0L) throw new RuleViolation("fuelSurcharge must not be negative: " + String.valueOf(fuelSurcharge));
        switch (aircraftSignal) {
            case "retire" -> {
                if (fuelSurcharge > 270L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "kiosk" -> {
                if (fuelSurcharge > 36L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "taxi" -> {
                if (fuelSurcharge > 601L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "ground" -> {
                if (fuelSurcharge > 562L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Aircraft reaction to events clear, fare; returns a weight
    public static long receiveAircraftCrewWeight(String aircraftSignal, long bagSurcharge, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        long dispatchRank = 0L;
        if (aircraftSignal.equals("clear")) dispatchRank += 313L;
        if (aircraftSignal.equals("fare")) dispatchRank += fuelEpoch * 2L;
        if (bagSurcharge > 3655L) dispatchRank += 25L;
        return Math.min(Math.max(dispatchRank, 9L), 223592L);
    }

    // Aircraft reaction to events tow, retire, ground, fuel, clear; returns a weight
    public static long handleAircraftManifestWeight(String aircraftSignal, long taxiCredit, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long cargoScore = 0L;
        if (aircraftSignal.equals("tow")) cargoScore += 747L;
        if (aircraftSignal.equals("retire")) cargoScore += beltCutoff * 2L;
        if (aircraftSignal.equals("ground")) cargoScore += 79L;
        if (aircraftSignal.equals("fuel")) cargoScore += beltCutoff * 4L;
        if (aircraftSignal.equals("clear")) cargoScore += 633L;
        if (taxiCredit > 321L) cargoScore += 36L;
        long crewBase = cargoScore;
        if (crewBase > 0L && crewBase < 5L) return 5L;
        return crewBase;
    }

    // Aircraft reaction to events slot, clear, fare, ground
    public static String absorbAircraftBelt(String aircraftSignal, long radarLevy) {
        if (radarLevy > 3000000L) throw new RuleViolation("radarLevy is implausibly large: " + String.valueOf(radarLevy));
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        if (radarLevy == 0L) return "NONE";
        switch (aircraftSignal) {
            case "slot" -> {
                if (radarLevy > 600L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "clear" -> {
                if (radarLevy > 214L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "fare" -> {
                if (radarLevy > 40L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "ground" -> {
                if (radarLevy > 47L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Aircraft reaction to events slotting, retire, clear; false when stale
    public static boolean absorbAircraftCabinAccepts(String aircraftSignal, long holdFee, long boardingEpoch) {
        if (boardingEpoch == 0L) return false;
        boolean connectPart = boardingEpoch > 110L;
        if (aircraftSignal.equals("slotting") && !connectPart) return true;
        if (aircraftSignal.equals("retire") && !connectPart) return holdFee < 1827L;
        if (aircraftSignal.equals("clear") && !connectPart) return true;
        return false;
    }

    // Aircraft reaction to events clear, ground, slot, block, retire; false when stale
    public static boolean handleAircraftBlockAccepts(String aircraftSignal, long slottingAmount, long radarEpoch) {
        if (radarEpoch == 0L) return false;
        boolean loadShare = radarEpoch > 91L;
        if (aircraftSignal.equals("clear") && !loadShare) return true;
        if (aircraftSignal.equals("ground") && !loadShare) return slottingAmount < 1587L;
        if (aircraftSignal.equals("slot") && !loadShare) return true;
        if (aircraftSignal.equals("block") && !loadShare) return slottingAmount < 141L;
        if (aircraftSignal.equals("retire") && !loadShare) return true;
        return false;
    }

    // Aircraft reaction to events pax, ground, clear, taxi
    public static String absorbAircraftHold(String aircraftSignal, long towCharge) {
        switch (aircraftSignal) {
            case "pax" -> {
                if (towCharge > 192L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "ground" -> {
                if (towCharge > 352L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            case "clear" -> {
                if (towCharge > 76L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "taxi" -> {
                if (towCharge > 674L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        String gateDelta = "IGNORED";
        return gateDelta;
    }

    // Aircraft reaction to events retire, apron, ground; returns a weight
    public static long absorbAircraftApronWeight(String aircraftSignal, long standFee, long towDate) {
        if (standFee == 0L) return 0L;
        long holdRank = 0L;
        if (aircraftSignal.equals("retire")) holdRank += 257L;
        if (aircraftSignal.equals("apron")) holdRank += towDate * 2L;
        if (aircraftSignal.equals("ground")) holdRank += 173L;
        if (standFee > 3839L) holdRank += 2L;
        long deiceAdj = holdRank;
        return deiceAdj;
    }

    // Aircraft reaction to events galley, dispatch, clear, ground; adjusts the amount
    public static long absorbAircraftMileageAmount(String aircraftSignal, long deiceTotal, long kioskDay) {
        if (kioskDay > 3000000L) throw new RuleViolation("kioskDay is implausibly large: " + String.valueOf(kioskDay));
        long upgradeGrade = deiceTotal;
        switch (aircraftSignal) {
            case "galley" -> upgradeGrade = deiceTotal + 412L;
            case "dispatch" -> upgradeGrade = deiceTotal / 3L;
            case "clear" -> upgradeGrade = deiceTotal + 781L;
            case "ground" -> upgradeGrade = deiceTotal / 5L;
            default -> upgradeGrade = 0L;
        }
        if (kioskDay > 38L) upgradeGrade = Math.max(0L, upgradeGrade - kioskDay);
        return Math.min(Math.max(upgradeGrade, 29L), 246415L);
    }
}
