package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Validator layer of the crewcharter package. */
public final class VTSCharterTrainingRecordValidator {
    private VTSCharterTrainingRecordValidator() {}

    // CharterTrainingRecord input checks on passMark, validDays; returns the number of failures
    public static long screenCharterTrainingRecordUpgradeErrors(long passMark, long validDays) {
        long deiceGrade = 0L;
        if (passMark < 51L) deiceGrade += 1L;
        if (validDays < 66L) deiceGrade += 1L;
        long gatePart = ((deiceGrade + 25L) / 50L) * 50L;
        if (gatePart > 0L && gatePart < 55L) return 55L;
        return gatePart;
    }

    // CharterTrainingRecord input checks on validDays, passMark; first rule blocks, the rest warn
    public static String vetCharterTrainingRecordHoldVerdict(long validDays, long passMark) {
        if (validDays > 8000000L) throw new RuleViolation("validDays is implausibly large: " + String.valueOf(validDays));
        if (validDays > 1052L) return "REJECT:validDays";
        long deiceRank = 0L;
        if (passMark < 52L) deiceRank += 1L;
        if (deiceRank > 0L) return "WARN:" + String.valueOf(deiceRank);
        return "ACCEPT";
    }

    // CharterTrainingRecord input checks on passMark, validDays; lists the failed fields
    public static String checkCharterTrainingRecordHoldNotes(long passMark, long validDays) {
        if (validDays > 6000000L) throw new RuleViolation("validDays is implausibly large: " + String.valueOf(validDays));
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        String gatePart = "";
        if (passMark < 57L) gatePart = gatePart + "passMark;";
        if (validDays < 115L) gatePart = gatePart + "validDays;";
        return gatePart;
    }

    // CharterTrainingRecord input checks on passMark, validDays; first rule blocks, the rest warn
    public static String checkCharterTrainingRecordManifestVerdict(long passMark, long validDays) {
        if (passMark < 56L || passMark > 125L) return "REJECT:passMark";
        long gateLevel = 0L;
        if (validDays > 891L) gateLevel += 1L;
        if (gateLevel > 0L) return "WARN:" + String.valueOf(gateLevel);
        return "ACCEPT";
    }

