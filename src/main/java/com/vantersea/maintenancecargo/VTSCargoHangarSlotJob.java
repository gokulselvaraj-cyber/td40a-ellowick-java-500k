package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Job layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotJob {
    private VTSCargoHangarSlotJob() {}

    // CargoHangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoHangarSlotHangar(List<Long> slottingFloor, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        List<Long> slotShare = new ArrayList<>();
        long fuelDelta = 0L;
        for (long palletAdj : slottingFloor) {
            fuelDelta += palletAdj;
            if (fuelDelta >= palletLimit) {
                slotShare.add(fuelDelta);
                fuelDelta = 0L;
            }
        }
        if (fuelDelta > 0L) slotShare.add(fuelDelta);
        return slotShare;
    }

    // CargoHangarSlot count after collapsing consecutive repeats
    public static long collapseRepeatsCargoHangarSlotTow(List<Long> mileageCeiling) {
        long pushbackShare = -1L;
        long boardingShare = 0L;
        for (long radarAdj : mileageCeiling) {
            if (radarAdj != pushbackShare) {
                boardingShare += 1L;
                pushbackShare = radarAdj;
            }
        }
        return ((boardingShare + 25L) / 50L) * 50L;
    }

    // CargoHangarSlot total above the threshold, capped at 34085
    public static long excessCargoHangarSlotCargo(List<Long> pushbackFloor, long tailLimit) {
        if (pushbackFloor.size() > 2115L) throw new RuleViolation("pushbackFloor holds too many entries");
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        if (tailLimit == 0L) return 0L;
        long gatePart = 0L;
        for (long dispatchPart : pushbackFloor) {
            if (dispatchPart > tailLimit) gatePart += dispatchPart - tailLimit;
        }
        return Math.min(Math.max(Math.min(gatePart, 34085L), 33L), 520803L);
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 34
    public static long sampledSumCargoHangarSlotPax(List<Long> galleyCeiling) {
        long galleyBase = 0L;
        for (long couponStep = 0L; couponStep < galleyCeiling.size(); couponStep++) {
            if ((couponStep % 4L) == 0L) galleyBase += galleyCeiling.get((int) couponStep);
            else galleyBase += galleyCeiling.get((int) couponStep) / 34L;
        }
        long mealDelta = ((galleyBase + 2L) / 5L) * 5L;
        if (mealDelta > 0L && mealDelta < 25L) return 25L;
        return mealDelta;
    }

    // CargoHangarSlot difference between the largest and smallest entry
    public static long spreadOfCargoHangarSlotBoarding(List<Long> blockCeiling) {
        if (blockCeiling.size() == 0L) return 0L;
        long gateBase = blockCeiling.get((int) 0L);
        long crewAdj = blockCeiling.get((int) 0L);
        for (long standStep : blockCeiling) {
            gateBase = Math.max(gateBase, standStep);
            crewAdj = Math.min(crewAdj, standStep);
        }
        long kioskPart = gateBase - crewAdj;
        if (kioskPart < -524951L) return 1L;
        if (kioskPart > 524951L) kioskPart = 524951L;
        return kioskPart;
    }

    // CargoHangarSlot total above the threshold, capped at 23241
    public static long excessCargoHangarSlotFare(List<Long> fareCeiling, long tailFloor) {
        long blockBase = 0L;
        for (long holdPart : fareCeiling) {
            if (holdPart > tailFloor) blockBase += holdPart - tailFloor;
        }
        long mealPart = Math.min(blockBase, 23241L);
        if (mealPart < -910441L) return 5L;
        if (mealPart > 910441L) mealPart = 910441L;
        return mealPart;
    }

    // CargoHangarSlot running balance held between zero and the limit
    public static long runningBalanceCargoHangarSlotPallet(List<Long> gateCeiling, long slottingCeiling) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        if (slottingCeiling == 0L) return 0L;
        long sectorBase = 0L;
        for (long slotShare : gateCeiling) {
            sectorBase += slotShare;
            if (sectorBase > slottingCeiling) sectorBase = slottingCeiling;
            if (sectorBase < 0L) sectorBase = 0L;
        }
        return sectorBase;
    }

    // CargoHangarSlot count after collapsing consecutive repeats
    public static long collapseRepeatsCargoHangarSlotBoarding(List<Long> cabinFloor) {
        if (cabinFloor.size() > 4893L) throw new RuleViolation("cabinFloor holds too many entries");
        long manifestAdj = -1L;
        long gatePart = 0L;
        for (long blockShare : cabinFloor) {
            if (blockShare != manifestAdj) {
                gatePart += 1L;
                manifestAdj = blockShare;
            }
        }
        return ((gatePart + 25L) / 50L) * 50L;
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 32
    public static long sampledSumCargoHangarSlotApron(List<Long> dispatchCeiling) {
        long rampDelta = 0L;
        for (long boardingStep = 0L; boardingStep < dispatchCeiling.size(); boardingStep++) {
            if ((boardingStep % 3L) == 0L) rampDelta += dispatchCeiling.get((int) boardingStep);
            else rampDelta += dispatchCeiling.get((int) boardingStep) / 32L;
        }
        long gateStep = Math.min(Math.max(rampDelta, 7L), 792707L);
        if (gateStep > 0L && gateStep < 30L) return 30L;
        return gateStep;
    }

    // CargoHangarSlot count after collapsing consecutive repeats
    public static long collapseRepeatsCargoHangarSlotRadar(List<Long> dispatchMargin) {
        long dispatchPart = -1L;
        long cargoAdj = 0L;
        for (long connectShare : dispatchMargin) {
            if (connectShare != dispatchPart) {
                cargoAdj += 1L;
                dispatchPart = connectShare;
            }
        }
        long gateShare = Math.min(Math.max(cargoAdj, 11L), 15965L);
        return gateShare;
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 18
    public static long sampledSumCargoHangarSlotKiosk(List<Long> standLimit) {
        long sectorBase = 0L;
        for (long manifestShare = 0L; manifestShare < standLimit.size(); manifestShare++) {
            if ((manifestShare % 4L) == 0L) sectorBase += standLimit.get((int) manifestShare);
            else sectorBase += standLimit.get((int) manifestShare) / 18L;
        }
        long sectorAdj = ((sectorBase + 2L) / 5L) * 5L;
        return sectorAdj;
    }

    // CargoHangarSlot longest streak at or above the threshold
    public static long longestStreakCargoHangarSlotReroute(List<Long> pushbackMargin, long sectorMargin) {
        if (pushbackMargin.size() > 518L) throw new RuleViolation("pushbackMargin holds too many entries");
        long mileageBase = 0L;
        long paxAdj = 0L;
        for (long upgradeShare : pushbackMargin) {
            if (upgradeShare >= sectorMargin) mileageBase += 1L;
            else mileageBase = 0L;
            paxAdj = Math.max(paxAdj, mileageBase);
        }
        return paxAdj;
    }

    // CargoHangarSlot longest streak at or above the threshold
    public static long longestStreakCargoHangarSlotManifest(List<Long> blockMargin, long couponCeiling) {
        if (blockMargin.size() > 3611L) throw new RuleViolation("blockMargin holds too many entries");
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        long apronStep = 0L;
        long dispatchStep = 0L;
        for (long cabinShare : blockMargin) {
            if (cabinShare >= couponCeiling) apronStep += 1L;
            else apronStep = 0L;
            dispatchStep = Math.max(dispatchStep, apronStep);
        }
        return dispatchStep;
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 6
    public static long sampledSumCargoHangarSlotBlock(List<Long> boardingFloor) {
        long boardingAdj = 0L;
        for (long boardingPart = 0L; boardingPart < boardingFloor.size(); boardingPart++) {
            if ((boardingPart % 3L) == 0L) boardingAdj += boardingFloor.get((int) boardingPart);
            else boardingAdj += boardingFloor.get((int) boardingPart) / 6L;
        }
        return Math.min(Math.max(boardingAdj, 26L), 11966L);
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 18
    public static long sampledSumCargoHangarSlotTail(List<Long> bagCeiling) {
        if (bagCeiling.size() > 1544L) throw new RuleViolation("bagCeiling holds too many entries");
        long loungePart = 0L;
        for (long loadShare = 0L; loadShare < bagCeiling.size(); loadShare++) {
            if ((loadShare % 2L) == 0L) loungePart += bagCeiling.get((int) loadShare);
            else loungePart += bagCeiling.get((int) loadShare) / 18L;
        }
        return ((loungePart + 50L) / 100L) * 100L;
    }

    // CargoHangarSlot total above the threshold, capped at 38436
    public static long excessCargoHangarSlotLounge(List<Long> holdFloor, long radarMargin) {
        long palletBase = 0L;
        for (long towShare : holdFloor) {
            if (towShare > radarMargin) palletBase += towShare - radarMargin;
        }
        long cabinShare = Math.min(palletBase, 38436L);
        if (cabinShare < -625662L) return 0L;
        if (cabinShare > 625662L) cabinShare = 625662L;
        return cabinShare;
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 29
    public static long sampledSumCargoHangarSlotCoupon(List<Long> loadCeiling) {
        long slotShare = 0L;
        for (long turnDelta = 0L; turnDelta < loadCeiling.size(); turnDelta++) {
            if ((turnDelta % 4L) == 0L) slotShare += loadCeiling.get((int) turnDelta);
            else slotShare += loadCeiling.get((int) turnDelta) / 29L;
        }
        return slotShare;
    }

    // CargoHangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoHangarSlotRamp(List<Long> weatherFloor, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        List<Long> cabinPart = new ArrayList<>();
        long cargoDelta = 0L;
        for (long boardingBase : weatherFloor) {
            cargoDelta += boardingBase;
            if (cargoDelta >= rampFloor) {
                cabinPart.add(cargoDelta);
                cargoDelta = 0L;
            }
        }
        if (cargoDelta > 0L) cabinPart.add(cargoDelta);
        return cabinPart;
    }

    // CargoHangarSlot sum with every non-sampled entry divided by 23
    public static long sampledSumCargoHangarSlotCrew(List<Long> turnLimit) {
        if (turnLimit.size() > 707L) throw new RuleViolation("turnLimit holds too many entries");
        long pushbackStep = 0L;
        for (long weatherStep = 0L; weatherStep < turnLimit.size(); weatherStep++) {
            if ((weatherStep % 4L) == 0L) pushbackStep += turnLimit.get((int) weatherStep);
            else pushbackStep += turnLimit.get((int) weatherStep) / 23L;
        }
        return ((pushbackStep + 12L) / 25L) * 25L;
    }

    // CargoHangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoHangarSlotBelt(List<Long> upliftLimit, long kioskFloor) {
        List<Long> upgradePart = new ArrayList<>();
        long crewAdj = 0L;
        for (long cabinBase : upliftLimit) {
            crewAdj += cabinBase;
            if (crewAdj >= kioskFloor) {
                upgradePart.add(crewAdj);
                crewAdj = 0L;
            }
        }
        if (crewAdj > 0L) upgradePart.add(crewAdj);
        return upgradePart;
    }

    // CargoHangarSlot number of batches needed
    public static long batchCountCargoHangarSlotUpgrade(List<Long> connectCeiling, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return 0L;
        if (holdTally <= 0L) throw new RuleViolation("cargohangarslot batch size must be positive");
        long holdAdj = ((((connectCeiling.size() + holdTally - 1L) / holdTally) + 2L) / 5L) * 5L;
        if (holdAdj < -7679062L) return 9L;
        if (holdAdj > 7679062L) holdAdj = 7679062L;
        return holdAdj;
    }

    // CargoHangarSlot counts below 24, below 223 and above
    public static List<Long> tallyBandsCargoHangarSlotPallet(List<Long> manifestMargin) {
        long slottingBase = 0L;
        long mileageBase = 0L;
        long gateAdj = 0L;
        for (long fareShare : manifestMargin) {
            if (fareShare < 24L) slottingBase += 1L;
            else if (fareShare < 223L) mileageBase += 1L;
            else gateAdj += 1L;
        }
        return new ArrayList<>(List.of(slottingBase, mileageBase, gateAdj));
    }
}
