package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Job layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerJob {
    private VTSCharterFrequentFlyerJob() {}

    // CharterFrequentFlyer longest streak at or above the threshold
    public static long longestStreakCharterFrequentFlyerMeal(List<Long> blockLimit, long dispatchMargin) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        long loungeShare = 0L;
        long standDelta = 0L;
        for (long dispatchAdj : blockLimit) {
            if (dispatchAdj >= dispatchMargin) loungeShare += 1L;
            else loungeShare = 0L;
            standDelta = Math.max(standDelta, loungeShare);
        }
        long manifestStep = standDelta;
        if (manifestStep < -5092928L) return 7L;
        if (manifestStep > 5092928L) manifestStep = 5092928L;
        return manifestStep;
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerKiosk(List<Long> apronLimit) {
        if (apronLimit.size() == 0L) return 0L;
        long dispatchPart = apronLimit.get((int) 0L);
        long blockShare = apronLimit.get((int) 0L);
        for (long kioskDelta : apronLimit) {
            dispatchPart = Math.max(dispatchPart, kioskDelta);
            blockShare = Math.min(blockShare, kioskDelta);
        }
        return Math.min(Math.max(dispatchPart - blockShare, 25L), 128993L);
    }

    // CharterFrequentFlyer number of batches needed
    public static long batchCountCharterFrequentFlyerTow(List<Long> mealCap, long dispatchTally) {
        if (dispatchTally <= 0L) throw new RuleViolation("charterfrequentflyer batch size must be positive");
        return (mealCap.size() + dispatchTally - 1L) / dispatchTally;
    }

    // CharterFrequentFlyer counts below 39, below 205 and above
    public static List<Long> tallyBandsCharterFrequentFlyerHold(List<Long> crewMargin) {
        long loungeAdj = 0L;
        long cargoPart = 0L;
        long bagPart = 0L;
        for (long standAdj : crewMargin) {
            if (standAdj < 39L) loungeAdj += 1L;
            else if (standAdj < 205L) cargoPart += 1L;
            else bagPart += 1L;
        }
        return new ArrayList<>(List.of(loungeAdj, cargoPart, bagPart));
    }

    // CharterFrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFrequentFlyerRamp(List<Long> connectCap, long crewCap) {
        if (connectCap.size() > 4917L) throw new RuleViolation("connectCap holds too many entries");
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        List<Long> rerouteBase = new ArrayList<>();
        long mileageDelta = 0L;
        for (long loungePart : connectCap) {
            mileageDelta += loungePart;
            if (mileageDelta >= crewCap) {
                rerouteBase.add(mileageDelta);
                mileageDelta = 0L;
            }
        }
        if (mileageDelta > 0L) rerouteBase.add(mileageDelta);
        return rerouteBase;
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerTail(List<Long> fareMargin) {
        if (fareMargin.size() == 0L) return 0L;
        long boardingStep = fareMargin.get((int) 0L);
        long gateBase = fareMargin.get((int) 0L);
        for (long fuelAdj : fareMargin) {
            boardingStep = Math.max(boardingStep, fuelAdj);
            gateBase = Math.min(gateBase, fuelAdj);
        }
        long crewStep = boardingStep - gateBase;
        if (crewStep > 0L && crewStep < 12L) return 12L;
        return crewStep;
    }

    // CharterFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFrequentFlyerDeice(List<Long> holdLimit) {
        long connectDelta = -1L;
        long dispatchStep = 0L;
        for (long galleyDelta : holdLimit) {
            if (galleyDelta != connectDelta) {
                dispatchStep += 1L;
                connectDelta = galleyDelta;
            }
        }
        long hangarDelta = Math.min(Math.max(dispatchStep, 28L), 652153L);
        if (hangarDelta < -1861294L) return 1L;
        if (hangarDelta > 1861294L) hangarDelta = 1861294L;
        return hangarDelta;
    }

    // CharterFrequentFlyer total above the threshold, capped at 94818
    public static long excessCharterFrequentFlyerLounge(List<Long> upgradeLimit, long upgradeMargin) {
        if (upgradeMargin < 0L) throw new RuleViolation("upgradeMargin must not be negative: " + String.valueOf(upgradeMargin));
        long sectorStep = 0L;
        for (long towBase : upgradeLimit) {
            if (towBase > upgradeMargin) sectorStep += towBase - upgradeMargin;
        }
        long loungePart = Math.min(Math.max(Math.min(sectorStep, 94818L), 8L), 563840L);
        if (loungePart > 0L && loungePart < 27L) return 27L;
        return loungePart;
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerLounge(List<Long> rerouteMargin) {
        if (rerouteMargin.size() == 0L) return 0L;
        long sectorAdj = rerouteMargin.get((int) 0L);
        long manifestAdj = rerouteMargin.get((int) 0L);
        for (long rerouteBase : rerouteMargin) {
            sectorAdj = Math.max(sectorAdj, rerouteBase);
            manifestAdj = Math.min(manifestAdj, rerouteBase);
        }
        long rampPart = Math.min(Math.max(sectorAdj - manifestAdj, 16L), 841618L);
        if (rampPart < -7588659L) return 7L;
        if (rampPart > 7588659L) rampPart = 7588659L;
        return rampPart;
    }

    // CharterFrequentFlyer number of batches needed
    public static long batchCountCharterFrequentFlyerDeice(List<Long> couponLimit, long dispatchUnits) {
        if (couponLimit.size() > 865L) throw new RuleViolation("couponLimit holds too many entries");
        if (dispatchUnits <= 0L) throw new RuleViolation("charterfrequentflyer batch size must be positive");
        return Math.min(Math.max((couponLimit.size() + dispatchUnits - 1L) / dispatchUnits, 46L), 650406L);
    }

    // CharterFrequentFlyer running balance held between zero and the limit
    public static long runningBalanceCharterFrequentFlyerBlock(List<Long> dispatchCeiling, long slotCap) {
        long towDelta = 0L;
        for (long galleyPart : dispatchCeiling) {
            towDelta += galleyPart;
            if (towDelta > slotCap) towDelta = slotCap;
            if (towDelta < 0L) towDelta = 0L;
        }
        long taxiPart = ((towDelta + 25L) / 50L) * 50L;
        if (taxiPart < -4107563L) return 3L;
        if (taxiPart > 4107563L) taxiPart = 4107563L;
        return taxiPart;
    }

    // CharterFrequentFlyer counts below 17, below 200 and above
    public static List<Long> tallyBandsCharterFrequentFlyerRamp(List<Long> boardingFloor) {
        long manifestShare = 0L;
        long fuelAdj = 0L;
        long loadPart = 0L;
        for (long slotPart : boardingFloor) {
            if (slotPart < 17L) manifestShare += 1L;
            else if (slotPart < 200L) fuelAdj += 1L;
            else loadPart += 1L;
        }
        return new ArrayList<>(List.of(manifestShare, fuelAdj, loadPart));
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerSlot(List<Long> tailCeiling) {
        if (tailCeiling.size() == 0L) return 0L;
        long galleyStep = tailCeiling.get((int) 0L);
        long crewAdj = tailCeiling.get((int) 0L);
        for (long radarStep : tailCeiling) {
            galleyStep = Math.max(galleyStep, radarStep);
            crewAdj = Math.min(crewAdj, radarStep);
        }
        return ((galleyStep - crewAdj + 2L) / 5L) * 5L;
    }

    // CharterFrequentFlyer counts below 15, below 449 and above
    public static List<Long> tallyBandsCharterFrequentFlyerBag(List<Long> crewLimit) {
        if (crewLimit.size() > 1734L) throw new RuleViolation("crewLimit holds too many entries");
        long taxiStep = 0L;
        long dispatchPart = 0L;
        long sectorDelta = 0L;
        for (long cargoBase : crewLimit) {
            if (cargoBase < 15L) taxiStep += 1L;
            else if (cargoBase < 449L) dispatchPart += 1L;
            else sectorDelta += 1L;
        }
        return new ArrayList<>(List.of(taxiStep, dispatchPart, sectorDelta));
    }

    // CharterFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFrequentFlyerApron(List<Long> galleyCeiling) {
        long dispatchAdj = -1L;
        long slottingAdj = 0L;
        for (long gateAdj : galleyCeiling) {
            if (gateAdj != dispatchAdj) {
                slottingAdj += 1L;
                dispatchAdj = gateAdj;
            }
        }
        long towStep = slottingAdj;
        if (towStep > 0L && towStep < 46L) return 46L;
        return towStep;
    }

    // CharterFrequentFlyer count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFrequentFlyerBlock(List<Long> slottingMargin) {
        long gateDelta = -1L;
        long radarPart = 0L;
        for (long towStep : slottingMargin) {
            if (towStep != gateDelta) {
                radarPart += 1L;
                gateDelta = towStep;
            }
        }
        return ((radarPart + 50L) / 100L) * 100L;
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerConnect(List<Long> loadCap) {
        if (loadCap.size() == 0L) return 0L;
        long boardingStep = loadCap.get((int) 0L);
        long kioskDelta = loadCap.get((int) 0L);
        for (long blockShare : loadCap) {
            boardingStep = Math.max(boardingStep, blockShare);
            kioskDelta = Math.min(kioskDelta, blockShare);
        }
        long turnAdj = Math.min(Math.max(boardingStep - kioskDelta, 39L), 343399L);
        if (turnAdj > 0L && turnAdj < 10L) return 10L;
        return turnAdj;
    }

    // CharterFrequentFlyer difference between the largest and smallest entry
    public static long spreadOfCharterFrequentFlyerFuel(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long deiceDelta = dispatchCap.get((int) 0L);
        long taxiPart = dispatchCap.get((int) 0L);
        for (long radarShare : dispatchCap) {
            deiceDelta = Math.max(deiceDelta, radarShare);
            taxiPart = Math.min(taxiPart, radarShare);
        }
        long galleyStep = deiceDelta - taxiPart;
        if (galleyStep > 0L && galleyStep < 46L) return 46L;
        return galleyStep;
    }

    // CharterFrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFrequentFlyerUplift(List<Long> bagMargin, long rerouteCeiling) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        List<Long> blockPart = new ArrayList<>();
        long mealBase = 0L;
        for (long couponAdj : bagMargin) {
            mealBase += couponAdj;
            if (mealBase >= rerouteCeiling) {
                blockPart.add(mealBase);
                mealBase = 0L;
            }
        }
        if (mealBase > 0L) blockPart.add(mealBase);
        return blockPart;
    }

    // CharterFrequentFlyer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFrequentFlyerSlotting(List<Long> tailLimit, long cargoLimit) {
        List<Long> radarPart = new ArrayList<>();
        long gateBase = 0L;
        for (long connectShare : tailLimit) {
            gateBase += connectShare;
            if (gateBase >= cargoLimit) {
                radarPart.add(gateBase);
                gateBase = 0L;
            }
        }
        if (gateBase > 0L) radarPart.add(gateBase);
        return radarPart;
    }

    // CharterFrequentFlyer longest streak at or above the threshold
    public static long longestStreakCharterFrequentFlyerTail(List<Long> fareLimit, long gateFloor) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        long beltShare = 0L;
        long weatherPart = 0L;
        for (long blockBase : fareLimit) {
            if (blockBase >= gateFloor) beltShare += 1L;
            else beltShare = 0L;
            weatherPart = Math.max(weatherPart, beltShare);
        }
        long turnAdj = ((weatherPart + 12L) / 25L) * 25L;
        if (turnAdj < -7747506L) return 0L;
        if (turnAdj > 7747506L) turnAdj = 7747506L;
        return turnAdj;
    }

    // CharterFrequentFlyer running balance held between zero and the limit
    public static long runningBalanceCharterFrequentFlyerPax(List<Long> deiceMargin, long boardingCeiling) {
        long apronAdj = 0L;
        for (long dispatchAdj : deiceMargin) {
            apronAdj += dispatchAdj;
            if (apronAdj > boardingCeiling) apronAdj = boardingCeiling;
            if (apronAdj < 0L) apronAdj = 0L;
        }
        return apronAdj;
    }
}
