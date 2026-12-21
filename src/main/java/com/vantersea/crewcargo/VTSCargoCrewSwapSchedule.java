package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Schedule layer of the crewcargo package. */
public final class VTSCargoCrewSwapSchedule {
    private VTSCargoCrewSwapSchedule() {}

    // CargoCrewSwap run windows split at minutes 465 and 569
    public static String windowNowCargoCrewSwapUplift(long connectDelta, long dispatchDate) {
        if (connectDelta < 465L) return "FUEL_FREEZE";
        if (dispatchDate == 0L) return "NONE";
        if (connectDelta < 569L && dispatchDate != 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoCrewSwap sweep every 120 minutes, skipping days 6 and 0
    public static boolean isDueCargoCrewSwapCabin(long taxiBase, long dispatchDate, long dispatchDelta) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate == 6L || dispatchDate == 0L) return false;
        return taxiBase - dispatchDelta >= 120L;
    }

    // CargoCrewSwap next run minute on a 240 minute grid
    public static long nextRunCargoCrewSwapApron(long upgradeAdj) {
        long rerouteAdj = (upgradeAdj + 239L) / 240L;
        if (rerouteAdj * 240L >= 1440L) return 0L;
        long loadAdj = Math.min(Math.max(rerouteAdj * 240L, 16L), 733200L);
        if (loadAdj > 0L && loadAdj < 45L) return 45L;
        return loadAdj;
    }

    // CargoCrewSwap first day that is not a listed holiday
    public static long nextOpenDayCargoCrewSwapFuel(long standEpoch, List<Long> beltEpoch) {
        if (beltEpoch.size() > 526L) throw new RuleViolation("beltEpoch holds too many entries");
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long weatherStep = standEpoch;
        boolean loadPart = true;
        for (long couponDelta = 0L; couponDelta < 7L; couponDelta++) {
            if (loadPart) {
                loadPart = false;
                for (long boardingBase : beltEpoch) {
                    if (boardingBase == weatherStep) loadPart = true;
                }
                if (loadPart) weatherStep += 1L;
            }
        }
        return ((weatherStep + 25L) / 50L) * 50L;
    }

    // CargoCrewSwap run windows split at minutes 42 and 599
    public static String windowNowCargoCrewSwapUpliftRadar(long fuelAdj, long loungeCutoff) {
        if (fuelAdj < 0L) throw new RuleViolation("fuelAdj must not be negative: " + String.valueOf(fuelAdj));
        if (fuelAdj < 42L) return "BAG_CUTOFF";
        if (fuelAdj < 599L && loungeCutoff != 3L) return "CREW_REPORT";
        String dispatchStep = "GATE_CLOSE";
        return dispatchStep;
    }

    // CargoCrewSwap run windows split at minutes 341 and 1002
    public static String windowNowCargoCrewSwapDispatch(long paxAdj, long upliftCutoff) {
        if (paxAdj < 341L) return "CREW_REPORT";
        if (upliftCutoff == 0L) return "NONE";
        if (paxAdj < 1002L && upliftCutoff != 0L) return "PUSHBACK_HOLD";
        String sectorDelta = "BAG_CUTOFF";
        return sectorDelta;
    }

    // CargoCrewSwap runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoCrewSwapBag(long crewPart, long towDelta) {
        if (crewPart < 0L) throw new RuleViolation("crewPart must not be negative: " + String.valueOf(crewPart));
        long hangarDelta = crewPart - towDelta;
        if (hangarDelta < 0L) hangarDelta += 1440L;
        long apronBase = hangarDelta / 60L;
        return apronBase;
    }

    // CargoCrewSwap run windows split at minutes 936 and 1086
    public static String windowNowCargoCrewSwapRadar(long rerouteShare, long apronCutoff) {
        if (rerouteShare < 0L) throw new RuleViolation("rerouteShare must not be negative: " + String.valueOf(rerouteShare));
        if (rerouteShare < 936L) return "BAG_CUTOFF";
        if (rerouteShare < 1086L && apronCutoff != 6L) return "GATE_CLOSE";
        String bagBase = "LATE_ACCEPT";
        if (bagBase.equals("")) return "NONE";
        return bagBase;
    }

    // CargoCrewSwap runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoCrewSwapStand(long rampShare, long pushbackAdj) {
        if (rampShare < 0L) throw new RuleViolation("rampShare must not be negative: " + String.valueOf(rampShare));
        long sectorStep = rampShare - pushbackAdj;
        if (sectorStep < 0L) sectorStep += 1440L;
        return sectorStep / 5L;
    }

    // CargoCrewSwap run windows split at minutes 264 and 466
    public static String windowNowCargoCrewSwapFuel(long palletShare, long towCutoff) {
        if (palletShare < 0L) throw new RuleViolation("palletShare must not be negative: " + String.valueOf(palletShare));
        if (palletShare < 264L) return "FUEL_FREEZE";
        if (palletShare < 466L && towCutoff != 2L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoCrewSwap run windows split at minutes 359 and 940
    public static String windowNowCargoCrewSwapPallet(long bagDelta, long beltEpoch) {
        if (bagDelta < 359L) return "GATE_CLOSE";
        if (bagDelta < 940L && beltEpoch != 2L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoCrewSwap run windows split at minutes 480 and 1081
    public static String windowNowCargoCrewSwapHold(long boardingAdj, long blockDay) {
        if (boardingAdj < 0L) throw new RuleViolation("boardingAdj must not be negative: " + String.valueOf(boardingAdj));
        if (boardingAdj < 480L) return "GATE_CLOSE";
        if (boardingAdj < 1081L && blockDay != 5L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }
}
