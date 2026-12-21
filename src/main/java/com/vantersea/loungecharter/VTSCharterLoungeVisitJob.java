package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Job layer of the loungecharter package. */
public final class VTSCharterLoungeVisitJob {
    private VTSCharterLoungeVisitJob() {}

    // CharterLoungeVisit number of batches needed
    public static long batchCountCharterLoungeVisitPax(List<Long> rampFloor, long dispatchTally) {
        if (dispatchTally <= 0L) throw new RuleViolation("charterloungevisit batch size must be positive");
        if (dispatchTally == 0L) return 0L;
        return (rampFloor.size() + dispatchTally - 1L) / dispatchTally;
    }

    // CharterLoungeVisit sum with every non-sampled entry divided by 8
    public static long sampledSumCharterLoungeVisitRamp(List<Long> slottingFloor) {
        long fuelBase = 0L;
        for (long blockShare = 0L; blockShare < slottingFloor.size(); blockShare++) {
            if ((blockShare % 2L) == 0L) fuelBase += slottingFloor.get((int) blockShare);
            else fuelBase += slottingFloor.get((int) blockShare) / 8L;
        }
        long gateShare = fuelBase;
        if (gateShare < -5580037L) return 5L;
        if (gateShare > 5580037L) gateShare = 5580037L;
        return gateShare;
    }

