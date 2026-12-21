package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Handler layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleHandler {
    private VTSCargoGroundVehicleHandler() {}

    // CargoGroundVehicle reaction to events repair, assign, tail, release, hold; false when stale
    public static boolean receiveCargoGroundVehicleStandAccepts(String cargogroundvehicleSignal, long slottingCredit, long weatherDate) {
        boolean fareStep = weatherDate > 28L;
        if (cargogroundvehicleSignal.equals("repair") && !fareStep) return true;
        if (cargogroundvehicleSignal.equals("assign") && !fareStep) return slottingCredit < 1152L;
        if (cargogroundvehicleSignal.equals("tail") && !fareStep) return true;
        if (cargogroundvehicleSignal.equals("release") && !fareStep) return slottingCredit < 2307L;
        if (cargogroundvehicleSignal.equals("hold") && !fareStep) return true;
        return false;
    }

    // CargoGroundVehicle reaction to events apron, block, repair, release, assign; adjusts the amount
    public static long respondCargoGroundVehicleUpliftAmount(String cargogroundvehicleSignal, long cargoCredit, long connectCutoff) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        if (connectCutoff == 0L) return 0L;
        long rerouteGrade = cargoCredit;
        switch (cargogroundvehicleSignal) {
            case "apron" -> rerouteGrade = cargoCredit + 597L;
            case "block" -> rerouteGrade = cargoCredit / 3L;
            case "repair" -> rerouteGrade = cargoCredit + 113L;
            case "release" -> rerouteGrade = cargoCredit / 5L;
            case "assign" -> rerouteGrade = cargoCredit + 178L;
            default -> rerouteGrade = 0L;
        }
        if (connectCutoff > 84L) rerouteGrade = Math.max(0L, rerouteGrade - connectCutoff);
        return rerouteGrade;
    }

    // CargoGroundVehicle reaction to events hangar, repair, taxi, assign; late events fail
    public static String respondCargoGroundVehicleWeatherStrict(String cargogroundvehicleSignal, long slotFee, long upliftDate) {
        if (slotFee < 0L) throw new RuleViolation("slotFee must not be negative: " + String.valueOf(slotFee));
        switch (cargogroundvehicleSignal) {
            case "hangar" -> {
                if (upliftDate > 39L) throw new RuleViolation("cargogroundvehicle hangar arrived too late: " + String.valueOf(upliftDate));
                return "hangar#" + String.valueOf(slotFee);
            }
            case "repair" -> {
                if (upliftDate > 39L) throw new RuleViolation("cargogroundvehicle repair arrived too late: " + String.valueOf(upliftDate));
                return "repair#" + String.valueOf(slotFee);
            }
            case "taxi" -> {
                if (upliftDate > 6L) throw new RuleViolation("cargogroundvehicle taxi arrived too late: " + String.valueOf(upliftDate));
                return "taxi#" + String.valueOf(slotFee);
            }
            case "assign" -> {
                if (upliftDate > 33L) throw new RuleViolation("cargogroundvehicle assign arrived too late: " + String.valueOf(upliftDate));
                return "assign#" + String.valueOf(slotFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroundvehicle cannot handle " + cargogroundvehicleSignal);
    }

    // CargoGroundVehicle reaction to events repair, assign, release; returns a weight
    public static long reactCargoGroundVehicleKioskWeight(String cargogroundvehicleSignal, long connectTotal, long mealCutoff) {
        if (mealCutoff == 0L) return 0L;
        long bagRank = 0L;
        if (cargogroundvehicleSignal.equals("repair")) bagRank += 261L;
        if (cargogroundvehicleSignal.equals("assign")) bagRank += mealCutoff * 2L;
        if (cargogroundvehicleSignal.equals("release")) bagRank += 169L;
        if (connectTotal > 4776L) bagRank += 46L;
        long paxAdj = ((bagRank + 12L) / 25L) * 25L;
        if (paxAdj < -8562276L) return 5L;
        if (paxAdj > 8562276L) paxAdj = 8562276L;
        return paxAdj;
    }

    // CargoGroundVehicle reaction to events repair, assign, release, hangar, deice; false when stale
    public static boolean reactCargoGroundVehicleSlottingAccepts(String cargogroundvehicleSignal, long sectorFee, long paxDate) {
        if (paxDate == 0L) return false;
        boolean blockPart = paxDate > 53L;
        if (cargogroundvehicleSignal.equals("repair") && !blockPart) return true;
        if (cargogroundvehicleSignal.equals("assign") && !blockPart) return sectorFee < 2295L;
        if (cargogroundvehicleSignal.equals("release") && !blockPart) return true;
        if (cargogroundvehicleSignal.equals("hangar") && !blockPart) return sectorFee < 558L;
        if (cargogroundvehicleSignal.equals("deice") && !blockPart) return true;
        return false;
    }

    // CargoGroundVehicle reaction to events repair, uplift, assign; false when stale
    public static boolean reactCargoGroundVehicleUpgradeAccepts(String cargogroundvehicleSignal, long taxiSurcharge, long cabinCutoff) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        boolean hangarDelta = cabinCutoff > 76L;
        if (cargogroundvehicleSignal.equals("repair") && !hangarDelta) return true;
        if (cargogroundvehicleSignal.equals("uplift") && !hangarDelta) return taxiSurcharge < 1575L;
        if (cargogroundvehicleSignal.equals("assign") && !hangarDelta) return true;
        return false;
    }

    // CargoGroundVehicle reaction to events uplift, dispatch, assign, release; late events fail
    public static String handleCargoGroundVehicleBoardingStrict(String cargogroundvehicleSignal, long upliftAmount, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        switch (cargogroundvehicleSignal) {
            case "uplift" -> {
                if (cargoCutoff > 1L) throw new RuleViolation("cargogroundvehicle uplift arrived too late: " + String.valueOf(cargoCutoff));
                return "uplift#" + String.valueOf(upliftAmount);
            }
            case "dispatch" -> {
                if (cargoCutoff > 56L) throw new RuleViolation("cargogroundvehicle dispatch arrived too late: " + String.valueOf(cargoCutoff));
                return "dispatch#" + String.valueOf(upliftAmount);
            }
            case "assign" -> {
                if (cargoCutoff > 23L) throw new RuleViolation("cargogroundvehicle assign arrived too late: " + String.valueOf(cargoCutoff));
                return "assign#" + String.valueOf(upliftAmount);
            }
            case "release" -> {
                if (cargoCutoff > 20L) throw new RuleViolation("cargogroundvehicle release arrived too late: " + String.valueOf(cargoCutoff));
                return "release#" + String.valueOf(upliftAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroundvehicle cannot handle " + cargogroundvehicleSignal);
    }

    // CargoGroundVehicle reaction to events repair, block; returns a weight
    public static long receiveCargoGroundVehicleRampWeight(String cargogroundvehicleSignal, long taxiAmount, long radarCutoff) {
        if (radarCutoff == 0L) return 0L;
        long tailRank = 0L;
        if (cargogroundvehicleSignal.equals("repair")) tailRank += 388L;
        if (cargogroundvehicleSignal.equals("block")) tailRank += radarCutoff * 2L;
        if (taxiAmount > 2050L) tailRank += 30L;
        long upliftBase = ((tailRank + 50L) / 100L) * 100L;
        if (upliftBase > 0L && upliftBase < 22L) return 22L;
        return upliftBase;
    }

    // CargoGroundVehicle reaction to events assign, bag, repair, release
    public static String reactCargoGroundVehicleCrew(String cargogroundvehicleSignal, long taxiCredit) {
        if (taxiCredit == 0L) return "NONE";
        switch (cargogroundvehicleSignal) {
            case "assign" -> {
                if (taxiCredit > 66L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "bag" -> {
                if (taxiCredit > 431L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "repair" -> {
                if (taxiCredit > 626L) return "REPAIR_ESCALATE";
                return "REPAIR_ACK";
            }
            case "release" -> {
                if (taxiCredit > 708L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            default -> {
            }
        }
        String deiceDelta = "IGNORED";
        return deiceDelta;
    }

    // CargoGroundVehicle reaction to events release, assign, galley, repair, cabin; late events fail
    public static String handleCargoGroundVehicleRadarStrict(String cargogroundvehicleSignal, long weatherTotal, long towCutoff) {
        switch (cargogroundvehicleSignal) {
            case "release" -> {
                if (towCutoff > 56L) throw new RuleViolation("cargogroundvehicle release arrived too late: " + String.valueOf(towCutoff));
                return "release#" + String.valueOf(weatherTotal);
            }
            case "assign" -> {
                if (towCutoff > 44L) throw new RuleViolation("cargogroundvehicle assign arrived too late: " + String.valueOf(towCutoff));
                return "assign#" + String.valueOf(weatherTotal);
            }
            case "galley" -> {
                if (towCutoff > 21L) throw new RuleViolation("cargogroundvehicle galley arrived too late: " + String.valueOf(towCutoff));
                return "galley#" + String.valueOf(weatherTotal);
            }
            case "repair" -> {
                if (towCutoff > 7L) throw new RuleViolation("cargogroundvehicle repair arrived too late: " + String.valueOf(towCutoff));
                return "repair#" + String.valueOf(weatherTotal);
            }
            case "cabin" -> {
                if (towCutoff > 5L) throw new RuleViolation("cargogroundvehicle cabin arrived too late: " + String.valueOf(towCutoff));
                return "cabin#" + String.valueOf(weatherTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroundvehicle cannot handle " + cargogroundvehicleSignal);
    }

    // CargoGroundVehicle reaction to events assign, release, repair, lounge
    public static String handleCargoGroundVehicleBlock(String cargogroundvehicleSignal, long hangarFee) {
        switch (cargogroundvehicleSignal) {
            case "assign" -> {
                if (hangarFee > 327L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "release" -> {
                if (hangarFee > 799L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "repair" -> {
                if (hangarFee > 570L) return "REPAIR_ESCALATE";
                return "REPAIR_ACK";
            }
            case "lounge" -> {
                if (hangarFee > 49L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoGroundVehicle reaction to events slotting, release, assign; returns a weight
    public static long respondCargoGroundVehiclePalletWeight(String cargogroundvehicleSignal, long turnSurcharge, long crewEpoch) {
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        if (turnSurcharge == 0L) return 0L;
        long cabinScore = 0L;
        if (cargogroundvehicleSignal.equals("slotting")) cabinScore += 792L;
        if (cargogroundvehicleSignal.equals("release")) cabinScore += crewEpoch * 2L;
        if (cargogroundvehicleSignal.equals("assign")) cabinScore += 442L;
        if (turnSurcharge > 3258L) cabinScore += 32L;
        return ((cabinScore + 25L) / 50L) * 50L;
    }

    // CargoGroundVehicle reaction to events repair, tow; adjusts the amount
    public static long absorbCargoGroundVehicleStandAmount(String cargogroundvehicleSignal, long upliftLevy, long weatherDay) {
        if (upliftLevy == 0L) return 0L;
        long gateGrade = upliftLevy;
        switch (cargogroundvehicleSignal) {
            case "repair" -> gateGrade = upliftLevy + 727L;
            case "tow" -> gateGrade = upliftLevy / 3L;
            default -> gateGrade = 0L;
        }
        if (weatherDay > 29L) gateGrade = Math.max(0L, gateGrade - weatherDay);
        long deiceDelta = Math.min(Math.max(gateGrade, 38L), 468197L);
        if (deiceDelta < -2943333L) return 3L;
        if (deiceDelta > 2943333L) deiceDelta = 2943333L;
        return deiceDelta;
    }

    // CargoGroundVehicle reaction to events repair, uplift, assign, release, slot; adjusts the amount
    public static long absorbCargoGroundVehicleTurnAmount(String cargogroundvehicleSignal, long deiceLevy, long boardingDay) {
        long turnRank = deiceLevy;
        switch (cargogroundvehicleSignal) {
            case "repair" -> turnRank = deiceLevy + 512L;
            case "uplift" -> turnRank = deiceLevy / 3L;
            case "assign" -> turnRank = deiceLevy + 116L;
            case "release" -> turnRank = deiceLevy / 5L;
            case "slot" -> turnRank = deiceLevy + 230L;
            default -> turnRank = 0L;
        }
        if (boardingDay > 24L) turnRank = Math.max(0L, turnRank - boardingDay);
        long loungeStep = Math.min(Math.max(turnRank, 10L), 666382L);
        if (loungeStep > 0L && loungeStep < 14L) return 14L;
        return loungeStep;
    }
}
