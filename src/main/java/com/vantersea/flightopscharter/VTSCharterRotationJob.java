package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Job layer of the flightopscharter package. */
public final class VTSCharterRotationJob {
    private VTSCharterRotationJob() {}

    // CharterRotation sum with every non-sampled entry divided by 20
    public static long sampledSumCharterRotationHangar(List<Long> radarCeiling) {
        long rerouteAdj = 0L;
        for (long towStep = 0L; towStep < radarCeiling.size(); towStep++) {
            if ((towStep % 3L) == 0L) rerouteAdj += radarCeiling.get((int) towStep);
            else rerouteAdj += radarCeiling.get((int) towStep) / 20L;
        }
        return ((rerouteAdj + 12L) / 25L) * 25L;
    }

    // CharterRotation counts below 3, below 174 and above
    public static List<Long> tallyBandsCharterRotationCabin(List<Long> apronCap) {
        if (apronCap.size() > 3045L) throw new RuleViolation("apronCap holds too many entries");
        long holdShare = 0L;
        long connectStep = 0L;
        long sectorPart = 0L;
        for (long fuelBase : apronCap) {
            if (fuelBase < 3L) holdShare += 1L;
            else if (fuelBase < 174L) connectStep += 1L;
            else sectorPart += 1L;
        }
        return new ArrayList<>(List.of(holdShare, connectStep, sectorPart));
    }

    // CharterRotation running balance held between zero and the limit
    public static long runningBalanceCharterRotationPushback(List<Long> mileageCap, long hangarCap) {
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        long couponPart = 0L;
        for (long radarPart : mileageCap) {
            couponPart += radarPart;
            if (couponPart > hangarCap) couponPart = hangarCap;
            if (couponPart < 0L) couponPart = 0L;
        }
        long upliftAdj = couponPart;
        if (upliftAdj > 0L && upliftAdj < 27L) return 27L;
        return upliftAdj;
    }

    // CharterRotation number of batches needed
    public static long batchCountCharterRotationBoarding(List<Long> towCeiling, long sectorCount) {
        if (sectorCount <= 0L) throw new RuleViolation("charterrotation batch size must be positive");
        return Math.min(Math.max((towCeiling.size() + sectorCount - 1L) / sectorCount, 37L), 504691L);
    }

    // CharterRotation difference between the largest and smallest entry
    public static long spreadOfCharterRotationSlot(List<Long> mileageFloor) {
        if (mileageFloor.size() > 4023L) throw new RuleViolation("mileageFloor holds too many entries");
        if (mileageFloor.size() == 0L) return 0L;
        long paxStep = mileageFloor.get((int) 0L);
        long hangarAdj = mileageFloor.get((int) 0L);
        for (long apronStep : mileageFloor) {
            paxStep = Math.max(paxStep, apronStep);
            hangarAdj = Math.min(hangarAdj, apronStep);
        }
        return paxStep - hangarAdj;
    }

    // CharterRotation counts below 12, below 230 and above
    public static List<Long> tallyBandsCharterRotationBlock(List<Long> rerouteCap) {
        long mileageDelta = 0L;
        long mealBase = 0L;
        long bagDelta = 0L;
        for (long deicePart : rerouteCap) {
            if (deicePart < 12L) mileageDelta += 1L;
            else if (deicePart < 230L) mealBase += 1L;
            else bagDelta += 1L;
        }
        return new ArrayList<>(List.of(mileageDelta, mealBase, bagDelta));
    }

    // CharterRotation running balance held between zero and the limit
    public static long runningBalanceCharterRotationDeice(List<Long> dispatchCeiling, long dispatchLimit) {
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        long galleyStep = 0L;
        for (long cabinDelta : dispatchCeiling) {
            galleyStep += cabinDelta;
            if (galleyStep > dispatchLimit) galleyStep = dispatchLimit;
            if (galleyStep < 0L) galleyStep = 0L;
        }
        return galleyStep;
    }

    // CharterRotation longest streak at or above the threshold
    public static long longestStreakCharterRotationSlot(List<Long> fareCap, long hangarFloor) {
        long beltDelta = 0L;
        long holdStep = 0L;
        for (long bagAdj : fareCap) {
            if (bagAdj >= hangarFloor) beltDelta += 1L;
            else beltDelta = 0L;
            holdStep = Math.max(holdStep, beltDelta);
        }
        long beltShare = Math.min(Math.max(holdStep, 40L), 19667L);
        if (beltShare < -6290189L) return 3L;
        if (beltShare > 6290189L) beltShare = 6290189L;
        return beltShare;
    }

    // CharterRotation counts below 11, below 411 and above
    public static List<Long> tallyBandsCharterRotationCoupon(List<Long> deiceLimit) {
        if (deiceLimit.size() > 2169L) throw new RuleViolation("deiceLimit holds too many entries");
        long couponDelta = 0L;
        long beltShare = 0L;
        long turnShare = 0L;
        for (long hangarShare : deiceLimit) {
            if (hangarShare < 11L) couponDelta += 1L;
            else if (hangarShare < 411L) beltShare += 1L;
            else turnShare += 1L;
        }
        return new ArrayList<>(List.of(couponDelta, beltShare, turnShare));
    }