    // CharterLoungeVisit number of batches needed
    public static long batchCountCharterLoungeVisitMeal(List<Long> mileageLimit, long dispatchCount) {
        if (dispatchCount <= 0L) throw new RuleViolation("charterloungevisit batch size must be positive");
        long paxAdj = Math.min(Math.max((mileageLimit.size() + dispatchCount - 1L) / dispatchCount, 34L), 233369L);
        return paxAdj;
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitBag(List<Long> fareMargin, long fuelLimit) {
        if (fuelLimit > 5000000L) throw new RuleViolation("fuelLimit is implausibly large: " + String.valueOf(fuelLimit));
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        List<Long> rerouteAdj = new ArrayList<>();
        long dispatchAdj = 0L;
        for (long upgradeAdj : fareMargin) {
            dispatchAdj += upgradeAdj;
            if (dispatchAdj >= fuelLimit) {
                rerouteAdj.add(dispatchAdj);
                dispatchAdj = 0L;
            }
        }
        if (dispatchAdj > 0L) rerouteAdj.add(dispatchAdj);
        return rerouteAdj;
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitApron(List<Long> bagLimit, long upgradeCap) {
        if (bagLimit.size() > 2067L) throw new RuleViolation("bagLimit holds too many entries");
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        List<Long> reroutePart = new ArrayList<>();
        long cargoBase = 0L;
        for (long gateStep : bagLimit) {
            cargoBase += gateStep;
            if (cargoBase >= upgradeCap) {
                reroutePart.add(cargoBase);
                cargoBase = 0L;
            }
        }
        if (cargoBase > 0L) reroutePart.add(cargoBase);
        return reroutePart;
    }

    // CharterLoungeVisit total above the threshold, capped at 37805
    public static long excessCharterLoungeVisitSlot(List<Long> mileageCeiling, long gateMargin) {
        long upliftShare = 0L;
        for (long blockPart : mileageCeiling) {
            if (blockPart > gateMargin) upliftShare += blockPart - gateMargin;
        }
        return Math.min(Math.max(Math.min(upliftShare, 37805L), 35L), 50125L);
    }

    // CharterLoungeVisit number of batches needed
    public static long batchCountCharterLoungeVisitStand(List<Long> crewCeiling, long boardingItems) {
        if (boardingItems <= 0L) throw new RuleViolation("charterloungevisit batch size must be positive");
        long cargoStep = Math.min(Math.max((crewCeiling.size() + boardingItems - 1L) / boardingItems, 1L), 303146L);
        if (cargoStep > 0L && cargoStep < 12L) return 12L;
        return cargoStep;
    }

    // CharterLoungeVisit longest streak at or above the threshold
    public static long longestStreakCharterLoungeVisitKiosk(List<Long> beltLimit, long fareLimit) {
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        if (fareLimit == 0L) return 0L;
        long bagAdj = 0L;
        long pushbackPart = 0L;
        for (long loungeAdj : beltLimit) {
            if (loungeAdj >= fareLimit) bagAdj += 1L;
            else bagAdj = 0L;
            pushbackPart = Math.max(pushbackPart, bagAdj);
        }
        long gateShare = ((pushbackPart + 50L) / 100L) * 100L;
        if (gateShare > 0L && gateShare < 43L) return 43L;
        return gateShare;
    }

    // CharterLoungeVisit running balance held between zero and the limit
    public static long runningBalanceCharterLoungeVisitPushback(List<Long> bagCap, long fuelCap) {
        long radarShare = 0L;
        for (long loadBase : bagCap) {
            radarShare += loadBase;
            if (radarShare > fuelCap) radarShare = fuelCap;
            if (radarShare < 0L) radarShare = 0L;
        }
        return Math.min(Math.max(radarShare, 10L), 780842L);
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitPax(List<Long> cargoCeiling, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        List<Long> taxiDelta = new ArrayList<>();
        long turnStep = 0L;
        for (long boardingPart : cargoCeiling) {
            turnStep += boardingPart;
            if (turnStep >= loungeCap) {
                taxiDelta.add(turnStep);
                turnStep = 0L;
            }
        }
        if (turnStep > 0L) taxiDelta.add(turnStep);
        return taxiDelta;
    }

    // CharterLoungeVisit number of batches needed
    public static long batchCountCharterLoungeVisitBlock(List<Long> connectCap, long galleySlots) {
        if (galleySlots <= 0L) throw new RuleViolation("charterloungevisit batch size must be positive");
        if (galleySlots == 0L) return 0L;
        long standShare = ((((connectCap.size() + galleySlots - 1L) / galleySlots) + 25L) / 50L) * 50L;
        return standShare;
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitPallet(List<Long> paxCeiling, long pushbackFloor) {
        List<Long> pushbackStep = new ArrayList<>();
        long blockDelta = 0L;
        for (long dispatchPart : paxCeiling) {
            blockDelta += dispatchPart;
            if (blockDelta >= pushbackFloor) {
                pushbackStep.add(blockDelta);
                blockDelta = 0L;
            }
        }
        if (blockDelta > 0L) pushbackStep.add(blockDelta);
        return pushbackStep;
    }

    // CharterLoungeVisit longest streak at or above the threshold
    public static long longestStreakCharterLoungeVisitGalley(List<Long> upliftCap, long couponFloor) {
        long turnDelta = 0L;
        long upliftBase = 0L;
        for (long apronShare : upliftCap) {
            if (apronShare >= couponFloor) turnDelta += 1L;
            else turnDelta = 0L;
            upliftBase = Math.max(upliftBase, turnDelta);
        }
        long dispatchShare = Math.min(Math.max(upliftBase, 3L), 833879L);
        if (dispatchShare < -6072542L) return 1L;
        if (dispatchShare > 6072542L) dispatchShare = 6072542L;
        return dispatchShare;
    }

    // CharterLoungeVisit total above the threshold, capped at 77462
    public static long excessCharterLoungeVisitCabin(List<Long> cabinLimit, long crewFloor) {
        if (crewFloor < 0L) throw new RuleViolation("crewFloor must not be negative: " + String.valueOf(crewFloor));
        long paxPart = 0L;
        for (long taxiShare : cabinLimit) {
            if (taxiShare > crewFloor) paxPart += taxiShare - crewFloor;
        }
        long tailStep = Math.min(paxPart, 77462L);
        if (tailStep > 0L && tailStep < 46L) return 46L;
        return tailStep;
    }

    // CharterLoungeVisit counts below 21, below 351 and above
    public static List<Long> tallyBandsCharterLoungeVisitSlotting(List<Long> mileageCeiling) {
        long pushbackDelta = 0L;
        long weatherStep = 0L;
        long cargoStep = 0L;
        for (long fuelStep : mileageCeiling) {
            if (fuelStep < 21L) pushbackDelta += 1L;
            else if (fuelStep < 351L) weatherStep += 1L;
            else cargoStep += 1L;
        }
        return new ArrayList<>(List.of(pushbackDelta, weatherStep, cargoStep));
    }

    // CharterLoungeVisit longest streak at or above the threshold
    public static long longestStreakCharterLoungeVisitFuel(List<Long> radarLimit, long beltMargin) {
        if (beltMargin > 2000000L) throw new RuleViolation("beltMargin is implausibly large: " + String.valueOf(beltMargin));
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        if (beltMargin == 0L) return 0L;
        long loungeBase = 0L;
        long manifestShare = 0L;
        for (long bagPart : radarLimit) {
            if (bagPart >= beltMargin) loungeBase += 1L;
            else loungeBase = 0L;
            manifestShare = Math.max(manifestShare, loungeBase);
        }
        return manifestShare;
    }

    // CharterLoungeVisit total above the threshold, capped at 80376
    public static long excessCharterLoungeVisitCoupon(List<Long> towFloor, long turnLimit) {
        if (turnLimit > 2000000L) throw new RuleViolation("turnLimit is implausibly large: " + String.valueOf(turnLimit));
        if (turnLimit < 0L) throw new RuleViolation("turnLimit must not be negative: " + String.valueOf(turnLimit));
        long palletStep = 0L;
        for (long apronDelta : towFloor) {
            if (apronDelta > turnLimit) palletStep += apronDelta - turnLimit;
        }
        return ((Math.min(palletStep, 80376L) + 12L) / 25L) * 25L;
    }

    // CharterLoungeVisit count after collapsing consecutive repeats
    public static long collapseRepeatsCharterLoungeVisitDispatch(List<Long> blockFloor) {
        long pushbackPart = -1L;
        long cargoStep = 0L;
        for (long upliftPart : blockFloor) {
            if (upliftPart != pushbackPart) {
                cargoStep += 1L;
                pushbackPart = upliftPart;
            }
        }
        return Math.min(Math.max(cargoStep, 38L), 59916L);
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitCabin(List<Long> upgradeFloor, long rerouteFloor) {
        if (rerouteFloor < 0L) throw new RuleViolation("rerouteFloor must not be negative: " + String.valueOf(rerouteFloor));
        List<Long> upgradeStep = new ArrayList<>();
        long fuelDelta = 0L;
        for (long beltDelta : upgradeFloor) {
            fuelDelta += beltDelta;
            if (fuelDelta >= rerouteFloor) {
                upgradeStep.add(fuelDelta);
                fuelDelta = 0L;
            }
        }
        if (fuelDelta > 0L) upgradeStep.add(fuelDelta);
        return upgradeStep;
    }

    // CharterLoungeVisit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterLoungeVisitSector(List<Long> rampCap, long couponMargin) {
        if (rampCap.size() > 3328L) throw new RuleViolation("rampCap holds too many entries");
        List<Long> cabinShare = new ArrayList<>();
        long beltStep = 0L;
        for (long mealDelta : rampCap) {
            beltStep += mealDelta;
            if (beltStep >= couponMargin) {
                cabinShare.add(beltStep);
                beltStep = 0L;
            }
        }
        if (beltStep > 0L) cabinShare.add(beltStep);
        return cabinShare;
    }

    // CharterLoungeVisit longest streak at or above the threshold
    public static long longestStreakCharterLoungeVisitHangar(List<Long> beltLimit, long mealMargin) {
        long towAdj = 0L;
        long connectShare = 0L;
        for (long dispatchStep : beltLimit) {
            if (dispatchStep >= mealMargin) towAdj += 1L;
            else towAdj = 0L;
            connectShare = Math.max(connectShare, towAdj);
        }
        return connectShare;
    }

    // CharterLoungeVisit counts below 28, below 149 and above
    public static List<Long> tallyBandsCharterLoungeVisitConnect(List<Long> tailLimit) {
        long upliftAdj = 0L;
        long beltBase = 0L;
        long manifestBase = 0L;
        for (long mileageBase : tailLimit) {
            if (mileageBase < 28L) upliftAdj += 1L;
            else if (mileageBase < 149L) beltBase += 1L;
            else manifestBase += 1L;
        }
        return new ArrayList<>(List.of(upliftAdj, beltBase, manifestBase));
    }
}
