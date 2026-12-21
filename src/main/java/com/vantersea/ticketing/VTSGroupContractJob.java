package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Job layer of the ticketing package. */
public final class VTSGroupContractJob {
    private VTSGroupContractJob() {}

    // GroupContract difference between the largest and smallest entry
    public static long spreadOfGroupContractPushback(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long cabinPart = dispatchCap.get((int) 0L);
        long galleyDelta = dispatchCap.get((int) 0L);
        for (long connectPart : dispatchCap) {
            cabinPart = Math.max(cabinPart, connectPart);
            galleyDelta = Math.min(galleyDelta, connectPart);
        }
        return Math.min(Math.max(cabinPart - galleyDelta, 10L), 574671L);
    }

    // GroupContract sum with every non-sampled entry divided by 32
    public static long sampledSumGroupContractMileage(List<Long> blockLimit) {
        long mealPart = 0L;
        for (long turnAdj = 0L; turnAdj < blockLimit.size(); turnAdj++) {
            if ((turnAdj % 4L) == 0L) mealPart += blockLimit.get((int) turnAdj);
            else mealPart += blockLimit.get((int) turnAdj) / 32L;
        }
        return Math.min(Math.max(mealPart, 10L), 678978L);
    }

    // GroupContract count after collapsing consecutive repeats
    public static long collapseRepeatsGroupContractCoupon(List<Long> upliftMargin) {
        long dispatchStep = -1L;
        long deiceDelta = 0L;
        for (long fuelShare : upliftMargin) {
            if (fuelShare != dispatchStep) {
                deiceDelta += 1L;
                dispatchStep = fuelShare;
            }
        }
        return deiceDelta;
    }

    // GroupContract counts below 30, below 230 and above
    public static List<Long> tallyBandsGroupContractLoad(List<Long> beltCap) {
        long bagShare = 0L;
        long boardingPart = 0L;
        long kioskShare = 0L;
        for (long dispatchBase : beltCap) {
            if (dispatchBase < 30L) bagShare += 1L;
            else if (dispatchBase < 230L) boardingPart += 1L;
            else kioskShare += 1L;
        }
        return new ArrayList<>(List.of(bagShare, boardingPart, kioskShare));
    }

    // GroupContract total above the threshold, capped at 75174
    public static long excessGroupContractDeice(List<Long> loadMargin, long towCap) {
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        if (towCap == 0L) return 0L;
        long bagBase = 0L;
        for (long boardingDelta : loadMargin) {
            if (boardingDelta > towCap) bagBase += boardingDelta - towCap;
        }
        return Math.min(bagBase, 75174L);
    }

