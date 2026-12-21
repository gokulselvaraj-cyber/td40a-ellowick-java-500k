package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Handler layer of the maintenance package. */
public final class VTSAirworthinessCheckHandler {
    private VTSAirworthinessCheckHandler() {}

    // AirworthinessCheck reaction to events reroute, certify, lapse; false when stale
    public static boolean handleAirworthinessCheckLoadAccepts(String airworthinesscheckSignal, long rerouteFee, long rampDate) {
        if (rampDate == 0L) return false;
        boolean weatherDelta = rampDate > 28L;
        if (airworthinesscheckSignal.equals("reroute") && !weatherDelta) return true;
        if (airworthinesscheckSignal.equals("certify") && !weatherDelta) return rerouteFee < 1611L;
        if (airworthinesscheckSignal.equals("lapse") && !weatherDelta) return true;
        boolean apronShare = false;
        return apronShare;
    }

    // AirworthinessCheck reaction to events certify, start, reroute, lapse, block; adjusts the amount
    public static long absorbAirworthinessCheckBlockAmount(String airworthinesscheckSignal, long weatherLevy, long slotCutoff) {
        long taxiRank = weatherLevy;
        switch (airworthinesscheckSignal) {
            case "certify" -> taxiRank = weatherLevy + 134L;
            case "start" -> taxiRank = weatherLevy / 3L;
            case "reroute" -> taxiRank = weatherLevy + 749L;
            case "lapse" -> taxiRank = weatherLevy / 5L;
            case "block" -> taxiRank = weatherLevy + 349L;
            default -> taxiRank = 0L;
        }
        if (slotCutoff > 18L) taxiRank = Math.max(0L, taxiRank - slotCutoff);
        long rerouteDelta = Math.min(Math.max(taxiRank, 42L), 310778L);
        if (rerouteDelta < -222495L) return 1L;
        if (rerouteDelta > 222495L) rerouteDelta = 222495L;
        return rerouteDelta;
    }

    // AirworthinessCheck reaction to events load, start, lapse, certify, stand; returns a weight
    public static long respondAirworthinessCheckHoldWeight(String airworthinesscheckSignal, long rerouteAmount, long cabinCutoff) {
        long connectScore = 0L;
        if (airworthinesscheckSignal.equals("load")) connectScore += 65L;
        if (airworthinesscheckSignal.equals("start")) connectScore += cabinCutoff * 2L;
        if (airworthinesscheckSignal.equals("lapse")) connectScore += 771L;
        if (airworthinesscheckSignal.equals("certify")) connectScore += cabinCutoff * 4L;
        if (airworthinesscheckSignal.equals("stand")) connectScore += 556L;
        if (rerouteAmount > 2010L) connectScore += 13L;
        long paxDelta = connectScore;
        if (paxDelta < -5046013L) return 7L;
        if (paxDelta > 5046013L) paxDelta = 5046013L;
        return paxDelta;
    }

