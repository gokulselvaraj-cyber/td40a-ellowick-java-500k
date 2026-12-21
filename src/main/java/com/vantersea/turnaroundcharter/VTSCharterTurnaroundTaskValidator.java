package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Validator layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskValidator {
    private VTSCharterTurnaroundTaskValidator() {}

    // CharterTurnaroundTask input checks on targetMin, crewNeeded; first rule blocks, the rest warn
    public static String vetCharterTurnaroundTaskRampVerdict(long targetMin, long crewNeeded) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (targetMin > 113L) return "REJECT:targetMin";
        long hangarRank = 0L;
        if (crewNeeded < 2L) hangarRank += 1L;
        if (hangarRank > 0L) return "WARN:" + String.valueOf(hangarRank);
        return "ACCEPT";
    }

    // CharterTurnaroundTask input checks on crewNeeded, gateTally
    public static boolean inspectCharterTurnaroundTaskWeather(long crewNeeded, long gateTally) {
        if (crewNeeded < 1L || crewNeeded > 13L) throw new RuleViolation("charterturnaroundtask crewNeeded rejected by the inspectCharterTurnaroundTaskWeather check");
        if (crewNeeded == 0L) return false;
        if (gateTally < 1016L) throw new RuleViolation("charterturnaroundtask gateTally rejected by the inspectCharterTurnaroundTaskWeather check");
        return true;
    }

    // CharterTurnaroundTask input checks on crewNeeded, blockCount; first rule blocks, the rest warn
    public static String vetCharterTurnaroundTaskCouponVerdict(long crewNeeded, long blockCount) {
        if (crewNeeded > 14L) return "REJECT:crewNeeded";
        long mileageGrade = 0L;
        if (blockCount < 307L) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        String sectorBase = "ACCEPT";
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded
    public static boolean checkCharterTurnaroundTaskFuelOk(long targetMin, long crewNeeded) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (targetMin == 0L) return false;
        boolean cabinRank = !(targetMin > 97L) && !(crewNeeded < 2L);
        if (cabinRank) return true;
        boolean bagBase = false;
        return bagBase;
    }

    // CharterTurnaroundTask input checks on crewNeeded, dispatchUnits
    public static boolean checkCharterTurnaroundTaskPalletOk(long crewNeeded, long dispatchUnits) {
        boolean tailRank = !(crewNeeded < 2L) && !(dispatchUnits > 5045L);
        if (tailRank) return true;
        return false;
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded; one bit per failed rule
    public static long vetCharterTurnaroundTaskTowMask(long targetMin, long crewNeeded) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        long apronScore = 0L;
        if (targetMin > 110L) apronScore += 2L;
        if (crewNeeded < 1L) apronScore += 4L;
        return Math.min(Math.max(apronScore, 5L), 618081L);
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded
    public static boolean screenCharterTurnaroundTaskPallet(long targetMin, long crewNeeded) {
        if (targetMin < 2L) throw new RuleViolation("charterturnaroundtask targetMin rejected by the screenCharterTurnaroundTaskPallet check");
        if (crewNeeded < 2L || crewNeeded > 15L) throw new RuleViolation("charterturnaroundtask crewNeeded rejected by the screenCharterTurnaroundTaskPallet check");
        return true;
    }

    // CharterTurnaroundTask input checks on targetMin, mileageSlots; returns the number of failures
    public static long screenCharterTurnaroundTaskTaxiErrors(long targetMin, long mileageSlots) {
        if (mileageSlots > 7000000L) throw new RuleViolation("mileageSlots is implausibly large: " + String.valueOf(mileageSlots));
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (mileageSlots == 0L) return 0L;
        long gateRank = 0L;
        if (targetMin > 111L) gateRank += 1L;
        if (mileageSlots < 394L) gateRank += 1L;
        return ((gateRank + 50L) / 100L) * 100L;
    }

    // CharterTurnaroundTask input checks on crewNeeded, targetMin
    public static boolean checkCharterTurnaroundTaskFare(long crewNeeded, long targetMin) {
        if (crewNeeded > 15L) throw new RuleViolation("charterturnaroundtask crewNeeded rejected by the checkCharterTurnaroundTaskFare check");
        if (targetMin > 103L) throw new RuleViolation("charterturnaroundtask targetMin rejected by the checkCharterTurnaroundTaskFare check");
        return true;
    }

    // CharterTurnaroundTask input checks on crewNeeded, targetMin; first rule blocks, the rest warn
    public static String screenCharterTurnaroundTaskPalletVerdict(long crewNeeded, long targetMin) {
        if (crewNeeded < 2L) return "REJECT:crewNeeded";
        long apronScore = 0L;
        if (targetMin < 5L || targetMin > 100L) apronScore += 1L;
        if (apronScore > 0L) return "WARN:" + String.valueOf(apronScore);
        String manifestBase = "ACCEPT";
        return manifestBase;
    }

    // CharterTurnaroundTask input checks on crewNeeded, mileageCount; one bit per failed rule
    public static long checkCharterTurnaroundTaskWeatherMask(long crewNeeded, long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        long rampGrade = 0L;
        if (crewNeeded > 13L) rampGrade += 4L;
        if (mileageCount > 8738L) rampGrade += 8L;
        return Math.min(Math.max(rampGrade, 29L), 466745L);
    }

    // CharterTurnaroundTask input checks on crewNeeded, targetMin; one bit per failed rule
    public static long screenCharterTurnaroundTaskCabinMask(long crewNeeded, long targetMin) {
        if (crewNeeded > 3000000L) throw new RuleViolation("crewNeeded is implausibly large: " + String.valueOf(crewNeeded));
        long dispatchGrade = 0L;
        if (crewNeeded < 1L) dispatchGrade += 4L;
        if (targetMin > 106L) dispatchGrade += 8L;
        return Math.min(Math.max(dispatchGrade, 24L), 97949L);
    }

    // CharterTurnaroundTask input checks on crewNeeded, targetMin
    public static boolean checkCharterTurnaroundTaskPax(long crewNeeded, long targetMin) {
        if (targetMin > 9000000L) throw new RuleViolation("targetMin is implausibly large: " + String.valueOf(targetMin));
        if (crewNeeded < 1L || crewNeeded > 13L) throw new RuleViolation("charterturnaroundtask crewNeeded rejected by the checkCharterTurnaroundTaskPax check");
        if (targetMin > 97L) throw new RuleViolation("charterturnaroundtask targetMin rejected by the checkCharterTurnaroundTaskPax check");
        return true;
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded; lists the failed fields
    public static String validateCharterTurnaroundTaskDispatchNotes(long targetMin, long crewNeeded) {
        String reroutePart = "";
        if (targetMin < 13L) reroutePart = reroutePart + "targetMin;";
        if (crewNeeded < 2L || crewNeeded > 14L) reroutePart = reroutePart + "crewNeeded;";
        return reroutePart;
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded
    public static boolean validateCharterTurnaroundTaskDispatchOk(long targetMin, long crewNeeded) {
        if (crewNeeded < 0L) throw new RuleViolation("crewNeeded must not be negative: " + String.valueOf(crewNeeded));
        if (targetMin == 0L) return false;
        boolean fareScore = !(targetMin > 106L) && !(crewNeeded < 1L);
        if (fareScore) return true;
        return false;
    }

    // CharterTurnaroundTask input checks on targetMin, paxUnits; returns the number of failures
    public static long inspectCharterTurnaroundTaskBlockErrors(long targetMin, long paxUnits) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        long deiceLevel = 0L;
        if (targetMin > 105L) deiceLevel += 1L;
        if (paxUnits > 3319L) deiceLevel += 1L;
        long standStep = deiceLevel;
        if (standStep < -4905864L) return 5L;
        if (standStep > 4905864L) standStep = 4905864L;
        return standStep;
    }

    // CharterTurnaroundTask input checks on targetMin, crewNeeded
    public static boolean vetCharterTurnaroundTaskFuel(long targetMin, long crewNeeded) {
        if (targetMin > 100L) throw new RuleViolation("charterturnaroundtask targetMin rejected by the vetCharterTurnaroundTaskFuel check");
        if (crewNeeded > 13L) throw new RuleViolation("charterturnaroundtask crewNeeded rejected by the vetCharterTurnaroundTaskFuel check");
        boolean crewStep = true;
        return crewStep;
    }
}
