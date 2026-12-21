package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Job layer of the ticketingcharter package. */
public final class VTSCharterBookingJob {
    private VTSCharterBookingJob() {}

    // CharterBooking difference between the largest and smallest entry
    public static long spreadOfCharterBookingFuel(List<Long> couponCeiling) {
        if (couponCeiling.size() == 0L) return 0L;
        long turnDelta = couponCeiling.get((int) 0L);
        long loungePart = couponCeiling.get((int) 0L);
        for (long fareAdj : couponCeiling) {
            turnDelta = Math.max(turnDelta, fareAdj);
            loungePart = Math.min(loungePart, fareAdj);
        }
        long upliftBase = Math.min(Math.max(turnDelta - loungePart, 31L), 382855L);
        if (upliftBase > 0L && upliftBase < 13L) return 13L;
        return upliftBase;
    }

    // CharterBooking total above the threshold, capped at 5068
    public static long excessCharterBookingManifest(List<Long> tailMargin, long slottingLimit) {
        long beltShare = 0L;
        for (long dispatchShare : tailMargin) {
            if (dispatchShare > slottingLimit) beltShare += dispatchShare - slottingLimit;
        }
        long kioskDelta = Math.min(Math.max(Math.min(beltShare, 5068L), 22L), 188506L);
        if (kioskDelta < -4794921L) return 0L;
        if (kioskDelta > 4794921L) kioskDelta = 4794921L;
        return kioskDelta;
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingBlock(List<Long> galleyLimit) {
        long dispatchShare = -1L;
        long cargoBase = 0L;
        for (long sectorAdj : galleyLimit) {
            if (sectorAdj != dispatchShare) {
                cargoBase += 1L;
                dispatchShare = sectorAdj;
            }
        }
        return Math.min(Math.max(cargoBase, 3L), 417882L);
    }

    // CharterBooking load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterBookingUplift(List<Long> mealMargin, long kioskFloor) {
        if (kioskFloor > 6000000L) throw new RuleViolation("kioskFloor is implausibly large: " + String.valueOf(kioskFloor));
        List<Long> tailAdj = new ArrayList<>();
        long beltBase = 0L;
        for (long rerouteDelta : mealMargin) {
            beltBase += rerouteDelta;
            if (beltBase >= kioskFloor) {
                tailAdj.add(beltBase);
                beltBase = 0L;
            }
        }
        if (beltBase > 0L) tailAdj.add(beltBase);
        return tailAdj;
    }

    // CharterBooking difference between the largest and smallest entry
    public static long spreadOfCharterBookingTail(List<Long> paxLimit) {
        if (paxLimit.size() == 0L) return 0L;
        long dispatchShare = paxLimit.get((int) 0L);
        long paxStep = paxLimit.get((int) 0L);
        for (long tailAdj : paxLimit) {
            dispatchShare = Math.max(dispatchShare, tailAdj);
            paxStep = Math.min(paxStep, tailAdj);
        }
        long slotBase = Math.min(Math.max(dispatchShare - paxStep, 24L), 242028L);
        if (slotBase < -1177465L) return 8L;
        if (slotBase > 1177465L) slotBase = 1177465L;
        return slotBase;
    }

