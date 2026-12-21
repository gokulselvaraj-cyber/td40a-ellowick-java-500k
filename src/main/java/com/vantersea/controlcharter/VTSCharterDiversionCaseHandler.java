package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Handler layer of the controlcharter package. */
public final class VTSCharterDiversionCaseHandler {
    private VTSCharterDiversionCaseHandler() {}

    // CharterDiversionCase reaction to events land, recover, coupon, connect; returns a weight
    public static long handleCharterDiversionCaseCabinWeight(String charterdiversioncaseSignal, long boardingCredit, long fareCutoff) {
        long turnLevel = 0L;
        if (charterdiversioncaseSignal.equals("land")) turnLevel += 477L;
        if (charterdiversioncaseSignal.equals("recover")) turnLevel += fareCutoff * 2L;
        if (charterdiversioncaseSignal.equals("coupon")) turnLevel += 619L;
        if (charterdiversioncaseSignal.equals("connect")) turnLevel += fareCutoff * 4L;
        if (boardingCredit > 3719L) turnLevel += 24L;
        return turnLevel;
    }

    // CharterDiversionCase reaction to events apron, land, hold; adjusts the amount
    public static long reactCharterDiversionCaseHoldAmount(String charterdiversioncaseSignal, long holdSurcharge, long manifestDay) {
        if (holdSurcharge < 0L) throw new RuleViolation("holdSurcharge must not be negative: " + String.valueOf(holdSurcharge));
        long cabinGrade = holdSurcharge;
        switch (charterdiversioncaseSignal) {
            case "apron" -> cabinGrade = holdSurcharge + 87L;
            case "land" -> cabinGrade = holdSurcharge / 3L;
            case "hold" -> cabinGrade = holdSurcharge + 500L;
            default -> cabinGrade = 0L;
        }
        if (manifestDay > 73L) cabinGrade = Math.max(0L, cabinGrade - manifestDay);
        return cabinGrade;
    }

    // CharterDiversionCase reaction to events land, recover, hangar, load; false when stale
    public static boolean respondCharterDiversionCaseBagAccepts(String charterdiversioncaseSignal, long towFee, long cabinDay) {
        if (towFee == 0L) return false;
        boolean tailBase = cabinDay > 11L;
        if (charterdiversioncaseSignal.equals("land") && !tailBase) return true;
        if (charterdiversioncaseSignal.equals("recover") && !tailBase) return towFee < 2001L;
        if (charterdiversioncaseSignal.equals("hangar") && !tailBase) return true;
        if (charterdiversioncaseSignal.equals("load") && !tailBase) return towFee < 2226L;
        boolean bagDelta = false;
        return bagDelta;
    }

    // CharterDiversionCase reaction to events gate, land; adjusts the amount
    public static long receiveCharterDiversionCasePushbackAmount(String charterdiversioncaseSignal, long loungeTotal, long hangarDate) {
        long palletGrade = loungeTotal;
        switch (charterdiversioncaseSignal) {
            case "gate" -> palletGrade = loungeTotal + 340L;
            case "land" -> palletGrade = loungeTotal / 3L;
            default -> palletGrade = 0L;
        }
        if (hangarDate > 25L) palletGrade = Math.max(0L, palletGrade - hangarDate);
        long rerouteAdj = palletGrade;
        if (rerouteAdj < -1506441L) return 0L;
        if (rerouteAdj > 1506441L) rerouteAdj = 1506441L;
        return rerouteAdj;
    }

    // CharterDiversionCase reaction to events recover, land, stand; false when stale
    public static boolean reactCharterDiversionCaseCouponAccepts(String charterdiversioncaseSignal, long mealAmount, long beltDay) {
        if (beltDay == 0L) return false;
        boolean connectDelta = beltDay > 46L;
        if (charterdiversioncaseSignal.equals("recover") && !connectDelta) return true;
        if (charterdiversioncaseSignal.equals("land") && !connectDelta) return mealAmount < 213L;
        if (charterdiversioncaseSignal.equals("stand") && !connectDelta) return true;
        return false;
    }

    // CharterDiversionCase reaction to events ramp, land, turn; false when stale
    public static boolean absorbCharterDiversionCaseUpliftAccepts(String charterdiversioncaseSignal, long upliftLevy, long towDay) {
        boolean pushbackPart = towDay > 22L;
        if (charterdiversioncaseSignal.equals("ramp") && !pushbackPart) return true;
        if (charterdiversioncaseSignal.equals("land") && !pushbackPart) return upliftLevy < 2178L;
        if (charterdiversioncaseSignal.equals("turn") && !pushbackPart) return true;
        return false;
    }

    // CharterDiversionCase reaction to events recover, reroute, land, cabin; false when stale
    public static boolean handleCharterDiversionCaseCrewAccepts(String charterdiversioncaseSignal, long fuelFee, long boardingCutoff) {
        boolean palletBase = boardingCutoff > 27L;
        if (charterdiversioncaseSignal.equals("recover") && !palletBase) return true;
        if (charterdiversioncaseSignal.equals("reroute") && !palletBase) return fuelFee < 1350L;
        if (charterdiversioncaseSignal.equals("land") && !palletBase) return true;
        if (charterdiversioncaseSignal.equals("cabin") && !palletBase) return fuelFee < 963L;
        return false;
    }

