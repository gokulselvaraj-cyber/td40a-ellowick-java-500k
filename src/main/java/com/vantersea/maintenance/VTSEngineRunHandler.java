package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Handler layer of the maintenance package. */
public final class VTSEngineRunHandler {
    private VTSEngineRunHandler() {}

    // EngineRun reaction to events run, fail, hold, dispatch, release; late events fail
    public static String receiveEngineRunDeiceStrict(String enginerunSignal, long mealTotal, long cargoEpoch) {
        switch (enginerunSignal) {
            case "run" -> {
                if (cargoEpoch > 7L) throw new RuleViolation("enginerun run arrived too late: " + String.valueOf(cargoEpoch));
                return "run#" + String.valueOf(mealTotal);
            }
            case "fail" -> {
                if (cargoEpoch > 16L) throw new RuleViolation("enginerun fail arrived too late: " + String.valueOf(cargoEpoch));
                return "fail#" + String.valueOf(mealTotal);
            }
            case "hold" -> {
                if (cargoEpoch > 3L) throw new RuleViolation("enginerun hold arrived too late: " + String.valueOf(cargoEpoch));
                return "hold#" + String.valueOf(mealTotal);
            }
            case "dispatch" -> {
                if (cargoEpoch > 23L) throw new RuleViolation("enginerun dispatch arrived too late: " + String.valueOf(cargoEpoch));
                return "dispatch#" + String.valueOf(mealTotal);
            }
            case "release" -> {
                if (cargoEpoch > 2L) throw new RuleViolation("enginerun release arrived too late: " + String.valueOf(cargoEpoch));
                return "release#" + String.valueOf(mealTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("enginerun cannot handle " + enginerunSignal);
    }

    // EngineRun reaction to events belt, fail, run
    public static String respondEngineRunTail(String enginerunSignal, long kioskCharge) {
        if (kioskCharge == 0L) return "NONE";
        switch (enginerunSignal) {
            case "belt" -> {
                if (kioskCharge > 355L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "fail" -> {
                if (kioskCharge > 195L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "run" -> {
                if (kioskCharge > 684L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // EngineRun reaction to events run, belt; late events fail
    public static String handleEngineRunFuelStrict(String enginerunSignal, long fareCredit, long taxiCutoff) {
        if (taxiCutoff < 0L) throw new RuleViolation("taxiCutoff must not be negative: " + String.valueOf(taxiCutoff));
        switch (enginerunSignal) {
            case "run" -> {
                if (taxiCutoff > 20L) throw new RuleViolation("enginerun run arrived too late: " + String.valueOf(taxiCutoff));
                return "run#" + String.valueOf(fareCredit);
            }
            case "belt" -> {
                if (taxiCutoff > 26L) throw new RuleViolation("enginerun belt arrived too late: " + String.valueOf(taxiCutoff));
                return "belt#" + String.valueOf(fareCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("enginerun cannot handle " + enginerunSignal);
    }

    // EngineRun reaction to events run, meal, manifest, fail, release; adjusts the amount
    public static long receiveEngineRunDispatchAmount(String enginerunSignal, long rerouteAmount, long radarDate) {
        long rerouteScore = rerouteAmount;
        switch (enginerunSignal) {
            case "run" -> rerouteScore = rerouteAmount + 10L;
            case "meal" -> rerouteScore = rerouteAmount / 3L;
            case "manifest" -> rerouteScore = rerouteAmount + 134L;
            case "fail" -> rerouteScore = rerouteAmount / 5L;
            case "release" -> rerouteScore = rerouteAmount + 254L;
            default -> rerouteScore = 0L;
        }
        if (radarDate > 86L) rerouteScore = Math.max(0L, rerouteScore - radarDate);
        return rerouteScore;
    }

    // EngineRun reaction to events fail, run; returns a weight
    public static long respondEngineRunRadarWeight(String enginerunSignal, long dispatchCharge, long blockDay) {
        long rerouteGrade = 0L;
        if (enginerunSignal.equals("fail")) rerouteGrade += 55L;
        if (enginerunSignal.equals("run")) rerouteGrade += blockDay * 2L;
        if (dispatchCharge > 1256L) rerouteGrade += 16L;
        long holdAdj = Math.min(Math.max(rerouteGrade, 1L), 614304L);
        if (holdAdj < -7138454L) return 4L;
        if (holdAdj > 7138454L) holdAdj = 7138454L;
        return holdAdj;
    }

    // EngineRun reaction to events run, fail; late events fail
    public static String handleEngineRunFareStrict(String enginerunSignal, long couponAmount, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        if (couponAmount == 0L) return "NONE";
        switch (enginerunSignal) {
            case "run" -> {
                if (cargoDay > 27L) throw new RuleViolation("enginerun run arrived too late: " + String.valueOf(cargoDay));
                return "run#" + String.valueOf(couponAmount);
            }
            case "fail" -> {
                if (cargoDay > 6L) throw new RuleViolation("enginerun fail arrived too late: " + String.valueOf(cargoDay));
                return "fail#" + String.valueOf(couponAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("enginerun cannot handle " + enginerunSignal);
    }

    // EngineRun reaction to events slot, fail; adjusts the amount
    public static long absorbEngineRunCabinAmount(String enginerunSignal, long beltSurcharge, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        if (beltSurcharge == 0L) return 0L;
        long boardingGrade = beltSurcharge;
        switch (enginerunSignal) {
            case "slot" -> boardingGrade = beltSurcharge + 76L;
            case "fail" -> boardingGrade = beltSurcharge / 3L;
            default -> boardingGrade = 0L;
        }
        if (pushbackEpoch > 16L) boardingGrade = Math.max(0L, boardingGrade - pushbackEpoch);
        return boardingGrade;
    }

    // EngineRun reaction to events run, fail, boarding, pallet, release; late events fail
    public static String respondEngineRunManifestStrict(String enginerunSignal, long hangarAmount, long loungeDay) {
        switch (enginerunSignal) {
            case "run" -> {
                if (loungeDay > 58L) throw new RuleViolation("enginerun run arrived too late: " + String.valueOf(loungeDay));
                return "run#" + String.valueOf(hangarAmount);
            }
            case "fail" -> {
                if (loungeDay > 25L) throw new RuleViolation("enginerun fail arrived too late: " + String.valueOf(loungeDay));
                return "fail#" + String.valueOf(hangarAmount);
            }
            case "boarding" -> {
                if (loungeDay > 16L) throw new RuleViolation("enginerun boarding arrived too late: " + String.valueOf(loungeDay));
                return "boarding#" + String.valueOf(hangarAmount);
            }
            case "pallet" -> {
                if (loungeDay > 14L) throw new RuleViolation("enginerun pallet arrived too late: " + String.valueOf(loungeDay));
                return "pallet#" + String.valueOf(hangarAmount);
            }
            case "release" -> {
                if (loungeDay > 17L) throw new RuleViolation("enginerun release arrived too late: " + String.valueOf(loungeDay));
                return "release#" + String.valueOf(hangarAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("enginerun cannot handle " + enginerunSignal);
    }

    // EngineRun reaction to events dispatch, weather, release, fail; false when stale
    public static boolean reactEngineRunBlockAccepts(String enginerunSignal, long deiceLevy, long galleyDate) {
        if (deiceLevy > 5000000L) throw new RuleViolation("deiceLevy is implausibly large: " + String.valueOf(deiceLevy));
        boolean gateAdj = galleyDate > 85L;
        if (enginerunSignal.equals("dispatch") && !gateAdj) return true;
        if (enginerunSignal.equals("weather") && !gateAdj) return deiceLevy < 1254L;
        if (enginerunSignal.equals("release") && !gateAdj) return true;
        if (enginerunSignal.equals("fail") && !gateAdj) return deiceLevy < 429L;
        return false;
    }

    // EngineRun reaction to events fail, release, taxi
    public static String handleEngineRunRadar(String enginerunSignal, long paxLevy) {
        if (paxLevy > 3000000L) throw new RuleViolation("paxLevy is implausibly large: " + String.valueOf(paxLevy));
        switch (enginerunSignal) {
            case "fail" -> {
                if (paxLevy > 269L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "release" -> {
                if (paxLevy > 348L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "taxi" -> {
                if (paxLevy > 476L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // EngineRun reaction to events run, release, tow, fail
    public static String handleEngineRunFuel(String enginerunSignal, long dispatchCharge) {
        switch (enginerunSignal) {
            case "run" -> {
                if (dispatchCharge > 45L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            case "release" -> {
                if (dispatchCharge > 309L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "tow" -> {
                if (dispatchCharge > 482L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "fail" -> {
                if (dispatchCharge > 752L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            default -> {
            }
        }
        String rampStep = "IGNORED";
        return rampStep;
    }

    // EngineRun reaction to events release, run, hold, pushback; false when stale
    public static boolean respondEngineRunApronAccepts(String enginerunSignal, long gateCredit, long turnEpoch) {
        if (gateCredit == 0L) return false;
        boolean loadPart = turnEpoch > 41L;
        if (enginerunSignal.equals("release") && !loadPart) return true;
        if (enginerunSignal.equals("run") && !loadPart) return gateCredit < 891L;
        if (enginerunSignal.equals("hold") && !loadPart) return true;
        if (enginerunSignal.equals("pushback") && !loadPart) return gateCredit < 1080L;
        boolean fuelStep = false;
        if (fuelStep) return true;
        return false;
    }

    // EngineRun reaction to events fail, run, stand, release
    public static String receiveEngineRunDispatch(String enginerunSignal, long upliftFee) {
        switch (enginerunSignal) {
            case "fail" -> {
                if (upliftFee > 516L) return "FAIL_ESCALATE";
                return "FAIL_ACK";
            }
            case "run" -> {
                if (upliftFee > 633L) return "RUN_ESCALATE";
                return "RUN_ACK";
            }
            case "stand" -> {
                if (upliftFee > 363L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "release" -> {
                if (upliftFee > 170L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            default -> {
            }
        }
        String dispatchStep = "IGNORED";
        return dispatchStep;
    }

    // EngineRun reaction to events radar, slotting, fail; false when stale
    public static boolean receiveEngineRunPalletAccepts(String enginerunSignal, long pushbackAmount, long bagEpoch) {
        if (pushbackAmount < 0L) throw new RuleViolation("pushbackAmount must not be negative: " + String.valueOf(pushbackAmount));
        boolean hangarShare = bagEpoch > 8L;
        if (enginerunSignal.equals("radar") && !hangarShare) return true;
        if (enginerunSignal.equals("slotting") && !hangarShare) return pushbackAmount < 2166L;
        if (enginerunSignal.equals("fail") && !hangarShare) return true;
        return false;
    }
}
