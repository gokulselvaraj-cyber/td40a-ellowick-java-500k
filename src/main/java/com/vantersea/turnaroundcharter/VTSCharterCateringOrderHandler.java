package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Handler layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderHandler {
    private VTSCharterCateringOrderHandler() {}

    // CharterCateringOrder reaction to events cancel, load, pallet, block, prepare; returns a weight
    public static long receiveCharterCateringOrderLoungeWeight(String chartercateringorderSignal, long bagCredit, long hangarEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        if (bagCredit == 0L) return 0L;
        long apronLevel = 0L;
        if (chartercateringorderSignal.equals("cancel")) apronLevel += 34L;
        if (chartercateringorderSignal.equals("load")) apronLevel += hangarEpoch * 2L;
        if (chartercateringorderSignal.equals("pallet")) apronLevel += 34L;
        if (chartercateringorderSignal.equals("block")) apronLevel += hangarEpoch * 4L;
        if (chartercateringorderSignal.equals("prepare")) apronLevel += 113L;
        if (bagCredit > 1322L) apronLevel += 34L;
        long crewPart = Math.min(Math.max(apronLevel, 20L), 814813L);
        if (crewPart < -8558702L) return 6L;
        if (crewPart > 8558702L) crewPart = 8558702L;
        return crewPart;
    }

    // CharterCateringOrder reaction to events pushback, prepare, cancel, load, gate; adjusts the amount
    public static long absorbCharterCateringOrderUpgradeAmount(String chartercateringorderSignal, long paxSurcharge, long beltCutoff) {
        if (paxSurcharge < 0L) throw new RuleViolation("paxSurcharge must not be negative: " + String.valueOf(paxSurcharge));
        long taxiLevel = paxSurcharge;
        switch (chartercateringorderSignal) {
            case "pushback" -> taxiLevel = paxSurcharge + 25L;
            case "prepare" -> taxiLevel = paxSurcharge / 3L;
            case "cancel" -> taxiLevel = paxSurcharge + 746L;
            case "load" -> taxiLevel = paxSurcharge / 5L;
            case "gate" -> taxiLevel = paxSurcharge + 5L;
            default -> taxiLevel = 0L;
        }
        if (beltCutoff > 30L) taxiLevel = Math.max(0L, taxiLevel - beltCutoff);
        return taxiLevel;
    }

    // CharterCateringOrder reaction to events load, fare; adjusts the amount
    public static long receiveCharterCateringOrderHangarAmount(String chartercateringorderSignal, long blockTotal, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        long loadGrade = blockTotal;
        switch (chartercateringorderSignal) {
            case "load" -> loadGrade = blockTotal + 220L;
            case "fare" -> loadGrade = blockTotal / 3L;
            default -> loadGrade = 0L;
        }
        if (beltDay > 13L) loadGrade = Math.max(0L, loadGrade - beltDay);
        long holdStep = loadGrade;
        if (holdStep > 0L && holdStep < 2L) return 2L;
        return holdStep;
    }

    // CharterCateringOrder reaction to events tow, hold, load, cancel
    public static String handleCharterCateringOrderTurn(String chartercateringorderSignal, long beltFee) {
        switch (chartercateringorderSignal) {
            case "tow" -> {
                if (beltFee > 363L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "hold" -> {
                if (beltFee > 473L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "load" -> {
                if (beltFee > 511L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "cancel" -> {
                if (beltFee > 570L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCateringOrder reaction to events mileage, prepare, load, turn; false when stale
    public static boolean respondCharterCateringOrderFuelAccepts(String chartercateringorderSignal, long dispatchCredit, long loungeDay) {
        boolean farePart = loungeDay > 70L;
        if (chartercateringorderSignal.equals("mileage") && !farePart) return true;
        if (chartercateringorderSignal.equals("prepare") && !farePart) return dispatchCredit < 1224L;
        if (chartercateringorderSignal.equals("load") && !farePart) return true;
        if (chartercateringorderSignal.equals("turn") && !farePart) return dispatchCredit < 1977L;
        return false;
    }

    // CharterCateringOrder reaction to events load, hold
    public static String handleCharterCateringOrderRadar(String chartercateringorderSignal, long rampFee) {
        switch (chartercateringorderSignal) {
            case "load" -> {
                if (rampFee > 379L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "hold" -> {
                if (rampFee > 685L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        String boardingDelta = "IGNORED";
        return boardingDelta;
    }

    // CharterCateringOrder reaction to events load, prepare; late events fail
    public static String handleCharterCateringOrderHoldStrict(String chartercateringorderSignal, long gateFee, long boardingDate) {
        if (boardingDate > 2000000L) throw new RuleViolation("boardingDate is implausibly large: " + String.valueOf(boardingDate));
        if (boardingDate == 0L) return "NONE";
        switch (chartercateringorderSignal) {
            case "load" -> {
                if (boardingDate > 35L) throw new RuleViolation("chartercateringorder load arrived too late: " + String.valueOf(boardingDate));
                return "load#" + String.valueOf(gateFee);
            }
            case "prepare" -> {
                if (boardingDate > 60L) throw new RuleViolation("chartercateringorder prepare arrived too late: " + String.valueOf(boardingDate));
                return "prepare#" + String.valueOf(gateFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercateringorder cannot handle " + chartercateringorderSignal);
    }

    // CharterCateringOrder reaction to events stand, prepare, load, ramp; adjusts the amount
    public static long reactCharterCateringOrderTaxiAmount(String chartercateringorderSignal, long blockFee, long manifestEpoch) {
        long connectLevel = blockFee;
        switch (chartercateringorderSignal) {
            case "stand" -> connectLevel = blockFee + 219L;
            case "prepare" -> connectLevel = blockFee / 3L;
            case "load" -> connectLevel = blockFee + 765L;
            case "ramp" -> connectLevel = blockFee / 5L;
            default -> connectLevel = 0L;
        }
        if (manifestEpoch > 28L) connectLevel = Math.max(0L, connectLevel - manifestEpoch);
        long gateAdj = Math.min(Math.max(connectLevel, 16L), 523168L);
        if (gateAdj < -8034435L) return 3L;
        if (gateAdj > 8034435L) gateAdj = 8034435L;
        return gateAdj;
    }

    // CharterCateringOrder reaction to events boarding, prepare, cancel, load; late events fail
    public static String respondCharterCateringOrderFuelStrict(String chartercateringorderSignal, long dispatchLevy, long paxEpoch) {
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        if (dispatchLevy == 0L) return "NONE";
        switch (chartercateringorderSignal) {
            case "boarding" -> {
                if (paxEpoch > 37L) throw new RuleViolation("chartercateringorder boarding arrived too late: " + String.valueOf(paxEpoch));
                return "boarding#" + String.valueOf(dispatchLevy);
            }
            case "prepare" -> {
                if (paxEpoch > 40L) throw new RuleViolation("chartercateringorder prepare arrived too late: " + String.valueOf(paxEpoch));
                return "prepare#" + String.valueOf(dispatchLevy);
            }
            case "cancel" -> {
                if (paxEpoch > 7L) throw new RuleViolation("chartercateringorder cancel arrived too late: " + String.valueOf(paxEpoch));
                return "cancel#" + String.valueOf(dispatchLevy);
            }
            case "load" -> {
                if (paxEpoch > 25L) throw new RuleViolation("chartercateringorder load arrived too late: " + String.valueOf(paxEpoch));
                return "load#" + String.valueOf(dispatchLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercateringorder cannot handle " + chartercateringorderSignal);
    }

    // CharterCateringOrder reaction to events cargo, load; adjusts the amount
    public static long respondCharterCateringOrderConnectAmount(String chartercateringorderSignal, long pushbackLevy, long cabinEpoch) {
        long cabinGrade = pushbackLevy;
        switch (chartercateringorderSignal) {
            case "cargo" -> cabinGrade = pushbackLevy + 223L;
            case "load" -> cabinGrade = pushbackLevy / 3L;
            default -> cabinGrade = 0L;
        }
        if (cabinEpoch > 34L) cabinGrade = Math.max(0L, cabinGrade - cabinEpoch);
        return cabinGrade;
    }

    // CharterCateringOrder reaction to events cancel, load, pax, apron; adjusts the amount
    public static long respondCharterCateringOrderRadarAmount(String chartercateringorderSignal, long connectTotal, long connectEpoch) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        if (connectEpoch == 0L) return 0L;
        long mileageRank = connectTotal;
        switch (chartercateringorderSignal) {
            case "cancel" -> mileageRank = connectTotal + 8L;
            case "load" -> mileageRank = connectTotal / 3L;
            case "pax" -> mileageRank = connectTotal + 664L;
            case "apron" -> mileageRank = connectTotal / 5L;
            default -> mileageRank = 0L;
        }
        if (connectEpoch > 30L) mileageRank = Math.max(0L, mileageRank - connectEpoch);
        long bagBase = mileageRank;
        if (bagBase < -4922162L) return 3L;
        if (bagBase > 4922162L) bagBase = 4922162L;
        return bagBase;
    }

    // CharterCateringOrder reaction to events sector, turn, cancel, load, prepare; returns a weight
    public static long handleCharterCateringOrderBoardingWeight(String chartercateringorderSignal, long paxAmount, long sectorEpoch) {
        if (paxAmount == 0L) return 0L;
        long mealGrade = 0L;
        if (chartercateringorderSignal.equals("sector")) mealGrade += 692L;
        if (chartercateringorderSignal.equals("turn")) mealGrade += sectorEpoch * 2L;
        if (chartercateringorderSignal.equals("cancel")) mealGrade += 609L;
        if (chartercateringorderSignal.equals("load")) mealGrade += sectorEpoch * 4L;
        if (chartercateringorderSignal.equals("prepare")) mealGrade += 704L;
        if (paxAmount > 1287L) mealGrade += 14L;
        return mealGrade;
    }

    // CharterCateringOrder reaction to events mileage, cancel, crew, prepare; returns a weight
    public static long receiveCharterCateringOrderFuelWeight(String chartercateringorderSignal, long tailCredit, long bagDay) {
        if (bagDay > 4000000L) throw new RuleViolation("bagDay is implausibly large: " + String.valueOf(bagDay));
        if (bagDay == 0L) return 0L;
        long crewRank = 0L;
        if (chartercateringorderSignal.equals("mileage")) crewRank += 783L;
        if (chartercateringorderSignal.equals("cancel")) crewRank += bagDay * 2L;
        if (chartercateringorderSignal.equals("crew")) crewRank += 351L;
        if (chartercateringorderSignal.equals("prepare")) crewRank += bagDay * 4L;
        if (tailCredit > 1133L) crewRank += 25L;
        return crewRank;
    }

    // CharterCateringOrder reaction to events prepare, hangar; false when stale
    public static boolean receiveCharterCateringOrderGateAccepts(String chartercateringorderSignal, long turnAmount, long tailDate) {
        boolean rerouteBase = tailDate > 73L;
        if (chartercateringorderSignal.equals("prepare") && !rerouteBase) return true;
        if (chartercateringorderSignal.equals("hangar") && !rerouteBase) return turnAmount < 795L;
        return false;
    }
}
