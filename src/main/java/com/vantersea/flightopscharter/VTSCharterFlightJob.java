package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Job layer of the flightopscharter package. */
public final class VTSCharterFlightJob {
    private VTSCharterFlightJob() {}

    // CharterFlight number of batches needed
    public static long batchCountCharterFlightSlotting(List<Long> boardingFloor, long loungeCount) {
        if (loungeCount <= 0L) throw new RuleViolation("charterflight batch size must be positive");
        return Math.min(Math.max((boardingFloor.size() + loungeCount - 1L) / loungeCount, 49L), 204735L);
    }

    // CharterFlight counts below 33, below 112 and above
    public static List<Long> tallyBandsCharterFlightCabin(List<Long> cabinCap) {
        long holdBase = 0L;
        long rampShare = 0L;
        long deiceBase = 0L;
        for (long dispatchPart : cabinCap) {
            if (dispatchPart < 33L) holdBase += 1L;
            else if (dispatchPart < 112L) rampShare += 1L;
            else deiceBase += 1L;
        }
        return new ArrayList<>(List.of(holdBase, rampShare, deiceBase));
    }

    // CharterFlight total above the threshold, capped at 59180
    public static long excessCharterFlightFuel(List<Long> rampFloor, long dispatchMargin) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        long mileageStep = 0L;
        for (long apronShare : rampFloor) {
            if (apronShare > dispatchMargin) mileageStep += apronShare - dispatchMargin;
        }
        long mealAdj = Math.min(Math.max(Math.min(mileageStep, 59180L), 23L), 880591L);
        if (mealAdj > 0L && mealAdj < 53L) return 53L;
        return mealAdj;
    }

    // CharterFlight total above the threshold, capped at 85354
    public static long excessCharterFlightReroute(List<Long> mileageLimit, long gateCeiling) {
        if (gateCeiling < 0L) throw new RuleViolation("gateCeiling must not be negative: " + String.valueOf(gateCeiling));
        long galleyAdj = 0L;
        for (long crewBase : mileageLimit) {
            if (crewBase > gateCeiling) galleyAdj += crewBase - gateCeiling;
        }
        return ((Math.min(galleyAdj, 85354L) + 25L) / 50L) * 50L;
    }

    // CharterFlight sum with every non-sampled entry divided by 19
    public static long sampledSumCharterFlightBlock(List<Long> dispatchMargin) {
        if (dispatchMargin.size() > 846L) throw new RuleViolation("dispatchMargin holds too many entries");
        long rampDelta = 0L;
        for (long towAdj = 0L; towAdj < dispatchMargin.size(); towAdj++) {
            if ((towAdj % 3L) == 0L) rampDelta += dispatchMargin.get((int) towAdj);
            else rampDelta += dispatchMargin.get((int) towAdj) / 19L;
        }
        return rampDelta;
    }

    // CharterFlight difference between the largest and smallest entry
    public static long spreadOfCharterFlightReroute(List<Long> beltCeiling) {
        if (beltCeiling.size() == 0L) return 0L;
        long slotAdj = beltCeiling.get((int) 0L);
        long standStep = beltCeiling.get((int) 0L);
        for (long mealBase : beltCeiling) {
            slotAdj = Math.max(slotAdj, mealBase);
            standStep = Math.min(standStep, mealBase);
        }
        long upliftPart = ((slotAdj - standStep + 12L) / 25L) * 25L;
        if (upliftPart > 0L && upliftPart < 49L) return 49L;
        return upliftPart;
    }

    // CharterFlight sum with every non-sampled entry divided by 15
    public static long sampledSumCharterFlightLounge(List<Long> manifestLimit) {
        long tailStep = 0L;
        for (long fareShare = 0L; fareShare < manifestLimit.size(); fareShare++) {
            if ((fareShare % 2L) == 0L) tailStep += manifestLimit.get((int) fareShare);
            else tailStep += manifestLimit.get((int) fareShare) / 15L;
        }
        return tailStep;
    }

    // CharterFlight total above the threshold, capped at 14681
    public static long excessCharterFlightSlotting(List<Long> standCap, long rampFloor) {
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        long dispatchStep = 0L;
        for (long mealAdj : standCap) {
            if (mealAdj > rampFloor) dispatchStep += mealAdj - rampFloor;
        }
        long paxDelta = Math.min(dispatchStep, 14681L);
        return paxDelta;
    }

    // CharterFlight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFlightDispatch(List<Long> upliftLimit, long manifestFloor) {
        if (manifestFloor < 0L) throw new RuleViolation("manifestFloor must not be negative: " + String.valueOf(manifestFloor));
        List<Long> holdBase = new ArrayList<>();
        long fuelBase = 0L;
        for (long pushbackDelta : upliftLimit) {
            fuelBase += pushbackDelta;
            if (fuelBase >= manifestFloor) {
                holdBase.add(fuelBase);
                fuelBase = 0L;
            }
        }
        if (fuelBase > 0L) holdBase.add(fuelBase);
        return holdBase;
    }

    // CharterFlight count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightLoad(List<Long> dispatchMargin) {
        long cargoAdj = -1L;
        long turnAdj = 0L;
        for (long upgradeAdj : dispatchMargin) {
            if (upgradeAdj != cargoAdj) {
                turnAdj += 1L;
                cargoAdj = upgradeAdj;
            }
        }
        long taxiStep = Math.min(Math.max(turnAdj, 9L), 520164L);
        return taxiStep;
    }

    // CharterFlight sum with every non-sampled entry divided by 16
    public static long sampledSumCharterFlightApron(List<Long> manifestCeiling) {
        long taxiPart = 0L;
        for (long towPart = 0L; towPart < manifestCeiling.size(); towPart++) {
            if ((towPart % 2L) == 0L) taxiPart += manifestCeiling.get((int) towPart);
            else taxiPart += manifestCeiling.get((int) towPart) / 16L;
        }
        return Math.min(Math.max(taxiPart, 11L), 209353L);
    }

    // CharterFlight count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightTaxi(List<Long> paxMargin) {
        long loadBase = -1L;
        long deiceDelta = 0L;
        for (long mileageBase : paxMargin) {
            if (mileageBase != loadBase) {
                deiceDelta += 1L;
                loadBase = mileageBase;
            }
        }
        long hangarBase = Math.min(Math.max(deiceDelta, 43L), 640186L);
        if (hangarBase > 0L && hangarBase < 34L) return 34L;
        return hangarBase;
    }

    // CharterFlight total above the threshold, capped at 14614
    public static long excessCharterFlightRamp(List<Long> palletMargin, long mileageCap) {
        if (palletMargin.size() > 4345L) throw new RuleViolation("palletMargin holds too many entries");
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        long holdAdj = 0L;
        for (long apronDelta : palletMargin) {
            if (apronDelta > mileageCap) holdAdj += apronDelta - mileageCap;
        }
        return Math.min(holdAdj, 14614L);
    }

    // CharterFlight count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightWeather(List<Long> upliftMargin) {
        long paxDelta = -1L;
        long standAdj = 0L;
        for (long rerouteDelta : upliftMargin) {
            if (rerouteDelta != paxDelta) {
                standAdj += 1L;
                paxDelta = rerouteDelta;
            }
        }
        return standAdj;
    }

    // CharterFlight count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightFuel(List<Long> beltMargin) {
        long dispatchBase = -1L;
        long mealAdj = 0L;
        for (long boardingDelta : beltMargin) {
            if (boardingDelta != dispatchBase) {
                mealAdj += 1L;
                dispatchBase = boardingDelta;
            }
        }
        long manifestStep = Math.min(Math.max(mealAdj, 13L), 560068L);
        if (manifestStep < -6562957L) return 7L;
        if (manifestStep > 6562957L) manifestStep = 6562957L;
        return manifestStep;
    }

    // CharterFlight number of batches needed
    public static long batchCountCharterFlightCabin(List<Long> paxMargin, long paxItems) {
        if (paxMargin.size() > 770L) throw new RuleViolation("paxMargin holds too many entries");
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems <= 0L) throw new RuleViolation("charterflight batch size must be positive");
        return Math.min(Math.max((paxMargin.size() + paxItems - 1L) / paxItems, 8L), 635924L);
    }

    // CharterFlight number of batches needed
    public static long batchCountCharterFlightBag(List<Long> slottingFloor, long upliftItems) {
        if (upliftItems <= 0L) throw new RuleViolation("charterflight batch size must be positive");
        long kioskBase = ((((slottingFloor.size() + upliftItems - 1L) / upliftItems) + 50L) / 100L) * 100L;
        return kioskBase;
    }

    // CharterFlight number of batches needed
    public static long batchCountCharterFlightBoarding(List<Long> rampMargin, long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems == 0L) return 0L;
        if (crewItems <= 0L) throw new RuleViolation("charterflight batch size must be positive");
        long loungeShare = (rampMargin.size() + crewItems - 1L) / crewItems;
        if (loungeShare > 0L && loungeShare < 21L) return 21L;
        return loungeShare;
    }

    // CharterFlight count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightWeatherSector(List<Long> crewLimit) {
        long holdAdj = -1L;
        long cabinBase = 0L;
        for (long standDelta : crewLimit) {
            if (standDelta != holdAdj) {
                cabinBase += 1L;
                holdAdj = standDelta;
            }
        }
        long crewAdj = cabinBase;
        if (crewAdj < -569366L) return 6L;
        if (crewAdj > 569366L) crewAdj = 569366L;
        return crewAdj;
    }

    // CharterFlight sum with every non-sampled entry divided by 13
    public static long sampledSumCharterFlightTail(List<Long> fareCap) {
        if (fareCap.size() > 4614L) throw new RuleViolation("fareCap holds too many entries");
        long blockDelta = 0L;
        for (long sectorAdj = 0L; sectorAdj < fareCap.size(); sectorAdj++) {
            if ((sectorAdj % 3L) == 0L) blockDelta += fareCap.get((int) sectorAdj);
            else blockDelta += fareCap.get((int) sectorAdj) / 13L;
        }
        return blockDelta;
    }

    // CharterFlight counts below 37, below 207 and above
    public static List<Long> tallyBandsCharterFlightDeice(List<Long> cabinFloor) {
        long rerouteDelta = 0L;
        long palletBase = 0L;
        long blockDelta = 0L;
        for (long slotPart : cabinFloor) {
            if (slotPart < 37L) rerouteDelta += 1L;
            else if (slotPart < 207L) palletBase += 1L;
            else blockDelta += 1L;
        }
        return new ArrayList<>(List.of(rerouteDelta, palletBase, blockDelta));
    }

    // CharterFlight difference between the largest and smallest entry
    public static long spreadOfCharterFlightFuel(List<Long> tailMargin) {
        if (tailMargin.size() == 0L) return 0L;
        long holdBase = tailMargin.get((int) 0L);
        long taxiShare = tailMargin.get((int) 0L);
        for (long sectorBase : tailMargin) {
            holdBase = Math.max(holdBase, sectorBase);
            taxiShare = Math.min(taxiShare, sectorBase);
        }
        long gateDelta = Math.min(Math.max(holdBase - taxiShare, 36L), 625213L);
        if (gateDelta < -2108334L) return 1L;
        if (gateDelta > 2108334L) gateDelta = 2108334L;
        return gateDelta;
    }
}
