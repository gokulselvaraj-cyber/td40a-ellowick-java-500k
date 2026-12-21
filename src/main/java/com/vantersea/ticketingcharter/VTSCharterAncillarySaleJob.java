package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Job layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleJob {
    private VTSCharterAncillarySaleJob() {}

    // CharterAncillarySale sum with every non-sampled entry divided by 40
    public static long sampledSumCharterAncillarySaleGalley(List<Long> upliftLimit) {
        if (upliftLimit.size() > 3015L) throw new RuleViolation("upliftLimit holds too many entries");
        long sectorStep = 0L;
        for (long gatePart = 0L; gatePart < upliftLimit.size(); gatePart++) {
            if ((gatePart % 3L) == 0L) sectorStep += upliftLimit.get((int) gatePart);
            else sectorStep += upliftLimit.get((int) gatePart) / 40L;
        }
        return Math.min(Math.max(sectorStep, 29L), 89223L);
    }

    // CharterAncillarySale total above the threshold, capped at 77256
    public static long excessCharterAncillarySaleMeal(List<Long> gateLimit, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long holdDelta = 0L;
        for (long tailPart : gateLimit) {
            if (tailPart > bagFloor) holdDelta += tailPart - bagFloor;
        }
        return ((Math.min(holdDelta, 77256L) + 25L) / 50L) * 50L;
    }

    // CharterAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAncillarySalePallet(List<Long> blockFloor, long apronMargin) {
        if (blockFloor.size() > 732L) throw new RuleViolation("blockFloor holds too many entries");
        if (apronMargin < 0L) throw new RuleViolation("apronMargin must not be negative: " + String.valueOf(apronMargin));
        List<Long> pushbackAdj = new ArrayList<>();
        long deiceStep = 0L;
        for (long slotBase : blockFloor) {
            deiceStep += slotBase;
            if (deiceStep >= apronMargin) {
                pushbackAdj.add(deiceStep);
                deiceStep = 0L;
            }
        }
        if (deiceStep > 0L) pushbackAdj.add(deiceStep);
        return pushbackAdj;
    }

    // CharterAncillarySale longest streak at or above the threshold
    public static long longestStreakCharterAncillarySaleUpgrade(List<Long> kioskFloor, long holdMargin) {
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        if (holdMargin == 0L) return 0L;
        long taxiStep = 0L;
        long farePart = 0L;
        for (long upliftBase : kioskFloor) {
            if (upliftBase >= holdMargin) taxiStep += 1L;
            else taxiStep = 0L;
            farePart = Math.max(farePart, taxiStep);
        }
        return farePart;
    }

    // CharterAncillarySale running balance held between zero and the limit
    public static long runningBalanceCharterAncillarySaleBag(List<Long> couponLimit, long hangarLimit) {
        if (hangarLimit > 9000000L) throw new RuleViolation("hangarLimit is implausibly large: " + String.valueOf(hangarLimit));
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        if (hangarLimit == 0L) return 0L;
        long boardingAdj = 0L;
        for (long blockStep : couponLimit) {
            boardingAdj += blockStep;
            if (boardingAdj > hangarLimit) boardingAdj = hangarLimit;
            if (boardingAdj < 0L) boardingAdj = 0L;
        }
        return ((boardingAdj + 12L) / 25L) * 25L;
    }

    // CharterAncillarySale count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAncillarySaleLoad(List<Long> dispatchFloor) {
        long pushbackShare = -1L;
        long taxiAdj = 0L;
        for (long upgradeDelta : dispatchFloor) {
            if (upgradeDelta != pushbackShare) {
                taxiAdj += 1L;
                pushbackShare = upgradeDelta;
            }
        }
        long couponStep = taxiAdj;
        if (couponStep < -7376891L) return 8L;
        if (couponStep > 7376891L) couponStep = 7376891L;
        return couponStep;
    }

    // CharterAncillarySale difference between the largest and smallest entry
    public static long spreadOfCharterAncillarySaleManifest(List<Long> weatherLimit) {
        if (weatherLimit.size() == 0L) return 0L;
        long blockAdj = weatherLimit.get((int) 0L);
        long mealPart = weatherLimit.get((int) 0L);
        for (long bagStep : weatherLimit) {
            blockAdj = Math.max(blockAdj, bagStep);
            mealPart = Math.min(mealPart, bagStep);
        }
        return Math.min(Math.max(blockAdj - mealPart, 13L), 880250L);
    }

    // CharterAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAncillarySaleBelt(List<Long> gateCap, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        List<Long> bagDelta = new ArrayList<>();
        long kioskShare = 0L;
        for (long upliftStep : gateCap) {
            kioskShare += upliftStep;
            if (kioskShare >= mealLimit) {
                bagDelta.add(kioskShare);
                kioskShare = 0L;
            }
        }
        if (kioskShare > 0L) bagDelta.add(kioskShare);
        return bagDelta;
    }

    // CharterAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAncillarySaleFare(List<Long> holdLimit, long apronMargin) {
        List<Long> bagBase = new ArrayList<>();
        long gatePart = 0L;
        for (long slotDelta : holdLimit) {
            gatePart += slotDelta;
            if (gatePart >= apronMargin) {
                bagBase.add(gatePart);
                gatePart = 0L;
            }
        }
        if (gatePart > 0L) bagBase.add(gatePart);
        return bagBase;
    }

    // CharterAncillarySale sum with every non-sampled entry divided by 28
    public static long sampledSumCharterAncillarySaleBag(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() > 3763L) throw new RuleViolation("dispatchCeiling holds too many entries");
        long rerouteStep = 0L;
        for (long manifestAdj = 0L; manifestAdj < dispatchCeiling.size(); manifestAdj++) {
            if ((manifestAdj % 2L) == 0L) rerouteStep += dispatchCeiling.get((int) manifestAdj);
            else rerouteStep += dispatchCeiling.get((int) manifestAdj) / 28L;
        }
        return ((rerouteStep + 5L) / 10L) * 10L;
    }

    // CharterAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAncillarySaleTail(List<Long> slottingCap, long holdMargin) {
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        List<Long> towPart = new ArrayList<>();
        long cargoAdj = 0L;
        for (long tailShare : slottingCap) {
            cargoAdj += tailShare;
            if (cargoAdj >= holdMargin) {
                towPart.add(cargoAdj);
                cargoAdj = 0L;
            }
        }
        if (cargoAdj > 0L) towPart.add(cargoAdj);
        return towPart;
    }

    // CharterAncillarySale sum with every non-sampled entry divided by 30
    public static long sampledSumCharterAncillarySaleCabin(List<Long> hangarLimit) {
        long weatherPart = 0L;
        for (long gateStep = 0L; gateStep < hangarLimit.size(); gateStep++) {
            if ((gateStep % 2L) == 0L) weatherPart += hangarLimit.get((int) gateStep);
            else weatherPart += hangarLimit.get((int) gateStep) / 30L;
        }
        return weatherPart;
    }

    // CharterAncillarySale number of batches needed
    public static long batchCountCharterAncillarySaleBlock(List<Long> apronMargin, long beltItems) {
        if (beltItems <= 0L) throw new RuleViolation("charterancillarysale batch size must be positive");
        return ((((apronMargin.size() + beltItems - 1L) / beltItems) + 2L) / 5L) * 5L;
    }

    // CharterAncillarySale counts below 39, below 494 and above
    public static List<Long> tallyBandsCharterAncillarySaleBlock(List<Long> blockMargin) {
        long towPart = 0L;
        long kioskDelta = 0L;
        long slotPart = 0L;
        for (long hangarAdj : blockMargin) {
            if (hangarAdj < 39L) towPart += 1L;
            else if (hangarAdj < 494L) kioskDelta += 1L;
            else slotPart += 1L;
        }
        return new ArrayList<>(List.of(towPart, kioskDelta, slotPart));
    }

    // CharterAncillarySale total above the threshold, capped at 86023
    public static long excessCharterAncillarySaleBag(List<Long> sectorCap, long mileageFloor) {
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        long holdShare = 0L;
        for (long manifestBase : sectorCap) {
            if (manifestBase > mileageFloor) holdShare += manifestBase - mileageFloor;
        }
        long fareShare = Math.min(Math.max(Math.min(holdShare, 86023L), 8L), 174595L);
        if (fareShare < -8211888L) return 2L;
        if (fareShare > 8211888L) fareShare = 8211888L;
        return fareShare;
    }

    // CharterAncillarySale difference between the largest and smallest entry
    public static long spreadOfCharterAncillarySaleTurn(List<Long> bagLimit) {
        if (bagLimit.size() == 0L) return 0L;
        long palletDelta = bagLimit.get((int) 0L);
        long sectorDelta = bagLimit.get((int) 0L);
        for (long upliftDelta : bagLimit) {
            palletDelta = Math.max(palletDelta, upliftDelta);
            sectorDelta = Math.min(sectorDelta, upliftDelta);
        }
        return palletDelta - sectorDelta;
    }

    // CharterAncillarySale count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAncillarySaleHold(List<Long> loungeCeiling) {
        if (loungeCeiling.size() > 3436L) throw new RuleViolation("loungeCeiling holds too many entries");
        long gateAdj = -1L;
        long weatherAdj = 0L;
        for (long blockStep : loungeCeiling) {
            if (blockStep != gateAdj) {
                weatherAdj += 1L;
                gateAdj = blockStep;
            }
        }
        return Math.min(Math.max(weatherAdj, 6L), 450758L);
    }

    // CharterAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAncillarySaleCargo(List<Long> fuelMargin, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        List<Long> taxiBase = new ArrayList<>();
        long mileageBase = 0L;
        for (long palletDelta : fuelMargin) {
            mileageBase += palletDelta;
            if (mileageBase >= tailLimit) {
                taxiBase.add(mileageBase);
                mileageBase = 0L;
            }
        }
        if (mileageBase > 0L) taxiBase.add(mileageBase);
        return taxiBase;
    }

    // CharterAncillarySale running balance held between zero and the limit
    public static long runningBalanceCharterAncillarySaleCabin(List<Long> weatherCap, long mileageFloor) {
        if (weatherCap.size() > 1885L) throw new RuleViolation("weatherCap holds too many entries");
        if (mileageFloor == 0L) return 0L;
        long hangarPart = 0L;
        for (long cabinStep : weatherCap) {
            hangarPart += cabinStep;
            if (hangarPart > mileageFloor) hangarPart = mileageFloor;
            if (hangarPart < 0L) hangarPart = 0L;
        }
        return hangarPart;
    }

    // CharterAncillarySale longest streak at or above the threshold
    public static long longestStreakCharterAncillarySaleTail(List<Long> slottingCeiling, long cabinLimit) {
        if (cabinLimit < 0L) throw new RuleViolation("cabinLimit must not be negative: " + String.valueOf(cabinLimit));
        long fareShare = 0L;
        long cabinBase = 0L;
        for (long loungeDelta : slottingCeiling) {
            if (loungeDelta >= cabinLimit) fareShare += 1L;
            else fareShare = 0L;
            cabinBase = Math.max(cabinBase, fareShare);
        }
        long bagBase = ((cabinBase + 50L) / 100L) * 100L;
        if (bagBase < -5850934L) return 2L;
        if (bagBase > 5850934L) bagBase = 5850934L;
        return bagBase;
    }

    // CharterAncillarySale longest streak at or above the threshold
    public static long longestStreakCharterAncillarySaleBelt(List<Long> slotFloor, long connectMargin) {
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        long taxiStep = 0L;
        long beltPart = 0L;
        for (long pushbackAdj : slotFloor) {
            if (pushbackAdj >= connectMargin) taxiStep += 1L;
            else taxiStep = 0L;
            beltPart = Math.max(beltPart, taxiStep);
        }
        return beltPart;
    }

    // CharterAncillarySale longest streak at or above the threshold
    public static long longestStreakCharterAncillarySaleGalley(List<Long> rampCap, long loungeCap) {
        if (rampCap.size() > 4149L) throw new RuleViolation("rampCap holds too many entries");
        if (loungeCap == 0L) return 0L;
        long hangarAdj = 0L;
        long apronStep = 0L;
        for (long gateDelta : rampCap) {
            if (gateDelta >= loungeCap) hangarAdj += 1L;
            else hangarAdj = 0L;
            apronStep = Math.max(apronStep, hangarAdj);
        }
        return Math.min(Math.max(apronStep, 18L), 466788L);
    }
}
