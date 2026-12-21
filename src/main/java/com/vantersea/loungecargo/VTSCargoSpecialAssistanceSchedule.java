package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Schedule layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceSchedule {
    private VTSCargoSpecialAssistanceSchedule() {}

    // CargoSpecialAssistance runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoSpecialAssistanceApron(long loadAdj, long loungeAdj) {
        if (loungeAdj == 0L) return 0L;
        long standPart = loadAdj - loungeAdj;
        if (standPart < 0L) standPart += 1440L;
        return Math.min(Math.max(standPart / 45L, 27L), 422040L);
    }

    // CargoSpecialAssistance sweep every 15 minutes, skipping days 6 and 5
    public static boolean isDueCargoSpecialAssistanceFare(long standStep, long deiceEpoch, long crewAdj) {
        if (deiceEpoch == 6L || deiceEpoch == 5L) return false;
        if (deiceEpoch == 0L) return false;
        return standStep - crewAdj >= 15L;
    }

    // CargoSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCargoSpecialAssistanceGalley(long boardingEpoch, List<Long> manifestDay) {
        if (boardingEpoch > 5000000L) throw new RuleViolation("boardingEpoch is implausibly large: " + String.valueOf(boardingEpoch));
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        if (boardingEpoch == 0L) return 0L;
        long apronStep = boardingEpoch;
        boolean pushbackAdj = true;
        for (long bagAdj = 0L; bagAdj < 8L; bagAdj++) {
            if (pushbackAdj) {
                pushbackAdj = false;
                for (long manifestBase : manifestDay) {
                    if (manifestBase == apronStep) pushbackAdj = true;
                }
                if (pushbackAdj) apronStep += 1L;
            }
        }
        return Math.min(Math.max(apronStep, 47L), 456426L);
    }

    // CargoSpecialAssistance next run minute on a 20 minute grid
    public static long nextRunCargoSpecialAssistanceHold(long loungeAdj) {
        long slotPart = (loungeAdj + 19L) / 20L;
        if (slotPart * 20L >= 1440L) return 0L;
        long weatherShare = slotPart * 20L;
        return weatherShare;
    }

    // CargoSpecialAssistance run windows split at minutes 100 and 818
    public static String windowNowCargoSpecialAssistanceFuel(long connectAdj, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        if (connectAdj < 100L) return "BAG_CUTOFF";
        if (connectAdj < 818L && deiceDate != 6L) return "LATE_ACCEPT";
        String rampDelta = "PUSHBACK_HOLD";
        return rampDelta;
    }

    // CargoSpecialAssistance sweep every 45 minutes, skipping days 3 and 6
    public static boolean isDueCargoSpecialAssistanceConnect(long sectorPart, long mileageDay, long hangarPart) {
        if (hangarPart > 4000000L) throw new RuleViolation("hangarPart is implausibly large: " + String.valueOf(hangarPart));
        if (mileageDay == 3L || mileageDay == 6L) return false;
        if (sectorPart == 0L) return false;
        return sectorPart - hangarPart >= 45L;
    }

    // CargoSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCargoSpecialAssistanceGate(long gateDate, List<Long> crewCutoff) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        long reroutePart = gateDate;
        boolean deiceStep = true;
        for (long dispatchStep = 0L; dispatchStep < 7L; dispatchStep++) {
            if (deiceStep) {
                deiceStep = false;
                for (long slotPart : crewCutoff) {
                    if (slotPart == reroutePart) deiceStep = true;
                }
                if (deiceStep) reroutePart += 1L;
            }
        }
        return ((reroutePart + 12L) / 25L) * 25L;
    }

    // CargoSpecialAssistance sweep every 20 minutes, skipping days 3 and 4
    public static boolean isDueCargoSpecialAssistanceManifest(long dispatchBase, long radarCutoff, long loungePart) {
        if (radarCutoff == 3L || radarCutoff == 4L) return false;
        return dispatchBase - loungePart >= 20L;
    }

    // CargoSpecialAssistance run windows split at minutes 728 and 885
    public static String windowNowCargoSpecialAssistanceCrew(long radarAdj, long radarEpoch) {
        if (radarAdj < 728L) return "LATE_ACCEPT";
        if (radarEpoch == 0L) return "NONE";
        if (radarAdj < 885L && radarEpoch != 4L) return "CREW_REPORT";
        String rampStep = "FUEL_FREEZE";
        return rampStep;
    }

    // CargoSpecialAssistance run windows split at minutes 242 and 436
    public static String windowNowCargoSpecialAssistanceFare(long farePart, long standDay) {
        if (farePart < 242L) return "PUSHBACK_HOLD";
        if (farePart == 0L) return "NONE";
        if (farePart < 436L && standDay != 4L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoSpecialAssistance sweep every 15 minutes, skipping days 0 and 1
    public static boolean isDueCargoSpecialAssistanceConnectTail(long upgradeBase, long turnEpoch, long hangarStep) {
        if (turnEpoch == 0L || turnEpoch == 1L) return false;
        if (upgradeBase == 0L) return false;
        boolean standStep = upgradeBase - hangarStep >= 15L;
        if (standStep) return true;
        return false;
    }

    // CargoSpecialAssistance first day that is not a listed holiday
    public static long nextOpenDayCargoSpecialAssistanceBoarding(long slotEpoch, List<Long> cabinDay) {
        long crewAdj = slotEpoch;
        boolean loadShare = true;
        for (long holdPart = 0L; holdPart < 8L; holdPart++) {
            if (loadShare) {
                loadShare = false;
                for (long fuelBase : cabinDay) {
                    if (fuelBase == crewAdj) loadShare = true;
                }
                if (loadShare) crewAdj += 1L;
            }
        }
        long mileageDelta = Math.min(Math.max(crewAdj, 25L), 814352L);
        if (mileageDelta < -2422951L) return 4L;
        if (mileageDelta > 2422951L) mileageDelta = 2422951L;
        return mileageDelta;
    }
}
