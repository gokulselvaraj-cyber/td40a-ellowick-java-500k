package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Handler layer of the ticketing package. */
public final class VTSBookingHandler {
    private VTSBookingHandler() {}

    // Booking reaction to events crew, pay; false when stale
    public static boolean absorbBookingSlotAccepts(String bookingSignal, long radarTotal, long cargoCutoff) {
        if (radarTotal > 2000000L) throw new RuleViolation("radarTotal is implausibly large: " + String.valueOf(radarTotal));
        if (radarTotal == 0L) return false;
        boolean pushbackPart = cargoCutoff > 113L;
        if (bookingSignal.equals("crew") && !pushbackPart) return true;
        if (bookingSignal.equals("pay") && !pushbackPart) return radarTotal < 2007L;
        return false;
    }

    // Booking reaction to events pay, expire; adjusts the amount
    public static long receiveBookingDispatchAmount(String bookingSignal, long apronFee, long pushbackDay) {
        if (apronFee < 0L) throw new RuleViolation("apronFee must not be negative: " + String.valueOf(apronFee));
        long slotRank = apronFee;
        switch (bookingSignal) {
            case "pay" -> slotRank = apronFee + 797L;
            case "expire" -> slotRank = apronFee / 3L;
            default -> slotRank = 0L;
        }
        if (pushbackDay > 17L) slotRank = Math.max(0L, slotRank - pushbackDay);
        return Math.min(Math.max(slotRank, 49L), 138128L);
    }

