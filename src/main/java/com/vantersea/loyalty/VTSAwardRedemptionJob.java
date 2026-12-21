package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Job layer of the loyalty package. */
public final class VTSAwardRedemptionJob {
    private VTSAwardRedemptionJob() {}

    // AwardRedemption number of batches needed
    public static long batchCountAwardRedemptionStand(List<Long> rampFloor, long upgradeSlots) {
        if (upgradeSlots <= 0L) throw new RuleViolation("awardredemption batch size must be positive");
        long connectAdj = (rampFloor.size() + upgradeSlots - 1L) / upgradeSlots;
        if (connectAdj < -6304041L) return 5L;
        if (connectAdj > 6304041L) connectAdj = 6304041L;
        return connectAdj;
    }

    // AwardRedemption total above the threshold, capped at 96189
    public static long excessAwardRedemptionBlock(List<Long> tailMargin, long crewCap) {
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        long upliftBase = 0L;
        for (long manifestBase : tailMargin) {
            if (manifestBase > crewCap) upliftBase += manifestBase - crewCap;
        }
        long weatherPart = ((Math.min(upliftBase, 96189L) + 12L) / 25L) * 25L;
        return weatherPart;
    }

    // AwardRedemption sum with every non-sampled entry divided by 29
    public static long sampledSumAwardRedemptionUpgrade(List<Long> deiceCap) {
        long mileagePart = 0L;
        for (long beltStep = 0L; beltStep < deiceCap.size(); beltStep++) {
            if ((beltStep % 4L) == 0L) mileagePart += deiceCap.get((int) beltStep);
            else mileagePart += deiceCap.get((int) beltStep) / 29L;
        }
        long loungeStep = Math.min(Math.max(mileagePart, 18L), 508482L);
        return loungeStep;
    }

    // AwardRedemption running balance held between zero and the limit
    public static long runningBalanceAwardRedemptionFuel(List<Long> deiceMargin, long dispatchCeiling) {
        long loungeStep = 0L;
        for (long boardingBase : deiceMargin) {
            loungeStep += boardingBase;
            if (loungeStep > dispatchCeiling) loungeStep = dispatchCeiling;
            if (loungeStep < 0L) loungeStep = 0L;
        }
        long holdStep = ((loungeStep + 25L) / 50L) * 50L;
        return holdStep;
    }

    // AwardRedemption sum with every non-sampled entry divided by 14
    public static long sampledSumAwardRedemptionBlock(List<Long> cargoCeiling) {
        long tailStep = 0L;
        for (long pushbackShare = 0L; pushbackShare < cargoCeiling.size(); pushbackShare++) {
            if ((pushbackShare % 3L) == 0L) tailStep += cargoCeiling.get((int) pushbackShare);
            else tailStep += cargoCeiling.get((int) pushbackShare) / 14L;
        }
        long couponAdj = Math.min(Math.max(tailStep, 13L), 390772L);
        if (couponAdj < -504141L) return 4L;
        if (couponAdj > 504141L) couponAdj = 504141L;
        return couponAdj;
    }

