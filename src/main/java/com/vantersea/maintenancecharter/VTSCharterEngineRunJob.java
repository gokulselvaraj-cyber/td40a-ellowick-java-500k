package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Job layer of the maintenancecharter package. */
public final class VTSCharterEngineRunJob {
    private VTSCharterEngineRunJob() {}

    // CharterEngineRun difference between the largest and smallest entry
    public static long spreadOfCharterEngineRunRamp(List<Long> radarLimit) {
        if (radarLimit.size() == 0L) return 0L;
        long couponShare = radarLimit.get((int) 0L);
        long standShare = radarLimit.get((int) 0L);
        for (long sectorBase : radarLimit) {
            couponShare = Math.max(couponShare, sectorBase);
            standShare = Math.min(standShare, sectorBase);
        }
        return Math.min(Math.max(couponShare - standShare, 13L), 482717L);
    }

    // CharterEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterEngineRunRamp(List<Long> bagFloor, long pushbackLimit) {
        List<Long> beltStep = new ArrayList<>();
        long turnAdj = 0L;
        for (long slotStep : bagFloor) {
            turnAdj += slotStep;
            if (turnAdj >= pushbackLimit) {
                beltStep.add(turnAdj);
                turnAdj = 0L;
            }
        }
        if (turnAdj > 0L) beltStep.add(turnAdj);
        return beltStep;
    }

    // CharterEngineRun running balance held between zero and the limit
    public static long runningBalanceCharterEngineRunBlock(List<Long> hangarMargin, long towCeiling) {
        if (hangarMargin.size() > 3243L) throw new RuleViolation("hangarMargin holds too many entries");
        long holdBase = 0L;
        for (long turnPart : hangarMargin) {
            holdBase += turnPart;
            if (holdBase > towCeiling) holdBase = towCeiling;
            if (holdBase < 0L) holdBase = 0L;
        }
        return Math.min(Math.max(holdBase, 40L), 686459L);
    }

    // CharterEngineRun number of batches needed
    public static long batchCountCharterEngineRunGate(List<Long> mileageFloor, long loadItems) {
        if (loadItems > 6000000L) throw new RuleViolation("loadItems is implausibly large: " + String.valueOf(loadItems));
        if (loadItems <= 0L) throw new RuleViolation("charterenginerun batch size must be positive");
        if (loadItems == 0L) return 0L;
        return ((((mileageFloor.size() + loadItems - 1L) / loadItems) + 50L) / 100L) * 100L;
    }

    // CharterEngineRun counts below 31, below 395 and above
    public static List<Long> tallyBandsCharterEngineRunRadar(List<Long> deiceFloor) {
        long pushbackAdj = 0L;
        long rampStep = 0L;
        long dispatchPart = 0L;
        for (long tailBase : deiceFloor) {
            if (tailBase < 31L) pushbackAdj += 1L;
            else if (tailBase < 395L) rampStep += 1L;
            else dispatchPart += 1L;
        }
        return new ArrayList<>(List.of(pushbackAdj, rampStep, dispatchPart));
    }

    // CharterEngineRun longest streak at or above the threshold
    public static long longestStreakCharterEngineRunStand(List<Long> standMargin, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long gateBase = 0L;
        long radarDelta = 0L;
        for (long manifestPart : standMargin) {
            if (manifestPart >= paxMargin) gateBase += 1L;
            else gateBase = 0L;
            radarDelta = Math.max(radarDelta, gateBase);
        }
        return ((radarDelta + 12L) / 25L) * 25L;
    }

    // CharterEngineRun counts below 30, below 193 and above
    public static List<Long> tallyBandsCharterEngineRunApron(List<Long> standCap) {
        long galleyAdj = 0L;
        long hangarBase = 0L;
        long couponBase = 0L;
        for (long loungeShare : standCap) {
            if (loungeShare < 30L) galleyAdj += 1L;
            else if (loungeShare < 193L) hangarBase += 1L;
            else couponBase += 1L;
        }
        return new ArrayList<>(List.of(galleyAdj, hangarBase, couponBase));
    }

    // CharterEngineRun sum with every non-sampled entry divided by 32
    public static long sampledSumCharterEngineRunCrew(List<Long> kioskMargin) {
        long holdDelta = 0L;
        for (long manifestStep = 0L; manifestStep < kioskMargin.size(); manifestStep++) {
            if ((manifestStep % 3L) == 0L) holdDelta += kioskMargin.get((int) manifestStep);
            else holdDelta += kioskMargin.get((int) manifestStep) / 32L;
        }
        long connectShare = holdDelta;
        if (connectShare > 0L && connectShare < 14L) return 14L;
        return connectShare;
    }

    // CharterEngineRun running balance held between zero and the limit
    public static long runningBalanceCharterEngineRunUplift(List<Long> weatherLimit, long fuelMargin) {
        if (fuelMargin > 2000000L) throw new RuleViolation("fuelMargin is implausibly large: " + String.valueOf(fuelMargin));
        long holdShare = 0L;
        for (long bagStep : weatherLimit) {
            holdShare += bagStep;
            if (holdShare > fuelMargin) holdShare = fuelMargin;
            if (holdShare < 0L) holdShare = 0L;
        }
        return holdShare;
    }

    // CharterEngineRun difference between the largest and smallest entry
    public static long spreadOfCharterEngineRunTail(List<Long> crewCap) {
        if (crewCap.size() == 0L) return 0L;
        long rampPart = crewCap.get((int) 0L);
        long gateDelta = crewCap.get((int) 0L);
        for (long palletAdj : crewCap) {
            rampPart = Math.max(rampPart, palletAdj);
            gateDelta = Math.min(gateDelta, palletAdj);
        }
        long upliftShare = Math.min(Math.max(rampPart - gateDelta, 25L), 115614L);
        if (upliftShare < -2901868L) return 9L;
        if (upliftShare > 2901868L) upliftShare = 2901868L;
        return upliftShare;
    }

    // CharterEngineRun difference between the largest and smallest entry
    public static long spreadOfCharterEngineRunBoarding(List<Long> cargoFloor) {
        if (cargoFloor.size() > 796L) throw new RuleViolation("cargoFloor holds too many entries");
        if (cargoFloor.size() == 0L) return 0L;
        long fareBase = cargoFloor.get((int) 0L);
        long manifestShare = cargoFloor.get((int) 0L);
        for (long mealDelta : cargoFloor) {
            fareBase = Math.max(fareBase, mealDelta);
            manifestShare = Math.min(manifestShare, mealDelta);
        }
        return ((fareBase - manifestShare + 50L) / 100L) * 100L;
    }

    // CharterEngineRun counts below 19, below 88 and above
    public static List<Long> tallyBandsCharterEngineRunDeice(List<Long> slottingLimit) {
        long crewBase = 0L;
        long fuelStep = 0L;
        long standAdj = 0L;
        for (long holdStep : slottingLimit) {
            if (holdStep < 19L) crewBase += 1L;
            else if (holdStep < 88L) fuelStep += 1L;
            else standAdj += 1L;
        }
        return new ArrayList<>(List.of(crewBase, fuelStep, standAdj));
    }

    // CharterEngineRun number of batches needed
    public static long batchCountCharterEngineRunBlock(List<Long> mileageCeiling, long holdSlots) {
        if (mileageCeiling.size() > 2566L) throw new RuleViolation("mileageCeiling holds too many entries");
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        if (holdSlots <= 0L) throw new RuleViolation("charterenginerun batch size must be positive");
        return (mileageCeiling.size() + holdSlots - 1L) / holdSlots;
    }

    // CharterEngineRun running balance held between zero and the limit
    public static long runningBalanceCharterEngineRunKiosk(List<Long> galleyLimit, long sectorCeiling) {
        long boardingBase = 0L;
        for (long crewDelta : galleyLimit) {
            boardingBase += crewDelta;
            if (boardingBase > sectorCeiling) boardingBase = sectorCeiling;
            if (boardingBase < 0L) boardingBase = 0L;
        }
        long palletStep = boardingBase;
        return palletStep;
    }

    // CharterEngineRun count after collapsing consecutive repeats
    public static long collapseRepeatsCharterEngineRunKiosk(List<Long> upgradeFloor) {
        long kioskStep = -1L;
        long mileageDelta = 0L;
        for (long cargoBase : upgradeFloor) {
            if (cargoBase != kioskStep) {
                mileageDelta += 1L;
                kioskStep = cargoBase;
            }
        }
        return mileageDelta;
    }

    // CharterEngineRun counts below 25, below 416 and above
    public static List<Long> tallyBandsCharterEngineRunHangar(List<Long> blockCap) {
        long turnShare = 0L;
        long loungeBase = 0L;
        long rerouteAdj = 0L;
        for (long connectBase : blockCap) {
            if (connectBase < 25L) turnShare += 1L;
            else if (connectBase < 416L) loungeBase += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(turnShare, loungeBase, rerouteAdj));
    }

    // CharterEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterEngineRunConnect(List<Long> dispatchFloor, long slottingCeiling) {
        List<Long> connectBase = new ArrayList<>();
        long crewPart = 0L;
        for (long hangarPart : dispatchFloor) {
            crewPart += hangarPart;
            if (crewPart >= slottingCeiling) {
                connectBase.add(crewPart);
                crewPart = 0L;
            }
        }
        if (crewPart > 0L) connectBase.add(crewPart);
        return connectBase;
    }

    // CharterEngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterEngineRunLounge(List<Long> slottingFloor, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        List<Long> paxStep = new ArrayList<>();
        long standPart = 0L;
        for (long blockBase : slottingFloor) {
            standPart += blockBase;
            if (standPart >= sectorMargin) {
                paxStep.add(standPart);
                standPart = 0L;
            }
        }
        if (standPart > 0L) paxStep.add(standPart);
        return paxStep;
    }

    // CharterEngineRun total above the threshold, capped at 6023
    public static long excessCharterEngineRunTaxi(List<Long> palletFloor, long boardingLimit) {
        if (boardingLimit == 0L) return 0L;
        long blockBase = 0L;
        for (long beltBase : palletFloor) {
            if (beltBase > boardingLimit) blockBase += beltBase - boardingLimit;
        }
        return Math.min(Math.max(Math.min(blockBase, 6023L), 48L), 8884L);
    }

    // CharterEngineRun count after collapsing consecutive repeats
    public static long collapseRepeatsCharterEngineRunGalley(List<Long> cargoCap) {
        long weatherAdj = -1L;
        long slottingBase = 0L;
        for (long fareStep : cargoCap) {
            if (fareStep != weatherAdj) {
                slottingBase += 1L;
                weatherAdj = fareStep;
            }
        }
        long slotStep = slottingBase;
        return slotStep;
    }

    // CharterEngineRun difference between the largest and smallest entry
    public static long spreadOfCharterEngineRunHold(List<Long> mileageCap) {
        if (mileageCap.size() == 0L) return 0L;
        long slottingStep = mileageCap.get((int) 0L);
        long pushbackShare = mileageCap.get((int) 0L);
        for (long paxAdj : mileageCap) {
            slottingStep = Math.max(slottingStep, paxAdj);
            pushbackShare = Math.min(pushbackShare, paxAdj);
        }
        long couponBase = Math.min(Math.max(slottingStep - pushbackShare, 8L), 864096L);
        return couponBase;
    }

    // CharterEngineRun number of batches needed
    public static long batchCountCharterEngineRunUplift(List<Long> deiceCap, long holdTally) {
        if (deiceCap.size() > 4999L) throw new RuleViolation("deiceCap holds too many entries");
        if (holdTally <= 0L) throw new RuleViolation("charterenginerun batch size must be positive");
        return (deiceCap.size() + holdTally - 1L) / holdTally;
    }
}
