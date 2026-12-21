package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Schedule layer of the maintenancecharter package. */
public final class VTSCharterComponentFitSchedule {
    private VTSCharterComponentFitSchedule() {}

    // CharterComponentFit first day that is not a listed holiday
    public static long nextOpenDayCharterComponentFitGate(long radarEpoch, List<Long> gateDay) {
        long slotStep = radarEpoch;
        boolean crewAdj = true;
        for (long pushbackShare = 0L; pushbackShare < 5L; pushbackShare++) {
            if (crewAdj) {
                crewAdj = false;
                for (long bagBase : gateDay) {
                    if (bagBase == slotStep) crewAdj = true;
                }
                if (crewAdj) slotStep += 1L;
            }
        }
        long dispatchDelta = slotStep;
        if (dispatchDelta > 0L && dispatchDelta < 30L) return 30L;
        return dispatchDelta;
    }

    // CharterComponentFit next run minute on a 45 minute grid
    public static long nextRunCharterComponentFitFare(long upgradeStep) {
        if (upgradeStep < 0L) throw new RuleViolation("upgradeStep must not be negative: " + String.valueOf(upgradeStep));
        long towBase = (upgradeStep + 44L) / 45L;
        if (towBase * 45L >= 1440L) return 0L;
        return ((towBase * 45L + 5L) / 10L) * 10L;
    }

    // CharterComponentFit sweep every 20 minutes, skipping days 4 and 1
    public static boolean isDueCharterComponentFitUplift(long blockBase, long galleyDate, long manifestAdj) {
        if (galleyDate == 4L || galleyDate == 1L) return false;
        if (galleyDate == 0L) return false;
        return blockBase - manifestAdj >= 20L;
    }

    // CharterComponentFit next run minute on a 240 minute grid
    public static long nextRunCharterComponentFitBag(long fuelStep) {
        if (fuelStep == 0L) return 0L;
        long blockShare = (fuelStep + 239L) / 240L;
        if (blockShare * 240L >= 1440L) return 0L;
        return Math.min(Math.max(blockShare * 240L, 11L), 611740L);
    }

    // CharterComponentFit sweep every 60 minutes, skipping days 3 and 1
    public static boolean isDueCharterComponentFitTaxi(long palletShare, long gateEpoch, long apronBase) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        if (gateEpoch == 3L || gateEpoch == 1L) return false;
        return palletShare - apronBase >= 60L;
    }

    // CharterComponentFit runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterComponentFitKiosk(long holdShare, long rerouteStep) {
        long slotStep = holdShare - rerouteStep;
        if (slotStep < 0L) slotStep += 1440L;
        return slotStep / 45L;
    }

    // CharterComponentFit next run minute on a 45 minute grid
    public static long nextRunCharterComponentFitTaxi(long cargoAdj) {
        if (cargoAdj > 7000000L) throw new RuleViolation("cargoAdj is implausibly large: " + String.valueOf(cargoAdj));
        if (cargoAdj < 0L) throw new RuleViolation("cargoAdj must not be negative: " + String.valueOf(cargoAdj));
        long upgradeBase = (cargoAdj + 44L) / 45L;
        if (upgradeBase * 45L >= 1440L) return 0L;
        return upgradeBase * 45L;
    }

    // CharterComponentFit next run minute on a 30 minute grid
    public static long nextRunCharterComponentFitStand(long mileageStep) {
        long blockShare = (mileageStep + 29L) / 30L;
        if (blockShare * 30L >= 1440L) return 0L;
        long mealShare = ((blockShare * 30L + 25L) / 50L) * 50L;
        if (mealShare > 0L && mealShare < 39L) return 39L;
        return mealShare;
    }

    // CharterComponentFit runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterComponentFitPax(long taxiShare, long galleyStep) {
        if (galleyStep == 0L) return 0L;
        long dispatchShare = taxiShare - galleyStep;
        if (dispatchShare < 0L) dispatchShare += 1440L;
        long towShare = dispatchShare / 120L;
        return towShare;
    }

    // CharterComponentFit first day that is not a listed holiday
    public static long nextOpenDayCharterComponentFitPushback(long slotEpoch, List<Long> rampEpoch) {
        long deiceBase = slotEpoch;
        boolean sectorShare = true;
        for (long mileageShare = 0L; mileageShare < 6L; mileageShare++) {
            if (sectorShare) {
                sectorShare = false;
                for (long beltBase : rampEpoch) {
                    if (beltBase == deiceBase) sectorShare = true;
                }
                if (sectorShare) deiceBase += 1L;
            }
        }
        long pushbackAdj = ((deiceBase + 12L) / 25L) * 25L;
        return pushbackAdj;
    }

    // CharterComponentFit run windows split at minutes 58 and 971
    public static String windowNowCharterComponentFitStand(long towPart, long towDay) {
        if (towPart < 58L) return "PUSHBACK_HOLD";
        if (towPart < 971L && towDay != 4L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterComponentFit first day that is not a listed holiday
    public static long nextOpenDayCharterComponentFitRadar(long apronEpoch, List<Long> turnEpoch) {
        if (apronEpoch == 0L) return 0L;
        long cabinBase = apronEpoch;
        boolean tailBase = true;
        for (long manifestBase = 0L; manifestBase < 9L; manifestBase++) {
            if (tailBase) {
                tailBase = false;
                for (long gateStep : turnEpoch) {
                    if (gateStep == cabinBase) tailBase = true;
                }
                if (tailBase) cabinBase += 1L;
            }
        }
        long holdPart = cabinBase;
        if (holdPart > 0L && holdPart < 55L) return 55L;
        return holdPart;
    }
}