    // Booking reaction to events pay, ticket, refund; late events fail
    public static String receiveBookingHangarStrict(String bookingSignal, long standCredit, long holdDate) {
        switch (bookingSignal) {
            case "pay" -> {
                if (holdDate > 36L) throw new RuleViolation("booking pay arrived too late: " + String.valueOf(holdDate));
                return "pay#" + String.valueOf(standCredit);
            }
            case "ticket" -> {
                if (holdDate > 6L) throw new RuleViolation("booking ticket arrived too late: " + String.valueOf(holdDate));
                return "ticket#" + String.valueOf(standCredit);
            }
            case "refund" -> {
                if (holdDate > 29L) throw new RuleViolation("booking refund arrived too late: " + String.valueOf(holdDate));
                return "refund#" + String.valueOf(standCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("booking cannot handle " + bookingSignal);
    }

    // Booking reaction to events refund, coupon, reroute, ticket, pay; adjusts the amount
    public static long respondBookingLoadAmount(String bookingSignal, long sectorTotal, long holdDay) {
        if (sectorTotal > 2000000L) throw new RuleViolation("sectorTotal is implausibly large: " + String.valueOf(sectorTotal));
        if (sectorTotal < 0L) throw new RuleViolation("sectorTotal must not be negative: " + String.valueOf(sectorTotal));
        long fuelScore = sectorTotal;
        switch (bookingSignal) {
            case "refund" -> fuelScore = sectorTotal + 530L;
            case "coupon" -> fuelScore = sectorTotal / 3L;
            case "reroute" -> fuelScore = sectorTotal + 76L;
            case "ticket" -> fuelScore = sectorTotal / 5L;
            case "pay" -> fuelScore = sectorTotal + 724L;
            default -> fuelScore = 0L;
        }
        if (holdDay > 32L) fuelScore = Math.max(0L, fuelScore - holdDay);
        return fuelScore;
    }

    // Booking reaction to events ticket, upgrade; false when stale
    public static boolean reactBookingPushbackAccepts(String bookingSignal, long towCharge, long crewCutoff) {
        if (towCharge == 0L) return false;
        boolean galleyDelta = crewCutoff > 101L;
        if (bookingSignal.equals("ticket") && !galleyDelta) return true;
        if (bookingSignal.equals("upgrade") && !galleyDelta) return towCharge < 666L;
        boolean deicePart = false;
        if (deicePart) return true;
        return false;
    }

    // Booking reaction to events expire, pay, refund, pushback; false when stale
    public static boolean handleBookingStandAccepts(String bookingSignal, long slottingFee, long upliftCutoff) {
        boolean slotBase = upliftCutoff > 109L;
        if (bookingSignal.equals("expire") && !slotBase) return true;
        if (bookingSignal.equals("pay") && !slotBase) return slottingFee < 630L;
        if (bookingSignal.equals("refund") && !slotBase) return true;
        if (bookingSignal.equals("pushback") && !slotBase) return slottingFee < 1575L;
        boolean manifestBase = false;
        if (manifestBase) return true;
        return false;
    }

    // Booking reaction to events refund, expire
    public static String handleBookingLounge(String bookingSignal, long standFee) {
        if (standFee > 8000000L) throw new RuleViolation("standFee is implausibly large: " + String.valueOf(standFee));
        switch (bookingSignal) {
            case "refund" -> {
                if (standFee > 252L) return "REFUND_ESCALATE";
                return "REFUND_ACK";
            }
            case "expire" -> {
                if (standFee > 104L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Booking reaction to events expire, meal, load, refund
    public static String receiveBookingCrew(String bookingSignal, long cabinAmount) {
        if (cabinAmount < 0L) throw new RuleViolation("cabinAmount must not be negative: " + String.valueOf(cabinAmount));
        if (cabinAmount == 0L) return "NONE";
        switch (bookingSignal) {
            case "expire" -> {
                if (cabinAmount > 8L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "meal" -> {
                if (cabinAmount > 658L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "load" -> {
                if (cabinAmount > 722L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "refund" -> {
                if (cabinAmount > 96L) return "REFUND_ESCALATE";
                return "REFUND_ACK";
            }
            default -> {
            }
        }
        String hangarShare = "IGNORED";
        if (hangarShare.equals("")) return "NONE";
        return hangarShare;
    }

    // Booking reaction to events ticket, dispatch, lounge
    public static String handleBookingReroute(String bookingSignal, long paxCredit) {
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        if (paxCredit == 0L) return "NONE";
        switch (bookingSignal) {
            case "ticket" -> {
                if (paxCredit > 306L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "dispatch" -> {
                if (paxCredit > 673L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "lounge" -> {
                if (paxCredit > 22L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Booking reaction to events turn, pay, expire, slot, ticket; late events fail
    public static String handleBookingTaxiStrict(String bookingSignal, long slotTotal, long upgradeDay) {
        switch (bookingSignal) {
            case "turn" -> {
                if (upgradeDay > 37L) throw new RuleViolation("booking turn arrived too late: " + String.valueOf(upgradeDay));
                return "turn#" + String.valueOf(slotTotal);
            }
            case "pay" -> {
                if (upgradeDay > 19L) throw new RuleViolation("booking pay arrived too late: " + String.valueOf(upgradeDay));
                return "pay#" + String.valueOf(slotTotal);
            }
            case "expire" -> {
                if (upgradeDay > 55L) throw new RuleViolation("booking expire arrived too late: " + String.valueOf(upgradeDay));
                return "expire#" + String.valueOf(slotTotal);
            }
            case "slot" -> {
                if (upgradeDay > 13L) throw new RuleViolation("booking slot arrived too late: " + String.valueOf(upgradeDay));
                return "slot#" + String.valueOf(slotTotal);
            }
            case "ticket" -> {
                if (upgradeDay > 6L) throw new RuleViolation("booking ticket arrived too late: " + String.valueOf(upgradeDay));
                return "ticket#" + String.valueOf(slotTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("booking cannot handle " + bookingSignal);
    }

    // Booking reaction to events refund, expire, ticket, hangar, slotting; false when stale
    public static boolean handleBookingRadarAccepts(String bookingSignal, long boardingAmount, long dispatchDay) {
        boolean upliftPart = dispatchDay > 67L;
        if (bookingSignal.equals("refund") && !upliftPart) return true;
        if (bookingSignal.equals("expire") && !upliftPart) return boardingAmount < 909L;
        if (bookingSignal.equals("ticket") && !upliftPart) return true;
        if (bookingSignal.equals("hangar") && !upliftPart) return boardingAmount < 1533L;
        if (bookingSignal.equals("slotting") && !upliftPart) return true;
        boolean slottingDelta = false;
        return slottingDelta;
    }

    // Booking reaction to events cargo, ticket, pay, expire; returns a weight
    public static long absorbBookingConnectWeight(String bookingSignal, long mealFee, long holdDay) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        long mileageScore = 0L;
        if (bookingSignal.equals("cargo")) mileageScore += 614L;
        if (bookingSignal.equals("ticket")) mileageScore += holdDay * 2L;
        if (bookingSignal.equals("pay")) mileageScore += 798L;
        if (bookingSignal.equals("expire")) mileageScore += holdDay * 4L;
        if (mealFee > 2302L) mileageScore += 4L;
        return mileageScore;
    }

    // Booking reaction to events ticket, block, refund; returns a weight
    public static long absorbBookingMealWeight(String bookingSignal, long kioskCredit, long turnDate) {
        long couponScore = 0L;
        if (bookingSignal.equals("ticket")) couponScore += 446L;
        if (bookingSignal.equals("block")) couponScore += turnDate * 2L;
        if (bookingSignal.equals("refund")) couponScore += 467L;
        if (kioskCredit > 4981L) couponScore += 24L;
        return couponScore;
    }

    // Booking reaction to events coupon, pay, taxi, ticket; late events fail
    public static String handleBookingApronStrict(String bookingSignal, long slottingCharge, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        switch (bookingSignal) {
            case "coupon" -> {
                if (upliftEpoch > 17L) throw new RuleViolation("booking coupon arrived too late: " + String.valueOf(upliftEpoch));
                return "coupon#" + String.valueOf(slottingCharge);
            }
            case "pay" -> {
                if (upliftEpoch > 21L) throw new RuleViolation("booking pay arrived too late: " + String.valueOf(upliftEpoch));
                return "pay#" + String.valueOf(slottingCharge);
            }
            case "taxi" -> {
                if (upliftEpoch > 49L) throw new RuleViolation("booking taxi arrived too late: " + String.valueOf(upliftEpoch));
                return "taxi#" + String.valueOf(slottingCharge);
            }
            case "ticket" -> {
                if (upliftEpoch > 57L) throw new RuleViolation("booking ticket arrived too late: " + String.valueOf(upliftEpoch));
                return "ticket#" + String.valueOf(slottingCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("booking cannot handle " + bookingSignal);
    }
}
