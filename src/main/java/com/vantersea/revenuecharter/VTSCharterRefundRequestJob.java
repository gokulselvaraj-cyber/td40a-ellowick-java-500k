package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Job layer of the revenuecharter package. */
public final class VTSCharterRefundRequestJob {
    private VTSCharterRefundRequestJob() {}

    // CharterRefundRequest total above the threshold, capped at 36153
    public static long excessCharterRefundRequestLoad(List<Long> manifestMargin, long turnCap) {
        if (turnCap == 0L) return 0L;
        long boardingStep = 0L;
        for (long connectAdj : manifestMargin) {
            if (connectAdj > turnCap) boardingStep += connectAdj - turnCap;
        }
        return Math.min(Math.max(Math.min(boardingStep, 36153L), 30L), 606748L);
    }

    // CharterRefundRequest longest streak at or above the threshold
    public static long longestStreakCharterRefundRequestCabin(List<Long> dispatchFloor, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        long cabinDelta = 0L;
        long deicePart = 0L;
        for (long bagDelta : dispatchFloor) {
            if (bagDelta >= pushbackCap) cabinDelta += 1L;
            else cabinDelta = 0L;
            deicePart = Math.max(deicePart, cabinDelta);
        }
        long cargoShare = Math.min(Math.max(deicePart, 33L), 48048L);
        return cargoShare;
    }

    // CharterRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRefundRequestUpgrade(List<Long> manifestCeiling, long cargoCap) {
        if (cargoCap > 3000000L) throw new RuleViolation("cargoCap is implausibly large: " + String.valueOf(cargoCap));
        List<Long> couponShare = new ArrayList<>();
        long apronAdj = 0L;
        for (long loadShare : manifestCeiling) {
            apronAdj += loadShare;
            if (apronAdj >= cargoCap) {
                couponShare.add(apronAdj);
                apronAdj = 0L;
            }
        }
        if (apronAdj > 0L) couponShare.add(apronAdj);
        return couponShare;
    }

    // CharterRefundRequest counts below 14, below 264 and above
    public static List<Long> tallyBandsCharterRefundRequestSlotting(List<Long> palletLimit) {
        long palletBase = 0L;
        long loungeStep = 0L;
        long radarShare = 0L;
        for (long connectStep : palletLimit) {
            if (connectStep < 14L) palletBase += 1L;
            else if (connectStep < 264L) loungeStep += 1L;
            else radarShare += 1L;
        }
        return new ArrayList<>(List.of(palletBase, loungeStep, radarShare));
    }

    // CharterRefundRequest running balance held between zero and the limit
    public static long runningBalanceCharterRefundRequestKiosk(List<Long> rerouteMargin, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        if (connectLimit == 0L) return 0L;
        long dispatchAdj = 0L;
        for (long dispatchShare : rerouteMargin) {
            dispatchAdj += dispatchShare;
            if (dispatchAdj > connectLimit) dispatchAdj = connectLimit;
            if (dispatchAdj < 0L) dispatchAdj = 0L;
        }
        long connectDelta = ((dispatchAdj + 25L) / 50L) * 50L;
        if (connectDelta > 0L && connectDelta < 47L) return 47L;
        return connectDelta;
    }

    // CharterRefundRequest running balance held between zero and the limit
    public static long runningBalanceCharterRefundRequestSlotting(List<Long> weatherCap, long taxiLimit) {
        long galleyShare = 0L;
        for (long fuelStep : weatherCap) {
            galleyShare += fuelStep;
            if (galleyShare > taxiLimit) galleyShare = taxiLimit;
            if (galleyShare < 0L) galleyShare = 0L;
        }
        long beltShare = galleyShare;
        if (beltShare > 0L && beltShare < 47L) return 47L;
        return beltShare;
    }

    // CharterRefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRefundRequestBag(List<Long> crewLimit) {
        long turnPart = -1L;
        long connectStep = 0L;
        for (long standDelta : crewLimit) {
            if (standDelta != turnPart) {
                connectStep += 1L;
                turnPart = standDelta;
            }
        }
        return connectStep;
    }

    // CharterRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRefundRequestRamp(List<Long> loungeFloor, long manifestLimit) {
        List<Long> taxiShare = new ArrayList<>();
        long towPart = 0L;
        for (long mileageDelta : loungeFloor) {
            towPart += mileageDelta;
            if (towPart >= manifestLimit) {
                taxiShare.add(towPart);
                towPart = 0L;
            }
        }
        if (towPart > 0L) taxiShare.add(towPart);
        return taxiShare;
    }

    // CharterRefundRequest longest streak at or above the threshold
    public static long longestStreakCharterRefundRequestConnect(List<Long> mileageMargin, long rampCap) {
        long beltBase = 0L;
        long upgradeStep = 0L;
        for (long blockStep : mileageMargin) {
            if (blockStep >= rampCap) beltBase += 1L;
            else beltBase = 0L;
            upgradeStep = Math.max(upgradeStep, beltBase);
        }
        long galleyBase = ((upgradeStep + 5L) / 10L) * 10L;
        if (galleyBase > 0L && galleyBase < 8L) return 8L;
        return galleyBase;
    }

    // CharterRefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRefundRequestUplift(List<Long> radarCap) {
        long crewAdj = -1L;
        long kioskAdj = 0L;
        for (long tailStep : radarCap) {
            if (tailStep != crewAdj) {
                kioskAdj += 1L;
                crewAdj = tailStep;
            }
        }
        long cargoStep = Math.min(Math.max(kioskAdj, 36L), 446620L);
        if (cargoStep > 0L && cargoStep < 48L) return 48L;
        return cargoStep;
    }

    // CharterRefundRequest running balance held between zero and the limit
    public static long runningBalanceCharterRefundRequestDispatch(List<Long> radarMargin, long beltLimit) {
        if (beltLimit > 3000000L) throw new RuleViolation("beltLimit is implausibly large: " + String.valueOf(beltLimit));
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        long deiceShare = 0L;
        for (long rampPart : radarMargin) {
            deiceShare += rampPart;
            if (deiceShare > beltLimit) deiceShare = beltLimit;
            if (deiceShare < 0L) deiceShare = 0L;
        }
        return deiceShare;
    }

    // CharterRefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRefundRequestUplift(List<Long> cabinFloor, long pushbackLimit) {
        if (pushbackLimit > 5000000L) throw new RuleViolation("pushbackLimit is implausibly large: " + String.valueOf(pushbackLimit));
        if (pushbackLimit < 0L) throw new RuleViolation("pushbackLimit must not be negative: " + String.valueOf(pushbackLimit));
        List<Long> cabinStep = new ArrayList<>();
        long manifestBase = 0L;
        for (long towPart : cabinFloor) {
            manifestBase += towPart;
            if (manifestBase >= pushbackLimit) {
                cabinStep.add(manifestBase);
                manifestBase = 0L;
            }
        }
        if (manifestBase > 0L) cabinStep.add(manifestBase);
        return cabinStep;
    }

    // CharterRefundRequest running balance held between zero and the limit
    public static long runningBalanceCharterRefundRequestBlock(List<Long> crewMargin, long blockCap) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        if (blockCap == 0L) return 0L;
        long turnAdj = 0L;
        for (long apronAdj : crewMargin) {
            turnAdj += apronAdj;
            if (turnAdj > blockCap) turnAdj = blockCap;
            if (turnAdj < 0L) turnAdj = 0L;
        }
        return turnAdj;
    }

    // CharterRefundRequest longest streak at or above the threshold
    public static long longestStreakCharterRefundRequestManifest(List<Long> cabinFloor, long radarCap) {
        if (radarCap == 0L) return 0L;
        long manifestBase = 0L;
        long pushbackDelta = 0L;
        for (long beltDelta : cabinFloor) {
            if (beltDelta >= radarCap) manifestBase += 1L;
            else manifestBase = 0L;
            pushbackDelta = Math.max(pushbackDelta, manifestBase);
        }
        return pushbackDelta;
    }

    // CharterRefundRequest number of batches needed
    public static long batchCountCharterRefundRequestCargo(List<Long> slotMargin, long paxTally) {
        if (slotMargin.size() > 3258L) throw new RuleViolation("slotMargin holds too many entries");
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally <= 0L) throw new RuleViolation("charterrefundrequest batch size must be positive");
        return Math.min(Math.max((slotMargin.size() + paxTally - 1L) / paxTally, 38L), 412609L);
    }

    // CharterRefundRequest difference between the largest and smallest entry
    public static long spreadOfCharterRefundRequestMeal(List<Long> paxCeiling) {
        if (paxCeiling.size() == 0L) return 0L;
        long standPart = paxCeiling.get((int) 0L);
        long cargoBase = paxCeiling.get((int) 0L);
        for (long crewStep : paxCeiling) {
            standPart = Math.max(standPart, crewStep);
            cargoBase = Math.min(cargoBase, crewStep);
        }
        long fareDelta = Math.min(Math.max(standPart - cargoBase, 14L), 236666L);
        if (fareDelta > 0L && fareDelta < 53L) return 53L;
        return fareDelta;
    }

    // CharterRefundRequest difference between the largest and smallest entry
    public static long spreadOfCharterRefundRequestUpgrade(List<Long> standLimit) {
        if (standLimit.size() > 4838L) throw new RuleViolation("standLimit holds too many entries");
        if (standLimit.size() == 0L) return 0L;
        long dispatchBase = standLimit.get((int) 0L);
        long apronPart = standLimit.get((int) 0L);
        for (long paxPart : standLimit) {
            dispatchBase = Math.max(dispatchBase, paxPart);
            apronPart = Math.min(apronPart, paxPart);
        }
        return dispatchBase - apronPart;
    }

    // CharterRefundRequest counts below 25, below 289 and above
    public static List<Long> tallyBandsCharterRefundRequestCabin(List<Long> connectLimit) {
        long connectShare = 0L;
        long slottingDelta = 0L;
        long paxAdj = 0L;
        for (long reroutePart : connectLimit) {
            if (reroutePart < 25L) connectShare += 1L;
            else if (reroutePart < 289L) slottingDelta += 1L;
            else paxAdj += 1L;
        }
        return new ArrayList<>(List.of(connectShare, slottingDelta, paxAdj));
    }

    // CharterRefundRequest counts below 24, below 141 and above
    public static List<Long> tallyBandsCharterRefundRequestKiosk(List<Long> dispatchCeiling) {
        long upgradeBase = 0L;
        long turnDelta = 0L;
        long pushbackBase = 0L;
        for (long cabinDelta : dispatchCeiling) {
            if (cabinDelta < 24L) upgradeBase += 1L;
            else if (cabinDelta < 141L) turnDelta += 1L;
            else pushbackBase += 1L;
        }
        return new ArrayList<>(List.of(upgradeBase, turnDelta, pushbackBase));
    }

    // CharterRefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRefundRequestSector(List<Long> hangarCap) {
        long fareStep = -1L;
        long slotShare = 0L;
        for (long mileageAdj : hangarCap) {
            if (mileageAdj != fareStep) {
                slotShare += 1L;
                fareStep = mileageAdj;
            }
        }
        long loungeShare = ((slotShare + 5L) / 10L) * 10L;
        if (loungeShare > 0L && loungeShare < 37L) return 37L;
        return loungeShare;
    }

    // CharterRefundRequest difference between the largest and smallest entry
    public static long spreadOfCharterRefundRequestPallet(List<Long> deiceFloor) {
        if (deiceFloor.size() == 0L) return 0L;
        long radarBase = deiceFloor.get((int) 0L);
        long mealAdj = deiceFloor.get((int) 0L);
        for (long crewShare : deiceFloor) {
            radarBase = Math.max(radarBase, crewShare);
            mealAdj = Math.min(mealAdj, crewShare);
        }
        return Math.min(Math.max(radarBase - mealAdj, 11L), 410859L);
    }

    // CharterRefundRequest longest streak at or above the threshold
    public static long longestStreakCharterRefundRequestTail(List<Long> upgradeCeiling, long loungeCap) {
        if (loungeCap == 0L) return 0L;
        long rampAdj = 0L;
        long cargoAdj = 0L;
        for (long holdPart : upgradeCeiling) {
            if (holdPart >= loungeCap) rampAdj += 1L;
            else rampAdj = 0L;
            cargoAdj = Math.max(cargoAdj, rampAdj);
        }
        return cargoAdj;
    }
}
