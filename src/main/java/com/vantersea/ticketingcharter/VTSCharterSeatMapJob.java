package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Job layer of the ticketingcharter package. */
public final class VTSCharterSeatMapJob {
    private VTSCharterSeatMapJob() {}

    // CharterSeatMap difference between the largest and smallest entry
    public static long spreadOfCharterSeatMapRamp(List<Long> dispatchLimit) {
        if (dispatchLimit.size() > 2930L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (dispatchLimit.size() == 0L) return 0L;
        long dispatchStep = dispatchLimit.get((int) 0L);
        long apronStep = dispatchLimit.get((int) 0L);
        for (long mileageStep : dispatchLimit) {
            dispatchStep = Math.max(dispatchStep, mileageStep);
            apronStep = Math.min(apronStep, mileageStep);
        }
        return dispatchStep - apronStep;
    }

    // CharterSeatMap running balance held between zero and the limit
    public static long runningBalanceCharterSeatMapTow(List<Long> dispatchMargin, long connectCeiling) {
        if (connectCeiling < 0L) throw new RuleViolation("connectCeiling must not be negative: " + String.valueOf(connectCeiling));
        if (connectCeiling == 0L) return 0L;
        long mealAdj = 0L;
        for (long towAdj : dispatchMargin) {
            mealAdj += towAdj;
            if (mealAdj > connectCeiling) mealAdj = connectCeiling;
            if (mealAdj < 0L) mealAdj = 0L;
        }
        long mealDelta = mealAdj;
        return mealDelta;
    }

    // CharterSeatMap longest streak at or above the threshold
    public static long longestStreakCharterSeatMapUpgrade(List<Long> dispatchLimit, long turnCeiling) {
        if (dispatchLimit.size() > 1626L) throw new RuleViolation("dispatchLimit holds too many entries");
        long manifestPart = 0L;
        long standStep = 0L;
        for (long connectDelta : dispatchLimit) {
            if (connectDelta >= turnCeiling) manifestPart += 1L;
            else manifestPart = 0L;
            standStep = Math.max(standStep, manifestPart);
        }
        return Math.min(Math.max(standStep, 45L), 706911L);
    }

    // CharterSeatMap difference between the largest and smallest entry
    public static long spreadOfCharterSeatMapConnect(List<Long> slottingCap) {
        if (slottingCap.size() == 0L) return 0L;
        long blockPart = slottingCap.get((int) 0L);
        long paxBase = slottingCap.get((int) 0L);
        for (long radarShare : slottingCap) {
            blockPart = Math.max(blockPart, radarShare);
            paxBase = Math.min(paxBase, radarShare);
        }
        long bagStep = ((blockPart - paxBase + 2L) / 5L) * 5L;
        return bagStep;
    }

    // CharterSeatMap number of batches needed
    public static long batchCountCharterSeatMapTaxi(List<Long> crewCeiling, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return 0L;
        if (deiceItems <= 0L) throw new RuleViolation("charterseatmap batch size must be positive");
        return (crewCeiling.size() + deiceItems - 1L) / deiceItems;
    }

    // CharterSeatMap total above the threshold, capped at 10541
    public static long excessCharterSeatMapTail(List<Long> rerouteFloor, long palletCap) {
        if (palletCap < 0L) throw new RuleViolation("palletCap must not be negative: " + String.valueOf(palletCap));
        long pushbackDelta = 0L;
        for (long deiceAdj : rerouteFloor) {
            if (deiceAdj > palletCap) pushbackDelta += deiceAdj - palletCap;
        }
        long crewAdj = Math.min(pushbackDelta, 10541L);
        return crewAdj;
    }

    // CharterSeatMap sum with every non-sampled entry divided by 38
    public static long sampledSumCharterSeatMapSlot(List<Long> cabinCeiling) {
        long loungeDelta = 0L;
        for (long towShare = 0L; towShare < cabinCeiling.size(); towShare++) {
            if ((towShare % 2L) == 0L) loungeDelta += cabinCeiling.get((int) towShare);
            else loungeDelta += cabinCeiling.get((int) towShare) / 38L;
        }
        long mileageDelta = loungeDelta;
        return mileageDelta;
    }

    // CharterSeatMap total above the threshold, capped at 35767
    public static long excessCharterSeatMapRamp(List<Long> upliftFloor, long deiceCap) {
        long rerouteBase = 0L;
        for (long beltPart : upliftFloor) {
            if (beltPart > deiceCap) rerouteBase += beltPart - deiceCap;
        }
        return ((Math.min(rerouteBase, 35767L) + 2L) / 5L) * 5L;
    }

    // CharterSeatMap difference between the largest and smallest entry
    public static long spreadOfCharterSeatMapUpgrade(List<Long> fuelFloor) {
        if (fuelFloor.size() == 0L) return 0L;
        long fuelDelta = fuelFloor.get((int) 0L);
        long palletAdj = fuelFloor.get((int) 0L);
        for (long boardingStep : fuelFloor) {
            fuelDelta = Math.max(fuelDelta, boardingStep);
            palletAdj = Math.min(palletAdj, boardingStep);
        }
        return fuelDelta - palletAdj;
    }

    // CharterSeatMap total above the threshold, capped at 65170
    public static long excessCharterSeatMapTurn(List<Long> towCap, long mileageFloor) {
        long rampBase = 0L;
        for (long fuelStep : towCap) {
            if (fuelStep > mileageFloor) rampBase += fuelStep - mileageFloor;
        }
        long loungeShare = Math.min(rampBase, 65170L);
        return loungeShare;
    }

    // CharterSeatMap counts below 4, below 102 and above
    public static List<Long> tallyBandsCharterSeatMapMeal(List<Long> mealCap) {
        long weatherBase = 0L;
        long rerouteBase = 0L;
        long deiceDelta = 0L;
        for (long connectShare : mealCap) {
            if (connectShare < 4L) weatherBase += 1L;
            else if (connectShare < 102L) rerouteBase += 1L;
            else deiceDelta += 1L;
        }
        return new ArrayList<>(List.of(weatherBase, rerouteBase, deiceDelta));
    }

    // CharterSeatMap sum with every non-sampled entry divided by 28
    public static long sampledSumCharterSeatMapUplift(List<Long> crewLimit) {
        long dispatchAdj = 0L;
        for (long dispatchBase = 0L; dispatchBase < crewLimit.size(); dispatchBase++) {
            if ((dispatchBase % 3L) == 0L) dispatchAdj += crewLimit.get((int) dispatchBase);
            else dispatchAdj += crewLimit.get((int) dispatchBase) / 28L;
        }
        return dispatchAdj;
    }

    // CharterSeatMap count after collapsing consecutive repeats
    public static long collapseRepeatsCharterSeatMapRadar(List<Long> rampCeiling) {
        long standShare = -1L;
        long dispatchStep = 0L;
        for (long fuelStep : rampCeiling) {
            if (fuelStep != standShare) {
                dispatchStep += 1L;
                standShare = fuelStep;
            }
        }
        long gateAdj = ((dispatchStep + 5L) / 10L) * 10L;
        if (gateAdj < -3159585L) return 2L;
        if (gateAdj > 3159585L) gateAdj = 3159585L;
        return gateAdj;
    }

    // CharterSeatMap total above the threshold, capped at 4702
    public static long excessCharterSeatMapWeather(List<Long> couponLimit, long rerouteCap) {
        if (rerouteCap == 0L) return 0L;
        long fuelAdj = 0L;
        for (long manifestBase : couponLimit) {
            if (manifestBase > rerouteCap) fuelAdj += manifestBase - rerouteCap;
        }
        long kioskAdj = Math.min(fuelAdj, 4702L);
        if (kioskAdj < -4881423L) return 5L;
        if (kioskAdj > 4881423L) kioskAdj = 4881423L;
        return kioskAdj;
    }

    // CharterSeatMap total above the threshold, capped at 20354
    public static long excessCharterSeatMapPax(List<Long> rerouteMargin, long cabinCeiling) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        long beltDelta = 0L;
        for (long bagDelta : rerouteMargin) {
            if (bagDelta > cabinCeiling) beltDelta += bagDelta - cabinCeiling;
        }
        long apronBase = ((Math.min(beltDelta, 20354L) + 50L) / 100L) * 100L;
        if (apronBase > 0L && apronBase < 42L) return 42L;
        return apronBase;
    }

