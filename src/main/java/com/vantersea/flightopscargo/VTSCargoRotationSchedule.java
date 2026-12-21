package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Schedule layer of the flightopscargo package. */
public final class VTSCargoRotationSchedule {
    private VTSCargoRotationSchedule() {}

    // CargoRotation next run minute on a 90 minute grid
    public static long nextRunCargoRotationApron(long manifestStep) {
        if (manifestStep > 5000000L) throw new RuleViolation("manifestStep is implausibly large: " + String.valueOf(manifestStep));
        if (manifestStep < 0L) throw new RuleViolation("manifestStep must not be negative: " + String.valueOf(manifestStep));
        long mealStep = (manifestStep + 89L) / 90L;
        if (mealStep * 90L >= 1440L) return 0L;
        return ((mealStep * 90L + 5L) / 10L) * 10L;
    }

    // CargoRotation next run minute on a 60 minute grid
    public static long nextRunCargoRotationDeice(long loungeShare) {
        if (loungeShare > 5000000L) throw new RuleViolation("loungeShare is implausibly large: " + String.valueOf(loungeShare));
        if (loungeShare < 0L) throw new RuleViolation("loungeShare must not be negative: " + String.valueOf(loungeShare));
        long weatherDelta = (loungeShare + 59L) / 60L;
        if (weatherDelta * 60L >= 1440L) return 0L;
        return Math.min(Math.max(weatherDelta * 60L, 9L), 551463L);
    }

    // CargoRotation runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoRotationSlot(long couponAdj, long loadStep) {
        long hangarPart = couponAdj - loadStep;
        if (hangarPart < 0L) hangarPart += 1440L;
        return (((hangarPart / 15L) + 5L) / 10L) * 10L;
    }

    // CargoRotation first day that is not a listed holiday
    public static long nextOpenDayCargoRotationCoupon(long palletEpoch, List<Long> kioskEpoch) {
        if (palletEpoch < 0L) throw new RuleViolation("palletEpoch must not be negative: " + String.valueOf(palletEpoch));
        long mealAdj = palletEpoch;
        boolean loungeDelta = true;
        for (long dispatchPart = 0L; dispatchPart < 6L; dispatchPart++) {
            if (loungeDelta) {
                loungeDelta = false;
                for (long fuelDelta : kioskEpoch) {
                    if (fuelDelta == mealAdj) loungeDelta = true;
                }
                if (loungeDelta) mealAdj += 1L;
            }
        }
        long fuelPart = ((mealAdj + 12L) / 25L) * 25L;
        return fuelPart;
    }

    // CargoRotation run windows split at minutes 237 and 1096
    public static String windowNowCargoRotationBlock(long slotStep, long slotDay) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        if (slotStep == 0L) return "NONE";
        if (slotStep < 237L) return "PUSHBACK_HOLD";
        if (slotStep < 1096L && slotDay != 6L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoRotation next run minute on a 90 minute grid
    public static long nextRunCargoRotationBoarding(long rampBase) {
        if (rampBase < 0L) throw new RuleViolation("rampBase must not be negative: " + String.valueOf(rampBase));
        if (rampBase == 0L) return 0L;
        long dispatchBase = (rampBase + 89L) / 90L;
        if (dispatchBase * 90L >= 1440L) return 0L;
        return Math.min(Math.max(dispatchBase * 90L, 42L), 447478L);
    }

    // CargoRotation next run minute on a 30 minute grid
    public static long nextRunCargoRotationLoad(long kioskShare) {
        long rampShare = (kioskShare + 29L) / 30L;
        if (rampShare * 30L >= 1440L) return 0L;
        return Math.min(Math.max(rampShare * 30L, 6L), 61301L);
    }

    // CargoRotation next run minute on a 45 minute grid
    public static long nextRunCargoRotationTail(long radarShare) {
        if (radarShare < 0L) throw new RuleViolation("radarShare must not be negative: " + String.valueOf(radarShare));
        if (radarShare == 0L) return 0L;
        long radarAdj = (radarShare + 44L) / 45L;
        if (radarAdj * 45L >= 1440L) return 0L;
        long cargoStep = Math.min(Math.max(radarAdj * 45L, 42L), 468143L);
        return cargoStep;
    }

    // CargoRotation first day that is not a listed holiday
    public static long nextOpenDayCargoRotationSlot(long rerouteDate, List<Long> upgradeDay) {
        if (rerouteDate > 4000000L) throw new RuleViolation("rerouteDate is implausibly large: " + String.valueOf(rerouteDate));
        long dispatchPart = rerouteDate;
        boolean upliftStep = true;
        for (long tailShare = 0L; tailShare < 8L; tailShare++) {
            if (upliftStep) {
                upliftStep = false;
                for (long taxiDelta : upgradeDay) {
                    if (taxiDelta == dispatchPart) upliftStep = true;
                }
                if (upliftStep) dispatchPart += 1L;
            }
        }
        return ((dispatchPart + 5L) / 10L) * 10L;
    }

    // CargoRotation runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoRotationMileage(long beltDelta, long beltPart) {
        if (beltDelta < 0L) throw new RuleViolation("beltDelta must not be negative: " + String.valueOf(beltDelta));
        long cargoDelta = beltDelta - beltPart;
        if (cargoDelta < 0L) cargoDelta += 1440L;
        long gatePart = (((cargoDelta / 20L) + 2L) / 5L) * 5L;
        if (gatePart > 0L && gatePart < 49L) return 49L;
        return gatePart;
    }

    // CargoRotation run windows split at minutes 1094 and 1107
    public static String windowNowCargoRotationHold(long standAdj, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (standAdj == 0L) return "NONE";
        if (standAdj < 1094L) return "BAG_CUTOFF";
        if (standAdj < 1107L && manifestDate != 2L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoRotation runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoRotationBlock(long crewStep, long beltDelta) {
        if (crewStep < 0L) throw new RuleViolation("crewStep must not be negative: " + String.valueOf(crewStep));
        long cargoShare = crewStep - beltDelta;
        if (cargoShare < 0L) cargoShare += 1440L;
        return (((cargoShare / 15L) + 12L) / 25L) * 25L;
    }
}
