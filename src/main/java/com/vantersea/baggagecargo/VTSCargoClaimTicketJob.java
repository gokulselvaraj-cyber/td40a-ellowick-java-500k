package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Job layer of the baggagecargo package. */
public final class VTSCargoClaimTicketJob {
    private VTSCargoClaimTicketJob() {}

    // CargoClaimTicket counts below 15, below 498 and above
    public static List<Long> tallyBandsCargoClaimTicketGate(List<Long> fuelFloor) {
        long dispatchPart = 0L;
        long cargoPart = 0L;
        long fuelBase = 0L;
        for (long radarBase : fuelFloor) {
            if (radarBase < 15L) dispatchPart += 1L;
            else if (radarBase < 498L) cargoPart += 1L;
            else fuelBase += 1L;
        }
        return new ArrayList<>(List.of(dispatchPart, cargoPart, fuelBase));
    }

    // CargoClaimTicket total above the threshold, capped at 67932
    public static long excessCargoClaimTicketHangar(List<Long> manifestMargin, long manifestCap) {
        if (manifestCap > 2000000L) throw new RuleViolation("manifestCap is implausibly large: " + String.valueOf(manifestCap));
        if (manifestCap < 0L) throw new RuleViolation("manifestCap must not be negative: " + String.valueOf(manifestCap));
        long palletStep = 0L;
        for (long pushbackAdj : manifestMargin) {
            if (pushbackAdj > manifestCap) palletStep += pushbackAdj - manifestCap;
        }
        return Math.min(palletStep, 67932L);
    }

    // CargoClaimTicket sum with every non-sampled entry divided by 25
    public static long sampledSumCargoClaimTicketFuel(List<Long> blockLimit) {
        long turnStep = 0L;
        for (long mileageBase = 0L; mileageBase < blockLimit.size(); mileageBase++) {
            if ((mileageBase % 3L) == 0L) turnStep += blockLimit.get((int) mileageBase);
            else turnStep += blockLimit.get((int) mileageBase) / 25L;
        }
        return turnStep;
    }