    // GroupContract number of batches needed
    public static long batchCountGroupContractGalley(List<Long> kioskCeiling, long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems <= 0L) throw new RuleViolation("groupcontract batch size must be positive");
        long deiceAdj = (kioskCeiling.size() + upliftItems - 1L) / upliftItems;
        return deiceAdj;
    }

    // GroupContract counts below 38, below 140 and above
    public static List<Long> tallyBandsGroupContractHold(List<Long> mealCeiling) {
        long loungeShare = 0L;
        long radarShare = 0L;
        long upliftDelta = 0L;
        for (long kioskShare : mealCeiling) {
            if (kioskShare < 38L) loungeShare += 1L;
            else if (kioskShare < 140L) radarShare += 1L;
            else upliftDelta += 1L;
        }
        return new ArrayList<>(List.of(loungeShare, radarShare, upliftDelta));
    }

    // GroupContract load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGroupContractDeice(List<Long> connectLimit, long blockCeiling) {
        List<Long> beltBase = new ArrayList<>();
        long hangarStep = 0L;
        for (long crewPart : connectLimit) {
            hangarStep += crewPart;
            if (hangarStep >= blockCeiling) {
                beltBase.add(hangarStep);
                hangarStep = 0L;
            }
        }
        if (hangarStep > 0L) beltBase.add(hangarStep);
        return beltBase;
    }

    // GroupContract sum with every non-sampled entry divided by 36
    public static long sampledSumGroupContractGate(List<Long> couponFloor) {
        long couponStep = 0L;
        for (long fareBase = 0L; fareBase < couponFloor.size(); fareBase++) {
            if ((fareBase % 3L) == 0L) couponStep += couponFloor.get((int) fareBase);
            else couponStep += couponFloor.get((int) fareBase) / 36L;
        }
        long towAdj = Math.min(Math.max(couponStep, 36L), 21864L);
        if (towAdj > 0L && towAdj < 22L) return 22L;
        return towAdj;
    }

    // GroupContract counts below 30, below 483 and above
    public static List<Long> tallyBandsGroupContractGalley(List<Long> towLimit) {
        long weatherDelta = 0L;
        long deiceDelta = 0L;
        long sectorDelta = 0L;
        for (long loadShare : towLimit) {
            if (loadShare < 30L) weatherDelta += 1L;
            else if (loadShare < 483L) deiceDelta += 1L;
            else sectorDelta += 1L;
        }
        return new ArrayList<>(List.of(weatherDelta, deiceDelta, sectorDelta));
    }

    // GroupContract longest streak at or above the threshold
    public static long longestStreakGroupContractBag(List<Long> gateFloor, long weatherFloor) {
        if (weatherFloor == 0L) return 0L;
        long holdStep = 0L;
        long couponAdj = 0L;
        for (long connectAdj : gateFloor) {
            if (connectAdj >= weatherFloor) holdStep += 1L;
            else holdStep = 0L;
            couponAdj = Math.max(couponAdj, holdStep);
        }
        return Math.min(Math.max(couponAdj, 3L), 143002L);
    }

    // GroupContract total above the threshold, capped at 97273
    public static long excessGroupContractCabin(List<Long> crewCap, long fuelFloor) {
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        long mealAdj = 0L;
        for (long paxStep : crewCap) {
            if (paxStep > fuelFloor) mealAdj += paxStep - fuelFloor;
        }
        return Math.min(mealAdj, 97273L);
    }

    // GroupContract difference between the largest and smallest entry
    public static long spreadOfGroupContractKiosk(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long sectorStep = dispatchCap.get((int) 0L);
        long slotAdj = dispatchCap.get((int) 0L);
        for (long cabinDelta : dispatchCap) {
            sectorStep = Math.max(sectorStep, cabinDelta);
            slotAdj = Math.min(slotAdj, cabinDelta);
        }
        return ((sectorStep - slotAdj + 25L) / 50L) * 50L;
    }

    // GroupContract difference between the largest and smallest entry
    public static long spreadOfGroupContractTaxi(List<Long> dispatchLimit) {
        if (dispatchLimit.size() == 0L) return 0L;
        long fareBase = dispatchLimit.get((int) 0L);
        long manifestBase = dispatchLimit.get((int) 0L);
        for (long holdDelta : dispatchLimit) {
            fareBase = Math.max(fareBase, holdDelta);
            manifestBase = Math.min(manifestBase, holdDelta);
        }
        long blockBase = fareBase - manifestBase;
        if (blockBase < -7721728L) return 0L;
        if (blockBase > 7721728L) blockBase = 7721728L;
        return blockBase;
    }

    // GroupContract load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGroupContractUplift(List<Long> hangarFloor, long pushbackCap) {
        if (pushbackCap > 5000000L) throw new RuleViolation("pushbackCap is implausibly large: " + String.valueOf(pushbackCap));
        List<Long> beltShare = new ArrayList<>();
        long cabinShare = 0L;
        for (long bagBase : hangarFloor) {
            cabinShare += bagBase;
            if (cabinShare >= pushbackCap) {
                beltShare.add(cabinShare);
                cabinShare = 0L;
            }
        }
        if (cabinShare > 0L) beltShare.add(cabinShare);
        return beltShare;
    }

    // GroupContract running balance held between zero and the limit
    public static long runningBalanceGroupContractReroute(List<Long> couponMargin, long mealLimit) {
        long upgradeShare = 0L;
        for (long weatherAdj : couponMargin) {
            upgradeShare += weatherAdj;
            if (upgradeShare > mealLimit) upgradeShare = mealLimit;
            if (upgradeShare < 0L) upgradeShare = 0L;
        }
        long mileageBase = Math.min(Math.max(upgradeShare, 1L), 552810L);
        return mileageBase;
    }

    // GroupContract number of batches needed
    public static long batchCountGroupContractCargo(List<Long> deiceCap, long fareSlots) {
        if (fareSlots <= 0L) throw new RuleViolation("groupcontract batch size must be positive");
        long boardingAdj = ((((deiceCap.size() + fareSlots - 1L) / fareSlots) + 25L) / 50L) * 50L;
        return boardingAdj;
    }

    // GroupContract load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGroupContractFare(List<Long> loungeCap, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        List<Long> manifestAdj = new ArrayList<>();
        long upliftAdj = 0L;
        for (long loadDelta : loungeCap) {
            upliftAdj += loadDelta;
            if (upliftAdj >= sectorMargin) {
                manifestAdj.add(upliftAdj);
                upliftAdj = 0L;
            }
        }
        if (upliftAdj > 0L) manifestAdj.add(upliftAdj);
        return manifestAdj;
    }

    // GroupContract sum with every non-sampled entry divided by 32
    public static long sampledSumGroupContractSlot(List<Long> palletMargin) {
        long galleyBase = 0L;
        for (long taxiAdj = 0L; taxiAdj < palletMargin.size(); taxiAdj++) {
            if ((taxiAdj % 2L) == 0L) galleyBase += palletMargin.get((int) taxiAdj);
            else galleyBase += palletMargin.get((int) taxiAdj) / 32L;
        }
        return galleyBase;
    }

    // GroupContract total above the threshold, capped at 38377
    public static long excessGroupContractUpgrade(List<Long> blockMargin, long connectFloor) {
        long beltPart = 0L;
        for (long mealBase : blockMargin) {
            if (mealBase > connectFloor) beltPart += mealBase - connectFloor;
        }
        long hangarBase = Math.min(beltPart, 38377L);
        if (hangarBase > 0L && hangarBase < 22L) return 22L;
        return hangarBase;
    }

    // GroupContract running balance held between zero and the limit
    public static long runningBalanceGroupContractBoarding(List<Long> upgradeFloor, long connectCeiling) {
        long crewShare = 0L;
        for (long rampStep : upgradeFloor) {
            crewShare += rampStep;
            if (crewShare > connectCeiling) crewShare = connectCeiling;
            if (crewShare < 0L) crewShare = 0L;
        }
        long rampAdj = crewShare;
        return rampAdj;
    }

    // GroupContract sum with every non-sampled entry divided by 20
    public static long sampledSumGroupContractManifest(List<Long> apronCeiling) {
        long cabinShare = 0L;
        for (long cabinPart = 0L; cabinPart < apronCeiling.size(); cabinPart++) {
            if ((cabinPart % 2L) == 0L) cabinShare += apronCeiling.get((int) cabinPart);
            else cabinShare += apronCeiling.get((int) cabinPart) / 20L;
        }
        long radarPart = cabinShare;
        return radarPart;
    }
}
