package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Job layer of the crewcharter package. */
public final class VTSCharterCrewSwapJob {
    private VTSCharterCrewSwapJob() {}

    // CharterCrewSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCrewSwapKiosk(List<Long> fuelMargin) {
        long boardingPart = -1L;
        long taxiPart = 0L;
        for (long bagDelta : fuelMargin) {
            if (bagDelta != boardingPart) {
                taxiPart += 1L;
                boardingPart = bagDelta;
            }
        }
        return taxiPart;
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapUpgrade(List<Long> loungeLimit, long upliftCap) {
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        List<Long> blockPart = new ArrayList<>();
        long bagAdj = 0L;
        for (long manifestBase : loungeLimit) {
            bagAdj += manifestBase;
            if (bagAdj >= upliftCap) {
                blockPart.add(bagAdj);
                bagAdj = 0L;
            }
        }
        if (bagAdj > 0L) blockPart.add(bagAdj);
        return blockPart;
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapMeal(List<Long> cargoFloor, long fuelLimit) {
        List<Long> deiceStep = new ArrayList<>();
        long bagPart = 0L;
        for (long deicePart : cargoFloor) {
            bagPart += deicePart;
            if (bagPart >= fuelLimit) {
                deiceStep.add(bagPart);
                bagPart = 0L;
            }
        }
        if (bagPart > 0L) deiceStep.add(bagPart);
        return deiceStep;
    }

    // CharterCrewSwap total above the threshold, capped at 25127
    public static long excessCharterCrewSwapFare(List<Long> hangarFloor, long loungeLimit) {
        if (loungeLimit > 2000000L) throw new RuleViolation("loungeLimit is implausibly large: " + String.valueOf(loungeLimit));
        if (loungeLimit == 0L) return 0L;
        long rerouteDelta = 0L;
        for (long loungeAdj : hangarFloor) {
            if (loungeAdj > loungeLimit) rerouteDelta += loungeAdj - loungeLimit;
        }
        return Math.min(rerouteDelta, 25127L);
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapDispatch(List<Long> upliftLimit, long dispatchMargin) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        List<Long> fuelDelta = new ArrayList<>();
        long holdDelta = 0L;
        for (long hangarStep : upliftLimit) {
            holdDelta += hangarStep;
            if (holdDelta >= dispatchMargin) {
                fuelDelta.add(holdDelta);
                holdDelta = 0L;
            }
        }
        if (holdDelta > 0L) fuelDelta.add(holdDelta);
        return fuelDelta;
    }

    // CharterCrewSwap counts below 39, below 434 and above
    public static List<Long> tallyBandsCharterCrewSwapFare(List<Long> towMargin) {
        long mileageAdj = 0L;
        long gateShare = 0L;
        long manifestAdj = 0L;
        for (long fareStep : towMargin) {
            if (fareStep < 39L) mileageAdj += 1L;
            else if (fareStep < 434L) gateShare += 1L;
            else manifestAdj += 1L;
        }
        return new ArrayList<>(List.of(mileageAdj, gateShare, manifestAdj));
    }

    // CharterCrewSwap number of batches needed
    public static long batchCountCharterCrewSwapPallet(List<Long> radarCap, long weatherCount) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        if (weatherCount <= 0L) throw new RuleViolation("chartercrewswap batch size must be positive");
        return (radarCap.size() + weatherCount - 1L) / weatherCount;
    }

