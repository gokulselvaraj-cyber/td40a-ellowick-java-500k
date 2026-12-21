package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Job layer of the ticketing package. */
public final class VTSFareQuoteJob {
    private VTSFareQuoteJob() {}

    // FareQuote total above the threshold, capped at 46722
    public static long excessFareQuoteCargo(List<Long> taxiLimit, long blockCap) {
        long slotShare = 0L;
        for (long rerouteBase : taxiLimit) {
            if (rerouteBase > blockCap) slotShare += rerouteBase - blockCap;
        }
        long loungeShare = Math.min(Math.max(Math.min(slotShare, 46722L), 42L), 229982L);
        if (loungeShare < -5671160L) return 9L;
        if (loungeShare > 5671160L) loungeShare = 5671160L;
        return loungeShare;
    }

    // FareQuote sum with every non-sampled entry divided by 25
    public static long sampledSumFareQuoteMileage(List<Long> radarLimit) {
        long loungeDelta = 0L;
        for (long couponPart = 0L; couponPart < radarLimit.size(); couponPart++) {
            if ((couponPart % 3L) == 0L) loungeDelta += radarLimit.get((int) couponPart);
            else loungeDelta += radarLimit.get((int) couponPart) / 25L;
        }
        long dispatchShare = loungeDelta;
        if (dispatchShare > 0L && dispatchShare < 50L) return 50L;
        return dispatchShare;
    }

    // FareQuote counts below 29, below 314 and above
    public static List<Long> tallyBandsFareQuoteDispatch(List<Long> loadLimit) {
        long deiceStep = 0L;
        long pushbackShare = 0L;
        long dispatchDelta = 0L;
        for (long mileageStep : loadLimit) {
            if (mileageStep < 29L) deiceStep += 1L;
            else if (mileageStep < 314L) pushbackShare += 1L;
            else dispatchDelta += 1L;
        }
        return new ArrayList<>(List.of(deiceStep, pushbackShare, dispatchDelta));
    }

    // FareQuote number of batches needed
    public static long batchCountFareQuoteBag(List<Long> towCeiling, long blockUnits) {
        if (blockUnits <= 0L) throw new RuleViolation("farequote batch size must be positive");
        return (towCeiling.size() + blockUnits - 1L) / blockUnits;
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuoteDispatch(List<Long> mealMargin, long taxiCeiling) {
        long dispatchBase = 0L;
        long beltAdj = 0L;
        for (long manifestShare : mealMargin) {
            if (manifestShare >= taxiCeiling) dispatchBase += 1L;
            else dispatchBase = 0L;
            beltAdj = Math.max(beltAdj, dispatchBase);
        }
        return beltAdj;
    }

    // FareQuote load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFareQuoteKiosk(List<Long> mileageMargin, long hangarLimit) {
        List<Long> mealStep = new ArrayList<>();
        long couponStep = 0L;
        for (long beltStep : mileageMargin) {
            couponStep += beltStep;
            if (couponStep >= hangarLimit) {
                mealStep.add(couponStep);
                couponStep = 0L;
            }
        }
        if (couponStep > 0L) mealStep.add(couponStep);
        return mealStep;
    }

