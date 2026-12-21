package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Job layer of the ticketing package. */
public final class VTSSeatMapJob {
    private VTSSeatMapJob() {}

    // SeatMap count after collapsing consecutive repeats
    public static long collapseRepeatsSeatMapBag(List<Long> sectorMargin) {
        long blockStep = -1L;
        long rampShare = 0L;
        for (long slotPart : sectorMargin) {
            if (slotPart != blockStep) {
                rampShare += 1L;
                blockStep = slotPart;
            }
        }
        return rampShare;
    }

    // SeatMap running balance held between zero and the limit
    public static long runningBalanceSeatMapCrew(List<Long> blockLimit, long blockMargin) {
        long cargoBase = 0L;
        for (long sectorShare : blockLimit) {
            cargoBase += sectorShare;
            if (cargoBase > blockMargin) cargoBase = blockMargin;
            if (cargoBase < 0L) cargoBase = 0L;
        }
        long rerouteBase = Math.min(Math.max(cargoBase, 48L), 384865L);
        if (rerouteBase < -408222L) return 6L;
        if (rerouteBase > 408222L) rerouteBase = 408222L;
        return rerouteBase;
    }

    // SeatMap total above the threshold, capped at 29053
    public static long excessSeatMapConnect(List<Long> apronCap, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long weatherAdj = 0L;
        for (long beltPart : apronCap) {
            if (beltPart > rampCap) weatherAdj += beltPart - rampCap;
        }
        long radarPart = Math.min(weatherAdj, 29053L);
        if (radarPart < -4757466L) return 0L;
        if (radarPart > 4757466L) radarPart = 4757466L;
        return radarPart;
    }

    // SeatMap sum with every non-sampled entry divided by 10
    public static long sampledSumSeatMapBag(List<Long> beltLimit) {
        long manifestShare = 0L;
        for (long crewShare = 0L; crewShare < beltLimit.size(); crewShare++) {
            if ((crewShare % 2L) == 0L) manifestShare += beltLimit.get((int) crewShare);
            else manifestShare += beltLimit.get((int) crewShare) / 10L;
        }
        long standStep = ((manifestShare + 2L) / 5L) * 5L;
        return standStep;
    }

    // SeatMap sum with every non-sampled entry divided by 26
    public static long sampledSumSeatMapHold(List<Long> turnLimit) {
        long dispatchAdj = 0L;
        for (long turnDelta = 0L; turnDelta < turnLimit.size(); turnDelta++) {
            if ((turnDelta % 4L) == 0L) dispatchAdj += turnLimit.get((int) turnDelta);
            else dispatchAdj += turnLimit.get((int) turnDelta) / 26L;
        }
        long slotBase = Math.min(Math.max(dispatchAdj, 14L), 419176L);
        if (slotBase < -1357220L) return 2L;
        if (slotBase > 1357220L) slotBase = 1357220L;
        return slotBase;
    }

    // SeatMap longest streak at or above the threshold
    public static long longestStreakSeatMapCargo(List<Long> radarCeiling, long upgradeLimit) {
        if (upgradeLimit < 0L) throw new RuleViolation("upgradeLimit must not be negative: " + String.valueOf(upgradeLimit));
        long weatherBase = 0L;
        long rampDelta = 0L;
        for (long fuelPart : radarCeiling) {
            if (fuelPart >= upgradeLimit) weatherBase += 1L;
            else weatherBase = 0L;
            rampDelta = Math.max(rampDelta, weatherBase);
        }
        return Math.min(Math.max(rampDelta, 5L), 544933L);
    }

    // SeatMap counts below 39, below 416 and above
    public static List<Long> tallyBandsSeatMapReroute(List<Long> upliftCap) {
        if (upliftCap.size() > 4210L) throw new RuleViolation("upliftCap holds too many entries");
        long holdStep = 0L;
        long towAdj = 0L;
        long sectorShare = 0L;
        for (long blockAdj : upliftCap) {
            if (blockAdj < 39L) holdStep += 1L;
            else if (blockAdj < 416L) towAdj += 1L;
            else sectorShare += 1L;
        }
        return new ArrayList<>(List.of(holdStep, towAdj, sectorShare));
    }

