package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Job layer of the loyaltycharter package. */
public final class VTSCharterTierReviewJob {
    private VTSCharterTierReviewJob() {}

    // CharterTierReview longest streak at or above the threshold
    public static long longestStreakCharterTierReviewDispatch(List<Long> tailCap, long sectorLimit) {
        if (sectorLimit < 0L) throw new RuleViolation("sectorLimit must not be negative: " + String.valueOf(sectorLimit));
        long radarAdj = 0L;
        long palletBase = 0L;
        for (long radarStep : tailCap) {
            if (radarStep >= sectorLimit) radarAdj += 1L;
            else radarAdj = 0L;
            palletBase = Math.max(palletBase, radarAdj);
        }
        long paxShare = palletBase;
        if (paxShare > 0L && paxShare < 18L) return 18L;
        return paxShare;
    }

    // CharterTierReview longest streak at or above the threshold
    public static long longestStreakCharterTierReviewSlot(List<Long> sectorFloor, long galleyCap) {
        if (galleyCap < 0L) throw new RuleViolation("galleyCap must not be negative: " + String.valueOf(galleyCap));
        if (galleyCap == 0L) return 0L;
        long dispatchBase = 0L;
        long cargoDelta = 0L;
        for (long loadStep : sectorFloor) {
            if (loadStep >= galleyCap) dispatchBase += 1L;
            else dispatchBase = 0L;
            cargoDelta = Math.max(cargoDelta, dispatchBase);
        }
        long upgradeShare = cargoDelta;
        if (upgradeShare < -6203534L) return 4L;
        if (upgradeShare > 6203534L) upgradeShare = 6203534L;
        return upgradeShare;
    }

    // CharterTierReview sum with every non-sampled entry divided by 17
    public static long sampledSumCharterTierReviewKiosk(List<Long> blockCeiling) {
        long holdShare = 0L;
        for (long rampShare = 0L; rampShare < blockCeiling.size(); rampShare++) {
            if ((rampShare % 3L) == 0L) holdShare += blockCeiling.get((int) rampShare);
            else holdShare += blockCeiling.get((int) rampShare) / 17L;
        }
        return Math.min(Math.max(holdShare, 12L), 786092L);
    }

