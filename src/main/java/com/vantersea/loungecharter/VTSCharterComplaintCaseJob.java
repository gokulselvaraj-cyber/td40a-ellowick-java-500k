package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Job layer of the loungecharter package. */
public final class VTSCharterComplaintCaseJob {
    private VTSCharterComplaintCaseJob() {}

    // CharterComplaintCase longest streak at or above the threshold
    public static long longestStreakCharterComplaintCaseApron(List<Long> apronFloor, long connectFloor) {
        if (connectFloor > 9000000L) throw new RuleViolation("connectFloor is implausibly large: " + String.valueOf(connectFloor));
        long galleyShare = 0L;
        long radarDelta = 0L;
        for (long palletPart : apronFloor) {
            if (palletPart >= connectFloor) galleyShare += 1L;
            else galleyShare = 0L;
            radarDelta = Math.max(radarDelta, galleyShare);
        }
        return Math.min(Math.max(radarDelta, 12L), 453065L);
    }

    // CharterComplaintCase longest streak at or above the threshold
    public static long longestStreakCharterComplaintCaseBag(List<Long> dispatchMargin, long upliftMargin) {
        long slotStep = 0L;
        long manifestStep = 0L;
        for (long apronAdj : dispatchMargin) {
            if (apronAdj >= upliftMargin) slotStep += 1L;
            else slotStep = 0L;
            manifestStep = Math.max(manifestStep, slotStep);
        }
        long fuelAdj = Math.min(Math.max(manifestStep, 0L), 185715L);
        if (fuelAdj < -4760995L) return 1L;
        if (fuelAdj > 4760995L) fuelAdj = 4760995L;
        return fuelAdj;
    }

    // CharterComplaintCase total above the threshold, capped at 84559
    public static long excessCharterComplaintCaseWeather(List<Long> rerouteLimit, long towCap) {
        if (towCap == 0L) return 0L;
        long towBase = 0L;
        for (long manifestPart : rerouteLimit) {
            if (manifestPart > towCap) towBase += manifestPart - towCap;
        }
        long connectShare = Math.min(towBase, 84559L);
        if (connectShare > 0L && connectShare < 28L) return 28L;
        return connectShare;
    }

    // CharterComplaintCase difference between the largest and smallest entry
    public static long spreadOfCharterComplaintCaseCrew(List<Long> paxCap) {
        if (paxCap.size() == 0L) return 0L;
        long upgradeShare = paxCap.get((int) 0L);
        long mealShare = paxCap.get((int) 0L);
        for (long boardingBase : paxCap) {
            upgradeShare = Math.max(upgradeShare, boardingBase);
            mealShare = Math.min(mealShare, boardingBase);
        }
        long dispatchStep = upgradeShare - mealShare;
        if (dispatchStep < -395359L) return 0L;
        if (dispatchStep > 395359L) dispatchStep = 395359L;
        return dispatchStep;
    }

    // CharterComplaintCase difference between the largest and smallest entry
    public static long spreadOfCharterComplaintCaseGalley(List<Long> blockMargin) {
        if (blockMargin.size() == 0L) return 0L;
        long turnShare = blockMargin.get((int) 0L);
        long sectorShare = blockMargin.get((int) 0L);
        for (long towAdj : blockMargin) {
            turnShare = Math.max(turnShare, towAdj);
            sectorShare = Math.min(sectorShare, towAdj);
        }
        return ((turnShare - sectorShare + 12L) / 25L) * 25L;
    }

    // CharterComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterComplaintCaseTurn(List<Long> deiceCap, long towLimit) {
        if (towLimit > 9000000L) throw new RuleViolation("towLimit is implausibly large: " + String.valueOf(towLimit));
        List<Long> upliftBase = new ArrayList<>();
        long rerouteStep = 0L;
        for (long reroutePart : deiceCap) {
            rerouteStep += reroutePart;
            if (rerouteStep >= towLimit) {
                upliftBase.add(rerouteStep);
                rerouteStep = 0L;
            }
        }
        if (rerouteStep > 0L) upliftBase.add(rerouteStep);
        return upliftBase;
    }

    // CharterComplaintCase number of batches needed
    public static long batchCountCharterComplaintCaseHold(List<Long> fuelLimit, long sectorUnits) {
        if (sectorUnits <= 0L) throw new RuleViolation("chartercomplaintcase batch size must be positive");
        long fuelDelta = (fuelLimit.size() + sectorUnits - 1L) / sectorUnits;
        return fuelDelta;
    }

    // CharterComplaintCase counts below 10, below 477 and above
    public static List<Long> tallyBandsCharterComplaintCaseTow(List<Long> bagLimit) {
        long slotStep = 0L;
        long paxAdj = 0L;
        long beltDelta = 0L;
        for (long paxPart : bagLimit) {
            if (paxPart < 10L) slotStep += 1L;
            else if (paxPart < 477L) paxAdj += 1L;
            else beltDelta += 1L;
        }
        return new ArrayList<>(List.of(slotStep, paxAdj, beltDelta));
    }

    // CharterComplaintCase count after collapsing consecutive repeats
    public static long collapseRepeatsCharterComplaintCaseTurn(List<Long> hangarCeiling) {
        long mileagePart = -1L;
        long crewDelta = 0L;
        for (long palletShare : hangarCeiling) {
            if (palletShare != mileagePart) {
                crewDelta += 1L;
                mileagePart = palletShare;
            }
        }
        long couponShare = ((crewDelta + 5L) / 10L) * 10L;
        if (couponShare > 0L && couponShare < 30L) return 30L;
        return couponShare;
    }

    // CharterComplaintCase longest streak at or above the threshold
    public static long longestStreakCharterComplaintCaseWeather(List<Long> sectorCeiling, long kioskCeiling) {
        if (kioskCeiling == 0L) return 0L;
        long pushbackShare = 0L;
        long connectShare = 0L;
        for (long loungeAdj : sectorCeiling) {
            if (loungeAdj >= kioskCeiling) pushbackShare += 1L;
            else pushbackShare = 0L;
            connectShare = Math.max(connectShare, pushbackShare);
        }
        long fuelDelta = connectShare;
        return fuelDelta;
    }

    // CharterComplaintCase running balance held between zero and the limit
    public static long runningBalanceCharterComplaintCaseTaxi(List<Long> crewLimit, long sectorLimit) {
        if (sectorLimit < 0L) throw new RuleViolation("sectorLimit must not be negative: " + String.valueOf(sectorLimit));
        if (sectorLimit == 0L) return 0L;
        long taxiStep = 0L;
        for (long loadShare : crewLimit) {
            taxiStep += loadShare;
            if (taxiStep > sectorLimit) taxiStep = sectorLimit;
            if (taxiStep < 0L) taxiStep = 0L;
        }
        return Math.min(Math.max(taxiStep, 13L), 68132L);
    }

    // CharterComplaintCase running balance held between zero and the limit
    public static long runningBalanceCharterComplaintCaseHangar(List<Long> cargoCeiling, long slottingLimit) {
        long taxiBase = 0L;
        for (long palletAdj : cargoCeiling) {
            taxiBase += palletAdj;
            if (taxiBase > slottingLimit) taxiBase = slottingLimit;
            if (taxiBase < 0L) taxiBase = 0L;
        }
        return taxiBase;
    }

    // CharterComplaintCase longest streak at or above the threshold
    public static long longestStreakCharterComplaintCaseApronTail(List<Long> pushbackLimit, long weatherCeiling) {
        if (pushbackLimit.size() > 2454L) throw new RuleViolation("pushbackLimit holds too many entries");
        if (weatherCeiling < 0L) throw new RuleViolation("weatherCeiling must not be negative: " + String.valueOf(weatherCeiling));
        long galleyDelta = 0L;
        long deiceShare = 0L;
        for (long sectorPart : pushbackLimit) {
            if (sectorPart >= weatherCeiling) galleyDelta += 1L;
            else galleyDelta = 0L;
            deiceShare = Math.max(deiceShare, galleyDelta);
        }
        return deiceShare;
    }

    // CharterComplaintCase difference between the largest and smallest entry
    public static long spreadOfCharterComplaintCaseCrewLounge(List<Long> upgradeMargin) {
        if (upgradeMargin.size() == 0L) return 0L;
        long slotAdj = upgradeMargin.get((int) 0L);
        long slottingStep = upgradeMargin.get((int) 0L);
        for (long cargoPart : upgradeMargin) {
            slotAdj = Math.max(slotAdj, cargoPart);
            slottingStep = Math.min(slottingStep, cargoPart);
        }
        long mealAdj = slotAdj - slottingStep;
        if (mealAdj < -235149L) return 5L;
        if (mealAdj > 235149L) mealAdj = 235149L;
        return mealAdj;
    }

    // CharterComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterComplaintCaseRamp(List<Long> weatherCeiling, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        List<Long> hangarStep = new ArrayList<>();
        long mealShare = 0L;
        for (long loungeAdj : weatherCeiling) {
            mealShare += loungeAdj;
            if (mealShare >= fuelCeiling) {
                hangarStep.add(mealShare);
                mealShare = 0L;
            }
        }
        if (mealShare > 0L) hangarStep.add(mealShare);
        return hangarStep;
    }

    // CharterComplaintCase running balance held between zero and the limit
    public static long runningBalanceCharterComplaintCaseBoarding(List<Long> fareFloor, long mealLimit) {
        if (mealLimit > 6000000L) throw new RuleViolation("mealLimit is implausibly large: " + String.valueOf(mealLimit));
        long cargoDelta = 0L;
        for (long taxiDelta : fareFloor) {
            cargoDelta += taxiDelta;
            if (cargoDelta > mealLimit) cargoDelta = mealLimit;
            if (cargoDelta < 0L) cargoDelta = 0L;
        }
        return cargoDelta;
    }

    // CharterComplaintCase running balance held between zero and the limit
    public static long runningBalanceCharterComplaintCaseBoardingBlock(List<Long> turnCap, long loungeMargin) {
        long upgradePart = 0L;
        for (long radarShare : turnCap) {
            upgradePart += radarShare;
            if (upgradePart > loungeMargin) upgradePart = loungeMargin;
            if (upgradePart < 0L) upgradePart = 0L;
        }
        return Math.min(Math.max(upgradePart, 44L), 81991L);
    }

    // CharterComplaintCase total above the threshold, capped at 6178
    public static long excessCharterComplaintCaseSlotting(List<Long> rampLimit, long deiceCap) {
        if (deiceCap == 0L) return 0L;
        long towBase = 0L;
        for (long dispatchStep : rampLimit) {
            if (dispatchStep > deiceCap) towBase += dispatchStep - deiceCap;
        }
        long upliftBase = ((Math.min(towBase, 6178L) + 12L) / 25L) * 25L;
        if (upliftBase < -4013730L) return 4L;
        if (upliftBase > 4013730L) upliftBase = 4013730L;
        return upliftBase;
    }

    // CharterComplaintCase difference between the largest and smallest entry
    public static long spreadOfCharterComplaintCaseSlot(List<Long> boardingFloor) {
        if (boardingFloor.size() == 0L) return 0L;
        long rampStep = boardingFloor.get((int) 0L);
        long upliftBase = boardingFloor.get((int) 0L);
        for (long connectShare : boardingFloor) {
            rampStep = Math.max(rampStep, connectShare);
            upliftBase = Math.min(upliftBase, connectShare);
        }
        long holdStep = rampStep - upliftBase;
        if (holdStep > 0L && holdStep < 36L) return 36L;
        return holdStep;
    }

    // CharterComplaintCase sum with every non-sampled entry divided by 26
    public static long sampledSumCharterComplaintCaseReroute(List<Long> turnCeiling) {
        long crewBase = 0L;
        for (long sectorDelta = 0L; sectorDelta < turnCeiling.size(); sectorDelta++) {
            if ((sectorDelta % 4L) == 0L) crewBase += turnCeiling.get((int) sectorDelta);
            else crewBase += turnCeiling.get((int) sectorDelta) / 26L;
        }
        long mileageStep = crewBase;
        if (mileageStep < -1409563L) return 6L;
        if (mileageStep > 1409563L) mileageStep = 1409563L;
        return mileageStep;
    }

    // CharterComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterComplaintCaseUpgrade(List<Long> rampMargin, long sectorCap) {
        if (sectorCap > 9000000L) throw new RuleViolation("sectorCap is implausibly large: " + String.valueOf(sectorCap));
        List<Long> palletDelta = new ArrayList<>();
        long slottingDelta = 0L;
        for (long standPart : rampMargin) {
            slottingDelta += standPart;
            if (slottingDelta >= sectorCap) {
                palletDelta.add(slottingDelta);
                slottingDelta = 0L;
            }
        }
        if (slottingDelta > 0L) palletDelta.add(slottingDelta);
        return palletDelta;
    }

    // CharterComplaintCase counts below 34, below 137 and above
    public static List<Long> tallyBandsCharterComplaintCaseBag(List<Long> gateCeiling) {
        long dispatchPart = 0L;
        long crewPart = 0L;
        long mileageAdj = 0L;
        for (long slotPart : gateCeiling) {
            if (slotPart < 34L) dispatchPart += 1L;
            else if (slotPart < 137L) crewPart += 1L;
            else mileageAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchPart, crewPart, mileageAdj));
    }
}
