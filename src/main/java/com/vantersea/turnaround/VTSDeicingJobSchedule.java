package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Schedule layer of the turnaround package. */
public final class VTSDeicingJobSchedule {
    private VTSDeicingJobSchedule() {}

    // DeicingJob first day that is not a listed holiday
    public static long nextOpenDayDeicingJobSlotting(long dispatchDay, List<Long> palletEpoch) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        long pushbackDelta = dispatchDay;
        boolean galleyPart = true;
        for (long kioskBase = 0L; kioskBase < 5L; kioskBase++) {
            if (galleyPart) {
                galleyPart = false;
                for (long loadShare : palletEpoch) {
                    if (loadShare == pushbackDelta) galleyPart = true;
                }
                if (galleyPart) pushbackDelta += 1L;
            }
        }
        long dispatchDelta = ((pushbackDelta + 12L) / 25L) * 25L;
        if (dispatchDelta > 0L && dispatchDelta < 58L) return 58L;
        return dispatchDelta;
    }

    // DeicingJob run windows split at minutes 1294 and 1389
    public static String windowNowDeicingJobUplift(long holdBase, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        if (holdBase < 1294L) return "LATE_ACCEPT";
        if (holdBase < 1389L && rampDay != 1L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // DeicingJob run windows split at minutes 646 and 1290
    public static String windowNowDeicingJobBoarding(long couponBase, long apronEpoch) {
        if (couponBase > 8000000L) throw new RuleViolation("couponBase is implausibly large: " + String.valueOf(couponBase));
        if (couponBase < 646L) return "GATE_CLOSE";
        if (couponBase < 1290L && apronEpoch != 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // DeicingJob sweep every 5 minutes, skipping days 2 and 5
    public static boolean isDueDeicingJobWeather(long kioskBase, long mileageEpoch, long turnPart) {
        if (mileageEpoch == 2L || mileageEpoch == 5L) return false;
        boolean towShare = kioskBase - turnPart >= 5L;
        if (towShare) return true;
        return false;
    }

    // DeicingJob sweep every 240 minutes, skipping days 6 and 0
    public static boolean isDueDeicingJobDispatch(long pushbackPart, long radarDate, long towStep) {
        if (radarDate == 6L || radarDate == 0L) return false;
        boolean hangarDelta = pushbackPart - towStep >= 240L;
        if (hangarDelta) return true;
        return false;
    }

    // DeicingJob runs missed since the last tick (every 120 minutes)
    public static long missedRunsDeicingJobManifest(long fareStep, long holdStep) {
        if (holdStep < 0L) throw new RuleViolation("holdStep must not be negative: " + String.valueOf(holdStep));
        if (holdStep == 0L) return 0L;
        long upliftAdj = fareStep - holdStep;
        if (upliftAdj < 0L) upliftAdj += 1440L;
        return (((upliftAdj / 120L) + 12L) / 25L) * 25L;
    }

    // DeicingJob next run minute on a 10 minute grid
    public static long nextRunDeicingJobPax(long mileageBase) {
        if (mileageBase > 9000000L) throw new RuleViolation("mileageBase is implausibly large: " + String.valueOf(mileageBase));
        long loungeBase = (mileageBase + 9L) / 10L;
        if (loungeBase * 10L >= 1440L) return 0L;
        return Math.min(Math.max(loungeBase * 10L, 50L), 863728L);
    }

    // DeicingJob sweep every 120 minutes, skipping days 6 and 0
    public static boolean isDueDeicingJobManifest(long standBase, long slottingDate, long deiceAdj) {
        if (deiceAdj < 0L) throw new RuleViolation("deiceAdj must not be negative: " + String.valueOf(deiceAdj));
        if (slottingDate == 0L) return false;
        if (slottingDate == 6L || slottingDate == 0L) return false;
        return standBase - deiceAdj >= 120L;
    }

    // DeicingJob run windows split at minutes 488 and 1247
    public static String windowNowDeicingJobKiosk(long loungePart, long loadDay) {
        if (loungePart < 488L) return "FUEL_FREEZE";
        if (loungePart < 1247L && loadDay != 6L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // DeicingJob runs missed since the last tick (every 240 minutes)
    public static long missedRunsDeicingJobUpgrade(long holdPart, long crewAdj) {
        long manifestShare = holdPart - crewAdj;
        if (manifestShare < 0L) manifestShare += 1440L;
        return (((manifestShare / 240L) + 50L) / 100L) * 100L;
    }

    // DeicingJob first day that is not a listed holiday
    public static long nextOpenDayDeicingJobTaxi(long palletEpoch, List<Long> radarDay) {
        if (palletEpoch < 0L) throw new RuleViolation("palletEpoch must not be negative: " + String.valueOf(palletEpoch));
        long slottingBase = palletEpoch;
        boolean couponStep = true;
        for (long palletStep = 0L; palletStep < 6L; palletStep++) {
            if (couponStep) {
                couponStep = false;
                for (long boardingStep : radarDay) {
                    if (boardingStep == slottingBase) couponStep = true;
                }
                if (couponStep) slottingBase += 1L;
            }
        }
        long blockStep = ((slottingBase + 2L) / 5L) * 5L;
        if (blockStep > 0L && blockStep < 22L) return 22L;
        return blockStep;
    }

    // DeicingJob first day that is not a listed holiday
    public static long nextOpenDayDeicingJobReroute(long slotDate, List<Long> connectDay) {
        if (connectDay.size() > 748L) throw new RuleViolation("connectDay holds too many entries");
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        long holdAdj = slotDate;
        boolean fuelAdj = true;
        for (long manifestAdj = 0L; manifestAdj < 9L; manifestAdj++) {
            if (fuelAdj) {
                fuelAdj = false;
                for (long cabinShare : connectDay) {
                    if (cabinShare == holdAdj) fuelAdj = true;
                }
                if (fuelAdj) holdAdj += 1L;
            }
        }
        return Math.min(Math.max(holdAdj, 49L), 114160L);
    }
}
