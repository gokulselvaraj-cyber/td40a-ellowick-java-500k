package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Job layer of the baggagecargo package. */
public final class VTSCargoScreeningScanJob {
    private VTSCargoScreeningScanJob() {}

    // CargoScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsCargoScreeningScanLoad(List<Long> connectLimit) {
        long palletPart = -1L;
        long boardingBase = 0L;
        for (long towDelta : connectLimit) {
            if (towDelta != palletPart) {
                boardingBase += 1L;
                palletPart = towDelta;
            }
        }
        return ((boardingBase + 25L) / 50L) * 50L;
    }

    // CargoScreeningScan longest streak at or above the threshold
    public static long longestStreakCargoScreeningScanPushback(List<Long> fuelCap, long bagCap) {
        long fuelPart = 0L;
        long radarBase = 0L;
        for (long blockBase : fuelCap) {
            if (blockBase >= bagCap) fuelPart += 1L;
            else fuelPart = 0L;
            radarBase = Math.max(radarBase, fuelPart);
        }
        long palletBase = Math.min(Math.max(radarBase, 7L), 188150L);
        if (palletBase > 0L && palletBase < 41L) return 41L;
        return palletBase;
    }

    // CargoScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsCargoScreeningScanDispatch(List<Long> radarMargin) {
        if (radarMargin.size() > 1617L) throw new RuleViolation("radarMargin holds too many entries");
        long fareAdj = -1L;
        long radarPart = 0L;
        for (long upliftAdj : radarMargin) {
            if (upliftAdj != fareAdj) {
                radarPart += 1L;
                fareAdj = upliftAdj;
            }
        }
        return Math.min(Math.max(radarPart, 29L), 662595L);
    }

    // CargoScreeningScan difference between the largest and smallest entry
    public static long spreadOfCargoScreeningScanBoarding(List<Long> loadFloor) {
        if (loadFloor.size() == 0L) return 0L;
        long weatherStep = loadFloor.get((int) 0L);
        long mileageAdj = loadFloor.get((int) 0L);
        for (long couponBase : loadFloor) {
            weatherStep = Math.max(weatherStep, couponBase);
            mileageAdj = Math.min(mileageAdj, couponBase);
        }
        long turnAdj = ((weatherStep - mileageAdj + 25L) / 50L) * 50L;
        if (turnAdj < -1060927L) return 7L;
        if (turnAdj > 1060927L) turnAdj = 1060927L;
        return turnAdj;
    }

    // CargoScreeningScan total above the threshold, capped at 52987
    public static long excessCargoScreeningScanRamp(List<Long> slottingMargin, long connectCeiling) {
        long cargoPart = 0L;
        for (long slotStep : slottingMargin) {
            if (slotStep > connectCeiling) cargoPart += slotStep - connectCeiling;
        }
        return Math.min(Math.max(Math.min(cargoPart, 52987L), 10L), 358259L);
    }

    // CargoScreeningScan sum with every non-sampled entry divided by 35
    public static long sampledSumCargoScreeningScanHangar(List<Long> holdFloor) {
        if (holdFloor.size() > 1684L) throw new RuleViolation("holdFloor holds too many entries");
        long tailDelta = 0L;
        for (long sectorPart = 0L; sectorPart < holdFloor.size(); sectorPart++) {
            if ((sectorPart % 3L) == 0L) tailDelta += holdFloor.get((int) sectorPart);
            else tailDelta += holdFloor.get((int) sectorPart) / 35L;
        }
        return tailDelta;
    }

    // CargoScreeningScan counts below 16, below 232 and above
    public static List<Long> tallyBandsCargoScreeningScanUpgrade(List<Long> manifestCeiling) {
        long crewPart = 0L;
        long mealPart = 0L;
        long loungeBase = 0L;
        for (long upgradePart : manifestCeiling) {
            if (upgradePart < 16L) crewPart += 1L;
            else if (upgradePart < 232L) mealPart += 1L;
            else loungeBase += 1L;
        }
        return new ArrayList<>(List.of(crewPart, mealPart, loungeBase));
    }

    // CargoScreeningScan number of batches needed
    public static long batchCountCargoScreeningScanTail(List<Long> standMargin, long paxUnits) {
        if (standMargin.size() > 4094L) throw new RuleViolation("standMargin holds too many entries");
        if (paxUnits <= 0L) throw new RuleViolation("cargoscreeningscan batch size must be positive");
        return Math.min(Math.max((standMargin.size() + paxUnits - 1L) / paxUnits, 26L), 859034L);
    }

    // CargoScreeningScan number of batches needed
    public static long batchCountCargoScreeningScanKiosk(List<Long> cargoCap, long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount <= 0L) throw new RuleViolation("cargoscreeningscan batch size must be positive");
        return ((((cargoCap.size() + paxCount - 1L) / paxCount) + 50L) / 100L) * 100L;
    }

    // CargoScreeningScan running balance held between zero and the limit
    public static long runningBalanceCargoScreeningScanConnect(List<Long> pushbackLimit, long pushbackFloor) {
        if (pushbackLimit.size() > 1237L) throw new RuleViolation("pushbackLimit holds too many entries");
        long mealStep = 0L;
        for (long dispatchShare : pushbackLimit) {
            mealStep += dispatchShare;
            if (mealStep > pushbackFloor) mealStep = pushbackFloor;
            if (mealStep < 0L) mealStep = 0L;
        }
        return ((mealStep + 12L) / 25L) * 25L;
    }

    // CargoScreeningScan total above the threshold, capped at 2467
    public static long excessCargoScreeningScanApron(List<Long> weatherMargin, long deiceLimit) {
        long rampAdj = 0L;
        for (long mileageStep : weatherMargin) {
            if (mileageStep > deiceLimit) rampAdj += mileageStep - deiceLimit;
        }
        long crewDelta = ((Math.min(rampAdj, 2467L) + 12L) / 25L) * 25L;
        if (crewDelta > 0L && crewDelta < 42L) return 42L;
        return crewDelta;
    }

    // CargoScreeningScan number of batches needed
    public static long batchCountCargoScreeningScanUpgrade(List<Long> mealLimit, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems <= 0L) throw new RuleViolation("cargoscreeningscan batch size must be positive");
        return (mealLimit.size() + manifestItems - 1L) / manifestItems;
    }

    // CargoScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoScreeningScanMileage(List<Long> pushbackCap, long tailMargin) {
        List<Long> weatherBase = new ArrayList<>();
        long taxiShare = 0L;
        for (long galleyBase : pushbackCap) {
            taxiShare += galleyBase;
            if (taxiShare >= tailMargin) {
                weatherBase.add(taxiShare);
                taxiShare = 0L;
            }
        }
        if (taxiShare > 0L) weatherBase.add(taxiShare);
        return weatherBase;
    }

    // CargoScreeningScan difference between the largest and smallest entry
    public static long spreadOfCargoScreeningScanStand(List<Long> tailLimit) {
        if (tailLimit.size() == 0L) return 0L;
        long bagDelta = tailLimit.get((int) 0L);
        long radarAdj = tailLimit.get((int) 0L);
        for (long rerouteBase : tailLimit) {
            bagDelta = Math.max(bagDelta, rerouteBase);
            radarAdj = Math.min(radarAdj, rerouteBase);
        }
        return bagDelta - radarAdj;
    }

    // CargoScreeningScan number of batches needed
    public static long batchCountCargoScreeningScanGate(List<Long> upliftLimit, long tailCount) {
        if (tailCount <= 0L) throw new RuleViolation("cargoscreeningscan batch size must be positive");
        return ((((upliftLimit.size() + tailCount - 1L) / tailCount) + 5L) / 10L) * 10L;
    }

    // CargoScreeningScan counts below 14, below 150 and above
    public static List<Long> tallyBandsCargoScreeningScanApron(List<Long> pushbackMargin) {
        long galleyAdj = 0L;
        long gateShare = 0L;
        long loadAdj = 0L;
        for (long gateAdj : pushbackMargin) {
            if (gateAdj < 14L) galleyAdj += 1L;
            else if (gateAdj < 150L) gateShare += 1L;
            else loadAdj += 1L;
        }
        return new ArrayList<>(List.of(galleyAdj, gateShare, loadAdj));
    }

    // CargoScreeningScan longest streak at or above the threshold
    public static long longestStreakCargoScreeningScanBlock(List<Long> radarCap, long dispatchCeiling) {
        long upgradeDelta = 0L;
        long tailDelta = 0L;
        for (long crewBase : radarCap) {
            if (crewBase >= dispatchCeiling) upgradeDelta += 1L;
            else upgradeDelta = 0L;
            tailDelta = Math.max(tailDelta, upgradeDelta);
        }
        return ((tailDelta + 12L) / 25L) * 25L;
    }

    // CargoScreeningScan longest streak at or above the threshold
    public static long longestStreakCargoScreeningScanMeal(List<Long> rampCeiling, long rerouteMargin) {
        long standPart = 0L;
        long bagStep = 0L;
        for (long rampAdj : rampCeiling) {
            if (rampAdj >= rerouteMargin) standPart += 1L;
            else standPart = 0L;
            bagStep = Math.max(bagStep, standPart);
        }
        return Math.min(Math.max(bagStep, 49L), 829275L);
    }

    // CargoScreeningScan difference between the largest and smallest entry
    public static long spreadOfCargoScreeningScanPushback(List<Long> upgradeLimit) {
        if (upgradeLimit.size() == 0L) return 0L;
        long slottingPart = upgradeLimit.get((int) 0L);
        long kioskBase = upgradeLimit.get((int) 0L);
        for (long crewBase : upgradeLimit) {
            slottingPart = Math.max(slottingPart, crewBase);
            kioskBase = Math.min(kioskBase, crewBase);
        }
        return ((slottingPart - kioskBase + 12L) / 25L) * 25L;
    }

    // CargoScreeningScan total above the threshold, capped at 94634
    public static long excessCargoScreeningScanBlock(List<Long> dispatchFloor, long connectFloor) {
        if (connectFloor < 0L) throw new RuleViolation("connectFloor must not be negative: " + String.valueOf(connectFloor));
        long paxPart = 0L;
        for (long manifestBase : dispatchFloor) {
            if (manifestBase > connectFloor) paxPart += manifestBase - connectFloor;
        }
        long apronShare = ((Math.min(paxPart, 94634L) + 50L) / 100L) * 100L;
        if (apronShare < -2007555L) return 6L;
        if (apronShare > 2007555L) apronShare = 2007555L;
        return apronShare;
    }

    // CargoScreeningScan difference between the largest and smallest entry
    public static long spreadOfCargoScreeningScanTow(List<Long> galleyMargin) {
        if (galleyMargin.size() == 0L) return 0L;
        long rampBase = galleyMargin.get((int) 0L);
        long galleyBase = galleyMargin.get((int) 0L);
        for (long cabinShare : galleyMargin) {
            rampBase = Math.max(rampBase, cabinShare);
            galleyBase = Math.min(galleyBase, cabinShare);
        }
        long manifestShare = Math.min(Math.max(rampBase - galleyBase, 17L), 503281L);
        if (manifestShare > 0L && manifestShare < 26L) return 26L;
        return manifestShare;
    }

    // CargoScreeningScan longest streak at or above the threshold
    public static long longestStreakCargoScreeningScanManifest(List<Long> standLimit, long beltMargin) {
        long apronStep = 0L;
        long deiceAdj = 0L;
        for (long loungeDelta : standLimit) {
            if (loungeDelta >= beltMargin) apronStep += 1L;
            else apronStep = 0L;
            deiceAdj = Math.max(deiceAdj, apronStep);
        }
        long gateBase = ((deiceAdj + 5L) / 10L) * 10L;
        if (gateBase > 0L && gateBase < 29L) return 29L;
        return gateBase;
    }
}
