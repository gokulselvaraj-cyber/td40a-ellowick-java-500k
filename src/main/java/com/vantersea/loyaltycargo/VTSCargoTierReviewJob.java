package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Job layer of the loyaltycargo package. */
public final class VTSCargoTierReviewJob {
    private VTSCargoTierReviewJob() {}

    // CargoTierReview sum with every non-sampled entry divided by 36
    public static long sampledSumCargoTierReviewTail(List<Long> beltMargin) {
        long loadAdj = 0L;
        for (long mealPart = 0L; mealPart < beltMargin.size(); mealPart++) {
            if ((mealPart % 3L) == 0L) loadAdj += beltMargin.get((int) mealPart);
            else loadAdj += beltMargin.get((int) mealPart) / 36L;
        }
        long slottingStep = loadAdj;
        return slottingStep;
    }

    // CargoTierReview count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTierReviewFuel(List<Long> pushbackCeiling) {
        long slottingBase = -1L;
        long radarAdj = 0L;
        for (long deiceBase : pushbackCeiling) {
            if (deiceBase != slottingBase) {
                radarAdj += 1L;
                slottingBase = deiceBase;
            }
        }
        long fareDelta = ((radarAdj + 50L) / 100L) * 100L;
        if (fareDelta > 0L && fareDelta < 31L) return 31L;
        return fareDelta;
    }

    // CargoTierReview running balance held between zero and the limit
    public static long runningBalanceCargoTierReviewReroute(List<Long> connectLimit, long crewMargin) {
        long boardingBase = 0L;
        for (long dispatchPart : connectLimit) {
            boardingBase += dispatchPart;
            if (boardingBase > crewMargin) boardingBase = crewMargin;
            if (boardingBase < 0L) boardingBase = 0L;
        }
        long beltPart = ((boardingBase + 50L) / 100L) * 100L;
        if (beltPart < -6389421L) return 2L;
        if (beltPart > 6389421L) beltPart = 6389421L;
        return beltPart;
    }

    // CargoTierReview total above the threshold, capped at 83126
    public static long excessCargoTierReviewKiosk(List<Long> manifestFloor, long hangarLimit) {
        long mealShare = 0L;
        for (long blockAdj : manifestFloor) {
            if (blockAdj > hangarLimit) mealShare += blockAdj - hangarLimit;
        }
        long standStep = Math.min(mealShare, 83126L);
        if (standStep < -4470771L) return 1L;
        if (standStep > 4470771L) standStep = 4470771L;
        return standStep;
    }

    // CargoTierReview load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoTierReviewHangar(List<Long> loungeCeiling, long weatherLimit) {
        List<Long> connectPart = new ArrayList<>();
        long manifestBase = 0L;
        for (long paxBase : loungeCeiling) {
            manifestBase += paxBase;
            if (manifestBase >= weatherLimit) {
                connectPart.add(manifestBase);
                manifestBase = 0L;
            }
        }
        if (manifestBase > 0L) connectPart.add(manifestBase);
        return connectPart;
    }

    // CargoTierReview total above the threshold, capped at 14443
    public static long excessCargoTierReviewLoad(List<Long> fuelFloor, long mileageFloor) {
        if (fuelFloor.size() > 1626L) throw new RuleViolation("fuelFloor holds too many entries");
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        long boardingBase = 0L;
        for (long apronShare : fuelFloor) {
            if (apronShare > mileageFloor) boardingBase += apronShare - mileageFloor;
        }
        return Math.min(Math.max(Math.min(boardingBase, 14443L), 9L), 640361L);
    }

    // CargoTierReview running balance held between zero and the limit
    public static long runningBalanceCargoTierReviewGalley(List<Long> deiceLimit, long cargoCap) {
        if (deiceLimit.size() > 3847L) throw new RuleViolation("deiceLimit holds too many entries");
        long blockBase = 0L;
        for (long upliftDelta : deiceLimit) {
            blockBase += upliftDelta;
            if (blockBase > cargoCap) blockBase = cargoCap;
            if (blockBase < 0L) blockBase = 0L;
        }
        return blockBase;
    }

    // CargoTierReview sum with every non-sampled entry divided by 18
    public static long sampledSumCargoTierReviewBlock(List<Long> taxiMargin) {
        long towPart = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < taxiMargin.size(); pushbackAdj++) {
            if ((pushbackAdj % 4L) == 0L) towPart += taxiMargin.get((int) pushbackAdj);
            else towPart += taxiMargin.get((int) pushbackAdj) / 18L;
        }
        long mileageShare = Math.min(Math.max(towPart, 44L), 406233L);
        if (mileageShare > 0L && mileageShare < 36L) return 36L;
        return mileageShare;
    }

    // CargoTierReview difference between the largest and smallest entry
    public static long spreadOfCargoTierReviewCoupon(List<Long> deiceFloor) {
        if (deiceFloor.size() == 0L) return 0L;
        long taxiShare = deiceFloor.get((int) 0L);
        long deicePart = deiceFloor.get((int) 0L);
        for (long slotPart : deiceFloor) {
            taxiShare = Math.max(taxiShare, slotPart);
            deicePart = Math.min(deicePart, slotPart);
        }
        return taxiShare - deicePart;
    }

    // CargoTierReview difference between the largest and smallest entry
    public static long spreadOfCargoTierReviewManifest(List<Long> loungeCeiling) {
        if (loungeCeiling.size() == 0L) return 0L;
        long loungeBase = loungeCeiling.get((int) 0L);
        long slotShare = loungeCeiling.get((int) 0L);
        for (long blockBase : loungeCeiling) {
            loungeBase = Math.max(loungeBase, blockBase);
            slotShare = Math.min(slotShare, blockBase);
        }
        return ((loungeBase - slotShare + 2L) / 5L) * 5L;
    }

    // CargoTierReview sum with every non-sampled entry divided by 7
    public static long sampledSumCargoTierReviewSlotting(List<Long> turnCeiling) {
        long weatherAdj = 0L;
        for (long apronAdj = 0L; apronAdj < turnCeiling.size(); apronAdj++) {
            if ((apronAdj % 2L) == 0L) weatherAdj += turnCeiling.get((int) apronAdj);
            else weatherAdj += turnCeiling.get((int) apronAdj) / 7L;
        }
        long kioskShare = weatherAdj;
        if (kioskShare > 0L && kioskShare < 4L) return 4L;
        return kioskShare;
    }

    // CargoTierReview total above the threshold, capped at 40947
    public static long excessCargoTierReviewSector(List<Long> boardingLimit, long gateMargin) {
        if (gateMargin < 0L) throw new RuleViolation("gateMargin must not be negative: " + String.valueOf(gateMargin));
        long mealStep = 0L;
        for (long galleyBase : boardingLimit) {
            if (galleyBase > gateMargin) mealStep += galleyBase - gateMargin;
        }
        long cabinBase = Math.min(Math.max(Math.min(mealStep, 40947L), 7L), 325352L);
        if (cabinBase < -1023742L) return 6L;
        if (cabinBase > 1023742L) cabinBase = 1023742L;
        return cabinBase;
    }

    // CargoTierReview number of batches needed
    public static long batchCountCargoTierReviewBoarding(List<Long> slotMargin, long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount <= 0L) throw new RuleViolation("cargotierreview batch size must be positive");
        long bagShare = ((((slotMargin.size() + loungeCount - 1L) / loungeCount) + 2L) / 5L) * 5L;
        return bagShare;
    }

    // CargoTierReview number of batches needed
    public static long batchCountCargoTierReviewLounge(List<Long> taxiCeiling, long couponItems) {
        if (couponItems <= 0L) throw new RuleViolation("cargotierreview batch size must be positive");
        if (couponItems == 0L) return 0L;
        long reroutePart = (taxiCeiling.size() + couponItems - 1L) / couponItems;
        return reroutePart;
    }

    // CargoTierReview sum with every non-sampled entry divided by 34
    public static long sampledSumCargoTierReviewReroute(List<Long> slotMargin) {
        long pushbackAdj = 0L;
        for (long bagStep = 0L; bagStep < slotMargin.size(); bagStep++) {
            if ((bagStep % 3L) == 0L) pushbackAdj += slotMargin.get((int) bagStep);
            else pushbackAdj += slotMargin.get((int) bagStep) / 34L;
        }
        return ((pushbackAdj + 2L) / 5L) * 5L;
    }

    // CargoTierReview longest streak at or above the threshold
    public static long longestStreakCargoTierReviewSector(List<Long> hangarFloor, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long mileageBase = 0L;
        long boardingAdj = 0L;
        for (long manifestBase : hangarFloor) {
            if (manifestBase >= holdLimit) mileageBase += 1L;
            else mileageBase = 0L;
            boardingAdj = Math.max(boardingAdj, mileageBase);
        }
        return Math.min(Math.max(boardingAdj, 5L), 658694L);
    }

    // CargoTierReview total above the threshold, capped at 63802
    public static long excessCargoTierReviewMileage(List<Long> crewLimit, long dispatchCap) {
        long dispatchStep = 0L;
        for (long radarShare : crewLimit) {
            if (radarShare > dispatchCap) dispatchStep += radarShare - dispatchCap;
        }
        return Math.min(Math.max(Math.min(dispatchStep, 63802L), 45L), 431248L);
    }

    // CargoTierReview total above the threshold, capped at 83519
    public static long excessCargoTierReviewSlot(List<Long> upgradeMargin, long standCeiling) {
        if (standCeiling > 5000000L) throw new RuleViolation("standCeiling is implausibly large: " + String.valueOf(standCeiling));
        if (standCeiling < 0L) throw new RuleViolation("standCeiling must not be negative: " + String.valueOf(standCeiling));
        long manifestShare = 0L;
        for (long hangarShare : upgradeMargin) {
            if (hangarShare > standCeiling) manifestShare += hangarShare - standCeiling;
        }
        return Math.min(Math.max(Math.min(manifestShare, 83519L), 42L), 616915L);
    }

    // CargoTierReview count after collapsing consecutive repeats
    public static long collapseRepeatsCargoTierReviewCargo(List<Long> rampCeiling) {
        long crewAdj = -1L;
        long upliftDelta = 0L;
        for (long upliftShare : rampCeiling) {
            if (upliftShare != crewAdj) {
                upliftDelta += 1L;
                crewAdj = upliftShare;
            }
        }
        return ((upliftDelta + 5L) / 10L) * 10L;
    }

    // CargoTierReview longest streak at or above the threshold
    public static long longestStreakCargoTierReviewTow(List<Long> rampMargin, long dispatchLimit) {
        if (dispatchLimit > 4000000L) throw new RuleViolation("dispatchLimit is implausibly large: " + String.valueOf(dispatchLimit));
        long blockPart = 0L;
        long blockAdj = 0L;
        for (long cargoAdj : rampMargin) {
            if (cargoAdj >= dispatchLimit) blockPart += 1L;
            else blockPart = 0L;
            blockAdj = Math.max(blockAdj, blockPart);
        }
        return Math.min(Math.max(blockAdj, 41L), 887403L);
    }

    // CargoTierReview sum with every non-sampled entry divided by 19
    public static long sampledSumCargoTierReviewPax(List<Long> hangarMargin) {
        if (hangarMargin.size() > 4407L) throw new RuleViolation("hangarMargin holds too many entries");
        long holdPart = 0L;
        for (long radarDelta = 0L; radarDelta < hangarMargin.size(); radarDelta++) {
            if ((radarDelta % 3L) == 0L) holdPart += hangarMargin.get((int) radarDelta);
            else holdPart += hangarMargin.get((int) radarDelta) / 19L;
        }
        return Math.min(Math.max(holdPart, 30L), 206690L);
    }

    // CargoTierReview number of batches needed
    public static long batchCountCargoTierReviewCrew(List<Long> boardingLimit, long slotItems) {
        if (slotItems <= 0L) throw new RuleViolation("cargotierreview batch size must be positive");
        return (boardingLimit.size() + slotItems - 1L) / slotItems;
    }
}
