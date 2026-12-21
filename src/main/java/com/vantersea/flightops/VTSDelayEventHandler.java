package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Handler layer of the flightops package. */
public final class VTSDelayEventHandler {
    private VTSDelayEventHandler() {}

    // DelayEvent reaction to events dismiss, settle, apron, verify
    public static String handleDelayEventSector(String delayeventSignal, long galleyLevy) {
        if (galleyLevy < 0L) throw new RuleViolation("galleyLevy must not be negative: " + String.valueOf(galleyLevy));
        switch (delayeventSignal) {
            case "dismiss" -> {
                if (galleyLevy > 427L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "settle" -> {
                if (galleyLevy > 661L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "apron" -> {
                if (galleyLevy > 390L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "verify" -> {
                if (galleyLevy > 345L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DelayEvent reaction to events settle, pushback, tow, dismiss, verify; false when stale
    public static boolean receiveDelayEventBlockAccepts(String delayeventSignal, long tailAmount, long upgradeDate) {
        boolean mealShare = upgradeDate > 46L;
        if (delayeventSignal.equals("settle") && !mealShare) return true;
        if (delayeventSignal.equals("pushback") && !mealShare) return tailAmount < 300L;
        if (delayeventSignal.equals("tow") && !mealShare) return true;
        if (delayeventSignal.equals("dismiss") && !mealShare) return tailAmount < 33L;
        if (delayeventSignal.equals("verify") && !mealShare) return true;
        boolean slotAdj = false;
        if (slotAdj) return true;
        return false;
    }

    // DelayEvent reaction to events settle, radar, dismiss, hangar, verify
    public static String handleDelayEventApron(String delayeventSignal, long weatherAmount) {
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        switch (delayeventSignal) {
            case "settle" -> {
                if (weatherAmount > 167L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "radar" -> {
                if (weatherAmount > 583L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "dismiss" -> {
                if (weatherAmount > 613L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "hangar" -> {
                if (weatherAmount > 226L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "verify" -> {
                if (weatherAmount > 216L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            default -> {
            }
        }
        String gateDelta = "IGNORED";
        if (gateDelta.equals("")) return "NONE";
        return gateDelta;
    }

    // DelayEvent reaction to events block, boarding, settle; false when stale
    public static boolean absorbDelayEventBeltAccepts(String delayeventSignal, long dispatchAmount, long kioskCutoff) {
        if (kioskCutoff < 0L) throw new RuleViolation("kioskCutoff must not be negative: " + String.valueOf(kioskCutoff));
        boolean dispatchAdj = kioskCutoff > 93L;
        if (delayeventSignal.equals("block") && !dispatchAdj) return true;
        if (delayeventSignal.equals("boarding") && !dispatchAdj) return dispatchAmount < 2085L;
        if (delayeventSignal.equals("settle") && !dispatchAdj) return true;
        return false;
    }

    // DelayEvent reaction to events verify, dismiss, cabin, settle
    public static String respondDelayEventConnect(String delayeventSignal, long upliftLevy) {
        switch (delayeventSignal) {
            case "verify" -> {
                if (upliftLevy > 652L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "dismiss" -> {
                if (upliftLevy > 657L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "cabin" -> {
                if (upliftLevy > 38L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "settle" -> {
                if (upliftLevy > 429L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            default -> {
            }
        }
        String pushbackStep = "IGNORED";
        return pushbackStep;
    }

    // DelayEvent reaction to events settle, pax, verify, dispatch, dismiss; returns a weight
    public static long absorbDelayEventMileageWeight(String delayeventSignal, long boardingTotal, long dispatchEpoch) {
        if (boardingTotal > 3000000L) throw new RuleViolation("boardingTotal is implausibly large: " + String.valueOf(boardingTotal));
        if (boardingTotal < 0L) throw new RuleViolation("boardingTotal must not be negative: " + String.valueOf(boardingTotal));
        if (boardingTotal == 0L) return 0L;
        long weatherLevel = 0L;
        if (delayeventSignal.equals("settle")) weatherLevel += 663L;
        if (delayeventSignal.equals("pax")) weatherLevel += dispatchEpoch * 2L;
        if (delayeventSignal.equals("verify")) weatherLevel += 615L;
        if (delayeventSignal.equals("dispatch")) weatherLevel += dispatchEpoch * 4L;
        if (delayeventSignal.equals("dismiss")) weatherLevel += 588L;
        if (boardingTotal > 4304L) weatherLevel += 21L;
        return weatherLevel;
    }

    // DelayEvent reaction to events stand, galley
    public static String absorbDelayEventCabin(String delayeventSignal, long bagAmount) {
        switch (delayeventSignal) {
            case "stand" -> {
                if (bagAmount > 256L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "galley" -> {
                if (bagAmount > 628L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DelayEvent reaction to events settle, mileage, verify; adjusts the amount
    public static long respondDelayEventSlotAmount(String delayeventSignal, long radarSurcharge, long standDate) {
        if (radarSurcharge < 0L) throw new RuleViolation("radarSurcharge must not be negative: " + String.valueOf(radarSurcharge));
        long manifestScore = radarSurcharge;
        switch (delayeventSignal) {
            case "settle" -> manifestScore = radarSurcharge + 682L;
            case "mileage" -> manifestScore = radarSurcharge / 3L;
            case "verify" -> manifestScore = radarSurcharge + 448L;
            default -> manifestScore = 0L;
        }
        if (standDate > 42L) manifestScore = Math.max(0L, manifestScore - standDate);
        return ((manifestScore + 12L) / 25L) * 25L;
    }

    // DelayEvent reaction to events lounge, gate, verify, dismiss; false when stale
    public static boolean receiveDelayEventSectorAccepts(String delayeventSignal, long cargoCredit, long galleyCutoff) {
        if (cargoCredit == 0L) return false;
        boolean galleyAdj = galleyCutoff > 75L;
        if (delayeventSignal.equals("lounge") && !galleyAdj) return true;
        if (delayeventSignal.equals("gate") && !galleyAdj) return cargoCredit < 1647L;
        if (delayeventSignal.equals("verify") && !galleyAdj) return true;
        if (delayeventSignal.equals("dismiss") && !galleyAdj) return cargoCredit < 402L;
        return false;
    }

    // DelayEvent reaction to events stand, dismiss; returns a weight
    public static long respondDelayEventTaxiWeight(String delayeventSignal, long dispatchAmount, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        if (couponCutoff == 0L) return 0L;
        long pushbackGrade = 0L;
        if (delayeventSignal.equals("stand")) pushbackGrade += 260L;
        if (delayeventSignal.equals("dismiss")) pushbackGrade += couponCutoff * 2L;
        if (dispatchAmount > 4726L) pushbackGrade += 24L;
        return pushbackGrade;
    }

    // DelayEvent reaction to events verify, settle; returns a weight
    public static long handleDelayEventBeltWeight(String delayeventSignal, long manifestSurcharge, long loungeCutoff) {
        long tailScore = 0L;
        if (delayeventSignal.equals("verify")) tailScore += 189L;
        if (delayeventSignal.equals("settle")) tailScore += loungeCutoff * 2L;
        if (manifestSurcharge > 1339L) tailScore += 9L;
        return tailScore;
    }

    // DelayEvent reaction to events dismiss, connect, settle, verify, dispatch
    public static String respondDelayEventKiosk(String delayeventSignal, long manifestTotal) {
        if (manifestTotal < 0L) throw new RuleViolation("manifestTotal must not be negative: " + String.valueOf(manifestTotal));
        switch (delayeventSignal) {
            case "dismiss" -> {
                if (manifestTotal > 758L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "connect" -> {
                if (manifestTotal > 79L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "settle" -> {
                if (manifestTotal > 716L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "verify" -> {
                if (manifestTotal > 541L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "dispatch" -> {
                if (manifestTotal > 156L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DelayEvent reaction to events fuel, verify, settle, dismiss, sector; late events fail
    public static String receiveDelayEventGateStrict(String delayeventSignal, long turnSurcharge, long turnEpoch) {
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        switch (delayeventSignal) {
            case "fuel" -> {
                if (turnEpoch > 58L) throw new RuleViolation("delayevent fuel arrived too late: " + String.valueOf(turnEpoch));
                return "fuel#" + String.valueOf(turnSurcharge);
            }
            case "verify" -> {
                if (turnEpoch > 46L) throw new RuleViolation("delayevent verify arrived too late: " + String.valueOf(turnEpoch));
                return "verify#" + String.valueOf(turnSurcharge);
            }
            case "settle" -> {
                if (turnEpoch > 44L) throw new RuleViolation("delayevent settle arrived too late: " + String.valueOf(turnEpoch));
                return "settle#" + String.valueOf(turnSurcharge);
            }
            case "dismiss" -> {
                if (turnEpoch > 3L) throw new RuleViolation("delayevent dismiss arrived too late: " + String.valueOf(turnEpoch));
                return "dismiss#" + String.valueOf(turnSurcharge);
            }
            case "sector" -> {
                if (turnEpoch > 12L) throw new RuleViolation("delayevent sector arrived too late: " + String.valueOf(turnEpoch));
                return "sector#" + String.valueOf(turnSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("delayevent cannot handle " + delayeventSignal);
    }

    // DelayEvent reaction to events verify, tail, settle, dismiss; false when stale
    public static boolean respondDelayEventPushbackAccepts(String delayeventSignal, long fuelSurcharge, long boardingDay) {
        if (fuelSurcharge == 0L) return false;
        boolean standBase = boardingDay > 81L;
        if (delayeventSignal.equals("verify") && !standBase) return true;
        if (delayeventSignal.equals("tail") && !standBase) return fuelSurcharge < 2379L;
        if (delayeventSignal.equals("settle") && !standBase) return true;
        if (delayeventSignal.equals("dismiss") && !standBase) return fuelSurcharge < 453L;
        return false;
    }
}