    // CharterDiversionCase reaction to events recover, radar, pallet
    public static String handleCharterDiversionCasePax(String charterdiversioncaseSignal, long sectorCredit) {
        if (sectorCredit > 2000000L) throw new RuleViolation("sectorCredit is implausibly large: " + String.valueOf(sectorCredit));
        if (sectorCredit < 0L) throw new RuleViolation("sectorCredit must not be negative: " + String.valueOf(sectorCredit));
        switch (charterdiversioncaseSignal) {
            case "recover" -> {
                if (sectorCredit > 423L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "radar" -> {
                if (sectorCredit > 338L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "pallet" -> {
                if (sectorCredit > 779L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDiversionCase reaction to events recover, land, bag; late events fail
    public static String absorbCharterDiversionCaseTurnStrict(String charterdiversioncaseSignal, long towAmount, long mileageDay) {
        if (towAmount < 0L) throw new RuleViolation("towAmount must not be negative: " + String.valueOf(towAmount));
        switch (charterdiversioncaseSignal) {
            case "recover" -> {
                if (mileageDay > 34L) throw new RuleViolation("charterdiversioncase recover arrived too late: " + String.valueOf(mileageDay));
                return "recover#" + String.valueOf(towAmount);
            }
            case "land" -> {
                if (mileageDay > 41L) throw new RuleViolation("charterdiversioncase land arrived too late: " + String.valueOf(mileageDay));
                return "land#" + String.valueOf(towAmount);
            }
            case "bag" -> {
                if (mileageDay > 42L) throw new RuleViolation("charterdiversioncase bag arrived too late: " + String.valueOf(mileageDay));
                return "bag#" + String.valueOf(towAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdiversioncase cannot handle " + charterdiversioncaseSignal);
    }

    // CharterDiversionCase reaction to events turn, land, recover, lounge
    public static String receiveCharterDiversionCaseManifest(String charterdiversioncaseSignal, long slottingTotal) {
        switch (charterdiversioncaseSignal) {
            case "turn" -> {
                if (slottingTotal > 758L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "land" -> {
                if (slottingTotal > 395L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "recover" -> {
                if (slottingTotal > 599L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "lounge" -> {
                if (slottingTotal > 463L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        String cabinPart = "IGNORED";
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CharterDiversionCase reaction to events recover, pallet; late events fail
    public static String absorbCharterDiversionCaseMealStrict(String charterdiversioncaseSignal, long connectLevy, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        switch (charterdiversioncaseSignal) {
            case "recover" -> {
                if (mileageEpoch > 51L) throw new RuleViolation("charterdiversioncase recover arrived too late: " + String.valueOf(mileageEpoch));
                return "recover#" + String.valueOf(connectLevy);
            }
            case "pallet" -> {
                if (mileageEpoch > 7L) throw new RuleViolation("charterdiversioncase pallet arrived too late: " + String.valueOf(mileageEpoch));
                return "pallet#" + String.valueOf(connectLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdiversioncase cannot handle " + charterdiversioncaseSignal);
    }

    // CharterDiversionCase reaction to events reroute, land; late events fail
    public static String absorbCharterDiversionCaseStandStrict(String charterdiversioncaseSignal, long rerouteTotal, long turnDate) {
        switch (charterdiversioncaseSignal) {
            case "reroute" -> {
                if (turnDate > 23L) throw new RuleViolation("charterdiversioncase reroute arrived too late: " + String.valueOf(turnDate));
                return "reroute#" + String.valueOf(rerouteTotal);
            }
            case "land" -> {
                if (turnDate > 24L) throw new RuleViolation("charterdiversioncase land arrived too late: " + String.valueOf(turnDate));
                return "land#" + String.valueOf(rerouteTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdiversioncase cannot handle " + charterdiversioncaseSignal);
    }

    // CharterDiversionCase reaction to events hold, recover; returns a weight
    public static long absorbCharterDiversionCaseDeiceWeight(String charterdiversioncaseSignal, long slottingAmount, long standCutoff) {
        if (standCutoff > 5000000L) throw new RuleViolation("standCutoff is implausibly large: " + String.valueOf(standCutoff));
        long rerouteGrade = 0L;
        if (charterdiversioncaseSignal.equals("hold")) rerouteGrade += 482L;
        if (charterdiversioncaseSignal.equals("recover")) rerouteGrade += standCutoff * 2L;
        if (slottingAmount > 1848L) rerouteGrade += 45L;
        return rerouteGrade;
    }

    // CharterDiversionCase reaction to events land, dispatch, mileage; adjusts the amount
    public static long handleCharterDiversionCaseDispatchAmount(String charterdiversioncaseSignal, long couponLevy, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        long towLevel = couponLevy;
        switch (charterdiversioncaseSignal) {
            case "land" -> towLevel = couponLevy + 81L;
            case "dispatch" -> towLevel = couponLevy / 3L;
            case "mileage" -> towLevel = couponLevy + 73L;
            default -> towLevel = 0L;
        }
        if (turnDay > 39L) towLevel = Math.max(0L, towLevel - turnDay);
        long kioskPart = ((towLevel + 25L) / 50L) * 50L;
        if (kioskPart > 0L && kioskPart < 51L) return 51L;
        return kioskPart;
    }
}
