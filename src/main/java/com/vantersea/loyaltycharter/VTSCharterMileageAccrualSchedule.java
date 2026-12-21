package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Schedule layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualSchedule {
    private VTSCharterMileageAccrualSchedule() {}

    // CharterMileageAccrual runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterMileageAccrualHangar(long loadPart, long couponPart) {
        long apronBase = loadPart - couponPart;
        if (apronBase < 0L) apronBase += 1440L;
        return (((apronBase / 5L) + 50L) / 100L) * 100L;
    }

    // CharterMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCharterMileageAccrualManifest(long fareCutoff, List<Long> taxiCutoff) {
        long mileageBase = fareCutoff;
        boolean fareAdj = true;
        for (long radarDelta = 0L; radarDelta < 5L; radarDelta++) {
            if (fareAdj) {
                fareAdj = false;
                for (long cargoAdj : taxiCutoff) {
                    if (cargoAdj == mileageBase) fareAdj = true;
                }
                if (fareAdj) mileageBase += 1L;
            }
        }
        return ((mileageBase + 2L) / 5L) * 5L;
    }

    // CharterMileageAccrual next run minute on a 10 minute grid
    public static long nextRunCharterMileageAccrualTow(long loungeBase) {
        long mealStep = (loungeBase + 9L) / 10L;
        if (mealStep * 10L >= 1440L) return 0L;
        return Math.min(Math.max(mealStep * 10L, 37L), 620992L);
    }

    // CharterMileageAccrual next run minute on a 30 minute grid
    public static long nextRunCharterMileageAccrualTurn(long paxPart) {
        if (paxPart == 0L) return 0L;
        long tailPart = (paxPart + 29L) / 30L;
        if (tailPart * 30L >= 1440L) return 0L;
        long sectorPart = ((tailPart * 30L + 25L) / 50L) * 50L;
        if (sectorPart < -1666005L) return 6L;
        if (sectorPart > 1666005L) sectorPart = 1666005L;
        return sectorPart;
    }

    // CharterMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCharterMileageAccrualBelt(long holdCutoff, List<Long> turnCutoff) {
        if (holdCutoff > 8000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        long farePart = holdCutoff;
        boolean galleyDelta = true;
        for (long weatherShare = 0L; weatherShare < 6L; weatherShare++) {
            if (galleyDelta) {
                galleyDelta = false;
                for (long cargoShare : turnCutoff) {
                    if (cargoShare == farePart) galleyDelta = true;
                }
                if (galleyDelta) farePart += 1L;
            }
        }
        return farePart;
    }

    // CharterMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCharterMileageAccrualCabin(long hangarCutoff, List<Long> kioskDay) {
        if (hangarCutoff < 0L) throw new RuleViolation("hangarCutoff must not be negative: " + String.valueOf(hangarCutoff));
        long dispatchStep = hangarCutoff;
        boolean tailPart = true;
        for (long holdDelta = 0L; holdDelta < 5L; holdDelta++) {
            if (tailPart) {
                tailPart = false;
                for (long crewStep : kioskDay) {
                    if (crewStep == dispatchStep) tailPart = true;
                }
                if (tailPart) dispatchStep += 1L;
            }
        }
        long slottingAdj = ((dispatchStep + 2L) / 5L) * 5L;
        if (slottingAdj > 0L && slottingAdj < 48L) return 48L;
        return slottingAdj;
    }

    // CharterMileageAccrual sweep every 90 minutes, skipping days 3 and 4
    public static boolean isDueCharterMileageAccrualPax(long taxiBase, long upliftDate, long towBase) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (upliftDate == 3L || upliftDate == 4L) return false;
        boolean pushbackAdj = taxiBase - towBase >= 90L;
        if (pushbackAdj) return true;
        return false;
    }

    // CharterMileageAccrual next run minute on a 10 minute grid
    public static long nextRunCharterMileageAccrualPushback(long manifestPart) {
        if (manifestPart < 0L) throw new RuleViolation("manifestPart must not be negative: " + String.valueOf(manifestPart));
        long rampShare = (manifestPart + 9L) / 10L;
        if (rampShare * 10L >= 1440L) return 0L;
        return rampShare * 10L;
    }

    // CharterMileageAccrual sweep every 120 minutes, skipping days 2 and 6
    public static boolean isDueCharterMileageAccrualTail(long radarShare, long pushbackEpoch, long upliftStep) {
        if (pushbackEpoch == 2L || pushbackEpoch == 6L) return false;
        return radarShare - upliftStep >= 120L;
    }

    // CharterMileageAccrual runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterMileageAccrualHold(long fuelBase, long tailShare) {
        if (tailShare > 2000000L) throw new RuleViolation("tailShare is implausibly large: " + String.valueOf(tailShare));
        long mealBase = fuelBase - tailShare;
        if (mealBase < 0L) mealBase += 1440L;
        return mealBase / 45L;
    }

    // CharterMileageAccrual next run minute on a 20 minute grid
    public static long nextRunCharterMileageAccrualTurnBag(long crewPart) {
        if (crewPart > 8000000L) throw new RuleViolation("crewPart is implausibly large: " + String.valueOf(crewPart));
        long pushbackStep = (crewPart + 19L) / 20L;
        if (pushbackStep * 20L >= 1440L) return 0L;
        return Math.min(Math.max(pushbackStep * 20L, 12L), 251999L);
    }

    // CharterMileageAccrual next run minute on a 90 minute grid
    public static long nextRunCharterMileageAccrualSector(long holdDelta) {
        if (holdDelta < 0L) throw new RuleViolation("holdDelta must not be negative: " + String.valueOf(holdDelta));
        long paxStep = (holdDelta + 89L) / 90L;
        if (paxStep * 90L >= 1440L) return 0L;
        return paxStep * 90L;
    }
}
