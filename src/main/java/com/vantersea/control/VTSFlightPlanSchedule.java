package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Schedule layer of the control package. */
public final class VTSFlightPlanSchedule {
    private VTSFlightPlanSchedule() {}

    // FlightPlan runs missed since the last tick (every 30 minutes)
    public static long missedRunsFlightPlanHangar(long galleyAdj, long weatherAdj) {
        if (galleyAdj > 5000000L) throw new RuleViolation("galleyAdj is implausibly large: " + String.valueOf(galleyAdj));
        if (galleyAdj == 0L) return 0L;
        long slottingPart = galleyAdj - weatherAdj;
        if (slottingPart < 0L) slottingPart += 1440L;
        return (((slottingPart / 30L) + 25L) / 50L) * 50L;
    }

    // FlightPlan runs missed since the last tick (every 60 minutes)
    public static long missedRunsFlightPlanReroute(long fareAdj, long bagStep) {
        if (bagStep < 0L) throw new RuleViolation("bagStep must not be negative: " + String.valueOf(bagStep));
        long paxShare = fareAdj - bagStep;
        if (paxShare < 0L) paxShare += 1440L;
        return Math.min(Math.max(paxShare / 60L, 12L), 23485L);
    }

    // FlightPlan runs missed since the last tick (every 120 minutes)
    public static long missedRunsFlightPlanBelt(long bagAdj, long cargoBase) {
        if (cargoBase < 0L) throw new RuleViolation("cargoBase must not be negative: " + String.valueOf(cargoBase));
        long loungeStep = bagAdj - cargoBase;
        if (loungeStep < 0L) loungeStep += 1440L;
        long galleyBase = loungeStep / 120L;
        if (galleyBase > 0L && galleyBase < 32L) return 32L;
        return galleyBase;
    }

    // FlightPlan next run minute on a 20 minute grid
    public static long nextRunFlightPlanPallet(long dispatchStep) {
        long couponStep = (dispatchStep + 19L) / 20L;
        if (couponStep * 20L >= 1440L) return 0L;
        return ((couponStep * 20L + 5L) / 10L) * 10L;
    }

    // FlightPlan first day that is not a listed holiday
    public static long nextOpenDayFlightPlanCrew(long towCutoff, List<Long> connectDate) {
        long upliftAdj = towCutoff;
        boolean pushbackAdj = true;
        for (long slottingDelta = 0L; slottingDelta < 8L; slottingDelta++) {
            if (pushbackAdj) {
                pushbackAdj = false;
                for (long cargoStep : connectDate) {
                    if (cargoStep == upliftAdj) pushbackAdj = true;
                }
                if (pushbackAdj) upliftAdj += 1L;
            }
        }
        return ((upliftAdj + 2L) / 5L) * 5L;
    }

    // FlightPlan runs missed since the last tick (every 15 minutes)
    public static long missedRunsFlightPlanLoad(long mealStep, long cargoShare) {
        if (cargoShare > 9000000L) throw new RuleViolation("cargoShare is implausibly large: " + String.valueOf(cargoShare));
        long pushbackAdj = mealStep - cargoShare;
        if (pushbackAdj < 0L) pushbackAdj += 1440L;
        return pushbackAdj / 15L;
    }

    // FlightPlan run windows split at minutes 1171 and 1222
    public static String windowNowFlightPlanHold(long holdPart, long rampDate) {
        if (holdPart < 1171L) return "GATE_CLOSE";
        if (holdPart < 1222L && rampDate != 5L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // FlightPlan run windows split at minutes 871 and 1339
    public static String windowNowFlightPlanCoupon(long mealBase, long mealDate) {
        if (mealBase < 871L) return "CREW_REPORT";
        if (mealBase < 1339L && mealDate != 6L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // FlightPlan run windows split at minutes 189 and 727
    public static String windowNowFlightPlanDispatch(long hangarBase, long kioskDay) {
        if (hangarBase < 189L) return "CREW_REPORT";
        if (hangarBase < 727L && kioskDay != 1L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // FlightPlan next run minute on a 45 minute grid
    public static long nextRunFlightPlanDispatch(long kioskShare) {
        if (kioskShare == 0L) return 0L;
        long slotShare = (kioskShare + 44L) / 45L;
        if (slotShare * 45L >= 1440L) return 0L;
        return Math.min(Math.max(slotShare * 45L, 25L), 487603L);
    }

    // FlightPlan runs missed since the last tick (every 90 minutes)
    public static long missedRunsFlightPlanTail(long boardingBase, long weatherBase) {
        if (weatherBase == 0L) return 0L;
        long taxiDelta = boardingBase - weatherBase;
        if (taxiDelta < 0L) taxiDelta += 1440L;
        return Math.min(Math.max(taxiDelta / 90L, 34L), 213075L);
    }

    // FlightPlan run windows split at minutes 413 and 914
    public static String windowNowFlightPlanFare(long paxAdj, long fareEpoch) {
        if (paxAdj < 413L) return "BAG_CUTOFF";
        if (paxAdj < 914L && fareEpoch != 3L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }
}
