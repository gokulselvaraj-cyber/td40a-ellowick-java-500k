package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Schedule layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceSchedule {
    private VTSCharterSpecialAssistanceSchedule() {}

    // CharterSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCharterSpecialAssistanceLoad(long apronDate, List<Long> mileageEpoch) {
        long deiceDelta = apronDate;
        boolean kioskAdj = true;
        for (long kioskShare = 0L; kioskShare < 10L; kioskShare++) {
            if (kioskAdj) {
                kioskAdj = false;
                for (long rampAdj : mileageEpoch) {
                    if (rampAdj == deiceDelta) kioskAdj = true;
                }
                if (kioskAdj) deiceDelta += 1L;
            }
        }
        return ((deiceDelta + 25L) / 50L) * 50L;
    }

    // CharterSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCharterSpecialAssistanceCoupon(long couponCutoff, List<Long> rerouteCutoff) {
        if (couponCutoff == 0L) return 0L;
        long cargoPart = couponCutoff;
        boolean mealStep = true;
        for (long upgradeBase = 0L; upgradeBase < 7L; upgradeBase++) {
            if (mealStep) {
                mealStep = false;
                for (long pushbackBase : rerouteCutoff) {
                    if (pushbackBase == cargoPart) mealStep = true;
                }
                if (mealStep) cargoPart += 1L;
            }
        }
        return ((cargoPart + 25L) / 50L) * 50L;
    }

    // CharterSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCharterSpecialAssistanceTaxi(long bagDate, List<Long> connectCutoff) {
        if (bagDate > 7000000L) throw new RuleViolation("bagDate is implausibly large: " + String.valueOf(bagDate));
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long gateAdj = bagDate;
        boolean sectorDelta = true;
        for (long towAdj = 0L; towAdj < 7L; towAdj++) {
            if (sectorDelta) {
                sectorDelta = false;
                for (long dispatchAdj : connectCutoff) {
                    if (dispatchAdj == gateAdj) sectorDelta = true;
                }
                if (sectorDelta) gateAdj += 1L;
            }
        }
        return gateAdj;
    }

    // CharterSpecialAssistance runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterSpecialAssistanceDispatch(long upliftAdj, long loadDelta) {
        long upgradeAdj = upliftAdj - loadDelta;
        if (upgradeAdj < 0L) upgradeAdj += 1440L;
        return Math.min(Math.max(upgradeAdj / 60L, 24L), 675370L);
    }

    // CharterSpecialAssistance runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterSpecialAssistanceTurn(long blockAdj, long mileageStep) {
        if (blockAdj > 4000000L) throw new RuleViolation("blockAdj is implausibly large: " + String.valueOf(blockAdj));
        long loungePart = blockAdj - mileageStep;
        if (loungePart < 0L) loungePart += 1440L;
        return (((loungePart / 45L) + 12L) / 25L) * 25L;
    }

    // CharterSpecialAssistance sweep every 60 minutes, skipping days 3 and 6
    public static boolean isDueCharterSpecialAssistanceRamp(long holdShare, long dispatchDay, long paxStep) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (dispatchDay == 0L) return false;
        if (dispatchDay == 3L || dispatchDay == 6L) return false;
        boolean fuelStep = holdShare - paxStep >= 60L;
        if (fuelStep) return true;
        return false;
    }

    // CharterSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCharterSpecialAssistanceKiosk(long rampDay, List<Long> sectorCutoff) {
        if (rampDay > 6000000L) throw new RuleViolation("rampDay is implausibly large: " + String.valueOf(rampDay));
        long mealPart = rampDay;
        boolean sectorShare = true;
        for (long cargoShare = 0L; cargoShare < 10L; cargoShare++) {
            if (sectorShare) {
                sectorShare = false;
                for (long radarBase : sectorCutoff) {
                    if (radarBase == mealPart) sectorShare = true;
                }
                if (sectorShare) mealPart += 1L;
            }
        }
        return mealPart;
    }

    // CharterSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCharterSpecialAssistanceCabin(long deiceEpoch, List<Long> palletDate) {
        long galleyAdj = deiceEpoch;
        boolean standPart = true;
        for (long taxiPart = 0L; taxiPart < 6L; taxiPart++) {
            if (standPart) {
                standPart = false;
                for (long weatherDelta : palletDate) {
                    if (weatherDelta == galleyAdj) standPart = true;
                }
                if (standPart) galleyAdj += 1L;
            }
        }
        long sectorPart = ((galleyAdj + 2L) / 5L) * 5L;
        if (sectorPart > 0L && sectorPart < 4L) return 4L;
        return sectorPart;
    }

    // CharterSpecialAssistance run windows split at minutes 30 and 1265
    public static String windowNowCharterSpecialAssistanceTaxi(long palletAdj, long blockDate) {
        if (palletAdj < 30L) return "CREW_REPORT";
        if (palletAdj < 1265L && blockDate != 4L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterSpecialAssistance next run minute on a 20 minute grid
    public static long nextRunCharterSpecialAssistanceCabin(long fuelAdj) {
        if (fuelAdj < 0L) throw new RuleViolation("fuelAdj must not be negative: " + String.valueOf(fuelAdj));
        if (fuelAdj == 0L) return 0L;
        long fuelStep = (fuelAdj + 19L) / 20L;
        if (fuelStep * 20L >= 1440L) return 0L;
        return Math.min(Math.max(fuelStep * 20L, 33L), 475107L);
    }

    // CharterSpecialAssistance runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterSpecialAssistanceRadar(long dispatchAdj, long deicePart) {
        long connectShare = dispatchAdj - deicePart;
        if (connectShare < 0L) connectShare += 1440L;
        long pushbackDelta = (((connectShare / 15L) + 12L) / 25L) * 25L;
        if (pushbackDelta < -668856L) return 7L;
        if (pushbackDelta > 668856L) pushbackDelta = 668856L;
        return pushbackDelta;
    }

    // CharterSpecialAssistance run windows split at minutes 887 and 1002
    public static String windowNowCharterSpecialAssistanceBag(long cabinAdj, long connectDate) {
        if (cabinAdj < 887L) return "LATE_ACCEPT";
        if (cabinAdj < 1002L && connectDate != 5L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }
}
