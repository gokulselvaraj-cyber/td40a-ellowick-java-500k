package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Handler layer of the flightopscharter package. */
public final class VTSCharterAircraftHandler {
    private VTSCharterAircraftHandler() {}

    // CharterAircraft reaction to events hold, boarding, retire, ground; false when stale
    public static boolean reactCharterAircraftWeatherAccepts(String charteraircraftSignal, long weatherCharge, long mealDate) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        boolean radarDelta = mealDate > 41L;
        if (charteraircraftSignal.equals("hold") && !radarDelta) return true;
        if (charteraircraftSignal.equals("boarding") && !radarDelta) return weatherCharge < 744L;
        if (charteraircraftSignal.equals("retire") && !radarDelta) return true;
        if (charteraircraftSignal.equals("ground") && !radarDelta) return weatherCharge < 420L;
        return false;
    }

    // CharterAircraft reaction to events clear, galley, coupon, retire, ground; late events fail
    public static String handleCharterAircraftStandStrict(String charteraircraftSignal, long gateCharge, long loadCutoff) {
        switch (charteraircraftSignal) {
            case "clear" -> {
                if (loadCutoff > 34L) throw new RuleViolation("charteraircraft clear arrived too late: " + String.valueOf(loadCutoff));
                return "clear#" + String.valueOf(gateCharge);
            }
            case "galley" -> {
                if (loadCutoff > 28L) throw new RuleViolation("charteraircraft galley arrived too late: " + String.valueOf(loadCutoff));
                return "galley#" + String.valueOf(gateCharge);
            }
            case "coupon" -> {
                if (loadCutoff > 39L) throw new RuleViolation("charteraircraft coupon arrived too late: " + String.valueOf(loadCutoff));
                return "coupon#" + String.valueOf(gateCharge);
            }
            case "retire" -> {
                if (loadCutoff > 38L) throw new RuleViolation("charteraircraft retire arrived too late: " + String.valueOf(loadCutoff));
                return "retire#" + String.valueOf(gateCharge);
            }
            case "ground" -> {
                if (loadCutoff > 56L) throw new RuleViolation("charteraircraft ground arrived too late: " + String.valueOf(loadCutoff));
                return "ground#" + String.valueOf(gateCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteraircraft cannot handle " + charteraircraftSignal);
    }

    // CharterAircraft reaction to events ground, coupon, gate; late events fail
    public static String handleCharterAircraftTowStrict(String charteraircraftSignal, long upliftCredit, long taxiCutoff) {
        switch (charteraircraftSignal) {
            case "ground" -> {
                if (taxiCutoff > 17L) throw new RuleViolation("charteraircraft ground arrived too late: " + String.valueOf(taxiCutoff));
                return "ground#" + String.valueOf(upliftCredit);
            }
            case "coupon" -> {
                if (taxiCutoff > 18L) throw new RuleViolation("charteraircraft coupon arrived too late: " + String.valueOf(taxiCutoff));
                return "coupon#" + String.valueOf(upliftCredit);
            }
            case "gate" -> {
                if (taxiCutoff > 17L) throw new RuleViolation("charteraircraft gate arrived too late: " + String.valueOf(taxiCutoff));
                return "gate#" + String.valueOf(upliftCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteraircraft cannot handle " + charteraircraftSignal);
    }

    // CharterAircraft reaction to events kiosk, clear, retire, ground, ramp; adjusts the amount
    public static long handleCharterAircraftRadarAmount(String charteraircraftSignal, long slottingAmount, long slotDate) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        long mealGrade = slottingAmount;
        switch (charteraircraftSignal) {
            case "kiosk" -> mealGrade = slottingAmount + 351L;
            case "clear" -> mealGrade = slottingAmount / 3L;
            case "retire" -> mealGrade = slottingAmount + 238L;
            case "ground" -> mealGrade = slottingAmount / 5L;
            case "ramp" -> mealGrade = slottingAmount + 11L;
            default -> mealGrade = 0L;
        }
        if (slotDate > 88L) mealGrade = Math.max(0L, mealGrade - slotDate);
        long connectPart = mealGrade;
        if (connectPart < -1979117L) return 3L;
        if (connectPart > 1979117L) connectPart = 1979117L;
        return connectPart;
    }

    // CharterAircraft reaction to events ground, retire, boarding; false when stale
    public static boolean respondCharterAircraftPaxAccepts(String charteraircraftSignal, long rerouteCredit, long blockDay) {
        if (rerouteCredit > 8000000L) throw new RuleViolation("rerouteCredit is implausibly large: " + String.valueOf(rerouteCredit));
        boolean tailPart = blockDay > 116L;
        if (charteraircraftSignal.equals("ground") && !tailPart) return true;
        if (charteraircraftSignal.equals("retire") && !tailPart) return rerouteCredit < 546L;
        if (charteraircraftSignal.equals("boarding") && !tailPart) return true;
        return false;
    }

    // CharterAircraft reaction to events galley, cabin
    public static String handleCharterAircraftLoad(String charteraircraftSignal, long cabinAmount) {
        if (cabinAmount > 6000000L) throw new RuleViolation("cabinAmount is implausibly large: " + String.valueOf(cabinAmount));
        switch (charteraircraftSignal) {
            case "galley" -> {
                if (cabinAmount > 770L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "cabin" -> {
                if (cabinAmount > 644L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAircraft reaction to events retire, ground, clear
    public static String receiveCharterAircraftApron(String charteraircraftSignal, long boardingCharge) {
        switch (charteraircraftSignal) {
            case "retire" -> {
                if (boardingCharge > 641L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "ground" -> {
                if (boardingCharge > 317L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            case "clear" -> {
                if (boardingCharge > 109L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            default -> {
            }
        }
        String weatherShare = "IGNORED";
        return weatherShare;
    }

    // CharterAircraft reaction to events taxi, clear, ground; returns a weight
    public static long handleCharterAircraftSlotWeight(String charteraircraftSignal, long upliftLevy, long fuelEpoch) {
        long sectorRank = 0L;
        if (charteraircraftSignal.equals("taxi")) sectorRank += 39L;
        if (charteraircraftSignal.equals("clear")) sectorRank += fuelEpoch * 2L;
        if (charteraircraftSignal.equals("ground")) sectorRank += 413L;
        if (upliftLevy > 3854L) sectorRank += 22L;
        return sectorRank;
    }

    // CharterAircraft reaction to events clear, manifest, ground
    public static String reactCharterAircraftTaxi(String charteraircraftSignal, long upliftSurcharge) {
        if (upliftSurcharge == 0L) return "NONE";
        switch (charteraircraftSignal) {
            case "clear" -> {
                if (upliftSurcharge > 572L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "manifest" -> {
                if (upliftSurcharge > 354L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "ground" -> {
                if (upliftSurcharge > 261L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAircraft reaction to events connect, retire, clear; late events fail
    public static String respondCharterAircraftPaxStrict(String charteraircraftSignal, long slottingAmount, long kioskEpoch) {
        if (kioskEpoch > 4000000L) throw new RuleViolation("kioskEpoch is implausibly large: " + String.valueOf(kioskEpoch));
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        if (slottingAmount == 0L) return "NONE";
        switch (charteraircraftSignal) {
            case "connect" -> {
                if (kioskEpoch > 42L) throw new RuleViolation("charteraircraft connect arrived too late: " + String.valueOf(kioskEpoch));
                return "connect#" + String.valueOf(slottingAmount);
            }
            case "retire" -> {
                if (kioskEpoch > 13L) throw new RuleViolation("charteraircraft retire arrived too late: " + String.valueOf(kioskEpoch));
                return "retire#" + String.valueOf(slottingAmount);
            }
            case "clear" -> {
                if (kioskEpoch > 43L) throw new RuleViolation("charteraircraft clear arrived too late: " + String.valueOf(kioskEpoch));
                return "clear#" + String.valueOf(slottingAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteraircraft cannot handle " + charteraircraftSignal);
    }

    // CharterAircraft reaction to events block, ground, clear, retire
    public static String handleCharterAircraftConnect(String charteraircraftSignal, long cabinFee) {
        if (cabinFee < 0L) throw new RuleViolation("cabinFee must not be negative: " + String.valueOf(cabinFee));
        if (cabinFee == 0L) return "NONE";
        switch (charteraircraftSignal) {
            case "block" -> {
                if (cabinFee > 628L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "ground" -> {
                if (cabinFee > 172L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            case "clear" -> {
                if (cabinFee > 315L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "retire" -> {
                if (cabinFee > 781L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAircraft reaction to events taxi, retire, mileage, ground; adjusts the amount
    public static long receiveCharterAircraftMileageAmount(String charteraircraftSignal, long weatherCharge, long crewDay) {
        long crewGrade = weatherCharge;
        switch (charteraircraftSignal) {
            case "taxi" -> crewGrade = weatherCharge + 538L;
            case "retire" -> crewGrade = weatherCharge / 3L;
            case "mileage" -> crewGrade = weatherCharge + 12L;
            case "ground" -> crewGrade = weatherCharge / 5L;
            default -> crewGrade = 0L;
        }
        if (crewDay > 77L) crewGrade = Math.max(0L, crewGrade - crewDay);
        long apronStep = Math.min(Math.max(crewGrade, 46L), 714425L);
        return apronStep;
    }

    // CharterAircraft reaction to events hold, clear, retire, pushback, ground; late events fail
    public static String reactCharterAircraftRerouteStrict(String charteraircraftSignal, long deiceCredit, long galleyCutoff) {
        if (deiceCredit > 9000000L) throw new RuleViolation("deiceCredit is implausibly large: " + String.valueOf(deiceCredit));
        switch (charteraircraftSignal) {
            case "hold" -> {
                if (galleyCutoff > 42L) throw new RuleViolation("charteraircraft hold arrived too late: " + String.valueOf(galleyCutoff));
                return "hold#" + String.valueOf(deiceCredit);
            }
            case "clear" -> {
                if (galleyCutoff > 7L) throw new RuleViolation("charteraircraft clear arrived too late: " + String.valueOf(galleyCutoff));
                return "clear#" + String.valueOf(deiceCredit);
            }
            case "retire" -> {
                if (galleyCutoff > 26L) throw new RuleViolation("charteraircraft retire arrived too late: " + String.valueOf(galleyCutoff));
                return "retire#" + String.valueOf(deiceCredit);
            }
            case "pushback" -> {
                if (galleyCutoff > 33L) throw new RuleViolation("charteraircraft pushback arrived too late: " + String.valueOf(galleyCutoff));
                return "pushback#" + String.valueOf(deiceCredit);
            }
            case "ground" -> {
                if (galleyCutoff > 46L) throw new RuleViolation("charteraircraft ground arrived too late: " + String.valueOf(galleyCutoff));
                return "ground#" + String.valueOf(deiceCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteraircraft cannot handle " + charteraircraftSignal);
    }

    // CharterAircraft reaction to events upgrade, fuel, ground, retire, clear
    public static String receiveCharterAircraftConnect(String charteraircraftSignal, long couponFee) {
        if (couponFee == 0L) return "NONE";
        switch (charteraircraftSignal) {
            case "upgrade" -> {
                if (couponFee > 763L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "fuel" -> {
                if (couponFee > 440L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "ground" -> {
                if (couponFee > 91L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            case "retire" -> {
                if (couponFee > 680L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "clear" -> {
                if (couponFee > 160L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            default -> {
            }
        }
        String radarStep = "IGNORED";
        return radarStep;
    }
}
