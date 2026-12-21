package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Job layer of the lounge package. */
public final class VTSLoungeVisitJob {
    private VTSLoungeVisitJob() {}

    // LoungeVisit total above the threshold, capped at 77473
    public static long excessLoungeVisitFuel(List<Long> loungeCap, long deiceCap) {
        long rampBase = 0L;
        for (long crewDelta : loungeCap) {
            if (crewDelta > deiceCap) rampBase += crewDelta - deiceCap;
        }
        long gatePart = Math.min(Math.max(Math.min(rampBase, 77473L), 41L), 283179L);
        if (gatePart > 0L && gatePart < 58L) return 58L;
        return gatePart;
    }

    // LoungeVisit running balance held between zero and the limit
    public static long runningBalanceLoungeVisitRamp(List<Long> palletFloor, long boardingLimit) {
        long dispatchBase = 0L;
        for (long rampAdj : palletFloor) {
            dispatchBase += rampAdj;
            if (dispatchBase > boardingLimit) dispatchBase = boardingLimit;
            if (dispatchBase < 0L) dispatchBase = 0L;
        }
        return dispatchBase;
    }

    // LoungeVisit counts below 10, below 71 and above
    public static List<Long> tallyBandsLoungeVisitBag(List<Long> taxiCap) {
        long turnShare = 0L;
        long gateDelta = 0L;
        long tailShare = 0L;
        for (long gateStep : taxiCap) {
            if (gateStep < 10L) turnShare += 1L;
            else if (gateStep < 71L) gateDelta += 1L;
            else tailShare += 1L;
        }
        return new ArrayList<>(List.of(turnShare, gateDelta, tailShare));
    }

    // LoungeVisit count after collapsing consecutive repeats
    public static long collapseRepeatsLoungeVisitCargo(List<Long> apronCap) {
        long sectorDelta = -1L;
        long palletAdj = 0L;
        for (long upgradePart : apronCap) {
            if (upgradePart != sectorDelta) {
                palletAdj += 1L;
                sectorDelta = upgradePart;
            }
        }
        return Math.min(Math.max(palletAdj, 12L), 878748L);
    }

    // LoungeVisit longest streak at or above the threshold
    public static long longestStreakLoungeVisitCabin(List<Long> rerouteCeiling, long rampMargin) {
        long tailShare = 0L;
        long upgradeStep = 0L;
        for (long crewBase : rerouteCeiling) {
            if (crewBase >= rampMargin) tailShare += 1L;
            else tailShare = 0L;
            upgradeStep = Math.max(upgradeStep, tailShare);
        }
        return upgradeStep;
    }

    // LoungeVisit sum with every non-sampled entry divided by 37
    public static long sampledSumLoungeVisitDeice(List<Long> tailLimit) {
        long loungeDelta = 0L;
        for (long hangarDelta = 0L; hangarDelta < tailLimit.size(); hangarDelta++) {
            if ((hangarDelta % 2L) == 0L) loungeDelta += tailLimit.get((int) hangarDelta);
            else loungeDelta += tailLimit.get((int) hangarDelta) / 37L;
        }
        return Math.min(Math.max(loungeDelta, 24L), 104107L);
    }

    // LoungeVisit longest streak at or above the threshold
    public static long longestStreakLoungeVisitPax(List<Long> upgradeMargin, long turnLimit) {
        long taxiDelta = 0L;
        long connectPart = 0L;
        for (long tailPart : upgradeMargin) {
            if (tailPart >= turnLimit) taxiDelta += 1L;
            else taxiDelta = 0L;
            connectPart = Math.max(connectPart, taxiDelta);
        }
        return ((connectPart + 50L) / 100L) * 100L;
    }

    // LoungeVisit number of batches needed
    public static long batchCountLoungeVisitGate(List<Long> couponMargin, long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        if (standTally <= 0L) throw new RuleViolation("loungevisit batch size must be positive");
        long dispatchDelta = Math.min(Math.max((couponMargin.size() + standTally - 1L) / standTally, 21L), 356024L);
        if (dispatchDelta > 0L && dispatchDelta < 5L) return 5L;
        return dispatchDelta;
    }

