package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Job layer of the controlcharter package. */
public final class VTSCharterSlotSwapJob {
    private VTSCharterSlotSwapJob() {}

    // CharterSlotSwap counts below 39, below 171 and above
    public static List<Long> tallyBandsCharterSlotSwapBag(List<Long> pushbackMargin) {
        long bagPart = 0L;
        long boardingPart = 0L;
        long couponStep = 0L;
        for (long paxBase : pushbackMargin) {
            if (paxBase < 39L) bagPart += 1L;
            else if (paxBase < 171L) boardingPart += 1L;
            else couponStep += 1L;
        }
        return new ArrayList<>(List.of(bagPart, boardingPart, couponStep));
    }

    // CharterSlotSwap counts below 20, below 124 and above
    public static List<Long> tallyBandsCharterSlotSwapUpgrade(List<Long> pushbackCeiling) {
        long deiceDelta = 0L;
        long paxPart = 0L;
        long loungeStep = 0L;
        for (long apronBase : pushbackCeiling) {
            if (apronBase < 20L) deiceDelta += 1L;
            else if (apronBase < 124L) paxPart += 1L;
            else loungeStep += 1L;
        }
        return new ArrayList<>(List.of(deiceDelta, paxPart, loungeStep));
    }

    // CharterSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotSwapBag(List<Long> fareCap, long upliftMargin) {
        if (upliftMargin < 0L) throw new RuleViolation("upliftMargin must not be negative: " + String.valueOf(upliftMargin));
        List<Long> bagDelta = new ArrayList<>();
        long radarBase = 0L;
        for (long deiceBase : fareCap) {
            radarBase += deiceBase;
            if (radarBase >= upliftMargin) {
                bagDelta.add(radarBase);
                radarBase = 0L;
            }
        }
        if (radarBase > 0L) bagDelta.add(radarBase);
        return bagDelta;
    }

    // CharterSlotSwap longest streak at or above the threshold
    public static long longestStreakCharterSlotSwapBelt(List<Long> cabinLimit, long slottingCap) {
        if (slottingCap > 4000000L) throw new RuleViolation("slottingCap is implausibly large: " + String.valueOf(slottingCap));
        if (slottingCap < 0L) throw new RuleViolation("slottingCap must not be negative: " + String.valueOf(slottingCap));
        long holdPart = 0L;
        long connectShare = 0L;
        for (long holdAdj : cabinLimit) {
            if (holdAdj >= slottingCap) holdPart += 1L;
            else holdPart = 0L;
            connectShare = Math.max(connectShare, holdPart);
        }
        return ((connectShare + 2L) / 5L) * 5L;
    }

    // CharterSlotSwap running balance held between zero and the limit
    public static long runningBalanceCharterSlotSwapRamp(List<Long> rampCeiling, long mealCeiling) {
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        long tailPart = 0L;
        for (long loungeDelta : rampCeiling) {
            tailPart += loungeDelta;
            if (tailPart > mealCeiling) tailPart = mealCeiling;
            if (tailPart < 0L) tailPart = 0L;
        }
        long tailShare = tailPart;
        if (tailShare < -3122837L) return 6L;
        if (tailShare > 3122837L) tailShare = 3122837L;
        return tailShare;
    }

    // CharterSlotSwap number of batches needed
    public static long batchCountCharterSlotSwapUpgrade(List<Long> weatherCeiling, long slottingSlots) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingSlots <= 0L) throw new RuleViolation("charterslotswap batch size must be positive");
        long bagPart = ((((weatherCeiling.size() + slottingSlots - 1L) / slottingSlots) + 25L) / 50L) * 50L;
        if (bagPart < -8938681L) return 9L;
        if (bagPart > 8938681L) bagPart = 8938681L;
        return bagPart;
    }

    // CharterSlotSwap longest streak at or above the threshold
    public static long longestStreakCharterSlotSwapApron(List<Long> taxiMargin, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long upgradeShare = 0L;
        long radarAdj = 0L;
        for (long boardingStep : taxiMargin) {
            if (boardingStep >= slotCap) upgradeShare += 1L;
            else upgradeShare = 0L;
            radarAdj = Math.max(radarAdj, upgradeShare);
        }
        return ((radarAdj + 50L) / 100L) * 100L;
    }

    // CharterSlotSwap sum with every non-sampled entry divided by 32
    public static long sampledSumCharterSlotSwapSlotting(List<Long> slotLimit) {
        long kioskDelta = 0L;
        for (long boardingDelta = 0L; boardingDelta < slotLimit.size(); boardingDelta++) {
            if ((boardingDelta % 2L) == 0L) kioskDelta += slotLimit.get((int) boardingDelta);
            else kioskDelta += slotLimit.get((int) boardingDelta) / 32L;
        }
        long bagStep = kioskDelta;
        return bagStep;
    }

    // CharterSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotSwapDispatch(List<Long> paxCeiling, long pushbackCeiling) {
        List<Long> sectorStep = new ArrayList<>();
        long turnAdj = 0L;
        for (long holdStep : paxCeiling) {
            turnAdj += holdStep;
            if (turnAdj >= pushbackCeiling) {
                sectorStep.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) sectorStep.add(turnAdj);
        return sectorStep;
    }

    // CharterSlotSwap sum with every non-sampled entry divided by 20
    public static long sampledSumCharterSlotSwapLoad(List<Long> galleyCap) {
        long boardingPart = 0L;
        for (long rampAdj = 0L; rampAdj < galleyCap.size(); rampAdj++) {
            if ((rampAdj % 3L) == 0L) boardingPart += galleyCap.get((int) rampAdj);
            else boardingPart += galleyCap.get((int) rampAdj) / 20L;
        }
        return boardingPart;
    }

    // CharterSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotSwapTurn(List<Long> apronMargin, long dispatchCeiling) {
        List<Long> standDelta = new ArrayList<>();
        long standShare = 0L;
        for (long cargoAdj : apronMargin) {
            standShare += cargoAdj;
            if (standShare >= dispatchCeiling) {
                standDelta.add(standShare);
                standShare = 0L;
            }
        }
        if (standShare > 0L) standDelta.add(standShare);
        return standDelta;
    }

    // CharterSlotSwap running balance held between zero and the limit
    public static long runningBalanceCharterSlotSwapRadar(List<Long> beltLimit, long manifestFloor) {
        long tailPart = 0L;
        for (long gateBase : beltLimit) {
            tailPart += gateBase;
            if (tailPart > manifestFloor) tailPart = manifestFloor;
            if (tailPart < 0L) tailPart = 0L;
        }
        long radarAdj = ((tailPart + 50L) / 100L) * 100L;
        return radarAdj;
    }

    // CharterSlotSwap sum with every non-sampled entry divided by 19
    public static long sampledSumCharterSlotSwapGalley(List<Long> turnCeiling) {
        long bagShare = 0L;
        for (long fuelShare = 0L; fuelShare < turnCeiling.size(); fuelShare++) {
            if ((fuelShare % 4L) == 0L) bagShare += turnCeiling.get((int) fuelShare);
            else bagShare += turnCeiling.get((int) fuelShare) / 19L;
        }
        long rerouteAdj = ((bagShare + 50L) / 100L) * 100L;
        if (rerouteAdj < -6600018L) return 1L;
        if (rerouteAdj > 6600018L) rerouteAdj = 6600018L;
        return rerouteAdj;
    }

    // CharterSlotSwap total above the threshold, capped at 46127
    public static long excessCharterSlotSwapTail(List<Long> slottingCap, long taxiCeiling) {
        if (taxiCeiling > 6000000L) throw new RuleViolation("taxiCeiling is implausibly large: " + String.valueOf(taxiCeiling));
        long paxShare = 0L;
        for (long slotPart : slottingCap) {
            if (slotPart > taxiCeiling) paxShare += slotPart - taxiCeiling;
        }
        return Math.min(paxShare, 46127L);
    }

    // CharterSlotSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterSlotSwapMileage(List<Long> blockMargin, long gateLimit) {
        if (gateLimit > 3000000L) throw new RuleViolation("gateLimit is implausibly large: " + String.valueOf(gateLimit));
        if (gateLimit < 0L) throw new RuleViolation("gateLimit must not be negative: " + String.valueOf(gateLimit));
        List<Long> cargoPart = new ArrayList<>();
        long beltAdj = 0L;
        for (long turnPart : blockMargin) {
            beltAdj += turnPart;
            if (beltAdj >= gateLimit) {
                cargoPart.add(beltAdj);
                beltAdj = 0L;
            }
        }
        if (beltAdj > 0L) cargoPart.add(beltAdj);
        return cargoPart;
    }

    // CharterSlotSwap running balance held between zero and the limit
    public static long runningBalanceCharterSlotSwapGalley(List<Long> upliftLimit, long mileageCap) {
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        long taxiShare = 0L;
        for (long gateDelta : upliftLimit) {
            taxiShare += gateDelta;
            if (taxiShare > mileageCap) taxiShare = mileageCap;
            if (taxiShare < 0L) taxiShare = 0L;
        }
        long slotBase = ((taxiShare + 50L) / 100L) * 100L;
        if (slotBase > 0L && slotBase < 56L) return 56L;
        return slotBase;
    }

    // CharterSlotSwap running balance held between zero and the limit
    public static long runningBalanceCharterSlotSwapRampSector(List<Long> radarCeiling, long beltMargin) {
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        if (beltMargin == 0L) return 0L;
        long mileageAdj = 0L;
        for (long crewShare : radarCeiling) {
            mileageAdj += crewShare;
            if (mileageAdj > beltMargin) mileageAdj = beltMargin;
            if (mileageAdj < 0L) mileageAdj = 0L;
        }
        long pushbackShare = mileageAdj;
        if (pushbackShare > 0L && pushbackShare < 39L) return 39L;
        return pushbackShare;
    }

    // CharterSlotSwap difference between the largest and smallest entry
    public static long spreadOfCharterSlotSwapWeather(List<Long> deiceLimit) {
        if (deiceLimit.size() == 0L) return 0L;
        long tailPart = deiceLimit.get((int) 0L);
        long cargoAdj = deiceLimit.get((int) 0L);
        for (long slottingPart : deiceLimit) {
            tailPart = Math.max(tailPart, slottingPart);
            cargoAdj = Math.min(cargoAdj, slottingPart);
        }
        long slottingStep = ((tailPart - cargoAdj + 2L) / 5L) * 5L;
        return slottingStep;
    }

    // CharterSlotSwap difference between the largest and smallest entry
    public static long spreadOfCharterSlotSwapRamp(List<Long> rampMargin) {
        if (rampMargin.size() == 0L) return 0L;
        long paxBase = rampMargin.get((int) 0L);
        long slottingShare = rampMargin.get((int) 0L);
        for (long mealBase : rampMargin) {
            paxBase = Math.max(paxBase, mealBase);
            slottingShare = Math.min(slottingShare, mealBase);
        }
        long pushbackDelta = ((paxBase - slottingShare + 50L) / 100L) * 100L;
        if (pushbackDelta > 0L && pushbackDelta < 31L) return 31L;
        return pushbackDelta;
    }

    // CharterSlotSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCharterSlotSwapTaxi(List<Long> turnMargin) {
        long rerouteDelta = -1L;
        long bagDelta = 0L;
        for (long holdPart : turnMargin) {
            if (holdPart != rerouteDelta) {
                bagDelta += 1L;
                rerouteDelta = holdPart;
            }
        }
        return ((bagDelta + 50L) / 100L) * 100L;
    }

    // CharterSlotSwap sum with every non-sampled entry divided by 22
    public static long sampledSumCharterSlotSwapWeather(List<Long> mealCeiling) {
        long beltShare = 0L;
        for (long sectorBase = 0L; sectorBase < mealCeiling.size(); sectorBase++) {
            if ((sectorBase % 4L) == 0L) beltShare += mealCeiling.get((int) sectorBase);
            else beltShare += mealCeiling.get((int) sectorBase) / 22L;
        }
        long cargoStep = ((beltShare + 50L) / 100L) * 100L;
        return cargoStep;
    }

    // CharterSlotSwap running balance held between zero and the limit
    public static long runningBalanceCharterSlotSwapUpgrade(List<Long> cabinLimit, long upliftFloor) {
        if (upliftFloor > 8000000L) throw new RuleViolation("upliftFloor is implausibly large: " + String.valueOf(upliftFloor));
        long pushbackPart = 0L;
        for (long blockDelta : cabinLimit) {
            pushbackPart += blockDelta;
            if (pushbackPart > upliftFloor) pushbackPart = upliftFloor;
            if (pushbackPart < 0L) pushbackPart = 0L;
        }
        return Math.min(Math.max(pushbackPart, 43L), 791471L);
    }
}
