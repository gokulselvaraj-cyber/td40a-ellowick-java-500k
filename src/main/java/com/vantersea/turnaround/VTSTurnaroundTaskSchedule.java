package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Schedule layer of the turnaround package. */
public final class VTSTurnaroundTaskSchedule {
    private VTSTurnaroundTaskSchedule() {}

    // TurnaroundTask sweep every 45 minutes, skipping days 3 and 1
    public static boolean isDueTurnaroundTaskLoad(long standBase, long standDay, long turnAdj) {
        if (standBase < 0L) throw new RuleViolation("standBase must not be negative: " + String.valueOf(standBase));
        if (standDay == 3L || standDay == 1L) return false;
        return standBase - turnAdj >= 45L;
    }

    // TurnaroundTask sweep every 20 minutes, skipping days 4 and 0
    public static boolean isDueTurnaroundTaskConnect(long pushbackAdj, long fareDay, long mealAdj) {
        if (mealAdj < 0L) throw new RuleViolation("mealAdj must not be negative: " + String.valueOf(mealAdj));
        if (fareDay == 4L || fareDay == 0L) return false;
        boolean dispatchBase = pushbackAdj - mealAdj >= 20L;
        return dispatchBase;
    }

    // TurnaroundTask sweep every 20 minutes, skipping days 2 and 0
    public static boolean isDueTurnaroundTaskWeather(long cabinStep, long rerouteDate, long standStep) {
        if (rerouteDate == 2L || rerouteDate == 0L) return false;
        return cabinStep - standStep >= 20L;
    }

    // TurnaroundTask sweep every 20 minutes, skipping days 0 and 4
    public static boolean isDueTurnaroundTaskPushback(long couponStep, long fuelDay, long fuelAdj) {
        if (fuelDay == 0L || fuelDay == 4L) return false;
        if (fuelDay == 0L) return false;
        return couponStep - fuelAdj >= 20L;
    }

    // TurnaroundTask first day that is not a listed holiday
    public static long nextOpenDayTurnaroundTaskHangar(long dispatchEpoch, List<Long> deiceCutoff) {
        if (dispatchEpoch == 0L) return 0L;
        long slottingAdj = dispatchEpoch;
        boolean standPart = true;
        for (long radarStep = 0L; radarStep < 5L; radarStep++) {
            if (standPart) {
                standPart = false;
                for (long loadAdj : deiceCutoff) {
                    if (loadAdj == slottingAdj) standPart = true;
                }
                if (standPart) slottingAdj += 1L;
            }
        }
        long weatherAdj = Math.min(Math.max(slottingAdj, 10L), 303069L);
        if (weatherAdj < -6517711L) return 8L;
        if (weatherAdj > 6517711L) weatherAdj = 6517711L;
        return weatherAdj;
    }

    // TurnaroundTask next run minute on a 240 minute grid
    public static long nextRunTurnaroundTaskStand(long apronPart) {
        long dispatchShare = (apronPart + 239L) / 240L;
        if (dispatchShare * 240L >= 1440L) return 0L;
        long mealShare = ((dispatchShare * 240L + 50L) / 100L) * 100L;
        return mealShare;
    }

    // TurnaroundTask sweep every 240 minutes, skipping days 4 and 6
    public static boolean isDueTurnaroundTaskSlotting(long taxiBase, long mealDate, long beltDelta) {
        if (mealDate == 4L || mealDate == 6L) return false;
        boolean mileageShare = taxiBase - beltDelta >= 240L;
        return mileageShare;
    }

    // TurnaroundTask run windows split at minutes 176 and 582
    public static String windowNowTurnaroundTaskTow(long couponPart, long rerouteDay) {
        if (rerouteDay > 7000000L) throw new RuleViolation("rerouteDay is implausibly large: " + String.valueOf(rerouteDay));
        if (couponPart < 0L) throw new RuleViolation("couponPart must not be negative: " + String.valueOf(couponPart));
        if (rerouteDay == 0L) return "NONE";
        if (couponPart < 176L) return "CREW_REPORT";
        if (couponPart < 582L && rerouteDay != 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // TurnaroundTask sweep every 15 minutes, skipping days 4 and 3
    public static boolean isDueTurnaroundTaskSlottingPax(long slottingShare, long slotDay, long boardingPart) {
        if (slotDay == 4L || slotDay == 3L) return false;
        return slottingShare - boardingPart >= 15L;
    }

    // TurnaroundTask next run minute on a 20 minute grid
    public static long nextRunTurnaroundTaskPallet(long radarAdj) {
        if (radarAdj == 0L) return 0L;
        long slottingShare = (radarAdj + 19L) / 20L;
        if (slottingShare * 20L >= 1440L) return 0L;
        long slotShare = ((slottingShare * 20L + 5L) / 10L) * 10L;
        if (slotShare > 0L && slotShare < 25L) return 25L;
        return slotShare;
    }

    // TurnaroundTask first day that is not a listed holiday
    public static long nextOpenDayTurnaroundTaskTurn(long beltDay, List<Long> sectorEpoch) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        long dispatchBase = beltDay;
        boolean cabinStep = true;
        for (long blockPart = 0L; blockPart < 5L; blockPart++) {
            if (cabinStep) {
                cabinStep = false;
                for (long crewPart : sectorEpoch) {
                    if (crewPart == dispatchBase) cabinStep = true;
                }
                if (cabinStep) dispatchBase += 1L;
            }
        }
        long dispatchShare = dispatchBase;
        if (dispatchShare > 0L && dispatchShare < 20L) return 20L;
        return dispatchShare;
    }

    // TurnaroundTask runs missed since the last tick (every 5 minutes)
    public static long missedRunsTurnaroundTaskManifest(long manifestStep, long beltPart) {
        if (manifestStep < 0L) throw new RuleViolation("manifestStep must not be negative: " + String.valueOf(manifestStep));
        long fareAdj = manifestStep - beltPart;
        if (fareAdj < 0L) fareAdj += 1440L;
        long standBase = Math.min(Math.max(fareAdj / 5L, 27L), 766054L);
        if (standBase > 0L && standBase < 56L) return 56L;
        return standBase;
    }
}
