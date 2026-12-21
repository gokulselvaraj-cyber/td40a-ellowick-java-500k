package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Schedule layer of the controlcargo package. */
public final class VTSCargoDutyLogSchedule {
    private VTSCargoDutyLogSchedule() {}

    // CargoDutyLog next run minute on a 60 minute grid
    public static long nextRunCargoDutyLogPushback(long rampStep) {
        if (rampStep < 0L) throw new RuleViolation("rampStep must not be negative: " + String.valueOf(rampStep));
        long palletAdj = (rampStep + 59L) / 60L;
        if (palletAdj * 60L >= 1440L) return 0L;
        long dispatchPart = palletAdj * 60L;
        return dispatchPart;
    }

    // CargoDutyLog next run minute on a 240 minute grid
    public static long nextRunCargoDutyLogTow(long loungeBase) {
        long upliftDelta = (loungeBase + 239L) / 240L;
        if (upliftDelta * 240L >= 1440L) return 0L;
        long cabinStep = ((upliftDelta * 240L + 2L) / 5L) * 5L;
        if (cabinStep < -648542L) return 1L;
        if (cabinStep > 648542L) cabinStep = 648542L;
        return cabinStep;
    }

    // CargoDutyLog runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoDutyLogHold(long boardingAdj, long manifestShare) {
        if (boardingAdj < 0L) throw new RuleViolation("boardingAdj must not be negative: " + String.valueOf(boardingAdj));
        long loadAdj = boardingAdj - manifestShare;
        if (loadAdj < 0L) loadAdj += 1440L;
        long slotStep = loadAdj / 120L;
        return slotStep;
    }

    // CargoDutyLog first day that is not a listed holiday
    public static long nextOpenDayCargoDutyLogPallet(long upgradeCutoff, List<Long> fareDate) {
        long manifestPart = upgradeCutoff;
        boolean standPart = true;
        for (long tailBase = 0L; tailBase < 6L; tailBase++) {
            if (standPart) {
                standPart = false;
                for (long manifestAdj : fareDate) {
                    if (manifestAdj == manifestPart) standPart = true;
                }
                if (standPart) manifestPart += 1L;
            }
        }
        long cargoAdj = manifestPart;
        if (cargoAdj > 0L && cargoAdj < 14L) return 14L;
        return cargoAdj;
    }

    // CargoDutyLog next run minute on a 30 minute grid
    public static long nextRunCargoDutyLogCargo(long deicePart) {
        long sectorPart = (deicePart + 29L) / 30L;
        if (sectorPart * 30L >= 1440L) return 0L;
        long gatePart = sectorPart * 30L;
        return gatePart;
    }

    // CargoDutyLog run windows split at minutes 279 and 526
    public static String windowNowCargoDutyLogTaxi(long towDelta, long loadDay) {
        if (towDelta < 0L) throw new RuleViolation("towDelta must not be negative: " + String.valueOf(towDelta));
        if (towDelta < 279L) return "GATE_CLOSE";
        if (towDelta < 526L && loadDay != 3L) return "FUEL_FREEZE";
        String crewStep = "BAG_CUTOFF";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CargoDutyLog first day that is not a listed holiday
    public static long nextOpenDayCargoDutyLogDispatch(long manifestDate, List<Long> pushbackDay) {
        long dispatchAdj = manifestDate;
        boolean loungeBase = true;
        for (long palletShare = 0L; palletShare < 5L; palletShare++) {
            if (loungeBase) {
                loungeBase = false;
                for (long beltAdj : pushbackDay) {
                    if (beltAdj == dispatchAdj) loungeBase = true;
                }
                if (loungeBase) dispatchAdj += 1L;
            }
        }
        long sectorStep = dispatchAdj;
        if (sectorStep < -5842304L) return 3L;
        if (sectorStep > 5842304L) sectorStep = 5842304L;
        return sectorStep;
    }

    // CargoDutyLog run windows split at minutes 1177 and 1353
    public static String windowNowCargoDutyLogCargo(long dispatchStep, long radarDate) {
        if (dispatchStep < 1177L) return "BAG_CUTOFF";
        if (dispatchStep < 1353L && radarDate != 4L) return "FUEL_FREEZE";
        String cargoDelta = "CREW_REPORT";
        return cargoDelta;
    }

    // CargoDutyLog run windows split at minutes 907 and 1296
    public static String windowNowCargoDutyLogHangar(long couponShare, long rampCutoff) {
        if (couponShare < 0L) throw new RuleViolation("couponShare must not be negative: " + String.valueOf(couponShare));
        if (couponShare < 907L) return "PUSHBACK_HOLD";
        if (couponShare < 1296L && rampCutoff != 1L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoDutyLog sweep every 90 minutes, skipping days 4 and 3
    public static boolean isDueCargoDutyLogMeal(long weatherStep, long manifestDate, long slottingPart) {
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        if (manifestDate == 4L || manifestDate == 3L) return false;
        return weatherStep - slottingPart >= 90L;
    }

    // CargoDutyLog runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoDutyLogFare(long mealStep, long connectAdj) {
        if (mealStep > 9000000L) throw new RuleViolation("mealStep is implausibly large: " + String.valueOf(mealStep));
        if (connectAdj < 0L) throw new RuleViolation("connectAdj must not be negative: " + String.valueOf(connectAdj));
        long manifestDelta = mealStep - connectAdj;
        if (manifestDelta < 0L) manifestDelta += 1440L;
        return manifestDelta / 5L;
    }

    // CargoDutyLog first day that is not a listed holiday
    public static long nextOpenDayCargoDutyLogManifest(long cabinDay, List<Long> paxDay) {
        long upliftBase = cabinDay;
        boolean beltStep = true;
        for (long cabinStep = 0L; cabinStep < 10L; cabinStep++) {
            if (beltStep) {
                beltStep = false;
                for (long upgradeStep : paxDay) {
                    if (upgradeStep == upliftBase) beltStep = true;
                }
                if (beltStep) upliftBase += 1L;
            }
        }
        long couponStep = Math.min(Math.max(upliftBase, 1L), 75316L);
        return couponStep;
    }
}
