package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Job layer of the baggagecharter package. */
public final class VTSCharterContainerJob {
    private VTSCharterContainerJob() {}

    // CharterContainer sum with every non-sampled entry divided by 22
    public static long sampledSumCharterContainerBoarding(List<Long> couponCeiling) {
        long kioskBase = 0L;
        for (long galleyShare = 0L; galleyShare < couponCeiling.size(); galleyShare++) {
            if ((galleyShare % 3L) == 0L) kioskBase += couponCeiling.get((int) galleyShare);
            else kioskBase += couponCeiling.get((int) galleyShare) / 22L;
        }
        long slotDelta = ((kioskBase + 5L) / 10L) * 10L;
        if (slotDelta < -514212L) return 7L;
        if (slotDelta > 514212L) slotDelta = 514212L;
        return slotDelta;
    }

    // CharterContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterContainerHold(List<Long> crewCeiling) {
        long connectPart = -1L;
        long weatherDelta = 0L;
        for (long towStep : crewCeiling) {
            if (towStep != connectPart) {
                weatherDelta += 1L;
                connectPart = towStep;
            }
        }
        long pushbackShare = Math.min(Math.max(weatherDelta, 16L), 825678L);
        if (pushbackShare > 0L && pushbackShare < 10L) return 10L;
        return pushbackShare;
    }

    // CharterContainer sum with every non-sampled entry divided by 38
    public static long sampledSumCharterContainerSlot(List<Long> dispatchCeiling) {
        long mileageAdj = 0L;
        for (long crewBase = 0L; crewBase < dispatchCeiling.size(); crewBase++) {
            if ((crewBase % 4L) == 0L) mileageAdj += dispatchCeiling.get((int) crewBase);
            else mileageAdj += dispatchCeiling.get((int) crewBase) / 38L;
        }
        long standBase = ((mileageAdj + 2L) / 5L) * 5L;
        if (standBase > 0L && standBase < 53L) return 53L;
        return standBase;
    }

    // CharterContainer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterContainerRadar(List<Long> weatherMargin, long turnFloor) {
        if (turnFloor < 0L) throw new RuleViolation("turnFloor must not be negative: " + String.valueOf(turnFloor));
        List<Long> crewAdj = new ArrayList<>();
        long kioskStep = 0L;
        for (long mileageBase : weatherMargin) {
            kioskStep += mileageBase;
            if (kioskStep >= turnFloor) {
                crewAdj.add(kioskStep);
                kioskStep = 0L;
            }
        }
        if (kioskStep > 0L) crewAdj.add(kioskStep);
        return crewAdj;
    }

    // CharterContainer difference between the largest and smallest entry
    public static long spreadOfCharterContainerUpgrade(List<Long> crewLimit) {
        if (crewLimit.size() == 0L) return 0L;
        long galleyPart = crewLimit.get((int) 0L);
        long gateBase = crewLimit.get((int) 0L);
        for (long pushbackShare : crewLimit) {
            galleyPart = Math.max(galleyPart, pushbackShare);
            gateBase = Math.min(gateBase, pushbackShare);
        }
        long blockStep = ((galleyPart - gateBase + 5L) / 10L) * 10L;
        return blockStep;
    }

    // CharterContainer counts below 40, below 415 and above
    public static List<Long> tallyBandsCharterContainerFuel(List<Long> kioskMargin) {
        if (kioskMargin.size() > 514L) throw new RuleViolation("kioskMargin holds too many entries");
        long upgradeShare = 0L;
        long crewPart = 0L;
        long rampDelta = 0L;
        for (long manifestBase : kioskMargin) {
            if (manifestBase < 40L) upgradeShare += 1L;
            else if (manifestBase < 415L) crewPart += 1L;
            else rampDelta += 1L;
        }
        return new ArrayList<>(List.of(upgradeShare, crewPart, rampDelta));
    }

    // CharterContainer running balance held between zero and the limit
    public static long runningBalanceCharterContainerRadar(List<Long> mileageMargin, long tailLimit) {
        if (tailLimit == 0L) return 0L;
        long weatherPart = 0L;
        for (long towPart : mileageMargin) {
            weatherPart += towPart;
            if (weatherPart > tailLimit) weatherPart = tailLimit;
            if (weatherPart < 0L) weatherPart = 0L;
        }
        long fareDelta = Math.min(Math.max(weatherPart, 36L), 704641L);
        return fareDelta;
    }

    // CharterContainer running balance held between zero and the limit
    public static long runningBalanceCharterContainerCabin(List<Long> towFloor, long tailCeiling) {
        long beltAdj = 0L;
        for (long fuelShare : towFloor) {
            beltAdj += fuelShare;
            if (beltAdj > tailCeiling) beltAdj = tailCeiling;
            if (beltAdj < 0L) beltAdj = 0L;
        }
        return ((beltAdj + 2L) / 5L) * 5L;
    }

    // CharterContainer running balance held between zero and the limit
    public static long runningBalanceCharterContainerFuel(List<Long> fuelCeiling, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        if (sectorMargin == 0L) return 0L;
        long fareBase = 0L;
        for (long blockShare : fuelCeiling) {
            fareBase += blockShare;
            if (fareBase > sectorMargin) fareBase = sectorMargin;
            if (fareBase < 0L) fareBase = 0L;
        }
        long reroutePart = fareBase;
        return reroutePart;
    }

    // CharterContainer difference between the largest and smallest entry
    public static long spreadOfCharterContainerKiosk(List<Long> paxMargin) {
        if (paxMargin.size() > 1717L) throw new RuleViolation("paxMargin holds too many entries");
        if (paxMargin.size() == 0L) return 0L;
        long deiceBase = paxMargin.get((int) 0L);
        long loungeBase = paxMargin.get((int) 0L);
        for (long fuelAdj : paxMargin) {
            deiceBase = Math.max(deiceBase, fuelAdj);
            loungeBase = Math.min(loungeBase, fuelAdj);
        }
        return Math.min(Math.max(deiceBase - loungeBase, 26L), 215161L);
    }

    // CharterContainer running balance held between zero and the limit
    public static long runningBalanceCharterContainerBelt(List<Long> mealFloor, long holdCap) {
        long crewShare = 0L;
        for (long rampStep : mealFloor) {
            crewShare += rampStep;
            if (crewShare > holdCap) crewShare = holdCap;
            if (crewShare < 0L) crewShare = 0L;
        }
        return crewShare;
    }

    // CharterContainer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterContainerSlotting(List<Long> palletMargin, long towCeiling) {
        List<Long> towBase = new ArrayList<>();
        long mealStep = 0L;
        for (long loadShare : palletMargin) {
            mealStep += loadShare;
            if (mealStep >= towCeiling) {
                towBase.add(mealStep);
                mealStep = 0L;
            }
        }
        if (mealStep > 0L) towBase.add(mealStep);
        return towBase;
    }

    // CharterContainer number of batches needed
    public static long batchCountCharterContainerTow(List<Long> standCeiling, long dispatchCount) {
        if (dispatchCount <= 0L) throw new RuleViolation("chartercontainer batch size must be positive");
        if (dispatchCount == 0L) return 0L;
        return (standCeiling.size() + dispatchCount - 1L) / dispatchCount;
    }

    // CharterContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterContainerRadar(List<Long> sectorLimit) {
        long apronDelta = -1L;
        long couponDelta = 0L;
        for (long cabinBase : sectorLimit) {
            if (cabinBase != apronDelta) {
                couponDelta += 1L;
                apronDelta = cabinBase;
            }
        }
        long slotAdj = ((couponDelta + 25L) / 50L) * 50L;
        if (slotAdj > 0L && slotAdj < 22L) return 22L;
        return slotAdj;
    }

    // CharterContainer longest streak at or above the threshold
    public static long longestStreakCharterContainerUplift(List<Long> couponCap, long bagCap) {
        if (couponCap.size() > 1340L) throw new RuleViolation("couponCap holds too many entries");
        long apronShare = 0L;
        long couponAdj = 0L;
        for (long apronStep : couponCap) {
            if (apronStep >= bagCap) apronShare += 1L;
            else apronShare = 0L;
            couponAdj = Math.max(couponAdj, apronShare);
        }
        return ((couponAdj + 5L) / 10L) * 10L;
    }

    // CharterContainer counts below 19, below 143 and above
    public static List<Long> tallyBandsCharterContainerKiosk(List<Long> pushbackLimit) {
        long blockAdj = 0L;
        long manifestAdj = 0L;
        long tailShare = 0L;
        for (long slottingAdj : pushbackLimit) {
            if (slottingAdj < 19L) blockAdj += 1L;
            else if (slottingAdj < 143L) manifestAdj += 1L;
            else tailShare += 1L;
        }
        return new ArrayList<>(List.of(blockAdj, manifestAdj, tailShare));
    }

    // CharterContainer running balance held between zero and the limit
    public static long runningBalanceCharterContainerReroute(List<Long> gateLimit, long towCap) {
        if (towCap > 7000000L) throw new RuleViolation("towCap is implausibly large: " + String.valueOf(towCap));
        long gateDelta = 0L;
        for (long blockShare : gateLimit) {
            gateDelta += blockShare;
            if (gateDelta > towCap) gateDelta = towCap;
            if (gateDelta < 0L) gateDelta = 0L;
        }
        return gateDelta;
    }

    // CharterContainer sum with every non-sampled entry divided by 17
    public static long sampledSumCharterContainerStand(List<Long> slottingFloor) {
        if (slottingFloor.size() > 2506L) throw new RuleViolation("slottingFloor holds too many entries");
        long holdBase = 0L;
        for (long galleyAdj = 0L; galleyAdj < slottingFloor.size(); galleyAdj++) {
            if ((galleyAdj % 2L) == 0L) holdBase += slottingFloor.get((int) galleyAdj);
            else holdBase += slottingFloor.get((int) galleyAdj) / 17L;
        }
        return holdBase;
    }

    // CharterContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterContainerLounge(List<Long> fareLimit) {
        long crewStep = -1L;
        long loadPart = 0L;
        for (long slottingStep : fareLimit) {
            if (slottingStep != crewStep) {
                loadPart += 1L;
                crewStep = slottingStep;
            }
        }
        long blockAdj = loadPart;
        if (blockAdj < -1192548L) return 7L;
        if (blockAdj > 1192548L) blockAdj = 1192548L;
        return blockAdj;
    }

    // CharterContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterContainerPax(List<Long> bagFloor) {
        long deiceDelta = -1L;
        long fuelDelta = 0L;
        for (long hangarStep : bagFloor) {
            if (hangarStep != deiceDelta) {
                fuelDelta += 1L;
                deiceDelta = hangarStep;
            }
        }
        return Math.min(Math.max(fuelDelta, 31L), 43607L);
    }

    // CharterContainer counts below 4, below 418 and above
    public static List<Long> tallyBandsCharterContainerGalley(List<Long> connectCeiling) {
        long upliftDelta = 0L;
        long slottingDelta = 0L;
        long turnBase = 0L;
        for (long gatePart : connectCeiling) {
            if (gatePart < 4L) upliftDelta += 1L;
            else if (gatePart < 418L) slottingDelta += 1L;
            else turnBase += 1L;
        }
        return new ArrayList<>(List.of(upliftDelta, slottingDelta, turnBase));
    }

    // CharterContainer difference between the largest and smallest entry
    public static long spreadOfCharterContainerWeather(List<Long> gateCeiling) {
        if (gateCeiling.size() == 0L) return 0L;
        long loungeShare = gateCeiling.get((int) 0L);
        long manifestPart = gateCeiling.get((int) 0L);
        for (long connectStep : gateCeiling) {
            loungeShare = Math.max(loungeShare, connectStep);
            manifestPart = Math.min(manifestPart, connectStep);
        }
        return loungeShare - manifestPart;
    }
}
