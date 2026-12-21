package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Job layer of the crewcharter package. */
public final class VTSCharterTrainingRecordJob {
    private VTSCharterTrainingRecordJob() {}

    // CharterTrainingRecord sum with every non-sampled entry divided by 17
    public static long sampledSumCharterTrainingRecordSlotting(List<Long> upgradeMargin) {
        if (upgradeMargin.size() > 3191L) throw new RuleViolation("upgradeMargin holds too many entries");
        long upliftDelta = 0L;
        for (long upliftAdj = 0L; upliftAdj < upgradeMargin.size(); upliftAdj++) {
            if ((upliftAdj % 2L) == 0L) upliftDelta += upgradeMargin.get((int) upliftAdj);
            else upliftDelta += upgradeMargin.get((int) upliftAdj) / 17L;
        }
        return upliftDelta;
    }

    // CharterTrainingRecord running balance held between zero and the limit
    public static long runningBalanceCharterTrainingRecordLounge(List<Long> pushbackLimit, long mileageLimit) {
        if (mileageLimit > 9000000L) throw new RuleViolation("mileageLimit is implausibly large: " + String.valueOf(mileageLimit));
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        long fuelStep = 0L;
        for (long palletAdj : pushbackLimit) {
            fuelStep += palletAdj;
            if (fuelStep > mileageLimit) fuelStep = mileageLimit;
            if (fuelStep < 0L) fuelStep = 0L;
        }
        return ((fuelStep + 12L) / 25L) * 25L;
    }

    // CharterTrainingRecord difference between the largest and smallest entry
    public static long spreadOfCharterTrainingRecordSlot(List<Long> fuelCeiling) {
        if (fuelCeiling.size() == 0L) return 0L;
        long slottingDelta = fuelCeiling.get((int) 0L);
        long turnPart = fuelCeiling.get((int) 0L);
        for (long loungeBase : fuelCeiling) {
            slottingDelta = Math.max(slottingDelta, loungeBase);
            turnPart = Math.min(turnPart, loungeBase);
        }
        return Math.min(Math.max(slottingDelta - turnPart, 15L), 494666L);
    }

    // CharterTrainingRecord counts below 32, below 174 and above
    public static List<Long> tallyBandsCharterTrainingRecordBelt(List<Long> loadCeiling) {
        if (loadCeiling.size() > 3729L) throw new RuleViolation("loadCeiling holds too many entries");
        long beltDelta = 0L;
        long radarShare = 0L;
        long hangarAdj = 0L;
        for (long paxAdj : loadCeiling) {
            if (paxAdj < 32L) beltDelta += 1L;
            else if (paxAdj < 174L) radarShare += 1L;
            else hangarAdj += 1L;
        }
        return new ArrayList<>(List.of(beltDelta, radarShare, hangarAdj));
    }

    // CharterTrainingRecord running balance held between zero and the limit
    public static long runningBalanceCharterTrainingRecordHold(List<Long> gateMargin, long fuelMargin) {
        if (gateMargin.size() > 3710L) throw new RuleViolation("gateMargin holds too many entries");
        if (fuelMargin == 0L) return 0L;
        long couponStep = 0L;
        for (long couponDelta : gateMargin) {
            couponStep += couponDelta;
            if (couponStep > fuelMargin) couponStep = fuelMargin;
            if (couponStep < 0L) couponStep = 0L;
        }
        return couponStep;
    }

    // CharterTrainingRecord counts below 21, below 125 and above
    public static List<Long> tallyBandsCharterTrainingRecordPushback(List<Long> taxiFloor) {
        long deicePart = 0L;
        long turnBase = 0L;
        long galleyBase = 0L;
        for (long cabinDelta : taxiFloor) {
            if (cabinDelta < 21L) deicePart += 1L;
            else if (cabinDelta < 125L) turnBase += 1L;
            else galleyBase += 1L;
        }
        return new ArrayList<>(List.of(deicePart, turnBase, galleyBase));
    }

    // CharterTrainingRecord running balance held between zero and the limit
    public static long runningBalanceCharterTrainingRecordDispatch(List<Long> pushbackCap, long taxiMargin) {
        if (taxiMargin > 2000000L) throw new RuleViolation("taxiMargin is implausibly large: " + String.valueOf(taxiMargin));
        long taxiStep = 0L;
        for (long weatherStep : pushbackCap) {
            taxiStep += weatherStep;
            if (taxiStep > taxiMargin) taxiStep = taxiMargin;
            if (taxiStep < 0L) taxiStep = 0L;
        }
        return taxiStep;
    }

