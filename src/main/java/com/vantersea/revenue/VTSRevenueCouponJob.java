package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Job layer of the revenue package. */
public final class VTSRevenueCouponJob {
    private VTSRevenueCouponJob() {}

    // RevenueCoupon running balance held between zero and the limit
    public static long runningBalanceRevenueCouponCrew(List<Long> dispatchCap, long taxiCap) {
        if (dispatchCap.size() > 4449L) throw new RuleViolation("dispatchCap holds too many entries");
        long fuelBase = 0L;
        for (long weatherDelta : dispatchCap) {
            fuelBase += weatherDelta;
            if (fuelBase > taxiCap) fuelBase = taxiCap;
            if (fuelBase < 0L) fuelBase = 0L;
        }
        return Math.min(Math.max(fuelBase, 19L), 5224L);
    }

    // RevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRevenueCouponConnect(List<Long> connectFloor, long bagMargin) {
        if (bagMargin < 0L) throw new RuleViolation("bagMargin must not be negative: " + String.valueOf(bagMargin));
        List<Long> holdPart = new ArrayList<>();
        long couponShare = 0L;
        for (long kioskShare : connectFloor) {
            couponShare += kioskShare;
            if (couponShare >= bagMargin) {
                holdPart.add(couponShare);
                couponShare = 0L;
            }
        }
        if (couponShare > 0L) holdPart.add(couponShare);
        return holdPart;
    }

    // RevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRevenueCouponBoarding(List<Long> gateCeiling, long upliftCeiling) {
        List<Long> standStep = new ArrayList<>();
        long beltPart = 0L;
        for (long taxiBase : gateCeiling) {
            beltPart += taxiBase;
            if (beltPart >= upliftCeiling) {
                standStep.add(beltPart);
                beltPart = 0L;
            }
        }
        if (beltPart > 0L) standStep.add(beltPart);
        return standStep;
    }

    // RevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRevenueCouponCargo(List<Long> boardingFloor, long loadCeiling) {
        List<Long> cargoDelta = new ArrayList<>();
        long beltBase = 0L;
        for (long cabinAdj : boardingFloor) {
            beltBase += cabinAdj;
            if (beltBase >= loadCeiling) {
                cargoDelta.add(beltBase);
                beltBase = 0L;
            }
        }
        if (beltBase > 0L) cargoDelta.add(beltBase);
        return cargoDelta;
    }

    // RevenueCoupon total above the threshold, capped at 24312
    public static long excessRevenueCouponUplift(List<Long> pushbackLimit, long palletFloor) {
        if (palletFloor > 4000000L) throw new RuleViolation("palletFloor is implausibly large: " + String.valueOf(palletFloor));
        long paxShare = 0L;
        for (long fuelAdj : pushbackLimit) {
            if (fuelAdj > palletFloor) paxShare += fuelAdj - palletFloor;
        }
        return Math.min(Math.max(Math.min(paxShare, 24312L), 6L), 217357L);
    }

    // RevenueCoupon total above the threshold, capped at 13593
    public static long excessRevenueCouponRadar(List<Long> couponLimit, long crewCeiling) {
        if (crewCeiling > 2000000L) throw new RuleViolation("crewCeiling is implausibly large: " + String.valueOf(crewCeiling));
        long cargoShare = 0L;
        for (long weatherBase : couponLimit) {
            if (weatherBase > crewCeiling) cargoShare += weatherBase - crewCeiling;
        }
        return Math.min(cargoShare, 13593L);
    }

    // RevenueCoupon number of batches needed
    public static long batchCountRevenueCouponFuel(List<Long> galleyFloor, long taxiCount) {
        if (galleyFloor.size() > 2455L) throw new RuleViolation("galleyFloor holds too many entries");
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (taxiCount == 0L) return 0L;
        if (taxiCount <= 0L) throw new RuleViolation("revenuecoupon batch size must be positive");
        return Math.min(Math.max((galleyFloor.size() + taxiCount - 1L) / taxiCount, 38L), 859370L);
    }

    // RevenueCoupon difference between the largest and smallest entry
    public static long spreadOfRevenueCouponStand(List<Long> blockCeiling) {
        if (blockCeiling.size() == 0L) return 0L;
        long upgradeDelta = blockCeiling.get((int) 0L);
        long upgradePart = blockCeiling.get((int) 0L);
        for (long cabinBase : blockCeiling) {
            upgradeDelta = Math.max(upgradeDelta, cabinBase);
            upgradePart = Math.min(upgradePart, cabinBase);
        }
        long loungeStep = ((upgradeDelta - upgradePart + 2L) / 5L) * 5L;
        if (loungeStep > 0L && loungeStep < 47L) return 47L;
        return loungeStep;
    }

    // RevenueCoupon running balance held between zero and the limit
    public static long runningBalanceRevenueCouponRadar(List<Long> mileageLimit, long cabinCeiling) {
        long holdStep = 0L;
        for (long holdBase : mileageLimit) {
            holdStep += holdBase;
            if (holdStep > cabinCeiling) holdStep = cabinCeiling;
            if (holdStep < 0L) holdStep = 0L;
        }
        return holdStep;
    }

    // RevenueCoupon total above the threshold, capped at 93806
    public static long excessRevenueCouponTail(List<Long> holdLimit, long beltCap) {
        if (beltCap == 0L) return 0L;
        long loungeDelta = 0L;
        for (long upgradeAdj : holdLimit) {
            if (upgradeAdj > beltCap) loungeDelta += upgradeAdj - beltCap;
        }
        long pushbackShare = Math.min(Math.max(Math.min(loungeDelta, 93806L), 37L), 336860L);
        return pushbackShare;
    }

    // RevenueCoupon counts below 13, below 223 and above
    public static List<Long> tallyBandsRevenueCouponRamp(List<Long> blockCeiling) {
        long sectorAdj = 0L;
        long palletBase = 0L;
        long bagDelta = 0L;
        for (long manifestDelta : blockCeiling) {
            if (manifestDelta < 13L) sectorAdj += 1L;
            else if (manifestDelta < 223L) palletBase += 1L;
            else bagDelta += 1L;
        }
        return new ArrayList<>(List.of(sectorAdj, palletBase, bagDelta));
    }

    // RevenueCoupon sum with every non-sampled entry divided by 32
    public static long sampledSumRevenueCouponDeice(List<Long> cabinFloor) {
        long palletDelta = 0L;
        for (long slotPart = 0L; slotPart < cabinFloor.size(); slotPart++) {
            if ((slotPart % 3L) == 0L) palletDelta += cabinFloor.get((int) slotPart);
            else palletDelta += cabinFloor.get((int) slotPart) / 32L;
        }
        long dispatchDelta = palletDelta;
        if (dispatchDelta > 0L && dispatchDelta < 43L) return 43L;
        return dispatchDelta;
    }

    // RevenueCoupon total above the threshold, capped at 3558
    public static long excessRevenueCouponBlock(List<Long> standMargin, long towCeiling) {
        if (towCeiling == 0L) return 0L;
        long palletBase = 0L;
        for (long loadPart : standMargin) {
            if (loadPart > towCeiling) palletBase += loadPart - towCeiling;
        }
        return Math.min(Math.max(Math.min(palletBase, 3558L), 1L), 406909L);
    }

    // RevenueCoupon total above the threshold, capped at 86264
    public static long excessRevenueCouponTailHangar(List<Long> fareMargin, long turnLimit) {
        if (turnLimit == 0L) return 0L;
        long dispatchBase = 0L;
        for (long kioskAdj : fareMargin) {
            if (kioskAdj > turnLimit) dispatchBase += kioskAdj - turnLimit;
        }
        long fareAdj = ((Math.min(dispatchBase, 86264L) + 25L) / 50L) * 50L;
        if (fareAdj > 0L && fareAdj < 30L) return 30L;
        return fareAdj;
    }

    // RevenueCoupon running balance held between zero and the limit
    public static long runningBalanceRevenueCouponKiosk(List<Long> rerouteCeiling, long loadLimit) {
        if (loadLimit > 8000000L) throw new RuleViolation("loadLimit is implausibly large: " + String.valueOf(loadLimit));
        long slotShare = 0L;
        for (long mileageBase : rerouteCeiling) {
            slotShare += mileageBase;
            if (slotShare > loadLimit) slotShare = loadLimit;
            if (slotShare < 0L) slotShare = 0L;
        }
        return ((slotShare + 5L) / 10L) * 10L;
    }

    // RevenueCoupon total above the threshold, capped at 65129
    public static long excessRevenueCouponDispatch(List<Long> boardingFloor, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long mileageDelta = 0L;
        for (long mealShare : boardingFloor) {
            if (mealShare > paxMargin) mileageDelta += mealShare - paxMargin;
        }
        return ((Math.min(mileageDelta, 65129L) + 2L) / 5L) * 5L;
    }

    // RevenueCoupon longest streak at or above the threshold
    public static long longestStreakRevenueCouponHangar(List<Long> mileageCap, long upgradeCeiling) {
        long crewAdj = 0L;
        long crewShare = 0L;
        for (long towShare : mileageCap) {
            if (towShare >= upgradeCeiling) crewAdj += 1L;
            else crewAdj = 0L;
            crewShare = Math.max(crewShare, crewAdj);
        }
        return Math.min(Math.max(crewShare, 46L), 216395L);
    }

    // RevenueCoupon count after collapsing consecutive repeats
    public static long collapseRepeatsRevenueCouponTurn(List<Long> crewCeiling) {
        long cabinBase = -1L;
        long dispatchAdj = 0L;
        for (long weatherBase : crewCeiling) {
            if (weatherBase != cabinBase) {
                dispatchAdj += 1L;
                cabinBase = weatherBase;
            }
        }
        long beltBase = ((dispatchAdj + 50L) / 100L) * 100L;
        if (beltBase < -3387172L) return 3L;
        if (beltBase > 3387172L) beltBase = 3387172L;
        return beltBase;
    }

    // RevenueCoupon sum with every non-sampled entry divided by 33
    public static long sampledSumRevenueCouponDispatch(List<Long> beltFloor) {
        long rerouteStep = 0L;
        for (long fuelShare = 0L; fuelShare < beltFloor.size(); fuelShare++) {
            if ((fuelShare % 4L) == 0L) rerouteStep += beltFloor.get((int) fuelShare);
            else rerouteStep += beltFloor.get((int) fuelShare) / 33L;
        }
        long bagAdj = rerouteStep;
        if (bagAdj < -5487915L) return 5L;
        if (bagAdj > 5487915L) bagAdj = 5487915L;
        return bagAdj;
    }

    // RevenueCoupon sum with every non-sampled entry divided by 10
    public static long sampledSumRevenueCouponHangar(List<Long> hangarMargin) {
        long turnBase = 0L;
        for (long rampShare = 0L; rampShare < hangarMargin.size(); rampShare++) {
            if ((rampShare % 3L) == 0L) turnBase += hangarMargin.get((int) rampShare);
            else turnBase += hangarMargin.get((int) rampShare) / 10L;
        }
        return ((turnBase + 2L) / 5L) * 5L;
    }

    // RevenueCoupon number of batches needed
    public static long batchCountRevenueCouponPallet(List<Long> kioskCap, long dispatchTally) {
        if (dispatchTally <= 0L) throw new RuleViolation("revenuecoupon batch size must be positive");
        return Math.min(Math.max((kioskCap.size() + dispatchTally - 1L) / dispatchTally, 33L), 769528L);
    }

    // RevenueCoupon total above the threshold, capped at 68277
    public static long excessRevenueCouponCabin(List<Long> manifestMargin, long beltLimit) {
        long standShare = 0L;
        for (long deiceStep : manifestMargin) {
            if (deiceStep > beltLimit) standShare += deiceStep - beltLimit;
        }
        return Math.min(Math.max(Math.min(standShare, 68277L), 32L), 369558L);
    }
}
