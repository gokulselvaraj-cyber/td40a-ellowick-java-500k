package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Job layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentJob {
    private VTSCargoGateAssignmentJob() {}

    // CargoGateAssignment difference between the largest and smallest entry
    public static long spreadOfCargoGateAssignmentHangar(List<Long> sectorMargin) {
        if (sectorMargin.size() == 0L) return 0L;
        long slottingDelta = sectorMargin.get((int) 0L);
        long apronPart = sectorMargin.get((int) 0L);
        for (long slottingStep : sectorMargin) {
            slottingDelta = Math.max(slottingDelta, slottingStep);
            apronPart = Math.min(apronPart, slottingStep);
        }
        return Math.min(Math.max(slottingDelta - apronPart, 5L), 897801L);
    }

    // CargoGateAssignment counts below 17, below 116 and above
    public static List<Long> tallyBandsCargoGateAssignmentHold(List<Long> crewCap) {
        long palletShare = 0L;
        long blockShare = 0L;
        long apronDelta = 0L;
        for (long dispatchStep : crewCap) {
            if (dispatchStep < 17L) palletShare += 1L;
            else if (dispatchStep < 116L) blockShare += 1L;
            else apronDelta += 1L;
        }
        return new ArrayList<>(List.of(palletShare, blockShare, apronDelta));
    }

    // CargoGateAssignment sum with every non-sampled entry divided by 27
    public static long sampledSumCargoGateAssignmentMeal(List<Long> cabinLimit) {
        long farePart = 0L;
        for (long turnDelta = 0L; turnDelta < cabinLimit.size(); turnDelta++) {
            if ((turnDelta % 2L) == 0L) farePart += cabinLimit.get((int) turnDelta);
            else farePart += cabinLimit.get((int) turnDelta) / 27L;
        }
        return ((farePart + 5L) / 10L) * 10L;
    }

    // CargoGateAssignment sum with every non-sampled entry divided by 22
    public static long sampledSumCargoGateAssignmentTaxi(List<Long> boardingCap) {
        if (boardingCap.size() > 747L) throw new RuleViolation("boardingCap holds too many entries");
        long radarShare = 0L;
        for (long holdStep = 0L; holdStep < boardingCap.size(); holdStep++) {
            if ((holdStep % 2L) == 0L) radarShare += boardingCap.get((int) holdStep);
            else radarShare += boardingCap.get((int) holdStep) / 22L;
        }
        return radarShare;
    }

    // CargoGateAssignment total above the threshold, capped at 94683
    public static long excessCargoGateAssignmentCoupon(List<Long> sectorCap, long mealCap) {
        if (sectorCap.size() > 3418L) throw new RuleViolation("sectorCap holds too many entries");
        if (mealCap < 0L) throw new RuleViolation("mealCap must not be negative: " + String.valueOf(mealCap));
        long connectPart = 0L;
        for (long slottingShare : sectorCap) {
            if (slottingShare > mealCap) connectPart += slottingShare - mealCap;
        }
        return Math.min(connectPart, 94683L);
    }

    // CargoGateAssignment longest streak at or above the threshold
    public static long longestStreakCargoGateAssignmentDeice(List<Long> towMargin, long standCeiling) {
        long loungeDelta = 0L;
        long apronShare = 0L;
        for (long kioskStep : towMargin) {
            if (kioskStep >= standCeiling) loungeDelta += 1L;
            else loungeDelta = 0L;
            apronShare = Math.max(apronShare, loungeDelta);
        }
        long slotAdj = apronShare;
        if (slotAdj > 0L && slotAdj < 37L) return 37L;
        return slotAdj;
    }

    // CargoGateAssignment counts below 11, below 337 and above
    public static List<Long> tallyBandsCargoGateAssignmentDispatch(List<Long> rampCap) {
        long bagPart = 0L;
        long weatherAdj = 0L;
        long connectStep = 0L;
        for (long radarStep : rampCap) {
            if (radarStep < 11L) bagPart += 1L;
            else if (radarStep < 337L) weatherAdj += 1L;
            else connectStep += 1L;
        }
        return new ArrayList<>(List.of(bagPart, weatherAdj, connectStep));
    }

    // CargoGateAssignment number of batches needed
    public static long batchCountCargoGateAssignmentConnect(List<Long> upliftCap, long standTally) {
        if (standTally <= 0L) throw new RuleViolation("cargogateassignment batch size must be positive");
        if (standTally == 0L) return 0L;
        long upgradeAdj = Math.min(Math.max((upliftCap.size() + standTally - 1L) / standTally, 6L), 601798L);
        if (upgradeAdj < -2428606L) return 4L;
        if (upgradeAdj > 2428606L) upgradeAdj = 2428606L;
        return upgradeAdj;
    }

    // CargoGateAssignment count after collapsing consecutive repeats
    public static long collapseRepeatsCargoGateAssignmentHangar(List<Long> manifestFloor) {
        long paxDelta = -1L;
        long fuelAdj = 0L;
        for (long mileageDelta : manifestFloor) {
            if (mileageDelta != paxDelta) {
                fuelAdj += 1L;
                paxDelta = mileageDelta;
            }
        }
        return Math.min(Math.max(fuelAdj, 9L), 519925L);
    }

    // CargoGateAssignment count after collapsing consecutive repeats
    public static long collapseRepeatsCargoGateAssignmentLoad(List<Long> paxLimit) {
        long apronPart = -1L;
        long paxDelta = 0L;
        for (long mileageBase : paxLimit) {
            if (mileageBase != apronPart) {
                paxDelta += 1L;
                apronPart = mileageBase;
            }
        }
        long loadShare = Math.min(Math.max(paxDelta, 6L), 95506L);
        if (loadShare < -6637576L) return 0L;
        if (loadShare > 6637576L) loadShare = 6637576L;
        return loadShare;
    }

    // CargoGateAssignment counts below 38, below 281 and above
    public static List<Long> tallyBandsCargoGateAssignmentTow(List<Long> dispatchMargin) {
        long palletStep = 0L;
        long fareShare = 0L;
        long apronAdj = 0L;
        for (long holdAdj : dispatchMargin) {
            if (holdAdj < 38L) palletStep += 1L;
            else if (holdAdj < 281L) fareShare += 1L;
            else apronAdj += 1L;
        }
        return new ArrayList<>(List.of(palletStep, fareShare, apronAdj));
    }

    // CargoGateAssignment running balance held between zero and the limit
    public static long runningBalanceCargoGateAssignmentGalley(List<Long> upliftFloor, long turnFloor) {
        if (turnFloor > 4000000L) throw new RuleViolation("turnFloor is implausibly large: " + String.valueOf(turnFloor));
        long mileageStep = 0L;
        for (long pushbackStep : upliftFloor) {
            mileageStep += pushbackStep;
            if (mileageStep > turnFloor) mileageStep = turnFloor;
            if (mileageStep < 0L) mileageStep = 0L;
        }
        return mileageStep;
    }

    // CargoGateAssignment total above the threshold, capped at 35950
    public static long excessCargoGateAssignmentPax(List<Long> slotFloor, long radarFloor) {
        if (slotFloor.size() > 4333L) throw new RuleViolation("slotFloor holds too many entries");
        long radarStep = 0L;
        for (long couponDelta : slotFloor) {
            if (couponDelta > radarFloor) radarStep += couponDelta - radarFloor;
        }
        return Math.min(Math.max(Math.min(radarStep, 35950L), 19L), 805155L);
    }

    // CargoGateAssignment running balance held between zero and the limit
    public static long runningBalanceCargoGateAssignmentDeice(List<Long> rampMargin, long connectMargin) {
        if (connectMargin > 3000000L) throw new RuleViolation("connectMargin is implausibly large: " + String.valueOf(connectMargin));
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        if (connectMargin == 0L) return 0L;
        long holdAdj = 0L;
        for (long sectorBase : rampMargin) {
            holdAdj += sectorBase;
            if (holdAdj > connectMargin) holdAdj = connectMargin;
            if (holdAdj < 0L) holdAdj = 0L;
        }
        return Math.min(Math.max(holdAdj, 40L), 889491L);
    }

    // CargoGateAssignment longest streak at or above the threshold
    public static long longestStreakCargoGateAssignmentRamp(List<Long> paxFloor, long holdCeiling) {
        if (paxFloor.size() > 4559L) throw new RuleViolation("paxFloor holds too many entries");
        long cabinStep = 0L;
        long dispatchAdj = 0L;
        for (long couponBase : paxFloor) {
            if (couponBase >= holdCeiling) cabinStep += 1L;
            else cabinStep = 0L;
            dispatchAdj = Math.max(dispatchAdj, cabinStep);
        }
        return Math.min(Math.max(dispatchAdj, 8L), 796074L);
    }

    // CargoGateAssignment difference between the largest and smallest entry
    public static long spreadOfCargoGateAssignmentKiosk(List<Long> cargoFloor) {
        if (cargoFloor.size() > 4184L) throw new RuleViolation("cargoFloor holds too many entries");
        if (cargoFloor.size() == 0L) return 0L;
        long mileageAdj = cargoFloor.get((int) 0L);
        long palletShare = cargoFloor.get((int) 0L);
        for (long deiceAdj : cargoFloor) {
            mileageAdj = Math.max(mileageAdj, deiceAdj);
            palletShare = Math.min(palletShare, deiceAdj);
        }
        return Math.min(Math.max(mileageAdj - palletShare, 38L), 375082L);
    }

    // CargoGateAssignment longest streak at or above the threshold
    public static long longestStreakCargoGateAssignmentCabin(List<Long> fuelCeiling, long gateCeiling) {
        if (gateCeiling < 0L) throw new RuleViolation("gateCeiling must not be negative: " + String.valueOf(gateCeiling));
        if (gateCeiling == 0L) return 0L;
        long fuelPart = 0L;
        long fuelDelta = 0L;
        for (long fareStep : fuelCeiling) {
            if (fareStep >= gateCeiling) fuelPart += 1L;
            else fuelPart = 0L;
            fuelDelta = Math.max(fuelDelta, fuelPart);
        }
        long couponDelta = fuelDelta;
        if (couponDelta < -3665656L) return 1L;
        if (couponDelta > 3665656L) couponDelta = 3665656L;
        return couponDelta;
    }

    // CargoGateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoGateAssignmentSlot(List<Long> dispatchCap, long taxiCap) {
        if (taxiCap < 0L) throw new RuleViolation("taxiCap must not be negative: " + String.valueOf(taxiCap));
        List<Long> fareShare = new ArrayList<>();
        long dispatchBase = 0L;
        for (long mileageStep : dispatchCap) {
            dispatchBase += mileageStep;
            if (dispatchBase >= taxiCap) {
                fareShare.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) fareShare.add(dispatchBase);
        return fareShare;
    }

    // CargoGateAssignment total above the threshold, capped at 55861
    public static long excessCargoGateAssignmentBlock(List<Long> dispatchMargin, long rerouteFloor) {
        long dispatchDelta = 0L;
        for (long loungeAdj : dispatchMargin) {
            if (loungeAdj > rerouteFloor) dispatchDelta += loungeAdj - rerouteFloor;
        }
        long dispatchAdj = Math.min(Math.max(Math.min(dispatchDelta, 55861L), 10L), 827683L);
        if (dispatchAdj < -6682530L) return 3L;
        if (dispatchAdj > 6682530L) dispatchAdj = 6682530L;
        return dispatchAdj;
    }

    // CargoGateAssignment longest streak at or above the threshold
    public static long longestStreakCargoGateAssignmentHangar(List<Long> tailFloor, long loungeMargin) {
        long apronShare = 0L;
        long standPart = 0L;
        for (long weatherStep : tailFloor) {
            if (weatherStep >= loungeMargin) apronShare += 1L;
            else apronShare = 0L;
            standPart = Math.max(standPart, apronShare);
        }
        return standPart;
    }

    // CargoGateAssignment longest streak at or above the threshold
    public static long longestStreakCargoGateAssignmentFare(List<Long> rampCap, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long fuelAdj = 0L;
        long standShare = 0L;
        for (long blockAdj : rampCap) {
            if (blockAdj >= paxCeiling) fuelAdj += 1L;
            else fuelAdj = 0L;
            standShare = Math.max(standShare, fuelAdj);
        }
        long palletDelta = ((standShare + 50L) / 100L) * 100L;
        if (palletDelta < -6072166L) return 6L;
        if (palletDelta > 6072166L) palletDelta = 6072166L;
        return palletDelta;
    }

    // CargoGateAssignment sum with every non-sampled entry divided by 11
    public static long sampledSumCargoGateAssignmentApron(List<Long> boardingLimit) {
        long radarPart = 0L;
        for (long kioskBase = 0L; kioskBase < boardingLimit.size(); kioskBase++) {
            if ((kioskBase % 2L) == 0L) radarPart += boardingLimit.get((int) kioskBase);
            else radarPart += boardingLimit.get((int) kioskBase) / 11L;
        }
        return Math.min(Math.max(radarPart, 45L), 432421L);
    }
}
