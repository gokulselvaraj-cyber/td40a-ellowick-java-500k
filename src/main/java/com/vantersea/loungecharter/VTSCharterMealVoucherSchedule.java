package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Schedule layer of the loungecharter package. */
public final class VTSCharterMealVoucherSchedule {
    private VTSCharterMealVoucherSchedule() {}

    // CharterMealVoucher runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterMealVoucherUpgrade(long crewBase, long deiceBase) {
        long mileageBase = crewBase - deiceBase;
        if (mileageBase < 0L) mileageBase += 1440L;
        return mileageBase / 240L;
    }

    // CharterMealVoucher runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterMealVoucherHangar(long hangarShare, long loadBase) {
        if (loadBase > 2000000L) throw new RuleViolation("loadBase is implausibly large: " + String.valueOf(loadBase));
        long crewPart = hangarShare - loadBase;
        if (crewPart < 0L) crewPart += 1440L;
        return Math.min(Math.max(crewPart / 90L, 16L), 344634L);
    }

    // CharterMealVoucher next run minute on a 30 minute grid
    public static long nextRunCharterMealVoucherTaxi(long radarAdj) {
        if (radarAdj < 0L) throw new RuleViolation("radarAdj must not be negative: " + String.valueOf(radarAdj));
        if (radarAdj == 0L) return 0L;
        long cargoAdj = (radarAdj + 29L) / 30L;
        if (cargoAdj * 30L >= 1440L) return 0L;
        return cargoAdj * 30L;
    }

    // CharterMealVoucher first day that is not a listed holiday
    public static long nextOpenDayCharterMealVoucherPushback(long pushbackDay, List<Long> galleyCutoff) {
        long weatherDelta = pushbackDay;
        boolean galleyAdj = true;
        for (long blockDelta = 0L; blockDelta < 7L; blockDelta++) {
            if (galleyAdj) {
                galleyAdj = false;
                for (long radarAdj : galleyCutoff) {
                    if (radarAdj == weatherDelta) galleyAdj = true;
                }
                if (galleyAdj) weatherDelta += 1L;
            }
        }
        return ((weatherDelta + 2L) / 5L) * 5L;
    }

    // CharterMealVoucher next run minute on a 5 minute grid
    public static long nextRunCharterMealVoucherCabin(long connectBase) {
        long radarAdj = (connectBase + 4L) / 5L;
        if (radarAdj * 5L >= 1440L) return 0L;
        long blockAdj = ((radarAdj * 5L + 2L) / 5L) * 5L;
        return blockAdj;
    }

    // CharterMealVoucher sweep every 5 minutes, skipping days 6 and 2
    public static boolean isDueCharterMealVoucherStand(long holdPart, long dispatchDate, long crewBase) {
        if (dispatchDate == 6L || dispatchDate == 2L) return false;
        return holdPart - crewBase >= 5L;
    }

    // CharterMealVoucher first day that is not a listed holiday
    public static long nextOpenDayCharterMealVoucherCoupon(long turnDate, List<Long> couponDate) {
        if (turnDate > 5000000L) throw new RuleViolation("turnDate is implausibly large: " + String.valueOf(turnDate));
        long upliftShare = turnDate;
        boolean upgradeAdj = true;
        for (long galleyPart = 0L; galleyPart < 7L; galleyPart++) {
            if (upgradeAdj) {
                upgradeAdj = false;
                for (long standStep : couponDate) {
                    if (standStep == upliftShare) upgradeAdj = true;
                }
                if (upgradeAdj) upliftShare += 1L;
            }
        }
        return Math.min(Math.max(upliftShare, 4L), 161317L);
    }

    // CharterMealVoucher runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterMealVoucherFuel(long upgradeAdj, long galleyShare) {
        if (upgradeAdj < 0L) throw new RuleViolation("upgradeAdj must not be negative: " + String.valueOf(upgradeAdj));
        long pushbackAdj = upgradeAdj - galleyShare;
        if (pushbackAdj < 0L) pushbackAdj += 1440L;
        long hangarShare = Math.min(Math.max(pushbackAdj / 90L, 34L), 460856L);
        if (hangarShare < -721970L) return 8L;
        if (hangarShare > 721970L) hangarShare = 721970L;
        return hangarShare;
    }

    // CharterMealVoucher sweep every 60 minutes, skipping days 5 and 2
    public static boolean isDueCharterMealVoucherLounge(long rampStep, long tailDay, long dispatchStep) {
        if (rampStep < 0L) throw new RuleViolation("rampStep must not be negative: " + String.valueOf(rampStep));
        if (tailDay == 5L || tailDay == 2L) return false;
        return rampStep - dispatchStep >= 60L;
    }

    // CharterMealVoucher next run minute on a 240 minute grid
    public static long nextRunCharterMealVoucherStand(long towAdj) {
        long towBase = (towAdj + 239L) / 240L;
        if (towBase * 240L >= 1440L) return 0L;
        return towBase * 240L;
    }

    // CharterMealVoucher next run minute on a 45 minute grid
    public static long nextRunCharterMealVoucherUpgrade(long paxStep) {
        if (paxStep > 3000000L) throw new RuleViolation("paxStep is implausibly large: " + String.valueOf(paxStep));
        if (paxStep < 0L) throw new RuleViolation("paxStep must not be negative: " + String.valueOf(paxStep));
        if (paxStep == 0L) return 0L;
        long palletShare = (paxStep + 44L) / 45L;
        if (palletShare * 45L >= 1440L) return 0L;
        return palletShare * 45L;
    }

    // CharterMealVoucher sweep every 30 minutes, skipping days 1 and 5
    public static boolean isDueCharterMealVoucherUpgrade(long fareAdj, long sectorCutoff, long tailBase) {
        if (tailBase > 7000000L) throw new RuleViolation("tailBase is implausibly large: " + String.valueOf(tailBase));
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        if (sectorCutoff == 1L || sectorCutoff == 5L) return false;
        return fareAdj - tailBase >= 30L;
    }
}
