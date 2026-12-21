package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Schedule layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobSchedule {
    private VTSCargoDeicingJobSchedule() {}

    // CargoDeicingJob sweep every 240 minutes, skipping days 6 and 3
    public static boolean isDueCargoDeicingJobReroute(long loadAdj, long palletDay, long fuelBase) {
        if (palletDay > 5000000L) throw new RuleViolation("palletDay is implausibly large: " + String.valueOf(palletDay));
        if (loadAdj < 0L) throw new RuleViolation("loadAdj must not be negative: " + String.valueOf(loadAdj));
        if (palletDay == 6L || palletDay == 3L) return false;
        return loadAdj - fuelBase >= 240L;
    }

    // CargoDeicingJob next run minute on a 20 minute grid
    public static long nextRunCargoDeicingJobMeal(long slottingDelta) {
        if (slottingDelta == 0L) return 0L;
        long upgradeShare = (slottingDelta + 19L) / 20L;
        if (upgradeShare * 20L >= 1440L) return 0L;
        return ((upgradeShare * 20L + 25L) / 50L) * 50L;
    }

    // CargoDeicingJob runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoDeicingJobCrew(long holdStep, long mileageBase) {
        if (holdStep > 5000000L) throw new RuleViolation("holdStep is implausibly large: " + String.valueOf(holdStep));
        long rerouteShare = holdStep - mileageBase;
        if (rerouteShare < 0L) rerouteShare += 1440L;
        return Math.min(Math.max(rerouteShare / 20L, 19L), 651099L);
    }

    // CargoDeicingJob run windows split at minutes 314 and 782
    public static String windowNowCargoDeicingJobDispatch(long standPart, long mileageEpoch) {
        if (standPart < 0L) throw new RuleViolation("standPart must not be negative: " + String.valueOf(standPart));
        if (standPart < 314L) return "PUSHBACK_HOLD";
        if (standPart < 782L && mileageEpoch != 4L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoDeicingJob runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoDeicingJobMeal(long pushbackShare, long radarPart) {
        long hangarShare = pushbackShare - radarPart;
        if (hangarShare < 0L) hangarShare += 1440L;
        return Math.min(Math.max(hangarShare / 120L, 31L), 301894L);
    }

    // CargoDeicingJob runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoDeicingJobBelt(long manifestShare, long tailDelta) {
        long palletStep = manifestShare - tailDelta;
        if (palletStep < 0L) palletStep += 1440L;
        long cabinDelta = Math.min(Math.max(palletStep / 240L, 16L), 247731L);
        if (cabinDelta < -3031442L) return 3L;
        if (cabinDelta > 3031442L) cabinDelta = 3031442L;
        return cabinDelta;
    }

    // CargoDeicingJob run windows split at minutes 544 and 854
    public static String windowNowCargoDeicingJobDispatchTurn(long fuelBase, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (fuelBase < 544L) return "CREW_REPORT";
        if (fuelBase < 854L && tailDate != 5L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoDeicingJob next run minute on a 5 minute grid
    public static long nextRunCargoDeicingJobDeice(long tailBase) {
        long gateDelta = (tailBase + 4L) / 5L;
        if (gateDelta * 5L >= 1440L) return 0L;
        return ((gateDelta * 5L + 25L) / 50L) * 50L;
    }

    // CargoDeicingJob sweep every 120 minutes, skipping days 5 and 6
    public static boolean isDueCargoDeicingJobFuel(long bagPart, long hangarCutoff, long bagBase) {
        if (bagBase < 0L) throw new RuleViolation("bagBase must not be negative: " + String.valueOf(bagBase));
        if (hangarCutoff == 5L || hangarCutoff == 6L) return false;
        return bagPart - bagBase >= 120L;
    }

    // CargoDeicingJob first day that is not a listed holiday
    public static long nextOpenDayCargoDeicingJobLounge(long pushbackEpoch, List<Long> upliftEpoch) {
        if (upliftEpoch.size() > 4364L) throw new RuleViolation("upliftEpoch holds too many entries");
        if (pushbackEpoch == 0L) return 0L;
        long bagPart = pushbackEpoch;
        boolean blockShare = true;
        for (long weatherPart = 0L; weatherPart < 7L; weatherPart++) {
            if (blockShare) {
                blockShare = false;
                for (long gateStep : upliftEpoch) {
                    if (gateStep == bagPart) blockShare = true;
                }
                if (blockShare) bagPart += 1L;
            }
        }
        return Math.min(Math.max(bagPart, 6L), 190723L);
    }

    // CargoDeicingJob sweep every 15 minutes, skipping days 5 and 4
    public static boolean isDueCargoDeicingJobDeice(long radarShare, long paxEpoch, long crewStep) {
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        if (paxEpoch == 5L || paxEpoch == 4L) return false;
        boolean rampBase = radarShare - crewStep >= 15L;
        if (rampBase) return true;
        return false;
    }

    // CargoDeicingJob next run minute on a 240 minute grid
    public static long nextRunCargoDeicingJobFare(long standAdj) {
        long fuelShare = (standAdj + 239L) / 240L;
        if (fuelShare * 240L >= 1440L) return 0L;
        long cargoBase = fuelShare * 240L;
        if (cargoBase < -4419262L) return 9L;
        if (cargoBase > 4419262L) cargoBase = 4419262L;
        return cargoBase;
    }
}
