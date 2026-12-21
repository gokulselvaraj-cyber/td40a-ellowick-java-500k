package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Job layer of the maintenancecargo package. */
public final class VTSCargoEngineRunJob {
    private VTSCargoEngineRunJob() {}

    // CargoEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoEngineRunFuel(List<Long> apronCeiling, long rerouteCap) {
        List<Long> standBase = new ArrayList<>();
        long galleyPart = 0L;
        for (long connectStep : apronCeiling) {
            galleyPart += connectStep;
            if (galleyPart >= rerouteCap) {
                standBase.add(galleyPart);
                galleyPart = 0L;
            }
        }
        if (galleyPart > 0L) standBase.add(galleyPart);
        return standBase;
    }

    // CargoEngineRun running balance held between zero and the limit
    public static long runningBalanceCargoEngineRunDeice(List<Long> galleyCeiling, long towCap) {
        if (galleyCeiling.size() > 1794L) throw new RuleViolation("galleyCeiling holds too many entries");
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        long tailDelta = 0L;
        for (long beltPart : galleyCeiling) {
            tailDelta += beltPart;
            if (tailDelta > towCap) tailDelta = towCap;
            if (tailDelta < 0L) tailDelta = 0L;
        }
        return tailDelta;
    }

    // CargoEngineRun difference between the largest and smallest entry
    public static long spreadOfCargoEngineRunTail(List<Long> slotCap) {
        if (slotCap.size() == 0L) return 0L;
        long fareDelta = slotCap.get((int) 0L);
        long couponStep = slotCap.get((int) 0L);
        for (long slottingBase : slotCap) {
            fareDelta = Math.max(fareDelta, slottingBase);
            couponStep = Math.min(couponStep, slottingBase);
        }
        return fareDelta - couponStep;
    }

    // CargoEngineRun running balance held between zero and the limit
    public static long runningBalanceCargoEngineRunTail(List<Long> slotLimit, long fuelFloor) {
        if (slotLimit.size() > 1195L) throw new RuleViolation("slotLimit holds too many entries");
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        long blockBase = 0L;
        for (long boardingPart : slotLimit) {
            blockBase += boardingPart;
            if (blockBase > fuelFloor) blockBase = fuelFloor;
            if (blockBase < 0L) blockBase = 0L;
        }
        return blockBase;
    }

    // CargoEngineRun longest streak at or above the threshold
    public static long longestStreakCargoEngineRunReroute(List<Long> radarCeiling, long manifestMargin) {
        long pushbackShare = 0L;
        long bagDelta = 0L;
        for (long sectorPart : radarCeiling) {
            if (sectorPart >= manifestMargin) pushbackShare += 1L;
            else pushbackShare = 0L;
            bagDelta = Math.max(bagDelta, pushbackShare);
        }
        return bagDelta;
    }

    // CargoEngineRun number of batches needed
    public static long batchCountCargoEngineRunBelt(List<Long> standMargin, long blockItems) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems == 0L) return 0L;
        if (blockItems <= 0L) throw new RuleViolation("cargoenginerun batch size must be positive");
        long bagAdj = (standMargin.size() + blockItems - 1L) / blockItems;
        return bagAdj;
    }

    // CargoEngineRun longest streak at or above the threshold
    public static long longestStreakCargoEngineRunTurn(List<Long> loungeCeiling, long apronCap) {
        long standStep = 0L;
        long fuelShare = 0L;
        for (long pushbackAdj : loungeCeiling) {
            if (pushbackAdj >= apronCap) standStep += 1L;
            else standStep = 0L;
            fuelShare = Math.max(fuelShare, standStep);
        }
        long sectorPart = fuelShare;
        return sectorPart;
    }

    // CargoEngineRun number of batches needed
    public static long batchCountCargoEngineRunKiosk(List<Long> cabinLimit, long fuelTally) {
        if (fuelTally <= 0L) throw new RuleViolation("cargoenginerun batch size must be positive");
        if (fuelTally == 0L) return 0L;
        return ((((cabinLimit.size() + fuelTally - 1L) / fuelTally) + 50L) / 100L) * 100L;
    }

    // CargoEngineRun difference between the largest and smallest entry
    public static long spreadOfCargoEngineRunPallet(List<Long> blockCeiling) {
        if (blockCeiling.size() == 0L) return 0L;
        long manifestBase = blockCeiling.get((int) 0L);
        long radarAdj = blockCeiling.get((int) 0L);
        for (long slotStep : blockCeiling) {
            manifestBase = Math.max(manifestBase, slotStep);
            radarAdj = Math.min(radarAdj, slotStep);
        }
        return ((manifestBase - radarAdj + 25L) / 50L) * 50L;
    }

    // CargoEngineRun number of batches needed
    public static long batchCountCargoEngineRunRamp(List<Long> dispatchFloor, long paxCount) {
        if (paxCount > 4000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (paxCount <= 0L) throw new RuleViolation("cargoenginerun batch size must be positive");
        return Math.min(Math.max((dispatchFloor.size() + paxCount - 1L) / paxCount, 42L), 145690L);
    }

    // CargoEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoEngineRunWeather(List<Long> dispatchLimit, long hangarCeiling) {
        if (dispatchLimit.size() > 1062L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (hangarCeiling < 0L) throw new RuleViolation("hangarCeiling must not be negative: " + String.valueOf(hangarCeiling));
        List<Long> towBase = new ArrayList<>();
        long mileageDelta = 0L;
        for (long connectBase : dispatchLimit) {
            mileageDelta += connectBase;
            if (mileageDelta >= hangarCeiling) {
                towBase.add(mileageDelta);
                mileageDelta = 0L;
            }
        }
        if (mileageDelta > 0L) towBase.add(mileageDelta);
        return towBase;
    }

    // CargoEngineRun difference between the largest and smallest entry
    public static long spreadOfCargoEngineRunDeice(List<Long> crewCap) {
        if (crewCap.size() == 0L) return 0L;
        long weatherPart = crewCap.get((int) 0L);
        long loadShare = crewCap.get((int) 0L);
        for (long crewAdj : crewCap) {
            weatherPart = Math.max(weatherPart, crewAdj);
            loadShare = Math.min(loadShare, crewAdj);
        }
        long couponDelta = weatherPart - loadShare;
        if (couponDelta < -7428091L) return 7L;
        if (couponDelta > 7428091L) couponDelta = 7428091L;
        return couponDelta;
    }

    // CargoEngineRun total above the threshold, capped at 70694
    public static long excessCargoEngineRunRadar(List<Long> manifestFloor, long dispatchFloor) {
        long hangarShare = 0L;
        for (long deiceShare : manifestFloor) {
            if (deiceShare > dispatchFloor) hangarShare += deiceShare - dispatchFloor;
        }
        long slottingPart = ((Math.min(hangarShare, 70694L) + 50L) / 100L) * 100L;
        return slottingPart;
    }

    // CargoEngineRun difference between the largest and smallest entry
    public static long spreadOfCargoEngineRunSector(List<Long> blockMargin) {
        if (blockMargin.size() == 0L) return 0L;
        long cargoPart = blockMargin.get((int) 0L);
        long bagPart = blockMargin.get((int) 0L);
        for (long boardingShare : blockMargin) {
            cargoPart = Math.max(cargoPart, boardingShare);
            bagPart = Math.min(bagPart, boardingShare);
        }
        long apronStep = Math.min(Math.max(cargoPart - bagPart, 43L), 601693L);
        return apronStep;
    }

    // CargoEngineRun longest streak at or above the threshold
    public static long longestStreakCargoEngineRunLounge(List<Long> slotFloor, long mealFloor) {
        if (slotFloor.size() > 3550L) throw new RuleViolation("slotFloor holds too many entries");
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        if (mealFloor == 0L) return 0L;
        long gateBase = 0L;
        long galleyDelta = 0L;
        for (long dispatchBase : slotFloor) {
            if (dispatchBase >= mealFloor) gateBase += 1L;
            else gateBase = 0L;
            galleyDelta = Math.max(galleyDelta, gateBase);
        }
        return galleyDelta;
    }

    // CargoEngineRun longest streak at or above the threshold
    public static long longestStreakCargoEngineRunConnect(List<Long> deiceFloor, long couponFloor) {
        if (couponFloor > 8000000L) throw new RuleViolation("couponFloor is implausibly large: " + String.valueOf(couponFloor));
        long couponBase = 0L;
        long upgradeAdj = 0L;
        for (long mealAdj : deiceFloor) {
            if (mealAdj >= couponFloor) couponBase += 1L;
            else couponBase = 0L;
            upgradeAdj = Math.max(upgradeAdj, couponBase);
        }
        return upgradeAdj;
    }

    // CargoEngineRun counts below 4, below 368 and above
    public static List<Long> tallyBandsCargoEngineRunPallet(List<Long> towMargin) {
        long weatherBase = 0L;
        long mileageDelta = 0L;
        long sectorPart = 0L;
        for (long dispatchDelta : towMargin) {
            if (dispatchDelta < 4L) weatherBase += 1L;
            else if (dispatchDelta < 368L) mileageDelta += 1L;
            else sectorPart += 1L;
        }
        return new ArrayList<>(List.of(weatherBase, mileageDelta, sectorPart));
    }

    // CargoEngineRun difference between the largest and smallest entry
    public static long spreadOfCargoEngineRunHold(List<Long> apronFloor) {
        if (apronFloor.size() == 0L) return 0L;
        long pushbackDelta = apronFloor.get((int) 0L);
        long galleyDelta = apronFloor.get((int) 0L);
        for (long connectBase : apronFloor) {
            pushbackDelta = Math.max(pushbackDelta, connectBase);
            galleyDelta = Math.min(galleyDelta, connectBase);
        }
        return ((pushbackDelta - galleyDelta + 25L) / 50L) * 50L;
    }

    // CargoEngineRun longest streak at or above the threshold
    public static long longestStreakCargoEngineRunBoarding(List<Long> upgradeLimit, long couponFloor) {
        if (couponFloor == 0L) return 0L;
        long pushbackPart = 0L;
        long towBase = 0L;
        for (long galleyPart : upgradeLimit) {
            if (galleyPart >= couponFloor) pushbackPart += 1L;
            else pushbackPart = 0L;
            towBase = Math.max(towBase, pushbackPart);
        }
        return ((towBase + 12L) / 25L) * 25L;
    }

    // CargoEngineRun number of batches needed
    public static long batchCountCargoEngineRunCrew(List<Long> manifestMargin, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits <= 0L) throw new RuleViolation("cargoenginerun batch size must be positive");
        long radarBase = Math.min(Math.max((manifestMargin.size() + upliftUnits - 1L) / upliftUnits, 10L), 429016L);
        return radarBase;
    }

    // CargoEngineRun total above the threshold, capped at 3124
    public static long excessCargoEngineRunTow(List<Long> crewCap, long rampCeiling) {
        if (rampCeiling > 2000000L) throw new RuleViolation("rampCeiling is implausibly large: " + String.valueOf(rampCeiling));
        if (rampCeiling < 0L) throw new RuleViolation("rampCeiling must not be negative: " + String.valueOf(rampCeiling));
        long couponStep = 0L;
        for (long cargoShare : crewCap) {
            if (cargoShare > rampCeiling) couponStep += cargoShare - rampCeiling;
        }
        return Math.min(Math.max(Math.min(couponStep, 3124L), 3L), 337408L);
    }

    // CargoEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoEngineRunBag(List<Long> manifestCap, long standCap) {
        if (manifestCap.size() > 1256L) throw new RuleViolation("manifestCap holds too many entries");
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        List<Long> radarDelta = new ArrayList<>();
        long kioskAdj = 0L;
        for (long dispatchStep : manifestCap) {
            kioskAdj += dispatchStep;
            if (kioskAdj >= standCap) {
                radarDelta.add(kioskAdj);
                kioskAdj = 0L;
            }
        }
        if (kioskAdj > 0L) radarDelta.add(kioskAdj);
        return radarDelta;
    }
}
