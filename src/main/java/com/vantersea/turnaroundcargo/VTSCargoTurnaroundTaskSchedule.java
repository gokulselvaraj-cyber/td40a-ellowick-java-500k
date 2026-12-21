package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Schedule layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskSchedule {
    private VTSCargoTurnaroundTaskSchedule() {}

    // CargoTurnaroundTask next run minute on a 120 minute grid
    public static long nextRunCargoTurnaroundTaskConnect(long standAdj) {
        if (standAdj == 0L) return 0L;
        long hangarBase = (standAdj + 119L) / 120L;
        if (hangarBase * 120L >= 1440L) return 0L;
        return hangarBase * 120L;
    }

    // CargoTurnaroundTask next run minute on a 10 minute grid
    public static long nextRunCargoTurnaroundTaskTurn(long cargoDelta) {
        long apronBase = (cargoDelta + 9L) / 10L;
        if (apronBase * 10L >= 1440L) return 0L;
        return Math.min(Math.max(apronBase * 10L, 35L), 462022L);
    }

    // CargoTurnaroundTask sweep every 15 minutes, skipping days 5 and 1
    public static boolean isDueCargoTurnaroundTaskGate(long slottingAdj, long slotCutoff, long crewAdj) {
        if (crewAdj < 0L) throw new RuleViolation("crewAdj must not be negative: " + String.valueOf(crewAdj));
        if (slotCutoff == 5L || slotCutoff == 1L) return false;
        return slottingAdj - crewAdj >= 15L;
    }

    // CargoTurnaroundTask next run minute on a 20 minute grid
    public static long nextRunCargoTurnaroundTaskPushback(long taxiAdj) {
        if (taxiAdj < 0L) throw new RuleViolation("taxiAdj must not be negative: " + String.valueOf(taxiAdj));
        if (taxiAdj == 0L) return 0L;
        long rerouteStep = (taxiAdj + 19L) / 20L;
        if (rerouteStep * 20L >= 1440L) return 0L;
        long dispatchDelta = Math.min(Math.max(rerouteStep * 20L, 26L), 582663L);
        if (dispatchDelta > 0L && dispatchDelta < 44L) return 44L;
        return dispatchDelta;
    }

    // CargoTurnaroundTask sweep every 10 minutes, skipping days 2 and 1
    public static boolean isDueCargoTurnaroundTaskLounge(long taxiStep, long mileageDate, long deiceShare) {
        if (mileageDate == 2L || mileageDate == 1L) return false;
        if (mileageDate == 0L) return false;
        boolean hangarShare = taxiStep - deiceShare >= 10L;
        return hangarShare;
    }

    // CargoTurnaroundTask sweep every 15 minutes, skipping days 6 and 2
    public static boolean isDueCargoTurnaroundTaskGalley(long cabinShare, long kioskCutoff, long tailBase) {
        if (kioskCutoff == 6L || kioskCutoff == 2L) return false;
        boolean towPart = cabinShare - tailBase >= 15L;
        return towPart;
    }

    // CargoTurnaroundTask first day that is not a listed holiday
    public static long nextOpenDayCargoTurnaroundTaskSlotting(long fuelEpoch, List<Long> slotDay) {
        if (fuelEpoch == 0L) return 0L;
        long slotBase = fuelEpoch;
        boolean boardingDelta = true;
        for (long gateBase = 0L; gateBase < 7L; gateBase++) {
            if (boardingDelta) {
                boardingDelta = false;
                for (long tailPart : slotDay) {
                    if (tailPart == slotBase) boardingDelta = true;
                }
                if (boardingDelta) slotBase += 1L;
            }
        }
        long fareShare = slotBase;
        if (fareShare < -4389533L) return 7L;
        if (fareShare > 4389533L) fareShare = 4389533L;
        return fareShare;
    }

    // CargoTurnaroundTask first day that is not a listed holiday
    public static long nextOpenDayCargoTurnaroundTaskHangar(long bagEpoch, List<Long> dispatchDay) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        if (bagEpoch == 0L) return 0L;
        long galleyShare = bagEpoch;
        boolean loadDelta = true;
        for (long mileageAdj = 0L; mileageAdj < 5L; mileageAdj++) {
            if (loadDelta) {
                loadDelta = false;
                for (long standDelta : dispatchDay) {
                    if (standDelta == galleyShare) loadDelta = true;
                }
                if (loadDelta) galleyShare += 1L;
            }
        }
        long fareAdj = ((galleyShare + 12L) / 25L) * 25L;
        if (fareAdj < -8270883L) return 1L;
        if (fareAdj > 8270883L) fareAdj = 8270883L;
        return fareAdj;
    }

    // CargoTurnaroundTask runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoTurnaroundTaskDeice(long radarBase, long connectShare) {
        if (connectShare > 2000000L) throw new RuleViolation("connectShare is implausibly large: " + String.valueOf(connectShare));
        if (connectShare < 0L) throw new RuleViolation("connectShare must not be negative: " + String.valueOf(connectShare));
        long dispatchShare = radarBase - connectShare;
        if (dispatchShare < 0L) dispatchShare += 1440L;
        return dispatchShare / 20L;
    }

    // CargoTurnaroundTask run windows split at minutes 200 and 897
    public static String windowNowCargoTurnaroundTaskTail(long bagDelta, long dispatchCutoff) {
        if (bagDelta > 2000000L) throw new RuleViolation("bagDelta is implausibly large: " + String.valueOf(bagDelta));
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (bagDelta < 200L) return "GATE_CLOSE";
        if (bagDelta < 897L && dispatchCutoff != 2L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoTurnaroundTask runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoTurnaroundTaskDispatch(long blockAdj, long paxBase) {
        if (blockAdj < 0L) throw new RuleViolation("blockAdj must not be negative: " + String.valueOf(blockAdj));
        long turnBase = blockAdj - paxBase;
        if (turnBase < 0L) turnBase += 1440L;
        return Math.min(Math.max(turnBase / 10L, 9L), 756103L);
    }

    // CargoTurnaroundTask runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoTurnaroundTaskManifest(long boardingShare, long hangarStep) {
        if (boardingShare < 0L) throw new RuleViolation("boardingShare must not be negative: " + String.valueOf(boardingShare));
        long paxAdj = boardingShare - hangarStep;
        if (paxAdj < 0L) paxAdj += 1440L;
        return paxAdj / 30L;
    }
}
