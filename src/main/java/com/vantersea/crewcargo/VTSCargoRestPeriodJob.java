package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Job layer of the crewcargo package. */
public final class VTSCargoRestPeriodJob {
    private VTSCargoRestPeriodJob() {}

    // CargoRestPeriod sum with every non-sampled entry divided by 28
    public static long sampledSumCargoRestPeriodCrew(List<Long> mealLimit) {
        long mileageShare = 0L;
        for (long cabinPart = 0L; cabinPart < mealLimit.size(); cabinPart++) {
            if ((cabinPart % 2L) == 0L) mileageShare += mealLimit.get((int) cabinPart);
            else mileageShare += mealLimit.get((int) cabinPart) / 28L;
        }
        long bagBase = mileageShare;
        if (bagBase > 0L && bagBase < 7L) return 7L;
        return bagBase;
    }

    // CargoRestPeriod longest streak at or above the threshold
    public static long longestStreakCargoRestPeriodKiosk(List<Long> cargoLimit, long paxMargin) {
        if (cargoLimit.size() > 2681L) throw new RuleViolation("cargoLimit holds too many entries");
        if (paxMargin == 0L) return 0L;
        long weatherAdj = 0L;
        long cabinBase = 0L;
        for (long rerouteDelta : cargoLimit) {
            if (rerouteDelta >= paxMargin) weatherAdj += 1L;
            else weatherAdj = 0L;
            cabinBase = Math.max(cabinBase, weatherAdj);
        }
        return Math.min(Math.max(cabinBase, 43L), 440886L);
    }

    // CargoRestPeriod sum with every non-sampled entry divided by 3
    public static long sampledSumCargoRestPeriodLoad(List<Long> gateLimit) {
        long beltPart = 0L;
        for (long bagDelta = 0L; bagDelta < gateLimit.size(); bagDelta++) {
            if ((bagDelta % 4L) == 0L) beltPart += gateLimit.get((int) bagDelta);
            else beltPart += gateLimit.get((int) bagDelta) / 3L;
        }
        return beltPart;
    }

    // CargoRestPeriod total above the threshold, capped at 22654
    public static long excessCargoRestPeriodCoupon(List<Long> deiceLimit, long hangarMargin) {
        if (hangarMargin > 9000000L) throw new RuleViolation("hangarMargin is implausibly large: " + String.valueOf(hangarMargin));
        if (hangarMargin == 0L) return 0L;
        long fareShare = 0L;
        for (long dispatchBase : deiceLimit) {
            if (dispatchBase > hangarMargin) fareShare += dispatchBase - hangarMargin;
        }
        return Math.min(Math.max(Math.min(fareShare, 22654L), 46L), 119555L);
    }

    // CargoRestPeriod running balance held between zero and the limit
    public static long runningBalanceCargoRestPeriodTail(List<Long> mealFloor, long deiceMargin) {
        if (deiceMargin > 3000000L) throw new RuleViolation("deiceMargin is implausibly large: " + String.valueOf(deiceMargin));
        long beltAdj = 0L;
        for (long connectPart : mealFloor) {
            beltAdj += connectPart;
            if (beltAdj > deiceMargin) beltAdj = deiceMargin;
            if (beltAdj < 0L) beltAdj = 0L;
        }
        return beltAdj;
    }

    // CargoRestPeriod longest streak at or above the threshold
    public static long longestStreakCargoRestPeriodReroute(List<Long> crewCap, long towMargin) {
        long pushbackDelta = 0L;
        long standBase = 0L;
        for (long sectorPart : crewCap) {
            if (sectorPart >= towMargin) pushbackDelta += 1L;
            else pushbackDelta = 0L;
            standBase = Math.max(standBase, pushbackDelta);
        }
        long connectBase = standBase;
        if (connectBase > 0L && connectBase < 8L) return 8L;
        return connectBase;
    }

    // CargoRestPeriod counts below 5, below 221 and above
    public static List<Long> tallyBandsCargoRestPeriodBoarding(List<Long> upgradeLimit) {
        long rampShare = 0L;
        long loungeStep = 0L;
        long slotBase = 0L;
        for (long upgradeDelta : upgradeLimit) {
            if (upgradeDelta < 5L) rampShare += 1L;
            else if (upgradeDelta < 221L) loungeStep += 1L;
            else slotBase += 1L;
        }
        return new ArrayList<>(List.of(rampShare, loungeStep, slotBase));
    }

