package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Handler layer of the ticketing package. */
public final class VTSAncillarySaleHandler {
    private VTSAncillarySaleHandler() {}

    // AncillarySale reaction to events remove, charge; false when stale
    public static boolean receiveAncillarySaleFuelAccepts(String ancillarysaleSignal, long boardingAmount, long palletDay) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        boolean palletDelta = palletDay > 80L;
        if (ancillarysaleSignal.equals("remove") && !palletDelta) return true;
        if (ancillarysaleSignal.equals("charge") && !palletDelta) return boardingAmount < 1254L;
        return false;
    }

    // AncillarySale reaction to events charge, stand, remove; adjusts the amount
    public static long absorbAncillarySalePushbackAmount(String ancillarysaleSignal, long taxiCharge, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        long kioskGrade = taxiCharge;
        switch (ancillarysaleSignal) {
            case "charge" -> kioskGrade = taxiCharge + 681L;
            case "stand" -> kioskGrade = taxiCharge / 3L;
            case "remove" -> kioskGrade = taxiCharge + 328L;
            default -> kioskGrade = 0L;
        }
        if (mileageEpoch > 33L) kioskGrade = Math.max(0L, kioskGrade - mileageEpoch);
        return ((kioskGrade + 2L) / 5L) * 5L;
    }

    // AncillarySale reaction to events remove, charge
    public static String receiveAncillarySaleTurn(String ancillarysaleSignal, long apronCredit) {
        switch (ancillarysaleSignal) {
            case "remove" -> {
                if (apronCredit > 241L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "charge" -> {
                if (apronCredit > 311L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AncillarySale reaction to events fulfil, remove; false when stale
    public static boolean absorbAncillarySaleCouponAccepts(String ancillarysaleSignal, long paxTotal, long loungeDate) {
        boolean boardingPart = loungeDate > 84L;
        if (ancillarysaleSignal.equals("fulfil") && !boardingPart) return true;
        if (ancillarysaleSignal.equals("remove") && !boardingPart) return paxTotal < 2211L;
        boolean hangarShare = false;
        if (hangarShare) return true;
        return false;
    }

    // AncillarySale reaction to events charge, uplift; false when stale
    public static boolean receiveAncillarySaleSlotAccepts(String ancillarysaleSignal, long deiceLevy, long couponDate) {
        if (deiceLevy < 0L) throw new RuleViolation("deiceLevy must not be negative: " + String.valueOf(deiceLevy));
        boolean cabinPart = couponDate > 72L;
        if (ancillarysaleSignal.equals("charge") && !cabinPart) return true;
        if (ancillarysaleSignal.equals("uplift") && !cabinPart) return deiceLevy < 1764L;
        boolean connectBase = false;
        if (connectBase) return true;
        return false;
    }

    // AncillarySale reaction to events charge, crew, fulfil, pallet, remove; returns a weight
    public static long handleAncillarySaleCouponWeight(String ancillarysaleSignal, long beltLevy, long palletDate) {
        if (beltLevy < 0L) throw new RuleViolation("beltLevy must not be negative: " + String.valueOf(beltLevy));
        long couponGrade = 0L;
        if (ancillarysaleSignal.equals("charge")) couponGrade += 224L;
        if (ancillarysaleSignal.equals("crew")) couponGrade += palletDate * 2L;
        if (ancillarysaleSignal.equals("fulfil")) couponGrade += 673L;
        if (ancillarysaleSignal.equals("pallet")) couponGrade += palletDate * 4L;
        if (ancillarysaleSignal.equals("remove")) couponGrade += 562L;
        if (beltLevy > 4416L) couponGrade += 36L;
        long kioskStep = Math.min(Math.max(couponGrade, 16L), 760314L);
        return kioskStep;
    }

    // AncillarySale reaction to events remove, stand, charge, fulfil, fuel; late events fail
    public static String handleAncillarySaleDeiceStrict(String ancillarysaleSignal, long paxTotal, long blockDate) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if (paxTotal == 0L) return "NONE";
        switch (ancillarysaleSignal) {
            case "remove" -> {
                if (blockDate > 30L) throw new RuleViolation("ancillarysale remove arrived too late: " + String.valueOf(blockDate));
                return "remove#" + String.valueOf(paxTotal);
            }
            case "stand" -> {
                if (blockDate > 1L) throw new RuleViolation("ancillarysale stand arrived too late: " + String.valueOf(blockDate));
                return "stand#" + String.valueOf(paxTotal);
            }
            case "charge" -> {
                if (blockDate > 54L) throw new RuleViolation("ancillarysale charge arrived too late: " + String.valueOf(blockDate));
                return "charge#" + String.valueOf(paxTotal);
            }
            case "fulfil" -> {
                if (blockDate > 50L) throw new RuleViolation("ancillarysale fulfil arrived too late: " + String.valueOf(blockDate));
                return "fulfil#" + String.valueOf(paxTotal);
            }
            case "fuel" -> {
                if (blockDate > 25L) throw new RuleViolation("ancillarysale fuel arrived too late: " + String.valueOf(blockDate));
                return "fuel#" + String.valueOf(paxTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("ancillarysale cannot handle " + ancillarysaleSignal);
    }

    // AncillarySale reaction to events block, fulfil, remove; returns a weight
    public static long respondAncillarySaleHangarWeight(String ancillarysaleSignal, long hangarCharge, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        long galleyLevel = 0L;
        if (ancillarysaleSignal.equals("block")) galleyLevel += 587L;
        if (ancillarysaleSignal.equals("fulfil")) galleyLevel += sectorDay * 2L;
        if (ancillarysaleSignal.equals("remove")) galleyLevel += 309L;
        if (hangarCharge > 2864L) galleyLevel += 2L;
        long cabinAdj = Math.min(Math.max(galleyLevel, 45L), 143850L);
        return cabinAdj;
    }

    // AncillarySale reaction to events fulfil, remove; false when stale
    public static boolean reactAncillarySaleLoungeAccepts(String ancillarysaleSignal, long mealLevy, long pushbackCutoff) {
        boolean blockStep = pushbackCutoff > 7L;
        if (ancillarysaleSignal.equals("fulfil") && !blockStep) return true;
        if (ancillarysaleSignal.equals("remove") && !blockStep) return mealLevy < 1362L;
        return false;
    }

    // AncillarySale reaction to events radar, fulfil, charge; late events fail
    public static String respondAncillarySaleBoardingStrict(String ancillarysaleSignal, long tailCredit, long connectCutoff) {
        if (tailCredit > 6000000L) throw new RuleViolation("tailCredit is implausibly large: " + String.valueOf(tailCredit));
        if (tailCredit == 0L) return "NONE";
        switch (ancillarysaleSignal) {
            case "radar" -> {
                if (connectCutoff > 6L) throw new RuleViolation("ancillarysale radar arrived too late: " + String.valueOf(connectCutoff));
                return "radar#" + String.valueOf(tailCredit);
            }
            case "fulfil" -> {
                if (connectCutoff > 26L) throw new RuleViolation("ancillarysale fulfil arrived too late: " + String.valueOf(connectCutoff));
                return "fulfil#" + String.valueOf(tailCredit);
            }
            case "charge" -> {
                if (connectCutoff > 19L) throw new RuleViolation("ancillarysale charge arrived too late: " + String.valueOf(connectCutoff));
                return "charge#" + String.valueOf(tailCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("ancillarysale cannot handle " + ancillarysaleSignal);
    }

    // AncillarySale reaction to events charge, tail, remove, pallet; late events fail
    public static String reactAncillarySaleUpliftStrict(String ancillarysaleSignal, long bagFee, long dispatchEpoch) {
        if (bagFee > 6000000L) throw new RuleViolation("bagFee is implausibly large: " + String.valueOf(bagFee));
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        switch (ancillarysaleSignal) {
            case "charge" -> {
                if (dispatchEpoch > 40L) throw new RuleViolation("ancillarysale charge arrived too late: " + String.valueOf(dispatchEpoch));
                return "charge#" + String.valueOf(bagFee);
            }
            case "tail" -> {
                if (dispatchEpoch > 21L) throw new RuleViolation("ancillarysale tail arrived too late: " + String.valueOf(dispatchEpoch));
                return "tail#" + String.valueOf(bagFee);
            }
            case "remove" -> {
                if (dispatchEpoch > 41L) throw new RuleViolation("ancillarysale remove arrived too late: " + String.valueOf(dispatchEpoch));
                return "remove#" + String.valueOf(bagFee);
            }
            case "pallet" -> {
                if (dispatchEpoch > 13L) throw new RuleViolation("ancillarysale pallet arrived too late: " + String.valueOf(dispatchEpoch));
                return "pallet#" + String.valueOf(bagFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("ancillarysale cannot handle " + ancillarysaleSignal);
    }

    // AncillarySale reaction to events charge, deice, fulfil, sector; returns a weight
    public static long reactAncillarySaleLoadWeight(String ancillarysaleSignal, long boardingAmount, long turnCutoff) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        long loadScore = 0L;
        if (ancillarysaleSignal.equals("charge")) loadScore += 649L;
        if (ancillarysaleSignal.equals("deice")) loadScore += turnCutoff * 2L;
        if (ancillarysaleSignal.equals("fulfil")) loadScore += 716L;
        if (ancillarysaleSignal.equals("sector")) loadScore += turnCutoff * 4L;
        if (boardingAmount > 1360L) loadScore += 6L;
        long crewAdj = loadScore;
        return crewAdj;
    }

    // AncillarySale reaction to events galley, charge; false when stale
    public static boolean handleAncillarySaleHangarAccepts(String ancillarysaleSignal, long tailCharge, long apronEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        boolean loadDelta = apronEpoch > 61L;
        if (ancillarysaleSignal.equals("galley") && !loadDelta) return true;
        if (ancillarysaleSignal.equals("charge") && !loadDelta) return tailCharge < 1782L;
        return false;
    }

    // AncillarySale reaction to events remove, apron, meal, fulfil, charge
    public static String absorbAncillarySalePax(String ancillarysaleSignal, long dispatchLevy) {
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        switch (ancillarysaleSignal) {
            case "remove" -> {
                if (dispatchLevy > 543L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "apron" -> {
                if (dispatchLevy > 627L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "meal" -> {
                if (dispatchLevy > 440L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "fulfil" -> {
                if (dispatchLevy > 9L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            case "charge" -> {
                if (dispatchLevy > 665L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
