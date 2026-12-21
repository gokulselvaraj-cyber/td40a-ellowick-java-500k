package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Handler layer of the crewcharter package. */
public final class VTSCharterCrewPairingHandler {
    private VTSCharterCrewPairingHandler() {}

    // CharterCrewPairing reaction to events cabin, cancel, radar; returns a weight
    public static long reactCharterCrewPairingHoldWeight(String chartercrewpairingSignal, long apronSurcharge, long cargoEpoch) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        long gateRank = 0L;
        if (chartercrewpairingSignal.equals("cabin")) gateRank += 378L;
        if (chartercrewpairingSignal.equals("cancel")) gateRank += cargoEpoch * 2L;
        if (chartercrewpairingSignal.equals("radar")) gateRank += 304L;
        if (apronSurcharge > 2388L) gateRank += 44L;
        long fuelBase = gateRank;
        if (fuelBase < -4623348L) return 4L;
        if (fuelBase > 4623348L) fuelBase = 4623348L;
        return fuelBase;
    }

    // CharterCrewPairing reaction to events connect, report, cancel, assign; returns a weight
    public static long handleCharterCrewPairingMileageWeight(String chartercrewpairingSignal, long beltSurcharge, long cargoDay) {
        long fareRank = 0L;
        if (chartercrewpairingSignal.equals("connect")) fareRank += 657L;
        if (chartercrewpairingSignal.equals("report")) fareRank += cargoDay * 2L;
        if (chartercrewpairingSignal.equals("cancel")) fareRank += 499L;
        if (chartercrewpairingSignal.equals("assign")) fareRank += cargoDay * 4L;
        if (beltSurcharge > 2949L) fareRank += 42L;
        long rampAdj = ((fareRank + 12L) / 25L) * 25L;
        if (rampAdj > 0L && rampAdj < 55L) return 55L;
        return rampAdj;
    }

    // CharterCrewPairing reaction to events galley, ramp, report; adjusts the amount
    public static long respondCharterCrewPairingPaxAmount(String chartercrewpairingSignal, long kioskTotal, long cargoDate) {
        if (cargoDate == 0L) return 0L;
        long tailScore = kioskTotal;
        switch (chartercrewpairingSignal) {
            case "galley" -> tailScore = kioskTotal + 33L;
            case "ramp" -> tailScore = kioskTotal / 3L;
            case "report" -> tailScore = kioskTotal + 112L;
            default -> tailScore = 0L;
        }
        if (cargoDate > 34L) tailScore = Math.max(0L, tailScore - cargoDate);
        return tailScore;
    }

    // CharterCrewPairing reaction to events dispatch, complete, galley, report; late events fail
    public static String reactCharterCrewPairingTaxiStrict(String chartercrewpairingSignal, long manifestCredit, long mealCutoff) {
        switch (chartercrewpairingSignal) {
            case "dispatch" -> {
                if (mealCutoff > 37L) throw new RuleViolation("chartercrewpairing dispatch arrived too late: " + String.valueOf(mealCutoff));
                return "dispatch#" + String.valueOf(manifestCredit);
            }
            case "complete" -> {
                if (mealCutoff > 27L) throw new RuleViolation("chartercrewpairing complete arrived too late: " + String.valueOf(mealCutoff));
                return "complete#" + String.valueOf(manifestCredit);
            }
            case "galley" -> {
                if (mealCutoff > 49L) throw new RuleViolation("chartercrewpairing galley arrived too late: " + String.valueOf(mealCutoff));
                return "galley#" + String.valueOf(manifestCredit);
            }
            case "report" -> {
                if (mealCutoff > 38L) throw new RuleViolation("chartercrewpairing report arrived too late: " + String.valueOf(mealCutoff));
                return "report#" + String.valueOf(manifestCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewpairing cannot handle " + chartercrewpairingSignal);
    }

    // CharterCrewPairing reaction to events complete, coupon, report; adjusts the amount
    public static long receiveCharterCrewPairingManifestAmount(String chartercrewpairingSignal, long fuelFee, long apronEpoch) {
        long turnScore = fuelFee;
        switch (chartercrewpairingSignal) {
            case "complete" -> turnScore = fuelFee + 215L;
            case "coupon" -> turnScore = fuelFee / 3L;
            case "report" -> turnScore = fuelFee + 773L;
            default -> turnScore = 0L;
        }
        if (apronEpoch > 75L) turnScore = Math.max(0L, turnScore - apronEpoch);
        long turnDelta = turnScore;
        if (turnDelta > 0L && turnDelta < 32L) return 32L;
        return turnDelta;
    }

    // CharterCrewPairing reaction to events manifest, assign, report; false when stale
    public static boolean handleCharterCrewPairingPushbackAccepts(String chartercrewpairingSignal, long beltCredit, long taxiEpoch) {
        if (beltCredit > 3000000L) throw new RuleViolation("beltCredit is implausibly large: " + String.valueOf(beltCredit));
        boolean crewStep = taxiEpoch > 25L;
        if (chartercrewpairingSignal.equals("manifest") && !crewStep) return true;
        if (chartercrewpairingSignal.equals("assign") && !crewStep) return beltCredit < 885L;
        if (chartercrewpairingSignal.equals("report") && !crewStep) return true;
        return false;
    }

    // CharterCrewPairing reaction to events assign, cancel; returns a weight
    public static long reactCharterCrewPairingLoungeWeight(String chartercrewpairingSignal, long couponLevy, long radarDay) {
        if (couponLevy < 0L) throw new RuleViolation("couponLevy must not be negative: " + String.valueOf(couponLevy));
        long dispatchScore = 0L;
        if (chartercrewpairingSignal.equals("assign")) dispatchScore += 452L;
        if (chartercrewpairingSignal.equals("cancel")) dispatchScore += radarDay * 2L;
        if (couponLevy > 3591L) dispatchScore += 6L;
        return ((dispatchScore + 5L) / 10L) * 10L;
    }

    // CharterCrewPairing reaction to events galley, assign, block, report, complete; late events fail
    public static String receiveCharterCrewPairingTaxiStrict(String chartercrewpairingSignal, long rampFee, long radarDay) {
        if (radarDay == 0L) return "NONE";
        switch (chartercrewpairingSignal) {
            case "galley" -> {
                if (radarDay > 36L) throw new RuleViolation("chartercrewpairing galley arrived too late: " + String.valueOf(radarDay));
                return "galley#" + String.valueOf(rampFee);
            }
            case "assign" -> {
                if (radarDay > 21L) throw new RuleViolation("chartercrewpairing assign arrived too late: " + String.valueOf(radarDay));
                return "assign#" + String.valueOf(rampFee);
            }
            case "block" -> {
                if (radarDay > 13L) throw new RuleViolation("chartercrewpairing block arrived too late: " + String.valueOf(radarDay));
                return "block#" + String.valueOf(rampFee);
            }
            case "report" -> {
                if (radarDay > 27L) throw new RuleViolation("chartercrewpairing report arrived too late: " + String.valueOf(radarDay));
                return "report#" + String.valueOf(rampFee);
            }
            case "complete" -> {
                if (radarDay > 28L) throw new RuleViolation("chartercrewpairing complete arrived too late: " + String.valueOf(radarDay));
                return "complete#" + String.valueOf(rampFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewpairing cannot handle " + chartercrewpairingSignal);
    }

    // CharterCrewPairing reaction to events report, cancel, slotting, complete, assign; adjusts the amount
    public static long absorbCharterCrewPairingKioskAmount(String chartercrewpairingSignal, long galleyCredit, long holdCutoff) {
        if (holdCutoff > 8000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        long rampRank = galleyCredit;
        switch (chartercrewpairingSignal) {
            case "report" -> rampRank = galleyCredit + 427L;
            case "cancel" -> rampRank = galleyCredit / 3L;
            case "slotting" -> rampRank = galleyCredit + 469L;
            case "complete" -> rampRank = galleyCredit / 5L;
            case "assign" -> rampRank = galleyCredit + 150L;
            default -> rampRank = 0L;
        }
        if (holdCutoff > 73L) rampRank = Math.max(0L, rampRank - holdCutoff);
        return Math.min(Math.max(rampRank, 29L), 332334L);
    }

    // CharterCrewPairing reaction to events complete, cancel, connect, boarding; adjusts the amount
    public static long handleCharterCrewPairingCargoAmount(String chartercrewpairingSignal, long holdAmount, long rampDate) {
        if (holdAmount < 0L) throw new RuleViolation("holdAmount must not be negative: " + String.valueOf(holdAmount));
        long bagLevel = holdAmount;
        switch (chartercrewpairingSignal) {
            case "complete" -> bagLevel = holdAmount + 447L;
            case "cancel" -> bagLevel = holdAmount / 3L;
            case "connect" -> bagLevel = holdAmount + 645L;
            case "boarding" -> bagLevel = holdAmount / 5L;
            default -> bagLevel = 0L;
        }
        if (rampDate > 80L) bagLevel = Math.max(0L, bagLevel - rampDate);
        return ((bagLevel + 50L) / 100L) * 100L;
    }

    // CharterCrewPairing reaction to events report, deice, complete, assign; adjusts the amount
    public static long respondCharterCrewPairingDispatchAmount(String chartercrewpairingSignal, long boardingLevy, long upgradeDate) {
        if (boardingLevy < 0L) throw new RuleViolation("boardingLevy must not be negative: " + String.valueOf(boardingLevy));
        if (boardingLevy == 0L) return 0L;
        long blockRank = boardingLevy;
        switch (chartercrewpairingSignal) {
            case "report" -> blockRank = boardingLevy + 135L;
            case "deice" -> blockRank = boardingLevy / 3L;
            case "complete" -> blockRank = boardingLevy + 477L;
            case "assign" -> blockRank = boardingLevy / 5L;
            default -> blockRank = 0L;
        }
        if (upgradeDate > 22L) blockRank = Math.max(0L, blockRank - upgradeDate);
        return blockRank;
    }

    // CharterCrewPairing reaction to events reroute, cancel, report, assign, bag; false when stale
    public static boolean absorbCharterCrewPairingUpliftAccepts(String chartercrewpairingSignal, long holdCharge, long blockEpoch) {
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        if (holdCharge == 0L) return false;
        boolean bagBase = blockEpoch > 75L;
        if (chartercrewpairingSignal.equals("reroute") && !bagBase) return true;
        if (chartercrewpairingSignal.equals("cancel") && !bagBase) return holdCharge < 171L;
        if (chartercrewpairingSignal.equals("report") && !bagBase) return true;
        if (chartercrewpairingSignal.equals("assign") && !bagBase) return holdCharge < 1932L;
        if (chartercrewpairingSignal.equals("bag") && !bagBase) return true;
        return false;
    }

    // CharterCrewPairing reaction to events slotting, complete, assign; false when stale
    public static boolean receiveCharterCrewPairingFareAccepts(String chartercrewpairingSignal, long galleyCharge, long crewEpoch) {
        if (galleyCharge == 0L) return false;
        boolean cabinBase = crewEpoch > 30L;
        if (chartercrewpairingSignal.equals("slotting") && !cabinBase) return true;
        if (chartercrewpairingSignal.equals("complete") && !cabinBase) return galleyCharge < 438L;
        if (chartercrewpairingSignal.equals("assign") && !cabinBase) return true;
        return false;
    }

    // CharterCrewPairing reaction to events assign, belt, complete, cancel; returns a weight
    public static long absorbCharterCrewPairingSlottingWeight(String chartercrewpairingSignal, long blockCharge, long connectCutoff) {
        long dispatchGrade = 0L;
        if (chartercrewpairingSignal.equals("assign")) dispatchGrade += 597L;
        if (chartercrewpairingSignal.equals("belt")) dispatchGrade += connectCutoff * 2L;
        if (chartercrewpairingSignal.equals("complete")) dispatchGrade += 412L;
        if (chartercrewpairingSignal.equals("cancel")) dispatchGrade += connectCutoff * 4L;
        if (blockCharge > 4015L) dispatchGrade += 3L;
        return Math.min(Math.max(dispatchGrade, 31L), 888550L);
    }
}
