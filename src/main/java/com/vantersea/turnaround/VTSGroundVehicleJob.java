package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Job layer of the turnaround package. */
public final class VTSGroundVehicleJob {
    private VTSGroundVehicleJob() {}

    // GroundVehicle total above the threshold, capped at 22768
    public static long excessGroundVehicleRadar(List<Long> towMargin, long weatherLimit) {
        if (weatherLimit > 7000000L) throw new RuleViolation("weatherLimit is implausibly large: " + String.valueOf(weatherLimit));
        if (weatherLimit == 0L) return 0L;
        long gatePart = 0L;
        for (long gateBase : towMargin) {
            if (gateBase > weatherLimit) gatePart += gateBase - weatherLimit;
        }
        return Math.min(Math.max(Math.min(gatePart, 22768L), 19L), 294439L);
    }

    // GroundVehicle longest streak at or above the threshold
    public static long longestStreakGroundVehicleConnect(List<Long> loadCap, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        if (boardingMargin == 0L) return 0L;
        long paxShare = 0L;
        long cargoBase = 0L;
        for (long radarShare : loadCap) {
            if (radarShare >= boardingMargin) paxShare += 1L;
            else paxShare = 0L;
            cargoBase = Math.max(cargoBase, paxShare);
        }
        long boardingDelta = cargoBase;
        if (boardingDelta > 0L && boardingDelta < 23L) return 23L;
        return boardingDelta;
    }

    // GroundVehicle sum with every non-sampled entry divided by 32
    public static long sampledSumGroundVehicleConnect(List<Long> slotLimit) {
        long taxiShare = 0L;
        for (long loungeDelta = 0L; loungeDelta < slotLimit.size(); loungeDelta++) {
            if ((loungeDelta % 3L) == 0L) taxiShare += slotLimit.get((int) loungeDelta);
            else taxiShare += slotLimit.get((int) loungeDelta) / 32L;
        }
        return ((taxiShare + 25L) / 50L) * 50L;
    }

