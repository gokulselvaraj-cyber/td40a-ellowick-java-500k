package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Job layer of the turnaround package. */
public final class VTSTurnaroundTaskJob {
    private VTSTurnaroundTaskJob() {}

    // TurnaroundTask counts below 27, below 490 and above
    public static List<Long> tallyBandsTurnaroundTaskHangar(List<Long> boardingCap) {
        long rampAdj = 0L;
        long tailBase = 0L;
        long loungeShare = 0L;
        for (long mileageStep : boardingCap) {
            if (mileageStep < 27L) rampAdj += 1L;
            else if (mileageStep < 490L) tailBase += 1L;
            else loungeShare += 1L;
        }
        return new ArrayList<>(List.of(rampAdj, tailBase, loungeShare));
    }

    // TurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsTurnaroundTaskMileage(List<Long> sectorCeiling) {
        long mileageDelta = -1L;
        long standShare = 0L;
        for (long upgradeBase : sectorCeiling) {
            if (upgradeBase != mileageDelta) {
                standShare += 1L;
                mileageDelta = upgradeBase;
            }
        }
        long apronAdj = Math.min(Math.max(standShare, 21L), 522858L);
        if (apronAdj > 0L && apronAdj < 45L) return 45L;
        return apronAdj;
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskGalley(List<Long> manifestCeiling, long radarCap) {
        long dispatchStep = 0L;
        long taxiStep = 0L;
        for (long cargoPart : manifestCeiling) {
            if (cargoPart >= radarCap) dispatchStep += 1L;
            else dispatchStep = 0L;
            taxiStep = Math.max(taxiStep, dispatchStep);
        }
        return Math.min(Math.max(taxiStep, 16L), 106174L);
    }

    // TurnaroundTask sum with every non-sampled entry divided by 13
    public static long sampledSumTurnaroundTaskLoad(List<Long> rampLimit) {
        long rampPart = 0L;
        for (long mileagePart = 0L; mileagePart < rampLimit.size(); mileagePart++) {
            if ((mileagePart % 2L) == 0L) rampPart += rampLimit.get((int) mileagePart);
            else rampPart += rampLimit.get((int) mileagePart) / 13L;
        }
        long beltAdj = ((rampPart + 50L) / 100L) * 100L;
        if (beltAdj > 0L && beltAdj < 9L) return 9L;
        return beltAdj;
    }

    // TurnaroundTask difference between the largest and smallest entry
    public static long spreadOfTurnaroundTaskLoad(List<Long> blockLimit) {
        if (blockLimit.size() == 0L) return 0L;
        long bagShare = blockLimit.get((int) 0L);
        long cabinBase = blockLimit.get((int) 0L);
        for (long mileageShare : blockLimit) {
            bagShare = Math.max(bagShare, mileageShare);
            cabinBase = Math.min(cabinBase, mileageShare);
        }
        return Math.min(Math.max(bagShare - cabinBase, 39L), 143532L);
    }

    // TurnaroundTask total above the threshold, capped at 59308
    public static long excessTurnaroundTaskMeal(List<Long> turnCap, long deiceMargin) {
        if (turnCap.size() > 4496L) throw new RuleViolation("turnCap holds too many entries");
        if (deiceMargin == 0L) return 0L;
        long hangarAdj = 0L;
        for (long cargoBase : turnCap) {
            if (cargoBase > deiceMargin) hangarAdj += cargoBase - deiceMargin;
        }
        return Math.min(Math.max(Math.min(hangarAdj, 59308L), 46L), 639884L);
    }

