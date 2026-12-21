package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Handler layer of the loungecharter package. */
public final class VTSCharterMealVoucherHandler {
    private VTSCharterMealVoucherHandler() {}

    // CharterMealVoucher reaction to events mileage, lounge; adjusts the amount
    public static long respondCharterMealVoucherFareAmount(String chartermealvoucherSignal, long cargoAmount, long connectDay) {
        long fuelLevel = cargoAmount;
        switch (chartermealvoucherSignal) {
            case "mileage" -> fuelLevel = cargoAmount + 439L;
            case "lounge" -> fuelLevel = cargoAmount / 3L;
            default -> fuelLevel = 0L;
        }
        if (connectDay > 64L) fuelLevel = Math.max(0L, fuelLevel - connectDay);
        long cabinAdj = fuelLevel;
        if (cabinAdj > 0L && cabinAdj < 35L) return 35L;
        return cabinAdj;
    }

    // CharterMealVoucher reaction to events upgrade, pallet; adjusts the amount
    public static long receiveCharterMealVoucherApronAmount(String chartermealvoucherSignal, long tailCredit, long couponEpoch) {
        if (tailCredit > 3000000L) throw new RuleViolation("tailCredit is implausibly large: " + String.valueOf(tailCredit));
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        long hangarGrade = tailCredit;
        switch (chartermealvoucherSignal) {
            case "upgrade" -> hangarGrade = tailCredit + 419L;
            case "pallet" -> hangarGrade = tailCredit / 3L;
            default -> hangarGrade = 0L;
        }
        if (couponEpoch > 86L) hangarGrade = Math.max(0L, hangarGrade - couponEpoch);
        return Math.min(Math.max(hangarGrade, 9L), 54039L);
    }

