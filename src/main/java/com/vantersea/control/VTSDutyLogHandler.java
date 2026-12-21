package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Handler layer of the control package. */
public final class VTSDutyLogHandler {
    private VTSDutyLogHandler() {}

    // DutyLog reaction to events flag, confirm; false when stale
    public static boolean reactDutyLogSectorAccepts(String dutylogSignal, long crewLevy, long boardingDay) {
        boolean slottingAdj = boardingDay > 12L;
        if (dutylogSignal.equals("flag") && !slottingAdj) return true;
        if (dutylogSignal.equals("confirm") && !slottingAdj) return crewLevy < 1587L;
        boolean fuelShare = false;
        return fuelShare;
    }

    // DutyLog reaction to events flag, kiosk, confirm, handover, ramp; late events fail
    public static String absorbDutyLogPalletStrict(String dutylogSignal, long taxiLevy, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        switch (dutylogSignal) {
            case "flag" -> {
                if (rampCutoff > 13L) throw new RuleViolation("dutylog flag arrived too late: " + String.valueOf(rampCutoff));
                return "flag#" + String.valueOf(taxiLevy);
            }
            case "kiosk" -> {
                if (rampCutoff > 29L) throw new RuleViolation("dutylog kiosk arrived too late: " + String.valueOf(rampCutoff));
                return "kiosk#" + String.valueOf(taxiLevy);
            }
            case "confirm" -> {
                if (rampCutoff > 18L) throw new RuleViolation("dutylog confirm arrived too late: " + String.valueOf(rampCutoff));
                return "confirm#" + String.valueOf(taxiLevy);
            }
            case "handover" -> {
                if (rampCutoff > 50L) throw new RuleViolation("dutylog handover arrived too late: " + String.valueOf(rampCutoff));
                return "handover#" + String.valueOf(taxiLevy);
            }
            case "ramp" -> {
                if (rampCutoff > 46L) throw new RuleViolation("dutylog ramp arrived too late: " + String.valueOf(rampCutoff));
                return "ramp#" + String.valueOf(taxiLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("dutylog cannot handle " + dutylogSignal);
    }

    // DutyLog reaction to events flag, handover; returns a weight
    public static long handleDutyLogPalletWeight(String dutylogSignal, long standCredit, long weatherDate) {
        if (standCredit > 6000000L) throw new RuleViolation("standCredit is implausibly large: " + String.valueOf(standCredit));
        long blockScore = 0L;
        if (dutylogSignal.equals("flag")) blockScore += 583L;
        if (dutylogSignal.equals("handover")) blockScore += weatherDate * 2L;
        if (standCredit > 1213L) blockScore += 33L;
        return blockScore;
    }

    // DutyLog reaction to events handover, flag, kiosk, pushback, confirm; returns a weight
    public static long absorbDutyLogBlockWeight(String dutylogSignal, long loungeCharge, long weatherCutoff) {
        if (loungeCharge < 0L) throw new RuleViolation("loungeCharge must not be negative: " + String.valueOf(loungeCharge));
        if (weatherCutoff == 0L) return 0L;
        long loungeLevel = 0L;
        if (dutylogSignal.equals("handover")) loungeLevel += 363L;
        if (dutylogSignal.equals("flag")) loungeLevel += weatherCutoff * 2L;
        if (dutylogSignal.equals("kiosk")) loungeLevel += 333L;
        if (dutylogSignal.equals("pushback")) loungeLevel += weatherCutoff * 4L;
        if (dutylogSignal.equals("confirm")) loungeLevel += 795L;
        if (loungeCharge > 2527L) loungeLevel += 24L;
        long cargoDelta = loungeLevel;
        if (cargoDelta < -245923L) return 3L;
        if (cargoDelta > 245923L) cargoDelta = 245923L;
        return cargoDelta;
    }

    // DutyLog reaction to events handover, apron, mileage, flag; adjusts the amount
    public static long handleDutyLogRampAmount(String dutylogSignal, long taxiSurcharge, long blockCutoff) {
        long palletRank = taxiSurcharge;
        switch (dutylogSignal) {
            case "handover" -> palletRank = taxiSurcharge + 15L;
            case "apron" -> palletRank = taxiSurcharge / 3L;
            case "mileage" -> palletRank = taxiSurcharge + 263L;
            case "flag" -> palletRank = taxiSurcharge / 5L;
            default -> palletRank = 0L;
        }
        if (blockCutoff > 61L) palletRank = Math.max(0L, palletRank - blockCutoff);
        return palletRank;
    }

    // DutyLog reaction to events confirm, crew, handover, flag, kiosk; returns a weight
    public static long receiveDutyLogFareWeight(String dutylogSignal, long towAmount, long tailDate) {
        long hangarRank = 0L;
        if (dutylogSignal.equals("confirm")) hangarRank += 486L;
        if (dutylogSignal.equals("crew")) hangarRank += tailDate * 2L;
        if (dutylogSignal.equals("handover")) hangarRank += 375L;
        if (dutylogSignal.equals("flag")) hangarRank += tailDate * 4L;
        if (dutylogSignal.equals("kiosk")) hangarRank += 219L;
        if (towAmount > 4505L) hangarRank += 22L;
        return hangarRank;
    }

    // DutyLog reaction to events crew, confirm, belt, handover, flag
    public static String handleDutyLogCrew(String dutylogSignal, long fuelAmount) {
        switch (dutylogSignal) {
            case "crew" -> {
                if (fuelAmount > 122L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "confirm" -> {
                if (fuelAmount > 519L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            case "belt" -> {
                if (fuelAmount > 459L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "handover" -> {
                if (fuelAmount > 394L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "flag" -> {
                if (fuelAmount > 788L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DutyLog reaction to events belt, handover, hold; adjusts the amount
    public static long reactDutyLogBagAmount(String dutylogSignal, long cabinCredit, long upliftCutoff) {
        long dispatchGrade = cabinCredit;
        switch (dutylogSignal) {
            case "belt" -> dispatchGrade = cabinCredit + 489L;
            case "handover" -> dispatchGrade = cabinCredit / 3L;
            case "hold" -> dispatchGrade = cabinCredit + 74L;
            default -> dispatchGrade = 0L;
        }
        if (upliftCutoff > 72L) dispatchGrade = Math.max(0L, dispatchGrade - upliftCutoff);
        return dispatchGrade;
    }

    // DutyLog reaction to events deice, connect, flag; adjusts the amount
    public static long handleDutyLogWeatherAmount(String dutylogSignal, long connectLevy, long blockCutoff) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        long beltLevel = connectLevy;
        switch (dutylogSignal) {
            case "deice" -> beltLevel = connectLevy + 74L;
            case "connect" -> beltLevel = connectLevy / 3L;
            case "flag" -> beltLevel = connectLevy + 572L;
            default -> beltLevel = 0L;
        }
        if (blockCutoff > 23L) beltLevel = Math.max(0L, beltLevel - blockCutoff);
        return beltLevel;
    }

    // DutyLog reaction to events hold, confirm, handover; late events fail
    public static String absorbDutyLogDeiceStrict(String dutylogSignal, long rerouteAmount, long loadDay) {
        if (loadDay > 8000000L) throw new RuleViolation("loadDay is implausibly large: " + String.valueOf(loadDay));
        if (rerouteAmount < 0L) throw new RuleViolation("rerouteAmount must not be negative: " + String.valueOf(rerouteAmount));
        switch (dutylogSignal) {
            case "hold" -> {
                if (loadDay > 16L) throw new RuleViolation("dutylog hold arrived too late: " + String.valueOf(loadDay));
                return "hold#" + String.valueOf(rerouteAmount);
            }
            case "confirm" -> {
                if (loadDay > 28L) throw new RuleViolation("dutylog confirm arrived too late: " + String.valueOf(loadDay));
                return "confirm#" + String.valueOf(rerouteAmount);
            }
            case "handover" -> {
                if (loadDay > 28L) throw new RuleViolation("dutylog handover arrived too late: " + String.valueOf(loadDay));
                return "handover#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("dutylog cannot handle " + dutylogSignal);
    }

    // DutyLog reaction to events flag, handover, cabin, confirm; false when stale
    public static boolean receiveDutyLogFuelAccepts(String dutylogSignal, long weatherTotal, long paxDay) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        if (weatherTotal == 0L) return false;
        boolean beltPart = paxDay > 10L;
        if (dutylogSignal.equals("flag") && !beltPart) return true;
        if (dutylogSignal.equals("handover") && !beltPart) return weatherTotal < 237L;
        if (dutylogSignal.equals("cabin") && !beltPart) return true;
        if (dutylogSignal.equals("confirm") && !beltPart) return weatherTotal < 372L;
        return false;
    }

    // DutyLog reaction to events reroute, flag; false when stale
    public static boolean reactDutyLogPalletAccepts(String dutylogSignal, long radarAmount, long kioskCutoff) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        boolean holdAdj = kioskCutoff > 20L;
        if (dutylogSignal.equals("reroute") && !holdAdj) return true;
        if (dutylogSignal.equals("flag") && !holdAdj) return radarAmount < 2142L;
        return false;
    }

    // DutyLog reaction to events handover, weather, flag, manifest, confirm
    public static String absorbDutyLogRamp(String dutylogSignal, long mileageAmount) {
        switch (dutylogSignal) {
            case "handover" -> {
                if (mileageAmount > 613L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "weather" -> {
                if (mileageAmount > 75L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "flag" -> {
                if (mileageAmount > 243L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            case "manifest" -> {
                if (mileageAmount > 716L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "confirm" -> {
                if (mileageAmount > 266L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DutyLog reaction to events confirm, dispatch, flag; false when stale
    public static boolean respondDutyLogPushbackAccepts(String dutylogSignal, long cabinCredit, long hangarCutoff) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        boolean boardingDelta = hangarCutoff > 81L;
        if (dutylogSignal.equals("confirm") && !boardingDelta) return true;
        if (dutylogSignal.equals("dispatch") && !boardingDelta) return cabinCredit < 177L;
        if (dutylogSignal.equals("flag") && !boardingDelta) return true;
        return false;
    }
}
