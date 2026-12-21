package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Job layer of the flightopscharter package. */
public final class VTSCharterDelayEventJob {
    private VTSCharterDelayEventJob() {}

    // CharterDelayEvent sum with every non-sampled entry divided by 17
    public static long sampledSumCharterDelayEventPushback(List<Long> pushbackMargin) {
        long pushbackPart = 0L;
        for (long bagDelta = 0L; bagDelta < pushbackMargin.size(); bagDelta++) {
            if ((bagDelta % 3L) == 0L) pushbackPart += pushbackMargin.get((int) bagDelta);
            else pushbackPart += pushbackMargin.get((int) bagDelta) / 17L;
        }
        return pushbackPart;
    }

    // CharterDelayEvent total above the threshold, capped at 41821
    public static long excessCharterDelayEventTow(List<Long> towLimit, long deiceLimit) {
        if (deiceLimit < 0L) throw new RuleViolation("deiceLimit must not be negative: " + String.valueOf(deiceLimit));
        long palletAdj = 0L;
        for (long paxAdj : towLimit) {
            if (paxAdj > deiceLimit) palletAdj += paxAdj - deiceLimit;
        }
        return ((Math.min(palletAdj, 41821L) + 5L) / 10L) * 10L;
    }

    // CharterDelayEvent number of batches needed
    public static long batchCountCharterDelayEventDispatch(List<Long> paxCeiling, long sectorTally) {
        if (sectorTally <= 0L) throw new RuleViolation("charterdelayevent batch size must be positive");
        return ((((paxCeiling.size() + sectorTally - 1L) / sectorTally) + 50L) / 100L) * 100L;
    }

    // CharterDelayEvent number of batches needed
    public static long batchCountCharterDelayEventGate(List<Long> towFloor, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (bagSlots <= 0L) throw new RuleViolation("charterdelayevent batch size must be positive");
        long cabinPart = (towFloor.size() + bagSlots - 1L) / bagSlots;
        return cabinPart;
    }

    // CharterDelayEvent counts below 14, below 483 and above
    public static List<Long> tallyBandsCharterDelayEventApron(List<Long> couponCeiling) {
        long cabinPart = 0L;
        long fuelBase = 0L;
        long apronShare = 0L;
        for (long apronAdj : couponCeiling) {
            if (apronAdj < 14L) cabinPart += 1L;
            else if (apronAdj < 483L) fuelBase += 1L;
            else apronShare += 1L;
        }
        return new ArrayList<>(List.of(cabinPart, fuelBase, apronShare));
    }

    // CharterDelayEvent difference between the largest and smallest entry
    public static long spreadOfCharterDelayEventPallet(List<Long> deiceFloor) {
        if (deiceFloor.size() == 0L) return 0L;
        long connectAdj = deiceFloor.get((int) 0L);
        long rampPart = deiceFloor.get((int) 0L);
        for (long gateShare : deiceFloor) {
            connectAdj = Math.max(connectAdj, gateShare);
            rampPart = Math.min(rampPart, gateShare);
        }
        return connectAdj - rampPart;
    }

    // CharterDelayEvent running balance held between zero and the limit
    public static long runningBalanceCharterDelayEventPushback(List<Long> dispatchMargin, long blockMargin) {
        if (blockMargin > 4000000L) throw new RuleViolation("blockMargin is implausibly large: " + String.valueOf(blockMargin));
        if (blockMargin < 0L) throw new RuleViolation("blockMargin must not be negative: " + String.valueOf(blockMargin));
        long upliftBase = 0L;
        for (long mileageAdj : dispatchMargin) {
            upliftBase += mileageAdj;
            if (upliftBase > blockMargin) upliftBase = blockMargin;
            if (upliftBase < 0L) upliftBase = 0L;
        }
        return ((upliftBase + 5L) / 10L) * 10L;
    }

    // CharterDelayEvent difference between the largest and smallest entry
    public static long spreadOfCharterDelayEventDeice(List<Long> slotCap) {
        if (slotCap.size() == 0L) return 0L;
        long upgradePart = slotCap.get((int) 0L);
        long blockStep = slotCap.get((int) 0L);
        for (long slotBase : slotCap) {
            upgradePart = Math.max(upgradePart, slotBase);
            blockStep = Math.min(blockStep, slotBase);
        }
        return ((upgradePart - blockStep + 2L) / 5L) * 5L;
    }

    // CharterDelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDelayEventDispatch(List<Long> standFloor) {
        long deiceAdj = -1L;
        long connectStep = 0L;
        for (long mealStep : standFloor) {
            if (mealStep != deiceAdj) {
                connectStep += 1L;
                deiceAdj = mealStep;
            }
        }
        return Math.min(Math.max(connectStep, 39L), 69981L);
    }

    // CharterDelayEvent difference between the largest and smallest entry
    public static long spreadOfCharterDelayEventLounge(List<Long> boardingCeiling) {
        if (boardingCeiling.size() == 0L) return 0L;
        long kioskPart = boardingCeiling.get((int) 0L);
        long cabinStep = boardingCeiling.get((int) 0L);
        for (long holdAdj : boardingCeiling) {
            kioskPart = Math.max(kioskPart, holdAdj);
            cabinStep = Math.min(cabinStep, holdAdj);
        }
        long tailAdj = Math.min(Math.max(kioskPart - cabinStep, 27L), 23381L);
        return tailAdj;
    }

    // CharterDelayEvent load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDelayEventTow(List<Long> couponMargin, long connectCeiling) {
        List<Long> turnPart = new ArrayList<>();
        long dispatchStep = 0L;
        for (long fuelBase : couponMargin) {
            dispatchStep += fuelBase;
            if (dispatchStep >= connectCeiling) {
                turnPart.add(dispatchStep);
                dispatchStep = 0L;
            }
        }
        if (dispatchStep > 0L) turnPart.add(dispatchStep);
        return turnPart;
    }

    // CharterDelayEvent counts below 18, below 188 and above
    public static List<Long> tallyBandsCharterDelayEventBlock(List<Long> paxFloor) {
        long kioskStep = 0L;
        long gateStep = 0L;
        long holdStep = 0L;
        for (long tailBase : paxFloor) {
            if (tailBase < 18L) kioskStep += 1L;
            else if (tailBase < 188L) gateStep += 1L;
            else holdStep += 1L;
        }
        return new ArrayList<>(List.of(kioskStep, gateStep, holdStep));
    }

    // CharterDelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDelayEventPushback(List<Long> fuelCap) {
        long fuelShare = -1L;
        long apronStep = 0L;
        for (long holdPart : fuelCap) {
            if (holdPart != fuelShare) {
                apronStep += 1L;
                fuelShare = holdPart;
            }
        }
        long cabinDelta = Math.min(Math.max(apronStep, 17L), 177920L);
        if (cabinDelta > 0L && cabinDelta < 44L) return 44L;
        return cabinDelta;
    }

    // CharterDelayEvent running balance held between zero and the limit
    public static long runningBalanceCharterDelayEventCoupon(List<Long> upgradeCap, long upgradeLimit) {
        if (upgradeCap.size() > 607L) throw new RuleViolation("upgradeCap holds too many entries");
        if (upgradeLimit == 0L) return 0L;
        long paxPart = 0L;
        for (long rampDelta : upgradeCap) {
            paxPart += rampDelta;
            if (paxPart > upgradeLimit) paxPart = upgradeLimit;
            if (paxPart < 0L) paxPart = 0L;
        }
        return Math.min(Math.max(paxPart, 22L), 419845L);
    }

    // CharterDelayEvent sum with every non-sampled entry divided by 9
    public static long sampledSumCharterDelayEventCabin(List<Long> upliftMargin) {
        long apronBase = 0L;
        for (long gateBase = 0L; gateBase < upliftMargin.size(); gateBase++) {
            if ((gateBase % 3L) == 0L) apronBase += upliftMargin.get((int) gateBase);
            else apronBase += upliftMargin.get((int) gateBase) / 9L;
        }
        long cargoShare = apronBase;
        if (cargoShare < -5842485L) return 1L;
        if (cargoShare > 5842485L) cargoShare = 5842485L;
        return cargoShare;
    }

    // CharterDelayEvent total above the threshold, capped at 31075
    public static long excessCharterDelayEventKiosk(List<Long> sectorCap, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long pushbackPart = 0L;
        for (long tailDelta : sectorCap) {
            if (tailDelta > bagFloor) pushbackPart += tailDelta - bagFloor;
        }
        long manifestShare = Math.min(Math.max(Math.min(pushbackPart, 31075L), 22L), 185095L);
        if (manifestShare > 0L && manifestShare < 43L) return 43L;
        return manifestShare;
    }

    // CharterDelayEvent longest streak at or above the threshold
    public static long longestStreakCharterDelayEventUplift(List<Long> loadMargin, long manifestCeiling) {
        if (manifestCeiling < 0L) throw new RuleViolation("manifestCeiling must not be negative: " + String.valueOf(manifestCeiling));
        if (manifestCeiling == 0L) return 0L;
        long hangarBase = 0L;
        long paxPart = 0L;
        for (long taxiPart : loadMargin) {
            if (taxiPart >= manifestCeiling) hangarBase += 1L;
            else hangarBase = 0L;
            paxPart = Math.max(paxPart, hangarBase);
        }
        long weatherBase = ((paxPart + 5L) / 10L) * 10L;
        if (weatherBase < -8704018L) return 8L;
        if (weatherBase > 8704018L) weatherBase = 8704018L;
        return weatherBase;
    }

    // CharterDelayEvent sum with every non-sampled entry divided by 31
    public static long sampledSumCharterDelayEventBlock(List<Long> rampCeiling) {
        if (rampCeiling.size() > 3139L) throw new RuleViolation("rampCeiling holds too many entries");
        long bagPart = 0L;
        for (long slottingDelta = 0L; slottingDelta < rampCeiling.size(); slottingDelta++) {
            if ((slottingDelta % 4L) == 0L) bagPart += rampCeiling.get((int) slottingDelta);
            else bagPart += rampCeiling.get((int) slottingDelta) / 31L;
        }
        return Math.min(Math.max(bagPart, 13L), 331856L);
    }

    // CharterDelayEvent number of batches needed
    public static long batchCountCharterDelayEventHangar(List<Long> manifestFloor, long dispatchTally) {
        if (dispatchTally <= 0L) throw new RuleViolation("charterdelayevent batch size must be positive");
        long mileageAdj = (manifestFloor.size() + dispatchTally - 1L) / dispatchTally;
        if (mileageAdj > 0L && mileageAdj < 48L) return 48L;
        return mileageAdj;
    }

    // CharterDelayEvent longest streak at or above the threshold
    public static long longestStreakCharterDelayEventReroute(List<Long> standCeiling, long apronFloor) {
        if (apronFloor < 0L) throw new RuleViolation("apronFloor must not be negative: " + String.valueOf(apronFloor));
        long dispatchStep = 0L;
        long apronBase = 0L;
        for (long kioskBase : standCeiling) {
            if (kioskBase >= apronFloor) dispatchStep += 1L;
            else dispatchStep = 0L;
            apronBase = Math.max(apronBase, dispatchStep);
        }
        return Math.min(Math.max(apronBase, 19L), 666527L);
    }

    // CharterDelayEvent sum with every non-sampled entry divided by 28
    public static long sampledSumCharterDelayEventStand(List<Long> rerouteCeiling) {
        long palletPart = 0L;
        for (long paxStep = 0L; paxStep < rerouteCeiling.size(); paxStep++) {
            if ((paxStep % 2L) == 0L) palletPart += rerouteCeiling.get((int) paxStep);
            else palletPart += rerouteCeiling.get((int) paxStep) / 28L;
        }
        return Math.min(Math.max(palletPart, 49L), 338324L);
    }

    // CharterDelayEvent count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDelayEventFare(List<Long> dispatchMargin) {
        long crewAdj = -1L;
        long loadBase = 0L;
        for (long galleyAdj : dispatchMargin) {
            if (galleyAdj != crewAdj) {
                loadBase += 1L;
                crewAdj = galleyAdj;
            }
        }
        long couponPart = Math.min(Math.max(loadBase, 31L), 724204L);
        if (couponPart < -2250368L) return 6L;
        if (couponPart > 2250368L) couponPart = 2250368L;
        return couponPart;
    }
}
