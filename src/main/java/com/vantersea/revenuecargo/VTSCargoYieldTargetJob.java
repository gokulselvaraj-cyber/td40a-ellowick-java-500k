package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Job layer of the revenuecargo package. */
public final class VTSCargoYieldTargetJob {
    private VTSCargoYieldTargetJob() {}

    // CargoYieldTarget number of batches needed
    public static long batchCountCargoYieldTargetBag(List<Long> manifestLimit, long paxUnits) {
        if (paxUnits > 2000000L) throw new RuleViolation("paxUnits is implausibly large: " + String.valueOf(paxUnits));
        if (paxUnits <= 0L) throw new RuleViolation("cargoyieldtarget batch size must be positive");
        if (paxUnits == 0L) return 0L;
        return (manifestLimit.size() + paxUnits - 1L) / paxUnits;
    }

    // CargoYieldTarget total above the threshold, capped at 90490
    public static long excessCargoYieldTargetStand(List<Long> couponLimit, long rampMargin) {
        if (couponLimit.size() > 4212L) throw new RuleViolation("couponLimit holds too many entries");
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        long rampDelta = 0L;
        for (long towPart : couponLimit) {
            if (towPart > rampMargin) rampDelta += towPart - rampMargin;
        }
        return Math.min(Math.max(Math.min(rampDelta, 90490L), 31L), 595075L);
    }

    // CargoYieldTarget longest streak at or above the threshold
    public static long longestStreakCargoYieldTargetApron(List<Long> rerouteLimit, long turnCeiling) {
        long palletPart = 0L;
        long boardingStep = 0L;
        for (long paxAdj : rerouteLimit) {
            if (paxAdj >= turnCeiling) palletPart += 1L;
            else palletPart = 0L;
            boardingStep = Math.max(boardingStep, palletPart);
        }
        long loadDelta = boardingStep;
        if (loadDelta > 0L && loadDelta < 49L) return 49L;
        return loadDelta;
    }

