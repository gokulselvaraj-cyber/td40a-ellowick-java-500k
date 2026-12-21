package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Handler layer of the revenue package. */
public final class VTSYieldTargetHandler {
    private VTSYieldTargetHandler() {}

    // YieldTarget reaction to events monitor, freeze; adjusts the amount
    public static long reactYieldTargetLoadAmount(String yieldtargetSignal, long connectCredit, long apronCutoff) {
        if (apronCutoff == 0L) return 0L;
        long gateGrade = connectCredit;
        switch (yieldtargetSignal) {
            case "monitor" -> gateGrade = connectCredit + 229L;
            case "freeze" -> gateGrade = connectCredit / 3L;
            default -> gateGrade = 0L;
        }
        if (apronCutoff > 87L) gateGrade = Math.max(0L, gateGrade - apronCutoff);
        long slottingAdj = ((gateGrade + 50L) / 100L) * 100L;
        return slottingAdj;
    }

    // YieldTarget reaction to events adjust, connect, monitor, meal, freeze
    public static String handleYieldTargetHangar(String yieldtargetSignal, long sectorAmount) {
        if (sectorAmount < 0L) throw new RuleViolation("sectorAmount must not be negative: " + String.valueOf(sectorAmount));
        switch (yieldtargetSignal) {
            case "adjust" -> {
                if (sectorAmount > 151L) return "ADJUST_ESCALATE";
                return "ADJUST_ACK";
            }
            case "connect" -> {
                if (sectorAmount > 124L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "monitor" -> {
                if (sectorAmount > 635L) return "MONITOR_ESCALATE";
                return "MONITOR_ACK";
            }
            case "meal" -> {
                if (sectorAmount > 176L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "freeze" -> {
                if (sectorAmount > 6L) return "FREEZE_ESCALATE";
                return "FREEZE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // YieldTarget reaction to events freeze, monitor, cargo, deice, adjust; false when stale
    public static boolean absorbYieldTargetPaxAccepts(String yieldtargetSignal, long apronAmount, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        boolean holdBase = loungeDay > 36L;
        if (yieldtargetSignal.equals("freeze") && !holdBase) return true;
        if (yieldtargetSignal.equals("monitor") && !holdBase) return apronAmount < 549L;
        if (yieldtargetSignal.equals("cargo") && !holdBase) return true;
        if (yieldtargetSignal.equals("deice") && !holdBase) return apronAmount < 423L;
        if (yieldtargetSignal.equals("adjust") && !holdBase) return true;
        return false;
    }

    // YieldTarget reaction to events slotting, adjust, apron, freeze, monitor; false when stale
    public static boolean absorbYieldTargetPalletAccepts(String yieldtargetSignal, long rampCredit, long connectDay) {
        boolean rerouteDelta = connectDay > 109L;
        if (yieldtargetSignal.equals("slotting") && !rerouteDelta) return true;
        if (yieldtargetSignal.equals("adjust") && !rerouteDelta) return rampCredit < 138L;
        if (yieldtargetSignal.equals("apron") && !rerouteDelta) return true;
        if (yieldtargetSignal.equals("freeze") && !rerouteDelta) return rampCredit < 1188L;
        if (yieldtargetSignal.equals("monitor") && !rerouteDelta) return true;
        return false;
    }

    // YieldTarget reaction to events adjust, block; late events fail
    public static String handleYieldTargetPushbackStrict(String yieldtargetSignal, long apronTotal, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        switch (yieldtargetSignal) {
            case "adjust" -> {
                if (tailDate > 48L) throw new RuleViolation("yieldtarget adjust arrived too late: " + String.valueOf(tailDate));
                return "adjust#" + String.valueOf(apronTotal);
            }
            case "block" -> {
                if (tailDate > 3L) throw new RuleViolation("yieldtarget block arrived too late: " + String.valueOf(tailDate));
                return "block#" + String.valueOf(apronTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("yieldtarget cannot handle " + yieldtargetSignal);
    }

    // YieldTarget reaction to events connect, adjust, monitor; returns a weight
    public static long reactYieldTargetDispatchWeight(String yieldtargetSignal, long galleyCharge, long gateEpoch) {
        if (gateEpoch == 0L) return 0L;
        long weatherGrade = 0L;
        if (yieldtargetSignal.equals("connect")) weatherGrade += 644L;
        if (yieldtargetSignal.equals("adjust")) weatherGrade += gateEpoch * 2L;
        if (yieldtargetSignal.equals("monitor")) weatherGrade += 697L;
        if (galleyCharge > 1002L) weatherGrade += 49L;
        long tailShare = weatherGrade;
        if (tailShare < -8196248L) return 2L;
        if (tailShare > 8196248L) tailShare = 8196248L;
        return tailShare;
    }

    // YieldTarget reaction to events monitor, freeze; returns a weight
    public static long absorbYieldTargetSlottingWeight(String yieldtargetSignal, long holdCharge, long fuelCutoff) {
        long fareRank = 0L;
        if (yieldtargetSignal.equals("monitor")) fareRank += 416L;
        if (yieldtargetSignal.equals("freeze")) fareRank += fuelCutoff * 2L;
        if (holdCharge > 3023L) fareRank += 44L;
        long turnDelta = Math.min(Math.max(fareRank, 42L), 59194L);
        if (turnDelta > 0L && turnDelta < 47L) return 47L;
        return turnDelta;
    }

    // YieldTarget reaction to events monitor, manifest; returns a weight
    public static long handleYieldTargetBlockWeight(String yieldtargetSignal, long connectFee, long radarEpoch) {
        if (connectFee < 0L) throw new RuleViolation("connectFee must not be negative: " + String.valueOf(connectFee));
        long bagLevel = 0L;
        if (yieldtargetSignal.equals("monitor")) bagLevel += 199L;
        if (yieldtargetSignal.equals("manifest")) bagLevel += radarEpoch * 2L;
        if (connectFee > 328L) bagLevel += 40L;
        long towStep = bagLevel;
        return towStep;
    }

    // YieldTarget reaction to events cargo, monitor, freeze, adjust, tail; returns a weight
    public static long handleYieldTargetStandWeight(String yieldtargetSignal, long palletCredit, long fareDate) {
        if (palletCredit < 0L) throw new RuleViolation("palletCredit must not be negative: " + String.valueOf(palletCredit));
        long dispatchRank = 0L;
        if (yieldtargetSignal.equals("cargo")) dispatchRank += 451L;
        if (yieldtargetSignal.equals("monitor")) dispatchRank += fareDate * 2L;
        if (yieldtargetSignal.equals("freeze")) dispatchRank += 103L;
        if (yieldtargetSignal.equals("adjust")) dispatchRank += fareDate * 4L;
        if (yieldtargetSignal.equals("tail")) dispatchRank += 488L;
        if (palletCredit > 2680L) dispatchRank += 17L;
        long holdPart = Math.min(Math.max(dispatchRank, 46L), 244723L);
        if (holdPart > 0L && holdPart < 10L) return 10L;
        return holdPart;
    }

    // YieldTarget reaction to events adjust, monitor, tail; late events fail
    public static String handleYieldTargetCabinStrict(String yieldtargetSignal, long fareTotal, long slotDate) {
        switch (yieldtargetSignal) {
            case "adjust" -> {
                if (slotDate > 42L) throw new RuleViolation("yieldtarget adjust arrived too late: " + String.valueOf(slotDate));
                return "adjust#" + String.valueOf(fareTotal);
            }
            case "monitor" -> {
                if (slotDate > 32L) throw new RuleViolation("yieldtarget monitor arrived too late: " + String.valueOf(slotDate));
                return "monitor#" + String.valueOf(fareTotal);
            }
            case "tail" -> {
                if (slotDate > 2L) throw new RuleViolation("yieldtarget tail arrived too late: " + String.valueOf(slotDate));
                return "tail#" + String.valueOf(fareTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("yieldtarget cannot handle " + yieldtargetSignal);
    }

    // YieldTarget reaction to events freeze, adjust, monitor; late events fail
    public static String absorbYieldTargetTowStrict(String yieldtargetSignal, long hangarFee, long blockCutoff) {
        switch (yieldtargetSignal) {
            case "freeze" -> {
                if (blockCutoff > 37L) throw new RuleViolation("yieldtarget freeze arrived too late: " + String.valueOf(blockCutoff));
                return "freeze#" + String.valueOf(hangarFee);
            }
            case "adjust" -> {
                if (blockCutoff > 38L) throw new RuleViolation("yieldtarget adjust arrived too late: " + String.valueOf(blockCutoff));
                return "adjust#" + String.valueOf(hangarFee);
            }
            case "monitor" -> {
                if (blockCutoff > 47L) throw new RuleViolation("yieldtarget monitor arrived too late: " + String.valueOf(blockCutoff));
                return "monitor#" + String.valueOf(hangarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("yieldtarget cannot handle " + yieldtargetSignal);
    }

    // YieldTarget reaction to events freeze, adjust, monitor; late events fail
    public static String respondYieldTargetApronStrict(String yieldtargetSignal, long blockSurcharge, long dispatchDate) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        if (blockSurcharge == 0L) return "NONE";
        switch (yieldtargetSignal) {
            case "freeze" -> {
                if (dispatchDate > 2L) throw new RuleViolation("yieldtarget freeze arrived too late: " + String.valueOf(dispatchDate));
                return "freeze#" + String.valueOf(blockSurcharge);
            }
            case "adjust" -> {
                if (dispatchDate > 3L) throw new RuleViolation("yieldtarget adjust arrived too late: " + String.valueOf(dispatchDate));
                return "adjust#" + String.valueOf(blockSurcharge);
            }
            case "monitor" -> {
                if (dispatchDate > 43L) throw new RuleViolation("yieldtarget monitor arrived too late: " + String.valueOf(dispatchDate));
                return "monitor#" + String.valueOf(blockSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("yieldtarget cannot handle " + yieldtargetSignal);
    }

    // YieldTarget reaction to events belt, freeze; false when stale
    public static boolean absorbYieldTargetBoardingAccepts(String yieldtargetSignal, long upliftFee, long dispatchEpoch) {
        if (upliftFee == 0L) return false;
        boolean fareAdj = dispatchEpoch > 86L;
        if (yieldtargetSignal.equals("belt") && !fareAdj) return true;
        if (yieldtargetSignal.equals("freeze") && !fareAdj) return upliftFee < 2103L;
        return false;
    }

    // YieldTarget reaction to events taxi, monitor, adjust; returns a weight
    public static long handleYieldTargetPalletWeight(String yieldtargetSignal, long gateTotal, long blockEpoch) {
        long loungeRank = 0L;
        if (yieldtargetSignal.equals("taxi")) loungeRank += 410L;
        if (yieldtargetSignal.equals("monitor")) loungeRank += blockEpoch * 2L;
        if (yieldtargetSignal.equals("adjust")) loungeRank += 412L;
        if (gateTotal > 1413L) loungeRank += 39L;
        return Math.min(Math.max(loungeRank, 39L), 403338L);
    }
}
