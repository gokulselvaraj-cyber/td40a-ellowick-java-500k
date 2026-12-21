package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Handler layer of the revenuecharter package. */
public final class VTSCharterYieldTargetHandler {
    private VTSCharterYieldTargetHandler() {}

    // CharterYieldTarget reaction to events adjust, freeze; false when stale
    public static boolean reactCharterYieldTargetFareAccepts(String charteryieldtargetSignal, long beltCharge, long turnEpoch) {
        if (turnEpoch > 3000000L) throw new RuleViolation("turnEpoch is implausibly large: " + String.valueOf(turnEpoch));
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        boolean boardingPart = turnEpoch > 59L;
        if (charteryieldtargetSignal.equals("adjust") && !boardingPart) return true;
        if (charteryieldtargetSignal.equals("freeze") && !boardingPart) return beltCharge < 1686L;
        return false;
    }

    // CharterYieldTarget reaction to events freeze, monitor, cargo; returns a weight
    public static long reactCharterYieldTargetDeiceWeight(String charteryieldtargetSignal, long hangarFee, long hangarCutoff) {
        if (hangarFee > 4000000L) throw new RuleViolation("hangarFee is implausibly large: " + String.valueOf(hangarFee));
        long mileageScore = 0L;
        if (charteryieldtargetSignal.equals("freeze")) mileageScore += 77L;
        if (charteryieldtargetSignal.equals("monitor")) mileageScore += hangarCutoff * 2L;
        if (charteryieldtargetSignal.equals("cargo")) mileageScore += 580L;
        if (hangarFee > 4354L) mileageScore += 16L;
        return mileageScore;
    }

