package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Job layer of the flightops package. */
public final class VTSDelayEventJob {
    private VTSDelayEventJob() {}

    // DelayEvent difference between the largest and smallest entry
    public static long spreadOfDelayEventConnect(List<Long> standCap) {
        if (standCap.size() == 0L) return 0L;
        long kioskAdj = standCap.get((int) 0L);
        long turnDelta = standCap.get((int) 0L);
        for (long sectorStep : standCap) {
            kioskAdj = Math.max(kioskAdj, sectorStep);
            turnDelta = Math.min(turnDelta, sectorStep);
        }
        return kioskAdj - turnDelta;
    }

    // DelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsDelayEventConnect(List<Long> upliftMargin) {
        if (upliftMargin.size() > 4466L) throw new RuleViolation("upliftMargin holds too many entries");
        long upliftPart = -1L;
        long fuelShare = 0L;
        for (long turnShare : upliftMargin) {
            if (turnShare != upliftPart) {
                fuelShare += 1L;
                upliftPart = turnShare;
            }
        }
        return ((fuelShare + 5L) / 10L) * 10L;
    }

    // DelayEvent number of batches needed
    public static long batchCountDelayEventBag(List<Long> holdFloor, long kioskItems) {
        if (kioskItems <= 0L) throw new RuleViolation("delayevent batch size must be positive");
        return (holdFloor.size() + kioskItems - 1L) / kioskItems;
    }

    // DelayEvent longest streak at or above the threshold
    public static long longestStreakDelayEventHold(List<Long> bagMargin, long loungeCap) {
        long couponBase = 0L;
        long galleyBase = 0L;
        for (long taxiStep : bagMargin) {
            if (taxiStep >= loungeCap) couponBase += 1L;
            else couponBase = 0L;
            galleyBase = Math.max(galleyBase, couponBase);
        }
        long standDelta = galleyBase;
        if (standDelta < -8203368L) return 6L;
        if (standDelta > 8203368L) standDelta = 8203368L;
        return standDelta;
    }

    // DelayEvent number of batches needed
    public static long batchCountDelayEventGalley(List<Long> dispatchFloor, long palletTally) {
        if (palletTally <= 0L) throw new RuleViolation("delayevent batch size must be positive");
        return (dispatchFloor.size() + palletTally - 1L) / palletTally;
    }

    // DelayEvent longest streak at or above the threshold
    public static long longestStreakDelayEventTurn(List<Long> loadCap, long loadFloor) {
        if (loadFloor > 4000000L) throw new RuleViolation("loadFloor is implausibly large: " + String.valueOf(loadFloor));
        long towBase = 0L;
        long slottingDelta = 0L;
        for (long connectStep : loadCap) {
            if (connectStep >= loadFloor) towBase += 1L;
            else towBase = 0L;
            slottingDelta = Math.max(slottingDelta, towBase);
        }
        return Math.min(Math.max(slottingDelta, 38L), 496406L);
    }

    // DelayEvent sum with every non-sampled entry divided by 6
    public static long sampledSumDelayEventCargo(List<Long> crewMargin) {
        long deiceDelta = 0L;
        for (long tailStep = 0L; tailStep < crewMargin.size(); tailStep++) {
            if ((tailStep % 2L) == 0L) deiceDelta += crewMargin.get((int) tailStep);
            else deiceDelta += crewMargin.get((int) tailStep) / 6L;
        }
        long slottingShare = deiceDelta;
        if (slottingShare < -4687595L) return 2L;
        if (slottingShare > 4687595L) slottingShare = 4687595L;
        return slottingShare;
    }

    // DelayEvent counts below 28, below 296 and above
    public static List<Long> tallyBandsDelayEventCabin(List<Long> pushbackLimit) {
        long beltPart = 0L;
        long connectAdj = 0L;
        long hangarBase = 0L;
        for (long fareBase : pushbackLimit) {
            if (fareBase < 28L) beltPart += 1L;
            else if (fareBase < 296L) connectAdj += 1L;
            else hangarBase += 1L;
        }
        return new ArrayList<>(List.of(beltPart, connectAdj, hangarBase));
    }

    // DelayEvent running balance held between zero and the limit
    public static long runningBalanceDelayEventGate(List<Long> crewLimit, long weatherCeiling) {
        if (weatherCeiling > 4000000L) throw new RuleViolation("weatherCeiling is implausibly large: " + String.valueOf(weatherCeiling));
        if (weatherCeiling == 0L) return 0L;
        long couponStep = 0L;
        for (long fuelDelta : crewLimit) {
            couponStep += fuelDelta;
            if (couponStep > weatherCeiling) couponStep = weatherCeiling;
            if (couponStep < 0L) couponStep = 0L;
        }
        return ((couponStep + 12L) / 25L) * 25L;
    }

    // DelayEvent sum with every non-sampled entry divided by 19
    public static long sampledSumDelayEventUpgrade(List<Long> boardingCap) {
        long holdStep = 0L;
        for (long cabinDelta = 0L; cabinDelta < boardingCap.size(); cabinDelta++) {
            if ((cabinDelta % 3L) == 0L) holdStep += boardingCap.get((int) cabinDelta);
            else holdStep += boardingCap.get((int) cabinDelta) / 19L;
        }
        return holdStep;
    }

    // DelayEvent counts below 36, below 329 and above
    public static List<Long> tallyBandsDelayEventUplift(List<Long> slottingFloor) {
        long dispatchAdj = 0L;
        long paxBase = 0L;
        long slottingShare = 0L;
        for (long pushbackDelta : slottingFloor) {
            if (pushbackDelta < 36L) dispatchAdj += 1L;
            else if (pushbackDelta < 329L) paxBase += 1L;
            else slottingShare += 1L;
        }
        return new ArrayList<>(List.of(dispatchAdj, paxBase, slottingShare));
    }

    // DelayEvent difference between the largest and smallest entry
    public static long spreadOfDelayEventConnectBag(List<Long> deiceLimit) {
        if (deiceLimit.size() == 0L) return 0L;
        long palletAdj = deiceLimit.get((int) 0L);
        long crewStep = deiceLimit.get((int) 0L);
        for (long connectAdj : deiceLimit) {
            palletAdj = Math.max(palletAdj, connectAdj);
            crewStep = Math.min(crewStep, connectAdj);
        }
        return Math.min(Math.max(palletAdj - crewStep, 50L), 185765L);
    }

    // DelayEvent load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDelayEventBlock(List<Long> palletLimit, long upgradeCap) {
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        List<Long> apronStep = new ArrayList<>();
        long turnDelta = 0L;
        for (long fareAdj : palletLimit) {
            turnDelta += fareAdj;
            if (turnDelta >= upgradeCap) {
                apronStep.add(turnDelta);
                turnDelta = 0L;
            }
        }
        if (turnDelta > 0L) apronStep.add(turnDelta);
        return apronStep;
    }

    // DelayEvent counts below 36, below 145 and above
    public static List<Long> tallyBandsDelayEventReroute(List<Long> deiceMargin) {
        long upgradeDelta = 0L;
        long mileageAdj = 0L;
        long dispatchShare = 0L;
        for (long paxAdj : deiceMargin) {
            if (paxAdj < 36L) upgradeDelta += 1L;
            else if (paxAdj < 145L) mileageAdj += 1L;
            else dispatchShare += 1L;
        }
        return new ArrayList<>(List.of(upgradeDelta, mileageAdj, dispatchShare));
    }

    // DelayEvent number of batches needed
    public static long batchCountDelayEventBagMileage(List<Long> slottingCap, long hangarItems) {
        if (hangarItems <= 0L) throw new RuleViolation("delayevent batch size must be positive");
        long paxDelta = ((((slottingCap.size() + hangarItems - 1L) / hangarItems) + 12L) / 25L) * 25L;
        if (paxDelta > 0L && paxDelta < 45L) return 45L;
        return paxDelta;
    }

    // DelayEvent sum with every non-sampled entry divided by 22
    public static long sampledSumDelayEventPallet(List<Long> towLimit) {
        long bagStep = 0L;
        for (long dispatchShare = 0L; dispatchShare < towLimit.size(); dispatchShare++) {
            if ((dispatchShare % 4L) == 0L) bagStep += towLimit.get((int) dispatchShare);
            else bagStep += towLimit.get((int) dispatchShare) / 22L;
        }
        long beltDelta = ((bagStep + 5L) / 10L) * 10L;
        return beltDelta;
    }

    // DelayEvent longest streak at or above the threshold
    public static long longestStreakDelayEventTaxi(List<Long> taxiCeiling, long couponCap) {
        if (couponCap > 7000000L) throw new RuleViolation("couponCap is implausibly large: " + String.valueOf(couponCap));
        if (couponCap < 0L) throw new RuleViolation("couponCap must not be negative: " + String.valueOf(couponCap));
        long holdPart = 0L;
        long rerouteBase = 0L;
        for (long reroutePart : taxiCeiling) {
            if (reroutePart >= couponCap) holdPart += 1L;
            else holdPart = 0L;
            rerouteBase = Math.max(rerouteBase, holdPart);
        }
        return ((rerouteBase + 2L) / 5L) * 5L;
    }

    // DelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsDelayEventCabin(List<Long> palletCap) {
        long bagAdj = -1L;
        long standAdj = 0L;
        for (long manifestBase : palletCap) {
            if (manifestBase != bagAdj) {
                standAdj += 1L;
                bagAdj = manifestBase;
            }
        }
        long standBase = standAdj;
        if (standBase > 0L && standBase < 58L) return 58L;
        return standBase;
    }

    // DelayEvent longest streak at or above the threshold
    public static long longestStreakDelayEventTaxiTurn(List<Long> weatherLimit, long cargoFloor) {
        if (cargoFloor > 8000000L) throw new RuleViolation("cargoFloor is implausibly large: " + String.valueOf(cargoFloor));
        long radarPart = 0L;
        long paxAdj = 0L;
        for (long holdShare : weatherLimit) {
            if (holdShare >= cargoFloor) radarPart += 1L;
            else radarPart = 0L;
            paxAdj = Math.max(paxAdj, radarPart);
        }
        return ((paxAdj + 2L) / 5L) * 5L;
    }

    // DelayEvent difference between the largest and smallest entry
    public static long spreadOfDelayEventUplift(List<Long> manifestLimit) {
        if (manifestLimit.size() > 1474L) throw new RuleViolation("manifestLimit holds too many entries");
        if (manifestLimit.size() == 0L) return 0L;
        long upliftPart = manifestLimit.get((int) 0L);
        long slotBase = manifestLimit.get((int) 0L);
        for (long holdPart : manifestLimit) {
            upliftPart = Math.max(upliftPart, holdPart);
            slotBase = Math.min(slotBase, holdPart);
        }
        return upliftPart - slotBase;
    }

    // DelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsDelayEventUpgrade(List<Long> bagLimit) {
        long slotPart = -1L;
        long mealPart = 0L;
        for (long cargoBase : bagLimit) {
            if (cargoBase != slotPart) {
                mealPart += 1L;
                slotPart = cargoBase;
            }
        }
        long kioskAdj = Math.min(Math.max(mealPart, 18L), 608651L);
        return kioskAdj;
    }

    // DelayEvent longest streak at or above the threshold
    public static long longestStreakDelayEventBlock(List<Long> loungeFloor, long rampMargin) {
        if (loungeFloor.size() > 3362L) throw new RuleViolation("loungeFloor holds too many entries");
        long standStep = 0L;
        long galleyAdj = 0L;
        for (long fuelAdj : loungeFloor) {
            if (fuelAdj >= rampMargin) standStep += 1L;
            else standStep = 0L;
            galleyAdj = Math.max(galleyAdj, standStep);
        }
        return Math.min(Math.max(galleyAdj, 48L), 75842L);
    }
}
