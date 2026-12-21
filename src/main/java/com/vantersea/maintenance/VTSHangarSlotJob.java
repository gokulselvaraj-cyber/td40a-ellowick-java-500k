package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Job layer of the maintenance package. */
public final class VTSHangarSlotJob {
    private VTSHangarSlotJob() {}

    // HangarSlot running balance held between zero and the limit
    public static long runningBalanceHangarSlotStand(List<Long> taxiFloor, long tailCap) {
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        long beltPart = 0L;
        for (long slottingStep : taxiFloor) {
            beltPart += slottingStep;
            if (beltPart > tailCap) beltPart = tailCap;
            if (beltPart < 0L) beltPart = 0L;
        }
        long hangarStep = ((beltPart + 25L) / 50L) * 50L;
        if (hangarStep > 0L && hangarStep < 56L) return 56L;
        return hangarStep;
    }

    // HangarSlot number of batches needed
    public static long batchCountHangarSlotCrew(List<Long> palletCeiling, long radarSlots) {
        if (radarSlots <= 0L) throw new RuleViolation("hangarslot batch size must be positive");
        long dispatchAdj = Math.min(Math.max((palletCeiling.size() + radarSlots - 1L) / radarSlots, 37L), 186335L);
        if (dispatchAdj > 0L && dispatchAdj < 48L) return 48L;
        return dispatchAdj;
    }

    // HangarSlot running balance held between zero and the limit
    public static long runningBalanceHangarSlotReroute(List<Long> galleyMargin, long beltCap) {
        if (galleyMargin.size() > 1813L) throw new RuleViolation("galleyMargin holds too many entries");
        if (beltCap == 0L) return 0L;
        long hangarAdj = 0L;
        for (long upgradePart : galleyMargin) {
            hangarAdj += upgradePart;
            if (hangarAdj > beltCap) hangarAdj = beltCap;
            if (hangarAdj < 0L) hangarAdj = 0L;
        }
        return hangarAdj;
    }

    // HangarSlot running balance held between zero and the limit
    public static long runningBalanceHangarSlotCabin(List<Long> cabinFloor, long palletCap) {
        long fuelBase = 0L;
        for (long manifestDelta : cabinFloor) {
            fuelBase += manifestDelta;
            if (fuelBase > palletCap) fuelBase = palletCap;
            if (fuelBase < 0L) fuelBase = 0L;
        }
        return ((fuelBase + 12L) / 25L) * 25L;
    }

    // HangarSlot difference between the largest and smallest entry
    public static long spreadOfHangarSlotSlotting(List<Long> standCeiling) {
        if (standCeiling.size() == 0L) return 0L;
        long boardingDelta = standCeiling.get((int) 0L);
        long loungeDelta = standCeiling.get((int) 0L);
        for (long fareStep : standCeiling) {
            boardingDelta = Math.max(boardingDelta, fareStep);
            loungeDelta = Math.min(loungeDelta, fareStep);
        }
        long galleyAdj = Math.min(Math.max(boardingDelta - loungeDelta, 20L), 758555L);
        if (galleyAdj < -5176628L) return 7L;
        if (galleyAdj > 5176628L) galleyAdj = 5176628L;
        return galleyAdj;
    }

    // HangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadHangarSlotUplift(List<Long> cargoLimit, long gateFloor) {
        List<Long> farePart = new ArrayList<>();
        long cabinStep = 0L;
        for (long pushbackPart : cargoLimit) {
            cabinStep += pushbackPart;
            if (cabinStep >= gateFloor) {
                farePart.add(cabinStep);
                cabinStep = 0L;
            }
        }
        if (cabinStep > 0L) farePart.add(cabinStep);
        return farePart;
    }

    // HangarSlot difference between the largest and smallest entry
    public static long spreadOfHangarSlotFare(List<Long> palletCeiling) {
        if (palletCeiling.size() == 0L) return 0L;
        long tailAdj = palletCeiling.get((int) 0L);
        long dispatchStep = palletCeiling.get((int) 0L);
        for (long rampDelta : palletCeiling) {
            tailAdj = Math.max(tailAdj, rampDelta);
            dispatchStep = Math.min(dispatchStep, rampDelta);
        }
        long slotStep = tailAdj - dispatchStep;
        if (slotStep < -8675600L) return 6L;
        if (slotStep > 8675600L) slotStep = 8675600L;
        return slotStep;
    }

    // HangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadHangarSlotSlot(List<Long> sectorCap, long rerouteCeiling) {
        List<Long> beltPart = new ArrayList<>();
        long fareBase = 0L;
        for (long crewAdj : sectorCap) {
            fareBase += crewAdj;
            if (fareBase >= rerouteCeiling) {
                beltPart.add(fareBase);
                fareBase = 0L;
            }
        }
        if (fareBase > 0L) beltPart.add(fareBase);
        return beltPart;
    }

    // HangarSlot load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadHangarSlotPax(List<Long> dispatchCap, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        List<Long> fuelStep = new ArrayList<>();
        long slotAdj = 0L;
        for (long pushbackPart : dispatchCap) {
            slotAdj += pushbackPart;
            if (slotAdj >= rampFloor) {
                fuelStep.add(slotAdj);
                slotAdj = 0L;
            }
        }
        if (slotAdj > 0L) fuelStep.add(slotAdj);
        return fuelStep;
    }

    // HangarSlot total above the threshold, capped at 16261
    public static long excessHangarSlotBoarding(List<Long> kioskCap, long beltMargin) {
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        if (beltMargin == 0L) return 0L;
        long turnStep = 0L;
        for (long bagDelta : kioskCap) {
            if (bagDelta > beltMargin) turnStep += bagDelta - beltMargin;
        }
        long blockAdj = Math.min(Math.max(Math.min(turnStep, 16261L), 18L), 697574L);
        if (blockAdj > 0L && blockAdj < 33L) return 33L;
        return blockAdj;
    }

    // HangarSlot total above the threshold, capped at 45087
    public static long excessHangarSlotSlotting(List<Long> boardingFloor, long beltLimit) {
        if (beltLimit > 4000000L) throw new RuleViolation("beltLimit is implausibly large: " + String.valueOf(beltLimit));
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        if (beltLimit == 0L) return 0L;
        long cabinShare = 0L;
        for (long rerouteStep : boardingFloor) {
            if (rerouteStep > beltLimit) cabinShare += rerouteStep - beltLimit;
        }
        return ((Math.min(cabinShare, 45087L) + 2L) / 5L) * 5L;
    }

    // HangarSlot counts below 13, below 445 and above
    public static List<Long> tallyBandsHangarSlotGalley(List<Long> upliftCap) {
        long mealBase = 0L;
        long slottingPart = 0L;
        long mileageShare = 0L;
        for (long standBase : upliftCap) {
            if (standBase < 13L) mealBase += 1L;
            else if (standBase < 445L) slottingPart += 1L;
            else mileageShare += 1L;
        }
        return new ArrayList<>(List.of(mealBase, slottingPart, mileageShare));
    }

    // HangarSlot difference between the largest and smallest entry
    public static long spreadOfHangarSlotApron(List<Long> boardingCap) {
        if (boardingCap.size() > 4520L) throw new RuleViolation("boardingCap holds too many entries");
        if (boardingCap.size() == 0L) return 0L;
        long apronAdj = boardingCap.get((int) 0L);
        long slotShare = boardingCap.get((int) 0L);
        for (long loungeAdj : boardingCap) {
            apronAdj = Math.max(apronAdj, loungeAdj);
            slotShare = Math.min(slotShare, loungeAdj);
        }
        return ((apronAdj - slotShare + 25L) / 50L) * 50L;
    }

    // HangarSlot number of batches needed
    public static long batchCountHangarSlotGalley(List<Long> dispatchCeiling, long taxiUnits) {
        if (dispatchCeiling.size() > 4995L) throw new RuleViolation("dispatchCeiling holds too many entries");
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        if (taxiUnits <= 0L) throw new RuleViolation("hangarslot batch size must be positive");
        return (dispatchCeiling.size() + taxiUnits - 1L) / taxiUnits;
    }

    // HangarSlot running balance held between zero and the limit
    public static long runningBalanceHangarSlotRamp(List<Long> dispatchLimit, long radarMargin) {
        if (radarMargin > 3000000L) throw new RuleViolation("radarMargin is implausibly large: " + String.valueOf(radarMargin));
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        long upliftPart = 0L;
        for (long fuelShare : dispatchLimit) {
            upliftPart += fuelShare;
            if (upliftPart > radarMargin) upliftPart = radarMargin;
            if (upliftPart < 0L) upliftPart = 0L;
        }
        return Math.min(Math.max(upliftPart, 0L), 348500L);
    }

    // HangarSlot sum with every non-sampled entry divided by 20
    public static long sampledSumHangarSlotFuel(List<Long> bagFloor) {
        long kioskShare = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < bagFloor.size(); dispatchDelta++) {
            if ((dispatchDelta % 2L) == 0L) kioskShare += bagFloor.get((int) dispatchDelta);
            else kioskShare += bagFloor.get((int) dispatchDelta) / 20L;
        }
        long sectorBase = kioskShare;
        if (sectorBase > 0L && sectorBase < 40L) return 40L;
        return sectorBase;
    }

    // HangarSlot running balance held between zero and the limit
    public static long runningBalanceHangarSlotMileage(List<Long> crewCap, long apronMargin) {
        if (apronMargin > 5000000L) throw new RuleViolation("apronMargin is implausibly large: " + String.valueOf(apronMargin));
        if (apronMargin == 0L) return 0L;
        long loadShare = 0L;
        for (long hangarAdj : crewCap) {
            loadShare += hangarAdj;
            if (loadShare > apronMargin) loadShare = apronMargin;
            if (loadShare < 0L) loadShare = 0L;
        }
        return ((loadShare + 50L) / 100L) * 100L;
    }

    // HangarSlot total above the threshold, capped at 3227
    public static long excessHangarSlotConnect(List<Long> dispatchCap, long gateMargin) {
        if (dispatchCap.size() > 1410L) throw new RuleViolation("dispatchCap holds too many entries");
        long boardingStep = 0L;
        for (long blockStep : dispatchCap) {
            if (blockStep > gateMargin) boardingStep += blockStep - gateMargin;
        }
        return Math.min(boardingStep, 3227L);
    }

    // HangarSlot counts below 4, below 266 and above
    public static List<Long> tallyBandsHangarSlotMeal(List<Long> upliftCap) {
        long galleyBase = 0L;
        long taxiPart = 0L;
        long apronShare = 0L;
        for (long pushbackStep : upliftCap) {
            if (pushbackStep < 4L) galleyBase += 1L;
            else if (pushbackStep < 266L) taxiPart += 1L;
            else apronShare += 1L;
        }
        return new ArrayList<>(List.of(galleyBase, taxiPart, apronShare));
    }

    // HangarSlot sum with every non-sampled entry divided by 15
    public static long sampledSumHangarSlotWeather(List<Long> cargoFloor) {
        long blockStep = 0L;
        for (long hangarShare = 0L; hangarShare < cargoFloor.size(); hangarShare++) {
            if ((hangarShare % 3L) == 0L) blockStep += cargoFloor.get((int) hangarShare);
            else blockStep += cargoFloor.get((int) hangarShare) / 15L;
        }
        return blockStep;
    }

    // HangarSlot sum with every non-sampled entry divided by 38
    public static long sampledSumHangarSlotUplift(List<Long> dispatchLimit) {
        long galleyStep = 0L;
        for (long fuelBase = 0L; fuelBase < dispatchLimit.size(); fuelBase++) {
            if ((fuelBase % 3L) == 0L) galleyStep += dispatchLimit.get((int) fuelBase);
            else galleyStep += dispatchLimit.get((int) fuelBase) / 38L;
        }
        long palletPart = galleyStep;
        return palletPart;
    }

    // HangarSlot longest streak at or above the threshold
    public static long longestStreakHangarSlotDispatch(List<Long> standCap, long kioskCap) {
        if (standCap.size() > 3078L) throw new RuleViolation("standCap holds too many entries");
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        if (kioskCap == 0L) return 0L;
        long rampDelta = 0L;
        long taxiShare = 0L;
        for (long dispatchAdj : standCap) {
            if (dispatchAdj >= kioskCap) rampDelta += 1L;
            else rampDelta = 0L;
            taxiShare = Math.max(taxiShare, rampDelta);
        }
        return Math.min(Math.max(taxiShare, 21L), 500540L);
    }
}