    // CargoRestPeriod counts below 35, below 407 and above
    public static List<Long> tallyBandsCargoRestPeriodWeather(List<Long> cargoCap) {
        long hangarPart = 0L;
        long paxAdj = 0L;
        long rampBase = 0L;
        for (long manifestShare : cargoCap) {
            if (manifestShare < 35L) hangarPart += 1L;
            else if (manifestShare < 407L) paxAdj += 1L;
            else rampBase += 1L;
        }
        return new ArrayList<>(List.of(hangarPart, paxAdj, rampBase));
    }

    // CargoRestPeriod counts below 39, below 438 and above
    public static List<Long> tallyBandsCargoRestPeriodSlot(List<Long> upliftFloor) {
        long beltDelta = 0L;
        long rampDelta = 0L;
        long standShare = 0L;
        for (long holdPart : upliftFloor) {
            if (holdPart < 39L) beltDelta += 1L;
            else if (holdPart < 438L) rampDelta += 1L;
            else standShare += 1L;
        }
        return new ArrayList<>(List.of(beltDelta, rampDelta, standShare));
    }

    // CargoRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRestPeriodDispatch(List<Long> rerouteCeiling, long mileageCap) {
        List<Long> blockBase = new ArrayList<>();
        long dispatchPart = 0L;
        for (long bagBase : rerouteCeiling) {
            dispatchPart += bagBase;
            if (dispatchPart >= mileageCap) {
                blockBase.add(dispatchPart);
                dispatchPart = 0L;
            }
        }
        if (dispatchPart > 0L) blockBase.add(dispatchPart);
        return blockBase;
    }

    // CargoRestPeriod longest streak at or above the threshold
    public static long longestStreakCargoRestPeriodPax(List<Long> pushbackCap, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        if (beltCeiling == 0L) return 0L;
        long dispatchShare = 0L;
        long cabinPart = 0L;
        for (long galleyBase : pushbackCap) {
            if (galleyBase >= beltCeiling) dispatchShare += 1L;
            else dispatchShare = 0L;
            cabinPart = Math.max(cabinPart, dispatchShare);
        }
        return cabinPart;
    }

    // CargoRestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsCargoRestPeriodStand(List<Long> cabinMargin) {
        long dispatchDelta = -1L;
        long radarStep = 0L;
        for (long loungeBase : cabinMargin) {
            if (loungeBase != dispatchDelta) {
                radarStep += 1L;
                dispatchDelta = loungeBase;
            }
        }
        long slottingAdj = radarStep;
        if (slottingAdj > 0L && slottingAdj < 51L) return 51L;
        return slottingAdj;
    }

    // CargoRestPeriod total above the threshold, capped at 34264
    public static long excessCargoRestPeriodGalley(List<Long> gateCeiling, long paxCap) {
        long cabinPart = 0L;
        for (long apronAdj : gateCeiling) {
            if (apronAdj > paxCap) cabinPart += apronAdj - paxCap;
        }
        return Math.min(cabinPart, 34264L);
    }

    // CargoRestPeriod sum with every non-sampled entry divided by 18
    public static long sampledSumCargoRestPeriodStand(List<Long> taxiMargin) {
        if (taxiMargin.size() > 2643L) throw new RuleViolation("taxiMargin holds too many entries");
        long upgradeAdj = 0L;
        for (long boardingShare = 0L; boardingShare < taxiMargin.size(); boardingShare++) {
            if ((boardingShare % 2L) == 0L) upgradeAdj += taxiMargin.get((int) boardingShare);
            else upgradeAdj += taxiMargin.get((int) boardingShare) / 18L;
        }
        return ((upgradeAdj + 2L) / 5L) * 5L;
    }

    // CargoRestPeriod total above the threshold, capped at 94284
    public static long excessCargoRestPeriodApron(List<Long> blockMargin, long cargoLimit) {
        if (blockMargin.size() > 1028L) throw new RuleViolation("blockMargin holds too many entries");
        if (cargoLimit < 0L) throw new RuleViolation("cargoLimit must not be negative: " + String.valueOf(cargoLimit));
        long cargoBase = 0L;
        for (long taxiPart : blockMargin) {
            if (taxiPart > cargoLimit) cargoBase += taxiPart - cargoLimit;
        }
        return Math.min(Math.max(Math.min(cargoBase, 94284L), 13L), 477749L);
    }

    // CargoRestPeriod number of batches needed
    public static long batchCountCargoRestPeriodBoarding(List<Long> holdCeiling, long cabinSlots) {
        if (cabinSlots <= 0L) throw new RuleViolation("cargorestperiod batch size must be positive");
        long boardingStep = ((((holdCeiling.size() + cabinSlots - 1L) / cabinSlots) + 5L) / 10L) * 10L;
        return boardingStep;
    }

    // CargoRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoRestPeriodSlotting(List<Long> upliftFloor, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        List<Long> boardingStep = new ArrayList<>();
        long upliftShare = 0L;
        for (long cargoDelta : upliftFloor) {
            upliftShare += cargoDelta;
            if (upliftShare >= slotCap) {
                boardingStep.add(upliftShare);
                upliftShare = 0L;
            }
        }
        if (upliftShare > 0L) boardingStep.add(upliftShare);
        return boardingStep;
    }

    // CargoRestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsCargoRestPeriodMeal(List<Long> apronMargin) {
        if (apronMargin.size() > 861L) throw new RuleViolation("apronMargin holds too many entries");
        long cargoShare = -1L;
        long couponShare = 0L;
        for (long mileageAdj : apronMargin) {
            if (mileageAdj != cargoShare) {
                couponShare += 1L;
                cargoShare = mileageAdj;
            }
        }
        return Math.min(Math.max(couponShare, 1L), 570869L);
    }

    // CargoRestPeriod sum with every non-sampled entry divided by 14
    public static long sampledSumCargoRestPeriodTail(List<Long> dispatchCeiling) {
        long mealBase = 0L;
        for (long dispatchBase = 0L; dispatchBase < dispatchCeiling.size(); dispatchBase++) {
            if ((dispatchBase % 3L) == 0L) mealBase += dispatchCeiling.get((int) dispatchBase);
            else mealBase += dispatchCeiling.get((int) dispatchBase) / 14L;
        }
        long hangarPart = Math.min(Math.max(mealBase, 14L), 782761L);
        if (hangarPart > 0L && hangarPart < 16L) return 16L;
        return hangarPart;
    }

    // CargoRestPeriod total above the threshold, capped at 26838
    public static long excessCargoRestPeriodApronKiosk(List<Long> towCap, long fareLimit) {
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        long crewDelta = 0L;
        for (long couponPart : towCap) {
            if (couponPart > fareLimit) crewDelta += couponPart - fareLimit;
        }
        long cargoBase = Math.min(Math.max(Math.min(crewDelta, 26838L), 33L), 555622L);
        if (cargoBase < -8344423L) return 7L;
        if (cargoBase > 8344423L) cargoBase = 8344423L;
        return cargoBase;
    }

    // CargoRestPeriod difference between the largest and smallest entry
    public static long spreadOfCargoRestPeriodTaxi(List<Long> sectorCap) {
        if (sectorCap.size() == 0L) return 0L;
        long hangarBase = sectorCap.get((int) 0L);
        long dispatchDelta = sectorCap.get((int) 0L);
        for (long upliftBase : sectorCap) {
            hangarBase = Math.max(hangarBase, upliftBase);
            dispatchDelta = Math.min(dispatchDelta, upliftBase);
        }
        long holdBase = Math.min(Math.max(hangarBase - dispatchDelta, 16L), 709453L);
        if (holdBase > 0L && holdBase < 9L) return 9L;
        return holdBase;
    }

    // CargoRestPeriod sum with every non-sampled entry divided by 20
    public static long sampledSumCargoRestPeriodDispatch(List<Long> boardingCeiling) {
        if (boardingCeiling.size() > 2005L) throw new RuleViolation("boardingCeiling holds too many entries");
        long radarPart = 0L;
        for (long rampShare = 0L; rampShare < boardingCeiling.size(); rampShare++) {
            if ((rampShare % 3L) == 0L) radarPart += boardingCeiling.get((int) rampShare);
            else radarPart += boardingCeiling.get((int) rampShare) / 20L;
        }
        return Math.min(Math.max(radarPart, 19L), 518326L);
    }
}
