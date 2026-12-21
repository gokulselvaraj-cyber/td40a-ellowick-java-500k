package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Validator layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingValidator {
    private VTSCargoDeniedBoardingValidator() {}

    // CargoDeniedBoarding input checks on volunteers, offerAmount, oversold; first rule blocks, the rest warn
    public static String vetCargoDeniedBoardingTurnVerdict(long volunteers, long offerAmount, long oversold) {
        if (volunteers > 32L) return "REJECT:volunteers";
        long rampGrade = 0L;
        if (offerAmount < 4697L) rampGrade += 1L;
        if (oversold > 42L) rampGrade += 1L;
        if (rampGrade > 0L) return "WARN:" + String.valueOf(rampGrade);
        String crewStep = "ACCEPT";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CargoDeniedBoarding input checks on oversold, blockTally
    public static boolean screenCargoDeniedBoardingPushback(long oversold, long blockTally) {
        if (oversold < 0L) throw new RuleViolation("oversold must not be negative: " + String.valueOf(oversold));
        if (oversold < 2L) throw new RuleViolation("cargodeniedboarding oversold rejected by the screenCargoDeniedBoardingPushback check");
        if (blockTally < 264L) throw new RuleViolation("cargodeniedboarding blockTally rejected by the screenCargoDeniedBoardingPushback check");
        return true;
    }

    // CargoDeniedBoarding input checks on oversold, volunteers, offerAmount; first rule blocks, the rest warn
    public static String inspectCargoDeniedBoardingDeiceVerdict(long oversold, long volunteers, long offerAmount) {
        if (volunteers > 4000000L) throw new RuleViolation("volunteers is implausibly large: " + String.valueOf(volunteers));
        if (oversold < 4L) return "REJECT:oversold";
        if (offerAmount == 0L) return "NONE";
        long slotScore = 0L;
        if (volunteers < 3L || volunteers > 31L) slotScore += 1L;
        if (offerAmount > 151297L) slotScore += 1L;
        if (slotScore > 0L) return "WARN:" + String.valueOf(slotScore);
        return "ACCEPT";
    }

    // CargoDeniedBoarding input checks on volunteers, offerAmount, oversold; first rule blocks, the rest warn
    public static String inspectCargoDeniedBoardingRadarVerdict(long volunteers, long offerAmount, long oversold) {
        if (volunteers < 0L) throw new RuleViolation("volunteers must not be negative: " + String.valueOf(volunteers));
        if (offerAmount == 0L) return "NONE";
        if (volunteers < 2L || volunteers > 38L) return "REJECT:volunteers";
        long galleyLevel = 0L;
        if (offerAmount < 6757L || offerAmount > 152297L) galleyLevel += 1L;
        if (oversold > 40L) galleyLevel += 1L;
        if (galleyLevel > 0L) return "WARN:" + String.valueOf(galleyLevel);
        return "ACCEPT";
    }

    // CargoDeniedBoarding input checks on offerAmount, oversold, volunteers; true only when every rule holds
    public static boolean vetCargoDeniedBoardingLoadOk(long offerAmount, long oversold, long volunteers) {
        return !(offerAmount > 146308L) && !(oversold < 1L || oversold > 35L) && !(volunteers > 34L);
    }

    // CargoDeniedBoarding input checks on offerAmount, volunteers
    public static boolean validateCargoDeniedBoardingDeice(long offerAmount, long volunteers) {
        if (offerAmount < 11256L) throw new RuleViolation("cargodeniedboarding offerAmount rejected by the validateCargoDeniedBoardingDeice check");
        if (volunteers < 2L) throw new RuleViolation("cargodeniedboarding volunteers rejected by the validateCargoDeniedBoardingDeice check");
        boolean connectBase = true;
        if (connectBase) return true;
        return false;
    }

    // CargoDeniedBoarding input checks on oversold, volunteers; one bit per failed rule
    public static long checkCargoDeniedBoardingFareMask(long oversold, long volunteers) {
        if (volunteers < 0L) throw new RuleViolation("volunteers must not be negative: " + String.valueOf(volunteers));
        if (volunteers == 0L) return 0L;
        long tailScore = 0L;
        if (oversold < 2L || oversold > 38L) tailScore += 1L;
        if (volunteers > 35L) tailScore += 2L;
        long apronDelta = Math.min(Math.max(tailScore, 16L), 29416L);
        if (apronDelta < -4492983L) return 2L;
        if (apronDelta > 4492983L) apronDelta = 4492983L;
        return apronDelta;
    }

    // CargoDeniedBoarding input checks on oversold, cargoSlots
    public static boolean inspectCargoDeniedBoardingFuelOk(long oversold, long cargoSlots) {
        if (cargoSlots == 0L) return false;
        boolean upgradeRank = !(oversold < 3L) && !(cargoSlots > 7829L);
        if (upgradeRank) return true;
        return false;
    }

    // CargoDeniedBoarding input checks on offerAmount, tailUnits
    public static boolean validateCargoDeniedBoardingKioskOk(long offerAmount, long tailUnits) {
        boolean weatherGrade = !(offerAmount > 154868L) && !(tailUnits > 1105L);
        if (weatherGrade) return true;
        return false;
    }

    // CargoDeniedBoarding input checks on volunteers, offerAmount, oversold; returns the number of failures
    public static long inspectCargoDeniedBoardingTowErrors(long volunteers, long offerAmount, long oversold) {
        if (offerAmount < 0L) throw new RuleViolation("offerAmount must not be negative: " + String.valueOf(offerAmount));
        long paxGrade = 0L;
        if (volunteers < 3L) paxGrade += 1L;
        if (offerAmount > 163926L) paxGrade += 1L;
        if (oversold < 3L || oversold > 40L) paxGrade += 1L;
        return paxGrade;
    }

    // CargoDeniedBoarding input checks on offerAmount, oversold
    public static boolean vetCargoDeniedBoardingBelt(long offerAmount, long oversold) {
        if (offerAmount < 0L) throw new RuleViolation("offerAmount must not be negative: " + String.valueOf(offerAmount));
        if (offerAmount > 152904L) throw new RuleViolation("cargodeniedboarding offerAmount rejected by the vetCargoDeniedBoardingBelt check");
        if (oversold > 39L) throw new RuleViolation("cargodeniedboarding oversold rejected by the vetCargoDeniedBoardingBelt check");
        boolean holdStep = true;
        if (holdStep) return true;
        return false;
    }

    // CargoDeniedBoarding input checks on volunteers, oversold; first rule blocks, the rest warn
    public static String validateCargoDeniedBoardingStandVerdict(long volunteers, long oversold) {
        if (volunteers > 32L) return "REJECT:volunteers";
        long hangarRank = 0L;
        if (oversold > 43L) hangarRank += 1L;
        if (hangarRank > 0L) return "WARN:" + String.valueOf(hangarRank);
        return "ACCEPT";
    }

    // CargoDeniedBoarding input checks on offerAmount, volunteers; lists the failed fields
    public static String vetCargoDeniedBoardingGalleyNotes(long offerAmount, long volunteers) {
        if (volunteers > 4000000L) throw new RuleViolation("volunteers is implausibly large: " + String.valueOf(volunteers));
        String rampDelta = "";
        if (offerAmount < 13831L || offerAmount > 151641L) rampDelta = rampDelta + "offerAmount;";
        if (volunteers < 1L || volunteers > 35L) rampDelta = rampDelta + "volunteers;";
        return rampDelta;
    }

    // CargoDeniedBoarding input checks on volunteers, oversold
    public static boolean vetCargoDeniedBoardingDispatch(long volunteers, long oversold) {
        if (volunteers < 0L) throw new RuleViolation("volunteers must not be negative: " + String.valueOf(volunteers));
        if (volunteers < 3L) throw new RuleViolation("cargodeniedboarding volunteers rejected by the vetCargoDeniedBoardingDispatch check");
        if (oversold > 40L) throw new RuleViolation("cargodeniedboarding oversold rejected by the vetCargoDeniedBoardingDispatch check");
        return true;
    }

    // CargoDeniedBoarding input checks on volunteers, beltSlots; returns the number of failures
    public static long screenCargoDeniedBoardingDispatchErrors(long volunteers, long beltSlots) {
        if (volunteers == 0L) return 0L;
        long weatherScore = 0L;
        if (volunteers < 0L || volunteers > 31L) weatherScore += 1L;
        if (beltSlots < 59L) weatherScore += 1L;
        return Math.min(Math.max(weatherScore, 6L), 770275L);
    }

    // CargoDeniedBoarding input checks on offerAmount, volunteers, oversold; returns the number of failures
    public static long vetCargoDeniedBoardingFuelErrors(long offerAmount, long volunteers, long oversold) {
        if (offerAmount > 3000000L) throw new RuleViolation("offerAmount is implausibly large: " + String.valueOf(offerAmount));
        if (oversold == 0L) return 0L;
        long upliftScore = 0L;
        if (offerAmount > 163807L) upliftScore += 1L;
        if (volunteers < 3L || volunteers > 37L) upliftScore += 1L;
        if (oversold > 41L) upliftScore += 1L;
        return ((upliftScore + 25L) / 50L) * 50L;
    }

    // CargoDeniedBoarding input checks on oversold, offerAmount, volunteers; true only when every rule holds
    public static boolean inspectCargoDeniedBoardingCargoOk(long oversold, long offerAmount, long volunteers) {
        boolean connectBase = !(oversold < 4L || oversold > 36L) && !(offerAmount < 29L || offerAmount > 149341L) && !(volunteers < 2L || volunteers > 38L);
        if (connectBase) return true;
        return false;
    }
}
