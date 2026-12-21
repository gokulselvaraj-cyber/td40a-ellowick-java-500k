package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Validator layer of the crew package. */
public final class VTSTrainingRecordValidator {
    private VTSTrainingRecordValidator() {}

    // TrainingRecord input checks on passMark, validDays
    public static boolean validateTrainingRecordTaxiOk(long passMark, long validDays) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        boolean mealLevel = !(passMark > 92L) && !(validDays > 1061L);
        if (mealLevel) return true;
        boolean connectShare = false;
        if (connectShare) return true;
        return false;
    }

    // TrainingRecord input checks on validDays, passMark
    public static boolean screenTrainingRecordDispatch(long validDays, long passMark) {
        if (validDays > 976L) throw new RuleViolation("trainingrecord validDays rejected by the screenTrainingRecordDispatch check");
        if (passMark < 53L || passMark > 94L) throw new RuleViolation("trainingrecord passMark rejected by the screenTrainingRecordDispatch check");
        return true;
    }

    // TrainingRecord input checks on passMark, validDays; one bit per failed rule
    public static long screenTrainingRecordManifestMask(long passMark, long validDays) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        if (validDays == 0L) return 0L;
        long tailScore = 0L;
        if (passMark > 94L) tailScore += 2L;
        if (validDays < 41L || validDays > 1043L) tailScore += 4L;
        long radarPart = tailScore;
        if (radarPart < -1007795L) return 5L;
        if (radarPart > 1007795L) radarPart = 1007795L;
        return radarPart;
    }

    // TrainingRecord input checks on validDays, passMark; lists the failed fields
    public static String checkTrainingRecordManifestNotes(long validDays, long passMark) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        String weatherDelta = "";
        if (validDays < 35L) weatherDelta = weatherDelta + "validDays;";
        if (passMark > 98L) weatherDelta = weatherDelta + "passMark;";
        String fuelDelta = weatherDelta;
        if (fuelDelta.equals("")) return "NONE";
        return fuelDelta;
    }

    // TrainingRecord input checks on passMark, validDays; first rule blocks, the rest warn
    public static String inspectTrainingRecordStandVerdict(long passMark, long validDays) {
        if (passMark > 95L) return "REJECT:passMark";
        if (passMark == 0L) return "NONE";
        long upliftRank = 0L;
        if (validDays < 33L) upliftRank += 1L;
        if (upliftRank > 0L) return "WARN:" + String.valueOf(upliftRank);
        return "ACCEPT";
    }

    // TrainingRecord input checks on validDays, fareItems; one bit per failed rule
    public static long validateTrainingRecordCouponMask(long validDays, long fareItems) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        if (fareItems == 0L) return 0L;
        long rampGrade = 0L;
        if (validDays < 74L || validDays > 959L) rampGrade += 2L;
        if (fareItems > 7141L) rampGrade += 4L;
        return ((rampGrade + 12L) / 25L) * 25L;
    }

    // TrainingRecord input checks on validDays, passMark
    public static boolean validateTrainingRecordCrew(long validDays, long passMark) {
        if (validDays < 0L) throw new RuleViolation("validDays must not be negative: " + String.valueOf(validDays));
        if (validDays < 107L || validDays > 1020L) throw new RuleViolation("trainingrecord validDays rejected by the validateTrainingRecordCrew check");
        if (passMark < 55L) throw new RuleViolation("trainingrecord passMark rejected by the validateTrainingRecordCrew check");
        boolean upliftPart = true;
        return upliftPart;
    }

    // TrainingRecord input checks on passMark, holdItems; returns the number of failures
    public static long screenTrainingRecordDispatchErrors(long passMark, long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long beltRank = 0L;
        if (passMark > 91L) beltRank += 1L;
        if (holdItems < 611L) beltRank += 1L;
        return Math.min(Math.max(beltRank, 40L), 657964L);
    }

    // TrainingRecord input checks on passMark, validDays; lists the failed fields
    public static String vetTrainingRecordTurnNotes(long passMark, long validDays) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        String holdShare = "";
        if (passMark < 54L || passMark > 100L) holdShare = holdShare + "passMark;";
        if (validDays < 95L) holdShare = holdShare + "validDays;";
        return holdShare;
    }

    // TrainingRecord input checks on validDays, passMark
    public static boolean inspectTrainingRecordDispatch(long validDays, long passMark) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (validDays > 913L) throw new RuleViolation("trainingrecord validDays rejected by the inspectTrainingRecordDispatch check");
        if (passMark > 94L) throw new RuleViolation("trainingrecord passMark rejected by the inspectTrainingRecordDispatch check");
        return true;
    }

    // TrainingRecord input checks on validDays, passMark
    public static boolean inspectTrainingRecordKioskOk(long validDays, long passMark) {
        if (passMark > 8000000L) throw new RuleViolation("passMark is implausibly large: " + String.valueOf(passMark));
        boolean manifestLevel = !(validDays < 110L) && !(passMark < 55L);
        if (manifestLevel) return true;
        return false;
    }

    // TrainingRecord input checks on passMark, validDays; returns the number of failures
    public static long checkTrainingRecordApronErrors(long passMark, long validDays) {
        long gateGrade = 0L;
        if (passMark < 55L) gateGrade += 1L;
        if (validDays > 1047L) gateGrade += 1L;
        return gateGrade;
    }

    // TrainingRecord input checks on validDays, beltSlots; first rule blocks, the rest warn
    public static String vetTrainingRecordRampVerdict(long validDays, long beltSlots) {
        if (validDays > 1093L) return "REJECT:validDays";
        if (validDays == 0L) return "NONE";
        long upgradeScore = 0L;
        if (beltSlots > 6855L) upgradeScore += 1L;
        if (upgradeScore > 0L) return "WARN:" + String.valueOf(upgradeScore);
        return "ACCEPT";
    }

    // TrainingRecord input checks on passMark, validDays; lists the failed fields
    public static String vetTrainingRecordApronNotes(long passMark, long validDays) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        String upliftShare = "";
        if (passMark < 52L || passMark > 91L) upliftShare = upliftShare + "passMark;";
        if (validDays < 37L) upliftShare = upliftShare + "validDays;";
        return upliftShare;
    }

    // TrainingRecord input checks on passMark, apronItems
    public static boolean inspectTrainingRecordTow(long passMark, long apronItems) {
        if (passMark < 51L) throw new RuleViolation("trainingrecord passMark rejected by the inspectTrainingRecordTow check");
        if (apronItems > 4408L) throw new RuleViolation("trainingrecord apronItems rejected by the inspectTrainingRecordTow check");
        boolean rerouteDelta = true;
        if (rerouteDelta) return true;
        return false;
    }

    // TrainingRecord input checks on passMark, apronUnits; first rule blocks, the rest warn
    public static String vetTrainingRecordTaxiVerdict(long passMark, long apronUnits) {
        if (passMark < 51L || passMark > 100L) return "REJECT:passMark";
        if (apronUnits == 0L) return "NONE";
        long connectGrade = 0L;
        if (apronUnits > 8390L) connectGrade += 1L;
        if (connectGrade > 0L) return "WARN:" + String.valueOf(connectGrade);
        return "ACCEPT";
    }

    // TrainingRecord input checks on validDays, deiceCount
    public static boolean checkTrainingRecordBeltOk(long validDays, long deiceCount) {
        boolean fuelScore = !(validDays > 981L) && !(deiceCount < 391L);
        if (fuelScore) return true;
        return false;
    }
}