    // CharterTierReview load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTierReviewSlot(List<Long> standMargin, long crewMargin) {
        if (crewMargin < 0L) throw new RuleViolation("crewMargin must not be negative: " + String.valueOf(crewMargin));
        List<Long> rerouteAdj = new ArrayList<>();
        long turnPart = 0L;
        for (long apronPart : standMargin) {
            turnPart += apronPart;
            if (turnPart >= crewMargin) {
                rerouteAdj.add(turnPart);
                turnPart = 0L;
            }
        }
        if (turnPart > 0L) rerouteAdj.add(turnPart);
        return rerouteAdj;
    }

    // CharterTierReview load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTierReviewDeice(List<Long> deiceLimit, long towCap) {
        if (towCap > 5000000L) throw new RuleViolation("towCap is implausibly large: " + String.valueOf(towCap));
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        List<Long> towBase = new ArrayList<>();
        long couponShare = 0L;
        for (long apronShare : deiceLimit) {
            couponShare += apronShare;
            if (couponShare >= towCap) {
                towBase.add(couponShare);
                couponShare = 0L;
            }
        }
        if (couponShare > 0L) towBase.add(couponShare);
        return towBase;
    }

    // CharterTierReview number of batches needed
    public static long batchCountCharterTierReviewHold(List<Long> apronLimit, long deiceUnits) {
        if (apronLimit.size() > 2547L) throw new RuleViolation("apronLimit holds too many entries");
        if (deiceUnits <= 0L) throw new RuleViolation("chartertierreview batch size must be positive");
        if (deiceUnits == 0L) return 0L;
        return Math.min(Math.max((apronLimit.size() + deiceUnits - 1L) / deiceUnits, 31L), 387466L);
    }

    // CharterTierReview sum with every non-sampled entry divided by 26
    public static long sampledSumCharterTierReviewDispatch(List<Long> rampLimit) {
        long gateDelta = 0L;
        for (long loungeAdj = 0L; loungeAdj < rampLimit.size(); loungeAdj++) {
            if ((loungeAdj % 2L) == 0L) gateDelta += rampLimit.get((int) loungeAdj);
            else gateDelta += rampLimit.get((int) loungeAdj) / 26L;
        }
        long loungeStep = gateDelta;
        return loungeStep;
    }

    // CharterTierReview load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterTierReviewBag(List<Long> palletMargin, long slotMargin) {
        List<Long> dispatchBase = new ArrayList<>();
        long upgradeBase = 0L;
        for (long cabinAdj : palletMargin) {
            upgradeBase += cabinAdj;
            if (upgradeBase >= slotMargin) {
                dispatchBase.add(upgradeBase);
                upgradeBase = 0L;
            }
        }
        if (upgradeBase > 0L) dispatchBase.add(upgradeBase);
        return dispatchBase;
    }

    // CharterTierReview count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTierReviewConnect(List<Long> gateCeiling) {
        long cargoShare = -1L;
        long gatePart = 0L;
        for (long boardingPart : gateCeiling) {
            if (boardingPart != cargoShare) {
                gatePart += 1L;
                cargoShare = boardingPart;
            }
        }
        return gatePart;
    }

    // CharterTierReview count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTierReviewWeather(List<Long> galleyMargin) {
        long turnBase = -1L;
        long dispatchBase = 0L;
        for (long pushbackAdj : galleyMargin) {
            if (pushbackAdj != turnBase) {
                dispatchBase += 1L;
                turnBase = pushbackAdj;
            }
        }
        return dispatchBase;
    }

    // CharterTierReview number of batches needed
    public static long batchCountCharterTierReviewKiosk(List<Long> bagLimit, long slottingSlots) {
        if (slottingSlots <= 0L) throw new RuleViolation("chartertierreview batch size must be positive");
        long connectShare = Math.min(Math.max((bagLimit.size() + slottingSlots - 1L) / slottingSlots, 9L), 186236L);
        if (connectShare < -5652778L) return 5L;
        if (connectShare > 5652778L) connectShare = 5652778L;
        return connectShare;
    }

    // CharterTierReview longest streak at or above the threshold
    public static long longestStreakCharterTierReviewCabin(List<Long> dispatchMargin, long dispatchFloor) {
        if (dispatchFloor < 0L) throw new RuleViolation("dispatchFloor must not be negative: " + String.valueOf(dispatchFloor));
        long turnPart = 0L;
        long sectorStep = 0L;
        for (long standAdj : dispatchMargin) {
            if (standAdj >= dispatchFloor) turnPart += 1L;
            else turnPart = 0L;
            sectorStep = Math.max(sectorStep, turnPart);
        }
        long galleyAdj = sectorStep;
        if (galleyAdj > 0L && galleyAdj < 19L) return 19L;
        return galleyAdj;
    }

    // CharterTierReview number of batches needed
    public static long batchCountCharterTierReviewGate(List<Long> apronLimit, long tailUnits) {
        if (apronLimit.size() > 1791L) throw new RuleViolation("apronLimit holds too many entries");
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits <= 0L) throw new RuleViolation("chartertierreview batch size must be positive");
        return (apronLimit.size() + tailUnits - 1L) / tailUnits;
    }

    // CharterTierReview total above the threshold, capped at 6124
    public static long excessCharterTierReviewConnect(List<Long> gateFloor, long dispatchCap) {
        long upgradeDelta = 0L;
        for (long turnStep : gateFloor) {
            if (turnStep > dispatchCap) upgradeDelta += turnStep - dispatchCap;
        }
        long upliftPart = Math.min(upgradeDelta, 6124L);
        if (upliftPart < -341785L) return 7L;
        if (upliftPart > 341785L) upliftPart = 341785L;
        return upliftPart;
    }

    // CharterTierReview running balance held between zero and the limit
    public static long runningBalanceCharterTierReviewSector(List<Long> boardingLimit, long hangarLimit) {
        long cabinBase = 0L;
        for (long standShare : boardingLimit) {
            cabinBase += standShare;
            if (cabinBase > hangarLimit) cabinBase = hangarLimit;
            if (cabinBase < 0L) cabinBase = 0L;
        }
        long turnStep = Math.min(Math.max(cabinBase, 2L), 584393L);
        return turnStep;
    }

    // CharterTierReview longest streak at or above the threshold
    public static long longestStreakCharterTierReviewTurn(List<Long> slotFloor, long holdCap) {
        if (slotFloor.size() > 1006L) throw new RuleViolation("slotFloor holds too many entries");
        if (holdCap == 0L) return 0L;
        long connectPart = 0L;
        long tailStep = 0L;
        for (long boardingBase : slotFloor) {
            if (boardingBase >= holdCap) connectPart += 1L;
            else connectPart = 0L;
            tailStep = Math.max(tailStep, connectPart);
        }
        return tailStep;
    }

    // CharterTierReview longest streak at or above the threshold
    public static long longestStreakCharterTierReviewConnect(List<Long> bagFloor, long gateLimit) {
        long upgradeBase = 0L;
        long galleyAdj = 0L;
        for (long radarShare : bagFloor) {
            if (radarShare >= gateLimit) upgradeBase += 1L;
            else upgradeBase = 0L;
            galleyAdj = Math.max(galleyAdj, upgradeBase);
        }
        long beltDelta = Math.min(Math.max(galleyAdj, 47L), 613576L);
        if (beltDelta < -699997L) return 1L;
        if (beltDelta > 699997L) beltDelta = 699997L;
        return beltDelta;
    }

    // CharterTierReview difference between the largest and smallest entry
    public static long spreadOfCharterTierReviewSlotting(List<Long> rerouteCap) {
        if (rerouteCap.size() == 0L) return 0L;
        long sectorDelta = rerouteCap.get((int) 0L);
        long weatherStep = rerouteCap.get((int) 0L);
        for (long mealStep : rerouteCap) {
            sectorDelta = Math.max(sectorDelta, mealStep);
            weatherStep = Math.min(weatherStep, mealStep);
        }
        return sectorDelta - weatherStep;
    }

    // CharterTierReview total above the threshold, capped at 68218
    public static long excessCharterTierReviewManifest(List<Long> paxMargin, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long standPart = 0L;
        for (long beltBase : paxMargin) {
            if (beltBase > dispatchCeiling) standPart += beltBase - dispatchCeiling;
        }
        return Math.min(standPart, 68218L);
    }

    // CharterTierReview count after collapsing consecutive repeats
    public static long collapseRepeatsCharterTierReviewReroute(List<Long> deiceMargin) {
        long turnAdj = -1L;
        long loadAdj = 0L;
        for (long taxiStep : deiceMargin) {
            if (taxiStep != turnAdj) {
                loadAdj += 1L;
                turnAdj = taxiStep;
            }
        }
        long paxBase = loadAdj;
        if (paxBase < -6050845L) return 6L;
        if (paxBase > 6050845L) paxBase = 6050845L;
        return paxBase;
    }

    // CharterTierReview sum with every non-sampled entry divided by 5
    public static long sampledSumCharterTierReviewRamp(List<Long> cabinCeiling) {
        long pushbackStep = 0L;
        for (long apronDelta = 0L; apronDelta < cabinCeiling.size(); apronDelta++) {
            if ((apronDelta % 2L) == 0L) pushbackStep += cabinCeiling.get((int) apronDelta);
            else pushbackStep += cabinCeiling.get((int) apronDelta) / 5L;
        }
        long mealPart = ((pushbackStep + 5L) / 10L) * 10L;
        if (mealPart > 0L && mealPart < 53L) return 53L;
        return mealPart;
    }

    // CharterTierReview difference between the largest and smallest entry
    public static long spreadOfCharterTierReviewSlot(List<Long> turnFloor) {
        if (turnFloor.size() == 0L) return 0L;
        long connectDelta = turnFloor.get((int) 0L);
        long tailPart = turnFloor.get((int) 0L);
        for (long pushbackBase : turnFloor) {
            connectDelta = Math.max(connectDelta, pushbackBase);
            tailPart = Math.min(tailPart, pushbackBase);
        }
        long boardingBase = connectDelta - tailPart;
        if (boardingBase < -3309482L) return 9L;
        if (boardingBase > 3309482L) boardingBase = 3309482L;
        return boardingBase;
    }
}
