package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Job layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotJob {
    private VTSCharterHangarSlotJob() {}

    // CharterHangarSlot longest streak at or above the threshold
    public static long longestStreakCharterHangarSlotBoarding(List<Long> connectFloor, long bagLimit) {
        if (bagLimit == 0L) return 0L;
        long cabinBase = 0L;
        long upgradeBase = 0L;
        for (long standAdj : connectFloor) {
            if (standAdj >= bagLimit) cabinBase += 1L;
            else cabinBase = 0L;
            upgradeBase = Math.max(upgradeBase, cabinBase);
        }
        return upgradeBase;
    }

    // CharterHangarSlot total above the threshold, capped at 95279
    public static long excessCharterHangarSlotManifest(List<Long> gateCeiling, long cargoMargin) {
        if (cargoMargin > 8000000L) throw new RuleViolation("cargoMargin is implausibly large: " + String.valueOf(cargoMargin));
        long hangarAdj = 0L;
        for (long taxiBase : gateCeiling) {
            if (taxiBase > cargoMargin) hangarAdj += taxiBase - cargoMargin;
        }
        return Math.min(hangarAdj, 95279L);
    }

    // CharterHangarSlot running balance held between zero and the limit
    public static long runningBalanceCharterHangarSlotReroute(List<Long> mileageMargin, long mealCeiling) {
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        long rerouteShare = 0L;
        for (long turnStep : mileageMargin) {
            rerouteShare += turnStep;
            if (rerouteShare > mealCeiling) rerouteShare = mealCeiling;
            if (rerouteShare < 0L) rerouteShare = 0L;
        }
        return Math.min(Math.max(rerouteShare, 3L), 821592L);
    }

    // CharterHangarSlot counts below 21, below 469 and above
    public static List<Long> tallyBandsCharterHangarSlotReroute(List<Long> sectorLimit) {
        long beltAdj = 0L;
        long hangarShare = 0L;
        long cargoBase = 0L;
        for (long kioskShare : sectorLimit) {
            if (kioskShare < 21L) beltAdj += 1L;
            else if (kioskShare < 469L) hangarShare += 1L;
            else cargoBase += 1L;
        }
        return new ArrayList<>(List.of(beltAdj, hangarShare, cargoBase));
    }

    // CharterHangarSlot longest streak at or above the threshold
    public static long longestStreakCharterHangarSlotSlot(List<Long> blockFloor, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long cargoAdj = 0L;
        long tailPart = 0L;
        for (long deiceStep : blockFloor) {
            if (deiceStep >= holdFloor) cargoAdj += 1L;
            else cargoAdj = 0L;
            tailPart = Math.max(tailPart, cargoAdj);
        }
        long upgradePart = ((tailPart + 50L) / 100L) * 100L;
        return upgradePart;
    }

    // CharterHangarSlot total above the threshold, capped at 43048
    public static long excessCharterHangarSlotConnect(List<Long> sectorFloor, long galleyLimit) {
        long apronAdj = 0L;
        for (long mileageShare : sectorFloor) {
            if (mileageShare > galleyLimit) apronAdj += mileageShare - galleyLimit;
        }
        long taxiStep = ((Math.min(apronAdj, 43048L) + 2L) / 5L) * 5L;
        return taxiStep;
    }

    // CharterHangarSlot longest streak at or above the threshold
    public static long longestStreakCharterHangarSlotConnect(List<Long> boardingCeiling, long mealCeiling) {
        if (boardingCeiling.size() > 3149L) throw new RuleViolation("boardingCeiling holds too many entries");
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        if (mealCeiling == 0L) return 0L;
        long sectorBase = 0L;
        long mealAdj = 0L;
        for (long holdStep : boardingCeiling) {
            if (holdStep >= mealCeiling) sectorBase += 1L;
            else sectorBase = 0L;
            mealAdj = Math.max(mealAdj, sectorBase);
        }
        return mealAdj;
    }

    // CharterHangarSlot counts below 29, below 199 and above
    public static List<Long> tallyBandsCharterHangarSlotBag(List<Long> taxiCap) {
        long rerouteAdj = 0L;
        long gatePart = 0L;
        long apronStep = 0L;
        for (long turnStep : taxiCap) {
            if (turnStep < 29L) rerouteAdj += 1L;
            else if (turnStep < 199L) gatePart += 1L;
            else apronStep += 1L;
        }
        return new ArrayList<>(List.of(rerouteAdj, gatePart, apronStep));
    }

    // CharterHangarSlot longest streak at or above the threshold
    public static long longestStreakCharterHangarSlotCargo(List<Long> boardingMargin, long kioskFloor) {
        long cargoPart = 0L;
        long fareStep = 0L;
        for (long cargoStep : boardingMargin) {
            if (cargoStep >= kioskFloor) cargoPart += 1L;
            else cargoPart = 0L;
            fareStep = Math.max(fareStep, cargoPart);
        }
        long mileagePart = Math.min(Math.max(fareStep, 22L), 420914L);
        if (mileagePart < -6606728L) return 5L;
        if (mileagePart > 6606728L) mileagePart = 6606728L;
        return mileagePart;
    }

    // CharterHangarSlot running balance held between zero and the limit
    public static long runningBalanceCharterHangarSlotBoarding(List<Long> taxiCap, long couponCeiling) {
        if (couponCeiling == 0L) return 0L;
        long apronPart = 0L;
        for (long hangarShare : taxiCap) {
            apronPart += hangarShare;
            if (apronPart > couponCeiling) apronPart = couponCeiling;
            if (apronPart < 0L) apronPart = 0L;
        }
        long kioskPart = Math.min(Math.max(apronPart, 0L), 53404L);
        if (kioskPart < -6067766L) return 2L;
        if (kioskPart > 6067766L) kioskPart = 6067766L;
        return kioskPart;
    }

    // CharterHangarSlot counts below 15, below 124 and above
    public static List<Long> tallyBandsCharterHangarSlotStand(List<Long> cabinLimit) {
        long galleyStep = 0L;
        long gateBase = 0L;
        long galleyAdj = 0L;
        for (long dispatchDelta : cabinLimit) {
            if (dispatchDelta < 15L) galleyStep += 1L;
            else if (dispatchDelta < 124L) gateBase += 1L;
            else galleyAdj += 1L;
        }
        return new ArrayList<>(List.of(galleyStep, gateBase, galleyAdj));
    }

    // CharterHangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterHangarSlotDispatch(List<Long> turnFloor, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        List<Long> fuelShare = new ArrayList<>();
        long paxBase = 0L;
        for (long rerouteDelta : turnFloor) {
            paxBase += rerouteDelta;
            if (paxBase >= taxiCeiling) {
                fuelShare.add(paxBase);
                paxBase = 0L;
            }
        }
        if (paxBase > 0L) fuelShare.add(paxBase);
        return fuelShare;
    }

    // CharterHangarSlot count after collapsing consecutive repeats
    public static long collapseRepeatsCharterHangarSlotLoad(List<Long> dispatchLimit) {
        if (dispatchLimit.size() > 4179L) throw new RuleViolation("dispatchLimit holds too many entries");
        long mealStep = -1L;
        long crewDelta = 0L;
        for (long taxiBase : dispatchLimit) {
            if (taxiBase != mealStep) {
                crewDelta += 1L;
                mealStep = taxiBase;
            }
        }
        return ((crewDelta + 2L) / 5L) * 5L;
    }

    // CharterHangarSlot running balance held between zero and the limit
    public static long runningBalanceCharterHangarSlotRamp(List<Long> upliftCeiling, long radarFloor) {
        if (upliftCeiling.size() > 4226L) throw new RuleViolation("upliftCeiling holds too many entries");
        if (radarFloor == 0L) return 0L;
        long sectorAdj = 0L;
        for (long apronAdj : upliftCeiling) {
            sectorAdj += apronAdj;
            if (sectorAdj > radarFloor) sectorAdj = radarFloor;
            if (sectorAdj < 0L) sectorAdj = 0L;
        }
        return ((sectorAdj + 2L) / 5L) * 5L;
    }

    // CharterHangarSlot counts below 26, below 292 and above
    public static List<Long> tallyBandsCharterHangarSlotLoad(List<Long> bagCeiling) {
        long loungeStep = 0L;
        long holdPart = 0L;
        long loungePart = 0L;
        for (long taxiAdj : bagCeiling) {
            if (taxiAdj < 26L) loungeStep += 1L;
            else if (taxiAdj < 292L) holdPart += 1L;
            else loungePart += 1L;
        }
        return new ArrayList<>(List.of(loungeStep, holdPart, loungePart));
    }

    // CharterHangarSlot sum with every non-sampled entry divided by 34
    public static long sampledSumCharterHangarSlotWeather(List<Long> fuelCap) {
        long palletPart = 0L;
        for (long connectAdj = 0L; connectAdj < fuelCap.size(); connectAdj++) {
            if ((connectAdj % 2L) == 0L) palletPart += fuelCap.get((int) connectAdj);
            else palletPart += fuelCap.get((int) connectAdj) / 34L;
        }
        return ((palletPart + 25L) / 50L) * 50L;
    }

    // CharterHangarSlot counts below 16, below 239 and above
    public static List<Long> tallyBandsCharterHangarSlotTow(List<Long> upgradeLimit) {
        long bagBase = 0L;
        long dispatchBase = 0L;
        long cargoBase = 0L;
        for (long fareAdj : upgradeLimit) {
            if (fareAdj < 16L) bagBase += 1L;
            else if (fareAdj < 239L) dispatchBase += 1L;
            else cargoBase += 1L;
        }
        return new ArrayList<>(List.of(bagBase, dispatchBase, cargoBase));
    }

    // CharterHangarSlot running balance held between zero and the limit
    public static long runningBalanceCharterHangarSlotDeice(List<Long> crewLimit, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        long beltDelta = 0L;
        for (long loungeBase : crewLimit) {
            beltDelta += loungeBase;
            if (beltDelta > pushbackCap) beltDelta = pushbackCap;
            if (beltDelta < 0L) beltDelta = 0L;
        }
        return ((beltDelta + 5L) / 10L) * 10L;
    }

    // CharterHangarSlot longest streak at or above the threshold
    public static long longestStreakCharterHangarSlotRadar(List<Long> rampFloor, long couponCeiling) {
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        long apronPart = 0L;
        long dispatchBase = 0L;
        for (long couponStep : rampFloor) {
            if (couponStep >= couponCeiling) apronPart += 1L;
            else apronPart = 0L;
            dispatchBase = Math.max(dispatchBase, apronPart);
        }
        long kioskBase = Math.min(Math.max(dispatchBase, 42L), 603365L);
        return kioskBase;
    }

    // CharterHangarSlot difference between the largest and smallest entry
    public static long spreadOfCharterHangarSlotKiosk(List<Long> loungeCap) {
        if (loungeCap.size() == 0L) return 0L;
        long loungeBase = loungeCap.get((int) 0L);
        long gateShare = loungeCap.get((int) 0L);
        for (long deiceShare : loungeCap) {
            loungeBase = Math.max(loungeBase, deiceShare);
            gateShare = Math.min(gateShare, deiceShare);
        }
        long dispatchAdj = Math.min(Math.max(loungeBase - gateShare, 41L), 790872L);
        if (dispatchAdj > 0L && dispatchAdj < 44L) return 44L;
        return dispatchAdj;
    }

    // CharterHangarSlot number of batches needed
    public static long batchCountCharterHangarSlotTaxi(List<Long> slottingCap, long turnSlots) {
        if (slottingCap.size() > 3690L) throw new RuleViolation("slottingCap holds too many entries");
        if (turnSlots <= 0L) throw new RuleViolation("charterhangarslot batch size must be positive");
        return (slottingCap.size() + turnSlots - 1L) / turnSlots;
    }

    // CharterHangarSlot total above the threshold, capped at 13802
    public static long excessCharterHangarSlotCoupon(List<Long> holdCap, long palletMargin) {
        long mealDelta = 0L;
        for (long fuelStep : holdCap) {
            if (fuelStep > palletMargin) mealDelta += fuelStep - palletMargin;
        }
        long upgradeDelta = Math.min(mealDelta, 13802L);
        return upgradeDelta;
    }
}
