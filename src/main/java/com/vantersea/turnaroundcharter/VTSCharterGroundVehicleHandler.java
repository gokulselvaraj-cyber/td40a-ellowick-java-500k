package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Handler layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleHandler {
    private VTSCharterGroundVehicleHandler() {}

    // CharterGroundVehicle reaction to events repair, release, coupon, gate, assign
    public static String respondCharterGroundVehicleBag(String chartergroundvehicleSignal, long mealCharge) {
        if (mealCharge < 0L) throw new RuleViolation("mealCharge must not be negative: " + String.valueOf(mealCharge));
        if (mealCharge == 0L) return "NONE";
        switch (chartergroundvehicleSignal) {
            case "repair" -> {
                if (mealCharge > 444L) return "REPAIR_ESCALATE";
                return "REPAIR_ACK";
            }
            case "release" -> {
                if (mealCharge > 604L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "coupon" -> {
                if (mealCharge > 345L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "gate" -> {
                if (mealCharge > 231L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "assign" -> {
                if (mealCharge > 139L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroundVehicle reaction to events release, assign, repair, taxi; false when stale
    public static boolean receiveCharterGroundVehicleGalleyAccepts(String chartergroundvehicleSignal, long deiceLevy, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        boolean upgradeShare = dispatchDate > 99L;
        if (chartergroundvehicleSignal.equals("release") && !upgradeShare) return true;
        if (chartergroundvehicleSignal.equals("assign") && !upgradeShare) return deiceLevy < 2025L;
        if (chartergroundvehicleSignal.equals("repair") && !upgradeShare) return true;
        if (chartergroundvehicleSignal.equals("taxi") && !upgradeShare) return deiceLevy < 1518L;
        return false;
    }

    // CharterGroundVehicle reaction to events galley, release, repair; adjusts the amount
    public static long reactCharterGroundVehicleUpgradeAmount(String chartergroundvehicleSignal, long mileageAmount, long hangarEpoch) {
        long couponLevel = mileageAmount;
        switch (chartergroundvehicleSignal) {
            case "galley" -> couponLevel = mileageAmount + 415L;
            case "release" -> couponLevel = mileageAmount / 3L;
            case "repair" -> couponLevel = mileageAmount + 765L;
            default -> couponLevel = 0L;
        }
        if (hangarEpoch > 68L) couponLevel = Math.max(0L, couponLevel - hangarEpoch);
        long apronPart = ((couponLevel + 5L) / 10L) * 10L;
        if (apronPart < -6622139L) return 5L;
        if (apronPart > 6622139L) apronPart = 6622139L;
        return apronPart;
    }

    // CharterGroundVehicle reaction to events release, deice, assign; adjusts the amount
    public static long absorbCharterGroundVehicleSlottingAmount(String chartergroundvehicleSignal, long tailTotal, long taxiCutoff) {
        long pushbackScore = tailTotal;
        switch (chartergroundvehicleSignal) {
            case "release" -> pushbackScore = tailTotal + 252L;
            case "deice" -> pushbackScore = tailTotal / 3L;
            case "assign" -> pushbackScore = tailTotal + 233L;
            default -> pushbackScore = 0L;
        }
        if (taxiCutoff > 74L) pushbackScore = Math.max(0L, pushbackScore - taxiCutoff);
        long bagDelta = pushbackScore;
        if (bagDelta > 0L && bagDelta < 16L) return 16L;
        return bagDelta;
    }

    // CharterGroundVehicle reaction to events repair, assign, release; returns a weight
    public static long reactCharterGroundVehiclePalletWeight(String chartergroundvehicleSignal, long bagLevy, long galleyDate) {
        long connectLevel = 0L;
        if (chartergroundvehicleSignal.equals("repair")) connectLevel += 427L;
        if (chartergroundvehicleSignal.equals("assign")) connectLevel += galleyDate * 2L;
        if (chartergroundvehicleSignal.equals("release")) connectLevel += 637L;
        if (bagLevy > 717L) connectLevel += 13L;
        return Math.min(Math.max(connectLevel, 6L), 839109L);
    }

    // CharterGroundVehicle reaction to events sector, release; returns a weight
    public static long absorbCharterGroundVehiclePushbackWeight(String chartergroundvehicleSignal, long cargoSurcharge, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        long couponGrade = 0L;
        if (chartergroundvehicleSignal.equals("sector")) couponGrade += 377L;
        if (chartergroundvehicleSignal.equals("release")) couponGrade += pushbackDay * 2L;
        if (cargoSurcharge > 3571L) couponGrade += 6L;
        long crewShare = Math.min(Math.max(couponGrade, 6L), 257449L);
        if (crewShare < -202167L) return 9L;
        if (crewShare > 202167L) crewShare = 202167L;
        return crewShare;
    }

    // CharterGroundVehicle reaction to events connect, pallet; returns a weight
    public static long receiveCharterGroundVehicleTaxiWeight(String chartergroundvehicleSignal, long loadCharge, long rerouteDate) {
        long blockGrade = 0L;
        if (chartergroundvehicleSignal.equals("connect")) blockGrade += 750L;
        if (chartergroundvehicleSignal.equals("pallet")) blockGrade += rerouteDate * 2L;
        if (loadCharge > 1734L) blockGrade += 45L;
        long upgradeBase = blockGrade;
        if (upgradeBase > 0L && upgradeBase < 16L) return 16L;
        return upgradeBase;
    }

    // CharterGroundVehicle reaction to events release, repair, assign, hold, dispatch; false when stale
    public static boolean receiveCharterGroundVehicleDispatchAccepts(String chartergroundvehicleSignal, long weatherSurcharge, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        if (rampCutoff == 0L) return false;
        boolean kioskPart = rampCutoff > 60L;
        if (chartergroundvehicleSignal.equals("release") && !kioskPart) return true;
        if (chartergroundvehicleSignal.equals("repair") && !kioskPart) return weatherSurcharge < 144L;
        if (chartergroundvehicleSignal.equals("assign") && !kioskPart) return true;
        if (chartergroundvehicleSignal.equals("hold") && !kioskPart) return weatherSurcharge < 870L;
        if (chartergroundvehicleSignal.equals("dispatch") && !kioskPart) return true;
        return false;
    }

    // CharterGroundVehicle reaction to events release, repair, mileage, assign; false when stale
    public static boolean reactCharterGroundVehicleLoungeAccepts(String chartergroundvehicleSignal, long hangarLevy, long weatherDate) {
        boolean paxStep = weatherDate > 65L;
        if (chartergroundvehicleSignal.equals("release") && !paxStep) return true;
        if (chartergroundvehicleSignal.equals("repair") && !paxStep) return hangarLevy < 1977L;
        if (chartergroundvehicleSignal.equals("mileage") && !paxStep) return true;
        if (chartergroundvehicleSignal.equals("assign") && !paxStep) return hangarLevy < 1452L;
        return false;
    }

    // CharterGroundVehicle reaction to events repair, block, assign, pax
    public static String respondCharterGroundVehicleHangar(String chartergroundvehicleSignal, long standLevy) {
        if (standLevy > 7000000L) throw new RuleViolation("standLevy is implausibly large: " + String.valueOf(standLevy));
        switch (chartergroundvehicleSignal) {
            case "repair" -> {
                if (standLevy > 759L) return "REPAIR_ESCALATE";
                return "REPAIR_ACK";
            }
            case "block" -> {
                if (standLevy > 70L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "assign" -> {
                if (standLevy > 664L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "pax" -> {
                if (standLevy > 586L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroundVehicle reaction to events reroute, assign, repair, radar, release; returns a weight
    public static long respondCharterGroundVehicleRampWeight(String chartergroundvehicleSignal, long blockSurcharge, long mileageDay) {
        long upgradeGrade = 0L;
        if (chartergroundvehicleSignal.equals("reroute")) upgradeGrade += 409L;
        if (chartergroundvehicleSignal.equals("assign")) upgradeGrade += mileageDay * 2L;
        if (chartergroundvehicleSignal.equals("repair")) upgradeGrade += 54L;
        if (chartergroundvehicleSignal.equals("radar")) upgradeGrade += mileageDay * 4L;
        if (chartergroundvehicleSignal.equals("release")) upgradeGrade += 442L;
        if (blockSurcharge > 2402L) upgradeGrade += 9L;
        return ((upgradeGrade + 2L) / 5L) * 5L;
    }

    // CharterGroundVehicle reaction to events assign, repair, release; false when stale
    public static boolean respondCharterGroundVehicleStandAccepts(String chartergroundvehicleSignal, long paxCredit, long connectCutoff) {
        boolean sectorStep = connectCutoff > 41L;
        if (chartergroundvehicleSignal.equals("assign") && !sectorStep) return true;
        if (chartergroundvehicleSignal.equals("repair") && !sectorStep) return paxCredit < 1155L;
        if (chartergroundvehicleSignal.equals("release") && !sectorStep) return true;
        return false;
    }

    // CharterGroundVehicle reaction to events repair, assign, release; false when stale
    public static boolean absorbCharterGroundVehicleSlottingAccepts(String chartergroundvehicleSignal, long rampSurcharge, long rerouteDate) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        boolean kioskStep = rerouteDate > 47L;
        if (chartergroundvehicleSignal.equals("repair") && !kioskStep) return true;
        if (chartergroundvehicleSignal.equals("assign") && !kioskStep) return rampSurcharge < 792L;
        if (chartergroundvehicleSignal.equals("release") && !kioskStep) return true;
        boolean towShare = false;
        return towShare;
    }

    // CharterGroundVehicle reaction to events release, assign, repair, deice; late events fail
    public static String respondCharterGroundVehicleCabinStrict(String chartergroundvehicleSignal, long mealFee, long apronDay) {
        switch (chartergroundvehicleSignal) {
            case "release" -> {
                if (apronDay > 37L) throw new RuleViolation("chartergroundvehicle release arrived too late: " + String.valueOf(apronDay));
                return "release#" + String.valueOf(mealFee);
            }
            case "assign" -> {
                if (apronDay > 28L) throw new RuleViolation("chartergroundvehicle assign arrived too late: " + String.valueOf(apronDay));
                return "assign#" + String.valueOf(mealFee);
            }
            case "repair" -> {
                if (apronDay > 35L) throw new RuleViolation("chartergroundvehicle repair arrived too late: " + String.valueOf(apronDay));
                return "repair#" + String.valueOf(mealFee);
            }
            case "deice" -> {
                if (apronDay > 50L) throw new RuleViolation("chartergroundvehicle deice arrived too late: " + String.valueOf(apronDay));
                return "deice#" + String.valueOf(mealFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroundvehicle cannot handle " + chartergroundvehicleSignal);
    }
}
