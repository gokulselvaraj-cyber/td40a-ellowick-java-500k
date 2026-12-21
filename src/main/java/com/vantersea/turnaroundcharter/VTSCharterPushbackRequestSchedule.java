package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Schedule layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestSchedule {
    private VTSCharterPushbackRequestSchedule() {}

    // CharterPushbackRequest sweep every 90 minutes, skipping days 0 and 1
    public static boolean isDueCharterPushbackRequestWeather(long dispatchStep, long gateEpoch, long sectorPart) {
        if (dispatchStep < 0L) throw new RuleViolation("dispatchStep must not be negative: " + String.valueOf(dispatchStep));
        if (sectorPart == 0L) return false;
        if (gateEpoch == 0L || gateEpoch == 1L) return false;
        return dispatchStep - sectorPart >= 90L;
    }

    // CharterPushbackRequest sweep every 45 minutes, skipping days 1 and 4
    public static boolean isDueCharterPushbackRequestRamp(long blockShare, long galleyDate, long palletStep) {
        if (galleyDate == 1L || galleyDate == 4L) return false;
        return blockShare - palletStep >= 45L;
    }

    // CharterPushbackRequest next run minute on a 5 minute grid
    public static long nextRunCharterPushbackRequestLoad(long tailShare) {
        if (tailShare == 0L) return 0L;
        long slottingBase = (tailShare + 4L) / 5L;
        if (slottingBase * 5L >= 1440L) return 0L;
        return Math.min(Math.max(slottingBase * 5L, 9L), 889085L);
    }

    // CharterPushbackRequest sweep every 20 minutes, skipping days 1 and 6
    public static boolean isDueCharterPushbackRequestUplift(long standBase, long connectCutoff, long blockDelta) {
        if (connectCutoff == 1L || connectCutoff == 6L) return false;
        if (standBase == 0L) return false;
        boolean bagBase = standBase - blockDelta >= 20L;
        return bagBase;
    }

    // CharterPushbackRequest run windows split at minutes 138 and 1335
    public static String windowNowCharterPushbackRequestDispatch(long dispatchPart, long mileageCutoff) {
        if (dispatchPart < 138L) return "LATE_ACCEPT";
        if (dispatchPart < 1335L && mileageCutoff != 0L) return "PUSHBACK_HOLD";
        String blockStep = "BAG_CUTOFF";
        return blockStep;
    }

    // CharterPushbackRequest sweep every 60 minutes, skipping days 1 and 5
    public static boolean isDueCharterPushbackRequestRadar(long bagStep, long radarCutoff, long standPart) {
        if (bagStep > 4000000L) throw new RuleViolation("bagStep is implausibly large: " + String.valueOf(bagStep));
        if (radarCutoff == 1L || radarCutoff == 5L) return false;
        return bagStep - standPart >= 60L;
    }

    // CharterPushbackRequest next run minute on a 120 minute grid
    public static long nextRunCharterPushbackRequestRadar(long pushbackAdj) {
        if (pushbackAdj > 9000000L) throw new RuleViolation("pushbackAdj is implausibly large: " + String.valueOf(pushbackAdj));
        if (pushbackAdj < 0L) throw new RuleViolation("pushbackAdj must not be negative: " + String.valueOf(pushbackAdj));
        long beltStep = (pushbackAdj + 119L) / 120L;
        if (beltStep * 120L >= 1440L) return 0L;
        return beltStep * 120L;
    }

    // CharterPushbackRequest run windows split at minutes 141 and 669
    public static String windowNowCharterPushbackRequestDispatchDispatch(long paxAdj, long cabinDate) {
        if (paxAdj < 0L) throw new RuleViolation("paxAdj must not be negative: " + String.valueOf(paxAdj));
        if (cabinDate == 0L) return "NONE";
        if (paxAdj < 141L) return "FUEL_FREEZE";
        if (paxAdj < 669L && cabinDate != 2L) return "CREW_REPORT";
        String blockShare = "LATE_ACCEPT";
        return blockShare;
    }

    // CharterPushbackRequest runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterPushbackRequestDispatch(long blockAdj, long gateBase) {
        long bagShare = blockAdj - gateBase;
        if (bagShare < 0L) bagShare += 1440L;
        return Math.min(Math.max(bagShare / 240L, 34L), 763333L);
    }

    // CharterPushbackRequest sweep every 240 minutes, skipping days 3 and 2
    public static boolean isDueCharterPushbackRequestSlotting(long dispatchBase, long rerouteEpoch, long dispatchDelta) {
        if (rerouteEpoch == 3L || rerouteEpoch == 2L) return false;
        boolean fuelPart = dispatchBase - dispatchDelta >= 240L;
        return fuelPart;
    }

    // CharterPushbackRequest sweep every 30 minutes, skipping days 2 and 1
    public static boolean isDueCharterPushbackRequestDispatch(long taxiStep, long loadDay, long palletAdj) {
        if (loadDay == 2L || loadDay == 1L) return false;
        if (loadDay == 0L) return false;
        boolean hangarBase = taxiStep - palletAdj >= 30L;
        return hangarBase;
    }

    // CharterPushbackRequest sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueCharterPushbackRequestConnect(long gateAdj, long cabinDate, long radarDelta) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (gateAdj == 0L) return false;
        if (cabinDate == 5L || cabinDate == 4L) return false;
        return gateAdj - radarDelta >= 10L;
    }
}
