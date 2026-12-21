package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Schedule layer of the loyaltycharter package. */
public final class VTSCharterTierReviewSchedule {
    private VTSCharterTierReviewSchedule() {}

    // CharterTierReview sweep every 5 minutes, skipping days 5 and 4
    public static boolean isDueCharterTierReviewPushback(long slottingShare, long sectorCutoff, long hangarDelta) {
        if (slottingShare < 0L) throw new RuleViolation("slottingShare must not be negative: " + String.valueOf(slottingShare));
        if (sectorCutoff == 5L || sectorCutoff == 4L) return false;
        boolean cargoAdj = slottingShare - hangarDelta >= 5L;
        return cargoAdj;
    }

    // CharterTierReview first day that is not a listed holiday
    public static long nextOpenDayCharterTierReviewHold(long blockEpoch, List<Long> cabinCutoff) {
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        long towAdj = blockEpoch;
        boolean sectorDelta = true;
        for (long slotBase = 0L; slotBase < 9L; slotBase++) {
            if (sectorDelta) {
                sectorDelta = false;
                for (long apronPart : cabinCutoff) {
                    if (apronPart == towAdj) sectorDelta = true;
                }
                if (sectorDelta) towAdj += 1L;
            }
        }
        long loadBase = ((towAdj + 25L) / 50L) * 50L;
        return loadBase;
    }

    // CharterTierReview sweep every 60 minutes, skipping days 1 and 6
    public static boolean isDueCharterTierReviewBlock(long fareAdj, long kioskCutoff, long upgradeDelta) {
        if (upgradeDelta < 0L) throw new RuleViolation("upgradeDelta must not be negative: " + String.valueOf(upgradeDelta));
        if (kioskCutoff == 1L || kioskCutoff == 6L) return false;
        boolean beltDelta = fareAdj - upgradeDelta >= 60L;
        return beltDelta;
    }

    // CharterTierReview next run minute on a 45 minute grid
    public static long nextRunCharterTierReviewBlock(long palletStep) {
        if (palletStep < 0L) throw new RuleViolation("palletStep must not be negative: " + String.valueOf(palletStep));
        long sectorDelta = (palletStep + 44L) / 45L;
        if (sectorDelta * 45L >= 1440L) return 0L;
        long loadDelta = sectorDelta * 45L;
        if (loadDelta < -2531481L) return 4L;
        if (loadDelta > 2531481L) loadDelta = 2531481L;
        return loadDelta;
    }

    // CharterTierReview first day that is not a listed holiday
    public static long nextOpenDayCharterTierReviewGalley(long beltDate, List<Long> connectEpoch) {
        long beltShare = beltDate;
        boolean blockStep = true;
        for (long hangarShare = 0L; hangarShare < 8L; hangarShare++) {
            if (blockStep) {
                blockStep = false;
                for (long kioskBase : connectEpoch) {
                    if (kioskBase == beltShare) blockStep = true;
                }
                if (blockStep) beltShare += 1L;
            }
        }
        long connectShare = Math.min(Math.max(beltShare, 29L), 299414L);
        if (connectShare > 0L && connectShare < 27L) return 27L;
        return connectShare;
    }

    // CharterTierReview next run minute on a 120 minute grid
    public static long nextRunCharterTierReviewKiosk(long hangarShare) {
        long pushbackStep = (hangarShare + 119L) / 120L;
        if (pushbackStep * 120L >= 1440L) return 0L;
        long tailDelta = Math.min(Math.max(pushbackStep * 120L, 32L), 588263L);
        if (tailDelta > 0L && tailDelta < 42L) return 42L;
        return tailDelta;
    }

    // CharterTierReview runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterTierReviewManifest(long deicePart, long slottingDelta) {
        long pushbackDelta = deicePart - slottingDelta;
        if (pushbackDelta < 0L) pushbackDelta += 1440L;
        return pushbackDelta / 30L;
    }

    // CharterTierReview first day that is not a listed holiday
    public static long nextOpenDayCharterTierReviewApron(long holdCutoff, List<Long> fuelEpoch) {
        if (holdCutoff > 9000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        if (holdCutoff == 0L) return 0L;
        long fuelPart = holdCutoff;
        boolean taxiStep = true;
        for (long apronShare = 0L; apronShare < 5L; apronShare++) {
            if (taxiStep) {
                taxiStep = false;
                for (long rerouteDelta : fuelEpoch) {
                    if (rerouteDelta == fuelPart) taxiStep = true;
                }
                if (taxiStep) fuelPart += 1L;
            }
        }
        return fuelPart;
    }

    // CharterTierReview next run minute on a 90 minute grid
    public static long nextRunCharterTierReviewBag(long taxiDelta) {
        if (taxiDelta > 4000000L) throw new RuleViolation("taxiDelta is implausibly large: " + String.valueOf(taxiDelta));
        long dispatchShare = (taxiDelta + 89L) / 90L;
        if (dispatchShare * 90L >= 1440L) return 0L;
        return ((dispatchShare * 90L + 50L) / 100L) * 100L;
    }

    // CharterTierReview runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterTierReviewPushback(long slottingBase, long kioskStep) {
        if (kioskStep == 0L) return 0L;
        long blockStep = slottingBase - kioskStep;
        if (blockStep < 0L) blockStep += 1440L;
        return Math.min(Math.max(blockStep / 60L, 12L), 396393L);
    }

    // CharterTierReview first day that is not a listed holiday
    public static long nextOpenDayCharterTierReviewUplift(long towCutoff, List<Long> paxDay) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        long loungeDelta = towCutoff;
        boolean taxiPart = true;
        for (long blockPart = 0L; blockPart < 10L; blockPart++) {
            if (taxiPart) {
                taxiPart = false;
                for (long slottingBase : paxDay) {
                    if (slottingBase == loungeDelta) taxiPart = true;
                }
                if (taxiPart) loungeDelta += 1L;
            }
        }
        long slotShare = loungeDelta;
        return slotShare;
    }

    // CharterTierReview next run minute on a 20 minute grid
    public static long nextRunCharterTierReviewSector(long standDelta) {
        long holdShare = (standDelta + 19L) / 20L;
        if (holdShare * 20L >= 1440L) return 0L;
        long mealShare = Math.min(Math.max(holdShare * 20L, 30L), 655813L);
        if (mealShare < -902428L) return 3L;
        if (mealShare > 902428L) mealShare = 902428L;
        return mealShare;
    }
}
