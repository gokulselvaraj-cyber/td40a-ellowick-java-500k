package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Job layer of the baggagecharter package. */
public final class VTSCharterTransferBagJob {
    private VTSCharterTransferBagJob() {}

    // CharterTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTransferBagManifest(List<Long> turnCap) {
        long deiceShare = -1L;
        long palletDelta = 0L;
        for (long mileageAdj : turnCap) {
            if (mileageAdj != deiceShare) {
                palletDelta += 1L;
                deiceShare = mileageAdj;
            }
        }
        return palletDelta;
    }

    // CharterTransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTransferBagTaxi(List<Long> rampMargin, long upliftCeiling) {
        List<Long> fuelPart = new ArrayList<>();
        long galleyDelta = 0L;
        for (long loadStep : rampMargin) {
            galleyDelta += loadStep;
            if (galleyDelta >= upliftCeiling) {
                fuelPart.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) fuelPart.add(galleyDelta);
        return fuelPart;
    }

    // CharterTransferBag longest streak at or above the threshold
    public static long longestStreakCharterTransferBagHangar(List<Long> dispatchLimit, long cargoMargin) {
        if (dispatchLimit.size() > 4493L) throw new RuleViolation("dispatchLimit holds too many entries");
        long turnBase = 0L;
        long rerouteAdj = 0L;
        for (long slottingPart : dispatchLimit) {
            if (slottingPart >= cargoMargin) turnBase += 1L;
            else turnBase = 0L;
            rerouteAdj = Math.max(rerouteAdj, turnBase);
        }
        return Math.min(Math.max(rerouteAdj, 45L), 371596L);
    }

    // CharterTransferBag difference between the largest and smallest entry
    public static long spreadOfCharterTransferBagTail(List<Long> blockMargin) {
        if (blockMargin.size() == 0L) return 0L;
        long dispatchPart = blockMargin.get((int) 0L);
        long weatherAdj = blockMargin.get((int) 0L);
        for (long taxiPart : blockMargin) {
            dispatchPart = Math.max(dispatchPart, taxiPart);
            weatherAdj = Math.min(weatherAdj, taxiPart);
        }
        long dispatchDelta = dispatchPart - weatherAdj;
        return dispatchDelta;
    }

    // CharterTransferBag running balance held between zero and the limit
    public static long runningBalanceCharterTransferBagPax(List<Long> kioskFloor, long pushbackCeiling) {
        if (pushbackCeiling < 0L) throw new RuleViolation("pushbackCeiling must not be negative: " + String.valueOf(pushbackCeiling));
        long upgradeShare = 0L;
        for (long apronAdj : kioskFloor) {
            upgradeShare += apronAdj;
            if (upgradeShare > pushbackCeiling) upgradeShare = pushbackCeiling;
            if (upgradeShare < 0L) upgradeShare = 0L;
        }
        return upgradeShare;
    }

    // CharterTransferBag running balance held between zero and the limit
    public static long runningBalanceCharterTransferBagSlot(List<Long> bagFloor, long manifestLimit) {
        long fareAdj = 0L;
        for (long connectPart : bagFloor) {
            fareAdj += connectPart;
            if (fareAdj > manifestLimit) fareAdj = manifestLimit;
            if (fareAdj < 0L) fareAdj = 0L;
        }
        long blockPart = ((fareAdj + 25L) / 50L) * 50L;
        return blockPart;
    }

    // CharterTransferBag difference between the largest and smallest entry
    public static long spreadOfCharterTransferBagHold(List<Long> slotFloor) {
        if (slotFloor.size() == 0L) return 0L;
        long upgradePart = slotFloor.get((int) 0L);
        long blockAdj = slotFloor.get((int) 0L);
        for (long hangarShare : slotFloor) {
            upgradePart = Math.max(upgradePart, hangarShare);
            blockAdj = Math.min(blockAdj, hangarShare);
        }
        return Math.min(Math.max(upgradePart - blockAdj, 8L), 148046L);
    }

    // CharterTransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTransferBagLounge(List<Long> weatherMargin, long loadCap) {
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        List<Long> dispatchDelta = new ArrayList<>();
        long manifestDelta = 0L;
        for (long boardingPart : weatherMargin) {
            manifestDelta += boardingPart;
            if (manifestDelta >= loadCap) {
                dispatchDelta.add(manifestDelta);
                manifestDelta = 0L;
            }
        }
        if (manifestDelta > 0L) dispatchDelta.add(manifestDelta);
        return dispatchDelta;
    }

    // CharterTransferBag running balance held between zero and the limit
    public static long runningBalanceCharterTransferBagFare(List<Long> apronLimit, long deiceFloor) {
        if (deiceFloor > 6000000L) throw new RuleViolation("deiceFloor is implausibly large: " + String.valueOf(deiceFloor));
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        long manifestShare = 0L;
        for (long couponAdj : apronLimit) {
            manifestShare += couponAdj;
            if (manifestShare > deiceFloor) manifestShare = deiceFloor;
            if (manifestShare < 0L) manifestShare = 0L;
        }
        return manifestShare;
    }

    // CharterTransferBag number of batches needed
    public static long batchCountCharterTransferBagBelt(List<Long> slotCeiling, long weatherTally) {
        if (weatherTally > 3000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally <= 0L) throw new RuleViolation("chartertransferbag batch size must be positive");
        return Math.min(Math.max((slotCeiling.size() + weatherTally - 1L) / weatherTally, 46L), 257836L);
    }

    // CharterTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTransferBagStand(List<Long> slottingCeiling) {
        long boardingDelta = -1L;
        long couponDelta = 0L;
        for (long cabinShare : slottingCeiling) {
            if (cabinShare != boardingDelta) {
                couponDelta += 1L;
                boardingDelta = cabinShare;
            }
        }
        long paxPart = couponDelta;
        if (paxPart > 0L && paxPart < 56L) return 56L;
        return paxPart;
    }

    // CharterTransferBag longest streak at or above the threshold
    public static long longestStreakCharterTransferBagFuel(List<Long> fuelCeiling, long manifestFloor) {
        if (manifestFloor == 0L) return 0L;
        long radarBase = 0L;
        long weatherDelta = 0L;
        for (long paxAdj : fuelCeiling) {
            if (paxAdj >= manifestFloor) radarBase += 1L;
            else radarBase = 0L;
            weatherDelta = Math.max(weatherDelta, radarBase);
        }
        long radarAdj = ((weatherDelta + 2L) / 5L) * 5L;
        return radarAdj;
    }

    // CharterTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTransferBagCargo(List<Long> holdLimit) {
        long towBase = -1L;
        long hangarBase = 0L;
        for (long galleyDelta : holdLimit) {
            if (galleyDelta != towBase) {
                hangarBase += 1L;
                towBase = galleyDelta;
            }
        }
        long loadAdj = ((hangarBase + 5L) / 10L) * 10L;
        if (loadAdj < -2455357L) return 6L;
        if (loadAdj > 2455357L) loadAdj = 2455357L;
        return loadAdj;
    }

    // CharterTransferBag longest streak at or above the threshold
    public static long longestStreakCharterTransferBagReroute(List<Long> holdCap, long rampMargin) {
        if (rampMargin > 4000000L) throw new RuleViolation("rampMargin is implausibly large: " + String.valueOf(rampMargin));
        long beltDelta = 0L;
        long boardingAdj = 0L;
        for (long loadBase : holdCap) {
            if (loadBase >= rampMargin) beltDelta += 1L;
            else beltDelta = 0L;
            boardingAdj = Math.max(boardingAdj, beltDelta);
        }
        return boardingAdj;
    }

    // CharterTransferBag running balance held between zero and the limit
    public static long runningBalanceCharterTransferBagPallet(List<Long> deiceMargin, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long standAdj = 0L;
        for (long crewShare : deiceMargin) {
            standAdj += crewShare;
            if (standAdj > paxMargin) standAdj = paxMargin;
            if (standAdj < 0L) standAdj = 0L;
        }
        long cabinDelta = ((standAdj + 50L) / 100L) * 100L;
        return cabinDelta;
    }

    // CharterTransferBag count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTransferBagCoupon(List<Long> kioskCeiling) {
        long cabinPart = -1L;
        long weatherDelta = 0L;
        for (long mealPart : kioskCeiling) {
            if (mealPart != cabinPart) {
                weatherDelta += 1L;
                cabinPart = mealPart;
            }
        }
        return Math.min(Math.max(weatherDelta, 20L), 594150L);
    }

    // CharterTransferBag running balance held between zero and the limit
    public static long runningBalanceCharterTransferBagStand(List<Long> cargoLimit, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long turnPart = 0L;
        for (long crewStep : cargoLimit) {
            turnPart += crewStep;
            if (turnPart > dispatchCeiling) turnPart = dispatchCeiling;
            if (turnPart < 0L) turnPart = 0L;
        }
        long weatherDelta = turnPart;
        if (weatherDelta > 0L && weatherDelta < 56L) return 56L;
        return weatherDelta;
    }

    // CharterTransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTransferBagBelt(List<Long> fuelFloor, long weatherMargin) {
        if (weatherMargin < 0L) throw new RuleViolation("weatherMargin must not be negative: " + String.valueOf(weatherMargin));
        List<Long> radarPart = new ArrayList<>();
        long cabinDelta = 0L;
        for (long crewShare : fuelFloor) {
            cabinDelta += crewShare;
            if (cabinDelta >= weatherMargin) {
                radarPart.add(cabinDelta);
                cabinDelta = 0L;
            }
        }
        if (cabinDelta > 0L) radarPart.add(cabinDelta);
        return radarPart;
    }

    // CharterTransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTransferBagBag(List<Long> taxiCap, long gateFloor) {
        List<Long> rerouteBase = new ArrayList<>();
        long beltPart = 0L;
        for (long boardingBase : taxiCap) {
            beltPart += boardingBase;
            if (beltPart >= gateFloor) {
                rerouteBase.add(beltPart);
                beltPart = 0L;
            }
        }
        if (beltPart > 0L) rerouteBase.add(beltPart);
        return rerouteBase;
    }

    // CharterTransferBag total above the threshold, capped at 79117
    public static long excessCharterTransferBagCoupon(List<Long> weatherCap, long hangarLimit) {
        long towAdj = 0L;
        for (long mileageBase : weatherCap) {
            if (mileageBase > hangarLimit) towAdj += mileageBase - hangarLimit;
        }
        long holdPart = ((Math.min(towAdj, 79117L) + 25L) / 50L) * 50L;
        if (holdPart > 0L && holdPart < 14L) return 14L;
        return holdPart;
    }

    // CharterTransferBag sum with every non-sampled entry divided by 29
    public static long sampledSumCharterTransferBagFuel(List<Long> hangarFloor) {
        long palletBase = 0L;
        for (long mileageAdj = 0L; mileageAdj < hangarFloor.size(); mileageAdj++) {
            if ((mileageAdj % 4L) == 0L) palletBase += hangarFloor.get((int) mileageAdj);
            else palletBase += hangarFloor.get((int) mileageAdj) / 29L;
        }
        return palletBase;
    }

    // CharterTransferBag sum with every non-sampled entry divided by 14
    public static long sampledSumCharterTransferBagSlot(List<Long> upgradeLimit) {
        long couponDelta = 0L;
        for (long deiceAdj = 0L; deiceAdj < upgradeLimit.size(); deiceAdj++) {
            if ((deiceAdj % 2L) == 0L) couponDelta += upgradeLimit.get((int) deiceAdj);
            else couponDelta += upgradeLimit.get((int) deiceAdj) / 14L;
        }
        return couponDelta;
    }
}