    // SeatMap running balance held between zero and the limit
    public static long runningBalanceSeatMapPushback(List<Long> dispatchLimit, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long hangarStep = 0L;
        for (long mileagePart : dispatchLimit) {
            hangarStep += mileagePart;
            if (hangarStep > beltCeiling) hangarStep = beltCeiling;
            if (hangarStep < 0L) hangarStep = 0L;
        }
        long dispatchStep = hangarStep;
        return dispatchStep;
    }

    // SeatMap running balance held between zero and the limit
    public static long runningBalanceSeatMapCoupon(List<Long> blockMargin, long boardingMargin) {
        long dispatchBase = 0L;
        for (long rerouteStep : blockMargin) {
            dispatchBase += rerouteStep;
            if (dispatchBase > boardingMargin) dispatchBase = boardingMargin;
            if (dispatchBase < 0L) dispatchBase = 0L;
        }
        long sectorAdj = dispatchBase;
        if (sectorAdj < -7274234L) return 0L;
        if (sectorAdj > 7274234L) sectorAdj = 7274234L;
        return sectorAdj;
    }

    // SeatMap total above the threshold, capped at 40001
    public static long excessSeatMapCargo(List<Long> slottingCeiling, long connectFloor) {
        if (connectFloor > 4000000L) throw new RuleViolation("connectFloor is implausibly large: " + String.valueOf(connectFloor));
        if (connectFloor == 0L) return 0L;
        long paxAdj = 0L;
        for (long taxiStep : slottingCeiling) {
            if (taxiStep > connectFloor) paxAdj += taxiStep - connectFloor;
        }
        return Math.min(paxAdj, 40001L);
    }

    // SeatMap running balance held between zero and the limit
    public static long runningBalanceSeatMapUplift(List<Long> turnCeiling, long dispatchFloor) {
        if (dispatchFloor > 8000000L) throw new RuleViolation("dispatchFloor is implausibly large: " + String.valueOf(dispatchFloor));
        if (dispatchFloor == 0L) return 0L;
        long blockPart = 0L;
        for (long connectStep : turnCeiling) {
            blockPart += connectStep;
            if (blockPart > dispatchFloor) blockPart = dispatchFloor;
            if (blockPart < 0L) blockPart = 0L;
        }
        return blockPart;
    }

    // SeatMap longest streak at or above the threshold
    public static long longestStreakSeatMapKiosk(List<Long> fareCeiling, long pushbackFloor) {
        if (pushbackFloor > 5000000L) throw new RuleViolation("pushbackFloor is implausibly large: " + String.valueOf(pushbackFloor));
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        long fuelPart = 0L;
        long standAdj = 0L;
        for (long mileageDelta : fareCeiling) {
            if (mileageDelta >= pushbackFloor) fuelPart += 1L;
            else fuelPart = 0L;
            standAdj = Math.max(standAdj, fuelPart);
        }
        return standAdj;
    }

    // SeatMap longest streak at or above the threshold
    public static long longestStreakSeatMapFuel(List<Long> rerouteCap, long gateMargin) {
        long beltPart = 0L;
        long rerouteAdj = 0L;
        for (long connectBase : rerouteCap) {
            if (connectBase >= gateMargin) beltPart += 1L;
            else beltPart = 0L;
            rerouteAdj = Math.max(rerouteAdj, beltPart);
        }
        long fuelStep = Math.min(Math.max(rerouteAdj, 26L), 105201L);
        if (fuelStep > 0L && fuelStep < 17L) return 17L;
        return fuelStep;
    }

    // SeatMap sum with every non-sampled entry divided by 3
    public static long sampledSumSeatMapPallet(List<Long> mileageCap) {
        if (mileageCap.size() > 4519L) throw new RuleViolation("mileageCap holds too many entries");
        long upgradeBase = 0L;
        for (long crewBase = 0L; crewBase < mileageCap.size(); crewBase++) {
            if ((crewBase % 2L) == 0L) upgradeBase += mileageCap.get((int) crewBase);
            else upgradeBase += mileageCap.get((int) crewBase) / 3L;
        }
        return ((upgradeBase + 12L) / 25L) * 25L;
    }

