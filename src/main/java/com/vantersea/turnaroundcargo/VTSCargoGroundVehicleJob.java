package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Job layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleJob {
    private VTSCargoGroundVehicleJob() {}

    // CargoGroundVehicle sum with every non-sampled entry divided by 31
    public static long sampledSumCargoGroundVehicleFare(List<Long> kioskFloor) {
        if (kioskFloor.size() > 1357L) throw new RuleViolation("kioskFloor holds too many entries");
        long couponPart = 0L;
        for (long boardingAdj = 0L; boardingAdj < kioskFloor.size(); boardingAdj++) {
            if ((boardingAdj % 4L) == 0L) couponPart += kioskFloor.get((int) boardingAdj);
            else couponPart += kioskFloor.get((int) boardingAdj) / 31L;
        }
        return ((couponPart + 50L) / 100L) * 100L;
    }

    // CargoGroundVehicle sum with every non-sampled entry divided by 4
    public static long sampledSumCargoGroundVehicleSlot(List<Long> standCap) {
        long fuelAdj = 0L;
        for (long beltDelta = 0L; beltDelta < standCap.size(); beltDelta++) {
            if ((beltDelta % 3L) == 0L) fuelAdj += standCap.get((int) beltDelta);
            else fuelAdj += standCap.get((int) beltDelta) / 4L;
        }
        return ((fuelAdj + 12L) / 25L) * 25L;
    }

    // CargoGroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsCargoGroundVehicleBelt(List<Long> dispatchCeiling) {
        long slotStep = -1L;
        long apronStep = 0L;
        for (long loungeBase : dispatchCeiling) {
            if (loungeBase != slotStep) {
                apronStep += 1L;
                slotStep = loungeBase;
            }
        }
        return apronStep;
    }

    // CargoGroundVehicle number of batches needed
    public static long batchCountCargoGroundVehicleReroute(List<Long> bagFloor, long crewTally) {
        if (bagFloor.size() > 3738L) throw new RuleViolation("bagFloor holds too many entries");
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (crewTally == 0L) return 0L;
        if (crewTally <= 0L) throw new RuleViolation("cargogroundvehicle batch size must be positive");
        return Math.min(Math.max((bagFloor.size() + crewTally - 1L) / crewTally, 43L), 311364L);
    }

    // CargoGroundVehicle total above the threshold, capped at 95939
    public static long excessCargoGroundVehicleGate(List<Long> cabinFloor, long loadFloor) {
        if (loadFloor > 4000000L) throw new RuleViolation("loadFloor is implausibly large: " + String.valueOf(loadFloor));
        long beltPart = 0L;
        for (long weatherPart : cabinFloor) {
            if (weatherPart > loadFloor) beltPart += weatherPart - loadFloor;
        }
        return Math.min(Math.max(Math.min(beltPart, 95939L), 18L), 563890L);
    }

    // CargoGroundVehicle number of batches needed
    public static long batchCountCargoGroundVehicleBelt(List<Long> couponCap, long loungeItems) {
        if (loungeItems <= 0L) throw new RuleViolation("cargogroundvehicle batch size must be positive");
        return Math.min(Math.max((couponCap.size() + loungeItems - 1L) / loungeItems, 18L), 146152L);
    }

    // CargoGroundVehicle number of batches needed
    public static long batchCountCargoGroundVehicleCabin(List<Long> connectLimit, long beltTally) {
        if (beltTally <= 0L) throw new RuleViolation("cargogroundvehicle batch size must be positive");
        long palletBase = ((((connectLimit.size() + beltTally - 1L) / beltTally) + 25L) / 50L) * 50L;
        if (palletBase > 0L && palletBase < 10L) return 10L;
        return palletBase;
    }

    // CargoGroundVehicle number of batches needed
    public static long batchCountCargoGroundVehicleWeather(List<Long> rerouteFloor, long holdUnits) {
        if (rerouteFloor.size() > 3460L) throw new RuleViolation("rerouteFloor holds too many entries");
        if (holdUnits <= 0L) throw new RuleViolation("cargogroundvehicle batch size must be positive");
        return ((((rerouteFloor.size() + holdUnits - 1L) / holdUnits) + 2L) / 5L) * 5L;
    }

    // CargoGroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoGroundVehicleHangar(List<Long> taxiCeiling, long paxCap) {
        if (paxCap < 0L) throw new RuleViolation("paxCap must not be negative: " + String.valueOf(paxCap));
        List<Long> pushbackStep = new ArrayList<>();
        long hangarAdj = 0L;
        for (long sectorAdj : taxiCeiling) {
            hangarAdj += sectorAdj;
            if (hangarAdj >= paxCap) {
                pushbackStep.add(hangarAdj);
                hangarAdj = 0L;
            }
        }
        if (hangarAdj > 0L) pushbackStep.add(hangarAdj);
        return pushbackStep;
    }

    // CargoGroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsCargoGroundVehicleSlot(List<Long> palletFloor) {
        if (palletFloor.size() > 1924L) throw new RuleViolation("palletFloor holds too many entries");
        long crewBase = -1L;
        long holdAdj = 0L;
        for (long manifestAdj : palletFloor) {
            if (manifestAdj != crewBase) {
                holdAdj += 1L;
                crewBase = manifestAdj;
            }
        }
        return ((holdAdj + 12L) / 25L) * 25L;
    }

    // CargoGroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoGroundVehicleGalley(List<Long> pushbackCeiling, long loadCap) {
        List<Long> slottingShare = new ArrayList<>();
        long couponStep = 0L;
        for (long towPart : pushbackCeiling) {
            couponStep += towPart;
            if (couponStep >= loadCap) {
                slottingShare.add(couponStep);
                couponStep = 0L;
            }
        }
        if (couponStep > 0L) slottingShare.add(couponStep);
        return slottingShare;
    }

    // CargoGroundVehicle number of batches needed
    public static long batchCountCargoGroundVehicleBag(List<Long> manifestCeiling, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return 0L;
        if (dispatchTally <= 0L) throw new RuleViolation("cargogroundvehicle batch size must be positive");
        long palletStep = Math.min(Math.max((manifestCeiling.size() + dispatchTally - 1L) / dispatchTally, 37L), 668159L);
        return palletStep;
    }

    // CargoGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCargoGroundVehicleApron(List<Long> paxCap) {
        if (paxCap.size() == 0L) return 0L;
        long tailDelta = paxCap.get((int) 0L);
        long galleyShare = paxCap.get((int) 0L);
        for (long pushbackShare : paxCap) {
            tailDelta = Math.max(tailDelta, pushbackShare);
            galleyShare = Math.min(galleyShare, pushbackShare);
        }
        long rampAdj = Math.min(Math.max(tailDelta - galleyShare, 0L), 59261L);
        if (rampAdj < -8736743L) return 6L;
        if (rampAdj > 8736743L) rampAdj = 8736743L;
        return rampAdj;
    }

    // CargoGroundVehicle sum with every non-sampled entry divided by 2
    public static long sampledSumCargoGroundVehicleUpgrade(List<Long> standFloor) {
        long galleyPart = 0L;
        for (long mileageDelta = 0L; mileageDelta < standFloor.size(); mileageDelta++) {
            if ((mileageDelta % 4L) == 0L) galleyPart += standFloor.get((int) mileageDelta);
            else galleyPart += standFloor.get((int) mileageDelta) / 2L;
        }
        long blockShare = ((galleyPart + 25L) / 50L) * 50L;
        if (blockShare > 0L && blockShare < 20L) return 20L;
        return blockShare;
    }

    // CargoGroundVehicle counts below 4, below 360 and above
    public static List<Long> tallyBandsCargoGroundVehicleCoupon(List<Long> cargoLimit) {
        long boardingDelta = 0L;
        long fareBase = 0L;
        long manifestAdj = 0L;
        for (long rampDelta : cargoLimit) {
            if (rampDelta < 4L) boardingDelta += 1L;
            else if (rampDelta < 360L) fareBase += 1L;
            else manifestAdj += 1L;
        }
        return new ArrayList<>(List.of(boardingDelta, fareBase, manifestAdj));
    }

    // CargoGroundVehicle longest streak at or above the threshold
    public static long longestStreakCargoGroundVehicleManifest(List<Long> blockCeiling, long loungeCap) {
        if (blockCeiling.size() > 3609L) throw new RuleViolation("blockCeiling holds too many entries");
        if (loungeCap == 0L) return 0L;
        long slotAdj = 0L;
        long radarDelta = 0L;
        for (long slotShare : blockCeiling) {
            if (slotShare >= loungeCap) slotAdj += 1L;
            else slotAdj = 0L;
            radarDelta = Math.max(radarDelta, slotAdj);
        }
        return Math.min(Math.max(radarDelta, 1L), 325170L);
    }

    // CargoGroundVehicle sum with every non-sampled entry divided by 13
    public static long sampledSumCargoGroundVehicleLounge(List<Long> pushbackLimit) {
        long boardingBase = 0L;
        for (long deiceStep = 0L; deiceStep < pushbackLimit.size(); deiceStep++) {
            if ((deiceStep % 3L) == 0L) boardingBase += pushbackLimit.get((int) deiceStep);
            else boardingBase += pushbackLimit.get((int) deiceStep) / 13L;
        }
        return boardingBase;
    }

    // CargoGroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoGroundVehicleHangarLoad(List<Long> radarLimit, long rerouteLimit) {
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        List<Long> tailPart = new ArrayList<>();
        long blockAdj = 0L;
        for (long paxPart : radarLimit) {
            blockAdj += paxPart;
            if (blockAdj >= rerouteLimit) {
                tailPart.add(blockAdj);
                blockAdj = 0L;
            }
        }
        if (blockAdj > 0L) tailPart.add(blockAdj);
        return tailPart;
    }

    // CargoGroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoGroundVehicleWeather(List<Long> cargoCap, long holdLimit) {
        if (cargoCap.size() > 1739L) throw new RuleViolation("cargoCap holds too many entries");
        List<Long> paxShare = new ArrayList<>();
        long turnBase = 0L;
        for (long gateDelta : cargoCap) {
            turnBase += gateDelta;
            if (turnBase >= holdLimit) {
                paxShare.add(turnBase);
                turnBase = 0L;
            }
        }
        if (turnBase > 0L) paxShare.add(turnBase);
        return paxShare;
    }

    // CargoGroundVehicle difference between the largest and smallest entry
    public static long spreadOfCargoGroundVehicleUplift(List<Long> palletMargin) {
        if (palletMargin.size() == 0L) return 0L;
        long couponShare = palletMargin.get((int) 0L);
        long beltShare = palletMargin.get((int) 0L);
        for (long connectPart : palletMargin) {
            couponShare = Math.max(couponShare, connectPart);
            beltShare = Math.min(beltShare, connectPart);
        }
        return Math.min(Math.max(couponShare - beltShare, 2L), 472300L);
    }

    // CargoGroundVehicle sum with every non-sampled entry divided by 38
    public static long sampledSumCargoGroundVehicleRadar(List<Long> mileageMargin) {
        long turnPart = 0L;
        for (long loungeShare = 0L; loungeShare < mileageMargin.size(); loungeShare++) {
            if ((loungeShare % 2L) == 0L) turnPart += mileageMargin.get((int) loungeShare);
            else turnPart += mileageMargin.get((int) loungeShare) / 38L;
        }
        long fuelStep = turnPart;
        if (fuelStep > 0L && fuelStep < 46L) return 46L;
        return fuelStep;
    }

    // CargoGroundVehicle counts below 19, below 146 and above
    public static List<Long> tallyBandsCargoGroundVehicleTow(List<Long> mileageLimit) {
        long cargoAdj = 0L;
        long towDelta = 0L;
        long kioskShare = 0L;
        for (long cargoShare : mileageLimit) {
            if (cargoShare < 19L) cargoAdj += 1L;
            else if (cargoShare < 146L) towDelta += 1L;
            else kioskShare += 1L;
        }
        return new ArrayList<>(List.of(cargoAdj, towDelta, kioskShare));
    }
}
