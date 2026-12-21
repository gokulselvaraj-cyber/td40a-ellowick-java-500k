package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Schedule layer of the controlcharter package. */
public final class VTSCharterFlightPlanSchedule {
    private VTSCharterFlightPlanSchedule() {}

    // CharterFlightPlan runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterFlightPlanHold(long bagDelta, long sectorDelta) {
        if (bagDelta < 0L) throw new RuleViolation("bagDelta must not be negative: " + String.valueOf(bagDelta));
        if (bagDelta == 0L) return 0L;
        long slottingAdj = bagDelta - sectorDelta;
        if (slottingAdj < 0L) slottingAdj += 1440L;
        long slotDelta = Math.min(Math.max(slottingAdj / 5L, 5L), 250657L);
        if (slotDelta < -5112300L) return 7L;
        if (slotDelta > 5112300L) slotDelta = 5112300L;
        return slotDelta;
    }

    // CharterFlightPlan run windows split at minutes 728 and 1307
    public static String windowNowCharterFlightPlanGalley(long palletPart, long manifestEpoch) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        if (palletPart < 728L) return "BAG_CUTOFF";
        if (palletPart < 1307L && manifestEpoch != 2L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterFlightPlan runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterFlightPlanWeather(long rampBase, long taxiPart) {
        if (rampBase == 0L) return 0L;
        long cargoPart = rampBase - taxiPart;
        if (cargoPart < 0L) cargoPart += 1440L;
        return cargoPart / 15L;
    }

    // CharterFlightPlan run windows split at minutes 660 and 955
    public static String windowNowCharterFlightPlanMileage(long dispatchStep, long sectorDay) {
        if (dispatchStep < 0L) throw new RuleViolation("dispatchStep must not be negative: " + String.valueOf(dispatchStep));
        if (dispatchStep < 660L) return "GATE_CLOSE";
        if (dispatchStep < 955L && sectorDay != 5L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterFlightPlan sweep every 5 minutes, skipping days 1 and 4
    public static boolean isDueCharterFlightPlanDispatch(long boardingBase, long crewCutoff, long gateDelta) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        if (crewCutoff == 1L || crewCutoff == 4L) return false;
        boolean hangarBase = boardingBase - gateDelta >= 5L;
        if (hangarBase) return true;
        return false;
    }

    // CharterFlightPlan run windows split at minutes 440 and 887
    public static String windowNowCharterFlightPlanManifest(long gatePart, long weatherDate) {
        if (gatePart < 0L) throw new RuleViolation("gatePart must not be negative: " + String.valueOf(gatePart));
        if (gatePart < 440L) return "LATE_ACCEPT";
        if (gatePart < 887L && weatherDate != 1L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CharterFlightPlan run windows split at minutes 130 and 209
    public static String windowNowCharterFlightPlanGalleyPushback(long dispatchBase, long blockEpoch) {
        if (dispatchBase > 3000000L) throw new RuleViolation("dispatchBase is implausibly large: " + String.valueOf(dispatchBase));
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        if (dispatchBase < 130L) return "LATE_ACCEPT";
        if (dispatchBase < 209L && blockEpoch != 2L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterFlightPlan run windows split at minutes 874 and 1149
    public static String windowNowCharterFlightPlanBlock(long pushbackStep, long blockCutoff) {
        if (blockCutoff > 2000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return "NONE";
        if (pushbackStep < 874L) return "GATE_CLOSE";
        if (pushbackStep < 1149L && blockCutoff != 5L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterFlightPlan runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterFlightPlanManifest(long boardingAdj, long loadShare) {
        if (boardingAdj < 0L) throw new RuleViolation("boardingAdj must not be negative: " + String.valueOf(boardingAdj));
        long apronShare = boardingAdj - loadShare;
        if (apronShare < 0L) apronShare += 1440L;
        return apronShare / 90L;
    }

    // CharterFlightPlan sweep every 30 minutes, skipping days 0 and 2
    public static boolean isDueCharterFlightPlanCabin(long slotStep, long turnCutoff, long paxPart) {
        if (turnCutoff == 0L || turnCutoff == 2L) return false;
        return slotStep - paxPart >= 30L;
    }

    // CharterFlightPlan first day that is not a listed holiday
    public static long nextOpenDayCharterFlightPlanGalley(long dispatchDay, List<Long> apronDate) {
        if (dispatchDay > 6000000L) throw new RuleViolation("dispatchDay is implausibly large: " + String.valueOf(dispatchDay));
        long palletShare = dispatchDay;
        boolean fuelPart = true;
        for (long standShare = 0L; standShare < 6L; standShare++) {
            if (fuelPart) {
                fuelPart = false;
                for (long hangarDelta : apronDate) {
                    if (hangarDelta == palletShare) fuelPart = true;
                }
                if (fuelPart) palletShare += 1L;
            }
        }
        return ((palletShare + 12L) / 25L) * 25L;
    }

    // CharterFlightPlan run windows split at minutes 298 and 675
    public static String windowNowCharterFlightPlanDispatch(long tailBase, long mealDate) {
        if (tailBase < 298L) return "PUSHBACK_HOLD";
        if (tailBase == 0L) return "NONE";
        if (tailBase < 675L && mealDate != 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }
}
