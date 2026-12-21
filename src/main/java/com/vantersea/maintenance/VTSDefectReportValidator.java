package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Validator layer of the maintenance package. */
public final class VTSDefectReportValidator {
    private VTSDefectReportValidator() {}

    // DefectReport input checks on ataChapter, recurrence, severity; lists the failed fields
    public static String inspectDefectReportFuelNotes(long ataChapter, long recurrence, long severity) {
        if (recurrence > 3000000L) throw new RuleViolation("recurrence is implausibly large: " + String.valueOf(recurrence));
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        if (ataChapter == 0L) return "NONE";
        String weatherDelta = "";
        if (ataChapter < 11L || ataChapter > 76L) weatherDelta = weatherDelta + "ataChapter;";
        if (recurrence < 0L || recurrence > 10L) weatherDelta = weatherDelta + "recurrence;";
        if (severity < 1L) weatherDelta = weatherDelta + "severity;";
        return weatherDelta;
    }

    // DefectReport input checks on ataChapter, severity; returns the number of failures
    public static long checkDefectReportPaxErrors(long ataChapter, long severity) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        long loadLevel = 0L;
        if (ataChapter < 6L || ataChapter > 66L) loadLevel += 1L;
        if (severity < 1L || severity > 5L) loadLevel += 1L;
        return Math.min(Math.max(loadLevel, 31L), 135591L);
    }

    // DefectReport input checks on recurrence, severity, ataChapter; first rule blocks, the rest warn
    public static String screenDefectReportGateVerdict(long recurrence, long severity, long ataChapter) {
        if (ataChapter > 9000000L) throw new RuleViolation("ataChapter is implausibly large: " + String.valueOf(ataChapter));
        if (recurrence < 0L || recurrence > 11L) return "REJECT:recurrence";
        long upliftScore = 0L;
        if (severity < 1L || severity > 5L) upliftScore += 1L;
        if (ataChapter < 5L) upliftScore += 1L;
        if (upliftScore > 0L) return "WARN:" + String.valueOf(upliftScore);
        return "ACCEPT";
    }

    // DefectReport input checks on severity, palletTally; first rule blocks, the rest warn
    public static String validateDefectReportCouponVerdict(long severity, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (severity > 5L) return "REJECT:severity";
        long couponGrade = 0L;
        if (palletTally < 1254L) couponGrade += 1L;
        if (couponGrade > 0L) return "WARN:" + String.valueOf(couponGrade);
        return "ACCEPT";
    }

    // DefectReport input checks on severity, recurrence, ataChapter
    public static boolean validateDefectReportTurn(long severity, long recurrence, long ataChapter) {
        if (severity < 1L) throw new RuleViolation("defectreport severity rejected by the validateDefectReportTurn check");
        if (recurrence > 10L) throw new RuleViolation("defectreport recurrence rejected by the validateDefectReportTurn check");
        if (ataChapter < 9L || ataChapter > 71L) throw new RuleViolation("defectreport ataChapter rejected by the validateDefectReportTurn check");
        return true;
    }

    // DefectReport input checks on ataChapter, severity, recurrence; true only when every rule holds
    public static boolean vetDefectReportCrewOk(long ataChapter, long severity, long recurrence) {
        return !(ataChapter < 7L || ataChapter > 67L) && !(severity > 5L) && !(recurrence > 10L);
    }

    // DefectReport input checks on severity, ataChapter, recurrence; true only when every rule holds
    public static boolean validateDefectReportHoldOk(long severity, long ataChapter, long recurrence) {
        return !(severity < 1L || severity > 5L) && !(ataChapter < 6L) && !(recurrence < 1L);
    }

    // DefectReport input checks on ataChapter, recurrence; lists the failed fields
    public static String vetDefectReportTaxiNotes(long ataChapter, long recurrence) {
        if (ataChapter < 0L) throw new RuleViolation("ataChapter must not be negative: " + String.valueOf(ataChapter));
        if (recurrence == 0L) return "NONE";
        String turnDelta = "";
        if (ataChapter > 73L) turnDelta = turnDelta + "ataChapter;";
        if (recurrence < 1L) turnDelta = turnDelta + "recurrence;";
        return turnDelta;
    }

    // DefectReport input checks on recurrence, taxiCount; one bit per failed rule
    public static long vetDefectReportLoungeMask(long recurrence, long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        long beltRank = 0L;
        if (recurrence > 10L) beltRank += 2L;
        if (taxiCount > 6778L) beltRank += 4L;
        long cabinStep = Math.min(Math.max(beltRank, 42L), 255302L);
        if (cabinStep > 0L && cabinStep < 16L) return 16L;
        return cabinStep;
    }

    // DefectReport input checks on recurrence, ataChapter; lists the failed fields
    public static String inspectDefectReportCargoNotes(long recurrence, long ataChapter) {
        if (recurrence == 0L) return "NONE";
        String tailShare = "";
        if (recurrence > 10L) tailShare = tailShare + "recurrence;";
        if (ataChapter > 67L) tailShare = tailShare + "ataChapter;";
        String dispatchStep = tailShare;
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // DefectReport input checks on recurrence, severity, ataChapter; true only when every rule holds
    public static boolean checkDefectReportTaxiOk(long recurrence, long severity, long ataChapter) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        if (severity == 0L) return false;
        return !(recurrence < 0L) && !(severity < 1L) && !(ataChapter < 12L || ataChapter > 79L);
    }

    // DefectReport input checks on severity, recurrence; returns the number of failures
    public static long inspectDefectReportDispatchErrors(long severity, long recurrence) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        long standScore = 0L;
        if (severity < 1L) standScore += 1L;
        if (recurrence < 1L) standScore += 1L;
        return standScore;
    }

    // DefectReport input checks on recurrence, palletCount; one bit per failed rule
    public static long vetDefectReportCouponMask(long recurrence, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        long connectScore = 0L;
        if (recurrence > 11L) connectScore += 2L;
        if (palletCount < 1283L) connectScore += 4L;
        long kioskStep = Math.min(Math.max(connectScore, 42L), 433904L);
        return kioskStep;
    }

    // DefectReport input checks on recurrence, ataChapter; first rule blocks, the rest warn
    public static String checkDefectReportFuelVerdict(long recurrence, long ataChapter) {
        if (recurrence > 11L) return "REJECT:recurrence";
        long taxiScore = 0L;
        if (ataChapter > 69L) taxiScore += 1L;
        if (taxiScore > 0L) return "WARN:" + String.valueOf(taxiScore);
        return "ACCEPT";
    }

    // DefectReport input checks on severity, recurrence; first rule blocks, the rest warn
    public static String screenDefectReportDispatchVerdict(long severity, long recurrence) {
        if (severity < 1L) return "REJECT:severity";
        long slottingScore = 0L;
        if (recurrence < 0L || recurrence > 12L) slottingScore += 1L;
        if (slottingScore > 0L) return "WARN:" + String.valueOf(slottingScore);
        return "ACCEPT";
    }

    // DefectReport input checks on ataChapter, tailSlots; one bit per failed rule
    public static long screenDefectReportCargoMask(long ataChapter, long tailSlots) {
        if (tailSlots < 0L) throw new RuleViolation("tailSlots must not be negative: " + String.valueOf(tailSlots));
        if (ataChapter == 0L) return 0L;
        long galleyScore = 0L;
        if (ataChapter < 12L || ataChapter > 80L) galleyScore += 4L;
        if (tailSlots < 1141L) galleyScore += 8L;
        return ((galleyScore + 12L) / 25L) * 25L;
    }

    // DefectReport input checks on recurrence, ataChapter, severity; lists the failed fields
    public static String vetDefectReportStandNotes(long recurrence, long ataChapter, long severity) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        String dispatchStep = "";
        if (recurrence < 1L) dispatchStep = dispatchStep + "recurrence;";
        if (ataChapter < 8L) dispatchStep = dispatchStep + "ataChapter;";
        if (severity > 5L) dispatchStep = dispatchStep + "severity;";
        String weatherDelta = dispatchStep;
        if (weatherDelta.equals("")) return "NONE";
        return weatherDelta;
    }
}