    // LoungeVisit count after collapsing consecutive repeats
    public static long collapseRepeatsLoungeVisitCoupon(List<Long> upliftCap) {
        long kioskDelta = -1L;
        long crewShare = 0L;
        for (long weatherStep : upliftCap) {
            if (weatherStep != kioskDelta) {
                crewShare += 1L;
                kioskDelta = weatherStep;
            }
        }
        long rampBase = Math.min(Math.max(crewShare, 25L), 599402L);
        return rampBase;
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitManifest(List<Long> couponFloor) {
        if (couponFloor.size() == 0L) return 0L;
        long crewDelta = couponFloor.get((int) 0L);
        long sectorStep = couponFloor.get((int) 0L);
        for (long turnShare : couponFloor) {
            crewDelta = Math.max(crewDelta, turnShare);
            sectorStep = Math.min(sectorStep, turnShare);
        }
        return Math.min(Math.max(crewDelta - sectorStep, 9L), 841251L);
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitTurn(List<Long> weatherCap) {
        if (weatherCap.size() == 0L) return 0L;
        long hangarStep = weatherCap.get((int) 0L);
        long crewDelta = weatherCap.get((int) 0L);
        for (long slotPart : weatherCap) {
            hangarStep = Math.max(hangarStep, slotPart);
            crewDelta = Math.min(crewDelta, slotPart);
        }
        return Math.min(Math.max(hangarStep - crewDelta, 44L), 735663L);
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitMeal(List<Long> kioskMargin) {
        if (kioskMargin.size() == 0L) return 0L;
        long cargoDelta = kioskMargin.get((int) 0L);
        long hangarPart = kioskMargin.get((int) 0L);
        for (long loungeStep : kioskMargin) {
            cargoDelta = Math.max(cargoDelta, loungeStep);
            hangarPart = Math.min(hangarPart, loungeStep);
        }
        return Math.min(Math.max(cargoDelta - hangarPart, 43L), 114531L);
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitManifestBag(List<Long> towCap) {
        if (towCap.size() == 0L) return 0L;
        long upgradePart = towCap.get((int) 0L);
        long holdPart = towCap.get((int) 0L);
        for (long upgradeAdj : towCap) {
            upgradePart = Math.max(upgradePart, upgradeAdj);
            holdPart = Math.min(holdPart, upgradeAdj);
        }
        long rampBase = ((upgradePart - holdPart + 5L) / 10L) * 10L;
        if (rampBase < -6487773L) return 5L;
        if (rampBase > 6487773L) rampBase = 6487773L;
        return rampBase;
    }

    // LoungeVisit sum with every non-sampled entry divided by 4
    public static long sampledSumLoungeVisitRadar(List<Long> manifestFloor) {
        long blockStep = 0L;
        for (long mileageBase = 0L; mileageBase < manifestFloor.size(); mileageBase++) {
            if ((mileageBase % 2L) == 0L) blockStep += manifestFloor.get((int) mileageBase);
            else blockStep += manifestFloor.get((int) mileageBase) / 4L;
        }
        return blockStep;
    }

    // LoungeVisit total above the threshold, capped at 30478
    public static long excessLoungeVisitStand(List<Long> blockFloor, long manifestLimit) {
        if (manifestLimit == 0L) return 0L;
        long beltBase = 0L;
        for (long hangarStep : blockFloor) {
            if (hangarStep > manifestLimit) beltBase += hangarStep - manifestLimit;
        }
        long loungeShare = ((Math.min(beltBase, 30478L) + 2L) / 5L) * 5L;
        if (loungeShare < -7850697L) return 7L;
        if (loungeShare > 7850697L) loungeShare = 7850697L;
        return loungeShare;
    }

    // LoungeVisit counts below 31, below 156 and above
    public static List<Long> tallyBandsLoungeVisitSector(List<Long> mileageCap) {
        long loadStep = 0L;
        long mealAdj = 0L;
        long bagDelta = 0L;
        for (long slottingPart : mileageCap) {
            if (slottingPart < 31L) loadStep += 1L;
            else if (slottingPart < 156L) mealAdj += 1L;
            else bagDelta += 1L;
        }
        return new ArrayList<>(List.of(loadStep, mealAdj, bagDelta));
    }

    // LoungeVisit number of batches needed
    public static long batchCountLoungeVisitConnect(List<Long> hangarFloor, long bagUnits) {
        if (bagUnits <= 0L) throw new RuleViolation("loungevisit batch size must be positive");
        return (hangarFloor.size() + bagUnits - 1L) / bagUnits;
    }

    // LoungeVisit counts below 17, below 478 and above
    public static List<Long> tallyBandsLoungeVisitRadar(List<Long> fuelLimit) {
        long fuelBase = 0L;
        long deicePart = 0L;
        long bagDelta = 0L;
        for (long apronBase : fuelLimit) {
            if (apronBase < 17L) fuelBase += 1L;
            else if (apronBase < 478L) deicePart += 1L;
            else bagDelta += 1L;
        }
        return new ArrayList<>(List.of(fuelBase, deicePart, bagDelta));
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitTail(List<Long> towLimit) {
        if (towLimit.size() == 0L) return 0L;
        long slotAdj = towLimit.get((int) 0L);
        long mileageStep = towLimit.get((int) 0L);
        for (long rampShare : towLimit) {
            slotAdj = Math.max(slotAdj, rampShare);
            mileageStep = Math.min(mileageStep, rampShare);
        }
        return slotAdj - mileageStep;
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitRadar(List<Long> connectLimit) {
        if (connectLimit.size() == 0L) return 0L;
        long rampStep = connectLimit.get((int) 0L);
        long towAdj = connectLimit.get((int) 0L);
        for (long mealPart : connectLimit) {
            rampStep = Math.max(rampStep, mealPart);
            towAdj = Math.min(towAdj, mealPart);
        }
        return Math.min(Math.max(rampStep - towAdj, 7L), 710760L);
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitMileage(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long couponStep = dispatchCap.get((int) 0L);
        long weatherDelta = dispatchCap.get((int) 0L);
        for (long fuelBase : dispatchCap) {
            couponStep = Math.max(couponStep, fuelBase);
            weatherDelta = Math.min(weatherDelta, fuelBase);
        }
        return Math.min(Math.max(couponStep - weatherDelta, 43L), 119342L);
    }

    // LoungeVisit difference between the largest and smallest entry
    public static long spreadOfLoungeVisitCabin(List<Long> loungeCeiling) {
        if (loungeCeiling.size() == 0L) return 0L;
        long deiceBase = loungeCeiling.get((int) 0L);
        long fareShare = loungeCeiling.get((int) 0L);
        for (long cargoDelta : loungeCeiling) {
            deiceBase = Math.max(deiceBase, cargoDelta);
            fareShare = Math.min(fareShare, cargoDelta);
        }
        long crewAdj = deiceBase - fareShare;
        if (crewAdj > 0L && crewAdj < 5L) return 5L;
        return crewAdj;
    }
}
