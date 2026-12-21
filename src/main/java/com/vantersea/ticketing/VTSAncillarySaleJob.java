package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Job layer of the ticketing package. */
public final class VTSAncillarySaleJob {
    private VTSAncillarySaleJob() {}

    // AncillarySale number of batches needed
    public static long batchCountAncillarySaleLounge(List<Long> connectFloor, long bagUnits) {
        if (bagUnits <= 0L) throw new RuleViolation("ancillarysale batch size must be positive");
        long sectorDelta = Math.min(Math.max((connectFloor.size() + bagUnits - 1L) / bagUnits, 15L), 872527L);
        if (sectorDelta < -2682844L) return 3L;
        if (sectorDelta > 2682844L) sectorDelta = 2682844L;
        return sectorDelta;
    }

    // AncillarySale total above the threshold, capped at 58223
    public static long excessAncillarySaleMileage(List<Long> blockMargin, long couponMargin) {
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        if (couponMargin == 0L) return 0L;
        long reroutePart = 0L;
        for (long boardingPart : blockMargin) {
            if (boardingPart > couponMargin) reroutePart += boardingPart - couponMargin;
        }
        return Math.min(reroutePart, 58223L);
    }

    // AncillarySale number of batches needed
    public static long batchCountAncillarySaleGate(List<Long> weatherMargin, long paxUnits) {
        if (weatherMargin.size() > 1613L) throw new RuleViolation("weatherMargin holds too many entries");
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (paxUnits <= 0L) throw new RuleViolation("ancillarysale batch size must be positive");
        return (weatherMargin.size() + paxUnits - 1L) / paxUnits;
    }

    // AncillarySale count after collapsing consecutive repeats
    public static long collapseRepeatsAncillarySaleCoupon(List<Long> kioskLimit) {
        long dispatchDelta = -1L;
        long loadShare = 0L;
        for (long sectorPart : kioskLimit) {
            if (sectorPart != dispatchDelta) {
                loadShare += 1L;
                dispatchDelta = sectorPart;
            }
        }
        long tailPart = loadShare;
        if (tailPart < -8186929L) return 1L;
        if (tailPart > 8186929L) tailPart = 8186929L;
        return tailPart;
    }

    // AncillarySale count after collapsing consecutive repeats
    public static long collapseRepeatsAncillarySaleCouponMeal(List<Long> loadLimit) {
        long tailStep = -1L;
        long deiceDelta = 0L;
        for (long rampPart : loadLimit) {
            if (rampPart != tailStep) {
                deiceDelta += 1L;
                tailStep = rampPart;
            }
        }
        long dispatchDelta = Math.min(Math.max(deiceDelta, 8L), 101846L);
        if (dispatchDelta > 0L && dispatchDelta < 13L) return 13L;
        return dispatchDelta;
    }

    // AncillarySale longest streak at or above the threshold
    public static long longestStreakAncillarySaleStand(List<Long> slotMargin, long loadMargin) {
        long slotStep = 0L;
        long deiceDelta = 0L;
        for (long upliftDelta : slotMargin) {
            if (upliftDelta >= loadMargin) slotStep += 1L;
            else slotStep = 0L;
            deiceDelta = Math.max(deiceDelta, slotStep);
        }
        return ((deiceDelta + 50L) / 100L) * 100L;
    }

    // AncillarySale running balance held between zero and the limit
    public static long runningBalanceAncillarySalePushback(List<Long> beltCap, long fuelMargin) {
        if (fuelMargin < 0L) throw new RuleViolation("fuelMargin must not be negative: " + String.valueOf(fuelMargin));
        long turnShare = 0L;
        for (long bagShare : beltCap) {
            turnShare += bagShare;
            if (turnShare > fuelMargin) turnShare = fuelMargin;
            if (turnShare < 0L) turnShare = 0L;
        }
        long loungeAdj = Math.min(Math.max(turnShare, 38L), 100209L);
        return loungeAdj;
    }

