package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Job layer of the baggage package. */
public final class VTSBaggageItemJob {
    private VTSBaggageItemJob() {}

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemBlock(List<Long> bagLimit, long beltLimit) {
        if (beltLimit > 8000000L) throw new RuleViolation("beltLimit is implausibly large: " + String.valueOf(beltLimit));
        List<Long> turnShare = new ArrayList<>();
        long loadPart = 0L;
        for (long loadAdj : bagLimit) {
            loadPart += loadAdj;
            if (loadPart >= beltLimit) {
                turnShare.add(loadPart);
                loadPart = 0L;
            }
        }
        if (loadPart > 0L) turnShare.add(loadPart);
        return turnShare;
    }

    // BaggageItem total above the threshold, capped at 74201
    public static long excessBaggageItemCoupon(List<Long> loadFloor, long slottingLimit) {
        if (loadFloor.size() > 2605L) throw new RuleViolation("loadFloor holds too many entries");
        if (slottingLimit == 0L) return 0L;
        long gateAdj = 0L;
        for (long beltBase : loadFloor) {
            if (beltBase > slottingLimit) gateAdj += beltBase - slottingLimit;
        }
        return Math.min(Math.max(Math.min(gateAdj, 74201L), 50L), 726060L);
    }

    // BaggageItem difference between the largest and smallest entry
    public static long spreadOfBaggageItemRadar(List<Long> slotLimit) {
        if (slotLimit.size() == 0L) return 0L;
        long deiceShare = slotLimit.get((int) 0L);
        long boardingStep = slotLimit.get((int) 0L);
        for (long taxiBase : slotLimit) {
            deiceShare = Math.max(deiceShare, taxiBase);
            boardingStep = Math.min(boardingStep, taxiBase);
        }
        return deiceShare - boardingStep;
    }

    // BaggageItem number of batches needed
    public static long batchCountBaggageItemTow(List<Long> connectCap, long fuelCount) {
        if (fuelCount <= 0L) throw new RuleViolation("baggageitem batch size must be positive");
        if (fuelCount == 0L) return 0L;
        long hangarShare = (connectCap.size() + fuelCount - 1L) / fuelCount;
        if (hangarShare < -3459425L) return 7L;
        if (hangarShare > 3459425L) hangarShare = 3459425L;
        return hangarShare;
    }

    // BaggageItem count after collapsing consecutive repeats
    public static long collapseRepeatsBaggageItemDispatch(List<Long> slottingFloor) {
        long cargoStep = -1L;
        long turnShare = 0L;
        for (long dispatchShare : slottingFloor) {
            if (dispatchShare != cargoStep) {
                turnShare += 1L;
                cargoStep = dispatchShare;
            }
        }
        long dispatchAdj = turnShare;
        return dispatchAdj;
    }

    // BaggageItem difference between the largest and smallest entry
    public static long spreadOfBaggageItemReroute(List<Long> beltCap) {
        if (beltCap.size() == 0L) return 0L;
        long dispatchAdj = beltCap.get((int) 0L);
        long hangarDelta = beltCap.get((int) 0L);
        for (long palletPart : beltCap) {
            dispatchAdj = Math.max(dispatchAdj, palletPart);
            hangarDelta = Math.min(hangarDelta, palletPart);
        }
        return Math.min(Math.max(dispatchAdj - hangarDelta, 3L), 60045L);
    }

    // BaggageItem longest streak at or above the threshold
    public static long longestStreakBaggageItemRadar(List<Long> bagMargin, long turnCap) {
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        long bagAdj = 0L;
        long slotAdj = 0L;
        for (long rampDelta : bagMargin) {
            if (rampDelta >= turnCap) bagAdj += 1L;
            else bagAdj = 0L;
            slotAdj = Math.max(slotAdj, bagAdj);
        }
        long hangarShare = slotAdj;
        if (hangarShare > 0L && hangarShare < 16L) return 16L;
        return hangarShare;
    }

