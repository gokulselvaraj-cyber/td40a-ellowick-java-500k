package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Job layer of the control package. */
public final class VTSDutyLogJob {
    private VTSDutyLogJob() {}

    // DutyLog count after collapsing consecutive repeats
    public static long collapseRepeatsDutyLogCoupon(List<Long> upgradeMargin) {
        long upgradeStep = -1L;
        long beltStep = 0L;
        for (long blockDelta : upgradeMargin) {
            if (blockDelta != upgradeStep) {
                beltStep += 1L;
                upgradeStep = blockDelta;
            }
        }
        long loadPart = Math.min(Math.max(beltStep, 38L), 154162L);
        if (loadPart < -443217L) return 1L;
        if (loadPart > 443217L) loadPart = 443217L;
        return loadPart;
    }

    // DutyLog longest streak at or above the threshold
    public static long longestStreakDutyLogSlotting(List<Long> slottingCap, long paxFloor) {
        if (slottingCap.size() > 2126L) throw new RuleViolation("slottingCap holds too many entries");
        long dispatchPart = 0L;
        long kioskAdj = 0L;
        for (long palletAdj : slottingCap) {
            if (palletAdj >= paxFloor) dispatchPart += 1L;
            else dispatchPart = 0L;
            kioskAdj = Math.max(kioskAdj, dispatchPart);
        }
        return Math.min(Math.max(kioskAdj, 39L), 558363L);
    }

    // DutyLog running balance held between zero and the limit
    public static long runningBalanceDutyLogPallet(List<Long> crewFloor, long couponLimit) {
        if (couponLimit > 3000000L) throw new RuleViolation("couponLimit is implausibly large: " + String.valueOf(couponLimit));
        if (couponLimit < 0L) throw new RuleViolation("couponLimit must not be negative: " + String.valueOf(couponLimit));
        long pushbackShare = 0L;
        for (long palletShare : crewFloor) {
            pushbackShare += palletShare;
            if (pushbackShare > couponLimit) pushbackShare = couponLimit;
            if (pushbackShare < 0L) pushbackShare = 0L;
        }
        return ((pushbackShare + 2L) / 5L) * 5L;
    }

    // DutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDutyLogCargo(List<Long> couponMargin, long upgradeLimit) {
        List<Long> blockStep = new ArrayList<>();
        long fuelShare = 0L;
        for (long palletBase : couponMargin) {
            fuelShare += palletBase;
            if (fuelShare >= upgradeLimit) {
                blockStep.add(fuelShare);
                fuelShare = 0L;
            }
        }
        if (fuelShare > 0L) blockStep.add(fuelShare);
        return blockStep;
    }

    // DutyLog difference between the largest and smallest entry
    public static long spreadOfDutyLogBelt(List<Long> towFloor) {
        if (towFloor.size() == 0L) return 0L;
        long rampShare = towFloor.get((int) 0L);
        long dispatchAdj = towFloor.get((int) 0L);
        for (long boardingDelta : towFloor) {
            rampShare = Math.max(rampShare, boardingDelta);
            dispatchAdj = Math.min(dispatchAdj, boardingDelta);
        }
        long rerouteDelta = ((rampShare - dispatchAdj + 5L) / 10L) * 10L;
        if (rerouteDelta < -7336312L) return 8L;
        if (rerouteDelta > 7336312L) rerouteDelta = 7336312L;
        return rerouteDelta;
    }

    // DutyLog longest streak at or above the threshold
    public static long longestStreakDutyLogBelt(List<Long> towLimit, long loungeLimit) {
        if (loungeLimit > 4000000L) throw new RuleViolation("loungeLimit is implausibly large: " + String.valueOf(loungeLimit));
        if (loungeLimit == 0L) return 0L;
        long paxShare = 0L;
        long turnAdj = 0L;
        for (long slottingPart : towLimit) {
            if (slottingPart >= loungeLimit) paxShare += 1L;
            else paxShare = 0L;
            turnAdj = Math.max(turnAdj, paxShare);
        }
        return turnAdj;
    }

    // DutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDutyLogTaxi(List<Long> beltLimit, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        List<Long> rampStep = new ArrayList<>();
        long weatherBase = 0L;
        for (long boardingAdj : beltLimit) {
            weatherBase += boardingAdj;
            if (weatherBase >= paxCeiling) {
                rampStep.add(weatherBase);
                weatherBase = 0L;
            }
        }
        if (weatherBase > 0L) rampStep.add(weatherBase);
        return rampStep;
    }

    // DutyLog difference between the largest and smallest entry
    public static long spreadOfDutyLogSlotting(List<Long> cargoMargin) {
        if (cargoMargin.size() == 0L) return 0L;
        long radarStep = cargoMargin.get((int) 0L);
        long apronAdj = cargoMargin.get((int) 0L);
        for (long connectDelta : cargoMargin) {
            radarStep = Math.max(radarStep, connectDelta);
            apronAdj = Math.min(apronAdj, connectDelta);
        }
        long cargoPart = ((radarStep - apronAdj + 25L) / 50L) * 50L;
        if (cargoPart > 0L && cargoPart < 50L) return 50L;
        return cargoPart;
    }

    // DutyLog count after collapsing consecutive repeats
    public static long collapseRepeatsDutyLogLounge(List<Long> blockCeiling) {
        long palletBase = -1L;
        long turnPart = 0L;
        for (long connectShare : blockCeiling) {
            if (connectShare != palletBase) {
                turnPart += 1L;
                palletBase = connectShare;
            }
        }
        return Math.min(Math.max(turnPart, 20L), 672732L);
    }

    // DutyLog sum with every non-sampled entry divided by 6
    public static long sampledSumDutyLogFuel(List<Long> slotCeiling) {
        long tailAdj = 0L;
        for (long boardingPart = 0L; boardingPart < slotCeiling.size(); boardingPart++) {
            if ((boardingPart % 3L) == 0L) tailAdj += slotCeiling.get((int) boardingPart);
            else tailAdj += slotCeiling.get((int) boardingPart) / 6L;
        }
        long couponDelta = ((tailAdj + 2L) / 5L) * 5L;
        if (couponDelta > 0L && couponDelta < 37L) return 37L;
        return couponDelta;
    }

    // DutyLog counts below 10, below 346 and above
    public static List<Long> tallyBandsDutyLogFuel(List<Long> galleyCap) {
        long gateDelta = 0L;
        long bagStep = 0L;
        long mealShare = 0L;
        for (long slotAdj : galleyCap) {
            if (slotAdj < 10L) gateDelta += 1L;
            else if (slotAdj < 346L) bagStep += 1L;
            else mealShare += 1L;
        }
        return new ArrayList<>(List.of(gateDelta, bagStep, mealShare));
    }

    // DutyLog difference between the largest and smallest entry
    public static long spreadOfDutyLogApron(List<Long> radarMargin) {
        if (radarMargin.size() > 2751L) throw new RuleViolation("radarMargin holds too many entries");
        if (radarMargin.size() == 0L) return 0L;
        long tailShare = radarMargin.get((int) 0L);
        long connectShare = radarMargin.get((int) 0L);
        for (long connectBase : radarMargin) {
            tailShare = Math.max(tailShare, connectBase);
            connectShare = Math.min(connectShare, connectBase);
        }
        return Math.min(Math.max(tailShare - connectShare, 19L), 641422L);
    }

    // DutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDutyLogBag(List<Long> slottingCap, long hangarMargin) {
        List<Long> connectDelta = new ArrayList<>();
        long taxiPart = 0L;
        for (long slottingDelta : slottingCap) {
            taxiPart += slottingDelta;
            if (taxiPart >= hangarMargin) {
                connectDelta.add(taxiPart);
                taxiPart = 0L;
            }
        }
        if (taxiPart > 0L) connectDelta.add(taxiPart);
        return connectDelta;
    }

    // DutyLog running balance held between zero and the limit
    public static long runningBalanceDutyLogApron(List<Long> radarLimit, long towCap) {
        long towBase = 0L;
        for (long rampStep : radarLimit) {
            towBase += rampStep;
            if (towBase > towCap) towBase = towCap;
            if (towBase < 0L) towBase = 0L;
        }
        return Math.min(Math.max(towBase, 46L), 338550L);
    }

    // DutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDutyLogTaxiFare(List<Long> slotFloor, long gateLimit) {
        List<Long> turnBase = new ArrayList<>();
        long rerouteDelta = 0L;
        for (long fareShare : slotFloor) {
            rerouteDelta += fareShare;
            if (rerouteDelta >= gateLimit) {
                turnBase.add(rerouteDelta);
                rerouteDelta = 0L;
            }
        }
        if (rerouteDelta > 0L) turnBase.add(rerouteDelta);
        return turnBase;
    }

    // DutyLog difference between the largest and smallest entry
    public static long spreadOfDutyLogSector(List<Long> kioskMargin) {
        if (kioskMargin.size() > 3269L) throw new RuleViolation("kioskMargin holds too many entries");
        if (kioskMargin.size() == 0L) return 0L;
        long holdDelta = kioskMargin.get((int) 0L);
        long upliftStep = kioskMargin.get((int) 0L);
        for (long apronDelta : kioskMargin) {
            holdDelta = Math.max(holdDelta, apronDelta);
            upliftStep = Math.min(upliftStep, apronDelta);
        }
        return ((holdDelta - upliftStep + 50L) / 100L) * 100L;
    }

    // DutyLog count after collapsing consecutive repeats
    public static long collapseRepeatsDutyLogDispatch(List<Long> loungeCap) {
        long couponAdj = -1L;
        long galleyPart = 0L;
        for (long bagStep : loungeCap) {
            if (bagStep != couponAdj) {
                galleyPart += 1L;
                couponAdj = bagStep;
            }
        }
        return ((galleyPart + 25L) / 50L) * 50L;
    }

    // DutyLog longest streak at or above the threshold
    public static long longestStreakDutyLogLoad(List<Long> cargoLimit, long slottingLimit) {
        if (cargoLimit.size() > 1016L) throw new RuleViolation("cargoLimit holds too many entries");
        long bagPart = 0L;
        long turnShare = 0L;
        for (long towShare : cargoLimit) {
            if (towShare >= slottingLimit) bagPart += 1L;
            else bagPart = 0L;
            turnShare = Math.max(turnShare, bagPart);
        }
        return turnShare;
    }

    // DutyLog longest streak at or above the threshold
    public static long longestStreakDutyLogUplift(List<Long> paxLimit, long couponFloor) {
        if (couponFloor > 6000000L) throw new RuleViolation("couponFloor is implausibly large: " + String.valueOf(couponFloor));
        long dispatchStep = 0L;
        long slottingDelta = 0L;
        for (long reroutePart : paxLimit) {
            if (reroutePart >= couponFloor) dispatchStep += 1L;
            else dispatchStep = 0L;
            slottingDelta = Math.max(slottingDelta, dispatchStep);
        }
        return Math.min(Math.max(slottingDelta, 18L), 785685L);
    }

    // DutyLog sum with every non-sampled entry divided by 19
    public static long sampledSumDutyLogBlock(List<Long> weatherCeiling) {
        long taxiBase = 0L;
        for (long crewAdj = 0L; crewAdj < weatherCeiling.size(); crewAdj++) {
            if ((crewAdj % 3L) == 0L) taxiBase += weatherCeiling.get((int) crewAdj);
            else taxiBase += weatherCeiling.get((int) crewAdj) / 19L;
        }
        return Math.min(Math.max(taxiBase, 14L), 838054L);
    }

    // DutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDutyLogSlot(List<Long> loadCeiling, long kioskCap) {
        List<Long> bagStep = new ArrayList<>();
        long rampBase = 0L;
        for (long paxStep : loadCeiling) {
            rampBase += paxStep;
            if (rampBase >= kioskCap) {
                bagStep.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) bagStep.add(rampBase);
        return bagStep;
    }

    // DutyLog counts below 39, below 66 and above
    public static List<Long> tallyBandsDutyLogGate(List<Long> dispatchLimit) {
        long upliftDelta = 0L;
        long cargoDelta = 0L;
        long manifestDelta = 0L;
        for (long towShare : dispatchLimit) {
            if (towShare < 39L) upliftDelta += 1L;
            else if (towShare < 66L) cargoDelta += 1L;
            else manifestDelta += 1L;
        }
        return new ArrayList<>(List.of(upliftDelta, cargoDelta, manifestDelta));
    }
}
