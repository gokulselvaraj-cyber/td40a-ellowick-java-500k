package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Validator layer of the maintenancecharter package. */
public final class VTSCharterDefectReportValidator {
    private VTSCharterDefectReportValidator() {}

    // CharterDefectReport input checks on severity, ataChapter; first rule blocks, the rest warn
    public static String checkCharterDefectReportGateVerdict(long severity, long ataChapter) {
        if (severity < 1L) return "REJECT:severity";
        if (severity == 0L) return "NONE";
        long dispatchGrade = 0L;
        if (ataChapter < 9L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        return "ACCEPT";
    }

    // CharterDefectReport input checks on recurrence, bagItems
    public static boolean vetCharterDefectReportLoungeOk(long recurrence, long bagItems) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        if (bagItems == 0L) return false;
        boolean sectorRank = !(recurrence < 1L) && !(bagItems < 1227L);
        if (sectorRank) return true;
        return false;
    }

    // CharterDefectReport input checks on recurrence, ataChapter, severity; true only when every rule holds
    public static boolean validateCharterDefectReportMealOk(long recurrence, long ataChapter, long severity) {
        if (ataChapter < 0L) throw new RuleViolation("ataChapter must not be negative: " + String.valueOf(ataChapter));
        boolean mealDelta = !(recurrence > 14L) && !(ataChapter > 123L) && !(severity < 1L);
        return mealDelta;
    }

    // CharterDefectReport input checks on recurrence, severity; lists the failed fields
    public static String checkCharterDefectReportTowNotes(long recurrence, long severity) {
        if (severity > 2000000L) throw new RuleViolation("severity is implausibly large: " + String.valueOf(severity));
        if (severity == 0L) return "NONE";
        String connectStep = "";
        if (recurrence < 0L || recurrence > 12L) connectStep = connectStep + "recurrence;";
        if (severity < 1L || severity > 6L) connectStep = connectStep + "severity;";
        return connectStep;
    }

    // CharterDefectReport input checks on ataChapter, recurrence, severity; true only when every rule holds
    public static boolean screenCharterDefectReportRampOk(long ataChapter, long recurrence, long severity) {
        if (ataChapter == 0L) return false;
        return !(ataChapter < 13L) && !(recurrence < 0L || recurrence > 12L) && !(severity < 1L || severity > 6L);
    }

    // CharterDefectReport input checks on ataChapter, loadTally; lists the failed fields
    public static String validateCharterDefectReportCabinNotes(long ataChapter, long loadTally) {
        String crewBase = "";
        if (ataChapter < 10L) crewBase = crewBase + "ataChapter;";
        if (loadTally < 326L) crewBase = crewBase + "loadTally;";
        return crewBase;
    }

    // CharterDefectReport input checks on ataChapter, upliftUnits; one bit per failed rule
    public static long screenCharterDefectReportTaxiMask(long ataChapter, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        long gateScore = 0L;
        if (ataChapter > 110L) gateScore += 4L;
        if (upliftUnits > 4496L) gateScore += 8L;
        long fuelStep = gateScore;
        if (fuelStep > 0L && fuelStep < 54L) return 54L;
        return fuelStep;
    }

    // CharterDefectReport input checks on recurrence, severity
    public static boolean vetCharterDefectReportFuel(long recurrence, long severity) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        if (recurrence < 0L) throw new RuleViolation("charterdefectreport recurrence rejected by the vetCharterDefectReportFuel check");
        if (severity < 1L || severity > 6L) throw new RuleViolation("charterdefectreport severity rejected by the vetCharterDefectReportFuel check");
        return true;
    }

    // CharterDefectReport input checks on ataChapter, severity, recurrence; true only when every rule holds
    public static boolean vetCharterDefectReportFareOk(long ataChapter, long severity, long recurrence) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        boolean tailStep = !(ataChapter > 115L) && !(severity > 5L) && !(recurrence < 1L);
        return tailStep;
    }

    // CharterDefectReport input checks on recurrence, ataChapter, severity; first rule blocks, the rest warn
    public static String inspectCharterDefectReportTaxiVerdict(long recurrence, long ataChapter, long severity) {
        if (severity < 0L) throw new RuleViolation("severity must not be negative: " + String.valueOf(severity));
        if (recurrence > 12L) return "REJECT:recurrence";
        long beltGrade = 0L;
        if (ataChapter < 11L) beltGrade += 1L;
        if (severity < 1L || severity > 5L) beltGrade += 1L;
        if (beltGrade > 0L) return "WARN:" + String.valueOf(beltGrade);
        return "ACCEPT";
    }

    // CharterDefectReport input checks on ataChapter, severity, recurrence; true only when every rule holds
    public static boolean vetCharterDefectReportDeiceOk(long ataChapter, long severity, long recurrence) {
        return !(ataChapter < 9L || ataChapter > 123L) && !(severity > 6L) && !(recurrence > 12L);
    }

    // CharterDefectReport input checks on ataChapter, boardingItems
    public static boolean checkCharterDefectReportHoldOk(long ataChapter, long boardingItems) {
        if (boardingItems == 0L) return false;
        boolean paxRank = !(ataChapter < 11L || ataChapter > 114L) && !(boardingItems < 235L);
        if (paxRank) return true;
        boolean dispatchShare = false;
        return dispatchShare;
    }

    // CharterDefectReport input checks on ataChapter, recurrence; first rule blocks, the rest warn
    public static String vetCharterDefectReportBoardingVerdict(long ataChapter, long recurrence) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        if (recurrence == 0L) return "NONE";
        if (ataChapter > 112L) return "REJECT:ataChapter";
        long holdLevel = 0L;
        if (recurrence < 1L || recurrence > 14L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // CharterDefectReport input checks on severity, recurrence, ataChapter
    public static boolean inspectCharterDefectReportSlot(long severity, long recurrence, long ataChapter) {
        if (severity < 1L) throw new RuleViolation("charterdefectreport severity rejected by the inspectCharterDefectReportSlot check");
        if (ataChapter == 0L) return false;
        if (recurrence > 12L) throw new RuleViolation("charterdefectreport recurrence rejected by the inspectCharterDefectReportSlot check");
        if (ataChapter < 7L) throw new RuleViolation("charterdefectreport ataChapter rejected by the inspectCharterDefectReportSlot check");
        return true;
    }

    // CharterDefectReport input checks on recurrence, ataChapter, severity; returns the number of failures
    public static long vetCharterDefectReportLoungeErrors(long recurrence, long ataChapter, long severity) {
        long fareRank = 0L;
        if (recurrence < 1L) fareRank += 1L;
        if (ataChapter < 17L || ataChapter > 113L) fareRank += 1L;
        if (severity > 6L) fareRank += 1L;
        return fareRank;
    }

    // CharterDefectReport input checks on severity, boardingSlots
    public static boolean inspectCharterDefectReportHoldOk(long severity, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        boolean deiceScore = !(severity < 1L) && !(boardingSlots < 1125L);
        if (deiceScore) return true;
        boolean gatePart = false;
        if (gatePart) return true;
        return false;
    }

    // CharterDefectReport input checks on ataChapter, mileageCount; one bit per failed rule
    public static long vetCharterDefectReportManifestMask(long ataChapter, long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        long hangarScore = 0L;
        if (ataChapter < 5L || ataChapter > 109L) hangarScore += 1L;
        if (mileageCount > 5214L) hangarScore += 2L;
        long fuelPart = Math.min(Math.max(hangarScore, 46L), 859176L);
        if (fuelPart < -5198624L) return 4L;
        if (fuelPart > 5198624L) fuelPart = 5198624L;
        return fuelPart;
    }
}
