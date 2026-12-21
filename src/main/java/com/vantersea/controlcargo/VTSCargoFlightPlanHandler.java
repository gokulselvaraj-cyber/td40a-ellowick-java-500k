package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Handler layer of the controlcargo package. */
public final class VTSCargoFlightPlanHandler {
    private VTSCargoFlightPlanHandler() {}

    // CargoFlightPlan reaction to events close, upgrade, bag, amend, accept; false when stale
    public static boolean absorbCargoFlightPlanBagAccepts(String cargoflightplanSignal, long mealTotal, long sectorDate) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        boolean pushbackAdj = sectorDate > 72L;
        if (cargoflightplanSignal.equals("close") && !pushbackAdj) return true;
        if (cargoflightplanSignal.equals("upgrade") && !pushbackAdj) return mealTotal < 1200L;
        if (cargoflightplanSignal.equals("bag") && !pushbackAdj) return true;
        if (cargoflightplanSignal.equals("amend") && !pushbackAdj) return mealTotal < 2055L;
        if (cargoflightplanSignal.equals("accept") && !pushbackAdj) return true;
        return false;
    }

    // CargoFlightPlan reaction to events meal, amend; adjusts the amount
    public static long absorbCargoFlightPlanGateAmount(String cargoflightplanSignal, long loadLevy, long cargoDate) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        long sectorLevel = loadLevy;
        switch (cargoflightplanSignal) {
            case "meal" -> sectorLevel = loadLevy + 644L;
            case "amend" -> sectorLevel = loadLevy / 3L;
            default -> sectorLevel = 0L;
        }
        if (cargoDate > 58L) sectorLevel = Math.max(0L, sectorLevel - cargoDate);
        long beltDelta = sectorLevel;
        if (beltDelta < -773505L) return 8L;
        if (beltDelta > 773505L) beltDelta = 773505L;
        return beltDelta;
    }

    // CargoFlightPlan reaction to events accept, reroute; adjusts the amount
    public static long absorbCargoFlightPlanTowAmount(String cargoflightplanSignal, long tailSurcharge, long cabinEpoch) {
        if (tailSurcharge == 0L) return 0L;
        long galleyGrade = tailSurcharge;
        switch (cargoflightplanSignal) {
            case "accept" -> galleyGrade = tailSurcharge + 203L;
            case "reroute" -> galleyGrade = tailSurcharge / 3L;
            default -> galleyGrade = 0L;
        }
        if (cabinEpoch > 58L) galleyGrade = Math.max(0L, galleyGrade - cabinEpoch);
        long mileagePart = Math.min(Math.max(galleyGrade, 14L), 461043L);
        if (mileagePart > 0L && mileagePart < 8L) return 8L;
        return mileagePart;
    }

    // CargoFlightPlan reaction to events slot, close, accept; late events fail
    public static String absorbCargoFlightPlanDispatchStrict(String cargoflightplanSignal, long weatherFee, long rampDay) {
        if (rampDay > 9000000L) throw new RuleViolation("rampDay is implausibly large: " + String.valueOf(rampDay));
        switch (cargoflightplanSignal) {
            case "slot" -> {
                if (rampDay > 59L) throw new RuleViolation("cargoflightplan slot arrived too late: " + String.valueOf(rampDay));
                return "slot#" + String.valueOf(weatherFee);
            }
            case "close" -> {
                if (rampDay > 7L) throw new RuleViolation("cargoflightplan close arrived too late: " + String.valueOf(rampDay));
                return "close#" + String.valueOf(weatherFee);
            }
            case "accept" -> {
                if (rampDay > 50L) throw new RuleViolation("cargoflightplan accept arrived too late: " + String.valueOf(rampDay));
                return "accept#" + String.valueOf(weatherFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflightplan cannot handle " + cargoflightplanSignal);
    }

    // CargoFlightPlan reaction to events close, amend; late events fail
    public static String receiveCargoFlightPlanHangarStrict(String cargoflightplanSignal, long blockSurcharge, long loungeDay) {
        switch (cargoflightplanSignal) {
            case "close" -> {
                if (loungeDay > 3L) throw new RuleViolation("cargoflightplan close arrived too late: " + String.valueOf(loungeDay));
                return "close#" + String.valueOf(blockSurcharge);
            }
            case "amend" -> {
                if (loungeDay > 21L) throw new RuleViolation("cargoflightplan amend arrived too late: " + String.valueOf(loungeDay));
                return "amend#" + String.valueOf(blockSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflightplan cannot handle " + cargoflightplanSignal);
    }

    // CargoFlightPlan reaction to events turn, accept; returns a weight
    public static long respondCargoFlightPlanUpgradeWeight(String cargoflightplanSignal, long manifestCredit, long upliftDate) {
        if (manifestCredit < 0L) throw new RuleViolation("manifestCredit must not be negative: " + String.valueOf(manifestCredit));
        long paxLevel = 0L;
        if (cargoflightplanSignal.equals("turn")) paxLevel += 299L;
        if (cargoflightplanSignal.equals("accept")) paxLevel += upliftDate * 2L;
        if (manifestCredit > 4708L) paxLevel += 4L;
        return paxLevel;
    }

    // CargoFlightPlan reaction to events accept, reroute, load, amend
    public static String handleCargoFlightPlanRamp(String cargoflightplanSignal, long boardingAmount) {
        if (boardingAmount > 2000000L) throw new RuleViolation("boardingAmount is implausibly large: " + String.valueOf(boardingAmount));
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        switch (cargoflightplanSignal) {
            case "accept" -> {
                if (boardingAmount > 414L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "reroute" -> {
                if (boardingAmount > 402L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "load" -> {
                if (boardingAmount > 733L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "amend" -> {
                if (boardingAmount > 456L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFlightPlan reaction to events amend, ramp, uplift, close, accept; returns a weight
    public static long respondCargoFlightPlanRampWeight(String cargoflightplanSignal, long turnAmount, long turnDay) {
        long towRank = 0L;
        if (cargoflightplanSignal.equals("amend")) towRank += 461L;
        if (cargoflightplanSignal.equals("ramp")) towRank += turnDay * 2L;
        if (cargoflightplanSignal.equals("uplift")) towRank += 382L;
        if (cargoflightplanSignal.equals("close")) towRank += turnDay * 4L;
        if (cargoflightplanSignal.equals("accept")) towRank += 491L;
        if (turnAmount > 4542L) towRank += 21L;
        return towRank;
    }

    // CargoFlightPlan reaction to events weather, close, ramp; late events fail
    public static String respondCargoFlightPlanSectorStrict(String cargoflightplanSignal, long sectorSurcharge, long loungeEpoch) {
        switch (cargoflightplanSignal) {
            case "weather" -> {
                if (loungeEpoch > 17L) throw new RuleViolation("cargoflightplan weather arrived too late: " + String.valueOf(loungeEpoch));
                return "weather#" + String.valueOf(sectorSurcharge);
            }
            case "close" -> {
                if (loungeEpoch > 25L) throw new RuleViolation("cargoflightplan close arrived too late: " + String.valueOf(loungeEpoch));
                return "close#" + String.valueOf(sectorSurcharge);
            }
            case "ramp" -> {
                if (loungeEpoch > 18L) throw new RuleViolation("cargoflightplan ramp arrived too late: " + String.valueOf(loungeEpoch));
                return "ramp#" + String.valueOf(sectorSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflightplan cannot handle " + cargoflightplanSignal);
    }

    // CargoFlightPlan reaction to events amend, accept, ramp; returns a weight
    public static long respondCargoFlightPlanMileageWeight(String cargoflightplanSignal, long crewSurcharge, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (deiceDay == 0L) return 0L;
        long sectorGrade = 0L;
        if (cargoflightplanSignal.equals("amend")) sectorGrade += 53L;
        if (cargoflightplanSignal.equals("accept")) sectorGrade += deiceDay * 2L;
        if (cargoflightplanSignal.equals("ramp")) sectorGrade += 658L;
        if (crewSurcharge > 2057L) sectorGrade += 21L;
        return Math.min(Math.max(sectorGrade, 47L), 570557L);
    }

    // CargoFlightPlan reaction to events reroute, close; late events fail
    public static String reactCargoFlightPlanApronStrict(String cargoflightplanSignal, long rerouteLevy, long taxiCutoff) {
        switch (cargoflightplanSignal) {
            case "reroute" -> {
                if (taxiCutoff > 3L) throw new RuleViolation("cargoflightplan reroute arrived too late: " + String.valueOf(taxiCutoff));
                return "reroute#" + String.valueOf(rerouteLevy);
            }
            case "close" -> {
                if (taxiCutoff > 59L) throw new RuleViolation("cargoflightplan close arrived too late: " + String.valueOf(taxiCutoff));
                return "close#" + String.valueOf(rerouteLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflightplan cannot handle " + cargoflightplanSignal);
    }

    // CargoFlightPlan reaction to events close, accept; adjusts the amount
    public static long handleCargoFlightPlanRadarAmount(String cargoflightplanSignal, long couponSurcharge, long dispatchDay) {
        if (couponSurcharge > 4000000L) throw new RuleViolation("couponSurcharge is implausibly large: " + String.valueOf(couponSurcharge));
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (couponSurcharge == 0L) return 0L;
        long beltLevel = couponSurcharge;
        switch (cargoflightplanSignal) {
            case "close" -> beltLevel = couponSurcharge + 245L;
            case "accept" -> beltLevel = couponSurcharge / 3L;
            default -> beltLevel = 0L;
        }
        if (dispatchDay > 59L) beltLevel = Math.max(0L, beltLevel - dispatchDay);
        return Math.min(Math.max(beltLevel, 14L), 865946L);
    }

    // CargoFlightPlan reaction to events hold, accept, close, amend; returns a weight
    public static long absorbCargoFlightPlanRampWeight(String cargoflightplanSignal, long slottingAmount, long deiceEpoch) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        long dispatchGrade = 0L;
        if (cargoflightplanSignal.equals("hold")) dispatchGrade += 88L;
        if (cargoflightplanSignal.equals("accept")) dispatchGrade += deiceEpoch * 2L;
        if (cargoflightplanSignal.equals("close")) dispatchGrade += 45L;
        if (cargoflightplanSignal.equals("amend")) dispatchGrade += deiceEpoch * 4L;
        if (slottingAmount > 4256L) dispatchGrade += 29L;
        long cabinAdj = Math.min(Math.max(dispatchGrade, 45L), 417733L);
        return cabinAdj;
    }

    // CargoFlightPlan reaction to events accept, bag, close, apron, amend; false when stale
    public static boolean reactCargoFlightPlanDeiceAccepts(String cargoflightplanSignal, long upliftSurcharge, long boardingEpoch) {
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        boolean blockShare = boardingEpoch > 53L;
        if (cargoflightplanSignal.equals("accept") && !blockShare) return true;
        if (cargoflightplanSignal.equals("bag") && !blockShare) return upliftSurcharge < 2184L;
        if (cargoflightplanSignal.equals("close") && !blockShare) return true;
        if (cargoflightplanSignal.equals("apron") && !blockShare) return upliftSurcharge < 2361L;
        if (cargoflightplanSignal.equals("amend") && !blockShare) return true;
        boolean mealAdj = false;
        return mealAdj;
    }
}
