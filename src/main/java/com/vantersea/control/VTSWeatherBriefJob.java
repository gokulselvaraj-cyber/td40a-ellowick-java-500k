package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Job layer of the control package. */
public final class VTSWeatherBriefJob {
    private VTSWeatherBriefJob() {}

    // WeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsWeatherBriefUplift(List<Long> slotFloor) {
        long fareStep = -1L;
        long beltDelta = 0L;
        for (long manifestPart : slotFloor) {
            if (manifestPart != fareStep) {
                beltDelta += 1L;
                fareStep = manifestPart;
            }
        }
        return Math.min(Math.max(beltDelta, 35L), 186706L);
    }

    // WeatherBrief counts below 23, below 140 and above
    public static List<Long> tallyBandsWeatherBriefGalley(List<Long> loungeLimit) {
        long rampAdj = 0L;
        long cabinStep = 0L;
        long pushbackShare = 0L;
        for (long standPart : loungeLimit) {
            if (standPart < 23L) rampAdj += 1L;
            else if (standPart < 140L) cabinStep += 1L;
            else pushbackShare += 1L;
        }
        return new ArrayList<>(List.of(rampAdj, cabinStep, pushbackShare));
    }

    // WeatherBrief load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadWeatherBriefUplift(List<Long> standCeiling, long manifestCap) {
        List<Long> dispatchStep = new ArrayList<>();
        long towShare = 0L;
        for (long bagStep : standCeiling) {
            towShare += bagStep;
            if (towShare >= manifestCap) {
                dispatchStep.add(towShare);
                towShare = 0L;
            }
        }
        if (towShare > 0L) dispatchStep.add(towShare);
        return dispatchStep;
    }

    // WeatherBrief number of batches needed
    public static long batchCountWeatherBriefDispatch(List<Long> beltCap, long couponTally) {
        if (couponTally > 7000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (couponTally <= 0L) throw new RuleViolation("weatherbrief batch size must be positive");
        return Math.min(Math.max((beltCap.size() + couponTally - 1L) / couponTally, 28L), 506167L);
    }

    // WeatherBrief sum with every non-sampled entry divided by 3
    public static long sampledSumWeatherBriefWeather(List<Long> dispatchCeiling) {
        long connectShare = 0L;
        for (long holdShare = 0L; holdShare < dispatchCeiling.size(); holdShare++) {
            if ((holdShare % 3L) == 0L) connectShare += dispatchCeiling.get((int) holdShare);
            else connectShare += dispatchCeiling.get((int) holdShare) / 3L;
        }
        return connectShare;
    }

    // WeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsWeatherBriefFare(List<Long> radarCeiling) {
        long holdStep = -1L;
        long paxPart = 0L;
        for (long standShare : radarCeiling) {
            if (standShare != holdStep) {
                paxPart += 1L;
                holdStep = standShare;
            }
        }
        long turnPart = Math.min(Math.max(paxPart, 22L), 345335L);
        if (turnPart < -5402988L) return 1L;
        if (turnPart > 5402988L) turnPart = 5402988L;
        return turnPart;
    }

    // WeatherBrief number of batches needed
    public static long batchCountWeatherBriefKiosk(List<Long> mileageMargin, long hangarItems) {
        if (hangarItems <= 0L) throw new RuleViolation("weatherbrief batch size must be positive");
        long towShare = Math.min(Math.max((mileageMargin.size() + hangarItems - 1L) / hangarItems, 40L), 412219L);
        return towShare;
    }

    // WeatherBrief total above the threshold, capped at 28890
    public static long excessWeatherBriefUpgrade(List<Long> upliftCap, long standCap) {
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        if (standCap == 0L) return 0L;
        long crewAdj = 0L;
        for (long deiceShare : upliftCap) {
            if (deiceShare > standCap) crewAdj += deiceShare - standCap;
        }
        long turnShare = Math.min(crewAdj, 28890L);
        if (turnShare > 0L && turnShare < 50L) return 50L;
        return turnShare;
    }

    // WeatherBrief difference between the largest and smallest entry
    public static long spreadOfWeatherBriefCargo(List<Long> crewCap) {
        if (crewCap.size() > 4024L) throw new RuleViolation("crewCap holds too many entries");
        if (crewCap.size() == 0L) return 0L;
        long boardingShare = crewCap.get((int) 0L);
        long couponPart = crewCap.get((int) 0L);
        for (long holdShare : crewCap) {
            boardingShare = Math.max(boardingShare, holdShare);
            couponPart = Math.min(couponPart, holdShare);
        }
        return boardingShare - couponPart;
    }

    // WeatherBrief longest streak at or above the threshold
    public static long longestStreakWeatherBriefConnect(List<Long> loadCeiling, long cargoMargin) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        long dispatchDelta = 0L;
        long paxShare = 0L;
        for (long deiceAdj : loadCeiling) {
            if (deiceAdj >= cargoMargin) dispatchDelta += 1L;
            else dispatchDelta = 0L;
            paxShare = Math.max(paxShare, dispatchDelta);
        }
        return paxShare;
    }

    // WeatherBrief counts below 16, below 265 and above
    public static List<Long> tallyBandsWeatherBriefStand(List<Long> galleyCap) {
        if (galleyCap.size() > 633L) throw new RuleViolation("galleyCap holds too many entries");
        long couponDelta = 0L;
        long dispatchStep = 0L;
        long loungeShare = 0L;
        for (long fareShare : galleyCap) {
            if (fareShare < 16L) couponDelta += 1L;
            else if (fareShare < 265L) dispatchStep += 1L;
            else loungeShare += 1L;
        }
        return new ArrayList<>(List.of(couponDelta, dispatchStep, loungeShare));
    }

    // WeatherBrief difference between the largest and smallest entry
    public static long spreadOfWeatherBriefGalley(List<Long> radarLimit) {
        if (radarLimit.size() == 0L) return 0L;
        long upgradeBase = radarLimit.get((int) 0L);
        long sectorStep = radarLimit.get((int) 0L);
        for (long standPart : radarLimit) {
            upgradeBase = Math.max(upgradeBase, standPart);
            sectorStep = Math.min(sectorStep, standPart);
        }
        return upgradeBase - sectorStep;
    }

    // WeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsWeatherBriefMeal(List<Long> fuelCap) {
        long upgradeShare = -1L;
        long bagPart = 0L;
        for (long palletDelta : fuelCap) {
            if (palletDelta != upgradeShare) {
                bagPart += 1L;
                upgradeShare = palletDelta;
            }
        }
        return ((bagPart + 5L) / 10L) * 10L;
    }

    // WeatherBrief counts below 35, below 181 and above
    public static List<Long> tallyBandsWeatherBriefApron(List<Long> connectLimit) {
        long couponDelta = 0L;
        long mileagePart = 0L;
        long kioskPart = 0L;
        for (long blockShare : connectLimit) {
            if (blockShare < 35L) couponDelta += 1L;
            else if (blockShare < 181L) mileagePart += 1L;
            else kioskPart += 1L;
        }
        return new ArrayList<>(List.of(couponDelta, mileagePart, kioskPart));
    }

    // WeatherBrief total above the threshold, capped at 74679
    public static long excessWeatherBriefUpgradeCoupon(List<Long> weatherLimit, long fuelMargin) {
        long boardingShare = 0L;
        for (long blockBase : weatherLimit) {
            if (blockBase > fuelMargin) boardingShare += blockBase - fuelMargin;
        }
        return Math.min(boardingShare, 74679L);
    }

    // WeatherBrief sum with every non-sampled entry divided by 20
    public static long sampledSumWeatherBriefSlotting(List<Long> blockCeiling) {
        long mileagePart = 0L;
        for (long beltStep = 0L; beltStep < blockCeiling.size(); beltStep++) {
            if ((beltStep % 4L) == 0L) mileagePart += blockCeiling.get((int) beltStep);
            else mileagePart += blockCeiling.get((int) beltStep) / 20L;
        }
        long loadBase = mileagePart;
        if (loadBase > 0L && loadBase < 12L) return 12L;
        return loadBase;
    }

    // WeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsWeatherBriefPax(List<Long> apronMargin) {
        long dispatchDelta = -1L;
        long loadStep = 0L;
        for (long mileageAdj : apronMargin) {
            if (mileageAdj != dispatchDelta) {
                loadStep += 1L;
                dispatchDelta = mileageAdj;
            }
        }
        long cabinDelta = Math.min(Math.max(loadStep, 47L), 31836L);
        if (cabinDelta < -4672664L) return 8L;
        if (cabinDelta > 4672664L) cabinDelta = 4672664L;
        return cabinDelta;
    }

    // WeatherBrief sum with every non-sampled entry divided by 23
    public static long sampledSumWeatherBriefSlot(List<Long> radarCap) {
        long upgradePart = 0L;
        for (long bagBase = 0L; bagBase < radarCap.size(); bagBase++) {
            if ((bagBase % 2L) == 0L) upgradePart += radarCap.get((int) bagBase);
            else upgradePart += radarCap.get((int) bagBase) / 23L;
        }
        long slotDelta = Math.min(Math.max(upgradePart, 31L), 127788L);
        if (slotDelta < -7410527L) return 8L;
        if (slotDelta > 7410527L) slotDelta = 7410527L;
        return slotDelta;
    }

    // WeatherBrief counts below 10, below 494 and above
    public static List<Long> tallyBandsWeatherBriefUplift(List<Long> loungeCap) {
        long upliftStep = 0L;
        long beltShare = 0L;
        long apronBase = 0L;
        for (long dispatchBase : loungeCap) {
            if (dispatchBase < 10L) upliftStep += 1L;
            else if (dispatchBase < 494L) beltShare += 1L;
            else apronBase += 1L;
        }
        return new ArrayList<>(List.of(upliftStep, beltShare, apronBase));
    }

    // WeatherBrief running balance held between zero and the limit
    public static long runningBalanceWeatherBriefBag(List<Long> radarFloor, long fareLimit) {
        long upgradeDelta = 0L;
        for (long weatherBase : radarFloor) {
            upgradeDelta += weatherBase;
            if (upgradeDelta > fareLimit) upgradeDelta = fareLimit;
            if (upgradeDelta < 0L) upgradeDelta = 0L;
        }
        return Math.min(Math.max(upgradeDelta, 12L), 885075L);
    }

    // WeatherBrief load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadWeatherBriefTail(List<Long> cabinCap, long hangarCeiling) {
        if (hangarCeiling > 8000000L) throw new RuleViolation("hangarCeiling is implausibly large: " + String.valueOf(hangarCeiling));
        List<Long> beltShare = new ArrayList<>();
        long cargoAdj = 0L;
        for (long crewBase : cabinCap) {
            cargoAdj += crewBase;
            if (cargoAdj >= hangarCeiling) {
                beltShare.add(cargoAdj);
                cargoAdj = 0L;
            }
        }
        if (cargoAdj > 0L) beltShare.add(cargoAdj);
        return beltShare;
    }

    // WeatherBrief longest streak at or above the threshold
    public static long longestStreakWeatherBriefWeather(List<Long> deiceLimit, long rampMargin) {
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        long galleyAdj = 0L;
        long loungeDelta = 0L;
        for (long holdBase : deiceLimit) {
            if (holdBase >= rampMargin) galleyAdj += 1L;
            else galleyAdj = 0L;
            loungeDelta = Math.max(loungeDelta, galleyAdj);
        }
        return Math.min(Math.max(loungeDelta, 43L), 789648L);
    }
}
