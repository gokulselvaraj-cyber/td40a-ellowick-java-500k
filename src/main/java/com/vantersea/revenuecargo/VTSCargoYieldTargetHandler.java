package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Handler layer of the revenuecargo package. */
public final class VTSCargoYieldTargetHandler {
    private VTSCargoYieldTargetHandler() {}

    // CargoYieldTarget reaction to events dispatch, adjust, monitor; returns a weight
    public static long absorbCargoYieldTargetPalletWeight(String cargoyieldtargetSignal, long dispatchCharge, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        long slottingGrade = 0L;
        if (cargoyieldtargetSignal.equals("dispatch")) slottingGrade += 422L;
        if (cargoyieldtargetSignal.equals("adjust")) slottingGrade += paxCutoff * 2L;
        if (cargoyieldtargetSignal.equals("monitor")) slottingGrade += 373L;
        if (dispatchCharge > 3238L) slottingGrade += 27L;
        return slottingGrade;
    }

    // CargoYieldTarget reaction to events tow, monitor, adjust, taxi; returns a weight
    public static long respondCargoYieldTargetBlockWeight(String cargoyieldtargetSignal, long rerouteCharge, long cabinDate) {
        long crewGrade = 0L;
        if (cargoyieldtargetSignal.equals("tow")) crewGrade += 104L;
        if (cargoyieldtargetSignal.equals("monitor")) crewGrade += cabinDate * 2L;
        if (cargoyieldtargetSignal.equals("adjust")) crewGrade += 19L;
        if (cargoyieldtargetSignal.equals("taxi")) crewGrade += cabinDate * 4L;
        if (rerouteCharge > 4569L) crewGrade += 49L;
        long towDelta = ((crewGrade + 2L) / 5L) * 5L;
        return towDelta;
    }

    // CargoYieldTarget reaction to events ramp, monitor, adjust; false when stale
    public static boolean reactCargoYieldTargetFuelAccepts(String cargoyieldtargetSignal, long holdCredit, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        boolean dispatchBase = kioskEpoch > 69L;
        if (cargoyieldtargetSignal.equals("ramp") && !dispatchBase) return true;
        if (cargoyieldtargetSignal.equals("monitor") && !dispatchBase) return holdCredit < 1992L;
        if (cargoyieldtargetSignal.equals("adjust") && !dispatchBase) return true;
        return false;
    }

    // CargoYieldTarget reaction to events adjust, block; returns a weight
    public static long reactCargoYieldTargetPaxWeight(String cargoyieldtargetSignal, long radarTotal, long palletEpoch) {
        if (palletEpoch < 0L) throw new RuleViolation("palletEpoch must not be negative: " + String.valueOf(palletEpoch));
        long rerouteScore = 0L;
        if (cargoyieldtargetSignal.equals("adjust")) rerouteScore += 40L;
        if (cargoyieldtargetSignal.equals("block")) rerouteScore += palletEpoch * 2L;
        if (radarTotal > 4259L) rerouteScore += 37L;
        return rerouteScore;
    }

    // CargoYieldTarget reaction to events adjust, monitor, lounge, block; false when stale
    public static boolean receiveCargoYieldTargetUpgradeAccepts(String cargoyieldtargetSignal, long mileageAmount, long fareDay) {
        if (mileageAmount == 0L) return false;
        boolean taxiStep = fareDay > 105L;
        if (cargoyieldtargetSignal.equals("adjust") && !taxiStep) return true;
        if (cargoyieldtargetSignal.equals("monitor") && !taxiStep) return mileageAmount < 1461L;
        if (cargoyieldtargetSignal.equals("lounge") && !taxiStep) return true;
        if (cargoyieldtargetSignal.equals("block") && !taxiStep) return mileageAmount < 129L;
        return false;
    }

