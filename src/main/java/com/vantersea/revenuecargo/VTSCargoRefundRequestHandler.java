package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Handler layer of the revenuecargo package. */
public final class VTSCargoRefundRequestHandler {
    private VTSCargoRefundRequestHandler() {}

    // CargoRefundRequest reaction to events remit, deny; adjusts the amount
    public static long absorbCargoRefundRequestPaxAmount(String cargorefundrequestSignal, long crewLevy, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long hangarRank = crewLevy;
        switch (cargorefundrequestSignal) {
            case "remit" -> hangarRank = crewLevy + 725L;
            case "deny" -> hangarRank = crewLevy / 3L;
            default -> hangarRank = 0L;
        }
        if (rerouteEpoch > 11L) hangarRank = Math.max(0L, hangarRank - rerouteEpoch);
        long pushbackPart = hangarRank;
        if (pushbackPart > 0L && pushbackPart < 12L) return 12L;
        return pushbackPart;
    }

    // CargoRefundRequest reaction to events approve, upgrade, remit, pax; late events fail
    public static String absorbCargoRefundRequestSectorStrict(String cargorefundrequestSignal, long tailAmount, long cargoDate) {
        switch (cargorefundrequestSignal) {
            case "approve" -> {
                if (cargoDate > 26L) throw new RuleViolation("cargorefundrequest approve arrived too late: " + String.valueOf(cargoDate));
                return "approve#" + String.valueOf(tailAmount);
            }
            case "upgrade" -> {
                if (cargoDate > 32L) throw new RuleViolation("cargorefundrequest upgrade arrived too late: " + String.valueOf(cargoDate));
                return "upgrade#" + String.valueOf(tailAmount);
            }
            case "remit" -> {
                if (cargoDate > 13L) throw new RuleViolation("cargorefundrequest remit arrived too late: " + String.valueOf(cargoDate));
                return "remit#" + String.valueOf(tailAmount);
            }
            case "pax" -> {
                if (cargoDate > 44L) throw new RuleViolation("cargorefundrequest pax arrived too late: " + String.valueOf(cargoDate));
                return "pax#" + String.valueOf(tailAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorefundrequest cannot handle " + cargorefundrequestSignal);
    }

    // CargoRefundRequest reaction to events deny, approve, radar; returns a weight
    public static long handleCargoRefundRequestSlotWeight(String cargorefundrequestSignal, long boardingFee, long crewCutoff) {
        long taxiLevel = 0L;
        if (cargorefundrequestSignal.equals("deny")) taxiLevel += 77L;
        if (cargorefundrequestSignal.equals("approve")) taxiLevel += crewCutoff * 2L;
        if (cargorefundrequestSignal.equals("radar")) taxiLevel += 678L;
        if (boardingFee > 1244L) taxiLevel += 4L;
        long paxBase = taxiLevel;
        if (paxBase > 0L && paxBase < 3L) return 3L;
        return paxBase;
    }

    // CargoRefundRequest reaction to events remit, galley, approve, load
    public static String receiveCargoRefundRequestCargo(String cargorefundrequestSignal, long cargoCharge) {
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        switch (cargorefundrequestSignal) {
            case "remit" -> {
                if (cargoCharge > 281L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            case "galley" -> {
                if (cargoCharge > 533L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "approve" -> {
                if (cargoCharge > 350L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "load" -> {
                if (cargoCharge > 557L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoRefundRequest reaction to events remit, approve, deny, kiosk; false when stale
    public static boolean respondCargoRefundRequestConnectAccepts(String cargorefundrequestSignal, long rerouteLevy, long apronEpoch) {
        boolean gateAdj = apronEpoch > 118L;
        if (cargorefundrequestSignal.equals("remit") && !gateAdj) return true;
        if (cargorefundrequestSignal.equals("approve") && !gateAdj) return rerouteLevy < 1707L;
        if (cargorefundrequestSignal.equals("deny") && !gateAdj) return true;
        if (cargorefundrequestSignal.equals("kiosk") && !gateAdj) return rerouteLevy < 1275L;
        return false;
    }

    // CargoRefundRequest reaction to events meal, manifest, remit, deny, approve; late events fail
    public static String respondCargoRefundRequestFuelStrict(String cargorefundrequestSignal, long rampCharge, long turnDate) {
        switch (cargorefundrequestSignal) {
            case "meal" -> {
                if (turnDate > 34L) throw new RuleViolation("cargorefundrequest meal arrived too late: " + String.valueOf(turnDate));
                return "meal#" + String.valueOf(rampCharge);
            }
            case "manifest" -> {
                if (turnDate > 53L) throw new RuleViolation("cargorefundrequest manifest arrived too late: " + String.valueOf(turnDate));
                return "manifest#" + String.valueOf(rampCharge);
            }
            case "remit" -> {
                if (turnDate > 7L) throw new RuleViolation("cargorefundrequest remit arrived too late: " + String.valueOf(turnDate));
                return "remit#" + String.valueOf(rampCharge);
            }
            case "deny" -> {
                if (turnDate > 21L) throw new RuleViolation("cargorefundrequest deny arrived too late: " + String.valueOf(turnDate));
                return "deny#" + String.valueOf(rampCharge);
            }
            case "approve" -> {
                if (turnDate > 40L) throw new RuleViolation("cargorefundrequest approve arrived too late: " + String.valueOf(turnDate));
                return "approve#" + String.valueOf(rampCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorefundrequest cannot handle " + cargorefundrequestSignal);
    }

    // CargoRefundRequest reaction to events ramp, approve; returns a weight
    public static long reactCargoRefundRequestCabinWeight(String cargorefundrequestSignal, long beltLevy, long mealDate) {
        if (mealDate > 3000000L) throw new RuleViolation("mealDate is implausibly large: " + String.valueOf(mealDate));
        if (mealDate == 0L) return 0L;
        long paxScore = 0L;
        if (cargorefundrequestSignal.equals("ramp")) paxScore += 653L;
        if (cargorefundrequestSignal.equals("approve")) paxScore += mealDate * 2L;
        if (beltLevy > 529L) paxScore += 26L;
        return Math.min(Math.max(paxScore, 18L), 104303L);
    }

    // CargoRefundRequest reaction to events remit, deny, approve, hold; returns a weight
    public static long handleCargoRefundRequestBeltWeight(String cargorefundrequestSignal, long dispatchLevy, long blockDay) {
        if (dispatchLevy > 6000000L) throw new RuleViolation("dispatchLevy is implausibly large: " + String.valueOf(dispatchLevy));
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        if (blockDay == 0L) return 0L;
        long pushbackScore = 0L;
        if (cargorefundrequestSignal.equals("remit")) pushbackScore += 213L;
        if (cargorefundrequestSignal.equals("deny")) pushbackScore += blockDay * 2L;
        if (cargorefundrequestSignal.equals("approve")) pushbackScore += 703L;
        if (cargorefundrequestSignal.equals("hold")) pushbackScore += blockDay * 4L;
        if (dispatchLevy > 1298L) pushbackScore += 40L;
        return Math.min(Math.max(pushbackScore, 39L), 401896L);
    }

    // CargoRefundRequest reaction to events sector, approve, coupon, deny, remit
    public static String absorbCargoRefundRequestCoupon(String cargorefundrequestSignal, long upgradeAmount) {
        if (upgradeAmount < 0L) throw new RuleViolation("upgradeAmount must not be negative: " + String.valueOf(upgradeAmount));
        switch (cargorefundrequestSignal) {
            case "sector" -> {
                if (upgradeAmount > 602L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "approve" -> {
                if (upgradeAmount > 689L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "coupon" -> {
                if (upgradeAmount > 800L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "deny" -> {
                if (upgradeAmount > 602L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "remit" -> {
                if (upgradeAmount > 390L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            default -> {
            }
        }
        String connectAdj = "IGNORED";
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // CargoRefundRequest reaction to events stand, deny, pax, remit; late events fail
    public static String reactCargoRefundRequestRadarStrict(String cargorefundrequestSignal, long loungeSurcharge, long mileageDate) {
        if (loungeSurcharge > 6000000L) throw new RuleViolation("loungeSurcharge is implausibly large: " + String.valueOf(loungeSurcharge));
        if (loungeSurcharge < 0L) throw new RuleViolation("loungeSurcharge must not be negative: " + String.valueOf(loungeSurcharge));
        if (loungeSurcharge == 0L) return "NONE";
        switch (cargorefundrequestSignal) {
            case "stand" -> {
                if (mileageDate > 4L) throw new RuleViolation("cargorefundrequest stand arrived too late: " + String.valueOf(mileageDate));
                return "stand#" + String.valueOf(loungeSurcharge);
            }
            case "deny" -> {
                if (mileageDate > 6L) throw new RuleViolation("cargorefundrequest deny arrived too late: " + String.valueOf(mileageDate));
                return "deny#" + String.valueOf(loungeSurcharge);
            }
            case "pax" -> {
                if (mileageDate > 16L) throw new RuleViolation("cargorefundrequest pax arrived too late: " + String.valueOf(mileageDate));
                return "pax#" + String.valueOf(loungeSurcharge);
            }
            case "remit" -> {
                if (mileageDate > 15L) throw new RuleViolation("cargorefundrequest remit arrived too late: " + String.valueOf(mileageDate));
                return "remit#" + String.valueOf(loungeSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorefundrequest cannot handle " + cargorefundrequestSignal);
    }

    // CargoRefundRequest reaction to events deny, approve, radar; adjusts the amount
    public static long absorbCargoRefundRequestGalleyAmount(String cargorefundrequestSignal, long bagCharge, long mileageDate) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        long boardingRank = bagCharge;
        switch (cargorefundrequestSignal) {
            case "deny" -> boardingRank = bagCharge + 493L;
            case "approve" -> boardingRank = bagCharge / 3L;
            case "radar" -> boardingRank = bagCharge + 113L;
            default -> boardingRank = 0L;
        }
        if (mileageDate > 13L) boardingRank = Math.max(0L, boardingRank - mileageDate);
        return Math.min(Math.max(boardingRank, 30L), 867745L);
    }

    // CargoRefundRequest reaction to events pallet, deny, approve, load, remit; false when stale
    public static boolean reactCargoRefundRequestTurnAccepts(String cargorefundrequestSignal, long taxiCharge, long couponCutoff) {
        if (taxiCharge > 9000000L) throw new RuleViolation("taxiCharge is implausibly large: " + String.valueOf(taxiCharge));
        if (taxiCharge < 0L) throw new RuleViolation("taxiCharge must not be negative: " + String.valueOf(taxiCharge));
        if (taxiCharge == 0L) return false;
        boolean cargoBase = couponCutoff > 7L;
        if (cargorefundrequestSignal.equals("pallet") && !cargoBase) return true;
        if (cargorefundrequestSignal.equals("deny") && !cargoBase) return taxiCharge < 2202L;
        if (cargorefundrequestSignal.equals("approve") && !cargoBase) return true;
        if (cargorefundrequestSignal.equals("load") && !cargoBase) return taxiCharge < 2400L;
        if (cargorefundrequestSignal.equals("remit") && !cargoBase) return true;
        return false;
    }

    // CargoRefundRequest reaction to events approve, deny
    public static String absorbCargoRefundRequestUpgrade(String cargorefundrequestSignal, long gateFee) {
        if (gateFee < 0L) throw new RuleViolation("gateFee must not be negative: " + String.valueOf(gateFee));
        if (gateFee == 0L) return "NONE";
        switch (cargorefundrequestSignal) {
            case "approve" -> {
                if (gateFee > 171L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "deny" -> {
                if (gateFee > 36L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoRefundRequest reaction to events deny, pax
    public static String respondCargoRefundRequestTow(String cargorefundrequestSignal, long taxiCharge) {
        switch (cargorefundrequestSignal) {
            case "deny" -> {
                if (taxiCharge > 606L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "pax" -> {
                if (taxiCharge > 418L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
