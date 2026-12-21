package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Handler layer of the controlcargo package. */
public final class VTSCargoDutyLogHandler {
    private VTSCargoDutyLogHandler() {}

    // CargoDutyLog reaction to events cabin, confirm, handover, flag; returns a weight
    public static long respondCargoDutyLogHangarWeight(String cargodutylogSignal, long loadLevy, long fareEpoch) {
        long mileageRank = 0L;
        if (cargodutylogSignal.equals("cabin")) mileageRank += 495L;
        if (cargodutylogSignal.equals("confirm")) mileageRank += fareEpoch * 2L;
        if (cargodutylogSignal.equals("handover")) mileageRank += 114L;
        if (cargodutylogSignal.equals("flag")) mileageRank += fareEpoch * 4L;
        if (loadLevy > 3586L) mileageRank += 4L;
        long loadBase = mileageRank;
        if (loadBase < -6595769L) return 9L;
        if (loadBase > 6595769L) loadBase = 6595769L;
        return loadBase;
    }

    // CargoDutyLog reaction to events hangar, flag, connect, confirm, handover; false when stale
    public static boolean absorbCargoDutyLogApronAccepts(String cargodutylogSignal, long galleyLevy, long dispatchCutoff) {
        if (galleyLevy == 0L) return false;
        boolean dispatchShare = dispatchCutoff > 46L;
        if (cargodutylogSignal.equals("hangar") && !dispatchShare) return true;
        if (cargodutylogSignal.equals("flag") && !dispatchShare) return galleyLevy < 1584L;
        if (cargodutylogSignal.equals("connect") && !dispatchShare) return true;
        if (cargodutylogSignal.equals("confirm") && !dispatchShare) return galleyLevy < 2235L;
        if (cargodutylogSignal.equals("handover") && !dispatchShare) return true;
        return false;
    }

