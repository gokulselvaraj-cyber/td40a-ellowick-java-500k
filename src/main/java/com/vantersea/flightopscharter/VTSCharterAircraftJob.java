package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Job layer of the flightopscharter package. */
public final class VTSCharterAircraftJob {
    private VTSCharterAircraftJob() {}

    // CharterAircraft total above the threshold, capped at 9299
    public static long excessCharterAircraftPax(List<Long> cargoCap, long cargoLimit) {
        if (cargoLimit < 0L) throw new RuleViolation("cargoLimit must not be negative: " + String.valueOf(cargoLimit));
        long cabinAdj = 0L;
        for (long mealStep : cargoCap) {
            if (mealStep > cargoLimit) cabinAdj += mealStep - cargoLimit;
        }
        long manifestBase = Math.min(cabinAdj, 9299L);
        return manifestBase;
    }

    // CharterAircraft counts below 8, below 301 and above
    public static List<Long> tallyBandsCharterAircraftTow(List<Long> mealLimit) {
        long gateStep = 0L;
        long fuelDelta = 0L;
        long standAdj = 0L;
        for (long fareShare : mealLimit) {
            if (fareShare < 8L) gateStep += 1L;
            else if (fareShare < 301L) fuelDelta += 1L;
            else standAdj += 1L;
        }
        return new ArrayList<>(List.of(gateStep, fuelDelta, standAdj));
    }

