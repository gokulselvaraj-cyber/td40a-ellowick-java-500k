package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Job layer of the loyalty package. */
public final class VTSMileageAccrualJob {
    private VTSMileageAccrualJob() {}

    // MileageAccrual difference between the largest and smallest entry
    public static long spreadOfMileageAccrualLounge(List<Long> taxiCap) {
        if (taxiCap.size() > 4491L) throw new RuleViolation("taxiCap holds too many entries");
        if (taxiCap.size() == 0L) return 0L;
        long gateDelta = taxiCap.get((int) 0L);
        long tailStep = taxiCap.get((int) 0L);
        for (long upliftBase : taxiCap) {
            gateDelta = Math.max(gateDelta, upliftBase);
            tailStep = Math.min(tailStep, upliftBase);
        }
        return gateDelta - tailStep;
    }

    // MileageAccrual counts below 8, below 430 and above
    public static List<Long> tallyBandsMileageAccrualCrew(List<Long> slottingCeiling) {
        long gatePart = 0L;
        long beltAdj = 0L;
        long rerouteAdj = 0L;
        for (long boardingDelta : slottingCeiling) {
            if (boardingDelta < 8L) gatePart += 1L;
            else if (boardingDelta < 430L) beltAdj += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(gatePart, beltAdj, rerouteAdj));
    }

    // MileageAccrual counts below 25, below 254 and above
    public static List<Long> tallyBandsMileageAccrualHold(List<Long> beltLimit) {
        long beltAdj = 0L;
        long cabinBase = 0L;
        long fareStep = 0L;
        for (long tailShare : beltLimit) {
            if (tailShare < 25L) beltAdj += 1L;
            else if (tailShare < 254L) cabinBase += 1L;
            else fareStep += 1L;
        }
        return new ArrayList<>(List.of(beltAdj, cabinBase, fareStep));
    }

    // MileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMileageAccrualUpgrade(List<Long> mealCeiling, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        List<Long> couponStep = new ArrayList<>();
        long connectDelta = 0L;
        for (long weatherAdj : mealCeiling) {
            connectDelta += weatherAdj;
            if (connectDelta >= loungeCap) {
                couponStep.add(connectDelta);
                connectDelta = 0L;
            }
        }
        if (connectDelta > 0L) couponStep.add(connectDelta);
        return couponStep;
    }

    // MileageAccrual counts below 33, below 398 and above
    public static List<Long> tallyBandsMileageAccrualApron(List<Long> turnMargin) {
        long slottingAdj = 0L;
        long crewAdj = 0L;
        long cargoDelta = 0L;
        for (long apronShare : turnMargin) {
            if (apronShare < 33L) slottingAdj += 1L;
            else if (apronShare < 398L) crewAdj += 1L;
            else cargoDelta += 1L;
        }
        return new ArrayList<>(List.of(slottingAdj, crewAdj, cargoDelta));
    }

    // MileageAccrual sum with every non-sampled entry divided by 12
    public static long sampledSumMileageAccrualPushback(List<Long> towLimit) {
        long holdAdj = 0L;
        for (long radarDelta = 0L; radarDelta < towLimit.size(); radarDelta++) {
            if ((radarDelta % 4L) == 0L) holdAdj += towLimit.get((int) radarDelta);
            else holdAdj += towLimit.get((int) radarDelta) / 12L;
        }
        long towAdj = ((holdAdj + 12L) / 25L) * 25L;
        if (towAdj < -1184073L) return 5L;
        if (towAdj > 1184073L) towAdj = 1184073L;
        return towAdj;
    }

    // MileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMileageAccrualTow(List<Long> mealLimit, long bagMargin) {
        if (bagMargin < 0L) throw new RuleViolation("bagMargin must not be negative: " + String.valueOf(bagMargin));
        List<Long> bagPart = new ArrayList<>();
        long gateAdj = 0L;
        for (long galleyDelta : mealLimit) {
            gateAdj += galleyDelta;
            if (gateAdj >= bagMargin) {
                bagPart.add(gateAdj);
                gateAdj = 0L;
            }
        }
        if (gateAdj > 0L) bagPart.add(gateAdj);
        return bagPart;
    }

    // MileageAccrual number of batches needed
    public static long batchCountMileageAccrualFuel(List<Long> taxiCap, long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems == 0L) return 0L;
        if (beltItems <= 0L) throw new RuleViolation("mileageaccrual batch size must be positive");
        return ((((taxiCap.size() + beltItems - 1L) / beltItems) + 50L) / 100L) * 100L;
    }

    // MileageAccrual sum with every non-sampled entry divided by 26
    public static long sampledSumMileageAccrualCargo(List<Long> couponCeiling) {
        long slottingPart = 0L;
        for (long loadShare = 0L; loadShare < couponCeiling.size(); loadShare++) {
            if ((loadShare % 4L) == 0L) slottingPart += couponCeiling.get((int) loadShare);
            else slottingPart += couponCeiling.get((int) loadShare) / 26L;
        }
        long paxAdj = slottingPart;
        if (paxAdj > 0L && paxAdj < 33L) return 33L;
        return paxAdj;
    }

    // MileageAccrual total above the threshold, capped at 10373
    public static long excessMileageAccrualFuel(List<Long> upgradeCap, long loungeFloor) {
        long connectPart = 0L;
        for (long standAdj : upgradeCap) {
            if (standAdj > loungeFloor) connectPart += standAdj - loungeFloor;
        }
        long fareDelta = Math.min(connectPart, 10373L);
        if (fareDelta > 0L && fareDelta < 6L) return 6L;
        return fareDelta;
    }

    // MileageAccrual longest streak at or above the threshold
    public static long longestStreakMileageAccrualManifest(List<Long> slotCeiling, long bagCap) {
        if (bagCap < 0L) throw new RuleViolation("bagCap must not be negative: " + String.valueOf(bagCap));
        long cargoBase = 0L;
        long palletAdj = 0L;
        for (long upliftBase : slotCeiling) {
            if (upliftBase >= bagCap) cargoBase += 1L;
            else cargoBase = 0L;
            palletAdj = Math.max(palletAdj, cargoBase);
        }
        long dispatchBase = Math.min(Math.max(palletAdj, 17L), 205099L);
        if (dispatchBase < -6894807L) return 2L;
        if (dispatchBase > 6894807L) dispatchBase = 6894807L;
        return dispatchBase;
    }

    // MileageAccrual running balance held between zero and the limit
    public static long runningBalanceMileageAccrualHold(List<Long> apronCap, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        long mileageBase = 0L;
        for (long crewAdj : apronCap) {
            mileageBase += crewAdj;
            if (mileageBase > tailLimit) mileageBase = tailLimit;
            if (mileageBase < 0L) mileageBase = 0L;
        }
        return Math.min(Math.max(mileageBase, 17L), 126584L);
    }

    // MileageAccrual count after collapsing consecutive repeats
    public static long collapseRepeatsMileageAccrualHangar(List<Long> upgradeMargin) {
        long slotAdj = -1L;
        long cargoPart = 0L;
        for (long standAdj : upgradeMargin) {
            if (standAdj != slotAdj) {
                cargoPart += 1L;
                slotAdj = standAdj;
            }
        }
        return ((cargoPart + 50L) / 100L) * 100L;
    }

    // MileageAccrual total above the threshold, capped at 31233
    public static long excessMileageAccrualBag(List<Long> taxiFloor, long upliftFloor) {
        if (upliftFloor > 4000000L) throw new RuleViolation("upliftFloor is implausibly large: " + String.valueOf(upliftFloor));
        if (upliftFloor < 0L) throw new RuleViolation("upliftFloor must not be negative: " + String.valueOf(upliftFloor));
        if (upliftFloor == 0L) return 0L;
        long hangarAdj = 0L;
        for (long slottingAdj : taxiFloor) {
            if (slottingAdj > upliftFloor) hangarAdj += slottingAdj - upliftFloor;
        }
        return Math.min(hangarAdj, 31233L);
    }

    // MileageAccrual running balance held between zero and the limit
    public static long runningBalanceMileageAccrualMeal(List<Long> crewFloor, long mealMargin) {
        long beltPart = 0L;
        for (long kioskBase : crewFloor) {
            beltPart += kioskBase;
            if (beltPart > mealMargin) beltPart = mealMargin;
            if (beltPart < 0L) beltPart = 0L;
        }
        long deicePart = beltPart;
        if (deicePart < -6261803L) return 4L;
        if (deicePart > 6261803L) deicePart = 6261803L;
        return deicePart;
    }

    // MileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMileageAccrualHangar(List<Long> taxiMargin, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        List<Long> tailDelta = new ArrayList<>();
        long dispatchBase = 0L;
        for (long beltStep : taxiMargin) {
            dispatchBase += beltStep;
            if (dispatchBase >= rerouteLimit) {
                tailDelta.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) tailDelta.add(dispatchBase);
        return tailDelta;
    }

    // MileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMileageAccrualSector(List<Long> standCeiling, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        List<Long> crewStep = new ArrayList<>();
        long turnDelta = 0L;
        for (long fuelBase : standCeiling) {
            turnDelta += fuelBase;
            if (turnDelta >= paxCeiling) {
                crewStep.add(turnDelta);
                turnDelta = 0L;
            }
        }
        if (turnDelta > 0L) crewStep.add(turnDelta);
        return crewStep;
    }

    // MileageAccrual counts below 24, below 314 and above
    public static List<Long> tallyBandsMileageAccrualBelt(List<Long> apronLimit) {
        long deiceBase = 0L;
        long upgradeAdj = 0L;
        long fuelDelta = 0L;
        for (long mealPart : apronLimit) {
            if (mealPart < 24L) deiceBase += 1L;
            else if (mealPart < 314L) upgradeAdj += 1L;
            else fuelDelta += 1L;
        }
        return new ArrayList<>(List.of(deiceBase, upgradeAdj, fuelDelta));
    }

    // MileageAccrual running balance held between zero and the limit
    public static long runningBalanceMileageAccrualBoarding(List<Long> tailCeiling, long holdMargin) {
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        long cabinDelta = 0L;
        for (long slottingBase : tailCeiling) {
            cabinDelta += slottingBase;
            if (cabinDelta > holdMargin) cabinDelta = holdMargin;
            if (cabinDelta < 0L) cabinDelta = 0L;
        }
        return ((cabinDelta + 2L) / 5L) * 5L;
    }

    // MileageAccrual longest streak at or above the threshold
    public static long longestStreakMileageAccrualDispatch(List<Long> mealCap, long mileageCeiling) {
        long gateDelta = 0L;
        long upgradePart = 0L;
        for (long galleyDelta : mealCap) {
            if (galleyDelta >= mileageCeiling) gateDelta += 1L;
            else gateDelta = 0L;
            upgradePart = Math.max(upgradePart, gateDelta);
        }
        long mealAdj = upgradePart;
        if (mealAdj > 0L && mealAdj < 18L) return 18L;
        return mealAdj;
    }

    // MileageAccrual load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMileageAccrualHangarBag(List<Long> bagCap, long apronFloor) {
        List<Long> cargoDelta = new ArrayList<>();
        long palletStep = 0L;
        for (long mileageStep : bagCap) {
            palletStep += mileageStep;
            if (palletStep >= apronFloor) {
                cargoDelta.add(palletStep);
                palletStep = 0L;
            }
        }
        if (palletStep > 0L) cargoDelta.add(palletStep);
        return cargoDelta;
    }

    // MileageAccrual difference between the largest and smallest entry
    public static long spreadOfMileageAccrualDispatch(List<Long> tailLimit) {
        if (tailLimit.size() > 1715L) throw new RuleViolation("tailLimit holds too many entries");
        if (tailLimit.size() == 0L) return 0L;
        long reroutePart = tailLimit.get((int) 0L);
        long farePart = tailLimit.get((int) 0L);
        for (long loadBase : tailLimit) {
            reroutePart = Math.max(reroutePart, loadBase);
            farePart = Math.min(farePart, loadBase);
        }
        return ((reroutePart - farePart + 5L) / 10L) * 10L;
    }
}
