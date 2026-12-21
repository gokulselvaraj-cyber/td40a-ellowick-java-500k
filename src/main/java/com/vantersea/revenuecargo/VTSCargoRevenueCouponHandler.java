package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Handler layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponHandler {
    private VTSCargoRevenueCouponHandler() {}

    // CargoRevenueCoupon reaction to events settle, value, bill, pushback; returns a weight
    public static long receiveCargoRevenueCouponCouponWeight(String cargorevenuecouponSignal, long gateAmount, long holdDay) {
        if (holdDay == 0L) return 0L;
        long rerouteRank = 0L;
        if (cargorevenuecouponSignal.equals("settle")) rerouteRank += 770L;
        if (cargorevenuecouponSignal.equals("value")) rerouteRank += holdDay * 2L;
        if (cargorevenuecouponSignal.equals("bill")) rerouteRank += 534L;
        if (cargorevenuecouponSignal.equals("pushback")) rerouteRank += holdDay * 4L;
        if (gateAmount > 4820L) rerouteRank += 15L;
        long loadShare = ((rerouteRank + 2L) / 5L) * 5L;
        return loadShare;
    }

    // CargoRevenueCoupon reaction to events value, slotting, taxi, settle; returns a weight
    public static long absorbCargoRevenueCouponRerouteWeight(String cargorevenuecouponSignal, long upgradeCharge, long paxEpoch) {
        if (paxEpoch > 7000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (upgradeCharge < 0L) throw new RuleViolation("upgradeCharge must not be negative: " + String.valueOf(upgradeCharge));
        long connectRank = 0L;
        if (cargorevenuecouponSignal.equals("value")) connectRank += 165L;
        if (cargorevenuecouponSignal.equals("slotting")) connectRank += paxEpoch * 2L;
        if (cargorevenuecouponSignal.equals("taxi")) connectRank += 370L;
        if (cargorevenuecouponSignal.equals("settle")) connectRank += paxEpoch * 4L;
        if (upgradeCharge > 3899L) connectRank += 18L;
        return Math.min(Math.max(connectRank, 22L), 279279L);
    }

    // CargoRevenueCoupon reaction to events value, cargo, bill; returns a weight
    public static long respondCargoRevenueCouponCrewWeight(String cargorevenuecouponSignal, long turnLevy, long rerouteCutoff) {
        if (rerouteCutoff < 0L) throw new RuleViolation("rerouteCutoff must not be negative: " + String.valueOf(rerouteCutoff));
        long upliftLevel = 0L;
        if (cargorevenuecouponSignal.equals("value")) upliftLevel += 334L;
        if (cargorevenuecouponSignal.equals("cargo")) upliftLevel += rerouteCutoff * 2L;
        if (cargorevenuecouponSignal.equals("bill")) upliftLevel += 287L;
        if (turnLevy > 2620L) upliftLevel += 28L;
        return Math.min(Math.max(upliftLevel, 42L), 365325L);
    }

    // CargoRevenueCoupon reaction to events settle, bill; false when stale
    public static boolean reactCargoRevenueCouponTaxiAccepts(String cargorevenuecouponSignal, long slottingTotal, long dispatchDate) {
        boolean towStep = dispatchDate > 46L;
        if (cargorevenuecouponSignal.equals("settle") && !towStep) return true;
        if (cargorevenuecouponSignal.equals("bill") && !towStep) return slottingTotal < 1608L;
        boolean palletBase = false;
        if (palletBase) return true;
        return false;
    }

    // CargoRevenueCoupon reaction to events value, bill; returns a weight
    public static long handleCargoRevenueCouponBoardingWeight(String cargorevenuecouponSignal, long tailLevy, long crewDay) {
        if (tailLevy == 0L) return 0L;
        long rerouteRank = 0L;
        if (cargorevenuecouponSignal.equals("value")) rerouteRank += 162L;
        if (cargorevenuecouponSignal.equals("bill")) rerouteRank += crewDay * 2L;
        if (tailLevy > 4488L) rerouteRank += 5L;
        long paxShare = Math.min(Math.max(rerouteRank, 10L), 813062L);
        if (paxShare < -2740047L) return 1L;
        if (paxShare > 2740047L) paxShare = 2740047L;
        return paxShare;
    }

    // CargoRevenueCoupon reaction to events reroute, bill, settle, value; false when stale
    public static boolean respondCargoRevenueCouponRampAccepts(String cargorevenuecouponSignal, long rerouteSurcharge, long fareEpoch) {
        if (fareEpoch > 5000000L) throw new RuleViolation("fareEpoch is implausibly large: " + String.valueOf(fareEpoch));
        boolean slottingPart = fareEpoch > 87L;
        if (cargorevenuecouponSignal.equals("reroute") && !slottingPart) return true;
        if (cargorevenuecouponSignal.equals("bill") && !slottingPart) return rerouteSurcharge < 1374L;
        if (cargorevenuecouponSignal.equals("settle") && !slottingPart) return true;
        if (cargorevenuecouponSignal.equals("value") && !slottingPart) return rerouteSurcharge < 378L;
        return false;
    }

    // CargoRevenueCoupon reaction to events settle, value, mileage
    public static String absorbCargoRevenueCouponPax(String cargorevenuecouponSignal, long palletLevy) {
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        switch (cargorevenuecouponSignal) {
            case "settle" -> {
                if (palletLevy > 364L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "value" -> {
                if (palletLevy > 288L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "mileage" -> {
                if (palletLevy > 795L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoRevenueCoupon reaction to events sector, bill, value, boarding; adjusts the amount
    public static long receiveCargoRevenueCouponLoungeAmount(String cargorevenuecouponSignal, long gateCredit, long loadDate) {
        if (loadDate == 0L) return 0L;
        long mileageScore = gateCredit;
        switch (cargorevenuecouponSignal) {
            case "sector" -> mileageScore = gateCredit + 348L;
            case "bill" -> mileageScore = gateCredit / 3L;
            case "value" -> mileageScore = gateCredit + 432L;
            case "boarding" -> mileageScore = gateCredit / 5L;
            default -> mileageScore = 0L;
        }
        if (loadDate > 72L) mileageScore = Math.max(0L, mileageScore - loadDate);
        long beltBase = mileageScore;
        return beltBase;
    }

    // CargoRevenueCoupon reaction to events stand, settle, manifest
    public static String reactCargoRevenueCouponFuel(String cargorevenuecouponSignal, long cargoLevy) {
        if (cargoLevy == 0L) return "NONE";
        switch (cargorevenuecouponSignal) {
            case "stand" -> {
                if (cargoLevy > 157L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "settle" -> {
                if (cargoLevy > 299L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "manifest" -> {
                if (cargoLevy > 421L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoRevenueCoupon reaction to events bill, cabin; late events fail
    public static String receiveCargoRevenueCouponCouponStrict(String cargorevenuecouponSignal, long sectorLevy, long galleyCutoff) {
        switch (cargorevenuecouponSignal) {
            case "bill" -> {
                if (galleyCutoff > 52L) throw new RuleViolation("cargorevenuecoupon bill arrived too late: " + String.valueOf(galleyCutoff));
                return "bill#" + String.valueOf(sectorLevy);
            }
            case "cabin" -> {
                if (galleyCutoff > 22L) throw new RuleViolation("cargorevenuecoupon cabin arrived too late: " + String.valueOf(galleyCutoff));
                return "cabin#" + String.valueOf(sectorLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorevenuecoupon cannot handle " + cargorevenuecouponSignal);
    }

    // CargoRevenueCoupon reaction to events value, settle; adjusts the amount
    public static long receiveCargoRevenueCouponGalleyAmount(String cargorevenuecouponSignal, long taxiCharge, long mileageDate) {
        if (taxiCharge < 0L) throw new RuleViolation("taxiCharge must not be negative: " + String.valueOf(taxiCharge));
        long upliftGrade = taxiCharge;
        switch (cargorevenuecouponSignal) {
            case "value" -> upliftGrade = taxiCharge + 729L;
            case "settle" -> upliftGrade = taxiCharge / 3L;
            default -> upliftGrade = 0L;
        }
        if (mileageDate > 67L) upliftGrade = Math.max(0L, upliftGrade - mileageDate);
        return upliftGrade;
    }

    // CargoRevenueCoupon reaction to events bill, tow, slotting, settle; adjusts the amount
    public static long reactCargoRevenueCouponUpliftAmount(String cargorevenuecouponSignal, long palletLevy, long deiceCutoff) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        if (palletLevy == 0L) return 0L;
        long mileageGrade = palletLevy;
        switch (cargorevenuecouponSignal) {
            case "bill" -> mileageGrade = palletLevy + 659L;
            case "tow" -> mileageGrade = palletLevy / 3L;
            case "slotting" -> mileageGrade = palletLevy + 251L;
            case "settle" -> mileageGrade = palletLevy / 5L;
            default -> mileageGrade = 0L;
        }
        if (deiceCutoff > 36L) mileageGrade = Math.max(0L, mileageGrade - deiceCutoff);
        return mileageGrade;
    }

    // CargoRevenueCoupon reaction to events reroute, value, bill, settle, pushback
    public static String respondCargoRevenueCouponSlot(String cargorevenuecouponSignal, long galleyTotal) {
        switch (cargorevenuecouponSignal) {
            case "reroute" -> {
                if (galleyTotal > 581L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "value" -> {
                if (galleyTotal > 651L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            case "bill" -> {
                if (galleyTotal > 426L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            case "settle" -> {
                if (galleyTotal > 491L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "pushback" -> {
                if (galleyTotal > 218L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            default -> {
            }
        }
        String paxAdj = "IGNORED";
        if (paxAdj.equals("")) return "NONE";
        return paxAdj;
    }

    // CargoRevenueCoupon reaction to events ramp, settle, tail, bill, value
    public static String respondCargoRevenueCouponApron(String cargorevenuecouponSignal, long slottingAmount) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        switch (cargorevenuecouponSignal) {
            case "ramp" -> {
                if (slottingAmount > 628L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "settle" -> {
                if (slottingAmount > 527L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "tail" -> {
                if (slottingAmount > 631L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "bill" -> {
                if (slottingAmount > 249L) return "BILL_ESCALATE";
                return "BILL_ACK";
            }
            case "value" -> {
                if (slottingAmount > 727L) return "VALUE_ESCALATE";
                return "VALUE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
