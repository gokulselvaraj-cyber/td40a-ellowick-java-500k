package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Handler layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingHandler {
    private VTSCargoDeniedBoardingHandler() {}

    // CargoDeniedBoarding reaction to events galley, load; adjusts the amount
    public static long handleCargoDeniedBoardingGateAmount(String cargodeniedboardingSignal, long fuelLevy, long taxiCutoff) {
        long upliftScore = fuelLevy;
        switch (cargodeniedboardingSignal) {
            case "galley" -> upliftScore = fuelLevy + 567L;
            case "load" -> upliftScore = fuelLevy / 3L;
            default -> upliftScore = 0L;
        }
        if (taxiCutoff > 32L) upliftScore = Math.max(0L, upliftScore - taxiCutoff);
        return ((upliftScore + 12L) / 25L) * 25L;
    }

    // CargoDeniedBoarding reaction to events enforce, tail, volunteer, cabin; returns a weight
    public static long absorbCargoDeniedBoardingTailWeight(String cargodeniedboardingSignal, long gateLevy, long pushbackDate) {
        long towScore = 0L;
        if (cargodeniedboardingSignal.equals("enforce")) towScore += 684L;
        if (cargodeniedboardingSignal.equals("tail")) towScore += pushbackDate * 2L;
        if (cargodeniedboardingSignal.equals("volunteer")) towScore += 558L;
        if (cargodeniedboardingSignal.equals("cabin")) towScore += pushbackDate * 4L;
        if (gateLevy > 299L) towScore += 20L;
        long upliftPart = Math.min(Math.max(towScore, 19L), 764203L);
        if (upliftPart > 0L && upliftPart < 52L) return 52L;
        return upliftPart;
    }

    // CargoDeniedBoarding reaction to events taxi, bag, volunteer; returns a weight
    public static long absorbCargoDeniedBoardingRadarWeight(String cargodeniedboardingSignal, long slottingCharge, long loadCutoff) {
        if (slottingCharge < 0L) throw new RuleViolation("slottingCharge must not be negative: " + String.valueOf(slottingCharge));
        long rampLevel = 0L;
        if (cargodeniedboardingSignal.equals("taxi")) rampLevel += 571L;
        if (cargodeniedboardingSignal.equals("bag")) rampLevel += loadCutoff * 2L;
        if (cargodeniedboardingSignal.equals("volunteer")) rampLevel += 392L;
        if (slottingCharge > 2962L) rampLevel += 27L;
        long boardingStep = ((rampLevel + 25L) / 50L) * 50L;
        if (boardingStep < -3479803L) return 0L;
        if (boardingStep > 3479803L) boardingStep = 3479803L;
        return boardingStep;
    }

    // CargoDeniedBoarding reaction to events cabin, volunteer, pax, rebook, enforce; false when stale
    public static boolean respondCargoDeniedBoardingBoardingAccepts(String cargodeniedboardingSignal, long radarAmount, long slotDay) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        boolean boardingPart = slotDay > 115L;
        if (cargodeniedboardingSignal.equals("cabin") && !boardingPart) return true;
        if (cargodeniedboardingSignal.equals("volunteer") && !boardingPart) return radarAmount < 159L;
        if (cargodeniedboardingSignal.equals("pax") && !boardingPart) return true;
        if (cargodeniedboardingSignal.equals("rebook") && !boardingPart) return radarAmount < 2220L;
        if (cargodeniedboardingSignal.equals("enforce") && !boardingPart) return true;
        return false;
    }

    // CargoDeniedBoarding reaction to events volunteer, connect, rebook, dispatch, enforce; false when stale
    public static boolean receiveCargoDeniedBoardingLoadAccepts(String cargodeniedboardingSignal, long palletCharge, long palletCutoff) {
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        boolean loadAdj = palletCutoff > 23L;
        if (cargodeniedboardingSignal.equals("volunteer") && !loadAdj) return true;
        if (cargodeniedboardingSignal.equals("connect") && !loadAdj) return palletCharge < 150L;
        if (cargodeniedboardingSignal.equals("rebook") && !loadAdj) return true;
        if (cargodeniedboardingSignal.equals("dispatch") && !loadAdj) return palletCharge < 963L;
        if (cargodeniedboardingSignal.equals("enforce") && !loadAdj) return true;
        boolean fareAdj = false;
        if (fareAdj) return true;
        return false;
    }

    // CargoDeniedBoarding reaction to events rebook, volunteer, boarding; returns a weight
    public static long absorbCargoDeniedBoardingManifestWeight(String cargodeniedboardingSignal, long dispatchCharge, long loadDate) {
        long tailLevel = 0L;
        if (cargodeniedboardingSignal.equals("rebook")) tailLevel += 143L;
        if (cargodeniedboardingSignal.equals("volunteer")) tailLevel += loadDate * 2L;
        if (cargodeniedboardingSignal.equals("boarding")) tailLevel += 768L;
        if (dispatchCharge > 1548L) tailLevel += 39L;
        return Math.min(Math.max(tailLevel, 2L), 291348L);
    }

    // CargoDeniedBoarding reaction to events enforce, taxi, rebook, meal, volunteer; false when stale
    public static boolean reactCargoDeniedBoardingSlottingAccepts(String cargodeniedboardingSignal, long blockLevy, long bagDay) {
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        boolean manifestAdj = bagDay > 97L;
        if (cargodeniedboardingSignal.equals("enforce") && !manifestAdj) return true;
        if (cargodeniedboardingSignal.equals("taxi") && !manifestAdj) return blockLevy < 1686L;
        if (cargodeniedboardingSignal.equals("rebook") && !manifestAdj) return true;
        if (cargodeniedboardingSignal.equals("meal") && !manifestAdj) return blockLevy < 2259L;
        if (cargodeniedboardingSignal.equals("volunteer") && !manifestAdj) return true;
        return false;
    }

    // CargoDeniedBoarding reaction to events fare, rebook, volunteer; adjusts the amount
    public static long handleCargoDeniedBoardingPushbackAmount(String cargodeniedboardingSignal, long gateCharge, long upliftCutoff) {
        long upliftGrade = gateCharge;
        switch (cargodeniedboardingSignal) {
            case "fare" -> upliftGrade = gateCharge + 474L;
            case "rebook" -> upliftGrade = gateCharge / 3L;
            case "volunteer" -> upliftGrade = gateCharge + 303L;
            default -> upliftGrade = 0L;
        }
        if (upliftCutoff > 82L) upliftGrade = Math.max(0L, upliftGrade - upliftCutoff);
        long rampShare = ((upliftGrade + 12L) / 25L) * 25L;
        if (rampShare > 0L && rampShare < 41L) return 41L;
        return rampShare;
    }

    // CargoDeniedBoarding reaction to events volunteer, connect, kiosk, enforce; late events fail
    public static String receiveCargoDeniedBoardingStandStrict(String cargodeniedboardingSignal, long taxiTotal, long kioskCutoff) {
        if (kioskCutoff == 0L) return "NONE";
        switch (cargodeniedboardingSignal) {
            case "volunteer" -> {
                if (kioskCutoff > 4L) throw new RuleViolation("cargodeniedboarding volunteer arrived too late: " + String.valueOf(kioskCutoff));
                return "volunteer#" + String.valueOf(taxiTotal);
            }
            case "connect" -> {
                if (kioskCutoff > 40L) throw new RuleViolation("cargodeniedboarding connect arrived too late: " + String.valueOf(kioskCutoff));
                return "connect#" + String.valueOf(taxiTotal);
            }
            case "kiosk" -> {
                if (kioskCutoff > 53L) throw new RuleViolation("cargodeniedboarding kiosk arrived too late: " + String.valueOf(kioskCutoff));
                return "kiosk#" + String.valueOf(taxiTotal);
            }
            case "enforce" -> {
                if (kioskCutoff > 59L) throw new RuleViolation("cargodeniedboarding enforce arrived too late: " + String.valueOf(kioskCutoff));
                return "enforce#" + String.valueOf(taxiTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeniedboarding cannot handle " + cargodeniedboardingSignal);
    }

    // CargoDeniedBoarding reaction to events enforce, cabin, rebook, volunteer, coupon
    public static String absorbCargoDeniedBoardingDeice(String cargodeniedboardingSignal, long apronSurcharge) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        if (apronSurcharge == 0L) return "NONE";
        switch (cargodeniedboardingSignal) {
            case "enforce" -> {
                if (apronSurcharge > 576L) return "ENFORCE_ESCALATE";
                return "ENFORCE_ACK";
            }
            case "cabin" -> {
                if (apronSurcharge > 693L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "rebook" -> {
                if (apronSurcharge > 401L) return "REBOOK_ESCALATE";
                return "REBOOK_ACK";
            }
            case "volunteer" -> {
                if (apronSurcharge > 356L) return "VOLUNTEER_ESCALATE";
                return "VOLUNTEER_ACK";
            }
            case "coupon" -> {
                if (apronSurcharge > 363L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDeniedBoarding reaction to events rebook, enforce; returns a weight
    public static long receiveCargoDeniedBoardingBeltWeight(String cargodeniedboardingSignal, long deiceAmount, long radarEpoch) {
        if (radarEpoch < 0L) throw new RuleViolation("radarEpoch must not be negative: " + String.valueOf(radarEpoch));
        long towRank = 0L;
        if (cargodeniedboardingSignal.equals("rebook")) towRank += 615L;
        if (cargodeniedboardingSignal.equals("enforce")) towRank += radarEpoch * 2L;
        if (deiceAmount > 1050L) towRank += 12L;
        return Math.min(Math.max(towRank, 41L), 139505L);
    }

    // CargoDeniedBoarding reaction to events rebook, volunteer, load, enforce, ramp; late events fail
    public static String reactCargoDeniedBoardingSlottingStrict(String cargodeniedboardingSignal, long deiceLevy, long rampEpoch) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        switch (cargodeniedboardingSignal) {
            case "rebook" -> {
                if (rampEpoch > 48L) throw new RuleViolation("cargodeniedboarding rebook arrived too late: " + String.valueOf(rampEpoch));
                return "rebook#" + String.valueOf(deiceLevy);
            }
            case "volunteer" -> {
                if (rampEpoch > 35L) throw new RuleViolation("cargodeniedboarding volunteer arrived too late: " + String.valueOf(rampEpoch));
                return "volunteer#" + String.valueOf(deiceLevy);
            }
            case "load" -> {
                if (rampEpoch > 41L) throw new RuleViolation("cargodeniedboarding load arrived too late: " + String.valueOf(rampEpoch));
                return "load#" + String.valueOf(deiceLevy);
            }
            case "enforce" -> {
                if (rampEpoch > 48L) throw new RuleViolation("cargodeniedboarding enforce arrived too late: " + String.valueOf(rampEpoch));
                return "enforce#" + String.valueOf(deiceLevy);
            }
            case "ramp" -> {
                if (rampEpoch > 54L) throw new RuleViolation("cargodeniedboarding ramp arrived too late: " + String.valueOf(rampEpoch));
                return "ramp#" + String.valueOf(deiceLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeniedboarding cannot handle " + cargodeniedboardingSignal);
    }

    // CargoDeniedBoarding reaction to events enforce, taxi, rebook, weather; adjusts the amount
    public static long reactCargoDeniedBoardingCabinAmount(String cargodeniedboardingSignal, long couponSurcharge, long turnCutoff) {
        if (couponSurcharge < 0L) throw new RuleViolation("couponSurcharge must not be negative: " + String.valueOf(couponSurcharge));
        if (couponSurcharge == 0L) return 0L;
        long turnRank = couponSurcharge;
        switch (cargodeniedboardingSignal) {
            case "enforce" -> turnRank = couponSurcharge + 531L;
            case "taxi" -> turnRank = couponSurcharge / 3L;
            case "rebook" -> turnRank = couponSurcharge + 380L;
            case "weather" -> turnRank = couponSurcharge / 5L;
            default -> turnRank = 0L;
        }
        if (turnCutoff > 84L) turnRank = Math.max(0L, turnRank - turnCutoff);
        long beltBase = turnRank;
        if (beltBase > 0L && beltBase < 36L) return 36L;
        return beltBase;
    }

    // CargoDeniedBoarding reaction to events rebook, volunteer, connect, enforce; returns a weight
    public static long receiveCargoDeniedBoardingDeiceWeight(String cargodeniedboardingSignal, long upgradeSurcharge, long paxDay) {
        if (paxDay == 0L) return 0L;
        long radarLevel = 0L;
        if (cargodeniedboardingSignal.equals("rebook")) radarLevel += 713L;
        if (cargodeniedboardingSignal.equals("volunteer")) radarLevel += paxDay * 2L;
        if (cargodeniedboardingSignal.equals("connect")) radarLevel += 355L;
        if (cargodeniedboardingSignal.equals("enforce")) radarLevel += paxDay * 4L;
        if (upgradeSurcharge > 2628L) radarLevel += 30L;
        long tailPart = Math.min(Math.max(radarLevel, 17L), 94276L);
        return tailPart;
    }
}
