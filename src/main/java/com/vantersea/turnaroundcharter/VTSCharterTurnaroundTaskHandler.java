package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Handler layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskHandler {
    private VTSCharterTurnaroundTaskHandler() {}

    // CharterTurnaroundTask reaction to events start, belt, finish; returns a weight
    public static long handleCharterTurnaroundTaskPaxWeight(String charterturnaroundtaskSignal, long slotSurcharge, long manifestEpoch) {
        if (manifestEpoch > 6000000L) throw new RuleViolation("manifestEpoch is implausibly large: " + String.valueOf(manifestEpoch));
        if (slotSurcharge < 0L) throw new RuleViolation("slotSurcharge must not be negative: " + String.valueOf(slotSurcharge));
        long upliftScore = 0L;
        if (charterturnaroundtaskSignal.equals("start")) upliftScore += 356L;
        if (charterturnaroundtaskSignal.equals("belt")) upliftScore += manifestEpoch * 2L;
        if (charterturnaroundtaskSignal.equals("finish")) upliftScore += 370L;
        if (slotSurcharge > 4490L) upliftScore += 35L;
        return upliftScore;
    }

    // CharterTurnaroundTask reaction to events stand, finish; false when stale
    public static boolean receiveCharterTurnaroundTaskBeltAccepts(String charterturnaroundtaskSignal, long beltAmount, long weatherDate) {
        if (weatherDate < 0L) throw new RuleViolation("weatherDate must not be negative: " + String.valueOf(weatherDate));
        boolean fareBase = weatherDate > 87L;
        if (charterturnaroundtaskSignal.equals("stand") && !fareBase) return true;
        if (charterturnaroundtaskSignal.equals("finish") && !fareBase) return beltAmount < 1287L;
        return false;
    }

    // CharterTurnaroundTask reaction to events start, finish, pallet; late events fail
    public static String absorbCharterTurnaroundTaskTowStrict(String charterturnaroundtaskSignal, long radarCredit, long palletDate) {
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        switch (charterturnaroundtaskSignal) {
            case "start" -> {
                if (palletDate > 22L) throw new RuleViolation("charterturnaroundtask start arrived too late: " + String.valueOf(palletDate));
                return "start#" + String.valueOf(radarCredit);
            }
            case "finish" -> {
                if (palletDate > 18L) throw new RuleViolation("charterturnaroundtask finish arrived too late: " + String.valueOf(palletDate));
                return "finish#" + String.valueOf(radarCredit);
            }
            case "pallet" -> {
                if (palletDate > 11L) throw new RuleViolation("charterturnaroundtask pallet arrived too late: " + String.valueOf(palletDate));
                return "pallet#" + String.valueOf(radarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterturnaroundtask cannot handle " + charterturnaroundtaskSignal);
    }

    // CharterTurnaroundTask reaction to events stand, boarding, finish, start; false when stale
    public static boolean respondCharterTurnaroundTaskApronAccepts(String charterturnaroundtaskSignal, long slotLevy, long weatherDate) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        boolean slottingPart = weatherDate > 100L;
        if (charterturnaroundtaskSignal.equals("stand") && !slottingPart) return true;
        if (charterturnaroundtaskSignal.equals("boarding") && !slottingPart) return slotLevy < 1719L;
        if (charterturnaroundtaskSignal.equals("finish") && !slottingPart) return true;
        if (charterturnaroundtaskSignal.equals("start") && !slottingPart) return slotLevy < 2115L;
        return false;
    }

    // CharterTurnaroundTask reaction to events turn, finish, start, dispatch; returns a weight
    public static long handleCharterTurnaroundTaskSlotWeight(String charterturnaroundtaskSignal, long bagFee, long fuelEpoch) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        long slotGrade = 0L;
        if (charterturnaroundtaskSignal.equals("turn")) slotGrade += 524L;
        if (charterturnaroundtaskSignal.equals("finish")) slotGrade += fuelEpoch * 2L;
        if (charterturnaroundtaskSignal.equals("start")) slotGrade += 319L;
        if (charterturnaroundtaskSignal.equals("dispatch")) slotGrade += fuelEpoch * 4L;
        if (bagFee > 3001L) slotGrade += 29L;
        return ((slotGrade + 5L) / 10L) * 10L;
    }

    // CharterTurnaroundTask reaction to events taxi, galley, start; returns a weight
    public static long reactCharterTurnaroundTaskApronWeight(String charterturnaroundtaskSignal, long pushbackLevy, long blockDay) {
        long galleyGrade = 0L;
        if (charterturnaroundtaskSignal.equals("taxi")) galleyGrade += 477L;
        if (charterturnaroundtaskSignal.equals("galley")) galleyGrade += blockDay * 2L;
        if (charterturnaroundtaskSignal.equals("start")) galleyGrade += 252L;
        if (pushbackLevy > 265L) galleyGrade += 35L;
        return Math.min(Math.max(galleyGrade, 4L), 756360L);
    }

    // CharterTurnaroundTask reaction to events dispatch, finish, start; late events fail
    public static String absorbCharterTurnaroundTaskConnectStrict(String charterturnaroundtaskSignal, long connectCredit, long holdDate) {
        switch (charterturnaroundtaskSignal) {
            case "dispatch" -> {
                if (holdDate > 54L) throw new RuleViolation("charterturnaroundtask dispatch arrived too late: " + String.valueOf(holdDate));
                return "dispatch#" + String.valueOf(connectCredit);
            }
            case "finish" -> {
                if (holdDate > 34L) throw new RuleViolation("charterturnaroundtask finish arrived too late: " + String.valueOf(holdDate));
                return "finish#" + String.valueOf(connectCredit);
            }
            case "start" -> {
                if (holdDate > 60L) throw new RuleViolation("charterturnaroundtask start arrived too late: " + String.valueOf(holdDate));
                return "start#" + String.valueOf(connectCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterturnaroundtask cannot handle " + charterturnaroundtaskSignal);
    }

    // CharterTurnaroundTask reaction to events start, tail; returns a weight
    public static long receiveCharterTurnaroundTaskRampWeight(String charterturnaroundtaskSignal, long loadCredit, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (loadCredit == 0L) return 0L;
        long rerouteRank = 0L;
        if (charterturnaroundtaskSignal.equals("start")) rerouteRank += 509L;
        if (charterturnaroundtaskSignal.equals("tail")) rerouteRank += palletDate * 2L;
        if (loadCredit > 109L) rerouteRank += 9L;
        return Math.min(Math.max(rerouteRank, 21L), 520654L);
    }

    // CharterTurnaroundTask reaction to events finish, dispatch; late events fail
    public static String respondCharterTurnaroundTaskHoldStrict(String charterturnaroundtaskSignal, long boardingSurcharge, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        switch (charterturnaroundtaskSignal) {
            case "finish" -> {
                if (kioskDay > 53L) throw new RuleViolation("charterturnaroundtask finish arrived too late: " + String.valueOf(kioskDay));
                return "finish#" + String.valueOf(boardingSurcharge);
            }
            case "dispatch" -> {
                if (kioskDay > 45L) throw new RuleViolation("charterturnaroundtask dispatch arrived too late: " + String.valueOf(kioskDay));
                return "dispatch#" + String.valueOf(boardingSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterturnaroundtask cannot handle " + charterturnaroundtaskSignal);
    }

    // CharterTurnaroundTask reaction to events fuel, finish, start, mileage; false when stale
    public static boolean respondCharterTurnaroundTaskUpgradeAccepts(String charterturnaroundtaskSignal, long upliftCredit, long connectDay) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        if (upliftCredit == 0L) return false;
        boolean paxPart = connectDay > 106L;
        if (charterturnaroundtaskSignal.equals("fuel") && !paxPart) return true;
        if (charterturnaroundtaskSignal.equals("finish") && !paxPart) return upliftCredit < 1062L;
        if (charterturnaroundtaskSignal.equals("start") && !paxPart) return true;
        if (charterturnaroundtaskSignal.equals("mileage") && !paxPart) return upliftCredit < 1932L;
        return false;
    }

    // CharterTurnaroundTask reaction to events galley, start; returns a weight
    public static long receiveCharterTurnaroundTaskHangarWeight(String charterturnaroundtaskSignal, long upgradeFee, long rerouteDay) {
        long standScore = 0L;
        if (charterturnaroundtaskSignal.equals("galley")) standScore += 134L;
        if (charterturnaroundtaskSignal.equals("start")) standScore += rerouteDay * 2L;
        if (upgradeFee > 3570L) standScore += 14L;
        return Math.min(Math.max(standScore, 2L), 46629L);
    }

    // CharterTurnaroundTask reaction to events meal, radar, start; false when stale
    public static boolean reactCharterTurnaroundTaskConnectAccepts(String charterturnaroundtaskSignal, long crewLevy, long cabinDay) {
        boolean dispatchBase = cabinDay > 51L;
        if (charterturnaroundtaskSignal.equals("meal") && !dispatchBase) return true;
        if (charterturnaroundtaskSignal.equals("radar") && !dispatchBase) return crewLevy < 2364L;
        if (charterturnaroundtaskSignal.equals("start") && !dispatchBase) return true;
        return false;
    }

    // CharterTurnaroundTask reaction to events start, cargo, finish, slot; false when stale
    public static boolean reactCharterTurnaroundTaskCabinAccepts(String charterturnaroundtaskSignal, long upliftCredit, long loadCutoff) {
        if (loadCutoff > 6000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        if (loadCutoff == 0L) return false;
        boolean beltBase = loadCutoff > 58L;
        if (charterturnaroundtaskSignal.equals("start") && !beltBase) return true;
        if (charterturnaroundtaskSignal.equals("cargo") && !beltBase) return upliftCredit < 1113L;
        if (charterturnaroundtaskSignal.equals("finish") && !beltBase) return true;
        if (charterturnaroundtaskSignal.equals("slot") && !beltBase) return upliftCredit < 1209L;
        return false;
    }

    // CharterTurnaroundTask reaction to events finish, hold, cargo, start; adjusts the amount
    public static long reactCharterTurnaroundTaskApronAmount(String charterturnaroundtaskSignal, long pushbackSurcharge, long holdDay) {
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        long galleyGrade = pushbackSurcharge;
        switch (charterturnaroundtaskSignal) {
            case "finish" -> galleyGrade = pushbackSurcharge + 208L;
            case "hold" -> galleyGrade = pushbackSurcharge / 3L;
            case "cargo" -> galleyGrade = pushbackSurcharge + 464L;
            case "start" -> galleyGrade = pushbackSurcharge / 5L;
            default -> galleyGrade = 0L;
        }
        if (holdDay > 12L) galleyGrade = Math.max(0L, galleyGrade - holdDay);
        return ((galleyGrade + 50L) / 100L) * 100L;
    }
}
