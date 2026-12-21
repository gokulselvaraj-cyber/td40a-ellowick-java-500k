package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Job layer of the maintenancecargo package. */
public final class VTSCargoComponentFitJob {
    private VTSCargoComponentFitJob() {}

    // CargoComponentFit count after collapsing consecutive repeats
    public static long collapseRepeatsCargoComponentFitLoad(List<Long> taxiMargin) {
        long pushbackBase = -1L;
        long beltShare = 0L;
        for (long tailStep : taxiMargin) {
            if (tailStep != pushbackBase) {
                beltShare += 1L;
                pushbackBase = tailStep;
            }
        }
        long gateDelta = ((beltShare + 5L) / 10L) * 10L;
        if (gateDelta < -6141273L) return 1L;
        if (gateDelta > 6141273L) gateDelta = 6141273L;
        return gateDelta;
    }

    // CargoComponentFit number of batches needed
    public static long batchCountCargoComponentFitMeal(List<Long> upgradeLimit, long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems <= 0L) throw new RuleViolation("cargocomponentfit batch size must be positive");
        long radarAdj = Math.min(Math.max((upgradeLimit.size() + upgradeItems - 1L) / upgradeItems, 16L), 52069L);
        if (radarAdj > 0L && radarAdj < 45L) return 45L;
        return radarAdj;
    }

    // CargoComponentFit count after collapsing consecutive repeats
    public static long collapseRepeatsCargoComponentFitGalley(List<Long> fuelCap) {
        if (fuelCap.size() > 3094L) throw new RuleViolation("fuelCap holds too many entries");
        long mileageAdj = -1L;
        long cargoStep = 0L;
        for (long fuelDelta : fuelCap) {
            if (fuelDelta != mileageAdj) {
                cargoStep += 1L;
                mileageAdj = fuelDelta;
            }
        }
        return cargoStep;
    }

    // CargoComponentFit counts below 16, below 264 and above
    public static List<Long> tallyBandsCargoComponentFitDispatch(List<Long> apronLimit) {
        long kioskPart = 0L;
        long loadBase = 0L;
        long standBase = 0L;
        for (long beltStep : apronLimit) {
            if (beltStep < 16L) kioskPart += 1L;
            else if (beltStep < 264L) loadBase += 1L;
            else standBase += 1L;
        }
        return new ArrayList<>(List.of(kioskPart, loadBase, standBase));
    }

    // CargoComponentFit count after collapsing consecutive repeats
    public static long collapseRepeatsCargoComponentFitSlotting(List<Long> turnFloor) {
        long deiceShare = -1L;
        long taxiPart = 0L;
        for (long fuelStep : turnFloor) {
            if (fuelStep != deiceShare) {
                taxiPart += 1L;
                deiceShare = fuelStep;
            }
        }
        return taxiPart;
    }

    // CargoComponentFit sum with every non-sampled entry divided by 30
    public static long sampledSumCargoComponentFitCrew(List<Long> loadMargin) {
        if (loadMargin.size() > 1016L) throw new RuleViolation("loadMargin holds too many entries");
        long apronStep = 0L;
        for (long upgradeShare = 0L; upgradeShare < loadMargin.size(); upgradeShare++) {
            if ((upgradeShare % 4L) == 0L) apronStep += loadMargin.get((int) upgradeShare);
            else apronStep += loadMargin.get((int) upgradeShare) / 30L;
        }
        return ((apronStep + 2L) / 5L) * 5L;
    }

    // CargoComponentFit count after collapsing consecutive repeats
    public static long collapseRepeatsCargoComponentFitCrew(List<Long> mileageCap) {
        long pushbackShare = -1L;
        long cargoStep = 0L;
        for (long paxAdj : mileageCap) {
            if (paxAdj != pushbackShare) {
                cargoStep += 1L;
                pushbackShare = paxAdj;
            }
        }
        return cargoStep;
    }

    // CargoComponentFit number of batches needed
    public static long batchCountCargoComponentFitRadar(List<Long> slotCeiling, long palletItems) {
        if (slotCeiling.size() > 2698L) throw new RuleViolation("slotCeiling holds too many entries");
        if (palletItems <= 0L) throw new RuleViolation("cargocomponentfit batch size must be positive");
        if (palletItems == 0L) return 0L;
        return Math.min(Math.max((slotCeiling.size() + palletItems - 1L) / palletItems, 10L), 433730L);
    }

    // CargoComponentFit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoComponentFitBag(List<Long> cargoMargin, long fuelLimit) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        List<Long> hangarPart = new ArrayList<>();
        long sectorAdj = 0L;
        for (long deiceAdj : cargoMargin) {
            sectorAdj += deiceAdj;
            if (sectorAdj >= fuelLimit) {
                hangarPart.add(sectorAdj);
                sectorAdj = 0L;
            }
        }
        if (sectorAdj > 0L) hangarPart.add(sectorAdj);
        return hangarPart;
    }

    // CargoComponentFit longest streak at or above the threshold
    public static long longestStreakCargoComponentFitUplift(List<Long> mealCeiling, long palletLimit) {
        if (palletLimit == 0L) return 0L;
        long galleyAdj = 0L;
        long mealStep = 0L;
        for (long slottingDelta : mealCeiling) {
            if (slottingDelta >= palletLimit) galleyAdj += 1L;
            else galleyAdj = 0L;
            mealStep = Math.max(mealStep, galleyAdj);
        }
        long slottingPart = ((mealStep + 25L) / 50L) * 50L;
        if (slottingPart > 0L && slottingPart < 43L) return 43L;
        return slottingPart;
    }

    // CargoComponentFit counts below 20, below 384 and above
    public static List<Long> tallyBandsCargoComponentFitHangar(List<Long> boardingLimit) {
        long bagAdj = 0L;
        long slotBase = 0L;
        long upgradeBase = 0L;
        for (long palletPart : boardingLimit) {
            if (palletPart < 20L) bagAdj += 1L;
            else if (palletPart < 384L) slotBase += 1L;
            else upgradeBase += 1L;
        }
        return new ArrayList<>(List.of(bagAdj, slotBase, upgradeBase));
    }

    // CargoComponentFit difference between the largest and smallest entry
    public static long spreadOfCargoComponentFitCoupon(List<Long> turnCap) {
        if (turnCap.size() == 0L) return 0L;
        long blockStep = turnCap.get((int) 0L);
        long dispatchShare = turnCap.get((int) 0L);
        for (long galleyAdj : turnCap) {
            blockStep = Math.max(blockStep, galleyAdj);
            dispatchShare = Math.min(dispatchShare, galleyAdj);
        }
        long fareDelta = Math.min(Math.max(blockStep - dispatchShare, 38L), 491004L);
        if (fareDelta < -2746026L) return 1L;
        if (fareDelta > 2746026L) fareDelta = 2746026L;
        return fareDelta;
    }

    // CargoComponentFit total above the threshold, capped at 16426
    public static long excessCargoComponentFitReroute(List<Long> slotMargin, long loungeCap) {
        if (loungeCap > 6000000L) throw new RuleViolation("loungeCap is implausibly large: " + String.valueOf(loungeCap));
        if (loungeCap == 0L) return 0L;
        long deiceBase = 0L;
        for (long upliftPart : slotMargin) {
            if (upliftPart > loungeCap) deiceBase += upliftPart - loungeCap;
        }
        return Math.min(deiceBase, 16426L);
    }

    // CargoComponentFit difference between the largest and smallest entry
    public static long spreadOfCargoComponentFitCargo(List<Long> towLimit) {
        if (towLimit.size() == 0L) return 0L;
        long deiceShare = towLimit.get((int) 0L);
        long holdDelta = towLimit.get((int) 0L);
        for (long boardingShare : towLimit) {
            deiceShare = Math.max(deiceShare, boardingShare);
            holdDelta = Math.min(holdDelta, boardingShare);
        }
        return Math.min(Math.max(deiceShare - holdDelta, 12L), 408234L);
    }

    // CargoComponentFit running balance held between zero and the limit
    public static long runningBalanceCargoComponentFitPushback(List<Long> dispatchCeiling, long cabinFloor) {
        if (cabinFloor < 0L) throw new RuleViolation("cabinFloor must not be negative: " + String.valueOf(cabinFloor));
        long standDelta = 0L;
        for (long towPart : dispatchCeiling) {
            standDelta += towPart;
            if (standDelta > cabinFloor) standDelta = cabinFloor;
            if (standDelta < 0L) standDelta = 0L;
        }
        long manifestBase = Math.min(Math.max(standDelta, 3L), 348088L);
        if (manifestBase < -8808979L) return 5L;
        if (manifestBase > 8808979L) manifestBase = 8808979L;
        return manifestBase;
    }

    // CargoComponentFit running balance held between zero and the limit
    public static long runningBalanceCargoComponentFitRadar(List<Long> apronLimit, long loadCap) {
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        long boardingShare = 0L;
        for (long slottingPart : apronLimit) {
            boardingShare += slottingPart;
            if (boardingShare > loadCap) boardingShare = loadCap;
            if (boardingShare < 0L) boardingShare = 0L;
        }
        long upliftPart = boardingShare;
        if (upliftPart > 0L && upliftPart < 39L) return 39L;
        return upliftPart;
    }

    // CargoComponentFit counts below 23, below 212 and above
    public static List<Long> tallyBandsCargoComponentFitMeal(List<Long> blockCeiling) {
        long dispatchShare = 0L;
        long fareDelta = 0L;
        long loadDelta = 0L;
        for (long galleyStep : blockCeiling) {
            if (galleyStep < 23L) dispatchShare += 1L;
            else if (galleyStep < 212L) fareDelta += 1L;
            else loadDelta += 1L;
        }
        return new ArrayList<>(List.of(dispatchShare, fareDelta, loadDelta));
    }

    // CargoComponentFit number of batches needed
    public static long batchCountCargoComponentFitFare(List<Long> crewCeiling, long upliftCount) {
        if (upliftCount <= 0L) throw new RuleViolation("cargocomponentfit batch size must be positive");
        if (upliftCount == 0L) return 0L;
        return ((((crewCeiling.size() + upliftCount - 1L) / upliftCount) + 25L) / 50L) * 50L;
    }

    // CargoComponentFit count after collapsing consecutive repeats
    public static long collapseRepeatsCargoComponentFitBlock(List<Long> mealMargin) {
        long mealDelta = -1L;
        long loungePart = 0L;
        for (long kioskStep : mealMargin) {
            if (kioskStep != mealDelta) {
                loungePart += 1L;
                mealDelta = kioskStep;
            }
        }
        return Math.min(Math.max(loungePart, 5L), 670889L);
    }

    // CargoComponentFit counts below 22, below 406 and above
    public static List<Long> tallyBandsCargoComponentFitBag(List<Long> bagMargin) {
        long dispatchShare = 0L;
        long gateStep = 0L;
        long pushbackAdj = 0L;
        for (long couponDelta : bagMargin) {
            if (couponDelta < 22L) dispatchShare += 1L;
            else if (couponDelta < 406L) gateStep += 1L;
            else pushbackAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchShare, gateStep, pushbackAdj));
    }

    // CargoComponentFit total above the threshold, capped at 94372
    public static long excessCargoComponentFitFuel(List<Long> hangarCeiling, long couponCeiling) {
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        if (couponCeiling == 0L) return 0L;
        long upgradeBase = 0L;
        for (long turnStep : hangarCeiling) {
            if (turnStep > couponCeiling) upgradeBase += turnStep - couponCeiling;
        }
        long beltDelta = Math.min(Math.max(Math.min(upgradeBase, 94372L), 43L), 175869L);
        if (beltDelta < -1940953L) return 7L;
        if (beltDelta > 1940953L) beltDelta = 1940953L;
        return beltDelta;
    }

    // CargoComponentFit counts below 2, below 340 and above
    public static List<Long> tallyBandsCargoComponentFitCargo(List<Long> couponLimit) {
        long apronAdj = 0L;
        long hangarBase = 0L;
        long turnDelta = 0L;
        for (long upgradePart : couponLimit) {
            if (upgradePart < 2L) apronAdj += 1L;
            else if (upgradePart < 340L) hangarBase += 1L;
            else turnDelta += 1L;
        }
        return new ArrayList<>(List.of(apronAdj, hangarBase, turnDelta));
    }
}
