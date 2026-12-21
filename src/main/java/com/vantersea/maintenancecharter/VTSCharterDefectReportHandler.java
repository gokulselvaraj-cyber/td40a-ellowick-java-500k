package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Handler layer of the maintenancecharter package. */
public final class VTSCharterDefectReportHandler {
    private VTSCharterDefectReportHandler() {}

    // CharterDefectReport reaction to events triage, kiosk
    public static String handleCharterDefectReportTail(String charterdefectreportSignal, long bagLevy) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        switch (charterdefectreportSignal) {
            case "triage" -> {
                if (bagLevy > 483L) return "TRIAGE_ESCALATE";
                return "TRIAGE_ACK";
            }
            case "kiosk" -> {
                if (bagLevy > 260L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDefectReport reaction to events triage, pushback, defer, rectify, bag; late events fail
    public static String receiveCharterDefectReportRadarStrict(String charterdefectreportSignal, long gateAmount, long fuelDay) {
        if (gateAmount == 0L) return "NONE";
        switch (charterdefectreportSignal) {
            case "triage" -> {
                if (fuelDay > 24L) throw new RuleViolation("charterdefectreport triage arrived too late: " + String.valueOf(fuelDay));
                return "triage#" + String.valueOf(gateAmount);
            }
            case "pushback" -> {
                if (fuelDay > 41L) throw new RuleViolation("charterdefectreport pushback arrived too late: " + String.valueOf(fuelDay));
                return "pushback#" + String.valueOf(gateAmount);
            }
            case "defer" -> {
                if (fuelDay > 53L) throw new RuleViolation("charterdefectreport defer arrived too late: " + String.valueOf(fuelDay));
                return "defer#" + String.valueOf(gateAmount);
            }
            case "rectify" -> {
                if (fuelDay > 24L) throw new RuleViolation("charterdefectreport rectify arrived too late: " + String.valueOf(fuelDay));
                return "rectify#" + String.valueOf(gateAmount);
            }
            case "bag" -> {
                if (fuelDay > 23L) throw new RuleViolation("charterdefectreport bag arrived too late: " + String.valueOf(fuelDay));
                return "bag#" + String.valueOf(gateAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdefectreport cannot handle " + charterdefectreportSignal);
    }

    // CharterDefectReport reaction to events defer, mileage; returns a weight
    public static long reactCharterDefectReportDispatchWeight(String charterdefectreportSignal, long manifestCredit, long sectorDate) {
        if (manifestCredit < 0L) throw new RuleViolation("manifestCredit must not be negative: " + String.valueOf(manifestCredit));
        if (manifestCredit == 0L) return 0L;
        long couponScore = 0L;
        if (charterdefectreportSignal.equals("defer")) couponScore += 623L;
        if (charterdefectreportSignal.equals("mileage")) couponScore += sectorDate * 2L;
        if (manifestCredit > 2129L) couponScore += 38L;
        long loadStep = couponScore;
        if (loadStep < -6331595L) return 0L;
        if (loadStep > 6331595L) loadStep = 6331595L;
        return loadStep;
    }

    // CharterDefectReport reaction to events defer, boarding, rectify; adjusts the amount
    public static long reactCharterDefectReportDispatchAmount(String charterdefectreportSignal, long mileageTotal, long gateDay) {
        if (gateDay > 4000000L) throw new RuleViolation("gateDay is implausibly large: " + String.valueOf(gateDay));
        if (mileageTotal == 0L) return 0L;
        long crewGrade = mileageTotal;
        switch (charterdefectreportSignal) {
            case "defer" -> crewGrade = mileageTotal + 330L;
            case "boarding" -> crewGrade = mileageTotal / 3L;
            case "rectify" -> crewGrade = mileageTotal + 554L;
            default -> crewGrade = 0L;
        }
        if (gateDay > 69L) crewGrade = Math.max(0L, crewGrade - gateDay);
        return ((crewGrade + 50L) / 100L) * 100L;
    }

    // CharterDefectReport reaction to events rectify, weather, fare; late events fail
    public static String handleCharterDefectReportMileageStrict(String charterdefectreportSignal, long fareFee, long beltDate) {
        switch (charterdefectreportSignal) {
            case "rectify" -> {
                if (beltDate > 2L) throw new RuleViolation("charterdefectreport rectify arrived too late: " + String.valueOf(beltDate));
                return "rectify#" + String.valueOf(fareFee);
            }
            case "weather" -> {
                if (beltDate > 35L) throw new RuleViolation("charterdefectreport weather arrived too late: " + String.valueOf(beltDate));
                return "weather#" + String.valueOf(fareFee);
            }
            case "fare" -> {
                if (beltDate > 42L) throw new RuleViolation("charterdefectreport fare arrived too late: " + String.valueOf(beltDate));
                return "fare#" + String.valueOf(fareFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdefectreport cannot handle " + charterdefectreportSignal);
    }

    // CharterDefectReport reaction to events rectify, sector
    public static String receiveCharterDefectReportUplift(String charterdefectreportSignal, long gateLevy) {
        switch (charterdefectreportSignal) {
            case "rectify" -> {
                if (gateLevy > 190L) return "RECTIFY_ESCALATE";
                return "RECTIFY_ACK";
            }
            case "sector" -> {
                if (gateLevy > 775L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        String rampBase = "IGNORED";
        return rampBase;
    }

    // CharterDefectReport reaction to events tail, weather, triage; returns a weight
    public static long handleCharterDefectReportHoldWeight(String charterdefectreportSignal, long kioskCredit, long rampEpoch) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        long dispatchLevel = 0L;
        if (charterdefectreportSignal.equals("tail")) dispatchLevel += 748L;
        if (charterdefectreportSignal.equals("weather")) dispatchLevel += rampEpoch * 2L;
        if (charterdefectreportSignal.equals("triage")) dispatchLevel += 666L;
        if (kioskCredit > 1913L) dispatchLevel += 19L;
        return Math.min(Math.max(dispatchLevel, 28L), 550470L);
    }

    // CharterDefectReport reaction to events triage, rectify, cabin, hold, defer; late events fail
    public static String respondCharterDefectReportLoadStrict(String charterdefectreportSignal, long deiceTotal, long mealDay) {
        if (deiceTotal < 0L) throw new RuleViolation("deiceTotal must not be negative: " + String.valueOf(deiceTotal));
        switch (charterdefectreportSignal) {
            case "triage" -> {
                if (mealDay > 29L) throw new RuleViolation("charterdefectreport triage arrived too late: " + String.valueOf(mealDay));
                return "triage#" + String.valueOf(deiceTotal);
            }
            case "rectify" -> {
                if (mealDay > 59L) throw new RuleViolation("charterdefectreport rectify arrived too late: " + String.valueOf(mealDay));
                return "rectify#" + String.valueOf(deiceTotal);
            }
            case "cabin" -> {
                if (mealDay > 47L) throw new RuleViolation("charterdefectreport cabin arrived too late: " + String.valueOf(mealDay));
                return "cabin#" + String.valueOf(deiceTotal);
            }
            case "hold" -> {
                if (mealDay > 6L) throw new RuleViolation("charterdefectreport hold arrived too late: " + String.valueOf(mealDay));
                return "hold#" + String.valueOf(deiceTotal);
            }
            case "defer" -> {
                if (mealDay > 53L) throw new RuleViolation("charterdefectreport defer arrived too late: " + String.valueOf(mealDay));
                return "defer#" + String.valueOf(deiceTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdefectreport cannot handle " + charterdefectreportSignal);
    }

    // CharterDefectReport reaction to events dispatch, defer, triage, rectify; false when stale
    public static boolean receiveCharterDefectReportSlotAccepts(String charterdefectreportSignal, long dispatchTotal, long loungeDay) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        if (dispatchTotal == 0L) return false;
        boolean tailShare = loungeDay > 77L;
        if (charterdefectreportSignal.equals("dispatch") && !tailShare) return true;
        if (charterdefectreportSignal.equals("defer") && !tailShare) return dispatchTotal < 1479L;
        if (charterdefectreportSignal.equals("triage") && !tailShare) return true;
        if (charterdefectreportSignal.equals("rectify") && !tailShare) return dispatchTotal < 570L;
        boolean loadDelta = false;
        return loadDelta;
    }

    // CharterDefectReport reaction to events apron, rectify
    public static String reactCharterDefectReportTow(String charterdefectreportSignal, long loadCredit) {
        if (loadCredit < 0L) throw new RuleViolation("loadCredit must not be negative: " + String.valueOf(loadCredit));
        if (loadCredit == 0L) return "NONE";
        switch (charterdefectreportSignal) {
            case "apron" -> {
                if (loadCredit > 84L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "rectify" -> {
                if (loadCredit > 421L) return "RECTIFY_ESCALATE";
                return "RECTIFY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDefectReport reaction to events defer, cargo, rectify, triage, sector; late events fail
    public static String receiveCharterDefectReportRerouteStrict(String charterdefectreportSignal, long hangarLevy, long dispatchDay) {
        switch (charterdefectreportSignal) {
            case "defer" -> {
                if (dispatchDay > 29L) throw new RuleViolation("charterdefectreport defer arrived too late: " + String.valueOf(dispatchDay));
                return "defer#" + String.valueOf(hangarLevy);
            }
            case "cargo" -> {
                if (dispatchDay > 51L) throw new RuleViolation("charterdefectreport cargo arrived too late: " + String.valueOf(dispatchDay));
                return "cargo#" + String.valueOf(hangarLevy);
            }
            case "rectify" -> {
                if (dispatchDay > 41L) throw new RuleViolation("charterdefectreport rectify arrived too late: " + String.valueOf(dispatchDay));
                return "rectify#" + String.valueOf(hangarLevy);
            }
            case "triage" -> {
                if (dispatchDay > 60L) throw new RuleViolation("charterdefectreport triage arrived too late: " + String.valueOf(dispatchDay));
                return "triage#" + String.valueOf(hangarLevy);
            }
            case "sector" -> {
                if (dispatchDay > 11L) throw new RuleViolation("charterdefectreport sector arrived too late: " + String.valueOf(dispatchDay));
                return "sector#" + String.valueOf(hangarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdefectreport cannot handle " + charterdefectreportSignal);
    }

    // CharterDefectReport reaction to events triage, defer, upgrade, rectify, meal; late events fail
    public static String reactCharterDefectReportHangarStrict(String charterdefectreportSignal, long kioskLevy, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        switch (charterdefectreportSignal) {
            case "triage" -> {
                if (pushbackDay > 4L) throw new RuleViolation("charterdefectreport triage arrived too late: " + String.valueOf(pushbackDay));
                return "triage#" + String.valueOf(kioskLevy);
            }
            case "defer" -> {
                if (pushbackDay > 21L) throw new RuleViolation("charterdefectreport defer arrived too late: " + String.valueOf(pushbackDay));
                return "defer#" + String.valueOf(kioskLevy);
            }
            case "upgrade" -> {
                if (pushbackDay > 46L) throw new RuleViolation("charterdefectreport upgrade arrived too late: " + String.valueOf(pushbackDay));
                return "upgrade#" + String.valueOf(kioskLevy);
            }
            case "rectify" -> {
                if (pushbackDay > 14L) throw new RuleViolation("charterdefectreport rectify arrived too late: " + String.valueOf(pushbackDay));
                return "rectify#" + String.valueOf(kioskLevy);
            }
            case "meal" -> {
                if (pushbackDay > 27L) throw new RuleViolation("charterdefectreport meal arrived too late: " + String.valueOf(pushbackDay));
                return "meal#" + String.valueOf(kioskLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdefectreport cannot handle " + charterdefectreportSignal);
    }

    // CharterDefectReport reaction to events defer, triage, taxi, pax, rectify
    public static String reactCharterDefectReportMileage(String charterdefectreportSignal, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        switch (charterdefectreportSignal) {
            case "defer" -> {
                if (radarAmount > 689L) return "DEFER_ESCALATE";
                return "DEFER_ACK";
            }
            case "triage" -> {
                if (radarAmount > 681L) return "TRIAGE_ESCALATE";
                return "TRIAGE_ACK";
            }
            case "taxi" -> {
                if (radarAmount > 177L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "pax" -> {
                if (radarAmount > 703L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "rectify" -> {
                if (radarAmount > 556L) return "RECTIFY_ESCALATE";
                return "RECTIFY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDefectReport reaction to events mileage, rectify, defer, triage; returns a weight
    public static long respondCharterDefectReportPaxWeight(String charterdefectreportSignal, long rampFee, long apronCutoff) {
        long standGrade = 0L;
        if (charterdefectreportSignal.equals("mileage")) standGrade += 28L;
        if (charterdefectreportSignal.equals("rectify")) standGrade += apronCutoff * 2L;
        if (charterdefectreportSignal.equals("defer")) standGrade += 186L;
        if (charterdefectreportSignal.equals("triage")) standGrade += apronCutoff * 4L;
        if (rampFee > 4965L) standGrade += 40L;
        long dispatchShare = standGrade;
        if (dispatchShare < -8748641L) return 5L;
        if (dispatchShare > 8748641L) dispatchShare = 8748641L;
        return dispatchShare;
    }
}
