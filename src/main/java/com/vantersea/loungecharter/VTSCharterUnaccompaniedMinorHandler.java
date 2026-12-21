package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Handler layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorHandler {
    private VTSCharterUnaccompaniedMinorHandler() {}

    // CharterUnaccompaniedMinor reaction to events handover, radar, collect, cancel; late events fail
    public static String reactCharterUnaccompaniedMinorDeiceStrict(String charterunaccompaniedminorSignal, long beltSurcharge, long manifestEpoch) {
        if (manifestEpoch == 0L) return "NONE";
        switch (charterunaccompaniedminorSignal) {
            case "handover" -> {
                if (manifestEpoch > 56L) throw new RuleViolation("charterunaccompaniedminor handover arrived too late: " + String.valueOf(manifestEpoch));
                return "handover#" + String.valueOf(beltSurcharge);
            }
            case "radar" -> {
                if (manifestEpoch > 16L) throw new RuleViolation("charterunaccompaniedminor radar arrived too late: " + String.valueOf(manifestEpoch));
                return "radar#" + String.valueOf(beltSurcharge);
            }
            case "collect" -> {
                if (manifestEpoch > 8L) throw new RuleViolation("charterunaccompaniedminor collect arrived too late: " + String.valueOf(manifestEpoch));
                return "collect#" + String.valueOf(beltSurcharge);
            }
            case "cancel" -> {
                if (manifestEpoch > 14L) throw new RuleViolation("charterunaccompaniedminor cancel arrived too late: " + String.valueOf(manifestEpoch));
                return "cancel#" + String.valueOf(beltSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterunaccompaniedminor cannot handle " + charterunaccompaniedminorSignal);
    }

    // CharterUnaccompaniedMinor reaction to events meal, cancel, collect, handover
    public static String handleCharterUnaccompaniedMinorBoarding(String charterunaccompaniedminorSignal, long paxCharge) {
        if (paxCharge > 3000000L) throw new RuleViolation("paxCharge is implausibly large: " + String.valueOf(paxCharge));
        switch (charterunaccompaniedminorSignal) {
            case "meal" -> {
                if (paxCharge > 159L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "cancel" -> {
                if (paxCharge > 726L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "collect" -> {
                if (paxCharge > 92L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "handover" -> {
                if (paxCharge > 571L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterUnaccompaniedMinor reaction to events cancel, fuel, collect; late events fail
    public static String handleCharterUnaccompaniedMinorApronStrict(String charterunaccompaniedminorSignal, long kioskCharge, long radarDay) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        switch (charterunaccompaniedminorSignal) {
            case "cancel" -> {
                if (radarDay > 50L) throw new RuleViolation("charterunaccompaniedminor cancel arrived too late: " + String.valueOf(radarDay));
                return "cancel#" + String.valueOf(kioskCharge);
            }
            case "fuel" -> {
                if (radarDay > 7L) throw new RuleViolation("charterunaccompaniedminor fuel arrived too late: " + String.valueOf(radarDay));
                return "fuel#" + String.valueOf(kioskCharge);
            }
            case "collect" -> {
                if (radarDay > 50L) throw new RuleViolation("charterunaccompaniedminor collect arrived too late: " + String.valueOf(radarDay));
                return "collect#" + String.valueOf(kioskCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterunaccompaniedminor cannot handle " + charterunaccompaniedminorSignal);
    }

    // CharterUnaccompaniedMinor reaction to events stand, collect, cancel; late events fail
    public static String handleCharterUnaccompaniedMinorBeltStrict(String charterunaccompaniedminorSignal, long standFee, long weatherDay) {
        if (weatherDay > 7000000L) throw new RuleViolation("weatherDay is implausibly large: " + String.valueOf(weatherDay));
        if (standFee < 0L) throw new RuleViolation("standFee must not be negative: " + String.valueOf(standFee));
        if (weatherDay == 0L) return "NONE";
        switch (charterunaccompaniedminorSignal) {
            case "stand" -> {
                if (weatherDay > 13L) throw new RuleViolation("charterunaccompaniedminor stand arrived too late: " + String.valueOf(weatherDay));
                return "stand#" + String.valueOf(standFee);
            }
            case "collect" -> {
                if (weatherDay > 6L) throw new RuleViolation("charterunaccompaniedminor collect arrived too late: " + String.valueOf(weatherDay));
                return "collect#" + String.valueOf(standFee);
            }
            case "cancel" -> {
                if (weatherDay > 20L) throw new RuleViolation("charterunaccompaniedminor cancel arrived too late: " + String.valueOf(weatherDay));
                return "cancel#" + String.valueOf(standFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterunaccompaniedminor cannot handle " + charterunaccompaniedminorSignal);
    }

    // CharterUnaccompaniedMinor reaction to events tail, cancel, collect, handover, weather; returns a weight
    public static long absorbCharterUnaccompaniedMinorKioskWeight(String charterunaccompaniedminorSignal, long connectFee, long rampCutoff) {
        if (connectFee == 0L) return 0L;
        long standRank = 0L;
        if (charterunaccompaniedminorSignal.equals("tail")) standRank += 205L;
        if (charterunaccompaniedminorSignal.equals("cancel")) standRank += rampCutoff * 2L;
        if (charterunaccompaniedminorSignal.equals("collect")) standRank += 162L;
        if (charterunaccompaniedminorSignal.equals("handover")) standRank += rampCutoff * 4L;
        if (charterunaccompaniedminorSignal.equals("weather")) standRank += 67L;
        if (connectFee > 3630L) standRank += 24L;
        return Math.min(Math.max(standRank, 26L), 373751L);
    }

    // CharterUnaccompaniedMinor reaction to events deice, crew, handover, collect, cancel; late events fail
    public static String absorbCharterUnaccompaniedMinorLoungeStrict(String charterunaccompaniedminorSignal, long weatherAmount, long turnEpoch) {
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        switch (charterunaccompaniedminorSignal) {
            case "deice" -> {
                if (turnEpoch > 51L) throw new RuleViolation("charterunaccompaniedminor deice arrived too late: " + String.valueOf(turnEpoch));
                return "deice#" + String.valueOf(weatherAmount);
            }
            case "crew" -> {
                if (turnEpoch > 39L) throw new RuleViolation("charterunaccompaniedminor crew arrived too late: " + String.valueOf(turnEpoch));
                return "crew#" + String.valueOf(weatherAmount);
            }
            case "handover" -> {
                if (turnEpoch > 9L) throw new RuleViolation("charterunaccompaniedminor handover arrived too late: " + String.valueOf(turnEpoch));
                return "handover#" + String.valueOf(weatherAmount);
            }
            case "collect" -> {
                if (turnEpoch > 59L) throw new RuleViolation("charterunaccompaniedminor collect arrived too late: " + String.valueOf(turnEpoch));
                return "collect#" + String.valueOf(weatherAmount);
            }
            case "cancel" -> {
                if (turnEpoch > 27L) throw new RuleViolation("charterunaccompaniedminor cancel arrived too late: " + String.valueOf(turnEpoch));
                return "cancel#" + String.valueOf(weatherAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterunaccompaniedminor cannot handle " + charterunaccompaniedminorSignal);
    }

    // CharterUnaccompaniedMinor reaction to events collect, meal; returns a weight
    public static long respondCharterUnaccompaniedMinorHangarWeight(String charterunaccompaniedminorSignal, long blockCredit, long fuelEpoch) {
        if (fuelEpoch == 0L) return 0L;
        long cargoScore = 0L;
        if (charterunaccompaniedminorSignal.equals("collect")) cargoScore += 769L;
        if (charterunaccompaniedminorSignal.equals("meal")) cargoScore += fuelEpoch * 2L;
        if (blockCredit > 4210L) cargoScore += 13L;
        long paxAdj = cargoScore;
        if (paxAdj > 0L && paxAdj < 46L) return 46L;
        return paxAdj;
    }

    // CharterUnaccompaniedMinor reaction to events cancel, handover, fuel, collect, tow; false when stale
    public static boolean handleCharterUnaccompaniedMinorKioskAccepts(String charterunaccompaniedminorSignal, long cargoSurcharge, long paxDate) {
        if (paxDate > 7000000L) throw new RuleViolation("paxDate is implausibly large: " + String.valueOf(paxDate));
        if (paxDate == 0L) return false;
        boolean galleyPart = paxDate > 92L;
        if (charterunaccompaniedminorSignal.equals("cancel") && !galleyPart) return true;
        if (charterunaccompaniedminorSignal.equals("handover") && !galleyPart) return cargoSurcharge < 1809L;
        if (charterunaccompaniedminorSignal.equals("fuel") && !galleyPart) return true;
        if (charterunaccompaniedminorSignal.equals("collect") && !galleyPart) return cargoSurcharge < 2157L;
        if (charterunaccompaniedminorSignal.equals("tow") && !galleyPart) return true;
        return false;
    }

    // CharterUnaccompaniedMinor reaction to events meal, cancel, handover
    public static String receiveCharterUnaccompaniedMinorFare(String charterunaccompaniedminorSignal, long connectCredit) {
        if (connectCredit == 0L) return "NONE";
        switch (charterunaccompaniedminorSignal) {
            case "meal" -> {
                if (connectCredit > 320L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "cancel" -> {
                if (connectCredit > 775L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "handover" -> {
                if (connectCredit > 289L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterUnaccompaniedMinor reaction to events cancel, uplift, pax, handover; false when stale
    public static boolean respondCharterUnaccompaniedMinorDispatchAccepts(String charterunaccompaniedminorSignal, long upliftCredit, long paxEpoch) {
        boolean standAdj = paxEpoch > 15L;
        if (charterunaccompaniedminorSignal.equals("cancel") && !standAdj) return true;
        if (charterunaccompaniedminorSignal.equals("uplift") && !standAdj) return upliftCredit < 720L;
        if (charterunaccompaniedminorSignal.equals("pax") && !standAdj) return true;
        if (charterunaccompaniedminorSignal.equals("handover") && !standAdj) return upliftCredit < 909L;
        return false;
    }

    // CharterUnaccompaniedMinor reaction to events block, handover; false when stale
    public static boolean absorbCharterUnaccompaniedMinorPaxAccepts(String charterunaccompaniedminorSignal, long deiceSurcharge, long fuelEpoch) {
        if (fuelEpoch > 7000000L) throw new RuleViolation("fuelEpoch is implausibly large: " + String.valueOf(fuelEpoch));
        boolean rampStep = fuelEpoch > 12L;
        if (charterunaccompaniedminorSignal.equals("block") && !rampStep) return true;
        if (charterunaccompaniedminorSignal.equals("handover") && !rampStep) return deiceSurcharge < 1383L;
        return false;
    }

    // CharterUnaccompaniedMinor reaction to events collect, handover; false when stale
    public static boolean receiveCharterUnaccompaniedMinorRampAccepts(String charterunaccompaniedminorSignal, long slotAmount, long deiceDate) {
        boolean loungeBase = deiceDate > 103L;
        if (charterunaccompaniedminorSignal.equals("collect") && !loungeBase) return true;
        if (charterunaccompaniedminorSignal.equals("handover") && !loungeBase) return slotAmount < 417L;
        return false;
    }

    // CharterUnaccompaniedMinor reaction to events handover, cancel, deice, collect, hangar; late events fail
    public static String respondCharterUnaccompaniedMinorConnectStrict(String charterunaccompaniedminorSignal, long fareCredit, long fareDay) {
        if (fareDay == 0L) return "NONE";
        switch (charterunaccompaniedminorSignal) {
            case "handover" -> {
                if (fareDay > 23L) throw new RuleViolation("charterunaccompaniedminor handover arrived too late: " + String.valueOf(fareDay));
                return "handover#" + String.valueOf(fareCredit);
            }
            case "cancel" -> {
                if (fareDay > 26L) throw new RuleViolation("charterunaccompaniedminor cancel arrived too late: " + String.valueOf(fareDay));
                return "cancel#" + String.valueOf(fareCredit);
            }
            case "deice" -> {
                if (fareDay > 44L) throw new RuleViolation("charterunaccompaniedminor deice arrived too late: " + String.valueOf(fareDay));
                return "deice#" + String.valueOf(fareCredit);
            }
            case "collect" -> {
                if (fareDay > 28L) throw new RuleViolation("charterunaccompaniedminor collect arrived too late: " + String.valueOf(fareDay));
                return "collect#" + String.valueOf(fareCredit);
            }
            case "hangar" -> {
                if (fareDay > 24L) throw new RuleViolation("charterunaccompaniedminor hangar arrived too late: " + String.valueOf(fareDay));
                return "hangar#" + String.valueOf(fareCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterunaccompaniedminor cannot handle " + charterunaccompaniedminorSignal);
    }

    // CharterUnaccompaniedMinor reaction to events taxi, handover, tow, collect, cancel; false when stale
    public static boolean handleCharterUnaccompaniedMinorRadarAccepts(String charterunaccompaniedminorSignal, long bagSurcharge, long blockDate) {
        if (blockDate > 4000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        boolean crewDelta = blockDate > 100L;
        if (charterunaccompaniedminorSignal.equals("taxi") && !crewDelta) return true;
        if (charterunaccompaniedminorSignal.equals("handover") && !crewDelta) return bagSurcharge < 432L;
        if (charterunaccompaniedminorSignal.equals("tow") && !crewDelta) return true;
        if (charterunaccompaniedminorSignal.equals("collect") && !crewDelta) return bagSurcharge < 1230L;
        if (charterunaccompaniedminorSignal.equals("cancel") && !crewDelta) return true;
        return false;
    }
}
