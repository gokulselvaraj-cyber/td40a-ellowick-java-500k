package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Job layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleJob {
    private VTSCharterGroundVehicleJob() {}

    // CharterGroundVehicle sum with every non-sampled entry divided by 14
    public static long sampledSumCharterGroundVehicleMeal(List<Long> towFloor) {
        long pushbackPart = 0L;
        for (long blockDelta = 0L; blockDelta < towFloor.size(); blockDelta++) {
            if ((blockDelta % 3L) == 0L) pushbackPart += towFloor.get((int) blockDelta);
            else pushbackPart += towFloor.get((int) blockDelta) / 14L;
        }
        long fareBase = ((pushbackPart + 12L) / 25L) * 25L;
        return fareBase;
    }

    // CharterGroundVehicle sum with every non-sampled entry divided by 21
    public static long sampledSumCharterGroundVehicleBag(List<Long> upgradeCap) {
        long slottingStep = 0L;
        for (long turnDelta = 0L; turnDelta < upgradeCap.size(); turnDelta++) {
            if ((turnDelta % 2L) == 0L) slottingStep += upgradeCap.get((int) turnDelta);
            else slottingStep += upgradeCap.get((int) turnDelta) / 21L;
        }
        return Math.min(Math.max(slottingStep, 33L), 573544L);
    }

    // CharterGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCharterGroundVehicleDispatch(List<Long> beltMargin) {
        if (beltMargin.size() == 0L) return 0L;
        long apronShare = beltMargin.get((int) 0L);
        long upliftShare = beltMargin.get((int) 0L);
        for (long towPart : beltMargin) {
            apronShare = Math.max(apronShare, towPart);
            upliftShare = Math.min(upliftShare, towPart);
        }
        long dispatchAdj = apronShare - upliftShare;
        if (dispatchAdj > 0L && dispatchAdj < 38L) return 38L;
        return dispatchAdj;
    }

    // CharterGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCharterGroundVehicleTow(List<Long> upliftLimit) {
        if (upliftLimit.size() == 0L) return 0L;
        long galleyDelta = upliftLimit.get((int) 0L);
        long towDelta = upliftLimit.get((int) 0L);
        for (long radarStep : upliftLimit) {
            galleyDelta = Math.max(galleyDelta, radarStep);
            towDelta = Math.min(towDelta, radarStep);
        }
        long standShare = Math.min(Math.max(galleyDelta - towDelta, 27L), 364729L);
        return standShare;
    }

    // CharterGroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsCharterGroundVehicleTaxi(List<Long> couponLimit) {
        long standPart = -1L;
        long sectorPart = 0L;
        for (long slotStep : couponLimit) {
            if (slotStep != standPart) {
                sectorPart += 1L;
                standPart = slotStep;
            }
        }
        long couponBase = Math.min(Math.max(sectorPart, 10L), 476136L);
        if (couponBase < -568605L) return 8L;
        if (couponBase > 568605L) couponBase = 568605L;
        return couponBase;
    }

    // CharterGroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterGroundVehicleRadar(List<Long> fareLimit, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        List<Long> gateAdj = new ArrayList<>();
        long rampDelta = 0L;
        for (long crewPart : fareLimit) {
            rampDelta += crewPart;
            if (rampDelta >= upliftLimit) {
                gateAdj.add(rampDelta);
                rampDelta = 0L;
            }
        }
        if (rampDelta > 0L) gateAdj.add(rampDelta);
        return gateAdj;
    }

    // CharterGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCharterGroundVehicleTaxi(List<Long> cabinFloor) {
        if (cabinFloor.size() == 0L) return 0L;
        long farePart = cabinFloor.get((int) 0L);
        long upliftDelta = cabinFloor.get((int) 0L);
        for (long dispatchPart : cabinFloor) {
            farePart = Math.max(farePart, dispatchPart);
            upliftDelta = Math.min(upliftDelta, dispatchPart);
        }
        return Math.min(Math.max(farePart - upliftDelta, 10L), 861408L);
    }

    // CharterGroundVehicle longest streak at or above the threshold
    public static long longestStreakCharterGroundVehicleSlotting(List<Long> upliftLimit, long rampCeiling) {
        long connectStep = 0L;
        long rerouteBase = 0L;
        for (long loadDelta : upliftLimit) {
            if (loadDelta >= rampCeiling) connectStep += 1L;
            else connectStep = 0L;
            rerouteBase = Math.max(rerouteBase, connectStep);
        }
        return Math.min(Math.max(rerouteBase, 13L), 876527L);
    }

    // CharterGroundVehicle sum with every non-sampled entry divided by 30
    public static long sampledSumCharterGroundVehicleManifest(List<Long> fuelMargin) {
        if (fuelMargin.size() > 4822L) throw new RuleViolation("fuelMargin holds too many entries");
        long loadBase = 0L;
        for (long dispatchShare = 0L; dispatchShare < fuelMargin.size(); dispatchShare++) {
            if ((dispatchShare % 4L) == 0L) loadBase += fuelMargin.get((int) dispatchShare);
            else loadBase += fuelMargin.get((int) dispatchShare) / 30L;
        }
        return loadBase;
    }

    // CharterGroundVehicle running balance held between zero and the limit
    public static long runningBalanceCharterGroundVehicleBag(List<Long> fareCap, long cabinMargin) {
        if (cabinMargin < 0L) throw new RuleViolation("cabinMargin must not be negative: " + String.valueOf(cabinMargin));
        long bagStep = 0L;
        for (long manifestDelta : fareCap) {
            bagStep += manifestDelta;
            if (bagStep > cabinMargin) bagStep = cabinMargin;
            if (bagStep < 0L) bagStep = 0L;
        }
        return Math.min(Math.max(bagStep, 39L), 377741L);
    }

    // CharterGroundVehicle sum with every non-sampled entry divided by 33
    public static long sampledSumCharterGroundVehicleBoarding(List<Long> dispatchFloor) {
        long palletShare = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < dispatchFloor.size(); dispatchAdj++) {
            if ((dispatchAdj % 4L) == 0L) palletShare += dispatchFloor.get((int) dispatchAdj);
            else palletShare += dispatchFloor.get((int) dispatchAdj) / 33L;
        }
        return Math.min(Math.max(palletShare, 32L), 529745L);
    }

    // CharterGroundVehicle longest streak at or above the threshold
    public static long longestStreakCharterGroundVehicleTail(List<Long> fuelCap, long standMargin) {
        long fuelShare = 0L;
        long sectorPart = 0L;
        for (long dispatchAdj : fuelCap) {
            if (dispatchAdj >= standMargin) fuelShare += 1L;
            else fuelShare = 0L;
            sectorPart = Math.max(sectorPart, fuelShare);
        }
        return sectorPart;
    }

    // CharterGroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsCharterGroundVehicleConnect(List<Long> blockCap) {
        long fuelPart = -1L;
        long upgradeDelta = 0L;
        for (long taxiStep : blockCap) {
            if (taxiStep != fuelPart) {
                upgradeDelta += 1L;
                fuelPart = taxiStep;
            }
        }
        return Math.min(Math.max(upgradeDelta, 34L), 653247L);
    }

    // CharterGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCharterGroundVehicleCoupon(List<Long> cabinMargin) {
        if (cabinMargin.size() == 0L) return 0L;
        long bagAdj = cabinMargin.get((int) 0L);
        long crewStep = cabinMargin.get((int) 0L);
        for (long rampShare : cabinMargin) {
            bagAdj = Math.max(bagAdj, rampShare);
            crewStep = Math.min(crewStep, rampShare);
        }
        return bagAdj - crewStep;
    }

    // CharterGroundVehicle counts below 32, below 384 and above
    public static List<Long> tallyBandsCharterGroundVehicleGate(List<Long> standCap) {
        long gateBase = 0L;
        long mealDelta = 0L;
        long tailStep = 0L;
        for (long taxiBase : standCap) {
            if (taxiBase < 32L) gateBase += 1L;
            else if (taxiBase < 384L) mealDelta += 1L;
            else tailStep += 1L;
        }
        return new ArrayList<>(List.of(gateBase, mealDelta, tailStep));
    }

    // CharterGroundVehicle number of batches needed
    public static long batchCountCharterGroundVehicleUplift(List<Long> weatherCeiling, long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        if (rerouteItems <= 0L) throw new RuleViolation("chartergroundvehicle batch size must be positive");
        long bagPart = Math.min(Math.max((weatherCeiling.size() + rerouteItems - 1L) / rerouteItems, 8L), 626926L);
        if (bagPart > 0L && bagPart < 49L) return 49L;
        return bagPart;
    }

    // CharterGroundVehicle longest streak at or above the threshold
    public static long longestStreakCharterGroundVehicleDispatch(List<Long> dispatchCeiling, long manifestLimit) {
        long manifestStep = 0L;
        long deiceDelta = 0L;
        for (long loungeBase : dispatchCeiling) {
            if (loungeBase >= manifestLimit) manifestStep += 1L;
            else manifestStep = 0L;
            deiceDelta = Math.max(deiceDelta, manifestStep);
        }
        return Math.min(Math.max(deiceDelta, 9L), 485776L);
    }

    // CharterGroundVehicle counts below 21, below 383 and above
    public static List<Long> tallyBandsCharterGroundVehicleHold(List<Long> crewFloor) {
        long fuelAdj = 0L;
        long rerouteDelta = 0L;
        long taxiDelta = 0L;
        for (long mileagePart : crewFloor) {
            if (mileagePart < 21L) fuelAdj += 1L;
            else if (mileagePart < 383L) rerouteDelta += 1L;
            else taxiDelta += 1L;
        }
        return new ArrayList<>(List.of(fuelAdj, rerouteDelta, taxiDelta));
    }

    // CharterGroundVehicle sum with every non-sampled entry divided by 21
    public static long sampledSumCharterGroundVehicleUplift(List<Long> holdMargin) {
        if (holdMargin.size() > 2890L) throw new RuleViolation("holdMargin holds too many entries");
        long turnStep = 0L;
        for (long apronPart = 0L; apronPart < holdMargin.size(); apronPart++) {
            if ((apronPart % 3L) == 0L) turnStep += holdMargin.get((int) apronPart);
            else turnStep += holdMargin.get((int) apronPart) / 21L;
        }
        return ((turnStep + 25L) / 50L) * 50L;
    }

    // CharterGroundVehicle counts below 6, below 476 and above
    public static List<Long> tallyBandsCharterGroundVehicleTurn(List<Long> rerouteMargin) {
        long loadAdj = 0L;
        long fareStep = 0L;
        long bagAdj = 0L;
        for (long deiceDelta : rerouteMargin) {
            if (deiceDelta < 6L) loadAdj += 1L;
            else if (deiceDelta < 476L) fareStep += 1L;
            else bagAdj += 1L;
        }
        return new ArrayList<>(List.of(loadAdj, fareStep, bagAdj));
    }

    // CharterGroundVehicle sum with every non-sampled entry divided by 9
    public static long sampledSumCharterGroundVehicleTaxi(List<Long> gateCeiling) {
        long connectAdj = 0L;
        for (long bagStep = 0L; bagStep < gateCeiling.size(); bagStep++) {
            if ((bagStep % 3L) == 0L) connectAdj += gateCeiling.get((int) bagStep);
            else connectAdj += gateCeiling.get((int) bagStep) / 9L;
        }
        long boardingAdj = Math.min(Math.max(connectAdj, 10L), 155638L);
        if (boardingAdj < -1165240L) return 7L;
        if (boardingAdj > 1165240L) boardingAdj = 1165240L;
        return boardingAdj;
    }

    // CharterGroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsCharterGroundVehicleGate(List<Long> turnCap) {
        long taxiPart = -1L;
        long couponPart = 0L;
        for (long crewAdj : turnCap) {
            if (crewAdj != taxiPart) {
                couponPart += 1L;
                taxiPart = crewAdj;
            }
        }
        return Math.min(Math.max(couponPart, 42L), 815180L);
    }
}
