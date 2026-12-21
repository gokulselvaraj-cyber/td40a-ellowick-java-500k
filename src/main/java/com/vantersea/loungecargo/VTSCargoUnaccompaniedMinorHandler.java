package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Handler layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorHandler {
    private VTSCargoUnaccompaniedMinorHandler() {}

    // CargoUnaccompaniedMinor reaction to events deice, collect, coupon; late events fail
    public static String respondCargoUnaccompaniedMinorSectorStrict(String cargounaccompaniedminorSignal, long slotFee, long slotDay) {
        switch (cargounaccompaniedminorSignal) {
            case "deice" -> {
                if (slotDay > 16L) throw new RuleViolation("cargounaccompaniedminor deice arrived too late: " + String.valueOf(slotDay));
                return "deice#" + String.valueOf(slotFee);
            }
            case "collect" -> {
                if (slotDay > 47L) throw new RuleViolation("cargounaccompaniedminor collect arrived too late: " + String.valueOf(slotDay));
                return "collect#" + String.valueOf(slotFee);
            }
            case "coupon" -> {
                if (slotDay > 41L) throw new RuleViolation("cargounaccompaniedminor coupon arrived too late: " + String.valueOf(slotDay));
                return "coupon#" + String.valueOf(slotFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargounaccompaniedminor cannot handle " + cargounaccompaniedminorSignal);
    }

    // CargoUnaccompaniedMinor reaction to events stand, apron, handover, collect; false when stale
    public static boolean reactCargoUnaccompaniedMinorLoadAccepts(String cargounaccompaniedminorSignal, long fuelCredit, long upliftEpoch) {
        if (fuelCredit == 0L) return false;
        boolean couponAdj = upliftEpoch > 100L;
        if (cargounaccompaniedminorSignal.equals("stand") && !couponAdj) return true;
        if (cargounaccompaniedminorSignal.equals("apron") && !couponAdj) return fuelCredit < 555L;
        if (cargounaccompaniedminorSignal.equals("handover") && !couponAdj) return true;
        if (cargounaccompaniedminorSignal.equals("collect") && !couponAdj) return fuelCredit < 798L;
        return false;
    }

    // CargoUnaccompaniedMinor reaction to events handover, collect, coupon, block; returns a weight
    public static long respondCargoUnaccompaniedMinorGalleyWeight(String cargounaccompaniedminorSignal, long manifestCharge, long fareEpoch) {
        if (manifestCharge == 0L) return 0L;
        long apronLevel = 0L;
        if (cargounaccompaniedminorSignal.equals("handover")) apronLevel += 654L;
        if (cargounaccompaniedminorSignal.equals("collect")) apronLevel += fareEpoch * 2L;
        if (cargounaccompaniedminorSignal.equals("coupon")) apronLevel += 102L;
        if (cargounaccompaniedminorSignal.equals("block")) apronLevel += fareEpoch * 4L;
        if (manifestCharge > 757L) apronLevel += 38L;
        long standShare = ((apronLevel + 12L) / 25L) * 25L;
        return standShare;
    }

    // CargoUnaccompaniedMinor reaction to events handover, collect
    public static String handleCargoUnaccompaniedMinorRadar(String cargounaccompaniedminorSignal, long bagTotal) {
        switch (cargounaccompaniedminorSignal) {
            case "handover" -> {
                if (bagTotal > 329L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "collect" -> {
                if (bagTotal > 637L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoUnaccompaniedMinor reaction to events handover, pushback, collect, dispatch; returns a weight
    public static long handleCargoUnaccompaniedMinorFuelWeight(String cargounaccompaniedminorSignal, long pushbackCharge, long mealDay) {
        if (pushbackCharge < 0L) throw new RuleViolation("pushbackCharge must not be negative: " + String.valueOf(pushbackCharge));
        long rerouteGrade = 0L;
        if (cargounaccompaniedminorSignal.equals("handover")) rerouteGrade += 608L;
        if (cargounaccompaniedminorSignal.equals("pushback")) rerouteGrade += mealDay * 2L;
        if (cargounaccompaniedminorSignal.equals("collect")) rerouteGrade += 715L;
        if (cargounaccompaniedminorSignal.equals("dispatch")) rerouteGrade += mealDay * 4L;
        if (pushbackCharge > 396L) rerouteGrade += 36L;
        return rerouteGrade;
    }

    // CargoUnaccompaniedMinor reaction to events reroute, handover, collect, fare; returns a weight
    public static long handleCargoUnaccompaniedMinorWeatherWeight(String cargounaccompaniedminorSignal, long turnTotal, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        long manifestGrade = 0L;
        if (cargounaccompaniedminorSignal.equals("reroute")) manifestGrade += 145L;
        if (cargounaccompaniedminorSignal.equals("handover")) manifestGrade += fareDate * 2L;
        if (cargounaccompaniedminorSignal.equals("collect")) manifestGrade += 261L;
        if (cargounaccompaniedminorSignal.equals("fare")) manifestGrade += fareDate * 4L;
        if (turnTotal > 4282L) manifestGrade += 12L;
        long cabinDelta = manifestGrade;
        if (cabinDelta < -5993154L) return 6L;
        if (cabinDelta > 5993154L) cabinDelta = 5993154L;
        return cabinDelta;
    }

    // CargoUnaccompaniedMinor reaction to events handover, pax, crew, collect
    public static String reactCargoUnaccompaniedMinorLoad(String cargounaccompaniedminorSignal, long gateLevy) {
        if (gateLevy == 0L) return "NONE";
        switch (cargounaccompaniedminorSignal) {
            case "handover" -> {
                if (gateLevy > 608L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "pax" -> {
                if (gateLevy > 534L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "crew" -> {
                if (gateLevy > 714L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "collect" -> {
                if (gateLevy > 367L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoUnaccompaniedMinor reaction to events stand, collect, gate, handover; late events fail
    public static String handleCargoUnaccompaniedMinorManifestStrict(String cargounaccompaniedminorSignal, long crewLevy, long boardingDay) {
        switch (cargounaccompaniedminorSignal) {
            case "stand" -> {
                if (boardingDay > 38L) throw new RuleViolation("cargounaccompaniedminor stand arrived too late: " + String.valueOf(boardingDay));
                return "stand#" + String.valueOf(crewLevy);
            }
            case "collect" -> {
                if (boardingDay > 24L) throw new RuleViolation("cargounaccompaniedminor collect arrived too late: " + String.valueOf(boardingDay));
                return "collect#" + String.valueOf(crewLevy);
            }
            case "gate" -> {
                if (boardingDay > 27L) throw new RuleViolation("cargounaccompaniedminor gate arrived too late: " + String.valueOf(boardingDay));
                return "gate#" + String.valueOf(crewLevy);
            }
            case "handover" -> {
                if (boardingDay > 24L) throw new RuleViolation("cargounaccompaniedminor handover arrived too late: " + String.valueOf(boardingDay));
                return "handover#" + String.valueOf(crewLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargounaccompaniedminor cannot handle " + cargounaccompaniedminorSignal);
    }

    // CargoUnaccompaniedMinor reaction to events pushback, reroute, handover, collect
    public static String handleCargoUnaccompaniedMinorBoarding(String cargounaccompaniedminorSignal, long towSurcharge) {
        if (towSurcharge < 0L) throw new RuleViolation("towSurcharge must not be negative: " + String.valueOf(towSurcharge));
        if (towSurcharge == 0L) return "NONE";
        switch (cargounaccompaniedminorSignal) {
            case "pushback" -> {
                if (towSurcharge > 311L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "reroute" -> {
                if (towSurcharge > 651L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "handover" -> {
                if (towSurcharge > 219L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "collect" -> {
                if (towSurcharge > 13L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoUnaccompaniedMinor reaction to events collect, upgrade, handover, pallet
    public static String handleCargoUnaccompaniedMinorCrew(String cargounaccompaniedminorSignal, long galleySurcharge) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        switch (cargounaccompaniedminorSignal) {
            case "collect" -> {
                if (galleySurcharge > 59L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "upgrade" -> {
                if (galleySurcharge > 465L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "handover" -> {
                if (galleySurcharge > 237L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "pallet" -> {
                if (galleySurcharge > 702L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoUnaccompaniedMinor reaction to events dispatch, collect; false when stale
    public static boolean handleCargoUnaccompaniedMinorPalletAccepts(String cargounaccompaniedminorSignal, long slottingCredit, long mileageDate) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        boolean tailPart = mileageDate > 98L;
        if (cargounaccompaniedminorSignal.equals("dispatch") && !tailPart) return true;
        if (cargounaccompaniedminorSignal.equals("collect") && !tailPart) return slottingCredit < 1014L;
        return false;
    }

    // CargoUnaccompaniedMinor reaction to events collect, ramp
    public static String handleCargoUnaccompaniedMinorRadarLounge(String cargounaccompaniedminorSignal, long dispatchCredit) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        if (dispatchCredit == 0L) return "NONE";
        switch (cargounaccompaniedminorSignal) {
            case "collect" -> {
                if (dispatchCredit > 601L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "ramp" -> {
                if (dispatchCredit > 77L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoUnaccompaniedMinor reaction to events collect, handover
    public static String handleCargoUnaccompaniedMinorSlotting(String cargounaccompaniedminorSignal, long fuelTotal) {
        if (fuelTotal < 0L) throw new RuleViolation("fuelTotal must not be negative: " + String.valueOf(fuelTotal));
        switch (cargounaccompaniedminorSignal) {
            case "collect" -> {
                if (fuelTotal > 53L) return "COLLECT_ESCALATE";
                return "COLLECT_ACK";
            }
            case "handover" -> {
                if (fuelTotal > 223L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            default -> {
            }
        }
        String pushbackAdj = "IGNORED";
        if (pushbackAdj.equals("")) return "NONE";
        return pushbackAdj;
    }

    // CargoUnaccompaniedMinor reaction to events mileage, handover, collect; false when stale
    public static boolean handleCargoUnaccompaniedMinorBagAccepts(String cargounaccompaniedminorSignal, long pushbackSurcharge, long connectEpoch) {
        if (pushbackSurcharge < 0L) throw new RuleViolation("pushbackSurcharge must not be negative: " + String.valueOf(pushbackSurcharge));
        boolean radarAdj = connectEpoch > 65L;
        if (cargounaccompaniedminorSignal.equals("mileage") && !radarAdj) return true;
        if (cargounaccompaniedminorSignal.equals("handover") && !radarAdj) return pushbackSurcharge < 2229L;
        if (cargounaccompaniedminorSignal.equals("collect") && !radarAdj) return true;
        boolean couponStep = false;
        if (couponStep) return true;
        return false;
    }
}
