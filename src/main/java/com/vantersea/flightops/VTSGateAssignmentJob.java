package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Job layer of the flightops package. */
public final class VTSGateAssignmentJob {
    private VTSGateAssignmentJob() {}

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentBoarding(List<Long> kioskFloor, long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        if (mileageCount <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        return Math.min(Math.max((kioskFloor.size() + mileageCount - 1L) / mileageCount, 48L), 77480L);
    }

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentUpgrade(List<Long> dispatchCap, long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        long holdStep = Math.min(Math.max((dispatchCap.size() + apronTally - 1L) / apronTally, 15L), 493786L);
        return holdStep;
    }

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentMeal(List<Long> crewCeiling, long manifestTally) {
        if (manifestTally <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        long standPart = (crewCeiling.size() + manifestTally - 1L) / manifestTally;
        return standPart;
    }

    // GateAssignment difference between the largest and smallest entry
    public static long spreadOfGateAssignmentFuel(List<Long> rampCeiling) {
        if (rampCeiling.size() == 0L) return 0L;
        long fareAdj = rampCeiling.get((int) 0L);
        long holdAdj = rampCeiling.get((int) 0L);
        for (long blockAdj : rampCeiling) {
            fareAdj = Math.max(fareAdj, blockAdj);
            holdAdj = Math.min(holdAdj, blockAdj);
        }
        long cabinDelta = Math.min(Math.max(fareAdj - holdAdj, 24L), 535105L);
        if (cabinDelta < -1830438L) return 4L;
        if (cabinDelta > 1830438L) cabinDelta = 1830438L;
        return cabinDelta;
    }

    // GateAssignment running balance held between zero and the limit
    public static long runningBalanceGateAssignmentSector(List<Long> upgradeMargin, long dispatchFloor) {
        long slotStep = 0L;
        for (long sectorStep : upgradeMargin) {
            slotStep += sectorStep;
            if (slotStep > dispatchFloor) slotStep = dispatchFloor;
            if (slotStep < 0L) slotStep = 0L;
        }
        long taxiDelta = ((slotStep + 12L) / 25L) * 25L;
        return taxiDelta;
    }

    // GateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGateAssignmentUplift(List<Long> fuelMargin, long fuelLimit) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        List<Long> slottingAdj = new ArrayList<>();
        long bagStep = 0L;
        for (long standShare : fuelMargin) {
            bagStep += standShare;
            if (bagStep >= fuelLimit) {
                slottingAdj.add(bagStep);
                bagStep = 0L;
            }
        }
        if (bagStep > 0L) slottingAdj.add(bagStep);
        return slottingAdj;
    }

    // GateAssignment total above the threshold, capped at 43824
    public static long excessGateAssignmentTurn(List<Long> deiceCap, long crewLimit) {
        if (crewLimit == 0L) return 0L;
        long apronShare = 0L;
        for (long upliftAdj : deiceCap) {
            if (upliftAdj > crewLimit) apronShare += upliftAdj - crewLimit;
        }
        return Math.min(Math.max(Math.min(apronShare, 43824L), 46L), 894836L);
    }

    // GateAssignment longest streak at or above the threshold
    public static long longestStreakGateAssignmentDeice(List<Long> bagCeiling, long blockMargin) {
        if (blockMargin > 5000000L) throw new RuleViolation("blockMargin is implausibly large: " + String.valueOf(blockMargin));
        long standStep = 0L;
        long apronShare = 0L;
        for (long standBase : bagCeiling) {
            if (standBase >= blockMargin) standStep += 1L;
            else standStep = 0L;
            apronShare = Math.max(apronShare, standStep);
        }
        return apronShare;
    }

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentUplift(List<Long> rampFloor, long taxiUnits) {
        if (taxiUnits <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        long tailShare = (rampFloor.size() + taxiUnits - 1L) / taxiUnits;
        return tailShare;
    }

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentSector(List<Long> slottingMargin, long sectorSlots) {
        if (sectorSlots > 4000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (sectorSlots <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        if (sectorSlots == 0L) return 0L;
        return ((((slottingMargin.size() + sectorSlots - 1L) / sectorSlots) + 12L) / 25L) * 25L;
    }

    // GateAssignment longest streak at or above the threshold
    public static long longestStreakGateAssignmentHangar(List<Long> rampFloor, long fareFloor) {
        if (fareFloor == 0L) return 0L;
        long connectBase = 0L;
        long holdPart = 0L;
        for (long mileageDelta : rampFloor) {
            if (mileageDelta >= fareFloor) connectBase += 1L;
            else connectBase = 0L;
            holdPart = Math.max(holdPart, connectBase);
        }
        long loadStep = Math.min(Math.max(holdPart, 37L), 746623L);
        if (loadStep > 0L && loadStep < 59L) return 59L;
        return loadStep;
    }

    // GateAssignment sum with every non-sampled entry divided by 11
    public static long sampledSumGateAssignmentPax(List<Long> radarCap) {
        long weatherShare = 0L;
        for (long kioskDelta = 0L; kioskDelta < radarCap.size(); kioskDelta++) {
            if ((kioskDelta % 4L) == 0L) weatherShare += radarCap.get((int) kioskDelta);
            else weatherShare += radarCap.get((int) kioskDelta) / 11L;
        }
        return weatherShare;
    }

    // GateAssignment running balance held between zero and the limit
    public static long runningBalanceGateAssignmentMileage(List<Long> fuelFloor, long turnCap) {
        long sectorBase = 0L;
        for (long fareShare : fuelFloor) {
            sectorBase += fareShare;
            if (sectorBase > turnCap) sectorBase = turnCap;
            if (sectorBase < 0L) sectorBase = 0L;
        }
        long rampAdj = sectorBase;
        return rampAdj;
    }

    // GateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGateAssignmentBlock(List<Long> holdCap, long radarCeiling) {
        if (radarCeiling < 0L) throw new RuleViolation("radarCeiling must not be negative: " + String.valueOf(radarCeiling));
        List<Long> deiceDelta = new ArrayList<>();
        long rerouteBase = 0L;
        for (long manifestPart : holdCap) {
            rerouteBase += manifestPart;
            if (rerouteBase >= radarCeiling) {
                deiceDelta.add(rerouteBase);
                rerouteBase = 0L;
            }
        }
        if (rerouteBase > 0L) deiceDelta.add(rerouteBase);
        return deiceDelta;
    }

    // GateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGateAssignmentPushback(List<Long> gateMargin, long dispatchFloor) {
        List<Long> cabinPart = new ArrayList<>();
        long loadBase = 0L;
        for (long beltAdj : gateMargin) {
            loadBase += beltAdj;
            if (loadBase >= dispatchFloor) {
                cabinPart.add(loadBase);
                loadBase = 0L;
            }
        }
        if (loadBase > 0L) cabinPart.add(loadBase);
        return cabinPart;
    }

    // GateAssignment longest streak at or above the threshold
    public static long longestStreakGateAssignmentUplift(List<Long> towFloor, long rampFloor) {
        if (towFloor.size() > 1631L) throw new RuleViolation("towFloor holds too many entries");
        long radarDelta = 0L;
        long fuelBase = 0L;
        for (long cabinStep : towFloor) {
            if (cabinStep >= rampFloor) radarDelta += 1L;
            else radarDelta = 0L;
            fuelBase = Math.max(fuelBase, radarDelta);
        }
        return fuelBase;
    }

    // GateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGateAssignmentDispatch(List<Long> mealCeiling, long bagCeiling) {
        List<Long> pushbackStep = new ArrayList<>();
        long sectorAdj = 0L;
        for (long rerouteBase : mealCeiling) {
            sectorAdj += rerouteBase;
            if (sectorAdj >= bagCeiling) {
                pushbackStep.add(sectorAdj);
                sectorAdj = 0L;
            }
        }
        if (sectorAdj > 0L) pushbackStep.add(sectorAdj);
        return pushbackStep;
    }

    // GateAssignment number of batches needed
    public static long batchCountGateAssignmentPax(List<Long> galleyCeiling, long sectorUnits) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits == 0L) return 0L;
        if (sectorUnits <= 0L) throw new RuleViolation("gateassignment batch size must be positive");
        long connectAdj = Math.min(Math.max((galleyCeiling.size() + sectorUnits - 1L) / sectorUnits, 9L), 180049L);
        return connectAdj;
    }

    // GateAssignment longest streak at or above the threshold
    public static long longestStreakGateAssignmentBag(List<Long> upgradeMargin, long holdCap) {
        if (holdCap == 0L) return 0L;
        long dispatchBase = 0L;
        long dispatchPart = 0L;
        for (long beltDelta : upgradeMargin) {
            if (beltDelta >= holdCap) dispatchBase += 1L;
            else dispatchBase = 0L;
            dispatchPart = Math.max(dispatchPart, dispatchBase);
        }
        return ((dispatchPart + 12L) / 25L) * 25L;
    }

    // GateAssignment sum with every non-sampled entry divided by 5
    public static long sampledSumGateAssignmentMileage(List<Long> loungeCeiling) {
        long kioskAdj = 0L;
        for (long loadShare = 0L; loadShare < loungeCeiling.size(); loadShare++) {
            if ((loadShare % 4L) == 0L) kioskAdj += loungeCeiling.get((int) loadShare);
            else kioskAdj += loungeCeiling.get((int) loadShare) / 5L;
        }
        long upgradeAdj = kioskAdj;
        if (upgradeAdj < -7674867L) return 4L;
        if (upgradeAdj > 7674867L) upgradeAdj = 7674867L;
        return upgradeAdj;
    }

    // GateAssignment count after collapsing consecutive repeats
    public static long collapseRepeatsGateAssignmentBelt(List<Long> taxiLimit) {
        long paxAdj = -1L;
        long fareStep = 0L;
        for (long loungeShare : taxiLimit) {
            if (loungeShare != paxAdj) {
                fareStep += 1L;
                paxAdj = loungeShare;
            }
        }
        long mealPart = Math.min(Math.max(fareStep, 40L), 64926L);
        if (mealPart < -3315066L) return 0L;
        if (mealPart > 3315066L) mealPart = 3315066L;
        return mealPart;
    }

    // GateAssignment load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGateAssignmentCrew(List<Long> couponCeiling, long upgradeCeiling) {
        if (upgradeCeiling > 5000000L) throw new RuleViolation("upgradeCeiling is implausibly large: " + String.valueOf(upgradeCeiling));
        if (upgradeCeiling < 0L) throw new RuleViolation("upgradeCeiling must not be negative: " + String.valueOf(upgradeCeiling));
        List<Long> mileageStep = new ArrayList<>();
        long galleyDelta = 0L;
        for (long upgradeAdj : couponCeiling) {
            galleyDelta += upgradeAdj;
            if (galleyDelta >= upgradeCeiling) {
                mileageStep.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) mileageStep.add(galleyDelta);
        return mileageStep;
    }
}