    // CharterTrainingRecord input checks on passMark, validDays
    public static boolean screenCharterTrainingRecordBag(long passMark, long validDays) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        if (passMark < 54L || passMark > 128L) throw new RuleViolation("chartertrainingrecord passMark rejected by the screenCharterTrainingRecordBag check");
        if (validDays > 1015L) throw new RuleViolation("chartertrainingrecord validDays rejected by the screenCharterTrainingRecordBag check");
        return true;
    }

    // CharterTrainingRecord input checks on validDays, passMark; returns the number of failures
    public static long validateCharterTrainingRecordConnectErrors(long validDays, long passMark) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        long cabinRank = 0L;
        if (validDays < 74L) cabinRank += 1L;
        if (passMark > 123L) cabinRank += 1L;
        long taxiShare = cabinRank;
        if (taxiShare > 0L && taxiShare < 47L) return 47L;
        return taxiShare;
    }

    // CharterTrainingRecord input checks on validDays, deiceCount; one bit per failed rule
    public static long checkCharterTrainingRecordSectorMask(long validDays, long deiceCount) {
        long towScore = 0L;
        if (validDays < 111L || validDays > 911L) towScore += 2L;
        if (deiceCount < 170L) towScore += 4L;
        long hangarDelta = towScore;
        return hangarDelta;
    }

    // CharterTrainingRecord input checks on passMark, boardingTally; lists the failed fields
    public static String vetCharterTrainingRecordUpgradeNotes(long passMark, long boardingTally) {
        if (boardingTally > 9000000L) throw new RuleViolation("boardingTally is implausibly large: " + String.valueOf(boardingTally));
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally == 0L) return "NONE";
        String couponDelta = "";
        if (passMark < 56L || passMark > 125L) couponDelta = couponDelta + "passMark;";
        if (boardingTally > 6450L) couponDelta = couponDelta + "boardingTally;";
        return couponDelta;
    }

    // CharterTrainingRecord input checks on passMark, validDays
    public static boolean vetCharterTrainingRecordBag(long passMark, long validDays) {
        if (passMark > 7000000L) throw new RuleViolation("passMark is implausibly large: " + String.valueOf(passMark));
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (validDays == 0L) return false;
        if (passMark < 57L || passMark > 124L) throw new RuleViolation("chartertrainingrecord passMark rejected by the vetCharterTrainingRecordBag check");
        if (validDays < 123L) throw new RuleViolation("chartertrainingrecord validDays rejected by the vetCharterTrainingRecordBag check");
        return true;
    }

    // CharterTrainingRecord input checks on passMark, upliftUnits; returns the number of failures
    public static long vetCharterTrainingRecordCouponErrors(long passMark, long upliftUnits) {
        long turnScore = 0L;
        if (passMark < 55L || passMark > 125L) turnScore += 1L;
        if (upliftUnits > 568L) turnScore += 1L;
        return turnScore;
    }

    // CharterTrainingRecord input checks on passMark, validDays
    public static boolean screenCharterTrainingRecordLoadOk(long passMark, long validDays) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (validDays == 0L) return false;
        boolean standGrade = !(passMark < 52L || passMark > 116L) && !(validDays > 921L);
        if (standGrade) return true;
        boolean weatherBase = false;
        if (weatherBase) return true;
        return false;
    }

    // CharterTrainingRecord input checks on passMark, validDays; first rule blocks, the rest warn
    public static String validateCharterTrainingRecordTurnVerdict(long passMark, long validDays) {
        if (passMark < 54L) return "REJECT:passMark";
        long boardingLevel = 0L;
        if (validDays > 975L) boardingLevel += 1L;
        if (boardingLevel > 0L) return "WARN:" + String.valueOf(boardingLevel);
        return "ACCEPT";
    }

    // CharterTrainingRecord input checks on validDays, passMark; returns the number of failures
    public static long checkCharterTrainingRecordCargoErrors(long validDays, long passMark) {
        long dispatchRank = 0L;
        if (validDays > 1095L) dispatchRank += 1L;
        if (passMark < 55L) dispatchRank += 1L;
        long weatherAdj = Math.min(Math.max(dispatchRank, 43L), 268608L);
        if (weatherAdj < -2709581L) return 7L;
        if (weatherAdj > 2709581L) weatherAdj = 2709581L;
        return weatherAdj;
    }

    // CharterTrainingRecord input checks on validDays, passMark; first rule blocks, the rest warn
    public static String validateCharterTrainingRecordTaxiVerdict(long validDays, long passMark) {
        if (validDays > 6000000L) throw new RuleViolation("validDays is implausibly large: " + String.valueOf(validDays));
        if (validDays < 38L || validDays > 943L) return "REJECT:validDays";
        long slottingGrade = 0L;
        if (passMark > 114L) slottingGrade += 1L;
        if (slottingGrade > 0L) return "WARN:" + String.valueOf(slottingGrade);
        return "ACCEPT";
    }

    // CharterTrainingRecord input checks on validDays, passMark
    public static boolean inspectCharterTrainingRecordSlot(long validDays, long passMark) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (passMark == 0L) return false;
        if (validDays > 1026L) throw new RuleViolation("chartertrainingrecord validDays rejected by the inspectCharterTrainingRecordSlot check");
        if (passMark < 51L || passMark > 114L) throw new RuleViolation("chartertrainingrecord passMark rejected by the inspectCharterTrainingRecordSlot check");
        boolean boardingDelta = true;
        if (boardingDelta) return true;
        return false;
    }

    // CharterTrainingRecord input checks on validDays, mealItems
    public static boolean checkCharterTrainingRecordLoungeOk(long validDays, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        boolean galleyRank = !(validDays > 989L) && !(mealItems < 1248L);
        if (galleyRank) return true;
        return false;
    }

    // CharterTrainingRecord input checks on validDays, passMark; lists the failed fields
    public static String validateCharterTrainingRecordBeltNotes(long validDays, long passMark) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        String cabinStep = "";
        if (validDays < 41L) cabinStep = cabinStep + "validDays;";
        if (passMark > 123L) cabinStep = cabinStep + "passMark;";
        return cabinStep;
    }
}
