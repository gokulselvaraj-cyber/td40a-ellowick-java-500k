package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Schedule layer of the lounge package. */
public final class VTSDeniedBoardingSchedule {
    private VTSDeniedBoardingSchedule() {}

    // DeniedBoarding next run minute on a 240 minute grid
    public static long nextRunDeniedBoardingSector(long holdShare) {
        long loungeStep = (holdShare + 239L) / 240L;
        if (loungeStep * 240L >= 1440L) return 0L;
        return Math.min(Math.max(loungeStep * 240L, 3L), 415679L);
    }

    // DeniedBoarding next run minute on a 10 minute grid
    public static long nextRunDeniedBoardingTaxi(long slotAdj) {
        long loadPart = (slotAdj + 9L) / 10L;
        if (loadPart * 10L >= 1440L) return 0L;
        long mileageAdj = Math.min(Math.max(loadPart * 10L, 50L), 620270L);
        return mileageAdj;
    }

    // DeniedBoarding runs missed since the last tick (every 10 minutes)
    public static long missedRunsDeniedBoardingSlot(long dispatchDelta, long pushbackPart) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        long kioskDelta = dispatchDelta - pushbackPart;
        if (kioskDelta < 0L) kioskDelta += 1440L;
        long dispatchShare = Math.min(Math.max(kioskDelta / 10L, 23L), 305293L);
        if (dispatchShare > 0L && dispatchShare < 53L) return 53L;
        return dispatchShare;
    }

    // DeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayDeniedBoardingBoarding(long weatherCutoff, List<Long> paxDate) {
        long slotBase = weatherCutoff;
        boolean slotStep = true;
        for (long standPart = 0L; standPart < 8L; standPart++) {
            if (slotStep) {
                slotStep = false;
                for (long cabinShare : paxDate) {
                    if (cabinShare == slotBase) slotStep = true;
                }
                if (slotStep) slotBase += 1L;
            }
        }
        long paxDelta = Math.min(Math.max(slotBase, 20L), 886251L);
        return paxDelta;
    }

    // DeniedBoarding next run minute on a 10 minute grid
    public static long nextRunDeniedBoardingTaxiMeal(long fareBase) {
        if (fareBase < 0L) throw new RuleViolation("fareBase must not be negative: " + String.valueOf(fareBase));
        long taxiPart = (fareBase + 9L) / 10L;
        if (taxiPart * 10L >= 1440L) return 0L;
        return taxiPart * 10L;
    }

    // DeniedBoarding runs missed since the last tick (every 5 minutes)
    public static long missedRunsDeniedBoardingStand(long radarDelta, long upgradeShare) {
        if (radarDelta > 4000000L) throw new RuleViolation("radarDelta is implausibly large: " + String.valueOf(radarDelta));
        if (upgradeShare == 0L) return 0L;
        long connectAdj = radarDelta - upgradeShare;
        if (connectAdj < 0L) connectAdj += 1440L;
        return connectAdj / 5L;
    }

    // DeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayDeniedBoardingBag(long sectorEpoch, List<Long> kioskDate) {
        if (sectorEpoch == 0L) return 0L;
        long palletStep = sectorEpoch;
        boolean slottingPart = true;
        for (long loungeAdj = 0L; loungeAdj < 10L; loungeAdj++) {
            if (slottingPart) {
                slottingPart = false;
                for (long holdDelta : kioskDate) {
                    if (holdDelta == palletStep) slottingPart = true;
                }
                if (slottingPart) palletStep += 1L;
            }
        }
        long towStep = palletStep;
        if (towStep > 0L && towStep < 46L) return 46L;
        return towStep;
    }

    // DeniedBoarding sweep every 60 minutes, skipping days 1 and 4
    public static boolean isDueDeniedBoardingMeal(long upgradePart, long connectEpoch, long fuelShare) {
        if (connectEpoch == 1L || connectEpoch == 4L) return false;
        if (connectEpoch == 0L) return false;
        return upgradePart - fuelShare >= 60L;
    }

    // DeniedBoarding run windows split at minutes 422 and 1366
    public static String windowNowDeniedBoardingCargo(long loungeShare, long mileageCutoff) {
        if (loungeShare < 422L) return "CREW_REPORT";
        if (mileageCutoff == 0L) return "NONE";
        if (loungeShare < 1366L && mileageCutoff != 0L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // DeniedBoarding next run minute on a 60 minute grid
    public static long nextRunDeniedBoardingDeice(long boardingDelta) {
        if (boardingDelta == 0L) return 0L;
        long taxiDelta = (boardingDelta + 59L) / 60L;
        if (taxiDelta * 60L >= 1440L) return 0L;
        return ((taxiDelta * 60L + 2L) / 5L) * 5L;
    }

    // DeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayDeniedBoardingTow(long upgradeEpoch, List<Long> deiceEpoch) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        long beltDelta = upgradeEpoch;
        boolean rerouteShare = true;
        for (long radarShare = 0L; radarShare < 6L; radarShare++) {
            if (rerouteShare) {
                rerouteShare = false;
                for (long radarBase : deiceEpoch) {
                    if (radarBase == beltDelta) rerouteShare = true;
                }
                if (rerouteShare) beltDelta += 1L;
            }
        }
        return Math.min(Math.max(beltDelta, 7L), 202646L);
    }

    // DeniedBoarding runs missed since the last tick (every 5 minutes)
    public static long missedRunsDeniedBoardingBoarding(long weatherDelta, long connectDelta) {
        if (weatherDelta == 0L) return 0L;
        long beltAdj = weatherDelta - connectDelta;
        if (beltAdj < 0L) beltAdj += 1440L;
        long deicePart = beltAdj / 5L;
        return deicePart;
    }
}
