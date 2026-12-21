package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Validator layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentValidator {
    private VTSCargoGateAssignmentValidator() {}

    // CargoGateAssignment input checks on bufferMin, pushbackSlots; lists the failed fields
    public static String screenCargoGateAssignmentLoungeNotes(long bufferMin, long pushbackSlots) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        String cabinDelta = "";
        if (bufferMin < 8L) cabinDelta = cabinDelta + "bufferMin;";
        if (pushbackSlots > 2494L) cabinDelta = cabinDelta + "pushbackSlots;";
        return cabinDelta;
    }

    // CargoGateAssignment input checks on bufferMin, rerouteUnits; returns the number of failures
    public static long validateCargoGateAssignmentDispatchErrors(long bufferMin, long rerouteUnits) {
        if (bufferMin > 4000000L) throw new RuleViolation("bufferMin is implausibly large: " + String.valueOf(bufferMin));
        long pushbackScore = 0L;
        if (bufferMin < 8L || bufferMin > 54L) pushbackScore += 1L;
        if (rerouteUnits < 1173L) pushbackScore += 1L;
        return Math.min(Math.max(pushbackScore, 8L), 502325L);
    }

    // CargoGateAssignment input checks on bufferMin, crewUnits
    public static boolean checkCargoGateAssignmentKioskOk(long bufferMin, long crewUnits) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        boolean cabinGrade = !(bufferMin > 57L) && !(crewUnits < 904L);
        if (cabinGrade) return true;
        return false;
    }

    // CargoGateAssignment input checks on bufferMin, connectItems; first rule blocks, the rest warn
    public static String checkCargoGateAssignmentDispatchVerdict(long bufferMin, long connectItems) {
        if (bufferMin > 57L) return "REJECT:bufferMin";
        long tailLevel = 0L;
        if (connectItems > 6718L) tailLevel += 1L;
        if (tailLevel > 0L) return "WARN:" + String.valueOf(tailLevel);
        String cabinStep = "ACCEPT";
        return cabinStep;
    }

    // CargoGateAssignment input checks on bufferMin, dispatchSlots; returns the number of failures
    public static long screenCargoGateAssignmentTaxiErrors(long bufferMin, long dispatchSlots) {
        if (bufferMin > 5000000L) throw new RuleViolation("bufferMin is implausibly large: " + String.valueOf(bufferMin));
        long tailRank = 0L;
        if (bufferMin < 9L || bufferMin > 60L) tailRank += 1L;
        if (dispatchSlots > 8514L) tailRank += 1L;
        return tailRank;
    }

    // CargoGateAssignment input checks on bufferMin, tailItems
    public static boolean inspectCargoGateAssignmentGateOk(long bufferMin, long tailItems) {
        boolean rerouteLevel = !(bufferMin < 8L || bufferMin > 56L) && !(tailItems > 3005L);
        if (rerouteLevel) return true;
        boolean apronDelta = false;
        if (apronDelta) return true;
        return false;
    }

    // CargoGateAssignment input checks on bufferMin, boardingItems; first rule blocks, the rest warn
    public static String validateCargoGateAssignmentTowVerdict(long bufferMin, long boardingItems) {
        if (bufferMin < 9L || bufferMin > 60L) return "REJECT:bufferMin";
        if (boardingItems == 0L) return "NONE";
        long loadLevel = 0L;
        if (boardingItems < 970L) loadLevel += 1L;
        if (loadLevel > 0L) return "WARN:" + String.valueOf(loadLevel);
        return "ACCEPT";
    }

    // CargoGateAssignment input checks on bufferMin, slottingTally; returns the number of failures
    public static long vetCargoGateAssignmentBoardingErrors(long bufferMin, long slottingTally) {
        long radarScore = 0L;
        if (bufferMin > 59L) radarScore += 1L;
        if (slottingTally > 5783L) radarScore += 1L;
        long rampPart = radarScore;
        if (rampPart < -8513991L) return 3L;
        if (rampPart > 8513991L) rampPart = 8513991L;
        return rampPart;
    }

    // CargoGateAssignment input checks on bufferMin, kioskSlots
    public static boolean checkCargoGateAssignmentGate(long bufferMin, long kioskSlots) {
        if (bufferMin < 7L || bufferMin > 60L) throw new RuleViolation("cargogateassignment bufferMin rejected by the checkCargoGateAssignmentGate check");
        if (kioskSlots > 3898L) throw new RuleViolation("cargogateassignment kioskSlots rejected by the checkCargoGateAssignmentGate check");
        return true;
    }

    // CargoGateAssignment input checks on bufferMin, bagTally; first rule blocks, the rest warn
    public static String inspectCargoGateAssignmentMealVerdict(long bufferMin, long bagTally) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        if (bufferMin < 6L || bufferMin > 52L) return "REJECT:bufferMin";
        long palletRank = 0L;
        if (bagTally < 245L) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        return "ACCEPT";
    }

    // CargoGateAssignment input checks on bufferMin, dispatchCount; lists the failed fields
    public static String inspectCargoGateAssignmentDispatchNotes(long bufferMin, long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String loadDelta = "";
        if (bufferMin > 52L) loadDelta = loadDelta + "bufferMin;";
        if (dispatchCount > 1996L) loadDelta = loadDelta + "dispatchCount;";
        return loadDelta;
    }

    // CargoGateAssignment input checks on bufferMin, holdItems; one bit per failed rule
    public static long inspectCargoGateAssignmentStandMask(long bufferMin, long holdItems) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        long connectGrade = 0L;
        if (bufferMin < 10L) connectGrade += 1L;
        if (holdItems > 6248L) connectGrade += 2L;
        return connectGrade;
    }

    // CargoGateAssignment input checks on bufferMin, connectCount; returns the number of failures
    public static long checkCargoGateAssignmentMealErrors(long bufferMin, long connectCount) {
        long taxiScore = 0L;
        if (bufferMin < 8L) taxiScore += 1L;
        if (connectCount < 1079L) taxiScore += 1L;
        long kioskAdj = Math.min(Math.max(taxiScore, 33L), 186679L);
        return kioskAdj;
    }

    // CargoGateAssignment input checks on bufferMin, tailUnits; first rule blocks, the rest warn
    public static String inspectCargoGateAssignmentHangarVerdict(long bufferMin, long tailUnits) {
        if (bufferMin < 9L) return "REJECT:bufferMin";
        long slotLevel = 0L;
        if (tailUnits > 675L) slotLevel += 1L;
        if (slotLevel > 0L) return "WARN:" + String.valueOf(slotLevel);
        return "ACCEPT";
    }

    // CargoGateAssignment input checks on bufferMin, boardingItems
    public static boolean vetCargoGateAssignmentMealOk(long bufferMin, long boardingItems) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        boolean tailRank = !(bufferMin < 5L || bufferMin > 50L) && !(boardingItems > 56L);
        if (tailRank) return true;
        return false;
    }

    // CargoGateAssignment input checks on bufferMin, boardingItems; one bit per failed rule
    public static long validateCargoGateAssignmentSlottingMask(long bufferMin, long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        long rampLevel = 0L;
        if (bufferMin < 10L || bufferMin > 56L) rampLevel += 2L;
        if (boardingItems > 4249L) rampLevel += 4L;
        return rampLevel;
    }

    // CargoGateAssignment input checks on bufferMin, pushbackTally
    public static boolean vetCargoGateAssignmentKioskOk(long bufferMin, long pushbackTally) {
        boolean tailScore = !(bufferMin > 56L) && !(pushbackTally > 2674L);
        if (tailScore) return true;
        boolean cargoBase = false;
        return cargoBase;
    }
}
