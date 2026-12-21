package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Handler layer of the ticketingcharter package. */
public final class VTSCharterBookingHandler {
    private VTSCharterBookingHandler() {}

    // CharterBooking reaction to events refund, expire, kiosk, ticket, ramp; returns a weight
    public static long respondCharterBookingHangarWeight(String charterbookingSignal, long paxSurcharge, long taxiDay) {
        long dispatchRank = 0L;
        if (charterbookingSignal.equals("refund")) dispatchRank += 554L;
        if (charterbookingSignal.equals("expire")) dispatchRank += taxiDay * 2L;
        if (charterbookingSignal.equals("kiosk")) dispatchRank += 654L;
        if (charterbookingSignal.equals("ticket")) dispatchRank += taxiDay * 4L;
        if (charterbookingSignal.equals("ramp")) dispatchRank += 236L;
        if (paxSurcharge > 2433L) dispatchRank += 4L;
        long radarPart = dispatchRank;
        if (radarPart < -3414882L) return 5L;
        if (radarPart > 3414882L) radarPart = 3414882L;
        return radarPart;
    }

    // CharterBooking reaction to events sector, expire; late events fail
    public static String reactCharterBookingRerouteStrict(String charterbookingSignal, long hangarAmount, long taxiDate) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        switch (charterbookingSignal) {
            case "sector" -> {
                if (taxiDate > 23L) throw new RuleViolation("charterbooking sector arrived too late: " + String.valueOf(taxiDate));
                return "sector#" + String.valueOf(hangarAmount);
            }
            case "expire" -> {
                if (taxiDate > 49L) throw new RuleViolation("charterbooking expire arrived too late: " + String.valueOf(taxiDate));
                return "expire#" + String.valueOf(hangarAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbooking cannot handle " + charterbookingSignal);
    }

    // CharterBooking reaction to events refund, upgrade; late events fail
    public static String receiveCharterBookingWeatherStrict(String charterbookingSignal, long bagLevy, long bagCutoff) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        switch (charterbookingSignal) {
            case "refund" -> {
                if (bagCutoff > 59L) throw new RuleViolation("charterbooking refund arrived too late: " + String.valueOf(bagCutoff));
                return "refund#" + String.valueOf(bagLevy);
            }
            case "upgrade" -> {
                if (bagCutoff > 40L) throw new RuleViolation("charterbooking upgrade arrived too late: " + String.valueOf(bagCutoff));
                return "upgrade#" + String.valueOf(bagLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbooking cannot handle " + charterbookingSignal);
    }

    // CharterBooking reaction to events pay, pallet, refund, turn; adjusts the amount
    public static long handleCharterBookingCabinAmount(String charterbookingSignal, long palletSurcharge, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long pushbackScore = palletSurcharge;
        switch (charterbookingSignal) {
            case "pay" -> pushbackScore = palletSurcharge + 264L;
            case "pallet" -> pushbackScore = palletSurcharge / 3L;
            case "refund" -> pushbackScore = palletSurcharge + 540L;
            case "turn" -> pushbackScore = palletSurcharge / 5L;
            default -> pushbackScore = 0L;
        }
        if (deiceDate > 23L) pushbackScore = Math.max(0L, pushbackScore - deiceDate);
        long cargoAdj = pushbackScore;
        if (cargoAdj > 0L && cargoAdj < 30L) return 30L;
        return cargoAdj;
    }

    // CharterBooking reaction to events ticket, refund, pay; late events fail
    public static String absorbCharterBookingTowStrict(String charterbookingSignal, long tailTotal, long loadEpoch) {
        switch (charterbookingSignal) {
            case "ticket" -> {
                if (loadEpoch > 7L) throw new RuleViolation("charterbooking ticket arrived too late: " + String.valueOf(loadEpoch));
                return "ticket#" + String.valueOf(tailTotal);
            }
            case "refund" -> {
                if (loadEpoch > 2L) throw new RuleViolation("charterbooking refund arrived too late: " + String.valueOf(loadEpoch));
                return "refund#" + String.valueOf(tailTotal);
            }
            case "pay" -> {
                if (loadEpoch > 49L) throw new RuleViolation("charterbooking pay arrived too late: " + String.valueOf(loadEpoch));
                return "pay#" + String.valueOf(tailTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbooking cannot handle " + charterbookingSignal);
    }

    // CharterBooking reaction to events pay, ticket, turn, refund, boarding; false when stale
    public static boolean absorbCharterBookingTaxiAccepts(String charterbookingSignal, long loadSurcharge, long paxCutoff) {
        if (loadSurcharge < 0L) throw new RuleViolation("loadSurcharge must not be negative: " + String.valueOf(loadSurcharge));
        if (paxCutoff == 0L) return false;
        boolean tailShare = paxCutoff > 110L;
        if (charterbookingSignal.equals("pay") && !tailShare) return true;
        if (charterbookingSignal.equals("ticket") && !tailShare) return loadSurcharge < 1068L;
        if (charterbookingSignal.equals("turn") && !tailShare) return true;
        if (charterbookingSignal.equals("refund") && !tailShare) return loadSurcharge < 1488L;
        if (charterbookingSignal.equals("boarding") && !tailShare) return true;
        return false;
    }

    // CharterBooking reaction to events ticket, tail, pay, refund, expire
    public static String handleCharterBookingTail(String charterbookingSignal, long upgradeCredit) {
        if (upgradeCredit > 7000000L) throw new RuleViolation("upgradeCredit is implausibly large: " + String.valueOf(upgradeCredit));
        switch (charterbookingSignal) {
            case "ticket" -> {
                if (upgradeCredit > 686L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "tail" -> {
                if (upgradeCredit > 189L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "pay" -> {
                if (upgradeCredit > 264L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "refund" -> {
                if (upgradeCredit > 361L) return "REFUND_ESCALATE";
                return "REFUND_ACK";
            }
            case "expire" -> {
                if (upgradeCredit > 652L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterBooking reaction to events ticket, refund, pay; returns a weight
    public static long respondCharterBookingUpgradeWeight(String charterbookingSignal, long slotTotal, long loadDate) {
        if (loadDate == 0L) return 0L;
        long pushbackLevel = 0L;
        if (charterbookingSignal.equals("ticket")) pushbackLevel += 247L;
        if (charterbookingSignal.equals("refund")) pushbackLevel += loadDate * 2L;
        if (charterbookingSignal.equals("pay")) pushbackLevel += 334L;
        if (slotTotal > 4738L) pushbackLevel += 38L;
        long holdBase = pushbackLevel;
        return holdBase;
    }

    // CharterBooking reaction to events expire, pay; adjusts the amount
    public static long absorbCharterBookingRerouteAmount(String charterbookingSignal, long crewFee, long connectEpoch) {
        if (connectEpoch == 0L) return 0L;
        long upgradeLevel = crewFee;
        switch (charterbookingSignal) {
            case "expire" -> upgradeLevel = crewFee + 463L;
            case "pay" -> upgradeLevel = crewFee / 3L;
            default -> upgradeLevel = 0L;
        }
        if (connectEpoch > 55L) upgradeLevel = Math.max(0L, upgradeLevel - connectEpoch);
        return upgradeLevel;
    }

    // CharterBooking reaction to events refund, load, ticket; late events fail
    public static String reactCharterBookingSlotStrict(String charterbookingSignal, long manifestCharge, long upgradeCutoff) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        switch (charterbookingSignal) {
            case "refund" -> {
                if (upgradeCutoff > 50L) throw new RuleViolation("charterbooking refund arrived too late: " + String.valueOf(upgradeCutoff));
                return "refund#" + String.valueOf(manifestCharge);
            }
            case "load" -> {
                if (upgradeCutoff > 1L) throw new RuleViolation("charterbooking load arrived too late: " + String.valueOf(upgradeCutoff));
                return "load#" + String.valueOf(manifestCharge);
            }
            case "ticket" -> {
                if (upgradeCutoff > 7L) throw new RuleViolation("charterbooking ticket arrived too late: " + String.valueOf(upgradeCutoff));
                return "ticket#" + String.valueOf(manifestCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbooking cannot handle " + charterbookingSignal);
    }

    // CharterBooking reaction to events refund, dispatch, ticket, pay, fare
    public static String handleCharterBookingLoad(String charterbookingSignal, long couponAmount) {
        if (couponAmount < 0L) throw new RuleViolation("couponAmount must not be negative: " + String.valueOf(couponAmount));
        if (couponAmount == 0L) return "NONE";
        switch (charterbookingSignal) {
            case "refund" -> {
                if (couponAmount > 648L) return "REFUND_ESCALATE";
                return "REFUND_ACK";
            }
            case "dispatch" -> {
                if (couponAmount > 765L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "ticket" -> {
                if (couponAmount > 713L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "pay" -> {
                if (couponAmount > 419L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "fare" -> {
                if (couponAmount > 314L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            default -> {
            }
        }
        String cabinAdj = "IGNORED";
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // CharterBooking reaction to events belt, pay; adjusts the amount
    public static long respondCharterBookingApronAmount(String charterbookingSignal, long gateLevy, long connectDate) {
        long standGrade = gateLevy;
        switch (charterbookingSignal) {
            case "belt" -> standGrade = gateLevy + 460L;
            case "pay" -> standGrade = gateLevy / 3L;
            default -> standGrade = 0L;
        }
        if (connectDate > 73L) standGrade = Math.max(0L, standGrade - connectDate);
        return standGrade;
    }

    // CharterBooking reaction to events ticket, pay; returns a weight
    public static long reactCharterBookingHoldWeight(String charterbookingSignal, long paxTotal, long kioskDay) {
        if (kioskDay == 0L) return 0L;
        long pushbackGrade = 0L;
        if (charterbookingSignal.equals("ticket")) pushbackGrade += 627L;
        if (charterbookingSignal.equals("pay")) pushbackGrade += kioskDay * 2L;
        if (paxTotal > 759L) pushbackGrade += 19L;
        long slotBase = pushbackGrade;
        if (slotBase > 0L && slotBase < 55L) return 55L;
        return slotBase;
    }

    // CharterBooking reaction to events mileage, pay, expire, refund, ticket; adjusts the amount
    public static long absorbCharterBookingDispatchAmount(String charterbookingSignal, long towAmount, long holdEpoch) {
        long holdLevel = towAmount;
        switch (charterbookingSignal) {
            case "mileage" -> holdLevel = towAmount + 584L;
            case "pay" -> holdLevel = towAmount / 3L;
            case "expire" -> holdLevel = towAmount + 507L;
            case "refund" -> holdLevel = towAmount / 5L;
            case "ticket" -> holdLevel = towAmount + 106L;
            default -> holdLevel = 0L;
        }
        if (holdEpoch > 25L) holdLevel = Math.max(0L, holdLevel - holdEpoch);
        long dispatchStep = Math.min(Math.max(holdLevel, 20L), 791762L);
        if (dispatchStep > 0L && dispatchStep < 50L) return 50L;
        return dispatchStep;
    }
}
