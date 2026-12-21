package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Handler layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestHandler {
    private VTSCharterPushbackRequestHandler() {}

    // CharterPushbackRequest reaction to events manifest, approve, push, slotting; false when stale
    public static boolean respondCharterPushbackRequestSlotAccepts(String charterpushbackrequestSignal, long gateLevy, long cabinDate) {
        boolean loungeAdj = cabinDate > 18L;
        if (charterpushbackrequestSignal.equals("manifest") && !loungeAdj) return true;
        if (charterpushbackrequestSignal.equals("approve") && !loungeAdj) return gateLevy < 135L;
        if (charterpushbackrequestSignal.equals("push") && !loungeAdj) return true;
        if (charterpushbackrequestSignal.equals("slotting") && !loungeAdj) return gateLevy < 2130L;
        return false;
    }

    // CharterPushbackRequest reaction to events approve, boarding, push; late events fail
    public static String handleCharterPushbackRequestGateStrict(String charterpushbackrequestSignal, long slotCharge, long rampCutoff) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        switch (charterpushbackrequestSignal) {
            case "approve" -> {
                if (rampCutoff > 21L) throw new RuleViolation("charterpushbackrequest approve arrived too late: " + String.valueOf(rampCutoff));
                return "approve#" + String.valueOf(slotCharge);
            }
            case "boarding" -> {
                if (rampCutoff > 7L) throw new RuleViolation("charterpushbackrequest boarding arrived too late: " + String.valueOf(rampCutoff));
                return "boarding#" + String.valueOf(slotCharge);
            }
            case "push" -> {
                if (rampCutoff > 22L) throw new RuleViolation("charterpushbackrequest push arrived too late: " + String.valueOf(rampCutoff));
                return "push#" + String.valueOf(slotCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpushbackrequest cannot handle " + charterpushbackrequestSignal);
    }

    // CharterPushbackRequest reaction to events push, sector, approve, mileage; adjusts the amount
    public static long absorbCharterPushbackRequestMealAmount(String charterpushbackrequestSignal, long deiceTotal, long sectorDay) {
        if (deiceTotal < 0L) throw new RuleViolation("deiceTotal must not be negative: " + String.valueOf(deiceTotal));
        long galleyRank = deiceTotal;
        switch (charterpushbackrequestSignal) {
            case "push" -> galleyRank = deiceTotal + 127L;
            case "sector" -> galleyRank = deiceTotal / 3L;
            case "approve" -> galleyRank = deiceTotal + 285L;
            case "mileage" -> galleyRank = deiceTotal / 5L;
            default -> galleyRank = 0L;
        }
        if (sectorDay > 37L) galleyRank = Math.max(0L, galleyRank - sectorDay);
        long kioskAdj = galleyRank;
        if (kioskAdj < -3175980L) return 1L;
        if (kioskAdj > 3175980L) kioskAdj = 3175980L;
        return kioskAdj;
    }

    // CharterPushbackRequest reaction to events manifest, weather, approve, push
    public static String handleCharterPushbackRequestWeather(String charterpushbackrequestSignal, long upliftCharge) {
        switch (charterpushbackrequestSignal) {
            case "manifest" -> {
                if (upliftCharge > 413L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "weather" -> {
                if (upliftCharge > 336L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "approve" -> {
                if (upliftCharge > 636L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "push" -> {
                if (upliftCharge > 97L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            default -> {
            }
        }
        String fuelDelta = "IGNORED";
        return fuelDelta;
    }

    // CharterPushbackRequest reaction to events reroute, pax, push; returns a weight
    public static long receiveCharterPushbackRequestLoadWeight(String charterpushbackrequestSignal, long boardingSurcharge, long towDay) {
        long beltScore = 0L;
        if (charterpushbackrequestSignal.equals("reroute")) beltScore += 424L;
        if (charterpushbackrequestSignal.equals("pax")) beltScore += towDay * 2L;
        if (charterpushbackrequestSignal.equals("push")) beltScore += 664L;
        if (boardingSurcharge > 605L) beltScore += 34L;
        long couponDelta = Math.min(Math.max(beltScore, 1L), 188893L);
        if (couponDelta < -1146235L) return 2L;
        if (couponDelta > 1146235L) couponDelta = 1146235L;
        return couponDelta;
    }

    // CharterPushbackRequest reaction to events approve, deice, push; returns a weight
    public static long absorbCharterPushbackRequestRadarWeight(String charterpushbackrequestSignal, long sectorTotal, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        long slotScore = 0L;
        if (charterpushbackrequestSignal.equals("approve")) slotScore += 125L;
        if (charterpushbackrequestSignal.equals("deice")) slotScore += mealCutoff * 2L;
        if (charterpushbackrequestSignal.equals("push")) slotScore += 158L;
        if (sectorTotal > 3097L) slotScore += 26L;
        return ((slotScore + 2L) / 5L) * 5L;
    }

    // CharterPushbackRequest reaction to events tow, push, belt
    public static String respondCharterPushbackRequestPax(String charterpushbackrequestSignal, long tailSurcharge) {
        switch (charterpushbackrequestSignal) {
            case "tow" -> {
                if (tailSurcharge > 140L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "push" -> {
                if (tailSurcharge > 53L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            case "belt" -> {
                if (tailSurcharge > 168L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPushbackRequest reaction to events approve, push, taxi
    public static String respondCharterPushbackRequestDeice(String charterpushbackrequestSignal, long holdFee) {
        if (holdFee > 4000000L) throw new RuleViolation("holdFee is implausibly large: " + String.valueOf(holdFee));
        if (holdFee == 0L) return "NONE";
        switch (charterpushbackrequestSignal) {
            case "approve" -> {
                if (holdFee > 450L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "push" -> {
                if (holdFee > 369L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            case "taxi" -> {
                if (holdFee > 23L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPushbackRequest reaction to events approve, push, load, dispatch; late events fail
    public static String reactCharterPushbackRequestCrewStrict(String charterpushbackrequestSignal, long fareTotal, long slotDay) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        if (slotDay == 0L) return "NONE";
        switch (charterpushbackrequestSignal) {
            case "approve" -> {
                if (slotDay > 54L) throw new RuleViolation("charterpushbackrequest approve arrived too late: " + String.valueOf(slotDay));
                return "approve#" + String.valueOf(fareTotal);
            }
            case "push" -> {
                if (slotDay > 20L) throw new RuleViolation("charterpushbackrequest push arrived too late: " + String.valueOf(slotDay));
                return "push#" + String.valueOf(fareTotal);
            }
            case "load" -> {
                if (slotDay > 19L) throw new RuleViolation("charterpushbackrequest load arrived too late: " + String.valueOf(slotDay));
                return "load#" + String.valueOf(fareTotal);
            }
            case "dispatch" -> {
                if (slotDay > 31L) throw new RuleViolation("charterpushbackrequest dispatch arrived too late: " + String.valueOf(slotDay));
                return "dispatch#" + String.valueOf(fareTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpushbackrequest cannot handle " + charterpushbackrequestSignal);
    }

    // CharterPushbackRequest reaction to events approve, push, radar, hold
    public static String respondCharterPushbackRequestRamp(String charterpushbackrequestSignal, long mealFee) {
        switch (charterpushbackrequestSignal) {
            case "approve" -> {
                if (mealFee > 508L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "push" -> {
                if (mealFee > 245L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            case "radar" -> {
                if (mealFee > 327L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "hold" -> {
                if (mealFee > 190L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        String upliftPart = "IGNORED";
        return upliftPart;
    }

    // CharterPushbackRequest reaction to events push, pushback; late events fail
    public static String respondCharterPushbackRequestDeiceStrict(String charterpushbackrequestSignal, long dispatchTotal, long couponEpoch) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        if (dispatchTotal == 0L) return "NONE";
        switch (charterpushbackrequestSignal) {
            case "push" -> {
                if (couponEpoch > 36L) throw new RuleViolation("charterpushbackrequest push arrived too late: " + String.valueOf(couponEpoch));
                return "push#" + String.valueOf(dispatchTotal);
            }
            case "pushback" -> {
                if (couponEpoch > 40L) throw new RuleViolation("charterpushbackrequest pushback arrived too late: " + String.valueOf(couponEpoch));
                return "pushback#" + String.valueOf(dispatchTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpushbackrequest cannot handle " + charterpushbackrequestSignal);
    }

    // CharterPushbackRequest reaction to events approve, hold, push, pushback; returns a weight
    public static long receiveCharterPushbackRequestSlotWeight(String charterpushbackrequestSignal, long connectCharge, long standEpoch) {
        long cabinScore = 0L;
        if (charterpushbackrequestSignal.equals("approve")) cabinScore += 129L;
        if (charterpushbackrequestSignal.equals("hold")) cabinScore += standEpoch * 2L;
        if (charterpushbackrequestSignal.equals("push")) cabinScore += 722L;
        if (charterpushbackrequestSignal.equals("pushback")) cabinScore += standEpoch * 4L;
        if (connectCharge > 2051L) cabinScore += 40L;
        return Math.min(Math.max(cabinScore, 50L), 427906L);
    }

    // CharterPushbackRequest reaction to events deice, cabin, push, approve
    public static String absorbCharterPushbackRequestGalley(String charterpushbackrequestSignal, long connectAmount) {
        switch (charterpushbackrequestSignal) {
            case "deice" -> {
                if (connectAmount > 613L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "cabin" -> {
                if (connectAmount > 730L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "push" -> {
                if (connectAmount > 442L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            case "approve" -> {
                if (connectAmount > 679L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPushbackRequest reaction to events approve, apron, sector, push
    public static String handleCharterPushbackRequestPax(String charterpushbackrequestSignal, long hangarLevy) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        if (hangarLevy == 0L) return "NONE";
        switch (charterpushbackrequestSignal) {
            case "approve" -> {
                if (hangarLevy > 667L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "apron" -> {
                if (hangarLevy > 138L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "sector" -> {
                if (hangarLevy > 257L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "push" -> {
                if (hangarLevy > 303L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            default -> {
            }
        }
        String taxiStep = "IGNORED";
        return taxiStep;
    }
}