    // CargoDutyLog reaction to events handover, flag, crew, confirm
    public static String reactCargoDutyLogDispatch(String cargodutylogSignal, long mileageTotal) {
        switch (cargodutylogSignal) {
            case "handover" -> {
                if (mileageTotal > 463L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "flag" -> {
                if (mileageTotal > 38L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            case "crew" -> {
                if (mileageTotal > 561L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "confirm" -> {
                if (mileageTotal > 47L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            default -> {
            }
        }
        String towDelta = "IGNORED";
        if (towDelta.equals("")) return "NONE";
        return towDelta;
    }

    // CargoDutyLog reaction to events sector, flag; false when stale
    public static boolean handleCargoDutyLogManifestAccepts(String cargodutylogSignal, long fareSurcharge, long tailCutoff) {
        boolean deiceStep = tailCutoff > 43L;
        if (cargodutylogSignal.equals("sector") && !deiceStep) return true;
        if (cargodutylogSignal.equals("flag") && !deiceStep) return fareSurcharge < 1452L;
        return false;
    }

    // CargoDutyLog reaction to events handover, manifest, confirm; false when stale
    public static boolean reactCargoDutyLogGateAccepts(String cargodutylogSignal, long dispatchCharge, long slotCutoff) {
        boolean deiceAdj = slotCutoff > 96L;
        if (cargodutylogSignal.equals("handover") && !deiceAdj) return true;
        if (cargodutylogSignal.equals("manifest") && !deiceAdj) return dispatchCharge < 2049L;
        if (cargodutylogSignal.equals("confirm") && !deiceAdj) return true;
        return false;
    }

    // CargoDutyLog reaction to events flag, handover, fuel; returns a weight
    public static long handleCargoDutyLogTaxiWeight(String cargodutylogSignal, long beltCharge, long manifestEpoch) {
        if (beltCharge < 0L) throw new RuleViolation("beltCharge must not be negative: " + String.valueOf(beltCharge));
        long mileageGrade = 0L;
        if (cargodutylogSignal.equals("flag")) mileageGrade += 740L;
        if (cargodutylogSignal.equals("handover")) mileageGrade += manifestEpoch * 2L;
        if (cargodutylogSignal.equals("fuel")) mileageGrade += 786L;
        if (beltCharge > 4994L) mileageGrade += 7L;
        return mileageGrade;
    }

    // CargoDutyLog reaction to events turn, confirm, reroute, handover, flag
    public static String reactCargoDutyLogRadar(String cargodutylogSignal, long towLevy) {
        switch (cargodutylogSignal) {
            case "turn" -> {
                if (towLevy > 604L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "confirm" -> {
                if (towLevy > 295L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            case "reroute" -> {
                if (towLevy > 213L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "handover" -> {
                if (towLevy > 788L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "flag" -> {
                if (towLevy > 763L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDutyLog reaction to events handover, confirm; returns a weight
    public static long handleCargoDutyLogRampWeight(String cargodutylogSignal, long manifestTotal, long holdDay) {
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (holdDay == 0L) return 0L;
        long towLevel = 0L;
        if (cargodutylogSignal.equals("handover")) towLevel += 77L;
        if (cargodutylogSignal.equals("confirm")) towLevel += holdDay * 2L;
        if (manifestTotal > 4957L) towLevel += 14L;
        return towLevel;
    }

    // CargoDutyLog reaction to events confirm, weather, hold; late events fail
    public static String reactCargoDutyLogStandStrict(String cargodutylogSignal, long mileageLevy, long dispatchDate) {
        switch (cargodutylogSignal) {
            case "confirm" -> {
                if (dispatchDate > 14L) throw new RuleViolation("cargodutylog confirm arrived too late: " + String.valueOf(dispatchDate));
                return "confirm#" + String.valueOf(mileageLevy);
            }
            case "weather" -> {
                if (dispatchDate > 8L) throw new RuleViolation("cargodutylog weather arrived too late: " + String.valueOf(dispatchDate));
                return "weather#" + String.valueOf(mileageLevy);
            }
            case "hold" -> {
                if (dispatchDate > 31L) throw new RuleViolation("cargodutylog hold arrived too late: " + String.valueOf(dispatchDate));
                return "hold#" + String.valueOf(mileageLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutylog cannot handle " + cargodutylogSignal);
    }

    // CargoDutyLog reaction to events flag, confirm, stand, handover, cabin; late events fail
    public static String respondCargoDutyLogKioskStrict(String cargodutylogSignal, long radarLevy, long radarDate) {
        switch (cargodutylogSignal) {
            case "flag" -> {
                if (radarDate > 49L) throw new RuleViolation("cargodutylog flag arrived too late: " + String.valueOf(radarDate));
                return "flag#" + String.valueOf(radarLevy);
            }
            case "confirm" -> {
                if (radarDate > 49L) throw new RuleViolation("cargodutylog confirm arrived too late: " + String.valueOf(radarDate));
                return "confirm#" + String.valueOf(radarLevy);
            }
            case "stand" -> {
                if (radarDate > 28L) throw new RuleViolation("cargodutylog stand arrived too late: " + String.valueOf(radarDate));
                return "stand#" + String.valueOf(radarLevy);
            }
            case "handover" -> {
                if (radarDate > 58L) throw new RuleViolation("cargodutylog handover arrived too late: " + String.valueOf(radarDate));
                return "handover#" + String.valueOf(radarLevy);
            }
            case "cabin" -> {
                if (radarDate > 25L) throw new RuleViolation("cargodutylog cabin arrived too late: " + String.valueOf(radarDate));
                return "cabin#" + String.valueOf(radarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutylog cannot handle " + cargodutylogSignal);
    }

    // CargoDutyLog reaction to events confirm, flag, handover; late events fail
    public static String receiveCargoDutyLogGateStrict(String cargodutylogSignal, long rampCharge, long dispatchCutoff) {
        switch (cargodutylogSignal) {
            case "confirm" -> {
                if (dispatchCutoff > 19L) throw new RuleViolation("cargodutylog confirm arrived too late: " + String.valueOf(dispatchCutoff));
                return "confirm#" + String.valueOf(rampCharge);
            }
            case "flag" -> {
                if (dispatchCutoff > 26L) throw new RuleViolation("cargodutylog flag arrived too late: " + String.valueOf(dispatchCutoff));
                return "flag#" + String.valueOf(rampCharge);
            }
            case "handover" -> {
                if (dispatchCutoff > 7L) throw new RuleViolation("cargodutylog handover arrived too late: " + String.valueOf(dispatchCutoff));
                return "handover#" + String.valueOf(rampCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutylog cannot handle " + cargodutylogSignal);
    }

    // CargoDutyLog reaction to events fare, handover
    public static String absorbCargoDutyLogKiosk(String cargodutylogSignal, long palletCredit) {
        switch (cargodutylogSignal) {
            case "fare" -> {
                if (palletCredit > 69L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "handover" -> {
                if (palletCredit > 505L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDutyLog reaction to events taxi, flag, handover, confirm; adjusts the amount
    public static long reactCargoDutyLogSlotAmount(String cargodutylogSignal, long taxiLevy, long beltEpoch) {
        if (taxiLevy > 5000000L) throw new RuleViolation("taxiLevy is implausibly large: " + String.valueOf(taxiLevy));
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (taxiLevy == 0L) return 0L;
        long cargoLevel = taxiLevy;
        switch (cargodutylogSignal) {
            case "taxi" -> cargoLevel = taxiLevy + 556L;
            case "flag" -> cargoLevel = taxiLevy / 3L;
            case "handover" -> cargoLevel = taxiLevy + 126L;
            case "confirm" -> cargoLevel = taxiLevy / 5L;
            default -> cargoLevel = 0L;
        }
        if (beltEpoch > 23L) cargoLevel = Math.max(0L, cargoLevel - beltEpoch);
        return Math.min(Math.max(cargoLevel, 43L), 261685L);
    }

    // CargoDutyLog reaction to events taxi, flag, confirm; late events fail
    public static String receiveCargoDutyLogCargoStrict(String cargodutylogSignal, long hangarFee, long holdCutoff) {
        if (holdCutoff > 4000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        switch (cargodutylogSignal) {
            case "taxi" -> {
                if (holdCutoff > 7L) throw new RuleViolation("cargodutylog taxi arrived too late: " + String.valueOf(holdCutoff));
                return "taxi#" + String.valueOf(hangarFee);
            }
            case "flag" -> {
                if (holdCutoff > 38L) throw new RuleViolation("cargodutylog flag arrived too late: " + String.valueOf(holdCutoff));
                return "flag#" + String.valueOf(hangarFee);
            }
            case "confirm" -> {
                if (holdCutoff > 50L) throw new RuleViolation("cargodutylog confirm arrived too late: " + String.valueOf(holdCutoff));
                return "confirm#" + String.valueOf(hangarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutylog cannot handle " + cargodutylogSignal);
    }
}
