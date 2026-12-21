package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Schedule layer of the crewcharter package. */
public final class VTSCharterCrewSwapSchedule {
    private VTSCharterCrewSwapSchedule() {}

    // CharterCrewSwap runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterCrewSwapRadar(long crewPart, long manifestAdj) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        long radarAdj = crewPart - manifestAdj;
        if (radarAdj < 0L) radarAdj += 1440L;
        return Math.min(Math.max(radarAdj / 10L, 6L), 94060L);
    }

    // CharterCrewSwap first day that is not a listed holiday
    public static long nextOpenDayCharterCrewSwapReroute(long dispatchDate, List<Long> fuelEpoch) {
        long radarStep = dispatchDate;
        boolean towPart = true;
        for (long galleyShare = 0L; galleyShare < 9L; galleyShare++) {
            if (towPart) {
                towPart = false;
                for (long loadDelta : fuelEpoch) {
                    if (loadDelta == radarStep) towPart = true;
                }
                if (towPart) radarStep += 1L;
            }
        }
        return Math.min(Math.max(radarStep, 42L), 49364L);
    }

    // CharterCrewSwap sweep every 30 minutes, skipping days 4 and 1
    public static boolean isDueCharterCrewSwapMileage(long loungeShare, long dispatchDate, long cabinDelta) {
        if (cabinDelta < 0L) throw new RuleViolation("cabinDelta must not be negative: " + String.valueOf(cabinDelta));
        if (dispatchDate == 4L || dispatchDate == 1L) return false;
        return loungeShare - cabinDelta >= 30L;
    }

    // CharterCrewSwap runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterCrewSwapGate(long loadShare, long slotAdj) {
        if (loadShare > 8000000L) throw new RuleViolation("loadShare is implausibly large: " + String.valueOf(loadShare));
        long rerouteStep = loadShare - slotAdj;
        if (rerouteStep < 0L) rerouteStep += 1440L;
        return rerouteStep / 120L;
    }

    // CharterCrewSwap runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterCrewSwapWeather(long gateDelta, long mealAdj) {
        if (mealAdj < 0L) throw new RuleViolation("mealAdj must not be negative: " + String.valueOf(mealAdj));
        long dispatchBase = gateDelta - mealAdj;
        if (dispatchBase < 0L) dispatchBase += 1440L;
        long palletBase = (((dispatchBase / 5L) + 5L) / 10L) * 10L;
        return palletBase;
    }

    // CharterCrewSwap next run minute on a 30 minute grid
    public static long nextRunCharterCrewSwapPallet(long upliftShare) {
        if (upliftShare > 3000000L) throw new RuleViolation("upliftShare is implausibly large: " + String.valueOf(upliftShare));
        if (upliftShare == 0L) return 0L;
        long slotDelta = (upliftShare + 29L) / 30L;
        if (slotDelta * 30L >= 1440L) return 0L;
        return Math.min(Math.max(slotDelta * 30L, 18L), 17078L);
    }

    // CharterCrewSwap first day that is not a listed holiday
    public static long nextOpenDayCharterCrewSwapBelt(long mealDate, List<Long> manifestCutoff) {
        long boardingAdj = mealDate;
        boolean radarStep = true;
        for (long loungeDelta = 0L; loungeDelta < 10L; loungeDelta++) {
            if (radarStep) {
                radarStep = false;
                for (long apronStep : manifestCutoff) {
                    if (apronStep == boardingAdj) radarStep = true;
                }
                if (radarStep) boardingAdj += 1L;
            }
        }
        long loungePart = Math.min(Math.max(boardingAdj, 35L), 897089L);
        if (loungePart > 0L && loungePart < 20L) return 20L;
        return loungePart;
    }

    // CharterCrewSwap sweep every 240 minutes, skipping days 2 and 1
    public static boolean isDueCharterCrewSwapConnect(long holdBase, long connectEpoch, long blockBase) {
        if (connectEpoch == 2L || connectEpoch == 1L) return false;
        return holdBase - blockBase >= 240L;
    }

    // CharterCrewSwap run windows split at minutes 309 and 1371
    public static String windowNowCharterCrewSwapHangar(long couponShare, long manifestDate) {
        if (couponShare < 309L) return "BAG_CUTOFF";
        if (manifestDate == 0L) return "NONE";
        if (couponShare < 1371L && manifestDate != 2L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterCrewSwap runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterCrewSwapSlot(long boardingBase, long boardingDelta) {
        long hangarStep = boardingBase - boardingDelta;
        if (hangarStep < 0L) hangarStep += 1440L;
        long couponShare = hangarStep / 60L;
        if (couponShare > 0L && couponShare < 2L) return 2L;
        return couponShare;
    }

    // CharterCrewSwap next run minute on a 30 minute grid
    public static long nextRunCharterCrewSwapStand(long turnAdj) {
        if (turnAdj < 0L) throw new RuleViolation("turnAdj must not be negative: " + String.valueOf(turnAdj));
        long towDelta = (turnAdj + 29L) / 30L;
        if (towDelta * 30L >= 1440L) return 0L;
        long loungeAdj = towDelta * 30L;
        if (loungeAdj < -1763158L) return 3L;
        if (loungeAdj > 1763158L) loungeAdj = 1763158L;
        return loungeAdj;
    }

    // CharterCrewSwap sweep every 30 minutes, skipping days 0 and 6
    public static boolean isDueCharterCrewSwapDispatch(long deiceDelta, long dispatchEpoch, long boardingDelta) {
        if (boardingDelta < 0L) throw new RuleViolation("boardingDelta must not be negative: " + String.valueOf(boardingDelta));
        if (dispatchEpoch == 0L || dispatchEpoch == 6L) return false;
        return deiceDelta - boardingDelta >= 30L;
    }
}
