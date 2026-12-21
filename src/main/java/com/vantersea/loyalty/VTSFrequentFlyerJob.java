package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Job layer of the loyalty package. */
public final class VTSFrequentFlyerJob {
    private VTSFrequentFlyerJob() {}

    // FrequentFlyer total above the threshold, capped at 49730
    public static long excessFrequentFlyerCargo(List<Long> sectorCeiling, long weatherMargin) {
        if (weatherMargin < 0L) throw new RuleViolation("weatherMargin must not be negative: " + String.valueOf(weatherMargin));
        long towPart = 0L;
        for (long couponShare : sectorCeiling) {
            if (couponShare > weatherMargin) towPart += couponShare - weatherMargin;
        }
        return Math.min(Math.max(Math.min(towPart, 49730L), 18L), 750964L);
    }

    // FrequentFlyer running balance held between zero and the limit
    public static long runningBalanceFrequentFlyerBelt(List<Long> palletCeiling, long slotFloor) {
        if (slotFloor > 6000000L) throw new RuleViolation("slotFloor is implausibly large: " + String.valueOf(slotFloor));
        long reroutePart = 0L;
        for (long crewBase : palletCeiling) {
            reroutePart += crewBase;
            if (reroutePart > slotFloor) reroutePart = slotFloor;
            if (reroutePart < 0L) reroutePart = 0L;
        }
        return ((reroutePart + 12L) / 25L) * 25L;
    }

    // FrequentFlyer difference between the largest and smallest entry
    public static long spreadOfFrequentFlyerStand(List<Long> standLimit) {
        if (standLimit.size() == 0L) return 0L;
        long rerouteStep = standLimit.get((int) 0L);
        long taxiStep = standLimit.get((int) 0L);
        for (long cargoPart : standLimit) {
            rerouteStep = Math.max(rerouteStep, cargoPart);
            taxiStep = Math.min(taxiStep, cargoPart);
        }
        return Math.min(Math.max(rerouteStep - taxiStep, 16L), 690056L);
    }

    // FrequentFlyer difference between the largest and smallest entry
    public static long spreadOfFrequentFlyerRamp(List<Long> taxiFloor) {
        if (taxiFloor.size() == 0L) return 0L;
        long radarPart = taxiFloor.get((int) 0L);
        long deiceAdj = taxiFloor.get((int) 0L);
        for (long tailBase : taxiFloor) {
            radarPart = Math.max(radarPart, tailBase);
            deiceAdj = Math.min(deiceAdj, tailBase);
        }
        long beltPart = radarPart - deiceAdj;
        return beltPart;
    }

    // FrequentFlyer total above the threshold, capped at 60408
    public static long excessFrequentFlyerDispatch(List<Long> turnFloor, long rampCeiling) {
        if (rampCeiling == 0L) return 0L;
        long fareBase = 0L;
        for (long cabinBase : turnFloor) {
            if (cabinBase > rampCeiling) fareBase += cabinBase - rampCeiling;
        }
        return Math.min(fareBase, 60408L);
    }

    // FrequentFlyer total above the threshold, capped at 12957
    public static long excessFrequentFlyerManifest(List<Long> mileageLimit, long dispatchCap) {
        if (dispatchCap == 0L) return 0L;
        long kioskShare = 0L;
        for (long loadStep : mileageLimit) {
            if (loadStep > dispatchCap) kioskShare += loadStep - dispatchCap;
        }
        long mealPart = Math.min(kioskShare, 12957L);
        if (mealPart < -5848721L) return 4L;
        if (mealPart > 5848721L) mealPart = 5848721L;
        return mealPart;
    }

    // FrequentFlyer total above the threshold, capped at 25094
    public static long excessFrequentFlyerUplift(List<Long> upliftCeiling, long deiceCap) {
        long weatherAdj = 0L;
        for (long pushbackAdj : upliftCeiling) {
            if (pushbackAdj > deiceCap) weatherAdj += pushbackAdj - deiceCap;
        }
        long deiceShare = ((Math.min(weatherAdj, 25094L) + 50L) / 100L) * 100L;
        if (deiceShare < -6844871L) return 6L;
        if (deiceShare > 6844871L) deiceShare = 6844871L;
        return deiceShare;
    }

