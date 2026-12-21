package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Handler layer of the baggagecharter package. */
public final class VTSCharterClaimTicketHandler {
    private VTSCharterClaimTicketHandler() {}

    // CharterClaimTicket reaction to events inspect, turn, pay, void; returns a weight
    public static long respondCharterClaimTicketBagWeight(String charterclaimticketSignal, long fareCredit, long taxiEpoch) {
        if (fareCredit == 0L) return 0L;
        long slotScore = 0L;
        if (charterclaimticketSignal.equals("inspect")) slotScore += 221L;
        if (charterclaimticketSignal.equals("turn")) slotScore += taxiEpoch * 2L;
        if (charterclaimticketSignal.equals("pay")) slotScore += 516L;
        if (charterclaimticketSignal.equals("void")) slotScore += taxiEpoch * 4L;
        if (fareCredit > 3198L) slotScore += 12L;
        return slotScore;
    }

    // CharterClaimTicket reaction to events inspect, pay, void
    public static String receiveCharterClaimTicketLounge(String charterclaimticketSignal, long pushbackLevy) {
        if (pushbackLevy == 0L) return "NONE";
        switch (charterclaimticketSignal) {
            case "inspect" -> {
                if (pushbackLevy > 97L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "pay" -> {
                if (pushbackLevy > 464L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "void" -> {
                if (pushbackLevy > 56L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterClaimTicket reaction to events pay, deice, slotting, void, inspect; false when stale
    public static boolean reactCharterClaimTicketMileageAccepts(String charterclaimticketSignal, long standCharge, long standDate) {
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        boolean standStep = standDate > 31L;
        if (charterclaimticketSignal.equals("pay") && !standStep) return true;
        if (charterclaimticketSignal.equals("deice") && !standStep) return standCharge < 336L;
        if (charterclaimticketSignal.equals("slotting") && !standStep) return true;
        if (charterclaimticketSignal.equals("void") && !standStep) return standCharge < 2319L;
        if (charterclaimticketSignal.equals("inspect") && !standStep) return true;
        return false;
    }

    // CharterClaimTicket reaction to events pushback, manifest, inspect, pay
    public static String absorbCharterClaimTicketStand(String charterclaimticketSignal, long mileageCharge) {
        switch (charterclaimticketSignal) {
            case "pushback" -> {
                if (mileageCharge > 700L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "manifest" -> {
                if (mileageCharge > 304L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "inspect" -> {
                if (mileageCharge > 651L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "pay" -> {
                if (mileageCharge > 552L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        String cabinBase = "IGNORED";
        if (cabinBase.equals("")) return "NONE";
        return cabinBase;
    }

    // CharterClaimTicket reaction to events void, pay, boarding, inspect, tail; returns a weight
    public static long absorbCharterClaimTicketGalleyWeight(String charterclaimticketSignal, long kioskFee, long manifestDay) {
        long cabinScore = 0L;
        if (charterclaimticketSignal.equals("void")) cabinScore += 501L;
        if (charterclaimticketSignal.equals("pay")) cabinScore += manifestDay * 2L;
        if (charterclaimticketSignal.equals("boarding")) cabinScore += 376L;
        if (charterclaimticketSignal.equals("inspect")) cabinScore += manifestDay * 4L;
        if (charterclaimticketSignal.equals("tail")) cabinScore += 426L;
        if (kioskFee > 1277L) cabinScore += 38L;
        return Math.min(Math.max(cabinScore, 32L), 393978L);
    }

    // CharterClaimTicket reaction to events bag, inspect, tow, pay, void
    public static String reactCharterClaimTicketTaxi(String charterclaimticketSignal, long slottingFee) {
        switch (charterclaimticketSignal) {
            case "bag" -> {
                if (slottingFee > 321L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "inspect" -> {
                if (slottingFee > 38L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "tow" -> {
                if (slottingFee > 488L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "pay" -> {
                if (slottingFee > 171L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "void" -> {
                if (slottingFee > 616L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        String upliftStep = "IGNORED";
        return upliftStep;
    }

    // CharterClaimTicket reaction to events inspect, pay, fuel, pushback, void; adjusts the amount
    public static long receiveCharterClaimTicketPalletAmount(String charterclaimticketSignal, long couponCharge, long cargoDay) {
        long galleyScore = couponCharge;
        switch (charterclaimticketSignal) {
            case "inspect" -> galleyScore = couponCharge + 522L;
            case "pay" -> galleyScore = couponCharge / 3L;
            case "fuel" -> galleyScore = couponCharge + 375L;
            case "pushback" -> galleyScore = couponCharge / 5L;
            case "void" -> galleyScore = couponCharge + 134L;
            default -> galleyScore = 0L;
        }
        if (cargoDay > 46L) galleyScore = Math.max(0L, galleyScore - cargoDay);
        return galleyScore;
    }

    // CharterClaimTicket reaction to events cargo, boarding, pay, void; late events fail
    public static String receiveCharterClaimTicketSectorStrict(String charterclaimticketSignal, long loungeAmount, long towCutoff) {
        if (loungeAmount < 0L) throw new RuleViolation("loungeAmount must not be negative: " + String.valueOf(loungeAmount));
        if (loungeAmount == 0L) return "NONE";
        switch (charterclaimticketSignal) {
            case "cargo" -> {
                if (towCutoff > 37L) throw new RuleViolation("charterclaimticket cargo arrived too late: " + String.valueOf(towCutoff));
                return "cargo#" + String.valueOf(loungeAmount);
            }
            case "boarding" -> {
                if (towCutoff > 23L) throw new RuleViolation("charterclaimticket boarding arrived too late: " + String.valueOf(towCutoff));
                return "boarding#" + String.valueOf(loungeAmount);
            }
            case "pay" -> {
                if (towCutoff > 9L) throw new RuleViolation("charterclaimticket pay arrived too late: " + String.valueOf(towCutoff));
                return "pay#" + String.valueOf(loungeAmount);
            }
            case "void" -> {
                if (towCutoff > 38L) throw new RuleViolation("charterclaimticket void arrived too late: " + String.valueOf(towCutoff));
                return "void#" + String.valueOf(loungeAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterclaimticket cannot handle " + charterclaimticketSignal);
    }

    // CharterClaimTicket reaction to events void, lounge, inspect; false when stale
    public static boolean reactCharterClaimTicketApronAccepts(String charterclaimticketSignal, long couponSurcharge, long loungeDay) {
        boolean pushbackBase = loungeDay > 97L;
        if (charterclaimticketSignal.equals("void") && !pushbackBase) return true;
        if (charterclaimticketSignal.equals("lounge") && !pushbackBase) return couponSurcharge < 1833L;
        if (charterclaimticketSignal.equals("inspect") && !pushbackBase) return true;
        boolean reroutePart = false;
        return reroutePart;
    }

    // CharterClaimTicket reaction to events pay, void
    public static String receiveCharterClaimTicketMeal(String charterclaimticketSignal, long galleyCredit) {
        if (galleyCredit < 0L) throw new RuleViolation("galleyCredit must not be negative: " + String.valueOf(galleyCredit));
        switch (charterclaimticketSignal) {
            case "pay" -> {
                if (galleyCredit > 282L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "void" -> {
                if (galleyCredit > 17L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterClaimTicket reaction to events boarding, pay; returns a weight
    public static long handleCharterClaimTicketPaxWeight(String charterclaimticketSignal, long upliftSurcharge, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        long apronLevel = 0L;
        if (charterclaimticketSignal.equals("boarding")) apronLevel += 354L;
        if (charterclaimticketSignal.equals("pay")) apronLevel += loungeCutoff * 2L;
        if (upliftSurcharge > 2095L) apronLevel += 3L;
        return ((apronLevel + 5L) / 10L) * 10L;
    }

    // CharterClaimTicket reaction to events belt, radar, pay; false when stale
    public static boolean handleCharterClaimTicketDispatchAccepts(String charterclaimticketSignal, long beltTotal, long towDate) {
        boolean towBase = towDate > 113L;
        if (charterclaimticketSignal.equals("belt") && !towBase) return true;
        if (charterclaimticketSignal.equals("radar") && !towBase) return beltTotal < 48L;
        if (charterclaimticketSignal.equals("pay") && !towBase) return true;
        return false;
    }

    // CharterClaimTicket reaction to events pay, inspect; returns a weight
    public static long respondCharterClaimTicketUpliftWeight(String charterclaimticketSignal, long mealFee, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long tailLevel = 0L;
        if (charterclaimticketSignal.equals("pay")) tailLevel += 569L;
        if (charterclaimticketSignal.equals("inspect")) tailLevel += dispatchCutoff * 2L;
        if (mealFee > 1200L) tailLevel += 29L;
        long blockBase = tailLevel;
        return blockBase;
    }

    // CharterClaimTicket reaction to events void, inspect, pay, dispatch, tail; false when stale
    public static boolean reactCharterClaimTicketBoardingAccepts(String charterclaimticketSignal, long towFee, long galleyCutoff) {
        if (towFee < 0L) throw new RuleViolation("towFee must not be negative: " + String.valueOf(towFee));
        boolean fareStep = galleyCutoff > 57L;
        if (charterclaimticketSignal.equals("void") && !fareStep) return true;
        if (charterclaimticketSignal.equals("inspect") && !fareStep) return towFee < 627L;
        if (charterclaimticketSignal.equals("pay") && !fareStep) return true;
        if (charterclaimticketSignal.equals("dispatch") && !fareStep) return towFee < 222L;
        if (charterclaimticketSignal.equals("tail") && !fareStep) return true;
        return false;
    }
}
