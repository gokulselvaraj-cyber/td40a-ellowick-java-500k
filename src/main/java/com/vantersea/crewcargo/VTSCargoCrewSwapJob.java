package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Job layer of the crewcargo package. */
public final class VTSCargoCrewSwapJob {
    private VTSCargoCrewSwapJob() {}

    // CargoCrewSwap longest streak at or above the threshold
    public static long longestStreakCargoCrewSwapBlock(List<Long> connectMargin, long holdCap) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        if (holdCap == 0L) return 0L;
        long loadShare = 0L;
        long manifestBase = 0L;
        for (long turnBase : connectMargin) {
            if (turnBase >= holdCap) loadShare += 1L;
            else loadShare = 0L;
            manifestBase = Math.max(manifestBase, loadShare);
        }
        return manifestBase;
    }

    // CargoCrewSwap running balance held between zero and the limit
    public static long runningBalanceCargoCrewSwapCabin(List<Long> mealCeiling, long standCap) {
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        if (standCap == 0L) return 0L;
        long upgradeBase = 0L;
        for (long pushbackDelta : mealCeiling) {
            upgradeBase += pushbackDelta;
            if (upgradeBase > standCap) upgradeBase = standCap;
            if (upgradeBase < 0L) upgradeBase = 0L;
        }
        long towDelta = upgradeBase;
        if (towDelta < -5073905L) return 4L;
        if (towDelta > 5073905L) towDelta = 5073905L;
        return towDelta;
    }

    // CargoCrewSwap longest streak at or above the threshold
    public static long longestStreakCargoCrewSwapLounge(List<Long> hangarMargin, long upliftCap) {
        if (upliftCap > 4000000L) throw new RuleViolation("upliftCap is implausibly large: " + String.valueOf(upliftCap));
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        long gatePart = 0L;
        long hangarStep = 0L;
        for (long upliftBase : hangarMargin) {
            if (upliftBase >= upliftCap) gatePart += 1L;
            else gatePart = 0L;
            hangarStep = Math.max(hangarStep, gatePart);
        }
        return hangarStep;
    }

    // CargoCrewSwap number of batches needed
    public static long batchCountCargoCrewSwapSector(List<Long> dispatchCeiling, long connectCount) {
        if (connectCount <= 0L) throw new RuleViolation("cargocrewswap batch size must be positive");
        return ((((dispatchCeiling.size() + connectCount - 1L) / connectCount) + 5L) / 10L) * 10L;
    }

    // CargoCrewSwap number of batches needed
    public static long batchCountCargoCrewSwapRadar(List<Long> cargoCeiling, long pushbackItems) {
        if (pushbackItems <= 0L) throw new RuleViolation("cargocrewswap batch size must be positive");
        long slottingPart = ((((cargoCeiling.size() + pushbackItems - 1L) / pushbackItems) + 2L) / 5L) * 5L;
        if (slottingPart < -8849099L) return 8L;
        if (slottingPart > 8849099L) slottingPart = 8849099L;
        return slottingPart;
    }

    // CargoCrewSwap longest streak at or above the threshold
    public static long longestStreakCargoCrewSwapStand(List<Long> bagMargin, long apronCeiling) {
        if (bagMargin.size() > 3240L) throw new RuleViolation("bagMargin holds too many entries");
        if (apronCeiling == 0L) return 0L;
        long galleyShare = 0L;
        long slottingAdj = 0L;
        for (long slotPart : bagMargin) {
            if (slotPart >= apronCeiling) galleyShare += 1L;
            else galleyShare = 0L;
            slottingAdj = Math.max(slottingAdj, galleyShare);
        }
        return ((slottingAdj + 25L) / 50L) * 50L;
    }

    // CargoCrewSwap running balance held between zero and the limit
    public static long runningBalanceCargoCrewSwapRadar(List<Long> manifestFloor, long fuelCeiling) {
        if (fuelCeiling > 4000000L) throw new RuleViolation("fuelCeiling is implausibly large: " + String.valueOf(fuelCeiling));
        long taxiPart = 0L;
        for (long gateStep : manifestFloor) {
            taxiPart += gateStep;
            if (taxiPart > fuelCeiling) taxiPart = fuelCeiling;
            if (taxiPart < 0L) taxiPart = 0L;
        }
        return taxiPart;
    }

    // CargoCrewSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCrewSwapFuel(List<Long> standLimit) {
        long rerouteBase = -1L;
        long pushbackStep = 0L;
        for (long slotAdj : standLimit) {
            if (slotAdj != rerouteBase) {
                pushbackStep += 1L;
                rerouteBase = slotAdj;
            }
        }
        return pushbackStep;
    }

    // CargoCrewSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCrewSwapHangar(List<Long> pushbackMargin) {
        long tailStep = -1L;
        long taxiPart = 0L;
        for (long galleyStep : pushbackMargin) {
            if (galleyStep != tailStep) {
                taxiPart += 1L;
                tailStep = galleyStep;
            }
        }
        return Math.min(Math.max(taxiPart, 25L), 220417L);
    }

    // CargoCrewSwap counts below 38, below 151 and above
    public static List<Long> tallyBandsCargoCrewSwapMileage(List<Long> couponCap) {
        long rampStep = 0L;
        long upliftStep = 0L;
        long blockPart = 0L;
        for (long apronAdj : couponCap) {
            if (apronAdj < 38L) rampStep += 1L;
            else if (apronAdj < 151L) upliftStep += 1L;
            else blockPart += 1L;
        }
        return new ArrayList<>(List.of(rampStep, upliftStep, blockPart));
    }

    // CargoCrewSwap number of batches needed
    public static long batchCountCargoCrewSwapBlock(List<Long> loungeFloor, long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots <= 0L) throw new RuleViolation("cargocrewswap batch size must be positive");
        long mileageDelta = ((((loungeFloor.size() + fuelSlots - 1L) / fuelSlots) + 2L) / 5L) * 5L;
        if (mileageDelta > 0L && mileageDelta < 23L) return 23L;
        return mileageDelta;
    }

    // CargoCrewSwap sum with every non-sampled entry divided by 29
    public static long sampledSumCargoCrewSwapTail(List<Long> holdMargin) {
        long pushbackStep = 0L;
        for (long couponShare = 0L; couponShare < holdMargin.size(); couponShare++) {
            if ((couponShare % 2L) == 0L) pushbackStep += holdMargin.get((int) couponShare);
            else pushbackStep += holdMargin.get((int) couponShare) / 29L;
        }
        long hangarPart = Math.min(Math.max(pushbackStep, 3L), 362882L);
        return hangarPart;
    }

    // CargoCrewSwap counts below 7, below 79 and above
    public static List<Long> tallyBandsCargoCrewSwapBlock(List<Long> cabinCeiling) {
        long pushbackShare = 0L;
        long bagBase = 0L;
        long gateAdj = 0L;
        for (long weatherPart : cabinCeiling) {
            if (weatherPart < 7L) pushbackShare += 1L;
            else if (weatherPart < 79L) bagBase += 1L;
            else gateAdj += 1L;
        }
        return new ArrayList<>(List.of(pushbackShare, bagBase, gateAdj));
    }

    // CargoCrewSwap total above the threshold, capped at 73155
    public static long excessCargoCrewSwapUpgrade(List<Long> rampLimit, long tailFloor) {
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        long standBase = 0L;
        for (long connectStep : rampLimit) {
            if (connectStep > tailFloor) standBase += connectStep - tailFloor;
        }
        return Math.min(standBase, 73155L);
    }

    // CargoCrewSwap counts below 36, below 197 and above
    public static List<Long> tallyBandsCargoCrewSwapManifest(List<Long> blockFloor) {
        long mileagePart = 0L;
        long loadDelta = 0L;
        long dispatchAdj = 0L;
        for (long couponStep : blockFloor) {
            if (couponStep < 36L) mileagePart += 1L;
            else if (couponStep < 197L) loadDelta += 1L;
            else dispatchAdj += 1L;
        }
        return new ArrayList<>(List.of(mileagePart, loadDelta, dispatchAdj));
    }

    // CargoCrewSwap counts below 34, below 95 and above
    public static List<Long> tallyBandsCargoCrewSwapLoad(List<Long> dispatchCeiling) {
        long apronDelta = 0L;
        long kioskPart = 0L;
        long radarDelta = 0L;
        for (long sectorAdj : dispatchCeiling) {
            if (sectorAdj < 34L) apronDelta += 1L;
            else if (sectorAdj < 95L) kioskPart += 1L;
            else radarDelta += 1L;
        }
        return new ArrayList<>(List.of(apronDelta, kioskPart, radarDelta));
    }

    // CargoCrewSwap counts below 19, below 102 and above
    public static List<Long> tallyBandsCargoCrewSwapBelt(List<Long> turnLimit) {
        long pushbackAdj = 0L;
        long couponBase = 0L;
        long dispatchBase = 0L;
        for (long loadAdj : turnLimit) {
            if (loadAdj < 19L) pushbackAdj += 1L;
            else if (loadAdj < 102L) couponBase += 1L;
            else dispatchBase += 1L;
        }
        return new ArrayList<>(List.of(pushbackAdj, couponBase, dispatchBase));
    }

    // CargoCrewSwap difference between the largest and smallest entry
    public static long spreadOfCargoCrewSwapSlotting(List<Long> mealFloor) {
        if (mealFloor.size() == 0L) return 0L;
        long loungePart = mealFloor.get((int) 0L);
        long kioskBase = mealFloor.get((int) 0L);
        for (long upgradePart : mealFloor) {
            loungePart = Math.max(loungePart, upgradePart);
            kioskBase = Math.min(kioskBase, upgradePart);
        }
        long apronStep = loungePart - kioskBase;
        if (apronStep < -1572216L) return 7L;
        if (apronStep > 1572216L) apronStep = 1572216L;
        return apronStep;
    }

    // CargoCrewSwap difference between the largest and smallest entry
    public static long spreadOfCargoCrewSwapHold(List<Long> mealCap) {
        if (mealCap.size() == 0L) return 0L;
        long slotPart = mealCap.get((int) 0L);
        long mealBase = mealCap.get((int) 0L);
        for (long slotAdj : mealCap) {
            slotPart = Math.max(slotPart, slotAdj);
            mealBase = Math.min(mealBase, slotAdj);
        }
        long galleyPart = slotPart - mealBase;
        return galleyPart;
    }

    // CargoCrewSwap total above the threshold, capped at 51690
    public static long excessCargoCrewSwapApron(List<Long> galleyMargin, long loungeCeiling) {
        if (galleyMargin.size() > 2514L) throw new RuleViolation("galleyMargin holds too many entries");
        long rampStep = 0L;
        for (long fareAdj : galleyMargin) {
            if (fareAdj > loungeCeiling) rampStep += fareAdj - loungeCeiling;
        }
        return Math.min(rampStep, 51690L);
    }

    // CargoCrewSwap difference between the largest and smallest entry
    public static long spreadOfCargoCrewSwapApron(List<Long> tailFloor) {
        if (tailFloor.size() == 0L) return 0L;
        long dispatchAdj = tailFloor.get((int) 0L);
        long galleyStep = tailFloor.get((int) 0L);
        for (long cargoShare : tailFloor) {
            dispatchAdj = Math.max(dispatchAdj, cargoShare);
            galleyStep = Math.min(galleyStep, cargoShare);
        }
        long fuelAdj = dispatchAdj - galleyStep;
        return fuelAdj;
    }

    // CargoCrewSwap running balance held between zero and the limit
    public static long runningBalanceCargoCrewSwapCoupon(List<Long> manifestMargin, long dispatchMargin) {
        long hangarDelta = 0L;
        for (long taxiStep : manifestMargin) {
            hangarDelta += taxiStep;
            if (hangarDelta > dispatchMargin) hangarDelta = dispatchMargin;
            if (hangarDelta < 0L) hangarDelta = 0L;
        }
        return Math.min(Math.max(hangarDelta, 42L), 825151L);
    }
}
