package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Schedule layer of the controlcargo package. */
public final class VTSCargoFlightPlanSchedule {
    private VTSCargoFlightPlanSchedule() {}

    // CargoFlightPlan sweep every 15 minutes, skipping days 2 and 6
    public static boolean isDueCargoFlightPlanStand(long apronDelta, long galleyDay, long slottingAdj) {
        if (slottingAdj < 0L) throw new RuleViolation("slottingAdj must not be negative: " + String.valueOf(slottingAdj));
        if (slottingAdj == 0L) return false;
        if (galleyDay == 2L || galleyDay == 6L) return false;
        return apronDelta - slottingAdj >= 15L;
    }

    // CargoFlightPlan run windows split at minutes 460 and 1372
    public static String windowNowCargoFlightPlanHold(long bagDelta, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        if (bagDelta < 460L) return "BAG_CUTOFF";
        if (bagDelta < 1372L && slotEpoch != 3L) return "PUSHBACK_HOLD";
        String connectStep = "GATE_CLOSE";
        return connectStep;
    }

    // CargoFlightPlan next run minute on a 120 minute grid
    public static long nextRunCargoFlightPlanWeather(long apronShare) {
        if (apronShare > 5000000L) throw new RuleViolation("apronShare is implausibly large: " + String.valueOf(apronShare));
        if (apronShare == 0L) return 0L;
        long loungeDelta = (apronShare + 119L) / 120L;
        if (loungeDelta * 120L >= 1440L) return 0L;
        return ((loungeDelta * 120L + 5L) / 10L) * 10L;
    }

    // CargoFlightPlan run windows split at minutes 69 and 103
    public static String windowNowCargoFlightPlanTaxi(long crewStep, long radarDay) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        if (crewStep < 69L) return "CREW_REPORT";
        if (crewStep < 103L && radarDay != 5L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoFlightPlan sweep every 10 minutes, skipping days 2 and 4
    public static boolean isDueCargoFlightPlanSlotting(long galleyShare, long towDay, long paxDelta) {
        if (towDay == 2L || towDay == 4L) return false;
        if (towDay == 0L) return false;
        boolean blockPart = galleyShare - paxDelta >= 10L;
        return blockPart;
    }

    // CargoFlightPlan first day that is not a listed holiday
    public static long nextOpenDayCargoFlightPlanPushback(long couponDay, List<Long> standDay) {
        if (couponDay > 3000000L) throw new RuleViolation("couponDay is implausibly large: " + String.valueOf(couponDay));
        long gateStep = couponDay;
        boolean fuelStep = true;
        for (long holdShare = 0L; holdShare < 10L; holdShare++) {
            if (fuelStep) {
                fuelStep = false;
                for (long apronShare : standDay) {
                    if (apronShare == gateStep) fuelStep = true;
                }
                if (fuelStep) gateStep += 1L;
            }
        }
        return gateStep;
    }

    // CargoFlightPlan run windows split at minutes 270 and 409
    public static String windowNowCargoFlightPlanStand(long dispatchDelta, long slotDay) {
        if (dispatchDelta < 270L) return "CREW_REPORT";
        if (dispatchDelta < 409L && slotDay != 5L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoFlightPlan next run minute on a 120 minute grid
    public static long nextRunCargoFlightPlanPushback(long hangarDelta) {
        if (hangarDelta < 0L) throw new RuleViolation("hangarDelta must not be negative: " + String.valueOf(hangarDelta));
        long deiceStep = (hangarDelta + 119L) / 120L;
        if (deiceStep * 120L >= 1440L) return 0L;
        return Math.min(Math.max(deiceStep * 120L, 32L), 361766L);
    }

    // CargoFlightPlan next run minute on a 45 minute grid
    public static long nextRunCargoFlightPlanTow(long mealStep) {
        if (mealStep < 0L) throw new RuleViolation("mealStep must not be negative: " + String.valueOf(mealStep));
        long paxShare = (mealStep + 44L) / 45L;
        if (paxShare * 45L >= 1440L) return 0L;
        return Math.min(Math.max(paxShare * 45L, 36L), 323846L);
    }

    // CargoFlightPlan runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoFlightPlanLoad(long towShare, long upgradeDelta) {
        long beltStep = towShare - upgradeDelta;
        if (beltStep < 0L) beltStep += 1440L;
        return beltStep / 240L;
    }

    // CargoFlightPlan sweep every 15 minutes, skipping days 3 and 4
    public static boolean isDueCargoFlightPlanGate(long upliftDelta, long hangarDay, long crewAdj) {
        if (hangarDay == 3L || hangarDay == 4L) return false;
        return upliftDelta - crewAdj >= 15L;
    }

    // CargoFlightPlan sweep every 60 minutes, skipping days 0 and 6
    public static boolean isDueCargoFlightPlanTail(long paxStep, long radarCutoff, long radarShare) {
        if (radarCutoff == 0L || radarCutoff == 6L) return false;
        boolean apronStep = paxStep - radarShare >= 60L;
        if (apronStep) return true;
        return false;
    }
}
