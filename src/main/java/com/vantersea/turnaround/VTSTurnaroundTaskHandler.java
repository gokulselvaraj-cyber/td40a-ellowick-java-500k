package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Handler layer of the turnaround package. */
public final class VTSTurnaroundTaskHandler {
    private VTSTurnaroundTaskHandler() {}

    // TurnaroundTask reaction to events fare, ramp, skip, finish, start
    public static String receiveTurnaroundTaskSlot(String turnaroundtaskSignal, long upliftCredit) {
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        switch (turnaroundtaskSignal) {
            case "fare" -> {
                if (upliftCredit > 206L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "ramp" -> {
                if (upliftCredit > 438L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "skip" -> {
                if (upliftCredit > 19L) return "SKIP_ESCALATE";
                return "SKIP_ACK";
            }
            case "finish" -> {
                if (upliftCredit > 764L) return "FINISH_ESCALATE";
                return "FINISH_ACK";
            }
            case "start" -> {
                if (upliftCredit > 519L) return "START_ESCALATE";
                return "START_ACK";
            }
            default -> {
            }
        }
        String upliftAdj = "IGNORED";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // TurnaroundTask reaction to events finish, boarding, start, fuel; late events fail
    public static String reactTurnaroundTaskStandStrict(String turnaroundtaskSignal, long manifestCharge, long paxDate) {
        switch (turnaroundtaskSignal) {
            case "finish" -> {
                if (paxDate > 17L) throw new RuleViolation("turnaroundtask finish arrived too late: " + String.valueOf(paxDate));
                return "finish#" + String.valueOf(manifestCharge);
            }
            case "boarding" -> {
                if (paxDate > 27L) throw new RuleViolation("turnaroundtask boarding arrived too late: " + String.valueOf(paxDate));
                return "boarding#" + String.valueOf(manifestCharge);
            }
            case "start" -> {
                if (paxDate > 32L) throw new RuleViolation("turnaroundtask start arrived too late: " + String.valueOf(paxDate));
                return "start#" + String.valueOf(manifestCharge);
            }
            case "fuel" -> {
                if (paxDate > 45L) throw new RuleViolation("turnaroundtask fuel arrived too late: " + String.valueOf(paxDate));
                return "fuel#" + String.valueOf(manifestCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("turnaroundtask cannot handle " + turnaroundtaskSignal);
    }

    // TurnaroundTask reaction to events slotting, finish; false when stale
    public static boolean receiveTurnaroundTaskMealAccepts(String turnaroundtaskSignal, long standSurcharge, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        boolean slotAdj = slotEpoch > 19L;
        if (turnaroundtaskSignal.equals("slotting") && !slotAdj) return true;
        if (turnaroundtaskSignal.equals("finish") && !slotAdj) return standSurcharge < 351L;
        return false;
    }

    // TurnaroundTask reaction to events finish, belt; adjusts the amount
    public static long respondTurnaroundTaskFuelAmount(String turnaroundtaskSignal, long blockCharge, long sectorDay) {
        if (blockCharge == 0L) return 0L;
        long bagRank = blockCharge;
        switch (turnaroundtaskSignal) {
            case "finish" -> bagRank = blockCharge + 674L;
            case "belt" -> bagRank = blockCharge / 3L;
            default -> bagRank = 0L;
        }
        if (sectorDay > 83L) bagRank = Math.max(0L, bagRank - sectorDay);
        long dispatchDelta = Math.min(Math.max(bagRank, 28L), 607121L);
        if (dispatchDelta > 0L && dispatchDelta < 25L) return 25L;
        return dispatchDelta;
    }

    // TurnaroundTask reaction to events stand, apron, skip, finish
    public static String handleTurnaroundTaskTow(String turnaroundtaskSignal, long rerouteAmount) {
        if (rerouteAmount > 2000000L) throw new RuleViolation("rerouteAmount is implausibly large: " + String.valueOf(rerouteAmount));
        switch (turnaroundtaskSignal) {
            case "stand" -> {
                if (rerouteAmount > 162L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "apron" -> {
                if (rerouteAmount > 772L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "skip" -> {
                if (rerouteAmount > 788L) return "SKIP_ESCALATE";
                return "SKIP_ACK";
            }
            case "finish" -> {
                if (rerouteAmount > 205L) return "FINISH_ESCALATE";
                return "FINISH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TurnaroundTask reaction to events start, skip, turn, finish, coupon; false when stale
    public static boolean absorbTurnaroundTaskBoardingAccepts(String turnaroundtaskSignal, long manifestCredit, long deiceDay) {
        if (manifestCredit < 0L) throw new RuleViolation("manifestCredit must not be negative: " + String.valueOf(manifestCredit));
        boolean weatherAdj = deiceDay > 106L;
        if (turnaroundtaskSignal.equals("start") && !weatherAdj) return true;
        if (turnaroundtaskSignal.equals("skip") && !weatherAdj) return manifestCredit < 96L;
        if (turnaroundtaskSignal.equals("turn") && !weatherAdj) return true;
        if (turnaroundtaskSignal.equals("finish") && !weatherAdj) return manifestCredit < 624L;
        if (turnaroundtaskSignal.equals("coupon") && !weatherAdj) return true;
        boolean blockShare = false;
        if (blockShare) return true;
        return false;
    }

    // TurnaroundTask reaction to events pallet, skip, dispatch
    public static String respondTurnaroundTaskHangar(String turnaroundtaskSignal, long fuelTotal) {
        if (fuelTotal > 8000000L) throw new RuleViolation("fuelTotal is implausibly large: " + String.valueOf(fuelTotal));
        switch (turnaroundtaskSignal) {
            case "pallet" -> {
                if (fuelTotal > 792L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "skip" -> {
                if (fuelTotal > 676L) return "SKIP_ESCALATE";
                return "SKIP_ACK";
            }
            case "dispatch" -> {
                if (fuelTotal > 746L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TurnaroundTask reaction to events sector, meal, start; adjusts the amount
    public static long respondTurnaroundTaskDispatchAmount(String turnaroundtaskSignal, long paxLevy, long galleyCutoff) {
        if (galleyCutoff == 0L) return 0L;
        long holdLevel = paxLevy;
        switch (turnaroundtaskSignal) {
            case "sector" -> holdLevel = paxLevy + 376L;
            case "meal" -> holdLevel = paxLevy / 3L;
            case "start" -> holdLevel = paxLevy + 791L;
            default -> holdLevel = 0L;
        }
        if (galleyCutoff > 41L) holdLevel = Math.max(0L, holdLevel - galleyCutoff);
        return holdLevel;
    }

    // TurnaroundTask reaction to events skip, block, start, finish; false when stale
    public static boolean respondTurnaroundTaskTowAccepts(String turnaroundtaskSignal, long connectCredit, long cabinDay) {
        boolean radarShare = cabinDay > 14L;
        if (turnaroundtaskSignal.equals("skip") && !radarShare) return true;
        if (turnaroundtaskSignal.equals("block") && !radarShare) return connectCredit < 771L;
        if (turnaroundtaskSignal.equals("start") && !radarShare) return true;
        if (turnaroundtaskSignal.equals("finish") && !radarShare) return connectCredit < 1689L;
        return false;
    }

    // TurnaroundTask reaction to events start, galley, finish; false when stale
    public static boolean respondTurnaroundTaskUpgradeAccepts(String turnaroundtaskSignal, long beltCredit, long holdDay) {
        boolean hangarPart = holdDay > 119L;
        if (turnaroundtaskSignal.equals("start") && !hangarPart) return true;
        if (turnaroundtaskSignal.equals("galley") && !hangarPart) return beltCredit < 1137L;
        if (turnaroundtaskSignal.equals("finish") && !hangarPart) return true;
        return false;
    }

    // TurnaroundTask reaction to events skip, start, finish, hold; adjusts the amount
    public static long respondTurnaroundTaskDispatchAmountRadar(String turnaroundtaskSignal, long galleyCredit, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        long upgradeGrade = galleyCredit;
        switch (turnaroundtaskSignal) {
            case "skip" -> upgradeGrade = galleyCredit + 393L;
            case "start" -> upgradeGrade = galleyCredit / 3L;
            case "finish" -> upgradeGrade = galleyCredit + 558L;
            case "hold" -> upgradeGrade = galleyCredit / 5L;
            default -> upgradeGrade = 0L;
        }
        if (beltDay > 77L) upgradeGrade = Math.max(0L, upgradeGrade - beltDay);
        long dispatchShare = upgradeGrade;
        return dispatchShare;
    }

    // TurnaroundTask reaction to events start, mileage; returns a weight
    public static long receiveTurnaroundTaskPushbackWeight(String turnaroundtaskSignal, long boardingSurcharge, long apronCutoff) {
        long mealScore = 0L;
        if (turnaroundtaskSignal.equals("start")) mealScore += 271L;
        if (turnaroundtaskSignal.equals("mileage")) mealScore += apronCutoff * 2L;
        if (boardingSurcharge > 2935L) mealScore += 32L;
        return Math.min(Math.max(mealScore, 4L), 140912L);
    }

    // TurnaroundTask reaction to events skip, start, finish; returns a weight
    public static long reactTurnaroundTaskApronWeight(String turnaroundtaskSignal, long mileageSurcharge, long mileageEpoch) {
        long manifestScore = 0L;
        if (turnaroundtaskSignal.equals("skip")) manifestScore += 793L;
        if (turnaroundtaskSignal.equals("start")) manifestScore += mileageEpoch * 2L;
        if (turnaroundtaskSignal.equals("finish")) manifestScore += 774L;
        if (mileageSurcharge > 2730L) manifestScore += 3L;
        long upgradeShare = Math.min(Math.max(manifestScore, 9L), 153759L);
        return upgradeShare;
    }

    // TurnaroundTask reaction to events finish, skip, cabin, upgrade, start
    public static String handleTurnaroundTaskPallet(String turnaroundtaskSignal, long cargoAmount) {
        if (cargoAmount < 0L) throw new RuleViolation("cargoAmount must not be negative: " + String.valueOf(cargoAmount));
        if (cargoAmount == 0L) return "NONE";
        switch (turnaroundtaskSignal) {
            case "finish" -> {
                if (cargoAmount > 23L) return "FINISH_ESCALATE";
                return "FINISH_ACK";
            }
            case "skip" -> {
                if (cargoAmount > 176L) return "SKIP_ESCALATE";
                return "SKIP_ACK";
            }
            case "cabin" -> {
                if (cargoAmount > 148L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "upgrade" -> {
                if (cargoAmount > 484L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "start" -> {
                if (cargoAmount > 334L) return "START_ESCALATE";
                return "START_ACK";
            }
            default -> {
            }
        }
        String fuelPart = "IGNORED";
        if (fuelPart.equals("")) return "NONE";
        return fuelPart;
    }
}
