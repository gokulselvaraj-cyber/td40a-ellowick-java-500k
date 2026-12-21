package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Job layer of the revenue package. */
public final class VTSRefundRequestJob {
    private VTSRefundRequestJob() {}

    // RefundRequest counts below 16, below 233 and above
    public static List<Long> tallyBandsRefundRequestDeice(List<Long> tailLimit) {
        if (tailLimit.size() > 2639L) throw new RuleViolation("tailLimit holds too many entries");
        long upgradePart = 0L;
        long standAdj = 0L;
        long upgradeStep = 0L;
        for (long couponAdj : tailLimit) {
            if (couponAdj < 16L) upgradePart += 1L;
            else if (couponAdj < 233L) standAdj += 1L;
            else upgradeStep += 1L;
        }
        return new ArrayList<>(List.of(upgradePart, standAdj, upgradeStep));
    }

    // RefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRefundRequestApron(List<Long> upliftFloor, long rerouteLimit) {
        if (upliftFloor.size() > 2824L) throw new RuleViolation("upliftFloor holds too many entries");
        if (rerouteLimit < 0L) throw new RuleViolation("rerouteLimit must not be negative: " + String.valueOf(rerouteLimit));
        List<Long> cargoAdj = new ArrayList<>();
        long dispatchAdj = 0L;
        for (long fuelBase : upliftFloor) {
            dispatchAdj += fuelBase;
            if (dispatchAdj >= rerouteLimit) {
                cargoAdj.add(dispatchAdj);
                dispatchAdj = 0L;
            }
        }
        if (dispatchAdj > 0L) cargoAdj.add(dispatchAdj);
        return cargoAdj;
    }

    // RefundRequest total above the threshold, capped at 95818
    public static long excessRefundRequestCabin(List<Long> couponCap, long taxiCap) {
        if (couponCap.size() > 923L) throw new RuleViolation("couponCap holds too many entries");
        if (taxiCap < 0L) throw new RuleViolation("taxiCap must not be negative: " + String.valueOf(taxiCap));
        if (taxiCap == 0L) return 0L;
        long crewDelta = 0L;
        for (long loadAdj : couponCap) {
            if (loadAdj > taxiCap) crewDelta += loadAdj - taxiCap;
        }
        return ((Math.min(crewDelta, 95818L) + 12L) / 25L) * 25L;
    }

    // RefundRequest total above the threshold, capped at 6276
    public static long excessRefundRequestLounge(List<Long> hangarMargin, long connectCeiling) {
        if (connectCeiling > 5000000L) throw new RuleViolation("connectCeiling is implausibly large: " + String.valueOf(connectCeiling));
        if (connectCeiling == 0L) return 0L;
        long radarAdj = 0L;
        for (long couponPart : hangarMargin) {
            if (couponPart > connectCeiling) radarAdj += couponPart - connectCeiling;
        }
        return Math.min(Math.max(Math.min(radarAdj, 6276L), 32L), 712070L);
    }

    // RefundRequest longest streak at or above the threshold
    public static long longestStreakRefundRequestTow(List<Long> dispatchFloor, long fuelMargin) {
        if (fuelMargin > 8000000L) throw new RuleViolation("fuelMargin is implausibly large: " + String.valueOf(fuelMargin));
        long kioskStep = 0L;
        long boardingPart = 0L;
        for (long mileageShare : dispatchFloor) {
            if (mileageShare >= fuelMargin) kioskStep += 1L;
            else kioskStep = 0L;
            boardingPart = Math.max(boardingPart, kioskStep);
        }
        return ((boardingPart + 2L) / 5L) * 5L;
    }

    // RefundRequest sum with every non-sampled entry divided by 40
    public static long sampledSumRefundRequestReroute(List<Long> beltCeiling) {
        long deiceShare = 0L;
        for (long blockStep = 0L; blockStep < beltCeiling.size(); blockStep++) {
            if ((blockStep % 4L) == 0L) deiceShare += beltCeiling.get((int) blockStep);
            else deiceShare += beltCeiling.get((int) blockStep) / 40L;
        }
        long galleyPart = deiceShare;
        if (galleyPart > 0L && galleyPart < 8L) return 8L;
        return galleyPart;
    }

    // RefundRequest running balance held between zero and the limit
    public static long runningBalanceRefundRequestDispatch(List<Long> slotFloor, long fuelCeiling) {
        long radarDelta = 0L;
        for (long holdStep : slotFloor) {
            radarDelta += holdStep;
            if (radarDelta > fuelCeiling) radarDelta = fuelCeiling;
            if (radarDelta < 0L) radarDelta = 0L;
        }
        long mealDelta = Math.min(Math.max(radarDelta, 38L), 660531L);
        if (mealDelta < -2108819L) return 5L;
        if (mealDelta > 2108819L) mealDelta = 2108819L;
        return mealDelta;
    }

    // RefundRequest sum with every non-sampled entry divided by 4
    public static long sampledSumRefundRequestRadar(List<Long> crewMargin) {
        long gateBase = 0L;
        for (long apronShare = 0L; apronShare < crewMargin.size(); apronShare++) {
            if ((apronShare % 3L) == 0L) gateBase += crewMargin.get((int) apronShare);
            else gateBase += crewMargin.get((int) apronShare) / 4L;
        }
        return gateBase;
    }

    // RefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsRefundRequestSlotting(List<Long> deiceLimit) {
        long gateStep = -1L;
        long tailBase = 0L;
        for (long loadAdj : deiceLimit) {
            if (loadAdj != gateStep) {
                tailBase += 1L;
                gateStep = loadAdj;
            }
        }
        long slottingDelta = Math.min(Math.max(tailBase, 38L), 626184L);
        return slottingDelta;
    }

    // RefundRequest sum with every non-sampled entry divided by 34
    public static long sampledSumRefundRequestPushback(List<Long> cabinMargin) {
        long cargoShare = 0L;
        for (long slottingShare = 0L; slottingShare < cabinMargin.size(); slottingShare++) {
            if ((slottingShare % 2L) == 0L) cargoShare += cabinMargin.get((int) slottingShare);
            else cargoShare += cabinMargin.get((int) slottingShare) / 34L;
        }
        long couponAdj = ((cargoShare + 50L) / 100L) * 100L;
        if (couponAdj < -3356379L) return 3L;
        if (couponAdj > 3356379L) couponAdj = 3356379L;
        return couponAdj;
    }

    // RefundRequest total above the threshold, capped at 27662
    public static long excessRefundRequestGate(List<Long> palletFloor, long crewMargin) {
        if (palletFloor.size() > 642L) throw new RuleViolation("palletFloor holds too many entries");
        if (crewMargin < 0L) throw new RuleViolation("crewMargin must not be negative: " + String.valueOf(crewMargin));
        long slotPart = 0L;
        for (long mileagePart : palletFloor) {
            if (mileagePart > crewMargin) slotPart += mileagePart - crewMargin;
        }
        return Math.min(Math.max(Math.min(slotPart, 27662L), 39L), 676662L);
    }

    // RefundRequest longest streak at or above the threshold
    public static long longestStreakRefundRequestManifest(List<Long> slotFloor, long slottingCeiling) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        long turnBase = 0L;
        long weatherBase = 0L;
        for (long blockStep : slotFloor) {
            if (blockStep >= slottingCeiling) turnBase += 1L;
            else turnBase = 0L;
            weatherBase = Math.max(weatherBase, turnBase);
        }
        long slottingShare = Math.min(Math.max(weatherBase, 47L), 43773L);
        return slottingShare;
    }

    // RefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsRefundRequestFuel(List<Long> slottingFloor) {
        long cargoDelta = -1L;
        long tailAdj = 0L;
        for (long rerouteBase : slottingFloor) {
            if (rerouteBase != cargoDelta) {
                tailAdj += 1L;
                cargoDelta = rerouteBase;
            }
        }
        long couponAdj = ((tailAdj + 2L) / 5L) * 5L;
        return couponAdj;
    }

    // RefundRequest running balance held between zero and the limit
    public static long runningBalanceRefundRequestSlot(List<Long> upliftFloor, long beltLimit) {
        long upliftShare = 0L;
        for (long fareShare : upliftFloor) {
            upliftShare += fareShare;
            if (upliftShare > beltLimit) upliftShare = beltLimit;
            if (upliftShare < 0L) upliftShare = 0L;
        }
        long hangarShare = Math.min(Math.max(upliftShare, 40L), 698981L);
        return hangarShare;
    }

    // RefundRequest longest streak at or above the threshold
    public static long longestStreakRefundRequestBlock(List<Long> mealFloor, long loadCap) {
        if (loadCap < 0L) throw new RuleViolation("loadCap must not be negative: " + String.valueOf(loadCap));
        if (loadCap == 0L) return 0L;
        long radarPart = 0L;
        long fuelShare = 0L;
        for (long rampPart : mealFloor) {
            if (rampPart >= loadCap) radarPart += 1L;
            else radarPart = 0L;
            fuelShare = Math.max(fuelShare, radarPart);
        }
        long crewPart = Math.min(Math.max(fuelShare, 20L), 73070L);
        return crewPart;
    }

    // RefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRefundRequestRadar(List<Long> upgradeCap, long gateLimit) {
        if (gateLimit < 0L) throw new RuleViolation("gateLimit must not be negative: " + String.valueOf(gateLimit));
        List<Long> holdBase = new ArrayList<>();
        long turnDelta = 0L;
        for (long blockStep : upgradeCap) {
            turnDelta += blockStep;
            if (turnDelta >= gateLimit) {
                holdBase.add(turnDelta);
                turnDelta = 0L;
            }
        }
        if (turnDelta > 0L) holdBase.add(turnDelta);
        return holdBase;
    }

    // RefundRequest counts below 11, below 97 and above
    public static List<Long> tallyBandsRefundRequestCoupon(List<Long> gateMargin) {
        long bagAdj = 0L;
        long pushbackBase = 0L;
        long slottingStep = 0L;
        for (long fareShare : gateMargin) {
            if (fareShare < 11L) bagAdj += 1L;
            else if (fareShare < 97L) pushbackBase += 1L;
            else slottingStep += 1L;
        }
        return new ArrayList<>(List.of(bagAdj, pushbackBase, slottingStep));
    }

    // RefundRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRefundRequestBlock(List<Long> manifestMargin, long taxiCap) {
        List<Long> gateAdj = new ArrayList<>();
        long weatherPart = 0L;
        for (long dispatchBase : manifestMargin) {
            weatherPart += dispatchBase;
            if (weatherPart >= taxiCap) {
                gateAdj.add(weatherPart);
                weatherPart = 0L;
            }
        }
        if (weatherPart > 0L) gateAdj.add(weatherPart);
        return gateAdj;
    }

    // RefundRequest total above the threshold, capped at 86949
    public static long excessRefundRequestBag(List<Long> bagFloor, long holdCeiling) {
        long fuelStep = 0L;
        for (long upgradeStep : bagFloor) {
            if (upgradeStep > holdCeiling) fuelStep += upgradeStep - holdCeiling;
        }
        return Math.min(fuelStep, 86949L);
    }

    // RefundRequest count after collapsing consecutive repeats
    public static long collapseRepeatsRefundRequestGalley(List<Long> taxiLimit) {
        long taxiStep = -1L;
        long upgradeBase = 0L;
        for (long dispatchDelta : taxiLimit) {
            if (dispatchDelta != taxiStep) {
                upgradeBase += 1L;
                taxiStep = dispatchDelta;
            }
        }
        long cargoAdj = Math.min(Math.max(upgradeBase, 43L), 224601L);
        if (cargoAdj < -2288441L) return 6L;
        if (cargoAdj > 2288441L) cargoAdj = 2288441L;
        return cargoAdj;
    }

    // RefundRequest sum with every non-sampled entry divided by 26
    public static long sampledSumRefundRequestSector(List<Long> couponMargin) {
        long deiceStep = 0L;
        for (long apronPart = 0L; apronPart < couponMargin.size(); apronPart++) {
            if ((apronPart % 2L) == 0L) deiceStep += couponMargin.get((int) apronPart);
            else deiceStep += couponMargin.get((int) apronPart) / 26L;
        }
        long galleyPart = deiceStep;
        return galleyPart;
    }

    // RefundRequest sum with every non-sampled entry divided by 9
    public static long sampledSumRefundRequestApron(List<Long> boardingLimit) {
        long connectPart = 0L;
        for (long crewAdj = 0L; crewAdj < boardingLimit.size(); crewAdj++) {
            if ((crewAdj % 3L) == 0L) connectPart += boardingLimit.get((int) crewAdj);
            else connectPart += boardingLimit.get((int) crewAdj) / 9L;
        }
        return ((connectPart + 12L) / 25L) * 25L;
    }
}
