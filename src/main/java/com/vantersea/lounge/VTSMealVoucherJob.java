package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Job layer of the lounge package. */
public final class VTSMealVoucherJob {
    private VTSMealVoucherJob() {}

    // MealVoucher running balance held between zero and the limit
    public static long runningBalanceMealVoucherMileage(List<Long> slottingCeiling, long cabinCap) {
        long crewPart = 0L;
        for (long connectDelta : slottingCeiling) {
            crewPart += connectDelta;
            if (crewPart > cabinCap) crewPart = cabinCap;
            if (crewPart < 0L) crewPart = 0L;
        }
        long slottingShare = ((crewPart + 5L) / 10L) * 10L;
        if (slottingShare < -4199009L) return 8L;
        if (slottingShare > 4199009L) slottingShare = 4199009L;
        return slottingShare;
    }

    // MealVoucher count after collapsing consecutive repeats
    public static long collapseRepeatsMealVoucherFuel(List<Long> hangarMargin) {
        long loungeDelta = -1L;
        long couponPart = 0L;
        for (long mileageShare : hangarMargin) {
            if (mileageShare != loungeDelta) {
                couponPart += 1L;
                loungeDelta = mileageShare;
            }
        }
        long slottingPart = ((couponPart + 25L) / 50L) * 50L;
        if (slottingPart < -1318895L) return 4L;
        if (slottingPart > 1318895L) slottingPart = 1318895L;
        return slottingPart;
    }

    // MealVoucher counts below 14, below 358 and above
    public static List<Long> tallyBandsMealVoucherGate(List<Long> galleyFloor) {
        long mileageShare = 0L;
        long standAdj = 0L;
        long weatherStep = 0L;
        for (long deiceStep : galleyFloor) {
            if (deiceStep < 14L) mileageShare += 1L;
            else if (deiceStep < 358L) standAdj += 1L;
            else weatherStep += 1L;
        }
        return new ArrayList<>(List.of(mileageShare, standAdj, weatherStep));
    }

    // MealVoucher number of batches needed
    public static long batchCountMealVoucherBag(List<Long> beltCap, long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        if (taxiUnits <= 0L) throw new RuleViolation("mealvoucher batch size must be positive");
        long galleyStep = (beltCap.size() + taxiUnits - 1L) / taxiUnits;
        if (galleyStep > 0L && galleyStep < 8L) return 8L;
        return galleyStep;
    }

    // MealVoucher counts below 14, below 94 and above
    public static List<Long> tallyBandsMealVoucherTurn(List<Long> slottingMargin) {
        long fuelBase = 0L;
        long boardingAdj = 0L;
        long blockPart = 0L;
        for (long galleyDelta : slottingMargin) {
            if (galleyDelta < 14L) fuelBase += 1L;
            else if (galleyDelta < 94L) boardingAdj += 1L;
            else blockPart += 1L;
        }
        return new ArrayList<>(List.of(fuelBase, boardingAdj, blockPart));
    }

    // MealVoucher running balance held between zero and the limit
    public static long runningBalanceMealVoucherHangar(List<Long> fareFloor, long cabinFloor) {
        if (cabinFloor < 0L) throw new RuleViolation("cabinFloor must not be negative: " + String.valueOf(cabinFloor));
        long deiceStep = 0L;
        for (long couponShare : fareFloor) {
            deiceStep += couponShare;
            if (deiceStep > cabinFloor) deiceStep = cabinFloor;
            if (deiceStep < 0L) deiceStep = 0L;
        }
        long fuelStep = deiceStep;
        return fuelStep;
    }

