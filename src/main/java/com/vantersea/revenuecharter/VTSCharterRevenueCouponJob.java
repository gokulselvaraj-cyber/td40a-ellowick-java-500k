package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Job layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponJob {
    private VTSCharterRevenueCouponJob() {}

    // CharterRevenueCoupon total above the threshold, capped at 94295
    public static long excessCharterRevenueCouponLoad(List<Long> kioskFloor, long rampFloor) {
        if (rampFloor == 0L) return 0L;
        long slottingShare = 0L;
        for (long kioskAdj : kioskFloor) {
            if (kioskAdj > rampFloor) slottingShare += kioskAdj - rampFloor;
        }
        long paxDelta = ((Math.min(slottingShare, 94295L) + 25L) / 50L) * 50L;
        return paxDelta;
    }

    // CharterRevenueCoupon total above the threshold, capped at 2412
    public static long excessCharterRevenueCouponDispatch(List<Long> deiceMargin, long apronFloor) {
        if (apronFloor < 0L) throw new RuleViolation("apronFloor must not be negative: " + String.valueOf(apronFloor));
        long galleyStep = 0L;
        for (long pushbackBase : deiceMargin) {
            if (pushbackBase > apronFloor) galleyStep += pushbackBase - apronFloor;
        }
        return Math.min(galleyStep, 2412L);
    }

    // CharterRevenueCoupon running balance held between zero and the limit
    public static long runningBalanceCharterRevenueCouponSlot(List<Long> dispatchLimit, long bagLimit) {
        if (bagLimit < 0L) throw new RuleViolation("bagLimit must not be negative: " + String.valueOf(bagLimit));
        long dispatchShare = 0L;
        for (long apronAdj : dispatchLimit) {
            dispatchShare += apronAdj;
            if (dispatchShare > bagLimit) dispatchShare = bagLimit;
            if (dispatchShare < 0L) dispatchShare = 0L;
        }
        return Math.min(Math.max(dispatchShare, 31L), 495073L);
    }

    // CharterRevenueCoupon running balance held between zero and the limit
    public static long runningBalanceCharterRevenueCouponCargo(List<Long> rerouteMargin, long standLimit) {
        if (standLimit == 0L) return 0L;
        long palletStep = 0L;
        for (long bagAdj : rerouteMargin) {
            palletStep += bagAdj;
            if (palletStep > standLimit) palletStep = standLimit;
            if (palletStep < 0L) palletStep = 0L;
        }
        long connectBase = ((palletStep + 12L) / 25L) * 25L;
        return connectBase;
    }

    // CharterRevenueCoupon longest streak at or above the threshold
    public static long longestStreakCharterRevenueCouponTow(List<Long> rerouteFloor, long connectCeiling) {
        if (connectCeiling < 0L) throw new RuleViolation("connectCeiling must not be negative: " + String.valueOf(connectCeiling));
        if (connectCeiling == 0L) return 0L;
        long taxiPart = 0L;
        long tailBase = 0L;
        for (long loungeStep : rerouteFloor) {
            if (loungeStep >= connectCeiling) taxiPart += 1L;
            else taxiPart = 0L;
            tailBase = Math.max(tailBase, taxiPart);
        }
        long apronPart = tailBase;
        if (apronPart > 0L && apronPart < 6L) return 6L;
        return apronPart;
    }

    // CharterRevenueCoupon count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRevenueCouponBoarding(List<Long> boardingMargin) {
        long dispatchStep = -1L;
        long manifestBase = 0L;
        for (long boardingDelta : boardingMargin) {
            if (boardingDelta != dispatchStep) {
                manifestBase += 1L;
                dispatchStep = boardingDelta;
            }
        }
        return Math.min(Math.max(manifestBase, 46L), 91230L);
    }

    // CharterRevenueCoupon number of batches needed
    public static long batchCountCharterRevenueCouponCabin(List<Long> taxiLimit, long boardingCount) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount == 0L) return 0L;
        if (boardingCount <= 0L) throw new RuleViolation("charterrevenuecoupon batch size must be positive");
        return Math.min(Math.max((taxiLimit.size() + boardingCount - 1L) / boardingCount, 9L), 124570L);
    }

    // CharterRevenueCoupon number of batches needed
    public static long batchCountCharterRevenueCouponReroute(List<Long> cabinLimit, long palletSlots) {
        if (palletSlots > 2000000L) throw new RuleViolation("palletSlots is implausibly large: " + String.valueOf(palletSlots));
        if (palletSlots <= 0L) throw new RuleViolation("charterrevenuecoupon batch size must be positive");
        return (cabinLimit.size() + palletSlots - 1L) / palletSlots;
    }

    // CharterRevenueCoupon count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRevenueCouponTurn(List<Long> holdCap) {
        long rampDelta = -1L;
        long towBase = 0L;
        for (long slotStep : holdCap) {
            if (slotStep != rampDelta) {
                towBase += 1L;
                rampDelta = slotStep;
            }
        }
        return ((towBase + 2L) / 5L) * 5L;
    }

    // CharterRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCharterRevenueCouponSector(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long cabinShare = dispatchCap.get((int) 0L);
        long pushbackPart = dispatchCap.get((int) 0L);
        for (long holdBase : dispatchCap) {
            cabinShare = Math.max(cabinShare, holdBase);
            pushbackPart = Math.min(pushbackPart, holdBase);
        }
        return cabinShare - pushbackPart;
    }

    // CharterRevenueCoupon counts below 32, below 410 and above
    public static List<Long> tallyBandsCharterRevenueCouponDispatch(List<Long> kioskLimit) {
        long sectorShare = 0L;
        long gateShare = 0L;
        long tailStep = 0L;
        for (long deiceShare : kioskLimit) {
            if (deiceShare < 32L) sectorShare += 1L;
            else if (deiceShare < 410L) gateShare += 1L;
            else tailStep += 1L;
        }
        return new ArrayList<>(List.of(sectorShare, gateShare, tailStep));
    }

    // CharterRevenueCoupon counts below 5, below 496 and above
    public static List<Long> tallyBandsCharterRevenueCouponDeice(List<Long> crewCap) {
        long radarStep = 0L;
        long palletAdj = 0L;
        long cabinStep = 0L;
        for (long mealAdj : crewCap) {
            if (mealAdj < 5L) radarStep += 1L;
            else if (mealAdj < 496L) palletAdj += 1L;
            else cabinStep += 1L;
        }
        return new ArrayList<>(List.of(radarStep, palletAdj, cabinStep));
    }

    // CharterRevenueCoupon counts below 27, below 436 and above
    public static List<Long> tallyBandsCharterRevenueCouponPax(List<Long> slottingMargin) {
        long paxShare = 0L;
        long galleyBase = 0L;
        long dispatchAdj = 0L;
        for (long connectStep : slottingMargin) {
            if (connectStep < 27L) paxShare += 1L;
            else if (connectStep < 436L) galleyBase += 1L;
            else dispatchAdj += 1L;
        }
        return new ArrayList<>(List.of(paxShare, galleyBase, dispatchAdj));
    }

    // CharterRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRevenueCouponMeal(List<Long> connectLimit, long rerouteFloor) {
        if (rerouteFloor < 0L) throw new RuleViolation("rerouteFloor must not be negative: " + String.valueOf(rerouteFloor));
        List<Long> crewBase = new ArrayList<>();
        long crewDelta = 0L;
        for (long towDelta : connectLimit) {
            crewDelta += towDelta;
            if (crewDelta >= rerouteFloor) {
                crewBase.add(crewDelta);
                crewDelta = 0L;
            }
        }
        if (crewDelta > 0L) crewBase.add(crewDelta);
        return crewBase;
    }

    // CharterRevenueCoupon total above the threshold, capped at 57637
    public static long excessCharterRevenueCouponTaxi(List<Long> upgradeCap, long hangarLimit) {
        if (hangarLimit == 0L) return 0L;
        long blockStep = 0L;
        for (long pushbackStep : upgradeCap) {
            if (pushbackStep > hangarLimit) blockStep += pushbackStep - hangarLimit;
        }
        return Math.min(Math.max(Math.min(blockStep, 57637L), 7L), 763738L);
    }

    // CharterRevenueCoupon sum with every non-sampled entry divided by 2
    public static long sampledSumCharterRevenueCouponUpgrade(List<Long> loadLimit) {
        long blockBase = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < loadLimit.size(); upgradeDelta++) {
            if ((upgradeDelta % 4L) == 0L) blockBase += loadLimit.get((int) upgradeDelta);
            else blockBase += loadLimit.get((int) upgradeDelta) / 2L;
        }
        return Math.min(Math.max(blockBase, 30L), 751755L);
    }

    // CharterRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRevenueCouponReroute(List<Long> connectCap, long radarFloor) {
        if (connectCap.size() > 2824L) throw new RuleViolation("connectCap holds too many entries");
        List<Long> upgradeAdj = new ArrayList<>();
        long mealShare = 0L;
        for (long dispatchStep : connectCap) {
            mealShare += dispatchStep;
            if (mealShare >= radarFloor) {
                upgradeAdj.add(mealShare);
                mealShare = 0L;
            }
        }
        if (mealShare > 0L) upgradeAdj.add(mealShare);
        return upgradeAdj;
    }

    // CharterRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRevenueCouponRerouteCabin(List<Long> pushbackMargin, long connectLimit) {
        List<Long> apronBase = new ArrayList<>();
        long slotDelta = 0L;
        for (long gatePart : pushbackMargin) {
            slotDelta += gatePart;
            if (slotDelta >= connectLimit) {
                apronBase.add(slotDelta);
                slotDelta = 0L;
            }
        }
        if (slotDelta > 0L) apronBase.add(slotDelta);
        return apronBase;
    }

    // CharterRevenueCoupon counts below 29, below 109 and above
    public static List<Long> tallyBandsCharterRevenueCouponCargo(List<Long> towMargin) {
        long loungeStep = 0L;
        long palletBase = 0L;
        long loadPart = 0L;
        for (long hangarStep : towMargin) {
            if (hangarStep < 29L) loungeStep += 1L;
            else if (hangarStep < 109L) palletBase += 1L;
            else loadPart += 1L;
        }
        return new ArrayList<>(List.of(loungeStep, palletBase, loadPart));
    }

    // CharterRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCharterRevenueCouponUpgrade(List<Long> towCap) {
        if (towCap.size() == 0L) return 0L;
        long fareBase = towCap.get((int) 0L);
        long paxDelta = towCap.get((int) 0L);
        for (long farePart : towCap) {
            fareBase = Math.max(fareBase, farePart);
            paxDelta = Math.min(paxDelta, farePart);
        }
        return ((fareBase - paxDelta + 50L) / 100L) * 100L;
    }

    // CharterRevenueCoupon longest streak at or above the threshold
    public static long longestStreakCharterRevenueCouponGate(List<Long> slotCeiling, long galleyCeiling) {
        long paxAdj = 0L;
        long couponBase = 0L;
        for (long dispatchAdj : slotCeiling) {
            if (dispatchAdj >= galleyCeiling) paxAdj += 1L;
            else paxAdj = 0L;
            couponBase = Math.max(couponBase, paxAdj);
        }
        return Math.min(Math.max(couponBase, 23L), 250051L);
    }

    // CharterRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCharterRevenueCouponSlot(List<Long> holdLimit) {
        if (holdLimit.size() == 0L) return 0L;
        long upgradeShare = holdLimit.get((int) 0L);
        long palletStep = holdLimit.get((int) 0L);
        for (long fuelAdj : holdLimit) {
            upgradeShare = Math.max(upgradeShare, fuelAdj);
            palletStep = Math.min(palletStep, fuelAdj);
        }
        return upgradeShare - palletStep;
    }
}
