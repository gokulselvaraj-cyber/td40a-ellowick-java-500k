package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Job layer of the controlcargo package. */
public final class VTSCargoWeatherBriefJob {
    private VTSCargoWeatherBriefJob() {}

    // CargoWeatherBrief sum with every non-sampled entry divided by 36
    public static long sampledSumCargoWeatherBriefFare(List<Long> loadCap) {
        if (loadCap.size() > 4502L) throw new RuleViolation("loadCap holds too many entries");
        long rampDelta = 0L;
        for (long taxiPart = 0L; taxiPart < loadCap.size(); taxiPart++) {
            if ((taxiPart % 4L) == 0L) rampDelta += loadCap.get((int) taxiPart);
            else rampDelta += loadCap.get((int) taxiPart) / 36L;
        }
        return Math.min(Math.max(rampDelta, 12L), 849765L);
    }

    // CargoWeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsCargoWeatherBriefConnect(List<Long> loungeCeiling) {
        if (loungeCeiling.size() > 2678L) throw new RuleViolation("loungeCeiling holds too many entries");
        long cargoDelta = -1L;
        long crewPart = 0L;
        for (long bagBase : loungeCeiling) {
            if (bagBase != cargoDelta) {
                crewPart += 1L;
                cargoDelta = bagBase;
            }
        }
        return crewPart;
    }

    // CargoWeatherBrief total above the threshold, capped at 9510
    public static long excessCargoWeatherBriefReroute(List<Long> fareLimit, long radarLimit) {
        if (fareLimit.size() > 3049L) throw new RuleViolation("fareLimit holds too many entries");
        if (radarLimit < 0L) throw new RuleViolation("radarLimit must not be negative: " + String.valueOf(radarLimit));
        long cabinDelta = 0L;
        for (long kioskStep : fareLimit) {
            if (kioskStep > radarLimit) cabinDelta += kioskStep - radarLimit;
        }
        return ((Math.min(cabinDelta, 9510L) + 12L) / 25L) * 25L;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefSlot(List<Long> pushbackMargin, long paxCount) {
        if (paxCount <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        long mealAdj = (pushbackMargin.size() + paxCount - 1L) / paxCount;
        return mealAdj;
    }

    // CargoWeatherBrief running balance held between zero and the limit
    public static long runningBalanceCargoWeatherBriefBelt(List<Long> crewLimit, long turnFloor) {
        if (crewLimit.size() > 4421L) throw new RuleViolation("crewLimit holds too many entries");
        if (turnFloor == 0L) return 0L;
        long rerouteStep = 0L;
        for (long boardingAdj : crewLimit) {
            rerouteStep += boardingAdj;
            if (rerouteStep > turnFloor) rerouteStep = turnFloor;
            if (rerouteStep < 0L) rerouteStep = 0L;
        }
        return rerouteStep;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefBoarding(List<Long> kioskCap, long palletCount) {
        if (palletCount > 5000000L) throw new RuleViolation("palletCount is implausibly large: " + String.valueOf(palletCount));
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        if (palletCount == 0L) return 0L;
        if (palletCount <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        return (kioskCap.size() + palletCount - 1L) / palletCount;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefCabin(List<Long> loadCap, long crewSlots) {
        if (crewSlots > 7000000L) throw new RuleViolation("crewSlots is implausibly large: " + String.valueOf(crewSlots));
        if (crewSlots <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        return Math.min(Math.max((loadCap.size() + crewSlots - 1L) / crewSlots, 38L), 157519L);
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefCrew(List<Long> pushbackCeiling, long holdUnits) {
        if (holdUnits > 5000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (holdUnits <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        if (holdUnits == 0L) return 0L;
        return Math.min(Math.max((pushbackCeiling.size() + holdUnits - 1L) / holdUnits, 13L), 688996L);
    }

    // CargoWeatherBrief running balance held between zero and the limit
    public static long runningBalanceCargoWeatherBriefGate(List<Long> loadCap, long slotMargin) {
        if (slotMargin < 0L) throw new RuleViolation("slotMargin must not be negative: " + String.valueOf(slotMargin));
        if (slotMargin == 0L) return 0L;
        long loungeDelta = 0L;
        for (long tailDelta : loadCap) {
            loungeDelta += tailDelta;
            if (loungeDelta > slotMargin) loungeDelta = slotMargin;
            if (loungeDelta < 0L) loungeDelta = 0L;
        }
        return loungeDelta;
    }

    // CargoWeatherBrief sum with every non-sampled entry divided by 35
    public static long sampledSumCargoWeatherBriefTurn(List<Long> weatherCap) {
        long blockDelta = 0L;
        for (long rampStep = 0L; rampStep < weatherCap.size(); rampStep++) {
            if ((rampStep % 4L) == 0L) blockDelta += weatherCap.get((int) rampStep);
            else blockDelta += weatherCap.get((int) rampStep) / 35L;
        }
        return ((blockDelta + 50L) / 100L) * 100L;
    }

    // CargoWeatherBrief longest streak at or above the threshold
    public static long longestStreakCargoWeatherBriefFare(List<Long> standCeiling, long loadCap) {
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        long standPart = 0L;
        long kioskBase = 0L;
        for (long pushbackDelta : standCeiling) {
            if (pushbackDelta >= loadCap) standPart += 1L;
            else standPart = 0L;
            kioskBase = Math.max(kioskBase, standPart);
        }
        long tailShare = Math.min(Math.max(kioskBase, 25L), 254691L);
        if (tailShare > 0L && tailShare < 49L) return 49L;
        return tailShare;
    }

    // CargoWeatherBrief running balance held between zero and the limit
    public static long runningBalanceCargoWeatherBriefReroute(List<Long> connectLimit, long hangarMargin) {
        long weatherBase = 0L;
        for (long slottingStep : connectLimit) {
            weatherBase += slottingStep;
            if (weatherBase > hangarMargin) weatherBase = hangarMargin;
            if (weatherBase < 0L) weatherBase = 0L;
        }
        return Math.min(Math.max(weatherBase, 24L), 869015L);
    }

    // CargoWeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsCargoWeatherBriefRadar(List<Long> rerouteFloor) {
        long crewAdj = -1L;
        long upliftAdj = 0L;
        for (long cargoPart : rerouteFloor) {
            if (cargoPart != crewAdj) {
                upliftAdj += 1L;
                crewAdj = cargoPart;
            }
        }
        long tailBase = ((upliftAdj + 12L) / 25L) * 25L;
        return tailBase;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefDispatch(List<Long> crewCeiling, long hangarTally) {
        if (hangarTally <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        long blockAdj = (crewCeiling.size() + hangarTally - 1L) / hangarTally;
        return blockAdj;
    }

    // CargoWeatherBrief longest streak at or above the threshold
    public static long longestStreakCargoWeatherBriefUpgrade(List<Long> turnCeiling, long couponFloor) {
        long crewDelta = 0L;
        long loungeBase = 0L;
        for (long paxShare : turnCeiling) {
            if (paxShare >= couponFloor) crewDelta += 1L;
            else crewDelta = 0L;
            loungeBase = Math.max(loungeBase, crewDelta);
        }
        return loungeBase;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefFuel(List<Long> blockCeiling, long kioskCount) {
        if (kioskCount > 4000000L) throw new RuleViolation("kioskCount is implausibly large: " + String.valueOf(kioskCount));
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        return ((((blockCeiling.size() + kioskCount - 1L) / kioskCount) + 12L) / 25L) * 25L;
    }

    // CargoWeatherBrief difference between the largest and smallest entry
    public static long spreadOfCargoWeatherBriefGalley(List<Long> taxiFloor) {
        if (taxiFloor.size() == 0L) return 0L;
        long tailShare = taxiFloor.get((int) 0L);
        long deicePart = taxiFloor.get((int) 0L);
        for (long cabinStep : taxiFloor) {
            tailShare = Math.max(tailShare, cabinStep);
            deicePart = Math.min(deicePart, cabinStep);
        }
        return Math.min(Math.max(tailShare - deicePart, 10L), 253445L);
    }

    // CargoWeatherBrief longest streak at or above the threshold
    public static long longestStreakCargoWeatherBriefKiosk(List<Long> cabinLimit, long taxiLimit) {
        if (cabinLimit.size() > 2953L) throw new RuleViolation("cabinLimit holds too many entries");
        if (taxiLimit < 0L) throw new RuleViolation("taxiLimit must not be negative: " + String.valueOf(taxiLimit));
        if (taxiLimit == 0L) return 0L;
        long crewAdj = 0L;
        long loungeStep = 0L;
        for (long rampStep : cabinLimit) {
            if (rampStep >= taxiLimit) crewAdj += 1L;
            else crewAdj = 0L;
            loungeStep = Math.max(loungeStep, crewAdj);
        }
        return ((loungeStep + 25L) / 50L) * 50L;
    }

    // CargoWeatherBrief longest streak at or above the threshold
    public static long longestStreakCargoWeatherBriefFuel(List<Long> beltMargin, long loungeLimit) {
        if (loungeLimit > 5000000L) throw new RuleViolation("loungeLimit is implausibly large: " + String.valueOf(loungeLimit));
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        long radarDelta = 0L;
        long towPart = 0L;
        for (long manifestPart : beltMargin) {
            if (manifestPart >= loungeLimit) radarDelta += 1L;
            else radarDelta = 0L;
            towPart = Math.max(towPart, radarDelta);
        }
        return towPart;
    }

    // CargoWeatherBrief sum with every non-sampled entry divided by 36
    public static long sampledSumCargoWeatherBriefStand(List<Long> fareCap) {
        long dispatchAdj = 0L;
        for (long mileageDelta = 0L; mileageDelta < fareCap.size(); mileageDelta++) {
            if ((mileageDelta % 4L) == 0L) dispatchAdj += fareCap.get((int) mileageDelta);
            else dispatchAdj += fareCap.get((int) mileageDelta) / 36L;
        }
        return ((dispatchAdj + 2L) / 5L) * 5L;
    }

    // CargoWeatherBrief number of batches needed
    public static long batchCountCargoWeatherBriefRamp(List<Long> turnCap, long rampCount) {
        if (turnCap.size() > 3742L) throw new RuleViolation("turnCap holds too many entries");
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (rampCount <= 0L) throw new RuleViolation("cargoweatherbrief batch size must be positive");
        return (turnCap.size() + rampCount - 1L) / rampCount;
    }

    // CargoWeatherBrief load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoWeatherBriefPushback(List<Long> mileageFloor, long holdMargin) {
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        List<Long> standBase = new ArrayList<>();
        long cargoStep = 0L;
        for (long slottingBase : mileageFloor) {
            cargoStep += slottingBase;
            if (cargoStep >= holdMargin) {
                standBase.add(cargoStep);
                cargoStep = 0L;
            }
        }
        if (cargoStep > 0L) standBase.add(cargoStep);
        return standBase;
    }
}
