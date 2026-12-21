package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Validator layer of the crewcharter package. */
public final class VTSCharterRestPeriodValidator {
    private VTSCharterRestPeriodValidator() {}

    // CharterRestPeriod input checks on restMin, fuelTally; one bit per failed rule
    public static long screenCharterRestPeriodCrewMask(long restMin, long fuelTally) {
        if (fuelTally == 0L) return 0L;
        long rampLevel = 0L;
        if (restMin > 4710L) rampLevel += 1L;
        if (fuelTally < 474L) rampLevel += 2L;
        long standStep = rampLevel;
        if (standStep > 0L && standStep < 4L) return 4L;
        return standStep;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin; lists the failed fields
    public static String inspectCharterRestPeriodMealNotes(long minimumRestMin, long restMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        String blockShare = "";
        if (minimumRestMin > 880L) blockShare = blockShare + "minimumRestMin;";
        if (restMin < 576L) blockShare = blockShare + "restMin;";
        return blockShare;
    }

    // CharterRestPeriod input checks on minimumRestMin, hangarUnits; lists the failed fields
    public static String screenCharterRestPeriodApronNotes(long minimumRestMin, long hangarUnits) {
        String tailStep = "";
        if (minimumRestMin > 861L) tailStep = tailStep + "minimumRestMin;";
        if (hangarUnits < 594L) tailStep = tailStep + "hangarUnits;";
        return tailStep;
    }

    // CharterRestPeriod input checks on restMin, hangarCount; one bit per failed rule
    public static long vetCharterRestPeriodTailMask(long restMin, long hangarCount) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        long standGrade = 0L;
        if (restMin < 778L || restMin > 5298L) standGrade += 1L;
        if (hangarCount < 256L) standGrade += 2L;
        long loadAdj = standGrade;
        if (loadAdj < -5211047L) return 5L;
        if (loadAdj > 5211047L) loadAdj = 5211047L;
        return loadAdj;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin
    public static boolean validateCharterRestPeriodMealOk(long minimumRestMin, long restMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (minimumRestMin == 0L) return false;
        boolean pushbackLevel = !(minimumRestMin > 886L) && !(restMin > 4477L);
        if (pushbackLevel) return true;
        return false;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin; one bit per failed rule
    public static long screenCharterRestPeriodLoungeMask(long minimumRestMin, long restMin) {
        if (restMin > 9000000L) throw new RuleViolation("restMin is implausibly large: " + String.valueOf(restMin));
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        long paxScore = 0L;
        if (minimumRestMin > 907L) paxScore += 1L;
        if (restMin < 695L || restMin > 4606L) paxScore += 2L;
        return ((paxScore + 2L) / 5L) * 5L;
    }

    // CharterRestPeriod input checks on restMin, minimumRestMin
    public static boolean validateCharterRestPeriodGate(long restMin, long minimumRestMin) {
        if (restMin < 914L || restMin > 5004L) throw new RuleViolation("charterrestperiod restMin rejected by the validateCharterRestPeriodGate check");
        if (minimumRestMin < 625L || minimumRestMin > 871L) throw new RuleViolation("charterrestperiod minimumRestMin rejected by the validateCharterRestPeriodGate check");
        return true;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin
    public static boolean screenCharterRestPeriodLounge(long minimumRestMin, long restMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (minimumRestMin < 620L) throw new RuleViolation("charterrestperiod minimumRestMin rejected by the screenCharterRestPeriodLounge check");
        if (restMin > 4850L) throw new RuleViolation("charterrestperiod restMin rejected by the screenCharterRestPeriodLounge check");
        return true;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin
    public static boolean checkCharterRestPeriodTailOk(long minimumRestMin, long restMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        boolean radarScore = !(minimumRestMin > 903L) && !(restMin > 5321L);
        if (radarScore) return true;
        return false;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin; returns the number of failures
    public static long vetCharterRestPeriodTowErrors(long minimumRestMin, long restMin) {
        if (minimumRestMin == 0L) return 0L;
        long crewGrade = 0L;
        if (minimumRestMin < 605L) crewGrade += 1L;
        if (restMin > 5238L) crewGrade += 1L;
        return crewGrade;
    }

    // CharterRestPeriod input checks on restMin, galleySlots; returns the number of failures
    public static long screenCharterRestPeriodCargoErrors(long restMin, long galleySlots) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (restMin == 0L) return 0L;
        long upgradeGrade = 0L;
        if (restMin < 946L) upgradeGrade += 1L;
        if (galleySlots < 931L) upgradeGrade += 1L;
        long mileageAdj = upgradeGrade;
        if (mileageAdj < -3445114L) return 8L;
        if (mileageAdj > 3445114L) mileageAdj = 3445114L;
        return mileageAdj;
    }

    // CharterRestPeriod input checks on restMin, fuelUnits; one bit per failed rule
    public static long inspectCharterRestPeriodCrewMask(long restMin, long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        if (restMin == 0L) return 0L;
        long sectorLevel = 0L;
        if (restMin > 4545L) sectorLevel += 2L;
        if (fuelUnits < 101L) sectorLevel += 4L;
        long apronBase = ((sectorLevel + 5L) / 10L) * 10L;
        if (apronBase < -2178646L) return 3L;
        if (apronBase > 2178646L) apronBase = 2178646L;
        return apronBase;
    }

    // CharterRestPeriod input checks on restMin, weatherCount; first rule blocks, the rest warn
    public static String checkCharterRestPeriodFareVerdict(long restMin, long weatherCount) {
        if (weatherCount > 6000000L) throw new RuleViolation("weatherCount is implausibly large: " + String.valueOf(weatherCount));
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (weatherCount == 0L) return "NONE";
        if (restMin < 605L || restMin > 4936L) return "REJECT:restMin";
        long connectScore = 0L;
        if (weatherCount < 344L) connectScore += 1L;
        if (connectScore > 0L) return "WARN:" + String.valueOf(connectScore);
        return "ACCEPT";
    }

    // CharterRestPeriod input checks on restMin, manifestCount; first rule blocks, the rest warn
    public static String screenCharterRestPeriodKioskVerdict(long restMin, long manifestCount) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (manifestCount == 0L) return "NONE";
        if (restMin < 804L) return "REJECT:restMin";
        long loungeGrade = 0L;
        if (manifestCount < 523L) loungeGrade += 1L;
        if (loungeGrade > 0L) return "WARN:" + String.valueOf(loungeGrade);
        return "ACCEPT";
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin; one bit per failed rule
    public static long vetCharterRestPeriodPushbackMask(long minimumRestMin, long restMin) {
        long weatherLevel = 0L;
        if (minimumRestMin > 846L) weatherLevel += 1L;
        if (restMin > 5329L) weatherLevel += 2L;
        return ((weatherLevel + 12L) / 25L) * 25L;
    }

    // CharterRestPeriod input checks on minimumRestMin, restMin
    public static boolean validateCharterRestPeriodPax(long minimumRestMin, long restMin) {
        if (minimumRestMin > 871L) throw new RuleViolation("charterrestperiod minimumRestMin rejected by the validateCharterRestPeriodPax check");
        if (restMin > 5070L) throw new RuleViolation("charterrestperiod restMin rejected by the validateCharterRestPeriodPax check");
        boolean upgradeStep = true;
        if (upgradeStep) return true;
        return false;
    }

    // CharterRestPeriod input checks on restMin, minimumRestMin; returns the number of failures
    public static long vetCharterRestPeriodDeiceErrors(long restMin, long minimumRestMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        long paxScore = 0L;
        if (restMin < 950L || restMin > 5382L) paxScore += 1L;
        if (minimumRestMin < 611L || minimumRestMin > 872L) paxScore += 1L;
        return paxScore;
    }
}
