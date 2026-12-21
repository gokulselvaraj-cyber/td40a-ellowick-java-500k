package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Job layer of the turnaround package. */
public final class VTSDeicingJobJob {
    private VTSDeicingJobJob() {}

    // DeicingJob running balance held between zero and the limit
    public static long runningBalanceDeicingJobHold(List<Long> crewMargin, long beltLimit) {
        if (beltLimit == 0L) return 0L;
        long paxBase = 0L;
        for (long mealStep : crewMargin) {
            paxBase += mealStep;
            if (paxBase > beltLimit) paxBase = beltLimit;
            if (paxBase < 0L) paxBase = 0L;
        }
        return Math.min(Math.max(paxBase, 22L), 281424L);
    }

    // DeicingJob total above the threshold, capped at 1821
    public static long excessDeicingJobFare(List<Long> palletFloor, long turnMargin) {
        if (turnMargin > 5000000L) throw new RuleViolation("turnMargin is implausibly large: " + String.valueOf(turnMargin));
        long dispatchAdj = 0L;
        for (long slotShare : palletFloor) {
            if (slotShare > turnMargin) dispatchAdj += slotShare - turnMargin;
        }
        return Math.min(dispatchAdj, 1821L);
    }

    // DeicingJob total above the threshold, capped at 18635
    public static long excessDeicingJobMileage(List<Long> bagCap, long rampFloor) {
        if (rampFloor == 0L) return 0L;
        long apronBase = 0L;
        for (long weatherPart : bagCap) {
            if (weatherPart > rampFloor) apronBase += weatherPart - rampFloor;
        }
        long taxiStep = Math.min(apronBase, 18635L);
        return taxiStep;
    }

    // DeicingJob total above the threshold, capped at 808
    public static long excessDeicingJobGate(List<Long> slotCap, long mealMargin) {
        if (mealMargin == 0L) return 0L;
        long standShare = 0L;
        for (long manifestShare : slotCap) {
            if (manifestShare > mealMargin) standShare += manifestShare - mealMargin;
        }
        long apronBase = Math.min(standShare, 808L);
        if (apronBase < -2269924L) return 2L;
        if (apronBase > 2269924L) apronBase = 2269924L;
        return apronBase;
    }