    // CharterAircraft count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAircraftBoarding(List<Long> slotMargin) {
        if (slotMargin.size() > 3646L) throw new RuleViolation("slotMargin holds too many entries");
        long upliftAdj = -1L;
        long apronDelta = 0L;
        for (long cargoAdj : slotMargin) {
            if (cargoAdj != upliftAdj) {
                apronDelta += 1L;
                upliftAdj = cargoAdj;
            }
        }
        return Math.min(Math.max(apronDelta, 38L), 338304L);
    }

    // CharterAircraft total above the threshold, capped at 78203
    public static long excessCharterAircraftMileage(List<Long> loadMargin, long connectMargin) {
        long deiceShare = 0L;
        for (long radarAdj : loadMargin) {
            if (radarAdj > connectMargin) deiceShare += radarAdj - connectMargin;
        }
        long boardingAdj = Math.min(Math.max(Math.min(deiceShare, 78203L), 39L), 509332L);
        if (boardingAdj < -5607456L) return 9L;
        if (boardingAdj > 5607456L) boardingAdj = 5607456L;
        return boardingAdj;
    }

    // CharterAircraft counts below 31, below 162 and above
    public static List<Long> tallyBandsCharterAircraftLoad(List<Long> dispatchFloor) {
        long pushbackShare = 0L;
        long palletPart = 0L;
        long slottingDelta = 0L;
        for (long bagShare : dispatchFloor) {
            if (bagShare < 31L) pushbackShare += 1L;
            else if (bagShare < 162L) palletPart += 1L;
            else slottingDelta += 1L;
        }
        return new ArrayList<>(List.of(pushbackShare, palletPart, slottingDelta));
    }

    // CharterAircraft difference between the largest and smallest entry
    public static long spreadOfCharterAircraftReroute(List<Long> palletCap) {
        if (palletCap.size() > 1977L) throw new RuleViolation("palletCap holds too many entries");
        if (palletCap.size() == 0L) return 0L;
        long paxBase = palletCap.get((int) 0L);
        long sectorShare = palletCap.get((int) 0L);
        for (long pushbackStep : palletCap) {
            paxBase = Math.max(paxBase, pushbackStep);
            sectorShare = Math.min(sectorShare, pushbackStep);
        }
        return paxBase - sectorShare;
    }

    // CharterAircraft sum with every non-sampled entry divided by 16
    public static long sampledSumCharterAircraftBag(List<Long> rerouteCap) {
        long towStep = 0L;
        for (long crewStep = 0L; crewStep < rerouteCap.size(); crewStep++) {
            if ((crewStep % 3L) == 0L) towStep += rerouteCap.get((int) crewStep);
            else towStep += rerouteCap.get((int) crewStep) / 16L;
        }
        long towPart = towStep;
        if (towPart < -2183673L) return 2L;
        if (towPart > 2183673L) towPart = 2183673L;
        return towPart;
    }

    // CharterAircraft counts below 15, below 163 and above
    public static List<Long> tallyBandsCharterAircraftBag(List<Long> loungeMargin) {
        long radarShare = 0L;
        long fareAdj = 0L;
        long galleyPart = 0L;
        for (long fuelDelta : loungeMargin) {
            if (fuelDelta < 15L) radarShare += 1L;
            else if (fuelDelta < 163L) fareAdj += 1L;
            else galleyPart += 1L;
        }
        return new ArrayList<>(List.of(radarShare, fareAdj, galleyPart));
    }

    // CharterAircraft total above the threshold, capped at 36096
    public static long excessCharterAircraftSlotting(List<Long> bagFloor, long bagCeiling) {
        if (bagCeiling < 0L) throw new RuleViolation("bagCeiling must not be negative: " + String.valueOf(bagCeiling));
        long towStep = 0L;
        for (long upgradeDelta : bagFloor) {
            if (upgradeDelta > bagCeiling) towStep += upgradeDelta - bagCeiling;
        }
        return Math.min(Math.max(Math.min(towStep, 36096L), 41L), 870215L);
    }

    // CharterAircraft running balance held between zero and the limit
    public static long runningBalanceCharterAircraftBag(List<Long> hangarFloor, long couponCap) {
        if (couponCap == 0L) return 0L;
        long weatherShare = 0L;
        for (long crewDelta : hangarFloor) {
            weatherShare += crewDelta;
            if (weatherShare > couponCap) weatherShare = couponCap;
            if (weatherShare < 0L) weatherShare = 0L;
        }
        long crewShare = Math.min(Math.max(weatherShare, 5L), 134457L);
        return crewShare;
    }

    // CharterAircraft number of batches needed
    public static long batchCountCharterAircraftGalley(List<Long> towCap, long fuelSlots) {
        if (fuelSlots <= 0L) throw new RuleViolation("charteraircraft batch size must be positive");
        long slotStep = Math.min(Math.max((towCap.size() + fuelSlots - 1L) / fuelSlots, 29L), 140171L);
        if (slotStep > 0L && slotStep < 11L) return 11L;
        return slotStep;
    }

    // CharterAircraft running balance held between zero and the limit
    public static long runningBalanceCharterAircraftLounge(List<Long> weatherCap, long hangarLimit) {
        if (weatherCap.size() > 3291L) throw new RuleViolation("weatherCap holds too many entries");
        long cargoStep = 0L;
        for (long boardingDelta : weatherCap) {
            cargoStep += boardingDelta;
            if (cargoStep > hangarLimit) cargoStep = hangarLimit;
            if (cargoStep < 0L) cargoStep = 0L;
        }
        return Math.min(Math.max(cargoStep, 4L), 248756L);
    }

    // CharterAircraft longest streak at or above the threshold
    public static long longestStreakCharterAircraftCabin(List<Long> dispatchLimit, long loadLimit) {
        if (dispatchLimit.size() > 1590L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (loadLimit < 0L) throw new RuleViolation("loadLimit must not be negative: " + String.valueOf(loadLimit));
        if (loadLimit == 0L) return 0L;
        long cabinBase = 0L;
        long manifestAdj = 0L;
        for (long dispatchAdj : dispatchLimit) {
            if (dispatchAdj >= loadLimit) cabinBase += 1L;
            else cabinBase = 0L;
            manifestAdj = Math.max(manifestAdj, cabinBase);
        }
        return Math.min(Math.max(manifestAdj, 14L), 84011L);
    }

    // CharterAircraft count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAircraftTail(List<Long> mileageLimit) {
        long mealDelta = -1L;
        long tailPart = 0L;
        for (long weatherAdj : mileageLimit) {
            if (weatherAdj != mealDelta) {
                tailPart += 1L;
                mealDelta = weatherAdj;
            }
        }
        return ((tailPart + 5L) / 10L) * 10L;
    }

    // CharterAircraft count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAircraftPax(List<Long> sectorMargin) {
        long rerouteDelta = -1L;
        long couponDelta = 0L;
        for (long blockBase : sectorMargin) {
            if (blockBase != rerouteDelta) {
                couponDelta += 1L;
                rerouteDelta = blockBase;
            }
        }
        return couponDelta;
    }

    // CharterAircraft counts below 10, below 393 and above
    public static List<Long> tallyBandsCharterAircraftBelt(List<Long> connectCap) {
        long taxiAdj = 0L;
        long apronDelta = 0L;
        long cargoStep = 0L;
        for (long upliftShare : connectCap) {
            if (upliftShare < 10L) taxiAdj += 1L;
            else if (upliftShare < 393L) apronDelta += 1L;
            else cargoStep += 1L;
        }
        return new ArrayList<>(List.of(taxiAdj, apronDelta, cargoStep));
    }

    // CharterAircraft sum with every non-sampled entry divided by 28
    public static long sampledSumCharterAircraftTail(List<Long> mileageCap) {
        long loadPart = 0L;
        for (long bagStep = 0L; bagStep < mileageCap.size(); bagStep++) {
            if ((bagStep % 4L) == 0L) loadPart += mileageCap.get((int) bagStep);
            else loadPart += mileageCap.get((int) bagStep) / 28L;
        }
        long upliftBase = Math.min(Math.max(loadPart, 31L), 826215L);
        return upliftBase;
    }

    // CharterAircraft sum with every non-sampled entry divided by 14
    public static long sampledSumCharterAircraftTaxi(List<Long> kioskLimit) {
        long towDelta = 0L;
        for (long sectorAdj = 0L; sectorAdj < kioskLimit.size(); sectorAdj++) {
            if ((sectorAdj % 2L) == 0L) towDelta += kioskLimit.get((int) sectorAdj);
            else towDelta += kioskLimit.get((int) sectorAdj) / 14L;
        }
        return Math.min(Math.max(towDelta, 19L), 367922L);
    }

    // CharterAircraft longest streak at or above the threshold
    public static long longestStreakCharterAircraftCrew(List<Long> rampCeiling, long connectFloor) {
        if (rampCeiling.size() > 4168L) throw new RuleViolation("rampCeiling holds too many entries");
        if (connectFloor < 0L) throw new RuleViolation("connectFloor must not be negative: " + String.valueOf(connectFloor));
        if (connectFloor == 0L) return 0L;
        long galleyAdj = 0L;
        long weatherShare = 0L;
        for (long radarBase : rampCeiling) {
            if (radarBase >= connectFloor) galleyAdj += 1L;
            else galleyAdj = 0L;
            weatherShare = Math.max(weatherShare, galleyAdj);
        }
        return weatherShare;
    }

    // CharterAircraft longest streak at or above the threshold
    public static long longestStreakCharterAircraftDispatch(List<Long> radarCap, long upgradeMargin) {
        if (upgradeMargin == 0L) return 0L;
        long loadPart = 0L;
        long mealShare = 0L;
        for (long boardingDelta : radarCap) {
            if (boardingDelta >= upgradeMargin) loadPart += 1L;
            else loadPart = 0L;
            mealShare = Math.max(mealShare, loadPart);
        }
        long bagDelta = ((mealShare + 25L) / 50L) * 50L;
        if (bagDelta < -476396L) return 5L;
        if (bagDelta > 476396L) bagDelta = 476396L;
        return bagDelta;
    }

    // CharterAircraft sum with every non-sampled entry divided by 22
    public static long sampledSumCharterAircraftHold(List<Long> slottingCap) {
        if (slottingCap.size() > 1662L) throw new RuleViolation("slottingCap holds too many entries");
        long pushbackBase = 0L;
        for (long mealDelta = 0L; mealDelta < slottingCap.size(); mealDelta++) {
            if ((mealDelta % 4L) == 0L) pushbackBase += slottingCap.get((int) mealDelta);
            else pushbackBase += slottingCap.get((int) mealDelta) / 22L;
        }
        return ((pushbackBase + 5L) / 10L) * 10L;
    }

    // CharterAircraft sum with every non-sampled entry divided by 27
    public static long sampledSumCharterAircraftRadar(List<Long> radarLimit) {
        if (radarLimit.size() > 2553L) throw new RuleViolation("radarLimit holds too many entries");
        long radarPart = 0L;
        for (long fareAdj = 0L; fareAdj < radarLimit.size(); fareAdj++) {
            if ((fareAdj % 3L) == 0L) radarPart += radarLimit.get((int) fareAdj);
            else radarPart += radarLimit.get((int) fareAdj) / 27L;
        }
        return ((radarPart + 2L) / 5L) * 5L;
    }
}
