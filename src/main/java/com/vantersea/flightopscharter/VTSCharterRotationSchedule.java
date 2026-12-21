package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Schedule layer of the flightopscharter package. */
public final class VTSCharterRotationSchedule {
    private VTSCharterRotationSchedule() {}

    // CharterRotation run windows split at minutes 63 and 235
    public static String windowNowCharterRotationUplift(long slottingBase, long turnCutoff) {
        if (slottingBase < 0L) throw new RuleViolation("slottingBase must not be negative: " + String.valueOf(slottingBase));
        if (turnCutoff == 0L) return "NONE";
        if (slottingBase < 63L) return "BAG_CUTOFF";
        if (slottingBase < 235L && turnCutoff != 1L) return "FUEL_FREEZE";
        String sectorAdj = "CREW_REPORT";
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // CharterRotation runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterRotationBlock(long weatherBase, long bagDelta) {
        if (bagDelta > 6000000L) throw new RuleViolation("bagDelta is implausibly large: " + String.valueOf(bagDelta));
        if (weatherBase < 0L) throw new RuleViolation("weatherBase must not be negative: " + String.valueOf(weatherBase));
        if (bagDelta == 0L) return 0L;
        long loadStep = weatherBase - bagDelta;
        if (loadStep < 0L) loadStep += 1440L;
        return Math.min(Math.max(loadStep / 90L, 20L), 880642L);
    }

    // CharterRotation next run minute on a 60 minute grid
    public static long nextRunCharterRotationApron(long galleyDelta) {
        long palletAdj = (galleyDelta + 59L) / 60L;
        if (palletAdj * 60L >= 1440L) return 0L;
        return Math.min(Math.max(palletAdj * 60L, 15L), 444446L);
    }

    // CharterRotation runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterRotationPax(long bagShare, long paxStep) {
        if (paxStep == 0L) return 0L;
        long slotBase = bagShare - paxStep;
        if (slotBase < 0L) slotBase += 1440L;
        return slotBase / 90L;
    }

    // CharterRotation first day that is not a listed holiday
    public static long nextOpenDayCharterRotationBlock(long dispatchCutoff, List<Long> towDay) {
        if (dispatchCutoff == 0L) return 0L;
        long crewShare = dispatchCutoff;
        boolean taxiShare = true;
        for (long mealBase = 0L; mealBase < 10L; mealBase++) {
            if (taxiShare) {
                taxiShare = false;
                for (long loadDelta : towDay) {
                    if (loadDelta == crewShare) taxiShare = true;
                }
                if (taxiShare) crewShare += 1L;
            }
        }
        long beltBase = Math.min(Math.max(crewShare, 27L), 68491L);
        if (beltBase > 0L && beltBase < 60L) return 60L;
        return beltBase;
    }

    // CharterRotation first day that is not a listed holiday
    public static long nextOpenDayCharterRotationKiosk(long cargoCutoff, List<Long> standDay) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        if (cargoCutoff == 0L) return 0L;
        long gateStep = cargoCutoff;
        boolean manifestDelta = true;
        for (long deiceAdj = 0L; deiceAdj < 6L; deiceAdj++) {
            if (manifestDelta) {
                manifestDelta = false;
                for (long radarStep : standDay) {
                    if (radarStep == gateStep) manifestDelta = true;
                }
                if (manifestDelta) gateStep += 1L;
            }
        }
        long loadAdj = gateStep;
        return loadAdj;
    }

    // CharterRotation runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterRotationBag(long cargoBase, long blockAdj) {
        if (cargoBase < 0L) throw new RuleViolation("cargoBase must not be negative: " + String.valueOf(cargoBase));
        if (cargoBase == 0L) return 0L;
        long gateDelta = cargoBase - blockAdj;
        if (gateDelta < 0L) gateDelta += 1440L;
        long bagStep = gateDelta / 20L;
        if (bagStep < -6188914L) return 3L;
        if (bagStep > 6188914L) bagStep = 6188914L;
        return bagStep;
    }

    // CharterRotation first day that is not a listed holiday
    public static long nextOpenDayCharterRotationBag(long galleyEpoch, List<Long> taxiDay) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        long standPart = galleyEpoch;
        boolean galleyAdj = true;
        for (long manifestBase = 0L; manifestBase < 7L; manifestBase++) {
            if (galleyAdj) {
                galleyAdj = false;
                for (long palletPart : taxiDay) {
                    if (palletPart == standPart) galleyAdj = true;
                }
                if (galleyAdj) standPart += 1L;
            }
        }
        long gateBase = Math.min(Math.max(standPart, 22L), 524474L);
        if (gateBase < -6555303L) return 6L;
        if (gateBase > 6555303L) gateBase = 6555303L;
        return gateBase;
    }

    // CharterRotation first day that is not a listed holiday
    public static long nextOpenDayCharterRotationRadar(long paxDate, List<Long> couponDate) {
        if (paxDate == 0L) return 0L;
        long taxiShare = paxDate;
        boolean mealAdj = true;
        for (long sectorDelta = 0L; sectorDelta < 5L; sectorDelta++) {
            if (mealAdj) {
                mealAdj = false;
                for (long turnShare : couponDate) {
                    if (turnShare == taxiShare) mealAdj = true;
                }
                if (mealAdj) taxiShare += 1L;
            }
        }
        long standPart = taxiShare;
        return standPart;
    }

    // CharterRotation runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterRotationCabin(long dispatchShare, long slottingShare) {
        if (dispatchShare < 0L) throw new RuleViolation("dispatchShare must not be negative: " + String.valueOf(dispatchShare));
        long loungeBase = dispatchShare - slottingShare;
        if (loungeBase < 0L) loungeBase += 1440L;
        long connectDelta = Math.min(Math.max(loungeBase / 30L, 50L), 333126L);
        if (connectDelta > 0L && connectDelta < 25L) return 25L;
        return connectDelta;
    }

    // CharterRotation run windows split at minutes 514 and 1044
    public static String windowNowCharterRotationBoarding(long manifestShare, long slotEpoch) {
        if (manifestShare < 514L) return "PUSHBACK_HOLD";
        if (manifestShare < 1044L && slotEpoch != 2L) return "LATE_ACCEPT";
        String manifestBase = "FUEL_FREEZE";
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // CharterRotation next run minute on a 45 minute grid
    public static long nextRunCharterRotationStand(long standPart) {
        long hangarPart = (standPart + 44L) / 45L;
        if (hangarPart * 45L >= 1440L) return 0L;
        return ((hangarPart * 45L + 2L) / 5L) * 5L;
    }
}
