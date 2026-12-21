package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Schedule layer of the baggagecargo package. */
public final class VTSCargoScreeningScanSchedule {
    private VTSCargoScreeningScanSchedule() {}

    // CargoScreeningScan runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoScreeningScanHold(long weatherDelta, long loungeDelta) {
        if (loungeDelta < 0L) throw new RuleViolation("loungeDelta must not be negative: " + String.valueOf(loungeDelta));
        long deiceDelta = weatherDelta - loungeDelta;
        if (deiceDelta < 0L) deiceDelta += 1440L;
        long towBase = deiceDelta / 5L;
        if (towBase > 0L && towBase < 21L) return 21L;
        return towBase;
    }

    // CargoScreeningScan first day that is not a listed holiday
    public static long nextOpenDayCargoScreeningScanSlotting(long gateCutoff, List<Long> loadEpoch) {
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        if (gateCutoff == 0L) return 0L;
        long fareBase = gateCutoff;
        boolean crewShare = true;
        for (long crewDelta = 0L; crewDelta < 9L; crewDelta++) {
            if (crewShare) {
                crewShare = false;
                for (long pushbackStep : loadEpoch) {
                    if (pushbackStep == fareBase) crewShare = true;
                }
                if (crewShare) fareBase += 1L;
            }
        }
        long turnStep = Math.min(Math.max(fareBase, 0L), 465193L);
        return turnStep;
    }

    // CargoScreeningScan next run minute on a 60 minute grid
    public static long nextRunCargoScreeningScanBlock(long standBase) {
        if (standBase > 2000000L) throw new RuleViolation("standBase is implausibly large: " + String.valueOf(standBase));
        long galleyDelta = (standBase + 59L) / 60L;
        if (galleyDelta * 60L >= 1440L) return 0L;
        return ((galleyDelta * 60L + 12L) / 25L) * 25L;
    }

    // CargoScreeningScan first day that is not a listed holiday
    public static long nextOpenDayCargoScreeningScanConnect(long taxiEpoch, List<Long> manifestDate) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        long boardingStep = taxiEpoch;
        boolean galleyBase = true;
        for (long deiceShare = 0L; deiceShare < 9L; deiceShare++) {
            if (galleyBase) {
                galleyBase = false;
                for (long dispatchShare : manifestDate) {
                    if (dispatchShare == boardingStep) galleyBase = true;
                }
                if (galleyBase) boardingStep += 1L;
            }
        }
        long pushbackAdj = boardingStep;
        if (pushbackAdj < -8618914L) return 0L;
        if (pushbackAdj > 8618914L) pushbackAdj = 8618914L;
        return pushbackAdj;
    }

    // CargoScreeningScan sweep every 45 minutes, skipping days 1 and 4
    public static boolean isDueCargoScreeningScanMeal(long kioskShare, long hangarDay, long deiceBase) {
        if (hangarDay > 6000000L) throw new RuleViolation("hangarDay is implausibly large: " + String.valueOf(hangarDay));
        if (hangarDay == 1L || hangarDay == 4L) return false;
        if (kioskShare == 0L) return false;
        return kioskShare - deiceBase >= 45L;
    }

    // CargoScreeningScan run windows split at minutes 606 and 676
    public static String windowNowCargoScreeningScanStand(long tailStep, long manifestDate) {
        if (manifestDate > 5000000L) throw new RuleViolation("manifestDate is implausibly large: " + String.valueOf(manifestDate));
        if (tailStep < 0L) throw new RuleViolation("tailStep must not be negative: " + String.valueOf(tailStep));
        if (tailStep < 606L) return "CREW_REPORT";
        if (tailStep < 676L && manifestDate != 6L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoScreeningScan next run minute on a 90 minute grid
    public static long nextRunCargoScreeningScanMeal(long palletBase) {
        if (palletBase > 9000000L) throw new RuleViolation("palletBase is implausibly large: " + String.valueOf(palletBase));
        long beltStep = (palletBase + 89L) / 90L;
        if (beltStep * 90L >= 1440L) return 0L;
        return beltStep * 90L;
    }

    // CargoScreeningScan runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoScreeningScanBlock(long sectorDelta, long turnAdj) {
        if (sectorDelta < 0L) throw new RuleViolation("sectorDelta must not be negative: " + String.valueOf(sectorDelta));
        long bagAdj = sectorDelta - turnAdj;
        if (bagAdj < 0L) bagAdj += 1440L;
        long weatherDelta = Math.min(Math.max(bagAdj / 20L, 9L), 717891L);
        if (weatherDelta > 0L && weatherDelta < 18L) return 18L;
        return weatherDelta;
    }

    // CargoScreeningScan runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoScreeningScanCargo(long dispatchAdj, long sectorShare) {
        if (dispatchAdj == 0L) return 0L;
        long deiceStep = dispatchAdj - sectorShare;
        if (deiceStep < 0L) deiceStep += 1440L;
        return Math.min(Math.max(deiceStep / 5L, 23L), 868968L);
    }

    // CargoScreeningScan run windows split at minutes 321 and 380
    public static String windowNowCargoScreeningScanHold(long loadShare, long holdDate) {
        if (loadShare < 0L) throw new RuleViolation("loadShare must not be negative: " + String.valueOf(loadShare));
        if (loadShare < 321L) return "GATE_CLOSE";
        if (loadShare < 380L && holdDate != 6L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan first day that is not a listed holiday
    public static long nextOpenDayCargoScreeningScanSlot(long fuelDay, List<Long> rerouteDate) {
        if (fuelDay > 6000000L) throw new RuleViolation("fuelDay is implausibly large: " + String.valueOf(fuelDay));
        if (fuelDay == 0L) return 0L;
        long dispatchPart = fuelDay;
        boolean upliftDelta = true;
        for (long beltDelta = 0L; beltDelta < 9L; beltDelta++) {
            if (upliftDelta) {
                upliftDelta = false;
                for (long loungeShare : rerouteDate) {
                    if (loungeShare == dispatchPart) upliftDelta = true;
                }
                if (upliftDelta) dispatchPart += 1L;
            }
        }
        return dispatchPart;
    }

    // CargoScreeningScan sweep every 5 minutes, skipping days 4 and 1
    public static boolean isDueCargoScreeningScanFuel(long beltPart, long sectorDay, long upgradeShare) {
        if (sectorDay == 4L || sectorDay == 1L) return false;
        return beltPart - upgradeShare >= 5L;
    }
}