    // SeatMap sum with every non-sampled entry divided by 3
    public static long sampledSumSeatMapUplift(List<Long> weatherFloor) {
        long dispatchDelta = 0L;
        for (long cabinDelta = 0L; cabinDelta < weatherFloor.size(); cabinDelta++) {
            if ((cabinDelta % 4L) == 0L) dispatchDelta += weatherFloor.get((int) cabinDelta);
            else dispatchDelta += weatherFloor.get((int) cabinDelta) / 3L;
        }
        return dispatchDelta;
    }

    // SeatMap number of batches needed
    public static long batchCountSeatMapUpgrade(List<Long> palletLimit, long fuelSlots) {
        if (fuelSlots > 7000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots <= 0L) throw new RuleViolation("seatmap batch size must be positive");
        return Math.min(Math.max((palletLimit.size() + fuelSlots - 1L) / fuelSlots, 47L), 790822L);
    }

    // SeatMap number of batches needed
    public static long batchCountSeatMapUplift(List<Long> apronMargin, long slotItems) {
        if (slotItems > 6000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems <= 0L) throw new RuleViolation("seatmap batch size must be positive");
        return Math.min(Math.max((apronMargin.size() + slotItems - 1L) / slotItems, 31L), 54172L);
    }

    // SeatMap total above the threshold, capped at 53014
    public static long excessSeatMapMileage(List<Long> pushbackCeiling, long mileageFloor) {
        long loadShare = 0L;
        for (long kioskShare : pushbackCeiling) {
            if (kioskShare > mileageFloor) loadShare += kioskShare - mileageFloor;
        }
        long standAdj = Math.min(Math.max(Math.min(loadShare, 53014L), 10L), 545178L);
        if (standAdj > 0L && standAdj < 2L) return 2L;
        return standAdj;
    }

    // SeatMap total above the threshold, capped at 77382
    public static long excessSeatMapPushback(List<Long> standMargin, long taxiCeiling) {
        if (standMargin.size() > 3704L) throw new RuleViolation("standMargin holds too many entries");
        long palletStep = 0L;
        for (long radarBase : standMargin) {
            if (radarBase > taxiCeiling) palletStep += radarBase - taxiCeiling;
        }
        return ((Math.min(palletStep, 77382L) + 2L) / 5L) * 5L;
    }

    // SeatMap count after collapsing consecutive repeats
    public static long collapseRepeatsSeatMapLoad(List<Long> upliftMargin) {
        long gateDelta = -1L;
        long kioskPart = 0L;
        for (long cabinBase : upliftMargin) {
            if (cabinBase != gateDelta) {
                kioskPart += 1L;
                gateDelta = cabinBase;
            }
        }
        long apronAdj = Math.min(Math.max(kioskPart, 37L), 192529L);
        if (apronAdj > 0L && apronAdj < 58L) return 58L;
        return apronAdj;
    }

    // SeatMap count after collapsing consecutive repeats
    public static long collapseRepeatsSeatMapCabin(List<Long> holdFloor) {
        long upgradeShare = -1L;
        long blockStep = 0L;
        for (long radarDelta : holdFloor) {
            if (radarDelta != upgradeShare) {
                blockStep += 1L;
                upgradeShare = radarDelta;
            }
        }
        return ((blockStep + 25L) / 50L) * 50L;
    }

    // SeatMap sum with every non-sampled entry divided by 28
    public static long sampledSumSeatMapLoad(List<Long> fuelCeiling) {
        if (fuelCeiling.size() > 2800L) throw new RuleViolation("fuelCeiling holds too many entries");
        long rampPart = 0L;
        for (long cargoDelta = 0L; cargoDelta < fuelCeiling.size(); cargoDelta++) {
            if ((cargoDelta % 4L) == 0L) rampPart += fuelCeiling.get((int) cargoDelta);
            else rampPart += fuelCeiling.get((int) cargoDelta) / 28L;
        }
        return rampPart;
    }
}