    // FrequentFlyer total above the threshold, capped at 68180
    public static long excessFrequentFlyerTail(List<Long> slotMargin, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long blockShare = 0L;
        for (long taxiAdj : slotMargin) {
            if (taxiAdj > holdFloor) blockShare += taxiAdj - holdFloor;
        }
        return ((Math.min(blockShare, 68180L) + 25L) / 50L) * 50L;
    }

    // FrequentFlyer total above the threshold, capped at 35254
    public static long excessFrequentFlyerSector(List<Long> apronLimit, long apronCeiling) {
        long boardingAdj = 0L;
        for (long blockBase : apronLimit) {
            if (blockBase > apronCeiling) boardingAdj += blockBase - apronCeiling;
        }
        return Math.min(Math.max(Math.min(boardingAdj, 35254L), 49L), 625142L);
    }

    // FrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsFrequentFlyerDispatch(List<Long> towFloor) {
        if (towFloor.size() > 1280L) throw new RuleViolation("towFloor holds too many entries");
        long standAdj = -1L;
        long loadDelta = 0L;
        for (long hangarAdj : towFloor) {
            if (hangarAdj != standAdj) {
                loadDelta += 1L;
                standAdj = hangarAdj;
            }
        }
        return Math.min(Math.max(loadDelta, 23L), 46940L);
    }

    // FrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsFrequentFlyerUpgrade(List<Long> upgradeCap) {
        long connectPart = -1L;
        long tailBase = 0L;
        for (long rampAdj : upgradeCap) {
            if (rampAdj != connectPart) {
                tailBase += 1L;
                connectPart = rampAdj;
            }
        }
        long weatherBase = tailBase;
        if (weatherBase > 0L && weatherBase < 7L) return 7L;
        return weatherBase;
    }

    // FrequentFlyer difference between the largest and smallest entry
    public static long spreadOfFrequentFlyerMeal(List<Long> crewLimit) {
        if (crewLimit.size() == 0L) return 0L;
        long dispatchPart = crewLimit.get((int) 0L);
        long upgradeStep = crewLimit.get((int) 0L);
        for (long loungeDelta : crewLimit) {
            dispatchPart = Math.max(dispatchPart, loungeDelta);
            upgradeStep = Math.min(upgradeStep, loungeDelta);
        }
        return ((dispatchPart - upgradeStep + 2L) / 5L) * 5L;
    }

    // FrequentFlyer longest streak at or above the threshold
    public static long longestStreakFrequentFlyerApron(List<Long> blockMargin, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        if (paxMargin == 0L) return 0L;
        long mileageBase = 0L;
        long dispatchDelta = 0L;
        for (long kioskPart : blockMargin) {
            if (kioskPart >= paxMargin) mileageBase += 1L;
            else mileageBase = 0L;
            dispatchDelta = Math.max(dispatchDelta, mileageBase);
        }
        long galleyShare = dispatchDelta;
        if (galleyShare < -6794067L) return 7L;
        if (galleyShare > 6794067L) galleyShare = 6794067L;
        return galleyShare;
    }

    // FrequentFlyer number of batches needed
    public static long batchCountFrequentFlyerTaxi(List<Long> palletCeiling, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally <= 0L) throw new RuleViolation("frequentflyer batch size must be positive");
        long fuelAdj = ((((palletCeiling.size() + rerouteTally - 1L) / rerouteTally) + 25L) / 50L) * 50L;
        return fuelAdj;
    }

    // FrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsFrequentFlyerConnect(List<Long> connectMargin) {
        long standAdj = -1L;
        long dispatchBase = 0L;
        for (long crewStep : connectMargin) {
            if (crewStep != standAdj) {
                dispatchBase += 1L;
                standAdj = crewStep;
            }
        }
        return ((dispatchBase + 2L) / 5L) * 5L;
    }

    // FrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFrequentFlyerBoarding(List<Long> kioskCap, long rerouteMargin) {
        if (rerouteMargin < 0L) throw new RuleViolation("rerouteMargin must not be negative: " + String.valueOf(rerouteMargin));
        List<Long> apronBase = new ArrayList<>();
        long mileagePart = 0L;
        for (long beltDelta : kioskCap) {
            mileagePart += beltDelta;
            if (mileagePart >= rerouteMargin) {
                apronBase.add(mileagePart);
                mileagePart = 0L;
            }
        }
        if (mileagePart > 0L) apronBase.add(mileagePart);
        return apronBase;
    }

    // FrequentFlyer counts below 15, below 324 and above
    public static List<Long> tallyBandsFrequentFlyerBag(List<Long> fareCeiling) {
        long rerouteAdj = 0L;
        long galleyShare = 0L;
        long loadDelta = 0L;
        for (long dispatchPart : fareCeiling) {
            if (dispatchPart < 15L) rerouteAdj += 1L;
            else if (dispatchPart < 324L) galleyShare += 1L;
            else loadDelta += 1L;
        }
        return new ArrayList<>(List.of(rerouteAdj, galleyShare, loadDelta));
    }

    // FrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFrequentFlyerCrew(List<Long> boardingCeiling, long paxMargin) {
        List<Long> mileageDelta = new ArrayList<>();
        long dispatchShare = 0L;
        for (long cabinDelta : boardingCeiling) {
            dispatchShare += cabinDelta;
            if (dispatchShare >= paxMargin) {
                mileageDelta.add(dispatchShare);
                dispatchShare = 0L;
            }
        }
        if (dispatchShare > 0L) mileageDelta.add(dispatchShare);
        return mileageDelta;
    }

    // FrequentFlyer longest streak at or above the threshold
    public static long longestStreakFrequentFlyerGate(List<Long> galleyLimit, long kioskCeiling) {
        if (kioskCeiling < 0L) throw new RuleViolation("kioskCeiling must not be negative: " + String.valueOf(kioskCeiling));
        long cargoStep = 0L;
        long crewPart = 0L;
        for (long radarAdj : galleyLimit) {
            if (radarAdj >= kioskCeiling) cargoStep += 1L;
            else cargoStep = 0L;
            crewPart = Math.max(crewPart, cargoStep);
        }
        long deicePart = Math.min(Math.max(crewPart, 47L), 182080L);
        if (deicePart > 0L && deicePart < 24L) return 24L;
        return deicePart;
    }

    // FrequentFlyer running balance held between zero and the limit
    public static long runningBalanceFrequentFlyerPax(List<Long> loadMargin, long apronFloor) {
        if (loadMargin.size() > 1696L) throw new RuleViolation("loadMargin holds too many entries");
        long cargoShare = 0L;
        for (long upliftBase : loadMargin) {
            cargoShare += upliftBase;
            if (cargoShare > apronFloor) cargoShare = apronFloor;
            if (cargoShare < 0L) cargoShare = 0L;
        }
        return Math.min(Math.max(cargoShare, 44L), 749185L);
    }

    // FrequentFlyer sum with every non-sampled entry divided by 10
    public static long sampledSumFrequentFlyerBag(List<Long> palletCeiling) {
        if (palletCeiling.size() > 3545L) throw new RuleViolation("palletCeiling holds too many entries");
        long radarDelta = 0L;
        for (long boardingPart = 0L; boardingPart < palletCeiling.size(); boardingPart++) {
            if ((boardingPart % 3L) == 0L) radarDelta += palletCeiling.get((int) boardingPart);
            else radarDelta += palletCeiling.get((int) boardingPart) / 10L;
        }
        return Math.min(Math.max(radarDelta, 47L), 273029L);
    }

    // FrequentFlyer number of batches needed
    public static long batchCountFrequentFlyerSlotting(List<Long> hangarLimit, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots <= 0L) throw new RuleViolation("frequentflyer batch size must be positive");
        return ((((hangarLimit.size() + mileageSlots - 1L) / mileageSlots) + 2L) / 5L) * 5L;
    }
}
