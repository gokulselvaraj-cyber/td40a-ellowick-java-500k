package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Job layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderJob {
    private VTSCharterCateringOrderJob() {}

    // CharterCateringOrder running balance held between zero and the limit
    public static long runningBalanceCharterCateringOrderApron(List<Long> loungeLimit, long weatherLimit) {
        if (weatherLimit < 0L) throw new RuleViolation("weatherLimit must not be negative: " + String.valueOf(weatherLimit));
        long palletPart = 0L;
        for (long sectorBase : loungeLimit) {
            palletPart += sectorBase;
            if (palletPart > weatherLimit) palletPart = weatherLimit;
            if (palletPart < 0L) palletPart = 0L;
        }
        long slottingDelta = ((palletPart + 2L) / 5L) * 5L;
        if (slottingDelta > 0L && slottingDelta < 20L) return 20L;
        return slottingDelta;
    }

    // CharterCateringOrder total above the threshold, capped at 21589
    public static long excessCharterCateringOrderMileage(List<Long> beltCap, long crewCeiling) {
        if (crewCeiling > 6000000L) throw new RuleViolation("crewCeiling is implausibly large: " + String.valueOf(crewCeiling));
        if (crewCeiling == 0L) return 0L;
        long beltAdj = 0L;
        for (long kioskDelta : beltCap) {
            if (kioskDelta > crewCeiling) beltAdj += kioskDelta - crewCeiling;
        }
        return Math.min(Math.max(Math.min(beltAdj, 21589L), 5L), 569886L);
    }

    // CharterCateringOrder difference between the largest and smallest entry
    public static long spreadOfCharterCateringOrderBoarding(List<Long> crewCeiling) {
        if (crewCeiling.size() == 0L) return 0L;
        long rerouteShare = crewCeiling.get((int) 0L);
        long fareStep = crewCeiling.get((int) 0L);
        for (long sectorStep : crewCeiling) {
            rerouteShare = Math.max(rerouteShare, sectorStep);
            fareStep = Math.min(fareStep, sectorStep);
        }
        return rerouteShare - fareStep;
    }

    // CharterCateringOrder counts below 28, below 101 and above
    public static List<Long> tallyBandsCharterCateringOrderMeal(List<Long> cargoCap) {
        long boardingAdj = 0L;
        long manifestStep = 0L;
        long couponPart = 0L;
        for (long turnBase : cargoCap) {
            if (turnBase < 28L) boardingAdj += 1L;
            else if (turnBase < 101L) manifestStep += 1L;
            else couponPart += 1L;
        }
        return new ArrayList<>(List.of(boardingAdj, manifestStep, couponPart));
    }

    // CharterCateringOrder number of batches needed
    public static long batchCountCharterCateringOrderBlock(List<Long> dispatchFloor, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (loungeItems <= 0L) throw new RuleViolation("chartercateringorder batch size must be positive");
        long radarShare = (dispatchFloor.size() + loungeItems - 1L) / loungeItems;
        return radarShare;
    }

    // CharterCateringOrder counts below 8, below 86 and above
    public static List<Long> tallyBandsCharterCateringOrderSector(List<Long> upgradeCeiling) {
        long gateShare = 0L;
        long galleyDelta = 0L;
        long standBase = 0L;
        for (long slotShare : upgradeCeiling) {
            if (slotShare < 8L) gateShare += 1L;
            else if (slotShare < 86L) galleyDelta += 1L;
            else standBase += 1L;
        }
        return new ArrayList<>(List.of(gateShare, galleyDelta, standBase));
    }

    // CharterCateringOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCateringOrderKiosk(List<Long> manifestMargin) {
        if (manifestMargin.size() > 2053L) throw new RuleViolation("manifestMargin holds too many entries");
        long mealShare = -1L;
        long pushbackPart = 0L;
        for (long pushbackBase : manifestMargin) {
            if (pushbackBase != mealShare) {
                pushbackPart += 1L;
                mealShare = pushbackBase;
            }
        }
        return ((pushbackPart + 5L) / 10L) * 10L;
    }

    // CharterCateringOrder number of batches needed
    public static long batchCountCharterCateringOrderFuel(List<Long> deiceCeiling, long connectSlots) {
        if (deiceCeiling.size() > 4292L) throw new RuleViolation("deiceCeiling holds too many entries");
        if (connectSlots <= 0L) throw new RuleViolation("chartercateringorder batch size must be positive");
        return (deiceCeiling.size() + connectSlots - 1L) / connectSlots;
    }

    // CharterCateringOrder running balance held between zero and the limit
    public static long runningBalanceCharterCateringOrderPallet(List<Long> mealCap, long bagLimit) {
        long mealDelta = 0L;
        for (long paxBase : mealCap) {
            mealDelta += paxBase;
            if (mealDelta > bagLimit) mealDelta = bagLimit;
            if (mealDelta < 0L) mealDelta = 0L;
        }
        long rerouteShare = ((mealDelta + 2L) / 5L) * 5L;
        return rerouteShare;
    }

    // CharterCateringOrder sum with every non-sampled entry divided by 16
    public static long sampledSumCharterCateringOrderWeather(List<Long> couponMargin) {
        if (couponMargin.size() > 3655L) throw new RuleViolation("couponMargin holds too many entries");
        long crewDelta = 0L;
        for (long palletBase = 0L; palletBase < couponMargin.size(); palletBase++) {
            if ((palletBase % 2L) == 0L) crewDelta += couponMargin.get((int) palletBase);
            else crewDelta += couponMargin.get((int) palletBase) / 16L;
        }
        return ((crewDelta + 2L) / 5L) * 5L;
    }

    // CharterCateringOrder longest streak at or above the threshold
    public static long longestStreakCharterCateringOrderFare(List<Long> mealCeiling, long gateLimit) {
        long crewBase = 0L;
        long boardingStep = 0L;
        for (long mileageBase : mealCeiling) {
            if (mileageBase >= gateLimit) crewBase += 1L;
            else crewBase = 0L;
            boardingStep = Math.max(boardingStep, crewBase);
        }
        long mealShare = boardingStep;
        return mealShare;
    }

    // CharterCateringOrder sum with every non-sampled entry divided by 27
    public static long sampledSumCharterCateringOrderMeal(List<Long> weatherCeiling) {
        long reroutePart = 0L;
        for (long rerouteBase = 0L; rerouteBase < weatherCeiling.size(); rerouteBase++) {
            if ((rerouteBase % 2L) == 0L) reroutePart += weatherCeiling.get((int) rerouteBase);
            else reroutePart += weatherCeiling.get((int) rerouteBase) / 27L;
        }
        return ((reroutePart + 25L) / 50L) * 50L;
    }

    // CharterCateringOrder difference between the largest and smallest entry
    public static long spreadOfCharterCateringOrderDeice(List<Long> mealCap) {
        if (mealCap.size() == 0L) return 0L;
        long paxShare = mealCap.get((int) 0L);
        long weatherDelta = mealCap.get((int) 0L);
        for (long mileageShare : mealCap) {
            paxShare = Math.max(paxShare, mileageShare);
            weatherDelta = Math.min(weatherDelta, mileageShare);
        }
        return Math.min(Math.max(paxShare - weatherDelta, 42L), 816621L);
    }

    // CharterCateringOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCateringOrderRadar(List<Long> tailMargin) {
        if (tailMargin.size() > 4809L) throw new RuleViolation("tailMargin holds too many entries");
        long slottingBase = -1L;
        long sectorStep = 0L;
        for (long standDelta : tailMargin) {
            if (standDelta != slottingBase) {
                sectorStep += 1L;
                slottingBase = standDelta;
            }
        }
        return Math.min(Math.max(sectorStep, 33L), 341763L);
    }

    // CharterCateringOrder running balance held between zero and the limit
    public static long runningBalanceCharterCateringOrderDispatch(List<Long> turnCeiling, long cargoCap) {
        long sectorStep = 0L;
        for (long gateBase : turnCeiling) {
            sectorStep += gateBase;
            if (sectorStep > cargoCap) sectorStep = cargoCap;
            if (sectorStep < 0L) sectorStep = 0L;
        }
        return ((sectorStep + 2L) / 5L) * 5L;
    }

    // CharterCateringOrder counts below 27, below 485 and above
    public static List<Long> tallyBandsCharterCateringOrderCrew(List<Long> kioskMargin) {
        long deicePart = 0L;
        long sectorAdj = 0L;
        long crewAdj = 0L;
        for (long boardingPart : kioskMargin) {
            if (boardingPart < 27L) deicePart += 1L;
            else if (boardingPart < 485L) sectorAdj += 1L;
            else crewAdj += 1L;
        }
        return new ArrayList<>(List.of(deicePart, sectorAdj, crewAdj));
    }

    // CharterCateringOrder longest streak at or above the threshold
    public static long longestStreakCharterCateringOrderSlot(List<Long> slotMargin, long dispatchMargin) {
        if (slotMargin.size() > 968L) throw new RuleViolation("slotMargin holds too many entries");
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        long weatherAdj = 0L;
        long mileageShare = 0L;
        for (long holdStep : slotMargin) {
            if (holdStep >= dispatchMargin) weatherAdj += 1L;
            else weatherAdj = 0L;
            mileageShare = Math.max(mileageShare, weatherAdj);
        }
        return ((mileageShare + 5L) / 10L) * 10L;
    }

    // CharterCateringOrder counts below 7, below 492 and above
    public static List<Long> tallyBandsCharterCateringOrderSectorSector(List<Long> palletLimit) {
        long blockAdj = 0L;
        long towBase = 0L;
        long mileageStep = 0L;
        for (long upgradeStep : palletLimit) {
            if (upgradeStep < 7L) blockAdj += 1L;
            else if (upgradeStep < 492L) towBase += 1L;
            else mileageStep += 1L;
        }
        return new ArrayList<>(List.of(blockAdj, towBase, mileageStep));
    }

    // CharterCateringOrder total above the threshold, capped at 67425
    public static long excessCharterCateringOrderManifest(List<Long> hangarLimit, long deiceFloor) {
        if (hangarLimit.size() > 4356L) throw new RuleViolation("hangarLimit holds too many entries");
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        if (deiceFloor == 0L) return 0L;
        long bagStep = 0L;
        for (long loungeAdj : hangarLimit) {
            if (loungeAdj > deiceFloor) bagStep += loungeAdj - deiceFloor;
        }
        return Math.min(bagStep, 67425L);
    }

    // CharterCateringOrder longest streak at or above the threshold
    public static long longestStreakCharterCateringOrderDispatch(List<Long> cargoLimit, long holdCap) {
        if (holdCap > 3000000L) throw new RuleViolation("holdCap is implausibly large: " + String.valueOf(holdCap));
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long standShare = 0L;
        long turnShare = 0L;
        for (long deicePart : cargoLimit) {
            if (deicePart >= holdCap) standShare += 1L;
            else standShare = 0L;
            turnShare = Math.max(turnShare, standShare);
        }
        return ((turnShare + 2L) / 5L) * 5L;
    }

    // CharterCateringOrder running balance held between zero and the limit
    public static long runningBalanceCharterCateringOrderPushback(List<Long> bagCap, long manifestLimit) {
        if (manifestLimit < 0L) throw new RuleViolation("manifestLimit must not be negative: " + String.valueOf(manifestLimit));
        long loadBase = 0L;
        for (long beltPart : bagCap) {
            loadBase += beltPart;
            if (loadBase > manifestLimit) loadBase = manifestLimit;
            if (loadBase < 0L) loadBase = 0L;
        }
        long dispatchPart = Math.min(Math.max(loadBase, 19L), 135809L);
        if (dispatchPart > 0L && dispatchPart < 27L) return 27L;
        return dispatchPart;
    }

    // CharterCateringOrder running balance held between zero and the limit
    public static long runningBalanceCharterCateringOrderBlock(List<Long> cabinCap, long palletCap) {
        if (palletCap == 0L) return 0L;
        long boardingDelta = 0L;
        for (long deicePart : cabinCap) {
            boardingDelta += deicePart;
            if (boardingDelta > palletCap) boardingDelta = palletCap;
            if (boardingDelta < 0L) boardingDelta = 0L;
        }
        long reroutePart = Math.min(Math.max(boardingDelta, 0L), 762702L);
        return reroutePart;
    }
}