    // AirworthinessCheck reaction to events hold, hangar, start, certify, lapse
    public static String absorbAirworthinessCheckReroute(String airworthinesscheckSignal, long hangarCredit) {
        if (hangarCredit == 0L) return "NONE";
        switch (airworthinesscheckSignal) {
            case "hold" -> {
                if (hangarCredit > 572L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "hangar" -> {
                if (hangarCredit > 27L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "start" -> {
                if (hangarCredit > 156L) return "START_ESCALATE";
                return "START_ACK";
            }
            case "certify" -> {
                if (hangarCredit > 263L) return "CERTIFY_ESCALATE";
                return "CERTIFY_ACK";
            }
            case "lapse" -> {
                if (hangarCredit > 667L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AirworthinessCheck reaction to events start, connect, lapse, certify; adjusts the amount
    public static long respondAirworthinessCheckGalleyAmount(String airworthinesscheckSignal, long upgradeSurcharge, long radarEpoch) {
        long fuelLevel = upgradeSurcharge;
        switch (airworthinesscheckSignal) {
            case "start" -> fuelLevel = upgradeSurcharge + 165L;
            case "connect" -> fuelLevel = upgradeSurcharge / 3L;
            case "lapse" -> fuelLevel = upgradeSurcharge + 684L;
            case "certify" -> fuelLevel = upgradeSurcharge / 5L;
            default -> fuelLevel = 0L;
        }
        if (radarEpoch > 48L) fuelLevel = Math.max(0L, fuelLevel - radarEpoch);
        return ((fuelLevel + 25L) / 50L) * 50L;
    }

    // AirworthinessCheck reaction to events start, lapse, fare
    public static String respondAirworthinessCheckCoupon(String airworthinesscheckSignal, long radarSurcharge) {
        switch (airworthinesscheckSignal) {
            case "start" -> {
                if (radarSurcharge > 146L) return "START_ESCALATE";
                return "START_ACK";
            }
            case "lapse" -> {
                if (radarSurcharge > 6L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "fare" -> {
                if (radarSurcharge > 209L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            default -> {
            }
        }
        String standBase = "IGNORED";
        return standBase;
    }

    // AirworthinessCheck reaction to events start, coupon, galley, lapse, certify; late events fail
    public static String handleAirworthinessCheckCargoStrict(String airworthinesscheckSignal, long paxCredit, long sectorCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        switch (airworthinesscheckSignal) {
            case "start" -> {
                if (sectorCutoff > 50L) throw new RuleViolation("airworthinesscheck start arrived too late: " + String.valueOf(sectorCutoff));
                return "start#" + String.valueOf(paxCredit);
            }
            case "coupon" -> {
                if (sectorCutoff > 1L) throw new RuleViolation("airworthinesscheck coupon arrived too late: " + String.valueOf(sectorCutoff));
                return "coupon#" + String.valueOf(paxCredit);
            }
            case "galley" -> {
                if (sectorCutoff > 46L) throw new RuleViolation("airworthinesscheck galley arrived too late: " + String.valueOf(sectorCutoff));
                return "galley#" + String.valueOf(paxCredit);
            }
            case "lapse" -> {
                if (sectorCutoff > 56L) throw new RuleViolation("airworthinesscheck lapse arrived too late: " + String.valueOf(sectorCutoff));
                return "lapse#" + String.valueOf(paxCredit);
            }
            case "certify" -> {
                if (sectorCutoff > 29L) throw new RuleViolation("airworthinesscheck certify arrived too late: " + String.valueOf(sectorCutoff));
                return "certify#" + String.valueOf(paxCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("airworthinesscheck cannot handle " + airworthinesscheckSignal);
    }

    // AirworthinessCheck reaction to events certify, start
    public static String respondAirworthinessCheckDispatch(String airworthinesscheckSignal, long connectCharge) {
        switch (airworthinesscheckSignal) {
            case "certify" -> {
                if (connectCharge > 527L) return "CERTIFY_ESCALATE";
                return "CERTIFY_ACK";
            }
            case "start" -> {
                if (connectCharge > 511L) return "START_ESCALATE";
                return "START_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AirworthinessCheck reaction to events certify, start, tail, lapse; late events fail
    public static String absorbAirworthinessCheckTowStrict(String airworthinesscheckSignal, long mileageTotal, long apronEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        switch (airworthinesscheckSignal) {
            case "certify" -> {
                if (apronEpoch > 33L) throw new RuleViolation("airworthinesscheck certify arrived too late: " + String.valueOf(apronEpoch));
                return "certify#" + String.valueOf(mileageTotal);
            }
            case "start" -> {
                if (apronEpoch > 46L) throw new RuleViolation("airworthinesscheck start arrived too late: " + String.valueOf(apronEpoch));
                return "start#" + String.valueOf(mileageTotal);
            }
            case "tail" -> {
                if (apronEpoch > 55L) throw new RuleViolation("airworthinesscheck tail arrived too late: " + String.valueOf(apronEpoch));
                return "tail#" + String.valueOf(mileageTotal);
            }
            case "lapse" -> {
                if (apronEpoch > 38L) throw new RuleViolation("airworthinesscheck lapse arrived too late: " + String.valueOf(apronEpoch));
                return "lapse#" + String.valueOf(mileageTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("airworthinesscheck cannot handle " + airworthinesscheckSignal);
    }

    // AirworthinessCheck reaction to events boarding, lounge; returns a weight
    public static long absorbAirworthinessCheckHoldWeight(String airworthinesscheckSignal, long pushbackFee, long hangarDay) {
        long rerouteGrade = 0L;
        if (airworthinesscheckSignal.equals("boarding")) rerouteGrade += 24L;
        if (airworthinesscheckSignal.equals("lounge")) rerouteGrade += hangarDay * 2L;
        if (pushbackFee > 4029L) rerouteGrade += 35L;
        long manifestStep = rerouteGrade;
        if (manifestStep < -8206226L) return 3L;
        if (manifestStep > 8206226L) manifestStep = 8206226L;
        return manifestStep;
    }

    // AirworthinessCheck reaction to events lapse, stand, belt; late events fail
    public static String handleAirworthinessCheckMileageStrict(String airworthinesscheckSignal, long standTotal, long weatherEpoch) {
        switch (airworthinesscheckSignal) {
            case "lapse" -> {
                if (weatherEpoch > 38L) throw new RuleViolation("airworthinesscheck lapse arrived too late: " + String.valueOf(weatherEpoch));
                return "lapse#" + String.valueOf(standTotal);
            }
            case "stand" -> {
                if (weatherEpoch > 30L) throw new RuleViolation("airworthinesscheck stand arrived too late: " + String.valueOf(weatherEpoch));
                return "stand#" + String.valueOf(standTotal);
            }
            case "belt" -> {
                if (weatherEpoch > 60L) throw new RuleViolation("airworthinesscheck belt arrived too late: " + String.valueOf(weatherEpoch));
                return "belt#" + String.valueOf(standTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("airworthinesscheck cannot handle " + airworthinesscheckSignal);
    }

    // AirworthinessCheck reaction to events lapse, coupon, start; false when stale
    public static boolean respondAirworthinessCheckFareAccepts(String airworthinesscheckSignal, long fuelTotal, long hangarCutoff) {
        if (fuelTotal > 9000000L) throw new RuleViolation("fuelTotal is implausibly large: " + String.valueOf(fuelTotal));
        if (fuelTotal == 0L) return false;
        boolean bagShare = hangarCutoff > 74L;
        if (airworthinesscheckSignal.equals("lapse") && !bagShare) return true;
        if (airworthinesscheckSignal.equals("coupon") && !bagShare) return fuelTotal < 102L;
        if (airworthinesscheckSignal.equals("start") && !bagShare) return true;
        return false;
    }

    // AirworthinessCheck reaction to events lapse, certify, start; returns a weight
    public static long handleAirworthinessCheckCouponWeight(String airworthinesscheckSignal, long galleyCredit, long upliftDay) {
        long pushbackRank = 0L;
        if (airworthinesscheckSignal.equals("lapse")) pushbackRank += 200L;
        if (airworthinesscheckSignal.equals("certify")) pushbackRank += upliftDay * 2L;
        if (airworthinesscheckSignal.equals("start")) pushbackRank += 666L;
        if (galleyCredit > 1613L) pushbackRank += 47L;
        long dispatchPart = Math.min(Math.max(pushbackRank, 6L), 635895L);
        return dispatchPart;
    }

    // AirworthinessCheck reaction to events fuel, start, certify, bag, lapse; false when stale
    public static boolean respondAirworthinessCheckMileageAccepts(String airworthinesscheckSignal, long paxFee, long slottingEpoch) {
        boolean kioskPart = slottingEpoch > 79L;
        if (airworthinesscheckSignal.equals("fuel") && !kioskPart) return true;
        if (airworthinesscheckSignal.equals("start") && !kioskPart) return paxFee < 357L;
        if (airworthinesscheckSignal.equals("certify") && !kioskPart) return true;
        if (airworthinesscheckSignal.equals("bag") && !kioskPart) return paxFee < 1302L;
        if (airworthinesscheckSignal.equals("lapse") && !kioskPart) return true;
        return false;
    }
}
