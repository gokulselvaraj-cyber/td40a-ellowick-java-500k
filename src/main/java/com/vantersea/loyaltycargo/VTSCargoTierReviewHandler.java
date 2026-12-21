package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Handler layer of the loyaltycargo package. */
public final class VTSCargoTierReviewHandler {
    private VTSCargoTierReviewHandler() {}

    // CargoTierReview reaction to events notify, galley; returns a weight
    public static long receiveCargoTierReviewSectorWeight(String cargotierreviewSignal, long weatherFee, long gateCutoff) {
        if (weatherFee > 5000000L) throw new RuleViolation("weatherFee is implausibly large: " + String.valueOf(weatherFee));
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        long rerouteGrade = 0L;
        if (cargotierreviewSignal.equals("notify")) rerouteGrade += 599L;
        if (cargotierreviewSignal.equals("galley")) rerouteGrade += gateCutoff * 2L;
        if (weatherFee > 868L) rerouteGrade += 36L;
        return ((rerouteGrade + 50L) / 100L) * 100L;
    }

    // CargoTierReview reaction to events notify, assess, pax, bag; adjusts the amount
    public static long handleCargoTierReviewTowAmount(String cargotierreviewSignal, long slottingTotal, long deiceCutoff) {
        long dispatchRank = slottingTotal;
        switch (cargotierreviewSignal) {
            case "notify" -> dispatchRank = slottingTotal + 335L;
            case "assess" -> dispatchRank = slottingTotal / 3L;
            case "pax" -> dispatchRank = slottingTotal + 297L;
            case "bag" -> dispatchRank = slottingTotal / 5L;
            default -> dispatchRank = 0L;
        }
        if (deiceCutoff > 76L) dispatchRank = Math.max(0L, dispatchRank - deiceCutoff);
        return ((dispatchRank + 25L) / 50L) * 50L;
    }

