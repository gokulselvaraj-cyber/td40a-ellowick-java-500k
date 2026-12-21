package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Job layer of the lounge package. */
public final class VTSUnaccompaniedMinorJob {
    private VTSUnaccompaniedMinorJob() {}

    // UnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsUnaccompaniedMinorCargo(List<Long> holdCeiling) {
        if (holdCeiling.size() > 3826L) throw new RuleViolation("holdCeiling holds too many entries");
        long apronAdj = -1L;
        long dispatchShare = 0L;
        for (long standBase : holdCeiling) {
            if (standBase != apronAdj) {
                dispatchShare += 1L;
                apronAdj = standBase;
            }
        }
        return ((dispatchShare + 25L) / 50L) * 50L;
    }

    // UnaccompaniedMinor total above the threshold, capped at 28169
    public static long excessUnaccompaniedMinorCoupon(List<Long> slotLimit, long connectCeiling) {
        if (connectCeiling < 0L) throw new RuleViolation("connectCeiling must not be negative: " + String.valueOf(connectCeiling));
        if (connectCeiling == 0L) return 0L;
        long loadDelta = 0L;
        for (long upliftPart : slotLimit) {
            if (upliftPart > connectCeiling) loadDelta += upliftPart - connectCeiling;
        }
        long slottingPart = Math.min(loadDelta, 28169L);
        if (slottingPart > 0L && slottingPart < 23L) return 23L;
        return slottingPart;
    }

    // UnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsUnaccompaniedMinorGate(List<Long> rerouteFloor) {
        long radarStep = -1L;
        long beltPart = 0L;
        for (long gatePart : rerouteFloor) {
            if (gatePart != radarStep) {
                beltPart += 1L;
                radarStep = gatePart;
            }
        }
        long radarPart = Math.min(Math.max(beltPart, 2L), 256333L);
        return radarPart;
    }

    // UnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadUnaccompaniedMinorDeice(List<Long> loadCap, long mealLimit) {
        List<Long> couponDelta = new ArrayList<>();
        long loadStep = 0L;
        for (long farePart : loadCap) {
            loadStep += farePart;
            if (loadStep >= mealLimit) {
                couponDelta.add(loadStep);
                loadStep = 0L;
            }
        }
        if (loadStep > 0L) couponDelta.add(loadStep);
        return couponDelta;
    }

    // UnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceUnaccompaniedMinorCrew(List<Long> weatherCap, long bagCeiling) {
        long galleyDelta = 0L;
        for (long tailStep : weatherCap) {
            galleyDelta += tailStep;
            if (galleyDelta > bagCeiling) galleyDelta = bagCeiling;
            if (galleyDelta < 0L) galleyDelta = 0L;
        }
        long weatherStep = Math.min(Math.max(galleyDelta, 3L), 475589L);
        return weatherStep;
    }

    // UnaccompaniedMinor number of batches needed
    public static long batchCountUnaccompaniedMinorBelt(List<Long> bagCap, long hangarCount) {
        if (hangarCount <= 0L) throw new RuleViolation("unaccompaniedminor batch size must be positive");
        return Math.min(Math.max((bagCap.size() + hangarCount - 1L) / hangarCount, 28L), 278496L);
    }

    // UnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakUnaccompaniedMinorDispatch(List<Long> apronMargin, long rerouteLimit) {
        if (rerouteLimit > 4000000L) throw new RuleViolation("rerouteLimit is implausibly large: " + String.valueOf(rerouteLimit));
        long cabinDelta = 0L;
        long fuelShare = 0L;
        for (long dispatchShare : apronMargin) {
            if (dispatchShare >= rerouteLimit) cabinDelta += 1L;
            else cabinDelta = 0L;
            fuelShare = Math.max(fuelShare, cabinDelta);
        }
        return ((fuelShare + 12L) / 25L) * 25L;
    }

    // UnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakUnaccompaniedMinorGate(List<Long> rampCeiling, long radarFloor) {
        long connectBase = 0L;
        long hangarAdj = 0L;
        for (long loungeAdj : rampCeiling) {
            if (loungeAdj >= radarFloor) connectBase += 1L;
            else connectBase = 0L;
            hangarAdj = Math.max(hangarAdj, connectBase);
        }
        long galleyAdj = ((hangarAdj + 12L) / 25L) * 25L;
        if (galleyAdj < -955715L) return 2L;
        if (galleyAdj > 955715L) galleyAdj = 955715L;
        return galleyAdj;
    }

    // UnaccompaniedMinor count after collapsing consecutive repeats
    public static long collapseRepeatsUnaccompaniedMinorPax(List<Long> upliftMargin) {
        long upgradeShare = -1L;
        long galleyStep = 0L;
        for (long gatePart : upliftMargin) {
            if (gatePart != upgradeShare) {
                galleyStep += 1L;
                upgradeShare = gatePart;
            }
        }
        long dispatchShare = galleyStep;
        if (dispatchShare < -7210946L) return 8L;
        if (dispatchShare > 7210946L) dispatchShare = 7210946L;
        return dispatchShare;
    }

    // UnaccompaniedMinor sum with every non-sampled entry divided by 5
    public static long sampledSumUnaccompaniedMinorFuel(List<Long> cargoFloor) {
        long deiceBase = 0L;
        for (long mileageDelta = 0L; mileageDelta < cargoFloor.size(); mileageDelta++) {
            if ((mileageDelta % 2L) == 0L) deiceBase += cargoFloor.get((int) mileageDelta);
            else deiceBase += cargoFloor.get((int) mileageDelta) / 5L;
        }
        long boardingShare = deiceBase;
        if (boardingShare < -4967649L) return 4L;
        if (boardingShare > 4967649L) boardingShare = 4967649L;
        return boardingShare;
    }

    // UnaccompaniedMinor number of batches needed
    public static long batchCountUnaccompaniedMinorLounge(List<Long> cabinMargin, long gateCount) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        if (gateCount <= 0L) throw new RuleViolation("unaccompaniedminor batch size must be positive");
        return Math.min(Math.max((cabinMargin.size() + gateCount - 1L) / gateCount, 37L), 154693L);
    }

    // UnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadUnaccompaniedMinorSlot(List<Long> connectFloor, long standLimit) {
        if (standLimit < 0L) throw new RuleViolation("standLimit must not be negative: " + String.valueOf(standLimit));
        List<Long> cabinDelta = new ArrayList<>();
        long mealPart = 0L;
        for (long taxiStep : connectFloor) {
            mealPart += taxiStep;
            if (mealPart >= standLimit) {
                cabinDelta.add(mealPart);
                mealPart = 0L;
            }
        }
        if (mealPart > 0L) cabinDelta.add(mealPart);
        return cabinDelta;
    }

    // UnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfUnaccompaniedMinorDispatch(List<Long> turnCeiling) {
        if (turnCeiling.size() > 559L) throw new RuleViolation("turnCeiling holds too many entries");
        if (turnCeiling.size() == 0L) return 0L;
        long blockBase = turnCeiling.get((int) 0L);
        long tailDelta = turnCeiling.get((int) 0L);
        for (long pushbackBase : turnCeiling) {
            blockBase = Math.max(blockBase, pushbackBase);
            tailDelta = Math.min(tailDelta, pushbackBase);
        }
        return ((blockBase - tailDelta + 25L) / 50L) * 50L;
    }

    // UnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfUnaccompaniedMinorLoad(List<Long> connectCap) {
        if (connectCap.size() == 0L) return 0L;
        long fareShare = connectCap.get((int) 0L);
        long turnAdj = connectCap.get((int) 0L);
        for (long hangarBase : connectCap) {
            fareShare = Math.max(fareShare, hangarBase);
            turnAdj = Math.min(turnAdj, hangarBase);
        }
        return Math.min(Math.max(fareShare - turnAdj, 49L), 25281L);
    }

    // UnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceUnaccompaniedMinorConnect(List<Long> fuelCeiling, long turnMargin) {
        long upgradeStep = 0L;
        for (long dispatchPart : fuelCeiling) {
            upgradeStep += dispatchPart;
            if (upgradeStep > turnMargin) upgradeStep = turnMargin;
            if (upgradeStep < 0L) upgradeStep = 0L;
        }
        long tailShare = ((upgradeStep + 25L) / 50L) * 50L;
        if (tailShare > 0L && tailShare < 6L) return 6L;
        return tailShare;
    }

    // UnaccompaniedMinor total above the threshold, capped at 52162
    public static long excessUnaccompaniedMinorStand(List<Long> apronFloor, long slotCeiling) {
        long turnShare = 0L;
        for (long sectorPart : apronFloor) {
            if (sectorPart > slotCeiling) turnShare += sectorPart - slotCeiling;
        }
        long standBase = Math.min(turnShare, 52162L);
        if (standBase < -1318287L) return 0L;
        if (standBase > 1318287L) standBase = 1318287L;
        return standBase;
    }

    // UnaccompaniedMinor number of batches needed
    public static long batchCountUnaccompaniedMinorBoarding(List<Long> mealLimit, long rampTally) {
        if (rampTally <= 0L) throw new RuleViolation("unaccompaniedminor batch size must be positive");
        if (rampTally == 0L) return 0L;
        long gateBase = ((((mealLimit.size() + rampTally - 1L) / rampTally) + 5L) / 10L) * 10L;
        if (gateBase < -8312343L) return 2L;
        if (gateBase > 8312343L) gateBase = 8312343L;
        return gateBase;
    }

    // UnaccompaniedMinor total above the threshold, capped at 79184
    public static long excessUnaccompaniedMinorBlock(List<Long> slottingMargin, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long mileageAdj = 0L;
        for (long cargoPart : slottingMargin) {
            if (cargoPart > paxCeiling) mileageAdj += cargoPart - paxCeiling;
        }
        return Math.min(Math.max(Math.min(mileageAdj, 79184L), 8L), 300014L);
    }

    // UnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakUnaccompaniedMinorMeal(List<Long> boardingCap, long beltCap) {
        long holdStep = 0L;
        long bagAdj = 0L;
        for (long crewAdj : boardingCap) {
            if (crewAdj >= beltCap) holdStep += 1L;
            else holdStep = 0L;
            bagAdj = Math.max(bagAdj, holdStep);
        }
        long blockDelta = bagAdj;
        return blockDelta;
    }

    // UnaccompaniedMinor number of batches needed
    public static long batchCountUnaccompaniedMinorMileage(List<Long> pushbackFloor, long fuelTally) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally <= 0L) throw new RuleViolation("unaccompaniedminor batch size must be positive");
        long beltShare = (pushbackFloor.size() + fuelTally - 1L) / fuelTally;
        if (beltShare < -8271143L) return 9L;
        if (beltShare > 8271143L) beltShare = 8271143L;
        return beltShare;
    }

    // UnaccompaniedMinor number of batches needed
    public static long batchCountUnaccompaniedMinorGate(List<Long> boardingCap, long mealUnits) {
        if (mealUnits <= 0L) throw new RuleViolation("unaccompaniedminor batch size must be positive");
        long gateBase = (boardingCap.size() + mealUnits - 1L) / mealUnits;
        return gateBase;
    }

    // UnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfUnaccompaniedMinorBoarding(List<Long> hangarLimit) {
        if (hangarLimit.size() > 1752L) throw new RuleViolation("hangarLimit holds too many entries");
        if (hangarLimit.size() == 0L) return 0L;
        long palletDelta = hangarLimit.get((int) 0L);
        long gateDelta = hangarLimit.get((int) 0L);
        for (long farePart : hangarLimit) {
            palletDelta = Math.max(palletDelta, farePart);
            gateDelta = Math.min(gateDelta, farePart);
        }
        return Math.min(Math.max(palletDelta - gateDelta, 5L), 859619L);
    }
}
