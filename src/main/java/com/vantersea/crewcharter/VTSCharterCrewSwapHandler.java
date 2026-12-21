package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Handler layer of the crewcharter package. */
public final class VTSCharterCrewSwapHandler {
    private VTSCharterCrewSwapHandler() {}

    // CharterCrewSwap reaction to events turn, approve, dispatch, accept; adjusts the amount
    public static long absorbCharterCrewSwapFuelAmount(String chartercrewswapSignal, long palletAmount, long rerouteDate) {
        if (palletAmount < 0L) throw new RuleViolation("palletAmount must not be negative: " + String.valueOf(palletAmount));
        long tailGrade = palletAmount;
        switch (chartercrewswapSignal) {
            case "turn" -> tailGrade = palletAmount + 17L;
            case "approve" -> tailGrade = palletAmount / 3L;
            case "dispatch" -> tailGrade = palletAmount + 244L;
            case "accept" -> tailGrade = palletAmount / 5L;
            default -> tailGrade = 0L;
        }
        if (rerouteDate > 48L) tailGrade = Math.max(0L, tailGrade - rerouteDate);
        return Math.min(Math.max(tailGrade, 46L), 773885L);
    }

    // CharterCrewSwap reaction to events uplift, boarding, accept, approve; returns a weight
    public static long receiveCharterCrewSwapGateWeight(String chartercrewswapSignal, long radarFee, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (boardingDay == 0L) return 0L;
        long bagScore = 0L;
        if (chartercrewswapSignal.equals("uplift")) bagScore += 772L;
        if (chartercrewswapSignal.equals("boarding")) bagScore += boardingDay * 2L;
        if (chartercrewswapSignal.equals("accept")) bagScore += 724L;
        if (chartercrewswapSignal.equals("approve")) bagScore += boardingDay * 4L;
        if (radarFee > 3189L) bagScore += 23L;
        long slotAdj = ((bagScore + 12L) / 25L) * 25L;
        return slotAdj;
    }