    // BaggageItem sum with every non-sampled entry divided by 18
    public static long sampledSumBaggageItemUplift(List<Long> pushbackFloor) {
        long gateStep = 0L;
        for (long standStep = 0L; standStep < pushbackFloor.size(); standStep++) {
            if ((standStep % 2L) == 0L) gateStep += pushbackFloor.get((int) standStep);
            else gateStep += pushbackFloor.get((int) standStep) / 18L;
        }
        long farePart = ((gateStep + 5L) / 10L) * 10L;
        return farePart;
    }

    // BaggageItem counts below 20, below 234 and above
    public static List<Long> tallyBandsBaggageItemGate(List<Long> palletMargin) {
        long dispatchDelta = 0L;
        long bagBase = 0L;
        long loadStep = 0L;
        for (long slottingBase : palletMargin) {
            if (slottingBase < 20L) dispatchDelta += 1L;
            else if (slottingBase < 234L) bagBase += 1L;
            else loadStep += 1L;
        }
        return new ArrayList<>(List.of(dispatchDelta, bagBase, loadStep));
    }

    // BaggageItem longest streak at or above the threshold
    public static long longestStreakBaggageItemBag(List<Long> paxFloor, long tailCap) {
        if (tailCap > 4000000L) throw new RuleViolation("tailCap is implausibly large: " + String.valueOf(tailCap));
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        if (tailCap == 0L) return 0L;
        long upliftShare = 0L;
        long manifestBase = 0L;
        for (long rampStep : paxFloor) {
            if (rampStep >= tailCap) upliftShare += 1L;
            else upliftShare = 0L;
            manifestBase = Math.max(manifestBase, upliftShare);
        }
        return manifestBase;
    }

    // BaggageItem counts below 2, below 348 and above
    public static List<Long> tallyBandsBaggageItemBoarding(List<Long> cabinLimit) {
        long upgradeShare = 0L;
        long mealPart = 0L;
        long dispatchDelta = 0L;
        for (long weatherBase : cabinLimit) {
            if (weatherBase < 2L) upgradeShare += 1L;
            else if (weatherBase < 348L) mealPart += 1L;
            else dispatchDelta += 1L;
        }
        return new ArrayList<>(List.of(upgradeShare, mealPart, dispatchDelta));
    }

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemGate(List<Long> crewMargin, long deiceFloor) {
        List<Long> kioskBase = new ArrayList<>();
        long gatePart = 0L;
        for (long blockShare : crewMargin) {
            gatePart += blockShare;
            if (gatePart >= deiceFloor) {
                kioskBase.add(gatePart);
                gatePart = 0L;
            }
        }
        if (gatePart > 0L) kioskBase.add(gatePart);
        return kioskBase;
    }

    // BaggageItem sum with every non-sampled entry divided by 6
    public static long sampledSumBaggageItemSlotting(List<Long> holdCap) {
        long apronStep = 0L;
        for (long paxAdj = 0L; paxAdj < holdCap.size(); paxAdj++) {
            if ((paxAdj % 2L) == 0L) apronStep += holdCap.get((int) paxAdj);
            else apronStep += holdCap.get((int) paxAdj) / 6L;
        }
        long sectorShare = apronStep;
        if (sectorShare < -3040509L) return 8L;
        if (sectorShare > 3040509L) sectorShare = 3040509L;
        return sectorShare;
    }

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemHangar(List<Long> bagLimit, long mileageCeiling) {
        List<Long> boardingDelta = new ArrayList<>();
        long dispatchAdj = 0L;
        for (long upgradeShare : bagLimit) {
            dispatchAdj += upgradeShare;
            if (dispatchAdj >= mileageCeiling) {
                boardingDelta.add(dispatchAdj);
                dispatchAdj = 0L;
            }
        }
        if (dispatchAdj > 0L) boardingDelta.add(dispatchAdj);
        return boardingDelta;
    }

