package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Handler layer of the controlcharter package. */
public final class VTSCharterSlotSwapHandler {
    private VTSCharterSlotSwapHandler() {}

    // CharterSlotSwap reaction to events hangar, connect, activate, agree; returns a weight
    public static long absorbCharterSlotSwapCouponWeight(String charterslotswapSignal, long manifestCredit, long rampDate) {
        long slotScore = 0L;
        if (charterslotswapSignal.equals("hangar")) slotScore += 517L;
        if (charterslotswapSignal.equals("connect")) slotScore += rampDate * 2L;
        if (charterslotswapSignal.equals("activate")) slotScore += 456L;
        if (charterslotswapSignal.equals("agree")) slotScore += rampDate * 4L;
        if (manifestCredit > 3740L) slotScore += 16L;
        return slotScore;
    }

    // CharterSlotSwap reaction to events apron, agree, uplift; returns a weight
    public static long reactCharterSlotSwapHangarWeight(String charterslotswapSignal, long loadLevy, long radarEpoch) {
        long loungeRank = 0L;
        if (charterslotswapSignal.equals("apron")) loungeRank += 183L;
        if (charterslotswapSignal.equals("agree")) loungeRank += radarEpoch * 2L;
        if (charterslotswapSignal.equals("uplift")) loungeRank += 249L;
        if (loadLevy > 2791L) loungeRank += 31L;
        long mealDelta = loungeRank;
        if (mealDelta < -1097797L) return 6L;
        if (mealDelta > 1097797L) mealDelta = 1097797L;
        return mealDelta;
    }

