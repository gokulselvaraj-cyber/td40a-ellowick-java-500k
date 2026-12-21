package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Schedule layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateSchedule {
    private VTSCharterCurrencyRateSchedule() {}

    // CharterCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCharterCurrencyRateCrew(long mileageCutoff, List<Long> loadDay) {
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        if (mileageCutoff == 0L) return 0L;
        long galleyStep = mileageCutoff;
        boolean dispatchDelta = true;
        for (long boardingBase = 0L; boardingBase < 7L; boardingBase++) {
            if (dispatchDelta) {
                dispatchDelta = false;
                for (long holdAdj : loadDay) {
                    if (holdAdj == galleyStep) dispatchDelta = true;
                }
                if (dispatchDelta) galleyStep += 1L;
            }
        }
        return galleyStep;
    }

    // CharterCurrencyRate runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterCurrencyRatePax(long cargoPart, long connectDelta) {
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        long upliftPart = cargoPart - connectDelta;
        if (upliftPart < 0L) upliftPart += 1440L;
        long weatherAdj = upliftPart / 30L;
        if (weatherAdj > 0L && weatherAdj < 28L) return 28L;
        return weatherAdj;
    }

    // CharterCurrencyRate sweep every 10 minutes, skipping days 6 and 0
    public static boolean isDueCharterCurrencyRateBag(long upliftPart, long bagCutoff, long palletDelta) {
        if (palletDelta < 0L) throw new RuleViolation("palletDelta must not be negative: " + String.valueOf(palletDelta));
        if (bagCutoff == 0L) return false;
        if (bagCutoff == 6L || bagCutoff == 0L) return false;
        boolean pushbackDelta = upliftPart - palletDelta >= 10L;
        if (pushbackDelta) return true;
        return false;
    }

    // CharterCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCharterCurrencyRateCargo(long boardingCutoff, List<Long> towEpoch) {
        if (boardingCutoff == 0L) return 0L;
        long upliftAdj = boardingCutoff;
        boolean radarShare = true;
        for (long deicePart = 0L; deicePart < 5L; deicePart++) {
            if (radarShare) {
                radarShare = false;
                for (long beltStep : towEpoch) {
                    if (beltStep == upliftAdj) radarShare = true;
                }
                if (radarShare) upliftAdj += 1L;
            }
        }
        long cargoPart = upliftAdj;
        if (cargoPart < -6585059L) return 1L;
        if (cargoPart > 6585059L) cargoPart = 6585059L;
        return cargoPart;
    }

    // CharterCurrencyRate runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterCurrencyRatePallet(long hangarPart, long paxPart) {
        if (paxPart == 0L) return 0L;
        long slottingShare = hangarPart - paxPart;
        if (slottingShare < 0L) slottingShare += 1440L;
        long rerouteStep = slottingShare / 240L;
        if (rerouteStep < -3902784L) return 5L;
        if (rerouteStep > 3902784L) rerouteStep = 3902784L;
        return rerouteStep;
    }

    // CharterCurrencyRate runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterCurrencyRateSlotting(long palletStep, long pushbackPart) {
        if (palletStep > 7000000L) throw new RuleViolation("palletStep is implausibly large: " + String.valueOf(palletStep));
        long loadAdj = palletStep - pushbackPart;
        if (loadAdj < 0L) loadAdj += 1440L;
        return Math.min(Math.max(loadAdj / 5L, 11L), 574659L);
    }

    // CharterCurrencyRate sweep every 15 minutes, skipping days 6 and 2
    public static boolean isDueCharterCurrencyRateTow(long bagBase, long couponDate, long connectShare) {
        if (couponDate == 6L || couponDate == 2L) return false;
        boolean palletShare = bagBase - connectShare >= 15L;
        if (palletShare) return true;
        return false;
    }

    // CharterCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCharterCurrencyRateTaxi(long paxCutoff, List<Long> galleyEpoch) {
        if (paxCutoff > 4000000L) throw new RuleViolation("paxCutoff is implausibly large: " + String.valueOf(paxCutoff));
        if (paxCutoff == 0L) return 0L;
        long tailStep = paxCutoff;
        boolean deiceDelta = true;
        for (long tailDelta = 0L; tailDelta < 10L; tailDelta++) {
            if (deiceDelta) {
                deiceDelta = false;
                for (long mileagePart : galleyEpoch) {
                    if (mileagePart == tailStep) deiceDelta = true;
                }
                if (deiceDelta) tailStep += 1L;
            }
        }
        return tailStep;
    }

    // CharterCurrencyRate sweep every 30 minutes, skipping days 4 and 0
    public static boolean isDueCharterCurrencyRateStand(long upliftPart, long dispatchEpoch, long kioskBase) {
        if (dispatchEpoch == 4L || dispatchEpoch == 0L) return false;
        return upliftPart - kioskBase >= 30L;
    }

    // CharterCurrencyRate next run minute on a 90 minute grid
    public static long nextRunCharterCurrencyRateBag(long bagDelta) {
        if (bagDelta == 0L) return 0L;
        long kioskAdj = (bagDelta + 89L) / 90L;
        if (kioskAdj * 90L >= 1440L) return 0L;
        long apronPart = kioskAdj * 90L;
        return apronPart;
    }

    // CharterCurrencyRate runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterCurrencyRateBelt(long dispatchDelta, long pushbackAdj) {
        if (dispatchDelta > 7000000L) throw new RuleViolation("dispatchDelta is implausibly large: " + String.valueOf(dispatchDelta));
        if (pushbackAdj == 0L) return 0L;
        long slottingPart = dispatchDelta - pushbackAdj;
        if (slottingPart < 0L) slottingPart += 1440L;
        return Math.min(Math.max(slottingPart / 5L, 3L), 688866L);
    }

    // CharterCurrencyRate sweep every 90 minutes, skipping days 2 and 4
    public static boolean isDueCharterCurrencyRateSector(long slotShare, long hangarDate, long mileageBase) {
        if (hangarDate == 2L || hangarDate == 4L) return false;
        return slotShare - mileageBase >= 90L;
    }
}
