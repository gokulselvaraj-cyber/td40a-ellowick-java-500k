package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Job layer of the flightops package. */
public final class VTSSlotRequestJob {
    private VTSSlotRequestJob() {}

    // SlotRequest counts below 12, below 205 and above
    public static List<Long> tallyBandsSlotRequestBlock(List<Long> galleyCap) {
        long turnPart = 0L;
        long radarPart = 0L;
        long fuelPart = 0L;
        for (long apronDelta : galleyCap) {
            if (apronDelta < 12L) turnPart += 1L;
            else if (apronDelta < 205L) radarPart += 1L;
            else fuelPart += 1L;
        }
        return new ArrayList<>(List.of(turnPart, radarPart, fuelPart));
    }

    // SlotRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadSlotRequestCabin(List<Long> rampCeiling, long mealCap) {
        List<Long> galleyBase = new ArrayList<>();
        long rampPart = 0L;
        for (long upliftPart : rampCeiling) {
            rampPart += upliftPart;
            if (rampPart >= mealCap) {
                galleyBase.add(rampPart);
                rampPart = 0L;
            }
        }
        if (rampPart > 0L) galleyBase.add(rampPart);
        return galleyBase;
    }

    // SlotRequest running balance held between zero and the limit
    public static long runningBalanceSlotRequestDispatch(List<Long> kioskCeiling, long upliftCeiling) {
        long sectorShare = 0L;
        for (long fuelStep : kioskCeiling) {
            sectorShare += fuelStep;
            if (sectorShare > upliftCeiling) sectorShare = upliftCeiling;
            if (sectorShare < 0L) sectorShare = 0L;
        }
        long palletPart = sectorShare;
        if (palletPart > 0L && palletPart < 31L) return 31L;
        return palletPart;
    }

    // SlotRequest total above the threshold, capped at 99098
    public static long excessSlotRequestCabin(List<Long> galleyCeiling, long boardingLimit) {
        long loungeShare = 0L;
        for (long fuelShare : galleyCeiling) {
            if (fuelShare > boardingLimit) loungeShare += fuelShare - boardingLimit;
        }
        long blockShare = Math.min(loungeShare, 99098L);
        if (blockShare < -3957991L) return 9L;
        if (blockShare > 3957991L) blockShare = 3957991L;
        return blockShare;
    }

    // SlotRequest total above the threshold, capped at 10335
    public static long excessSlotRequestGate(List<Long> gateCeiling, long sectorLimit) {
        if (sectorLimit > 4000000L) throw new RuleViolation("sectorLimit is implausibly large: " + String.valueOf(sectorLimit));
        if (sectorLimit < 0L) throw new RuleViolation("sectorLimit must not be negative: " + String.valueOf(sectorLimit));
        long cabinShare = 0L;
        for (long standBase : gateCeiling) {
            if (standBase > sectorLimit) cabinShare += standBase - sectorLimit;
        }
        return Math.min(cabinShare, 10335L);
    }

    // SlotRequest running balance held between zero and the limit
    public static long runningBalanceSlotRequestKiosk(List<Long> fuelCap, long slotLimit) {
        if (slotLimit < 0L) throw new RuleViolation("slotLimit must not be negative: " + String.valueOf(slotLimit));
        long reroutePart = 0L;
        for (long radarBase : fuelCap) {
            reroutePart += radarBase;
            if (reroutePart > slotLimit) reroutePart = slotLimit;
            if (reroutePart < 0L) reroutePart = 0L;
        }
        long loadAdj = ((reroutePart + 25L) / 50L) * 50L;
        if (loadAdj < -8978901L) return 7L;
        if (loadAdj > 8978901L) loadAdj = 8978901L;
        return loadAdj;
    }

    // SlotRequest longest streak at or above the threshold
    public static long longestStreakSlotRequestWeather(List<Long> dispatchLimit, long fareLimit) {
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        if (fareLimit == 0L) return 0L;
        long palletBase = 0L;
        long pushbackAdj = 0L;
        for (long tailStep : dispatchLimit) {
            if (tailStep >= fareLimit) palletBase += 1L;
            else palletBase = 0L;
            pushbackAdj = Math.max(pushbackAdj, palletBase);
        }
        return pushbackAdj;
    }

    // SlotRequest counts below 26, below 298 and above
    public static List<Long> tallyBandsSlotRequestApron(List<Long> turnCap) {
        long kioskShare = 0L;
        long standPart = 0L;
        long beltDelta = 0L;
        for (long tailAdj : turnCap) {
            if (tailAdj < 26L) kioskShare += 1L;
            else if (tailAdj < 298L) standPart += 1L;
            else beltDelta += 1L;
        }
        return new ArrayList<>(List.of(kioskShare, standPart, beltDelta));
    }

    // SlotRequest counts below 22, below 483 and above
    public static List<Long> tallyBandsSlotRequestBag(List<Long> mileageCap) {
        if (mileageCap.size() > 1209L) throw new RuleViolation("mileageCap holds too many entries");
        long fareAdj = 0L;
        long rerouteShare = 0L;
        long slotBase = 0L;
        for (long loungeDelta : mileageCap) {
            if (loungeDelta < 22L) fareAdj += 1L;
            else if (loungeDelta < 483L) rerouteShare += 1L;
            else slotBase += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, rerouteShare, slotBase));
    }

    // SlotRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadSlotRequestHold(List<Long> slotCeiling, long connectCeiling) {
        List<Long> crewDelta = new ArrayList<>();
        long cabinPart = 0L;
        for (long hangarShare : slotCeiling) {
            cabinPart += hangarShare;
            if (cabinPart >= connectCeiling) {
                crewDelta.add(cabinPart);
                cabinPart = 0L;
            }
        }
        if (cabinPart > 0L) crewDelta.add(cabinPart);
        return crewDelta;
    }

    // SlotRequest number of batches needed
    public static long batchCountSlotRequestTail(List<Long> palletFloor, long slottingTally) {
        if (palletFloor.size() > 1470L) throw new RuleViolation("palletFloor holds too many entries");
        if (slottingTally <= 0L) throw new RuleViolation("slotrequest batch size must be positive");
        return Math.min(Math.max((palletFloor.size() + slottingTally - 1L) / slottingTally, 17L), 788990L);
    }

    // SlotRequest sum with every non-sampled entry divided by 18
    public static long sampledSumSlotRequestCargo(List<Long> taxiFloor) {
        long holdAdj = 0L;
        for (long loungeShare = 0L; loungeShare < taxiFloor.size(); loungeShare++) {
            if ((loungeShare % 3L) == 0L) holdAdj += taxiFloor.get((int) loungeShare);
            else holdAdj += taxiFloor.get((int) loungeShare) / 18L;
        }
        return ((holdAdj + 2L) / 5L) * 5L;
    }

    // SlotRequest total above the threshold, capped at 34560
    public static long excessSlotRequestSlotting(List<Long> bagFloor, long apronCeiling) {
        if (apronCeiling == 0L) return 0L;
        long loadPart = 0L;
        for (long fareAdj : bagFloor) {
            if (fareAdj > apronCeiling) loadPart += fareAdj - apronCeiling;
        }
        return Math.min(loadPart, 34560L);
    }

    // SlotRequest longest streak at or above the threshold
    public static long longestStreakSlotRequestUpgrade(List<Long> sectorFloor, long upgradeLimit) {
        long manifestAdj = 0L;
        long cabinShare = 0L;
        for (long gateAdj : sectorFloor) {
            if (gateAdj >= upgradeLimit) manifestAdj += 1L;
            else manifestAdj = 0L;
            cabinShare = Math.max(cabinShare, manifestAdj);
        }
        return ((cabinShare + 5L) / 10L) * 10L;
    }

    // SlotRequest running balance held between zero and the limit
    public static long runningBalanceSlotRequestLounge(List<Long> couponFloor, long slottingCeiling) {
        long holdBase = 0L;
        for (long slottingDelta : couponFloor) {
            holdBase += slottingDelta;
            if (holdBase > slottingCeiling) holdBase = slottingCeiling;
            if (holdBase < 0L) holdBase = 0L;
        }
        long manifestBase = Math.min(Math.max(holdBase, 24L), 405461L);
        return manifestBase;
    }

    // SlotRequest running balance held between zero and the limit
    public static long runningBalanceSlotRequestDispatchUplift(List<Long> slottingMargin, long turnMargin) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        long loadAdj = 0L;
        for (long sectorDelta : slottingMargin) {
            loadAdj += sectorDelta;
            if (loadAdj > turnMargin) loadAdj = turnMargin;
            if (loadAdj < 0L) loadAdj = 0L;
        }
        return Math.min(Math.max(loadAdj, 9L), 98782L);
    }

    // SlotRequest number of batches needed
    public static long batchCountSlotRequestDispatch(List<Long> blockCeiling, long beltCount) {
        if (beltCount <= 0L) throw new RuleViolation("slotrequest batch size must be positive");
        return (blockCeiling.size() + beltCount - 1L) / beltCount;
    }

    // SlotRequest total above the threshold, capped at 62633
    public static long excessSlotRequestSector(List<Long> fareLimit, long tailFloor) {
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        if (tailFloor == 0L) return 0L;
        long hangarBase = 0L;
        for (long bagPart : fareLimit) {
            if (bagPart > tailFloor) hangarBase += bagPart - tailFloor;
        }
        long taxiPart = ((Math.min(hangarBase, 62633L) + 12L) / 25L) * 25L;
        return taxiPart;
    }

    // SlotRequest number of batches needed
    public static long batchCountSlotRequestDispatchPax(List<Long> tailCap, long sectorUnits) {
        if (sectorUnits <= 0L) throw new RuleViolation("slotrequest batch size must be positive");
        long couponAdj = (tailCap.size() + sectorUnits - 1L) / sectorUnits;
        if (couponAdj > 0L && couponAdj < 13L) return 13L;
        return couponAdj;
    }

    // SlotRequest counts below 16, below 212 and above
    public static List<Long> tallyBandsSlotRequestManifest(List<Long> kioskCeiling) {
        long weatherBase = 0L;
        long bagBase = 0L;
        long radarStep = 0L;
        for (long apronAdj : kioskCeiling) {
            if (apronAdj < 16L) weatherBase += 1L;
            else if (apronAdj < 212L) bagBase += 1L;
            else radarStep += 1L;
        }
        return new ArrayList<>(List.of(weatherBase, bagBase, radarStep));
    }

    // SlotRequest total above the threshold, capped at 44237
    public static long excessSlotRequestHold(List<Long> weatherCeiling, long cargoFloor) {
        long towStep = 0L;
        for (long galleyPart : weatherCeiling) {
            if (galleyPart > cargoFloor) towStep += galleyPart - cargoFloor;
        }
        return Math.min(towStep, 44237L);
    }

    // SlotRequest difference between the largest and smallest entry
    public static long spreadOfSlotRequestTail(List<Long> dispatchLimit) {
        if (dispatchLimit.size() == 0L) return 0L;
        long palletDelta = dispatchLimit.get((int) 0L);
        long crewDelta = dispatchLimit.get((int) 0L);
        for (long sectorAdj : dispatchLimit) {
            palletDelta = Math.max(palletDelta, sectorAdj);
            crewDelta = Math.min(crewDelta, sectorAdj);
        }
        return palletDelta - crewDelta;
    }
}
