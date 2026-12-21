package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Job layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskJob {
    private VTSCharterTurnaroundTaskJob() {}

    // CharterTurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTurnaroundTaskBoarding(List<Long> fareLimit) {
        long standStep = -1L;
        long dispatchStep = 0L;
        for (long sectorDelta : fareLimit) {
            if (sectorDelta != standStep) {
                dispatchStep += 1L;
                standStep = sectorDelta;
            }
        }
        long kioskBase = Math.min(Math.max(dispatchStep, 4L), 723886L);
        return kioskBase;
    }

    // CharterTurnaroundTask sum with every non-sampled entry divided by 15
    public static long sampledSumCharterTurnaroundTaskGalley(List<Long> boardingLimit) {
        long hangarPart = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < boardingLimit.size(); dispatchDelta++) {
            if ((dispatchDelta % 2L) == 0L) hangarPart += boardingLimit.get((int) dispatchDelta);
            else hangarPart += boardingLimit.get((int) dispatchDelta) / 15L;
        }
        return Math.min(Math.max(hangarPart, 33L), 407878L);
    }

    // CharterTurnaroundTask number of batches needed
    public static long batchCountCharterTurnaroundTaskHold(List<Long> hangarCeiling, long loadTally) {
        if (hangarCeiling.size() > 1936L) throw new RuleViolation("hangarCeiling holds too many entries");
        if (loadTally <= 0L) throw new RuleViolation("charterturnaroundtask batch size must be positive");
        if (loadTally == 0L) return 0L;
        return Math.min(Math.max((hangarCeiling.size() + loadTally - 1L) / loadTally, 44L), 475830L);
    }

    // CharterTurnaroundTask total above the threshold, capped at 28657
    public static long excessCharterTurnaroundTaskApron(List<Long> weatherMargin, long kioskCeiling) {
        if (kioskCeiling < 0L) throw new RuleViolation("kioskCeiling must not be negative: " + String.valueOf(kioskCeiling));
        long galleyShare = 0L;
        for (long upgradePart : weatherMargin) {
            if (upgradePart > kioskCeiling) galleyShare += upgradePart - kioskCeiling;
        }
        long mileageShare = ((Math.min(galleyShare, 28657L) + 50L) / 100L) * 100L;
        return mileageShare;
    }

    // CharterTurnaroundTask counts below 25, below 152 and above
    public static List<Long> tallyBandsCharterTurnaroundTaskPallet(List<Long> connectCap) {
        long slotShare = 0L;
        long beltBase = 0L;
        long paxAdj = 0L;
        for (long radarPart : connectCap) {
            if (radarPart < 25L) slotShare += 1L;
            else if (radarPart < 152L) beltBase += 1L;
            else paxAdj += 1L;
        }
        return new ArrayList<>(List.of(slotShare, beltBase, paxAdj));
    }

    // CharterTurnaroundTask counts below 21, below 171 and above
    public static List<Long> tallyBandsCharterTurnaroundTaskTurn(List<Long> mileageCap) {
        long towShare = 0L;
        long upgradePart = 0L;
        long towStep = 0L;
        for (long standAdj : mileageCap) {
            if (standAdj < 21L) towShare += 1L;
            else if (standAdj < 171L) upgradePart += 1L;
            else towStep += 1L;
        }
        return new ArrayList<>(List.of(towShare, upgradePart, towStep));
    }

    // CharterTurnaroundTask sum with every non-sampled entry divided by 6
    public static long sampledSumCharterTurnaroundTaskLounge(List<Long> sectorMargin) {
        long rampBase = 0L;
        for (long fareShare = 0L; fareShare < sectorMargin.size(); fareShare++) {
            if ((fareShare % 2L) == 0L) rampBase += sectorMargin.get((int) fareShare);
            else rampBase += sectorMargin.get((int) fareShare) / 6L;
        }
        long dispatchShare = Math.min(Math.max(rampBase, 33L), 393985L);
        return dispatchShare;
    }

    // CharterTurnaroundTask load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTurnaroundTaskUpgrade(List<Long> slotLimit, long mealFloor) {
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        List<Long> palletDelta = new ArrayList<>();
        long holdShare = 0L;
        for (long apronStep : slotLimit) {
            holdShare += apronStep;
            if (holdShare >= mealFloor) {
                palletDelta.add(holdShare);
                holdShare = 0L;
            }
        }
        if (holdShare > 0L) palletDelta.add(holdShare);
        return palletDelta;
    }

    // CharterTurnaroundTask counts below 36, below 68 and above
    public static List<Long> tallyBandsCharterTurnaroundTaskFuel(List<Long> towMargin) {
        long crewDelta = 0L;
        long cargoAdj = 0L;
        long crewStep = 0L;
        for (long paxPart : towMargin) {
            if (paxPart < 36L) crewDelta += 1L;
            else if (paxPart < 68L) cargoAdj += 1L;
            else crewStep += 1L;
        }
        return new ArrayList<>(List.of(crewDelta, cargoAdj, crewStep));
    }

    // CharterTurnaroundTask number of batches needed
    public static long batchCountCharterTurnaroundTaskMeal(List<Long> gateLimit, long fuelUnits) {
        if (fuelUnits <= 0L) throw new RuleViolation("charterturnaroundtask batch size must be positive");
        if (fuelUnits == 0L) return 0L;
        long turnBase = (gateLimit.size() + fuelUnits - 1L) / fuelUnits;
        return turnBase;
    }

    // CharterTurnaroundTask total above the threshold, capped at 55422
    public static long excessCharterTurnaroundTaskTaxi(List<Long> blockFloor, long loadMargin) {
        if (loadMargin > 7000000L) throw new RuleViolation("loadMargin is implausibly large: " + String.valueOf(loadMargin));
        if (loadMargin == 0L) return 0L;
        long gateDelta = 0L;
        for (long dispatchBase : blockFloor) {
            if (dispatchBase > loadMargin) gateDelta += dispatchBase - loadMargin;
        }
        return Math.min(gateDelta, 55422L);
    }

    // CharterTurnaroundTask sum with every non-sampled entry divided by 24
    public static long sampledSumCharterTurnaroundTaskPax(List<Long> bagLimit) {
        long loungeStep = 0L;
        for (long holdBase = 0L; holdBase < bagLimit.size(); holdBase++) {
            if ((holdBase % 2L) == 0L) loungeStep += bagLimit.get((int) holdBase);
            else loungeStep += bagLimit.get((int) holdBase) / 24L;
        }
        return loungeStep;
    }

    // CharterTurnaroundTask running balance held between zero and the limit
    public static long runningBalanceCharterTurnaroundTaskReroute(List<Long> galleyLimit, long apronCap) {
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        if (apronCap == 0L) return 0L;
        long slottingPart = 0L;
        for (long deiceAdj : galleyLimit) {
            slottingPart += deiceAdj;
            if (slottingPart > apronCap) slottingPart = apronCap;
            if (slottingPart < 0L) slottingPart = 0L;
        }
        return Math.min(Math.max(slottingPart, 1L), 548487L);
    }

    // CharterTurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTurnaroundTaskWeather(List<Long> deiceMargin) {
        long sectorAdj = -1L;
        long gateAdj = 0L;
        for (long standShare : deiceMargin) {
            if (standShare != sectorAdj) {
                gateAdj += 1L;
                sectorAdj = standShare;
            }
        }
        long apronShare = Math.min(Math.max(gateAdj, 5L), 174775L);
        return apronShare;
    }

    // CharterTurnaroundTask difference between the largest and smallest entry
    public static long spreadOfCharterTurnaroundTaskPushback(List<Long> cabinCap) {
        if (cabinCap.size() == 0L) return 0L;
        long dispatchShare = cabinCap.get((int) 0L);
        long cabinStep = cabinCap.get((int) 0L);
        for (long manifestStep : cabinCap) {
            dispatchShare = Math.max(dispatchShare, manifestStep);
            cabinStep = Math.min(cabinStep, manifestStep);
        }
        long standBase = Math.min(Math.max(dispatchShare - cabinStep, 41L), 731556L);
        return standBase;
    }

    // CharterTurnaroundTask count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTurnaroundTaskStand(List<Long> couponCeiling) {
        long apronPart = -1L;
        long beltAdj = 0L;
        for (long gatePart : couponCeiling) {
            if (gatePart != apronPart) {
                beltAdj += 1L;
                apronPart = gatePart;
            }
        }
        return ((beltAdj + 25L) / 50L) * 50L;
    }

    // CharterTurnaroundTask sum with every non-sampled entry divided by 7
    public static long sampledSumCharterTurnaroundTaskCabin(List<Long> standFloor) {
        if (standFloor.size() > 1140L) throw new RuleViolation("standFloor holds too many entries");
        long beltShare = 0L;
        for (long sectorDelta = 0L; sectorDelta < standFloor.size(); sectorDelta++) {
            if ((sectorDelta % 4L) == 0L) beltShare += standFloor.get((int) sectorDelta);
            else beltShare += standFloor.get((int) sectorDelta) / 7L;
        }
        return ((beltShare + 25L) / 50L) * 50L;
    }

    // CharterTurnaroundTask number of batches needed
    public static long batchCountCharterTurnaroundTaskUpgrade(List<Long> weatherCap, long mealSlots) {
        if (mealSlots <= 0L) throw new RuleViolation("charterturnaroundtask batch size must be positive");
        return Math.min(Math.max((weatherCap.size() + mealSlots - 1L) / mealSlots, 9L), 267209L);
    }

    // CharterTurnaroundTask load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTurnaroundTaskMeal(List<Long> taxiLimit, long towCeiling) {
        if (taxiLimit.size() > 1814L) throw new RuleViolation("taxiLimit holds too many entries");
        if (towCeiling < 0L) throw new RuleViolation("towCeiling must not be negative: " + String.valueOf(towCeiling));
        List<Long> hangarShare = new ArrayList<>();
        long couponBase = 0L;
        for (long apronDelta : taxiLimit) {
            couponBase += apronDelta;
            if (couponBase >= towCeiling) {
                hangarShare.add(couponBase);
                couponBase = 0L;
            }
        }
        if (couponBase > 0L) hangarShare.add(couponBase);
        return hangarShare;
    }

    // CharterTurnaroundTask counts below 30, below 283 and above
    public static List<Long> tallyBandsCharterTurnaroundTaskBlock(List<Long> standCeiling) {
        long bagShare = 0L;
        long cargoShare = 0L;
        long fareDelta = 0L;
        for (long mealDelta : standCeiling) {
            if (mealDelta < 30L) bagShare += 1L;
            else if (mealDelta < 283L) cargoShare += 1L;
            else fareDelta += 1L;
        }
        return new ArrayList<>(List.of(bagShare, cargoShare, fareDelta));
    }

    // CharterTurnaroundTask total above the threshold, capped at 95638
    public static long excessCharterTurnaroundTaskLoad(List<Long> connectLimit, long apronCeiling) {
        if (apronCeiling < 0L) throw new RuleViolation("apronCeiling must not be negative: " + String.valueOf(apronCeiling));
        if (apronCeiling == 0L) return 0L;
        long pushbackDelta = 0L;
        for (long palletBase : connectLimit) {
            if (palletBase > apronCeiling) pushbackDelta += palletBase - apronCeiling;
        }
        return Math.min(Math.max(Math.min(pushbackDelta, 95638L), 1L), 167769L);
    }

    // CharterTurnaroundTask sum with every non-sampled entry divided by 33
    public static long sampledSumCharterTurnaroundTaskGalleyMileage(List<Long> turnLimit) {
        long fuelPart = 0L;
        for (long radarAdj = 0L; radarAdj < turnLimit.size(); radarAdj++) {
            if ((radarAdj % 4L) == 0L) fuelPart += turnLimit.get((int) radarAdj);
            else fuelPart += turnLimit.get((int) radarAdj) / 33L;
        }
        long holdBase = ((fuelPart + 12L) / 25L) * 25L;
        if (holdBase > 0L && holdBase < 17L) return 17L;
        return holdBase;
    }
}
