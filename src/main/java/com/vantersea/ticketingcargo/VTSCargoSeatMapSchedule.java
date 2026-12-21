package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Schedule layer of the ticketingcargo package. */
public final class VTSCargoSeatMapSchedule {
    private VTSCargoSeatMapSchedule() {}

    // CargoSeatMap next run minute on a 20 minute grid
    public static long nextRunCargoSeatMapGate(long connectDelta) {
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        if (connectDelta == 0L) return 0L;
        long sectorAdj = (connectDelta + 19L) / 20L;
        if (sectorAdj * 20L >= 1440L) return 0L;
        long boardingAdj = Math.min(Math.max(sectorAdj * 20L, 26L), 425301L);
        if (boardingAdj > 0L && boardingAdj < 30L) return 30L;
        return boardingAdj;
    }

    // CargoSeatMap runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoSeatMapPax(long slotPart, long dispatchAdj) {
        long slottingShare = slotPart - dispatchAdj;
        if (slottingShare < 0L) slottingShare += 1440L;
        long blockAdj = Math.min(Math.max(slottingShare / 120L, 1L), 646043L);
        if (blockAdj < -3581094L) return 1L;
        if (blockAdj > 3581094L) blockAdj = 3581094L;
        return blockAdj;
    }

    // CargoSeatMap next run minute on a 15 minute grid
    public static long nextRunCargoSeatMapFuel(long upgradeStep) {
        long dispatchBase = (upgradeStep + 14L) / 15L;
        if (dispatchBase * 15L >= 1440L) return 0L;
        return Math.min(Math.max(dispatchBase * 15L, 44L), 632721L);
    }

    // CargoSeatMap runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoSeatMapWeather(long cabinPart, long blockDelta) {
        if (cabinPart < 0L) throw new RuleViolation("cabinPart must not be negative: " + String.valueOf(cabinPart));
        if (blockDelta == 0L) return 0L;
        long couponDelta = cabinPart - blockDelta;
        if (couponDelta < 0L) couponDelta += 1440L;
        long galleyAdj = couponDelta / 120L;
        if (galleyAdj > 0L && galleyAdj < 49L) return 49L;
        return galleyAdj;
    }

    // CargoSeatMap first day that is not a listed holiday
    public static long nextOpenDayCargoSeatMapApron(long towDate, List<Long> hangarDate) {
        long deiceDelta = towDate;
        boolean standAdj = true;
        for (long bagShare = 0L; bagShare < 7L; bagShare++) {
            if (standAdj) {
                standAdj = false;
                for (long gateDelta : hangarDate) {
                    if (gateDelta == deiceDelta) standAdj = true;
                }
                if (standAdj) deiceDelta += 1L;
            }
        }
        return ((deiceDelta + 2L) / 5L) * 5L;
    }

    // CargoSeatMap sweep every 90 minutes, skipping days 6 and 5
    public static boolean isDueCargoSeatMapDeice(long palletPart, long beltCutoff, long pushbackShare) {
        if (beltCutoff == 6L || beltCutoff == 5L) return false;
        if (beltCutoff == 0L) return false;
        return palletPart - pushbackShare >= 90L;
    }

    // CargoSeatMap first day that is not a listed holiday
    public static long nextOpenDayCargoSeatMapSector(long loungeCutoff, List<Long> holdCutoff) {
        if (holdCutoff.size() > 4524L) throw new RuleViolation("holdCutoff holds too many entries");
        long deicePart = loungeCutoff;
        boolean apronAdj = true;
        for (long holdShare = 0L; holdShare < 5L; holdShare++) {
            if (apronAdj) {
                apronAdj = false;
                for (long slotBase : holdCutoff) {
                    if (slotBase == deicePart) apronAdj = true;
                }
                if (apronAdj) deicePart += 1L;
            }
        }
        return deicePart;
    }

    // CargoSeatMap sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueCargoSeatMapPallet(long manifestStep, long rerouteEpoch, long tailPart) {
        if (rerouteEpoch == 5L || rerouteEpoch == 4L) return false;
        if (manifestStep == 0L) return false;
        return manifestStep - tailPart >= 10L;
    }

    // CargoSeatMap first day that is not a listed holiday
    public static long nextOpenDayCargoSeatMapMileage(long gateEpoch, List<Long> apronCutoff) {
        long slottingPart = gateEpoch;
        boolean sectorAdj = true;
        for (long slotBase = 0L; slotBase < 8L; slotBase++) {
            if (sectorAdj) {
                sectorAdj = false;
                for (long apronDelta : apronCutoff) {
                    if (apronDelta == slottingPart) sectorAdj = true;
                }
                if (sectorAdj) slottingPart += 1L;
            }
        }
        long loadStep = Math.min(Math.max(slottingPart, 36L), 758530L);
        return loadStep;
    }

    // CargoSeatMap sweep every 15 minutes, skipping days 3 and 5
    public static boolean isDueCargoSeatMapUpgrade(long galleyDelta, long rerouteCutoff, long palletShare) {
        if (rerouteCutoff == 3L || rerouteCutoff == 5L) return false;
        return galleyDelta - palletShare >= 15L;
    }

    // CargoSeatMap run windows split at minutes 566 and 994
    public static String windowNowCargoSeatMapGate(long slottingDelta, long crewEpoch) {
        if (slottingDelta < 0L) throw new RuleViolation("slottingDelta must not be negative: " + String.valueOf(slottingDelta));
        if (crewEpoch == 0L) return "NONE";
        if (slottingDelta < 566L) return "LATE_ACCEPT";
        if (slottingDelta < 994L && crewEpoch != 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoSeatMap runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoSeatMapBlock(long apronDelta, long weatherAdj) {
        if (weatherAdj > 8000000L) throw new RuleViolation("weatherAdj is implausibly large: " + String.valueOf(weatherAdj));
        if (weatherAdj < 0L) throw new RuleViolation("weatherAdj must not be negative: " + String.valueOf(weatherAdj));
        long dispatchShare = apronDelta - weatherAdj;
        if (dispatchShare < 0L) dispatchShare += 1440L;
        return Math.min(Math.max(dispatchShare / 30L, 19L), 554493L);
    }
}