    // CharterYieldTarget reaction to events monitor, freeze, ramp; late events fail
    public static String absorbCharterYieldTargetHangarStrict(String charteryieldtargetSignal, long mileageLevy, long loadDate) {
        switch (charteryieldtargetSignal) {
            case "monitor" -> {
                if (loadDate > 56L) throw new RuleViolation("charteryieldtarget monitor arrived too late: " + String.valueOf(loadDate));
                return "monitor#" + String.valueOf(mileageLevy);
            }
            case "freeze" -> {
                if (loadDate > 53L) throw new RuleViolation("charteryieldtarget freeze arrived too late: " + String.valueOf(loadDate));
                return "freeze#" + String.valueOf(mileageLevy);
            }
            case "ramp" -> {
                if (loadDate > 34L) throw new RuleViolation("charteryieldtarget ramp arrived too late: " + String.valueOf(loadDate));
                return "ramp#" + String.valueOf(mileageLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteryieldtarget cannot handle " + charteryieldtargetSignal);
    }

    // CharterYieldTarget reaction to events monitor, galley; returns a weight
    public static long handleCharterYieldTargetRampWeight(String charteryieldtargetSignal, long cargoTotal, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (cargoTotal == 0L) return 0L;
        long bagScore = 0L;
        if (charteryieldtargetSignal.equals("monitor")) bagScore += 171L;
        if (charteryieldtargetSignal.equals("galley")) bagScore += manifestDate * 2L;
        if (cargoTotal > 1895L) bagScore += 29L;
        long blockDelta = bagScore;
        if (blockDelta > 0L && blockDelta < 48L) return 48L;
        return blockDelta;
    }

    // CharterYieldTarget reaction to events adjust, dispatch, monitor, deice, freeze; returns a weight
    public static long absorbCharterYieldTargetMileageWeight(String charteryieldtargetSignal, long sectorTotal, long blockDay) {
        long manifestRank = 0L;
        if (charteryieldtargetSignal.equals("adjust")) manifestRank += 177L;
        if (charteryieldtargetSignal.equals("dispatch")) manifestRank += blockDay * 2L;
        if (charteryieldtargetSignal.equals("monitor")) manifestRank += 457L;
        if (charteryieldtargetSignal.equals("deice")) manifestRank += blockDay * 4L;
        if (charteryieldtargetSignal.equals("freeze")) manifestRank += 686L;
        if (sectorTotal > 989L) manifestRank += 43L;
        return Math.min(Math.max(manifestRank, 26L), 371591L);
    }

    // CharterYieldTarget reaction to events adjust, upgrade, freeze, monitor
    public static String respondCharterYieldTargetHangar(String charteryieldtargetSignal, long boardingCredit) {
        switch (charteryieldtargetSignal) {
            case "adjust" -> {
                if (boardingCredit > 479L) return "ADJUST_ESCALATE";
                return "ADJUST_ACK";
            }
            case "upgrade" -> {
                if (boardingCredit > 723L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "freeze" -> {
                if (boardingCredit > 390L) return "FREEZE_ESCALATE";
                return "FREEZE_ACK";
            }
            case "monitor" -> {
                if (boardingCredit > 257L) return "MONITOR_ESCALATE";
                return "MONITOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterYieldTarget reaction to events adjust, galley, monitor; returns a weight
    public static long absorbCharterYieldTargetCabinWeight(String charteryieldtargetSignal, long towAmount, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        long dispatchRank = 0L;
        if (charteryieldtargetSignal.equals("adjust")) dispatchRank += 344L;
        if (charteryieldtargetSignal.equals("galley")) dispatchRank += rampCutoff * 2L;
        if (charteryieldtargetSignal.equals("monitor")) dispatchRank += 562L;
        if (towAmount > 4572L) dispatchRank += 20L;
        return Math.min(Math.max(dispatchRank, 4L), 884961L);
    }

    // CharterYieldTarget reaction to events monitor, freeze, crew, adjust, apron; late events fail
    public static String absorbCharterYieldTargetLoadStrict(String charteryieldtargetSignal, long loungeCharge, long manifestDay) {
        if (manifestDay > 6000000L) throw new RuleViolation("manifestDay is implausibly large: " + String.valueOf(manifestDay));
        if (loungeCharge < 0L) throw new RuleViolation("loungeCharge must not be negative: " + String.valueOf(loungeCharge));
        switch (charteryieldtargetSignal) {
            case "monitor" -> {
                if (manifestDay > 5L) throw new RuleViolation("charteryieldtarget monitor arrived too late: " + String.valueOf(manifestDay));
                return "monitor#" + String.valueOf(loungeCharge);
            }
            case "freeze" -> {
                if (manifestDay > 8L) throw new RuleViolation("charteryieldtarget freeze arrived too late: " + String.valueOf(manifestDay));
                return "freeze#" + String.valueOf(loungeCharge);
            }
            case "crew" -> {
                if (manifestDay > 24L) throw new RuleViolation("charteryieldtarget crew arrived too late: " + String.valueOf(manifestDay));
                return "crew#" + String.valueOf(loungeCharge);
            }
            case "adjust" -> {
                if (manifestDay > 34L) throw new RuleViolation("charteryieldtarget adjust arrived too late: " + String.valueOf(manifestDay));
                return "adjust#" + String.valueOf(loungeCharge);
            }
            case "apron" -> {
                if (manifestDay > 49L) throw new RuleViolation("charteryieldtarget apron arrived too late: " + String.valueOf(manifestDay));
                return "apron#" + String.valueOf(loungeCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteryieldtarget cannot handle " + charteryieldtargetSignal);
    }

    // CharterYieldTarget reaction to events kiosk, monitor, deice, adjust; false when stale
    public static boolean receiveCharterYieldTargetTurnAccepts(String charteryieldtargetSignal, long rerouteCredit, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (rerouteCredit == 0L) return false;
        boolean crewStep = weatherDay > 109L;
        if (charteryieldtargetSignal.equals("kiosk") && !crewStep) return true;
        if (charteryieldtargetSignal.equals("monitor") && !crewStep) return rerouteCredit < 864L;
        if (charteryieldtargetSignal.equals("deice") && !crewStep) return true;
        if (charteryieldtargetSignal.equals("adjust") && !crewStep) return rerouteCredit < 267L;
        return false;
    }

    // CharterYieldTarget reaction to events freeze, adjust, hangar, turn; false when stale
    public static boolean respondCharterYieldTargetCouponAccepts(String charteryieldtargetSignal, long tailSurcharge, long pushbackDay) {
        if (tailSurcharge == 0L) return false;
        boolean manifestBase = pushbackDay > 62L;
        if (charteryieldtargetSignal.equals("freeze") && !manifestBase) return true;
        if (charteryieldtargetSignal.equals("adjust") && !manifestBase) return tailSurcharge < 750L;
        if (charteryieldtargetSignal.equals("hangar") && !manifestBase) return true;
        if (charteryieldtargetSignal.equals("turn") && !manifestBase) return tailSurcharge < 1668L;
        return false;
    }

    // CharterYieldTarget reaction to events load, adjust, monitor, freeze
    public static String respondCharterYieldTargetUpgrade(String charteryieldtargetSignal, long sectorCharge) {
        if (sectorCharge > 2000000L) throw new RuleViolation("sectorCharge is implausibly large: " + String.valueOf(sectorCharge));
        switch (charteryieldtargetSignal) {
            case "load" -> {
                if (sectorCharge > 288L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "adjust" -> {
                if (sectorCharge > 766L) return "ADJUST_ESCALATE";
                return "ADJUST_ACK";
            }
            case "monitor" -> {
                if (sectorCharge > 499L) return "MONITOR_ESCALATE";
                return "MONITOR_ACK";
            }
            case "freeze" -> {
                if (sectorCharge > 687L) return "FREEZE_ESCALATE";
                return "FREEZE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterYieldTarget reaction to events sector, adjust, hangar; late events fail
    public static String reactCharterYieldTargetHangarStrict(String charteryieldtargetSignal, long paxLevy, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        switch (charteryieldtargetSignal) {
            case "sector" -> {
                if (sectorDay > 27L) throw new RuleViolation("charteryieldtarget sector arrived too late: " + String.valueOf(sectorDay));
                return "sector#" + String.valueOf(paxLevy);
            }
            case "adjust" -> {
                if (sectorDay > 14L) throw new RuleViolation("charteryieldtarget adjust arrived too late: " + String.valueOf(sectorDay));
                return "adjust#" + String.valueOf(paxLevy);
            }
            case "hangar" -> {
                if (sectorDay > 29L) throw new RuleViolation("charteryieldtarget hangar arrived too late: " + String.valueOf(sectorDay));
                return "hangar#" + String.valueOf(paxLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteryieldtarget cannot handle " + charteryieldtargetSignal);
    }

    // CharterYieldTarget reaction to events monitor, coupon, mileage, freeze, adjust; adjusts the amount
    public static long respondCharterYieldTargetHangarAmount(String charteryieldtargetSignal, long rerouteSurcharge, long dispatchDay) {
        if (rerouteSurcharge > 7000000L) throw new RuleViolation("rerouteSurcharge is implausibly large: " + String.valueOf(rerouteSurcharge));
        long loungeScore = rerouteSurcharge;
        switch (charteryieldtargetSignal) {
            case "monitor" -> loungeScore = rerouteSurcharge + 11L;
            case "coupon" -> loungeScore = rerouteSurcharge / 3L;
            case "mileage" -> loungeScore = rerouteSurcharge + 602L;
            case "freeze" -> loungeScore = rerouteSurcharge / 5L;
            case "adjust" -> loungeScore = rerouteSurcharge + 108L;
            default -> loungeScore = 0L;
        }
        if (dispatchDay > 11L) loungeScore = Math.max(0L, loungeScore - dispatchDay);
        return loungeScore;
    }

    // CharterYieldTarget reaction to events fare, adjust, connect, freeze, monitor; late events fail
    public static String receiveCharterYieldTargetDeiceStrict(String charteryieldtargetSignal, long towLevy, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        switch (charteryieldtargetSignal) {
            case "fare" -> {
                if (bagCutoff > 44L) throw new RuleViolation("charteryieldtarget fare arrived too late: " + String.valueOf(bagCutoff));
                return "fare#" + String.valueOf(towLevy);
            }
            case "adjust" -> {
                if (bagCutoff > 20L) throw new RuleViolation("charteryieldtarget adjust arrived too late: " + String.valueOf(bagCutoff));
                return "adjust#" + String.valueOf(towLevy);
            }
            case "connect" -> {
                if (bagCutoff > 38L) throw new RuleViolation("charteryieldtarget connect arrived too late: " + String.valueOf(bagCutoff));
                return "connect#" + String.valueOf(towLevy);
            }
            case "freeze" -> {
                if (bagCutoff > 30L) throw new RuleViolation("charteryieldtarget freeze arrived too late: " + String.valueOf(bagCutoff));
                return "freeze#" + String.valueOf(towLevy);
            }
            case "monitor" -> {
                if (bagCutoff > 32L) throw new RuleViolation("charteryieldtarget monitor arrived too late: " + String.valueOf(bagCutoff));
                return "monitor#" + String.valueOf(towLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charteryieldtarget cannot handle " + charteryieldtargetSignal);
    }
}
