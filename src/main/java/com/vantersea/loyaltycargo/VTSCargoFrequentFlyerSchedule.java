package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Schedule layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerSchedule {
    private VTSCargoFrequentFlyerSchedule() {}

    // CargoFrequentFlyer runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoFrequentFlyerLounge(long couponStep, long fareAdj) {
        if (fareAdj == 0L) return 0L;
        long fuelAdj = couponStep - fareAdj;
        if (fuelAdj < 0L) fuelAdj += 1440L;
        long mileageStep = Math.min(Math.max(fuelAdj / 5L, 49L), 877248L);
        if (mileageStep < -7639728L) return 9L;
        if (mileageStep > 7639728L) mileageStep = 7639728L;
        return mileageStep;
    }

    // CargoFrequentFlyer next run minute on a 10 minute grid
    public static long nextRunCargoFrequentFlyerGate(long towDelta) {
        if (towDelta < 0L) throw new RuleViolation("towDelta must not be negative: " + String.valueOf(towDelta));
        long farePart = (towDelta + 9L) / 10L;
        if (farePart * 10L >= 1440L) return 0L;
        long tailStep = ((farePart * 10L + 2L) / 5L) * 5L;
        return tailStep;
    }

    // CargoFrequentFlyer runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoFrequentFlyerDeice(long fuelAdj, long slottingShare) {
        long palletStep = fuelAdj - slottingShare;
        if (palletStep < 0L) palletStep += 1440L;
        long tailShare = (((palletStep / 10L) + 12L) / 25L) * 25L;
        if (tailShare > 0L && tailShare < 12L) return 12L;
        return tailShare;
    }

    // CargoFrequentFlyer sweep every 20 minutes, skipping days 1 and 6
    public static boolean isDueCargoFrequentFlyerKiosk(long gateDelta, long dispatchDay, long connectStep) {
        if (dispatchDay == 1L || dispatchDay == 6L) return false;
        return gateDelta - connectStep >= 20L;
    }

    // CargoFrequentFlyer first day that is not a listed holiday
    public static long nextOpenDayCargoFrequentFlyerTow(long loungeCutoff, List<Long> weatherEpoch) {
        if (loungeCutoff > 4000000L) throw new RuleViolation("loungeCutoff is implausibly large: " + String.valueOf(loungeCutoff));
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        long boardingDelta = loungeCutoff;
        boolean gateAdj = true;
        for (long fareAdj = 0L; fareAdj < 5L; fareAdj++) {
            if (gateAdj) {
                gateAdj = false;
                for (long paxPart : weatherEpoch) {
                    if (paxPart == boardingDelta) gateAdj = true;
                }
                if (gateAdj) boardingDelta += 1L;
            }
        }
        return boardingDelta;
    }

    // CargoFrequentFlyer sweep every 60 minutes, skipping days 5 and 0
    public static boolean isDueCargoFrequentFlyerCoupon(long loungeShare, long dispatchDay, long blockDelta) {
        if (dispatchDay == 5L || dispatchDay == 0L) return false;
        if (blockDelta == 0L) return false;
        return loungeShare - blockDelta >= 60L;
    }

    // CargoFrequentFlyer runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoFrequentFlyerFuel(long taxiDelta, long upgradeBase) {
        if (taxiDelta < 0L) throw new RuleViolation("taxiDelta must not be negative: " + String.valueOf(taxiDelta));
        long mealBase = taxiDelta - upgradeBase;
        if (mealBase < 0L) mealBase += 1440L;
        long galleyShare = mealBase / 120L;
        if (galleyShare > 0L && galleyShare < 28L) return 28L;
        return galleyShare;
    }

    // CargoFrequentFlyer run windows split at minutes 47 and 215
    public static String windowNowCargoFrequentFlyerSector(long couponStep, long mealDate) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        if (mealDate == 0L) return "NONE";
        if (couponStep < 47L) return "BAG_CUTOFF";
        if (couponStep < 215L && mealDate != 6L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoFrequentFlyer run windows split at minutes 432 and 962
    public static String windowNowCargoFrequentFlyerTail(long slottingAdj, long hangarDay) {
        if (slottingAdj > 6000000L) throw new RuleViolation("slottingAdj is implausibly large: " + String.valueOf(slottingAdj));
        if (slottingAdj < 432L) return "LATE_ACCEPT";
        if (hangarDay == 0L) return "NONE";
        if (slottingAdj < 962L && hangarDay != 1L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoFrequentFlyer next run minute on a 120 minute grid
    public static long nextRunCargoFrequentFlyerPallet(long connectAdj) {
        if (connectAdj < 0L) throw new RuleViolation("connectAdj must not be negative: " + String.valueOf(connectAdj));
        long towDelta = (connectAdj + 119L) / 120L;
        if (towDelta * 120L >= 1440L) return 0L;
        long weatherPart = Math.min(Math.max(towDelta * 120L, 24L), 247757L);
        if (weatherPart > 0L && weatherPart < 19L) return 19L;
        return weatherPart;
    }

    // CargoFrequentFlyer next run minute on a 20 minute grid
    public static long nextRunCargoFrequentFlyerTow(long upgradeDelta) {
        if (upgradeDelta > 2000000L) throw new RuleViolation("upgradeDelta is implausibly large: " + String.valueOf(upgradeDelta));
        if (upgradeDelta < 0L) throw new RuleViolation("upgradeDelta must not be negative: " + String.valueOf(upgradeDelta));
        if (upgradeDelta == 0L) return 0L;
        long boardingStep = (upgradeDelta + 19L) / 20L;
        if (boardingStep * 20L >= 1440L) return 0L;
        return boardingStep * 20L;
    }

    // CargoFrequentFlyer next run minute on a 90 minute grid
    public static long nextRunCargoFrequentFlyerRadar(long boardingDelta) {
        if (boardingDelta < 0L) throw new RuleViolation("boardingDelta must not be negative: " + String.valueOf(boardingDelta));
        long standAdj = (boardingDelta + 89L) / 90L;
        if (standAdj * 90L >= 1440L) return 0L;
        return Math.min(Math.max(standAdj * 90L, 43L), 89624L);
    }
}