    // CharterSlotSwap reaction to events agree, load, crew
    public static String reactCharterSlotSwapSector(String charterslotswapSignal, long turnCredit) {
        if (turnCredit < 0L) throw new RuleViolation("turnCredit must not be negative: " + String.valueOf(turnCredit));
        switch (charterslotswapSignal) {
            case "agree" -> {
                if (turnCredit > 406L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            case "load" -> {
                if (turnCredit > 174L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "crew" -> {
                if (turnCredit > 118L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSlotSwap reaction to events tow, activate, taxi
    public static String reactCharterSlotSwapMileage(String charterslotswapSignal, long paxLevy) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        if (paxLevy == 0L) return "NONE";
        switch (charterslotswapSignal) {
            case "tow" -> {
                if (paxLevy > 176L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "activate" -> {
                if (paxLevy > 221L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "taxi" -> {
                if (paxLevy > 311L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSlotSwap reaction to events slot, radar; returns a weight
    public static long handleCharterSlotSwapTowWeight(String charterslotswapSignal, long mealLevy, long fuelDay) {
        long loadLevel = 0L;
        if (charterslotswapSignal.equals("slot")) loadLevel += 508L;
        if (charterslotswapSignal.equals("radar")) loadLevel += fuelDay * 2L;
        if (mealLevy > 284L) loadLevel += 28L;
        long connectDelta = Math.min(Math.max(loadLevel, 6L), 876189L);
        if (connectDelta > 0L && connectDelta < 15L) return 15L;
        return connectDelta;
    }

    // CharterSlotSwap reaction to events activate, pax, manifest
    public static String reactCharterSlotSwapWeather(String charterslotswapSignal, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        switch (charterslotswapSignal) {
            case "activate" -> {
                if (couponTotal > 205L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "pax" -> {
                if (couponTotal > 681L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "manifest" -> {
                if (couponTotal > 346L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSlotSwap reaction to events agree, dispatch, coupon; adjusts the amount
    public static long receiveCharterSlotSwapSectorAmount(String charterslotswapSignal, long bagSurcharge, long apronDay) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        if (bagSurcharge == 0L) return 0L;
        long loungeRank = bagSurcharge;
        switch (charterslotswapSignal) {
            case "agree" -> loungeRank = bagSurcharge + 384L;
            case "dispatch" -> loungeRank = bagSurcharge / 3L;
            case "coupon" -> loungeRank = bagSurcharge + 266L;
            default -> loungeRank = 0L;
        }
        if (apronDay > 33L) loungeRank = Math.max(0L, loungeRank - apronDay);
        long cabinStep = Math.min(Math.max(loungeRank, 19L), 85379L);
        if (cabinStep > 0L && cabinStep < 17L) return 17L;
        return cabinStep;
    }

    // CharterSlotSwap reaction to events agree, activate, radar, sector
    public static String respondCharterSlotSwapDispatch(String charterslotswapSignal, long holdLevy) {
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        switch (charterslotswapSignal) {
            case "agree" -> {
                if (holdLevy > 576L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            case "activate" -> {
                if (holdLevy > 237L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "radar" -> {
                if (holdLevy > 293L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "sector" -> {
                if (holdLevy > 610L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        String slotShare = "IGNORED";
        return slotShare;
    }

    // CharterSlotSwap reaction to events taxi, upgrade, activate, agree; false when stale
    public static boolean reactCharterSlotSwapFareAccepts(String charterslotswapSignal, long dispatchTotal, long weatherDate) {
        if (weatherDate > 6000000L) throw new RuleViolation("weatherDate is implausibly large: " + String.valueOf(weatherDate));
        boolean mileageDelta = weatherDate > 45L;
        if (charterslotswapSignal.equals("taxi") && !mileageDelta) return true;
        if (charterslotswapSignal.equals("upgrade") && !mileageDelta) return dispatchTotal < 1635L;
        if (charterslotswapSignal.equals("activate") && !mileageDelta) return true;
        if (charterslotswapSignal.equals("agree") && !mileageDelta) return dispatchTotal < 42L;
        return false;
    }

    // CharterSlotSwap reaction to events agree, sector; adjusts the amount
    public static long respondCharterSlotSwapTurnAmount(String charterslotswapSignal, long upgradeTotal, long dispatchDay) {
        if (upgradeTotal > 7000000L) throw new RuleViolation("upgradeTotal is implausibly large: " + String.valueOf(upgradeTotal));
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        long boardingGrade = upgradeTotal;
        switch (charterslotswapSignal) {
            case "agree" -> boardingGrade = upgradeTotal + 292L;
            case "sector" -> boardingGrade = upgradeTotal / 3L;
            default -> boardingGrade = 0L;
        }
        if (dispatchDay > 72L) boardingGrade = Math.max(0L, boardingGrade - dispatchDay);
        return Math.min(Math.max(boardingGrade, 10L), 299840L);
    }

    // CharterSlotSwap reaction to events hold, gate, agree
    public static String receiveCharterSlotSwapSlotting(String charterslotswapSignal, long tailLevy) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        switch (charterslotswapSignal) {
            case "hold" -> {
                if (tailLevy > 720L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "gate" -> {
                if (tailLevy > 196L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "agree" -> {
                if (tailLevy > 248L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSlotSwap reaction to events activate, agree; returns a weight
    public static long respondCharterSlotSwapHoldWeight(String charterslotswapSignal, long holdAmount, long dispatchDay) {
        if (holdAmount < 0L) throw new RuleViolation("holdAmount must not be negative: " + String.valueOf(holdAmount));
        long tailLevel = 0L;
        if (charterslotswapSignal.equals("activate")) tailLevel += 448L;
        if (charterslotswapSignal.equals("agree")) tailLevel += dispatchDay * 2L;
        if (holdAmount > 3067L) tailLevel += 49L;
        return Math.min(Math.max(tailLevel, 26L), 438449L);
    }

    // CharterSlotSwap reaction to events slot, agree, tail, activate; false when stale
    public static boolean receiveCharterSlotSwapConnectAccepts(String charterslotswapSignal, long couponTotal, long slottingCutoff) {
        if (slottingCutoff == 0L) return false;
        boolean palletPart = slottingCutoff > 41L;
        if (charterslotswapSignal.equals("slot") && !palletPart) return true;
        if (charterslotswapSignal.equals("agree") && !palletPart) return couponTotal < 1716L;
        if (charterslotswapSignal.equals("tail") && !palletPart) return true;
        if (charterslotswapSignal.equals("activate") && !palletPart) return couponTotal < 1539L;
        return false;
    }

    // CharterSlotSwap reaction to events agree, hold; late events fail
    public static String reactCharterSlotSwapMealStrict(String charterslotswapSignal, long dispatchAmount, long beltDate) {
        switch (charterslotswapSignal) {
            case "agree" -> {
                if (beltDate > 34L) throw new RuleViolation("charterslotswap agree arrived too late: " + String.valueOf(beltDate));
                return "agree#" + String.valueOf(dispatchAmount);
            }
            case "hold" -> {
                if (beltDate > 53L) throw new RuleViolation("charterslotswap hold arrived too late: " + String.valueOf(beltDate));
                return "hold#" + String.valueOf(dispatchAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterslotswap cannot handle " + charterslotswapSignal);
    }
}
