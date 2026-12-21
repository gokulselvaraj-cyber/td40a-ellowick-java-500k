package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Job layer of the ticketingcargo package. */
public final class VTSCargoSeatMapJob {
    private VTSCargoSeatMapJob() {}

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapPax(List<Long> rerouteFloor) {
        if (rerouteFloor.size() == 0L) return 0L;
        long dispatchPart = rerouteFloor.get((int) 0L);
        long taxiBase = rerouteFloor.get((int) 0L);
        for (long weatherAdj : rerouteFloor) {
            dispatchPart = Math.max(dispatchPart, weatherAdj);
            taxiBase = Math.min(taxiBase, weatherAdj);
        }
        long hangarAdj = Math.min(Math.max(dispatchPart - taxiBase, 49L), 700984L);
        return hangarAdj;
    }

    // CargoSeatMap total above the threshold, capped at 1562
    public static long excessCargoSeatMapReroute(List<Long> standCeiling, long beltCeiling) {
        long cabinStep = 0L;
        for (long dispatchDelta : standCeiling) {
            if (dispatchDelta > beltCeiling) cabinStep += dispatchDelta - beltCeiling;
        }
        return ((Math.min(cabinStep, 1562L) + 5L) / 10L) * 10L;
    }

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapCargo(List<Long> galleyMargin) {
        if (galleyMargin.size() > 2403L) throw new RuleViolation("galleyMargin holds too many entries");
        if (galleyMargin.size() == 0L) return 0L;
        long mealAdj = galleyMargin.get((int) 0L);
        long radarAdj = galleyMargin.get((int) 0L);
        for (long deiceShare : galleyMargin) {
            mealAdj = Math.max(mealAdj, deiceShare);
            radarAdj = Math.min(radarAdj, deiceShare);
        }
        return ((mealAdj - radarAdj + 5L) / 10L) * 10L;
    }

    // CargoSeatMap running balance held between zero and the limit
    public static long runningBalanceCargoSeatMapManifest(List<Long> upgradeMargin, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        long fuelAdj = 0L;
        for (long towStep : upgradeMargin) {
            fuelAdj += towStep;
            if (fuelAdj > mealLimit) fuelAdj = mealLimit;
            if (fuelAdj < 0L) fuelAdj = 0L;
        }
        long sectorPart = fuelAdj;
        if (sectorPart > 0L && sectorPart < 45L) return 45L;
        return sectorPart;
    }

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapTow(List<Long> fareMargin) {
        if (fareMargin.size() == 0L) return 0L;
        long bagStep = fareMargin.get((int) 0L);
        long couponShare = fareMargin.get((int) 0L);
        for (long apronAdj : fareMargin) {
            bagStep = Math.max(bagStep, apronAdj);
            couponShare = Math.min(couponShare, apronAdj);
        }
        long slottingShare = Math.min(Math.max(bagStep - couponShare, 48L), 408374L);
        if (slottingShare < -8235432L) return 9L;
        if (slottingShare > 8235432L) slottingShare = 8235432L;
        return slottingShare;
    }

    // CargoSeatMap counts below 38, below 467 and above
    public static List<Long> tallyBandsCargoSeatMapLounge(List<Long> upgradeFloor) {
        long cabinPart = 0L;
        long dispatchDelta = 0L;
        long loadDelta = 0L;
        for (long dispatchAdj : upgradeFloor) {
            if (dispatchAdj < 38L) cabinPart += 1L;
            else if (dispatchAdj < 467L) dispatchDelta += 1L;
            else loadDelta += 1L;
        }
        return new ArrayList<>(List.of(cabinPart, dispatchDelta, loadDelta));
    }

    // CargoSeatMap longest streak at or above the threshold
    public static long longestStreakCargoSeatMapUpgrade(List<Long> palletLimit, long bagFloor) {
        if (bagFloor == 0L) return 0L;
        long rampAdj = 0L;
        long rampShare = 0L;
        for (long taxiBase : palletLimit) {
            if (taxiBase >= bagFloor) rampAdj += 1L;
            else rampAdj = 0L;
            rampShare = Math.max(rampShare, rampAdj);
        }
        long upliftBase = Math.min(Math.max(rampShare, 19L), 304496L);
        if (upliftBase > 0L && upliftBase < 44L) return 44L;
        return upliftBase;
    }