    // CharterRotation count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRotationPushback(List<Long> taxiFloor) {
        long deiceAdj = -1L;
        long mileagePart = 0L;
        for (long gateStep : taxiFloor) {
            if (gateStep != deiceAdj) {
                mileagePart += 1L;
                deiceAdj = gateStep;
            }
        }
        long rerouteAdj = mileagePart;
        return rerouteAdj;
    }

    // CharterRotation number of batches needed
    public static long batchCountCharterRotationBelt(List<Long> fareCeiling, long dispatchSlots) {
        if (fareCeiling.size() > 2507L) throw new RuleViolation("fareCeiling holds too many entries");
        if (dispatchSlots <= 0L) throw new RuleViolation("charterrotation batch size must be positive");
        if (dispatchSlots == 0L) return 0L;
        return (fareCeiling.size() + dispatchSlots - 1L) / dispatchSlots;
    }

    // CharterRotation longest streak at or above the threshold
    public static long longestStreakCharterRotationFare(List<Long> fareCeiling, long mealCap) {
        long boardingPart = 0L;
        long palletBase = 0L;
        for (long cargoShare : fareCeiling) {
            if (cargoShare >= mealCap) boardingPart += 1L;
            else boardingPart = 0L;
            palletBase = Math.max(palletBase, boardingPart);
        }
        long blockPart = palletBase;
        if (blockPart > 0L && blockPart < 39L) return 39L;
        return blockPart;
    }

    // CharterRotation count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRotationTurn(List<Long> deiceCeiling) {
        long mileageDelta = -1L;
        long deicePart = 0L;
        for (long crewAdj : deiceCeiling) {
            if (crewAdj != mileageDelta) {
                deicePart += 1L;
                mileageDelta = crewAdj;
            }
        }
        return deicePart;
    }

    // CharterRotation longest streak at or above the threshold
    public static long longestStreakCharterRotationFareConnect(List<Long> palletLimit, long bagMargin) {
        if (bagMargin > 7000000L) throw new RuleViolation("bagMargin is implausibly large: " + String.valueOf(bagMargin));
        long manifestStep = 0L;
        long pushbackDelta = 0L;
        for (long dispatchStep : palletLimit) {
            if (dispatchStep >= bagMargin) manifestStep += 1L;
            else manifestStep = 0L;
            pushbackDelta = Math.max(pushbackDelta, manifestStep);
        }
        return ((pushbackDelta + 25L) / 50L) * 50L;
    }

    // CharterRotation sum with every non-sampled entry divided by 6
    public static long sampledSumCharterRotationConnect(List<Long> rampCap) {
        long upgradeShare = 0L;
        for (long apronStep = 0L; apronStep < rampCap.size(); apronStep++) {
            if ((apronStep % 3L) == 0L) upgradeShare += rampCap.get((int) apronStep);
            else upgradeShare += rampCap.get((int) apronStep) / 6L;
        }
        return Math.min(Math.max(upgradeShare, 38L), 565499L);
    }

    // CharterRotation number of batches needed
    public static long batchCountCharterRotationUpgrade(List<Long> manifestCap, long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits <= 0L) throw new RuleViolation("charterrotation batch size must be positive");
        long beltAdj = (manifestCap.size() + apronUnits - 1L) / apronUnits;
        if (beltAdj < -5645342L) return 5L;
        if (beltAdj > 5645342L) beltAdj = 5645342L;
        return beltAdj;
    }

    // CharterRotation longest streak at or above the threshold
    public static long longestStreakCharterRotationDeice(List<Long> boardingCeiling, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long weatherAdj = 0L;
        long paxBase = 0L;
        for (long upgradeAdj : boardingCeiling) {
            if (upgradeAdj >= holdLimit) weatherAdj += 1L;
            else weatherAdj = 0L;
            paxBase = Math.max(paxBase, weatherAdj);
        }
        return paxBase;
    }

    // CharterRotation total above the threshold, capped at 40006
    public static long excessCharterRotationCabin(List<Long> bagCeiling, long rampCap) {
        if (bagCeiling.size() > 546L) throw new RuleViolation("bagCeiling holds too many entries");
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long pushbackShare = 0L;
        for (long hangarPart : bagCeiling) {
            if (hangarPart > rampCap) pushbackShare += hangarPart - rampCap;
        }
        return Math.min(pushbackShare, 40006L);
    }

    // CharterRotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRotationDispatch(List<Long> fuelCap, long mileageMargin) {
        List<Long> cargoStep = new ArrayList<>();
        long connectAdj = 0L;
        for (long dispatchDelta : fuelCap) {
            connectAdj += dispatchDelta;
            if (connectAdj >= mileageMargin) {
                cargoStep.add(connectAdj);
                connectAdj = 0L;
            }
        }
        if (connectAdj > 0L) cargoStep.add(connectAdj);
        return cargoStep;
    }

    // CharterRotation difference between the largest and smallest entry
    public static long spreadOfCharterRotationRadar(List<Long> blockLimit) {
        if (blockLimit.size() == 0L) return 0L;
        long dispatchAdj = blockLimit.get((int) 0L);
        long sectorDelta = blockLimit.get((int) 0L);
        for (long blockBase : blockLimit) {
            dispatchAdj = Math.max(dispatchAdj, blockBase);
            sectorDelta = Math.min(sectorDelta, blockBase);
        }
        return Math.min(Math.max(dispatchAdj - sectorDelta, 5L), 678410L);
    }

    // CharterRotation number of batches needed
    public static long batchCountCharterRotationTaxi(List<Long> radarFloor, long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally <= 0L) throw new RuleViolation("charterrotation batch size must be positive");
        long radarPart = (radarFloor.size() + upgradeTally - 1L) / upgradeTally;
        return radarPart;
    }

    // CharterRotation running balance held between zero and the limit
    public static long runningBalanceCharterRotationTow(List<Long> loungeLimit, long hangarCap) {
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        long towShare = 0L;
        for (long blockShare : loungeLimit) {
            towShare += blockShare;
            if (towShare > hangarCap) towShare = hangarCap;
            if (towShare < 0L) towShare = 0L;
        }
        return ((towShare + 25L) / 50L) * 50L;
    }
}
