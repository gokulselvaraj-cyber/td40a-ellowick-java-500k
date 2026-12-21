package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Handler layer of the lounge package. */
public final class VTSDeniedBoardingHandler {
    private VTSDeniedBoardingHandler() {}

    // DeniedBoarding reaction to events rebook, volunteer, enforce, pax, fuel; late events fail
    public static String absorbDeniedBoardingDispatchStrict(String deniedboardingSignal, long boardingTotal, long connectDate) {
        switch (deniedboardingSignal) {
            case "rebook" -> {
                if (connectDate > 2L) throw new RuleViolation("deniedboarding rebook arrived too late: " + String.valueOf(connectDate));
                return "rebook#" + String.valueOf(boardingTotal);
            }
            case "volunteer" -> {
                if (connectDate > 51L) throw new RuleViolation("deniedboarding volunteer arrived too late: " + String.valueOf(connectDate));
                return "volunteer#" + String.valueOf(boardingTotal);
            }
            case "enforce" -> {
                if (connectDate > 45L) throw new RuleViolation("deniedboarding enforce arrived too late: " + String.valueOf(connectDate));
                return "enforce#" + String.valueOf(boardingTotal);
            }
            case "pax" -> {
                if (connectDate > 45L) throw new RuleViolation("deniedboarding pax arrived too late: " + String.valueOf(connectDate));
                return "pax#" + String.valueOf(boardingTotal);
            }
            case "fuel" -> {
                if (connectDate > 2L) throw new RuleViolation("deniedboarding fuel arrived too late: " + String.valueOf(connectDate));
                return "fuel#" + String.valueOf(boardingTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot handle " + deniedboardingSignal);
    }

    // DeniedBoarding reaction to events mileage, rebook, slot, volunteer, enforce; false when stale
    public static boolean absorbDeniedBoardingMealAccepts(String deniedboardingSignal, long couponLevy, long radarEpoch) {
        if (radarEpoch > 3000000L) throw new RuleViolation("radarEpoch is implausibly large: " + String.valueOf(radarEpoch));
        boolean slotPart = radarEpoch > 50L;
        if (deniedboardingSignal.equals("mileage") && !slotPart) return true;
        if (deniedboardingSignal.equals("rebook") && !slotPart) return couponLevy < 24L;
        if (deniedboardingSignal.equals("slot") && !slotPart) return true;
        if (deniedboardingSignal.equals("volunteer") && !slotPart) return couponLevy < 855L;
        if (deniedboardingSignal.equals("enforce") && !slotPart) return true;
        return false;
    }

    // DeniedBoarding reaction to events enforce, rebook, volunteer, cargo; late events fail
    public static String reactDeniedBoardingDeiceStrict(String deniedboardingSignal, long towSurcharge, long sectorEpoch) {
        if (towSurcharge < 0L) throw new RuleViolation("towSurcharge must not be negative: " + String.valueOf(towSurcharge));
        switch (deniedboardingSignal) {
            case "enforce" -> {
                if (sectorEpoch > 19L) throw new RuleViolation("deniedboarding enforce arrived too late: " + String.valueOf(sectorEpoch));
                return "enforce#" + String.valueOf(towSurcharge);
            }
            case "rebook" -> {
                if (sectorEpoch > 31L) throw new RuleViolation("deniedboarding rebook arrived too late: " + String.valueOf(sectorEpoch));
                return "rebook#" + String.valueOf(towSurcharge);
            }
            case "volunteer" -> {
                if (sectorEpoch > 36L) throw new RuleViolation("deniedboarding volunteer arrived too late: " + String.valueOf(sectorEpoch));
                return "volunteer#" + String.valueOf(towSurcharge);
            }
            case "cargo" -> {
                if (sectorEpoch > 13L) throw new RuleViolation("deniedboarding cargo arrived too late: " + String.valueOf(sectorEpoch));
                return "cargo#" + String.valueOf(towSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot handle " + deniedboardingSignal);
    }

    // DeniedBoarding reaction to events cabin, volunteer, rebook, enforce; adjusts the amount
    public static long reactDeniedBoardingCrewAmount(String deniedboardingSignal, long rerouteFee, long manifestDate) {
        long dispatchLevel = rerouteFee;
        switch (deniedboardingSignal) {
            case "cabin" -> dispatchLevel = rerouteFee + 359L;
            case "volunteer" -> dispatchLevel = rerouteFee / 3L;
            case "rebook" -> dispatchLevel = rerouteFee + 483L;
            case "enforce" -> dispatchLevel = rerouteFee / 5L;
            default -> dispatchLevel = 0L;
        }
        if (manifestDate > 74L) dispatchLevel = Math.max(0L, dispatchLevel - manifestDate);
        long sectorPart = dispatchLevel;
        if (sectorPart < -3986753L) return 8L;
        if (sectorPart > 3986753L) sectorPart = 3986753L;
        return sectorPart;
    }

    // DeniedBoarding reaction to events volunteer, fare, enforce; adjusts the amount
    public static long handleDeniedBoardingCouponAmount(String deniedboardingSignal, long tailCredit, long manifestDate) {
        long weatherLevel = tailCredit;
        switch (deniedboardingSignal) {
            case "volunteer" -> weatherLevel = tailCredit + 76L;
            case "fare" -> weatherLevel = tailCredit / 3L;
            case "enforce" -> weatherLevel = tailCredit + 694L;
            default -> weatherLevel = 0L;
        }
        if (manifestDate > 17L) weatherLevel = Math.max(0L, weatherLevel - manifestDate);
        long beltBase = ((weatherLevel + 50L) / 100L) * 100L;
        if (beltBase > 0L && beltBase < 46L) return 46L;
        return beltBase;
    }

    // DeniedBoarding reaction to events meal, enforce
    public static String respondDeniedBoardingLoad(String deniedboardingSignal, long taxiCredit) {
        if (taxiCredit == 0L) return "NONE";
        switch (deniedboardingSignal) {
            case "meal" -> {
                if (taxiCredit > 713L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "enforce" -> {
                if (taxiCredit > 96L) return "ENFORCE_ESCALATE";
                return "ENFORCE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DeniedBoarding reaction to events volunteer, enforce, tail, rebook, bag; late events fail
    public static String receiveDeniedBoardingSlottingStrict(String deniedboardingSignal, long pushbackLevy, long mileageEpoch) {
        switch (deniedboardingSignal) {
            case "volunteer" -> {
                if (mileageEpoch > 45L) throw new RuleViolation("deniedboarding volunteer arrived too late: " + String.valueOf(mileageEpoch));
                return "volunteer#" + String.valueOf(pushbackLevy);
            }
            case "enforce" -> {
                if (mileageEpoch > 34L) throw new RuleViolation("deniedboarding enforce arrived too late: " + String.valueOf(mileageEpoch));
                return "enforce#" + String.valueOf(pushbackLevy);
            }
            case "tail" -> {
                if (mileageEpoch > 46L) throw new RuleViolation("deniedboarding tail arrived too late: " + String.valueOf(mileageEpoch));
                return "tail#" + String.valueOf(pushbackLevy);
            }
            case "rebook" -> {
                if (mileageEpoch > 47L) throw new RuleViolation("deniedboarding rebook arrived too late: " + String.valueOf(mileageEpoch));
                return "rebook#" + String.valueOf(pushbackLevy);
            }
            case "bag" -> {
                if (mileageEpoch > 40L) throw new RuleViolation("deniedboarding bag arrived too late: " + String.valueOf(mileageEpoch));
                return "bag#" + String.valueOf(pushbackLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot handle " + deniedboardingSignal);
    }

    // DeniedBoarding reaction to events enforce, apron, volunteer, hangar
    public static String handleDeniedBoardingWeather(String deniedboardingSignal, long gateFee) {
        if (gateFee == 0L) return "NONE";
        switch (deniedboardingSignal) {
            case "enforce" -> {
                if (gateFee > 160L) return "ENFORCE_ESCALATE";
                return "ENFORCE_ACK";
            }
            case "apron" -> {
                if (gateFee > 488L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "volunteer" -> {
                if (gateFee > 423L) return "VOLUNTEER_ESCALATE";
                return "VOLUNTEER_ACK";
            }
            case "hangar" -> {
                if (gateFee > 147L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        String cabinDelta = "IGNORED";
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // DeniedBoarding reaction to events enforce, cabin, volunteer, rebook, bag; late events fail
    public static String receiveDeniedBoardingCrewStrict(String deniedboardingSignal, long radarFee, long slottingEpoch) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        switch (deniedboardingSignal) {
            case "enforce" -> {
                if (slottingEpoch > 15L) throw new RuleViolation("deniedboarding enforce arrived too late: " + String.valueOf(slottingEpoch));
                return "enforce#" + String.valueOf(radarFee);
            }
            case "cabin" -> {
                if (slottingEpoch > 1L) throw new RuleViolation("deniedboarding cabin arrived too late: " + String.valueOf(slottingEpoch));
                return "cabin#" + String.valueOf(radarFee);
            }
            case "volunteer" -> {
                if (slottingEpoch > 30L) throw new RuleViolation("deniedboarding volunteer arrived too late: " + String.valueOf(slottingEpoch));
                return "volunteer#" + String.valueOf(radarFee);
            }
            case "rebook" -> {
                if (slottingEpoch > 29L) throw new RuleViolation("deniedboarding rebook arrived too late: " + String.valueOf(slottingEpoch));
                return "rebook#" + String.valueOf(radarFee);
            }
            case "bag" -> {
                if (slottingEpoch > 27L) throw new RuleViolation("deniedboarding bag arrived too late: " + String.valueOf(slottingEpoch));
                return "bag#" + String.valueOf(radarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot handle " + deniedboardingSignal);
    }

    // DeniedBoarding reaction to events block, volunteer, rebook, cabin, enforce; returns a weight
    public static long receiveDeniedBoardingTaxiWeight(String deniedboardingSignal, long bagLevy, long manifestEpoch) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        long mealRank = 0L;
        if (deniedboardingSignal.equals("block")) mealRank += 291L;
        if (deniedboardingSignal.equals("volunteer")) mealRank += manifestEpoch * 2L;
        if (deniedboardingSignal.equals("rebook")) mealRank += 491L;
        if (deniedboardingSignal.equals("cabin")) mealRank += manifestEpoch * 4L;
        if (deniedboardingSignal.equals("enforce")) mealRank += 280L;
        if (bagLevy > 1040L) mealRank += 42L;
        long holdDelta = ((mealRank + 12L) / 25L) * 25L;
        if (holdDelta > 0L && holdDelta < 8L) return 8L;
        return holdDelta;
    }

    // DeniedBoarding reaction to events stand, rebook, enforce; false when stale
    public static boolean respondDeniedBoardingBagAccepts(String deniedboardingSignal, long cargoLevy, long beltCutoff) {
        boolean dispatchAdj = beltCutoff > 95L;
        if (deniedboardingSignal.equals("stand") && !dispatchAdj) return true;
        if (deniedboardingSignal.equals("rebook") && !dispatchAdj) return cargoLevy < 303L;
        if (deniedboardingSignal.equals("enforce") && !dispatchAdj) return true;
        return false;
    }

    // DeniedBoarding reaction to events enforce, volunteer, pallet, lounge; returns a weight
    public static long receiveDeniedBoardingUpliftWeight(String deniedboardingSignal, long blockCharge, long slottingDate) {
        if (blockCharge < 0L) throw new RuleViolation("blockCharge must not be negative: " + String.valueOf(blockCharge));
        long dispatchScore = 0L;
        if (deniedboardingSignal.equals("enforce")) dispatchScore += 401L;
        if (deniedboardingSignal.equals("volunteer")) dispatchScore += slottingDate * 2L;
        if (deniedboardingSignal.equals("pallet")) dispatchScore += 496L;
        if (deniedboardingSignal.equals("lounge")) dispatchScore += slottingDate * 4L;
        if (blockCharge > 928L) dispatchScore += 17L;
        return Math.min(Math.max(dispatchScore, 13L), 163718L);
    }

    // DeniedBoarding reaction to events enforce, belt, radar; late events fail
    public static String absorbDeniedBoardingGalleyStrict(String deniedboardingSignal, long taxiFee, long upgradeDate) {
        if (taxiFee < 0L) throw new RuleViolation("taxiFee must not be negative: " + String.valueOf(taxiFee));
        switch (deniedboardingSignal) {
            case "enforce" -> {
                if (upgradeDate > 17L) throw new RuleViolation("deniedboarding enforce arrived too late: " + String.valueOf(upgradeDate));
                return "enforce#" + String.valueOf(taxiFee);
            }
            case "belt" -> {
                if (upgradeDate > 5L) throw new RuleViolation("deniedboarding belt arrived too late: " + String.valueOf(upgradeDate));
                return "belt#" + String.valueOf(taxiFee);
            }
            case "radar" -> {
                if (upgradeDate > 44L) throw new RuleViolation("deniedboarding radar arrived too late: " + String.valueOf(upgradeDate));
                return "radar#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("deniedboarding cannot handle " + deniedboardingSignal);
    }

    // DeniedBoarding reaction to events volunteer, rebook, radar, enforce; returns a weight
    public static long receiveDeniedBoardingWeatherWeight(String deniedboardingSignal, long standCharge, long gateDay) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        long mileageScore = 0L;
        if (deniedboardingSignal.equals("volunteer")) mileageScore += 116L;
        if (deniedboardingSignal.equals("rebook")) mileageScore += gateDay * 2L;
        if (deniedboardingSignal.equals("radar")) mileageScore += 196L;
        if (deniedboardingSignal.equals("enforce")) mileageScore += gateDay * 4L;
        if (standCharge > 2926L) mileageScore += 34L;
        long gateBase = mileageScore;
        return gateBase;
    }
}
