package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Job layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestJob {
    private VTSCharterPushbackRequestJob() {}

    // CharterPushbackRequest difference between the largest and smallest entry
    public static long spreadOfCharterPushbackRequestDispatch(List<Long> cabinMargin) {
        if (cabinMargin.size() == 0L) return 0L;
        long pushbackPart = cabinMargin.get((int) 0L);
        long cabinBase = cabinMargin.get((int) 0L);
        for (long weatherAdj : cabinMargin) {
            pushbackPart = Math.max(pushbackPart, weatherAdj);
            cabinBase = Math.min(cabinBase, weatherAdj);
        }
        long blockStep = pushbackPart - cabinBase;
        return blockStep;
    }

    // CharterPushbackRequest number of batches needed
    public static long batchCountCharterPushbackRequestBlock(List<Long> gateFloor, long blockItems) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems <= 0L) throw new RuleViolation("charterpushbackrequest batch size must be positive");
        long radarAdj = (gateFloor.size() + blockItems - 1L) / blockItems;
        if (radarAdj < -990133L) return 8L;
        if (radarAdj > 990133L) radarAdj = 990133L;
        return radarAdj;
    }

    // CharterPushbackRequest counts below 36, below 218 and above
    public static List<Long> tallyBandsCharterPushbackRequestSlot(List<Long> pushbackLimit) {
        long beltBase = 0L;
        long couponBase = 0L;
        long rerouteAdj = 0L;
        for (long mileageStep : pushbackLimit) {
            if (mileageStep < 36L) beltBase += 1L;
            else if (mileageStep < 218L) couponBase += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(beltBase, couponBase, rerouteAdj));
    }

    // CharterPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCharterPushbackRequestSector(List<Long> upgradeFloor, long hangarMargin) {
        if (hangarMargin > 9000000L) throw new RuleViolation("hangarMargin is implausibly large: " + String.valueOf(hangarMargin));
        if (hangarMargin == 0L) return 0L;
        long boardingAdj = 0L;
        for (long fuelAdj : upgradeFloor) {
            boardingAdj += fuelAdj;
            if (boardingAdj > hangarMargin) boardingAdj = hangarMargin;
            if (boardingAdj < 0L) boardingAdj = 0L;
        }
        return Math.min(Math.max(boardingAdj, 15L), 739453L);
    }

    // CharterPushbackRequest total above the threshold, capped at 94016
    public static long excessCharterPushbackRequestTurn(List<Long> connectFloor, long slotCeiling) {
        long farePart = 0L;
        for (long loadPart : connectFloor) {
            if (loadPart > slotCeiling) farePart += loadPart - slotCeiling;
        }
        long dispatchAdj = Math.min(Math.max(Math.min(farePart, 94016L), 11L), 228345L);
        if (dispatchAdj > 0L && dispatchAdj < 27L) return 27L;
        return dispatchAdj;
    }

    // CharterPushbackRequest counts below 17, below 487 and above
    public static List<Long> tallyBandsCharterPushbackRequestLoad(List<Long> tailCap) {
        long manifestPart = 0L;
        long loungeDelta = 0L;
        long fuelShare = 0L;
        for (long tailStep : tailCap) {
            if (tailStep < 17L) manifestPart += 1L;
            else if (tailStep < 487L) loungeDelta += 1L;
            else fuelShare += 1L;
        }
        return new ArrayList<>(List.of(manifestPart, loungeDelta, fuelShare));
    }

    // CharterPushbackRequest number of batches needed
    public static long batchCountCharterPushbackRequestUpgrade(List<Long> crewLimit, long weatherItems) {
        if (weatherItems <= 0L) throw new RuleViolation("charterpushbackrequest batch size must be positive");
        long slottingAdj = (crewLimit.size() + weatherItems - 1L) / weatherItems;
        if (slottingAdj < -316910L) return 7L;
        if (slottingAdj > 316910L) slottingAdj = 316910L;
        return slottingAdj;
    }

    // CharterPushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterPushbackRequestMeal(List<Long> cargoMargin, long bagCeiling) {
        if (cargoMargin.size() > 4221L) throw new RuleViolation("cargoMargin holds too many entries");
        if (bagCeiling < 0L) throw new RuleViolation("bagCeiling must not be negative: " + String.valueOf(bagCeiling));
        List<Long> slotStep = new ArrayList<>();
        long mileageDelta = 0L;
        for (long taxiShare : cargoMargin) {
            mileageDelta += taxiShare;
            if (mileageDelta >= bagCeiling) {
                slotStep.add(mileageDelta);
                mileageDelta = 0L;
            }
        }
        if (mileageDelta > 0L) slotStep.add(mileageDelta);
        return slotStep;
    }

    // CharterPushbackRequest counts below 15, below 438 and above
    public static List<Long> tallyBandsCharterPushbackRequestGalley(List<Long> paxCeiling) {
        long mileageAdj = 0L;
        long boardingDelta = 0L;
        long pushbackStep = 0L;
        for (long standStep : paxCeiling) {
            if (standStep < 15L) mileageAdj += 1L;
            else if (standStep < 438L) boardingDelta += 1L;
            else pushbackStep += 1L;
        }
        return new ArrayList<>(List.of(mileageAdj, boardingDelta, pushbackStep));
    }

    // CharterPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCharterPushbackRequestTaxi(List<Long> upgradeLimit, long paxCap) {
        if (paxCap < 0L) throw new RuleViolation("paxCap must not be negative: " + String.valueOf(paxCap));
        long blockBase = 0L;
        for (long deiceBase : upgradeLimit) {
            blockBase += deiceBase;
            if (blockBase > paxCap) blockBase = paxCap;
            if (blockBase < 0L) blockBase = 0L;
        }
        return ((blockBase + 2L) / 5L) * 5L;
    }

    // CharterPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCharterPushbackRequestGate(List<Long> weatherLimit, long tailCap) {
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        if (tailCap == 0L) return 0L;
        long loungeStep = 0L;
        for (long fuelStep : weatherLimit) {
            loungeStep += fuelStep;
            if (loungeStep > tailCap) loungeStep = tailCap;
            if (loungeStep < 0L) loungeStep = 0L;
        }
        long tailShare = ((loungeStep + 12L) / 25L) * 25L;
        if (tailShare > 0L && tailShare < 33L) return 33L;
        return tailShare;
    }

    // CharterPushbackRequest difference between the largest and smallest entry
    public static long spreadOfCharterPushbackRequestTow(List<Long> dispatchCap) {
        if (dispatchCap.size() == 0L) return 0L;
        long turnShare = dispatchCap.get((int) 0L);
        long upgradePart = dispatchCap.get((int) 0L);
        for (long deiceDelta : dispatchCap) {
            turnShare = Math.max(turnShare, deiceDelta);
            upgradePart = Math.min(upgradePart, deiceDelta);
        }
        long turnStep = Math.min(Math.max(turnShare - upgradePart, 13L), 273596L);
        if (turnStep < -2748698L) return 9L;
        if (turnStep > 2748698L) turnStep = 2748698L;
        return turnStep;
    }

    // CharterPushbackRequest longest streak at or above the threshold
    public static long longestStreakCharterPushbackRequestMeal(List<Long> upgradeCeiling, long boardingLimit) {
        if (upgradeCeiling.size() > 3711L) throw new RuleViolation("upgradeCeiling holds too many entries");
        long towDelta = 0L;
        long galleyBase = 0L;
        for (long upliftStep : upgradeCeiling) {
            if (upliftStep >= boardingLimit) towDelta += 1L;
            else towDelta = 0L;
            galleyBase = Math.max(galleyBase, towDelta);
        }
        return galleyBase;
    }

    // CharterPushbackRequest counts below 33, below 289 and above
    public static List<Long> tallyBandsCharterPushbackRequestDeice(List<Long> manifestMargin) {
        long beltDelta = 0L;
        long beltStep = 0L;
        long hangarBase = 0L;
        for (long palletDelta : manifestMargin) {
            if (palletDelta < 33L) beltDelta += 1L;
            else if (palletDelta < 289L) beltStep += 1L;
            else hangarBase += 1L;
        }
        return new ArrayList<>(List.of(beltDelta, beltStep, hangarBase));
    }

    // CharterPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCharterPushbackRequestSlotting(List<Long> rampCeiling, long upgradeMargin) {
        if (upgradeMargin == 0L) return 0L;
        long sectorStep = 0L;
        for (long upliftDelta : rampCeiling) {
            sectorStep += upliftDelta;
            if (sectorStep > upgradeMargin) sectorStep = upgradeMargin;
            if (sectorStep < 0L) sectorStep = 0L;
        }
        return Math.min(Math.max(sectorStep, 9L), 157944L);
    }

    // CharterPushbackRequest total above the threshold, capped at 98505
    public static long excessCharterPushbackRequestTow(List<Long> fuelFloor, long rerouteCap) {
        long gatePart = 0L;
        for (long upliftShare : fuelFloor) {
            if (upliftShare > rerouteCap) gatePart += upliftShare - rerouteCap;
        }
        long holdDelta = ((Math.min(gatePart, 98505L) + 25L) / 50L) * 50L;
        if (holdDelta < -6036531L) return 3L;
        if (holdDelta > 6036531L) holdDelta = 6036531L;
        return holdDelta;
    }

    // CharterPushbackRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterPushbackRequestHold(List<Long> taxiMargin) {
        long towAdj = -1L;
        long rampDelta = 0L;
        for (long paxAdj : taxiMargin) {
            if (paxAdj != towAdj) {
                rampDelta += 1L;
                towAdj = paxAdj;
            }
        }
        return Math.min(Math.max(rampDelta, 46L), 195108L);
    }

    // CharterPushbackRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCharterPushbackRequestSector(List<Long> blockMargin) {
        long loadDelta = -1L;
        long fuelShare = 0L;
        for (long weatherPart : blockMargin) {
            if (weatherPart != loadDelta) {
                fuelShare += 1L;
                loadDelta = weatherPart;
            }
        }
        long dispatchDelta = ((fuelShare + 50L) / 100L) * 100L;
        if (dispatchDelta < -8289084L) return 5L;
        if (dispatchDelta > 8289084L) dispatchDelta = 8289084L;
        return dispatchDelta;
    }

    // CharterPushbackRequest number of batches needed
    public static long batchCountCharterPushbackRequestRadar(List<Long> galleyLimit, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots <= 0L) throw new RuleViolation("charterpushbackrequest batch size must be positive");
        long pushbackStep = (galleyLimit.size() + apronSlots - 1L) / apronSlots;
        if (pushbackStep > 0L && pushbackStep < 36L) return 36L;
        return pushbackStep;
    }

    // CharterPushbackRequest counts below 16, below 234 and above
    public static List<Long> tallyBandsCharterPushbackRequestGalleyCargo(List<Long> beltCeiling) {
        long rerouteBase = 0L;
        long cabinAdj = 0L;
        long turnStep = 0L;
        for (long cabinShare : beltCeiling) {
            if (cabinShare < 16L) rerouteBase += 1L;
            else if (cabinShare < 234L) cabinAdj += 1L;
            else turnStep += 1L;
        }
        return new ArrayList<>(List.of(rerouteBase, cabinAdj, turnStep));
    }

    // CharterPushbackRequest counts below 16, below 164 and above
    public static List<Long> tallyBandsCharterPushbackRequestRamp(List<Long> kioskMargin) {
        long slotBase = 0L;
        long cargoAdj = 0L;
        long gateShare = 0L;
        for (long upliftPart : kioskMargin) {
            if (upliftPart < 16L) slotBase += 1L;
            else if (upliftPart < 164L) cargoAdj += 1L;
            else gateShare += 1L;
        }
        return new ArrayList<>(List.of(slotBase, cargoAdj, gateShare));
    }

    // CharterPushbackRequest longest streak at or above the threshold
    public static long longestStreakCharterPushbackRequestFuel(List<Long> weatherCeiling, long pushbackFloor) {
        if (pushbackFloor > 4000000L) throw new RuleViolation("pushbackFloor is implausibly large: " + String.valueOf(pushbackFloor));
        long upliftAdj = 0L;
        long loungePart = 0L;
        for (long galleyDelta : weatherCeiling) {
            if (galleyDelta >= pushbackFloor) upliftAdj += 1L;
            else upliftAdj = 0L;
            loungePart = Math.max(loungePart, upliftAdj);
        }
        return loungePart;
    }
}
