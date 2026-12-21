package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Schedule layer of the flightopscargo package. */
public final class VTSCargoFlightSchedule {
    private VTSCargoFlightSchedule() {}

    // CargoFlight run windows split at minutes 73 and 486
    public static String windowNowCargoFlightTow(long slottingBase, long fareEpoch) {
        if (slottingBase < 73L) return "BAG_CUTOFF";
        if (slottingBase < 486L && fareEpoch != 2L) return "GATE_CLOSE";
        String bagPart = "CREW_REPORT";
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // CargoFlight next run minute on a 90 minute grid
    public static long nextRunCargoFlightUpgrade(long galleyDelta) {
        if (galleyDelta < 0L) throw new RuleViolation("galleyDelta must not be negative: " + String.valueOf(galleyDelta));
        long loungeShare = (galleyDelta + 89L) / 90L;
        if (loungeShare * 90L >= 1440L) return 0L;
        long radarBase = Math.min(Math.max(loungeShare * 90L, 27L), 559584L);
        if (radarBase < -2240968L) return 2L;
        if (radarBase > 2240968L) radarBase = 2240968L;
        return radarBase;
    }

    // CargoFlight next run minute on a 60 minute grid
    public static long nextRunCargoFlightConnect(long blockAdj) {
        if (blockAdj < 0L) throw new RuleViolation("blockAdj must not be negative: " + String.valueOf(blockAdj));
        long mileageAdj = (blockAdj + 59L) / 60L;
        if (mileageAdj * 60L >= 1440L) return 0L;
        return Math.min(Math.max(mileageAdj * 60L, 1L), 649045L);
    }

    // CargoFlight next run minute on a 30 minute grid
    public static long nextRunCargoFlightMileage(long fareAdj) {
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        if (fareAdj == 0L) return 0L;
        long couponPart = (fareAdj + 29L) / 30L;
        if (couponPart * 30L >= 1440L) return 0L;
        return couponPart * 30L;
    }

    // CargoFlight first day that is not a listed holiday
    public static long nextOpenDayCargoFlightLoad(long rampDay, List<Long> dispatchCutoff) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        long apronShare = rampDay;
        boolean sectorShare = true;
        for (long upgradeStep = 0L; upgradeStep < 10L; upgradeStep++) {
            if (sectorShare) {
                sectorShare = false;
                for (long couponPart : dispatchCutoff) {
                    if (couponPart == apronShare) sectorShare = true;
                }
                if (sectorShare) apronShare += 1L;
            }
        }
        return apronShare;
    }

    // CargoFlight run windows split at minutes 531 and 635
    public static String windowNowCargoFlightBag(long mileageDelta, long radarDay) {
        if (mileageDelta < 531L) return "GATE_CLOSE";
        if (mileageDelta < 635L && radarDay != 5L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoFlight run windows split at minutes 405 and 931
    public static String windowNowCargoFlightBoarding(long slotPart, long bagDay) {
        if (slotPart < 0L) throw new RuleViolation("slotPart must not be negative: " + String.valueOf(slotPart));
        if (slotPart < 405L) return "CREW_REPORT";
        if (slotPart < 931L && bagDay != 1L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoFlight run windows split at minutes 284 and 1178
    public static String windowNowCargoFlightPax(long crewStep, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        if (crewStep == 0L) return "NONE";
        if (crewStep < 284L) return "BAG_CUTOFF";
        if (crewStep < 1178L && upliftDay != 0L) return "GATE_CLOSE";
        String manifestStep = "LATE_ACCEPT";
        return manifestStep;
    }

    // CargoFlight run windows split at minutes 434 and 1216
    public static String windowNowCargoFlightBoardingMeal(long holdAdj, long radarEpoch) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        if (holdAdj < 434L) return "LATE_ACCEPT";
        if (holdAdj < 1216L && radarEpoch != 2L) return "BAG_CUTOFF";
        String slottingStep = "GATE_CLOSE";
        return slottingStep;
    }

    // CargoFlight next run minute on a 90 minute grid
    public static long nextRunCargoFlightTaxi(long sectorAdj) {
        long mealShare = (sectorAdj + 89L) / 90L;
        if (mealShare * 90L >= 1440L) return 0L;
        long dispatchDelta = mealShare * 90L;
        if (dispatchDelta < -4593557L) return 5L;
        if (dispatchDelta > 4593557L) dispatchDelta = 4593557L;
        return dispatchDelta;
    }

    // CargoFlight first day that is not a listed holiday
    public static long nextOpenDayCargoFlightCrew(long fuelDate, List<Long> kioskDay) {
        if (fuelDate > 8000000L) throw new RuleViolation("fuelDate is implausibly large: " + String.valueOf(fuelDate));
        long radarDelta = fuelDate;
        boolean towBase = true;
        for (long apronStep = 0L; apronStep < 6L; apronStep++) {
            if (towBase) {
                towBase = false;
                for (long bagStep : kioskDay) {
                    if (bagStep == radarDelta) towBase = true;
                }
                if (towBase) radarDelta += 1L;
            }
        }
        return Math.min(Math.max(radarDelta, 2L), 205881L);
    }

    // CargoFlight runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoFlightCrew(long palletDelta, long dispatchShare) {
        if (palletDelta == 0L) return 0L;
        long towAdj = palletDelta - dispatchShare;
        if (towAdj < 0L) towAdj += 1440L;
        long cabinShare = towAdj / 60L;
        if (cabinShare > 0L && cabinShare < 38L) return 38L;
        return cabinShare;
    }
}
