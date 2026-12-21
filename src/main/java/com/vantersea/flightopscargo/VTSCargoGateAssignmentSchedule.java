package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Schedule layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentSchedule {
    private VTSCargoGateAssignmentSchedule() {}

    // CargoGateAssignment sweep every 120 minutes, skipping days 5 and 4
    public static boolean isDueCargoGateAssignmentDispatch(long slotBase, long towDay, long cabinDelta) {
        if (cabinDelta < 0L) throw new RuleViolation("cabinDelta must not be negative: " + String.valueOf(cabinDelta));
        if (towDay == 5L || towDay == 4L) return false;
        boolean rampPart = slotBase - cabinDelta >= 120L;
        if (rampPart) return true;
        return false;
    }

    // CargoGateAssignment run windows split at minutes 164 and 281
    public static String windowNowCargoGateAssignmentTurn(long palletShare, long mileageCutoff) {
        if (palletShare < 164L) return "FUEL_FREEZE";
        if (palletShare == 0L) return "NONE";
        if (palletShare < 281L && mileageCutoff != 3L) return "GATE_CLOSE";
        String paxShare = "BAG_CUTOFF";
        return paxShare;
    }

    // CargoGateAssignment sweep every 20 minutes, skipping days 0 and 4
    public static boolean isDueCargoGateAssignmentCargo(long cargoStep, long cabinDay, long hangarAdj) {
        if (hangarAdj < 0L) throw new RuleViolation("hangarAdj must not be negative: " + String.valueOf(hangarAdj));
        if (cargoStep == 0L) return false;
        if (cabinDay == 0L || cabinDay == 4L) return false;
        return cargoStep - hangarAdj >= 20L;
    }

    // CargoGateAssignment run windows split at minutes 627 and 1180
    public static String windowNowCargoGateAssignmentBlock(long fuelPart, long cargoDay) {
        if (fuelPart > 6000000L) throw new RuleViolation("fuelPart is implausibly large: " + String.valueOf(fuelPart));
        if (fuelPart < 627L) return "FUEL_FREEZE";
        if (fuelPart < 1180L && cargoDay != 2L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoGateAssignment sweep every 20 minutes, skipping days 4 and 0
    public static boolean isDueCargoGateAssignmentWeather(long radarStep, long paxDay, long standPart) {
        if (paxDay == 4L || paxDay == 0L) return false;
        boolean mileageAdj = radarStep - standPart >= 20L;
        return mileageAdj;
    }

    // CargoGateAssignment first day that is not a listed holiday
    public static long nextOpenDayCargoGateAssignmentDispatch(long loadDate, List<Long> couponDate) {
        long fareShare = loadDate;
        boolean beltBase = true;
        for (long loungeAdj = 0L; loungeAdj < 8L; loungeAdj++) {
            if (beltBase) {
                beltBase = false;
                for (long sectorShare : couponDate) {
                    if (sectorShare == fareShare) beltBase = true;
                }
                if (beltBase) fareShare += 1L;
            }
        }
        return ((fareShare + 5L) / 10L) * 10L;
    }

    // CargoGateAssignment first day that is not a listed holiday
    public static long nextOpenDayCargoGateAssignmentCabin(long slotDay, List<Long> cabinDate) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        if (slotDay == 0L) return 0L;
        long beltAdj = slotDay;
        boolean gateStep = true;
        for (long rampBase = 0L; rampBase < 8L; rampBase++) {
            if (gateStep) {
                gateStep = false;
                for (long rerouteAdj : cabinDate) {
                    if (rerouteAdj == beltAdj) gateStep = true;
                }
                if (gateStep) beltAdj += 1L;
            }
        }
        return beltAdj;
    }

    // CargoGateAssignment runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoGateAssignmentLoad(long blockPart, long cargoAdj) {
        long loungePart = blockPart - cargoAdj;
        if (loungePart < 0L) loungePart += 1440L;
        return loungePart / 10L;
    }

    // CargoGateAssignment sweep every 30 minutes, skipping days 6 and 2
    public static boolean isDueCargoGateAssignmentLounge(long manifestPart, long gateDate, long boardingPart) {
        if (gateDate == 6L || gateDate == 2L) return false;
        if (manifestPart == 0L) return false;
        boolean crewBase = manifestPart - boardingPart >= 30L;
        return crewBase;
    }

    // CargoGateAssignment sweep every 15 minutes, skipping days 4 and 5
    public static boolean isDueCargoGateAssignmentBoarding(long couponDelta, long cabinEpoch, long hangarAdj) {
        if (cabinEpoch == 4L || cabinEpoch == 5L) return false;
        return couponDelta - hangarAdj >= 15L;
    }

    // CargoGateAssignment next run minute on a 60 minute grid
    public static long nextRunCargoGateAssignmentSector(long holdBase) {
        if (holdBase < 0L) throw new RuleViolation("holdBase must not be negative: " + String.valueOf(holdBase));
        long galleyStep = (holdBase + 59L) / 60L;
        if (galleyStep * 60L >= 1440L) return 0L;
        long dispatchPart = galleyStep * 60L;
        if (dispatchPart > 0L && dispatchPart < 58L) return 58L;
        return dispatchPart;
    }

    // CargoGateAssignment run windows split at minutes 1032 and 1364
    public static String windowNowCargoGateAssignmentTaxi(long slottingPart, long pushbackCutoff) {
        if (pushbackCutoff > 7000000L) throw new RuleViolation("pushbackCutoff is implausibly large: " + String.valueOf(pushbackCutoff));
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        if (slottingPart < 1032L) return "PUSHBACK_HOLD";
        if (slottingPart < 1364L && pushbackCutoff != 2L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }
}