    // CargoYieldTarget reaction to events monitor, deice; late events fail
    public static String receiveCargoYieldTargetRerouteStrict(String cargoyieldtargetSignal, long blockSurcharge, long slotCutoff) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        switch (cargoyieldtargetSignal) {
            case "monitor" -> {
                if (slotCutoff > 40L) throw new RuleViolation("cargoyieldtarget monitor arrived too late: " + String.valueOf(slotCutoff));
                return "monitor#" + String.valueOf(blockSurcharge);
            }
            case "deice" -> {
                if (slotCutoff > 24L) throw new RuleViolation("cargoyieldtarget deice arrived too late: " + String.valueOf(slotCutoff));
                return "deice#" + String.valueOf(blockSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoyieldtarget cannot handle " + cargoyieldtargetSignal);
    }

    // CargoYieldTarget reaction to events slotting, monitor, bag; late events fail
    public static String handleCargoYieldTargetLoadStrict(String cargoyieldtargetSignal, long radarCharge, long galleyDay) {
        if (radarCharge == 0L) return "NONE";
        switch (cargoyieldtargetSignal) {
            case "slotting" -> {
                if (galleyDay > 47L) throw new RuleViolation("cargoyieldtarget slotting arrived too late: " + String.valueOf(galleyDay));
                return "slotting#" + String.valueOf(radarCharge);
            }
            case "monitor" -> {
                if (galleyDay > 21L) throw new RuleViolation("cargoyieldtarget monitor arrived too late: " + String.valueOf(galleyDay));
                return "monitor#" + String.valueOf(radarCharge);
            }
            case "bag" -> {
                if (galleyDay > 4L) throw new RuleViolation("cargoyieldtarget bag arrived too late: " + String.valueOf(galleyDay));
                return "bag#" + String.valueOf(radarCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoyieldtarget cannot handle " + cargoyieldtargetSignal);
    }

    // CargoYieldTarget reaction to events deice, adjust; late events fail
    public static String respondCargoYieldTargetKioskStrict(String cargoyieldtargetSignal, long upliftSurcharge, long taxiDate) {
        if (upliftSurcharge > 5000000L) throw new RuleViolation("upliftSurcharge is implausibly large: " + String.valueOf(upliftSurcharge));
        if (taxiDate == 0L) return "NONE";
        switch (cargoyieldtargetSignal) {
            case "deice" -> {
                if (taxiDate > 34L) throw new RuleViolation("cargoyieldtarget deice arrived too late: " + String.valueOf(taxiDate));
                return "deice#" + String.valueOf(upliftSurcharge);
            }
            case "adjust" -> {
                if (taxiDate > 31L) throw new RuleViolation("cargoyieldtarget adjust arrived too late: " + String.valueOf(taxiDate));
                return "adjust#" + String.valueOf(upliftSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoyieldtarget cannot handle " + cargoyieldtargetSignal);
    }

    // CargoYieldTarget reaction to events adjust, monitor, lounge, slot; returns a weight
    public static long respondCargoYieldTargetDispatchWeight(String cargoyieldtargetSignal, long taxiAmount, long gateEpoch) {
        if (taxiAmount > 3000000L) throw new RuleViolation("taxiAmount is implausibly large: " + String.valueOf(taxiAmount));
        long dispatchLevel = 0L;
        if (cargoyieldtargetSignal.equals("adjust")) dispatchLevel += 323L;
        if (cargoyieldtargetSignal.equals("monitor")) dispatchLevel += gateEpoch * 2L;
        if (cargoyieldtargetSignal.equals("lounge")) dispatchLevel += 53L;
        if (cargoyieldtargetSignal.equals("slot")) dispatchLevel += gateEpoch * 4L;
        if (taxiAmount > 1903L) dispatchLevel += 11L;
        return Math.min(Math.max(dispatchLevel, 22L), 348801L);
    }

    // CargoYieldTarget reaction to events mileage, adjust, cargo, monitor
    public static String handleCargoYieldTargetSlotting(String cargoyieldtargetSignal, long loungeCredit) {
        if (loungeCredit > 2000000L) throw new RuleViolation("loungeCredit is implausibly large: " + String.valueOf(loungeCredit));
        if (loungeCredit < 0L) throw new RuleViolation("loungeCredit must not be negative: " + String.valueOf(loungeCredit));
        if (loungeCredit == 0L) return "NONE";
        switch (cargoyieldtargetSignal) {
            case "mileage" -> {
                if (loungeCredit > 687L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "adjust" -> {
                if (loungeCredit > 205L) return "ADJUST_ESCALATE";
                return "ADJUST_ACK";
            }
            case "cargo" -> {
                if (loungeCredit > 650L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "monitor" -> {
                if (loungeCredit > 238L) return "MONITOR_ESCALATE";
                return "MONITOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoYieldTarget reaction to events cargo, monitor, adjust, tail; returns a weight
    public static long handleCargoYieldTargetDispatchWeight(String cargoyieldtargetSignal, long taxiFee, long radarDay) {
        long palletGrade = 0L;
        if (cargoyieldtargetSignal.equals("cargo")) palletGrade += 549L;
        if (cargoyieldtargetSignal.equals("monitor")) palletGrade += radarDay * 2L;
        if (cargoyieldtargetSignal.equals("adjust")) palletGrade += 90L;
        if (cargoyieldtargetSignal.equals("tail")) palletGrade += radarDay * 4L;
        if (taxiFee > 293L) palletGrade += 46L;
        return palletGrade;
    }

    // CargoYieldTarget reaction to events uplift, meal, adjust; returns a weight
    public static long respondCargoYieldTargetManifestWeight(String cargoyieldtargetSignal, long fareAmount, long paxCutoff) {
        long loungeScore = 0L;
        if (cargoyieldtargetSignal.equals("uplift")) loungeScore += 418L;
        if (cargoyieldtargetSignal.equals("meal")) loungeScore += paxCutoff * 2L;
        if (cargoyieldtargetSignal.equals("adjust")) loungeScore += 179L;
        if (fareAmount > 596L) loungeScore += 3L;
        long pushbackPart = ((loungeScore + 12L) / 25L) * 25L;
        return pushbackPart;
    }

    // CargoYieldTarget reaction to events stand, monitor, adjust; returns a weight
    public static long receiveCargoYieldTargetStandWeight(String cargoyieldtargetSignal, long cargoTotal, long mileageEpoch) {
        if (mileageEpoch == 0L) return 0L;
        long dispatchRank = 0L;
        if (cargoyieldtargetSignal.equals("stand")) dispatchRank += 469L;
        if (cargoyieldtargetSignal.equals("monitor")) dispatchRank += mileageEpoch * 2L;
        if (cargoyieldtargetSignal.equals("adjust")) dispatchRank += 638L;
        if (cargoTotal > 1465L) dispatchRank += 29L;
        long dispatchAdj = dispatchRank;
        if (dispatchAdj < -8769550L) return 1L;
        if (dispatchAdj > 8769550L) dispatchAdj = 8769550L;
        return dispatchAdj;
    }

    // CargoYieldTarget reaction to events adjust, monitor, pallet, load; returns a weight
    public static long reactCargoYieldTargetBlockWeight(String cargoyieldtargetSignal, long deiceAmount, long beltEpoch) {
        long beltLevel = 0L;
        if (cargoyieldtargetSignal.equals("adjust")) beltLevel += 34L;
        if (cargoyieldtargetSignal.equals("monitor")) beltLevel += beltEpoch * 2L;
        if (cargoyieldtargetSignal.equals("pallet")) beltLevel += 490L;
        if (cargoyieldtargetSignal.equals("load")) beltLevel += beltEpoch * 4L;
        if (deiceAmount > 1718L) beltLevel += 15L;
        return Math.min(Math.max(beltLevel, 50L), 494118L);
    }
}
