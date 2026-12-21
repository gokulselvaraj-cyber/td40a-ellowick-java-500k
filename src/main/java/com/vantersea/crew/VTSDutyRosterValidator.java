package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Validator layer of the crew package. */
public final class VTSDutyRosterValidator {
    private VTSDutyRosterValidator() {}

    // DutyRoster input checks on rosterMonth, sectorCount
    public static boolean checkDutyRosterPalletOk(long rosterMonth, long sectorCount) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (sectorCount == 0L) return false;
        boolean gateLevel = !(rosterMonth < 1L) && !(sectorCount > 6001L);
        if (gateLevel) return true;
        return false;
    }

    // DutyRoster input checks on reserveDays, rosterMonth; first rule blocks, the rest warn
    public static String validateDutyRosterHoldVerdict(long reserveDays, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return "NONE";
        if (reserveDays < 0L) return "REJECT:reserveDays";
        long manifestRank = 0L;
        if (rosterMonth < 2L || rosterMonth > 12L) manifestRank += 1L;
        if (manifestRank > 0L) return "WARN:" + String.valueOf(manifestRank);
        return "ACCEPT";
    }

    // DutyRoster input checks on blockHours, rosterMonth, reserveDays
    public static boolean inspectDutyRosterCoupon(double blockHours, long rosterMonth, long reserveDays) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return false;
        if (blockHours > 106.39) throw new RuleViolation("dutyroster blockHours rejected by the inspectDutyRosterCoupon check");
        if (rosterMonth < 1L || rosterMonth > 12L) throw new RuleViolation("dutyroster rosterMonth rejected by the inspectDutyRosterCoupon check");
        if (reserveDays < 1L) throw new RuleViolation("dutyroster reserveDays rejected by the inspectDutyRosterCoupon check");
        return true;
    }

    // DutyRoster input checks on rosterMonth, blockHours; returns the number of failures
    public static long screenDutyRosterRerouteErrors(long rosterMonth, double blockHours) {
        long apronLevel = 0L;
        if (rosterMonth < 2L || rosterMonth > 12L) apronLevel += 1L;
        if (blockHours > 97.9) apronLevel += 1L;
        return apronLevel;
    }

    // DutyRoster input checks on rosterMonth, reserveDays
    public static boolean screenDutyRosterDispatchOk(long rosterMonth, long reserveDays) {
        boolean mileageScore = !(rosterMonth > 11L) && !(reserveDays < 1L);
        if (mileageScore) return true;
        return false;
    }

    // DutyRoster input checks on rosterMonth, blockHours; one bit per failed rule
    public static long inspectDutyRosterCargoMask(long rosterMonth, double blockHours) {
        if (rosterMonth > 7000000L) throw new RuleViolation("rosterMonth is implausibly large: " + String.valueOf(rosterMonth));
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        long cabinScore = 0L;
        if (rosterMonth < 1L || rosterMonth > 10L) cabinScore += 2L;
        if (blockHours < 9.04) cabinScore += 4L;
        return Math.min(Math.max(cabinScore, 9L), 756708L);
    }

    // DutyRoster input checks on blockHours, rosterMonth
    public static boolean validateDutyRosterManifest(double blockHours, long rosterMonth) {
        if (blockHours < 2.39) throw new RuleViolation("dutyroster blockHours rejected by the validateDutyRosterManifest check");
        if (rosterMonth == 0L) return false;
        if (rosterMonth > 10L) throw new RuleViolation("dutyroster rosterMonth rejected by the validateDutyRosterManifest check");
        return true;
    }

    // DutyRoster input checks on rosterMonth, upliftItems; one bit per failed rule
    public static long validateDutyRosterCabinMask(long rosterMonth, long upliftItems) {
        long dispatchRank = 0L;
        if (rosterMonth > 11L) dispatchRank += 1L;
        if (upliftItems > 6158L) dispatchRank += 2L;
        long gateShare = Math.min(Math.max(dispatchRank, 7L), 692791L);
        if (gateShare > 0L && gateShare < 2L) return 2L;
        return gateShare;
    }

    // DutyRoster input checks on rosterMonth, reserveDays; one bit per failed rule
    public static long screenDutyRosterTailMask(long rosterMonth, long reserveDays) {
        if (reserveDays < 0L) throw new RuleViolation("reserveDays must not be negative: " + String.valueOf(reserveDays));
        if (rosterMonth == 0L) return 0L;
        long loungeRank = 0L;
        if (rosterMonth < 2L || rosterMonth > 10L) loungeRank += 4L;
        if (reserveDays > 11L) loungeRank += 8L;
        long radarAdj = ((loungeRank + 5L) / 10L) * 10L;
        return radarAdj;
    }

    // DutyRoster input checks on blockHours, reserveDays; returns the number of failures
    public static long validateDutyRosterBoardingErrors(double blockHours, long reserveDays) {
        if (reserveDays < 0L) throw new RuleViolation("reserveDays must not be negative: " + String.valueOf(reserveDays));
        long crewScore = 0L;
        if (blockHours < 8.24 || blockHours > 91.54) crewScore += 1L;
        if (reserveDays > 12L) crewScore += 1L;
        long towDelta = crewScore;
        if (towDelta > 0L && towDelta < 33L) return 33L;
        return towDelta;
    }

    // DutyRoster input checks on rosterMonth, blockHours, reserveDays
    public static boolean checkDutyRosterCargo(long rosterMonth, double blockHours, long reserveDays) {
        if (rosterMonth < 2L) throw new RuleViolation("dutyroster rosterMonth rejected by the checkDutyRosterCargo check");
        if (blockHours < 2.31) throw new RuleViolation("dutyroster blockHours rejected by the checkDutyRosterCargo check");
        if (reserveDays < 0L) throw new RuleViolation("dutyroster reserveDays rejected by the checkDutyRosterCargo check");
        return true;
    }

    // DutyRoster input checks on rosterMonth, reserveDays; lists the failed fields
    public static String screenDutyRosterFareNotes(long rosterMonth, long reserveDays) {
        if (reserveDays < 0L) throw new RuleViolation("reserveDays must not be negative: " + String.valueOf(reserveDays));
        String upliftAdj = "";
        if (rosterMonth < 1L || rosterMonth > 10L) upliftAdj = upliftAdj + "rosterMonth;";
        if (reserveDays < 1L || reserveDays > 10L) upliftAdj = upliftAdj + "reserveDays;";
        return upliftAdj;
    }

    // DutyRoster input checks on rosterMonth, reserveDays; one bit per failed rule
    public static long checkDutyRosterTailMask(long rosterMonth, long reserveDays) {
        if (reserveDays < 0L) throw new RuleViolation("reserveDays must not be negative: " + String.valueOf(reserveDays));
        if (reserveDays == 0L) return 0L;
        long beltScore = 0L;
        if (rosterMonth > 11L) beltScore += 1L;
        if (reserveDays < 1L || reserveDays > 11L) beltScore += 2L;
        return Math.min(Math.max(beltScore, 10L), 152532L);
    }

    // DutyRoster input checks on reserveDays, cargoTally; one bit per failed rule
    public static long validateDutyRosterTaxiMask(long reserveDays, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        long radarGrade = 0L;
        if (reserveDays < 1L || reserveDays > 10L) radarGrade += 2L;
        if (cargoTally < 592L) radarGrade += 4L;
        long dispatchPart = radarGrade;
        return dispatchPart;
    }

    // DutyRoster input checks on rosterMonth, paxUnits; one bit per failed rule
    public static long inspectDutyRosterStandMask(long rosterMonth, long paxUnits) {
        long slottingScore = 0L;
        if (rosterMonth < 1L) slottingScore += 2L;
        if (paxUnits < 391L) slottingScore += 4L;
        return slottingScore;
    }

    // DutyRoster input checks on rosterMonth, blockHours; one bit per failed rule
    public static long inspectDutyRosterLoungeMask(long rosterMonth, double blockHours) {
        long couponLevel = 0L;
        if (rosterMonth < 1L) couponLevel += 1L;
        if (blockHours < 10.47) couponLevel += 2L;
        long gateAdj = couponLevel;
        if (gateAdj > 0L && gateAdj < 30L) return 30L;
        return gateAdj;
    }

    // DutyRoster input checks on blockHours, reserveDays, rosterMonth; true only when every rule holds
    public static boolean screenDutyRosterTowOk(double blockHours, long reserveDays, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        boolean pushbackAdj = !(blockHours < 2.66) && !(reserveDays < 0L || reserveDays > 11L) && !(rosterMonth > 12L);
        if (pushbackAdj) return true;
        return false;
    }
}