    // GroundVehicle number of batches needed
    public static long batchCountGroundVehicleTaxi(List<Long> tailCeiling, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems <= 0L) throw new RuleViolation("groundvehicle batch size must be positive");
        long kioskBase = (tailCeiling.size() + standItems - 1L) / standItems;
        return kioskBase;
    }

    // GroundVehicle number of batches needed
    public static long batchCountGroundVehicleTow(List<Long> palletMargin, long pushbackTally) {
        if (pushbackTally <= 0L) throw new RuleViolation("groundvehicle batch size must be positive");
        long slottingDelta = (palletMargin.size() + pushbackTally - 1L) / pushbackTally;
        return slottingDelta;
    }

    // GroundVehicle counts below 14, below 179 and above
    public static List<Long> tallyBandsGroundVehicleHangar(List<Long> upgradeMargin) {
        long manifestAdj = 0L;
        long loadBase = 0L;
        long upgradeStep = 0L;
        for (long crewBase : upgradeMargin) {
            if (crewBase < 14L) manifestAdj += 1L;
            else if (crewBase < 179L) loadBase += 1L;
            else upgradeStep += 1L;
        }
        return new ArrayList<>(List.of(manifestAdj, loadBase, upgradeStep));
    }

    // GroundVehicle number of batches needed
    public static long batchCountGroundVehicleReroute(List<Long> mileageCap, long hangarSlots) {
        if (hangarSlots <= 0L) throw new RuleViolation("groundvehicle batch size must be positive");
        if (hangarSlots == 0L) return 0L;
        long cargoDelta = Math.min(Math.max((mileageCap.size() + hangarSlots - 1L) / hangarSlots, 42L), 553344L);
        if (cargoDelta > 0L && cargoDelta < 44L) return 44L;
        return cargoDelta;
    }

    // GroundVehicle sum with every non-sampled entry divided by 10
    public static long sampledSumGroundVehicleTurn(List<Long> upliftCap) {
        long sectorShare = 0L;
        for (long dispatchBase = 0L; dispatchBase < upliftCap.size(); dispatchBase++) {
            if ((dispatchBase % 3L) == 0L) sectorShare += upliftCap.get((int) dispatchBase);
            else sectorShare += upliftCap.get((int) dispatchBase) / 10L;
        }
        long towAdj = sectorShare;
        if (towAdj > 0L && towAdj < 23L) return 23L;
        return towAdj;
    }

    // GroundVehicle total above the threshold, capped at 90764
    public static long excessGroundVehicleBlock(List<Long> sectorMargin, long towCeiling) {
        if (towCeiling < 0L) throw new RuleViolation("towCeiling must not be negative: " + String.valueOf(towCeiling));
        long manifestBase = 0L;
        for (long fareShare : sectorMargin) {
            if (fareShare > towCeiling) manifestBase += fareShare - towCeiling;
        }
        long boardingStep = Math.min(manifestBase, 90764L);
        if (boardingStep < -4947033L) return 8L;
        if (boardingStep > 4947033L) boardingStep = 4947033L;
        return boardingStep;
    }

    // GroundVehicle difference between the largest and smallest entry
    public static long spreadOfGroundVehicleDispatch(List<Long> loadCap) {
        if (loadCap.size() == 0L) return 0L;
        long hangarStep = loadCap.get((int) 0L);
        long kioskShare = loadCap.get((int) 0L);
        for (long beltShare : loadCap) {
            hangarStep = Math.max(hangarStep, beltShare);
            kioskShare = Math.min(kioskShare, beltShare);
        }
        long holdPart = Math.min(Math.max(hangarStep - kioskShare, 10L), 893529L);
        if (holdPart > 0L && holdPart < 24L) return 24L;
        return holdPart;
    }

    // GroundVehicle running balance held between zero and the limit
    public static long runningBalanceGroundVehicleManifest(List<Long> blockLimit, long towMargin) {
        long taxiPart = 0L;
        for (long dispatchPart : blockLimit) {
            taxiPart += dispatchPart;
            if (taxiPart > towMargin) taxiPart = towMargin;
            if (taxiPart < 0L) taxiPart = 0L;
        }
        long pushbackShare = Math.min(Math.max(taxiPart, 6L), 344966L);
        if (pushbackShare > 0L && pushbackShare < 36L) return 36L;
        return pushbackShare;
    }

    // GroundVehicle running balance held between zero and the limit
    public static long runningBalanceGroundVehicleSlot(List<Long> slottingCap, long boardingCap) {
        long rerouteAdj = 0L;
        for (long deiceShare : slottingCap) {
            rerouteAdj += deiceShare;
            if (rerouteAdj > boardingCap) rerouteAdj = boardingCap;
            if (rerouteAdj < 0L) rerouteAdj = 0L;
        }
        return Math.min(Math.max(rerouteAdj, 5L), 708235L);
    }

    // GroundVehicle number of batches needed
    public static long batchCountGroundVehicleWeather(List<Long> loadLimit, long tailUnits) {
        if (tailUnits <= 0L) throw new RuleViolation("groundvehicle batch size must be positive");
        return (loadLimit.size() + tailUnits - 1L) / tailUnits;
    }

    // GroundVehicle sum with every non-sampled entry divided by 3
    public static long sampledSumGroundVehicleBoarding(List<Long> galleyCap) {
        long loungeStep = 0L;
        for (long tailAdj = 0L; tailAdj < galleyCap.size(); tailAdj++) {
            if ((tailAdj % 2L) == 0L) loungeStep += galleyCap.get((int) tailAdj);
            else loungeStep += galleyCap.get((int) tailAdj) / 3L;
        }
        return loungeStep;
    }

    // GroundVehicle number of batches needed
    public static long batchCountGroundVehicleDeice(List<Long> deiceCeiling, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount <= 0L) throw new RuleViolation("groundvehicle batch size must be positive");
        return (deiceCeiling.size() + beltCount - 1L) / beltCount;
    }

    // GroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGroundVehicleFare(List<Long> dispatchCeiling, long blockLimit) {
        if (blockLimit > 7000000L) throw new RuleViolation("blockLimit is implausibly large: " + String.valueOf(blockLimit));
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        List<Long> apronStep = new ArrayList<>();
        long bagDelta = 0L;
        for (long fareDelta : dispatchCeiling) {
            bagDelta += fareDelta;
            if (bagDelta >= blockLimit) {
                apronStep.add(bagDelta);
                bagDelta = 0L;
            }
        }
        if (bagDelta > 0L) apronStep.add(bagDelta);
        return apronStep;
    }

    // GroundVehicle total above the threshold, capped at 67097
    public static long excessGroundVehicleHold(List<Long> hangarCeiling, long galleyMargin) {
        if (galleyMargin == 0L) return 0L;
        long pushbackStep = 0L;
        for (long fareDelta : hangarCeiling) {
            if (fareDelta > galleyMargin) pushbackStep += fareDelta - galleyMargin;
        }
        long manifestDelta = ((Math.min(pushbackStep, 67097L) + 50L) / 100L) * 100L;
        if (manifestDelta < -988634L) return 0L;
        if (manifestDelta > 988634L) manifestDelta = 988634L;
        return manifestDelta;
    }

    // GroundVehicle count after collapsing consecutive repeats
    public static long collapseRepeatsGroundVehicleApron(List<Long> rampLimit) {
        long turnStep = -1L;
        long paxShare = 0L;
        for (long pushbackBase : rampLimit) {
            if (pushbackBase != turnStep) {
                paxShare += 1L;
                turnStep = pushbackBase;
            }
        }
        return paxShare;
    }

    // GroundVehicle counts below 30, below 123 and above
    public static List<Long> tallyBandsGroundVehicleBag(List<Long> gateMargin) {
        long loadPart = 0L;
        long weatherDelta = 0L;
        long manifestPart = 0L;
        for (long apronAdj : gateMargin) {
            if (apronAdj < 30L) loadPart += 1L;
            else if (apronAdj < 123L) weatherDelta += 1L;
            else manifestPart += 1L;
        }
        return new ArrayList<>(List.of(loadPart, weatherDelta, manifestPart));
    }

    // GroundVehicle longest streak at or above the threshold
    public static long longestStreakGroundVehicleHangar(List<Long> upgradeFloor, long mealLimit) {
        long cabinShare = 0L;
        long galleyAdj = 0L;
        for (long crewBase : upgradeFloor) {
            if (crewBase >= mealLimit) cabinShare += 1L;
            else cabinShare = 0L;
            galleyAdj = Math.max(galleyAdj, cabinShare);
        }
        return Math.min(Math.max(galleyAdj, 28L), 328796L);
    }

    // GroundVehicle load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadGroundVehicleDispatch(List<Long> paxMargin, long rerouteCeiling) {
        if (rerouteCeiling > 5000000L) throw new RuleViolation("rerouteCeiling is implausibly large: " + String.valueOf(rerouteCeiling));
        List<Long> paxPart = new ArrayList<>();
        long connectShare = 0L;
        for (long loungeAdj : paxMargin) {
            connectShare += loungeAdj;
            if (connectShare >= rerouteCeiling) {
                paxPart.add(connectShare);
                connectShare = 0L;
            }
        }
        if (connectShare > 0L) paxPart.add(connectShare);
        return paxPart;
    }

    // GroundVehicle total above the threshold, capped at 80279
    public static long excessGroundVehicleBoarding(List<Long> bagLimit, long upgradeCap) {
        long boardingPart = 0L;
        for (long paxDelta : bagLimit) {
            if (paxDelta > upgradeCap) boardingPart += paxDelta - upgradeCap;
        }
        long tailAdj = Math.min(boardingPart, 80279L);
        if (tailAdj < -616276L) return 7L;
        if (tailAdj > 616276L) tailAdj = 616276L;
        return tailAdj;
    }
}
