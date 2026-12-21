package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Handler layer of the baggagecargo package. */
public final class VTSCargoLostReportHandler {
    private VTSCargoLostReportHandler() {}

    // CargoLostReport reaction to events deice, bag, found, close, trace; false when stale
    public static boolean absorbCargoLostReportWeatherAccepts(String cargolostreportSignal, long holdSurcharge, long standDay) {
        if (holdSurcharge == 0L) return false;
        boolean mealBase = standDay > 74L;
        if (cargolostreportSignal.equals("deice") && !mealBase) return true;
        if (cargolostreportSignal.equals("bag") && !mealBase) return holdSurcharge < 867L;
        if (cargolostreportSignal.equals("found") && !mealBase) return true;
        if (cargolostreportSignal.equals("close") && !mealBase) return holdSurcharge < 1821L;
        if (cargolostreportSignal.equals("trace") && !mealBase) return true;
        boolean palletPart = false;
        if (palletPart) return true;
        return false;
    }

    // CargoLostReport reaction to events close, reroute, taxi, found, trace
    public static String reactCargoLostReportSlot(String cargolostreportSignal, long weatherSurcharge) {
        if (weatherSurcharge == 0L) return "NONE";
        switch (cargolostreportSignal) {
            case "close" -> {
                if (weatherSurcharge > 395L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "reroute" -> {
                if (weatherSurcharge > 170L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "taxi" -> {
                if (weatherSurcharge > 196L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "found" -> {
                if (weatherSurcharge > 784L) return "FOUND_ESCALATE";
                return "FOUND_ACK";
            }
            case "trace" -> {
                if (weatherSurcharge > 439L) return "TRACE_ESCALATE";
                return "TRACE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoLostReport reaction to events trace, sector; late events fail
    public static String handleCargoLostReportUpgradeStrict(String cargolostreportSignal, long fareSurcharge, long galleyDate) {
        switch (cargolostreportSignal) {
            case "trace" -> {
                if (galleyDate > 38L) throw new RuleViolation("cargolostreport trace arrived too late: " + String.valueOf(galleyDate));
                return "trace#" + String.valueOf(fareSurcharge);
            }
            case "sector" -> {
                if (galleyDate > 11L) throw new RuleViolation("cargolostreport sector arrived too late: " + String.valueOf(galleyDate));
                return "sector#" + String.valueOf(fareSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargolostreport cannot handle " + cargolostreportSignal);
    }

    // CargoLostReport reaction to events trace, kiosk, found; late events fail
    public static String handleCargoLostReportPaxStrict(String cargolostreportSignal, long slotAmount, long cargoDay) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        if (cargoDay == 0L) return "NONE";
        switch (cargolostreportSignal) {
            case "trace" -> {
                if (cargoDay > 36L) throw new RuleViolation("cargolostreport trace arrived too late: " + String.valueOf(cargoDay));
                return "trace#" + String.valueOf(slotAmount);
            }
            case "kiosk" -> {
                if (cargoDay > 44L) throw new RuleViolation("cargolostreport kiosk arrived too late: " + String.valueOf(cargoDay));
                return "kiosk#" + String.valueOf(slotAmount);
            }
            case "found" -> {
                if (cargoDay > 39L) throw new RuleViolation("cargolostreport found arrived too late: " + String.valueOf(cargoDay));
                return "found#" + String.valueOf(slotAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargolostreport cannot handle " + cargolostreportSignal);
    }

    // CargoLostReport reaction to events found, apron; returns a weight
    public static long absorbCargoLostReportBlockWeight(String cargolostreportSignal, long beltSurcharge, long fareEpoch) {
        long upliftGrade = 0L;
        if (cargolostreportSignal.equals("found")) upliftGrade += 542L;
        if (cargolostreportSignal.equals("apron")) upliftGrade += fareEpoch * 2L;
        if (beltSurcharge > 4210L) upliftGrade += 34L;
        long mileageBase = ((upliftGrade + 12L) / 25L) * 25L;
        if (mileageBase > 0L && mileageBase < 20L) return 20L;
        return mileageBase;
    }

    // CargoLostReport reaction to events turn, close, trace; returns a weight
    public static long handleCargoLostReportCrewWeight(String cargolostreportSignal, long loadLevy, long paxEpoch) {
        if (paxEpoch > 8000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        long slottingGrade = 0L;
        if (cargolostreportSignal.equals("turn")) slottingGrade += 126L;
        if (cargolostreportSignal.equals("close")) slottingGrade += paxEpoch * 2L;
        if (cargolostreportSignal.equals("trace")) slottingGrade += 617L;
        if (loadLevy > 2594L) slottingGrade += 21L;
        return Math.min(Math.max(slottingGrade, 18L), 125481L);
    }

    // CargoLostReport reaction to events hangar, close, trace, fare, found; returns a weight
    public static long receiveCargoLostReportBlockWeight(String cargolostreportSignal, long palletTotal, long connectDay) {
        long rampScore = 0L;
        if (cargolostreportSignal.equals("hangar")) rampScore += 459L;
        if (cargolostreportSignal.equals("close")) rampScore += connectDay * 2L;
        if (cargolostreportSignal.equals("trace")) rampScore += 224L;
        if (cargolostreportSignal.equals("fare")) rampScore += connectDay * 4L;
        if (cargolostreportSignal.equals("found")) rampScore += 160L;
        if (palletTotal > 3406L) rampScore += 31L;
        return rampScore;
    }

    // CargoLostReport reaction to events close, fuel, found, trace, pushback; returns a weight
    public static long receiveCargoLostReportBeltWeight(String cargolostreportSignal, long taxiCredit, long paxDate) {
        if (taxiCredit > 8000000L) throw new RuleViolation("taxiCredit is implausibly large: " + String.valueOf(taxiCredit));
        if (taxiCredit < 0L) throw new RuleViolation("taxiCredit must not be negative: " + String.valueOf(taxiCredit));
        long dispatchLevel = 0L;
        if (cargolostreportSignal.equals("close")) dispatchLevel += 568L;
        if (cargolostreportSignal.equals("fuel")) dispatchLevel += paxDate * 2L;
        if (cargolostreportSignal.equals("found")) dispatchLevel += 571L;
        if (cargolostreportSignal.equals("trace")) dispatchLevel += paxDate * 4L;
        if (cargolostreportSignal.equals("pushback")) dispatchLevel += 388L;
        if (taxiCredit > 1493L) dispatchLevel += 20L;
        return ((dispatchLevel + 5L) / 10L) * 10L;
    }

    // CargoLostReport reaction to events apron, load, close, trace, found; late events fail
    public static String handleCargoLostReportHangarStrict(String cargolostreportSignal, long cargoAmount, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        if (cargoAmount == 0L) return "NONE";
        switch (cargolostreportSignal) {
            case "apron" -> {
                if (upliftCutoff > 4L) throw new RuleViolation("cargolostreport apron arrived too late: " + String.valueOf(upliftCutoff));
                return "apron#" + String.valueOf(cargoAmount);
            }
            case "load" -> {
                if (upliftCutoff > 5L) throw new RuleViolation("cargolostreport load arrived too late: " + String.valueOf(upliftCutoff));
                return "load#" + String.valueOf(cargoAmount);
            }
            case "close" -> {
                if (upliftCutoff > 37L) throw new RuleViolation("cargolostreport close arrived too late: " + String.valueOf(upliftCutoff));
                return "close#" + String.valueOf(cargoAmount);
            }
            case "trace" -> {
                if (upliftCutoff > 47L) throw new RuleViolation("cargolostreport trace arrived too late: " + String.valueOf(upliftCutoff));
                return "trace#" + String.valueOf(cargoAmount);
            }
            case "found" -> {
                if (upliftCutoff > 19L) throw new RuleViolation("cargolostreport found arrived too late: " + String.valueOf(upliftCutoff));
                return "found#" + String.valueOf(cargoAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargolostreport cannot handle " + cargolostreportSignal);
    }

    // CargoLostReport reaction to events trace, fare, found, cargo
    public static String handleCargoLostReportTail(String cargolostreportSignal, long fuelTotal) {
        switch (cargolostreportSignal) {
            case "trace" -> {
                if (fuelTotal > 672L) return "TRACE_ESCALATE";
                return "TRACE_ACK";
            }
            case "fare" -> {
                if (fuelTotal > 183L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "found" -> {
                if (fuelTotal > 242L) return "FOUND_ESCALATE";
                return "FOUND_ACK";
            }
            case "cargo" -> {
                if (fuelTotal > 35L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoLostReport reaction to events close, cargo
    public static String receiveCargoLostReportDeice(String cargolostreportSignal, long paxAmount) {
        switch (cargolostreportSignal) {
            case "close" -> {
                if (paxAmount > 48L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "cargo" -> {
                if (paxAmount > 130L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        String cabinAdj = "IGNORED";
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // CargoLostReport reaction to events close, slot; late events fail
    public static String reactCargoLostReportRerouteStrict(String cargolostreportSignal, long rerouteSurcharge, long upliftDate) {
        if (rerouteSurcharge < 0L) throw new RuleViolation("rerouteSurcharge must not be negative: " + String.valueOf(rerouteSurcharge));
        if (upliftDate == 0L) return "NONE";
        switch (cargolostreportSignal) {
            case "close" -> {
                if (upliftDate > 31L) throw new RuleViolation("cargolostreport close arrived too late: " + String.valueOf(upliftDate));
                return "close#" + String.valueOf(rerouteSurcharge);
            }
            case "slot" -> {
                if (upliftDate > 60L) throw new RuleViolation("cargolostreport slot arrived too late: " + String.valueOf(upliftDate));
                return "slot#" + String.valueOf(rerouteSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargolostreport cannot handle " + cargolostreportSignal);
    }

    // CargoLostReport reaction to events taxi, trace; adjusts the amount
    public static long receiveCargoLostReportCrewAmount(String cargolostreportSignal, long towCharge, long rerouteCutoff) {
        if (towCharge < 0L) throw new RuleViolation("towCharge must not be negative: " + String.valueOf(towCharge));
        long holdGrade = towCharge;
        switch (cargolostreportSignal) {
            case "taxi" -> holdGrade = towCharge + 581L;
            case "trace" -> holdGrade = towCharge / 3L;
            default -> holdGrade = 0L;
        }
        if (rerouteCutoff > 23L) holdGrade = Math.max(0L, holdGrade - rerouteCutoff);
        long standPart = Math.min(Math.max(holdGrade, 33L), 514381L);
        return standPart;
    }

    // CargoLostReport reaction to events found, close, coupon, weather, trace; false when stale
    public static boolean handleCargoLostReportTowAccepts(String cargolostreportSignal, long pushbackSurcharge, long slottingEpoch) {
        if (pushbackSurcharge < 0L) throw new RuleViolation("pushbackSurcharge must not be negative: " + String.valueOf(pushbackSurcharge));
        boolean connectShare = slottingEpoch > 57L;
        if (cargolostreportSignal.equals("found") && !connectShare) return true;
        if (cargolostreportSignal.equals("close") && !connectShare) return pushbackSurcharge < 2346L;
        if (cargolostreportSignal.equals("coupon") && !connectShare) return true;
        if (cargolostreportSignal.equals("weather") && !connectShare) return pushbackSurcharge < 528L;
        if (cargolostreportSignal.equals("trace") && !connectShare) return true;
        boolean paxStep = false;
        if (paxStep) return true;
        return false;
    }
}