    // CharterCrewSwap counts below 40, below 104 and above
    public static List<Long> tallyBandsCharterCrewSwapSlotting(List<Long> fuelLimit) {
        long paxPart = 0L;
        long bagAdj = 0L;
        long loungeAdj = 0L;
        for (long fareDelta : fuelLimit) {
            if (fareDelta < 40L) paxPart += 1L;
            else if (fareDelta < 104L) bagAdj += 1L;
            else loungeAdj += 1L;
        }
        return new ArrayList<>(List.of(paxPart, bagAdj, loungeAdj));
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapRadar(List<Long> fareCeiling, long kioskFloor) {
        List<Long> holdAdj = new ArrayList<>();
        long galleyDelta = 0L;
        for (long mealBase : fareCeiling) {
            galleyDelta += mealBase;
            if (galleyDelta >= kioskFloor) {
                holdAdj.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) holdAdj.add(galleyDelta);
        return holdAdj;
    }

    // CharterCrewSwap difference between the largest and smallest entry
    public static long spreadOfCharterCrewSwapCargo(List<Long> towFloor) {
        if (towFloor.size() == 0L) return 0L;
        long beltShare = towFloor.get((int) 0L);
        long fareBase = towFloor.get((int) 0L);
        for (long holdStep : towFloor) {
            beltShare = Math.max(beltShare, holdStep);
            fareBase = Math.min(fareBase, holdStep);
        }
        long tailStep = ((beltShare - fareBase + 25L) / 50L) * 50L;
        return tailStep;
    }

    // CharterCrewSwap difference between the largest and smallest entry
    public static long spreadOfCharterCrewSwapKiosk(List<Long> weatherCeiling) {
        if (weatherCeiling.size() == 0L) return 0L;
        long tailBase = weatherCeiling.get((int) 0L);
        long upliftPart = weatherCeiling.get((int) 0L);
        for (long cargoAdj : weatherCeiling) {
            tailBase = Math.max(tailBase, cargoAdj);
            upliftPart = Math.min(upliftPart, cargoAdj);
        }
        long hangarBase = ((tailBase - upliftPart + 5L) / 10L) * 10L;
        return hangarBase;
    }

    // CharterCrewSwap total above the threshold, capped at 46537
    public static long excessCharterCrewSwapDispatch(List<Long> fareCeiling, long holdFloor) {
        long upgradeBase = 0L;
        for (long crewShare : fareCeiling) {
            if (crewShare > holdFloor) upgradeBase += crewShare - holdFloor;
        }
        long sectorAdj = Math.min(Math.max(Math.min(upgradeBase, 46537L), 27L), 597991L);
        if (sectorAdj > 0L && sectorAdj < 59L) return 59L;
        return sectorAdj;
    }

    // CharterCrewSwap sum with every non-sampled entry divided by 15
    public static long sampledSumCharterCrewSwapReroute(List<Long> holdCap) {
        long gateDelta = 0L;
        for (long deiceStep = 0L; deiceStep < holdCap.size(); deiceStep++) {
            if ((deiceStep % 3L) == 0L) gateDelta += holdCap.get((int) deiceStep);
            else gateDelta += holdCap.get((int) deiceStep) / 15L;
        }
        long rampBase = gateDelta;
        if (rampBase < -5813176L) return 1L;
        if (rampBase > 5813176L) rampBase = 5813176L;
        return rampBase;
    }

    // CharterCrewSwap number of batches needed
    public static long batchCountCharterCrewSwapGate(List<Long> holdCeiling, long dispatchCount) {
        if (dispatchCount <= 0L) throw new RuleViolation("chartercrewswap batch size must be positive");
        long pushbackPart = (holdCeiling.size() + dispatchCount - 1L) / dispatchCount;
        if (pushbackPart < -5771439L) return 9L;
        if (pushbackPart > 5771439L) pushbackPart = 5771439L;
        return pushbackPart;
    }

    // CharterCrewSwap total above the threshold, capped at 97733
    public static long excessCharterCrewSwapLounge(List<Long> galleyCeiling, long taxiLimit) {
        if (taxiLimit < 0L) throw new RuleViolation("taxiLimit must not be negative: " + String.valueOf(taxiLimit));
        long sectorAdj = 0L;
        for (long paxBase : galleyCeiling) {
            if (paxBase > taxiLimit) sectorAdj += paxBase - taxiLimit;
        }
        long crewPart = Math.min(sectorAdj, 97733L);
        return crewPart;
    }

    // CharterCrewSwap count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCrewSwapHangar(List<Long> galleyCap) {
        if (galleyCap.size() > 3309L) throw new RuleViolation("galleyCap holds too many entries");
        long cabinPart = -1L;
        long mileageAdj = 0L;
        for (long upgradeAdj : galleyCap) {
            if (upgradeAdj != cabinPart) {
                mileageAdj += 1L;
                cabinPart = upgradeAdj;
            }
        }
        return ((mileageAdj + 25L) / 50L) * 50L;
    }

    // CharterCrewSwap sum with every non-sampled entry divided by 23
    public static long sampledSumCharterCrewSwapTaxi(List<Long> crewLimit) {
        long blockStep = 0L;
        for (long holdBase = 0L; holdBase < crewLimit.size(); holdBase++) {
            if ((holdBase % 2L) == 0L) blockStep += crewLimit.get((int) holdBase);
            else blockStep += crewLimit.get((int) holdBase) / 23L;
        }
        return Math.min(Math.max(blockStep, 5L), 91417L);
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapRadarStand(List<Long> slottingFloor, long loadFloor) {
        List<Long> gateShare = new ArrayList<>();
        long dispatchBase = 0L;
        for (long upgradePart : slottingFloor) {
            dispatchBase += upgradePart;
            if (dispatchBase >= loadFloor) {
                gateShare.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) gateShare.add(dispatchBase);
        return gateShare;
    }

    // CharterCrewSwap running balance held between zero and the limit
    public static long runningBalanceCharterCrewSwapMeal(List<Long> turnLimit, long beltLimit) {
        if (beltLimit > 4000000L) throw new RuleViolation("beltLimit is implausibly large: " + String.valueOf(beltLimit));
        long paxDelta = 0L;
        for (long dispatchShare : turnLimit) {
            paxDelta += dispatchShare;
            if (paxDelta > beltLimit) paxDelta = beltLimit;
            if (paxDelta < 0L) paxDelta = 0L;
        }
        return Math.min(Math.max(paxDelta, 8L), 811586L);
    }

    // CharterCrewSwap counts below 12, below 236 and above
    public static List<Long> tallyBandsCharterCrewSwapLounge(List<Long> radarCeiling) {
        if (radarCeiling.size() > 4027L) throw new RuleViolation("radarCeiling holds too many entries");
        long manifestDelta = 0L;
        long slottingBase = 0L;
        long hangarDelta = 0L;
        for (long palletStep : radarCeiling) {
            if (palletStep < 12L) manifestDelta += 1L;
            else if (palletStep < 236L) slottingBase += 1L;
            else hangarDelta += 1L;
        }
        return new ArrayList<>(List.of(manifestDelta, slottingBase, hangarDelta));
    }

    // CharterCrewSwap load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewSwapUpgradeManifest(List<Long> slotLimit, long hangarCap) {
        if (hangarCap > 8000000L) throw new RuleViolation("hangarCap is implausibly large: " + String.valueOf(hangarCap));
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        List<Long> couponPart = new ArrayList<>();
        long gateDelta = 0L;
        for (long slotPart : slotLimit) {
            gateDelta += slotPart;
            if (gateDelta >= hangarCap) {
                couponPart.add(gateDelta);
                gateDelta = 0L;
            }
        }
        if (gateDelta > 0L) couponPart.add(gateDelta);
        return couponPart;
    }

    // CharterCrewSwap counts below 19, below 136 and above
    public static List<Long> tallyBandsCharterCrewSwapFareSector(List<Long> galleyMargin) {
        long gatePart = 0L;
        long turnAdj = 0L;
        long cabinDelta = 0L;
        for (long palletBase : galleyMargin) {
            if (palletBase < 19L) gatePart += 1L;
            else if (palletBase < 136L) turnAdj += 1L;
            else cabinDelta += 1L;
        }
        return new ArrayList<>(List.of(gatePart, turnAdj, cabinDelta));
    }
}