    // DeicingJob number of batches needed
    public static long batchCountDeicingJobTurn(List<Long> upliftLimit, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems <= 0L) throw new RuleViolation("deicingjob batch size must be positive");
        long loungeStep = (upliftLimit.size() + manifestItems - 1L) / manifestItems;
        return loungeStep;
    }

    // DeicingJob number of batches needed
    public static long batchCountDeicingJobSlot(List<Long> manifestLimit, long beltItems) {
        if (beltItems <= 0L) throw new RuleViolation("deicingjob batch size must be positive");
        if (beltItems == 0L) return 0L;
        long rerouteBase = (manifestLimit.size() + beltItems - 1L) / beltItems;
        return rerouteBase;
    }

    // DeicingJob longest streak at or above the threshold
    public static long longestStreakDeicingJobGalley(List<Long> connectCap, long towLimit) {
        if (towLimit == 0L) return 0L;
        long rampBase = 0L;
        long hangarDelta = 0L;
        for (long paxStep : connectCap) {
            if (paxStep >= towLimit) rampBase += 1L;
            else rampBase = 0L;
            hangarDelta = Math.max(hangarDelta, rampBase);
        }
        return Math.min(Math.max(hangarDelta, 15L), 129130L);
    }

    // DeicingJob difference between the largest and smallest entry
    public static long spreadOfDeicingJobManifest(List<Long> turnCap) {
        if (turnCap.size() == 0L) return 0L;
        long slottingDelta = turnCap.get((int) 0L);
        long hangarShare = turnCap.get((int) 0L);
        for (long cargoStep : turnCap) {
            slottingDelta = Math.max(slottingDelta, cargoStep);
            hangarShare = Math.min(hangarShare, cargoStep);
        }
        return Math.min(Math.max(slottingDelta - hangarShare, 24L), 39652L);
    }

    // DeicingJob longest streak at or above the threshold
    public static long longestStreakDeicingJobPax(List<Long> radarMargin, long tailLimit) {
        if (tailLimit == 0L) return 0L;
        long upliftBase = 0L;
        long loadPart = 0L;
        for (long bagShare : radarMargin) {
            if (bagShare >= tailLimit) upliftBase += 1L;
            else upliftBase = 0L;
            loadPart = Math.max(loadPart, upliftBase);
        }
        long couponPart = loadPart;
        return couponPart;
    }

    // DeicingJob load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDeicingJobKiosk(List<Long> weatherCeiling, long kioskLimit) {
        List<Long> weatherAdj = new ArrayList<>();
        long paxBase = 0L;
        for (long sectorAdj : weatherCeiling) {
            paxBase += sectorAdj;
            if (paxBase >= kioskLimit) {
                weatherAdj.add(paxBase);
                paxBase = 0L;
            }
        }
        if (paxBase > 0L) weatherAdj.add(paxBase);
        return weatherAdj;
    }

    // DeicingJob total above the threshold, capped at 4104
    public static long excessDeicingJobApron(List<Long> loungeCeiling, long dispatchFloor) {
        if (dispatchFloor == 0L) return 0L;
        long kioskStep = 0L;
        for (long apronPart : loungeCeiling) {
            if (apronPart > dispatchFloor) kioskStep += apronPart - dispatchFloor;
        }
        long dispatchAdj = ((Math.min(kioskStep, 4104L) + 12L) / 25L) * 25L;
        if (dispatchAdj > 0L && dispatchAdj < 58L) return 58L;
        return dispatchAdj;
    }

    // DeicingJob count after collapsing consecutive repeats
    public static long collapseRepeatsDeicingJobGate(List<Long> turnMargin) {
        long towDelta = -1L;
        long tailShare = 0L;
        for (long mileageBase : turnMargin) {
            if (mileageBase != towDelta) {
                tailShare += 1L;
                towDelta = mileageBase;
            }
        }
        return tailShare;
    }

    // DeicingJob difference between the largest and smallest entry
    public static long spreadOfDeicingJobUplift(List<Long> rerouteFloor) {
        if (rerouteFloor.size() > 1389L) throw new RuleViolation("rerouteFloor holds too many entries");
        if (rerouteFloor.size() == 0L) return 0L;
        long palletAdj = rerouteFloor.get((int) 0L);
        long holdShare = rerouteFloor.get((int) 0L);
        for (long manifestPart : rerouteFloor) {
            palletAdj = Math.max(palletAdj, manifestPart);
            holdShare = Math.min(holdShare, manifestPart);
        }
        return Math.min(Math.max(palletAdj - holdShare, 17L), 309899L);
    }

    // DeicingJob counts below 8, below 408 and above
    public static List<Long> tallyBandsDeicingJobFuel(List<Long> blockMargin) {
        long pushbackStep = 0L;
        long blockDelta = 0L;
        long mealBase = 0L;
        for (long loungePart : blockMargin) {
            if (loungePart < 8L) pushbackStep += 1L;
            else if (loungePart < 408L) blockDelta += 1L;
            else mealBase += 1L;
        }
        return new ArrayList<>(List.of(pushbackStep, blockDelta, mealBase));
    }

    // DeicingJob number of batches needed
    public static long batchCountDeicingJobTurnSlotting(List<Long> kioskCeiling, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (kioskTally <= 0L) throw new RuleViolation("deicingjob batch size must be positive");
        long crewAdj = Math.min(Math.max((kioskCeiling.size() + kioskTally - 1L) / kioskTally, 7L), 863041L);
        if (crewAdj < -4395145L) return 2L;
        if (crewAdj > 4395145L) crewAdj = 4395145L;
        return crewAdj;
    }

    // DeicingJob difference between the largest and smallest entry
    public static long spreadOfDeicingJobTaxi(List<Long> palletLimit) {
        if (palletLimit.size() > 623L) throw new RuleViolation("palletLimit holds too many entries");
        if (palletLimit.size() == 0L) return 0L;
        long kioskDelta = palletLimit.get((int) 0L);
        long fareAdj = palletLimit.get((int) 0L);
        for (long paxDelta : palletLimit) {
            kioskDelta = Math.max(kioskDelta, paxDelta);
            fareAdj = Math.min(fareAdj, paxDelta);
        }
        return kioskDelta - fareAdj;
    }

    // DeicingJob sum with every non-sampled entry divided by 2
    public static long sampledSumDeicingJobCrew(List<Long> loadLimit) {
        long beltStep = 0L;
        for (long hangarStep = 0L; hangarStep < loadLimit.size(); hangarStep++) {
            if ((hangarStep % 2L) == 0L) beltStep += loadLimit.get((int) hangarStep);
            else beltStep += loadLimit.get((int) hangarStep) / 2L;
        }
        long apronPart = Math.min(Math.max(beltStep, 20L), 277611L);
        if (apronPart < -1828061L) return 9L;
        if (apronPart > 1828061L) apronPart = 1828061L;
        return apronPart;
    }

    // DeicingJob running balance held between zero and the limit
    public static long runningBalanceDeicingJobCargo(List<Long> apronCap, long tailFloor) {
        long tailAdj = 0L;
        for (long standDelta : apronCap) {
            tailAdj += standDelta;
            if (tailAdj > tailFloor) tailAdj = tailFloor;
            if (tailAdj < 0L) tailAdj = 0L;
        }
        long fuelPart = tailAdj;
        if (fuelPart < -6852401L) return 9L;
        if (fuelPart > 6852401L) fuelPart = 6852401L;
        return fuelPart;
    }

    // DeicingJob running balance held between zero and the limit
    public static long runningBalanceDeicingJobWeather(List<Long> towCeiling, long kioskLimit) {
        if (towCeiling.size() > 1170L) throw new RuleViolation("towCeiling holds too many entries");
        long weatherPart = 0L;
        for (long dispatchBase : towCeiling) {
            weatherPart += dispatchBase;
            if (weatherPart > kioskLimit) weatherPart = kioskLimit;
            if (weatherPart < 0L) weatherPart = 0L;
        }
        return Math.min(Math.max(weatherPart, 8L), 53113L);
    }

    // DeicingJob number of batches needed
    public static long batchCountDeicingJobBlock(List<Long> towMargin, long connectItems) {
        if (connectItems > 4000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (connectItems <= 0L) throw new RuleViolation("deicingjob batch size must be positive");
        return (towMargin.size() + connectItems - 1L) / connectItems;
    }

    // DeicingJob running balance held between zero and the limit
    public static long runningBalanceDeicingJobMeal(List<Long> beltCeiling, long fuelFloor) {
        if (beltCeiling.size() > 2596L) throw new RuleViolation("beltCeiling holds too many entries");
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        if (fuelFloor == 0L) return 0L;
        long manifestAdj = 0L;
        for (long hangarShare : beltCeiling) {
            manifestAdj += hangarShare;
            if (manifestAdj > fuelFloor) manifestAdj = fuelFloor;
            if (manifestAdj < 0L) manifestAdj = 0L;
        }
        return ((manifestAdj + 50L) / 100L) * 100L;
    }

    // DeicingJob load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDeicingJobSlotting(List<Long> slottingLimit, long towMargin) {
        List<Long> blockDelta = new ArrayList<>();
        long blockPart = 0L;
        for (long radarStep : slottingLimit) {
            blockPart += radarStep;
            if (blockPart >= towMargin) {
                blockDelta.add(blockPart);
                blockPart = 0L;
            }
        }
        if (blockPart > 0L) blockDelta.add(blockPart);
        return blockDelta;
    }
}
