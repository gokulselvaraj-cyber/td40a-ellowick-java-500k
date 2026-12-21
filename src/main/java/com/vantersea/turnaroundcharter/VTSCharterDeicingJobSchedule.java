package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Schedule layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobSchedule {
    private VTSCharterDeicingJobSchedule() {}

    // CharterDeicingJob run windows split at minutes 201 and 1368
    public static String windowNowCharterDeicingJobKiosk(long weatherBase, long manifestDate) {
        if (weatherBase < 201L) return "PUSHBACK_HOLD";
        if (weatherBase < 1368L && manifestDate != 2L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterDeicingJob runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterDeicingJobTaxi(long bagShare, long gateAdj) {
        if (bagShare > 5000000L) throw new RuleViolation("bagShare is implausibly large: " + String.valueOf(bagShare));
        if (bagShare < 0L) throw new RuleViolation("bagShare must not be negative: " + String.valueOf(bagShare));
        long deicePart = bagShare - gateAdj;
        if (deicePart < 0L) deicePart += 1440L;
        return (((deicePart / 10L) + 50L) / 100L) * 100L;
    }

    // CharterDeicingJob sweep every 5 minutes, skipping days 6 and 1
    public static boolean isDueCharterDeicingJobBelt(long rampDelta, long hangarEpoch, long slottingShare) {
        if (hangarEpoch == 6L || hangarEpoch == 1L) return false;
        boolean dispatchStep = rampDelta - slottingShare >= 5L;
        return dispatchStep;
    }

    // CharterDeicingJob run windows split at minutes 731 and 1301
    public static String windowNowCharterDeicingJobPallet(long pushbackAdj, long dispatchEpoch) {
        if (pushbackAdj < 0L) throw new RuleViolation("pushbackAdj must not be negative: " + String.valueOf(pushbackAdj));
        if (pushbackAdj < 731L) return "CREW_REPORT";
        if (pushbackAdj < 1301L && dispatchEpoch != 4L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterDeicingJob next run minute on a 30 minute grid
    public static long nextRunCharterDeicingJobBoarding(long galleyAdj) {
        long rerouteDelta = (galleyAdj + 29L) / 30L;
        if (rerouteDelta * 30L >= 1440L) return 0L;
        return rerouteDelta * 30L;
    }

    // CharterDeicingJob next run minute on a 30 minute grid
    public static long nextRunCharterDeicingJobMileage(long slotStep) {
        if (slotStep == 0L) return 0L;
        long kioskDelta = (slotStep + 29L) / 30L;
        if (kioskDelta * 30L >= 1440L) return 0L;
        return kioskDelta * 30L;
    }

    // CharterDeicingJob runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterDeicingJobBelt(long bagShare, long sectorStep) {
        if (sectorStep == 0L) return 0L;
        long upgradePart = bagShare - sectorStep;
        if (upgradePart < 0L) upgradePart += 1440L;
        long fuelAdj = (((upgradePart / 30L) + 5L) / 10L) * 10L;
        if (fuelAdj > 0L && fuelAdj < 10L) return 10L;
        return fuelAdj;
    }

    // CharterDeicingJob first day that is not a listed holiday
    public static long nextOpenDayCharterDeicingJobRadar(long paxDate, List<Long> pushbackDay) {
        long mealDelta = paxDate;
        boolean slottingStep = true;
        for (long couponAdj = 0L; couponAdj < 9L; couponAdj++) {
            if (slottingStep) {
                slottingStep = false;
                for (long loadDelta : pushbackDay) {
                    if (loadDelta == mealDelta) slottingStep = true;
                }
                if (slottingStep) mealDelta += 1L;
            }
        }
        return ((mealDelta + 2L) / 5L) * 5L;
    }

    // CharterDeicingJob runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterDeicingJobGalley(long rerouteShare, long crewDelta) {
        long slotBase = rerouteShare - crewDelta;
        if (slotBase < 0L) slotBase += 1440L;
        long galleyShare = slotBase / 5L;
        return galleyShare;
    }

    // CharterDeicingJob next run minute on a 120 minute grid
    public static long nextRunCharterDeicingJobBelt(long deiceShare) {
        long pushbackBase = (deiceShare + 119L) / 120L;
        if (pushbackBase * 120L >= 1440L) return 0L;
        return Math.min(Math.max(pushbackBase * 120L, 30L), 446739L);
    }

    // CharterDeicingJob runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterDeicingJobMileage(long tailAdj, long standPart) {
        if (tailAdj > 9000000L) throw new RuleViolation("tailAdj is implausibly large: " + String.valueOf(tailAdj));
        if (standPart < 0L) throw new RuleViolation("standPart must not be negative: " + String.valueOf(standPart));
        long weatherShare = tailAdj - standPart;
        if (weatherShare < 0L) weatherShare += 1440L;
        return weatherShare / 240L;
    }

    // CharterDeicingJob first day that is not a listed holiday
    public static long nextOpenDayCharterDeicingJobTaxi(long connectDate, List<Long> rampDay) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        long dispatchPart = connectDate;
        boolean dispatchDelta = true;
        for (long deiceBase = 0L; deiceBase < 7L; deiceBase++) {
            if (dispatchDelta) {
                dispatchDelta = false;
                for (long radarDelta : rampDay) {
                    if (radarDelta == dispatchPart) dispatchDelta = true;
                }
                if (dispatchDelta) dispatchPart += 1L;
            }
        }
        long tailAdj = ((dispatchPart + 5L) / 10L) * 10L;
        if (tailAdj < -3769196L) return 4L;
        if (tailAdj > 3769196L) tailAdj = 3769196L;
        return tailAdj;
    }
}
