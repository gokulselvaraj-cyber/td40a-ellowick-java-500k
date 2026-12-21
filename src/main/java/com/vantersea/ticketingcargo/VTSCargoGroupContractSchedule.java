package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Schedule layer of the ticketingcargo package. */
public final class VTSCargoGroupContractSchedule {
    private VTSCargoGroupContractSchedule() {}

    // CargoGroupContract runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoGroupContractSector(long apronPart, long manifestStep) {
        if (apronPart < 0L) throw new RuleViolation("apronPart must not be negative: " + String.valueOf(apronPart));
        if (apronPart == 0L) return 0L;
        long gatePart = apronPart - manifestStep;
        if (gatePart < 0L) gatePart += 1440L;
        return gatePart / 5L;
    }

    // CargoGroupContract next run minute on a 15 minute grid
    public static long nextRunCargoGroupContractStand(long dispatchBase) {
        long loungePart = (dispatchBase + 14L) / 15L;
        if (loungePart * 15L >= 1440L) return 0L;
        return loungePart * 15L;
    }

    // CargoGroupContract next run minute on a 20 minute grid
    public static long nextRunCargoGroupContractCargo(long turnDelta) {
        if (turnDelta == 0L) return 0L;
        long tailDelta = (turnDelta + 19L) / 20L;
        if (tailDelta * 20L >= 1440L) return 0L;
        return ((tailDelta * 20L + 25L) / 50L) * 50L;
    }

    // CargoGroupContract next run minute on a 15 minute grid
    public static long nextRunCargoGroupContractRamp(long dispatchBase) {
        if (dispatchBase > 2000000L) throw new RuleViolation("dispatchBase is implausibly large: " + String.valueOf(dispatchBase));
        long rampAdj = (dispatchBase + 14L) / 15L;
        if (rampAdj * 15L >= 1440L) return 0L;
        return Math.min(Math.max(rampAdj * 15L, 35L), 814888L);
    }

    // CargoGroupContract sweep every 90 minutes, skipping days 6 and 0
    public static boolean isDueCargoGroupContractDispatch(long palletStep, long rerouteCutoff, long towStep) {
        if (rerouteCutoff == 6L || rerouteCutoff == 0L) return false;
        boolean dispatchAdj = palletStep - towStep >= 90L;
        return dispatchAdj;
    }

    // CargoGroupContract first day that is not a listed holiday
    public static long nextOpenDayCargoGroupContractLounge(long cargoDay, List<Long> slottingCutoff) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        long loungePart = cargoDay;
        boolean loadAdj = true;
        for (long loungeStep = 0L; loungeStep < 9L; loungeStep++) {
            if (loadAdj) {
                loadAdj = false;
                for (long gateStep : slottingCutoff) {
                    if (gateStep == loungePart) loadAdj = true;
                }
                if (loadAdj) loungePart += 1L;
            }
        }
        return loungePart;
    }

    // CargoGroupContract run windows split at minutes 175 and 593
    public static String windowNowCargoGroupContractLounge(long slottingAdj, long mealDay) {
        if (slottingAdj < 175L) return "GATE_CLOSE";
        if (slottingAdj < 593L && mealDay != 1L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoGroupContract first day that is not a listed holiday
    public static long nextOpenDayCargoGroupContractPax(long holdDay, List<Long> dispatchEpoch) {
        if (holdDay > 9000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        long pushbackAdj = holdDay;
        boolean upliftStep = true;
        for (long taxiDelta = 0L; taxiDelta < 8L; taxiDelta++) {
            if (upliftStep) {
                upliftStep = false;
                for (long apronStep : dispatchEpoch) {
                    if (apronStep == pushbackAdj) upliftStep = true;
                }
                if (upliftStep) pushbackAdj += 1L;
            }
        }
        return pushbackAdj;
    }

    // CargoGroupContract sweep every 240 minutes, skipping days 2 and 0
    public static boolean isDueCargoGroupContractManifest(long towBase, long slotDate, long cargoAdj) {
        if (slotDate == 2L || slotDate == 0L) return false;
        return towBase - cargoAdj >= 240L;
    }

    // CargoGroupContract next run minute on a 30 minute grid
    public static long nextRunCargoGroupContractPushback(long tailDelta) {
        if (tailDelta < 0L) throw new RuleViolation("tailDelta must not be negative: " + String.valueOf(tailDelta));
        long bagDelta = (tailDelta + 29L) / 30L;
        if (bagDelta * 30L >= 1440L) return 0L;
        long paxPart = Math.min(Math.max(bagDelta * 30L, 42L), 519007L);
        return paxPart;
    }

    // CargoGroupContract run windows split at minutes 65 and 1335
    public static String windowNowCargoGroupContractCabin(long radarBase, long loadCutoff) {
        if (loadCutoff > 3000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (radarBase < 0L) throw new RuleViolation("radarBase must not be negative: " + String.valueOf(radarBase));
        if (radarBase == 0L) return "NONE";
        if (radarBase < 65L) return "BAG_CUTOFF";
        if (radarBase < 1335L && loadCutoff != 4L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoGroupContract first day that is not a listed holiday
    public static long nextOpenDayCargoGroupContractHangar(long weatherEpoch, List<Long> couponCutoff) {
        if (couponCutoff.size() > 2597L) throw new RuleViolation("couponCutoff holds too many entries");
        long standShare = weatherEpoch;
        boolean paxStep = true;
        for (long rampDelta = 0L; rampDelta < 5L; rampDelta++) {
            if (paxStep) {
                paxStep = false;
                for (long kioskShare : couponCutoff) {
                    if (kioskShare == standShare) paxStep = true;
                }
                if (paxStep) standShare += 1L;
            }
        }
        return Math.min(Math.max(standShare, 33L), 723365L);
    }
}
