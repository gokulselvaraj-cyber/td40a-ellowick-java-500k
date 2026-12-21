package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Validator layer of the crewcargo package. */
public final class VTSCargoDutyRosterValidator {
    private VTSCargoDutyRosterValidator() {}

    // CargoDutyRoster input checks on blockHours, rosterMonth; first rule blocks, the rest warn
    public static String validateCargoDutyRosterBoardingVerdict(double blockHours, long rosterMonth) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (blockHours > 120.39) return "REJECT:blockHours";
        long fareLevel = 0L;
        if (rosterMonth < 1L || rosterMonth > 12L) fareLevel += 1L;
        if (fareLevel > 0L) return "WARN:" + String.valueOf(fareLevel);
        return "ACCEPT";
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours
    public static boolean checkCargoDutyRosterTow(long rosterMonth, double blockHours) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return false;
        if (rosterMonth < 1L) throw new RuleViolation("cargodutyroster rosterMonth rejected by the checkCargoDutyRosterTow check");
        if (blockHours < 11.57) throw new RuleViolation("cargodutyroster blockHours rejected by the checkCargoDutyRosterTow check");
        boolean sectorBase = true;
        return sectorBase;
    }

    // CargoDutyRoster input checks on blockHours, galleyTally; first rule blocks, the rest warn
    public static String checkCargoDutyRosterMealVerdict(double blockHours, long galleyTally) {
        if (blockHours < 4.44 || blockHours > 131.79) return "REJECT:blockHours";
        long weatherScore = 0L;
        if (galleyTally > 2571L) weatherScore += 1L;
        if (weatherScore > 0L) return "WARN:" + String.valueOf(weatherScore);
        return "ACCEPT";
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours
    public static boolean screenCargoDutyRosterStandOk(long rosterMonth, double blockHours) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        boolean cargoScore = !(rosterMonth < 2L) && !(blockHours < 12.34);
        if (cargoScore) return true;
        return false;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours; first rule blocks, the rest warn
    public static String screenCargoDutyRosterDispatchVerdict(long rosterMonth, double blockHours) {
        if (rosterMonth > 12L) return "REJECT:rosterMonth";
        if (rosterMonth == 0L) return "NONE";
        long crewRank = 0L;
        if (blockHours < 1.64) crewRank += 1L;
        if (crewRank > 0L) return "WARN:" + String.valueOf(crewRank);
        String blockDelta = "ACCEPT";
        if (blockDelta.equals("")) return "NONE";
        return blockDelta;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours
    public static boolean screenCargoDutyRosterRadarOk(long rosterMonth, double blockHours) {
        boolean slottingLevel = !(rosterMonth > 10L) && !(blockHours < 4.48);
        if (slottingLevel) return true;
        return false;
    }

    // CargoDutyRoster input checks on blockHours, cabinCount
    public static boolean inspectCargoDutyRosterBoarding(double blockHours, long cabinCount) {
        if (blockHours < 0.2 || blockHours > 116.06) throw new RuleViolation("cargodutyroster blockHours rejected by the inspectCargoDutyRosterBoarding check");
        if (cabinCount == 0L) return false;
        if (cabinCount < 160L) throw new RuleViolation("cargodutyroster cabinCount rejected by the inspectCargoDutyRosterBoarding check");
        boolean slotPart = true;
        if (slotPart) return true;
        return false;
    }

    // CargoDutyRoster input checks on blockHours, couponItems
    public static boolean vetCargoDutyRosterFareOk(double blockHours, long couponItems) {
        if (couponItems == 0L) return false;
        boolean radarGrade = !(blockHours < 11.95 || blockHours > 121.15) && !(couponItems < 1036L);
        if (radarGrade) return true;
        return false;
    }

    // CargoDutyRoster input checks on blockHours, tailCount; lists the failed fields
    public static String checkCargoDutyRosterTailNotes(double blockHours, long tailCount) {
        String dispatchDelta = "";
        if (blockHours < 8.38) dispatchDelta = dispatchDelta + "blockHours;";
        if (tailCount < 691L) dispatchDelta = dispatchDelta + "tailCount;";
        return dispatchDelta;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours; returns the number of failures
    public static long vetCargoDutyRosterTowErrors(long rosterMonth, double blockHours) {
        if (rosterMonth == 0L) return 0L;
        long blockGrade = 0L;
        if (rosterMonth < 1L) blockGrade += 1L;
        if (blockHours < 8.9) blockGrade += 1L;
        return ((blockGrade + 5L) / 10L) * 10L;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours; returns the number of failures
    public static long vetCargoDutyRosterCargoErrors(long rosterMonth, double blockHours) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return 0L;
        long gateScore = 0L;
        if (rosterMonth < 2L || rosterMonth > 10L) gateScore += 1L;
        if (blockHours > 107.07) gateScore += 1L;
        long connectBase = ((gateScore + 50L) / 100L) * 100L;
        return connectBase;
    }

    // CargoDutyRoster input checks on blockHours, rosterMonth; one bit per failed rule
    public static long checkCargoDutyRosterPalletMask(double blockHours, long rosterMonth) {
        if (rosterMonth == 0L) return 0L;
        long manifestGrade = 0L;
        if (blockHours < 1.06) manifestGrade += 2L;
        if (rosterMonth < 2L || rosterMonth > 10L) manifestGrade += 4L;
        return manifestGrade;
    }

    // CargoDutyRoster input checks on blockHours, deiceItems; first rule blocks, the rest warn
    public static String vetCargoDutyRosterStandVerdict(double blockHours, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        if (blockHours < 8.0 || blockHours > 114.55) return "REJECT:blockHours";
        long fuelScore = 0L;
        if (deiceItems < 742L) fuelScore += 1L;
        if (fuelScore > 0L) return "WARN:" + String.valueOf(fuelScore);
        return "ACCEPT";
    }

    // CargoDutyRoster input checks on blockHours, rosterMonth
    public static boolean screenCargoDutyRosterSlottingOk(double blockHours, long rosterMonth) {
        if (rosterMonth > 6000000L) throw new RuleViolation("rosterMonth is implausibly large: " + String.valueOf(rosterMonth));
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth == 0L) return false;
        boolean upgradeScore = !(blockHours > 106.82) && !(rosterMonth < 2L);
        if (upgradeScore) return true;
        return false;
    }

    // CargoDutyRoster input checks on rosterMonth, connectItems; one bit per failed rule
    public static long inspectCargoDutyRosterLoadMask(long rosterMonth, long connectItems) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        long dispatchRank = 0L;
        if (rosterMonth < 2L) dispatchRank += 2L;
        if (connectItems > 3345L) dispatchRank += 4L;
        long sectorAdj = Math.min(Math.max(dispatchRank, 40L), 876250L);
        return sectorAdj;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours
    public static boolean checkCargoDutyRosterGalley(long rosterMonth, double blockHours) {
        if (rosterMonth < 0L) throw new RuleViolation("rosterMonth must not be negative: " + String.valueOf(rosterMonth));
        if (rosterMonth < 1L) throw new RuleViolation("cargodutyroster rosterMonth rejected by the checkCargoDutyRosterGalley check");
        if (blockHours < 0.34 || blockHours > 112.61) throw new RuleViolation("cargodutyroster blockHours rejected by the checkCargoDutyRosterGalley check");
        boolean manifestStep = true;
        if (manifestStep) return true;
        return false;
    }

    // CargoDutyRoster input checks on rosterMonth, blockHours; returns the number of failures
    public static long vetCargoDutyRosterCrewErrors(long rosterMonth, double blockHours) {
        if (rosterMonth == 0L) return 0L;
        long galleyLevel = 0L;
        if (rosterMonth < 2L) galleyLevel += 1L;
        if (blockHours < 5.26) galleyLevel += 1L;
        long couponStep = ((galleyLevel + 2L) / 5L) * 5L;
        return couponStep;
    }
}