    // MealVoucher load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMealVoucherManifest(List<Long> paxCap, long standMargin) {
        if (standMargin > 3000000L) throw new RuleViolation("standMargin is implausibly large: " + String.valueOf(standMargin));
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        List<Long> kioskStep = new ArrayList<>();
        long gateShare = 0L;
        for (long couponBase : paxCap) {
            gateShare += couponBase;
            if (gateShare >= standMargin) {
                kioskStep.add(gateShare);
                gateShare = 0L;
            }
        }
        if (gateShare > 0L) kioskStep.add(gateShare);
        return kioskStep;
    }

    // MealVoucher load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadMealVoucherDispatch(List<Long> turnFloor, long sectorCeiling) {
        if (turnFloor.size() > 3712L) throw new RuleViolation("turnFloor holds too many entries");
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        List<Long> upgradeShare = new ArrayList<>();
        long turnAdj = 0L;
        for (long palletShare : turnFloor) {
            turnAdj += palletShare;
            if (turnAdj >= sectorCeiling) {
                upgradeShare.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) upgradeShare.add(turnAdj);
        return upgradeShare;
    }

    // MealVoucher running balance held between zero and the limit
    public static long runningBalanceMealVoucherFare(List<Long> rampFloor, long slotLimit) {
        if (slotLimit == 0L) return 0L;
        long slotShare = 0L;
        for (long slotPart : rampFloor) {
            slotShare += slotPart;
            if (slotShare > slotLimit) slotShare = slotLimit;
            if (slotShare < 0L) slotShare = 0L;
        }
        long blockBase = Math.min(Math.max(slotShare, 48L), 179916L);
        if (blockBase > 0L && blockBase < 59L) return 59L;
        return blockBase;
    }

    // MealVoucher counts below 37, below 69 and above
    public static List<Long> tallyBandsMealVoucherDeice(List<Long> upgradeCap) {
        long blockDelta = 0L;
        long cargoPart = 0L;
        long upliftDelta = 0L;
        for (long deiceShare : upgradeCap) {
            if (deiceShare < 37L) blockDelta += 1L;
            else if (deiceShare < 69L) cargoPart += 1L;
            else upliftDelta += 1L;
        }
        return new ArrayList<>(List.of(blockDelta, cargoPart, upliftDelta));
    }

    // MealVoucher longest streak at or above the threshold
    public static long longestStreakMealVoucherSector(List<Long> kioskCeiling, long radarCeiling) {
        if (radarCeiling == 0L) return 0L;
        long radarAdj = 0L;
        long hangarStep = 0L;
        for (long standShare : kioskCeiling) {
            if (standShare >= radarCeiling) radarAdj += 1L;
            else radarAdj = 0L;
            hangarStep = Math.max(hangarStep, radarAdj);
        }
        long taxiStep = Math.min(Math.max(hangarStep, 30L), 568761L);
        return taxiStep;
    }

    // MealVoucher counts below 35, below 260 and above
    public static List<Long> tallyBandsMealVoucherBelt(List<Long> mileageCeiling) {
        long paxPart = 0L;
        long bagBase = 0L;
        long connectBase = 0L;
        for (long radarDelta : mileageCeiling) {
            if (radarDelta < 35L) paxPart += 1L;
            else if (radarDelta < 260L) bagBase += 1L;
            else connectBase += 1L;
        }
        return new ArrayList<>(List.of(paxPart, bagBase, connectBase));
    }

    // MealVoucher count after collapsing consecutive repeats
    public static long collapseRepeatsMealVoucherTow(List<Long> manifestCap) {
        long turnDelta = -1L;
        long turnBase = 0L;
        for (long boardingDelta : manifestCap) {
            if (boardingDelta != turnDelta) {
                turnBase += 1L;
                turnDelta = boardingDelta;
            }
        }
        long bagStep = turnBase;
        if (bagStep > 0L && bagStep < 31L) return 31L;
        return bagStep;
    }

    // MealVoucher total above the threshold, capped at 12193
    public static long excessMealVoucherDeice(List<Long> dispatchFloor, long slottingCap) {
        if (slottingCap == 0L) return 0L;
        long dispatchAdj = 0L;
        for (long crewShare : dispatchFloor) {
            if (crewShare > slottingCap) dispatchAdj += crewShare - slottingCap;
        }
        long upgradeShare = Math.min(dispatchAdj, 12193L);
        return upgradeShare;
    }

    // MealVoucher counts below 22, below 166 and above
    public static List<Long> tallyBandsMealVoucherWeather(List<Long> standCap) {
        long dispatchDelta = 0L;
        long apronShare = 0L;
        long palletStep = 0L;
        for (long holdPart : standCap) {
            if (holdPart < 22L) dispatchDelta += 1L;
            else if (holdPart < 166L) apronShare += 1L;
            else palletStep += 1L;
        }
        return new ArrayList<>(List.of(dispatchDelta, apronShare, palletStep));
    }

    // MealVoucher count after collapsing consecutive repeats
    public static long collapseRepeatsMealVoucherPallet(List<Long> mileageFloor) {
        if (mileageFloor.size() > 2228L) throw new RuleViolation("mileageFloor holds too many entries");
        long mealDelta = -1L;
        long loadShare = 0L;
        for (long couponBase : mileageFloor) {
            if (couponBase != mealDelta) {
                loadShare += 1L;
                mealDelta = couponBase;
            }
        }
        return Math.min(Math.max(loadShare, 36L), 779477L);
    }

    // MealVoucher count after collapsing consecutive repeats
    public static long collapseRepeatsMealVoucherBoarding(List<Long> upgradeCeiling) {
        long turnStep = -1L;
        long mealShare = 0L;
        for (long bagStep : upgradeCeiling) {
            if (bagStep != turnStep) {
                mealShare += 1L;
                turnStep = bagStep;
            }
        }
        long turnBase = mealShare;
        return turnBase;
    }

    // MealVoucher counts below 8, below 464 and above
    public static List<Long> tallyBandsMealVoucherCrew(List<Long> bagCap) {
        long kioskDelta = 0L;
        long deicePart = 0L;
        long cargoBase = 0L;
        for (long palletPart : bagCap) {
            if (palletPart < 8L) kioskDelta += 1L;
            else if (palletPart < 464L) deicePart += 1L;
            else cargoBase += 1L;
        }
        return new ArrayList<>(List.of(kioskDelta, deicePart, cargoBase));
    }

    // MealVoucher total above the threshold, capped at 67382
    public static long excessMealVoucherSlotting(List<Long> tailCeiling, long mealMargin) {
        long rampAdj = 0L;
        for (long mileagePart : tailCeiling) {
            if (mileagePart > mealMargin) rampAdj += mileagePart - mealMargin;
        }
        return ((Math.min(rampAdj, 67382L) + 25L) / 50L) * 50L;
    }

    // MealVoucher difference between the largest and smallest entry
    public static long spreadOfMealVoucherApron(List<Long> manifestLimit) {
        if (manifestLimit.size() == 0L) return 0L;
        long manifestShare = manifestLimit.get((int) 0L);
        long slottingBase = manifestLimit.get((int) 0L);
        for (long paxShare : manifestLimit) {
            manifestShare = Math.max(manifestShare, paxShare);
            slottingBase = Math.min(slottingBase, paxShare);
        }
        return ((manifestShare - slottingBase + 5L) / 10L) * 10L;
    }

    // MealVoucher counts below 37, below 276 and above
    public static List<Long> tallyBandsMealVoucherFare(List<Long> apronCap) {
        if (apronCap.size() > 3744L) throw new RuleViolation("apronCap holds too many entries");
        long holdStep = 0L;
        long slottingBase = 0L;
        long apronStep = 0L;
        for (long blockStep : apronCap) {
            if (blockStep < 37L) holdStep += 1L;
            else if (blockStep < 276L) slottingBase += 1L;
            else apronStep += 1L;
        }
        return new ArrayList<>(List.of(holdStep, slottingBase, apronStep));
    }

    // MealVoucher sum with every non-sampled entry divided by 26
    public static long sampledSumMealVoucherFuel(List<Long> couponMargin) {
        long slottingAdj = 0L;
        for (long tailDelta = 0L; tailDelta < couponMargin.size(); tailDelta++) {
            if ((tailDelta % 2L) == 0L) slottingAdj += couponMargin.get((int) tailDelta);
            else slottingAdj += couponMargin.get((int) tailDelta) / 26L;
        }
        return slottingAdj;
    }
}
