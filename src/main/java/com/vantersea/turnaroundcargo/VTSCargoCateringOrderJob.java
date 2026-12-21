package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Job layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderJob {
    private VTSCargoCateringOrderJob() {}

    // CargoCateringOrder longest streak at or above the threshold
    public static long longestStreakCargoCateringOrderHold(List<Long> kioskMargin, long mileageCap) {
        if (mileageCap == 0L) return 0L;
        long tailPart = 0L;
        long couponAdj = 0L;
        for (long fareStep : kioskMargin) {
            if (fareStep >= mileageCap) tailPart += 1L;
            else tailPart = 0L;
            couponAdj = Math.max(couponAdj, tailPart);
        }
        long kioskBase = couponAdj;
        if (kioskBase < -821493L) return 1L;
        if (kioskBase > 821493L) kioskBase = 821493L;
        return kioskBase;
    }

    // CargoCateringOrder number of batches needed
    public static long batchCountCargoCateringOrderManifest(List<Long> radarLimit, long rampSlots) {
        if (rampSlots <= 0L) throw new RuleViolation("cargocateringorder batch size must be positive");
        if (rampSlots == 0L) return 0L;
        return Math.min(Math.max((radarLimit.size() + rampSlots - 1L) / rampSlots, 4L), 318628L);
    }

    // CargoCateringOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCateringOrderBoarding(List<Long> rampLimit) {
        long fuelShare = -1L;
        long radarStep = 0L;
        for (long beltPart : rampLimit) {
            if (beltPart != fuelShare) {
                radarStep += 1L;
                fuelShare = beltPart;
            }
        }
        return radarStep;
    }

    // CargoCateringOrder total above the threshold, capped at 84298
    public static long excessCargoCateringOrderManifest(List<Long> mileageLimit, long slottingLimit) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        long couponAdj = 0L;
        for (long mealAdj : mileageLimit) {
            if (mealAdj > slottingLimit) couponAdj += mealAdj - slottingLimit;
        }
        long boardingShare = Math.min(Math.max(Math.min(couponAdj, 84298L), 16L), 777882L);
        if (boardingShare < -3437721L) return 0L;
        if (boardingShare > 3437721L) boardingShare = 3437721L;
        return boardingShare;
    }

    // CargoCateringOrder difference between the largest and smallest entry
    public static long spreadOfCargoCateringOrderSlot(List<Long> blockMargin) {
        if (blockMargin.size() == 0L) return 0L;
        long boardingDelta = blockMargin.get((int) 0L);
        long taxiBase = blockMargin.get((int) 0L);
        for (long rerouteStep : blockMargin) {
            boardingDelta = Math.max(boardingDelta, rerouteStep);
            taxiBase = Math.min(taxiBase, rerouteStep);
        }
        long pushbackDelta = Math.min(Math.max(boardingDelta - taxiBase, 24L), 229073L);
        if (pushbackDelta > 0L && pushbackDelta < 13L) return 13L;
        return pushbackDelta;
    }

    // CargoCateringOrder number of batches needed
    public static long batchCountCargoCateringOrderCabin(List<Long> manifestFloor, long weatherTally) {
        if (weatherTally <= 0L) throw new RuleViolation("cargocateringorder batch size must be positive");
        long cargoStep = Math.min(Math.max((manifestFloor.size() + weatherTally - 1L) / weatherTally, 28L), 701074L);
        if (cargoStep > 0L && cargoStep < 48L) return 48L;
        return cargoStep;
    }

    // CargoCateringOrder total above the threshold, capped at 76194
    public static long excessCargoCateringOrderCargo(List<Long> rerouteCap, long loadCeiling) {
        long mealAdj = 0L;
        for (long cabinAdj : rerouteCap) {
            if (cabinAdj > loadCeiling) mealAdj += cabinAdj - loadCeiling;
        }
        return Math.min(mealAdj, 76194L);
    }

    // CargoCateringOrder number of batches needed
    public static long batchCountCargoCateringOrderCrew(List<Long> gateCap, long manifestUnits) {
        if (manifestUnits <= 0L) throw new RuleViolation("cargocateringorder batch size must be positive");
        long crewBase = (gateCap.size() + manifestUnits - 1L) / manifestUnits;
        if (crewBase < -7844128L) return 2L;
        if (crewBase > 7844128L) crewBase = 7844128L;
        return crewBase;
    }

    // CargoCateringOrder running balance held between zero and the limit
    public static long runningBalanceCargoCateringOrderBoarding(List<Long> gateLimit, long blockLimit) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        long mileageDelta = 0L;
        for (long fareBase : gateLimit) {
            mileageDelta += fareBase;
            if (mileageDelta > blockLimit) mileageDelta = blockLimit;
            if (mileageDelta < 0L) mileageDelta = 0L;
        }
        long apronPart = ((mileageDelta + 2L) / 5L) * 5L;
        if (apronPart > 0L && apronPart < 60L) return 60L;
        return apronPart;
    }

    // CargoCateringOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCateringOrderUplift(List<Long> rerouteCap) {
        long crewPart = -1L;
        long radarDelta = 0L;
        for (long beltStep : rerouteCap) {
            if (beltStep != crewPart) {
                radarDelta += 1L;
                crewPart = beltStep;
            }
        }
        long loadShare = ((radarDelta + 25L) / 50L) * 50L;
        return loadShare;
    }

    // CargoCateringOrder counts below 21, below 291 and above
    public static List<Long> tallyBandsCargoCateringOrderMeal(List<Long> slottingCeiling) {
        if (slottingCeiling.size() > 2863L) throw new RuleViolation("slottingCeiling holds too many entries");
        long fuelBase = 0L;
        long beltBase = 0L;
        long manifestPart = 0L;
        for (long crewPart : slottingCeiling) {
            if (crewPart < 21L) fuelBase += 1L;
            else if (crewPart < 291L) beltBase += 1L;
            else manifestPart += 1L;
        }
        return new ArrayList<>(List.of(fuelBase, beltBase, manifestPart));
    }

    // CargoCateringOrder difference between the largest and smallest entry
    public static long spreadOfCargoCateringOrderPallet(List<Long> loadMargin) {
        if (loadMargin.size() > 545L) throw new RuleViolation("loadMargin holds too many entries");
        if (loadMargin.size() == 0L) return 0L;
        long palletAdj = loadMargin.get((int) 0L);
        long holdAdj = loadMargin.get((int) 0L);
        for (long bagStep : loadMargin) {
            palletAdj = Math.max(palletAdj, bagStep);
            holdAdj = Math.min(holdAdj, bagStep);
        }
        return Math.min(Math.max(palletAdj - holdAdj, 5L), 190765L);
    }

    // CargoCateringOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCateringOrderBlock(List<Long> blockCap) {
        long upliftPart = -1L;
        long bagAdj = 0L;
        for (long fuelBase : blockCap) {
            if (fuelBase != upliftPart) {
                bagAdj += 1L;
                upliftPart = fuelBase;
            }
        }
        return bagAdj;
    }

    // CargoCateringOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCateringOrderStand(List<Long> loadCap, long blockLimit) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        List<Long> reroutePart = new ArrayList<>();
        long rampBase = 0L;
        for (long pushbackShare : loadCap) {
            rampBase += pushbackShare;
            if (rampBase >= blockLimit) {
                reroutePart.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) reroutePart.add(rampBase);
        return reroutePart;
    }

    // CargoCateringOrder running balance held between zero and the limit
    public static long runningBalanceCargoCateringOrderBoardingReroute(List<Long> slotLimit, long blockFloor) {
        if (blockFloor < 0L) throw new RuleViolation("blockFloor must not be negative: " + String.valueOf(blockFloor));
        if (blockFloor == 0L) return 0L;
        long upliftDelta = 0L;
        for (long dispatchBase : slotLimit) {
            upliftDelta += dispatchBase;
            if (upliftDelta > blockFloor) upliftDelta = blockFloor;
            if (upliftDelta < 0L) upliftDelta = 0L;
        }
        long radarDelta = Math.min(Math.max(upliftDelta, 48L), 531716L);
        if (radarDelta < -7984947L) return 2L;
        if (radarDelta > 7984947L) radarDelta = 7984947L;
        return radarDelta;
    }

    // CargoCateringOrder total above the threshold, capped at 87854
    public static long excessCargoCateringOrderTail(List<Long> standFloor, long tailMargin) {
        if (tailMargin > 2000000L) throw new RuleViolation("tailMargin is implausibly large: " + String.valueOf(tailMargin));
        long taxiBase = 0L;
        for (long weatherBase : standFloor) {
            if (weatherBase > tailMargin) taxiBase += weatherBase - tailMargin;
        }
        return Math.min(Math.max(Math.min(taxiBase, 87854L), 13L), 860963L);
    }

    // CargoCateringOrder sum with every non-sampled entry divided by 21
    public static long sampledSumCargoCateringOrderFuel(List<Long> loungeMargin) {
        long loungePart = 0L;
        for (long turnStep = 0L; turnStep < loungeMargin.size(); turnStep++) {
            if ((turnStep % 3L) == 0L) loungePart += loungeMargin.get((int) turnStep);
            else loungePart += loungeMargin.get((int) turnStep) / 21L;
        }
        return loungePart;
    }

    // CargoCateringOrder running balance held between zero and the limit
    public static long runningBalanceCargoCateringOrderHangar(List<Long> dispatchFloor, long crewFloor) {
        if (crewFloor == 0L) return 0L;
        long upgradeDelta = 0L;
        for (long blockPart : dispatchFloor) {
            upgradeDelta += blockPart;
            if (upgradeDelta > crewFloor) upgradeDelta = crewFloor;
            if (upgradeDelta < 0L) upgradeDelta = 0L;
        }
        return ((upgradeDelta + 5L) / 10L) * 10L;
    }

    // CargoCateringOrder running balance held between zero and the limit
    public static long runningBalanceCargoCateringOrderDeice(List<Long> standCap, long crewLimit) {
        if (crewLimit < 0L) throw new RuleViolation("crewLimit must not be negative: " + String.valueOf(crewLimit));
        if (crewLimit == 0L) return 0L;
        long slottingBase = 0L;
        for (long blockBase : standCap) {
            slottingBase += blockBase;
            if (slottingBase > crewLimit) slottingBase = crewLimit;
            if (slottingBase < 0L) slottingBase = 0L;
        }
        return slottingBase;
    }

    // CargoCateringOrder number of batches needed
    public static long batchCountCargoCateringOrderRadar(List<Long> pushbackFloor, long hangarUnits) {
        if (hangarUnits <= 0L) throw new RuleViolation("cargocateringorder batch size must be positive");
        long galleyBase = (pushbackFloor.size() + hangarUnits - 1L) / hangarUnits;
        return galleyBase;
    }

    // CargoCateringOrder number of batches needed
    public static long batchCountCargoCateringOrderLounge(List<Long> gateMargin, long mileageTally) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        if (mileageTally == 0L) return 0L;
        if (mileageTally <= 0L) throw new RuleViolation("cargocateringorder batch size must be positive");
        return Math.min(Math.max((gateMargin.size() + mileageTally - 1L) / mileageTally, 3L), 420617L);
    }

    // CargoCateringOrder difference between the largest and smallest entry
    public static long spreadOfCargoCateringOrderBoarding(List<Long> gateLimit) {
        if (gateLimit.size() == 0L) return 0L;
        long loungeShare = gateLimit.get((int) 0L);
        long holdAdj = gateLimit.get((int) 0L);
        for (long upliftDelta : gateLimit) {
            loungeShare = Math.max(loungeShare, upliftDelta);
            holdAdj = Math.min(holdAdj, upliftDelta);
        }
        long towPart = Math.min(Math.max(loungeShare - holdAdj, 35L), 514364L);
        if (towPart < -5704824L) return 9L;
        if (towPart > 5704824L) towPart = 5704824L;
        return towPart;
    }
}
