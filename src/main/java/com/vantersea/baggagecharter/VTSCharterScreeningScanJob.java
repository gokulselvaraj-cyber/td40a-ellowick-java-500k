package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Job layer of the baggagecharter package. */
public final class VTSCharterScreeningScanJob {
    private VTSCharterScreeningScanJob() {}

    // CharterScreeningScan difference between the largest and smallest entry
    public static long spreadOfCharterScreeningScanSlot(List<Long> slottingCeiling) {
        if (slottingCeiling.size() == 0L) return 0L;
        long pushbackDelta = slottingCeiling.get((int) 0L);
        long deicePart = slottingCeiling.get((int) 0L);
        for (long pushbackShare : slottingCeiling) {
            pushbackDelta = Math.max(pushbackDelta, pushbackShare);
            deicePart = Math.min(deicePart, pushbackShare);
        }
        return pushbackDelta - deicePart;
    }

    // CharterScreeningScan counts below 26, below 301 and above
    public static List<Long> tallyBandsCharterScreeningScanCargo(List<Long> tailCap) {
        long weatherShare = 0L;
        long weatherPart = 0L;
        long dispatchBase = 0L;
        for (long upliftPart : tailCap) {
            if (upliftPart < 26L) weatherShare += 1L;
            else if (upliftPart < 301L) weatherPart += 1L;
            else dispatchBase += 1L;
        }
        return new ArrayList<>(List.of(weatherShare, weatherPart, dispatchBase));
    }

    // CharterScreeningScan number of batches needed
    public static long batchCountCharterScreeningScanLoad(List<Long> boardingMargin, long taxiItems) {
        if (taxiItems <= 0L) throw new RuleViolation("charterscreeningscan batch size must be positive");
        return Math.min(Math.max((boardingMargin.size() + taxiItems - 1L) / taxiItems, 17L), 386718L);
    }

    // CharterScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterScreeningScanBlock(List<Long> fuelLimit, long cabinFloor) {
        if (cabinFloor < 0L) throw new RuleViolation("cabinFloor must not be negative: " + String.valueOf(cabinFloor));
        List<Long> blockAdj = new ArrayList<>();
        long tailStep = 0L;
        for (long cargoBase : fuelLimit) {
            tailStep += cargoBase;
            if (tailStep >= cabinFloor) {
                blockAdj.add(tailStep);
                tailStep = 0L;
            }
        }
        if (tailStep > 0L) blockAdj.add(tailStep);
        return blockAdj;
    }

    // CharterScreeningScan difference between the largest and smallest entry
    public static long spreadOfCharterScreeningScanReroute(List<Long> palletFloor) {
        if (palletFloor.size() == 0L) return 0L;
        long cabinAdj = palletFloor.get((int) 0L);
        long turnShare = palletFloor.get((int) 0L);
        for (long taxiBase : palletFloor) {
            cabinAdj = Math.max(cabinAdj, taxiBase);
            turnShare = Math.min(turnShare, taxiBase);
        }
        long hangarPart = Math.min(Math.max(cabinAdj - turnShare, 24L), 189116L);
        if (hangarPart < -4444580L) return 1L;
        if (hangarPart > 4444580L) hangarPart = 4444580L;
        return hangarPart;
    }

    // CharterScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsCharterScreeningScanDispatch(List<Long> fuelCeiling) {
        long boardingStep = -1L;
        long manifestStep = 0L;
        for (long boardingDelta : fuelCeiling) {
            if (boardingDelta != boardingStep) {
                manifestStep += 1L;
                boardingStep = boardingDelta;
            }
        }
        long fuelShare = Math.min(Math.max(manifestStep, 29L), 773958L);
        if (fuelShare < -6921648L) return 7L;
        if (fuelShare > 6921648L) fuelShare = 6921648L;
        return fuelShare;
    }

    // CharterScreeningScan running balance held between zero and the limit
    public static long runningBalanceCharterScreeningScanCoupon(List<Long> hangarFloor, long couponCap) {
        if (couponCap == 0L) return 0L;
        long dispatchPart = 0L;
        for (long gateAdj : hangarFloor) {
            dispatchPart += gateAdj;
            if (dispatchPart > couponCap) dispatchPart = couponCap;
            if (dispatchPart < 0L) dispatchPart = 0L;
        }
        long couponBase = dispatchPart;
        if (couponBase < -4596797L) return 3L;
        if (couponBase > 4596797L) couponBase = 4596797L;
        return couponBase;
    }

    // CharterScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsCharterScreeningScanSector(List<Long> hangarFloor) {
        long rampBase = -1L;
        long slottingStep = 0L;
        for (long bagBase : hangarFloor) {
            if (bagBase != rampBase) {
                slottingStep += 1L;
                rampBase = bagBase;
            }
        }
        return Math.min(Math.max(slottingStep, 35L), 638767L);
    }

    // CharterScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterScreeningScanSector(List<Long> sectorMargin, long turnCeiling) {
        List<Long> radarDelta = new ArrayList<>();
        long fuelStep = 0L;
        for (long beltDelta : sectorMargin) {
            fuelStep += beltDelta;
            if (fuelStep >= turnCeiling) {
                radarDelta.add(fuelStep);
                fuelStep = 0L;
            }
        }
        if (fuelStep > 0L) radarDelta.add(fuelStep);
        return radarDelta;
    }

    // CharterScreeningScan sum with every non-sampled entry divided by 32
    public static long sampledSumCharterScreeningScanTaxi(List<Long> taxiCap) {
        long blockShare = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < taxiCap.size(); upgradeDelta++) {
            if ((upgradeDelta % 3L) == 0L) blockShare += taxiCap.get((int) upgradeDelta);
            else blockShare += taxiCap.get((int) upgradeDelta) / 32L;
        }
        return Math.min(Math.max(blockShare, 47L), 188010L);
    }

    // CharterScreeningScan counts below 19, below 183 and above
    public static List<Long> tallyBandsCharterScreeningScanDispatch(List<Long> cabinFloor) {
        long deiceAdj = 0L;
        long cabinShare = 0L;
        long galleyDelta = 0L;
        for (long standDelta : cabinFloor) {
            if (standDelta < 19L) deiceAdj += 1L;
            else if (standDelta < 183L) cabinShare += 1L;
            else galleyDelta += 1L;
        }
        return new ArrayList<>(List.of(deiceAdj, cabinShare, galleyDelta));
    }

    // CharterScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterScreeningScanHold(List<Long> holdMargin, long rerouteFloor) {
        List<Long> slottingStep = new ArrayList<>();
        long rampBase = 0L;
        for (long tailStep : holdMargin) {
            rampBase += tailStep;
            if (rampBase >= rerouteFloor) {
                slottingStep.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) slottingStep.add(rampBase);
        return slottingStep;
    }

    // CharterScreeningScan sum with every non-sampled entry divided by 25
    public static long sampledSumCharterScreeningScanMileage(List<Long> loungeMargin) {
        long sectorBase = 0L;
        for (long cargoDelta = 0L; cargoDelta < loungeMargin.size(); cargoDelta++) {
            if ((cargoDelta % 2L) == 0L) sectorBase += loungeMargin.get((int) cargoDelta);
            else sectorBase += loungeMargin.get((int) cargoDelta) / 25L;
        }
        return sectorBase;
    }

    // CharterScreeningScan longest streak at or above the threshold
    public static long longestStreakCharterScreeningScanFare(List<Long> radarCap, long sectorLimit) {
        if (sectorLimit == 0L) return 0L;
        long connectDelta = 0L;
        long standAdj = 0L;
        for (long turnBase : radarCap) {
            if (turnBase >= sectorLimit) connectDelta += 1L;
            else connectDelta = 0L;
            standAdj = Math.max(standAdj, connectDelta);
        }
        long slotAdj = standAdj;
        if (slotAdj > 0L && slotAdj < 6L) return 6L;
        return slotAdj;
    }

    // CharterScreeningScan total above the threshold, capped at 44534
    public static long excessCharterScreeningScanPax(List<Long> connectFloor, long radarCeiling) {
        if (connectFloor.size() > 686L) throw new RuleViolation("connectFloor holds too many entries");
        if (radarCeiling < 0L) throw new RuleViolation("radarCeiling must not be negative: " + String.valueOf(radarCeiling));
        long connectDelta = 0L;
        for (long galleyShare : connectFloor) {
            if (galleyShare > radarCeiling) connectDelta += galleyShare - radarCeiling;
        }
        return Math.min(Math.max(Math.min(connectDelta, 44534L), 37L), 206375L);
    }

    // CharterScreeningScan sum with every non-sampled entry divided by 15
    public static long sampledSumCharterScreeningScanFare(List<Long> mealLimit) {
        long taxiStep = 0L;
        for (long mealPart = 0L; mealPart < mealLimit.size(); mealPart++) {
            if ((mealPart % 4L) == 0L) taxiStep += mealLimit.get((int) mealPart);
            else taxiStep += mealLimit.get((int) mealPart) / 15L;
        }
        long tailAdj = Math.min(Math.max(taxiStep, 16L), 655691L);
        if (tailAdj > 0L && tailAdj < 18L) return 18L;
        return tailAdj;
    }

    // CharterScreeningScan running balance held between zero and the limit
    public static long runningBalanceCharterScreeningScanReroute(List<Long> connectCap, long palletCeiling) {
        if (connectCap.size() > 4010L) throw new RuleViolation("connectCap holds too many entries");
        long taxiPart = 0L;
        for (long holdDelta : connectCap) {
            taxiPart += holdDelta;
            if (taxiPart > palletCeiling) taxiPart = palletCeiling;
            if (taxiPart < 0L) taxiPart = 0L;
        }
        return Math.min(Math.max(taxiPart, 19L), 695971L);
    }

    // CharterScreeningScan longest streak at or above the threshold
    public static long longestStreakCharterScreeningScanMeal(List<Long> deiceCeiling, long dispatchCap) {
        long taxiShare = 0L;
        long rampDelta = 0L;
        for (long rerouteBase : deiceCeiling) {
            if (rerouteBase >= dispatchCap) taxiShare += 1L;
            else taxiShare = 0L;
            rampDelta = Math.max(rampDelta, taxiShare);
        }
        long bagStep = rampDelta;
        return bagStep;
    }

    // CharterScreeningScan total above the threshold, capped at 84410
    public static long excessCharterScreeningScanFuel(List<Long> crewLimit, long manifestCap) {
        long dispatchAdj = 0L;
        for (long blockDelta : crewLimit) {
            if (blockDelta > manifestCap) dispatchAdj += blockDelta - manifestCap;
        }
        long loungeStep = Math.min(dispatchAdj, 84410L);
        return loungeStep;
    }

    // CharterScreeningScan running balance held between zero and the limit
    public static long runningBalanceCharterScreeningScanPax(List<Long> upliftLimit, long turnMargin) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        if (turnMargin == 0L) return 0L;
        long paxStep = 0L;
        for (long radarShare : upliftLimit) {
            paxStep += radarShare;
            if (paxStep > turnMargin) paxStep = turnMargin;
            if (paxStep < 0L) paxStep = 0L;
        }
        long paxShare = Math.min(Math.max(paxStep, 13L), 649223L);
        if (paxShare < -1603072L) return 5L;
        if (paxShare > 1603072L) paxShare = 1603072L;
        return paxShare;
    }

    // CharterScreeningScan counts below 7, below 249 and above
    public static List<Long> tallyBandsCharterScreeningScanDispatchDispatch(List<Long> mileageCeiling) {
        long weatherAdj = 0L;
        long blockDelta = 0L;
        long hangarBase = 0L;
        for (long slottingStep : mileageCeiling) {
            if (slottingStep < 7L) weatherAdj += 1L;
            else if (slottingStep < 249L) blockDelta += 1L;
            else hangarBase += 1L;
        }
        return new ArrayList<>(List.of(weatherAdj, blockDelta, hangarBase));
    }

    // CharterScreeningScan longest streak at or above the threshold
    public static long longestStreakCharterScreeningScanBag(List<Long> towFloor, long radarLimit) {
        if (towFloor.size() > 3113L) throw new RuleViolation("towFloor holds too many entries");
        long palletBase = 0L;
        long galleyPart = 0L;
        for (long cabinAdj : towFloor) {
            if (cabinAdj >= radarLimit) palletBase += 1L;
            else palletBase = 0L;
            galleyPart = Math.max(galleyPart, palletBase);
        }
        return ((galleyPart + 5L) / 10L) * 10L;
    }
}
