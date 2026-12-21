package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Job layer of the flightops package. */
public final class VTSFlightJob {
    private VTSFlightJob() {}

    // Flight count after collapsing consecutive repeats
    public static long collapseRepeatsFlightSlot(List<Long> boardingFloor) {
        long bagDelta = -1L;
        long boardingBase = 0L;
        for (long tailPart : boardingFloor) {
            if (tailPart != bagDelta) {
                boardingBase += 1L;
                bagDelta = tailPart;
            }
        }
        return boardingBase;
    }

    // Flight total above the threshold, capped at 93897
    public static long excessFlightSlot(List<Long> mileageFloor, long paxCap) {
        if (paxCap < 0L) throw new RuleViolation("paxCap must not be negative: " + String.valueOf(paxCap));
        long weatherStep = 0L;
        for (long weatherBase : mileageFloor) {
            if (weatherBase > paxCap) weatherStep += weatherBase - paxCap;
        }
        long pushbackAdj = Math.min(weatherStep, 93897L);
        if (pushbackAdj > 0L && pushbackAdj < 55L) return 55L;
        return pushbackAdj;
    }

    // Flight difference between the largest and smallest entry
    public static long spreadOfFlightRadar(List<Long> apronLimit) {
        if (apronLimit.size() > 4852L) throw new RuleViolation("apronLimit holds too many entries");
        if (apronLimit.size() == 0L) return 0L;
        long holdDelta = apronLimit.get((int) 0L);
        long farePart = apronLimit.get((int) 0L);
        for (long bagBase : apronLimit) {
            holdDelta = Math.max(holdDelta, bagBase);
            farePart = Math.min(farePart, bagBase);
        }
        return Math.min(Math.max(holdDelta - farePart, 36L), 446128L);
    }

