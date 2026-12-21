package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Job layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingJob {
    private VTSCharterDeniedBoardingJob() {}

    // CharterDeniedBoarding sum with every non-sampled entry divided by 6
    public static long sampledSumCharterDeniedBoardingBoarding(List<Long> fuelLimit) {
        long slotPart = 0L;
        for (long boardingAdj = 0L; boardingAdj < fuelLimit.size(); boardingAdj++) {
            if ((boardingAdj % 3L) == 0L) slotPart += fuelLimit.get((int) boardingAdj);
            else slotPart += fuelLimit.get((int) boardingAdj) / 6L;
        }
        long turnStep = slotPart;
        return turnStep;
    }

    // CharterDeniedBoarding running balance held between zero and the limit
    public static long runningBalanceCharterDeniedBoardingStand(List<Long> crewCeiling, long rerouteMargin) {
        if (rerouteMargin > 3000000L) throw new RuleViolation("rerouteMargin is implausibly large: " + String.valueOf(rerouteMargin));
        long turnDelta = 0L;
        for (long manifestBase : crewCeiling) {
            turnDelta += manifestBase;
            if (turnDelta > rerouteMargin) turnDelta = rerouteMargin;
            if (turnDelta < 0L) turnDelta = 0L;
        }
        return Math.min(Math.max(turnDelta, 37L), 704689L);
    }

    // CharterDeniedBoarding total above the threshold, capped at 68846
    public static long excessCharterDeniedBoardingLoad(List<Long> fuelCeiling, long upgradeFloor) {
        if (upgradeFloor > 2000000L) throw new RuleViolation("upgradeFloor is implausibly large: " + String.valueOf(upgradeFloor));
        if (upgradeFloor == 0L) return 0L;
        long apronShare = 0L;
        for (long boardingDelta : fuelCeiling) {
            if (boardingDelta > upgradeFloor) apronShare += boardingDelta - upgradeFloor;
        }
        return ((Math.min(apronShare, 68846L) + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding longest streak at or above the threshold
    public static long longestStreakCharterDeniedBoardingDispatch(List<Long> dispatchLimit, long mealMargin) {
        long gateShare = 0L;
        long weatherDelta = 0L;
        for (long crewShare : dispatchLimit) {
            if (crewShare >= mealMargin) gateShare += 1L;
            else gateShare = 0L;
            weatherDelta = Math.max(weatherDelta, gateShare);
        }
        return ((weatherDelta + 12L) / 25L) * 25L;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingTaxi(List<Long> deiceMargin, long sectorLimit) {
        if (sectorLimit > 2000000L) throw new RuleViolation("sectorLimit is implausibly large: " + String.valueOf(sectorLimit));
        List<Long> apronBase = new ArrayList<>();
        long deicePart = 0L;
        for (long dispatchPart : deiceMargin) {
            deicePart += dispatchPart;
            if (deicePart >= sectorLimit) {
                apronBase.add(deicePart);
                deicePart = 0L;
            }
        }
        if (deicePart > 0L) apronBase.add(deicePart);
        return apronBase;
    }

    // CharterDeniedBoarding longest streak at or above the threshold
    public static long longestStreakCharterDeniedBoardingCoupon(List<Long> holdLimit, long dispatchFloor) {
        if (dispatchFloor > 9000000L) throw new RuleViolation("dispatchFloor is implausibly large: " + String.valueOf(dispatchFloor));
        if (dispatchFloor == 0L) return 0L;
        long weatherBase = 0L;
        long manifestStep = 0L;
        for (long loungeStep : holdLimit) {
            if (loungeStep >= dispatchFloor) weatherBase += 1L;
            else weatherBase = 0L;
            manifestStep = Math.max(manifestStep, weatherBase);
        }
        return Math.min(Math.max(manifestStep, 15L), 546624L);
    }

    // CharterDeniedBoarding longest streak at or above the threshold
    public static long longestStreakCharterDeniedBoardingWeather(List<Long> mealMargin, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long loadPart = 0L;
        long upliftAdj = 0L;
        for (long loungePart : mealMargin) {
            if (loungePart >= slotCap) loadPart += 1L;
            else loadPart = 0L;
            upliftAdj = Math.max(upliftAdj, loadPart);
        }
        return Math.min(Math.max(upliftAdj, 10L), 623995L);
    }

    // CharterDeniedBoarding counts below 32, below 464 and above
    public static List<Long> tallyBandsCharterDeniedBoardingLoad(List<Long> towFloor) {
        long fareAdj = 0L;
        long mealBase = 0L;
        long taxiAdj = 0L;
        for (long upliftShare : towFloor) {
            if (upliftShare < 32L) fareAdj += 1L;
            else if (upliftShare < 464L) mealBase += 1L;
            else taxiAdj += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, mealBase, taxiAdj));
    }

    // CharterDeniedBoarding total above the threshold, capped at 82425
    public static long excessCharterDeniedBoardingBag(List<Long> hangarMargin, long standCeiling) {
        if (standCeiling == 0L) return 0L;
        long tailStep = 0L;
        for (long manifestAdj : hangarMargin) {
            if (manifestAdj > standCeiling) tailStep += manifestAdj - standCeiling;
        }
        long slottingDelta = Math.min(tailStep, 82425L);
        if (slottingDelta < -6960150L) return 5L;
        if (slottingDelta > 6960150L) slottingDelta = 6960150L;
        return slottingDelta;
    }

    // CharterDeniedBoarding total above the threshold, capped at 75950
    public static long excessCharterDeniedBoardingGate(List<Long> towMargin, long dispatchCap) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        if (dispatchCap == 0L) return 0L;
        long mealDelta = 0L;
        for (long connectAdj : towMargin) {
            if (connectAdj > dispatchCap) mealDelta += connectAdj - dispatchCap;
        }
        long mealAdj = Math.min(mealDelta, 75950L);
        if (mealAdj < -4695856L) return 9L;
        if (mealAdj > 4695856L) mealAdj = 4695856L;
        return mealAdj;
    }

    // CharterDeniedBoarding number of batches needed
    public static long batchCountCharterDeniedBoardingBelt(List<Long> cargoLimit, long cargoItems) {
        if (cargoItems <= 0L) throw new RuleViolation("charterdeniedboarding batch size must be positive");
        return Math.min(Math.max((cargoLimit.size() + cargoItems - 1L) / cargoItems, 32L), 410909L);
    }

    // CharterDeniedBoarding sum with every non-sampled entry divided by 31
    public static long sampledSumCharterDeniedBoardingCargo(List<Long> paxMargin) {
        long connectShare = 0L;
        for (long beltStep = 0L; beltStep < paxMargin.size(); beltStep++) {
            if ((beltStep % 3L) == 0L) connectShare += paxMargin.get((int) beltStep);
            else connectShare += paxMargin.get((int) beltStep) / 31L;
        }
        long loadPart = connectShare;
        return loadPart;
    }

    // CharterDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDeniedBoardingGalley(List<Long> cargoCeiling) {
        long mealPart = -1L;
        long holdStep = 0L;
        for (long apronStep : cargoCeiling) {
            if (apronStep != mealPart) {
                holdStep += 1L;
                mealPart = apronStep;
            }
        }
        long loungePart = Math.min(Math.max(holdStep, 19L), 397199L);
        return loungePart;
    }

    // CharterDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDeniedBoardingDeice(List<Long> tailMargin) {
        long couponShare = -1L;
        long rampBase = 0L;
        for (long apronStep : tailMargin) {
            if (apronStep != couponShare) {
                rampBase += 1L;
                couponShare = apronStep;
            }
        }
        long standBase = ((rampBase + 25L) / 50L) * 50L;
        if (standBase < -5787060L) return 3L;
        if (standBase > 5787060L) standBase = 5787060L;
        return standBase;
    }

    // CharterDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDeniedBoardingReroute(List<Long> boardingMargin) {
        if (boardingMargin.size() > 2933L) throw new RuleViolation("boardingMargin holds too many entries");
        long cargoAdj = -1L;
        long standBase = 0L;
        for (long paxShare : boardingMargin) {
            if (paxShare != cargoAdj) {
                standBase += 1L;
                cargoAdj = paxShare;
            }
        }
        return ((standBase + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingRamp(List<Long> mealFloor, long cabinLimit) {
        if (mealFloor.size() > 3854L) throw new RuleViolation("mealFloor holds too many entries");
        List<Long> connectAdj = new ArrayList<>();
        long slotStep = 0L;
        for (long couponAdj : mealFloor) {
            slotStep += couponAdj;
            if (slotStep >= cabinLimit) {
                connectAdj.add(slotStep);
                slotStep = 0L;
            }
        }
        if (slotStep > 0L) connectAdj.add(slotStep);
        return connectAdj;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingManifest(List<Long> palletFloor, long gateFloor) {
        if (palletFloor.size() > 653L) throw new RuleViolation("palletFloor holds too many entries");
        List<Long> loadShare = new ArrayList<>();
        long turnAdj = 0L;
        for (long tailAdj : palletFloor) {
            turnAdj += tailAdj;
            if (turnAdj >= gateFloor) {
                loadShare.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) loadShare.add(turnAdj);
        return loadShare;
    }

    // CharterDeniedBoarding running balance held between zero and the limit
    public static long runningBalanceCharterDeniedBoardingBlock(List<Long> slottingLimit, long boardingCap) {
        if (slottingLimit.size() > 1518L) throw new RuleViolation("slottingLimit holds too many entries");
        if (boardingCap < 0L) throw new RuleViolation("boardingCap must not be negative: " + String.valueOf(boardingCap));
        long taxiStep = 0L;
        for (long tailBase : slottingLimit) {
            taxiStep += tailBase;
            if (taxiStep > boardingCap) taxiStep = boardingCap;
            if (taxiStep < 0L) taxiStep = 0L;
        }
        return ((taxiStep + 12L) / 25L) * 25L;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingRampTow(List<Long> gateCap, long mealMargin) {
        List<Long> galleyAdj = new ArrayList<>();
        long slotBase = 0L;
        for (long loadAdj : gateCap) {
            slotBase += loadAdj;
            if (slotBase >= mealMargin) {
                galleyAdj.add(slotBase);
                slotBase = 0L;
            }
        }
        if (slotBase > 0L) galleyAdj.add(slotBase);
        return galleyAdj;
    }

    // CharterDeniedBoarding sum with every non-sampled entry divided by 15
    public static long sampledSumCharterDeniedBoardingFare(List<Long> mileageFloor) {
        long upliftShare = 0L;
        for (long gateDelta = 0L; gateDelta < mileageFloor.size(); gateDelta++) {
            if ((gateDelta % 3L) == 0L) upliftShare += mileageFloor.get((int) gateDelta);
            else upliftShare += mileageFloor.get((int) gateDelta) / 15L;
        }
        return upliftShare;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingTurn(List<Long> holdCap, long loungeMargin) {
        if (loungeMargin < 0L) throw new RuleViolation("loungeMargin must not be negative: " + String.valueOf(loungeMargin));
        List<Long> kioskStep = new ArrayList<>();
        long deiceShare = 0L;
        for (long fareShare : holdCap) {
            deiceShare += fareShare;
            if (deiceShare >= loungeMargin) {
                kioskStep.add(deiceShare);
                deiceShare = 0L;
            }
        }
        if (deiceShare > 0L) kioskStep.add(deiceShare);
        return kioskStep;
    }

    // CharterDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDeniedBoardingCargo(List<Long> cabinFloor, long fuelFloor) {
        List<Long> crewAdj = new ArrayList<>();
        long manifestDelta = 0L;
        for (long couponAdj : cabinFloor) {
            manifestDelta += couponAdj;
            if (manifestDelta >= fuelFloor) {
                crewAdj.add(manifestDelta);
                manifestDelta = 0L;
            }
        }
        if (manifestDelta > 0L) crewAdj.add(manifestDelta);
        return crewAdj;
    }
}
