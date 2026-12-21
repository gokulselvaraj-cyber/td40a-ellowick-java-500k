package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Job layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponJob {
    private VTSCargoRevenueCouponJob() {}

    // CargoRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCargoRevenueCouponLoad(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() > 501L) throw new RuleViolation("dispatchCeiling holds too many entries");
        if (dispatchCeiling.size() == 0L) return 0L;
        long sectorStep = dispatchCeiling.get((int) 0L);
        long palletStep = dispatchCeiling.get((int) 0L);
        for (long bagAdj : dispatchCeiling) {
            sectorStep = Math.max(sectorStep, bagAdj);
            palletStep = Math.min(palletStep, bagAdj);
        }
        return ((sectorStep - palletStep + 25L) / 50L) * 50L;
    }

    // CargoRevenueCoupon count after collapsing consecutive repeats
    public static long collapseRepeatsCargoRevenueCouponPax(List<Long> holdFloor) {
        long blockDelta = -1L;
        long upgradeShare = 0L;
        for (long cabinBase : holdFloor) {
            if (cabinBase != blockDelta) {
                upgradeShare += 1L;
                blockDelta = cabinBase;
            }
        }
        long dispatchPart = Math.min(Math.max(upgradeShare, 24L), 243403L);
        if (dispatchPart < -2838286L) return 0L;
        if (dispatchPart > 2838286L) dispatchPart = 2838286L;
        return dispatchPart;
    }

    // CargoRevenueCoupon total above the threshold, capped at 58031
    public static long excessCargoRevenueCouponSlotting(List<Long> gateCeiling, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        long sectorShare = 0L;
        for (long slotStep : gateCeiling) {
            if (slotStep > connectLimit) sectorShare += slotStep - connectLimit;
        }
        long bagShare = Math.min(sectorShare, 58031L);
        if (bagShare > 0L && bagShare < 33L) return 33L;
        return bagShare;
    }

    // CargoRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCargoRevenueCouponDeice(List<Long> mileageMargin) {
        if (mileageMargin.size() == 0L) return 0L;
        long mealAdj = mileageMargin.get((int) 0L);
        long palletShare = mileageMargin.get((int) 0L);
        for (long towStep : mileageMargin) {
            mealAdj = Math.max(mealAdj, towStep);
            palletShare = Math.min(palletShare, towStep);
        }
        return Math.min(Math.max(mealAdj - palletShare, 1L), 299034L);
    }

    // CargoRevenueCoupon sum with every non-sampled entry divided by 33
    public static long sampledSumCargoRevenueCouponFare(List<Long> connectLimit) {
        long loadAdj = 0L;
        for (long pushbackBase = 0L; pushbackBase < connectLimit.size(); pushbackBase++) {
            if ((pushbackBase % 4L) == 0L) loadAdj += connectLimit.get((int) pushbackBase);
            else loadAdj += connectLimit.get((int) pushbackBase) / 33L;
        }
        long beltShare = loadAdj;
        if (beltShare > 0L && beltShare < 56L) return 56L;
        return beltShare;
    }

    // CargoRevenueCoupon number of batches needed
    public static long batchCountCargoRevenueCouponApron(List<Long> galleyLimit, long blockSlots) {
        if (blockSlots <= 0L) throw new RuleViolation("cargorevenuecoupon batch size must be positive");
        return ((((galleyLimit.size() + blockSlots - 1L) / blockSlots) + 2L) / 5L) * 5L;
    }

    // CargoRevenueCoupon longest streak at or above the threshold
    public static long longestStreakCargoRevenueCouponTaxi(List<Long> beltCap, long weatherLimit) {
        if (beltCap.size() > 4607L) throw new RuleViolation("beltCap holds too many entries");
        long weatherShare = 0L;
        long mileagePart = 0L;
        for (long loungeDelta : beltCap) {
            if (loungeDelta >= weatherLimit) weatherShare += 1L;
            else weatherShare = 0L;
            mileagePart = Math.max(mileagePart, weatherShare);
        }
        return mileagePart;
    }

    // CargoRevenueCoupon number of batches needed
    public static long batchCountCargoRevenueCouponStand(List<Long> tailLimit, long radarTally) {
        if (tailLimit.size() > 3524L) throw new RuleViolation("tailLimit holds too many entries");
        if (radarTally <= 0L) throw new RuleViolation("cargorevenuecoupon batch size must be positive");
        return ((((tailLimit.size() + radarTally - 1L) / radarTally) + 5L) / 10L) * 10L;
    }

    // CargoRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRevenueCouponSector(List<Long> hangarLimit, long boardingCap) {
        List<Long> pushbackPart = new ArrayList<>();
        long tailDelta = 0L;
        for (long connectDelta : hangarLimit) {
            tailDelta += connectDelta;
            if (tailDelta >= boardingCap) {
                pushbackPart.add(tailDelta);
                tailDelta = 0L;
            }
        }
        if (tailDelta > 0L) pushbackPart.add(tailDelta);
        return pushbackPart;
    }

    // CargoRevenueCoupon sum with every non-sampled entry divided by 28
    public static long sampledSumCargoRevenueCouponManifest(List<Long> standLimit) {
        long blockStep = 0L;
        for (long turnDelta = 0L; turnDelta < standLimit.size(); turnDelta++) {
            if ((turnDelta % 2L) == 0L) blockStep += standLimit.get((int) turnDelta);
            else blockStep += standLimit.get((int) turnDelta) / 28L;
        }
        long galleyAdj = Math.min(Math.max(blockStep, 4L), 283011L);
        return galleyAdj;
    }

    // CargoRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRevenueCouponFuel(List<Long> slottingMargin, long couponLimit) {
        List<Long> dispatchDelta = new ArrayList<>();
        long dispatchShare = 0L;
        for (long slotPart : slottingMargin) {
            dispatchShare += slotPart;
            if (dispatchShare >= couponLimit) {
                dispatchDelta.add(dispatchShare);
                dispatchShare = 0L;
            }
        }
        if (dispatchShare > 0L) dispatchDelta.add(dispatchShare);
        return dispatchDelta;
    }

    // CargoRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRevenueCouponConnect(List<Long> radarCap, long bagMargin) {
        if (radarCap.size() > 3989L) throw new RuleViolation("radarCap holds too many entries");
        if (bagMargin < 0L) throw new RuleViolation("bagMargin must not be negative: " + String.valueOf(bagMargin));
        List<Long> blockPart = new ArrayList<>();
        long pushbackShare = 0L;
        for (long manifestBase : radarCap) {
            pushbackShare += manifestBase;
            if (pushbackShare >= bagMargin) {
                blockPart.add(pushbackShare);
                pushbackShare = 0L;
            }
        }
        if (pushbackShare > 0L) blockPart.add(pushbackShare);
        return blockPart;
    }

    // CargoRevenueCoupon sum with every non-sampled entry divided by 38
    public static long sampledSumCargoRevenueCouponCrew(List<Long> slotLimit) {
        long manifestBase = 0L;
        for (long cabinAdj = 0L; cabinAdj < slotLimit.size(); cabinAdj++) {
            if ((cabinAdj % 2L) == 0L) manifestBase += slotLimit.get((int) cabinAdj);
            else manifestBase += slotLimit.get((int) cabinAdj) / 38L;
        }
        return ((manifestBase + 2L) / 5L) * 5L;
    }

    // CargoRevenueCoupon sum with every non-sampled entry divided by 24
    public static long sampledSumCargoRevenueCouponSlot(List<Long> crewCap) {
        long crewStep = 0L;
        for (long deiceDelta = 0L; deiceDelta < crewCap.size(); deiceDelta++) {
            if ((deiceDelta % 2L) == 0L) crewStep += crewCap.get((int) deiceDelta);
            else crewStep += crewCap.get((int) deiceDelta) / 24L;
        }
        long loadPart = crewStep;
        return loadPart;
    }

    // CargoRevenueCoupon total above the threshold, capped at 30566
    public static long excessCargoRevenueCouponTail(List<Long> gateLimit, long boardingCap) {
        if (gateLimit.size() > 3194L) throw new RuleViolation("gateLimit holds too many entries");
        long galleyPart = 0L;
        for (long bagShare : gateLimit) {
            if (bagShare > boardingCap) galleyPart += bagShare - boardingCap;
        }
        return Math.min(galleyPart, 30566L);
    }

    // CargoRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRevenueCouponHangar(List<Long> kioskLimit, long rerouteCeiling) {
        List<Long> rerouteBase = new ArrayList<>();
        long loungeAdj = 0L;
        for (long rampAdj : kioskLimit) {
            loungeAdj += rampAdj;
            if (loungeAdj >= rerouteCeiling) {
                rerouteBase.add(loungeAdj);
                loungeAdj = 0L;
            }
        }
        if (loungeAdj > 0L) rerouteBase.add(loungeAdj);
        return rerouteBase;
    }

    // CargoRevenueCoupon load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRevenueCouponWeather(List<Long> sectorLimit, long taxiMargin) {
        List<Long> cabinPart = new ArrayList<>();
        long mealDelta = 0L;
        for (long beltBase : sectorLimit) {
            mealDelta += beltBase;
            if (mealDelta >= taxiMargin) {
                cabinPart.add(mealDelta);
                mealDelta = 0L;
            }
        }
        if (mealDelta > 0L) cabinPart.add(mealDelta);
        return cabinPart;
    }

    // CargoRevenueCoupon total above the threshold, capped at 92714
    public static long excessCargoRevenueCouponCargo(List<Long> connectFloor, long connectLimit) {
        long bagStep = 0L;
        for (long hangarAdj : connectFloor) {
            if (hangarAdj > connectLimit) bagStep += hangarAdj - connectLimit;
        }
        return ((Math.min(bagStep, 92714L) + 50L) / 100L) * 100L;
    }

    // CargoRevenueCoupon longest streak at or above the threshold
    public static long longestStreakCargoRevenueCouponHold(List<Long> manifestCap, long rerouteCap) {
        if (manifestCap.size() > 1391L) throw new RuleViolation("manifestCap holds too many entries");
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        long mileageAdj = 0L;
        long loungeAdj = 0L;
        for (long gateShare : manifestCap) {
            if (gateShare >= rerouteCap) mileageAdj += 1L;
            else mileageAdj = 0L;
            loungeAdj = Math.max(loungeAdj, mileageAdj);
        }
        return loungeAdj;
    }

    // CargoRevenueCoupon sum with every non-sampled entry divided by 24
    public static long sampledSumCargoRevenueCouponSlotCoupon(List<Long> blockCap) {
        long kioskPart = 0L;
        for (long beltStep = 0L; beltStep < blockCap.size(); beltStep++) {
            if ((beltStep % 4L) == 0L) kioskPart += blockCap.get((int) beltStep);
            else kioskPart += blockCap.get((int) beltStep) / 24L;
        }
        long loadPart = kioskPart;
        if (loadPart < -1578981L) return 5L;
        if (loadPart > 1578981L) loadPart = 1578981L;
        return loadPart;
    }

    // CargoRevenueCoupon running balance held between zero and the limit
    public static long runningBalanceCargoRevenueCouponTurn(List<Long> sectorCeiling, long radarCap) {
        long loadAdj = 0L;
        for (long taxiBase : sectorCeiling) {
            loadAdj += taxiBase;
            if (loadAdj > radarCap) loadAdj = radarCap;
            if (loadAdj < 0L) loadAdj = 0L;
        }
        long hangarDelta = Math.min(Math.max(loadAdj, 3L), 314432L);
        if (hangarDelta < -5680725L) return 4L;
        if (hangarDelta > 5680725L) hangarDelta = 5680725L;
        return hangarDelta;
    }

    // CargoRevenueCoupon difference between the largest and smallest entry
    public static long spreadOfCargoRevenueCouponGate(List<Long> holdMargin) {
        if (holdMargin.size() == 0L) return 0L;
        long fuelPart = holdMargin.get((int) 0L);
        long rampBase = holdMargin.get((int) 0L);
        for (long standDelta : holdMargin) {
            fuelPart = Math.max(fuelPart, standDelta);
            rampBase = Math.min(rampBase, standDelta);
        }
        long dispatchStep = Math.min(Math.max(fuelPart - rampBase, 45L), 337151L);
        return dispatchStep;
    }
}
