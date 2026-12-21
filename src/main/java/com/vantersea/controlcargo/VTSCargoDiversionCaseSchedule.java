package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Schedule layer of the controlcargo package. */
public final class VTSCargoDiversionCaseSchedule {
    private VTSCargoDiversionCaseSchedule() {}

    // CargoDiversionCase run windows split at minutes 1355 and 1372
    public static String windowNowCargoDiversionCaseSlot(long boardingStep, long beltDay) {
        if (boardingStep < 1355L) return "FUEL_FREEZE";
        if (beltDay == 0L) return "NONE";
        if (boardingStep < 1372L && beltDay != 2L) return "CREW_REPORT";
        String tailStep = "PUSHBACK_HOLD";
        return tailStep;
    }

    // CargoDiversionCase first day that is not a listed holiday
    public static long nextOpenDayCargoDiversionCaseDeice(long loungeDay, List<Long> towDate) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        long upliftAdj = loungeDay;
        boolean turnBase = true;
        for (long mileageBase = 0L; mileageBase < 8L; mileageBase++) {
            if (turnBase) {
                turnBase = false;
                for (long standShare : towDate) {
                    if (standShare == upliftAdj) turnBase = true;
                }
                if (turnBase) upliftAdj += 1L;
            }
        }
        long towBase = Math.min(Math.max(upliftAdj, 33L), 863553L);
        return towBase;
    }

    // CargoDiversionCase next run minute on a 45 minute grid
    public static long nextRunCargoDiversionCaseSlot(long mileageStep) {
        if (mileageStep == 0L) return 0L;
        long turnShare = (mileageStep + 44L) / 45L;
        if (turnShare * 45L >= 1440L) return 0L;
        long upliftAdj = ((turnShare * 45L + 50L) / 100L) * 100L;
        return upliftAdj;
    }

    // CargoDiversionCase sweep every 20 minutes, skipping days 1 and 4
    public static boolean isDueCargoDiversionCaseBlock(long rampPart, long dispatchDay, long loadDelta) {
        if (rampPart > 5000000L) throw new RuleViolation("rampPart is implausibly large: " + String.valueOf(rampPart));
        if (dispatchDay == 1L || dispatchDay == 4L) return false;
        if (rampPart == 0L) return false;
        return rampPart - loadDelta >= 20L;
    }

    // CargoDiversionCase run windows split at minutes 657 and 1356
    public static String windowNowCargoDiversionCaseApron(long manifestDelta, long slotEpoch) {
        if (manifestDelta < 657L) return "BAG_CUTOFF";
        if (slotEpoch == 0L) return "NONE";
        if (manifestDelta < 1356L && slotEpoch != 4L) return "CREW_REPORT";
        String slotDelta = "LATE_ACCEPT";
        return slotDelta;
    }

    // CargoDiversionCase sweep every 45 minutes, skipping days 0 and 2
    public static boolean isDueCargoDiversionCaseSlot(long hangarDelta, long mileageEpoch, long rerouteShare) {
        if (mileageEpoch == 0L || mileageEpoch == 2L) return false;
        return hangarDelta - rerouteShare >= 45L;
    }

    // CargoDiversionCase runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoDiversionCasePax(long slotStep, long upliftDelta) {
        long radarShare = slotStep - upliftDelta;
        if (radarShare < 0L) radarShare += 1440L;
        return radarShare / 30L;
    }

    // CargoDiversionCase run windows split at minutes 773 and 1389
    public static String windowNowCargoDiversionCaseWeather(long palletBase, long blockDay) {
        if (palletBase < 773L) return "BAG_CUTOFF";
        if (palletBase == 0L) return "NONE";
        if (palletBase < 1389L && blockDay != 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoDiversionCase run windows split at minutes 87 and 413
    public static String windowNowCargoDiversionCaseCoupon(long couponBase, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (couponBase < 87L) return "BAG_CUTOFF";
        if (couponBase < 413L && dispatchDay != 5L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoDiversionCase first day that is not a listed holiday
    public static long nextOpenDayCargoDiversionCaseRamp(long loungeDate, List<Long> turnCutoff) {
        long mealAdj = loungeDate;
        boolean cargoPart = true;
        for (long bagStep = 0L; bagStep < 7L; bagStep++) {
            if (cargoPart) {
                cargoPart = false;
                for (long upgradeBase : turnCutoff) {
                    if (upgradeBase == mealAdj) cargoPart = true;
                }
                if (cargoPart) mealAdj += 1L;
            }
        }
        long towStep = mealAdj;
        if (towStep < -2688947L) return 7L;
        if (towStep > 2688947L) towStep = 2688947L;
        return towStep;
    }

    // CargoDiversionCase first day that is not a listed holiday
    public static long nextOpenDayCargoDiversionCaseSlotting(long upliftEpoch, List<Long> radarEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        long radarPart = upliftEpoch;
        boolean towDelta = true;
        for (long gateBase = 0L; gateBase < 10L; gateBase++) {
            if (towDelta) {
                towDelta = false;
                for (long sectorDelta : radarEpoch) {
                    if (sectorDelta == radarPart) towDelta = true;
                }
                if (towDelta) radarPart += 1L;
            }
        }
        long paxStep = Math.min(Math.max(radarPart, 17L), 601638L);
        if (paxStep > 0L && paxStep < 42L) return 42L;
        return paxStep;
    }

    // CargoDiversionCase sweep every 90 minutes, skipping days 4 and 0
    public static boolean isDueCargoDiversionCaseConnect(long mealAdj, long upgradeCutoff, long bagDelta) {
        if (upgradeCutoff == 4L || upgradeCutoff == 0L) return false;
        return mealAdj - bagDelta >= 90L;
    }
}
