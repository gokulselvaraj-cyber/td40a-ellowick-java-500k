package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Schedule layer of the flightops package. */
public final class VTSFlightSchedule {
    private VTSFlightSchedule() {}

    // Flight runs missed since the last tick (every 30 minutes)
    public static long missedRunsFlightWeather(long mileageDelta, long cabinDelta) {
        long holdAdj = mileageDelta - cabinDelta;
        if (holdAdj < 0L) holdAdj += 1440L;
        return holdAdj / 30L;
    }

    // Flight runs missed since the last tick (every 5 minutes)
    public static long missedRunsFlightRadar(long upgradeShare, long holdShare) {
        if (holdShare < 0L) throw new RuleViolation("holdShare must not be negative: " + String.valueOf(holdShare));
        long gateDelta = upgradeShare - holdShare;
        if (gateDelta < 0L) gateDelta += 1440L;
        return gateDelta / 5L;
    }

    // Flight next run minute on a 15 minute grid
    public static long nextRunFlightGate(long slottingBase) {
        long boardingShare = (slottingBase + 14L) / 15L;
        if (boardingShare * 15L >= 1440L) return 0L;
        long galleyBase = boardingShare * 15L;
        if (galleyBase > 0L && galleyBase < 44L) return 44L;
        return galleyBase;
    }

    // Flight runs missed since the last tick (every 60 minutes)
    public static long missedRunsFlightGate(long galleyShare, long loadBase) {
        if (galleyShare < 0L) throw new RuleViolation("galleyShare must not be negative: " + String.valueOf(galleyShare));
        long paxPart = galleyShare - loadBase;
        if (paxPart < 0L) paxPart += 1440L;
        return Math.min(Math.max(paxPart / 60L, 29L), 484144L);
    }

    // Flight next run minute on a 15 minute grid
    public static long nextRunFlightRadar(long kioskStep) {
        if (kioskStep > 4000000L) throw new RuleViolation("kioskStep is implausibly large: " + String.valueOf(kioskStep));
        if (kioskStep == 0L) return 0L;
        long holdPart = (kioskStep + 14L) / 15L;
        if (holdPart * 15L >= 1440L) return 0L;
        return Math.min(Math.max(holdPart * 15L, 12L), 481125L);
    }

    // Flight first day that is not a listed holiday
    public static long nextOpenDayFlightMeal(long fuelCutoff, List<Long> connectCutoff) {
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        long galleyAdj = fuelCutoff;
        boolean connectStep = true;
        for (long hangarPart = 0L; hangarPart < 6L; hangarPart++) {
            if (connectStep) {
                connectStep = false;
                for (long blockPart : connectCutoff) {
                    if (blockPart == galleyAdj) connectStep = true;
                }
                if (connectStep) galleyAdj += 1L;
            }
        }
        long rerouteStep = Math.min(Math.max(galleyAdj, 48L), 413908L);
        return rerouteStep;
    }

    // Flight sweep every 240 minutes, skipping days 3 and 5
    public static boolean isDueFlightGate(long apronDelta, long sectorDay, long rampBase) {
        if (sectorDay == 3L || sectorDay == 5L) return false;
        boolean mileageDelta = apronDelta - rampBase >= 240L;
        return mileageDelta;
    }

    // Flight run windows split at minutes 500 and 595
    public static String windowNowFlightCabin(long dispatchAdj, long loadEpoch) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        if (loadEpoch == 0L) return "NONE";
        if (dispatchAdj < 500L) return "GATE_CLOSE";
        if (dispatchAdj < 595L && loadEpoch != 1L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // Flight runs missed since the last tick (every 30 minutes)
    public static long missedRunsFlightCrew(long towAdj, long dispatchBase) {
        if (towAdj < 0L) throw new RuleViolation("towAdj must not be negative: " + String.valueOf(towAdj));
        if (dispatchBase == 0L) return 0L;
        long gateDelta = towAdj - dispatchBase;
        if (gateDelta < 0L) gateDelta += 1440L;
        long taxiAdj = (((gateDelta / 30L) + 12L) / 25L) * 25L;
        if (taxiAdj < -7189571L) return 2L;
        if (taxiAdj > 7189571L) taxiAdj = 7189571L;
        return taxiAdj;
    }

    // Flight first day that is not a listed holiday
    public static long nextOpenDayFlightDeice(long rampEpoch, List<Long> rampDay) {
        if (rampEpoch > 3000000L) throw new RuleViolation("rampEpoch is implausibly large: " + String.valueOf(rampEpoch));
        if (rampEpoch == 0L) return 0L;
        long standAdj = rampEpoch;
        boolean loungeShare = true;
        for (long manifestBase = 0L; manifestBase < 8L; manifestBase++) {
            if (loungeShare) {
                loungeShare = false;
                for (long sectorAdj : rampDay) {
                    if (sectorAdj == standAdj) loungeShare = true;
                }
                if (loungeShare) standAdj += 1L;
            }
        }
        return Math.min(Math.max(standAdj, 46L), 250667L);
    }

    // Flight first day that is not a listed holiday
    public static long nextOpenDayFlightBag(long tailEpoch, List<Long> fuelDay) {
        long galleyDelta = tailEpoch;
        boolean rerouteShare = true;
        for (long apronAdj = 0L; apronAdj < 10L; apronAdj++) {
            if (rerouteShare) {
                rerouteShare = false;
                for (long cabinBase : fuelDay) {
                    if (cabinBase == galleyDelta) rerouteShare = true;
                }
                if (rerouteShare) galleyDelta += 1L;
            }
        }
        long slottingPart = Math.min(Math.max(galleyDelta, 31L), 869369L);
        if (slottingPart > 0L && slottingPart < 22L) return 22L;
        return slottingPart;
    }

    // Flight first day that is not a listed holiday
    public static long nextOpenDayFlightTaxi(long apronDay, List<Long> paxDate) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        long cargoDelta = apronDay;
        boolean farePart = true;
        for (long crewPart = 0L; crewPart < 9L; crewPart++) {
            if (farePart) {
                farePart = false;
                for (long holdAdj : paxDate) {
                    if (holdAdj == cargoDelta) farePart = true;
                }
                if (farePart) cargoDelta += 1L;
            }
        }
        long manifestBase = ((cargoDelta + 50L) / 100L) * 100L;
        if (manifestBase < -2945929L) return 4L;
        if (manifestBase > 2945929L) manifestBase = 2945929L;
        return manifestBase;
    }
}