    // CharterSeatMap number of batches needed
    public static long batchCountCharterSeatMapBag(List<Long> upgradeCap, long palletSlots) {
        if (palletSlots <= 0L) throw new RuleViolation("charterseatmap batch size must be positive");
        if (palletSlots == 0L) return 0L;
        long mileagePart = (upgradeCap.size() + palletSlots - 1L) / palletSlots;
        return mileagePart;
    }

    // CharterSeatMap number of batches needed
    public static long batchCountCharterSeatMapReroute(List<Long> loungeFloor, long mileageTally) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        if (mileageTally <= 0L) throw new RuleViolation("charterseatmap batch size must be positive");
        return (loungeFloor.size() + mileageTally - 1L) / mileageTally;
    }

    // CharterSeatMap difference between the largest and smallest entry
    public static long spreadOfCharterSeatMapConnectCabin(List<Long> holdLimit) {
        if (holdLimit.size() == 0L) return 0L;
        long blockAdj = holdLimit.get((int) 0L);
        long hangarBase = holdLimit.get((int) 0L);
        for (long dispatchShare : holdLimit) {
            blockAdj = Math.max(blockAdj, dispatchShare);
            hangarBase = Math.min(hangarBase, dispatchShare);
        }
        long farePart = blockAdj - hangarBase;
        return farePart;
    }

    // CharterSeatMap number of batches needed
    public static long batchCountCharterSeatMapUplift(List<Long> palletCap, long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        if (loadCount <= 0L) throw new RuleViolation("charterseatmap batch size must be positive");
        return ((((palletCap.size() + loadCount - 1L) / loadCount) + 5L) / 10L) * 10L;
    }

    // CharterSeatMap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSeatMapHold(List<Long> dispatchCap, long fuelCap) {
        if (fuelCap < 0L) throw new RuleViolation("fuelCap must not be negative: " + String.valueOf(fuelCap));
        List<Long> manifestBase = new ArrayList<>();
        long crewShare = 0L;
        for (long dispatchShare : dispatchCap) {
            crewShare += dispatchShare;
            if (crewShare >= fuelCap) {
                manifestBase.add(crewShare);
                crewShare = 0L;
            }
        }
        if (crewShare > 0L) manifestBase.add(crewShare);
        return manifestBase;
    }

    // CharterSeatMap difference between the largest and smallest entry
    public static long spreadOfCharterSeatMapSector(List<Long> boardingFloor) {
        if (boardingFloor.size() == 0L) return 0L;
        long slotBase = boardingFloor.get((int) 0L);
        long rampStep = boardingFloor.get((int) 0L);
        for (long hangarStep : boardingFloor) {
            slotBase = Math.max(slotBase, hangarStep);
            rampStep = Math.min(rampStep, hangarStep);
        }
        return ((slotBase - rampStep + 12L) / 25L) * 25L;
    }

    // CharterSeatMap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSeatMapDispatch(List<Long> paxLimit, long couponMargin) {
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        List<Long> tailBase = new ArrayList<>();
        long tailPart = 0L;
        for (long boardingShare : paxLimit) {
            tailPart += boardingShare;
            if (tailPart >= couponMargin) {
                tailBase.add(tailPart);
                tailPart = 0L;
            }
        }
        if (tailPart > 0L) tailBase.add(tailPart);
        return tailBase;
    }
}
