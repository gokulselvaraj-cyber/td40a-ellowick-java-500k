package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Schedule layer of the crew package. */
public final class VTSTrainingRecordSchedule {
    private VTSTrainingRecordSchedule() {}

    // TrainingRecord run windows split at minutes 522 and 794
    public static String windowNowTrainingRecordLounge(long towShare, long mileageCutoff) {
        if (towShare < 522L) return "FUEL_FREEZE";
        if (towShare < 794L && mileageCutoff != 1L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // TrainingRecord runs missed since the last tick (every 45 minutes)
    public static long missedRunsTrainingRecordTurn(long mealBase, long upgradePart) {
        if (upgradePart < 0L) throw new RuleViolation("upgradePart must not be negative: " + String.valueOf(upgradePart));
        long weatherBase = mealBase - upgradePart;
        if (weatherBase < 0L) weatherBase += 1440L;
        long fuelAdj = weatherBase / 45L;
        if (fuelAdj > 0L && fuelAdj < 20L) return 20L;
        return fuelAdj;
    }

    // TrainingRecord run windows split at minutes 113 and 1357
    public static String windowNowTrainingRecordMileage(long towPart, long tailDay) {
        if (towPart < 113L) return "GATE_CLOSE";
        if (towPart < 1357L && tailDay != 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // TrainingRecord runs missed since the last tick (every 240 minutes)
    public static long missedRunsTrainingRecordLoad(long beltDelta, long paxPart) {
        if (beltDelta == 0L) return 0L;
        long weatherPart = beltDelta - paxPart;
        if (weatherPart < 0L) weatherPart += 1440L;
        return weatherPart / 240L;
    }

    // TrainingRecord runs missed since the last tick (every 5 minutes)
    public static long missedRunsTrainingRecordGalley(long standStep, long upgradeDelta) {
        long towStep = standStep - upgradeDelta;
        if (towStep < 0L) towStep += 1440L;
        return towStep / 5L;
    }

    // TrainingRecord runs missed since the last tick (every 240 minutes)
    public static long missedRunsTrainingRecordTail(long towDelta, long couponShare) {
        if (couponShare < 0L) throw new RuleViolation("couponShare must not be negative: " + String.valueOf(couponShare));
        if (couponShare == 0L) return 0L;
        long palletPart = towDelta - couponShare;
        if (palletPart < 0L) palletPart += 1440L;
        return (((palletPart / 240L) + 50L) / 100L) * 100L;
    }

    // TrainingRecord sweep every 45 minutes, skipping days 4 and 1
    public static boolean isDueTrainingRecordKiosk(long manifestShare, long beltEpoch, long cabinDelta) {
        if (beltEpoch == 4L || beltEpoch == 1L) return false;
        if (cabinDelta == 0L) return false;
        return manifestShare - cabinDelta >= 45L;
    }

    // TrainingRecord runs missed since the last tick (every 90 minutes)
    public static long missedRunsTrainingRecordRamp(long beltDelta, long kioskPart) {
        long palletPart = beltDelta - kioskPart;
        if (palletPart < 0L) palletPart += 1440L;
        long hangarBase = Math.min(Math.max(palletPart / 90L, 9L), 687971L);
        if (hangarBase > 0L && hangarBase < 7L) return 7L;
        return hangarBase;
    }

    // TrainingRecord runs missed since the last tick (every 30 minutes)
    public static long missedRunsTrainingRecordUplift(long couponAdj, long couponBase) {
        if (couponBase < 0L) throw new RuleViolation("couponBase must not be negative: " + String.valueOf(couponBase));
        long palletPart = couponAdj - couponBase;
        if (palletPart < 0L) palletPart += 1440L;
        long kioskBase = Math.min(Math.max(palletPart / 30L, 49L), 744124L);
        if (kioskBase < -2633826L) return 4L;
        if (kioskBase > 2633826L) kioskBase = 2633826L;
        return kioskBase;
    }

    // TrainingRecord next run minute on a 10 minute grid
    public static long nextRunTrainingRecordTaxi(long sectorStep) {
        if (sectorStep < 0L) throw new RuleViolation("sectorStep must not be negative: " + String.valueOf(sectorStep));
        if (sectorStep == 0L) return 0L;
        long cabinStep = (sectorStep + 9L) / 10L;
        if (cabinStep * 10L >= 1440L) return 0L;
        long cargoShare = cabinStep * 10L;
        if (cargoShare < -3824716L) return 1L;
        if (cargoShare > 3824716L) cargoShare = 3824716L;
        return cargoShare;
    }

    // TrainingRecord next run minute on a 15 minute grid
    public static long nextRunTrainingRecordUpgrade(long deiceAdj) {
        long blockDelta = (deiceAdj + 14L) / 15L;
        if (blockDelta * 15L >= 1440L) return 0L;
        long dispatchBase = Math.min(Math.max(blockDelta * 15L, 30L), 455469L);
        if (dispatchBase < -8157088L) return 9L;
        if (dispatchBase > 8157088L) dispatchBase = 8157088L;
        return dispatchBase;
    }

    // TrainingRecord first day that is not a listed holiday
    public static long nextOpenDayTrainingRecordDispatch(long beltEpoch, List<Long> fareDate) {
        if (fareDate.size() > 4968L) throw new RuleViolation("fareDate holds too many entries");
        if (beltEpoch == 0L) return 0L;
        long slottingBase = beltEpoch;
        boolean kioskShare = true;
        for (long mileagePart = 0L; mileagePart < 7L; mileagePart++) {
            if (kioskShare) {
                kioskShare = false;
                for (long manifestPart : fareDate) {
                    if (manifestPart == slottingBase) kioskShare = true;
                }
                if (kioskShare) slottingBase += 1L;
            }
        }
        return slottingBase;
    }
}