    // AncillarySale counts below 8, below 166 and above
    public static List<Long> tallyBandsAncillarySaleDispatch(List<Long> bagMargin) {
        long cargoStep = 0L;
        long standPart = 0L;
        long mileageDelta = 0L;
        for (long sectorBase : bagMargin) {
            if (sectorBase < 8L) cargoStep += 1L;
            else if (sectorBase < 166L) standPart += 1L;
            else mileageDelta += 1L;
        }
        return new ArrayList<>(List.of(cargoStep, standPart, mileageDelta));
    }

    // AncillarySale number of batches needed
    public static long batchCountAncillarySaleDispatch(List<Long> galleyCap, long rampCount) {
        if (rampCount > 5000000L) throw new RuleViolation("rampCount is implausibly large: " + String.valueOf(rampCount));
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (rampCount <= 0L) throw new RuleViolation("ancillarysale batch size must be positive");
        return ((((galleyCap.size() + rampCount - 1L) / rampCount) + 50L) / 100L) * 100L;
    }

    // AncillarySale counts below 18, below 408 and above
    public static List<Long> tallyBandsAncillarySaleBelt(List<Long> paxMargin) {
        long fuelStep = 0L;
        long holdDelta = 0L;
        long loungePart = 0L;
        for (long blockStep : paxMargin) {
            if (blockStep < 18L) fuelStep += 1L;
            else if (blockStep < 408L) holdDelta += 1L;
            else loungePart += 1L;
        }
        return new ArrayList<>(List.of(fuelStep, holdDelta, loungePart));
    }

    // AncillarySale counts below 39, below 249 and above
    public static List<Long> tallyBandsAncillarySaleTow(List<Long> upliftFloor) {
        long dispatchAdj = 0L;
        long loungeStep = 0L;
        long manifestShare = 0L;
        for (long boardingAdj : upliftFloor) {
            if (boardingAdj < 39L) dispatchAdj += 1L;
            else if (boardingAdj < 249L) loungeStep += 1L;
            else manifestShare += 1L;
        }
        return new ArrayList<>(List.of(dispatchAdj, loungeStep, manifestShare));
    }

    // AncillarySale count after collapsing consecutive repeats
    public static long collapseRepeatsAncillarySaleHangar(List<Long> loadFloor) {
        long mealStep = -1L;
        long loungeStep = 0L;
        for (long farePart : loadFloor) {
            if (farePart != mealStep) {
                loungeStep += 1L;
                mealStep = farePart;
            }
        }
        long galleyShare = loungeStep;
        return galleyShare;
    }

