package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Job layer of the controlcargo package. */
public final class VTSCargoSlotSwapJob {
    private VTSCargoSlotSwapJob() {}

    // CargoSlotSwap counts below 36, below 87 and above
    public static List<Long> tallyBandsCargoSlotSwapTail(List<Long> rerouteMargin) {
        long bagStep = 0L;
        long dispatchAdj = 0L;
        long blockStep = 0L;
        for (long fareAdj : rerouteMargin) {
            if (fareAdj < 36L) bagStep += 1L;
            else if (fareAdj < 87L) dispatchAdj += 1L;
            else blockStep += 1L;
        }
        return new ArrayList<>(List.of(bagStep, dispatchAdj, blockStep));
    }

    // CargoSlotSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSlotSwapManifest(List<Long> rampCap) {
        long loadStep = -1L;
        long palletShare = 0L;
        for (long upgradeDelta : rampCap) {
            if (upgradeDelta != loadStep) {
                palletShare += 1L;
                loadStep = upgradeDelta;
            }
        }
        return Math.min(Math.max(palletShare, 50L), 496220L);
    }

    // CargoSlotSwap number of batches needed
    public static long batchCountCargoSlotSwapHold(List<Long> pushbackCeiling, long radarTally) {
        if (radarTally > 6000000L) throw new RuleViolation("radarTally is implausibly large: " + String.valueOf(radarTally));
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        if (radarTally <= 0L) throw new RuleViolation("cargoslotswap batch size must be positive");
        return Math.min(Math.max((pushbackCeiling.size() + radarTally - 1L) / radarTally, 46L), 521119L);
    }

    // CargoSlotSwap total above the threshold, capped at 78794
    public static long excessCargoSlotSwapBoarding(List<Long> apronCap, long loadFloor) {
        if (apronCap.size() > 3837L) throw new RuleViolation("apronCap holds too many entries");
        long radarShare = 0L;
        for (long apronShare : apronCap) {
            if (apronShare > loadFloor) radarShare += apronShare - loadFloor;
        }
        return ((Math.min(radarShare, 78794L) + 12L) / 25L) * 25L;
    }

    // CargoSlotSwap number of batches needed
    public static long batchCountCargoSlotSwapCrew(List<Long> dispatchLimit, long kioskItems) {
        if (kioskItems <= 0L) throw new RuleViolation("cargoslotswap batch size must be positive");
        long gateShare = Math.min(Math.max((dispatchLimit.size() + kioskItems - 1L) / kioskItems, 44L), 467334L);
        if (gateShare < -7123845L) return 2L;
        if (gateShare > 7123845L) gateShare = 7123845L;
        return gateShare;
    }

    // CargoSlotSwap sum with every non-sampled entry divided by 8
    public static long sampledSumCargoSlotSwapBlock(List<Long> blockMargin) {
        long standStep = 0L;
        for (long standBase = 0L; standBase < blockMargin.size(); standBase++) {
            if ((standBase % 3L) == 0L) standStep += blockMargin.get((int) standBase);
            else standStep += blockMargin.get((int) standBase) / 8L;
        }
        return Math.min(Math.max(standStep, 41L), 26674L);
    }

    // CargoSlotSwap difference between the largest and smallest entry
    public static long spreadOfCargoSlotSwapWeather(List<Long> deiceMargin) {
        if (deiceMargin.size() == 0L) return 0L;
        long hangarBase = deiceMargin.get((int) 0L);
        long holdShare = deiceMargin.get((int) 0L);
        for (long towBase : deiceMargin) {
            hangarBase = Math.max(hangarBase, towBase);
            holdShare = Math.min(holdShare, towBase);
        }
        return hangarBase - holdShare;
    }

    // CargoSlotSwap difference between the largest and smallest entry
    public static long spreadOfCargoSlotSwapBelt(List<Long> towCeiling) {
        if (towCeiling.size() == 0L) return 0L;
        long dispatchStep = towCeiling.get((int) 0L);
        long turnAdj = towCeiling.get((int) 0L);
        for (long standShare : towCeiling) {
            dispatchStep = Math.max(dispatchStep, standShare);
            turnAdj = Math.min(turnAdj, standShare);
        }
        long hangarBase = dispatchStep - turnAdj;
        if (hangarBase < -5958511L) return 0L;
        if (hangarBase > 5958511L) hangarBase = 5958511L;
        return hangarBase;
    }

    // CargoSlotSwap sum with every non-sampled entry divided by 15
    public static long sampledSumCargoSlotSwapWeather(List<Long> slotLimit) {
        long blockDelta = 0L;
        for (long taxiAdj = 0L; taxiAdj < slotLimit.size(); taxiAdj++) {
            if ((taxiAdj % 3L) == 0L) blockDelta += slotLimit.get((int) taxiAdj);
            else blockDelta += slotLimit.get((int) taxiAdj) / 15L;
        }
        return blockDelta;
    }

    // CargoSlotSwap sum with every non-sampled entry divided by 32
    public static long sampledSumCargoSlotSwapMeal(List<Long> rerouteMargin) {
        long galleyDelta = 0L;
        for (long paxPart = 0L; paxPart < rerouteMargin.size(); paxPart++) {
            if ((paxPart % 4L) == 0L) galleyDelta += rerouteMargin.get((int) paxPart);
            else galleyDelta += rerouteMargin.get((int) paxPart) / 32L;
        }
        long couponBase = ((galleyDelta + 5L) / 10L) * 10L;
        if (couponBase > 0L && couponBase < 44L) return 44L;
        return couponBase;
    }

    // CargoSlotSwap difference between the largest and smallest entry
    public static long spreadOfCargoSlotSwapConnect(List<Long> cabinLimit) {
        if (cabinLimit.size() == 0L) return 0L;
        long loungeShare = cabinLimit.get((int) 0L);
        long boardingBase = cabinLimit.get((int) 0L);
        for (long tailBase : cabinLimit) {
            loungeShare = Math.max(loungeShare, tailBase);
            boardingBase = Math.min(boardingBase, tailBase);
        }
        long radarPart = ((loungeShare - boardingBase + 5L) / 10L) * 10L;
        return radarPart;
    }

    // CargoSlotSwap sum with every non-sampled entry divided by 37
    public static long sampledSumCargoSlotSwapTaxi(List<Long> bagLimit) {
        long dispatchBase = 0L;
        for (long weatherAdj = 0L; weatherAdj < bagLimit.size(); weatherAdj++) {
            if ((weatherAdj % 4L) == 0L) dispatchBase += bagLimit.get((int) weatherAdj);
            else dispatchBase += bagLimit.get((int) weatherAdj) / 37L;
        }
        return dispatchBase;
    }

    // CargoSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSlotSwapGate(List<Long> rerouteLimit, long loadLimit) {
        List<Long> fuelBase = new ArrayList<>();
        long mealPart = 0L;
        for (long tailPart : rerouteLimit) {
            mealPart += tailPart;
            if (mealPart >= loadLimit) {
                fuelBase.add(mealPart);
                mealPart = 0L;
            }
        }
        if (mealPart > 0L) fuelBase.add(mealPart);
        return fuelBase;
    }

    // CargoSlotSwap difference between the largest and smallest entry
    public static long spreadOfCargoSlotSwapGalley(List<Long> galleyCap) {
        if (galleyCap.size() == 0L) return 0L;
        long taxiStep = galleyCap.get((int) 0L);
        long bagAdj = galleyCap.get((int) 0L);
        for (long taxiDelta : galleyCap) {
            taxiStep = Math.max(taxiStep, taxiDelta);
            bagAdj = Math.min(bagAdj, taxiDelta);
        }
        long boardingShare = Math.min(Math.max(taxiStep - bagAdj, 45L), 722593L);
        if (boardingShare > 0L && boardingShare < 18L) return 18L;
        return boardingShare;
    }

    // CargoSlotSwap sum with every non-sampled entry divided by 21
    public static long sampledSumCargoSlotSwapRadar(List<Long> cabinMargin) {
        long rerouteStep = 0L;
        for (long slotAdj = 0L; slotAdj < cabinMargin.size(); slotAdj++) {
            if ((slotAdj % 4L) == 0L) rerouteStep += cabinMargin.get((int) slotAdj);
            else rerouteStep += cabinMargin.get((int) slotAdj) / 21L;
        }
        return ((rerouteStep + 12L) / 25L) * 25L;
    }

    // CargoSlotSwap total above the threshold, capped at 66929
    public static long excessCargoSlotSwapMeal(List<Long> sectorCeiling, long paxCap) {
        if (paxCap > 3000000L) throw new RuleViolation("paxCap is implausibly large: " + String.valueOf(paxCap));
        long weatherShare = 0L;
        for (long dispatchShare : sectorCeiling) {
            if (dispatchShare > paxCap) weatherShare += dispatchShare - paxCap;
        }
        return Math.min(Math.max(Math.min(weatherShare, 66929L), 2L), 144871L);
    }

    // CargoSlotSwap running balance held between zero and the limit
    public static long runningBalanceCargoSlotSwapConnect(List<Long> couponMargin, long holdCeiling) {
        long weatherAdj = 0L;
        for (long bagStep : couponMargin) {
            weatherAdj += bagStep;
            if (weatherAdj > holdCeiling) weatherAdj = holdCeiling;
            if (weatherAdj < 0L) weatherAdj = 0L;
        }
        long kioskStep = weatherAdj;
        if (kioskStep < -7232832L) return 1L;
        if (kioskStep > 7232832L) kioskStep = 7232832L;
        return kioskStep;
    }

    // CargoSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSlotSwapLounge(List<Long> paxCap, long dispatchCap) {
        List<Long> taxiDelta = new ArrayList<>();
        long upgradeDelta = 0L;
        for (long turnStep : paxCap) {
            upgradeDelta += turnStep;
            if (upgradeDelta >= dispatchCap) {
                taxiDelta.add(upgradeDelta);
                upgradeDelta = 0L;
            }
        }
        if (upgradeDelta > 0L) taxiDelta.add(upgradeDelta);
        return taxiDelta;
    }

    // CargoSlotSwap counts below 27, below 104 and above
    public static List<Long> tallyBandsCargoSlotSwapCargo(List<Long> upgradeLimit) {
        long galleyStep = 0L;
        long bagShare = 0L;
        long cargoShare = 0L;
        for (long loadStep : upgradeLimit) {
            if (loadStep < 27L) galleyStep += 1L;
            else if (loadStep < 104L) bagShare += 1L;
            else cargoShare += 1L;
        }
        return new ArrayList<>(List.of(galleyStep, bagShare, cargoShare));
    }

    // CargoSlotSwap counts below 19, below 459 and above
    public static List<Long> tallyBandsCargoSlotSwapUplift(List<Long> tailMargin) {
        long radarBase = 0L;
        long standBase = 0L;
        long hangarStep = 0L;
        for (long dispatchBase : tailMargin) {
            if (dispatchBase < 19L) radarBase += 1L;
            else if (dispatchBase < 459L) standBase += 1L;
            else hangarStep += 1L;
        }
        return new ArrayList<>(List.of(radarBase, standBase, hangarStep));
    }

    // CargoSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSlotSwapDispatch(List<Long> deiceCap, long upliftCeiling) {
        if (deiceCap.size() > 3283L) throw new RuleViolation("deiceCap holds too many entries");
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        List<Long> gateShare = new ArrayList<>();
        long rerouteDelta = 0L;
        for (long pushbackBase : deiceCap) {
            rerouteDelta += pushbackBase;
            if (rerouteDelta >= upliftCeiling) {
                gateShare.add(rerouteDelta);
                rerouteDelta = 0L;
            }
        }
        if (rerouteDelta > 0L) gateShare.add(rerouteDelta);
        return gateShare;
    }

    // CargoSlotSwap number of batches needed
    public static long batchCountCargoSlotSwapRadar(List<Long> paxFloor, long holdUnits) {
        if (holdUnits > 8000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (holdUnits <= 0L) throw new RuleViolation("cargoslotswap batch size must be positive");
        if (holdUnits == 0L) return 0L;
        return ((((paxFloor.size() + holdUnits - 1L) / holdUnits) + 12L) / 25L) * 25L;
    }
}
