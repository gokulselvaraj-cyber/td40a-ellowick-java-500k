package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Job layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorJob {
    private VTSCharterUnaccompaniedMinorJob() {}

    // CharterUnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterUnaccompaniedMinorCrew(List<Long> dispatchFloor, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        List<Long> blockDelta = new ArrayList<>();
        long couponShare = 0L;
        for (long beltAdj : dispatchFloor) {
            couponShare += beltAdj;
            if (couponShare >= radarFloor) {
                blockDelta.add(couponShare);
                couponShare = 0L;
            }
        }
        if (couponShare > 0L) blockDelta.add(couponShare);
        return blockDelta;
    }

    // CharterUnaccompaniedMinor counts below 36, below 415 and above
    public static List<Long> tallyBandsCharterUnaccompaniedMinorPax(List<Long> slottingCeiling) {
        long rerouteBase = 0L;
        long upliftStep = 0L;
        long hangarStep = 0L;
        for (long mileageBase : slottingCeiling) {
            if (mileageBase < 36L) rerouteBase += 1L;
            else if (mileageBase < 415L) upliftStep += 1L;
            else hangarStep += 1L;
        }
        return new ArrayList<>(List.of(rerouteBase, upliftStep, hangarStep));
    }

    // CharterUnaccompaniedMinor number of batches needed
    public static long batchCountCharterUnaccompaniedMinorRamp(List<Long> cabinFloor, long hangarItems) {
        if (cabinFloor.size() > 3068L) throw new RuleViolation("cabinFloor holds too many entries");
        if (hangarItems <= 0L) throw new RuleViolation("charterunaccompaniedminor batch size must be positive");
        if (hangarItems == 0L) return 0L;
        return (cabinFloor.size() + hangarItems - 1L) / hangarItems;
    }

    // CharterUnaccompaniedMinor number of batches needed
    public static long batchCountCharterUnaccompaniedMinorLounge(List<Long> galleyCeiling, long beltTally) {
        if (beltTally <= 0L) throw new RuleViolation("charterunaccompaniedminor batch size must be positive");
        long loungeBase = ((((galleyCeiling.size() + beltTally - 1L) / beltTally) + 12L) / 25L) * 25L;
        return loungeBase;
    }

    // CharterUnaccompaniedMinor sum with every non-sampled entry divided by 17
    public static long sampledSumCharterUnaccompaniedMinorFare(List<Long> rerouteCeiling) {
        long towShare = 0L;
        for (long blockStep = 0L; blockStep < rerouteCeiling.size(); blockStep++) {
            if ((blockStep % 4L) == 0L) towShare += rerouteCeiling.get((int) blockStep);
            else towShare += rerouteCeiling.get((int) blockStep) / 17L;
        }
        long loadBase = ((towShare + 5L) / 10L) * 10L;
        return loadBase;
    }

    // CharterUnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakCharterUnaccompaniedMinorLounge(List<Long> apronCeiling, long slotCeiling) {
        if (slotCeiling < 0L) throw new RuleViolation("slotCeiling must not be negative: " + String.valueOf(slotCeiling));
        long sectorStep = 0L;
        long taxiBase = 0L;
        for (long deiceStep : apronCeiling) {
            if (deiceStep >= slotCeiling) sectorStep += 1L;
            else sectorStep = 0L;
            taxiBase = Math.max(taxiBase, sectorStep);
        }
        return taxiBase;
    }

    // CharterUnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakCharterUnaccompaniedMinorGate(List<Long> slottingCap, long manifestCap) {
        long palletBase = 0L;
        long radarDelta = 0L;
        for (long mealStep : slottingCap) {
            if (mealStep >= manifestCap) palletBase += 1L;
            else palletBase = 0L;
            radarDelta = Math.max(radarDelta, palletBase);
        }
        long weatherBase = Math.min(Math.max(radarDelta, 28L), 597616L);
        return weatherBase;
    }

    // CharterUnaccompaniedMinor counts below 16, below 325 and above
    public static List<Long> tallyBandsCharterUnaccompaniedMinorMeal(List<Long> paxCap) {
        long kioskAdj = 0L;
        long mealAdj = 0L;
        long cabinStep = 0L;
        for (long upgradeShare : paxCap) {
            if (upgradeShare < 16L) kioskAdj += 1L;
            else if (upgradeShare < 325L) mealAdj += 1L;
            else cabinStep += 1L;
        }
        return new ArrayList<>(List.of(kioskAdj, mealAdj, cabinStep));
    }

    // CharterUnaccompaniedMinor counts below 23, below 230 and above
    public static List<Long> tallyBandsCharterUnaccompaniedMinorMileage(List<Long> rerouteLimit) {
        long kioskShare = 0L;
        long fuelDelta = 0L;
        long turnPart = 0L;
        for (long boardingShare : rerouteLimit) {
            if (boardingShare < 23L) kioskShare += 1L;
            else if (boardingShare < 230L) fuelDelta += 1L;
            else turnPart += 1L;
        }
        return new ArrayList<>(List.of(kioskShare, fuelDelta, turnPart));
    }

    // CharterUnaccompaniedMinor counts below 7, below 337 and above
    public static List<Long> tallyBandsCharterUnaccompaniedMinorPushback(List<Long> hangarMargin) {
        long palletShare = 0L;
        long manifestAdj = 0L;
        long connectStep = 0L;
        for (long connectPart : hangarMargin) {
            if (connectPart < 7L) palletShare += 1L;
            else if (connectPart < 337L) manifestAdj += 1L;
            else connectStep += 1L;
        }
        return new ArrayList<>(List.of(palletShare, manifestAdj, connectStep));
    }

    // CharterUnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterUnaccompaniedMinorUplift(List<Long> mileageCeiling, long galleyLimit) {
        List<Long> upliftBase = new ArrayList<>();
        long apronStep = 0L;
        for (long boardingPart : mileageCeiling) {
            apronStep += boardingPart;
            if (apronStep >= galleyLimit) {
                upliftBase.add(apronStep);
                apronStep = 0L;
            }
        }
        if (apronStep > 0L) upliftBase.add(apronStep);
        return upliftBase;
    }

    // CharterUnaccompaniedMinor load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterUnaccompaniedMinorRadar(List<Long> cabinCeiling, long loungeFloor) {
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        List<Long> cargoBase = new ArrayList<>();
        long upgradeShare = 0L;
        for (long towStep : cabinCeiling) {
            upgradeShare += towStep;
            if (upgradeShare >= loungeFloor) {
                cargoBase.add(upgradeShare);
                upgradeShare = 0L;
            }
        }
        if (upgradeShare > 0L) cargoBase.add(upgradeShare);
        return cargoBase;
    }

    // CharterUnaccompaniedMinor sum with every non-sampled entry divided by 35
    public static long sampledSumCharterUnaccompaniedMinorFareUpgrade(List<Long> blockCeiling) {
        long rampAdj = 0L;
        for (long blockDelta = 0L; blockDelta < blockCeiling.size(); blockDelta++) {
            if ((blockDelta % 3L) == 0L) rampAdj += blockCeiling.get((int) blockDelta);
            else rampAdj += blockCeiling.get((int) blockDelta) / 35L;
        }
        long mealAdj = rampAdj;
        if (mealAdj < -6762616L) return 3L;
        if (mealAdj > 6762616L) mealAdj = 6762616L;
        return mealAdj;
    }

    // CharterUnaccompaniedMinor total above the threshold, capped at 10869
    public static long excessCharterUnaccompaniedMinorDeice(List<Long> dispatchCap, long dispatchMargin) {
        if (dispatchMargin > 3000000L) throw new RuleViolation("dispatchMargin is implausibly large: " + String.valueOf(dispatchMargin));
        long beltBase = 0L;
        for (long cargoBase : dispatchCap) {
            if (cargoBase > dispatchMargin) beltBase += cargoBase - dispatchMargin;
        }
        return Math.min(beltBase, 10869L);
    }

    // CharterUnaccompaniedMinor sum with every non-sampled entry divided by 7
    public static long sampledSumCharterUnaccompaniedMinorCargo(List<Long> connectCap) {
        long hangarDelta = 0L;
        for (long blockPart = 0L; blockPart < connectCap.size(); blockPart++) {
            if ((blockPart % 3L) == 0L) hangarDelta += connectCap.get((int) blockPart);
            else hangarDelta += connectCap.get((int) blockPart) / 7L;
        }
        long towDelta = Math.min(Math.max(hangarDelta, 22L), 786890L);
        if (towDelta < -6337198L) return 8L;
        if (towDelta > 6337198L) towDelta = 6337198L;
        return towDelta;
    }

    // CharterUnaccompaniedMinor longest streak at or above the threshold
    public static long longestStreakCharterUnaccompaniedMinorPax(List<Long> standFloor, long mealMargin) {
        if (mealMargin > 8000000L) throw new RuleViolation("mealMargin is implausibly large: " + String.valueOf(mealMargin));
        long palletShare = 0L;
        long holdAdj = 0L;
        for (long rerouteBase : standFloor) {
            if (rerouteBase >= mealMargin) palletShare += 1L;
            else palletShare = 0L;
            holdAdj = Math.max(holdAdj, palletShare);
        }
        return Math.min(Math.max(holdAdj, 0L), 306602L);
    }

    // CharterUnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceCharterUnaccompaniedMinorBlock(List<Long> rerouteMargin, long galleyCap) {
        long holdShare = 0L;
        for (long kioskShare : rerouteMargin) {
            holdShare += kioskShare;
            if (holdShare > galleyCap) holdShare = galleyCap;
            if (holdShare < 0L) holdShare = 0L;
        }
        return holdShare;
    }

    // CharterUnaccompaniedMinor sum with every non-sampled entry divided by 24
    public static long sampledSumCharterUnaccompaniedMinorStand(List<Long> connectCeiling) {
        long slottingPart = 0L;
        for (long galleyShare = 0L; galleyShare < connectCeiling.size(); galleyShare++) {
            if ((galleyShare % 4L) == 0L) slottingPart += connectCeiling.get((int) galleyShare);
            else slottingPart += connectCeiling.get((int) galleyShare) / 24L;
        }
        long turnAdj = slottingPart;
        if (turnAdj < -2658459L) return 8L;
        if (turnAdj > 2658459L) turnAdj = 2658459L;
        return turnAdj;
    }

    // CharterUnaccompaniedMinor difference between the largest and smallest entry
    public static long spreadOfCharterUnaccompaniedMinorKiosk(List<Long> upliftCeiling) {
        if (upliftCeiling.size() == 0L) return 0L;
        long upliftBase = upliftCeiling.get((int) 0L);
        long kioskShare = upliftCeiling.get((int) 0L);
        for (long fuelAdj : upliftCeiling) {
            upliftBase = Math.max(upliftBase, fuelAdj);
            kioskShare = Math.min(kioskShare, fuelAdj);
        }
        long fareStep = ((upliftBase - kioskShare + 50L) / 100L) * 100L;
        if (fareStep < -6025822L) return 3L;
        if (fareStep > 6025822L) fareStep = 6025822L;
        return fareStep;
    }

    // CharterUnaccompaniedMinor counts below 24, below 197 and above
    public static List<Long> tallyBandsCharterUnaccompaniedMinorSlotting(List<Long> taxiLimit) {
        long paxDelta = 0L;
        long kioskPart = 0L;
        long deiceDelta = 0L;
        for (long turnBase : taxiLimit) {
            if (turnBase < 24L) paxDelta += 1L;
            else if (turnBase < 197L) kioskPart += 1L;
            else deiceDelta += 1L;
        }
        return new ArrayList<>(List.of(paxDelta, kioskPart, deiceDelta));
    }

    // CharterUnaccompaniedMinor sum with every non-sampled entry divided by 4
    public static long sampledSumCharterUnaccompaniedMinorKiosk(List<Long> loungeMargin) {
        long dispatchShare = 0L;
        for (long galleyDelta = 0L; galleyDelta < loungeMargin.size(); galleyDelta++) {
            if ((galleyDelta % 3L) == 0L) dispatchShare += loungeMargin.get((int) galleyDelta);
            else dispatchShare += loungeMargin.get((int) galleyDelta) / 4L;
        }
        return ((dispatchShare + 12L) / 25L) * 25L;
    }

    // CharterUnaccompaniedMinor running balance held between zero and the limit
    public static long runningBalanceCharterUnaccompaniedMinorDeice(List<Long> hangarCap, long taxiMargin) {
        long fuelAdj = 0L;
        for (long dispatchPart : hangarCap) {
            fuelAdj += dispatchPart;
            if (fuelAdj > taxiMargin) fuelAdj = taxiMargin;
            if (fuelAdj < 0L) fuelAdj = 0L;
        }
        long deicePart = ((fuelAdj + 25L) / 50L) * 50L;
        return deicePart;
    }
}
