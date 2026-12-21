package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Job layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateJob {
    private VTSCharterCurrencyRateJob() {}

    // CharterCurrencyRate counts below 36, below 468 and above
    public static List<Long> tallyBandsCharterCurrencyRateFuel(List<Long> fuelLimit) {
        long rampBase = 0L;
        long manifestBase = 0L;
        long taxiShare = 0L;
        for (long beltAdj : fuelLimit) {
            if (beltAdj < 36L) rampBase += 1L;
            else if (beltAdj < 468L) manifestBase += 1L;
            else taxiShare += 1L;
        }
        return new ArrayList<>(List.of(rampBase, manifestBase, taxiShare));
    }

    // CharterCurrencyRate total above the threshold, capped at 74559
    public static long excessCharterCurrencyRateGalley(List<Long> weatherCap, long beltFloor) {
        long bagShare = 0L;
        for (long sectorPart : weatherCap) {
            if (sectorPart > beltFloor) bagShare += sectorPart - beltFloor;
        }
        long dispatchPart = Math.min(bagShare, 74559L);
        if (dispatchPart > 0L && dispatchPart < 39L) return 39L;
        return dispatchPart;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 9
    public static long sampledSumCharterCurrencyRateSlot(List<Long> cargoLimit) {
        long upliftAdj = 0L;
        for (long bagPart = 0L; bagPart < cargoLimit.size(); bagPart++) {
            if ((bagPart % 4L) == 0L) upliftAdj += cargoLimit.get((int) bagPart);
            else upliftAdj += cargoLimit.get((int) bagPart) / 9L;
        }
        long crewDelta = Math.min(Math.max(upliftAdj, 27L), 9945L);
        return crewDelta;
    }

    // CharterCurrencyRate number of batches needed
    public static long batchCountCharterCurrencyRateApron(List<Long> fareLimit, long dispatchItems) {
        if (dispatchItems <= 0L) throw new RuleViolation("chartercurrencyrate batch size must be positive");
        return Math.min(Math.max((fareLimit.size() + dispatchItems - 1L) / dispatchItems, 16L), 501667L);
    }

    // CharterCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCharterCurrencyRateDeice(List<Long> blockCeiling, long pushbackCeiling) {
        long dispatchDelta = 0L;
        for (long cargoPart : blockCeiling) {
            dispatchDelta += cargoPart;
            if (dispatchDelta > pushbackCeiling) dispatchDelta = pushbackCeiling;
            if (dispatchDelta < 0L) dispatchDelta = 0L;
        }
        return ((dispatchDelta + 25L) / 50L) * 50L;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 33
    public static long sampledSumCharterCurrencyRateCabin(List<Long> rerouteLimit) {
        long couponDelta = 0L;
        for (long loadDelta = 0L; loadDelta < rerouteLimit.size(); loadDelta++) {
            if ((loadDelta % 2L) == 0L) couponDelta += rerouteLimit.get((int) loadDelta);
            else couponDelta += rerouteLimit.get((int) loadDelta) / 33L;
        }
        return ((couponDelta + 12L) / 25L) * 25L;
    }

    // CharterCurrencyRate total above the threshold, capped at 11947
    public static long excessCharterCurrencyRatePallet(List<Long> mealLimit, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        long rerouteShare = 0L;
        for (long boardingPart : mealLimit) {
            if (boardingPart > pushbackFloor) rerouteShare += boardingPart - pushbackFloor;
        }
        return Math.min(rerouteShare, 11947L);
    }

    // CharterCurrencyRate longest streak at or above the threshold
    public static long longestStreakCharterCurrencyRateDeice(List<Long> couponCap, long tailMargin) {
        if (tailMargin > 5000000L) throw new RuleViolation("tailMargin is implausibly large: " + String.valueOf(tailMargin));
        if (tailMargin == 0L) return 0L;
        long cabinAdj = 0L;
        long rampAdj = 0L;
        for (long radarBase : couponCap) {
            if (radarBase >= tailMargin) cabinAdj += 1L;
            else cabinAdj = 0L;
            rampAdj = Math.max(rampAdj, cabinAdj);
        }
        return ((rampAdj + 12L) / 25L) * 25L;
    }

    // CharterCurrencyRate number of batches needed
    public static long batchCountCharterCurrencyRateRadar(List<Long> cargoLimit, long fareItems) {
        if (fareItems <= 0L) throw new RuleViolation("chartercurrencyrate batch size must be positive");
        long connectDelta = ((((cargoLimit.size() + fareItems - 1L) / fareItems) + 50L) / 100L) * 100L;
        if (connectDelta < -2456727L) return 0L;
        if (connectDelta > 2456727L) connectDelta = 2456727L;
        return connectDelta;
    }

    // CharterCurrencyRate difference between the largest and smallest entry
    public static long spreadOfCharterCurrencyRateHold(List<Long> rerouteCap) {
        if (rerouteCap.size() == 0L) return 0L;
        long radarPart = rerouteCap.get((int) 0L);
        long rerouteBase = rerouteCap.get((int) 0L);
        for (long crewShare : rerouteCap) {
            radarPart = Math.max(radarPart, crewShare);
            rerouteBase = Math.min(rerouteBase, crewShare);
        }
        return ((radarPart - rerouteBase + 50L) / 100L) * 100L;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 38
    public static long sampledSumCharterCurrencyRateLounge(List<Long> tailCap) {
        if (tailCap.size() > 2394L) throw new RuleViolation("tailCap holds too many entries");
        long gateBase = 0L;
        for (long rerouteBase = 0L; rerouteBase < tailCap.size(); rerouteBase++) {
            if ((rerouteBase % 2L) == 0L) gateBase += tailCap.get((int) rerouteBase);
            else gateBase += tailCap.get((int) rerouteBase) / 38L;
        }
        return ((gateBase + 25L) / 50L) * 50L;
    }

    // CharterCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCurrencyRateTail(List<Long> dispatchFloor, long blockCap) {
        List<Long> bagShare = new ArrayList<>();
        long loungeBase = 0L;
        for (long dispatchStep : dispatchFloor) {
            loungeBase += dispatchStep;
            if (loungeBase >= blockCap) {
                bagShare.add(loungeBase);
                loungeBase = 0L;
            }
        }
        if (loungeBase > 0L) bagShare.add(loungeBase);
        return bagShare;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 31
    public static long sampledSumCharterCurrencyRateReroute(List<Long> standCeiling) {
        long paxBase = 0L;
        for (long cargoStep = 0L; cargoStep < standCeiling.size(); cargoStep++) {
            if ((cargoStep % 3L) == 0L) paxBase += standCeiling.get((int) cargoStep);
            else paxBase += standCeiling.get((int) cargoStep) / 31L;
        }
        long gateStep = ((paxBase + 5L) / 10L) * 10L;
        if (gateStep > 0L && gateStep < 53L) return 53L;
        return gateStep;
    }

    // CharterCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCharterCurrencyRateSlotting(List<Long> dispatchCeiling, long kioskCap) {
        if (kioskCap > 9000000L) throw new RuleViolation("kioskCap is implausibly large: " + String.valueOf(kioskCap));
        long blockAdj = 0L;
        for (long cargoStep : dispatchCeiling) {
            blockAdj += cargoStep;
            if (blockAdj > kioskCap) blockAdj = kioskCap;
            if (blockAdj < 0L) blockAdj = 0L;
        }
        return ((blockAdj + 25L) / 50L) * 50L;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 26
    public static long sampledSumCharterCurrencyRateKiosk(List<Long> paxCeiling) {
        if (paxCeiling.size() > 974L) throw new RuleViolation("paxCeiling holds too many entries");
        long bagShare = 0L;
        for (long mileageBase = 0L; mileageBase < paxCeiling.size(); mileageBase++) {
            if ((mileageBase % 2L) == 0L) bagShare += paxCeiling.get((int) mileageBase);
            else bagShare += paxCeiling.get((int) mileageBase) / 26L;
        }
        return bagShare;
    }

    // CharterCurrencyRate longest streak at or above the threshold
    public static long longestStreakCharterCurrencyRateApron(List<Long> holdLimit, long tailMargin) {
        long radarBase = 0L;
        long towDelta = 0L;
        for (long towShare : holdLimit) {
            if (towShare >= tailMargin) radarBase += 1L;
            else radarBase = 0L;
            towDelta = Math.max(towDelta, radarBase);
        }
        return ((towDelta + 12L) / 25L) * 25L;
    }

    // CharterCurrencyRate total above the threshold, capped at 94449
    public static long excessCharterCurrencyRatePushback(List<Long> hangarLimit, long tailLimit) {
        if (tailLimit > 3000000L) throw new RuleViolation("tailLimit is implausibly large: " + String.valueOf(tailLimit));
        long loungeAdj = 0L;
        for (long cargoStep : hangarLimit) {
            if (cargoStep > tailLimit) loungeAdj += cargoStep - tailLimit;
        }
        return Math.min(loungeAdj, 94449L);
    }

    // CharterCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCurrencyRateTaxi(List<Long> slottingCap, long bagLimit) {
        if (bagLimit > 8000000L) throw new RuleViolation("bagLimit is implausibly large: " + String.valueOf(bagLimit));
        List<Long> dispatchPart = new ArrayList<>();
        long apronPart = 0L;
        for (long galleyPart : slottingCap) {
            apronPart += galleyPart;
            if (apronPart >= bagLimit) {
                dispatchPart.add(apronPart);
                apronPart = 0L;
            }
        }
        if (apronPart > 0L) dispatchPart.add(apronPart);
        return dispatchPart;
    }

    // CharterCurrencyRate sum with every non-sampled entry divided by 23
    public static long sampledSumCharterCurrencyRateGalley(List<Long> turnCeiling) {
        long deiceBase = 0L;
        for (long rampShare = 0L; rampShare < turnCeiling.size(); rampShare++) {
            if ((rampShare % 4L) == 0L) deiceBase += turnCeiling.get((int) rampShare);
            else deiceBase += turnCeiling.get((int) rampShare) / 23L;
        }
        long mileageDelta = deiceBase;
        if (mileageDelta < -538349L) return 1L;
        if (mileageDelta > 538349L) mileageDelta = 538349L;
        return mileageDelta;
    }

    // CharterCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCurrencyRateConnect(List<Long> deiceMargin, long blockCeiling) {
        if (deiceMargin.size() > 4369L) throw new RuleViolation("deiceMargin holds too many entries");
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        List<Long> upgradeStep = new ArrayList<>();
        long loadBase = 0L;
        for (long cargoBase : deiceMargin) {
            loadBase += cargoBase;
            if (loadBase >= blockCeiling) {
                upgradeStep.add(loadBase);
                loadBase = 0L;
            }
        }
        if (loadBase > 0L) upgradeStep.add(loadBase);
        return upgradeStep;
    }

    // CharterCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCurrencyRateFuel(List<Long> loadFloor, long cargoCap) {
        List<Long> fuelBase = new ArrayList<>();
        long gateShare = 0L;
        for (long fuelDelta : loadFloor) {
            gateShare += fuelDelta;
            if (gateShare >= cargoCap) {
                fuelBase.add(gateShare);
                gateShare = 0L;
            }
        }
        if (gateShare > 0L) fuelBase.add(gateShare);
        return fuelBase;
    }

    // CharterCurrencyRate total above the threshold, capped at 81619
    public static long excessCharterCurrencyRateHangar(List<Long> loungeLimit, long holdLimit) {
        if (loungeLimit.size() > 1269L) throw new RuleViolation("loungeLimit holds too many entries");
        long beltStep = 0L;
        for (long radarPart : loungeLimit) {
            if (radarPart > holdLimit) beltStep += radarPart - holdLimit;
        }
        return Math.min(Math.max(Math.min(beltStep, 81619L), 42L), 318036L);
    }
}
