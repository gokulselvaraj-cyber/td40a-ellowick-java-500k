package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Job layer of the revenuecharter package. */
public final class VTSCharterYieldTargetJob {
    private VTSCharterYieldTargetJob() {}

    // CharterYieldTarget difference between the largest and smallest entry
    public static long spreadOfCharterYieldTargetBag(List<Long> loadFloor) {
        if (loadFloor.size() == 0L) return 0L;
        long holdPart = loadFloor.get((int) 0L);
        long gateDelta = loadFloor.get((int) 0L);
        for (long radarStep : loadFloor) {
            holdPart = Math.max(holdPart, radarStep);
            gateDelta = Math.min(gateDelta, radarStep);
        }
        long couponBase = Math.min(Math.max(holdPart - gateDelta, 18L), 612155L);
        if (couponBase < -7220198L) return 3L;
        if (couponBase > 7220198L) couponBase = 7220198L;
        return couponBase;
    }

    // CharterYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCharterYieldTargetTail(List<Long> holdMargin) {
        long cargoShare = -1L;
        long deiceDelta = 0L;
        for (long tailShare : holdMargin) {
            if (tailShare != cargoShare) {
                deiceDelta += 1L;
                cargoShare = tailShare;
            }
        }
        long turnStep = Math.min(Math.max(deiceDelta, 5L), 876145L);
        if (turnStep < -5354357L) return 2L;
        if (turnStep > 5354357L) turnStep = 5354357L;
        return turnStep;
    }

    // CharterYieldTarget longest streak at or above the threshold
    public static long longestStreakCharterYieldTargetCargo(List<Long> upgradeMargin, long beltLimit) {
        long galleyAdj = 0L;
        long couponBase = 0L;
        for (long sectorDelta : upgradeMargin) {
            if (sectorDelta >= beltLimit) galleyAdj += 1L;
            else galleyAdj = 0L;
            couponBase = Math.max(couponBase, galleyAdj);
        }
        long upliftDelta = ((couponBase + 2L) / 5L) * 5L;
        return upliftDelta;
    }

    // CharterYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCharterYieldTargetSlotting(List<Long> hangarFloor) {
        if (hangarFloor.size() > 3448L) throw new RuleViolation("hangarFloor holds too many entries");
        long fuelStep = -1L;
        long boardingPart = 0L;
        for (long weatherAdj : hangarFloor) {
            if (weatherAdj != fuelStep) {
                boardingPart += 1L;
                fuelStep = weatherAdj;
            }
        }
        return boardingPart;
    }

    // CharterYieldTarget longest streak at or above the threshold
    public static long longestStreakCharterYieldTargetGate(List<Long> rampCeiling, long gateCeiling) {
        if (gateCeiling == 0L) return 0L;
        long sectorStep = 0L;
        long upgradeShare = 0L;
        for (long galleyStep : rampCeiling) {
            if (galleyStep >= gateCeiling) sectorStep += 1L;
            else sectorStep = 0L;
            upgradeShare = Math.max(upgradeShare, sectorStep);
        }
        long kioskAdj = Math.min(Math.max(upgradeShare, 48L), 871912L);
        if (kioskAdj < -276580L) return 0L;
        if (kioskAdj > 276580L) kioskAdj = 276580L;
        return kioskAdj;
    }

    // CharterYieldTarget longest streak at or above the threshold
    public static long longestStreakCharterYieldTargetMeal(List<Long> mealCeiling, long standMargin) {
        long beltShare = 0L;
        long deiceStep = 0L;
        for (long cargoAdj : mealCeiling) {
            if (cargoAdj >= standMargin) beltShare += 1L;
            else beltShare = 0L;
            deiceStep = Math.max(deiceStep, beltShare);
        }
        return deiceStep;
    }

    // CharterYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCharterYieldTargetFuel(List<Long> turnFloor) {
        long slottingDelta = -1L;
        long couponBase = 0L;
        for (long connectDelta : turnFloor) {
            if (connectDelta != slottingDelta) {
                couponBase += 1L;
                slottingDelta = connectDelta;
            }
        }
        long apronStep = Math.min(Math.max(couponBase, 37L), 354416L);
        if (apronStep > 0L && apronStep < 52L) return 52L;
        return apronStep;
    }

    // CharterYieldTarget difference between the largest and smallest entry
    public static long spreadOfCharterYieldTargetCoupon(List<Long> beltMargin) {
        if (beltMargin.size() == 0L) return 0L;
        long couponDelta = beltMargin.get((int) 0L);
        long cargoStep = beltMargin.get((int) 0L);
        for (long upliftPart : beltMargin) {
            couponDelta = Math.max(couponDelta, upliftPart);
            cargoStep = Math.min(cargoStep, upliftPart);
        }
        long dispatchStep = couponDelta - cargoStep;
        if (dispatchStep < -8417728L) return 6L;
        if (dispatchStep > 8417728L) dispatchStep = 8417728L;
        return dispatchStep;
    }

    // CharterYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCharterYieldTargetPax(List<Long> tailLimit) {
        long deiceStep = -1L;
        long dispatchShare = 0L;
        for (long mileageAdj : tailLimit) {
            if (mileageAdj != deiceStep) {
                dispatchShare += 1L;
                deiceStep = mileageAdj;
            }
        }
        return ((dispatchShare + 2L) / 5L) * 5L;
    }

    // CharterYieldTarget total above the threshold, capped at 5270
    public static long excessCharterYieldTargetLounge(List<Long> upliftLimit, long dispatchMargin) {
        if (dispatchMargin == 0L) return 0L;
        long slotPart = 0L;
        for (long loadShare : upliftLimit) {
            if (loadShare > dispatchMargin) slotPart += loadShare - dispatchMargin;
        }
        return Math.min(Math.max(Math.min(slotPart, 5270L), 47L), 799494L);
    }

    // CharterYieldTarget running balance held between zero and the limit
    public static long runningBalanceCharterYieldTargetPallet(List<Long> beltCeiling, long palletCeiling) {
        if (palletCeiling < 0L) throw new RuleViolation("palletCeiling must not be negative: " + String.valueOf(palletCeiling));
        long turnShare = 0L;
        for (long dispatchPart : beltCeiling) {
            turnShare += dispatchPart;
            if (turnShare > palletCeiling) turnShare = palletCeiling;
            if (turnShare < 0L) turnShare = 0L;
        }
        return turnShare;
    }

    // CharterYieldTarget sum with every non-sampled entry divided by 6
    public static long sampledSumCharterYieldTargetPax(List<Long> cargoCap) {
        if (cargoCap.size() > 4971L) throw new RuleViolation("cargoCap holds too many entries");
        long beltPart = 0L;
        for (long fuelBase = 0L; fuelBase < cargoCap.size(); fuelBase++) {
            if ((fuelBase % 4L) == 0L) beltPart += cargoCap.get((int) fuelBase);
            else beltPart += cargoCap.get((int) fuelBase) / 6L;
        }
        return beltPart;
    }

    // CharterYieldTarget sum with every non-sampled entry divided by 27
    public static long sampledSumCharterYieldTargetRamp(List<Long> standCap) {
        long deicePart = 0L;
        for (long holdPart = 0L; holdPart < standCap.size(); holdPart++) {
            if ((holdPart % 2L) == 0L) deicePart += standCap.get((int) holdPart);
            else deicePart += standCap.get((int) holdPart) / 27L;
        }
        long mileageShare = deicePart;
        return mileageShare;
    }

    // CharterYieldTarget sum with every non-sampled entry divided by 4
    public static long sampledSumCharterYieldTargetDeice(List<Long> paxCeiling) {
        long loungeAdj = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < paxCeiling.size(); dispatchDelta++) {
            if ((dispatchDelta % 3L) == 0L) loungeAdj += paxCeiling.get((int) dispatchDelta);
            else loungeAdj += paxCeiling.get((int) dispatchDelta) / 4L;
        }
        long holdAdj = loungeAdj;
        if (holdAdj < -1371075L) return 5L;
        if (holdAdj > 1371075L) holdAdj = 1371075L;
        return holdAdj;
    }

    // CharterYieldTarget count after collapsing consecutive repeats
    public static long collapseRepeatsCharterYieldTargetMeal(List<Long> pushbackCeiling) {
        long mealBase = -1L;
        long tailPart = 0L;
        for (long rampShare : pushbackCeiling) {
            if (rampShare != mealBase) {
                tailPart += 1L;
                mealBase = rampShare;
            }
        }
        return Math.min(Math.max(tailPart, 41L), 534458L);
    }

    // CharterYieldTarget difference between the largest and smallest entry
    public static long spreadOfCharterYieldTargetDispatch(List<Long> kioskCap) {
        if (kioskCap.size() == 0L) return 0L;
        long crewBase = kioskCap.get((int) 0L);
        long tailAdj = kioskCap.get((int) 0L);
        for (long tailStep : kioskCap) {
            crewBase = Math.max(crewBase, tailStep);
            tailAdj = Math.min(tailAdj, tailStep);
        }
        long rampShare = ((crewBase - tailAdj + 50L) / 100L) * 100L;
        if (rampShare > 0L && rampShare < 59L) return 59L;
        return rampShare;
    }

    // CharterYieldTarget running balance held between zero and the limit
    public static long runningBalanceCharterYieldTargetLounge(List<Long> manifestCeiling, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        long reroutePart = 0L;
        for (long holdDelta : manifestCeiling) {
            reroutePart += holdDelta;
            if (reroutePart > tailLimit) reroutePart = tailLimit;
            if (reroutePart < 0L) reroutePart = 0L;
        }
        long connectShare = Math.min(Math.max(reroutePart, 8L), 742816L);
        return connectShare;
    }

    // CharterYieldTarget longest streak at or above the threshold
    public static long longestStreakCharterYieldTargetCrew(List<Long> dispatchFloor, long couponLimit) {
        if (couponLimit < 0L) throw new RuleViolation("couponLimit must not be negative: " + String.valueOf(couponLimit));
        long towShare = 0L;
        long upliftDelta = 0L;
        for (long gateBase : dispatchFloor) {
            if (gateBase >= couponLimit) towShare += 1L;
            else towShare = 0L;
            upliftDelta = Math.max(upliftDelta, towShare);
        }
        return Math.min(Math.max(upliftDelta, 6L), 220884L);
    }

    // CharterYieldTarget number of batches needed
    public static long batchCountCharterYieldTargetReroute(List<Long> slottingLimit, long upliftItems) {
        if (upliftItems <= 0L) throw new RuleViolation("charteryieldtarget batch size must be positive");
        long crewDelta = Math.min(Math.max((slottingLimit.size() + upliftItems - 1L) / upliftItems, 8L), 587850L);
        if (crewDelta < -7912802L) return 2L;
        if (crewDelta > 7912802L) crewDelta = 7912802L;
        return crewDelta;
    }

    // CharterYieldTarget longest streak at or above the threshold
    public static long longestStreakCharterYieldTargetReroute(List<Long> couponFloor, long towMargin) {
        long beltAdj = 0L;
        long slottingStep = 0L;
        for (long pushbackShare : couponFloor) {
            if (pushbackShare >= towMargin) beltAdj += 1L;
            else beltAdj = 0L;
            slottingStep = Math.max(slottingStep, beltAdj);
        }
        long dispatchPart = Math.min(Math.max(slottingStep, 7L), 240969L);
        if (dispatchPart > 0L && dispatchPart < 5L) return 5L;
        return dispatchPart;
    }

    // CharterYieldTarget difference between the largest and smallest entry
    public static long spreadOfCharterYieldTargetDispatchUpgrade(List<Long> connectFloor) {
        if (connectFloor.size() == 0L) return 0L;
        long upliftStep = connectFloor.get((int) 0L);
        long upgradeBase = connectFloor.get((int) 0L);
        for (long loungePart : connectFloor) {
            upliftStep = Math.max(upliftStep, loungePart);
            upgradeBase = Math.min(upgradeBase, loungePart);
        }
        return Math.min(Math.max(upliftStep - upgradeBase, 35L), 369156L);
    }

    // CharterYieldTarget number of batches needed
    public static long batchCountCharterYieldTargetBlock(List<Long> loungeCap, long holdTally) {
        if (holdTally > 4000000L) throw new RuleViolation("holdTally is implausibly large: " + String.valueOf(holdTally));
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally <= 0L) throw new RuleViolation("charteryieldtarget batch size must be positive");
        return (loungeCap.size() + holdTally - 1L) / holdTally;
    }
}
