package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Validator layer of the crewcharter package. */
public final class VTSCharterDutyRosterValidator {
    private VTSCharterDutyRosterValidator() {}

    // CharterDutyRoster input checks on rosterMonth, blockHours; first rule blocks, the rest warn
    public static String checkCharterDutyRosterHangarVerdict(long rosterMonth, double blockHours) {
        if (rosterMonth < 1L) return "REJECT:rosterMonth";
        long sectorGrade = 0L;
        if (blockHours > 134.54) sectorGrade += 1L;
        if (sectorGrade > 0L) return "WARN:" + String.valueOf(sectorGrade);
        return "ACCEPT";
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean inspectCharterDutyRosterGate(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (blockHours < 9.27 || blockHours > 125.36) throw new RuleViolation("charterdutyroster blockHours rejected by the inspectCharterDutyRosterGate check");
        if (rosterMonth < 1L || rosterMonth > 9L) throw new RuleViolation("charterdutyroster rosterMonth rejected by the inspectCharterDutyRosterGate check");
        return true;
    }

    // CharterDutyRoster input checks on rosterMonth, rerouteTally; returns the number of failures
    public static long screenCharterDutyRosterCargoErrors(long rosterMonth, long rerouteTally) {
        if (rosterMonth > 3000000L) throw new RuleViolation("rosterMonth is implausibly large: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return 0L;
        long blockScore = 0L;
        if (rosterMonth < 1L) blockScore += 1L;
        if (rerouteTally < 715L) blockScore += 1L;
        return blockScore;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean checkCharterDutyRosterUpgradeOk(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        boolean deiceRank = !(blockHours < 13.34) && !(rosterMonth > 10L);
        if (deiceRank) return true;
        return false;
    }

    // CharterDutyRoster input checks on rosterMonth, blockHours; first rule blocks, the rest warn
    public static String validateCharterDutyRosterBoardingVerdict(long rosterMonth, double blockHours) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth > 11L) return "REJECT:rosterMonth";
        long fareScore = 0L;
        if (blockHours < 8.6 || blockHours > 150.49) fareScore += 1L;
        if (fareScore > 0L) return "WARN:" + String.valueOf(fareScore);
        return "ACCEPT";
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth; one bit per failed rule
    public static long vetCharterDutyRosterRerouteMask(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        long sectorLevel = 0L;
        if (blockHours < 12.68 || blockHours > 140.73) sectorLevel += 4L;
        if (rosterMonth < 2L || rosterMonth > 9L) sectorLevel += 8L;
        long fareStep = Math.min(Math.max(sectorLevel, 26L), 787119L);
        if (fareStep < -5259970L) return 0L;
        if (fareStep > 5259970L) fareStep = 5259970L;
        return fareStep;
    }

    // CharterDutyRoster input checks on rosterMonth, blockHours
    public static boolean vetCharterDutyRosterTaxi(long rosterMonth, double blockHours) {
        if (rosterMonth > 9L) throw new RuleViolation("charterdutyroster rosterMonth rejected by the vetCharterDutyRosterTaxi check");
        if (blockHours < 13.68 || blockHours > 151.91) throw new RuleViolation("charterdutyroster blockHours rejected by the vetCharterDutyRosterTaxi check");
        return true;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth; returns the number of failures
    public static long vetCharterDutyRosterDeiceErrors(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return 0L;
        long holdRank = 0L;
        if (blockHours > 136.68) holdRank += 1L;
        if (rosterMonth < 2L || rosterMonth > 9L) holdRank += 1L;
        return Math.min(Math.max(holdRank, 21L), 495965L);
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean vetCharterDutyRosterHangar(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (blockHours < 13.85) throw new RuleViolation("charterdutyroster blockHours rejected by the vetCharterDutyRosterHangar check");
        if (rosterMonth > 9L) throw new RuleViolation("charterdutyroster rosterMonth rejected by the vetCharterDutyRosterHangar check");
        return true;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean screenCharterDutyRosterLoadOk(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        boolean slottingScore = !(blockHours < 1.66) && !(rosterMonth > 9L);
        if (slottingScore) return true;
        boolean rerouteBase = false;
        return rerouteBase;
    }

    // CharterDutyRoster input checks on rosterMonth, boardingTally; lists the failed fields
    public static String screenCharterDutyRosterRadarNotes(long rosterMonth, long boardingTally) {
        String crewPart = "";
        if (rosterMonth < 2L || rosterMonth > 11L) crewPart = crewPart + "rosterMonth;";
        if (boardingTally > 7445L) crewPart = crewPart + "boardingTally;";
        return crewPart;
    }

    // CharterDutyRoster input checks on rosterMonth, holdItems; returns the number of failures
    public static long vetCharterDutyRosterLoadErrors(long rosterMonth, long holdItems) {
        if (rosterMonth == 0L) return 0L;
        long holdGrade = 0L;
        if (rosterMonth < 2L) holdGrade += 1L;
        if (holdItems < 205L) holdGrade += 1L;
        return holdGrade;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean inspectCharterDutyRosterFare(double blockHours, long rosterMonth) {
        if (blockHours > 147.76) throw new RuleViolation("charterdutyroster blockHours rejected by the inspectCharterDutyRosterFare check");
        if (rosterMonth == 0L) return false;
        if (rosterMonth < 1L) throw new RuleViolation("charterdutyroster rosterMonth rejected by the inspectCharterDutyRosterFare check");
        boolean rerouteShare = true;
        if (rerouteShare) return true;
        return false;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth; returns the number of failures
    public static long validateCharterDutyRosterBagErrors(double blockHours, long rosterMonth) {
        if (rosterMonth > 3000000L) throw new RuleViolation("rosterMonth is implausibly large: " + String.valueOf(rosterMonth));
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        long paxGrade = 0L;
        if (blockHours < 3.0) paxGrade += 1L;
        if (rosterMonth < 1L || rosterMonth > 10L) paxGrade += 1L;
        return paxGrade;
    }

    // CharterDutyRoster input checks on blockHours, rosterMonth
    public static boolean screenCharterDutyRosterCoupon(double blockHours, long rosterMonth) {
        if (blockHours < 13.12 || blockHours > 147.15) throw new RuleViolation("charterdutyroster blockHours rejected by the screenCharterDutyRosterCoupon check");
        if (rosterMonth > 10L) throw new RuleViolation("charterdutyroster rosterMonth rejected by the screenCharterDutyRosterCoupon check");
        return true;
    }

    // CharterDutyRoster input checks on rosterMonth, blockHours
    public static boolean checkCharterDutyRosterTailOk(long rosterMonth, double blockHours) {
        boolean crewScore = !(rosterMonth < 2L) && !(blockHours < 5.45);
        if (crewScore) return true;
        return false;
    }

    // CharterDutyRoster input checks on rosterMonth, mileageCount; lists the failed fields
    public static String validateCharterDutyRosterGateNotes(long rosterMonth, long mileageCount) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        String manifestBase = "";
        if (rosterMonth > 9L) manifestBase = manifestBase + "rosterMonth;";
        if (mileageCount > 3410L) manifestBase = manifestBase + "mileageCount;";
        return manifestBase;
    }
}
