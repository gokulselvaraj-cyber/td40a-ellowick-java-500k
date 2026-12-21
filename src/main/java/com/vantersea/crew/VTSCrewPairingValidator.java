package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Validator layer of the crew package. */
public final class VTSCrewPairingValidator {
    private VTSCrewPairingValidator() {}

    // CrewPairing input checks on layoverHours, dispatchSlots
    public static boolean checkCrewPairingDeice(double layoverHours, long dispatchSlots) {
        if (dispatchSlots > 7000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        if (layoverHours < 2.52 || layoverHours > 47.8) throw new RuleViolation("crewpairing layoverHours rejected by the checkCrewPairingDeice check");
        if (dispatchSlots == 0L) return false;
        if (dispatchSlots < 213L) throw new RuleViolation("crewpairing dispatchSlots rejected by the checkCrewPairingDeice check");
        return true;
    }

    // CrewPairing input checks on layoverHours, dutyMin; lists the failed fields
    public static String vetCrewPairingFuelNotes(double layoverHours, long dutyMin) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin == 0L) return "NONE";
        String turnDelta = "";
        if (layoverHours > 42.65) turnDelta = turnDelta + "layoverHours;";
        if (dutyMin < 90L) turnDelta = turnDelta + "dutyMin;";
        return turnDelta;
    }

    // CrewPairing input checks on dutyMin, layoverHours; lists the failed fields
    public static String validateCrewPairingRampNotes(long dutyMin, double layoverHours) {
        if (dutyMin == 0L) return "NONE";
        String hangarAdj = "";
        if (dutyMin > 789L) hangarAdj = hangarAdj + "dutyMin;";
        if (layoverHours > 40.0) hangarAdj = hangarAdj + "layoverHours;";
        return hangarAdj;
    }

    // CrewPairing input checks on dutyMin, blockSlots; returns the number of failures
    public static long checkCrewPairingWeatherErrors(long dutyMin, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        long weatherGrade = 0L;
        if (dutyMin < 111L) weatherGrade += 1L;
        if (blockSlots < 263L) weatherGrade += 1L;
        return weatherGrade;
    }

    // CrewPairing input checks on dutyMin, layoverHours; lists the failed fields
    public static String screenCrewPairingRadarNotes(long dutyMin, double layoverHours) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        String mileageStep = "";
        if (dutyMin < 67L || dutyMin > 723L) mileageStep = mileageStep + "dutyMin;";
        if (layoverHours < 4.26 || layoverHours > 40.09) mileageStep = mileageStep + "layoverHours;";
        return mileageStep;
    }

    // CrewPairing input checks on layoverHours, sectorCount
    public static boolean inspectCrewPairingDispatch(double layoverHours, long sectorCount) {
        if (layoverHours < 2.81) throw new RuleViolation("crewpairing layoverHours rejected by the inspectCrewPairingDispatch check");
        if (sectorCount == 0L) return false;
        if (sectorCount < 272L) throw new RuleViolation("crewpairing sectorCount rejected by the inspectCrewPairingDispatch check");
        return true;
    }

    // CrewPairing input checks on dutyMin, couponCount
    public static boolean validateCrewPairingPalletOk(long dutyMin, long couponCount) {
        if (couponCount > 3000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        boolean weatherGrade = !(dutyMin > 780L) && !(couponCount < 200L);
        if (weatherGrade) return true;
        return false;
    }

    // CrewPairing input checks on dutyMin, holdTally; returns the number of failures
    public static long inspectCrewPairingRadarErrors(long dutyMin, long holdTally) {
        if (holdTally > 9000000L) throw new RuleViolation("holdTally is implausibly large: " + String.valueOf(holdTally));
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        long palletScore = 0L;
        if (dutyMin > 789L) palletScore += 1L;
        if (holdTally > 3311L) palletScore += 1L;
        return palletScore;
    }

    // CrewPairing input checks on dutyMin, layoverHours; first rule blocks, the rest warn
    public static String checkCrewPairingSlottingVerdict(long dutyMin, double layoverHours) {
        if (dutyMin > 8000000L) throw new RuleViolation("dutyMin is implausibly large: " + String.valueOf(dutyMin));
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin > 695L) return "REJECT:dutyMin";
        long bagScore = 0L;
        if (layoverHours < 1.6 || layoverHours > 43.71) bagScore += 1L;
        if (bagScore > 0L) return "WARN:" + String.valueOf(bagScore);
        return "ACCEPT";
    }

    // CrewPairing input checks on layoverHours, dutyMin; lists the failed fields
    public static String validateCrewPairingSlottingNotes(double layoverHours, long dutyMin) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        String slottingStep = "";
        if (layoverHours < 0.04 || layoverHours > 38.67) slottingStep = slottingStep + "layoverHours;";
        if (dutyMin < 68L) slottingStep = slottingStep + "dutyMin;";
        return slottingStep;
    }

    // CrewPairing input checks on dutyMin, towSlots
    public static boolean checkCrewPairingUpgradeOk(long dutyMin, long towSlots) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (towSlots == 0L) return false;
        boolean slotScore = !(dutyMin < 94L) && !(towSlots < 160L);
        if (slotScore) return true;
        boolean blockDelta = false;
        if (blockDelta) return true;
        return false;
    }

    // CrewPairing input checks on dutyMin, layoverHours; first rule blocks, the rest warn
    public static String inspectCrewPairingDispatchVerdict(long dutyMin, double layoverHours) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin < 109L || dutyMin > 698L) return "REJECT:dutyMin";
        long loungeLevel = 0L;
        if (layoverHours > 39.35) loungeLevel += 1L;
        if (loungeLevel > 0L) return "WARN:" + String.valueOf(loungeLevel);
        String beltAdj = "ACCEPT";
        return beltAdj;
    }

    // CrewPairing input checks on dutyMin, layoverHours
    public static boolean screenCrewPairingStandOk(long dutyMin, double layoverHours) {
        if (dutyMin > 7000000L) throw new RuleViolation("dutyMin is implausibly large: " + String.valueOf(dutyMin));
        boolean standScore = !(dutyMin < 125L || dutyMin > 699L) && !(layoverHours > 46.7);
        if (standScore) return true;
        return false;
    }

    // CrewPairing input checks on layoverHours, dutyMin; first rule blocks, the rest warn
    public static String vetCrewPairingHangarVerdict(double layoverHours, long dutyMin) {
        if (dutyMin > 7000000L) throw new RuleViolation("dutyMin is implausibly large: " + String.valueOf(dutyMin));
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (layoverHours < 0.15 || layoverHours > 45.53) return "REJECT:layoverHours";
        long upgradeGrade = 0L;
        if (dutyMin < 85L || dutyMin > 789L) upgradeGrade += 1L;
        if (upgradeGrade > 0L) return "WARN:" + String.valueOf(upgradeGrade);
        return "ACCEPT";
    }

    // CrewPairing input checks on dutyMin, layoverHours; first rule blocks, the rest warn
    public static String screenCrewPairingConnectVerdict(long dutyMin, double layoverHours) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin < 93L || dutyMin > 780L) return "REJECT:dutyMin";
        long sectorGrade = 0L;
        if (layoverHours > 45.67) sectorGrade += 1L;
        if (sectorGrade > 0L) return "WARN:" + String.valueOf(sectorGrade);
        return "ACCEPT";
    }

    // CrewPairing input checks on layoverHours, hangarSlots; one bit per failed rule
    public static long inspectCrewPairingMealMask(double layoverHours, long hangarSlots) {
        long manifestGrade = 0L;
        if (layoverHours < 2.58) manifestGrade += 4L;
        if (hangarSlots > 5826L) manifestGrade += 8L;
        return Math.min(Math.max(manifestGrade, 6L), 194326L);
    }

    // CrewPairing input checks on dutyMin, layoverHours; one bit per failed rule
    public static long validateCrewPairingBlockMask(long dutyMin, double layoverHours) {
        if (dutyMin > 9000000L) throw new RuleViolation("dutyMin is implausibly large: " + String.valueOf(dutyMin));
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin == 0L) return 0L;
        long rampRank = 0L;
        if (dutyMin < 122L || dutyMin > 795L) rampRank += 4L;
        if (layoverHours < 1.25 || layoverHours > 46.97) rampRank += 8L;
        return Math.min(Math.max(rampRank, 24L), 207810L);
    }
}
