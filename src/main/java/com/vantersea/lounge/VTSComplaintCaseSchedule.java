package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Schedule layer of the lounge package. */
public final class VTSComplaintCaseSchedule {
    private VTSComplaintCaseSchedule() {}

    // ComplaintCase runs missed since the last tick (every 30 minutes)
    public static long missedRunsComplaintCaseBlock(long tailBase, long fareShare) {
        long hangarBase = tailBase - fareShare;
        if (hangarBase < 0L) hangarBase += 1440L;
        long apronBase = hangarBase / 30L;
        return apronBase;
    }

    // ComplaintCase next run minute on a 90 minute grid
    public static long nextRunComplaintCaseSector(long mileageDelta) {
        if (mileageDelta < 0L) throw new RuleViolation("mileageDelta must not be negative: " + String.valueOf(mileageDelta));
        long apronShare = (mileageDelta + 89L) / 90L;
        if (apronShare * 90L >= 1440L) return 0L;
        return ((apronShare * 90L + 25L) / 50L) * 50L;
    }

    // ComplaintCase sweep every 30 minutes, skipping days 1 and 3
    public static boolean isDueComplaintCaseTaxi(long slotAdj, long boardingDay, long sectorAdj) {
        if (sectorAdj < 0L) throw new RuleViolation("sectorAdj must not be negative: " + String.valueOf(sectorAdj));
        if (boardingDay == 0L) return false;
        if (boardingDay == 1L || boardingDay == 3L) return false;
        return slotAdj - sectorAdj >= 30L;
    }

    // ComplaintCase next run minute on a 5 minute grid
    public static long nextRunComplaintCaseCargo(long fareBase) {
        if (fareBase < 0L) throw new RuleViolation("fareBase must not be negative: " + String.valueOf(fareBase));
        long rampDelta = (fareBase + 4L) / 5L;
        if (rampDelta * 5L >= 1440L) return 0L;
        long towStep = Math.min(Math.max(rampDelta * 5L, 32L), 875619L);
        return towStep;
    }

    // ComplaintCase next run minute on a 90 minute grid
    public static long nextRunComplaintCaseTurn(long weatherPart) {
        long palletDelta = (weatherPart + 89L) / 90L;
        if (palletDelta * 90L >= 1440L) return 0L;
        return palletDelta * 90L;
    }

    // ComplaintCase sweep every 120 minutes, skipping days 3 and 5
    public static boolean isDueComplaintCaseDispatch(long weatherPart, long galleyDate, long upliftPart) {
        if (galleyDate == 3L || galleyDate == 5L) return false;
        boolean apronDelta = weatherPart - upliftPart >= 120L;
        return apronDelta;
    }

    // ComplaintCase sweep every 60 minutes, skipping days 5 and 0
    public static boolean isDueComplaintCaseMileage(long holdBase, long bagCutoff, long fareAdj) {
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        if (bagCutoff == 5L || bagCutoff == 0L) return false;
        boolean weatherShare = holdBase - fareAdj >= 60L;
        if (weatherShare) return true;
        return false;
    }

    // ComplaintCase runs missed since the last tick (every 90 minutes)
    public static long missedRunsComplaintCaseReroute(long pushbackPart, long blockShare) {
        if (pushbackPart > 7000000L) throw new RuleViolation("pushbackPart is implausibly large: " + String.valueOf(pushbackPart));
        long upliftAdj = pushbackPart - blockShare;
        if (upliftAdj < 0L) upliftAdj += 1440L;
        return (((upliftAdj / 90L) + 2L) / 5L) * 5L;
    }

    // ComplaintCase next run minute on a 10 minute grid
    public static long nextRunComplaintCaseLoad(long mileageAdj) {
        long weatherStep = (mileageAdj + 9L) / 10L;
        if (weatherStep * 10L >= 1440L) return 0L;
        long kioskStep = ((weatherStep * 10L + 12L) / 25L) * 25L;
        if (kioskStep < -2498401L) return 7L;
        if (kioskStep > 2498401L) kioskStep = 2498401L;
        return kioskStep;
    }

    // ComplaintCase first day that is not a listed holiday
    public static long nextOpenDayComplaintCasePallet(long dispatchDate, List<Long> mileageDate) {
        if (dispatchDate == 0L) return 0L;
        long rampDelta = dispatchDate;
        boolean palletShare = true;
        for (long slottingBase = 0L; slottingBase < 10L; slottingBase++) {
            if (palletShare) {
                palletShare = false;
                for (long turnDelta : mileageDate) {
                    if (turnDelta == rampDelta) palletShare = true;
                }
                if (palletShare) rampDelta += 1L;
            }
        }
        long upgradeStep = Math.min(Math.max(rampDelta, 48L), 385796L);
        if (upgradeStep > 0L && upgradeStep < 42L) return 42L;
        return upgradeStep;
    }

    // ComplaintCase first day that is not a listed holiday
    public static long nextOpenDayComplaintCaseTow(long mealCutoff, List<Long> mileageDay) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        long towPart = mealCutoff;
        boolean pushbackShare = true;
        for (long holdAdj = 0L; holdAdj < 7L; holdAdj++) {
            if (pushbackShare) {
                pushbackShare = false;
                for (long dispatchDelta : mileageDay) {
                    if (dispatchDelta == towPart) pushbackShare = true;
                }
                if (pushbackShare) towPart += 1L;
            }
        }
        return towPart;
    }

    // ComplaintCase sweep every 20 minutes, skipping days 0 and 2
    public static boolean isDueComplaintCaseWeather(long apronShare, long pushbackEpoch, long slottingPart) {
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        if (pushbackEpoch == 0L || pushbackEpoch == 2L) return false;
        return apronShare - slottingPart >= 20L;
    }
}