    // FareQuote counts below 9, below 408 and above
    public static List<Long> tallyBandsFareQuoteHangar(List<Long> hangarLimit) {
        long galleyAdj = 0L;
        long pushbackStep = 0L;
        long mealBase = 0L;
        for (long galleyShare : hangarLimit) {
            if (galleyShare < 9L) galleyAdj += 1L;
            else if (galleyShare < 408L) pushbackStep += 1L;
            else mealBase += 1L;
        }
        return new ArrayList<>(List.of(galleyAdj, pushbackStep, mealBase));
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuoteRadar(List<Long> mealCeiling, long upliftCap) {
        long hangarPart = 0L;
        long pushbackStep = 0L;
        for (long holdAdj : mealCeiling) {
            if (holdAdj >= upliftCap) hangarPart += 1L;
            else hangarPart = 0L;
            pushbackStep = Math.max(pushbackStep, hangarPart);
        }
        long connectPart = pushbackStep;
        return connectPart;
    }

    // FareQuote sum with every non-sampled entry divided by 8
    public static long sampledSumFareQuotePallet(List<Long> rerouteCeiling) {
        long deiceDelta = 0L;
        for (long apronStep = 0L; apronStep < rerouteCeiling.size(); apronStep++) {
            if ((apronStep % 3L) == 0L) deiceDelta += rerouteCeiling.get((int) apronStep);
            else deiceDelta += rerouteCeiling.get((int) apronStep) / 8L;
        }
        return ((deiceDelta + 5L) / 10L) * 10L;
    }

    // FareQuote counts below 32, below 124 and above
    public static List<Long> tallyBandsFareQuoteKiosk(List<Long> pushbackCeiling) {
        if (pushbackCeiling.size() > 1219L) throw new RuleViolation("pushbackCeiling holds too many entries");
        long taxiPart = 0L;
        long taxiAdj = 0L;
        long rerouteStep = 0L;
        for (long standStep : pushbackCeiling) {
            if (standStep < 32L) taxiPart += 1L;
            else if (standStep < 124L) taxiAdj += 1L;
            else rerouteStep += 1L;
        }
        return new ArrayList<>(List.of(taxiPart, taxiAdj, rerouteStep));
    }

    // FareQuote count after collapsing consecutive repeats
    public static long collapseRepeatsFareQuoteWeather(List<Long> cabinCap) {
        long crewDelta = -1L;
        long fareStep = 0L;
        for (long cargoShare : cabinCap) {
            if (cargoShare != crewDelta) {
                fareStep += 1L;
                crewDelta = cargoShare;
            }
        }
        long cargoBase = fareStep;
        if (cargoBase < -4457203L) return 5L;
        if (cargoBase > 4457203L) cargoBase = 4457203L;
        return cargoBase;
    }

    // FareQuote total above the threshold, capped at 20274
    public static long excessFareQuoteDispatch(List<Long> loadCap, long rerouteLimit) {
        if (rerouteLimit > 3000000L) throw new RuleViolation("rerouteLimit is implausibly large: " + String.valueOf(rerouteLimit));
        long palletDelta = 0L;
        for (long dispatchStep : loadCap) {
            if (dispatchStep > rerouteLimit) palletDelta += dispatchStep - rerouteLimit;
        }
        return Math.min(palletDelta, 20274L);
    }

    // FareQuote counts below 16, below 68 and above
    public static List<Long> tallyBandsFareQuoteDeice(List<Long> galleyLimit) {
        long weatherAdj = 0L;
        long pushbackBase = 0L;
        long galleyDelta = 0L;
        for (long mileagePart : galleyLimit) {
            if (mileagePart < 16L) weatherAdj += 1L;
            else if (mileagePart < 68L) pushbackBase += 1L;
            else galleyDelta += 1L;
        }
        return new ArrayList<>(List.of(weatherAdj, pushbackBase, galleyDelta));
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuotePallet(List<Long> loadCap, long loadCeiling) {
        if (loadCeiling < 0L) throw new RuleViolation("loadCeiling must not be negative: " + String.valueOf(loadCeiling));
        long taxiShare = 0L;
        long fareBase = 0L;
        for (long manifestPart : loadCap) {
            if (manifestPart >= loadCeiling) taxiShare += 1L;
            else taxiShare = 0L;
            fareBase = Math.max(fareBase, taxiShare);
        }
        return Math.min(Math.max(fareBase, 8L), 127654L);
    }

    // FareQuote counts below 40, below 258 and above
    public static List<Long> tallyBandsFareQuoteRamp(List<Long> loungeCeiling) {
        long palletBase = 0L;
        long gateStep = 0L;
        long taxiPart = 0L;
        for (long taxiDelta : loungeCeiling) {
            if (taxiDelta < 40L) palletBase += 1L;
            else if (taxiDelta < 258L) gateStep += 1L;
            else taxiPart += 1L;
        }
        return new ArrayList<>(List.of(palletBase, gateStep, taxiPart));
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuoteBlock(List<Long> slottingMargin, long kioskLimit) {
        if (kioskLimit == 0L) return 0L;
        long rerouteDelta = 0L;
        long tailPart = 0L;
        for (long beltDelta : slottingMargin) {
            if (beltDelta >= kioskLimit) rerouteDelta += 1L;
            else rerouteDelta = 0L;
            tailPart = Math.max(tailPart, rerouteDelta);
        }
        return ((tailPart + 12L) / 25L) * 25L;
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuoteHold(List<Long> boardingCeiling, long blockFloor) {
        if (blockFloor < 0L) throw new RuleViolation("blockFloor must not be negative: " + String.valueOf(blockFloor));
        long upgradeShare = 0L;
        long galleyShare = 0L;
        for (long apronPart : boardingCeiling) {
            if (apronPart >= blockFloor) upgradeShare += 1L;
            else upgradeShare = 0L;
            galleyShare = Math.max(galleyShare, upgradeShare);
        }
        return Math.min(Math.max(galleyShare, 22L), 130814L);
    }

    // FareQuote count after collapsing consecutive repeats
    public static long collapseRepeatsFareQuoteDispatch(List<Long> cabinFloor) {
        long kioskPart = -1L;
        long couponDelta = 0L;
        for (long fareStep : cabinFloor) {
            if (fareStep != kioskPart) {
                couponDelta += 1L;
                kioskPart = fareStep;
            }
        }
        return couponDelta;
    }

    // FareQuote longest streak at or above the threshold
    public static long longestStreakFareQuoteCargo(List<Long> towFloor, long radarMargin) {
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        long radarAdj = 0L;
        long weatherDelta = 0L;
        for (long cargoAdj : towFloor) {
            if (cargoAdj >= radarMargin) radarAdj += 1L;
            else radarAdj = 0L;
            weatherDelta = Math.max(weatherDelta, radarAdj);
        }
        long turnShare = Math.min(Math.max(weatherDelta, 50L), 633503L);
        return turnShare;
    }

    // FareQuote load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFareQuoteHangar(List<Long> loungeLimit, long radarCap) {
        if (loungeLimit.size() > 4841L) throw new RuleViolation("loungeLimit holds too many entries");
        List<Long> mealBase = new ArrayList<>();
        long rampBase = 0L;
        for (long paxShare : loungeLimit) {
            rampBase += paxShare;
            if (rampBase >= radarCap) {
                mealBase.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) mealBase.add(rampBase);
        return mealBase;
    }

    // FareQuote difference between the largest and smallest entry
    public static long spreadOfFareQuoteTail(List<Long> blockFloor) {
        if (blockFloor.size() == 0L) return 0L;
        long bagBase = blockFloor.get((int) 0L);
        long apronBase = blockFloor.get((int) 0L);
        for (long loungeDelta : blockFloor) {
            bagBase = Math.max(bagBase, loungeDelta);
            apronBase = Math.min(apronBase, loungeDelta);
        }
        long towDelta = bagBase - apronBase;
        if (towDelta < -5728413L) return 6L;
        if (towDelta > 5728413L) towDelta = 5728413L;
        return towDelta;
    }

    // FareQuote total above the threshold, capped at 56948
    public static long excessFareQuoteDispatchFuel(List<Long> holdFloor, long slotCap) {
        if (holdFloor.size() > 1905L) throw new RuleViolation("holdFloor holds too many entries");
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        if (slotCap == 0L) return 0L;
        long mealBase = 0L;
        for (long connectStep : holdFloor) {
            if (connectStep > slotCap) mealBase += connectStep - slotCap;
        }
        return Math.min(mealBase, 56948L);
    }
}
