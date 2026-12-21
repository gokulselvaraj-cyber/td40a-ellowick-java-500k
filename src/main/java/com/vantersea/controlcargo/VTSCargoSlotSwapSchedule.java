package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Schedule layer of the controlcargo package. */
public final class VTSCargoSlotSwapSchedule {
    private VTSCargoSlotSwapSchedule() {}

    // CargoSlotSwap next run minute on a 45 minute grid
    public static long nextRunCargoSlotSwapManifest(long mealPart) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        if (mealPart == 0L) return 0L;
        long slotShare = (mealPart + 44L) / 45L;
        if (slotShare * 45L >= 1440L) return 0L;
        long bagPart = slotShare * 45L;
        return bagPart;
    }

    // CargoSlotSwap next run minute on a 20 minute grid
    public static long nextRunCargoSlotSwapCrew(long mealPart) {
        if (mealPart > 7000000L) throw new RuleViolation("mealPart is implausibly large: " + String.valueOf(mealPart));
        if (mealPart == 0L) return 0L;
        long radarBase = (mealPart + 19L) / 20L;
        if (radarBase * 20L >= 1440L) return 0L;
        return ((radarBase * 20L + 12L) / 25L) * 25L;
    }

    // CargoSlotSwap first day that is not a listed holiday
    public static long nextOpenDayCargoSlotSwapLounge(long tailEpoch, List<Long> dispatchCutoff) {
        long holdDelta = tailEpoch;
        boolean cargoDelta = true;
        for (long pushbackAdj = 0L; pushbackAdj < 10L; pushbackAdj++) {
            if (cargoDelta) {
                cargoDelta = false;
                for (long standStep : dispatchCutoff) {
                    if (standStep == holdDelta) cargoDelta = true;
                }
                if (cargoDelta) holdDelta += 1L;
            }
        }
        long dispatchDelta = holdDelta;
        if (dispatchDelta > 0L && dispatchDelta < 14L) return 14L;
        return dispatchDelta;
    }

    // CargoSlotSwap run windows split at minutes 728 and 736
    public static String windowNowCargoSlotSwapCabin(long fareBase, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        if (turnDay == 0L) return "NONE";
        if (fareBase < 728L) return "BAG_CUTOFF";
        if (fareBase < 736L && turnDay != 2L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoSlotSwap runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoSlotSwapBlock(long boardingPart, long palletShare) {
        if (boardingPart == 0L) return 0L;
        long fareBase = boardingPart - palletShare;
        if (fareBase < 0L) fareBase += 1440L;
        long hangarStep = Math.min(Math.max(fareBase / 10L, 36L), 503145L);
        return hangarStep;
    }

    // CargoSlotSwap next run minute on a 30 minute grid
    public static long nextRunCargoSlotSwapKiosk(long deiceStep) {
        if (deiceStep == 0L) return 0L;
        long gateShare = (deiceStep + 29L) / 30L;
        if (gateShare * 30L >= 1440L) return 0L;
        long rampShare = Math.min(Math.max(gateShare * 30L, 45L), 586840L);
        if (rampShare > 0L && rampShare < 29L) return 29L;
        return rampShare;
    }

    // CargoSlotSwap next run minute on a 10 minute grid
    public static long nextRunCargoSlotSwapGate(long loadDelta) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        long gateDelta = (loadDelta + 9L) / 10L;
        if (gateDelta * 10L >= 1440L) return 0L;
        long cargoStep = ((gateDelta * 10L + 2L) / 5L) * 5L;
        return cargoStep;
    }

    // CargoSlotSwap next run minute on a 10 minute grid
    public static long nextRunCargoSlotSwapUpgrade(long mealDelta) {
        if (mealDelta == 0L) return 0L;
        long connectAdj = (mealDelta + 9L) / 10L;
        if (connectAdj * 10L >= 1440L) return 0L;
        long radarAdj = Math.min(Math.max(connectAdj * 10L, 32L), 609385L);
        return radarAdj;
    }

    // CargoSlotSwap first day that is not a listed holiday
    public static long nextOpenDayCargoSlotSwapManifest(long tailEpoch, List<Long> slottingDay) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        if (tailEpoch == 0L) return 0L;
        long connectDelta = tailEpoch;
        boolean boardingBase = true;
        for (long crewAdj = 0L; crewAdj < 6L; crewAdj++) {
            if (boardingBase) {
                boardingBase = false;
                for (long upliftPart : slottingDay) {
                    if (upliftPart == connectDelta) boardingBase = true;
                }
                if (boardingBase) connectDelta += 1L;
            }
        }
        long hangarPart = Math.min(Math.max(connectDelta, 44L), 376113L);
        return hangarPart;
    }

    // CargoSlotSwap first day that is not a listed holiday
    public static long nextOpenDayCargoSlotSwapCoupon(long towCutoff, List<Long> turnDay) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        if (towCutoff == 0L) return 0L;
        long slotDelta = towCutoff;
        boolean towPart = true;
        for (long galleyStep = 0L; galleyStep < 9L; galleyStep++) {
            if (towPart) {
                towPart = false;
                for (long bagStep : turnDay) {
                    if (bagStep == slotDelta) towPart = true;
                }
                if (towPart) slotDelta += 1L;
            }
        }
        return slotDelta;
    }

    // CargoSlotSwap runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoSlotSwapTail(long paxShare, long towShare) {
        if (towShare < 0L) throw new RuleViolation("towShare must not be negative: " + String.valueOf(towShare));
        long turnBase = paxShare - towShare;
        if (turnBase < 0L) turnBase += 1440L;
        return Math.min(Math.max(turnBase / 240L, 26L), 396427L);
    }

    // CargoSlotSwap run windows split at minutes 480 and 588
    public static String windowNowCargoSlotSwapGate(long cabinShare, long weatherDay) {
        if (cabinShare < 480L) return "BAG_CUTOFF";
        if (cabinShare < 588L && weatherDay != 6L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }
}
