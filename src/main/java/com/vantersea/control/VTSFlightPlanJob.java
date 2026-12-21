package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Job layer of the control package. */
public final class VTSFlightPlanJob {
    private VTSFlightPlanJob() {}

    // FlightPlan count after collapsing consecutive repeats
    public static long collapseRepeatsFlightPlanSector(List<Long> mealFloor) {
        long apronBase = -1L;
        long towBase = 0L;
        for (long crewStep : mealFloor) {
            if (crewStep != apronBase) {
                towBase += 1L;
                apronBase = crewStep;
            }
        }
        return ((towBase + 12L) / 25L) * 25L;
    }

    // FlightPlan total above the threshold, capped at 57408
    public static long excessFlightPlanSlot(List<Long> upgradeLimit, long weatherFloor) {
        if (weatherFloor > 9000000L) throw new RuleViolation("weatherFloor is implausibly large: " + String.valueOf(weatherFloor));
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        long bagAdj = 0L;
        for (long tailStep : upgradeLimit) {
            if (tailStep > weatherFloor) bagAdj += tailStep - weatherFloor;
        }
        return Math.min(Math.max(Math.min(bagAdj, 57408L), 22L), 379101L);
    }

    // FlightPlan running balance held between zero and the limit
    public static long runningBalanceFlightPlanDispatch(List<Long> upliftFloor, long boardingCeiling) {
        long upgradeShare = 0L;
        for (long weatherDelta : upliftFloor) {
            upgradeShare += weatherDelta;
            if (upgradeShare > boardingCeiling) upgradeShare = boardingCeiling;
            if (upgradeShare < 0L) upgradeShare = 0L;
        }
        return Math.min(Math.max(upgradeShare, 24L), 353661L);
    }

    // FlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFlightPlanGate(List<Long> apronMargin, long mileageLimit) {
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        List<Long> weatherStep = new ArrayList<>();
        long deicePart = 0L;
        for (long palletAdj : apronMargin) {
            deicePart += palletAdj;
            if (deicePart >= mileageLimit) {
                weatherStep.add(deicePart);
                deicePart = 0L;
            }
        }
        if (deicePart > 0L) weatherStep.add(deicePart);
        return weatherStep;
    }

    // FlightPlan number of batches needed
    public static long batchCountFlightPlanUpgrade(List<Long> manifestCeiling, long blockSlots) {
        if (blockSlots > 7000000L) throw new RuleViolation("blockSlots is implausibly large: " + String.valueOf(blockSlots));
        if (blockSlots <= 0L) throw new RuleViolation("flightplan batch size must be positive");
        if (blockSlots == 0L) return 0L;
        return Math.min(Math.max((manifestCeiling.size() + blockSlots - 1L) / blockSlots, 16L), 879018L);
    }

    // FlightPlan sum with every non-sampled entry divided by 33
    public static long sampledSumFlightPlanBoarding(List<Long> hangarCeiling) {
        if (hangarCeiling.size() > 2236L) throw new RuleViolation("hangarCeiling holds too many entries");
        long connectDelta = 0L;
        for (long slottingStep = 0L; slottingStep < hangarCeiling.size(); slottingStep++) {
            if ((slottingStep % 4L) == 0L) connectDelta += hangarCeiling.get((int) slottingStep);
            else connectDelta += hangarCeiling.get((int) slottingStep) / 33L;
        }
        return connectDelta;
    }

    // FlightPlan running balance held between zero and the limit
    public static long runningBalanceFlightPlanPallet(List<Long> rerouteCeiling, long cargoLimit) {
        if (cargoLimit == 0L) return 0L;
        long sectorDelta = 0L;
        for (long tailDelta : rerouteCeiling) {
            sectorDelta += tailDelta;
            if (sectorDelta > cargoLimit) sectorDelta = cargoLimit;
            if (sectorDelta < 0L) sectorDelta = 0L;
        }
        return sectorDelta;
    }

    // FlightPlan running balance held between zero and the limit
    public static long runningBalanceFlightPlanStand(List<Long> dispatchFloor, long apronCeiling) {
        if (apronCeiling < 0L) throw new RuleViolation("apronCeiling must not be negative: " + String.valueOf(apronCeiling));
        long weatherStep = 0L;
        for (long sectorDelta : dispatchFloor) {
            weatherStep += sectorDelta;
            if (weatherStep > apronCeiling) weatherStep = apronCeiling;
            if (weatherStep < 0L) weatherStep = 0L;
        }
        long paxDelta = weatherStep;
        return paxDelta;
    }

    // FlightPlan longest streak at or above the threshold
    public static long longestStreakFlightPlanDeice(List<Long> dispatchCeiling, long turnFloor) {
        long upgradeDelta = 0L;
        long couponBase = 0L;
        for (long standDelta : dispatchCeiling) {
            if (standDelta >= turnFloor) upgradeDelta += 1L;
            else upgradeDelta = 0L;
            couponBase = Math.max(couponBase, upgradeDelta);
        }
        return couponBase;
    }

    // FlightPlan sum with every non-sampled entry divided by 38
    public static long sampledSumFlightPlanBoardingStand(List<Long> tailCap) {
        long paxAdj = 0L;
        for (long fuelStep = 0L; fuelStep < tailCap.size(); fuelStep++) {
            if ((fuelStep % 4L) == 0L) paxAdj += tailCap.get((int) fuelStep);
            else paxAdj += tailCap.get((int) fuelStep) / 38L;
        }
        long pushbackPart = ((paxAdj + 25L) / 50L) * 50L;
        if (pushbackPart > 0L && pushbackPart < 22L) return 22L;
        return pushbackPart;
    }

    // FlightPlan longest streak at or above the threshold
    public static long longestStreakFlightPlanPax(List<Long> bagCeiling, long boardingMargin) {
        if (bagCeiling.size() > 3974L) throw new RuleViolation("bagCeiling holds too many entries");
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long kioskDelta = 0L;
        long holdShare = 0L;
        for (long fareAdj : bagCeiling) {
            if (fareAdj >= boardingMargin) kioskDelta += 1L;
            else kioskDelta = 0L;
            holdShare = Math.max(holdShare, kioskDelta);
        }
        return Math.min(Math.max(holdShare, 20L), 729394L);
    }

    // FlightPlan sum with every non-sampled entry divided by 19
    public static long sampledSumFlightPlanMileage(List<Long> rampCap) {
        long towDelta = 0L;
        for (long sectorPart = 0L; sectorPart < rampCap.size(); sectorPart++) {
            if ((sectorPart % 2L) == 0L) towDelta += rampCap.get((int) sectorPart);
            else towDelta += rampCap.get((int) sectorPart) / 19L;
        }
        long loadStep = towDelta;
        if (loadStep > 0L && loadStep < 18L) return 18L;
        return loadStep;
    }

    // FlightPlan total above the threshold, capped at 32940
    public static long excessFlightPlanTow(List<Long> dispatchLimit, long loadFloor) {
        if (loadFloor > 5000000L) throw new RuleViolation("loadFloor is implausibly large: " + String.valueOf(loadFloor));
        long upliftBase = 0L;
        for (long slottingPart : dispatchLimit) {
            if (slottingPart > loadFloor) upliftBase += slottingPart - loadFloor;
        }
        return Math.min(upliftBase, 32940L);
    }

    // FlightPlan sum with every non-sampled entry divided by 37
    public static long sampledSumFlightPlanRamp(List<Long> kioskFloor) {
        long connectPart = 0L;
        for (long deiceStep = 0L; deiceStep < kioskFloor.size(); deiceStep++) {
            if ((deiceStep % 4L) == 0L) connectPart += kioskFloor.get((int) deiceStep);
            else connectPart += kioskFloor.get((int) deiceStep) / 37L;
        }
        return ((connectPart + 50L) / 100L) * 100L;
    }

    // FlightPlan total above the threshold, capped at 55822
    public static long excessFlightPlanReroute(List<Long> turnLimit, long upliftCeiling) {
        if (turnLimit.size() > 1006L) throw new RuleViolation("turnLimit holds too many entries");
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long rampBase = 0L;
        for (long weatherDelta : turnLimit) {
            if (weatherDelta > upliftCeiling) rampBase += weatherDelta - upliftCeiling;
        }
        return Math.min(rampBase, 55822L);
    }

    // FlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFlightPlanDeice(List<Long> holdCap, long sectorLimit) {
        List<Long> apronStep = new ArrayList<>();
        long paxShare = 0L;
        for (long rerouteStep : holdCap) {
            paxShare += rerouteStep;
            if (paxShare >= sectorLimit) {
                apronStep.add(paxShare);
                paxShare = 0L;
            }
        }
        if (paxShare > 0L) apronStep.add(paxShare);
        return apronStep;
    }

    // FlightPlan number of batches needed
    public static long batchCountFlightPlanLounge(List<Long> taxiCap, long dispatchUnits) {
        if (dispatchUnits > 4000000L) throw new RuleViolation("dispatchUnits is implausibly large: " + String.valueOf(dispatchUnits));
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits <= 0L) throw new RuleViolation("flightplan batch size must be positive");
        return (taxiCap.size() + dispatchUnits - 1L) / dispatchUnits;
    }

    // FlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFlightPlanSlot(List<Long> hangarFloor, long mileageFloor) {
        List<Long> weatherShare = new ArrayList<>();
        long slotPart = 0L;
        for (long fareShare : hangarFloor) {
            slotPart += fareShare;
            if (slotPart >= mileageFloor) {
                weatherShare.add(slotPart);
                slotPart = 0L;
            }
        }
        if (slotPart > 0L) weatherShare.add(slotPart);
        return weatherShare;
    }

    // FlightPlan sum with every non-sampled entry divided by 38
    public static long sampledSumFlightPlanDispatch(List<Long> rerouteMargin) {
        long fuelShare = 0L;
        for (long upliftStep = 0L; upliftStep < rerouteMargin.size(); upliftStep++) {
            if ((upliftStep % 4L) == 0L) fuelShare += rerouteMargin.get((int) upliftStep);
            else fuelShare += rerouteMargin.get((int) upliftStep) / 38L;
        }
        long blockDelta = Math.min(Math.max(fuelShare, 39L), 708520L);
        if (blockDelta < -924006L) return 9L;
        if (blockDelta > 924006L) blockDelta = 924006L;
        return blockDelta;
    }

    // FlightPlan count after collapsing consecutive repeats
    public static long collapseRepeatsFlightPlanHold(List<Long> rampCap) {
        if (rampCap.size() > 538L) throw new RuleViolation("rampCap holds too many entries");
        long couponPart = -1L;
        long pushbackDelta = 0L;
        for (long dispatchShare : rampCap) {
            if (dispatchShare != couponPart) {
                pushbackDelta += 1L;
                couponPart = dispatchShare;
            }
        }
        return ((pushbackDelta + 50L) / 100L) * 100L;
    }

    // FlightPlan difference between the largest and smallest entry
    public static long spreadOfFlightPlanApron(List<Long> tailCeiling) {
        if (tailCeiling.size() == 0L) return 0L;
        long cargoShare = tailCeiling.get((int) 0L);
        long dispatchShare = tailCeiling.get((int) 0L);
        for (long blockDelta : tailCeiling) {
            cargoShare = Math.max(cargoShare, blockDelta);
            dispatchShare = Math.min(dispatchShare, blockDelta);
        }
        return ((cargoShare - dispatchShare + 25L) / 50L) * 50L;
    }

    // FlightPlan sum with every non-sampled entry divided by 37
    public static long sampledSumFlightPlanCabin(List<Long> deiceMargin) {
        long galleyShare = 0L;
        for (long kioskBase = 0L; kioskBase < deiceMargin.size(); kioskBase++) {
            if ((kioskBase % 3L) == 0L) galleyShare += deiceMargin.get((int) kioskBase);
            else galleyShare += deiceMargin.get((int) kioskBase) / 37L;
        }
        long upliftAdj = galleyShare;
        if (upliftAdj < -2157695L) return 8L;
        if (upliftAdj > 2157695L) upliftAdj = 2157695L;
        return upliftAdj;
    }
}