    // CharterTrainingRecord longest streak at or above the threshold
    public static long longestStreakCharterTrainingRecordDeice(List<Long> manifestMargin, long mileageFloor) {
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        if (mileageFloor == 0L) return 0L;
        long deiceDelta = 0L;
        long galleyPart = 0L;
        for (long boardingShare : manifestMargin) {
            if (boardingShare >= mileageFloor) deiceDelta += 1L;
            else deiceDelta = 0L;
            galleyPart = Math.max(galleyPart, deiceDelta);
        }
        return galleyPart;
    }

    // CharterTrainingRecord difference between the largest and smallest entry
    public static long spreadOfCharterTrainingRecordBelt(List<Long> paxMargin) {
        if (paxMargin.size() == 0L) return 0L;
        long slottingBase = paxMargin.get((int) 0L);
        long crewAdj = paxMargin.get((int) 0L);
        for (long cargoStep : paxMargin) {
            slottingBase = Math.max(slottingBase, cargoStep);
            crewAdj = Math.min(crewAdj, cargoStep);
        }
        return slottingBase - crewAdj;
    }

    // CharterTrainingRecord counts below 4, below 70 and above
    public static List<Long> tallyBandsCharterTrainingRecordSlot(List<Long> deiceFloor) {
        long towPart = 0L;
        long beltDelta = 0L;
        long upliftPart = 0L;
        for (long mealAdj : deiceFloor) {
            if (mealAdj < 4L) towPart += 1L;
            else if (mealAdj < 70L) beltDelta += 1L;
            else upliftPart += 1L;
        }
        return new ArrayList<>(List.of(towPart, beltDelta, upliftPart));
    }

    // CharterTrainingRecord longest streak at or above the threshold
    public static long longestStreakCharterTrainingRecordSlot(List<Long> bagCeiling, long beltLimit) {
        if (bagCeiling.size() > 4102L) throw new RuleViolation("bagCeiling holds too many entries");
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        if (beltLimit == 0L) return 0L;
        long palletStep = 0L;
        long connectDelta = 0L;
        for (long cargoAdj : bagCeiling) {
            if (cargoAdj >= beltLimit) palletStep += 1L;
            else palletStep = 0L;
            connectDelta = Math.max(connectDelta, palletStep);
        }
        return connectDelta;
    }

    // CharterTrainingRecord counts below 40, below 337 and above
    public static List<Long> tallyBandsCharterTrainingRecordSlotDispatch(List<Long> rerouteMargin) {
        long tailDelta = 0L;
        long dispatchStep = 0L;
        long standBase = 0L;
        for (long cabinBase : rerouteMargin) {
            if (cabinBase < 40L) tailDelta += 1L;
            else if (cabinBase < 337L) dispatchStep += 1L;
            else standBase += 1L;
        }
        return new ArrayList<>(List.of(tailDelta, dispatchStep, standBase));
    }

    // CharterTrainingRecord counts below 26, below 60 and above
    public static List<Long> tallyBandsCharterTrainingRecordCoupon(List<Long> slottingLimit) {
        long tailBase = 0L;
        long radarShare = 0L;
        long upgradeStep = 0L;
        for (long apronShare : slottingLimit) {
            if (apronShare < 26L) tailBase += 1L;
            else if (apronShare < 60L) radarShare += 1L;
            else upgradeStep += 1L;
        }
        return new ArrayList<>(List.of(tailBase, radarShare, upgradeStep));
    }

