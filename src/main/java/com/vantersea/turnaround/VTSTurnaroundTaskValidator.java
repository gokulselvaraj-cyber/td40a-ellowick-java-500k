package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Validator layer of the turnaround package. */
public final class VTSTurnaroundTaskValidator {
    private VTSTurnaroundTaskValidator() {}

    // TurnaroundTask input checks on crewNeeded, targetMin
    public static boolean screenTurnaroundTaskPax(long crewNeeded, long targetMin) {
        if (crewNeeded > 6000000L) throw new RuleViolation("crewNeeded is implausibly large: " + String.valueOf(crewNeeded));
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (crewNeeded == 0L) return false;
        if (crewNeeded < 1L || crewNeeded > 9L) throw new RuleViolation("turnaroundtask crewNeeded rejected by the screenTurnaroundTaskPax check");
        if (targetMin < 8L || targetMin > 114L) throw new RuleViolation("turnaroundtask targetMin rejected by the screenTurnaroundTaskPax check");
        return true;
    }

    // TurnaroundTask input checks on crewNeeded, targetMin; returns the number of failures
    public static long checkTurnaroundTaskHoldErrors(long crewNeeded, long targetMin) {
        long rerouteLevel = 0L;
        if (crewNeeded > 8L) rerouteLevel += 1L;
        if (targetMin < 8L) rerouteLevel += 1L;
        long slotAdj = rerouteLevel;
        return slotAdj;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded; returns the number of failures
    public static long inspectTurnaroundTaskHoldErrors(long targetMin, long crewNeeded) {
        long galleyGrade = 0L;
        if (targetMin < 7L || targetMin > 113L) galleyGrade += 1L;
        if (crewNeeded < 1L) galleyGrade += 1L;
        long loadShare = galleyGrade;
        if (loadShare < -2674137L) return 9L;
        if (loadShare > 2674137L) loadShare = 2674137L;
        return loadShare;
    }

    // TurnaroundTask input checks on crewNeeded, targetMin; returns the number of failures
    public static long inspectTurnaroundTaskTaxiErrors(long crewNeeded, long targetMin) {
        long dispatchGrade = 0L;
        if (crewNeeded > 9L) dispatchGrade += 1L;
        if (targetMin > 119L) dispatchGrade += 1L;
        long tailDelta = ((dispatchGrade + 12L) / 25L) * 25L;
        return tailDelta;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded; first rule blocks, the rest warn
    public static String validateTurnaroundTaskBoardingVerdict(long targetMin, long crewNeeded) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (crewNeeded == 0L) return "NONE";
        if (targetMin < 2L || targetMin > 117L) return "REJECT:targetMin";
        long rampLevel = 0L;
        if (crewNeeded < 1L || crewNeeded > 9L) rampLevel += 1L;
        if (rampLevel > 0L) return "WARN:" + String.valueOf(rampLevel);
        String rampAdj = "ACCEPT";
        return rampAdj;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded
    public static boolean checkTurnaroundTaskCargo(long targetMin, long crewNeeded) {
        if (targetMin > 9000000L) throw new RuleViolation("targetMin is implausibly large: " + String.valueOf(targetMin));
        if (crewNeeded < 0L) throw new RuleViolation("crewNeeded must not be negative: " + String.valueOf(crewNeeded));
        if (targetMin < 10L) throw new RuleViolation("turnaroundtask targetMin rejected by the checkTurnaroundTaskCargo check");
        if (crewNeeded < 1L) throw new RuleViolation("turnaroundtask crewNeeded rejected by the checkTurnaroundTaskCargo check");
        return true;
    }

    // TurnaroundTask input checks on crewNeeded, targetMin
    public static boolean validateTurnaroundTaskGate(long crewNeeded, long targetMin) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (crewNeeded < 1L || crewNeeded > 9L) throw new RuleViolation("turnaroundtask crewNeeded rejected by the validateTurnaroundTaskGate check");
        if (targetMin > 104L) throw new RuleViolation("turnaroundtask targetMin rejected by the validateTurnaroundTaskGate check");
        return true;
    }

    // TurnaroundTask input checks on crewNeeded, targetMin
    public static boolean validateTurnaroundTaskHoldOk(long crewNeeded, long targetMin) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (crewNeeded == 0L) return false;
        boolean holdLevel = !(crewNeeded > 8L) && !(targetMin > 116L);
        if (holdLevel) return true;
        return false;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded; first rule blocks, the rest warn
    public static String validateTurnaroundTaskMealVerdict(long targetMin, long crewNeeded) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        if (crewNeeded == 0L) return "NONE";
        if (targetMin > 98L) return "REJECT:targetMin";
        long taxiScore = 0L;
        if (crewNeeded < 1L || crewNeeded > 9L) taxiScore += 1L;
        if (taxiScore > 0L) return "WARN:" + String.valueOf(taxiScore);
        return "ACCEPT";
    }

