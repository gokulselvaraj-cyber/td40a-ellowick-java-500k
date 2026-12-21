package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Handler layer of the revenuecharter package. */
public final class VTSCharterRefundRequestHandler {
    private VTSCharterRefundRequestHandler() {}

    // CharterRefundRequest reaction to events turn, approve, deny, crew; false when stale
    public static boolean absorbCharterRefundRequestGalleyAccepts(String charterrefundrequestSignal, long bagFee, long dispatchDate) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        boolean standBase = dispatchDate > 56L;
        if (charterrefundrequestSignal.equals("turn") && !standBase) return true;
        if (charterrefundrequestSignal.equals("approve") && !standBase) return bagFee < 1230L;
        if (charterrefundrequestSignal.equals("deny") && !standBase) return true;
        if (charterrefundrequestSignal.equals("crew") && !standBase) return bagFee < 783L;
        boolean slotDelta = false;
        return slotDelta;
    }

    // CharterRefundRequest reaction to events remit, approve, deny; adjusts the amount
    public static long receiveCharterRefundRequestPalletAmount(String charterrefundrequestSignal, long mileageTotal, long holdDate) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        long blockRank = mileageTotal;
        switch (charterrefundrequestSignal) {
            case "remit" -> blockRank = mileageTotal + 434L;
            case "approve" -> blockRank = mileageTotal / 3L;
            case "deny" -> blockRank = mileageTotal + 703L;
            default -> blockRank = 0L;
        }
        if (holdDate > 75L) blockRank = Math.max(0L, blockRank - holdDate);
        long turnShare = ((blockRank + 5L) / 10L) * 10L;
        if (turnShare < -6972616L) return 1L;
        if (turnShare > 6972616L) turnShare = 6972616L;
        return turnShare;
    }

    // CharterRefundRequest reaction to events remit, sector, approve, cargo, deny
    public static String receiveCharterRefundRequestWeather(String charterrefundrequestSignal, long towSurcharge) {
        if (towSurcharge == 0L) return "NONE";
        switch (charterrefundrequestSignal) {
            case "remit" -> {
                if (towSurcharge > 8L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            case "sector" -> {
                if (towSurcharge > 257L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "approve" -> {
                if (towSurcharge > 777L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "cargo" -> {
                if (towSurcharge > 549L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "deny" -> {
                if (towSurcharge > 315L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRefundRequest reaction to events block, approve, dispatch, deny; late events fail
    public static String receiveCharterRefundRequestApronStrict(String charterrefundrequestSignal, long dispatchAmount, long galleyDate) {
        switch (charterrefundrequestSignal) {
            case "block" -> {
                if (galleyDate > 25L) throw new RuleViolation("charterrefundrequest block arrived too late: " + String.valueOf(galleyDate));
                return "block#" + String.valueOf(dispatchAmount);
            }
            case "approve" -> {
                if (galleyDate > 6L) throw new RuleViolation("charterrefundrequest approve arrived too late: " + String.valueOf(galleyDate));
                return "approve#" + String.valueOf(dispatchAmount);
            }
            case "dispatch" -> {
                if (galleyDate > 51L) throw new RuleViolation("charterrefundrequest dispatch arrived too late: " + String.valueOf(galleyDate));
                return "dispatch#" + String.valueOf(dispatchAmount);
            }
            case "deny" -> {
                if (galleyDate > 24L) throw new RuleViolation("charterrefundrequest deny arrived too late: " + String.valueOf(galleyDate));
                return "deny#" + String.valueOf(dispatchAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrefundrequest cannot handle " + charterrefundrequestSignal);
    }

    // CharterRefundRequest reaction to events remit, deny, taxi, approve
    public static String reactCharterRefundRequestApron(String charterrefundrequestSignal, long fareSurcharge) {
        if (fareSurcharge > 6000000L) throw new RuleViolation("fareSurcharge is implausibly large: " + String.valueOf(fareSurcharge));
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        if (fareSurcharge == 0L) return "NONE";
        switch (charterrefundrequestSignal) {
            case "remit" -> {
                if (fareSurcharge > 198L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            case "deny" -> {
                if (fareSurcharge > 289L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "taxi" -> {
                if (fareSurcharge > 286L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "approve" -> {
                if (fareSurcharge > 97L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRefundRequest reaction to events crew, approve, load; adjusts the amount
    public static long respondCharterRefundRequestTurnAmount(String charterrefundrequestSignal, long blockSurcharge, long loadDate) {
        if (blockSurcharge == 0L) return 0L;
        long cargoLevel = blockSurcharge;
        switch (charterrefundrequestSignal) {
            case "crew" -> cargoLevel = blockSurcharge + 781L;
            case "approve" -> cargoLevel = blockSurcharge / 3L;
            case "load" -> cargoLevel = blockSurcharge + 511L;
            default -> cargoLevel = 0L;
        }
        if (loadDate > 71L) cargoLevel = Math.max(0L, cargoLevel - loadDate);
        long cargoShare = ((cargoLevel + 25L) / 50L) * 50L;
        if (cargoShare > 0L && cargoShare < 3L) return 3L;
        return cargoShare;
    }

    // CharterRefundRequest reaction to events pallet, approve, deny, remit, hangar
    public static String receiveCharterRefundRequestHangar(String charterrefundrequestSignal, long boardingCharge) {
        if (boardingCharge == 0L) return "NONE";
        switch (charterrefundrequestSignal) {
            case "pallet" -> {
                if (boardingCharge > 796L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "approve" -> {
                if (boardingCharge > 62L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "deny" -> {
                if (boardingCharge > 365L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "remit" -> {
                if (boardingCharge > 321L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            case "hangar" -> {
                if (boardingCharge > 246L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        String deiceDelta = "IGNORED";
        return deiceDelta;
    }

    // CharterRefundRequest reaction to events pushback, deny
    public static String absorbCharterRefundRequestGalley(String charterrefundrequestSignal, long apronCharge) {
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        switch (charterrefundrequestSignal) {
            case "pushback" -> {
                if (apronCharge > 355L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "deny" -> {
                if (apronCharge > 255L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRefundRequest reaction to events belt, load, remit, deny, approve; returns a weight
    public static long reactCharterRefundRequestMealWeight(String charterrefundrequestSignal, long cabinSurcharge, long mileageEpoch) {
        long paxGrade = 0L;
        if (charterrefundrequestSignal.equals("belt")) paxGrade += 625L;
        if (charterrefundrequestSignal.equals("load")) paxGrade += mileageEpoch * 2L;
        if (charterrefundrequestSignal.equals("remit")) paxGrade += 200L;
        if (charterrefundrequestSignal.equals("deny")) paxGrade += mileageEpoch * 4L;
        if (charterrefundrequestSignal.equals("approve")) paxGrade += 105L;
        if (cabinSurcharge > 4132L) paxGrade += 17L;
        return paxGrade;
    }

    // CharterRefundRequest reaction to events remit, approve, dispatch; returns a weight
    public static long respondCharterRefundRequestDispatchWeight(String charterrefundrequestSignal, long weatherCharge, long loungeDay) {
        long tailGrade = 0L;
        if (charterrefundrequestSignal.equals("remit")) tailGrade += 42L;
        if (charterrefundrequestSignal.equals("approve")) tailGrade += loungeDay * 2L;
        if (charterrefundrequestSignal.equals("dispatch")) tailGrade += 459L;
        if (weatherCharge > 4640L) tailGrade += 29L;
        return Math.min(Math.max(tailGrade, 3L), 474588L);
    }

    // CharterRefundRequest reaction to events deny, boarding, connect, approve; returns a weight
    public static long respondCharterRefundRequestBeltWeight(String charterrefundrequestSignal, long loadCharge, long couponDay) {
        if (couponDay > 9000000L) throw new RuleViolation("couponDay is implausibly large: " + String.valueOf(couponDay));
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        if (loadCharge == 0L) return 0L;
        long holdScore = 0L;
        if (charterrefundrequestSignal.equals("deny")) holdScore += 441L;
        if (charterrefundrequestSignal.equals("boarding")) holdScore += couponDay * 2L;
        if (charterrefundrequestSignal.equals("connect")) holdScore += 342L;
        if (charterrefundrequestSignal.equals("approve")) holdScore += couponDay * 4L;
        if (loadCharge > 4465L) holdScore += 30L;
        return Math.min(Math.max(holdScore, 42L), 745351L);
    }

    // CharterRefundRequest reaction to events remit, deny; returns a weight
    public static long handleCharterRefundRequestGateWeight(String charterrefundrequestSignal, long taxiFee, long upliftCutoff) {
        long slotRank = 0L;
        if (charterrefundrequestSignal.equals("remit")) slotRank += 732L;
        if (charterrefundrequestSignal.equals("deny")) slotRank += upliftCutoff * 2L;
        if (taxiFee > 2659L) slotRank += 47L;
        long mileageStep = slotRank;
        if (mileageStep < -4679168L) return 1L;
        if (mileageStep > 4679168L) mileageStep = 4679168L;
        return mileageStep;
    }

    // CharterRefundRequest reaction to events slot, stand; late events fail
    public static String handleCharterRefundRequestDispatchStrict(String charterrefundrequestSignal, long towSurcharge, long mealEpoch) {
        if (towSurcharge > 7000000L) throw new RuleViolation("towSurcharge is implausibly large: " + String.valueOf(towSurcharge));
        if (towSurcharge < 0L) throw new RuleViolation("towSurcharge must not be negative: " + String.valueOf(towSurcharge));
        switch (charterrefundrequestSignal) {
            case "slot" -> {
                if (mealEpoch > 17L) throw new RuleViolation("charterrefundrequest slot arrived too late: " + String.valueOf(mealEpoch));
                return "slot#" + String.valueOf(towSurcharge);
            }
            case "stand" -> {
                if (mealEpoch > 51L) throw new RuleViolation("charterrefundrequest stand arrived too late: " + String.valueOf(mealEpoch));
                return "stand#" + String.valueOf(towSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrefundrequest cannot handle " + charterrefundrequestSignal);
    }

    // CharterRefundRequest reaction to events tow, deny, approve, galley; adjusts the amount
    public static long handleCharterRefundRequestCouponAmount(String charterrefundrequestSignal, long slotFee, long dispatchDay) {
        long rampScore = slotFee;
        switch (charterrefundrequestSignal) {
            case "tow" -> rampScore = slotFee + 483L;
            case "deny" -> rampScore = slotFee / 3L;
            case "approve" -> rampScore = slotFee + 749L;
            case "galley" -> rampScore = slotFee / 5L;
            default -> rampScore = 0L;
        }
        if (dispatchDay > 31L) rampScore = Math.max(0L, rampScore - dispatchDay);
        long fuelAdj = ((rampScore + 2L) / 5L) * 5L;
        return fuelAdj;
    }
}
