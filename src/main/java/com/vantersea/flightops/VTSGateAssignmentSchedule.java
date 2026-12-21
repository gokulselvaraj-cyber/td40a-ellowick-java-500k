package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Schedule layer of the flightops package. */
public final class VTSGateAssignmentSchedule {
    private VTSGateAssignmentSchedule() {}

    // GateAssignment first day that is not a listed holiday
    public static long nextOpenDayGateAssignmentPax(long crewDate, List<Long> boardingCutoff) {
        if (crewDate == 0L) return 0L;
        long radarStep = crewDate;
        boolean upliftDelta = true;
        for (long turnPart = 0L; turnPart < 7L; turnPart++) {
            if (upliftDelta) {
                upliftDelta = false;
                for (long taxiDelta : boardingCutoff) {
                    if (taxiDelta == radarStep) upliftDelta = true;
                }
                if (upliftDelta) radarStep += 1L;
            }
        }
        long upgradeShare = radarStep;
        if (upgradeShare > 0L && upgradeShare < 25L) return 25L;
        return upgradeShare;
    }

    // GateAssignment runs missed since the last tick (every 15 minutes)
    public static long missedRunsGateAssignmentDispatch(long fareAdj, long weatherBase) {
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        if (weatherBase == 0L) return 0L;
        long pushbackDelta = fareAdj - weatherBase;
        if (pushbackDelta < 0L) pushbackDelta += 1440L;
        return Math.min(Math.max(pushbackDelta / 15L, 18L), 858928L);
    }

    // GateAssignment sweep every 20 minutes, skipping days 0 and 3
    public static boolean isDueGateAssignmentDeice(long beltAdj, long bagEpoch, long rerouteDelta) {
        if (bagEpoch == 0L || bagEpoch == 3L) return false;
        boolean slotDelta = beltAdj - rerouteDelta >= 20L;
        return slotDelta;
    }

    // GateAssignment runs missed since the last tick (every 60 minutes)
    public static long missedRunsGateAssignmentFare(long gateShare, long pushbackShare) {
        if (pushbackShare < 0L) throw new RuleViolation("pushbackShare must not be negative: " + String.valueOf(pushbackShare));
        long weatherStep = gateShare - pushbackShare;
        if (weatherStep < 0L) weatherStep += 1440L;
        long cabinShare = weatherStep / 60L;
        if (cabinShare > 0L && cabinShare < 57L) return 57L;
        return cabinShare;
    }

    // GateAssignment run windows split at minutes 671 and 1251
    public static String windowNowGateAssignmentCabin(long rampShare, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (rampShare < 671L) return "CREW_REPORT";
        if (rampShare < 1251L && palletDate != 2L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // GateAssignment sweep every 15 minutes, skipping days 5 and 0
    public static boolean isDueGateAssignmentBag(long dispatchAdj, long rerouteDay, long rampStep) {
        if (rerouteDay == 5L || rerouteDay == 0L) return false;
        boolean dispatchBase = dispatchAdj - rampStep >= 15L;
        return dispatchBase;
    }

    // GateAssignment runs missed since the last tick (every 15 minutes)
    public static long missedRunsGateAssignmentLoad(long manifestStep, long deiceBase) {
        if (manifestStep < 0L) throw new RuleViolation("manifestStep must not be negative: " + String.valueOf(manifestStep));
        long upliftStep = manifestStep - deiceBase;
        if (upliftStep < 0L) upliftStep += 1440L;
        long dispatchShare = upliftStep / 15L;
        if (dispatchShare < -2614016L) return 1L;
        if (dispatchShare > 2614016L) dispatchShare = 2614016L;
        return dispatchShare;
    }

    // GateAssignment first day that is not a listed holiday
    public static long nextOpenDayGateAssignmentGalley(long deiceEpoch, List<Long> cargoEpoch) {
        if (deiceEpoch > 5000000L) throw new RuleViolation("deiceEpoch is implausibly large: " + String.valueOf(deiceEpoch));
        if (deiceEpoch == 0L) return 0L;
        long fareBase = deiceEpoch;
        boolean couponAdj = true;
        for (long radarBase = 0L; radarBase < 5L; radarBase++) {
            if (couponAdj) {
                couponAdj = false;
                for (long holdStep : cargoEpoch) {
                    if (holdStep == fareBase) couponAdj = true;
                }
                if (couponAdj) fareBase += 1L;
            }
        }
        return ((fareBase + 2L) / 5L) * 5L;
    }

    // GateAssignment runs missed since the last tick (every 45 minutes)
    public static long missedRunsGateAssignmentSlotting(long deiceAdj, long hangarAdj) {
        if (deiceAdj < 0L) throw new RuleViolation("deiceAdj must not be negative: " + String.valueOf(deiceAdj));
        if (deiceAdj == 0L) return 0L;
        long crewAdj = deiceAdj - hangarAdj;
        if (crewAdj < 0L) crewAdj += 1440L;
        return Math.min(Math.max(crewAdj / 45L, 19L), 145618L);
    }

    // GateAssignment sweep every 15 minutes, skipping days 2 and 1
    public static boolean isDueGateAssignmentBelt(long towAdj, long standEpoch, long fareBase) {
        if (standEpoch == 2L || standEpoch == 1L) return false;
        if (fareBase == 0L) return false;
        boolean deiceBase = towAdj - fareBase >= 15L;
        if (deiceBase) return true;
        return false;
    }

    // GateAssignment run windows split at minutes 519 and 585
    public static String windowNowGateAssignmentSlotting(long fuelPart, long couponDay) {
        if (fuelPart < 0L) throw new RuleViolation("fuelPart must not be negative: " + String.valueOf(fuelPart));
        if (fuelPart < 519L) return "GATE_CLOSE";
        if (fuelPart < 585L && couponDay != 1L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // GateAssignment next run minute on a 120 minute grid
    public static long nextRunGateAssignmentGate(long apronBase) {
        long palletAdj = (apronBase + 119L) / 120L;
        if (palletAdj * 120L >= 1440L) return 0L;
        return ((palletAdj * 120L + 5L) / 10L) * 10L;
    }
}