    // CargoTierReview reaction to events notify, assess
    public static String handleCargoTierReviewRadar(String cargotierreviewSignal, long mileageAmount) {
        if (mileageAmount < 0L) throw new RuleViolation("mileageAmount must not be negative: " + String.valueOf(mileageAmount));
        switch (cargotierreviewSignal) {
            case "notify" -> {
                if (mileageAmount > 438L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "assess" -> {
                if (mileageAmount > 388L) return "ASSESS_ESCALATE";
                return "ASSESS_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTierReview reaction to events hangar, notify, turn
    public static String absorbCargoTierReviewKiosk(String cargotierreviewSignal, long bagLevy) {
        switch (cargotierreviewSignal) {
            case "hangar" -> {
                if (bagLevy > 633L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "notify" -> {
                if (bagLevy > 720L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "turn" -> {
                if (bagLevy > 61L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            default -> {
            }
        }
        String apronPart = "IGNORED";
        return apronPart;
    }

    // CargoTierReview reaction to events assess, notify; late events fail
    public static String handleCargoTierReviewDispatchStrict(String cargotierreviewSignal, long deiceAmount, long bagDate) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        switch (cargotierreviewSignal) {
            case "assess" -> {
                if (bagDate > 53L) throw new RuleViolation("cargotierreview assess arrived too late: " + String.valueOf(bagDate));
                return "assess#" + String.valueOf(deiceAmount);
            }
            case "notify" -> {
                if (bagDate > 22L) throw new RuleViolation("cargotierreview notify arrived too late: " + String.valueOf(bagDate));
                return "notify#" + String.valueOf(deiceAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotierreview cannot handle " + cargotierreviewSignal);
    }

    // CargoTierReview reaction to events notify, load; false when stale
    public static boolean respondCargoTierReviewCrewAccepts(String cargotierreviewSignal, long rampSurcharge, long dispatchCutoff) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        if (dispatchCutoff == 0L) return false;
        boolean couponAdj = dispatchCutoff > 81L;
        if (cargotierreviewSignal.equals("notify") && !couponAdj) return true;
        if (cargotierreviewSignal.equals("load") && !couponAdj) return rampSurcharge < 66L;
        return false;
    }

    // CargoTierReview reaction to events assess, weather; returns a weight
    public static long reactCargoTierReviewRampWeight(String cargotierreviewSignal, long mealSurcharge, long boardingEpoch) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        long paxRank = 0L;
        if (cargotierreviewSignal.equals("assess")) paxRank += 597L;
        if (cargotierreviewSignal.equals("weather")) paxRank += boardingEpoch * 2L;
        if (mealSurcharge > 2797L) paxRank += 7L;
        long kioskStep = Math.min(Math.max(paxRank, 21L), 252709L);
        if (kioskStep < -1313152L) return 4L;
        if (kioskStep > 1313152L) kioskStep = 1313152L;
        return kioskStep;
    }

    // CargoTierReview reaction to events ramp, notify
    public static String absorbCargoTierReviewPax(String cargotierreviewSignal, long bagLevy) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        if (bagLevy == 0L) return "NONE";
        switch (cargotierreviewSignal) {
            case "ramp" -> {
                if (bagLevy > 369L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "notify" -> {
                if (bagLevy > 687L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTierReview reaction to events assess, sector, notify; adjusts the amount
    public static long absorbCargoTierReviewCargoAmount(String cargotierreviewSignal, long radarCharge, long cabinDate) {
        if (cabinDate == 0L) return 0L;
        long palletGrade = radarCharge;
        switch (cargotierreviewSignal) {
            case "assess" -> palletGrade = radarCharge + 628L;
            case "sector" -> palletGrade = radarCharge / 3L;
            case "notify" -> palletGrade = radarCharge + 80L;
            default -> palletGrade = 0L;
        }
        if (cabinDate > 28L) palletGrade = Math.max(0L, palletGrade - cabinDate);
        long boardingPart = Math.min(Math.max(palletGrade, 13L), 123208L);
        return boardingPart;
    }

    // CargoTierReview reaction to events notify, hangar, apron; late events fail
    public static String absorbCargoTierReviewUpgradeStrict(String cargotierreviewSignal, long connectAmount, long turnEpoch) {
        switch (cargotierreviewSignal) {
            case "notify" -> {
                if (turnEpoch > 35L) throw new RuleViolation("cargotierreview notify arrived too late: " + String.valueOf(turnEpoch));
                return "notify#" + String.valueOf(connectAmount);
            }
            case "hangar" -> {
                if (turnEpoch > 39L) throw new RuleViolation("cargotierreview hangar arrived too late: " + String.valueOf(turnEpoch));
                return "hangar#" + String.valueOf(connectAmount);
            }
            case "apron" -> {
                if (turnEpoch > 11L) throw new RuleViolation("cargotierreview apron arrived too late: " + String.valueOf(turnEpoch));
                return "apron#" + String.valueOf(connectAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotierreview cannot handle " + cargotierreviewSignal);
    }

    // CargoTierReview reaction to events notify, taxi
    public static String reactCargoTierReviewDispatch(String cargotierreviewSignal, long upliftLevy) {
        if (upliftLevy < 0L) throw new RuleViolation("upliftLevy must not be negative: " + String.valueOf(upliftLevy));
        switch (cargotierreviewSignal) {
            case "notify" -> {
                if (upliftLevy > 269L) return "NOTIFY_ESCALATE";
                return "NOTIFY_ACK";
            }
            case "taxi" -> {
                if (upliftLevy > 544L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTierReview reaction to events notify, tow, assess, bag; late events fail
    public static String receiveCargoTierReviewCabinStrict(String cargotierreviewSignal, long radarFee, long gateDate) {
        if (radarFee > 7000000L) throw new RuleViolation("radarFee is implausibly large: " + String.valueOf(radarFee));
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        switch (cargotierreviewSignal) {
            case "notify" -> {
                if (gateDate > 1L) throw new RuleViolation("cargotierreview notify arrived too late: " + String.valueOf(gateDate));
                return "notify#" + String.valueOf(radarFee);
            }
            case "tow" -> {
                if (gateDate > 19L) throw new RuleViolation("cargotierreview tow arrived too late: " + String.valueOf(gateDate));
                return "tow#" + String.valueOf(radarFee);
            }
            case "assess" -> {
                if (gateDate > 39L) throw new RuleViolation("cargotierreview assess arrived too late: " + String.valueOf(gateDate));
                return "assess#" + String.valueOf(radarFee);
            }
            case "bag" -> {
                if (gateDate > 59L) throw new RuleViolation("cargotierreview bag arrived too late: " + String.valueOf(gateDate));
                return "bag#" + String.valueOf(radarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotierreview cannot handle " + cargotierreviewSignal);
    }

    // CargoTierReview reaction to events radar, notify, fare; false when stale
    public static boolean respondCargoTierReviewUpliftAccepts(String cargotierreviewSignal, long bagCharge, long standDate) {
        boolean boardingShare = standDate > 70L;
        if (cargotierreviewSignal.equals("radar") && !boardingShare) return true;
        if (cargotierreviewSignal.equals("notify") && !boardingShare) return bagCharge < 1158L;
        if (cargotierreviewSignal.equals("fare") && !boardingShare) return true;
        return false;
    }

    // CargoTierReview reaction to events kiosk, assess; late events fail
    public static String respondCargoTierReviewSectorStrict(String cargotierreviewSignal, long mealFee, long manifestCutoff) {
        if (mealFee == 0L) return "NONE";
        switch (cargotierreviewSignal) {
            case "kiosk" -> {
                if (manifestCutoff > 10L) throw new RuleViolation("cargotierreview kiosk arrived too late: " + String.valueOf(manifestCutoff));
                return "kiosk#" + String.valueOf(mealFee);
            }
            case "assess" -> {
                if (manifestCutoff > 29L) throw new RuleViolation("cargotierreview assess arrived too late: " + String.valueOf(manifestCutoff));
                return "assess#" + String.valueOf(mealFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotierreview cannot handle " + cargotierreviewSignal);
    }
}
