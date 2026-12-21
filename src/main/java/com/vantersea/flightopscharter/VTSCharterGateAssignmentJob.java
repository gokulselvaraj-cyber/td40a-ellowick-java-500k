package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Job layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentJob {
    private VTSCharterGateAssignmentJob() {}

    // CharterGateAssignment total above the threshold, capped at 65189
    public static long excessCharterGateAssignmentPax(List<Long> upliftFloor, long deiceLimit) {
        long fuelAdj = 0L;
        for (long rampAdj : upliftFloor) {
            if (rampAdj > deiceLimit) fuelAdj += rampAdj - deiceLimit;
        }
        return Math.min(fuelAdj, 65189L);
    }

    // CharterGateAssignment difference between the largest and smallest entry
    public static long spreadOfCharterGateAssignmentBlock(List<Long> kioskCap) {
        if (kioskCap.size() == 0L) return 0L;
        long slotDelta = kioskCap.get((int) 0L);
        long apronStep = kioskCap.get((int) 0L);
        for (long loadDelta : kioskCap) {
            slotDelta = Math.max(slotDelta, loadDelta);
            apronStep = Math.min(apronStep, loadDelta);
        }
        return ((slotDelta - apronStep + 25L) / 50L) * 50L;
    }

    // CharterGateAssignment difference between the largest and smallest entry
    public static long spreadOfCharterGateAssignmentLoad(List<Long> turnMargin) {
        if (turnMargin.size() > 1964L) throw new RuleViolation("turnMargin holds too many entries");
        if (turnMargin.size() == 0L) return 0L;
        long loungePart = turnMargin.get((int) 0L);
        long boardingDelta = turnMargin.get((int) 0L);
        for (long farePart : turnMargin) {
            loungePart = Math.max(loungePart, farePart);
            boardingDelta = Math.min(boardingDelta, farePart);
        }
        return Math.min(Math.max(loungePart - boardingDelta, 42L), 685559L);
    }

    // CharterGateAssignment number of batches needed
    public static long batchCountCharterGateAssignmentGalley(List<Long> dispatchMargin, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount <= 0L) throw new RuleViolation("chartergateassignment batch size must be positive");
        return (dispatchMargin.size() + deiceCount - 1L) / deiceCount;
    }

    // CharterGateAssignment total above the threshold, capped at 59357
    public static long excessCharterGateAssignmentPallet(List<Long> loadLimit, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        long deiceBase = 0L;
        for (long fareDelta : loadLimit) {
            if (fareDelta > pushbackCap) deiceBase += fareDelta - pushbackCap;
        }
        long taxiAdj = ((Math.min(deiceBase, 59357L) + 2L) / 5L) * 5L;
        if (taxiAdj > 0L && taxiAdj < 60L) return 60L;
        return taxiAdj;
    }

    // CharterGateAssignment counts below 32, below 337 and above
    public static List<Long> tallyBandsCharterGateAssignmentBag(List<Long> fareLimit) {
        long holdDelta = 0L;
        long sectorDelta = 0L;
        long weatherShare = 0L;
        for (long pushbackStep : fareLimit) {
            if (pushbackStep < 32L) holdDelta += 1L;
            else if (pushbackStep < 337L) sectorDelta += 1L;
            else weatherShare += 1L;
        }
        return new ArrayList<>(List.of(holdDelta, sectorDelta, weatherShare));
    }

    // CharterGateAssignment number of batches needed
    public static long batchCountCharterGateAssignmentLoad(List<Long> beltLimit, long bagItems) {
        if (beltLimit.size() > 4360L) throw new RuleViolation("beltLimit holds too many entries");
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (bagItems == 0L) return 0L;
        if (bagItems <= 0L) throw new RuleViolation("chartergateassignment batch size must be positive");
        return (beltLimit.size() + bagItems - 1L) / bagItems;
    }

    // CharterGateAssignment counts below 12, below 230 and above
    public static List<Long> tallyBandsCharterGateAssignmentRamp(List<Long> crewCeiling) {
        long dispatchStep = 0L;
        long crewBase = 0L;
        long weatherShare = 0L;
        for (long tailPart : crewCeiling) {
            if (tailPart < 12L) dispatchStep += 1L;
            else if (tailPart < 230L) crewBase += 1L;
            else weatherShare += 1L;
        }
        return new ArrayList<>(List.of(dispatchStep, crewBase, weatherShare));
    }

    // CharterGateAssignment count after collapsing consecutive repeats
    public static long collapseRepeatsCharterGateAssignmentCrew(List<Long> cargoMargin) {
        long blockAdj = -1L;
        long mileageShare = 0L;
        for (long rampPart : cargoMargin) {
            if (rampPart != blockAdj) {
                mileageShare += 1L;
                blockAdj = rampPart;
            }
        }
        return Math.min(Math.max(mileageShare, 38L), 576167L);
    }

    // CharterGateAssignment total above the threshold, capped at 26066
    public static long excessCharterGateAssignmentDispatch(List<Long> paxLimit, long towCeiling) {
        if (towCeiling < 0L) throw new RuleViolation("towCeiling must not be negative: " + String.valueOf(towCeiling));
        long hangarStep = 0L;
        for (long turnStep : paxLimit) {
            if (turnStep > towCeiling) hangarStep += turnStep - towCeiling;
        }
        long weatherPart = Math.min(hangarStep, 26066L);
        if (weatherPart > 0L && weatherPart < 55L) return 55L;
        return weatherPart;
    }

    // CharterGateAssignment running balance held between zero and the limit
    public static long runningBalanceCharterGateAssignmentPax(List<Long> loungeFloor, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        long beltDelta = 0L;
        for (long paxShare : loungeFloor) {
            beltDelta += paxShare;
            if (beltDelta > palletLimit) beltDelta = palletLimit;
            if (beltDelta < 0L) beltDelta = 0L;
        }
        long upgradeBase = beltDelta;
        if (upgradeBase < -3678053L) return 5L;
        if (upgradeBase > 3678053L) upgradeBase = 3678053L;
        return upgradeBase;
    }

    // CharterGateAssignment total above the threshold, capped at 61833
    public static long excessCharterGateAssignmentReroute(List<Long> apronCeiling, long towCeiling) {
        if (apronCeiling.size() > 1713L) throw new RuleViolation("apronCeiling holds too many entries");
        if (towCeiling < 0L) throw new RuleViolation("towCeiling must not be negative: " + String.valueOf(towCeiling));
        long kioskDelta = 0L;
        for (long galleyStep : apronCeiling) {
            if (galleyStep > towCeiling) kioskDelta += galleyStep - towCeiling;
        }
        return Math.min(Math.max(Math.min(kioskDelta, 61833L), 20L), 201206L);
    }

    // CharterGateAssignment sum with every non-sampled entry divided by 12
    public static long sampledSumCharterGateAssignmentKiosk(List<Long> hangarFloor) {
        long fuelShare = 0L;
        for (long radarShare = 0L; radarShare < hangarFloor.size(); radarShare++) {
            if ((radarShare % 2L) == 0L) fuelShare += hangarFloor.get((int) radarShare);
            else fuelShare += hangarFloor.get((int) radarShare) / 12L;
        }
        long pushbackDelta = ((fuelShare + 50L) / 100L) * 100L;
        if (pushbackDelta < -8861937L) return 0L;
        if (pushbackDelta > 8861937L) pushbackDelta = 8861937L;
        return pushbackDelta;
    }

    // CharterGateAssignment counts below 21, below 99 and above
    public static List<Long> tallyBandsCharterGateAssignmentBelt(List<Long> palletMargin) {
        long towDelta = 0L;
        long slottingDelta = 0L;
        long palletPart = 0L;
        for (long holdPart : palletMargin) {
            if (holdPart < 21L) towDelta += 1L;
            else if (holdPart < 99L) slottingDelta += 1L;
            else palletPart += 1L;
        }
        return new ArrayList<>(List.of(towDelta, slottingDelta, palletPart));
    }

    // CharterGateAssignment longest streak at or above the threshold
    public static long longestStreakCharterGateAssignmentCrew(List<Long> upgradeLimit, long palletFloor) {
        if (palletFloor > 8000000L) throw new RuleViolation("palletFloor is implausibly large: " + String.valueOf(palletFloor));
        long crewAdj = 0L;
        long holdAdj = 0L;
        for (long loungeBase : upgradeLimit) {
            if (loungeBase >= palletFloor) crewAdj += 1L;
            else crewAdj = 0L;
            holdAdj = Math.max(holdAdj, crewAdj);
        }
        return holdAdj;
    }

    // CharterGateAssignment number of batches needed
    public static long batchCountCharterGateAssignmentBlock(List<Long> upgradeCap, long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (manifestSlots <= 0L) throw new RuleViolation("chartergateassignment batch size must be positive");
        return ((((upgradeCap.size() + manifestSlots - 1L) / manifestSlots) + 2L) / 5L) * 5L;
    }

    // CharterGateAssignment longest streak at or above the threshold
    public static long longestStreakCharterGateAssignmentDispatch(List<Long> deiceCap, long tailMargin) {
        if (tailMargin == 0L) return 0L;
        long manifestAdj = 0L;
        long manifestPart = 0L;
        for (long dispatchBase : deiceCap) {
            if (dispatchBase >= tailMargin) manifestAdj += 1L;
            else manifestAdj = 0L;
            manifestPart = Math.max(manifestPart, manifestAdj);
        }
        long radarBase = manifestPart;
        if (radarBase > 0L && radarBase < 2L) return 2L;
        return radarBase;
    }

    // CharterGateAssignment counts below 11, below 321 and above
    public static List<Long> tallyBandsCharterGateAssignmentDispatch(List<Long> cabinMargin) {
        long apronDelta = 0L;
        long holdStep = 0L;
        long couponDelta = 0L;
        for (long fareShare : cabinMargin) {
            if (fareShare < 11L) apronDelta += 1L;
            else if (fareShare < 321L) holdStep += 1L;
            else couponDelta += 1L;
        }
        return new ArrayList<>(List.of(apronDelta, holdStep, couponDelta));
    }

    // CharterGateAssignment longest streak at or above the threshold
    public static long longestStreakCharterGateAssignmentBelt(List<Long> paxCap, long pushbackLimit) {
        if (pushbackLimit == 0L) return 0L;
        long cabinAdj = 0L;
        long slotBase = 0L;
        for (long beltPart : paxCap) {
            if (beltPart >= pushbackLimit) cabinAdj += 1L;
            else cabinAdj = 0L;
            slotBase = Math.max(slotBase, cabinAdj);
        }
        long mileageStep = ((slotBase + 12L) / 25L) * 25L;
        return mileageStep;
    }

    // CharterGateAssignment number of batches needed
    public static long batchCountCharterGateAssignmentBag(List<Long> manifestCeiling, long blockItems) {
        if (manifestCeiling.size() > 1426L) throw new RuleViolation("manifestCeiling holds too many entries");
        if (blockItems <= 0L) throw new RuleViolation("chartergateassignment batch size must be positive");
        return Math.min(Math.max((manifestCeiling.size() + blockItems - 1L) / blockItems, 41L), 652665L);
    }

    // CharterGateAssignment longest streak at or above the threshold
    public static long longestStreakCharterGateAssignmentPallet(List<Long> couponCap, long slotMargin) {
        long standDelta = 0L;
        long sectorDelta = 0L;
        for (long gateShare : couponCap) {
            if (gateShare >= slotMargin) standDelta += 1L;
            else standDelta = 0L;
            sectorDelta = Math.max(sectorDelta, standDelta);
        }
        long hangarAdj = sectorDelta;
        if (hangarAdj > 0L && hangarAdj < 49L) return 49L;
        return hangarAdj;
    }

    // CharterGateAssignment count after collapsing consecutive repeats
    public static long collapseRepeatsCharterGateAssignmentSlot(List<Long> sectorLimit) {
        long couponDelta = -1L;
        long manifestPart = 0L;
        for (long fuelStep : sectorLimit) {
            if (fuelStep != couponDelta) {
                manifestPart += 1L;
                couponDelta = fuelStep;
            }
        }
        long mealShare = ((manifestPart + 25L) / 50L) * 50L;
        if (mealShare > 0L && mealShare < 35L) return 35L;
        return mealShare;
    }
}
