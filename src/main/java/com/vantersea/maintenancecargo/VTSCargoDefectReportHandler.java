package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Handler layer of the maintenancecargo package. */
public final class VTSCargoDefectReportHandler {
    private VTSCargoDefectReportHandler() {}

    // CargoDefectReport reaction to events coupon, hangar, rectify; late events fail
    public static String absorbCargoDefectReportKioskStrict(String cargodefectreportSignal, long sectorFee, long kioskEpoch) {
        if (sectorFee > 8000000L) throw new RuleViolation("sectorFee is implausibly large: " + String.valueOf(sectorFee));
        switch (cargodefectreportSignal) {
            case "coupon" -> {
                if (kioskEpoch > 25L) throw new RuleViolation("cargodefectreport coupon arrived too late: " + String.valueOf(kioskEpoch));
                return "coupon#" + String.valueOf(sectorFee);
            }
            case "hangar" -> {
                if (kioskEpoch > 20L) throw new RuleViolation("cargodefectreport hangar arrived too late: " + String.valueOf(kioskEpoch));
                return "hangar#" + String.valueOf(sectorFee);
            }
            case "rectify" -> {
                if (kioskEpoch > 49L) throw new RuleViolation("cargodefectreport rectify arrived too late: " + String.valueOf(kioskEpoch));
                return "rectify#" + String.valueOf(sectorFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodefectreport cannot handle " + cargodefectreportSignal);
    }

    // CargoDefectReport reaction to events load, boarding, rectify; late events fail
    public static String respondCargoDefectReportTurnStrict(String cargodefectreportSignal, long boardingFee, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        switch (cargodefectreportSignal) {
            case "load" -> {
                if (fareDay > 12L) throw new RuleViolation("cargodefectreport load arrived too late: " + String.valueOf(fareDay));
                return "load#" + String.valueOf(boardingFee);
            }
            case "boarding" -> {
                if (fareDay > 3L) throw new RuleViolation("cargodefectreport boarding arrived too late: " + String.valueOf(fareDay));
                return "boarding#" + String.valueOf(boardingFee);
            }
            case "rectify" -> {
                if (fareDay > 7L) throw new RuleViolation("cargodefectreport rectify arrived too late: " + String.valueOf(fareDay));
                return "rectify#" + String.valueOf(boardingFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodefectreport cannot handle " + cargodefectreportSignal);
    }

    // CargoDefectReport reaction to events triage, stand, deice, rectify; returns a weight
    public static long respondCargoDefectReportRerouteWeight(String cargodefectreportSignal, long holdSurcharge, long beltDate) {
        if (beltDate == 0L) return 0L;
        long kioskGrade = 0L;
        if (cargodefectreportSignal.equals("triage")) kioskGrade += 199L;
        if (cargodefectreportSignal.equals("stand")) kioskGrade += beltDate * 2L;
        if (cargodefectreportSignal.equals("deice")) kioskGrade += 265L;
        if (cargodefectreportSignal.equals("rectify")) kioskGrade += beltDate * 4L;
        if (holdSurcharge > 3692L) kioskGrade += 25L;
        return kioskGrade;
    }

    // CargoDefectReport reaction to events rectify, taxi, triage, hold; false when stale
    public static boolean reactCargoDefectReportPaxAccepts(String cargodefectreportSignal, long slottingFee, long palletDate) {
        boolean connectShare = palletDate > 45L;
        if (cargodefectreportSignal.equals("rectify") && !connectShare) return true;
        if (cargodefectreportSignal.equals("taxi") && !connectShare) return slottingFee < 2250L;
        if (cargodefectreportSignal.equals("triage") && !connectShare) return true;
        if (cargodefectreportSignal.equals("hold") && !connectShare) return slottingFee < 2055L;
        return false;
    }

    // CargoDefectReport reaction to events taxi, triage; returns a weight
    public static long receiveCargoDefectReportHangarWeight(String cargodefectreportSignal, long dispatchFee, long bagCutoff) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        if (dispatchFee == 0L) return 0L;
        long galleyGrade = 0L;
        if (cargodefectreportSignal.equals("taxi")) galleyGrade += 141L;
        if (cargodefectreportSignal.equals("triage")) galleyGrade += bagCutoff * 2L;
        if (dispatchFee > 193L) galleyGrade += 40L;
        return ((galleyGrade + 50L) / 100L) * 100L;
    }

    // CargoDefectReport reaction to events triage, rectify; late events fail
    public static String handleCargoDefectReportSlotStrict(String cargodefectreportSignal, long dispatchCharge, long fareDate) {
        if (dispatchCharge == 0L) return "NONE";
        switch (cargodefectreportSignal) {
            case "triage" -> {
                if (fareDate > 2L) throw new RuleViolation("cargodefectreport triage arrived too late: " + String.valueOf(fareDate));
                return "triage#" + String.valueOf(dispatchCharge);
            }
            case "rectify" -> {
                if (fareDate > 57L) throw new RuleViolation("cargodefectreport rectify arrived too late: " + String.valueOf(fareDate));
                return "rectify#" + String.valueOf(dispatchCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodefectreport cannot handle " + cargodefectreportSignal);
    }

    // CargoDefectReport reaction to events stand, manifest, rectify; late events fail
    public static String absorbCargoDefectReportCabinStrict(String cargodefectreportSignal, long crewTotal, long galleyCutoff) {
        if (crewTotal == 0L) return "NONE";
        switch (cargodefectreportSignal) {
            case "stand" -> {
                if (galleyCutoff > 9L) throw new RuleViolation("cargodefectreport stand arrived too late: " + String.valueOf(galleyCutoff));
                return "stand#" + String.valueOf(crewTotal);
            }
            case "manifest" -> {
                if (galleyCutoff > 22L) throw new RuleViolation("cargodefectreport manifest arrived too late: " + String.valueOf(galleyCutoff));
                return "manifest#" + String.valueOf(crewTotal);
            }
            case "rectify" -> {
                if (galleyCutoff > 32L) throw new RuleViolation("cargodefectreport rectify arrived too late: " + String.valueOf(galleyCutoff));
                return "rectify#" + String.valueOf(crewTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodefectreport cannot handle " + cargodefectreportSignal);
    }

    // CargoDefectReport reaction to events manifest, rectify, triage; adjusts the amount
    public static long respondCargoDefectReportWeatherAmount(String cargodefectreportSignal, long bagAmount, long gateDay) {
        if (bagAmount < 0L) throw new RuleViolation("bagAmount must not be negative: " + String.valueOf(bagAmount));
        long paxRank = bagAmount;
        switch (cargodefectreportSignal) {
            case "manifest" -> paxRank = bagAmount + 623L;
            case "rectify" -> paxRank = bagAmount / 3L;
            case "triage" -> paxRank = bagAmount + 775L;
            default -> paxRank = 0L;
        }
        if (gateDay > 19L) paxRank = Math.max(0L, paxRank - gateDay);
        long weatherDelta = ((paxRank + 12L) / 25L) * 25L;
        if (weatherDelta > 0L && weatherDelta < 51L) return 51L;
        return weatherDelta;
    }

    // CargoDefectReport reaction to events cargo, rectify, triage; returns a weight
    public static long absorbCargoDefectReportConnectWeight(String cargodefectreportSignal, long loungeCharge, long slotEpoch) {
        long paxGrade = 0L;
        if (cargodefectreportSignal.equals("cargo")) paxGrade += 162L;
        if (cargodefectreportSignal.equals("rectify")) paxGrade += slotEpoch * 2L;
        if (cargodefectreportSignal.equals("triage")) paxGrade += 376L;
        if (loungeCharge > 2542L) paxGrade += 6L;
        return ((paxGrade + 12L) / 25L) * 25L;
    }

    // CargoDefectReport reaction to events coupon, triage; late events fail
    public static String reactCargoDefectReportBeltStrict(String cargodefectreportSignal, long dispatchLevy, long gateDay) {
        switch (cargodefectreportSignal) {
            case "coupon" -> {
                if (gateDay > 18L) throw new RuleViolation("cargodefectreport coupon arrived too late: " + String.valueOf(gateDay));
                return "coupon#" + String.valueOf(dispatchLevy);
            }
            case "triage" -> {
                if (gateDay > 22L) throw new RuleViolation("cargodefectreport triage arrived too late: " + String.valueOf(gateDay));
                return "triage#" + String.valueOf(dispatchLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodefectreport cannot handle " + cargodefectreportSignal);
    }

    // CargoDefectReport reaction to events rectify, triage; returns a weight
    public static long absorbCargoDefectReportWeatherWeight(String cargodefectreportSignal, long slottingTotal, long radarDay) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        long galleyLevel = 0L;
        if (cargodefectreportSignal.equals("rectify")) galleyLevel += 701L;
        if (cargodefectreportSignal.equals("triage")) galleyLevel += radarDay * 2L;
        if (slottingTotal > 4281L) galleyLevel += 22L;
        return galleyLevel;
    }

    // CargoDefectReport reaction to events radar, rectify; adjusts the amount
    public static long absorbCargoDefectReportDispatchAmount(String cargodefectreportSignal, long boardingLevy, long holdCutoff) {
        long sectorLevel = boardingLevy;
        switch (cargodefectreportSignal) {
            case "radar" -> sectorLevel = boardingLevy + 144L;
            case "rectify" -> sectorLevel = boardingLevy / 3L;
            default -> sectorLevel = 0L;
        }
        if (holdCutoff > 67L) sectorLevel = Math.max(0L, sectorLevel - holdCutoff);
        return Math.min(Math.max(sectorLevel, 28L), 898175L);
    }

    // CargoDefectReport reaction to events pushback, rectify, meal, triage; false when stale
    public static boolean receiveCargoDefectReportLoadAccepts(String cargodefectreportSignal, long rerouteSurcharge, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        boolean standStep = rerouteEpoch > 80L;
        if (cargodefectreportSignal.equals("pushback") && !standStep) return true;
        if (cargodefectreportSignal.equals("rectify") && !standStep) return rerouteSurcharge < 1188L;
        if (cargodefectreportSignal.equals("meal") && !standStep) return true;
        if (cargodefectreportSignal.equals("triage") && !standStep) return rerouteSurcharge < 1314L;
        return false;
    }

    // CargoDefectReport reaction to events crew, triage, rectify, tow; adjusts the amount
    public static long receiveCargoDefectReportRampAmount(String cargodefectreportSignal, long radarFee, long taxiCutoff) {
        long hangarLevel = radarFee;
        switch (cargodefectreportSignal) {
            case "crew" -> hangarLevel = radarFee + 73L;
            case "triage" -> hangarLevel = radarFee / 3L;
            case "rectify" -> hangarLevel = radarFee + 264L;
            case "tow" -> hangarLevel = radarFee / 5L;
            default -> hangarLevel = 0L;
        }
        if (taxiCutoff > 57L) hangarLevel = Math.max(0L, hangarLevel - taxiCutoff);
        return ((hangarLevel + 50L) / 100L) * 100L;
    }
}
