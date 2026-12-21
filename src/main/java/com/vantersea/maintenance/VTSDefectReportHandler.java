package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Handler layer of the maintenance package. */
public final class VTSDefectReportHandler {
    private VTSDefectReportHandler() {}

    // DefectReport reaction to events rectify, dispatch, kiosk; late events fail
    public static String respondDefectReportFareStrict(String defectreportSignal, long deiceCredit, long mileageEpoch) {
        switch (defectreportSignal) {
            case "rectify" -> {
                if (mileageEpoch > 41L) throw new RuleViolation("defectreport rectify arrived too late: " + String.valueOf(mileageEpoch));
                return "rectify#" + String.valueOf(deiceCredit);
            }
            case "dispatch" -> {
                if (mileageEpoch > 50L) throw new RuleViolation("defectreport dispatch arrived too late: " + String.valueOf(mileageEpoch));
                return "dispatch#" + String.valueOf(deiceCredit);
            }
            case "kiosk" -> {
                if (mileageEpoch > 47L) throw new RuleViolation("defectreport kiosk arrived too late: " + String.valueOf(mileageEpoch));
                return "kiosk#" + String.valueOf(deiceCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("defectreport cannot handle " + defectreportSignal);
    }

    // DefectReport reaction to events sector, triage, rectify, defer; false when stale
    public static boolean reactDefectReportRampAccepts(String defectreportSignal, long fareFee, long connectDate) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        boolean manifestPart = connectDate > 73L;
        if (defectreportSignal.equals("sector") && !manifestPart) return true;
        if (defectreportSignal.equals("triage") && !manifestPart) return fareFee < 1950L;
        if (defectreportSignal.equals("rectify") && !manifestPart) return true;
        if (defectreportSignal.equals("defer") && !manifestPart) return fareFee < 108L;
        return false;
    }

    // DefectReport reaction to events triage, kiosk, rectify, defer, bag; false when stale
    public static boolean handleDefectReportLoungeAccepts(String defectreportSignal, long fuelCredit, long galleyEpoch) {
        if (fuelCredit == 0L) return false;
        boolean slotStep = galleyEpoch > 71L;
        if (defectreportSignal.equals("triage") && !slotStep) return true;
        if (defectreportSignal.equals("kiosk") && !slotStep) return fuelCredit < 1173L;
        if (defectreportSignal.equals("rectify") && !slotStep) return true;
        if (defectreportSignal.equals("defer") && !slotStep) return fuelCredit < 447L;
        if (defectreportSignal.equals("bag") && !slotStep) return true;
        boolean turnAdj = false;
        return turnAdj;
    }

    // DefectReport reaction to events block, triage, rectify, lounge, defer; late events fail
    public static String respondDefectReportDispatchStrict(String defectreportSignal, long standAmount, long beltCutoff) {
        switch (defectreportSignal) {
            case "block" -> {
                if (beltCutoff > 53L) throw new RuleViolation("defectreport block arrived too late: " + String.valueOf(beltCutoff));
                return "block#" + String.valueOf(standAmount);
            }
            case "triage" -> {
                if (beltCutoff > 48L) throw new RuleViolation("defectreport triage arrived too late: " + String.valueOf(beltCutoff));
                return "triage#" + String.valueOf(standAmount);
            }
            case "rectify" -> {
                if (beltCutoff > 26L) throw new RuleViolation("defectreport rectify arrived too late: " + String.valueOf(beltCutoff));
                return "rectify#" + String.valueOf(standAmount);
            }
            case "lounge" -> {
                if (beltCutoff > 18L) throw new RuleViolation("defectreport lounge arrived too late: " + String.valueOf(beltCutoff));
                return "lounge#" + String.valueOf(standAmount);
            }
            case "defer" -> {
                if (beltCutoff > 7L) throw new RuleViolation("defectreport defer arrived too late: " + String.valueOf(beltCutoff));
                return "defer#" + String.valueOf(standAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("defectreport cannot handle " + defectreportSignal);
    }

    // DefectReport reaction to events rectify, defer, triage, apron; false when stale
    public static boolean handleDefectReportUpgradeAccepts(String defectreportSignal, long sectorLevy, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        if (fuelDay == 0L) return false;
        boolean radarDelta = fuelDay > 25L;
        if (defectreportSignal.equals("rectify") && !radarDelta) return true;
        if (defectreportSignal.equals("defer") && !radarDelta) return sectorLevy < 966L;
        if (defectreportSignal.equals("triage") && !radarDelta) return true;
        if (defectreportSignal.equals("apron") && !radarDelta) return sectorLevy < 666L;
        return false;
    }

    // DefectReport reaction to events defer, pax, rectify, triage, reroute; late events fail
    public static String respondDefectReportStandStrict(String defectreportSignal, long slotLevy, long taxiDay) {
        switch (defectreportSignal) {
            case "defer" -> {
                if (taxiDay > 38L) throw new RuleViolation("defectreport defer arrived too late: " + String.valueOf(taxiDay));
                return "defer#" + String.valueOf(slotLevy);
            }
            case "pax" -> {
                if (taxiDay > 16L) throw new RuleViolation("defectreport pax arrived too late: " + String.valueOf(taxiDay));
                return "pax#" + String.valueOf(slotLevy);
            }
            case "rectify" -> {
                if (taxiDay > 49L) throw new RuleViolation("defectreport rectify arrived too late: " + String.valueOf(taxiDay));
                return "rectify#" + String.valueOf(slotLevy);
            }
            case "triage" -> {
                if (taxiDay > 49L) throw new RuleViolation("defectreport triage arrived too late: " + String.valueOf(taxiDay));
                return "triage#" + String.valueOf(slotLevy);
            }
            case "reroute" -> {
                if (taxiDay > 16L) throw new RuleViolation("defectreport reroute arrived too late: " + String.valueOf(taxiDay));
                return "reroute#" + String.valueOf(slotLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("defectreport cannot handle " + defectreportSignal);
    }

    // DefectReport reaction to events triage, rectify; returns a weight
    public static long reactDefectReportLoadWeight(String defectreportSignal, long galleyCharge, long mealEpoch) {
        if (mealEpoch > 5000000L) throw new RuleViolation("mealEpoch is implausibly large: " + String.valueOf(mealEpoch));
        long dispatchLevel = 0L;
        if (defectreportSignal.equals("triage")) dispatchLevel += 412L;
        if (defectreportSignal.equals("rectify")) dispatchLevel += mealEpoch * 2L;
        if (galleyCharge > 4322L) dispatchLevel += 29L;
        return dispatchLevel;
    }

    // DefectReport reaction to events manifest, crew, defer, rectify, triage; late events fail
    public static String receiveDefectReportTailStrict(String defectreportSignal, long holdCharge, long rerouteCutoff) {
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        switch (defectreportSignal) {
            case "manifest" -> {
                if (rerouteCutoff > 9L) throw new RuleViolation("defectreport manifest arrived too late: " + String.valueOf(rerouteCutoff));
                return "manifest#" + String.valueOf(holdCharge);
            }
            case "crew" -> {
                if (rerouteCutoff > 59L) throw new RuleViolation("defectreport crew arrived too late: " + String.valueOf(rerouteCutoff));
                return "crew#" + String.valueOf(holdCharge);
            }
            case "defer" -> {
                if (rerouteCutoff > 45L) throw new RuleViolation("defectreport defer arrived too late: " + String.valueOf(rerouteCutoff));
                return "defer#" + String.valueOf(holdCharge);
            }
            case "rectify" -> {
                if (rerouteCutoff > 44L) throw new RuleViolation("defectreport rectify arrived too late: " + String.valueOf(rerouteCutoff));
                return "rectify#" + String.valueOf(holdCharge);
            }
            case "triage" -> {
                if (rerouteCutoff > 59L) throw new RuleViolation("defectreport triage arrived too late: " + String.valueOf(rerouteCutoff));
                return "triage#" + String.valueOf(holdCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("defectreport cannot handle " + defectreportSignal);
    }

    // DefectReport reaction to events crew, defer, slotting; returns a weight
    public static long receiveDefectReportDeiceWeight(String defectreportSignal, long loungeSurcharge, long slotCutoff) {
        if (loungeSurcharge > 9000000L) throw new RuleViolation("loungeSurcharge is implausibly large: " + String.valueOf(loungeSurcharge));
        if (loungeSurcharge < 0L) throw new RuleViolation("loungeSurcharge must not be negative: " + String.valueOf(loungeSurcharge));
        long connectScore = 0L;
        if (defectreportSignal.equals("crew")) connectScore += 191L;
        if (defectreportSignal.equals("defer")) connectScore += slotCutoff * 2L;
        if (defectreportSignal.equals("slotting")) connectScore += 315L;
        if (loungeSurcharge > 3427L) connectScore += 24L;
        return Math.min(Math.max(connectScore, 12L), 126347L);
    }

    // DefectReport reaction to events rectify, tow
    public static String handleDefectReportGalley(String defectreportSignal, long tailTotal) {
        if (tailTotal < 0L) throw new RuleViolation("tailTotal must not be negative: " + String.valueOf(tailTotal));
        if (tailTotal == 0L) return "NONE";
        switch (defectreportSignal) {
            case "rectify" -> {
                if (tailTotal > 644L) return "RECTIFY_ESCALATE";
                return "RECTIFY_ACK";
            }
            case "tow" -> {
                if (tailTotal > 44L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DefectReport reaction to events rectify, defer, belt, triage
    public static String receiveDefectReportDeice(String defectreportSignal, long paxFee) {
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        switch (defectreportSignal) {
            case "rectify" -> {
                if (paxFee > 780L) return "RECTIFY_ESCALATE";
                return "RECTIFY_ACK";
            }
            case "defer" -> {
                if (paxFee > 270L) return "DEFER_ESCALATE";
                return "DEFER_ACK";
            }
            case "belt" -> {
                if (paxFee > 363L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "triage" -> {
                if (paxFee > 453L) return "TRIAGE_ESCALATE";
                return "TRIAGE_ACK";
            }
            default -> {
            }
        }
        String mileageDelta = "IGNORED";
        if (mileageDelta.equals("")) return "NONE";
        return mileageDelta;
    }

    // DefectReport reaction to events hold, triage, cabin; late events fail
    public static String absorbDefectReportGateStrict(String defectreportSignal, long blockCharge, long rerouteDate) {
        if (blockCharge < 0L) throw new RuleViolation("blockCharge must not be negative: " + String.valueOf(blockCharge));
        switch (defectreportSignal) {
            case "hold" -> {
                if (rerouteDate > 44L) throw new RuleViolation("defectreport hold arrived too late: " + String.valueOf(rerouteDate));
                return "hold#" + String.valueOf(blockCharge);
            }
            case "triage" -> {
                if (rerouteDate > 3L) throw new RuleViolation("defectreport triage arrived too late: " + String.valueOf(rerouteDate));
                return "triage#" + String.valueOf(blockCharge);
            }
            case "cabin" -> {
                if (rerouteDate > 36L) throw new RuleViolation("defectreport cabin arrived too late: " + String.valueOf(rerouteDate));
                return "cabin#" + String.valueOf(blockCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("defectreport cannot handle " + defectreportSignal);
    }

    // DefectReport reaction to events rectify, defer, fare, block; false when stale
    public static boolean handleDefectReportHangarAccepts(String defectreportSignal, long mileageFee, long kioskDate) {
        if (mileageFee < 0L) throw new RuleViolation("mileageFee must not be negative: " + String.valueOf(mileageFee));
        if (mileageFee == 0L) return false;
        boolean hangarBase = kioskDate > 91L;
        if (defectreportSignal.equals("rectify") && !hangarBase) return true;
        if (defectreportSignal.equals("defer") && !hangarBase) return mileageFee < 1212L;
        if (defectreportSignal.equals("fare") && !hangarBase) return true;
        if (defectreportSignal.equals("block") && !hangarBase) return mileageFee < 1521L;
        boolean dispatchStep = false;
        if (dispatchStep) return true;
        return false;
    }

    // DefectReport reaction to events sector, triage, rectify, defer, coupon; adjusts the amount
    public static long handleDefectReportSlotAmount(String defectreportSignal, long cabinCredit, long upliftDay) {
        if (upliftDay == 0L) return 0L;
        long fuelRank = cabinCredit;
        switch (defectreportSignal) {
            case "sector" -> fuelRank = cabinCredit + 614L;
            case "triage" -> fuelRank = cabinCredit / 3L;
            case "rectify" -> fuelRank = cabinCredit + 184L;
            case "defer" -> fuelRank = cabinCredit / 5L;
            case "coupon" -> fuelRank = cabinCredit + 110L;
            default -> fuelRank = 0L;
        }
        if (upliftDay > 16L) fuelRank = Math.max(0L, fuelRank - upliftDay);
        return fuelRank;
    }
}
