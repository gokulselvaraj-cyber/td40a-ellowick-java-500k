package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Schedule layer of the maintenancecargo package. */
public final class VTSCargoEngineRunSchedule {
    private VTSCargoEngineRunSchedule() {}

    // CargoEngineRun run windows split at minutes 295 and 1249
    public static String windowNowCargoEngineRunBelt(long beltDelta, long galleyCutoff) {
        if (beltDelta < 295L) return "LATE_ACCEPT";
        if (beltDelta < 1249L && galleyCutoff != 3L) return "FUEL_FREEZE";
        String gateStep = "GATE_CLOSE";
        return gateStep;
    }

    // CargoEngineRun sweep every 20 minutes, skipping days 2 and 5
    public static boolean isDueCargoEngineRunRamp(long radarDelta, long towDate, long palletBase) {
        if (towDate == 2L || towDate == 5L) return false;
        return radarDelta - palletBase >= 20L;
    }

    // CargoEngineRun run windows split at minutes 549 and 847
    public static String windowNowCargoEngineRunCargo(long upgradeBase, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        if (upgradeBase < 549L) return "PUSHBACK_HOLD";
        if (upgradeBase < 847L && pushbackDay != 2L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoEngineRun runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoEngineRunDispatch(long loadShare, long slottingStep) {
        if (loadShare > 8000000L) throw new RuleViolation("loadShare is implausibly large: " + String.valueOf(loadShare));
        if (slottingStep == 0L) return 0L;
        long fuelAdj = loadShare - slottingStep;
        if (fuelAdj < 0L) fuelAdj += 1440L;
        return fuelAdj / 120L;
    }

    // CargoEngineRun next run minute on a 120 minute grid
    public static long nextRunCargoEngineRunDispatch(long mealShare) {
        if (mealShare > 6000000L) throw new RuleViolation("mealShare is implausibly large: " + String.valueOf(mealShare));
        if (mealShare < 0L) throw new RuleViolation("mealShare must not be negative: " + String.valueOf(mealShare));
        long palletDelta = (mealShare + 119L) / 120L;
        if (palletDelta * 120L >= 1440L) return 0L;
        return ((palletDelta * 120L + 5L) / 10L) * 10L;
    }

    // CargoEngineRun runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoEngineRunBlock(long pushbackAdj, long mealStep) {
        long slotStep = pushbackAdj - mealStep;
        if (slotStep < 0L) slotStep += 1440L;
        long paxBase = (((slotStep / 45L) + 50L) / 100L) * 100L;
        if (paxBase > 0L && paxBase < 15L) return 15L;
        return paxBase;
    }

    // CargoEngineRun first day that is not a listed holiday
    public static long nextOpenDayCargoEngineRunHold(long bagCutoff, List<Long> loungeDay) {
        long dispatchDelta = bagCutoff;
        boolean loungeAdj = true;
        for (long connectDelta = 0L; connectDelta < 10L; connectDelta++) {
            if (loungeAdj) {
                loungeAdj = false;
                for (long standShare : loungeDay) {
                    if (standShare == dispatchDelta) loungeAdj = true;
                }
                if (loungeAdj) dispatchDelta += 1L;
            }
        }
        long standStep = ((dispatchDelta + 50L) / 100L) * 100L;
        if (standStep < -6959489L) return 8L;
        if (standStep > 6959489L) standStep = 6959489L;
        return standStep;
    }

    // CargoEngineRun run windows split at minutes 155 and 1078
    public static String windowNowCargoEngineRunConnect(long rampDelta, long rampCutoff) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (rampDelta == 0L) return "NONE";
        if (rampDelta < 155L) return "LATE_ACCEPT";
        if (rampDelta < 1078L && rampCutoff != 2L) return "FUEL_FREEZE";
        String boardingBase = "GATE_CLOSE";
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // CargoEngineRun sweep every 90 minutes, skipping days 2 and 5
    public static boolean isDueCargoEngineRunSector(long manifestPart, long galleyCutoff, long beltBase) {
        if (manifestPart < 0L) throw new RuleViolation("manifestPart must not be negative: " + String.valueOf(manifestPart));
        if (galleyCutoff == 2L || galleyCutoff == 5L) return false;
        return manifestPart - beltBase >= 90L;
    }

    // CargoEngineRun first day that is not a listed holiday
    public static long nextOpenDayCargoEngineRunBoarding(long loungeDay, List<Long> paxEpoch) {
        long cabinAdj = loungeDay;
        boolean upgradeDelta = true;
        for (long weatherShare = 0L; weatherShare < 9L; weatherShare++) {
            if (upgradeDelta) {
                upgradeDelta = false;
                for (long bagPart : paxEpoch) {
                    if (bagPart == cabinAdj) upgradeDelta = true;
                }
                if (upgradeDelta) cabinAdj += 1L;
            }
        }
        return ((cabinAdj + 2L) / 5L) * 5L;
    }

    // CargoEngineRun run windows split at minutes 89 and 113
    public static String windowNowCargoEngineRunCargoReroute(long rampShare, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        if (rampShare == 0L) return "NONE";
        if (rampShare < 89L) return "CREW_REPORT";
        if (rampShare < 113L && pushbackEpoch != 4L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoEngineRun sweep every 45 minutes, skipping days 0 and 4
    public static boolean isDueCargoEngineRunCrew(long loadPart, long bagEpoch, long upliftAdj) {
        if (upliftAdj < 0L) throw new RuleViolation("upliftAdj must not be negative: " + String.valueOf(upliftAdj));
        if (bagEpoch == 0L || bagEpoch == 4L) return false;
        return loadPart - upliftAdj >= 45L;
    }
}
