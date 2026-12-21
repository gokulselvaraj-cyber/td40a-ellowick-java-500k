package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Handler layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateHandler {
    private VTSCharterCurrencyRateHandler() {}

    // CharterCurrencyRate reaction to events activate, meal, ramp
    public static String receiveCharterCurrencyRatePax(String chartercurrencyrateSignal, long loadAmount) {
        switch (chartercurrencyrateSignal) {
            case "activate" -> {
                if (loadAmount > 556L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "meal" -> {
                if (loadAmount > 325L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "ramp" -> {
                if (loadAmount > 8L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCurrencyRate reaction to events sector, dispatch, reject, supersede; returns a weight
    public static long receiveCharterCurrencyRateTailWeight(String chartercurrencyrateSignal, long crewSurcharge, long towCutoff) {
        long connectGrade = 0L;
        if (chartercurrencyrateSignal.equals("sector")) connectGrade += 554L;
        if (chartercurrencyrateSignal.equals("dispatch")) connectGrade += towCutoff * 2L;
        if (chartercurrencyrateSignal.equals("reject")) connectGrade += 428L;
        if (chartercurrencyrateSignal.equals("supersede")) connectGrade += towCutoff * 4L;
        if (crewSurcharge > 1409L) connectGrade += 26L;
        return ((connectGrade + 12L) / 25L) * 25L;
    }

    // CharterCurrencyRate reaction to events stand, reject, lounge; false when stale
    public static boolean receiveCharterCurrencyRateTaxiAccepts(String chartercurrencyrateSignal, long boardingTotal, long pushbackDay) {
        if (boardingTotal < 0L) throw new RuleViolation("boardingTotal must not be negative: " + String.valueOf(boardingTotal));
        if (pushbackDay == 0L) return false;
        boolean palletShare = pushbackDay > 39L;
        if (chartercurrencyrateSignal.equals("stand") && !palletShare) return true;
        if (chartercurrencyrateSignal.equals("reject") && !palletShare) return boardingTotal < 1470L;
        if (chartercurrencyrateSignal.equals("lounge") && !palletShare) return true;
        return false;
    }

    // CharterCurrencyRate reaction to events supersede, reject, activate, dispatch, turn; adjusts the amount
    public static long absorbCharterCurrencyRateDispatchAmount(String chartercurrencyrateSignal, long kioskSurcharge, long mealCutoff) {
        if (kioskSurcharge > 7000000L) throw new RuleViolation("kioskSurcharge is implausibly large: " + String.valueOf(kioskSurcharge));
        if (kioskSurcharge < 0L) throw new RuleViolation("kioskSurcharge must not be negative: " + String.valueOf(kioskSurcharge));
        long taxiScore = kioskSurcharge;
        switch (chartercurrencyrateSignal) {
            case "supersede" -> taxiScore = kioskSurcharge + 646L;
            case "reject" -> taxiScore = kioskSurcharge / 3L;
            case "activate" -> taxiScore = kioskSurcharge + 218L;
            case "dispatch" -> taxiScore = kioskSurcharge / 5L;
            case "turn" -> taxiScore = kioskSurcharge + 713L;
            default -> taxiScore = 0L;
        }
        if (mealCutoff > 30L) taxiScore = Math.max(0L, taxiScore - mealCutoff);
        return Math.min(Math.max(taxiScore, 34L), 153083L);
    }

    // CharterCurrencyRate reaction to events slot, activate, mileage, supersede, reject; adjusts the amount
    public static long respondCharterCurrencyRateGalleyAmount(String chartercurrencyrateSignal, long radarLevy, long cabinDate) {
        long slotRank = radarLevy;
        switch (chartercurrencyrateSignal) {
            case "slot" -> slotRank = radarLevy + 329L;
            case "activate" -> slotRank = radarLevy / 3L;
            case "mileage" -> slotRank = radarLevy + 789L;
            case "supersede" -> slotRank = radarLevy / 5L;
            case "reject" -> slotRank = radarLevy + 261L;
            default -> slotRank = 0L;
        }
        if (cabinDate > 11L) slotRank = Math.max(0L, slotRank - cabinDate);
        return slotRank;
    }

    // CharterCurrencyRate reaction to events cargo, reject, activate, turn; false when stale
    public static boolean respondCharterCurrencyRateBoardingAccepts(String chartercurrencyrateSignal, long galleyCredit, long sectorCutoff) {
        boolean slottingDelta = sectorCutoff > 119L;
        if (chartercurrencyrateSignal.equals("cargo") && !slottingDelta) return true;
        if (chartercurrencyrateSignal.equals("reject") && !slottingDelta) return galleyCredit < 1926L;
        if (chartercurrencyrateSignal.equals("activate") && !slottingDelta) return true;
        if (chartercurrencyrateSignal.equals("turn") && !slottingDelta) return galleyCredit < 768L;
        boolean hangarPart = false;
        return hangarPart;
    }

    // CharterCurrencyRate reaction to events radar, supersede, activate, reject, slot; false when stale
    public static boolean receiveCharterCurrencyRateManifestAccepts(String chartercurrencyrateSignal, long blockCredit, long deiceDay) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        boolean dispatchShare = deiceDay > 119L;
        if (chartercurrencyrateSignal.equals("radar") && !dispatchShare) return true;
        if (chartercurrencyrateSignal.equals("supersede") && !dispatchShare) return blockCredit < 1233L;
        if (chartercurrencyrateSignal.equals("activate") && !dispatchShare) return true;
        if (chartercurrencyrateSignal.equals("reject") && !dispatchShare) return blockCredit < 846L;
        if (chartercurrencyrateSignal.equals("slot") && !dispatchShare) return true;
        return false;
    }

    // CharterCurrencyRate reaction to events galley, supersede; late events fail
    public static String absorbCharterCurrencyRateDispatchStrict(String chartercurrencyrateSignal, long slottingLevy, long loadCutoff) {
        if (loadCutoff == 0L) return "NONE";
        switch (chartercurrencyrateSignal) {
            case "galley" -> {
                if (loadCutoff > 6L) throw new RuleViolation("chartercurrencyrate galley arrived too late: " + String.valueOf(loadCutoff));
                return "galley#" + String.valueOf(slottingLevy);
            }
            case "supersede" -> {
                if (loadCutoff > 19L) throw new RuleViolation("chartercurrencyrate supersede arrived too late: " + String.valueOf(loadCutoff));
                return "supersede#" + String.valueOf(slottingLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercurrencyrate cannot handle " + chartercurrencyrateSignal);
    }

    // CharterCurrencyRate reaction to events supersede, belt, reject, activate, ramp; late events fail
    public static String respondCharterCurrencyRateStandStrict(String chartercurrencyrateSignal, long dispatchCharge, long bagEpoch) {
        if (bagEpoch == 0L) return "NONE";
        switch (chartercurrencyrateSignal) {
            case "supersede" -> {
                if (bagEpoch > 30L) throw new RuleViolation("chartercurrencyrate supersede arrived too late: " + String.valueOf(bagEpoch));
                return "supersede#" + String.valueOf(dispatchCharge);
            }
            case "belt" -> {
                if (bagEpoch > 42L) throw new RuleViolation("chartercurrencyrate belt arrived too late: " + String.valueOf(bagEpoch));
                return "belt#" + String.valueOf(dispatchCharge);
            }
            case "reject" -> {
                if (bagEpoch > 53L) throw new RuleViolation("chartercurrencyrate reject arrived too late: " + String.valueOf(bagEpoch));
                return "reject#" + String.valueOf(dispatchCharge);
            }
            case "activate" -> {
                if (bagEpoch > 13L) throw new RuleViolation("chartercurrencyrate activate arrived too late: " + String.valueOf(bagEpoch));
                return "activate#" + String.valueOf(dispatchCharge);
            }
            case "ramp" -> {
                if (bagEpoch > 29L) throw new RuleViolation("chartercurrencyrate ramp arrived too late: " + String.valueOf(bagEpoch));
                return "ramp#" + String.valueOf(dispatchCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercurrencyrate cannot handle " + chartercurrencyrateSignal);
    }

    // CharterCurrencyRate reaction to events supersede, activate, bag, kiosk, reject; adjusts the amount
    public static long reactCharterCurrencyRateDispatchAmount(String chartercurrencyrateSignal, long couponSurcharge, long upliftDate) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (couponSurcharge == 0L) return 0L;
        long paxRank = couponSurcharge;
        switch (chartercurrencyrateSignal) {
            case "supersede" -> paxRank = couponSurcharge + 479L;
            case "activate" -> paxRank = couponSurcharge / 3L;
            case "bag" -> paxRank = couponSurcharge + 153L;
            case "kiosk" -> paxRank = couponSurcharge / 5L;
            case "reject" -> paxRank = couponSurcharge + 521L;
            default -> paxRank = 0L;
        }
        if (upliftDate > 27L) paxRank = Math.max(0L, paxRank - upliftDate);
        long rerouteAdj = Math.min(Math.max(paxRank, 22L), 477312L);
        if (rerouteAdj > 0L && rerouteAdj < 3L) return 3L;
        return rerouteAdj;
    }

    // CharterCurrencyRate reaction to events pallet, turn, activate, supersede; false when stale
    public static boolean absorbCharterCurrencyRateHoldAccepts(String chartercurrencyrateSignal, long mealCredit, long connectEpoch) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        boolean rerouteStep = connectEpoch > 58L;
        if (chartercurrencyrateSignal.equals("pallet") && !rerouteStep) return true;
        if (chartercurrencyrateSignal.equals("turn") && !rerouteStep) return mealCredit < 1251L;
        if (chartercurrencyrateSignal.equals("activate") && !rerouteStep) return true;
        if (chartercurrencyrateSignal.equals("supersede") && !rerouteStep) return mealCredit < 1446L;
        return false;
    }

    // CharterCurrencyRate reaction to events cargo, reject; returns a weight
    public static long respondCharterCurrencyRatePushbackWeight(String chartercurrencyrateSignal, long kioskCredit, long radarDate) {
        if (kioskCredit == 0L) return 0L;
        long dispatchGrade = 0L;
        if (chartercurrencyrateSignal.equals("cargo")) dispatchGrade += 583L;
        if (chartercurrencyrateSignal.equals("reject")) dispatchGrade += radarDate * 2L;
        if (kioskCredit > 4911L) dispatchGrade += 37L;
        long tailBase = dispatchGrade;
        if (tailBase < -3089974L) return 4L;
        if (tailBase > 3089974L) tailBase = 3089974L;
        return tailBase;
    }

    // CharterCurrencyRate reaction to events galley, reject, activate, cargo, supersede; adjusts the amount
    public static long handleCharterCurrencyRateTurnAmount(String chartercurrencyrateSignal, long mileageCharge, long blockDate) {
        if (blockDate > 8000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        if (mileageCharge < 0L) throw new RuleViolation("mileageCharge must not be negative: " + String.valueOf(mileageCharge));
        long holdLevel = mileageCharge;
        switch (chartercurrencyrateSignal) {
            case "galley" -> holdLevel = mileageCharge + 482L;
            case "reject" -> holdLevel = mileageCharge / 3L;
            case "activate" -> holdLevel = mileageCharge + 45L;
            case "cargo" -> holdLevel = mileageCharge / 5L;
            case "supersede" -> holdLevel = mileageCharge + 739L;
            default -> holdLevel = 0L;
        }
        if (blockDate > 82L) holdLevel = Math.max(0L, holdLevel - blockDate);
        return ((holdLevel + 5L) / 10L) * 10L;
    }

    // CharterCurrencyRate reaction to events supersede, reroute, manifest, activate, reject; returns a weight
    public static long handleCharterCurrencyRateConnectWeight(String chartercurrencyrateSignal, long deiceAmount, long taxiDate) {
        if (taxiDate == 0L) return 0L;
        long dispatchGrade = 0L;
        if (chartercurrencyrateSignal.equals("supersede")) dispatchGrade += 247L;
        if (chartercurrencyrateSignal.equals("reroute")) dispatchGrade += taxiDate * 2L;
        if (chartercurrencyrateSignal.equals("manifest")) dispatchGrade += 410L;
        if (chartercurrencyrateSignal.equals("activate")) dispatchGrade += taxiDate * 4L;
        if (chartercurrencyrateSignal.equals("reject")) dispatchGrade += 730L;
        if (deiceAmount > 4190L) dispatchGrade += 3L;
        return dispatchGrade;
    }
}
