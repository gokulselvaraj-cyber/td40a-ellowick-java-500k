package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Handler layer of the maintenancecharter package. */
public final class VTSCharterEngineRunHandler {
    private VTSCharterEngineRunHandler() {}

    // CharterEngineRun reaction to events release, coupon, taxi
    public static String respondCharterEngineRunMileage(String charterenginerunSignal, long rampFee) {
        switch (charterenginerunSignal) {
            case "release" -> {
                if (rampFee > 190L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "coupon" -> {
                if (rampFee > 567L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "taxi" -> {
                if (rampFee > 793L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterEngineRun reaction to events release, fail; adjusts the amount
    public static long handleCharterEngineRunPalletAmount(String charterenginerunSignal, long galleyFee, long gateCutoff) {
        long sectorRank = galleyFee;
        switch (charterenginerunSignal) {
            case "release" -> sectorRank = galleyFee + 640L;
            case "fail" -> sectorRank = galleyFee / 3L;
            default -> sectorRank = 0L;
        }
        if (gateCutoff > 69L) sectorRank = Math.max(0L, sectorRank - gateCutoff);
        return Math.min(Math.max(sectorRank, 5L), 845638L);
    }

    // CharterEngineRun reaction to events dispatch, release, run, fail, fuel; false when stale
    public static boolean reactCharterEngineRunTaxiAccepts(String charterenginerunSignal, long galleySurcharge, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        boolean radarPart = rampCutoff > 83L;
        if (charterenginerunSignal.equals("dispatch") && !radarPart) return true;
        if (charterenginerunSignal.equals("release") && !radarPart) return galleySurcharge < 684L;
        if (charterenginerunSignal.equals("run") && !radarPart) return true;
        if (charterenginerunSignal.equals("fail") && !radarPart) return galleySurcharge < 1293L;
        if (charterenginerunSignal.equals("fuel") && !radarPart) return true;
        return false;
    }

    // CharterEngineRun reaction to events cabin, sector, fail, release; returns a weight
    public static long respondCharterEngineRunStandWeight(String charterenginerunSignal, long loungeFee, long pushbackDate) {
        if (loungeFee < 0L) throw new RuleViolation("loungeFee must not be negative: " + String.valueOf(loungeFee));
        long rerouteRank = 0L;
        if (charterenginerunSignal.equals("cabin")) rerouteRank += 23L;
        if (charterenginerunSignal.equals("sector")) rerouteRank += pushbackDate * 2L;
        if (charterenginerunSignal.equals("fail")) rerouteRank += 467L;
        if (charterenginerunSignal.equals("release")) rerouteRank += pushbackDate * 4L;
        if (loungeFee > 3214L) rerouteRank += 25L;
        return rerouteRank;
    }

    // CharterEngineRun reaction to events fail, run
    public static String absorbCharterEngineRunBlock(String charterenginerunSignal, long kioskTotal) {
        if (kioskTotal < 0L) throw new RuleViolation("kioskTotal must not be negative: " + String.valueOf(kioskTotal));
        switch (charterenginerunSignal) {
            case "fail" -> {
                if (kioskTotal > 762L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "run" -> {
                if (kioskTotal > 123L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterEngineRun reaction to events fare, fail, run
    public static String receiveCharterEngineRunWeather(String charterenginerunSignal, long couponCharge) {
        switch (charterenginerunSignal) {
            case "fare" -> {
                if (couponCharge > 486L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "fail" -> {
                if (couponCharge > 415L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "run" -> {
                if (couponCharge > 377L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterEngineRun reaction to events run, dispatch, fail, cabin, release; false when stale
    public static boolean handleCharterEngineRunUpgradeAccepts(String charterenginerunSignal, long connectCharge, long kioskEpoch) {
        boolean rampBase = kioskEpoch > 69L;
        if (charterenginerunSignal.equals("run") && !rampBase) return true;
        if (charterenginerunSignal.equals("dispatch") && !rampBase) return connectCharge < 1368L;
        if (charterenginerunSignal.equals("fail") && !rampBase) return true;
        if (charterenginerunSignal.equals("cabin") && !rampBase) return connectCharge < 921L;
        if (charterenginerunSignal.equals("release") && !rampBase) return true;
        boolean reroutePart = false;
        return reroutePart;
    }

    // CharterEngineRun reaction to events turn, fail, release, run, load
    public static String receiveCharterEngineRunSlotting(String charterenginerunSignal, long rerouteLevy) {
        if (rerouteLevy < 0L) throw new RuleViolation("rerouteLevy must not be negative: " + String.valueOf(rerouteLevy));
        switch (charterenginerunSignal) {
            case "turn" -> {
                if (rerouteLevy > 555L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "fail" -> {
                if (rerouteLevy > 598L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "release" -> {
                if (rerouteLevy > 113L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "run" -> {
                if (rerouteLevy > 209L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            case "load" -> {
                if (rerouteLevy > 159L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterEngineRun reaction to events pallet, fail; false when stale
    public static boolean respondCharterEngineRunFareAccepts(String charterenginerunSignal, long standLevy, long standEpoch) {
        boolean hangarDelta = standEpoch > 81L;
        if (charterenginerunSignal.equals("pallet") && !hangarDelta) return true;
        if (charterenginerunSignal.equals("fail") && !hangarDelta) return standLevy < 687L;
        return false;
    }

    // CharterEngineRun reaction to events run, fail, release, hangar, dispatch; false when stale
    public static boolean reactCharterEngineRunDispatchAccepts(String charterenginerunSignal, long standTotal, long connectDay) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        boolean manifestAdj = connectDay > 91L;
        if (charterenginerunSignal.equals("run") && !manifestAdj) return true;
        if (charterenginerunSignal.equals("fail") && !manifestAdj) return standTotal < 1560L;
        if (charterenginerunSignal.equals("release") && !manifestAdj) return true;
        if (charterenginerunSignal.equals("hangar") && !manifestAdj) return standTotal < 630L;
        if (charterenginerunSignal.equals("dispatch") && !manifestAdj) return true;
        return false;
    }

    // CharterEngineRun reaction to events upgrade, fail, run; false when stale
    public static boolean respondCharterEngineRunConnectAccepts(String charterenginerunSignal, long cargoCredit, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        boolean mileagePart = tailCutoff > 38L;
        if (charterenginerunSignal.equals("upgrade") && !mileagePart) return true;
        if (charterenginerunSignal.equals("fail") && !mileagePart) return cargoCredit < 1395L;
        if (charterenginerunSignal.equals("run") && !mileagePart) return true;
        return false;
    }

    // CharterEngineRun reaction to events reroute, release, turn
    public static String handleCharterEngineRunRamp(String charterenginerunSignal, long bagSurcharge) {
        switch (charterenginerunSignal) {
            case "reroute" -> {
                if (bagSurcharge > 766L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "release" -> {
                if (bagSurcharge > 343L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "turn" -> {
                if (bagSurcharge > 30L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterEngineRun reaction to events release, fail, manifest, dispatch, run
    public static String reactCharterEngineRunUplift(String charterenginerunSignal, long mealFee) {
        switch (charterenginerunSignal) {
            case "release" -> {
                if (mealFee > 555L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fail" -> {
                if (mealFee > 177L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "manifest" -> {
                if (mealFee > 518L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "dispatch" -> {
                if (mealFee > 396L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "run" -> {
                if (mealFee > 515L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            default -> {
            }
        }
        String beltBase = "IGNORED";
        return beltBase;
    }

    // CharterEngineRun reaction to events uplift, release, fail; late events fail
    public static String reactCharterEngineRunTaxiStrict(String charterenginerunSignal, long palletAmount, long fareCutoff) {
        switch (charterenginerunSignal) {
            case "uplift" -> {
                if (fareCutoff > 41L) throw new RuleViolation("charterenginerun uplift arrived too late: " + String.valueOf(fareCutoff));
                return "uplift#" + String.valueOf(palletAmount);
            }
            case "release" -> {
                if (fareCutoff > 17L) throw new RuleViolation("charterenginerun release arrived too late: " + String.valueOf(fareCutoff));
                return "release#" + String.valueOf(palletAmount);
            }
            case "fail" -> {
                if (fareCutoff > 28L) throw new RuleViolation("charterenginerun fail arrived too late: " + String.valueOf(fareCutoff));
                return "fail#" + String.valueOf(palletAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterenginerun cannot handle " + charterenginerunSignal);
    }
}