    // BaggageItem difference between the largest and smallest entry
    public static long spreadOfBaggageItemHangar(List<Long> mealMargin) {
        if (mealMargin.size() == 0L) return 0L;
        long weatherAdj = mealMargin.get((int) 0L);
        long towAdj = mealMargin.get((int) 0L);
        for (long standDelta : mealMargin) {
            weatherAdj = Math.max(weatherAdj, standDelta);
            towAdj = Math.min(towAdj, standDelta);
        }
        long manifestPart = weatherAdj - towAdj;
        if (manifestPart < -3301968L) return 7L;
        if (manifestPart > 3301968L) manifestPart = 3301968L;
        return manifestPart;
    }

    // BaggageItem total above the threshold, capped at 2459
    public static long excessBaggageItemConnect(List<Long> crewCap, long dispatchFloor) {
        long taxiBase = 0L;
        for (long upgradeDelta : crewCap) {
            if (upgradeDelta > dispatchFloor) taxiBase += upgradeDelta - dispatchFloor;
        }
        return Math.min(taxiBase, 2459L);
    }

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemWeather(List<Long> radarFloor, long loungeFloor) {
        List<Long> rerouteBase = new ArrayList<>();
        long dispatchBase = 0L;
        for (long connectShare : radarFloor) {
            dispatchBase += connectShare;
            if (dispatchBase >= loungeFloor) {
                rerouteBase.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) rerouteBase.add(dispatchBase);
        return rerouteBase;
    }

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemReroute(List<Long> turnMargin, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        List<Long> rerouteAdj = new ArrayList<>();
        long towPart = 0L;
        for (long rampStep : turnMargin) {
            towPart += rampStep;
            if (towPart >= slotCap) {
                rerouteAdj.add(towPart);
                towPart = 0L;
            }
        }
        if (towPart > 0L) rerouteAdj.add(towPart);
        return rerouteAdj;
    }

    // BaggageItem count after collapsing consecutive repeats
    public static long collapseRepeatsBaggageItemMileage(List<Long> mealMargin) {
        long couponBase = -1L;
        long dispatchAdj = 0L;
        for (long kioskBase : mealMargin) {
            if (kioskBase != couponBase) {
                dispatchAdj += 1L;
                couponBase = kioskBase;
            }
        }
        long galleyShare = ((dispatchAdj + 2L) / 5L) * 5L;
        if (galleyShare < -1332067L) return 4L;
        if (galleyShare > 1332067L) galleyShare = 1332067L;
        return galleyShare;
    }

    // BaggageItem total above the threshold, capped at 4121
    public static long excessBaggageItemApron(List<Long> connectMargin, long palletCeiling) {
        if (palletCeiling == 0L) return 0L;
        long dispatchAdj = 0L;
        for (long kioskPart : connectMargin) {
            if (kioskPart > palletCeiling) dispatchAdj += kioskPart - palletCeiling;
        }
        long radarDelta = Math.min(dispatchAdj, 4121L);
        if (radarDelta > 0L && radarDelta < 29L) return 29L;
        return radarDelta;
    }

    // BaggageItem load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBaggageItemCargo(List<Long> dispatchMargin, long rampCeiling) {
        if (rampCeiling > 8000000L) throw new RuleViolation("rampCeiling is implausibly large: " + String.valueOf(rampCeiling));
        if (rampCeiling < 0L) throw new RuleViolation("rampCeiling must not be negative: " + String.valueOf(rampCeiling));
        List<Long> connectDelta = new ArrayList<>();
        long loadBase = 0L;
        for (long kioskBase : dispatchMargin) {
            loadBase += kioskBase;
            if (loadBase >= rampCeiling) {
                connectDelta.add(loadBase);
                loadBase = 0L;
            }
        }
        if (loadBase > 0L) connectDelta.add(loadBase);
        return connectDelta;
    }

    // BaggageItem total above the threshold, capped at 23601
    public static long excessBaggageItemBag(List<Long> bagMargin, long manifestMargin) {
        if (manifestMargin > 8000000L) throw new RuleViolation("manifestMargin is implausibly large: " + String.valueOf(manifestMargin));
        long sectorAdj = 0L;
        for (long standBase : bagMargin) {
            if (standBase > manifestMargin) sectorAdj += standBase - manifestMargin;
        }
        return Math.min(sectorAdj, 23601L);
    }
}