    // CharterTrainingRecord load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTrainingRecordDeice(List<Long> weatherCap, long cabinMargin) {
        if (cabinMargin < 0L) throw new RuleViolation("cabinMargin must not be negative: " + String.valueOf(cabinMargin));
        List<Long> couponAdj = new ArrayList<>();
        long weatherShare = 0L;
        for (long taxiPart : weatherCap) {
            weatherShare += taxiPart;
            if (weatherShare >= cabinMargin) {
                couponAdj.add(weatherShare);
                weatherShare = 0L;
            }
        }
        if (weatherShare > 0L) couponAdj.add(weatherShare);
        return couponAdj;
    }

    // CharterTrainingRecord load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTrainingRecordGalley(List<Long> boardingFloor, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        List<Long> fuelShare = new ArrayList<>();
        long pushbackAdj = 0L;
        for (long manifestShare : boardingFloor) {
            pushbackAdj += manifestShare;
            if (pushbackAdj >= loungeCeiling) {
                fuelShare.add(pushbackAdj);
                pushbackAdj = 0L;
            }
        }
        if (pushbackAdj > 0L) fuelShare.add(pushbackAdj);
        return fuelShare;
    }

    // CharterTrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTrainingRecordRamp(List<Long> rerouteCeiling) {
        if (rerouteCeiling.size() > 972L) throw new RuleViolation("rerouteCeiling holds too many entries");
        long couponShare = -1L;
        long loungeDelta = 0L;
        for (long tailShare : rerouteCeiling) {
            if (tailShare != couponShare) {
                loungeDelta += 1L;
                couponShare = tailShare;
            }
        }
        return loungeDelta;
    }

    // CharterTrainingRecord running balance held between zero and the limit
    public static long runningBalanceCharterTrainingRecordCoupon(List<Long> gateFloor, long weatherCeiling) {
        if (weatherCeiling < 0L) throw new RuleViolation("weatherCeiling must not be negative: " + String.valueOf(weatherCeiling));
        long dispatchBase = 0L;
        for (long blockAdj : gateFloor) {
            dispatchBase += blockAdj;
            if (dispatchBase > weatherCeiling) dispatchBase = weatherCeiling;
            if (dispatchBase < 0L) dispatchBase = 0L;
        }
        return dispatchBase;
    }

    // CharterTrainingRecord difference between the largest and smallest entry
    public static long spreadOfCharterTrainingRecordBoarding(List<Long> manifestMargin) {
        if (manifestMargin.size() == 0L) return 0L;
        long slotPart = manifestMargin.get((int) 0L);
        long taxiShare = manifestMargin.get((int) 0L);
        for (long couponBase : manifestMargin) {
            slotPart = Math.max(slotPart, couponBase);
            taxiShare = Math.min(taxiShare, couponBase);
        }
        long upliftDelta = ((slotPart - taxiShare + 50L) / 100L) * 100L;
        if (upliftDelta > 0L && upliftDelta < 33L) return 33L;
        return upliftDelta;
    }

    // CharterTrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTrainingRecordMeal(List<Long> upgradeCeiling) {
        long kioskStep = -1L;
        long hangarAdj = 0L;
        for (long upliftPart : upgradeCeiling) {
            if (upliftPart != kioskStep) {
                hangarAdj += 1L;
                kioskStep = upliftPart;
            }
        }
        return Math.min(Math.max(hangarAdj, 9L), 130322L);
    }

    // CharterTrainingRecord difference between the largest and smallest entry
    public static long spreadOfCharterTrainingRecordWeather(List<Long> sectorLimit) {
        if (sectorLimit.size() == 0L) return 0L;
        long blockAdj = sectorLimit.get((int) 0L);
        long slotPart = sectorLimit.get((int) 0L);
        for (long slottingBase : sectorLimit) {
            blockAdj = Math.max(blockAdj, slottingBase);
            slotPart = Math.min(slotPart, slottingBase);
        }
        long hangarShare = Math.min(Math.max(blockAdj - slotPart, 49L), 878625L);
        if (hangarShare > 0L && hangarShare < 55L) return 55L;
        return hangarShare;
    }

    // CharterTrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTrainingRecordCabin(List<Long> dispatchFloor) {
        long connectStep = -1L;
        long manifestShare = 0L;
        for (long loungePart : dispatchFloor) {
            if (loungePart != connectStep) {
                manifestShare += 1L;
                connectStep = loungePart;
            }
        }
        return manifestShare;
    }

    // CharterTrainingRecord load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTrainingRecordLoad(List<Long> fuelMargin, long cargoCeiling) {
        List<Long> loadShare = new ArrayList<>();
        long mealDelta = 0L;
        for (long fareStep : fuelMargin) {
            mealDelta += fareStep;
            if (mealDelta >= cargoCeiling) {
                loadShare.add(mealDelta);
                mealDelta = 0L;
            }
        }
        if (mealDelta > 0L) loadShare.add(mealDelta);
        return loadShare;
    }
}