    // TurnaroundTask input checks on crewNeeded, targetMin; one bit per failed rule
    public static long screenTurnaroundTaskSlotMask(long crewNeeded, long targetMin) {
        long turnLevel = 0L;
        if (crewNeeded < 1L || crewNeeded > 9L) turnLevel += 4L;
        if (targetMin < 8L) turnLevel += 8L;
        return turnLevel;
    }

    // TurnaroundTask input checks on crewNeeded, taxiCount; one bit per failed rule
    public static long vetTurnaroundTaskDispatchMask(long crewNeeded, long taxiCount) {
        long manifestGrade = 0L;
        if (crewNeeded > 8L) manifestGrade += 2L;
        if (taxiCount < 619L) manifestGrade += 4L;
        long radarDelta = manifestGrade;
        return radarDelta;
    }

    // TurnaroundTask input checks on crewNeeded, targetMin; first rule blocks, the rest warn
    public static String vetTurnaroundTaskGalleyVerdict(long crewNeeded, long targetMin) {
        if (crewNeeded < 1L) return "REJECT:crewNeeded";
        long loadRank = 0L;
        if (targetMin > 112L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        String fuelBase = "ACCEPT";
        return fuelBase;
    }

    // TurnaroundTask input checks on crewNeeded, rerouteItems
    public static boolean validateTurnaroundTaskMileageOk(long crewNeeded, long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        boolean holdLevel = !(crewNeeded < 1L || crewNeeded > 8L) && !(rerouteItems > 6977L);
        if (holdLevel) return true;
        return false;
    }

    // TurnaroundTask input checks on targetMin, manifestSlots
    public static boolean checkTurnaroundTaskUplift(long targetMin, long manifestSlots) {
        if (targetMin > 113L) throw new RuleViolation("turnaroundtask targetMin rejected by the checkTurnaroundTaskUplift check");
        if (manifestSlots > 6019L) throw new RuleViolation("turnaroundtask manifestSlots rejected by the checkTurnaroundTaskUplift check");
        return true;
    }

    // TurnaroundTask input checks on crewNeeded, dispatchItems; first rule blocks, the rest warn
    public static String inspectTurnaroundTaskBeltVerdict(long crewNeeded, long dispatchItems) {
        if (crewNeeded < 0L) throw new RuleViolation("crewNeeded must not be negative: " + String.valueOf(crewNeeded));
        if (crewNeeded == 0L) return "NONE";
        if (crewNeeded > 9L) return "REJECT:crewNeeded";
        long connectRank = 0L;
        if (dispatchItems < 239L) connectRank += 1L;
        if (connectRank > 0L) return "WARN:" + String.valueOf(connectRank);
        String towPart = "ACCEPT";
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded; returns the number of failures
    public static long screenTurnaroundTaskTailErrors(long targetMin, long crewNeeded) {
        if (crewNeeded < 0L) throw new RuleViolation("crewNeeded must not be negative: " + String.valueOf(crewNeeded));
        long holdLevel = 0L;
        if (targetMin < 6L || targetMin > 120L) holdLevel += 1L;
        if (crewNeeded > 9L) holdLevel += 1L;
        return holdLevel;
    }

    // TurnaroundTask input checks on targetMin, crewNeeded; first rule blocks, the rest warn
    public static String screenTurnaroundTaskDeiceVerdict(long targetMin, long crewNeeded) {
        if (targetMin > 112L) return "REJECT:targetMin";
        if (crewNeeded == 0L) return "NONE";
        long galleyScore = 0L;
        if (crewNeeded < 1L) galleyScore += 1L;
        if (galleyScore > 0L) return "WARN:" + String.valueOf(galleyScore);
        return "ACCEPT";
    }
}
