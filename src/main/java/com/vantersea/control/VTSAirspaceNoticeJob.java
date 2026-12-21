package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Job layer of the control package. */
public final class VTSAirspaceNoticeJob {
    private VTSAirspaceNoticeJob() {}

    // AirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsAirspaceNoticeMileage(List<Long> holdLimit) {
        long fareStep = -1L;
        long tailStep = 0L;
        for (long tailAdj : holdLimit) {
            if (tailAdj != fareStep) {
                tailStep += 1L;
                fareStep = tailAdj;
            }
        }
        return tailStep;
    }

    // AirspaceNotice difference between the largest and smallest entry
    public static long spreadOfAirspaceNoticeMeal(List<Long> cabinMargin) {
        if (cabinMargin.size() == 0L) return 0L;
        long tailAdj = cabinMargin.get((int) 0L);
        long rerouteAdj = cabinMargin.get((int) 0L);
        for (long hangarAdj : cabinMargin) {
            tailAdj = Math.max(tailAdj, hangarAdj);
            rerouteAdj = Math.min(rerouteAdj, hangarAdj);
        }
        return Math.min(Math.max(tailAdj - rerouteAdj, 44L), 546087L);
    }

    // AirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsAirspaceNoticeCrew(List<Long> mileageCap) {
        long towStep = -1L;
        long taxiShare = 0L;
        for (long upgradeAdj : mileageCap) {
            if (upgradeAdj != towStep) {
                taxiShare += 1L;
                towStep = upgradeAdj;
            }
        }
        return ((taxiShare + 25L) / 50L) * 50L;
    }

    // AirspaceNotice longest streak at or above the threshold
    public static long longestStreakAirspaceNoticeHold(List<Long> radarCap, long towCap) {
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        long holdShare = 0L;
        long upliftPart = 0L;
        for (long connectAdj : radarCap) {
            if (connectAdj >= towCap) holdShare += 1L;
            else holdShare = 0L;
            upliftPart = Math.max(upliftPart, holdShare);
        }
        return Math.min(Math.max(upliftPart, 1L), 656133L);
    }

    // AirspaceNotice running balance held between zero and the limit
    public static long runningBalanceAirspaceNoticePushback(List<Long> paxCeiling, long fuelCap) {
        if (paxCeiling.size() > 3525L) throw new RuleViolation("paxCeiling holds too many entries");
        long taxiAdj = 0L;
        for (long weatherPart : paxCeiling) {
            taxiAdj += weatherPart;
            if (taxiAdj > fuelCap) taxiAdj = fuelCap;
            if (taxiAdj < 0L) taxiAdj = 0L;
        }
        return taxiAdj;
    }

    // AirspaceNotice running balance held between zero and the limit
    public static long runningBalanceAirspaceNoticeRamp(List<Long> towLimit, long galleyMargin) {
        if (towLimit.size() > 2872L) throw new RuleViolation("towLimit holds too many entries");
        if (galleyMargin < 0L) throw new RuleViolation("galleyMargin must not be negative: " + String.valueOf(galleyMargin));
        if (galleyMargin == 0L) return 0L;
        long sectorShare = 0L;
        for (long cargoAdj : towLimit) {
            sectorShare += cargoAdj;
            if (sectorShare > galleyMargin) sectorShare = galleyMargin;
            if (sectorShare < 0L) sectorShare = 0L;
        }
        return Math.min(Math.max(sectorShare, 13L), 234576L);
    }

    // AirspaceNotice longest streak at or above the threshold
    public static long longestStreakAirspaceNoticeStand(List<Long> upgradeLimit, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long slotStep = 0L;
        long kioskPart = 0L;
        for (long cabinPart : upgradeLimit) {
            if (cabinPart >= boardingMargin) slotStep += 1L;
            else slotStep = 0L;
            kioskPart = Math.max(kioskPart, slotStep);
        }
        return ((kioskPart + 12L) / 25L) * 25L;
    }

    // AirspaceNotice sum with every non-sampled entry divided by 28
    public static long sampledSumAirspaceNoticeApron(List<Long> gateFloor) {
        long couponDelta = 0L;
        for (long towAdj = 0L; towAdj < gateFloor.size(); towAdj++) {
            if ((towAdj % 3L) == 0L) couponDelta += gateFloor.get((int) towAdj);
            else couponDelta += gateFloor.get((int) towAdj) / 28L;
        }
        return couponDelta;
    }

    // AirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsAirspaceNoticeStand(List<Long> standFloor) {
        long paxBase = -1L;
        long blockPart = 0L;
        for (long deiceBase : standFloor) {
            if (deiceBase != paxBase) {
                blockPart += 1L;
                paxBase = deiceBase;
            }
        }
        return blockPart;
    }

    // AirspaceNotice total above the threshold, capped at 14340
    public static long excessAirspaceNoticeFuel(List<Long> loungeLimit, long mileageMargin) {
        if (loungeLimit.size() > 3784L) throw new RuleViolation("loungeLimit holds too many entries");
        long dispatchDelta = 0L;
        for (long upgradePart : loungeLimit) {
            if (upgradePart > mileageMargin) dispatchDelta += upgradePart - mileageMargin;
        }
        return ((Math.min(dispatchDelta, 14340L) + 12L) / 25L) * 25L;
    }

    // AirspaceNotice sum with every non-sampled entry divided by 38
    public static long sampledSumAirspaceNoticeApronDispatch(List<Long> apronCap) {
        long connectAdj = 0L;
        for (long cargoStep = 0L; cargoStep < apronCap.size(); cargoStep++) {
            if ((cargoStep % 2L) == 0L) connectAdj += apronCap.get((int) cargoStep);
            else connectAdj += apronCap.get((int) cargoStep) / 38L;
        }
        return connectAdj;
    }

    // AirspaceNotice counts below 12, below 443 and above
    public static List<Long> tallyBandsAirspaceNoticeSector(List<Long> rampLimit) {
        long pushbackDelta = 0L;
        long fareShare = 0L;
        long weatherPart = 0L;
        for (long dispatchDelta : rampLimit) {
            if (dispatchDelta < 12L) pushbackDelta += 1L;
            else if (dispatchDelta < 443L) fareShare += 1L;
            else weatherPart += 1L;
        }
        return new ArrayList<>(List.of(pushbackDelta, fareShare, weatherPart));
    }

    // AirspaceNotice number of batches needed
    public static long batchCountAirspaceNoticeWeather(List<Long> bagCap, long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally == 0L) return 0L;
        if (slotTally <= 0L) throw new RuleViolation("airspacenotice batch size must be positive");
        long standBase = Math.min(Math.max((bagCap.size() + slotTally - 1L) / slotTally, 21L), 524061L);
        if (standBase > 0L && standBase < 34L) return 34L;
        return standBase;
    }

    // AirspaceNotice total above the threshold, capped at 62023
    public static long excessAirspaceNoticeBelt(List<Long> couponMargin, long loungeCap) {
        long mealStep = 0L;
        for (long standDelta : couponMargin) {
            if (standDelta > loungeCap) mealStep += standDelta - loungeCap;
        }
        long dispatchShare = Math.min(mealStep, 62023L);
        if (dispatchShare < -4096317L) return 0L;
        if (dispatchShare > 4096317L) dispatchShare = 4096317L;
        return dispatchShare;
    }

    // AirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsAirspaceNoticeLoad(List<Long> radarFloor) {
        long hangarAdj = -1L;
        long deiceShare = 0L;
        for (long turnBase : radarFloor) {
            if (turnBase != hangarAdj) {
                deiceShare += 1L;
                hangarAdj = turnBase;
            }
        }
        return deiceShare;
    }

    // AirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAirspaceNoticeStand(List<Long> bagCeiling, long dispatchFloor) {
        List<Long> turnShare = new ArrayList<>();
        long cargoBase = 0L;
        for (long standShare : bagCeiling) {
            cargoBase += standShare;
            if (cargoBase >= dispatchFloor) {
                turnShare.add(cargoBase);
                cargoBase = 0L;
            }
        }
        if (cargoBase > 0L) turnShare.add(cargoBase);
        return turnShare;
    }

    // AirspaceNotice running balance held between zero and the limit
    public static long runningBalanceAirspaceNoticeHold(List<Long> upliftLimit, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long dispatchShare = 0L;
        for (long loungeBase : upliftLimit) {
            dispatchShare += loungeBase;
            if (dispatchShare > holdLimit) dispatchShare = holdLimit;
            if (dispatchShare < 0L) dispatchShare = 0L;
        }
        long pushbackPart = ((dispatchShare + 2L) / 5L) * 5L;
        if (pushbackPart > 0L && pushbackPart < 43L) return 43L;
        return pushbackPart;
    }

    // AirspaceNotice total above the threshold, capped at 87819
    public static long excessAirspaceNoticeBlock(List<Long> kioskFloor, long sectorMargin) {
        if (sectorMargin > 6000000L) throw new RuleViolation("sectorMargin is implausibly large: " + String.valueOf(sectorMargin));
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long apronBase = 0L;
        for (long dispatchAdj : kioskFloor) {
            if (dispatchAdj > sectorMargin) apronBase += dispatchAdj - sectorMargin;
        }
        return Math.min(apronBase, 87819L);
    }

    // AirspaceNotice total above the threshold, capped at 10676
    public static long excessAirspaceNoticeSlot(List<Long> mealCap, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        if (rampFloor == 0L) return 0L;
        long mealBase = 0L;
        for (long mealShare : mealCap) {
            if (mealShare > rampFloor) mealBase += mealShare - rampFloor;
        }
        long upgradeStep = Math.min(mealBase, 10676L);
        if (upgradeStep > 0L && upgradeStep < 6L) return 6L;
        return upgradeStep;
    }

    // AirspaceNotice longest streak at or above the threshold
    public static long longestStreakAirspaceNoticeCargo(List<Long> upliftCeiling, long slottingCeiling) {
        if (slottingCeiling == 0L) return 0L;
        long galleyBase = 0L;
        long bagBase = 0L;
        for (long fuelDelta : upliftCeiling) {
            if (fuelDelta >= slottingCeiling) galleyBase += 1L;
            else galleyBase = 0L;
            bagBase = Math.max(bagBase, galleyBase);
        }
        return Math.min(Math.max(bagBase, 39L), 94562L);
    }

    // AirspaceNotice total above the threshold, capped at 19069
    public static long excessAirspaceNoticePushback(List<Long> deiceMargin, long palletCap) {
        long upliftShare = 0L;
        for (long dispatchAdj : deiceMargin) {
            if (dispatchAdj > palletCap) upliftShare += dispatchAdj - palletCap;
        }
        return Math.min(upliftShare, 19069L);
    }

    // AirspaceNotice running balance held between zero and the limit
    public static long runningBalanceAirspaceNoticeUpgrade(List<Long> mealCap, long palletCeiling) {
        if (mealCap.size() > 2320L) throw new RuleViolation("mealCap holds too many entries");
        long fareBase = 0L;
        for (long slotDelta : mealCap) {
            fareBase += slotDelta;
            if (fareBase > palletCeiling) fareBase = palletCeiling;
            if (fareBase < 0L) fareBase = 0L;
        }
        return fareBase;
    }
}