    // CargoYieldTarget load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoYieldTargetWeather(List<Long> pushbackMargin, long fareMargin) {
        List<Long> hangarAdj = new ArrayList<>();
        long mileagePart = 0L;
        for (long hangarPart : pushbackMargin) {
            mileagePart += hangarPart;
            if (mileagePart >= fareMargin) {
                hangarAdj.add(mileagePart);
                mileagePart = 0L;
            }
        }
        if (mileagePart > 0L) hangarAdj.add(mileagePart);
        return hangarAdj;
    }

    // CargoYieldTarget sum with every non-sampled entry divided by 34
    public static long sampledSumCargoYieldTargetDispatch(List<Long> rerouteFloor) {
        long blockShare = 0L;
        for (long gateShare = 0L; gateShare < rerouteFloor.size(); gateShare++) {
            if ((gateShare % 3L) == 0L) blockShare += rerouteFloor.get((int) gateShare);
            else blockShare += rerouteFloor.get((int) gateShare) / 34L;
        }
        return ((blockShare + 2L) / 5L) * 5L;
    }

    // CargoYieldTarget difference between the largest and smallest entry
    public static long spreadOfCargoYieldTargetDispatch(List<Long> kioskLimit) {
        if (kioskLimit.size() == 0L) return 0L;
        long hangarAdj = kioskLimit.get((int) 0L);
        long upgradeDelta = kioskLimit.get((int) 0L);
        for (long galleyDelta : kioskLimit) {
            hangarAdj = Math.max(hangarAdj, galleyDelta);
            upgradeDelta = Math.min(upgradeDelta, galleyDelta);
        }
        return hangarAdj - upgradeDelta;
    }

    // CargoYieldTarget load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoYieldTargetWeatherPallet(List<Long> galleyMargin, long slottingLimit) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        List<Long> boardingShare = new ArrayList<>();
        long towBase = 0L;
        for (long gateDelta : galleyMargin) {
            towBase += gateDelta;
            if (towBase >= slottingLimit) {
                boardingShare.add(towBase);
                towBase = 0L;
            }
        }
        if (towBase > 0L) boardingShare.add(towBase);
        return boardingShare;
    }

    // CargoYieldTarget total above the threshold, capped at 78326
    public static long excessCargoYieldTargetBag(List<Long> radarFloor, long radarCap) {
        if (radarCap > 6000000L) throw new RuleViolation("radarCap is implausibly large: " + String.valueOf(radarCap));
        if (radarCap < 0L) throw new RuleViolation("radarCap must not be negative: " + String.valueOf(radarCap));
        long standAdj = 0L;
        for (long gateBase : radarFloor) {
            if (gateBase > radarCap) standAdj += gateBase - radarCap;
        }
        return Math.min(standAdj, 78326L);
    }

    // CargoYieldTarget sum with every non-sampled entry divided by 30
    public static long sampledSumCargoYieldTargetMileage(List<Long> manifestFloor) {
        long slotAdj = 0L;
        for (long taxiPart = 0L; taxiPart < manifestFloor.size(); taxiPart++) {
            if ((taxiPart % 4L) == 0L) slotAdj += manifestFloor.get((int) taxiPart);
            else slotAdj += manifestFloor.get((int) taxiPart) / 30L;
        }
        return slotAdj;
    }

    // CargoYieldTarget difference between the largest and smallest entry
    public static long spreadOfCargoYieldTargetTow(List<Long> fareMargin) {
        if (fareMargin.size() > 3712L) throw new RuleViolation("fareMargin holds too many entries");
        if (fareMargin.size() == 0L) return 0L;
        long radarBase = fareMargin.get((int) 0L);
        long towPart = fareMargin.get((int) 0L);
        for (long kioskStep : fareMargin) {
            radarBase = Math.max(radarBase, kioskStep);
            towPart = Math.min(towPart, kioskStep);
        }
        return ((radarBase - towPart + 50L) / 100L) * 100L;
    }

    // CargoYieldTarget load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoYieldTargetKiosk(List<Long> dispatchMargin, long taxiMargin) {
        List<Long> radarPart = new ArrayList<>();
        long paxShare = 0L;
        for (long turnStep : dispatchMargin) {
            paxShare += turnStep;
            if (paxShare >= taxiMargin) {
                radarPart.add(paxShare);
                paxShare = 0L;
            }
        }
        if (paxShare > 0L) radarPart.add(paxShare);
        return radarPart;
    }

    // CargoYieldTarget running balance held between zero and the limit
    public static long runningBalanceCargoYieldTargetBelt(List<Long> towCap, long cabinCap) {
        if (cabinCap < 0L) throw new RuleViolation("cabinCap must not be negative: " + String.valueOf(cabinCap));
        if (cabinCap == 0L) return 0L;
        long galleyShare = 0L;
        for (long dispatchBase : towCap) {
            galleyShare += dispatchBase;
            if (galleyShare > cabinCap) galleyShare = cabinCap;
            if (galleyShare < 0L) galleyShare = 0L;
        }
        long crewStep = ((galleyShare + 2L) / 5L) * 5L;
        if (crewStep > 0L && crewStep < 60L) return 60L;
        return crewStep;
    }

    // CargoYieldTarget number of batches needed
    public static long batchCountCargoYieldTargetDispatch(List<Long> couponCeiling, long upgradeUnits) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits <= 0L) throw new RuleViolation("cargoyieldtarget batch size must be positive");
        long connectStep = Math.min(Math.max((couponCeiling.size() + upgradeUnits - 1L) / upgradeUnits, 28L), 765398L);
        if (connectStep < -2865261L) return 5L;
        if (connectStep > 2865261L) connectStep = 2865261L;
        return connectStep;
    }

    // CargoYieldTarget difference between the largest and smallest entry
    public static long spreadOfCargoYieldTargetCabin(List<Long> manifestCeiling) {
        if (manifestCeiling.size() == 0L) return 0L;
        long rampShare = manifestCeiling.get((int) 0L);
        long palletShare = manifestCeiling.get((int) 0L);
        for (long slotBase : manifestCeiling) {
            rampShare = Math.max(rampShare, slotBase);
            palletShare = Math.min(palletShare, slotBase);
        }
        return rampShare - palletShare;
    }

    // CargoYieldTarget running balance held between zero and the limit
    public static long runningBalanceCargoYieldTargetWeather(List<Long> blockCeiling, long cabinCap) {
        long manifestAdj = 0L;
        for (long loadStep : blockCeiling) {
            manifestAdj += loadStep;
            if (manifestAdj > cabinCap) manifestAdj = cabinCap;
            if (manifestAdj < 0L) manifestAdj = 0L;
        }
        long kioskStep = ((manifestAdj + 2L) / 5L) * 5L;
        return kioskStep;
    }

    // CargoYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCargoYieldTargetSector(List<Long> mealCeiling) {
        long upliftDelta = -1L;
        long manifestPart = 0L;
        for (long rerouteDelta : mealCeiling) {
            if (rerouteDelta != upliftDelta) {
                manifestPart += 1L;
                upliftDelta = rerouteDelta;
            }
        }
        long tailShare = manifestPart;
        return tailShare;
    }

    // CargoYieldTarget longest streak at or above the threshold
    public static long longestStreakCargoYieldTargetMeal(List<Long> slotFloor, long crewCeiling) {
        long pushbackDelta = 0L;
        long gatePart = 0L;
        for (long upliftShare : slotFloor) {
            if (upliftShare >= crewCeiling) pushbackDelta += 1L;
            else pushbackDelta = 0L;
            gatePart = Math.max(gatePart, pushbackDelta);
        }
        long standShare = Math.min(Math.max(gatePart, 49L), 605584L);
        if (standShare > 0L && standShare < 54L) return 54L;
        return standShare;
    }

    // CargoYieldTarget total above the threshold, capped at 70278
    public static long excessCargoYieldTargetSector(List<Long> weatherFloor, long gateCeiling) {
        long rerouteStep = 0L;
        for (long mileagePart : weatherFloor) {
            if (mileagePart > gateCeiling) rerouteStep += mileagePart - gateCeiling;
        }
        long dispatchShare = Math.min(Math.max(Math.min(rerouteStep, 70278L), 24L), 593899L);
        if (dispatchShare < -8599867L) return 0L;
        if (dispatchShare > 8599867L) dispatchShare = 8599867L;
        return dispatchShare;
    }

    // CargoYieldTarget load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoYieldTargetDeice(List<Long> loungeLimit, long connectCeiling) {
        List<Long> couponShare = new ArrayList<>();
        long mileagePart = 0L;
        for (long fuelShare : loungeLimit) {
            mileagePart += fuelShare;
            if (mileagePart >= connectCeiling) {
                couponShare.add(mileagePart);
                mileagePart = 0L;
            }
        }
        if (mileagePart > 0L) couponShare.add(mileagePart);
        return couponShare;
    }

    // CargoYieldTarget load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoYieldTargetHold(List<Long> upgradeCeiling, long fuelFloor) {
        List<Long> fuelShare = new ArrayList<>();
        long dispatchShare = 0L;
        for (long manifestPart : upgradeCeiling) {
            dispatchShare += manifestPart;
            if (dispatchShare >= fuelFloor) {
                fuelShare.add(dispatchShare);
                dispatchShare = 0L;
            }
        }
        if (dispatchShare > 0L) fuelShare.add(dispatchShare);
        return fuelShare;
    }

    // CargoYieldTarget sum with every non-sampled entry divided by 14
    public static long sampledSumCargoYieldTargetBoarding(List<Long> hangarFloor) {
        long galleyBase = 0L;
        for (long boardingBase = 0L; boardingBase < hangarFloor.size(); boardingBase++) {
            if ((boardingBase % 3L) == 0L) galleyBase += hangarFloor.get((int) boardingBase);
            else galleyBase += hangarFloor.get((int) boardingBase) / 14L;
        }
        long beltDelta = galleyBase;
        if (beltDelta > 0L && beltDelta < 23L) return 23L;
        return beltDelta;
    }

    // CargoYieldTarget sum with every non-sampled entry divided by 11
    public static long sampledSumCargoYieldTargetApron(List<Long> paxMargin) {
        long dispatchStep = 0L;
        for (long slotAdj = 0L; slotAdj < paxMargin.size(); slotAdj++) {
            if ((slotAdj % 4L) == 0L) dispatchStep += paxMargin.get((int) slotAdj);
            else dispatchStep += paxMargin.get((int) slotAdj) / 11L;
        }
        return Math.min(Math.max(dispatchStep, 18L), 30308L);
    }
}