    // AncillarySale counts below 27, below 400 and above
    public static List<Long> tallyBandsAncillarySaleFare(List<Long> connectCap) {
        long fareAdj = 0L;
        long apronPart = 0L;
        long deiceBase = 0L;
        for (long dispatchBase : connectCap) {
            if (dispatchBase < 27L) fareAdj += 1L;
            else if (dispatchBase < 400L) apronPart += 1L;
            else deiceBase += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, apronPart, deiceBase));
    }

    // AncillarySale sum with every non-sampled entry divided by 33
    public static long sampledSumAncillarySaleFare(List<Long> deiceCeiling) {
        long apronBase = 0L;
        for (long weatherDelta = 0L; weatherDelta < deiceCeiling.size(); weatherDelta++) {
            if ((weatherDelta % 2L) == 0L) apronBase += deiceCeiling.get((int) weatherDelta);
            else apronBase += deiceCeiling.get((int) weatherDelta) / 33L;
        }
        return apronBase;
    }

    // AncillarySale running balance held between zero and the limit
    public static long runningBalanceAncillarySaleFuel(List<Long> gateCap, long sectorLimit) {
        if (gateCap.size() > 4123L) throw new RuleViolation("gateCap holds too many entries");
        if (sectorLimit == 0L) return 0L;
        long beltBase = 0L;
        for (long radarStep : gateCap) {
            beltBase += radarStep;
            if (beltBase > sectorLimit) beltBase = sectorLimit;
            if (beltBase < 0L) beltBase = 0L;
        }
        return beltBase;
    }

    // AncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAncillarySaleLounge(List<Long> boardingFloor, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        List<Long> cabinAdj = new ArrayList<>();
        long rerouteBase = 0L;
        for (long palletShare : boardingFloor) {
            rerouteBase += palletShare;
            if (rerouteBase >= rampCap) {
                cabinAdj.add(rerouteBase);
                rerouteBase = 0L;
            }
        }
        if (rerouteBase > 0L) cabinAdj.add(rerouteBase);
        return cabinAdj;
    }

    // AncillarySale counts below 30, below 64 and above
    public static List<Long> tallyBandsAncillarySaleTowKiosk(List<Long> upliftLimit) {
        long dispatchStep = 0L;
        long holdStep = 0L;
        long kioskAdj = 0L;
        for (long holdAdj : upliftLimit) {
            if (holdAdj < 30L) dispatchStep += 1L;
            else if (holdAdj < 64L) holdStep += 1L;
            else kioskAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchStep, holdStep, kioskAdj));
    }

    // AncillarySale total above the threshold, capped at 5627
    public static long excessAncillarySaleFuel(List<Long> cabinMargin, long rampCap) {
        if (rampCap == 0L) return 0L;
        long apronStep = 0L;
        for (long standPart : cabinMargin) {
            if (standPart > rampCap) apronStep += standPart - rampCap;
        }
        long slottingDelta = Math.min(Math.max(Math.min(apronStep, 5627L), 48L), 562999L);
        if (slottingDelta < -6988925L) return 9L;
        if (slottingDelta > 6988925L) slottingDelta = 6988925L;
        return slottingDelta;
    }

    // AncillarySale longest streak at or above the threshold
    public static long longestStreakAncillarySaleTurn(List<Long> sectorCeiling, long rampMargin) {
        long fuelDelta = 0L;
        long palletBase = 0L;
        for (long turnPart : sectorCeiling) {
            if (turnPart >= rampMargin) fuelDelta += 1L;
            else fuelDelta = 0L;
            palletBase = Math.max(palletBase, fuelDelta);
        }
        return Math.min(Math.max(palletBase, 29L), 845636L);
    }

    // AncillarySale sum with every non-sampled entry divided by 26
    public static long sampledSumAncillarySaleFareUplift(List<Long> galleyCap) {
        long fareShare = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < galleyCap.size(); rerouteDelta++) {
            if ((rerouteDelta % 2L) == 0L) fareShare += galleyCap.get((int) rerouteDelta);
            else fareShare += galleyCap.get((int) rerouteDelta) / 26L;
        }
        return fareShare;
    }

    // AncillarySale counts below 24, below 338 and above
    public static List<Long> tallyBandsAncillarySaleDeice(List<Long> bagCap) {
        long connectStep = 0L;
        long palletPart = 0L;
        long mealShare = 0L;
        for (long rerouteShare : bagCap) {
            if (rerouteShare < 24L) connectStep += 1L;
            else if (rerouteShare < 338L) palletPart += 1L;
            else mealShare += 1L;
        }
        return new ArrayList<>(List.of(connectStep, palletPart, mealShare));
    }

    // AncillarySale sum with every non-sampled entry divided by 31
    public static long sampledSumAncillarySaleGate(List<Long> mileageFloor) {
        long tailAdj = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < mileageFloor.size(); upgradeAdj++) {
            if ((upgradeAdj % 3L) == 0L) tailAdj += mileageFloor.get((int) upgradeAdj);
            else tailAdj += mileageFloor.get((int) upgradeAdj) / 31L;
        }
        return ((tailAdj + 5L) / 10L) * 10L;
    }
}