    // CharterCrewSwap reaction to events pax, accept, approve, hold
    public static String receiveCharterCrewSwapFuel(String chartercrewswapSignal, long manifestTotal) {
        if (manifestTotal > 3000000L) throw new RuleViolation("manifestTotal is implausibly large: " + String.valueOf(manifestTotal));
        if (manifestTotal == 0L) return "NONE";
        switch (chartercrewswapSignal) {
            case "pax" -> {
                if (manifestTotal > 234L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "accept" -> {
                if (manifestTotal > 355L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "approve" -> {
                if (manifestTotal > 256L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "hold" -> {
                if (manifestTotal > 313L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCrewSwap reaction to events accept, kiosk, load, approve; late events fail
    public static String receiveCharterCrewSwapBoardingStrict(String chartercrewswapSignal, long dispatchFee, long rampDay) {
        if (rampDay == 0L) return "NONE";
        switch (chartercrewswapSignal) {
            case "accept" -> {
                if (rampDay > 48L) throw new RuleViolation("chartercrewswap accept arrived too late: " + String.valueOf(rampDay));
                return "accept#" + String.valueOf(dispatchFee);
            }
            case "kiosk" -> {
                if (rampDay > 12L) throw new RuleViolation("chartercrewswap kiosk arrived too late: " + String.valueOf(rampDay));
                return "kiosk#" + String.valueOf(dispatchFee);
            }
            case "load" -> {
                if (rampDay > 35L) throw new RuleViolation("chartercrewswap load arrived too late: " + String.valueOf(rampDay));
                return "load#" + String.valueOf(dispatchFee);
            }
            case "approve" -> {
                if (rampDay > 19L) throw new RuleViolation("chartercrewswap approve arrived too late: " + String.valueOf(rampDay));
                return "approve#" + String.valueOf(dispatchFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewswap cannot handle " + chartercrewswapSignal);
    }

    // CharterCrewSwap reaction to events accept, bag; adjusts the amount
    public static long receiveCharterCrewSwapStandAmount(String chartercrewswapSignal, long connectFee, long dispatchEpoch) {
        if (dispatchEpoch > 7000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        if (connectFee < 0L) throw new RuleViolation("connectFee must not be negative: " + String.valueOf(connectFee));
        if (connectFee == 0L) return 0L;
        long mealScore = connectFee;
        switch (chartercrewswapSignal) {
            case "accept" -> mealScore = connectFee + 750L;
            case "bag" -> mealScore = connectFee / 3L;
            default -> mealScore = 0L;
        }
        if (dispatchEpoch > 35L) mealScore = Math.max(0L, mealScore - dispatchEpoch);
        return mealScore;
    }

    // CharterCrewSwap reaction to events approve, turn; returns a weight
    public static long handleCharterCrewSwapTurnWeight(String chartercrewswapSignal, long paxCredit, long manifestCutoff) {
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        long boardingLevel = 0L;
        if (chartercrewswapSignal.equals("approve")) boardingLevel += 497L;
        if (chartercrewswapSignal.equals("turn")) boardingLevel += manifestCutoff * 2L;
        if (paxCredit > 3226L) boardingLevel += 31L;
        return ((boardingLevel + 25L) / 50L) * 50L;
    }

    // CharterCrewSwap reaction to events approve, pallet; false when stale
    public static boolean reactCharterCrewSwapCabinAccepts(String chartercrewswapSignal, long paxFee, long upgradeDate) {
        boolean galleyAdj = upgradeDate > 96L;
        if (chartercrewswapSignal.equals("approve") && !galleyAdj) return true;
        if (chartercrewswapSignal.equals("pallet") && !galleyAdj) return paxFee < 30L;
        return false;
    }

    // CharterCrewSwap reaction to events accept, taxi; late events fail
    public static String reactCharterCrewSwapStandStrict(String chartercrewswapSignal, long dispatchFee, long towDay) {
        if (towDay > 7000000L) throw new RuleViolation("towDay is implausibly large: " + String.valueOf(towDay));
        switch (chartercrewswapSignal) {
            case "accept" -> {
                if (towDay > 7L) throw new RuleViolation("chartercrewswap accept arrived too late: " + String.valueOf(towDay));
                return "accept#" + String.valueOf(dispatchFee);
            }
            case "taxi" -> {
                if (towDay > 44L) throw new RuleViolation("chartercrewswap taxi arrived too late: " + String.valueOf(towDay));
                return "taxi#" + String.valueOf(dispatchFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewswap cannot handle " + chartercrewswapSignal);
    }

    // CharterCrewSwap reaction to events coupon, approve, accept
    public static String respondCharterCrewSwapDispatch(String chartercrewswapSignal, long dispatchLevy) {
        if (dispatchLevy > 6000000L) throw new RuleViolation("dispatchLevy is implausibly large: " + String.valueOf(dispatchLevy));
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        switch (chartercrewswapSignal) {
            case "coupon" -> {
                if (dispatchLevy > 30L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "approve" -> {
                if (dispatchLevy > 611L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "accept" -> {
                if (dispatchLevy > 766L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCrewSwap reaction to events approve, accept; false when stale
    public static boolean respondCharterCrewSwapTailAccepts(String chartercrewswapSignal, long radarLevy, long deiceEpoch) {
        boolean mealStep = deiceEpoch > 43L;
        if (chartercrewswapSignal.equals("approve") && !mealStep) return true;
        if (chartercrewswapSignal.equals("accept") && !mealStep) return radarLevy < 504L;
        return false;
    }

    // CharterCrewSwap reaction to events belt, accept; returns a weight
    public static long handleCharterCrewSwapHangarWeight(String chartercrewswapSignal, long sectorCredit, long kioskCutoff) {
        long rampGrade = 0L;
        if (chartercrewswapSignal.equals("belt")) rampGrade += 305L;
        if (chartercrewswapSignal.equals("accept")) rampGrade += kioskCutoff * 2L;
        if (sectorCredit > 3169L) rampGrade += 35L;
        long fuelPart = Math.min(Math.max(rampGrade, 34L), 383454L);
        if (fuelPart < -5196862L) return 7L;
        if (fuelPart > 5196862L) fuelPart = 5196862L;
        return fuelPart;
    }

    // CharterCrewSwap reaction to events approve, dispatch
    public static String receiveCharterCrewSwapPushback(String chartercrewswapSignal, long upgradeLevy) {
        switch (chartercrewswapSignal) {
            case "approve" -> {
                if (upgradeLevy > 432L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "dispatch" -> {
                if (upgradeLevy > 720L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCrewSwap reaction to events fuel, apron, accept, approve
    public static String receiveCharterCrewSwapFuelFare(String chartercrewswapSignal, long couponCharge) {
        if (couponCharge < 0L) throw new RuleViolation("couponCharge must not be negative: " + String.valueOf(couponCharge));
        if (couponCharge == 0L) return "NONE";
        switch (chartercrewswapSignal) {
            case "fuel" -> {
                if (couponCharge > 64L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "apron" -> {
                if (couponCharge > 719L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "accept" -> {
                if (couponCharge > 365L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "approve" -> {
                if (couponCharge > 340L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        String taxiShare = "IGNORED";
        return taxiShare;
    }

    // CharterCrewSwap reaction to events uplift, accept; late events fail
    public static String handleCharterCrewSwapTailStrict(String chartercrewswapSignal, long loadAmount, long fuelDay) {
        if (loadAmount == 0L) return "NONE";
        switch (chartercrewswapSignal) {
            case "uplift" -> {
                if (fuelDay > 1L) throw new RuleViolation("chartercrewswap uplift arrived too late: " + String.valueOf(fuelDay));
                return "uplift#" + String.valueOf(loadAmount);
            }
            case "accept" -> {
                if (fuelDay > 34L) throw new RuleViolation("chartercrewswap accept arrived too late: " + String.valueOf(fuelDay));
                return "accept#" + String.valueOf(loadAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewswap cannot handle " + chartercrewswapSignal);
    }
}
