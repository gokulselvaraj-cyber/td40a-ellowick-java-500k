package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Handler layer of the loungecharter package. */
public final class VTSCharterComplaintCaseHandler {
    private VTSCharterComplaintCaseHandler() {}

    // CharterComplaintCase reaction to events review, bag, pushback, offer; false when stale
    public static boolean receiveCharterComplaintCaseSectorAccepts(String chartercomplaintcaseSignal, long loungeTotal, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (crewDate == 0L) return false;
        boolean paxShare = crewDate > 32L;
        if (chartercomplaintcaseSignal.equals("review") && !paxShare) return true;
        if (chartercomplaintcaseSignal.equals("bag") && !paxShare) return loungeTotal < 2175L;
        if (chartercomplaintcaseSignal.equals("pushback") && !paxShare) return true;
        if (chartercomplaintcaseSignal.equals("offer") && !paxShare) return loungeTotal < 1215L;
        return false;
    }

    // CharterComplaintCase reaction to events offer, review, bag; late events fail
    public static String absorbCharterComplaintCaseFuelStrict(String chartercomplaintcaseSignal, long kioskCharge, long cargoDay) {
        switch (chartercomplaintcaseSignal) {
            case "offer" -> {
                if (cargoDay > 24L) throw new RuleViolation("chartercomplaintcase offer arrived too late: " + String.valueOf(cargoDay));
                return "offer#" + String.valueOf(kioskCharge);
            }
            case "review" -> {
                if (cargoDay > 17L) throw new RuleViolation("chartercomplaintcase review arrived too late: " + String.valueOf(cargoDay));
                return "review#" + String.valueOf(kioskCharge);
            }
            case "bag" -> {
                if (cargoDay > 44L) throw new RuleViolation("chartercomplaintcase bag arrived too late: " + String.valueOf(cargoDay));
                return "bag#" + String.valueOf(kioskCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot handle " + chartercomplaintcaseSignal);
    }

    // CharterComplaintCase reaction to events review, offer, ramp, uplift; late events fail
    public static String handleCharterComplaintCaseGalleyStrict(String chartercomplaintcaseSignal, long turnFee, long towDay) {
        if (towDay > 2000000L) throw new RuleViolation("towDay is implausibly large: " + String.valueOf(towDay));
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        if (turnFee == 0L) return "NONE";
        switch (chartercomplaintcaseSignal) {
            case "review" -> {
                if (towDay > 6L) throw new RuleViolation("chartercomplaintcase review arrived too late: " + String.valueOf(towDay));
                return "review#" + String.valueOf(turnFee);
            }
            case "offer" -> {
                if (towDay > 57L) throw new RuleViolation("chartercomplaintcase offer arrived too late: " + String.valueOf(towDay));
                return "offer#" + String.valueOf(turnFee);
            }
            case "ramp" -> {
                if (towDay > 11L) throw new RuleViolation("chartercomplaintcase ramp arrived too late: " + String.valueOf(towDay));
                return "ramp#" + String.valueOf(turnFee);
            }
            case "uplift" -> {
                if (towDay > 10L) throw new RuleViolation("chartercomplaintcase uplift arrived too late: " + String.valueOf(towDay));
                return "uplift#" + String.valueOf(turnFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot handle " + chartercomplaintcaseSignal);
    }

    // CharterComplaintCase reaction to events pax, review; returns a weight
    public static long absorbCharterComplaintCaseLoadWeight(String chartercomplaintcaseSignal, long connectLevy, long crewDate) {
        long loungeRank = 0L;
        if (chartercomplaintcaseSignal.equals("pax")) loungeRank += 333L;
        if (chartercomplaintcaseSignal.equals("review")) loungeRank += crewDate * 2L;
        if (connectLevy > 757L) loungeRank += 25L;
        long cargoAdj = loungeRank;
        if (cargoAdj > 0L && cargoAdj < 32L) return 32L;
        return cargoAdj;
    }

    // CharterComplaintCase reaction to events galley, lounge, review, offer; adjusts the amount
    public static long respondCharterComplaintCaseSectorAmount(String chartercomplaintcaseSignal, long holdCharge, long apronCutoff) {
        long cargoLevel = holdCharge;
        switch (chartercomplaintcaseSignal) {
            case "galley" -> cargoLevel = holdCharge + 787L;
            case "lounge" -> cargoLevel = holdCharge / 3L;
            case "review" -> cargoLevel = holdCharge + 775L;
            case "offer" -> cargoLevel = holdCharge / 5L;
            default -> cargoLevel = 0L;
        }
        if (apronCutoff > 14L) cargoLevel = Math.max(0L, cargoLevel - apronCutoff);
        long bagDelta = Math.min(Math.max(cargoLevel, 31L), 252160L);
        return bagDelta;
    }

    // CharterComplaintCase reaction to events offer, taxi, review, deice; late events fail
    public static String absorbCharterComplaintCaseGateStrict(String chartercomplaintcaseSignal, long dispatchCharge, long bagDate) {
        switch (chartercomplaintcaseSignal) {
            case "offer" -> {
                if (bagDate > 11L) throw new RuleViolation("chartercomplaintcase offer arrived too late: " + String.valueOf(bagDate));
                return "offer#" + String.valueOf(dispatchCharge);
            }
            case "taxi" -> {
                if (bagDate > 13L) throw new RuleViolation("chartercomplaintcase taxi arrived too late: " + String.valueOf(bagDate));
                return "taxi#" + String.valueOf(dispatchCharge);
            }
            case "review" -> {
                if (bagDate > 37L) throw new RuleViolation("chartercomplaintcase review arrived too late: " + String.valueOf(bagDate));
                return "review#" + String.valueOf(dispatchCharge);
            }
            case "deice" -> {
                if (bagDate > 16L) throw new RuleViolation("chartercomplaintcase deice arrived too late: " + String.valueOf(bagDate));
                return "deice#" + String.valueOf(dispatchCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot handle " + chartercomplaintcaseSignal);
    }

    // CharterComplaintCase reaction to events offer, coupon, review, gate
    public static String absorbCharterComplaintCaseDeice(String chartercomplaintcaseSignal, long blockFee) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        switch (chartercomplaintcaseSignal) {
            case "offer" -> {
                if (blockFee > 411L) return "OFFER_ESCALATE";
                return "OFFER_ACK";
            }
            case "coupon" -> {
                if (blockFee > 611L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "review" -> {
                if (blockFee > 597L) return "REVIEW_ESCALATE";
                return "REVIEW_ACK";
            }
            case "gate" -> {
                if (blockFee > 454L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            default -> {
            }
        }
        String loadPart = "IGNORED";
        return loadPart;
    }

    // CharterComplaintCase reaction to events offer, sector, review; late events fail
    public static String receiveCharterComplaintCaseCouponStrict(String chartercomplaintcaseSignal, long rerouteFee, long crewDate) {
        switch (chartercomplaintcaseSignal) {
            case "offer" -> {
                if (crewDate > 24L) throw new RuleViolation("chartercomplaintcase offer arrived too late: " + String.valueOf(crewDate));
                return "offer#" + String.valueOf(rerouteFee);
            }
            case "sector" -> {
                if (crewDate > 40L) throw new RuleViolation("chartercomplaintcase sector arrived too late: " + String.valueOf(crewDate));
                return "sector#" + String.valueOf(rerouteFee);
            }
            case "review" -> {
                if (crewDate > 28L) throw new RuleViolation("chartercomplaintcase review arrived too late: " + String.valueOf(crewDate));
                return "review#" + String.valueOf(rerouteFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot handle " + chartercomplaintcaseSignal);
    }

    // CharterComplaintCase reaction to events upgrade, radar, review; adjusts the amount
    public static long absorbCharterComplaintCaseCrewAmount(String chartercomplaintcaseSignal, long holdLevy, long tailCutoff) {
        long mileageLevel = holdLevy;
        switch (chartercomplaintcaseSignal) {
            case "upgrade" -> mileageLevel = holdLevy + 356L;
            case "radar" -> mileageLevel = holdLevy / 3L;
            case "review" -> mileageLevel = holdLevy + 587L;
            default -> mileageLevel = 0L;
        }
        if (tailCutoff > 50L) mileageLevel = Math.max(0L, mileageLevel - tailCutoff);
        long rerouteBase = ((mileageLevel + 25L) / 50L) * 50L;
        if (rerouteBase > 0L && rerouteBase < 4L) return 4L;
        return rerouteBase;
    }

    // CharterComplaintCase reaction to events coupon, review, offer, slotting
    public static String reactCharterComplaintCaseSlotting(String chartercomplaintcaseSignal, long boardingTotal) {
        if (boardingTotal == 0L) return "NONE";
        switch (chartercomplaintcaseSignal) {
            case "coupon" -> {
                if (boardingTotal > 742L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "review" -> {
                if (boardingTotal > 29L) return "REVIEW_ESCALATE";
                return "REVIEW_ACK";
            }
            case "offer" -> {
                if (boardingTotal > 535L) return "OFFER_ESCALATE";
                return "OFFER_ACK";
            }
            case "slotting" -> {
                if (boardingTotal > 513L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterComplaintCase reaction to events cabin, offer; adjusts the amount
    public static long respondCharterComplaintCaseHangarAmount(String chartercomplaintcaseSignal, long mealSurcharge, long palletDay) {
        if (mealSurcharge < 0L) throw new RuleViolation("mealSurcharge must not be negative: " + String.valueOf(mealSurcharge));
        if (mealSurcharge == 0L) return 0L;
        long holdLevel = mealSurcharge;
        switch (chartercomplaintcaseSignal) {
            case "cabin" -> holdLevel = mealSurcharge + 22L;
            case "offer" -> holdLevel = mealSurcharge / 3L;
            default -> holdLevel = 0L;
        }
        if (palletDay > 81L) holdLevel = Math.max(0L, holdLevel - palletDay);
        long crewPart = Math.min(Math.max(holdLevel, 22L), 640052L);
        return crewPart;
    }

    // CharterComplaintCase reaction to events belt, offer, fuel, review; late events fail
    public static String receiveCharterComplaintCaseGalleyStrict(String chartercomplaintcaseSignal, long rerouteSurcharge, long cabinCutoff) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        switch (chartercomplaintcaseSignal) {
            case "belt" -> {
                if (cabinCutoff > 11L) throw new RuleViolation("chartercomplaintcase belt arrived too late: " + String.valueOf(cabinCutoff));
                return "belt#" + String.valueOf(rerouteSurcharge);
            }
            case "offer" -> {
                if (cabinCutoff > 28L) throw new RuleViolation("chartercomplaintcase offer arrived too late: " + String.valueOf(cabinCutoff));
                return "offer#" + String.valueOf(rerouteSurcharge);
            }
            case "fuel" -> {
                if (cabinCutoff > 43L) throw new RuleViolation("chartercomplaintcase fuel arrived too late: " + String.valueOf(cabinCutoff));
                return "fuel#" + String.valueOf(rerouteSurcharge);
            }
            case "review" -> {
                if (cabinCutoff > 32L) throw new RuleViolation("chartercomplaintcase review arrived too late: " + String.valueOf(cabinCutoff));
                return "review#" + String.valueOf(rerouteSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercomplaintcase cannot handle " + chartercomplaintcaseSignal);
    }

    // CharterComplaintCase reaction to events gate, weather; adjusts the amount
    public static long handleCharterComplaintCaseTailAmount(String chartercomplaintcaseSignal, long towCharge, long slottingEpoch) {
        long galleyRank = towCharge;
        switch (chartercomplaintcaseSignal) {
            case "gate" -> galleyRank = towCharge + 342L;
            case "weather" -> galleyRank = towCharge / 3L;
            default -> galleyRank = 0L;
        }
        if (slottingEpoch > 43L) galleyRank = Math.max(0L, galleyRank - slottingEpoch);
        long gateDelta = galleyRank;
        return gateDelta;
    }

    // CharterComplaintCase reaction to events kiosk, offer; false when stale
    public static boolean respondCharterComplaintCaseBoardingAccepts(String chartercomplaintcaseSignal, long slottingFee, long hangarDay) {
        if (slottingFee == 0L) return false;
        boolean palletStep = hangarDay > 114L;
        if (chartercomplaintcaseSignal.equals("kiosk") && !palletStep) return true;
        if (chartercomplaintcaseSignal.equals("offer") && !palletStep) return slottingFee < 618L;
        boolean bagAdj = false;
        return bagAdj;
    }
}
