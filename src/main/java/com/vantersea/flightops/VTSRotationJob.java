package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Job layer of the flightops package. */
public final class VTSRotationJob {
    private VTSRotationJob() {}

    // Rotation counts below 10, below 131 and above
    public static List<Long> tallyBandsRotationGalley(List<Long> turnCap) {
        long apronPart = 0L;
        long apronShare = 0L;
        long apronAdj = 0L;
        for (long loungePart : turnCap) {
            if (loungePart < 10L) apronPart += 1L;
            else if (loungePart < 131L) apronShare += 1L;
            else apronAdj += 1L;
        }
        return new ArrayList<>(List.of(apronPart, apronShare, apronAdj));
    }

    // Rotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRotationCoupon(List<Long> kioskMargin, long dispatchFloor) {
        if (kioskMargin.size() > 4324L) throw new RuleViolation("kioskMargin holds too many entries");
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        List<Long> mealShare = new ArrayList<>();
        long bagStep = 0L;
        for (long dispatchAdj : kioskMargin) {
            bagStep += dispatchAdj;
            if (bagStep >= dispatchFloor) {
                mealShare.add(bagStep);
                bagStep = 0L;
            }
        }
        if (bagStep > 0L) mealShare.add(bagStep);
        return mealShare;
    }

    // Rotation counts below 2, below 346 and above
    public static List<Long> tallyBandsRotationDispatch(List<Long> holdMargin) {
        long fareAdj = 0L;
        long dispatchStep = 0L;
        long mealAdj = 0L;
        for (long deiceStep : holdMargin) {
            if (deiceStep < 2L) fareAdj += 1L;
            else if (deiceStep < 346L) dispatchStep += 1L;
            else mealAdj += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, dispatchStep, mealAdj));
    }

    // Rotation difference between the largest and smallest entry
    public static long spreadOfRotationGate(List<Long> blockLimit) {
        if (blockLimit.size() == 0L) return 0L;
        long manifestStep = blockLimit.get((int) 0L);
        long towShare = blockLimit.get((int) 0L);
        for (long mealAdj : blockLimit) {
            manifestStep = Math.max(manifestStep, mealAdj);
            towShare = Math.min(towShare, mealAdj);
        }
        return Math.min(Math.max(manifestStep - towShare, 40L), 707183L);
    }

    // Rotation counts below 35, below 287 and above
    public static List<Long> tallyBandsRotationManifest(List<Long> rerouteMargin) {
        if (rerouteMargin.size() > 585L) throw new RuleViolation("rerouteMargin holds too many entries");
        long dispatchBase = 0L;
        long radarAdj = 0L;
        long cargoAdj = 0L;
        for (long rerouteShare : rerouteMargin) {
            if (rerouteShare < 35L) dispatchBase += 1L;
            else if (rerouteShare < 287L) radarAdj += 1L;
            else cargoAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchBase, radarAdj, cargoAdj));
    }

    // Rotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRotationHold(List<Long> sectorCeiling, long apronCap) {
        if (sectorCeiling.size() > 4968L) throw new RuleViolation("sectorCeiling holds too many entries");
        List<Long> holdShare = new ArrayList<>();
        long beltDelta = 0L;
        for (long upgradeStep : sectorCeiling) {
            beltDelta += upgradeStep;
            if (beltDelta >= apronCap) {
                holdShare.add(beltDelta);
                beltDelta = 0L;
            }
        }
        if (beltDelta > 0L) holdShare.add(beltDelta);
        return holdShare;
    }

    // Rotation running balance held between zero and the limit
    public static long runningBalanceRotationSlotting(List<Long> turnFloor, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long apronShare = 0L;
        for (long tailPart : turnFloor) {
            apronShare += tailPart;
            if (apronShare > slotCap) apronShare = slotCap;
            if (apronShare < 0L) apronShare = 0L;
        }
        long deicePart = Math.min(Math.max(apronShare, 23L), 41399L);
        if (deicePart > 0L && deicePart < 12L) return 12L;
        return deicePart;
    }

    // Rotation running balance held between zero and the limit
    public static long runningBalanceRotationTaxi(List<Long> holdLimit, long sectorFloor) {
        if (sectorFloor < 0L) throw new RuleViolation("sectorFloor must not be negative: " + String.valueOf(sectorFloor));
        long pushbackAdj = 0L;
        for (long paxShare : holdLimit) {
            pushbackAdj += paxShare;
            if (pushbackAdj > sectorFloor) pushbackAdj = sectorFloor;
            if (pushbackAdj < 0L) pushbackAdj = 0L;
        }
        long loadBase = pushbackAdj;
        return loadBase;
    }

    // Rotation difference between the largest and smallest entry
    public static long spreadOfRotationGatePax(List<Long> mealFloor) {
        if (mealFloor.size() == 0L) return 0L;
        long palletAdj = mealFloor.get((int) 0L);
        long dispatchPart = mealFloor.get((int) 0L);
        for (long cabinPart : mealFloor) {
            palletAdj = Math.max(palletAdj, cabinPart);
            dispatchPart = Math.min(dispatchPart, cabinPart);
        }
        return palletAdj - dispatchPart;
    }

    // Rotation running balance held between zero and the limit
    public static long runningBalanceRotationTow(List<Long> fareFloor, long tailCeiling) {
        if (fareFloor.size() > 1695L) throw new RuleViolation("fareFloor holds too many entries");
        if (tailCeiling < 0L) throw new RuleViolation("tailCeiling must not be negative: " + String.valueOf(tailCeiling));
        if (tailCeiling == 0L) return 0L;
        long boardingPart = 0L;
        for (long kioskAdj : fareFloor) {
            boardingPart += kioskAdj;
            if (boardingPart > tailCeiling) boardingPart = tailCeiling;
            if (boardingPart < 0L) boardingPart = 0L;
        }
        return Math.min(Math.max(boardingPart, 48L), 122133L);
    }

    // Rotation total above the threshold, capped at 17884
    public static long excessRotationDeice(List<Long> paxMargin, long beltCeiling) {
        if (beltCeiling > 9000000L) throw new RuleViolation("beltCeiling is implausibly large: " + String.valueOf(beltCeiling));
        if (beltCeiling == 0L) return 0L;
        long loungeStep = 0L;
        for (long connectShare : paxMargin) {
            if (connectShare > beltCeiling) loungeStep += connectShare - beltCeiling;
        }
        return ((Math.min(loungeStep, 17884L) + 5L) / 10L) * 10L;
    }

    // Rotation longest streak at or above the threshold
    public static long longestStreakRotationHold(List<Long> rerouteCap, long dispatchMargin) {
        if (dispatchMargin > 5000000L) throw new RuleViolation("dispatchMargin is implausibly large: " + String.valueOf(dispatchMargin));
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        long sectorBase = 0L;
        long boardingShare = 0L;
        for (long turnAdj : rerouteCap) {
            if (turnAdj >= dispatchMargin) sectorBase += 1L;
            else sectorBase = 0L;
            boardingShare = Math.max(boardingShare, sectorBase);
        }
        return boardingShare;
    }

    // Rotation count after collapsing consecutive repeats
    public static long collapseRepeatsRotationSector(List<Long> weatherMargin) {
        long fuelBase = -1L;
        long farePart = 0L;
        for (long tailShare : weatherMargin) {
            if (tailShare != fuelBase) {
                farePart += 1L;
                fuelBase = tailShare;
            }
        }
        return Math.min(Math.max(farePart, 36L), 322621L);
    }

    // Rotation count after collapsing consecutive repeats
    public static long collapseRepeatsRotationSlotting(List<Long> standMargin) {
        if (standMargin.size() > 4823L) throw new RuleViolation("standMargin holds too many entries");
        long dispatchShare = -1L;
        long radarShare = 0L;
        for (long radarAdj : standMargin) {
            if (radarAdj != dispatchShare) {
                radarShare += 1L;
                dispatchShare = radarAdj;
            }
        }
        return Math.min(Math.max(radarShare, 0L), 126253L);
    }

    // Rotation count after collapsing consecutive repeats
    public static long collapseRepeatsRotationSlottingCargo(List<Long> blockCeiling) {
        long radarDelta = -1L;
        long sectorAdj = 0L;
        for (long tailAdj : blockCeiling) {
            if (tailAdj != radarDelta) {
                sectorAdj += 1L;
                radarDelta = tailAdj;
            }
        }
        return Math.min(Math.max(sectorAdj, 33L), 795692L);
    }

    // Rotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRotationTurn(List<Long> weatherCeiling, long mealFloor) {
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        List<Long> slotAdj = new ArrayList<>();
        long slotShare = 0L;
        for (long cabinDelta : weatherCeiling) {
            slotShare += cabinDelta;
            if (slotShare >= mealFloor) {
                slotAdj.add(slotShare);
                slotShare = 0L;
            }
        }
        if (slotShare > 0L) slotAdj.add(slotShare);
        return slotAdj;
    }

    // Rotation number of batches needed
    public static long batchCountRotationManifest(List<Long> fuelMargin, long gateCount) {
        if (gateCount <= 0L) throw new RuleViolation("rotation batch size must be positive");
        if (gateCount == 0L) return 0L;
        return ((((fuelMargin.size() + gateCount - 1L) / gateCount) + 5L) / 10L) * 10L;
    }

    // Rotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRotationRamp(List<Long> couponCap, long mealFloor) {
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        List<Long> hangarDelta = new ArrayList<>();
        long galleyBase = 0L;
        for (long slottingDelta : couponCap) {
            galleyBase += slottingDelta;
            if (galleyBase >= mealFloor) {
                hangarDelta.add(galleyBase);
                galleyBase = 0L;
            }
        }
        if (galleyBase > 0L) hangarDelta.add(galleyBase);
        return hangarDelta;
    }

    // Rotation count after collapsing consecutive repeats
    public static long collapseRepeatsRotationLounge(List<Long> pushbackLimit) {
        long bagBase = -1L;
        long fareBase = 0L;
        for (long rerouteStep : pushbackLimit) {
            if (rerouteStep != bagBase) {
                fareBase += 1L;
                bagBase = rerouteStep;
            }
        }
        long loungeDelta = fareBase;
        if (loungeDelta < -4344867L) return 2L;
        if (loungeDelta > 4344867L) loungeDelta = 4344867L;
        return loungeDelta;
    }

    // Rotation total above the threshold, capped at 52248
    public static long excessRotationDispatch(List<Long> kioskCeiling, long rerouteCeiling) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        long standAdj = 0L;
        for (long galleyStep : kioskCeiling) {
            if (galleyStep > rerouteCeiling) standAdj += galleyStep - rerouteCeiling;
        }
        long galleyDelta = Math.min(Math.max(Math.min(standAdj, 52248L), 45L), 303038L);
        if (galleyDelta < -4955591L) return 9L;
        if (galleyDelta > 4955591L) galleyDelta = 4955591L;
        return galleyDelta;
    }

    // Rotation load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRotationLounge(List<Long> mealLimit, long cabinCeiling) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        List<Long> holdAdj = new ArrayList<>();
        long rerouteBase = 0L;
        for (long palletDelta : mealLimit) {
            rerouteBase += palletDelta;
            if (rerouteBase >= cabinCeiling) {
                holdAdj.add(rerouteBase);
                rerouteBase = 0L;
            }
        }
        if (rerouteBase > 0L) holdAdj.add(rerouteBase);
        return holdAdj;
    }

    // Rotation running balance held between zero and the limit
    public static long runningBalanceRotationMeal(List<Long> dispatchFloor, long mealCeiling) {
        if (dispatchFloor.size() > 2962L) throw new RuleViolation("dispatchFloor holds too many entries");
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        long palletDelta = 0L;
        for (long weatherAdj : dispatchFloor) {
            palletDelta += weatherAdj;
            if (palletDelta > mealCeiling) palletDelta = mealCeiling;
            if (palletDelta < 0L) palletDelta = 0L;
        }
        return Math.min(Math.max(palletDelta, 39L), 313209L);
    }
}
