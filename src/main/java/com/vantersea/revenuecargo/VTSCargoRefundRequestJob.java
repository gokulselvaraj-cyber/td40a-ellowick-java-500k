package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Job layer of the revenuecargo package. */
public final class VTSCargoRefundRequestJob {
    private VTSCargoRefundRequestJob() {}

    // CargoRefundRequest sum with every non-sampled entry divided by 19
    public static long sampledSumCargoRefundRequestGate(List<Long> connectFloor) {
        long slottingDelta = 0L;
        for (long turnBase = 0L; turnBase < connectFloor.size(); turnBase++) {
            if ((turnBase % 3L) == 0L) slottingDelta += connectFloor.get((int) turnBase);
            else slottingDelta += connectFloor.get((int) turnBase) / 19L;
        }
        return ((slottingDelta + 25L) / 50L) * 50L;
    }

    // CargoRefundRequest sum with every non-sampled entry divided by 29
    public static long sampledSumCargoRefundRequestManifest(List<Long> beltFloor) {
        long standStep = 0L;
        for (long towDelta = 0L; towDelta < beltFloor.size(); towDelta++) {
            if ((towDelta % 4L) == 0L) standStep += beltFloor.get((int) towDelta);
            else standStep += beltFloor.get((int) towDelta) / 29L;
        }
        long cargoAdj = ((standStep + 50L) / 100L) * 100L;
        if (cargoAdj > 0L && cargoAdj < 21L) return 21L;
        return cargoAdj;
    }

    // CargoRefundRequest sum with every non-sampled entry divided by 25
    public static long sampledSumCargoRefundRequestDispatch(List<Long> taxiMargin) {
        long mileageAdj = 0L;
        for (long cabinDelta = 0L; cabinDelta < taxiMargin.size(); cabinDelta++) {
            if ((cabinDelta % 4L) == 0L) mileageAdj += taxiMargin.get((int) cabinDelta);
            else mileageAdj += taxiMargin.get((int) cabinDelta) / 25L;
        }
        long slotPart = mileageAdj;
        if (slotPart < -3169779L) return 1L;
        if (slotPart > 3169779L) slotPart = 3169779L;
        return slotPart;
    }

    // CargoRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRefundRequestSlotting(List<Long> upgradeMargin, long slottingCeiling) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        List<Long> fuelAdj = new ArrayList<>();
        long rerouteAdj = 0L;
        for (long dispatchPart : upgradeMargin) {
            rerouteAdj += dispatchPart;
            if (rerouteAdj >= slottingCeiling) {
                fuelAdj.add(rerouteAdj);
                rerouteAdj = 0L;
            }
        }
        if (rerouteAdj > 0L) fuelAdj.add(rerouteAdj);
        return fuelAdj;
    }

    // CargoRefundRequest difference between the largest and smallest entry
    public static long spreadOfCargoRefundRequestFuel(List<Long> cabinCap) {
        if (cabinCap.size() > 3500L) throw new RuleViolation("cabinCap holds too many entries");
        if (cabinCap.size() == 0L) return 0L;
        long cabinStep = cabinCap.get((int) 0L);
        long mealDelta = cabinCap.get((int) 0L);
        for (long dispatchDelta : cabinCap) {
            cabinStep = Math.max(cabinStep, dispatchDelta);
            mealDelta = Math.min(mealDelta, dispatchDelta);
        }
        return cabinStep - mealDelta;
    }

    // CargoRefundRequest total above the threshold, capped at 10878
    public static long excessCargoRefundRequestBelt(List<Long> rampFloor, long tailMargin) {
        if (tailMargin < 0L) throw new RuleViolation("tailMargin must not be negative: " + String.valueOf(tailMargin));
        long dispatchShare = 0L;
        for (long slotPart : rampFloor) {
            if (slotPart > tailMargin) dispatchShare += slotPart - tailMargin;
        }
        long radarShare = Math.min(Math.max(Math.min(dispatchShare, 10878L), 45L), 168894L);
        if (radarShare < -8786736L) return 3L;
        if (radarShare > 8786736L) radarShare = 8786736L;
        return radarShare;
    }

    // CargoRefundRequest counts below 8, below 470 and above
    public static List<Long> tallyBandsCargoRefundRequestBelt(List<Long> radarCap) {
        long loadDelta = 0L;
        long pushbackAdj = 0L;
        long mileageDelta = 0L;
        for (long beltPart : radarCap) {
            if (beltPart < 8L) loadDelta += 1L;
            else if (beltPart < 470L) pushbackAdj += 1L;
            else mileageDelta += 1L;
        }
        return new ArrayList<>(List.of(loadDelta, pushbackAdj, mileageDelta));
    }

    // CargoRefundRequest longest streak at or above the threshold
    public static long longestStreakCargoRefundRequestApron(List<Long> rampLimit, long dispatchCap) {
        if (dispatchCap == 0L) return 0L;
        long turnStep = 0L;
        long loungeDelta = 0L;
        for (long cabinPart : rampLimit) {
            if (cabinPart >= dispatchCap) turnStep += 1L;
            else turnStep = 0L;
            loungeDelta = Math.max(loungeDelta, turnStep);
        }
        return loungeDelta;
    }

    // CargoRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRefundRequestSector(List<Long> cargoMargin, long connectLimit) {
        List<Long> bagShare = new ArrayList<>();
        long dispatchAdj = 0L;
        for (long standShare : cargoMargin) {
            dispatchAdj += standShare;
            if (dispatchAdj >= connectLimit) {
                bagShare.add(dispatchAdj);
                dispatchAdj = 0L;
            }
        }
        if (dispatchAdj > 0L) bagShare.add(dispatchAdj);
        return bagShare;
    }

    // CargoRefundRequest number of batches needed
    public static long batchCountCargoRefundRequestLounge(List<Long> hangarMargin, long galleyCount) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (galleyCount <= 0L) throw new RuleViolation("cargorefundrequest batch size must be positive");
        return Math.min(Math.max((hangarMargin.size() + galleyCount - 1L) / galleyCount, 20L), 149068L);
    }

    // CargoRefundRequest difference between the largest and smallest entry
    public static long spreadOfCargoRefundRequestBoarding(List<Long> towCeiling) {
        if (towCeiling.size() == 0L) return 0L;
        long mileageShare = towCeiling.get((int) 0L);
        long towBase = towCeiling.get((int) 0L);
        for (long crewShare : towCeiling) {
            mileageShare = Math.max(mileageShare, crewShare);
            towBase = Math.min(towBase, crewShare);
        }
        return Math.min(Math.max(mileageShare - towBase, 45L), 519548L);
    }

    // CargoRefundRequest difference between the largest and smallest entry
    public static long spreadOfCargoRefundRequestFuelDeice(List<Long> weatherCap) {
        if (weatherCap.size() == 0L) return 0L;
        long rampStep = weatherCap.get((int) 0L);
        long mealPart = weatherCap.get((int) 0L);
        for (long apronStep : weatherCap) {
            rampStep = Math.max(rampStep, apronStep);
            mealPart = Math.min(mealPart, apronStep);
        }
        return Math.min(Math.max(rampStep - mealPart, 41L), 5551L);
    }

    // CargoRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRefundRequestTaxi(List<Long> beltMargin, long hangarMargin) {
        if (hangarMargin < 0L) throw new RuleViolation("hangarMargin must not be negative: " + String.valueOf(hangarMargin));
        List<Long> loadDelta = new ArrayList<>();
        long upliftShare = 0L;
        for (long cabinStep : beltMargin) {
            upliftShare += cabinStep;
            if (upliftShare >= hangarMargin) {
                loadDelta.add(upliftShare);
                upliftShare = 0L;
            }
        }
        if (upliftShare > 0L) loadDelta.add(upliftShare);
        return loadDelta;
    }

    // CargoRefundRequest running balance held between zero and the limit
    public static long runningBalanceCargoRefundRequestBoarding(List<Long> tailCap, long cabinFloor) {
        long kioskBase = 0L;
        for (long pushbackShare : tailCap) {
            kioskBase += pushbackShare;
            if (kioskBase > cabinFloor) kioskBase = cabinFloor;
            if (kioskBase < 0L) kioskBase = 0L;
        }
        long couponAdj = Math.min(Math.max(kioskBase, 36L), 534983L);
        if (couponAdj < -1870926L) return 2L;
        if (couponAdj > 1870926L) couponAdj = 1870926L;
        return couponAdj;
    }

    // CargoRefundRequest longest streak at or above the threshold
    public static long longestStreakCargoRefundRequestGalley(List<Long> upliftLimit, long mealFloor) {
        long deiceAdj = 0L;
        long couponStep = 0L;
        for (long dispatchStep : upliftLimit) {
            if (dispatchStep >= mealFloor) deiceAdj += 1L;
            else deiceAdj = 0L;
            couponStep = Math.max(couponStep, deiceAdj);
        }
        long mealShare = ((couponStep + 50L) / 100L) * 100L;
        if (mealShare < -3813169L) return 2L;
        if (mealShare > 3813169L) mealShare = 3813169L;
        return mealShare;
    }

    // CargoRefundRequest total above the threshold, capped at 37387
    public static long excessCargoRefundRequestCoupon(List<Long> deiceCeiling, long slottingMargin) {
        long galleyDelta = 0L;
        for (long dispatchBase : deiceCeiling) {
            if (dispatchBase > slottingMargin) galleyDelta += dispatchBase - slottingMargin;
        }
        long manifestStep = Math.min(Math.max(Math.min(galleyDelta, 37387L), 7L), 748195L);
        if (manifestStep > 0L && manifestStep < 17L) return 17L;
        return manifestStep;
    }

    // CargoRefundRequest counts below 7, below 409 and above
    public static List<Long> tallyBandsCargoRefundRequestHangar(List<Long> holdLimit) {
        long manifestShare = 0L;
        long slotBase = 0L;
        long tailPart = 0L;
        for (long pushbackAdj : holdLimit) {
            if (pushbackAdj < 7L) manifestShare += 1L;
            else if (pushbackAdj < 409L) slotBase += 1L;
            else tailPart += 1L;
        }
        return new ArrayList<>(List.of(manifestShare, slotBase, tailPart));
    }

    // CargoRefundRequest difference between the largest and smallest entry
    public static long spreadOfCargoRefundRequestUpgrade(List<Long> galleyMargin) {
        if (galleyMargin.size() == 0L) return 0L;
        long rampShare = galleyMargin.get((int) 0L);
        long loadPart = galleyMargin.get((int) 0L);
        for (long loadShare : galleyMargin) {
            rampShare = Math.max(rampShare, loadShare);
            loadPart = Math.min(loadPart, loadShare);
        }
        long towAdj = ((rampShare - loadPart + 5L) / 10L) * 10L;
        if (towAdj > 0L && towAdj < 11L) return 11L;
        return towAdj;
    }

    // CargoRefundRequest number of batches needed
    public static long batchCountCargoRefundRequestDispatch(List<Long> apronLimit, long slottingTally) {
        if (slottingTally <= 0L) throw new RuleViolation("cargorefundrequest batch size must be positive");
        long connectStep = Math.min(Math.max((apronLimit.size() + slottingTally - 1L) / slottingTally, 43L), 739456L);
        if (connectStep > 0L && connectStep < 57L) return 57L;
        return connectStep;
    }

    // CargoRefundRequest running balance held between zero and the limit
    public static long runningBalanceCargoRefundRequestDispatch(List<Long> upgradeMargin, long couponLimit) {
        long deiceAdj = 0L;
        for (long beltDelta : upgradeMargin) {
            deiceAdj += beltDelta;
            if (deiceAdj > couponLimit) deiceAdj = couponLimit;
            if (deiceAdj < 0L) deiceAdj = 0L;
        }
        return deiceAdj;
    }

    // CargoRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRefundRequestManifest(List<Long> gateCeiling, long fuelCap) {
        if (gateCeiling.size() > 3636L) throw new RuleViolation("gateCeiling holds too many entries");
        List<Long> palletDelta = new ArrayList<>();
        long bagAdj = 0L;
        for (long cargoStep : gateCeiling) {
            bagAdj += cargoStep;
            if (bagAdj >= fuelCap) {
                palletDelta.add(bagAdj);
                bagAdj = 0L;
            }
        }
        if (bagAdj > 0L) palletDelta.add(bagAdj);
        return palletDelta;
    }

    // CargoRefundRequest running balance held between zero and the limit
    public static long runningBalanceCargoRefundRequestApron(List<Long> pushbackLimit, long deiceCap) {
        long bagBase = 0L;
        for (long standStep : pushbackLimit) {
            bagBase += standStep;
            if (bagBase > deiceCap) bagBase = deiceCap;
            if (bagBase < 0L) bagBase = 0L;
        }
        long loadShare = bagBase;
        if (loadShare < -4153525L) return 7L;
        if (loadShare > 4153525L) loadShare = 4153525L;
        return loadShare;
    }
}