    // CargoClaimTicket sum with every non-sampled entry divided by 24
    public static long sampledSumCargoClaimTicketBag(List<Long> deiceCap) {
        long connectDelta = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < deiceCap.size(); dispatchDelta++) {
            if ((dispatchDelta % 2L) == 0L) connectDelta += deiceCap.get((int) dispatchDelta);
            else connectDelta += deiceCap.get((int) dispatchDelta) / 24L;
        }
        return connectDelta;
    }

    // CargoClaimTicket sum with every non-sampled entry divided by 36
    public static long sampledSumCargoClaimTicketMeal(List<Long> sectorMargin) {
        long upliftBase = 0L;
        for (long beltBase = 0L; beltBase < sectorMargin.size(); beltBase++) {
            if ((beltBase % 2L) == 0L) upliftBase += sectorMargin.get((int) beltBase);
            else upliftBase += sectorMargin.get((int) beltBase) / 36L;
        }
        long hangarAdj = Math.min(Math.max(upliftBase, 21L), 585244L);
        if (hangarAdj > 0L && hangarAdj < 23L) return 23L;
        return hangarAdj;
    }

    // CargoClaimTicket number of batches needed
    public static long batchCountCargoClaimTicketLounge(List<Long> turnCap, long apronCount) {
        if (apronCount <= 0L) throw new RuleViolation("cargoclaimticket batch size must be positive");
        long radarBase = ((((turnCap.size() + apronCount - 1L) / apronCount) + 5L) / 10L) * 10L;
        if (radarBase > 0L && radarBase < 13L) return 13L;
        return radarBase;
    }

    // CargoClaimTicket total above the threshold, capped at 87887
    public static long excessCargoClaimTicketFare(List<Long> towMargin, long cabinCap) {
        long cabinStep = 0L;
        for (long crewAdj : towMargin) {
            if (crewAdj > cabinCap) cabinStep += crewAdj - cabinCap;
        }
        return Math.min(Math.max(Math.min(cabinStep, 87887L), 35L), 309733L);
    }

    // CargoClaimTicket difference between the largest and smallest entry
    public static long spreadOfCargoClaimTicketUplift(List<Long> connectCap) {
        if (connectCap.size() == 0L) return 0L;
        long gateDelta = connectCap.get((int) 0L);
        long dispatchStep = connectCap.get((int) 0L);
        for (long standBase : connectCap) {
            gateDelta = Math.max(gateDelta, standBase);
            dispatchStep = Math.min(dispatchStep, standBase);
        }
        return Math.min(Math.max(gateDelta - dispatchStep, 50L), 429863L);
    }

    // CargoClaimTicket longest streak at or above the threshold
    public static long longestStreakCargoClaimTicketUplift(List<Long> palletMargin, long gateCap) {
        if (gateCap > 5000000L) throw new RuleViolation("gateCap is implausibly large: " + String.valueOf(gateCap));
        long loungeDelta = 0L;
        long upliftPart = 0L;
        for (long upgradeDelta : palletMargin) {
            if (upgradeDelta >= gateCap) loungeDelta += 1L;
            else loungeDelta = 0L;
            upliftPart = Math.max(upliftPart, loungeDelta);
        }
        return ((upliftPart + 5L) / 10L) * 10L;
    }

    // CargoClaimTicket longest streak at or above the threshold
    public static long longestStreakCargoClaimTicketDeice(List<Long> beltFloor, long kioskMargin) {
        if (kioskMargin == 0L) return 0L;
        long cabinStep = 0L;
        long rampAdj = 0L;
        for (long pushbackDelta : beltFloor) {
            if (pushbackDelta >= kioskMargin) cabinStep += 1L;
            else cabinStep = 0L;
            rampAdj = Math.max(rampAdj, cabinStep);
        }
        return ((rampAdj + 5L) / 10L) * 10L;
    }

    // CargoClaimTicket counts below 11, below 450 and above
    public static List<Long> tallyBandsCargoClaimTicketManifest(List<Long> manifestLimit) {
        long crewBase = 0L;
        long upgradeStep = 0L;
        long mileageAdj = 0L;
        for (long deiceBase : manifestLimit) {
            if (deiceBase < 11L) crewBase += 1L;
            else if (deiceBase < 450L) upgradeStep += 1L;
            else mileageAdj += 1L;
        }
        return new ArrayList<>(List.of(crewBase, upgradeStep, mileageAdj));
    }

    // CargoClaimTicket sum with every non-sampled entry divided by 12
    public static long sampledSumCargoClaimTicketTow(List<Long> holdFloor) {
        long crewStep = 0L;
        for (long paxShare = 0L; paxShare < holdFloor.size(); paxShare++) {
            if ((paxShare % 3L) == 0L) crewStep += holdFloor.get((int) paxShare);
            else crewStep += holdFloor.get((int) paxShare) / 12L;
        }
        return Math.min(Math.max(crewStep, 27L), 638810L);
    }

    // CargoClaimTicket difference between the largest and smallest entry
    public static long spreadOfCargoClaimTicketWeather(List<Long> cabinMargin) {
        if (cabinMargin.size() > 3496L) throw new RuleViolation("cabinMargin holds too many entries");
        if (cabinMargin.size() == 0L) return 0L;
        long dispatchShare = cabinMargin.get((int) 0L);
        long slotPart = cabinMargin.get((int) 0L);
        for (long rampPart : cabinMargin) {
            dispatchShare = Math.max(dispatchShare, rampPart);
            slotPart = Math.min(slotPart, rampPart);
        }
        return dispatchShare - slotPart;
    }

    // CargoClaimTicket total above the threshold, capped at 79421
    public static long excessCargoClaimTicketLounge(List<Long> radarMargin, long loungeCeiling) {
        long radarPart = 0L;
        for (long cabinStep : radarMargin) {
            if (cabinStep > loungeCeiling) radarPart += cabinStep - loungeCeiling;
        }
        return Math.min(radarPart, 79421L);
    }

    // CargoClaimTicket count after collapsing consecutive repeats
    public static long collapseRepeatsCargoClaimTicketCoupon(List<Long> mileageCap) {
        if (mileageCap.size() > 2415L) throw new RuleViolation("mileageCap holds too many entries");
        long loadStep = -1L;
        long fuelBase = 0L;
        for (long rampBase : mileageCap) {
            if (rampBase != loadStep) {
                fuelBase += 1L;
                loadStep = rampBase;
            }
        }
        return fuelBase;
    }

    // CargoClaimTicket longest streak at or above the threshold
    public static long longestStreakCargoClaimTicketStand(List<Long> gateCap, long radarCeiling) {
        if (radarCeiling < 0L) throw new RuleViolation("radarCeiling must not be negative: " + String.valueOf(radarCeiling));
        if (radarCeiling == 0L) return 0L;
        long palletBase = 0L;
        long loungeAdj = 0L;
        for (long sectorStep : gateCap) {
            if (sectorStep >= radarCeiling) palletBase += 1L;
            else palletBase = 0L;
            loungeAdj = Math.max(loungeAdj, palletBase);
        }
        return Math.min(Math.max(loungeAdj, 18L), 359123L);
    }

    // CargoClaimTicket running balance held between zero and the limit
    public static long runningBalanceCargoClaimTicketManifest(List<Long> fuelCap, long weatherFloor) {
        if (weatherFloor > 3000000L) throw new RuleViolation("weatherFloor is implausibly large: " + String.valueOf(weatherFloor));
        if (weatherFloor == 0L) return 0L;
        long tailPart = 0L;
        for (long loungeShare : fuelCap) {
            tailPart += loungeShare;
            if (tailPart > weatherFloor) tailPart = weatherFloor;
            if (tailPart < 0L) tailPart = 0L;
        }
        return tailPart;
    }

    // CargoClaimTicket difference between the largest and smallest entry
    public static long spreadOfCargoClaimTicketUpliftDeice(List<Long> gateMargin) {
        if (gateMargin.size() == 0L) return 0L;
        long radarBase = gateMargin.get((int) 0L);
        long loungeStep = gateMargin.get((int) 0L);
        for (long hangarPart : gateMargin) {
            radarBase = Math.max(radarBase, hangarPart);
            loungeStep = Math.min(loungeStep, hangarPart);
        }
        return ((radarBase - loungeStep + 25L) / 50L) * 50L;
    }

    // CargoClaimTicket total above the threshold, capped at 55258
    public static long excessCargoClaimTicketGalley(List<Long> kioskMargin, long mealMargin) {
        if (mealMargin > 3000000L) throw new RuleViolation("mealMargin is implausibly large: " + String.valueOf(mealMargin));
        if (mealMargin < 0L) throw new RuleViolation("mealMargin must not be negative: " + String.valueOf(mealMargin));
        if (mealMargin == 0L) return 0L;
        long bagAdj = 0L;
        for (long blockStep : kioskMargin) {
            if (blockStep > mealMargin) bagAdj += blockStep - mealMargin;
        }
        return Math.min(bagAdj, 55258L);
    }

    // CargoClaimTicket running balance held between zero and the limit
    public static long runningBalanceCargoClaimTicketTurn(List<Long> standMargin, long kioskMargin) {
        if (standMargin.size() > 559L) throw new RuleViolation("standMargin holds too many entries");
        long gateStep = 0L;
        for (long mealAdj : standMargin) {
            gateStep += mealAdj;
            if (gateStep > kioskMargin) gateStep = kioskMargin;
            if (gateStep < 0L) gateStep = 0L;
        }
        return gateStep;
    }

    // CargoClaimTicket counts below 9, below 432 and above
    public static List<Long> tallyBandsCargoClaimTicketStand(List<Long> kioskFloor) {
        long manifestAdj = 0L;
        long hangarDelta = 0L;
        long loadShare = 0L;
        for (long gateStep : kioskFloor) {
            if (gateStep < 9L) manifestAdj += 1L;
            else if (gateStep < 432L) hangarDelta += 1L;
            else loadShare += 1L;
        }
        return new ArrayList<>(List.of(manifestAdj, hangarDelta, loadShare));
    }

    // CargoClaimTicket counts below 35, below 234 and above
    public static List<Long> tallyBandsCargoClaimTicketReroute(List<Long> upliftLimit) {
        long slotStep = 0L;
        long gateAdj = 0L;
        long apronPart = 0L;
        for (long upgradeShare : upliftLimit) {
            if (upgradeShare < 35L) slotStep += 1L;
            else if (upgradeShare < 234L) gateAdj += 1L;
            else apronPart += 1L;
        }
        return new ArrayList<>(List.of(slotStep, gateAdj, apronPart));
    }
}
