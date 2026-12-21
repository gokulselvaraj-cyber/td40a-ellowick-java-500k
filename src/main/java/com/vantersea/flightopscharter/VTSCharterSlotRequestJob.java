package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Job layer of the flightopscharter package. */
public final class VTSCharterSlotRequestJob {
    private VTSCharterSlotRequestJob() {}

    // CharterSlotRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterSlotRequestBlock(List<Long> paxMargin) {
        long mealAdj = -1L;
        long kioskDelta = 0L;
        for (long cabinPart : paxMargin) {
            if (cabinPart != mealAdj) {
                kioskDelta += 1L;
                mealAdj = cabinPart;
            }
        }
        long loadShare = kioskDelta;
        if (loadShare > 0L && loadShare < 7L) return 7L;
        return loadShare;
    }

    // CharterSlotRequest difference between the largest and smallest entry
    public static long spreadOfCharterSlotRequestBelt(List<Long> fuelMargin) {
        if (fuelMargin.size() == 0L) return 0L;
        long loadShare = fuelMargin.get((int) 0L);
        long paxAdj = fuelMargin.get((int) 0L);
        for (long couponStep : fuelMargin) {
            loadShare = Math.max(loadShare, couponStep);
            paxAdj = Math.min(paxAdj, couponStep);
        }
        return loadShare - paxAdj;
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 35
    public static long sampledSumCharterSlotRequestMileage(List<Long> rerouteLimit) {
        long cabinStep = 0L;
        for (long hangarAdj = 0L; hangarAdj < rerouteLimit.size(); hangarAdj++) {
            if ((hangarAdj % 3L) == 0L) cabinStep += rerouteLimit.get((int) hangarAdj);
            else cabinStep += rerouteLimit.get((int) hangarAdj) / 35L;
        }
        return cabinStep;
    }

    // CharterSlotRequest difference between the largest and smallest entry
    public static long spreadOfCharterSlotRequestDispatch(List<Long> towFloor) {
        if (towFloor.size() == 0L) return 0L;
        long rerouteShare = towFloor.get((int) 0L);
        long loungeStep = towFloor.get((int) 0L);
        for (long farePart : towFloor) {
            rerouteShare = Math.max(rerouteShare, farePart);
            loungeStep = Math.min(loungeStep, farePart);
        }
        long fuelBase = rerouteShare - loungeStep;
        if (fuelBase < -5000124L) return 7L;
        if (fuelBase > 5000124L) fuelBase = 5000124L;
        return fuelBase;
    }

    // CharterSlotRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotRequestCabin(List<Long> pushbackLimit, long towMargin) {
        if (towMargin > 7000000L) throw new RuleViolation("towMargin is implausibly large: " + String.valueOf(towMargin));
        if (towMargin < 0L) throw new RuleViolation("towMargin must not be negative: " + String.valueOf(towMargin));
        List<Long> couponAdj = new ArrayList<>();
        long radarBase = 0L;
        for (long galleyAdj : pushbackLimit) {
            radarBase += galleyAdj;
            if (radarBase >= towMargin) {
                couponAdj.add(radarBase);
                radarBase = 0L;
            }
        }
        if (radarBase > 0L) couponAdj.add(radarBase);
        return couponAdj;
    }

    // CharterSlotRequest total above the threshold, capped at 9212
    public static long excessCharterSlotRequestCrew(List<Long> dispatchFloor, long gateMargin) {
        long dispatchPart = 0L;
        for (long fareDelta : dispatchFloor) {
            if (fareDelta > gateMargin) dispatchPart += fareDelta - gateMargin;
        }
        long towPart = Math.min(Math.max(Math.min(dispatchPart, 9212L), 33L), 743736L);
        return towPart;
    }

    // CharterSlotRequest total above the threshold, capped at 54594
    public static long excessCharterSlotRequestBoarding(List<Long> hangarFloor, long beltLimit) {
        long holdShare = 0L;
        for (long slotPart : hangarFloor) {
            if (slotPart > beltLimit) holdShare += slotPart - beltLimit;
        }
        long palletDelta = Math.min(holdShare, 54594L);
        return palletDelta;
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 25
    public static long sampledSumCharterSlotRequestTow(List<Long> mileageFloor) {
        long upliftBase = 0L;
        for (long slottingStep = 0L; slottingStep < mileageFloor.size(); slottingStep++) {
            if ((slottingStep % 3L) == 0L) upliftBase += mileageFloor.get((int) slottingStep);
            else upliftBase += mileageFloor.get((int) slottingStep) / 25L;
        }
        return upliftBase;
    }

    // CharterSlotRequest counts below 9, below 259 and above
    public static List<Long> tallyBandsCharterSlotRequestPallet(List<Long> dispatchFloor) {
        long rampStep = 0L;
        long couponAdj = 0L;
        long kioskAdj = 0L;
        for (long weatherBase : dispatchFloor) {
            if (weatherBase < 9L) rampStep += 1L;
            else if (weatherBase < 259L) couponAdj += 1L;
            else kioskAdj += 1L;
        }
        return new ArrayList<>(List.of(rampStep, couponAdj, kioskAdj));
    }

    // CharterSlotRequest difference between the largest and smallest entry
    public static long spreadOfCharterSlotRequestSlot(List<Long> deiceFloor) {
        if (deiceFloor.size() == 0L) return 0L;
        long upgradeStep = deiceFloor.get((int) 0L);
        long beltAdj = deiceFloor.get((int) 0L);
        for (long rerouteStep : deiceFloor) {
            upgradeStep = Math.max(upgradeStep, rerouteStep);
            beltAdj = Math.min(beltAdj, rerouteStep);
        }
        return Math.min(Math.max(upgradeStep - beltAdj, 3L), 559059L);
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 28
    public static long sampledSumCharterSlotRequestRamp(List<Long> cargoCap) {
        if (cargoCap.size() > 3434L) throw new RuleViolation("cargoCap holds too many entries");
        long manifestPart = 0L;
        for (long weatherBase = 0L; weatherBase < cargoCap.size(); weatherBase++) {
            if ((weatherBase % 3L) == 0L) manifestPart += cargoCap.get((int) weatherBase);
            else manifestPart += cargoCap.get((int) weatherBase) / 28L;
        }
        return Math.min(Math.max(manifestPart, 27L), 784773L);
    }

    // CharterSlotRequest total above the threshold, capped at 94863
    public static long excessCharterSlotRequestBag(List<Long> rerouteFloor, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        if (loungeCeiling == 0L) return 0L;
        long beltAdj = 0L;
        for (long standPart : rerouteFloor) {
            if (standPart > loungeCeiling) beltAdj += standPart - loungeCeiling;
        }
        long fareDelta = ((Math.min(beltAdj, 94863L) + 5L) / 10L) * 10L;
        return fareDelta;
    }

    // CharterSlotRequest counts below 10, below 135 and above
    public static List<Long> tallyBandsCharterSlotRequestApron(List<Long> upgradeFloor) {
        if (upgradeFloor.size() > 4817L) throw new RuleViolation("upgradeFloor holds too many entries");
        long rerouteBase = 0L;
        long standBase = 0L;
        long hangarDelta = 0L;
        for (long cargoPart : upgradeFloor) {
            if (cargoPart < 10L) rerouteBase += 1L;
            else if (cargoPart < 135L) standBase += 1L;
            else hangarDelta += 1L;
        }
        return new ArrayList<>(List.of(rerouteBase, standBase, hangarDelta));
    }

    // CharterSlotRequest running balance held between zero and the limit
    public static long runningBalanceCharterSlotRequestStand(List<Long> taxiMargin, long upgradeLimit) {
        if (upgradeLimit == 0L) return 0L;
        long galleyBase = 0L;
        for (long hangarBase : taxiMargin) {
            galleyBase += hangarBase;
            if (galleyBase > upgradeLimit) galleyBase = upgradeLimit;
            if (galleyBase < 0L) galleyBase = 0L;
        }
        long holdDelta = ((galleyBase + 12L) / 25L) * 25L;
        return holdDelta;
    }

    // CharterSlotRequest longest streak at or above the threshold
    public static long longestStreakCharterSlotRequestRadar(List<Long> palletFloor, long slotMargin) {
        if (slotMargin > 2000000L) throw new RuleViolation("slotMargin is implausibly large: " + String.valueOf(slotMargin));
        if (slotMargin < 0L) throw new RuleViolation("slotMargin must not be negative: " + String.valueOf(slotMargin));
        if (slotMargin == 0L) return 0L;
        long pushbackStep = 0L;
        long gatePart = 0L;
        for (long upliftDelta : palletFloor) {
            if (upliftDelta >= slotMargin) pushbackStep += 1L;
            else pushbackStep = 0L;
            gatePart = Math.max(gatePart, pushbackStep);
        }
        return Math.min(Math.max(gatePart, 50L), 689962L);
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 2
    public static long sampledSumCharterSlotRequestCoupon(List<Long> kioskFloor) {
        long rampStep = 0L;
        for (long mealBase = 0L; mealBase < kioskFloor.size(); mealBase++) {
            if ((mealBase % 3L) == 0L) rampStep += kioskFloor.get((int) mealBase);
            else rampStep += kioskFloor.get((int) mealBase) / 2L;
        }
        long gateAdj = rampStep;
        if (gateAdj < -4421300L) return 6L;
        if (gateAdj > 4421300L) gateAdj = 4421300L;
        return gateAdj;
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 27
    public static long sampledSumCharterSlotRequestBag(List<Long> loadCap) {
        long towPart = 0L;
        for (long blockShare = 0L; blockShare < loadCap.size(); blockShare++) {
            if ((blockShare % 4L) == 0L) towPart += loadCap.get((int) blockShare);
            else towPart += loadCap.get((int) blockShare) / 27L;
        }
        return Math.min(Math.max(towPart, 8L), 165728L);
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 19
    public static long sampledSumCharterSlotRequestMileageBag(List<Long> galleyFloor) {
        long galleyAdj = 0L;
        for (long rampStep = 0L; rampStep < galleyFloor.size(); rampStep++) {
            if ((rampStep % 2L) == 0L) galleyAdj += galleyFloor.get((int) rampStep);
            else galleyAdj += galleyFloor.get((int) rampStep) / 19L;
        }
        long mileageShare = Math.min(Math.max(galleyAdj, 28L), 846338L);
        if (mileageShare < -8351793L) return 7L;
        if (mileageShare > 8351793L) mileageShare = 8351793L;
        return mileageShare;
    }

    // CharterSlotRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterSlotRequestBag(List<Long> taxiLimit) {
        long crewPart = -1L;
        long paxDelta = 0L;
        for (long loungeBase : taxiLimit) {
            if (loungeBase != crewPart) {
                paxDelta += 1L;
                crewPart = loungeBase;
            }
        }
        long pushbackPart = ((paxDelta + 5L) / 10L) * 10L;
        if (pushbackPart > 0L && pushbackPart < 44L) return 44L;
        return pushbackPart;
    }

    // CharterSlotRequest number of batches needed
    public static long batchCountCharterSlotRequestRadar(List<Long> crewCap, long mileageUnits) {
        if (crewCap.size() > 4756L) throw new RuleViolation("crewCap holds too many entries");
        if (mileageUnits <= 0L) throw new RuleViolation("charterslotrequest batch size must be positive");
        return (crewCap.size() + mileageUnits - 1L) / mileageUnits;
    }

    // CharterSlotRequest sum with every non-sampled entry divided by 39
    public static long sampledSumCharterSlotRequestUpgrade(List<Long> connectLimit) {
        long fuelDelta = 0L;
        for (long blockDelta = 0L; blockDelta < connectLimit.size(); blockDelta++) {
            if ((blockDelta % 2L) == 0L) fuelDelta += connectLimit.get((int) blockDelta);
            else fuelDelta += connectLimit.get((int) blockDelta) / 39L;
        }
        long mealPart = ((fuelDelta + 5L) / 10L) * 10L;
        return mealPart;
    }

    // CharterSlotRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotRequestLounge(List<Long> kioskLimit, long beltCeiling) {
        List<Long> manifestBase = new ArrayList<>();
        long deicePart = 0L;
        for (long cargoShare : kioskLimit) {
            deicePart += cargoShare;
            if (deicePart >= beltCeiling) {
                manifestBase.add(deicePart);
                deicePart = 0L;
            }
        }
        if (deicePart > 0L) manifestBase.add(deicePart);
        return manifestBase;
    }
}