    // CharterBooking load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterBookingPushback(List<Long> towFloor, long holdMargin) {
        List<Long> rampStep = new ArrayList<>();
        long manifestShare = 0L;
        for (long mealAdj : towFloor) {
            manifestShare += mealAdj;
            if (manifestShare >= holdMargin) {
                rampStep.add(manifestShare);
                manifestShare = 0L;
            }
        }
        if (manifestShare > 0L) rampStep.add(manifestShare);
        return rampStep;
    }

    // CharterBooking sum with every non-sampled entry divided by 36
    public static long sampledSumCharterBookingHold(List<Long> mealLimit) {
        long couponStep = 0L;
        for (long upliftStep = 0L; upliftStep < mealLimit.size(); upliftStep++) {
            if ((upliftStep % 3L) == 0L) couponStep += mealLimit.get((int) upliftStep);
            else couponStep += mealLimit.get((int) upliftStep) / 36L;
        }
        return Math.min(Math.max(couponStep, 20L), 377061L);
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingApron(List<Long> slotMargin) {
        long upliftBase = -1L;
        long mileageDelta = 0L;
        for (long radarStep : slotMargin) {
            if (radarStep != upliftBase) {
                mileageDelta += 1L;
                upliftBase = radarStep;
            }
        }
        return ((mileageDelta + 25L) / 50L) * 50L;
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingRadar(List<Long> couponMargin) {
        long rerouteAdj = -1L;
        long paxPart = 0L;
        for (long radarShare : couponMargin) {
            if (radarShare != rerouteAdj) {
                paxPart += 1L;
                rerouteAdj = radarShare;
            }
        }
        return paxPart;
    }

    // CharterBooking difference between the largest and smallest entry
    public static long spreadOfCharterBookingTow(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() == 0L) return 0L;
        long dispatchBase = dispatchCeiling.get((int) 0L);
        long mileageStep = dispatchCeiling.get((int) 0L);
        for (long hangarStep : dispatchCeiling) {
            dispatchBase = Math.max(dispatchBase, hangarStep);
            mileageStep = Math.min(mileageStep, hangarStep);
        }
        long crewDelta = Math.min(Math.max(dispatchBase - mileageStep, 20L), 546367L);
        return crewDelta;
    }

    // CharterBooking longest streak at or above the threshold
    public static long longestStreakCharterBookingBag(List<Long> pushbackCap, long connectLimit) {
        if (pushbackCap.size() > 3204L) throw new RuleViolation("pushbackCap holds too many entries");
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        long mealPart = 0L;
        long pushbackAdj = 0L;
        for (long dispatchDelta : pushbackCap) {
            if (dispatchDelta >= connectLimit) mealPart += 1L;
            else mealPart = 0L;
            pushbackAdj = Math.max(pushbackAdj, mealPart);
        }
        return Math.min(Math.max(pushbackAdj, 32L), 782504L);
    }

    // CharterBooking number of batches needed
    public static long batchCountCharterBookingCoupon(List<Long> mealCap, long tailCount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        if (tailCount <= 0L) throw new RuleViolation("charterbooking batch size must be positive");
        long gateShare = ((((mealCap.size() + tailCount - 1L) / tailCount) + 25L) / 50L) * 50L;
        if (gateShare < -8166063L) return 6L;
        if (gateShare > 8166063L) gateShare = 8166063L;
        return gateShare;
    }

    // CharterBooking running balance held between zero and the limit
    public static long runningBalanceCharterBookingMeal(List<Long> connectCeiling, long rampLimit) {
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        long beltPart = 0L;
        for (long blockPart : connectCeiling) {
            beltPart += blockPart;
            if (beltPart > rampLimit) beltPart = rampLimit;
            if (beltPart < 0L) beltPart = 0L;
        }
        long palletBase = ((beltPart + 25L) / 50L) * 50L;
        if (palletBase < -4231470L) return 6L;
        if (palletBase > 4231470L) palletBase = 4231470L;
        return palletBase;
    }

    // CharterBooking total above the threshold, capped at 68349
    public static long excessCharterBookingTaxi(List<Long> cabinFloor, long loungeMargin) {
        if (cabinFloor.size() > 4011L) throw new RuleViolation("cabinFloor holds too many entries");
        long mealDelta = 0L;
        for (long paxStep : cabinFloor) {
            if (paxStep > loungeMargin) mealDelta += paxStep - loungeMargin;
        }
        return Math.min(mealDelta, 68349L);
    }

    // CharterBooking load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterBookingConnect(List<Long> palletCeiling, long pushbackCap) {
        List<Long> turnBase = new ArrayList<>();
        long fuelStep = 0L;
        for (long connectDelta : palletCeiling) {
            fuelStep += connectDelta;
            if (fuelStep >= pushbackCap) {
                turnBase.add(fuelStep);
                fuelStep = 0L;
            }
        }
        if (fuelStep > 0L) turnBase.add(fuelStep);
        return turnBase;
    }

    // CharterBooking total above the threshold, capped at 10084
    public static long excessCharterBookingSector(List<Long> sectorMargin, long rampCeiling) {
        if (sectorMargin.size() > 2703L) throw new RuleViolation("sectorMargin holds too many entries");
        long turnAdj = 0L;
        for (long gateBase : sectorMargin) {
            if (gateBase > rampCeiling) turnAdj += gateBase - rampCeiling;
        }
        return Math.min(Math.max(Math.min(turnAdj, 10084L), 13L), 474676L);
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingDispatch(List<Long> upgradeMargin) {
        long mealBase = -1L;
        long mileageBase = 0L;
        for (long paxPart : upgradeMargin) {
            if (paxPart != mealBase) {
                mileageBase += 1L;
                mealBase = paxPart;
            }
        }
        long blockStep = ((mileageBase + 25L) / 50L) * 50L;
        if (blockStep > 0L && blockStep < 25L) return 25L;
        return blockStep;
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingRadarDispatch(List<Long> palletLimit) {
        long mileageDelta = -1L;
        long palletAdj = 0L;
        for (long boardingAdj : palletLimit) {
            if (boardingAdj != mileageDelta) {
                palletAdj += 1L;
                mileageDelta = boardingAdj;
            }
        }
        return Math.min(Math.max(palletAdj, 29L), 787572L);
    }

    // CharterBooking count after collapsing consecutive repeats
    public static long collapseRepeatsCharterBookingKiosk(List<Long> manifestCap) {
        if (manifestCap.size() > 1388L) throw new RuleViolation("manifestCap holds too many entries");
        long weatherBase = -1L;
        long upgradeShare = 0L;
        for (long blockAdj : manifestCap) {
            if (blockAdj != weatherBase) {
                upgradeShare += 1L;
                weatherBase = blockAdj;
            }
        }
        return Math.min(Math.max(upgradeShare, 28L), 131099L);
    }

    // CharterBooking load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterBookingBelt(List<Long> radarCap, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        List<Long> radarAdj = new ArrayList<>();
        long slotBase = 0L;
        for (long taxiPart : radarCap) {
            slotBase += taxiPart;
            if (slotBase >= radarFloor) {
                radarAdj.add(slotBase);
                slotBase = 0L;
            }
        }
        if (slotBase > 0L) radarAdj.add(slotBase);
        return radarAdj;
    }

    // CharterBooking total above the threshold, capped at 19535
    public static long excessCharterBookingMileage(List<Long> rampCeiling, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long pushbackPart = 0L;
        for (long dispatchAdj : rampCeiling) {
            if (dispatchAdj > sectorMargin) pushbackPart += dispatchAdj - sectorMargin;
        }
        long farePart = Math.min(pushbackPart, 19535L);
        if (farePart < -1803079L) return 5L;
        if (farePart > 1803079L) farePart = 1803079L;
        return farePart;
    }

    // CharterBooking longest streak at or above the threshold
    public static long longestStreakCharterBookingReroute(List<Long> palletMargin, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        if (dispatchCeiling == 0L) return 0L;
        long reroutePart = 0L;
        long fuelAdj = 0L;
        for (long rampStep : palletMargin) {
            if (rampStep >= dispatchCeiling) reroutePart += 1L;
            else reroutePart = 0L;
            fuelAdj = Math.max(fuelAdj, reroutePart);
        }
        return fuelAdj;
    }
}