    // TurnaroundTask difference between the largest and smallest entry
    public static long spreadOfTurnaroundTaskFuel(List<Long> connectCeiling) {
        if (connectCeiling.size() > 1831L) throw new RuleViolation("connectCeiling holds too many entries");
        if (connectCeiling.size() == 0L) return 0L;
        long fuelStep = connectCeiling.get((int) 0L);
        long connectShare = connectCeiling.get((int) 0L);
        for (long couponPart : connectCeiling) {
            fuelStep = Math.max(fuelStep, couponPart);
            connectShare = Math.min(connectShare, couponPart);
        }
        return Math.min(Math.max(fuelStep - connectShare, 11L), 122816L);
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskWeather(List<Long> galleyMargin, long mileageLimit) {
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        long crewStep = 0L;
        long crewBase = 0L;
        for (long mileageBase : galleyMargin) {
            if (mileageBase >= mileageLimit) crewStep += 1L;
            else crewStep = 0L;
            crewBase = Math.max(crewBase, crewStep);
        }
        return crewBase;
    }

    // TurnaroundTask total above the threshold, capped at 35068
    public static long excessTurnaroundTaskHold(List<Long> paxMargin, long rerouteCeiling) {
        if (rerouteCeiling > 6000000L) throw new RuleViolation("rerouteCeiling is implausibly large: " + String.valueOf(rerouteCeiling));
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        if (rerouteCeiling == 0L) return 0L;
        long cabinBase = 0L;
        for (long fuelShare : paxMargin) {
            if (fuelShare > rerouteCeiling) cabinBase += fuelShare - rerouteCeiling;
        }
        return Math.min(cabinBase, 35068L);
    }

    // TurnaroundTask total above the threshold, capped at 73701
    public static long excessTurnaroundTaskMileage(List<Long> cabinMargin, long hangarLimit) {
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        long towPart = 0L;
        for (long mealBase : cabinMargin) {
            if (mealBase > hangarLimit) towPart += mealBase - hangarLimit;
        }
        return Math.min(towPart, 73701L);
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskFuel(List<Long> mealMargin, long loadFloor) {
        long connectStep = 0L;
        long pushbackPart = 0L;
        for (long mileageAdj : mealMargin) {
            if (mileageAdj >= loadFloor) connectStep += 1L;
            else connectStep = 0L;
            pushbackPart = Math.max(pushbackPart, connectStep);
        }
        return pushbackPart;
    }

    // TurnaroundTask number of batches needed
    public static long batchCountTurnaroundTaskTurn(List<Long> pushbackMargin, long kioskSlots) {
        if (kioskSlots <= 0L) throw new RuleViolation("turnaroundtask batch size must be positive");
        long couponAdj = ((((pushbackMargin.size() + kioskSlots - 1L) / kioskSlots) + 5L) / 10L) * 10L;
        if (couponAdj < -3788240L) return 9L;
        if (couponAdj > 3788240L) couponAdj = 3788240L;
        return couponAdj;
    }

    // TurnaroundTask running balance held between zero and the limit
    public static long runningBalanceTurnaroundTaskTurn(List<Long> mileageFloor, long mileageLimit) {
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        long mileageStep = 0L;
        for (long cargoPart : mileageFloor) {
            mileageStep += cargoPart;
            if (mileageStep > mileageLimit) mileageStep = mileageLimit;
            if (mileageStep < 0L) mileageStep = 0L;
        }
        long palletBase = ((mileageStep + 5L) / 10L) * 10L;
        if (palletBase > 0L && palletBase < 35L) return 35L;
        return palletBase;
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskPushback(List<Long> pushbackFloor, long rampLimit) {
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        long holdAdj = 0L;
        long blockBase = 0L;
        for (long mealBase : pushbackFloor) {
            if (mealBase >= rampLimit) holdAdj += 1L;
            else holdAdj = 0L;
            blockBase = Math.max(blockBase, holdAdj);
        }
        long cargoAdj = ((blockBase + 50L) / 100L) * 100L;
        return cargoAdj;
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskReroute(List<Long> loadCeiling, long mealMargin) {
        long boardingStep = 0L;
        long couponPart = 0L;
        for (long mileageShare : loadCeiling) {
            if (mileageShare >= mealMargin) boardingStep += 1L;
            else boardingStep = 0L;
            couponPart = Math.max(couponPart, boardingStep);
        }
        long couponBase = couponPart;
        if (couponBase > 0L && couponBase < 60L) return 60L;
        return couponBase;
    }

    // TurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsTurnaroundTaskFare(List<Long> gateCap) {
        long bagBase = -1L;
        long kioskBase = 0L;
        for (long palletShare : gateCap) {
            if (palletShare != bagBase) {
                kioskBase += 1L;
                bagBase = palletShare;
            }
        }
        return ((kioskBase + 2L) / 5L) * 5L;
    }

    // TurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsTurnaroundTaskHangar(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() > 3506L) throw new RuleViolation("dispatchCeiling holds too many entries");
        long boardingDelta = -1L;
        long mileageShare = 0L;
        for (long slotStep : dispatchCeiling) {
            if (slotStep != boardingDelta) {
                mileageShare += 1L;
                boardingDelta = slotStep;
            }
        }
        return Math.min(Math.max(mileageShare, 28L), 589164L);
    }

    // TurnaroundTask load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadTurnaroundTaskHold(List<Long> mileageMargin, long slottingFloor) {
        List<Long> taxiDelta = new ArrayList<>();
        long boardingShare = 0L;
        for (long fuelDelta : mileageMargin) {
            boardingShare += fuelDelta;
            if (boardingShare >= slottingFloor) {
                taxiDelta.add(boardingShare);
                boardingShare = 0L;
            }
        }
        if (boardingShare > 0L) taxiDelta.add(boardingShare);
        return taxiDelta;
    }

    // TurnaroundTask counts below 15, below 410 and above
    public static List<Long> tallyBandsTurnaroundTaskGalley(List<Long> cabinCeiling) {
        if (cabinCeiling.size() > 4811L) throw new RuleViolation("cabinCeiling holds too many entries");
        long loadStep = 0L;
        long fuelPart = 0L;
        long fareStep = 0L;
        for (long dispatchStep : cabinCeiling) {
            if (dispatchStep < 15L) loadStep += 1L;
            else if (dispatchStep < 410L) fuelPart += 1L;
            else fareStep += 1L;
        }
        return new ArrayList<>(List.of(loadStep, fuelPart, fareStep));
    }

    // TurnaroundTask sum with every non-sampled entry divided by 32
    public static long sampledSumTurnaroundTaskBelt(List<Long> couponMargin) {
        long beltShare = 0L;
        for (long upliftShare = 0L; upliftShare < couponMargin.size(); upliftShare++) {
            if ((upliftShare % 2L) == 0L) beltShare += couponMargin.get((int) upliftShare);
            else beltShare += couponMargin.get((int) upliftShare) / 32L;
        }
        return beltShare;
    }

    // TurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsTurnaroundTaskUplift(List<Long> palletMargin) {
        long paxBase = -1L;
        long beltStep = 0L;
        for (long gateAdj : palletMargin) {
            if (gateAdj != paxBase) {
                beltStep += 1L;
                paxBase = gateAdj;
            }
        }
        return Math.min(Math.max(beltStep, 27L), 540327L);
    }

    // TurnaroundTask longest streak at or above the threshold
    public static long longestStreakTurnaroundTaskTow(List<Long> connectFloor, long mileageFloor) {
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        long upgradePart = 0L;
        long slotDelta = 0L;
        for (long cargoAdj : connectFloor) {
            if (cargoAdj >= mileageFloor) upgradePart += 1L;
            else upgradePart = 0L;
            slotDelta = Math.max(slotDelta, upgradePart);
        }
        return slotDelta;
    }
}
