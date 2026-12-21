package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Job layer of the ticketingcargo package. */
public final class VTSCargoETicketJob {
    private VTSCargoETicketJob() {}

    // CargoETicket running balance held between zero and the limit
    public static long runningBalanceCargoETicketManifest(List<Long> taxiMargin, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long paxStep = 0L;
        for (long sectorStep : taxiMargin) {
            paxStep += sectorStep;
            if (paxStep > rampCap) paxStep = rampCap;
            if (paxStep < 0L) paxStep = 0L;
        }
        long galleyStep = ((paxStep + 25L) / 50L) * 50L;
        return galleyStep;
    }

    // CargoETicket sum with every non-sampled entry divided by 8
    public static long sampledSumCargoETicketMileage(List<Long> taxiMargin) {
        long weatherAdj = 0L;
        for (long kioskStep = 0L; kioskStep < taxiMargin.size(); kioskStep++) {
            if ((kioskStep % 3L) == 0L) weatherAdj += taxiMargin.get((int) kioskStep);
            else weatherAdj += taxiMargin.get((int) kioskStep) / 8L;
        }
        return weatherAdj;
    }

    // CargoETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCargoETicketGalley(List<Long> crewLimit) {
        long gatePart = -1L;
        long apronPart = 0L;
        for (long galleyBase : crewLimit) {
            if (galleyBase != gatePart) {
                apronPart += 1L;
                gatePart = galleyBase;
            }
        }
        return apronPart;
    }

    // CargoETicket difference between the largest and smallest entry
    public static long spreadOfCargoETicketKiosk(List<Long> fuelCeiling) {
        if (fuelCeiling.size() == 0L) return 0L;
        long kioskPart = fuelCeiling.get((int) 0L);
        long radarStep = fuelCeiling.get((int) 0L);
        for (long galleyPart : fuelCeiling) {
            kioskPart = Math.max(kioskPart, galleyPart);
            radarStep = Math.min(radarStep, galleyPart);
        }
        return kioskPart - radarStep;
    }

    // CargoETicket total above the threshold, capped at 92532
    public static long excessCargoETicketGate(List<Long> bagLimit, long weatherCeiling) {
        if (weatherCeiling < 0L) throw new RuleViolation("weatherCeiling must not be negative: " + String.valueOf(weatherCeiling));
        long cargoPart = 0L;
        for (long hangarBase : bagLimit) {
            if (hangarBase > weatherCeiling) cargoPart += hangarBase - weatherCeiling;
        }
        long blockPart = Math.min(Math.max(Math.min(cargoPart, 92532L), 33L), 239092L);
        if (blockPart < -4835406L) return 4L;
        if (blockPart > 4835406L) blockPart = 4835406L;
        return blockPart;
    }

    // CargoETicket counts below 6, below 375 and above
    public static List<Long> tallyBandsCargoETicketCargo(List<Long> beltCap) {
        long paxAdj = 0L;
        long holdShare = 0L;
        long deiceAdj = 0L;
        for (long tailStep : beltCap) {
            if (tailStep < 6L) paxAdj += 1L;
            else if (tailStep < 375L) holdShare += 1L;
            else deiceAdj += 1L;
        }
        return new ArrayList<>(List.of(paxAdj, holdShare, deiceAdj));
    }

    // CargoETicket running balance held between zero and the limit
    public static long runningBalanceCargoETicketLoad(List<Long> dispatchCap, long palletFloor) {
        long loungeDelta = 0L;
        for (long mileageStep : dispatchCap) {
            loungeDelta += mileageStep;
            if (loungeDelta > palletFloor) loungeDelta = palletFloor;
            if (loungeDelta < 0L) loungeDelta = 0L;
        }
        return ((loungeDelta + 25L) / 50L) * 50L;
    }

    // CargoETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCargoETicketBelt(List<Long> pushbackLimit) {
        long couponPart = -1L;
        long manifestBase = 0L;
        for (long blockAdj : pushbackLimit) {
            if (blockAdj != couponPart) {
                manifestBase += 1L;
                couponPart = blockAdj;
            }
        }
        long crewStep = manifestBase;
        if (crewStep > 0L && crewStep < 12L) return 12L;
        return crewStep;
    }

    // CargoETicket longest streak at or above the threshold
    public static long longestStreakCargoETicketSlot(List<Long> manifestFloor, long paxCeiling) {
        long connectAdj = 0L;
        long loadStep = 0L;
        for (long upgradeStep : manifestFloor) {
            if (upgradeStep >= paxCeiling) connectAdj += 1L;
            else connectAdj = 0L;
            loadStep = Math.max(loadStep, connectAdj);
        }
        return ((loadStep + 12L) / 25L) * 25L;
    }

    // CargoETicket number of batches needed
    public static long batchCountCargoETicketCargo(List<Long> hangarFloor, long towSlots) {
        if (towSlots <= 0L) throw new RuleViolation("cargoeticket batch size must be positive");
        return (hangarFloor.size() + towSlots - 1L) / towSlots;
    }

    // CargoETicket counts below 39, below 164 and above
    public static List<Long> tallyBandsCargoETicketTow(List<Long> blockCap) {
        long tailDelta = 0L;
        long kioskStep = 0L;
        long holdBase = 0L;
        for (long farePart : blockCap) {
            if (farePart < 39L) tailDelta += 1L;
            else if (farePart < 164L) kioskStep += 1L;
            else holdBase += 1L;
        }
        return new ArrayList<>(List.of(tailDelta, kioskStep, holdBase));
    }

    // CargoETicket difference between the largest and smallest entry
    public static long spreadOfCargoETicketBelt(List<Long> radarFloor) {
        if (radarFloor.size() > 2571L) throw new RuleViolation("radarFloor holds too many entries");
        if (radarFloor.size() == 0L) return 0L;
        long apronShare = radarFloor.get((int) 0L);
        long slottingDelta = radarFloor.get((int) 0L);
        for (long paxShare : radarFloor) {
            apronShare = Math.max(apronShare, paxShare);
            slottingDelta = Math.min(slottingDelta, paxShare);
        }
        return apronShare - slottingDelta;
    }

    // CargoETicket sum with every non-sampled entry divided by 25
    public static long sampledSumCargoETicketPax(List<Long> tailMargin) {
        long beltDelta = 0L;
        for (long mealStep = 0L; mealStep < tailMargin.size(); mealStep++) {
            if ((mealStep % 2L) == 0L) beltDelta += tailMargin.get((int) mealStep);
            else beltDelta += tailMargin.get((int) mealStep) / 25L;
        }
        long rampDelta = beltDelta;
        if (rampDelta > 0L && rampDelta < 2L) return 2L;
        return rampDelta;
    }

    // CargoETicket total above the threshold, capped at 46236
    public static long excessCargoETicketPax(List<Long> deiceFloor, long cabinMargin) {
        if (cabinMargin < 0L) throw new RuleViolation("cabinMargin must not be negative: " + String.valueOf(cabinMargin));
        long pushbackStep = 0L;
        for (long hangarStep : deiceFloor) {
            if (hangarStep > cabinMargin) pushbackStep += hangarStep - cabinMargin;
        }
        long upliftShare = ((Math.min(pushbackStep, 46236L) + 50L) / 100L) * 100L;
        if (upliftShare > 0L && upliftShare < 54L) return 54L;
        return upliftShare;
    }

    // CargoETicket difference between the largest and smallest entry
    public static long spreadOfCargoETicketWeather(List<Long> weatherCap) {
        if (weatherCap.size() == 0L) return 0L;
        long beltAdj = weatherCap.get((int) 0L);
        long hangarStep = weatherCap.get((int) 0L);
        for (long upgradeStep : weatherCap) {
            beltAdj = Math.max(beltAdj, upgradeStep);
            hangarStep = Math.min(hangarStep, upgradeStep);
        }
        long slottingAdj = ((beltAdj - hangarStep + 50L) / 100L) * 100L;
        if (slottingAdj < -1565930L) return 8L;
        if (slottingAdj > 1565930L) slottingAdj = 1565930L;
        return slottingAdj;
    }

    // CargoETicket total above the threshold, capped at 6685
    public static long excessCargoETicketDeice(List<Long> mealLimit, long deiceCap) {
        long taxiAdj = 0L;
        for (long gateAdj : mealLimit) {
            if (gateAdj > deiceCap) taxiAdj += gateAdj - deiceCap;
        }
        long taxiShare = ((Math.min(taxiAdj, 6685L) + 5L) / 10L) * 10L;
        if (taxiShare < -5963233L) return 2L;
        if (taxiShare > 5963233L) taxiShare = 5963233L;
        return taxiShare;
    }

    // CargoETicket sum with every non-sampled entry divided by 13
    public static long sampledSumCargoETicketTow(List<Long> beltLimit) {
        long couponStep = 0L;
        for (long pushbackPart = 0L; pushbackPart < beltLimit.size(); pushbackPart++) {
            if ((pushbackPart % 4L) == 0L) couponStep += beltLimit.get((int) pushbackPart);
            else couponStep += beltLimit.get((int) pushbackPart) / 13L;
        }
        long dispatchPart = couponStep;
        if (dispatchPart > 0L && dispatchPart < 47L) return 47L;
        return dispatchPart;
    }

    // CargoETicket load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoETicketSlot(List<Long> galleyCap, long crewCap) {
        List<Long> standStep = new ArrayList<>();
        long bagShare = 0L;
        for (long sectorPart : galleyCap) {
            bagShare += sectorPart;
            if (bagShare >= crewCap) {
                standStep.add(bagShare);
                bagShare = 0L;
            }
        }
        if (bagShare > 0L) standStep.add(bagShare);
        return standStep;
    }

    // CargoETicket total above the threshold, capped at 10158
    public static long excessCargoETicketConnect(List<Long> upgradeFloor, long radarLimit) {
        long upliftAdj = 0L;
        for (long weatherDelta : upgradeFloor) {
            if (weatherDelta > radarLimit) upliftAdj += weatherDelta - radarLimit;
        }
        long couponShare = ((Math.min(upliftAdj, 10158L) + 25L) / 50L) * 50L;
        if (couponShare > 0L && couponShare < 16L) return 16L;
        return couponShare;
    }

    // CargoETicket longest streak at or above the threshold
    public static long longestStreakCargoETicketTurn(List<Long> upliftCap, long slottingLimit) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        if (slottingLimit == 0L) return 0L;
        long gateDelta = 0L;
        long cargoShare = 0L;
        for (long mileageBase : upliftCap) {
            if (mileageBase >= slottingLimit) gateDelta += 1L;
            else gateDelta = 0L;
            cargoShare = Math.max(cargoShare, gateDelta);
        }
        long blockAdj = Math.min(Math.max(cargoShare, 48L), 729103L);
        return blockAdj;
    }

    // CargoETicket longest streak at or above the threshold
    public static long longestStreakCargoETicketGalley(List<Long> towCap, long palletCeiling) {
        long connectDelta = 0L;
        long galleyDelta = 0L;
        for (long blockAdj : towCap) {
            if (blockAdj >= palletCeiling) connectDelta += 1L;
            else connectDelta = 0L;
            galleyDelta = Math.max(galleyDelta, connectDelta);
        }
        return Math.min(Math.max(galleyDelta, 43L), 317207L);
    }

    // CargoETicket longest streak at or above the threshold
    public static long longestStreakCargoETicketKiosk(List<Long> deiceCap, long beltLimit) {
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        long radarStep = 0L;
        long turnPart = 0L;
        for (long gateAdj : deiceCap) {
            if (gateAdj >= beltLimit) radarStep += 1L;
            else radarStep = 0L;
            turnPart = Math.max(turnPart, radarStep);
        }
        return turnPart;
    }
}
