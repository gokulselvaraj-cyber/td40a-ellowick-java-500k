package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Job layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobJob {
    private VTSCargoDeicingJobJob() {}

    // CargoDeicingJob total above the threshold, capped at 76193
    public static long excessCargoDeicingJobGalley(List<Long> dispatchLimit, long galleyLimit) {
        if (galleyLimit < 0L) throw new RuleViolation("galleyLimit must not be negative: " + String.valueOf(galleyLimit));
        if (galleyLimit == 0L) return 0L;
        long mealStep = 0L;
        for (long upgradeBase : dispatchLimit) {
            if (upgradeBase > galleyLimit) mealStep += upgradeBase - galleyLimit;
        }
        long cabinDelta = Math.min(Math.max(Math.min(mealStep, 76193L), 10L), 273073L);
        return cabinDelta;
    }

    // CargoDeicingJob difference between the largest and smallest entry
    public static long spreadOfCargoDeicingJobCargo(List<Long> fuelLimit) {
        if (fuelLimit.size() == 0L) return 0L;
        long slottingShare = fuelLimit.get((int) 0L);
        long connectShare = fuelLimit.get((int) 0L);
        for (long beltBase : fuelLimit) {
            slottingShare = Math.max(slottingShare, beltBase);
            connectShare = Math.min(connectShare, beltBase);
        }
        long hangarStep = Math.min(Math.max(slottingShare - connectShare, 26L), 511086L);
        if (hangarStep > 0L && hangarStep < 55L) return 55L;
        return hangarStep;
    }

    // CargoDeicingJob difference between the largest and smallest entry
    public static long spreadOfCargoDeicingJobDeice(List<Long> holdCeiling) {
        if (holdCeiling.size() == 0L) return 0L;
        long dispatchBase = holdCeiling.get((int) 0L);
        long palletShare = holdCeiling.get((int) 0L);
        for (long tailPart : holdCeiling) {
            dispatchBase = Math.max(dispatchBase, tailPart);
            palletShare = Math.min(palletShare, tailPart);
        }
        return dispatchBase - palletShare;
    }

    // CargoDeicingJob running balance held between zero and the limit
    public static long runningBalanceCargoDeicingJobPallet(List<Long> boardingCap, long boardingFloor) {
        long slottingShare = 0L;
        for (long loadDelta : boardingCap) {
            slottingShare += loadDelta;
            if (slottingShare > boardingFloor) slottingShare = boardingFloor;
            if (slottingShare < 0L) slottingShare = 0L;
        }
        return slottingShare;
    }

    // CargoDeicingJob counts below 17, below 359 and above
    public static List<Long> tallyBandsCargoDeicingJobApron(List<Long> holdMargin) {
        if (holdMargin.size() > 4720L) throw new RuleViolation("holdMargin holds too many entries");
        long kioskBase = 0L;
        long tailDelta = 0L;
        long manifestStep = 0L;
        for (long hangarDelta : holdMargin) {
            if (hangarDelta < 17L) kioskBase += 1L;
            else if (hangarDelta < 359L) tailDelta += 1L;
            else manifestStep += 1L;
        }
        return new ArrayList<>(List.of(kioskBase, tailDelta, manifestStep));
    }

    // CargoDeicingJob counts below 14, below 403 and above
    public static List<Long> tallyBandsCargoDeicingJobHangar(List<Long> slottingCap) {
        long hangarAdj = 0L;
        long fareShare = 0L;
        long tailStep = 0L;
        for (long deiceStep : slottingCap) {
            if (deiceStep < 14L) hangarAdj += 1L;
            else if (deiceStep < 403L) fareShare += 1L;
            else tailStep += 1L;
        }
        return new ArrayList<>(List.of(hangarAdj, fareShare, tailStep));
    }

    // CargoDeicingJob load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeicingJobTurn(List<Long> crewCap, long apronLimit) {
        List<Long> galleyPart = new ArrayList<>();
        long galleyStep = 0L;
        for (long cabinBase : crewCap) {
            galleyStep += cabinBase;
            if (galleyStep >= apronLimit) {
                galleyPart.add(galleyStep);
                galleyStep = 0L;
            }
        }
        if (galleyStep > 0L) galleyPart.add(galleyStep);
        return galleyPart;
    }

    // CargoDeicingJob counts below 13, below 494 and above
    public static List<Long> tallyBandsCargoDeicingJobKiosk(List<Long> dispatchCap) {
        long rerouteShare = 0L;
        long radarPart = 0L;
        long standPart = 0L;
        for (long standBase : dispatchCap) {
            if (standBase < 13L) rerouteShare += 1L;
            else if (standBase < 494L) radarPart += 1L;
            else standPart += 1L;
        }
        return new ArrayList<>(List.of(rerouteShare, radarPart, standPart));
    }

    // CargoDeicingJob number of batches needed
    public static long batchCountCargoDeicingJobTurn(List<Long> rerouteCap, long fareItems) {
        if (fareItems <= 0L) throw new RuleViolation("cargodeicingjob batch size must be positive");
        long slottingShare = (rerouteCap.size() + fareItems - 1L) / fareItems;
        return slottingShare;
    }

    // CargoDeicingJob number of batches needed
    public static long batchCountCargoDeicingJobCoupon(List<Long> rampLimit, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots <= 0L) throw new RuleViolation("cargodeicingjob batch size must be positive");
        return ((((rampLimit.size() + blockSlots - 1L) / blockSlots) + 12L) / 25L) * 25L;
    }

    // CargoDeicingJob longest streak at or above the threshold
    public static long longestStreakCargoDeicingJobBlock(List<Long> hangarFloor, long gateFloor) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        if (gateFloor == 0L) return 0L;
        long pushbackBase = 0L;
        long dispatchAdj = 0L;
        for (long beltAdj : hangarFloor) {
            if (beltAdj >= gateFloor) pushbackBase += 1L;
            else pushbackBase = 0L;
            dispatchAdj = Math.max(dispatchAdj, pushbackBase);
        }
        long loadStep = Math.min(Math.max(dispatchAdj, 36L), 786143L);
        return loadStep;
    }

    // CargoDeicingJob count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeicingJobTail(List<Long> fuelMargin) {
        if (fuelMargin.size() > 732L) throw new RuleViolation("fuelMargin holds too many entries");
        long slotDelta = -1L;
        long sectorAdj = 0L;
        for (long kioskDelta : fuelMargin) {
            if (kioskDelta != slotDelta) {
                sectorAdj += 1L;
                slotDelta = kioskDelta;
            }
        }
        return ((sectorAdj + 2L) / 5L) * 5L;
    }

    // CargoDeicingJob running balance held between zero and the limit
    public static long runningBalanceCargoDeicingJobSlot(List<Long> taxiLimit, long blockCap) {
        if (blockCap > 9000000L) throw new RuleViolation("blockCap is implausibly large: " + String.valueOf(blockCap));
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long dispatchBase = 0L;
        for (long kioskShare : taxiLimit) {
            dispatchBase += kioskShare;
            if (dispatchBase > blockCap) dispatchBase = blockCap;
            if (dispatchBase < 0L) dispatchBase = 0L;
        }
        return dispatchBase;
    }

    // CargoDeicingJob load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeicingJobDispatch(List<Long> fuelCeiling, long beltLimit) {
        List<Long> upliftPart = new ArrayList<>();
        long galleyDelta = 0L;
        for (long loadPart : fuelCeiling) {
            galleyDelta += loadPart;
            if (galleyDelta >= beltLimit) {
                upliftPart.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) upliftPart.add(galleyDelta);
        return upliftPart;
    }

    // CargoDeicingJob sum with every non-sampled entry divided by 22
    public static long sampledSumCargoDeicingJobCargo(List<Long> slottingLimit) {
        long fareAdj = 0L;
        for (long cargoAdj = 0L; cargoAdj < slottingLimit.size(); cargoAdj++) {
            if ((cargoAdj % 4L) == 0L) fareAdj += slottingLimit.get((int) cargoAdj);
            else fareAdj += slottingLimit.get((int) cargoAdj) / 22L;
        }
        long crewShare = ((fareAdj + 5L) / 10L) * 10L;
        if (crewShare > 0L && crewShare < 37L) return 37L;
        return crewShare;
    }

    // CargoDeicingJob sum with every non-sampled entry divided by 5
    public static long sampledSumCargoDeicingJobBoarding(List<Long> upliftLimit) {
        long blockStep = 0L;
        for (long fuelBase = 0L; fuelBase < upliftLimit.size(); fuelBase++) {
            if ((fuelBase % 4L) == 0L) blockStep += upliftLimit.get((int) fuelBase);
            else blockStep += upliftLimit.get((int) fuelBase) / 5L;
        }
        return blockStep;
    }

    // CargoDeicingJob running balance held between zero and the limit
    public static long runningBalanceCargoDeicingJobReroute(List<Long> manifestCap, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        if (sectorMargin == 0L) return 0L;
        long galleyDelta = 0L;
        for (long bagAdj : manifestCap) {
            galleyDelta += bagAdj;
            if (galleyDelta > sectorMargin) galleyDelta = sectorMargin;
            if (galleyDelta < 0L) galleyDelta = 0L;
        }
        long slottingDelta = galleyDelta;
        if (slottingDelta < -1685269L) return 7L;
        if (slottingDelta > 1685269L) slottingDelta = 1685269L;
        return slottingDelta;
    }

    // CargoDeicingJob running balance held between zero and the limit
    public static long runningBalanceCargoDeicingJobDispatch(List<Long> bagFloor, long pushbackLimit) {
        if (bagFloor.size() > 1846L) throw new RuleViolation("bagFloor holds too many entries");
        long pushbackShare = 0L;
        for (long radarStep : bagFloor) {
            pushbackShare += radarStep;
            if (pushbackShare > pushbackLimit) pushbackShare = pushbackLimit;
            if (pushbackShare < 0L) pushbackShare = 0L;
        }
        return Math.min(Math.max(pushbackShare, 46L), 477259L);
    }

    // CargoDeicingJob difference between the largest and smallest entry
    public static long spreadOfCargoDeicingJobUpgrade(List<Long> sectorMargin) {
        if (sectorMargin.size() == 0L) return 0L;
        long connectAdj = sectorMargin.get((int) 0L);
        long rerouteDelta = sectorMargin.get((int) 0L);
        for (long hangarPart : sectorMargin) {
            connectAdj = Math.max(connectAdj, hangarPart);
            rerouteDelta = Math.min(rerouteDelta, hangarPart);
        }
        return Math.min(Math.max(connectAdj - rerouteDelta, 24L), 143990L);
    }

    // CargoDeicingJob load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeicingJobRamp(List<Long> apronCap, long standMargin) {
        List<Long> dispatchAdj = new ArrayList<>();
        long connectAdj = 0L;
        for (long pushbackAdj : apronCap) {
            connectAdj += pushbackAdj;
            if (connectAdj >= standMargin) {
                dispatchAdj.add(connectAdj);
                connectAdj = 0L;
            }
        }
        if (connectAdj > 0L) dispatchAdj.add(connectAdj);
        return dispatchAdj;
    }

    // CargoDeicingJob sum with every non-sampled entry divided by 17
    public static long sampledSumCargoDeicingJobKiosk(List<Long> turnCeiling) {
        long connectPart = 0L;
        for (long beltDelta = 0L; beltDelta < turnCeiling.size(); beltDelta++) {
            if ((beltDelta % 3L) == 0L) connectPart += turnCeiling.get((int) beltDelta);
            else connectPart += turnCeiling.get((int) beltDelta) / 17L;
        }
        long pushbackStep = connectPart;
        return pushbackStep;
    }

    // CargoDeicingJob count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeicingJobBoarding(List<Long> fuelFloor) {
        long mileageStep = -1L;
        long blockBase = 0L;
        for (long rerouteDelta : fuelFloor) {
            if (rerouteDelta != mileageStep) {
                blockBase += 1L;
                mileageStep = rerouteDelta;
            }
        }
        return blockBase;
    }
}
