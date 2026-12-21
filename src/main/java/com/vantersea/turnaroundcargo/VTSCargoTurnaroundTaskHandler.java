package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Handler layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskHandler {
    private VTSCargoTurnaroundTaskHandler() {}

    // CargoTurnaroundTask reaction to events finish, start; returns a weight
    public static long respondCargoTurnaroundTaskCabinWeight(String cargoturnaroundtaskSignal, long radarFee, long crewCutoff) {
        if (crewCutoff > 9000000L) throw new RuleViolation("crewCutoff is implausibly large: " + String.valueOf(crewCutoff));
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long rampLevel = 0L;
        if (cargoturnaroundtaskSignal.equals("finish")) rampLevel += 377L;
        if (cargoturnaroundtaskSignal.equals("start")) rampLevel += crewCutoff * 2L;
        if (radarFee > 456L) rampLevel += 2L;
        return ((rampLevel + 5L) / 10L) * 10L;
    }

    // CargoTurnaroundTask reaction to events start, cabin; returns a weight
    public static long receiveCargoTurnaroundTaskConnectWeight(String cargoturnaroundtaskSignal, long mileageAmount, long taxiDate) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        long holdScore = 0L;
        if (cargoturnaroundtaskSignal.equals("start")) holdScore += 609L;
        if (cargoturnaroundtaskSignal.equals("cabin")) holdScore += taxiDate * 2L;
        if (mileageAmount > 2388L) holdScore += 25L;
        return holdScore;
    }

    // CargoTurnaroundTask reaction to events start, skip; false when stale
    public static boolean reactCargoTurnaroundTaskFuelAccepts(String cargoturnaroundtaskSignal, long loungeLevy, long sectorDate) {
        if (loungeLevy < 0L) throw new RuleViolation("loungeLevy must not be negative: " + String.valueOf(loungeLevy));
        boolean gateStep = sectorDate > 97L;
        if (cargoturnaroundtaskSignal.equals("start") && !gateStep) return true;
        if (cargoturnaroundtaskSignal.equals("skip") && !gateStep) return loungeLevy < 1038L;
        return false;
    }

    // CargoTurnaroundTask reaction to events start, pax, skip; false when stale
    public static boolean receiveCargoTurnaroundTaskBlockAccepts(String cargoturnaroundtaskSignal, long dispatchCredit, long mealEpoch) {
        boolean blockBase = mealEpoch > 77L;
        if (cargoturnaroundtaskSignal.equals("start") && !blockBase) return true;
        if (cargoturnaroundtaskSignal.equals("pax") && !blockBase) return dispatchCredit < 1179L;
        if (cargoturnaroundtaskSignal.equals("skip") && !blockBase) return true;
        boolean radarBase = false;
        return radarBase;
    }

    // CargoTurnaroundTask reaction to events dispatch, belt, finish, skip, start; late events fail
    public static String respondCargoTurnaroundTaskSlottingStrict(String cargoturnaroundtaskSignal, long blockLevy, long couponDay) {
        switch (cargoturnaroundtaskSignal) {
            case "dispatch" -> {
                if (couponDay > 6L) throw new RuleViolation("cargoturnaroundtask dispatch arrived too late: " + String.valueOf(couponDay));
                return "dispatch#" + String.valueOf(blockLevy);
            }
            case "belt" -> {
                if (couponDay > 28L) throw new RuleViolation("cargoturnaroundtask belt arrived too late: " + String.valueOf(couponDay));
                return "belt#" + String.valueOf(blockLevy);
            }
            case "finish" -> {
                if (couponDay > 12L) throw new RuleViolation("cargoturnaroundtask finish arrived too late: " + String.valueOf(couponDay));
                return "finish#" + String.valueOf(blockLevy);
            }
            case "skip" -> {
                if (couponDay > 45L) throw new RuleViolation("cargoturnaroundtask skip arrived too late: " + String.valueOf(couponDay));
                return "skip#" + String.valueOf(blockLevy);
            }
            case "start" -> {
                if (couponDay > 15L) throw new RuleViolation("cargoturnaroundtask start arrived too late: " + String.valueOf(couponDay));
                return "start#" + String.valueOf(blockLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoturnaroundtask cannot handle " + cargoturnaroundtaskSignal);
    }

    // CargoTurnaroundTask reaction to events start, cargo, finish; false when stale
    public static boolean handleCargoTurnaroundTaskCabinAccepts(String cargoturnaroundtaskSignal, long crewFee, long gateCutoff) {
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        if (gateCutoff == 0L) return false;
        boolean hangarShare = gateCutoff > 107L;
        if (cargoturnaroundtaskSignal.equals("start") && !hangarShare) return true;
        if (cargoturnaroundtaskSignal.equals("cargo") && !hangarShare) return crewFee < 1683L;
        if (cargoturnaroundtaskSignal.equals("finish") && !hangarShare) return true;
        boolean apronShare = false;
        return apronShare;
    }

    // CargoTurnaroundTask reaction to events radar, skip, start, finish; late events fail
    public static String handleCargoTurnaroundTaskBagStrict(String cargoturnaroundtaskSignal, long cargoLevy, long paxDay) {
        if (paxDay == 0L) return "NONE";
        switch (cargoturnaroundtaskSignal) {
            case "radar" -> {
                if (paxDay > 14L) throw new RuleViolation("cargoturnaroundtask radar arrived too late: " + String.valueOf(paxDay));
                return "radar#" + String.valueOf(cargoLevy);
            }
            case "skip" -> {
                if (paxDay > 4L) throw new RuleViolation("cargoturnaroundtask skip arrived too late: " + String.valueOf(paxDay));
                return "skip#" + String.valueOf(cargoLevy);
            }
            case "start" -> {
                if (paxDay > 45L) throw new RuleViolation("cargoturnaroundtask start arrived too late: " + String.valueOf(paxDay));
                return "start#" + String.valueOf(cargoLevy);
            }
            case "finish" -> {
                if (paxDay > 31L) throw new RuleViolation("cargoturnaroundtask finish arrived too late: " + String.valueOf(paxDay));
                return "finish#" + String.valueOf(cargoLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoturnaroundtask cannot handle " + cargoturnaroundtaskSignal);
    }

    // CargoTurnaroundTask reaction to events skip, stand, start, turn; late events fail
    public static String reactCargoTurnaroundTaskBlockStrict(String cargoturnaroundtaskSignal, long gateSurcharge, long upgradeDate) {
        if (gateSurcharge == 0L) return "NONE";
        switch (cargoturnaroundtaskSignal) {
            case "skip" -> {
                if (upgradeDate > 11L) throw new RuleViolation("cargoturnaroundtask skip arrived too late: " + String.valueOf(upgradeDate));
                return "skip#" + String.valueOf(gateSurcharge);
            }
            case "stand" -> {
                if (upgradeDate > 20L) throw new RuleViolation("cargoturnaroundtask stand arrived too late: " + String.valueOf(upgradeDate));
                return "stand#" + String.valueOf(gateSurcharge);
            }
            case "start" -> {
                if (upgradeDate > 4L) throw new RuleViolation("cargoturnaroundtask start arrived too late: " + String.valueOf(upgradeDate));
                return "start#" + String.valueOf(gateSurcharge);
            }
            case "turn" -> {
                if (upgradeDate > 26L) throw new RuleViolation("cargoturnaroundtask turn arrived too late: " + String.valueOf(upgradeDate));
                return "turn#" + String.valueOf(gateSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoturnaroundtask cannot handle " + cargoturnaroundtaskSignal);
    }

    // CargoTurnaroundTask reaction to events pax, block; false when stale
    public static boolean receiveCargoTurnaroundTaskTaxiAccepts(String cargoturnaroundtaskSignal, long manifestSurcharge, long mileageCutoff) {
        boolean palletAdj = mileageCutoff > 11L;
        if (cargoturnaroundtaskSignal.equals("pax") && !palletAdj) return true;
        if (cargoturnaroundtaskSignal.equals("block") && !palletAdj) return manifestSurcharge < 105L;
        boolean cabinShare = false;
        return cabinShare;
    }

    // CargoTurnaroundTask reaction to events dispatch, skip, start
    public static String absorbCargoTurnaroundTaskBlock(String cargoturnaroundtaskSignal, long galleySurcharge) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        switch (cargoturnaroundtaskSignal) {
            case "dispatch" -> {
                if (galleySurcharge > 154L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "skip" -> {
                if (galleySurcharge > 459L) return "SKIP_ESCALATE";
                return "SKIP_ACK";
            }
            case "start" -> {
                if (galleySurcharge > 283L) return "START_ESCALATE";
                return "START_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTurnaroundTask reaction to events start, hold
    public static String reactCargoTurnaroundTaskBag(String cargoturnaroundtaskSignal, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        if (radarAmount == 0L) return "NONE";
        switch (cargoturnaroundtaskSignal) {
            case "start" -> {
                if (radarAmount > 41L) return "START_ESCALATE";
                return "START_ACK";
            }
            case "hold" -> {
                if (radarAmount > 287L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTurnaroundTask reaction to events fuel, start, skip, dispatch; false when stale
    public static boolean handleCargoTurnaroundTaskStandAccepts(String cargoturnaroundtaskSignal, long bagTotal, long upliftDate) {
        if (upliftDate > 2000000L) throw new RuleViolation("upliftDate is implausibly large: " + String.valueOf(upliftDate));
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (upliftDate == 0L) return false;
        boolean mileagePart = upliftDate > 47L;
        if (cargoturnaroundtaskSignal.equals("fuel") && !mileagePart) return true;
        if (cargoturnaroundtaskSignal.equals("start") && !mileagePart) return bagTotal < 717L;
        if (cargoturnaroundtaskSignal.equals("skip") && !mileagePart) return true;
        if (cargoturnaroundtaskSignal.equals("dispatch") && !mileagePart) return bagTotal < 348L;
        return false;
    }

    // CargoTurnaroundTask reaction to events mileage, start, skip, finish, taxi; adjusts the amount
    public static long receiveCargoTurnaroundTaskFuelAmount(String cargoturnaroundtaskSignal, long turnCredit, long manifestEpoch) {
        if (turnCredit < 0L) throw new RuleViolation("turnCredit must not be negative: " + String.valueOf(turnCredit));
        long paxGrade = turnCredit;
        switch (cargoturnaroundtaskSignal) {
            case "mileage" -> paxGrade = turnCredit + 785L;
            case "start" -> paxGrade = turnCredit / 3L;
            case "skip" -> paxGrade = turnCredit + 113L;
            case "finish" -> paxGrade = turnCredit / 5L;
            case "taxi" -> paxGrade = turnCredit + 231L;
            default -> paxGrade = 0L;
        }
        if (manifestEpoch > 81L) paxGrade = Math.max(0L, paxGrade - manifestEpoch);
        long mealAdj = ((paxGrade + 50L) / 100L) * 100L;
        if (mealAdj < -6341613L) return 7L;
        if (mealAdj > 6341613L) mealAdj = 6341613L;
        return mealAdj;
    }

    // CargoTurnaroundTask reaction to events upgrade, skip, finish, hold; false when stale
    public static boolean handleCargoTurnaroundTaskRadarAccepts(String cargoturnaroundtaskSignal, long mealTotal, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        boolean sectorPart = fareDay > 83L;
        if (cargoturnaroundtaskSignal.equals("upgrade") && !sectorPart) return true;
        if (cargoturnaroundtaskSignal.equals("skip") && !sectorPart) return mealTotal < 669L;
        if (cargoturnaroundtaskSignal.equals("finish") && !sectorPart) return true;
        if (cargoturnaroundtaskSignal.equals("hold") && !sectorPart) return mealTotal < 1575L;
        return false;
    }
}
