package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Handler layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingHandler {
    private VTSCharterDeniedBoardingHandler() {}

    // CharterDeniedBoarding reaction to events pallet, volunteer; false when stale
    public static boolean respondCharterDeniedBoardingCrewAccepts(String charterdeniedboardingSignal, long apronSurcharge, long standDate) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        boolean rampAdj = standDate > 102L;
        if (charterdeniedboardingSignal.equals("pallet") && !rampAdj) return true;
        if (charterdeniedboardingSignal.equals("volunteer") && !rampAdj) return apronSurcharge < 267L;
        return false;
    }

    // CharterDeniedBoarding reaction to events boarding, meal, rebook
    public static String receiveCharterDeniedBoardingGate(String charterdeniedboardingSignal, long bagAmount) {
        if (bagAmount == 0L) return "NONE";
        switch (charterdeniedboardingSignal) {
            case "boarding" -> {
                if (bagAmount > 631L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "meal" -> {
                if (bagAmount > 548L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "rebook" -> {
                if (bagAmount > 285L) return "REBOOK_ESCALATE";
                return "REBOOK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDeniedBoarding reaction to events rebook, uplift, ramp, volunteer; adjusts the amount
    public static long respondCharterDeniedBoardingConnectAmount(String charterdeniedboardingSignal, long turnLevy, long taxiDay) {
        if (turnLevy == 0L) return 0L;
        long taxiLevel = turnLevy;
        switch (charterdeniedboardingSignal) {
            case "rebook" -> taxiLevel = turnLevy + 251L;
            case "uplift" -> taxiLevel = turnLevy / 3L;
            case "ramp" -> taxiLevel = turnLevy + 284L;
            case "volunteer" -> taxiLevel = turnLevy / 5L;
            default -> taxiLevel = 0L;
        }
        if (taxiDay > 63L) taxiLevel = Math.max(0L, taxiLevel - taxiDay);
        long crewBase = taxiLevel;
        if (crewBase < -470079L) return 1L;
        if (crewBase > 470079L) crewBase = 470079L;
        return crewBase;
    }

    // CharterDeniedBoarding reaction to events uplift, rebook, block, volunteer
    public static String respondCharterDeniedBoardingBoarding(String charterdeniedboardingSignal, long couponLevy) {
        if (couponLevy < 0L) throw new RuleViolation("couponLevy must not be negative: " + String.valueOf(couponLevy));
        if (couponLevy == 0L) return "NONE";
        switch (charterdeniedboardingSignal) {
            case "uplift" -> {
                if (couponLevy > 446L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "rebook" -> {
                if (couponLevy > 316L) return "REBOOK_ESCALATE";
                return "REBOOK_ACK";
            }
            case "block" -> {
                if (couponLevy > 133L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "volunteer" -> {
                if (couponLevy > 210L) return "VOLUNTEER_ESCALATE";
                return "VOLUNTEER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDeniedBoarding reaction to events rebook, volunteer; false when stale
    public static boolean reactCharterDeniedBoardingRadarAccepts(String charterdeniedboardingSignal, long fuelSurcharge, long deiceDay) {
        boolean mileageShare = deiceDay > 88L;
        if (charterdeniedboardingSignal.equals("rebook") && !mileageShare) return true;
        if (charterdeniedboardingSignal.equals("volunteer") && !mileageShare) return fuelSurcharge < 444L;
        return false;
    }

    // CharterDeniedBoarding reaction to events dispatch, volunteer; adjusts the amount
    public static long reactCharterDeniedBoardingTaxiAmount(String charterdeniedboardingSignal, long upgradeLevy, long connectCutoff) {
        if (connectCutoff == 0L) return 0L;
        long deiceLevel = upgradeLevy;
        switch (charterdeniedboardingSignal) {
            case "dispatch" -> deiceLevel = upgradeLevy + 758L;
            case "volunteer" -> deiceLevel = upgradeLevy / 3L;
            default -> deiceLevel = 0L;
        }
        if (connectCutoff > 56L) deiceLevel = Math.max(0L, deiceLevel - connectCutoff);
        return deiceLevel;
    }

    // CharterDeniedBoarding reaction to events volunteer, rebook, ramp, dispatch; late events fail
    public static String absorbCharterDeniedBoardingRerouteStrict(String charterdeniedboardingSignal, long fuelCharge, long rampDay) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        switch (charterdeniedboardingSignal) {
            case "volunteer" -> {
                if (rampDay > 10L) throw new RuleViolation("charterdeniedboarding volunteer arrived too late: " + String.valueOf(rampDay));
                return "volunteer#" + String.valueOf(fuelCharge);
            }
            case "rebook" -> {
                if (rampDay > 42L) throw new RuleViolation("charterdeniedboarding rebook arrived too late: " + String.valueOf(rampDay));
                return "rebook#" + String.valueOf(fuelCharge);
            }
            case "ramp" -> {
                if (rampDay > 17L) throw new RuleViolation("charterdeniedboarding ramp arrived too late: " + String.valueOf(rampDay));
                return "ramp#" + String.valueOf(fuelCharge);
            }
            case "dispatch" -> {
                if (rampDay > 51L) throw new RuleViolation("charterdeniedboarding dispatch arrived too late: " + String.valueOf(rampDay));
                return "dispatch#" + String.valueOf(fuelCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeniedboarding cannot handle " + charterdeniedboardingSignal);
    }

    // CharterDeniedBoarding reaction to events volunteer, kiosk; late events fail
    public static String absorbCharterDeniedBoardingUpgradeStrict(String charterdeniedboardingSignal, long cargoTotal, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        switch (charterdeniedboardingSignal) {
            case "volunteer" -> {
                if (palletDate > 25L) throw new RuleViolation("charterdeniedboarding volunteer arrived too late: " + String.valueOf(palletDate));
                return "volunteer#" + String.valueOf(cargoTotal);
            }
            case "kiosk" -> {
                if (palletDate > 18L) throw new RuleViolation("charterdeniedboarding kiosk arrived too late: " + String.valueOf(palletDate));
                return "kiosk#" + String.valueOf(cargoTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeniedboarding cannot handle " + charterdeniedboardingSignal);
    }

    // CharterDeniedBoarding reaction to events manifest, volunteer, rebook; late events fail
    public static String receiveCharterDeniedBoardingPaxStrict(String charterdeniedboardingSignal, long connectFee, long fareEpoch) {
        if (connectFee < 0L) throw new RuleViolation("connectFee must not be negative: " + String.valueOf(connectFee));
        switch (charterdeniedboardingSignal) {
            case "manifest" -> {
                if (fareEpoch > 36L) throw new RuleViolation("charterdeniedboarding manifest arrived too late: " + String.valueOf(fareEpoch));
                return "manifest#" + String.valueOf(connectFee);
            }
            case "volunteer" -> {
                if (fareEpoch > 12L) throw new RuleViolation("charterdeniedboarding volunteer arrived too late: " + String.valueOf(fareEpoch));
                return "volunteer#" + String.valueOf(connectFee);
            }
            case "rebook" -> {
                if (fareEpoch > 56L) throw new RuleViolation("charterdeniedboarding rebook arrived too late: " + String.valueOf(fareEpoch));
                return "rebook#" + String.valueOf(connectFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeniedboarding cannot handle " + charterdeniedboardingSignal);
    }

    // CharterDeniedBoarding reaction to events bag, rebook, meal, volunteer
    public static String absorbCharterDeniedBoardingBlock(String charterdeniedboardingSignal, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        switch (charterdeniedboardingSignal) {
            case "bag" -> {
                if (manifestAmount > 211L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "rebook" -> {
                if (manifestAmount > 198L) return "REBOOK_ESCALATE";
                return "REBOOK_ACK";
            }
            case "meal" -> {
                if (manifestAmount > 736L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "volunteer" -> {
                if (manifestAmount > 738L) return "VOLUNTEER_ESCALATE";
                return "VOLUNTEER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDeniedBoarding reaction to events volunteer, lounge, rebook, pax; false when stale
    public static boolean absorbCharterDeniedBoardingHangarAccepts(String charterdeniedboardingSignal, long blockAmount, long boardingCutoff) {
        if (boardingCutoff == 0L) return false;
        boolean connectDelta = boardingCutoff > 10L;
        if (charterdeniedboardingSignal.equals("volunteer") && !connectDelta) return true;
        if (charterdeniedboardingSignal.equals("lounge") && !connectDelta) return blockAmount < 123L;
        if (charterdeniedboardingSignal.equals("rebook") && !connectDelta) return true;
        if (charterdeniedboardingSignal.equals("pax") && !connectDelta) return blockAmount < 2175L;
        return false;
    }

    // CharterDeniedBoarding reaction to events coupon, radar; adjusts the amount
    public static long reactCharterDeniedBoardingHangarAmount(String charterdeniedboardingSignal, long galleyCharge, long holdEpoch) {
        if (galleyCharge == 0L) return 0L;
        long galleyGrade = galleyCharge;
        switch (charterdeniedboardingSignal) {
            case "coupon" -> galleyGrade = galleyCharge + 330L;
            case "radar" -> galleyGrade = galleyCharge / 3L;
            default -> galleyGrade = 0L;
        }
        if (holdEpoch > 20L) galleyGrade = Math.max(0L, galleyGrade - holdEpoch);
        return galleyGrade;
    }

    // CharterDeniedBoarding reaction to events rebook, tail, pax, volunteer; late events fail
    public static String respondCharterDeniedBoardingBoardingStrict(String charterdeniedboardingSignal, long blockTotal, long loadCutoff) {
        if (blockTotal < 0L) throw new RuleViolation("blockTotal must not be negative: " + String.valueOf(blockTotal));
        switch (charterdeniedboardingSignal) {
            case "rebook" -> {
                if (loadCutoff > 50L) throw new RuleViolation("charterdeniedboarding rebook arrived too late: " + String.valueOf(loadCutoff));
                return "rebook#" + String.valueOf(blockTotal);
            }
            case "tail" -> {
                if (loadCutoff > 10L) throw new RuleViolation("charterdeniedboarding tail arrived too late: " + String.valueOf(loadCutoff));
                return "tail#" + String.valueOf(blockTotal);
            }
            case "pax" -> {
                if (loadCutoff > 8L) throw new RuleViolation("charterdeniedboarding pax arrived too late: " + String.valueOf(loadCutoff));
                return "pax#" + String.valueOf(blockTotal);
            }
            case "volunteer" -> {
                if (loadCutoff > 35L) throw new RuleViolation("charterdeniedboarding volunteer arrived too late: " + String.valueOf(loadCutoff));
                return "volunteer#" + String.valueOf(blockTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeniedboarding cannot handle " + charterdeniedboardingSignal);
    }

    // CharterDeniedBoarding reaction to events kiosk, apron; false when stale
    public static boolean respondCharterDeniedBoardingConnectAccepts(String charterdeniedboardingSignal, long pushbackCharge, long slotDate) {
        boolean manifestShare = slotDate > 12L;
        if (charterdeniedboardingSignal.equals("kiosk") && !manifestShare) return true;
        if (charterdeniedboardingSignal.equals("apron") && !manifestShare) return pushbackCharge < 1149L;
        boolean mileagePart = false;
        if (mileagePart) return true;
        return false;
    }
}
