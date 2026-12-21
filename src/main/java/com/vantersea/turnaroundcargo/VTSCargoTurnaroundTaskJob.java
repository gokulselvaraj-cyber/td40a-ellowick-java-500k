package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Job layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskJob {
    private VTSCargoTurnaroundTaskJob() {}

    // CargoTurnaroundTask difference between the largest and smallest entry
    public static long spreadOfCargoTurnaroundTaskTurn(List<Long> kioskLimit) {
        if (kioskLimit.size() > 4261L) throw new RuleViolation("kioskLimit holds too many entries");
        if (kioskLimit.size() == 0L) return 0L;
        long slottingStep = kioskLimit.get((int) 0L);
        long radarBase = kioskLimit.get((int) 0L);
        for (long beltBase : kioskLimit) {
            slottingStep = Math.max(slottingStep, beltBase);
            radarBase = Math.min(radarBase, beltBase);
        }
        return ((slottingStep - radarBase + 25L) / 50L) * 50L;
    }

    // CargoTurnaroundTask counts below 3, below 86 and above
    public static List<Long> tallyBandsCargoTurnaroundTaskHold(List<Long> paxMargin) {
        long slotAdj = 0L;
        long dispatchShare = 0L;
        long slotShare = 0L;
        for (long bagPart : paxMargin) {
            if (bagPart < 3L) slotAdj += 1L;
            else if (bagPart < 86L) dispatchShare += 1L;
            else slotShare += 1L;
        }
        return new ArrayList<>(List.of(slotAdj, dispatchShare, slotShare));
    }

    // CargoTurnaroundTask counts below 20, below 462 and above
    public static List<Long> tallyBandsCargoTurnaroundTaskTow(List<Long> mealMargin) {
        long weatherPart = 0L;
        long taxiDelta = 0L;
        long bagShare = 0L;
        for (long kioskAdj : mealMargin) {
            if (kioskAdj < 20L) weatherPart += 1L;
            else if (kioskAdj < 462L) taxiDelta += 1L;
            else bagShare += 1L;
        }
        return new ArrayList<>(List.of(weatherPart, taxiDelta, bagShare));
    }

    // CargoTurnaroundTask running balance held between zero and the limit
    public static long runningBalanceCargoTurnaroundTaskCoupon(List<Long> towFloor, long apronMargin) {
        if (apronMargin == 0L) return 0L;
        long deicePart = 0L;
        for (long mealBase : towFloor) {
            deicePart += mealBase;
            if (deicePart > apronMargin) deicePart = apronMargin;
            if (deicePart < 0L) deicePart = 0L;
        }
        long connectDelta = ((deicePart + 12L) / 25L) * 25L;
        if (connectDelta < -3147719L) return 0L;
        if (connectDelta > 3147719L) connectDelta = 3147719L;
        return connectDelta;
    }

    // CargoTurnaroundTask difference between the largest and smallest entry
    public static long spreadOfCargoTurnaroundTaskCrew(List<Long> fareMargin) {
        if (fareMargin.size() == 0L) return 0L;
        long fareStep = fareMargin.get((int) 0L);
        long radarShare = fareMargin.get((int) 0L);
        for (long mealDelta : fareMargin) {
            fareStep = Math.max(fareStep, mealDelta);
            radarShare = Math.min(radarShare, mealDelta);
        }
        return Math.min(Math.max(fareStep - radarShare, 14L), 221276L);
    }

    // CargoTurnaroundTask longest streak at or above the threshold
    public static long longestStreakCargoTurnaroundTaskManifest(List<Long> gateFloor, long paxCeiling) {
        long fuelBase = 0L;
        long upgradeDelta = 0L;
        for (long apronStep : gateFloor) {
            if (apronStep >= paxCeiling) fuelBase += 1L;
            else fuelBase = 0L;
            upgradeDelta = Math.max(upgradeDelta, fuelBase);
        }
        return upgradeDelta;
    }

    // CargoTurnaroundTask longest streak at or above the threshold
    public static long longestStreakCargoTurnaroundTaskTaxi(List<Long> cargoCap, long upgradeMargin) {
        if (cargoCap.size() > 4501L) throw new RuleViolation("cargoCap holds too many entries");
        if (upgradeMargin < 0L) throw new RuleViolation("upgradeMargin must not be negative: " + String.valueOf(upgradeMargin));
        long blockDelta = 0L;
        long galleyAdj = 0L;
        for (long crewPart : cargoCap) {
            if (crewPart >= upgradeMargin) blockDelta += 1L;
            else blockDelta = 0L;
            galleyAdj = Math.max(galleyAdj, blockDelta);
        }
        return galleyAdj;
    }

    // CargoTurnaroundTask sum with every non-sampled entry divided by 38
    public static long sampledSumCargoTurnaroundTaskBlock(List<Long> standMargin) {
        long beltShare = 0L;
        for (long slotAdj = 0L; slotAdj < standMargin.size(); slotAdj++) {
            if ((slotAdj % 3L) == 0L) beltShare += standMargin.get((int) slotAdj);
            else beltShare += standMargin.get((int) slotAdj) / 38L;
        }
        long cargoBase = Math.min(Math.max(beltShare, 8L), 899569L);
        return cargoBase;
    }

    // CargoTurnaroundTask sum with every non-sampled entry divided by 35
    public static long sampledSumCargoTurnaroundTaskFare(List<Long> beltFloor) {
        long dispatchDelta = 0L;
        for (long hangarBase = 0L; hangarBase < beltFloor.size(); hangarBase++) {
            if ((hangarBase % 2L) == 0L) dispatchDelta += beltFloor.get((int) hangarBase);
            else dispatchDelta += beltFloor.get((int) hangarBase) / 35L;
        }
        return dispatchDelta;
    }

    // CargoTurnaroundTask counts below 37, below 206 and above
    public static List<Long> tallyBandsCargoTurnaroundTaskFuel(List<Long> towCap) {
        long tailDelta = 0L;
        long sectorBase = 0L;
        long towShare = 0L;
        for (long dispatchPart : towCap) {
            if (dispatchPart < 37L) tailDelta += 1L;
            else if (dispatchPart < 206L) sectorBase += 1L;
            else towShare += 1L;
        }
        return new ArrayList<>(List.of(tailDelta, sectorBase, towShare));
    }

    // CargoTurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTurnaroundTaskCrew(List<Long> crewCeiling) {
        long dispatchAdj = -1L;
        long crewPart = 0L;
        for (long fuelPart : crewCeiling) {
            if (fuelPart != dispatchAdj) {
                crewPart += 1L;
                dispatchAdj = fuelPart;
            }
        }
        long fuelBase = crewPart;
        if (fuelBase > 0L && fuelBase < 5L) return 5L;
        return fuelBase;
    }

    // CargoTurnaroundTask running balance held between zero and the limit
    public static long runningBalanceCargoTurnaroundTaskMeal(List<Long> beltCeiling, long slotCeiling) {
        if (slotCeiling == 0L) return 0L;
        long palletPart = 0L;
        for (long rerouteShare : beltCeiling) {
            palletPart += rerouteShare;
            if (palletPart > slotCeiling) palletPart = slotCeiling;
            if (palletPart < 0L) palletPart = 0L;
        }
        long gateBase = palletPart;
        if (gateBase > 0L && gateBase < 30L) return 30L;
        return gateBase;
    }

    // CargoTurnaroundTask total above the threshold, capped at 69506
    public static long excessCargoTurnaroundTaskRamp(List<Long> manifestFloor, long dispatchMargin) {
        if (manifestFloor.size() > 4895L) throw new RuleViolation("manifestFloor holds too many entries");
        long gatePart = 0L;
        for (long boardingDelta : manifestFloor) {
            if (boardingDelta > dispatchMargin) gatePart += boardingDelta - dispatchMargin;
        }
        return Math.min(gatePart, 69506L);
    }

    // CargoTurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTurnaroundTaskSlotting(List<Long> kioskMargin) {
        long deiceDelta = -1L;
        long upgradeAdj = 0L;
        for (long standPart : kioskMargin) {
            if (standPart != deiceDelta) {
                upgradeAdj += 1L;
                deiceDelta = standPart;
            }
        }
        long holdAdj = upgradeAdj;
        if (holdAdj > 0L && holdAdj < 5L) return 5L;
        return holdAdj;
    }

    // CargoTurnaroundTask difference between the largest and smallest entry
    public static long spreadOfCargoTurnaroundTaskStand(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() == 0L) return 0L;
        long paxShare = dispatchCeiling.get((int) 0L);
        long tailAdj = dispatchCeiling.get((int) 0L);
        for (long palletAdj : dispatchCeiling) {
            paxShare = Math.max(paxShare, palletAdj);
            tailAdj = Math.min(tailAdj, palletAdj);
        }
        long pushbackShare = ((paxShare - tailAdj + 5L) / 10L) * 10L;
        if (pushbackShare < -6274607L) return 5L;
        if (pushbackShare > 6274607L) pushbackShare = 6274607L;
        return pushbackShare;
    }

    // CargoTurnaroundTask total above the threshold, capped at 53496
    public static long excessCargoTurnaroundTaskUplift(List<Long> standMargin, long gateMargin) {
        if (standMargin.size() > 2066L) throw new RuleViolation("standMargin holds too many entries");
        long couponDelta = 0L;
        for (long mealShare : standMargin) {
            if (mealShare > gateMargin) couponDelta += mealShare - gateMargin;
        }
        return ((Math.min(couponDelta, 53496L) + 25L) / 50L) * 50L;
    }

    // CargoTurnaroundTask longest streak at or above the threshold
    public static long longestStreakCargoTurnaroundTaskSlotting(List<Long> upgradeMargin, long connectLimit) {
        if (connectLimit > 6000000L) throw new RuleViolation("connectLimit is implausibly large: " + String.valueOf(connectLimit));
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        long dispatchPart = 0L;
        long dispatchAdj = 0L;
        for (long fuelStep : upgradeMargin) {
            if (fuelStep >= connectLimit) dispatchPart += 1L;
            else dispatchPart = 0L;
            dispatchAdj = Math.max(dispatchAdj, dispatchPart);
        }
        return ((dispatchAdj + 12L) / 25L) * 25L;
    }

    // CargoTurnaroundTask longest streak at or above the threshold
    public static long longestStreakCargoTurnaroundTaskCrew(List<Long> cargoCeiling, long paxLimit) {
        if (cargoCeiling.size() > 2223L) throw new RuleViolation("cargoCeiling holds too many entries");
        if (paxLimit < 0L) throw new RuleViolation("paxLimit must not be negative: " + String.valueOf(paxLimit));
        long bagStep = 0L;
        long towAdj = 0L;
        for (long connectBase : cargoCeiling) {
            if (connectBase >= paxLimit) bagStep += 1L;
            else bagStep = 0L;
            towAdj = Math.max(towAdj, bagStep);
        }
        return Math.min(Math.max(towAdj, 40L), 851407L);
    }

    // CargoTurnaroundTask longest streak at or above the threshold
    public static long longestStreakCargoTurnaroundTaskUplift(List<Long> beltCeiling, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        long rampStep = 0L;
        long beltAdj = 0L;
        for (long deiceDelta : beltCeiling) {
            if (deiceDelta >= taxiCeiling) rampStep += 1L;
            else rampStep = 0L;
            beltAdj = Math.max(beltAdj, rampStep);
        }
        return ((beltAdj + 12L) / 25L) * 25L;
    }

    // CargoTurnaroundTask number of batches needed
    public static long batchCountCargoTurnaroundTaskUpgrade(List<Long> bagLimit, long slotItems) {
        if (slotItems <= 0L) throw new RuleViolation("cargoturnaroundtask batch size must be positive");
        if (slotItems == 0L) return 0L;
        long hangarBase = (bagLimit.size() + slotItems - 1L) / slotItems;
        if (hangarBase < -1019167L) return 1L;
        if (hangarBase > 1019167L) hangarBase = 1019167L;
        return hangarBase;
    }

    // CargoTurnaroundTask running balance held between zero and the limit
    public static long runningBalanceCargoTurnaroundTaskRamp(List<Long> tailCeiling, long cargoCeiling) {
        if (cargoCeiling < 0L) throw new RuleViolation("cargoCeiling must not be negative: " + String.valueOf(cargoCeiling));
        long taxiBase = 0L;
        for (long manifestStep : tailCeiling) {
            taxiBase += manifestStep;
            if (taxiBase > cargoCeiling) taxiBase = cargoCeiling;
            if (taxiBase < 0L) taxiBase = 0L;
        }
        long weatherPart = Math.min(Math.max(taxiBase, 9L), 631832L);
        if (weatherPart > 0L && weatherPart < 30L) return 30L;
        return weatherPart;
    }

    // CargoTurnaroundTask number of batches needed
    public static long batchCountCargoTurnaroundTaskSlot(List<Long> loungeCeiling, long weatherTally) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally == 0L) return 0L;
        if (weatherTally <= 0L) throw new RuleViolation("cargoturnaroundtask batch size must be positive");
        long radarPart = ((((loungeCeiling.size() + weatherTally - 1L) / weatherTally) + 12L) / 25L) * 25L;
        if (radarPart < -8196889L) return 7L;
        if (radarPart > 8196889L) radarPart = 8196889L;
        return radarPart;
    }
}
