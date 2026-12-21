package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Job layer of the baggagecharter package. */
public final class VTSCharterLostReportJob {
    private VTSCharterLostReportJob() {}

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportDispatch(List<Long> beltFloor, long fareCeiling) {
        long apronBase = 0L;
        long taxiAdj = 0L;
        for (long boardingBase : beltFloor) {
            if (boardingBase >= fareCeiling) apronBase += 1L;
            else apronBase = 0L;
            taxiAdj = Math.max(taxiAdj, apronBase);
        }
        long cargoBase = ((taxiAdj + 12L) / 25L) * 25L;
        if (cargoBase > 0L && cargoBase < 13L) return 13L;
        return cargoBase;
    }

    // CharterLostReport sum with every non-sampled entry divided by 18
    public static long sampledSumCharterLostReportTaxi(List<Long> beltMargin) {
        long blockDelta = 0L;
        for (long bagBase = 0L; bagBase < beltMargin.size(); bagBase++) {
            if ((bagBase % 3L) == 0L) blockDelta += beltMargin.get((int) bagBase);
            else blockDelta += beltMargin.get((int) bagBase) / 18L;
        }
        return Math.min(Math.max(blockDelta, 13L), 879445L);
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportHold(List<Long> deiceMargin, long cabinCap) {
        if (cabinCap < 0L) throw new RuleViolation("cabinCap must not be negative: " + String.valueOf(cabinCap));
        if (cabinCap == 0L) return 0L;
        long dispatchPart = 0L;
        long rampBase = 0L;
        for (long loadPart : deiceMargin) {
            if (loadPart >= cabinCap) dispatchPart += 1L;
            else dispatchPart = 0L;
            rampBase = Math.max(rampBase, dispatchPart);
        }
        return ((rampBase + 50L) / 100L) * 100L;
    }

    // CharterLostReport total above the threshold, capped at 58485
    public static long excessCharterLostReportRamp(List<Long> couponFloor, long tailLimit) {
        if (tailLimit == 0L) return 0L;
        long taxiBase = 0L;
        for (long gatePart : couponFloor) {
            if (gatePart > tailLimit) taxiBase += gatePart - tailLimit;
        }
        long cabinBase = Math.min(Math.max(Math.min(taxiBase, 58485L), 44L), 67661L);
        return cabinBase;
    }

    // CharterLostReport sum with every non-sampled entry divided by 37
    public static long sampledSumCharterLostReportPallet(List<Long> rerouteCeiling) {
        long turnShare = 0L;
        for (long mileagePart = 0L; mileagePart < rerouteCeiling.size(); mileagePart++) {
            if ((mileagePart % 3L) == 0L) turnShare += rerouteCeiling.get((int) mileagePart);
            else turnShare += rerouteCeiling.get((int) mileagePart) / 37L;
        }
        long pushbackAdj = Math.min(Math.max(turnShare, 37L), 711215L);
        return pushbackAdj;
    }

    // CharterLostReport difference between the largest and smallest entry
    public static long spreadOfCharterLostReportMeal(List<Long> sectorMargin) {
        if (sectorMargin.size() == 0L) return 0L;
        long towStep = sectorMargin.get((int) 0L);
        long loungePart = sectorMargin.get((int) 0L);
        for (long paxStep : sectorMargin) {
            towStep = Math.max(towStep, paxStep);
            loungePart = Math.min(loungePart, paxStep);
        }
        return towStep - loungePart;
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportCabin(List<Long> upgradeMargin, long mileageCeiling) {
        long beltPart = 0L;
        long connectPart = 0L;
        for (long turnPart : upgradeMargin) {
            if (turnPart >= mileageCeiling) beltPart += 1L;
            else beltPart = 0L;
            connectPart = Math.max(connectPart, beltPart);
        }
        long couponBase = connectPart;
        return couponBase;
    }

    // CharterLostReport sum with every non-sampled entry divided by 32
    public static long sampledSumCharterLostReportSector(List<Long> connectCap) {
        if (connectCap.size() > 4048L) throw new RuleViolation("connectCap holds too many entries");
        long hangarShare = 0L;
        for (long upgradeStep = 0L; upgradeStep < connectCap.size(); upgradeStep++) {
            if ((upgradeStep % 3L) == 0L) hangarShare += connectCap.get((int) upgradeStep);
            else hangarShare += connectCap.get((int) upgradeStep) / 32L;
        }
        return hangarShare;
    }

    // CharterLostReport total above the threshold, capped at 75063
    public static long excessCharterLostReportTurn(List<Long> couponLimit, long gateCeiling) {
        if (couponLimit.size() > 3681L) throw new RuleViolation("couponLimit holds too many entries");
        if (gateCeiling < 0L) throw new RuleViolation("gateCeiling must not be negative: " + String.valueOf(gateCeiling));
        long blockPart = 0L;
        for (long upliftPart : couponLimit) {
            if (upliftPart > gateCeiling) blockPart += upliftPart - gateCeiling;
        }
        return Math.min(Math.max(Math.min(blockPart, 75063L), 18L), 610257L);
    }

    // CharterLostReport number of batches needed
    public static long batchCountCharterLostReportReroute(List<Long> manifestLimit, long connectItems) {
        if (connectItems <= 0L) throw new RuleViolation("charterlostreport batch size must be positive");
        return Math.min(Math.max((manifestLimit.size() + connectItems - 1L) / connectItems, 45L), 482115L);
    }

    // CharterLostReport sum with every non-sampled entry divided by 11
    public static long sampledSumCharterLostReportBelt(List<Long> hangarFloor) {
        long radarStep = 0L;
        for (long bagShare = 0L; bagShare < hangarFloor.size(); bagShare++) {
            if ((bagShare % 4L) == 0L) radarStep += hangarFloor.get((int) bagShare);
            else radarStep += hangarFloor.get((int) bagShare) / 11L;
        }
        return Math.min(Math.max(radarStep, 8L), 305916L);
    }

    // CharterLostReport number of batches needed
    public static long batchCountCharterLostReportBoarding(List<Long> bagCap, long dispatchUnits) {
        if (bagCap.size() > 1654L) throw new RuleViolation("bagCap holds too many entries");
        if (dispatchUnits <= 0L) throw new RuleViolation("charterlostreport batch size must be positive");
        return (bagCap.size() + dispatchUnits - 1L) / dispatchUnits;
    }

    // CharterLostReport running balance held between zero and the limit
    public static long runningBalanceCharterLostReportMileage(List<Long> mealCeiling, long holdCap) {
        if (holdCap > 8000000L) throw new RuleViolation("holdCap is implausibly large: " + String.valueOf(holdCap));
        if (holdCap == 0L) return 0L;
        long dispatchBase = 0L;
        for (long dispatchShare : mealCeiling) {
            dispatchBase += dispatchShare;
            if (dispatchBase > holdCap) dispatchBase = holdCap;
            if (dispatchBase < 0L) dispatchBase = 0L;
        }
        return Math.min(Math.max(dispatchBase, 42L), 168488L);
    }

    // CharterLostReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLostReportCoupon(List<Long> deiceLimit, long bagLimit) {
        if (bagLimit < 0L) throw new RuleViolation("bagLimit must not be negative: " + String.valueOf(bagLimit));
        List<Long> turnPart = new ArrayList<>();
        long slotShare = 0L;
        for (long upgradeDelta : deiceLimit) {
            slotShare += upgradeDelta;
            if (slotShare >= bagLimit) {
                turnPart.add(slotShare);
                slotShare = 0L;
            }
        }
        if (slotShare > 0L) turnPart.add(slotShare);
        return turnPart;
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportCoupon(List<Long> cabinCap, long manifestLimit) {
        if (manifestLimit == 0L) return 0L;
        long dispatchShare = 0L;
        long reroutePart = 0L;
        for (long loungeBase : cabinCap) {
            if (loungeBase >= manifestLimit) dispatchShare += 1L;
            else dispatchShare = 0L;
            reroutePart = Math.max(reroutePart, dispatchShare);
        }
        return Math.min(Math.max(reroutePart, 44L), 760618L);
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportGalley(List<Long> gateCap, long boardingFloor) {
        if (boardingFloor == 0L) return 0L;
        long crewAdj = 0L;
        long pushbackPart = 0L;
        for (long pushbackStep : gateCap) {
            if (pushbackStep >= boardingFloor) crewAdj += 1L;
            else crewAdj = 0L;
            pushbackPart = Math.max(pushbackPart, crewAdj);
        }
        return pushbackPart;
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportDispatchBlock(List<Long> towCeiling, long weatherFloor) {
        if (weatherFloor > 4000000L) throw new RuleViolation("weatherFloor is implausibly large: " + String.valueOf(weatherFloor));
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        if (weatherFloor == 0L) return 0L;
        long holdStep = 0L;
        long turnShare = 0L;
        for (long upliftDelta : towCeiling) {
            if (upliftDelta >= weatherFloor) holdStep += 1L;
            else holdStep = 0L;
            turnShare = Math.max(turnShare, holdStep);
        }
        return turnShare;
    }

    // CharterLostReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLostReportSlotting(List<Long> upliftCeiling, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        List<Long> crewShare = new ArrayList<>();
        long upliftStep = 0L;
        for (long towPart : upliftCeiling) {
            upliftStep += towPart;
            if (upliftStep >= palletLimit) {
                crewShare.add(upliftStep);
                upliftStep = 0L;
            }
        }
        if (upliftStep > 0L) crewShare.add(upliftStep);
        return crewShare;
    }

    // CharterLostReport total above the threshold, capped at 28129
    public static long excessCharterLostReportTow(List<Long> beltFloor, long connectFloor) {
        long radarAdj = 0L;
        for (long sectorStep : beltFloor) {
            if (sectorStep > connectFloor) radarAdj += sectorStep - connectFloor;
        }
        return ((Math.min(radarAdj, 28129L) + 12L) / 25L) * 25L;
    }

    // CharterLostReport longest streak at or above the threshold
    public static long longestStreakCharterLostReportCargo(List<Long> gateMargin, long taxiMargin) {
        if (gateMargin.size() > 2986L) throw new RuleViolation("gateMargin holds too many entries");
        long sectorBase = 0L;
        long connectShare = 0L;
        for (long mealShare : gateMargin) {
            if (mealShare >= taxiMargin) sectorBase += 1L;
            else sectorBase = 0L;
            connectShare = Math.max(connectShare, sectorBase);
        }
        return ((connectShare + 25L) / 50L) * 50L;
    }

    // CharterLostReport sum with every non-sampled entry divided by 4
    public static long sampledSumCharterLostReportTail(List<Long> cargoLimit) {
        long dispatchShare = 0L;
        for (long loungeAdj = 0L; loungeAdj < cargoLimit.size(); loungeAdj++) {
            if ((loungeAdj % 3L) == 0L) dispatchShare += cargoLimit.get((int) loungeAdj);
            else dispatchShare += cargoLimit.get((int) loungeAdj) / 4L;
        }
        return Math.min(Math.max(dispatchShare, 1L), 481307L);
    }

    // CharterLostReport number of batches needed
    public static long batchCountCharterLostReportManifest(List<Long> slotCeiling, long weatherTally) {
        if (weatherTally <= 0L) throw new RuleViolation("charterlostreport batch size must be positive");
        return ((((slotCeiling.size() + weatherTally - 1L) / weatherTally) + 50L) / 100L) * 100L;
    }
}
