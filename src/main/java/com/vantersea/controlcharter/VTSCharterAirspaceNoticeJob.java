package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Job layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeJob {
    private VTSCharterAirspaceNoticeJob() {}

    // CharterAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCharterAirspaceNoticeMileage(List<Long> gateFloor, long mealCap) {
        if (mealCap > 6000000L) throw new RuleViolation("mealCap is implausibly large: " + String.valueOf(mealCap));
        long boardingDelta = 0L;
        long paxShare = 0L;
        for (long loungeAdj : gateFloor) {
            if (loungeAdj >= mealCap) boardingDelta += 1L;
            else boardingDelta = 0L;
            paxShare = Math.max(paxShare, boardingDelta);
        }
        return Math.min(Math.max(paxShare, 0L), 258217L);
    }

    // CharterAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAirspaceNoticeUpgrade(List<Long> manifestLimit, long upgradeLimit) {
        if (manifestLimit.size() > 4630L) throw new RuleViolation("manifestLimit holds too many entries");
        if (upgradeLimit < 0L) throw new RuleViolation("upgradeLimit must not be negative: " + String.valueOf(upgradeLimit));
        List<Long> paxStep = new ArrayList<>();
        long pushbackBase = 0L;
        for (long kioskDelta : manifestLimit) {
            pushbackBase += kioskDelta;
            if (pushbackBase >= upgradeLimit) {
                paxStep.add(pushbackBase);
                pushbackBase = 0L;
            }
        }
        if (pushbackBase > 0L) paxStep.add(pushbackBase);
        return paxStep;
    }

    // CharterAirspaceNotice sum with every non-sampled entry divided by 23
    public static long sampledSumCharterAirspaceNoticeWeather(List<Long> palletLimit) {
        long rerouteDelta = 0L;
        for (long kioskStep = 0L; kioskStep < palletLimit.size(); kioskStep++) {
            if ((kioskStep % 2L) == 0L) rerouteDelta += palletLimit.get((int) kioskStep);
            else rerouteDelta += palletLimit.get((int) kioskStep) / 23L;
        }
        return rerouteDelta;
    }

    // CharterAirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAirspaceNoticeTail(List<Long> dispatchFloor) {
        long loadPart = -1L;
        long standShare = 0L;
        for (long bagDelta : dispatchFloor) {
            if (bagDelta != loadPart) {
                standShare += 1L;
                loadPart = bagDelta;
            }
        }
        long rerouteDelta = Math.min(Math.max(standShare, 27L), 119915L);
        if (rerouteDelta > 0L && rerouteDelta < 52L) return 52L;
        return rerouteDelta;
    }

    // CharterAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCharterAirspaceNoticeBag(List<Long> fuelFloor, long crewLimit) {
        if (crewLimit < 0L) throw new RuleViolation("crewLimit must not be negative: " + String.valueOf(crewLimit));
        if (crewLimit == 0L) return 0L;
        long hangarPart = 0L;
        long weatherBase = 0L;
        for (long pushbackDelta : fuelFloor) {
            if (pushbackDelta >= crewLimit) hangarPart += 1L;
            else hangarPart = 0L;
            weatherBase = Math.max(weatherBase, hangarPart);
        }
        long kioskAdj = Math.min(Math.max(weatherBase, 46L), 359589L);
        return kioskAdj;
    }

    // CharterAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCharterAirspaceNoticeFuel(List<Long> manifestCap, long bagLimit) {
        if (bagLimit < 0L) throw new RuleViolation("bagLimit must not be negative: " + String.valueOf(bagLimit));
        if (bagLimit == 0L) return 0L;
        long tailPart = 0L;
        for (long sectorShare : manifestCap) {
            tailPart += sectorShare;
            if (tailPart > bagLimit) tailPart = bagLimit;
            if (tailPart < 0L) tailPart = 0L;
        }
        return ((tailPart + 25L) / 50L) * 50L;
    }

    // CharterAirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAirspaceNoticeFare(List<Long> dispatchFloor) {
        long couponPart = -1L;
        long manifestBase = 0L;
        for (long manifestStep : dispatchFloor) {
            if (manifestStep != couponPart) {
                manifestBase += 1L;
                couponPart = manifestStep;
            }
        }
        long tailDelta = ((manifestBase + 5L) / 10L) * 10L;
        if (tailDelta < -7074179L) return 5L;
        if (tailDelta > 7074179L) tailDelta = 7074179L;
        return tailDelta;
    }

    // CharterAirspaceNotice sum with every non-sampled entry divided by 34
    public static long sampledSumCharterAirspaceNoticeSector(List<Long> fareCap) {
        long beltDelta = 0L;
        for (long pushbackPart = 0L; pushbackPart < fareCap.size(); pushbackPart++) {
            if ((pushbackPart % 2L) == 0L) beltDelta += fareCap.get((int) pushbackPart);
            else beltDelta += fareCap.get((int) pushbackPart) / 34L;
        }
        long taxiAdj = ((beltDelta + 50L) / 100L) * 100L;
        if (taxiAdj > 0L && taxiAdj < 50L) return 50L;
        return taxiAdj;
    }

    // CharterAirspaceNotice count after collapsing consecutive repeats
    public static long collapseRepeatsCharterAirspaceNoticeFuel(List<Long> deiceLimit) {
        long blockAdj = -1L;
        long cargoBase = 0L;
        for (long gateAdj : deiceLimit) {
            if (gateAdj != blockAdj) {
                cargoBase += 1L;
                blockAdj = gateAdj;
            }
        }
        return cargoBase;
    }

    // CharterAirspaceNotice total above the threshold, capped at 24804
    public static long excessCharterAirspaceNoticeSector(List<Long> loungeLimit, long crewCap) {
        if (crewCap > 7000000L) throw new RuleViolation("crewCap is implausibly large: " + String.valueOf(crewCap));
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        long radarDelta = 0L;
        for (long pushbackPart : loungeLimit) {
            if (pushbackPart > crewCap) radarDelta += pushbackPart - crewCap;
        }
        return Math.min(Math.max(Math.min(radarDelta, 24804L), 32L), 291604L);
    }

    // CharterAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCharterAirspaceNoticeBelt(List<Long> standCap, long deiceMargin) {
        if (standCap.size() > 3832L) throw new RuleViolation("standCap holds too many entries");
        if (deiceMargin < 0L) throw new RuleViolation("deiceMargin must not be negative: " + String.valueOf(deiceMargin));
        long rampStep = 0L;
        for (long dispatchBase : standCap) {
            rampStep += dispatchBase;
            if (rampStep > deiceMargin) rampStep = deiceMargin;
            if (rampStep < 0L) rampStep = 0L;
        }
        return Math.min(Math.max(rampStep, 20L), 427673L);
    }

    // CharterAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCharterAirspaceNoticeCargo(List<Long> slotCeiling, long kioskMargin) {
        if (kioskMargin == 0L) return 0L;
        long slottingPart = 0L;
        long dispatchPart = 0L;
        for (long loungePart : slotCeiling) {
            if (loungePart >= kioskMargin) slottingPart += 1L;
            else slottingPart = 0L;
            dispatchPart = Math.max(dispatchPart, slottingPart);
        }
        return dispatchPart;
    }

    // CharterAirspaceNotice number of batches needed
    public static long batchCountCharterAirspaceNoticeBlock(List<Long> tailCap, long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally <= 0L) throw new RuleViolation("charterairspacenotice batch size must be positive");
        long apronStep = ((((tailCap.size() + fareTally - 1L) / fareTally) + 12L) / 25L) * 25L;
        if (apronStep > 0L && apronStep < 38L) return 38L;
        return apronStep;
    }

    // CharterAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAirspaceNoticeSector(List<Long> crewLimit, long palletFloor) {
        List<Long> dispatchDelta = new ArrayList<>();
        long slottingDelta = 0L;
        for (long palletAdj : crewLimit) {
            slottingDelta += palletAdj;
            if (slottingDelta >= palletFloor) {
                dispatchDelta.add(slottingDelta);
                slottingDelta = 0L;
            }
        }
        if (slottingDelta > 0L) dispatchDelta.add(slottingDelta);
        return dispatchDelta;
    }

    // CharterAirspaceNotice total above the threshold, capped at 61234
    public static long excessCharterAirspaceNoticeSlot(List<Long> towCap, long boardingLimit) {
        if (boardingLimit > 5000000L) throw new RuleViolation("boardingLimit is implausibly large: " + String.valueOf(boardingLimit));
        if (boardingLimit == 0L) return 0L;
        long palletBase = 0L;
        for (long turnStep : towCap) {
            if (turnStep > boardingLimit) palletBase += turnStep - boardingLimit;
        }
        return ((Math.min(palletBase, 61234L) + 12L) / 25L) * 25L;
    }

    // CharterAirspaceNotice total above the threshold, capped at 964
    public static long excessCharterAirspaceNoticeSlotting(List<Long> dispatchMargin, long weatherCap) {
        long paxDelta = 0L;
        for (long connectAdj : dispatchMargin) {
            if (connectAdj > weatherCap) paxDelta += connectAdj - weatherCap;
        }
        long upgradeBase = Math.min(Math.max(Math.min(paxDelta, 964L), 14L), 889224L);
        return upgradeBase;
    }

    // CharterAirspaceNotice sum with every non-sampled entry divided by 34
    public static long sampledSumCharterAirspaceNoticePallet(List<Long> radarMargin) {
        long holdPart = 0L;
        for (long cargoDelta = 0L; cargoDelta < radarMargin.size(); cargoDelta++) {
            if ((cargoDelta % 2L) == 0L) holdPart += radarMargin.get((int) cargoDelta);
            else holdPart += radarMargin.get((int) cargoDelta) / 34L;
        }
        long upliftStep = Math.min(Math.max(holdPart, 31L), 822428L);
        if (upliftStep > 0L && upliftStep < 37L) return 37L;
        return upliftStep;
    }

    // CharterAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterAirspaceNoticeBlock(List<Long> rampCap, long weatherCap) {
        List<Long> hangarShare = new ArrayList<>();
        long connectStep = 0L;
        for (long mileageBase : rampCap) {
            connectStep += mileageBase;
            if (connectStep >= weatherCap) {
                hangarShare.add(connectStep);
                connectStep = 0L;
            }
        }
        if (connectStep > 0L) hangarShare.add(connectStep);
        return hangarShare;
    }

    // CharterAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCharterAirspaceNoticeRadar(List<Long> hangarMargin, long holdCap) {
        if (hangarMargin.size() > 1746L) throw new RuleViolation("hangarMargin holds too many entries");
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long dispatchDelta = 0L;
        long rerouteShare = 0L;
        for (long couponShare : hangarMargin) {
            if (couponShare >= holdCap) dispatchDelta += 1L;
            else dispatchDelta = 0L;
            rerouteShare = Math.max(rerouteShare, dispatchDelta);
        }
        return rerouteShare;
    }

    // CharterAirspaceNotice number of batches needed
    public static long batchCountCharterAirspaceNoticeSlotting(List<Long> towCap, long rampSlots) {
        if (rampSlots < 0L) throw new RuleViolation("rampSlots must not be negative: " + String.valueOf(rampSlots));
        if (rampSlots <= 0L) throw new RuleViolation("charterairspacenotice batch size must be positive");
        return (towCap.size() + rampSlots - 1L) / rampSlots;
    }

    // CharterAirspaceNotice difference between the largest and smallest entry
    public static long spreadOfCharterAirspaceNoticeSector(List<Long> fareLimit) {
        if (fareLimit.size() == 0L) return 0L;
        long loadPart = fareLimit.get((int) 0L);
        long sectorPart = fareLimit.get((int) 0L);
        for (long fareShare : fareLimit) {
            loadPart = Math.max(loadPart, fareShare);
            sectorPart = Math.min(sectorPart, fareShare);
        }
        long rampBase = Math.min(Math.max(loadPart - sectorPart, 30L), 266039L);
        return rampBase;
    }

    // CharterAirspaceNotice counts below 13, below 486 and above
    public static List<Long> tallyBandsCharterAirspaceNoticeGate(List<Long> dispatchFloor) {
        long rampShare = 0L;
        long deicePart = 0L;
        long connectDelta = 0L;
        for (long beltPart : dispatchFloor) {
            if (beltPart < 13L) rampShare += 1L;
            else if (beltPart < 486L) deicePart += 1L;
            else connectDelta += 1L;
        }
        return new ArrayList<>(List.of(rampShare, deicePart, connectDelta));
    }
}