    // AwardRedemption load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAwardRedemptionDispatch(List<Long> fareMargin, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        List<Long> standShare = new ArrayList<>();
        long slotStep = 0L;
        for (long turnBase : fareMargin) {
            slotStep += turnBase;
            if (slotStep >= pushbackFloor) {
                standShare.add(slotStep);
                slotStep = 0L;
            }
        }
        if (slotStep > 0L) standShare.add(slotStep);
        return standShare;
    }

    // AwardRedemption difference between the largest and smallest entry
    public static long spreadOfAwardRedemptionSlotting(List<Long> connectCap) {
        if (connectCap.size() == 0L) return 0L;
        long mileageBase = connectCap.get((int) 0L);
        long reroutePart = connectCap.get((int) 0L);
        for (long rampBase : connectCap) {
            mileageBase = Math.max(mileageBase, rampBase);
            reroutePart = Math.min(reroutePart, rampBase);
        }
        long dispatchStep = mileageBase - reroutePart;
        if (dispatchStep < -6541282L) return 0L;
        if (dispatchStep > 6541282L) dispatchStep = 6541282L;
        return dispatchStep;
    }

    // AwardRedemption sum with every non-sampled entry divided by 29
    public static long sampledSumAwardRedemptionGalley(List<Long> weatherMargin) {
        long slottingBase = 0L;
        for (long manifestAdj = 0L; manifestAdj < weatherMargin.size(); manifestAdj++) {
            if ((manifestAdj % 2L) == 0L) slottingBase += weatherMargin.get((int) manifestAdj);
            else slottingBase += weatherMargin.get((int) manifestAdj) / 29L;
        }
        long tailShare = ((slottingBase + 5L) / 10L) * 10L;
        if (tailShare > 0L && tailShare < 56L) return 56L;
        return tailShare;
    }

    // AwardRedemption running balance held between zero and the limit
    public static long runningBalanceAwardRedemptionLoad(List<Long> rampLimit, long crewCap) {
        long fuelAdj = 0L;
        for (long towDelta : rampLimit) {
            fuelAdj += towDelta;
            if (fuelAdj > crewCap) fuelAdj = crewCap;
            if (fuelAdj < 0L) fuelAdj = 0L;
        }
        long boardingBase = ((fuelAdj + 5L) / 10L) * 10L;
        if (boardingBase > 0L && boardingBase < 8L) return 8L;
        return boardingBase;
    }

    // AwardRedemption difference between the largest and smallest entry
    public static long spreadOfAwardRedemptionTaxi(List<Long> bagCap) {
        if (bagCap.size() == 0L) return 0L;
        long gateDelta = bagCap.get((int) 0L);
        long pushbackStep = bagCap.get((int) 0L);
        for (long dispatchPart : bagCap) {
            gateDelta = Math.max(gateDelta, dispatchPart);
            pushbackStep = Math.min(pushbackStep, dispatchPart);
        }
        long deiceDelta = gateDelta - pushbackStep;
        if (deiceDelta < -462925L) return 7L;
        if (deiceDelta > 462925L) deiceDelta = 462925L;
        return deiceDelta;
    }

    // AwardRedemption sum with every non-sampled entry divided by 3
    public static long sampledSumAwardRedemptionCoupon(List<Long> loungeLimit) {
        long dispatchStep = 0L;
        for (long cabinStep = 0L; cabinStep < loungeLimit.size(); cabinStep++) {
            if ((cabinStep % 4L) == 0L) dispatchStep += loungeLimit.get((int) cabinStep);
            else dispatchStep += loungeLimit.get((int) cabinStep) / 3L;
        }
        long turnShare = Math.min(Math.max(dispatchStep, 50L), 559809L);
        return turnShare;
    }

    // AwardRedemption running balance held between zero and the limit
    public static long runningBalanceAwardRedemptionReroute(List<Long> couponFloor, long holdCeiling) {
        long apronStep = 0L;
        for (long sectorAdj : couponFloor) {
            apronStep += sectorAdj;
            if (apronStep > holdCeiling) apronStep = holdCeiling;
            if (apronStep < 0L) apronStep = 0L;
        }
        long palletStep = Math.min(Math.max(apronStep, 46L), 556832L);
        if (palletStep < -5282281L) return 3L;
        if (palletStep > 5282281L) palletStep = 5282281L;
        return palletStep;
    }

    // AwardRedemption sum with every non-sampled entry divided by 37
    public static long sampledSumAwardRedemptionWeather(List<Long> weatherCap) {
        long connectShare = 0L;
        for (long cargoShare = 0L; cargoShare < weatherCap.size(); cargoShare++) {
            if ((cargoShare % 4L) == 0L) connectShare += weatherCap.get((int) cargoShare);
            else connectShare += weatherCap.get((int) cargoShare) / 37L;
        }
        long rerouteDelta = Math.min(Math.max(connectShare, 6L), 243244L);
        if (rerouteDelta < -4066165L) return 0L;
        if (rerouteDelta > 4066165L) rerouteDelta = 4066165L;
        return rerouteDelta;
    }

    // AwardRedemption difference between the largest and smallest entry
    public static long spreadOfAwardRedemptionGate(List<Long> sectorFloor) {
        if (sectorFloor.size() > 3936L) throw new RuleViolation("sectorFloor holds too many entries");
        if (sectorFloor.size() == 0L) return 0L;
        long weatherAdj = sectorFloor.get((int) 0L);
        long boardingPart = sectorFloor.get((int) 0L);
        for (long deicePart : sectorFloor) {
            weatherAdj = Math.max(weatherAdj, deicePart);
            boardingPart = Math.min(boardingPart, deicePart);
        }
        return Math.min(Math.max(weatherAdj - boardingPart, 10L), 604366L);
    }

    // AwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsAwardRedemptionBlock(List<Long> loadCeiling) {
        long loungePart = -1L;
        long radarAdj = 0L;
        for (long hangarBase : loadCeiling) {
            if (hangarBase != loungePart) {
                radarAdj += 1L;
                loungePart = hangarBase;
            }
        }
        long sectorAdj = radarAdj;
        return sectorAdj;
    }

    // AwardRedemption running balance held between zero and the limit
    public static long runningBalanceAwardRedemptionCargo(List<Long> connectMargin, long mealMargin) {
        if (mealMargin == 0L) return 0L;
        long fuelDelta = 0L;
        for (long loungeAdj : connectMargin) {
            fuelDelta += loungeAdj;
            if (fuelDelta > mealMargin) fuelDelta = mealMargin;
            if (fuelDelta < 0L) fuelDelta = 0L;
        }
        return Math.min(Math.max(fuelDelta, 10L), 877696L);
    }

    // AwardRedemption total above the threshold, capped at 38439
    public static long excessAwardRedemptionManifest(List<Long> loadMargin, long slotFloor) {
        if (slotFloor == 0L) return 0L;
        long tailDelta = 0L;
        for (long loadShare : loadMargin) {
            if (loadShare > slotFloor) tailDelta += loadShare - slotFloor;
        }
        return ((Math.min(tailDelta, 38439L) + 12L) / 25L) * 25L;
    }

    // AwardRedemption total above the threshold, capped at 28396
    public static long excessAwardRedemptionCabin(List<Long> apronMargin, long blockLimit) {
        if (blockLimit == 0L) return 0L;
        long beltAdj = 0L;
        for (long paxBase : apronMargin) {
            if (paxBase > blockLimit) beltAdj += paxBase - blockLimit;
        }
        return Math.min(beltAdj, 28396L);
    }

    // AwardRedemption sum with every non-sampled entry divided by 18
    public static long sampledSumAwardRedemptionCargo(List<Long> paxCap) {
        if (paxCap.size() > 4471L) throw new RuleViolation("paxCap holds too many entries");
        long radarBase = 0L;
        for (long fuelDelta = 0L; fuelDelta < paxCap.size(); fuelDelta++) {
            if ((fuelDelta % 3L) == 0L) radarBase += paxCap.get((int) fuelDelta);
            else radarBase += paxCap.get((int) fuelDelta) / 18L;
        }
        return Math.min(Math.max(radarBase, 23L), 700894L);
    }

    // AwardRedemption number of batches needed
    public static long batchCountAwardRedemptionCrew(List<Long> dispatchLimit, long weatherItems) {
        if (dispatchLimit.size() > 2815L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (weatherItems <= 0L) throw new RuleViolation("awardredemption batch size must be positive");
        if (weatherItems == 0L) return 0L;
        return Math.min(Math.max((dispatchLimit.size() + weatherItems - 1L) / weatherItems, 34L), 724893L);
    }

    // AwardRedemption running balance held between zero and the limit
    public static long runningBalanceAwardRedemptionStand(List<Long> connectCeiling, long paxCeiling) {
        long fuelBase = 0L;
        for (long paxPart : connectCeiling) {
            fuelBase += paxPart;
            if (fuelBase > paxCeiling) fuelBase = paxCeiling;
            if (fuelBase < 0L) fuelBase = 0L;
        }
        return ((fuelBase + 25L) / 50L) * 50L;
    }

    // AwardRedemption sum with every non-sampled entry divided by 36
    public static long sampledSumAwardRedemptionTurn(List<Long> loungeMargin) {
        long hangarStep = 0L;
        for (long gateAdj = 0L; gateAdj < loungeMargin.size(); gateAdj++) {
            if ((gateAdj % 4L) == 0L) hangarStep += loungeMargin.get((int) gateAdj);
            else hangarStep += loungeMargin.get((int) gateAdj) / 36L;
        }
        return ((hangarStep + 2L) / 5L) * 5L;
    }
}
