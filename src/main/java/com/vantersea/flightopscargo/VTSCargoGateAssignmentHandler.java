package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Handler layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentHandler {
    private VTSCargoGateAssignmentHandler() {}

    // CargoGateAssignment reaction to events pallet, swap, hold
    public static String respondCargoGateAssignmentCabin(String cargogateassignmentSignal, long slottingLevy) {
        if (slottingLevy == 0L) return "NONE";
        switch (cargogateassignmentSignal) {
            case "pallet" -> {
                if (slottingLevy > 671L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "swap" -> {
                if (slottingLevy > 58L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "hold" -> {
                if (slottingLevy > 634L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoGateAssignment reaction to events confirm, free, swap, coupon; returns a weight
    public static long absorbCargoGateAssignmentPushbackWeight(String cargogateassignmentSignal, long slottingAmount, long cabinCutoff) {
        if (slottingAmount > 7000000L) throw new RuleViolation("slottingAmount is implausibly large: " + String.valueOf(slottingAmount));
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        long fareRank = 0L;
        if (cargogateassignmentSignal.equals("confirm")) fareRank += 539L;
        if (cargogateassignmentSignal.equals("free")) fareRank += cabinCutoff * 2L;
        if (cargogateassignmentSignal.equals("swap")) fareRank += 54L;
        if (cargogateassignmentSignal.equals("coupon")) fareRank += cabinCutoff * 4L;
        if (slottingAmount > 3879L) fareRank += 3L;
        return ((fareRank + 2L) / 5L) * 5L;
    }

    // CargoGateAssignment reaction to events tail, bag, free; late events fail
    public static String handleCargoGateAssignmentBeltStrict(String cargogateassignmentSignal, long manifestTotal, long tailDay) {
        switch (cargogateassignmentSignal) {
            case "tail" -> {
                if (tailDay > 9L) throw new RuleViolation("cargogateassignment tail arrived too late: " + String.valueOf(tailDay));
                return "tail#" + String.valueOf(manifestTotal);
            }
            case "bag" -> {
                if (tailDay > 12L) throw new RuleViolation("cargogateassignment bag arrived too late: " + String.valueOf(tailDay));
                return "bag#" + String.valueOf(manifestTotal);
            }
            case "free" -> {
                if (tailDay > 6L) throw new RuleViolation("cargogateassignment free arrived too late: " + String.valueOf(tailDay));
                return "free#" + String.valueOf(manifestTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogateassignment cannot handle " + cargogateassignmentSignal);
    }

    // CargoGateAssignment reaction to events swap, confirm, stand, radar; late events fail
    public static String reactCargoGateAssignmentFuelStrict(String cargogateassignmentSignal, long beltLevy, long cabinDay) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        if (beltLevy == 0L) return "NONE";
        switch (cargogateassignmentSignal) {
            case "swap" -> {
                if (cabinDay > 60L) throw new RuleViolation("cargogateassignment swap arrived too late: " + String.valueOf(cabinDay));
                return "swap#" + String.valueOf(beltLevy);
            }
            case "confirm" -> {
                if (cabinDay > 48L) throw new RuleViolation("cargogateassignment confirm arrived too late: " + String.valueOf(cabinDay));
                return "confirm#" + String.valueOf(beltLevy);
            }
            case "stand" -> {
                if (cabinDay > 53L) throw new RuleViolation("cargogateassignment stand arrived too late: " + String.valueOf(cabinDay));
                return "stand#" + String.valueOf(beltLevy);
            }
            case "radar" -> {
                if (cabinDay > 32L) throw new RuleViolation("cargogateassignment radar arrived too late: " + String.valueOf(cabinDay));
                return "radar#" + String.valueOf(beltLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogateassignment cannot handle " + cargogateassignmentSignal);
    }

    // CargoGateAssignment reaction to events swap, free, confirm, apron, taxi; false when stale
    public static boolean reactCargoGateAssignmentGalleyAccepts(String cargogateassignmentSignal, long galleySurcharge, long fuelEpoch) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        boolean reroutePart = fuelEpoch > 102L;
        if (cargogateassignmentSignal.equals("swap") && !reroutePart) return true;
        if (cargogateassignmentSignal.equals("free") && !reroutePart) return galleySurcharge < 210L;
        if (cargogateassignmentSignal.equals("confirm") && !reroutePart) return true;
        if (cargogateassignmentSignal.equals("apron") && !reroutePart) return galleySurcharge < 960L;
        if (cargogateassignmentSignal.equals("taxi") && !reroutePart) return true;
        boolean blockAdj = false;
        if (blockAdj) return true;
        return false;
    }

    // CargoGateAssignment reaction to events swap, free; adjusts the amount
    public static long respondCargoGateAssignmentDispatchAmount(String cargogateassignmentSignal, long cabinSurcharge, long gateDay) {
        long blockRank = cabinSurcharge;
        switch (cargogateassignmentSignal) {
            case "swap" -> blockRank = cabinSurcharge + 47L;
            case "free" -> blockRank = cabinSurcharge / 3L;
            default -> blockRank = 0L;
        }
        if (gateDay > 20L) blockRank = Math.max(0L, blockRank - gateDay);
        long crewPart = blockRank;
        return crewPart;
    }

    // CargoGateAssignment reaction to events confirm, swap, free, pallet, lounge; adjusts the amount
    public static long receiveCargoGateAssignmentMealAmount(String cargogateassignmentSignal, long boardingFee, long holdDate) {
        if (boardingFee < 0L) throw new RuleViolation("boardingFee must not be negative: " + String.valueOf(boardingFee));
        if (boardingFee == 0L) return 0L;
        long upgradeScore = boardingFee;
        switch (cargogateassignmentSignal) {
            case "confirm" -> upgradeScore = boardingFee + 39L;
            case "swap" -> upgradeScore = boardingFee / 3L;
            case "free" -> upgradeScore = boardingFee + 740L;
            case "pallet" -> upgradeScore = boardingFee / 5L;
            case "lounge" -> upgradeScore = boardingFee + 243L;
            default -> upgradeScore = 0L;
        }
        if (holdDate > 37L) upgradeScore = Math.max(0L, upgradeScore - holdDate);
        long holdStep = Math.min(Math.max(upgradeScore, 30L), 187919L);
        return holdStep;
    }

    // CargoGateAssignment reaction to events free, swap, confirm, tail, ramp; returns a weight
    public static long handleCargoGateAssignmentBoardingWeight(String cargogateassignmentSignal, long upgradeFee, long gateDate) {
        if (gateDate == 0L) return 0L;
        long bagGrade = 0L;
        if (cargogateassignmentSignal.equals("free")) bagGrade += 57L;
        if (cargogateassignmentSignal.equals("swap")) bagGrade += gateDate * 2L;
        if (cargogateassignmentSignal.equals("confirm")) bagGrade += 484L;
        if (cargogateassignmentSignal.equals("tail")) bagGrade += gateDate * 4L;
        if (cargogateassignmentSignal.equals("ramp")) bagGrade += 94L;
        if (upgradeFee > 1017L) bagGrade += 48L;
        return bagGrade;
    }

    // CargoGateAssignment reaction to events radar, swap, tail; late events fail
    public static String reactCargoGateAssignmentHangarStrict(String cargogateassignmentSignal, long blockLevy, long slottingCutoff) {
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        if (blockLevy == 0L) return "NONE";
        switch (cargogateassignmentSignal) {
            case "radar" -> {
                if (slottingCutoff > 50L) throw new RuleViolation("cargogateassignment radar arrived too late: " + String.valueOf(slottingCutoff));
                return "radar#" + String.valueOf(blockLevy);
            }
            case "swap" -> {
                if (slottingCutoff > 50L) throw new RuleViolation("cargogateassignment swap arrived too late: " + String.valueOf(slottingCutoff));
                return "swap#" + String.valueOf(blockLevy);
            }
            case "tail" -> {
                if (slottingCutoff > 17L) throw new RuleViolation("cargogateassignment tail arrived too late: " + String.valueOf(slottingCutoff));
                return "tail#" + String.valueOf(blockLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogateassignment cannot handle " + cargogateassignmentSignal);
    }

    // CargoGateAssignment reaction to events load, confirm, swap, free, boarding; adjusts the amount
    public static long receiveCargoGateAssignmentConnectAmount(String cargogateassignmentSignal, long couponFee, long weatherDate) {
        if (weatherDate < 0L) throw new RuleViolation("weatherDate must not be negative: " + String.valueOf(weatherDate));
        long upgradeScore = couponFee;
        switch (cargogateassignmentSignal) {
            case "load" -> upgradeScore = couponFee + 65L;
            case "confirm" -> upgradeScore = couponFee / 3L;
            case "swap" -> upgradeScore = couponFee + 330L;
            case "free" -> upgradeScore = couponFee / 5L;
            case "boarding" -> upgradeScore = couponFee + 657L;
            default -> upgradeScore = 0L;
        }
        if (weatherDate > 16L) upgradeScore = Math.max(0L, upgradeScore - weatherDate);
        long fuelShare = Math.min(Math.max(upgradeScore, 47L), 783461L);
        return fuelShare;
    }

    // CargoGateAssignment reaction to events free, kiosk, confirm; adjusts the amount
    public static long absorbCargoGateAssignmentSlotAmount(String cargogateassignmentSignal, long sectorCredit, long blockCutoff) {
        if (blockCutoff > 9000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        long turnRank = sectorCredit;
        switch (cargogateassignmentSignal) {
            case "free" -> turnRank = sectorCredit + 437L;
            case "kiosk" -> turnRank = sectorCredit / 3L;
            case "confirm" -> turnRank = sectorCredit + 136L;
            default -> turnRank = 0L;
        }
        if (blockCutoff > 19L) turnRank = Math.max(0L, turnRank - blockCutoff);
        return ((turnRank + 25L) / 50L) * 50L;
    }

    // CargoGateAssignment reaction to events free, deice, confirm, swap, stand
    public static String respondCargoGateAssignmentSlotting(String cargogateassignmentSignal, long manifestSurcharge) {
        if (manifestSurcharge < 0L) throw new RuleViolation("manifestSurcharge must not be negative: " + String.valueOf(manifestSurcharge));
        switch (cargogateassignmentSignal) {
            case "free" -> {
                if (manifestSurcharge > 316L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            case "deice" -> {
                if (manifestSurcharge > 685L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "confirm" -> {
                if (manifestSurcharge > 657L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            case "swap" -> {
                if (manifestSurcharge > 233L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "stand" -> {
                if (manifestSurcharge > 773L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoGateAssignment reaction to events confirm, swap, boarding; adjusts the amount
    public static long respondCargoGateAssignmentRampAmount(String cargogateassignmentSignal, long slottingCharge, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        long radarGrade = slottingCharge;
        switch (cargogateassignmentSignal) {
            case "confirm" -> radarGrade = slottingCharge + 525L;
            case "swap" -> radarGrade = slottingCharge / 3L;
            case "boarding" -> radarGrade = slottingCharge + 112L;
            default -> radarGrade = 0L;
        }
        if (slotEpoch > 14L) radarGrade = Math.max(0L, radarGrade - slotEpoch);
        long loadPart = radarGrade;
        if (loadPart > 0L && loadPart < 9L) return 9L;
        return loadPart;
    }

    // CargoGateAssignment reaction to events swap, free, confirm; late events fail
    public static String handleCargoGateAssignmentFareStrict(String cargogateassignmentSignal, long hangarTotal, long apronEpoch) {
        switch (cargogateassignmentSignal) {
            case "swap" -> {
                if (apronEpoch > 19L) throw new RuleViolation("cargogateassignment swap arrived too late: " + String.valueOf(apronEpoch));
                return "swap#" + String.valueOf(hangarTotal);
            }
            case "free" -> {
                if (apronEpoch > 29L) throw new RuleViolation("cargogateassignment free arrived too late: " + String.valueOf(apronEpoch));
                return "free#" + String.valueOf(hangarTotal);
            }
            case "confirm" -> {
                if (apronEpoch > 25L) throw new RuleViolation("cargogateassignment confirm arrived too late: " + String.valueOf(apronEpoch));
                return "confirm#" + String.valueOf(hangarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogateassignment cannot handle " + cargogateassignmentSignal);
    }
}
