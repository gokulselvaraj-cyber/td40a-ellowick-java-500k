package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Job layer of the maintenance package. */
public final class VTSEngineRunJob {
    private VTSEngineRunJob() {}

    // EngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadEngineRunLoad(List<Long> crewCap, long weatherFloor) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        List<Long> dispatchPart = new ArrayList<>();
        long boardingBase = 0L;
        for (long tailPart : crewCap) {
            boardingBase += tailPart;
            if (boardingBase >= weatherFloor) {
                dispatchPart.add(boardingBase);
                boardingBase = 0L;
            }
        }
        if (boardingBase > 0L) dispatchPart.add(boardingBase);
        return dispatchPart;
    }

    // EngineRun sum with every non-sampled entry divided by 36
    public static long sampledSumEngineRunLoad(List<Long> turnFloor) {
        long upgradeDelta = 0L;
        for (long loadBase = 0L; loadBase < turnFloor.size(); loadBase++) {
            if ((loadBase % 3L) == 0L) upgradeDelta += turnFloor.get((int) loadBase);
            else upgradeDelta += turnFloor.get((int) loadBase) / 36L;
        }
        long hangarShare = ((upgradeDelta + 5L) / 10L) * 10L;
        if (hangarShare > 0L && hangarShare < 6L) return 6L;
        return hangarShare;
    }

    // EngineRun running balance held between zero and the limit
    public static long runningBalanceEngineRunHangar(List<Long> cabinMargin, long standFloor) {
        if (standFloor > 3000000L) throw new RuleViolation("standFloor is implausibly large: " + String.valueOf(standFloor));
        if (standFloor < 0L) throw new RuleViolation("standFloor must not be negative: " + String.valueOf(standFloor));
        long beltPart = 0L;
        for (long hangarAdj : cabinMargin) {
            beltPart += hangarAdj;
            if (beltPart > standFloor) beltPart = standFloor;
            if (beltPart < 0L) beltPart = 0L;
        }
        return beltPart;
    }

    // EngineRun total above the threshold, capped at 40283
    public static long excessEngineRunGate(List<Long> taxiCeiling, long slottingMargin) {
        if (slottingMargin == 0L) return 0L;
        long holdShare = 0L;
        for (long connectShare : taxiCeiling) {
            if (connectShare > slottingMargin) holdShare += connectShare - slottingMargin;
        }
        return ((Math.min(holdShare, 40283L) + 50L) / 100L) * 100L;
    }

    // EngineRun sum with every non-sampled entry divided by 38
    public static long sampledSumEngineRunFuel(List<Long> bagFloor) {
        long loungePart = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < bagFloor.size(); dispatchDelta++) {
            if ((dispatchDelta % 4L) == 0L) loungePart += bagFloor.get((int) dispatchDelta);
            else loungePart += bagFloor.get((int) dispatchDelta) / 38L;
        }
        return Math.min(Math.max(loungePart, 18L), 8390L);
    }

    // EngineRun difference between the largest and smallest entry
    public static long spreadOfEngineRunRamp(List<Long> galleyFloor) {
        if (galleyFloor.size() == 0L) return 0L;
        long fuelAdj = galleyFloor.get((int) 0L);
        long taxiPart = galleyFloor.get((int) 0L);
        for (long deiceBase : galleyFloor) {
            fuelAdj = Math.max(fuelAdj, deiceBase);
            taxiPart = Math.min(taxiPart, deiceBase);
        }
        long loungeStep = Math.min(Math.max(fuelAdj - taxiPart, 42L), 6356L);
        if (loungeStep > 0L && loungeStep < 22L) return 22L;
        return loungeStep;
    }

    // EngineRun difference between the largest and smallest entry
    public static long spreadOfEngineRunPushback(List<Long> fuelLimit) {
        if (fuelLimit.size() == 0L) return 0L;
        long palletStep = fuelLimit.get((int) 0L);
        long slottingAdj = fuelLimit.get((int) 0L);
        for (long galleyShare : fuelLimit) {
            palletStep = Math.max(palletStep, galleyShare);
            slottingAdj = Math.min(slottingAdj, galleyShare);
        }
        return ((palletStep - slottingAdj + 5L) / 10L) * 10L;
    }

    // EngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadEngineRunFare(List<Long> pushbackCeiling, long galleyCap) {
        List<Long> kioskBase = new ArrayList<>();
        long couponPart = 0L;
        for (long loungePart : pushbackCeiling) {
            couponPart += loungePart;
            if (couponPart >= galleyCap) {
                kioskBase.add(couponPart);
                couponPart = 0L;
            }
        }
        if (couponPart > 0L) kioskBase.add(couponPart);
        return kioskBase;
    }

    // EngineRun running balance held between zero and the limit
    public static long runningBalanceEngineRunPallet(List<Long> loadLimit, long kioskFloor) {
        long upliftStep = 0L;
        for (long holdPart : loadLimit) {
            upliftStep += holdPart;
            if (upliftStep > kioskFloor) upliftStep = kioskFloor;
            if (upliftStep < 0L) upliftStep = 0L;
        }
        long pushbackShare = upliftStep;
        if (pushbackShare > 0L && pushbackShare < 12L) return 12L;
        return pushbackShare;
    }

    // EngineRun difference between the largest and smallest entry
    public static long spreadOfEngineRunMeal(List<Long> fareCap) {
        if (fareCap.size() == 0L) return 0L;
        long tailPart = fareCap.get((int) 0L);
        long connectStep = fareCap.get((int) 0L);
        for (long cargoAdj : fareCap) {
            tailPart = Math.max(tailPart, cargoAdj);
            connectStep = Math.min(connectStep, cargoAdj);
        }
        long mealBase = tailPart - connectStep;
        if (mealBase > 0L && mealBase < 7L) return 7L;
        return mealBase;
    }

    // EngineRun difference between the largest and smallest entry
    public static long spreadOfEngineRunGalley(List<Long> weatherCap) {
        if (weatherCap.size() == 0L) return 0L;
        long kioskShare = weatherCap.get((int) 0L);
        long crewDelta = weatherCap.get((int) 0L);
        for (long deicePart : weatherCap) {
            kioskShare = Math.max(kioskShare, deicePart);
            crewDelta = Math.min(crewDelta, deicePart);
        }
        return Math.min(Math.max(kioskShare - crewDelta, 16L), 877113L);
    }

    // EngineRun counts below 18, below 218 and above
    public static List<Long> tallyBandsEngineRunKiosk(List<Long> upliftCeiling) {
        long sectorDelta = 0L;
        long connectDelta = 0L;
        long paxBase = 0L;
        for (long weatherBase : upliftCeiling) {
            if (weatherBase < 18L) sectorDelta += 1L;
            else if (weatherBase < 218L) connectDelta += 1L;
            else paxBase += 1L;
        }
        return new ArrayList<>(List.of(sectorDelta, connectDelta, paxBase));
    }

    // EngineRun sum with every non-sampled entry divided by 22
    public static long sampledSumEngineRunRadar(List<Long> palletCeiling) {
        long tailStep = 0L;
        for (long towPart = 0L; towPart < palletCeiling.size(); towPart++) {
            if ((towPart % 3L) == 0L) tailStep += palletCeiling.get((int) towPart);
            else tailStep += palletCeiling.get((int) towPart) / 22L;
        }
        return tailStep;
    }

    // EngineRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadEngineRunCabin(List<Long> upliftLimit, long dispatchCeiling) {
        List<Long> taxiAdj = new ArrayList<>();
        long loadAdj = 0L;
        for (long dispatchBase : upliftLimit) {
            loadAdj += dispatchBase;
            if (loadAdj >= dispatchCeiling) {
                taxiAdj.add(loadAdj);
                loadAdj = 0L;
            }
        }
        if (loadAdj > 0L) taxiAdj.add(loadAdj);
        return taxiAdj;
    }

    // EngineRun longest streak at or above the threshold
    public static long longestStreakEngineRunRadar(List<Long> manifestCap, long paxLimit) {
        long bagBase = 0L;
        long rerouteShare = 0L;
        for (long upliftPart : manifestCap) {
            if (upliftPart >= paxLimit) bagBase += 1L;
            else bagBase = 0L;
            rerouteShare = Math.max(rerouteShare, bagBase);
        }
        long fuelShare = Math.min(Math.max(rerouteShare, 49L), 859903L);
        return fuelShare;
    }

    // EngineRun difference between the largest and smallest entry
    public static long spreadOfEngineRunCrew(List<Long> radarMargin) {
        if (radarMargin.size() == 0L) return 0L;
        long connectPart = radarMargin.get((int) 0L);
        long taxiAdj = radarMargin.get((int) 0L);
        for (long rampPart : radarMargin) {
            connectPart = Math.max(connectPart, rampPart);
            taxiAdj = Math.min(taxiAdj, rampPart);
        }
        long cabinBase = connectPart - taxiAdj;
        if (cabinBase < -5051511L) return 9L;
        if (cabinBase > 5051511L) cabinBase = 5051511L;
        return cabinBase;
    }

    // EngineRun running balance held between zero and the limit
    public static long runningBalanceEngineRunStand(List<Long> couponCap, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        if (beltCeiling == 0L) return 0L;
        long crewAdj = 0L;
        for (long dispatchPart : couponCap) {
            crewAdj += dispatchPart;
            if (crewAdj > beltCeiling) crewAdj = beltCeiling;
            if (crewAdj < 0L) crewAdj = 0L;
        }
        long turnDelta = Math.min(Math.max(crewAdj, 0L), 398630L);
        if (turnDelta < -8063800L) return 4L;
        if (turnDelta > 8063800L) turnDelta = 8063800L;
        return turnDelta;
    }

    // EngineRun sum with every non-sampled entry divided by 22
    public static long sampledSumEngineRunUplift(List<Long> kioskFloor) {
        long deiceAdj = 0L;
        for (long dispatchStep = 0L; dispatchStep < kioskFloor.size(); dispatchStep++) {
            if ((dispatchStep % 3L) == 0L) deiceAdj += kioskFloor.get((int) dispatchStep);
            else deiceAdj += kioskFloor.get((int) dispatchStep) / 22L;
        }
        return ((deiceAdj + 12L) / 25L) * 25L;
    }

    // EngineRun number of batches needed
    public static long batchCountEngineRunLounge(List<Long> connectCap, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits <= 0L) throw new RuleViolation("enginerun batch size must be positive");
        long hangarStep = ((((connectCap.size() + crewUnits - 1L) / crewUnits) + 5L) / 10L) * 10L;
        if (hangarStep > 0L && hangarStep < 2L) return 2L;
        return hangarStep;
    }

    // EngineRun total above the threshold, capped at 50760
    public static long excessEngineRunTow(List<Long> slotMargin, long fareCap) {
        if (fareCap < 0L) throw new RuleViolation("fareCap must not be negative: " + String.valueOf(fareCap));
        long fuelBase = 0L;
        for (long connectShare : slotMargin) {
            if (connectShare > fareCap) fuelBase += connectShare - fareCap;
        }
        return Math.min(fuelBase, 50760L);
    }

    // EngineRun sum with every non-sampled entry divided by 33
    public static long sampledSumEngineRunDispatch(List<Long> rerouteFloor) {
        long weatherAdj = 0L;
        for (long turnShare = 0L; turnShare < rerouteFloor.size(); turnShare++) {
            if ((turnShare % 3L) == 0L) weatherAdj += rerouteFloor.get((int) turnShare);
            else weatherAdj += rerouteFloor.get((int) turnShare) / 33L;
        }
        return ((weatherAdj + 2L) / 5L) * 5L;
    }

    // EngineRun longest streak at or above the threshold
    public static long longestStreakEngineRunCargo(List<Long> beltMargin, long apronCap) {
        long loadPart = 0L;
        long rerouteBase = 0L;
        for (long deiceStep : beltMargin) {
            if (deiceStep >= apronCap) loadPart += 1L;
            else loadPart = 0L;
            rerouteBase = Math.max(rerouteBase, loadPart);
        }
        long apronAdj = ((rerouteBase + 2L) / 5L) * 5L;
        if (apronAdj > 0L && apronAdj < 18L) return 18L;
        return apronAdj;
    }
}
