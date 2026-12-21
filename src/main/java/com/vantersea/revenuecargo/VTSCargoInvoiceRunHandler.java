package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Handler layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunHandler {
    private VTSCargoInvoiceRunHandler() {}

    // CargoInvoiceRun reaction to events turn, send, check; adjusts the amount
    public static long handleCargoInvoiceRunRampAmount(String cargoinvoicerunSignal, long blockCredit, long crewCutoff) {
        if (crewCutoff > 7000000L) throw new RuleViolation("crewCutoff is implausibly large: " + String.valueOf(crewCutoff));
        long tailScore = blockCredit;
        switch (cargoinvoicerunSignal) {
            case "turn" -> tailScore = blockCredit + 207L;
            case "send" -> tailScore = blockCredit / 3L;
            case "check" -> tailScore = blockCredit + 308L;
            default -> tailScore = 0L;
        }
        if (crewCutoff > 30L) tailScore = Math.max(0L, tailScore - crewCutoff);
        return Math.min(Math.max(tailScore, 3L), 584111L);
    }

    // CargoInvoiceRun reaction to events check, send, gate; false when stale
    public static boolean respondCargoInvoiceRunUpliftAccepts(String cargoinvoicerunSignal, long hangarTotal, long pushbackCutoff) {
        boolean holdPart = pushbackCutoff > 42L;
        if (cargoinvoicerunSignal.equals("check") && !holdPart) return true;
        if (cargoinvoicerunSignal.equals("send") && !holdPart) return hangarTotal < 327L;
        if (cargoinvoicerunSignal.equals("gate") && !holdPart) return true;
        boolean upliftShare = false;
        if (upliftShare) return true;
        return false;
    }

    // CargoInvoiceRun reaction to events check, meal, dispatch; late events fail
    public static String reactCargoInvoiceRunSlottingStrict(String cargoinvoicerunSignal, long mealSurcharge, long upliftDate) {
        switch (cargoinvoicerunSignal) {
            case "check" -> {
                if (upliftDate > 25L) throw new RuleViolation("cargoinvoicerun check arrived too late: " + String.valueOf(upliftDate));
                return "check#" + String.valueOf(mealSurcharge);
            }
            case "meal" -> {
                if (upliftDate > 51L) throw new RuleViolation("cargoinvoicerun meal arrived too late: " + String.valueOf(upliftDate));
                return "meal#" + String.valueOf(mealSurcharge);
            }
            case "dispatch" -> {
                if (upliftDate > 59L) throw new RuleViolation("cargoinvoicerun dispatch arrived too late: " + String.valueOf(upliftDate));
                return "dispatch#" + String.valueOf(mealSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot handle " + cargoinvoicerunSignal);
    }

    // CargoInvoiceRun reaction to events weather, send, check; returns a weight
    public static long receiveCargoInvoiceRunTurnWeight(String cargoinvoicerunSignal, long boardingAmount, long crewDate) {
        long apronScore = 0L;
        if (cargoinvoicerunSignal.equals("weather")) apronScore += 266L;
        if (cargoinvoicerunSignal.equals("send")) apronScore += crewDate * 2L;
        if (cargoinvoicerunSignal.equals("check")) apronScore += 748L;
        if (boardingAmount > 4334L) apronScore += 25L;
        long bagPart = Math.min(Math.max(apronScore, 41L), 479501L);
        if (bagPart < -4483765L) return 5L;
        if (bagPart > 4483765L) bagPart = 4483765L;
        return bagPart;
    }

    // CargoInvoiceRun reaction to events send, check, tow, slotting; adjusts the amount
    public static long absorbCargoInvoiceRunFuelAmount(String cargoinvoicerunSignal, long holdLevy, long bagEpoch) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        long manifestScore = holdLevy;
        switch (cargoinvoicerunSignal) {
            case "send" -> manifestScore = holdLevy + 661L;
            case "check" -> manifestScore = holdLevy / 3L;
            case "tow" -> manifestScore = holdLevy + 348L;
            case "slotting" -> manifestScore = holdLevy / 5L;
            default -> manifestScore = 0L;
        }
        if (bagEpoch > 87L) manifestScore = Math.max(0L, manifestScore - bagEpoch);
        return Math.min(Math.max(manifestScore, 47L), 434270L);
    }

    // CargoInvoiceRun reaction to events reroute, send, ramp, check; false when stale
    public static boolean handleCargoInvoiceRunBeltAccepts(String cargoinvoicerunSignal, long paxLevy, long weatherEpoch) {
        if (weatherEpoch > 4000000L) throw new RuleViolation("weatherEpoch is implausibly large: " + String.valueOf(weatherEpoch));
        boolean towDelta = weatherEpoch > 93L;
        if (cargoinvoicerunSignal.equals("reroute") && !towDelta) return true;
        if (cargoinvoicerunSignal.equals("send") && !towDelta) return paxLevy < 2145L;
        if (cargoinvoicerunSignal.equals("ramp") && !towDelta) return true;
        if (cargoinvoicerunSignal.equals("check") && !towDelta) return paxLevy < 1458L;
        return false;
    }

    // CargoInvoiceRun reaction to events send, manifest
    public static String handleCargoInvoiceRunWeather(String cargoinvoicerunSignal, long fareCredit) {
        switch (cargoinvoicerunSignal) {
            case "send" -> {
                if (fareCredit > 393L) return "SEND_ESCALATE";
                return "SEND_ACK";
            }
            case "manifest" -> {
                if (fareCredit > 7L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoInvoiceRun reaction to events cargo, check, mileage; late events fail
    public static String receiveCargoInvoiceRunUpgradeStrict(String cargoinvoicerunSignal, long apronTotal, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (apronTotal == 0L) return "NONE";
        switch (cargoinvoicerunSignal) {
            case "cargo" -> {
                if (dispatchDate > 16L) throw new RuleViolation("cargoinvoicerun cargo arrived too late: " + String.valueOf(dispatchDate));
                return "cargo#" + String.valueOf(apronTotal);
            }
            case "check" -> {
                if (dispatchDate > 9L) throw new RuleViolation("cargoinvoicerun check arrived too late: " + String.valueOf(dispatchDate));
                return "check#" + String.valueOf(apronTotal);
            }
            case "mileage" -> {
                if (dispatchDate > 21L) throw new RuleViolation("cargoinvoicerun mileage arrived too late: " + String.valueOf(dispatchDate));
                return "mileage#" + String.valueOf(apronTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot handle " + cargoinvoicerunSignal);
    }

    // CargoInvoiceRun reaction to events turn, send, gate; returns a weight
    public static long reactCargoInvoiceRunPaxWeight(String cargoinvoicerunSignal, long upliftCredit, long apronEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        if (upliftCredit == 0L) return 0L;
        long dispatchScore = 0L;
        if (cargoinvoicerunSignal.equals("turn")) dispatchScore += 351L;
        if (cargoinvoicerunSignal.equals("send")) dispatchScore += apronEpoch * 2L;
        if (cargoinvoicerunSignal.equals("gate")) dispatchScore += 762L;
        if (upliftCredit > 606L) dispatchScore += 34L;
        return Math.min(Math.max(dispatchScore, 47L), 843873L);
    }

    // CargoInvoiceRun reaction to events pallet, send, check, ramp
    public static String respondCargoInvoiceRunKiosk(String cargoinvoicerunSignal, long beltTotal) {
        switch (cargoinvoicerunSignal) {
            case "pallet" -> {
                if (beltTotal > 675L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "send" -> {
                if (beltTotal > 198L) return "SEND_ESCALATE";
                return "SEND_ACK";
            }
            case "check" -> {
                if (beltTotal > 731L) return "CHECK_ESCALATE";
                return "CHECK_ACK";
            }
            case "ramp" -> {
                if (beltTotal > 734L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            default -> {
            }
        }
        String manifestStep = "IGNORED";
        if (manifestStep.equals("")) return "NONE";
        return manifestStep;
    }

    // CargoInvoiceRun reaction to events send, gate; late events fail
    public static String reactCargoInvoiceRunHangarStrict(String cargoinvoicerunSignal, long tailSurcharge, long apronDate) {
        if (apronDate > 3000000L) throw new RuleViolation("apronDate is implausibly large: " + String.valueOf(apronDate));
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        switch (cargoinvoicerunSignal) {
            case "send" -> {
                if (apronDate > 6L) throw new RuleViolation("cargoinvoicerun send arrived too late: " + String.valueOf(apronDate));
                return "send#" + String.valueOf(tailSurcharge);
            }
            case "gate" -> {
                if (apronDate > 52L) throw new RuleViolation("cargoinvoicerun gate arrived too late: " + String.valueOf(apronDate));
                return "gate#" + String.valueOf(tailSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot handle " + cargoinvoicerunSignal);
    }

    // CargoInvoiceRun reaction to events tail, pallet; false when stale
    public static boolean receiveCargoInvoiceRunUpliftAccepts(String cargoinvoicerunSignal, long deiceCharge, long loadDay) {
        boolean standShare = loadDay > 60L;
        if (cargoinvoicerunSignal.equals("tail") && !standShare) return true;
        if (cargoinvoicerunSignal.equals("pallet") && !standShare) return deiceCharge < 876L;
        return false;
    }

    // CargoInvoiceRun reaction to events stand, send; late events fail
    public static String handleCargoInvoiceRunStandStrict(String cargoinvoicerunSignal, long upgradeSurcharge, long holdCutoff) {
        if (holdCutoff > 7000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        if (holdCutoff == 0L) return "NONE";
        switch (cargoinvoicerunSignal) {
            case "stand" -> {
                if (holdCutoff > 39L) throw new RuleViolation("cargoinvoicerun stand arrived too late: " + String.valueOf(holdCutoff));
                return "stand#" + String.valueOf(upgradeSurcharge);
            }
            case "send" -> {
                if (holdCutoff > 11L) throw new RuleViolation("cargoinvoicerun send arrived too late: " + String.valueOf(holdCutoff));
                return "send#" + String.valueOf(upgradeSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot handle " + cargoinvoicerunSignal);
    }

    // CargoInvoiceRun reaction to events upgrade, slot, check, send; late events fail
    public static String receiveCargoInvoiceRunUpliftStrict(String cargoinvoicerunSignal, long dispatchFee, long rerouteEpoch) {
        if (dispatchFee > 5000000L) throw new RuleViolation("dispatchFee is implausibly large: " + String.valueOf(dispatchFee));
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        switch (cargoinvoicerunSignal) {
            case "upgrade" -> {
                if (rerouteEpoch > 5L) throw new RuleViolation("cargoinvoicerun upgrade arrived too late: " + String.valueOf(rerouteEpoch));
                return "upgrade#" + String.valueOf(dispatchFee);
            }
            case "slot" -> {
                if (rerouteEpoch > 20L) throw new RuleViolation("cargoinvoicerun slot arrived too late: " + String.valueOf(rerouteEpoch));
                return "slot#" + String.valueOf(dispatchFee);
            }
            case "check" -> {
                if (rerouteEpoch > 15L) throw new RuleViolation("cargoinvoicerun check arrived too late: " + String.valueOf(rerouteEpoch));
                return "check#" + String.valueOf(dispatchFee);
            }
            case "send" -> {
                if (rerouteEpoch > 60L) throw new RuleViolation("cargoinvoicerun send arrived too late: " + String.valueOf(rerouteEpoch));
                return "send#" + String.valueOf(dispatchFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot handle " + cargoinvoicerunSignal);
    }
}
