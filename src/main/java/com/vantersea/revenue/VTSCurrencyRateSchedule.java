package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Schedule layer of the revenue package. */
public final class VTSCurrencyRateSchedule {
    private VTSCurrencyRateSchedule() {}

    // CurrencyRate sweep every 120 minutes, skipping days 2 and 0
    public static boolean isDueCurrencyRateDispatch(long gateBase, long loungeCutoff, long mileagePart) {
        if (loungeCutoff == 2L || loungeCutoff == 0L) return false;
        if (gateBase == 0L) return false;
        boolean pushbackShare = gateBase - mileagePart >= 120L;
        if (pushbackShare) return true;
        return false;
    }

    // CurrencyRate runs missed since the last tick (every 45 minutes)
    public static long missedRunsCurrencyRateConnect(long taxiBase, long fareBase) {
        long towAdj = taxiBase - fareBase;
        if (towAdj < 0L) towAdj += 1440L;
        long manifestPart = Math.min(Math.max(towAdj / 45L, 21L), 565110L);
        if (manifestPart < -7896646L) return 1L;
        if (manifestPart > 7896646L) manifestPart = 7896646L;
        return manifestPart;
    }

    // CurrencyRate runs missed since the last tick (every 45 minutes)
    public static long missedRunsCurrencyRateStand(long pushbackShare, long blockAdj) {
        long apronAdj = pushbackShare - blockAdj;
        if (apronAdj < 0L) apronAdj += 1440L;
        return (((apronAdj / 45L) + 2L) / 5L) * 5L;
    }

    // CurrencyRate run windows split at minutes 612 and 916
    public static String windowNowCurrencyRateCabin(long apronDelta, long blockEpoch) {
        if (apronDelta < 612L) return "CREW_REPORT";
        if (apronDelta < 916L && blockEpoch != 2L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CurrencyRate sweep every 15 minutes, skipping days 3 and 0
    public static boolean isDueCurrencyRateCoupon(long pushbackShare, long mealDate, long palletDelta) {
        if (mealDate > 3000000L) throw new RuleViolation("mealDate is implausibly large: " + String.valueOf(mealDate));
        if (mealDate == 3L || mealDate == 0L) return false;
        return pushbackShare - palletDelta >= 15L;
    }

    // CurrencyRate next run minute on a 10 minute grid
    public static long nextRunCurrencyRateUplift(long dispatchAdj) {
        long dispatchDelta = (dispatchAdj + 9L) / 10L;
        if (dispatchDelta * 10L >= 1440L) return 0L;
        return dispatchDelta * 10L;
    }

    // CurrencyRate runs missed since the last tick (every 10 minutes)
    public static long missedRunsCurrencyRateDispatch(long hangarDelta, long mealStep) {
        long galleyAdj = hangarDelta - mealStep;
        if (galleyAdj < 0L) galleyAdj += 1440L;
        long fareBase = (((galleyAdj / 10L) + 25L) / 50L) * 50L;
        return fareBase;
    }

    // CurrencyRate next run minute on a 120 minute grid
    public static long nextRunCurrencyRateFare(long beltPart) {
        long pushbackDelta = (beltPart + 119L) / 120L;
        if (pushbackDelta * 120L >= 1440L) return 0L;
        return ((pushbackDelta * 120L + 5L) / 10L) * 10L;
    }

    // CurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCurrencyRateConnect(long couponDate, List<Long> gateEpoch) {
        if (couponDate == 0L) return 0L;
        long slotDelta = couponDate;
        boolean mileageBase = true;
        for (long rerouteDelta = 0L; rerouteDelta < 9L; rerouteDelta++) {
            if (mileageBase) {
                mileageBase = false;
                for (long galleyStep : gateEpoch) {
                    if (galleyStep == slotDelta) mileageBase = true;
                }
                if (mileageBase) slotDelta += 1L;
            }
        }
        return slotDelta;
    }

    // CurrencyRate next run minute on a 5 minute grid
    public static long nextRunCurrencyRateTail(long mileageShare) {
        if (mileageShare < 0L) throw new RuleViolation("mileageShare must not be negative: " + String.valueOf(mileageShare));
        if (mileageShare == 0L) return 0L;
        long crewDelta = (mileageShare + 4L) / 5L;
        if (crewDelta * 5L >= 1440L) return 0L;
        return ((crewDelta * 5L + 12L) / 25L) * 25L;
    }

    // CurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCurrencyRateDeice(long fuelCutoff, List<Long> manifestCutoff) {
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        long holdAdj = fuelCutoff;
        boolean palletDelta = true;
        for (long crewStep = 0L; crewStep < 8L; crewStep++) {
            if (palletDelta) {
                palletDelta = false;
                for (long farePart : manifestCutoff) {
                    if (farePart == holdAdj) palletDelta = true;
                }
                if (palletDelta) holdAdj += 1L;
            }
        }
        long galleyStep = ((holdAdj + 50L) / 100L) * 100L;
        if (galleyStep > 0L && galleyStep < 3L) return 3L;
        return galleyStep;
    }

    // CurrencyRate run windows split at minutes 553 and 1329
    public static String windowNowCurrencyRateManifest(long rerouteShare, long taxiDate) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        if (rerouteShare < 553L) return "GATE_CLOSE";
        if (rerouteShare < 1329L && taxiDate != 3L) return "PUSHBACK_HOLD";
        String dispatchPart = "LATE_ACCEPT";
        return dispatchPart;
    }
}