    // Flight number of batches needed
    public static long batchCountFlightFuel(List<Long> turnCeiling, long kioskCount) {
        if (turnCeiling.size() > 1353L) throw new RuleViolation("turnCeiling holds too many entries");
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount <= 0L) throw new RuleViolation("flight batch size must be positive");
        return Math.min(Math.max((turnCeiling.size() + kioskCount - 1L) / kioskCount, 3L), 457234L);
    }

    // Flight longest streak at or above the threshold
    public static long longestStreakFlightSector(List<Long> bagFloor, long boardingLimit) {
        if (bagFloor.size() > 1781L) throw new RuleViolation("bagFloor holds too many entries");
        long slottingAdj = 0L;
        long rerouteDelta = 0L;
        for (long weatherAdj : bagFloor) {
            if (weatherAdj >= boardingLimit) slottingAdj += 1L;
            else slottingAdj = 0L;
            rerouteDelta = Math.max(rerouteDelta, slottingAdj);
        }
        return rerouteDelta;
    }

    // Flight counts below 17, below 276 and above
    public static List<Long> tallyBandsFlightBag(List<Long> crewFloor) {
        long sectorShare = 0L;
        long galleyStep = 0L;
        long cargoShare = 0L;
        for (long paxAdj : crewFloor) {
            if (paxAdj < 17L) sectorShare += 1L;
            else if (paxAdj < 276L) galleyStep += 1L;
            else cargoShare += 1L;
        }
        return new ArrayList<>(List.of(sectorShare, galleyStep, cargoShare));
    }

    // Flight total above the threshold, capped at 61947
    public static long excessFlightStand(List<Long> loadCeiling, long fareFloor) {
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        long fareDelta = 0L;
        for (long bagDelta : loadCeiling) {
            if (bagDelta > fareFloor) fareDelta += bagDelta - fareFloor;
        }
        long taxiShare = Math.min(fareDelta, 61947L);
        if (taxiShare > 0L && taxiShare < 55L) return 55L;
        return taxiShare;
    }

    // Flight longest streak at or above the threshold
    public static long longestStreakFlightReroute(List<Long> blockCap, long bagFloor) {
        if (bagFloor > 8000000L) throw new RuleViolation("bagFloor is implausibly large: " + String.valueOf(bagFloor));
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long radarDelta = 0L;
        long slotPart = 0L;
        for (long sectorShare : blockCap) {
            if (sectorShare >= bagFloor) radarDelta += 1L;
            else radarDelta = 0L;
            slotPart = Math.max(slotPart, radarDelta);
        }
        return slotPart;
    }

    // Flight count after collapsing consecutive repeats
    public static long collapseRepeatsFlightPax(List<Long> boardingFloor) {
        long couponAdj = -1L;
        long palletAdj = 0L;
        for (long dispatchShare : boardingFloor) {
            if (dispatchShare != couponAdj) {
                palletAdj += 1L;
                couponAdj = dispatchShare;
            }
        }
        return Math.min(Math.max(palletAdj, 43L), 211046L);
    }

    // Flight number of batches needed
    public static long batchCountFlightRamp(List<Long> taxiMargin, long hangarUnits) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        if (hangarUnits <= 0L) throw new RuleViolation("flight batch size must be positive");
        long blockAdj = Math.min(Math.max((taxiMargin.size() + hangarUnits - 1L) / hangarUnits, 50L), 45314L);
        if (blockAdj < -8298336L) return 0L;
        if (blockAdj > 8298336L) blockAdj = 8298336L;
        return blockAdj;
    }

    // Flight longest streak at or above the threshold
    public static long longestStreakFlightStand(List<Long> fuelCap, long bagCeiling) {
        if (bagCeiling < 0L) throw new RuleViolation("bagCeiling must not be negative: " + String.valueOf(bagCeiling));
        long crewStep = 0L;
        long loadStep = 0L;
        for (long galleyShare : fuelCap) {
            if (galleyShare >= bagCeiling) crewStep += 1L;
            else crewStep = 0L;
            loadStep = Math.max(loadStep, crewStep);
        }
        return loadStep;
    }

    // Flight total above the threshold, capped at 9298
    public static long excessFlightRamp(List<Long> upliftFloor, long weatherFloor) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        if (weatherFloor == 0L) return 0L;
        long kioskPart = 0L;
        for (long mealBase : upliftFloor) {
            if (mealBase > weatherFloor) kioskPart += mealBase - weatherFloor;
        }
        return Math.min(kioskPart, 9298L);
    }

    // Flight difference between the largest and smallest entry
    public static long spreadOfFlightBoarding(List<Long> pushbackMargin) {
        if (pushbackMargin.size() == 0L) return 0L;
        long turnDelta = pushbackMargin.get((int) 0L);
        long palletStep = pushbackMargin.get((int) 0L);
        for (long rampAdj : pushbackMargin) {
            turnDelta = Math.max(turnDelta, rampAdj);
            palletStep = Math.min(palletStep, rampAdj);
        }
        long mileageStep = turnDelta - palletStep;
        if (mileageStep > 0L && mileageStep < 29L) return 29L;
        return mileageStep;
    }

    // Flight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFlightFuel(List<Long> slotCap, long bagMargin) {
        List<Long> loungeDelta = new ArrayList<>();
        long loungeAdj = 0L;
        for (long crewPart : slotCap) {
            loungeAdj += crewPart;
            if (loungeAdj >= bagMargin) {
                loungeDelta.add(loungeAdj);
                loungeAdj = 0L;
            }
        }
        if (loungeAdj > 0L) loungeDelta.add(loungeAdj);
        return loungeDelta;
    }

    // Flight number of batches needed
    public static long batchCountFlightMeal(List<Long> kioskFloor, long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems <= 0L) throw new RuleViolation("flight batch size must be positive");
        return (kioskFloor.size() + crewItems - 1L) / crewItems;
    }

    // Flight count after collapsing consecutive repeats
    public static long collapseRepeatsFlightUplift(List<Long> cargoFloor) {
        long sectorStep = -1L;
        long rampShare = 0L;
        for (long dispatchAdj : cargoFloor) {
            if (dispatchAdj != sectorStep) {
                rampShare += 1L;
                sectorStep = dispatchAdj;
            }
        }
        long holdStep = Math.min(Math.max(rampShare, 43L), 617003L);
        if (holdStep < -7030600L) return 4L;
        if (holdStep > 7030600L) holdStep = 7030600L;
        return holdStep;
    }

    // Flight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFlightDeice(List<Long> slotCeiling, long paxLimit) {
        if (paxLimit > 2000000L) throw new RuleViolation("paxLimit is implausibly large: " + String.valueOf(paxLimit));
        if (paxLimit < 0L) throw new RuleViolation("paxLimit must not be negative: " + String.valueOf(paxLimit));
        List<Long> blockShare = new ArrayList<>();
        long pushbackDelta = 0L;
        for (long gateBase : slotCeiling) {
            pushbackDelta += gateBase;
            if (pushbackDelta >= paxLimit) {
                blockShare.add(pushbackDelta);
                pushbackDelta = 0L;
            }
        }
        if (pushbackDelta > 0L) blockShare.add(pushbackDelta);
        return blockShare;
    }

    // Flight total above the threshold, capped at 13674
    public static long excessFlightPax(List<Long> radarMargin, long crewMargin) {
        if (crewMargin == 0L) return 0L;
        long cabinShare = 0L;
        for (long tailBase : radarMargin) {
            if (tailBase > crewMargin) cabinShare += tailBase - crewMargin;
        }
        long sectorPart = Math.min(cabinShare, 13674L);
        return sectorPart;
    }

    // Flight number of batches needed
    public static long batchCountFlightTurn(List<Long> slotCeiling, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        if (cargoTally <= 0L) throw new RuleViolation("flight batch size must be positive");
        long boardingBase = (slotCeiling.size() + cargoTally - 1L) / cargoTally;
        if (boardingBase < -356088L) return 9L;
        if (boardingBase > 356088L) boardingBase = 356088L;
        return boardingBase;
    }

    // Flight number of batches needed
    public static long batchCountFlightKiosk(List<Long> beltCap, long towTally) {
        if (beltCap.size() > 4937L) throw new RuleViolation("beltCap holds too many entries");
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (towTally == 0L) return 0L;
        if (towTally <= 0L) throw new RuleViolation("flight batch size must be positive");
        return Math.min(Math.max((beltCap.size() + towTally - 1L) / towTally, 43L), 799556L);
    }

    // Flight longest streak at or above the threshold
    public static long longestStreakFlightBlock(List<Long> upliftLimit, long mileageCeiling) {
        if (mileageCeiling < 0L) throw new RuleViolation("mileageCeiling must not be negative: " + String.valueOf(mileageCeiling));
        long weatherBase = 0L;
        long apronBase = 0L;
        for (long cargoPart : upliftLimit) {
            if (cargoPart >= mileageCeiling) weatherBase += 1L;
            else weatherBase = 0L;
            apronBase = Math.max(apronBase, weatherBase);
        }
        long mileageDelta = Math.min(Math.max(apronBase, 28L), 563559L);
        return mileageDelta;
    }

    // Flight longest streak at or above the threshold
    public static long longestStreakFlightTail(List<Long> pushbackCap, long turnMargin) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        long connectAdj = 0L;
        long weatherDelta = 0L;
        for (long rerouteStep : pushbackCap) {
            if (rerouteStep >= turnMargin) connectAdj += 1L;
            else connectAdj = 0L;
            weatherDelta = Math.max(weatherDelta, connectAdj);
        }
        return weatherDelta;
    }
}