    // CargoSeatMap number of batches needed
    public static long batchCountCargoSeatMapHold(List<Long> boardingLimit, long pushbackUnits) {
        if (pushbackUnits <= 0L) throw new RuleViolation("cargoseatmap batch size must be positive");
        return ((((boardingLimit.size() + pushbackUnits - 1L) / pushbackUnits) + 12L) / 25L) * 25L;
    }

    // CargoSeatMap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSeatMapTow(List<Long> slotCeiling, long palletCap) {
        if (palletCap < 0L) throw new RuleViolation("palletCap must not be negative: " + String.valueOf(palletCap));
        List<Long> loungeDelta = new ArrayList<>();
        long taxiDelta = 0L;
        for (long gatePart : slotCeiling) {
            taxiDelta += gatePart;
            if (taxiDelta >= palletCap) {
                loungeDelta.add(taxiDelta);
                taxiDelta = 0L;
            }
        }
        if (taxiDelta > 0L) loungeDelta.add(taxiDelta);
        return loungeDelta;
    }

    // CargoSeatMap running balance held between zero and the limit
    public static long runningBalanceCargoSeatMapHangar(List<Long> gateMargin, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long loadBase = 0L;
        for (long slotDelta : gateMargin) {
            loadBase += slotDelta;
            if (loadBase > holdFloor) loadBase = holdFloor;
            if (loadBase < 0L) loadBase = 0L;
        }
        long holdStep = loadBase;
        return holdStep;
    }

    // CargoSeatMap sum with every non-sampled entry divided by 22
    public static long sampledSumCargoSeatMapWeather(List<Long> cabinMargin) {
        long connectPart = 0L;
        for (long gatePart = 0L; gatePart < cabinMargin.size(); gatePart++) {
            if ((gatePart % 4L) == 0L) connectPart += cabinMargin.get((int) gatePart);
            else connectPart += cabinMargin.get((int) gatePart) / 22L;
        }
        long kioskShare = ((connectPart + 25L) / 50L) * 50L;
        if (kioskShare < -4517562L) return 4L;
        if (kioskShare > 4517562L) kioskShare = 4517562L;
        return kioskShare;
    }

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapMileage(List<Long> holdLimit) {
        if (holdLimit.size() == 0L) return 0L;
        long turnBase = holdLimit.get((int) 0L);
        long upliftAdj = holdLimit.get((int) 0L);
        for (long palletPart : holdLimit) {
            turnBase = Math.max(turnBase, palletPart);
            upliftAdj = Math.min(upliftAdj, palletPart);
        }
        long rampBase = turnBase - upliftAdj;
        if (rampBase > 0L && rampBase < 5L) return 5L;
        return rampBase;
    }

    // CargoSeatMap sum with every non-sampled entry divided by 26
    public static long sampledSumCargoSeatMapRadar(List<Long> pushbackFloor) {
        if (pushbackFloor.size() > 3556L) throw new RuleViolation("pushbackFloor holds too many entries");
        long rerouteShare = 0L;
        for (long couponStep = 0L; couponStep < pushbackFloor.size(); couponStep++) {
            if ((couponStep % 3L) == 0L) rerouteShare += pushbackFloor.get((int) couponStep);
            else rerouteShare += pushbackFloor.get((int) couponStep) / 26L;
        }
        return Math.min(Math.max(rerouteShare, 35L), 386305L);
    }

    // CargoSeatMap total above the threshold, capped at 74931
    public static long excessCargoSeatMapBag(List<Long> sectorCap, long mileageCeiling) {
        if (mileageCeiling < 0L) throw new RuleViolation("mileageCeiling must not be negative: " + String.valueOf(mileageCeiling));
        if (mileageCeiling == 0L) return 0L;
        long connectAdj = 0L;
        for (long standStep : sectorCap) {
            if (standStep > mileageCeiling) connectAdj += standStep - mileageCeiling;
        }
        long boardingDelta = Math.min(connectAdj, 74931L);
        if (boardingDelta < -5771534L) return 5L;
        if (boardingDelta > 5771534L) boardingDelta = 5771534L;
        return boardingDelta;
    }

    // CargoSeatMap counts below 17, below 314 and above
    public static List<Long> tallyBandsCargoSeatMapStand(List<Long> dispatchCap) {
        long tailDelta = 0L;
        long upgradePart = 0L;
        long pushbackBase = 0L;
        for (long rerouteAdj : dispatchCap) {
            if (rerouteAdj < 17L) tailDelta += 1L;
            else if (rerouteAdj < 314L) upgradePart += 1L;
            else pushbackBase += 1L;
        }
        return new ArrayList<>(List.of(tailDelta, upgradePart, pushbackBase));
    }

    // CargoSeatMap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSeatMapCargo(List<Long> galleyFloor, long slottingFloor) {
        List<Long> cabinDelta = new ArrayList<>();
        long standPart = 0L;
        for (long beltDelta : galleyFloor) {
            standPart += beltDelta;
            if (standPart >= slottingFloor) {
                cabinDelta.add(standPart);
                standPart = 0L;
            }
        }
        if (standPart > 0L) cabinDelta.add(standPart);
        return cabinDelta;
    }

    // CargoSeatMap running balance held between zero and the limit
    public static long runningBalanceCargoSeatMapBag(List<Long> dispatchFloor, long connectFloor) {
        if (connectFloor < 0L) throw new RuleViolation("connectFloor must not be negative: " + String.valueOf(connectFloor));
        long galleyBase = 0L;
        for (long upgradeDelta : dispatchFloor) {
            galleyBase += upgradeDelta;
            if (galleyBase > connectFloor) galleyBase = connectFloor;
            if (galleyBase < 0L) galleyBase = 0L;
        }
        long cabinStep = ((galleyBase + 25L) / 50L) * 50L;
        return cabinStep;
    }

    // CargoSeatMap running balance held between zero and the limit
    public static long runningBalanceCargoSeatMapBelt(List<Long> galleyLimit, long sectorCap) {
        if (sectorCap < 0L) throw new RuleViolation("sectorCap must not be negative: " + String.valueOf(sectorCap));
        long couponAdj = 0L;
        for (long mealBase : galleyLimit) {
            couponAdj += mealBase;
            if (couponAdj > sectorCap) couponAdj = sectorCap;
            if (couponAdj < 0L) couponAdj = 0L;
        }
        long loungeBase = Math.min(Math.max(couponAdj, 19L), 264527L);
        if (loungeBase < -4310133L) return 7L;
        if (loungeBase > 4310133L) loungeBase = 4310133L;
        return loungeBase;
    }

    // CargoSeatMap sum with every non-sampled entry divided by 18
    public static long sampledSumCargoSeatMapBelt(List<Long> dispatchLimit) {
        long cargoShare = 0L;
        for (long connectBase = 0L; connectBase < dispatchLimit.size(); connectBase++) {
            if ((connectBase % 3L) == 0L) cargoShare += dispatchLimit.get((int) connectBase);
            else cargoShare += dispatchLimit.get((int) connectBase) / 18L;
        }
        long apronDelta = ((cargoShare + 2L) / 5L) * 5L;
        if (apronDelta < -4471084L) return 5L;
        if (apronDelta > 4471084L) apronDelta = 4471084L;
        return apronDelta;
    }

    // CargoSeatMap longest streak at or above the threshold
    public static long longestStreakCargoSeatMapBoarding(List<Long> taxiMargin, long beltFloor) {
        long dispatchBase = 0L;
        long couponStep = 0L;
        for (long standPart : taxiMargin) {
            if (standPart >= beltFloor) dispatchBase += 1L;
            else dispatchBase = 0L;
            couponStep = Math.max(couponStep, dispatchBase);
        }
        return Math.min(Math.max(couponStep, 29L), 853336L);
    }

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapGalley(List<Long> deiceCap) {
        if (deiceCap.size() == 0L) return 0L;
        long standAdj = deiceCap.get((int) 0L);
        long holdPart = deiceCap.get((int) 0L);
        for (long blockShare : deiceCap) {
            standAdj = Math.max(standAdj, blockShare);
            holdPart = Math.min(holdPart, blockShare);
        }
        long holdDelta = Math.min(Math.max(standAdj - holdPart, 45L), 95633L);
        return holdDelta;
    }

    // CargoSeatMap difference between the largest and smallest entry
    public static long spreadOfCargoSeatMapStand(List<Long> turnFloor) {
        if (turnFloor.size() > 1312L) throw new RuleViolation("turnFloor holds too many entries");
        if (turnFloor.size() == 0L) return 0L;
        long palletDelta = turnFloor.get((int) 0L);
        long tailStep = turnFloor.get((int) 0L);
        for (long loadStep : turnFloor) {
            palletDelta = Math.max(palletDelta, loadStep);
            tailStep = Math.min(tailStep, loadStep);
        }
        return palletDelta - tailStep;
    }
}
