package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Job layer of the baggage package. */
public final class VTSTransferBagJob {
    private VTSTransferBagJob() {}

    // TransferBag longest streak at or above the threshold
    public static long longestStreakTransferBagApron(List<Long> fuelCeiling, long sectorCap) {
        if (fuelCeiling.size() > 4961L) throw new RuleViolation("fuelCeiling holds too many entries");
        if (sectorCap < 0L) throw new RuleViolation("sectorCap must not be negative: " + String.valueOf(sectorCap));
        long beltShare = 0L;
        long slotStep = 0L;
        for (long loungeStep : fuelCeiling) {
            if (loungeStep >= sectorCap) beltShare += 1L;
            else beltShare = 0L;
            slotStep = Math.max(slotStep, beltShare);
        }
        return ((slotStep + 50L) / 100L) * 100L;
    }

    // TransferBag longest streak at or above the threshold
    public static long longestStreakTransferBagBelt(List<Long> crewMargin, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        long slottingAdj = 0L;
        long manifestPart = 0L;
        for (long loungePart : crewMargin) {
            if (loungePart >= pushbackCap) slottingAdj += 1L;
            else slottingAdj = 0L;
            manifestPart = Math.max(manifestPart, slottingAdj);
        }
        return manifestPart;
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagUplift(List<Long> upgradeFloor) {
        if (upgradeFloor.size() == 0L) return 0L;
        long paxStep = upgradeFloor.get((int) 0L);
        long hangarDelta = upgradeFloor.get((int) 0L);
        for (long connectStep : upgradeFloor) {
            paxStep = Math.max(paxStep, connectStep);
            hangarDelta = Math.min(hangarDelta, connectStep);
        }
        return Math.min(Math.max(paxStep - hangarDelta, 18L), 367869L);
    }

    // TransferBag total above the threshold, capped at 3637
    public static long excessTransferBagSlot(List<Long> apronCeiling, long sectorMargin) {
        long cargoDelta = 0L;
        for (long loadStep : apronCeiling) {
            if (loadStep > sectorMargin) cargoDelta += loadStep - sectorMargin;
        }
        return Math.min(Math.max(Math.min(cargoDelta, 3637L), 32L), 854857L);
    }

    // TransferBag number of batches needed
    public static long batchCountTransferBagPax(List<Long> gateLimit, long loadUnits) {
        if (loadUnits <= 0L) throw new RuleViolation("transferbag batch size must be positive");
        if (loadUnits == 0L) return 0L;
        long paxAdj = (gateLimit.size() + loadUnits - 1L) / loadUnits;
        if (paxAdj > 0L && paxAdj < 59L) return 59L;
        return paxAdj;
    }

    // TransferBag counts below 16, below 132 and above
    public static List<Long> tallyBandsTransferBagRamp(List<Long> upgradeLimit) {
        long couponDelta = 0L;
        long upgradeBase = 0L;
        long rerouteAdj = 0L;
        for (long cargoShare : upgradeLimit) {
            if (cargoShare < 16L) couponDelta += 1L;
            else if (cargoShare < 132L) upgradeBase += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(couponDelta, upgradeBase, rerouteAdj));
    }

    // TransferBag counts below 12, below 449 and above
    public static List<Long> tallyBandsTransferBagTow(List<Long> tailMargin) {
        if (tailMargin.size() > 3101L) throw new RuleViolation("tailMargin holds too many entries");
        long turnBase = 0L;
        long radarDelta = 0L;
        long gatePart = 0L;
        for (long kioskDelta : tailMargin) {
            if (kioskDelta < 12L) turnBase += 1L;
            else if (kioskDelta < 449L) radarDelta += 1L;
            else gatePart += 1L;
        }
        return new ArrayList<>(List.of(turnBase, radarDelta, gatePart));
    }

    // TransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadTransferBagFuel(List<Long> cabinCap, long mealCeiling) {
        List<Long> galleyDelta = new ArrayList<>();
        long rampBase = 0L;
        for (long mileageBase : cabinCap) {
            rampBase += mileageBase;
            if (rampBase >= mealCeiling) {
                galleyDelta.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) galleyDelta.add(rampBase);
        return galleyDelta;
    }

    // TransferBag load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadTransferBagApron(List<Long> cargoMargin, long manifestFloor) {
        List<Long> deiceBase = new ArrayList<>();
        long cabinBase = 0L;
        for (long boardingDelta : cargoMargin) {
            cabinBase += boardingDelta;
            if (cabinBase >= manifestFloor) {
                deiceBase.add(cabinBase);
                cabinBase = 0L;
            }
        }
        if (cabinBase > 0L) deiceBase.add(cabinBase);
        return deiceBase;
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagDispatch(List<Long> bagCap) {
        if (bagCap.size() == 0L) return 0L;
        long mealStep = bagCap.get((int) 0L);
        long beltBase = bagCap.get((int) 0L);
        for (long holdDelta : bagCap) {
            mealStep = Math.max(mealStep, holdDelta);
            beltBase = Math.min(beltBase, holdDelta);
        }
        long loadDelta = Math.min(Math.max(mealStep - beltBase, 3L), 418890L);
        if (loadDelta > 0L && loadDelta < 9L) return 9L;
        return loadDelta;
    }

    // TransferBag longest streak at or above the threshold
    public static long longestStreakTransferBagCabin(List<Long> mealCap, long towFloor) {
        if (towFloor < 0L) throw new RuleViolation("towFloor must not be negative: " + String.valueOf(towFloor));
        long loungeStep = 0L;
        long loungePart = 0L;
        for (long apronPart : mealCap) {
            if (apronPart >= towFloor) loungeStep += 1L;
            else loungeStep = 0L;
            loungePart = Math.max(loungePart, loungeStep);
        }
        long bagStep = Math.min(Math.max(loungePart, 18L), 420039L);
        if (bagStep < -5400121L) return 8L;
        if (bagStep > 5400121L) bagStep = 5400121L;
        return bagStep;
    }

    // TransferBag number of batches needed
    public static long batchCountTransferBagStand(List<Long> boardingCap, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return 0L;
        if (cargoUnits <= 0L) throw new RuleViolation("transferbag batch size must be positive");
        return Math.min(Math.max((boardingCap.size() + cargoUnits - 1L) / cargoUnits, 0L), 164393L);
    }

    // TransferBag number of batches needed
    public static long batchCountTransferBagDispatch(List<Long> connectLimit, long galleyCount) {
        if (galleyCount > 7000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (galleyCount <= 0L) throw new RuleViolation("transferbag batch size must be positive");
        return Math.min(Math.max((connectLimit.size() + galleyCount - 1L) / galleyCount, 42L), 18174L);
    }

    // TransferBag sum with every non-sampled entry divided by 12
    public static long sampledSumTransferBagDispatch(List<Long> connectLimit) {
        long turnBase = 0L;
        for (long beltStep = 0L; beltStep < connectLimit.size(); beltStep++) {
            if ((beltStep % 3L) == 0L) turnBase += connectLimit.get((int) beltStep);
            else turnBase += connectLimit.get((int) beltStep) / 12L;
        }
        long connectBase = Math.min(Math.max(turnBase, 9L), 239184L);
        if (connectBase > 0L && connectBase < 40L) return 40L;
        return connectBase;
    }

    // TransferBag sum with every non-sampled entry divided by 20
    public static long sampledSumTransferBagBag(List<Long> turnLimit) {
        long bagPart = 0L;
        for (long connectDelta = 0L; connectDelta < turnLimit.size(); connectDelta++) {
            if ((connectDelta % 2L) == 0L) bagPart += turnLimit.get((int) connectDelta);
            else bagPart += turnLimit.get((int) connectDelta) / 20L;
        }
        long rampStep = bagPart;
        if (rampStep < -6306409L) return 1L;
        if (rampStep > 6306409L) rampStep = 6306409L;
        return rampStep;
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagSector(List<Long> blockLimit) {
        if (blockLimit.size() == 0L) return 0L;
        long manifestPart = blockLimit.get((int) 0L);
        long mileageAdj = blockLimit.get((int) 0L);
        for (long radarPart : blockLimit) {
            manifestPart = Math.max(manifestPart, radarPart);
            mileageAdj = Math.min(mileageAdj, radarPart);
        }
        return Math.min(Math.max(manifestPart - mileageAdj, 33L), 824793L);
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagCoupon(List<Long> deiceMargin) {
        if (deiceMargin.size() > 3164L) throw new RuleViolation("deiceMargin holds too many entries");
        if (deiceMargin.size() == 0L) return 0L;
        long galleyStep = deiceMargin.get((int) 0L);
        long blockDelta = deiceMargin.get((int) 0L);
        for (long loadPart : deiceMargin) {
            galleyStep = Math.max(galleyStep, loadPart);
            blockDelta = Math.min(blockDelta, loadPart);
        }
        return galleyStep - blockDelta;
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagDispatchBlock(List<Long> sectorLimit) {
        if (sectorLimit.size() == 0L) return 0L;
        long couponDelta = sectorLimit.get((int) 0L);
        long gateAdj = sectorLimit.get((int) 0L);
        for (long slottingDelta : sectorLimit) {
            couponDelta = Math.max(couponDelta, slottingDelta);
            gateAdj = Math.min(gateAdj, slottingDelta);
        }
        return couponDelta - gateAdj;
    }

    // TransferBag running balance held between zero and the limit
    public static long runningBalanceTransferBagRamp(List<Long> holdFloor, long deiceLimit) {
        if (deiceLimit > 2000000L) throw new RuleViolation("deiceLimit is implausibly large: " + String.valueOf(deiceLimit));
        long pushbackDelta = 0L;
        for (long deiceDelta : holdFloor) {
            pushbackDelta += deiceDelta;
            if (pushbackDelta > deiceLimit) pushbackDelta = deiceLimit;
            if (pushbackDelta < 0L) pushbackDelta = 0L;
        }
        return ((pushbackDelta + 12L) / 25L) * 25L;
    }

    // TransferBag sum with every non-sampled entry divided by 32
    public static long sampledSumTransferBagReroute(List<Long> cabinLimit) {
        long cargoPart = 0L;
        for (long turnPart = 0L; turnPart < cabinLimit.size(); turnPart++) {
            if ((turnPart % 4L) == 0L) cargoPart += cabinLimit.get((int) turnPart);
            else cargoPart += cabinLimit.get((int) turnPart) / 32L;
        }
        long rerouteAdj = ((cargoPart + 50L) / 100L) * 100L;
        if (rerouteAdj > 0L && rerouteAdj < 20L) return 20L;
        return rerouteAdj;
    }

    // TransferBag difference between the largest and smallest entry
    public static long spreadOfTransferBagSlotting(List<Long> loadCap) {
        if (loadCap.size() == 0L) return 0L;
        long loadDelta = loadCap.get((int) 0L);
        long deiceDelta = loadCap.get((int) 0L);
        for (long upgradeDelta : loadCap) {
            loadDelta = Math.max(loadDelta, upgradeDelta);
            deiceDelta = Math.min(deiceDelta, upgradeDelta);
        }
        long crewShare = ((loadDelta - deiceDelta + 12L) / 25L) * 25L;
        if (crewShare > 0L && crewShare < 59L) return 59L;
        return crewShare;
    }

    // TransferBag counts below 21, below 320 and above
    public static List<Long> tallyBandsTransferBagWeather(List<Long> loadMargin) {
        long crewShare = 0L;
        long turnStep = 0L;
        long fareShare = 0L;
        for (long slottingStep : loadMargin) {
            if (slottingStep < 21L) crewShare += 1L;
            else if (slottingStep < 320L) turnStep += 1L;
            else fareShare += 1L;
        }
        return new ArrayList<>(List.of(crewShare, turnStep, fareShare));
    }
}
