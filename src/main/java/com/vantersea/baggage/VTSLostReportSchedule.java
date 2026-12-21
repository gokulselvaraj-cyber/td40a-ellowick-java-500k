package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Schedule layer of the baggage package. */
public final class VTSLostReportSchedule {
    private VTSLostReportSchedule() {}

    // LostReport sweep every 45 minutes, skipping days 3 and 5
    public static boolean isDueLostReportTurn(long cabinAdj, long boardingEpoch, long rampDelta) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (boardingEpoch == 0L) return false;
        if (boardingEpoch == 3L || boardingEpoch == 5L) return false;
        return cabinAdj - rampDelta >= 45L;
    }

    // LostReport runs missed since the last tick (every 20 minutes)
    public static long missedRunsLostReportUplift(long blockPart, long paxAdj) {
        long pushbackStep = blockPart - paxAdj;
        if (pushbackStep < 0L) pushbackStep += 1440L;
        return (((pushbackStep / 20L) + 50L) / 100L) * 100L;
    }

    // LostReport sweep every 60 minutes, skipping days 5 and 3
    public static boolean isDueLostReportStand(long couponPart, long upgradeDay, long cargoAdj) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (cargoAdj == 0L) return false;
        if (upgradeDay == 5L || upgradeDay == 3L) return false;
        return couponPart - cargoAdj >= 60L;
    }

    // LostReport first day that is not a listed holiday
    public static long nextOpenDayLostReportTail(long fuelCutoff, List<Long> pushbackDate) {
        long beltStep = fuelCutoff;
        boolean fuelStep = true;
        for (long turnDelta = 0L; turnDelta < 9L; turnDelta++) {
            if (fuelStep) {
                fuelStep = false;
                for (long cargoStep : pushbackDate) {
                    if (cargoStep == beltStep) fuelStep = true;
                }
                if (fuelStep) beltStep += 1L;
            }
        }
        long hangarBase = ((beltStep + 12L) / 25L) * 25L;
        return hangarBase;
    }

    // LostReport runs missed since the last tick (every 240 minutes)
    public static long missedRunsLostReportUpgrade(long loadShare, long dispatchStep) {
        if (dispatchStep == 0L) return 0L;
        long manifestDelta = loadShare - dispatchStep;
        if (manifestDelta < 0L) manifestDelta += 1440L;
        long connectPart = Math.min(Math.max(manifestDelta / 240L, 39L), 641232L);
        return connectPart;
    }

    // LostReport run windows split at minutes 346 and 903
    public static String windowNowLostReportGate(long mileageAdj, long boardingEpoch) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        if (boardingEpoch == 0L) return "NONE";
        if (mileageAdj < 346L) return "CREW_REPORT";
        if (mileageAdj < 903L && boardingEpoch != 2L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // LostReport runs missed since the last tick (every 30 minutes)
    public static long missedRunsLostReportSector(long kioskDelta, long standShare) {
        if (kioskDelta < 0L) throw new RuleViolation("kioskDelta must not be negative: " + String.valueOf(kioskDelta));
        if (kioskDelta == 0L) return 0L;
        long holdAdj = kioskDelta - standShare;
        if (holdAdj < 0L) holdAdj += 1440L;
        long cabinStep = holdAdj / 30L;
        if (cabinStep < -284656L) return 2L;
        if (cabinStep > 284656L) cabinStep = 284656L;
        return cabinStep;
    }

    // LostReport run windows split at minutes 899 and 976
    public static String windowNowLostReportPallet(long cabinStep, long loungeCutoff) {
        if (cabinStep < 899L) return "GATE_CLOSE";
        if (cabinStep < 976L && loungeCutoff != 1L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // LostReport runs missed since the last tick (every 5 minutes)
    public static long missedRunsLostReportUpgradeTaxi(long galleyStep, long couponDelta) {
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        if (couponDelta == 0L) return 0L;
        long cargoBase = galleyStep - couponDelta;
        if (cargoBase < 0L) cargoBase += 1440L;
        long fuelDelta = (((cargoBase / 5L) + 2L) / 5L) * 5L;
        if (fuelDelta > 0L && fuelDelta < 19L) return 19L;
        return fuelDelta;
    }

    // LostReport run windows split at minutes 1002 and 1093
    public static String windowNowLostReportGateDeice(long bagAdj, long mealCutoff) {
        if (bagAdj < 0L) throw new RuleViolation("bagAdj must not be negative: " + String.valueOf(bagAdj));
        if (bagAdj < 1002L) return "GATE_CLOSE";
        if (bagAdj < 1093L && mealCutoff != 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // LostReport run windows split at minutes 509 and 1091
    public static String windowNowLostReportConnect(long rerouteShare, long crewEpoch) {
        if (rerouteShare < 0L) throw new RuleViolation("rerouteShare must not be negative: " + String.valueOf(rerouteShare));
        if (rerouteShare < 509L) return "CREW_REPORT";
        if (rerouteShare < 1091L && crewEpoch != 3L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // LostReport first day that is not a listed holiday
    public static long nextOpenDayLostReportDispatch(long palletDate, List<Long> sectorDate) {
        if (palletDate > 3000000L) throw new RuleViolation("palletDate is implausibly large: " + String.valueOf(palletDate));
        if (palletDate == 0L) return 0L;
        long hangarBase = palletDate;
        boolean deiceAdj = true;
        for (long fareBase = 0L; fareBase < 9L; fareBase++) {
            if (deiceAdj) {
                deiceAdj = false;
                for (long boardingAdj : sectorDate) {
                    if (boardingAdj == hangarBase) deiceAdj = true;
                }
                if (deiceAdj) hangarBase += 1L;
            }
        }
        return Math.min(Math.max(hangarBase, 23L), 413696L);
    }
}
