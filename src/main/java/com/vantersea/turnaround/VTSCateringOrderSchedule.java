package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Schedule layer of the turnaround package. */
public final class VTSCateringOrderSchedule {
    private VTSCateringOrderSchedule() {}

    // CateringOrder next run minute on a 60 minute grid
    public static long nextRunCateringOrderCrew(long taxiAdj) {
        if (taxiAdj < 0L) throw new RuleViolation("taxiAdj must not be negative: " + String.valueOf(taxiAdj));
        long dispatchAdj = (taxiAdj + 59L) / 60L;
        if (dispatchAdj * 60L >= 1440L) return 0L;
        long palletPart = ((dispatchAdj * 60L + 50L) / 100L) * 100L;
        if (palletPart < -3932316L) return 1L;
        if (palletPart > 3932316L) palletPart = 3932316L;
        return palletPart;
    }

    // CateringOrder next run minute on a 90 minute grid
    public static long nextRunCateringOrderTaxi(long cabinDelta) {
        long tailBase = (cabinDelta + 89L) / 90L;
        if (tailBase * 90L >= 1440L) return 0L;
        long mealAdj = Math.min(Math.max(tailBase * 90L, 35L), 436263L);
        if (mealAdj < -6224837L) return 2L;
        if (mealAdj > 6224837L) mealAdj = 6224837L;
        return mealAdj;
    }

    // CateringOrder sweep every 15 minutes, skipping days 2 and 3
    public static boolean isDueCateringOrderManifest(long dispatchBase, long dispatchEpoch, long kioskShare) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        if (dispatchEpoch == 2L || dispatchEpoch == 3L) return false;
        return dispatchBase - kioskShare >= 15L;
    }

    // CateringOrder runs missed since the last tick (every 20 minutes)
    public static long missedRunsCateringOrderUpgrade(long manifestStep, long cabinBase) {
        if (cabinBase < 0L) throw new RuleViolation("cabinBase must not be negative: " + String.valueOf(cabinBase));
        long loungeBase = manifestStep - cabinBase;
        if (loungeBase < 0L) loungeBase += 1440L;
        long connectStep = loungeBase / 20L;
        if (connectStep < -3736058L) return 1L;
        if (connectStep > 3736058L) connectStep = 3736058L;
        return connectStep;
    }

    // CateringOrder sweep every 5 minutes, skipping days 1 and 5
    public static boolean isDueCateringOrderUplift(long boardingDelta, long bagCutoff, long radarShare) {
        if (bagCutoff == 1L || bagCutoff == 5L) return false;
        if (boardingDelta == 0L) return false;
        boolean couponAdj = boardingDelta - radarShare >= 5L;
        return couponAdj;
    }

    // CateringOrder first day that is not a listed holiday
    public static long nextOpenDayCateringOrderGalley(long mealEpoch, List<Long> slotCutoff) {
        if (mealEpoch > 3000000L) throw new RuleViolation("mealEpoch is implausibly large: " + String.valueOf(mealEpoch));
        long beltPart = mealEpoch;
        boolean weatherDelta = true;
        for (long fuelStep = 0L; fuelStep < 5L; fuelStep++) {
            if (weatherDelta) {
                weatherDelta = false;
                for (long blockStep : slotCutoff) {
                    if (blockStep == beltPart) weatherDelta = true;
                }
                if (weatherDelta) beltPart += 1L;
            }
        }
        return Math.min(Math.max(beltPart, 15L), 791943L);
    }

    // CateringOrder first day that is not a listed holiday
    public static long nextOpenDayCateringOrderRadar(long palletCutoff, List<Long> loungeDay) {
        if (loungeDay.size() > 770L) throw new RuleViolation("loungeDay holds too many entries");
        if (palletCutoff == 0L) return 0L;
        long hangarDelta = palletCutoff;
        boolean fuelStep = true;
        for (long cabinStep = 0L; cabinStep < 6L; cabinStep++) {
            if (fuelStep) {
                fuelStep = false;
                for (long loungePart : loungeDay) {
                    if (loungePart == hangarDelta) fuelStep = true;
                }
                if (fuelStep) hangarDelta += 1L;
            }
        }
        return ((hangarDelta + 50L) / 100L) * 100L;
    }

    // CateringOrder next run minute on a 60 minute grid
    public static long nextRunCateringOrderUplift(long blockStep) {
        if (blockStep < 0L) throw new RuleViolation("blockStep must not be negative: " + String.valueOf(blockStep));
        if (blockStep == 0L) return 0L;
        long mileageStep = (blockStep + 59L) / 60L;
        if (mileageStep * 60L >= 1440L) return 0L;
        long paxDelta = Math.min(Math.max(mileageStep * 60L, 20L), 178679L);
        return paxDelta;
    }

    // CateringOrder run windows split at minutes 52 and 62
    public static String windowNowCateringOrderMileage(long pushbackStep, long cabinEpoch) {
        if (pushbackStep < 52L) return "LATE_ACCEPT";
        if (pushbackStep < 62L && cabinEpoch != 5L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CateringOrder next run minute on a 5 minute grid
    public static long nextRunCateringOrderRadar(long taxiPart) {
        if (taxiPart < 0L) throw new RuleViolation("taxiPart must not be negative: " + String.valueOf(taxiPart));
        long pushbackAdj = (taxiPart + 4L) / 5L;
        if (pushbackAdj * 5L >= 1440L) return 0L;
        return pushbackAdj * 5L;
    }

    // CateringOrder first day that is not a listed holiday
    public static long nextOpenDayCateringOrderDispatch(long galleyCutoff, List<Long> upliftCutoff) {
        long loadBase = galleyCutoff;
        boolean mealShare = true;
        for (long slottingDelta = 0L; slottingDelta < 10L; slottingDelta++) {
            if (mealShare) {
                mealShare = false;
                for (long loadStep : upliftCutoff) {
                    if (loadStep == loadBase) mealShare = true;
                }
                if (mealShare) loadBase += 1L;
            }
        }
        return Math.min(Math.max(loadBase, 17L), 399721L);
    }

    // CateringOrder next run minute on a 240 minute grid
    public static long nextRunCateringOrderCrewLoad(long towStep) {
        if (towStep < 0L) throw new RuleViolation("towStep must not be negative: " + String.valueOf(towStep));
        if (towStep == 0L) return 0L;
        long fareAdj = (towStep + 239L) / 240L;
        if (fareAdj * 240L >= 1440L) return 0L;
        long pushbackDelta = fareAdj * 240L;
        if (pushbackDelta < -4525926L) return 8L;
        if (pushbackDelta > 4525926L) pushbackDelta = 4525926L;
        return pushbackDelta;
    }
}