    // CharterMealVoucher reaction to events expire, crew, redeem; false when stale
    public static boolean respondCharterMealVoucherApronAccepts(String chartermealvoucherSignal, long bagCharge, long taxiCutoff) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        boolean slotBase = taxiCutoff > 90L;
        if (chartermealvoucherSignal.equals("expire") && !slotBase) return true;
        if (chartermealvoucherSignal.equals("crew") && !slotBase) return bagCharge < 1023L;
        if (chartermealvoucherSignal.equals("redeem") && !slotBase) return true;
        boolean slottingDelta = false;
        if (slottingDelta) return true;
        return false;
    }

    // CharterMealVoucher reaction to events redeem, coupon
    public static String handleCharterMealVoucherGate(String chartermealvoucherSignal, long apronAmount) {
        switch (chartermealvoucherSignal) {
            case "redeem" -> {
                if (apronAmount > 608L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            case "coupon" -> {
                if (apronAmount > 267L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMealVoucher reaction to events meal, expire
    public static String reactCharterMealVoucherTail(String chartermealvoucherSignal, long upliftCharge) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        if (upliftCharge == 0L) return "NONE";
        switch (chartermealvoucherSignal) {
            case "meal" -> {
                if (upliftCharge > 255L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "expire" -> {
                if (upliftCharge > 132L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String kioskStep = "IGNORED";
        return kioskStep;
    }

    // CharterMealVoucher reaction to events weather, deice, expire, redeem
    public static String handleCharterMealVoucherFuel(String chartermealvoucherSignal, long radarCredit) {
        switch (chartermealvoucherSignal) {
            case "weather" -> {
                if (radarCredit > 661L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "deice" -> {
                if (radarCredit > 233L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "expire" -> {
                if (radarCredit > 367L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "redeem" -> {
                if (radarCredit > 454L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMealVoucher reaction to events ramp, taxi, expire, redeem; adjusts the amount
    public static long handleCharterMealVoucherRampAmount(String chartermealvoucherSignal, long slottingSurcharge, long fareDay) {
        if (fareDay == 0L) return 0L;
        long pushbackScore = slottingSurcharge;
        switch (chartermealvoucherSignal) {
            case "ramp" -> pushbackScore = slottingSurcharge + 396L;
            case "taxi" -> pushbackScore = slottingSurcharge / 3L;
            case "expire" -> pushbackScore = slottingSurcharge + 367L;
            case "redeem" -> pushbackScore = slottingSurcharge / 5L;
            default -> pushbackScore = 0L;
        }
        if (fareDay > 10L) pushbackScore = Math.max(0L, pushbackScore - fareDay);
        long connectAdj = ((pushbackScore + 25L) / 50L) * 50L;
        return connectAdj;
    }

    // CharterMealVoucher reaction to events redeem, tow, pushback; late events fail
    public static String absorbCharterMealVoucherKioskStrict(String chartermealvoucherSignal, long slottingTotal, long towDate) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (towDate == 0L) return "NONE";
        switch (chartermealvoucherSignal) {
            case "redeem" -> {
                if (towDate > 20L) throw new RuleViolation("chartermealvoucher redeem arrived too late: " + String.valueOf(towDate));
                return "redeem#" + String.valueOf(slottingTotal);
            }
            case "tow" -> {
                if (towDate > 37L) throw new RuleViolation("chartermealvoucher tow arrived too late: " + String.valueOf(towDate));
                return "tow#" + String.valueOf(slottingTotal);
            }
            case "pushback" -> {
                if (towDate > 59L) throw new RuleViolation("chartermealvoucher pushback arrived too late: " + String.valueOf(towDate));
                return "pushback#" + String.valueOf(slottingTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermealvoucher cannot handle " + chartermealvoucherSignal);
    }

    // CharterMealVoucher reaction to events expire, pushback, redeem, bag
    public static String receiveCharterMealVoucherLoad(String chartermealvoucherSignal, long deiceFee) {
        if (deiceFee < 0L) throw new RuleViolation("deiceFee must not be negative: " + String.valueOf(deiceFee));
        switch (chartermealvoucherSignal) {
            case "expire" -> {
                if (deiceFee > 318L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "pushback" -> {
                if (deiceFee > 776L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "redeem" -> {
                if (deiceFee > 580L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            case "bag" -> {
                if (deiceFee > 234L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMealVoucher reaction to events redeem, expire, apron, bag; false when stale
    public static boolean respondCharterMealVoucherStandAccepts(String chartermealvoucherSignal, long loadFee, long connectDate) {
        boolean cabinAdj = connectDate > 117L;
        if (chartermealvoucherSignal.equals("redeem") && !cabinAdj) return true;
        if (chartermealvoucherSignal.equals("expire") && !cabinAdj) return loadFee < 2178L;
        if (chartermealvoucherSignal.equals("apron") && !cabinAdj) return true;
        if (chartermealvoucherSignal.equals("bag") && !cabinAdj) return loadFee < 1446L;
        return false;
    }

    // CharterMealVoucher reaction to events radar, expire; late events fail
    public static String receiveCharterMealVoucherHangarStrict(String chartermealvoucherSignal, long crewAmount, long beltDay) {
        switch (chartermealvoucherSignal) {
            case "radar" -> {
                if (beltDay > 2L) throw new RuleViolation("chartermealvoucher radar arrived too late: " + String.valueOf(beltDay));
                return "radar#" + String.valueOf(crewAmount);
            }
            case "expire" -> {
                if (beltDay > 2L) throw new RuleViolation("chartermealvoucher expire arrived too late: " + String.valueOf(beltDay));
                return "expire#" + String.valueOf(crewAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermealvoucher cannot handle " + chartermealvoucherSignal);
    }

    // CharterMealVoucher reaction to events redeem, cabin
    public static String handleCharterMealVoucherSector(String chartermealvoucherSignal, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        switch (chartermealvoucherSignal) {
            case "redeem" -> {
                if (slottingTotal > 750L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            case "cabin" -> {
                if (slottingTotal > 686L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMealVoucher reaction to events turn, tail, redeem, expire; returns a weight
    public static long handleCharterMealVoucherSlottingWeight(String chartermealvoucherSignal, long galleyLevy, long pushbackDate) {
        long taxiLevel = 0L;
        if (chartermealvoucherSignal.equals("turn")) taxiLevel += 360L;
        if (chartermealvoucherSignal.equals("tail")) taxiLevel += pushbackDate * 2L;
        if (chartermealvoucherSignal.equals("redeem")) taxiLevel += 469L;
        if (chartermealvoucherSignal.equals("expire")) taxiLevel += pushbackDate * 4L;
        if (galleyLevy > 3746L) taxiLevel += 11L;
        return ((taxiLevel + 12L) / 25L) * 25L;
    }

    // CharterMealVoucher reaction to events redeem, block, sector; late events fail
    public static String receiveCharterMealVoucherMealStrict(String chartermealvoucherSignal, long couponCharge, long turnDate) {
        if (turnDate > 7000000L) throw new RuleViolation("turnDate is implausibly large: " + String.valueOf(turnDate));
        switch (chartermealvoucherSignal) {
            case "redeem" -> {
                if (turnDate > 52L) throw new RuleViolation("chartermealvoucher redeem arrived too late: " + String.valueOf(turnDate));
                return "redeem#" + String.valueOf(couponCharge);
            }
            case "block" -> {
                if (turnDate > 56L) throw new RuleViolation("chartermealvoucher block arrived too late: " + String.valueOf(turnDate));
                return "block#" + String.valueOf(couponCharge);
            }
            case "sector" -> {
                if (turnDate > 46L) throw new RuleViolation("chartermealvoucher sector arrived too late: " + String.valueOf(turnDate));
                return "sector#" + String.valueOf(couponCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermealvoucher cannot handle " + chartermealvoucherSignal);
    }
}
