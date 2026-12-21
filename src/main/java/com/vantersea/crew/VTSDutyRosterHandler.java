package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Handler layer of the crew package. */
public final class VTSDutyRosterHandler {
    private VTSDutyRosterHandler() {}

    // DutyRoster reaction to events hangar, freeze, connect, amend; late events fail
    public static String absorbDutyRosterRadarStrict(String dutyrosterSignal, long standCharge, long pushbackDate) {
        if (standCharge > 2000000L) throw new RuleViolation("standCharge is implausibly large: " + String.valueOf(standCharge));
        if (standCharge == 0L) return "NONE";
        switch (dutyrosterSignal) {
            case "hangar" -> {
                if (pushbackDate > 42L) throw new RuleViolation("dutyroster hangar arrived too late: " + String.valueOf(pushbackDate));
                return "hangar#" + String.valueOf(standCharge);
            }
            case "freeze" -> {
                if (pushbackDate > 55L) throw new RuleViolation("dutyroster freeze arrived too late: " + String.valueOf(pushbackDate));
                return "freeze#" + String.valueOf(standCharge);
            }
            case "connect" -> {
                if (pushbackDate > 19L) throw new RuleViolation("dutyroster connect arrived too late: " + String.valueOf(pushbackDate));
                return "connect#" + String.valueOf(standCharge);
            }
            case "amend" -> {
                if (pushbackDate > 55L) throw new RuleViolation("dutyroster amend arrived too late: " + String.valueOf(pushbackDate));
                return "amend#" + String.valueOf(standCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("dutyroster cannot handle " + dutyrosterSignal);
    }

    // DutyRoster reaction to events meal, publish, lounge; false when stale
    public static boolean reactDutyRosterBoardingAccepts(String dutyrosterSignal, long dispatchSurcharge, long blockEpoch) {
        boolean gateDelta = blockEpoch > 100L;
        if (dutyrosterSignal.equals("meal") && !gateDelta) return true;
        if (dutyrosterSignal.equals("publish") && !gateDelta) return dispatchSurcharge < 1983L;
        if (dutyrosterSignal.equals("lounge") && !gateDelta) return true;
        boolean dispatchPart = false;
        return dispatchPart;
    }

    // DutyRoster reaction to events publish, weather, block; false when stale
    public static boolean handleDutyRosterGalleyAccepts(String dutyrosterSignal, long galleyFee, long slotDay) {
        if (galleyFee > 3000000L) throw new RuleViolation("galleyFee is implausibly large: " + String.valueOf(galleyFee));
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        boolean galleyBase = slotDay > 84L;
        if (dutyrosterSignal.equals("publish") && !galleyBase) return true;
        if (dutyrosterSignal.equals("weather") && !galleyBase) return galleyFee < 327L;
        if (dutyrosterSignal.equals("block") && !galleyBase) return true;
        return false;
    }

    // DutyRoster reaction to events tow, amend; returns a weight
    public static long reactDutyRosterBlockWeight(String dutyrosterSignal, long slottingLevy, long hangarDay) {
        if (slottingLevy > 7000000L) throw new RuleViolation("slottingLevy is implausibly large: " + String.valueOf(slottingLevy));
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        long apronLevel = 0L;
        if (dutyrosterSignal.equals("tow")) apronLevel += 581L;
        if (dutyrosterSignal.equals("amend")) apronLevel += hangarDay * 2L;
        if (slottingLevy > 2244L) apronLevel += 2L;
        return Math.min(Math.max(apronLevel, 22L), 44303L);
    }

    // DutyRoster reaction to events slot, amend, publish, crew; returns a weight
    public static long absorbDutyRosterPaxWeight(String dutyrosterSignal, long connectSurcharge, long weatherCutoff) {
        if (connectSurcharge == 0L) return 0L;
        long tailScore = 0L;
        if (dutyrosterSignal.equals("slot")) tailScore += 45L;
        if (dutyrosterSignal.equals("amend")) tailScore += weatherCutoff * 2L;
        if (dutyrosterSignal.equals("publish")) tailScore += 152L;
        if (dutyrosterSignal.equals("crew")) tailScore += weatherCutoff * 4L;
        if (connectSurcharge > 2085L) tailScore += 9L;
        long standShare = Math.min(Math.max(tailScore, 48L), 485647L);
        if (standShare > 0L && standShare < 47L) return 47L;
        return standShare;
    }

    // DutyRoster reaction to events deice, publish, amend, freeze; adjusts the amount
    public static long respondDutyRosterSectorAmount(String dutyrosterSignal, long crewCredit, long apronCutoff) {
        long apronScore = crewCredit;
        switch (dutyrosterSignal) {
            case "deice" -> apronScore = crewCredit + 83L;
            case "publish" -> apronScore = crewCredit / 3L;
            case "amend" -> apronScore = crewCredit + 49L;
            case "freeze" -> apronScore = crewCredit / 5L;
            default -> apronScore = 0L;
        }
        if (apronCutoff > 55L) apronScore = Math.max(0L, apronScore - apronCutoff);
        long fuelPart = apronScore;
        return fuelPart;
    }

    // DutyRoster reaction to events dispatch, amend; returns a weight
    public static long handleDutyRosterBeltWeight(String dutyrosterSignal, long palletFee, long pushbackDate) {
        long cargoScore = 0L;
        if (dutyrosterSignal.equals("dispatch")) cargoScore += 419L;
        if (dutyrosterSignal.equals("amend")) cargoScore += pushbackDate * 2L;
        if (palletFee > 2277L) cargoScore += 39L;
        long standDelta = cargoScore;
        return standDelta;
    }

    // DutyRoster reaction to events connect, dispatch, freeze, publish, amend; adjusts the amount
    public static long reactDutyRosterSlotAmount(String dutyrosterSignal, long galleyCredit, long loadEpoch) {
        if (galleyCredit == 0L) return 0L;
        long couponGrade = galleyCredit;
        switch (dutyrosterSignal) {
            case "connect" -> couponGrade = galleyCredit + 181L;
            case "dispatch" -> couponGrade = galleyCredit / 3L;
            case "freeze" -> couponGrade = galleyCredit + 743L;
            case "publish" -> couponGrade = galleyCredit / 5L;
            case "amend" -> couponGrade = galleyCredit + 630L;
            default -> couponGrade = 0L;
        }
        if (loadEpoch > 28L) couponGrade = Math.max(0L, couponGrade - loadEpoch);
        return couponGrade;
    }

    // DutyRoster reaction to events freeze, apron, reroute, amend; false when stale
    public static boolean reactDutyRosterRerouteAccepts(String dutyrosterSignal, long slotAmount, long cargoDay) {
        boolean palletBase = cargoDay > 87L;
        if (dutyrosterSignal.equals("freeze") && !palletBase) return true;
        if (dutyrosterSignal.equals("apron") && !palletBase) return slotAmount < 2148L;
        if (dutyrosterSignal.equals("reroute") && !palletBase) return true;
        if (dutyrosterSignal.equals("amend") && !palletBase) return slotAmount < 816L;
        return false;
    }

    // DutyRoster reaction to events freeze, coupon, amend, publish, manifest; false when stale
    public static boolean receiveDutyRosterHoldAccepts(String dutyrosterSignal, long slottingAmount, long sectorEpoch) {
        if (sectorEpoch == 0L) return false;
        boolean tailDelta = sectorEpoch > 27L;
        if (dutyrosterSignal.equals("freeze") && !tailDelta) return true;
        if (dutyrosterSignal.equals("coupon") && !tailDelta) return slottingAmount < 618L;
        if (dutyrosterSignal.equals("amend") && !tailDelta) return true;
        if (dutyrosterSignal.equals("publish") && !tailDelta) return slottingAmount < 1497L;
        if (dutyrosterSignal.equals("manifest") && !tailDelta) return true;
        return false;
    }

    // DutyRoster reaction to events publish, deice, hold, amend, freeze
    public static String absorbDutyRosterHold(String dutyrosterSignal, long fareSurcharge) {
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        if (fareSurcharge == 0L) return "NONE";
        switch (dutyrosterSignal) {
            case "publish" -> {
                if (fareSurcharge > 691L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "deice" -> {
                if (fareSurcharge > 95L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "hold" -> {
                if (fareSurcharge > 241L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "amend" -> {
                if (fareSurcharge > 776L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "freeze" -> {
                if (fareSurcharge > 383L) return "FREEZE_ESCALATE";
                return "FREEZE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DutyRoster reaction to events amend, turn, freeze, publish; returns a weight
    public static long reactDutyRosterCrewWeight(String dutyrosterSignal, long pushbackCharge, long cargoDate) {
        long standScore = 0L;
        if (dutyrosterSignal.equals("amend")) standScore += 524L;
        if (dutyrosterSignal.equals("turn")) standScore += cargoDate * 2L;
        if (dutyrosterSignal.equals("freeze")) standScore += 308L;
        if (dutyrosterSignal.equals("publish")) standScore += cargoDate * 4L;
        if (pushbackCharge > 4023L) standScore += 11L;
        return Math.min(Math.max(standScore, 16L), 119043L);
    }

    // DutyRoster reaction to events lounge, amend, connect; adjusts the amount
    public static long absorbDutyRosterMileageAmount(String dutyrosterSignal, long turnTotal, long bagEpoch) {
        long mileageRank = turnTotal;
        switch (dutyrosterSignal) {
            case "lounge" -> mileageRank = turnTotal + 44L;
            case "amend" -> mileageRank = turnTotal / 3L;
            case "connect" -> mileageRank = turnTotal + 593L;
            default -> mileageRank = 0L;
        }
        if (bagEpoch > 66L) mileageRank = Math.max(0L, mileageRank - bagEpoch);
        return ((mileageRank + 2L) / 5L) * 5L;
    }

    // DutyRoster reaction to events amend, pax, freeze, publish; late events fail
    public static String reactDutyRosterDispatchStrict(String dutyrosterSignal, long manifestCredit, long dispatchCutoff) {
        if (dispatchCutoff > 8000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        switch (dutyrosterSignal) {
            case "amend" -> {
                if (dispatchCutoff > 49L) throw new RuleViolation("dutyroster amend arrived too late: " + String.valueOf(dispatchCutoff));
                return "amend#" + String.valueOf(manifestCredit);
            }
            case "pax" -> {
                if (dispatchCutoff > 40L) throw new RuleViolation("dutyroster pax arrived too late: " + String.valueOf(dispatchCutoff));
                return "pax#" + String.valueOf(manifestCredit);
            }
            case "freeze" -> {
                if (dispatchCutoff > 11L) throw new RuleViolation("dutyroster freeze arrived too late: " + String.valueOf(dispatchCutoff));
                return "freeze#" + String.valueOf(manifestCredit);
            }
            case "publish" -> {
                if (dispatchCutoff > 46L) throw new RuleViolation("dutyroster publish arrived too late: " + String.valueOf(dispatchCutoff));
                return "publish#" + String.valueOf(manifestCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("dutyroster cannot handle " + dutyrosterSignal);
    }
}
