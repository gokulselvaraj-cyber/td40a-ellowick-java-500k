package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Job layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleJob {
    private VTSCargoAncillarySaleJob() {}

    // CargoAncillarySale longest streak at or above the threshold
    public static long longestStreakCargoAncillarySaleLoad(List<Long> towMargin, long crewCeiling) {
        if (crewCeiling < 0L) throw new RuleViolation("crewCeiling must not be negative: " + String.valueOf(crewCeiling));
        long rampDelta = 0L;
        long mileageStep = 0L;
        for (long apronAdj : towMargin) {
            if (apronAdj >= crewCeiling) rampDelta += 1L;
            else rampDelta = 0L;
            mileageStep = Math.max(mileageStep, rampDelta);
        }
        long dispatchPart = Math.min(Math.max(mileageStep, 24L), 880922L);
        if (dispatchPart > 0L && dispatchPart < 39L) return 39L;
        return dispatchPart;
    }

    // CargoAncillarySale difference between the largest and smallest entry
    public static long spreadOfCargoAncillarySaleSector(List<Long> mealMargin) {
        if (mealMargin.size() == 0L) return 0L;
        long mealBase = mealMargin.get((int) 0L);
        long palletStep = mealMargin.get((int) 0L);
        for (long deiceStep : mealMargin) {
            mealBase = Math.max(mealBase, deiceStep);
            palletStep = Math.min(palletStep, deiceStep);
        }
        return mealBase - palletStep;
    }

    // CargoAncillarySale sum with every non-sampled entry divided by 23
    public static long sampledSumCargoAncillarySaleFuel(List<Long> deiceCeiling) {
        long cargoBase = 0L;
        for (long upgradeBase = 0L; upgradeBase < deiceCeiling.size(); upgradeBase++) {
            if ((upgradeBase % 2L) == 0L) cargoBase += deiceCeiling.get((int) upgradeBase);
            else cargoBase += deiceCeiling.get((int) upgradeBase) / 23L;
        }
        long holdDelta = cargoBase;
        if (holdDelta > 0L && holdDelta < 33L) return 33L;
        return holdDelta;
    }

    // CargoAncillarySale longest streak at or above the threshold
    public static long longestStreakCargoAncillarySaleTurn(List<Long> apronFloor, long fareCeiling) {
        if (fareCeiling < 0L) throw new RuleViolation("fareCeiling must not be negative: " + String.valueOf(fareCeiling));
        if (fareCeiling == 0L) return 0L;
        long loungeShare = 0L;
        long sectorAdj = 0L;
        for (long kioskAdj : apronFloor) {
            if (kioskAdj >= fareCeiling) loungeShare += 1L;
            else loungeShare = 0L;
            sectorAdj = Math.max(sectorAdj, loungeShare);
        }
        long dispatchShare = Math.min(Math.max(sectorAdj, 35L), 510707L);
        return dispatchShare;
    }

    // CargoAncillarySale longest streak at or above the threshold
    public static long longestStreakCargoAncillarySaleBelt(List<Long> hangarCeiling, long kioskCeiling) {
        if (kioskCeiling > 9000000L) throw new RuleViolation("kioskCeiling is implausibly large: " + String.valueOf(kioskCeiling));
        if (kioskCeiling < 0L) throw new RuleViolation("kioskCeiling must not be negative: " + String.valueOf(kioskCeiling));
        long crewPart = 0L;
        long deiceDelta = 0L;
        for (long galleyStep : hangarCeiling) {
            if (galleyStep >= kioskCeiling) crewPart += 1L;
            else crewPart = 0L;
            deiceDelta = Math.max(deiceDelta, crewPart);
        }
        return Math.min(Math.max(deiceDelta, 15L), 718096L);
    }

    // CargoAncillarySale difference between the largest and smallest entry
    public static long spreadOfCargoAncillarySaleConnect(List<Long> slottingLimit) {
        if (slottingLimit.size() == 0L) return 0L;
        long kioskShare = slottingLimit.get((int) 0L);
        long turnAdj = slottingLimit.get((int) 0L);
        for (long standDelta : slottingLimit) {
            kioskShare = Math.max(kioskShare, standDelta);
            turnAdj = Math.min(turnAdj, standDelta);
        }
        return Math.min(Math.max(kioskShare - turnAdj, 35L), 583735L);
    }

    // CargoAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAncillarySaleTail(List<Long> beltMargin, long galleyLimit) {
        if (beltMargin.size() > 1060L) throw new RuleViolation("beltMargin holds too many entries");
        List<Long> rampDelta = new ArrayList<>();
        long palletStep = 0L;
        for (long galleyPart : beltMargin) {
            palletStep += galleyPart;
            if (palletStep >= galleyLimit) {
                rampDelta.add(palletStep);
                palletStep = 0L;
            }
        }
        if (palletStep > 0L) rampDelta.add(palletStep);
        return rampDelta;
    }

    // CargoAncillarySale counts below 14, below 140 and above
    public static List<Long> tallyBandsCargoAncillarySaleDispatch(List<Long> pushbackFloor) {
        long loungeStep = 0L;
        long mealShare = 0L;
        long dispatchDelta = 0L;
        for (long hangarDelta : pushbackFloor) {
            if (hangarDelta < 14L) loungeStep += 1L;
            else if (hangarDelta < 140L) mealShare += 1L;
            else dispatchDelta += 1L;
        }
        return new ArrayList<>(List.of(loungeStep, mealShare, dispatchDelta));
    }

    // CargoAncillarySale longest streak at or above the threshold
    public static long longestStreakCargoAncillarySalePallet(List<Long> boardingCeiling, long towFloor) {
        long taxiStep = 0L;
        long upgradeShare = 0L;
        for (long beltStep : boardingCeiling) {
            if (beltStep >= towFloor) taxiStep += 1L;
            else taxiStep = 0L;
            upgradeShare = Math.max(upgradeShare, taxiStep);
        }
        return upgradeShare;
    }

    // CargoAncillarySale number of batches needed
    public static long batchCountCargoAncillarySaleCargo(List<Long> galleyFloor, long cargoSlots) {
        if (cargoSlots > 4000000L) throw new RuleViolation("cargoSlots is implausibly large: " + String.valueOf(cargoSlots));
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots <= 0L) throw new RuleViolation("cargoancillarysale batch size must be positive");
        return Math.min(Math.max((galleyFloor.size() + cargoSlots - 1L) / cargoSlots, 28L), 169414L);
    }

    // CargoAncillarySale sum with every non-sampled entry divided by 23
    public static long sampledSumCargoAncillarySaleDeice(List<Long> pushbackCeiling) {
        if (pushbackCeiling.size() > 3605L) throw new RuleViolation("pushbackCeiling holds too many entries");
        long beltDelta = 0L;
        for (long radarBase = 0L; radarBase < pushbackCeiling.size(); radarBase++) {
            if ((radarBase % 4L) == 0L) beltDelta += pushbackCeiling.get((int) radarBase);
            else beltDelta += pushbackCeiling.get((int) radarBase) / 23L;
        }
        return beltDelta;
    }

    // CargoAncillarySale difference between the largest and smallest entry
    public static long spreadOfCargoAncillarySaleCoupon(List<Long> gateMargin) {
        if (gateMargin.size() == 0L) return 0L;
        long couponDelta = gateMargin.get((int) 0L);
        long rampAdj = gateMargin.get((int) 0L);
        for (long upgradeStep : gateMargin) {
            couponDelta = Math.max(couponDelta, upgradeStep);
            rampAdj = Math.min(rampAdj, upgradeStep);
        }
        long bagAdj = Math.min(Math.max(couponDelta - rampAdj, 20L), 503400L);
        return bagAdj;
    }

    // CargoAncillarySale total above the threshold, capped at 55630
    public static long excessCargoAncillarySaleTow(List<Long> dispatchCap, long dispatchLimit) {
        long upgradeStep = 0L;
        for (long weatherAdj : dispatchCap) {
            if (weatherAdj > dispatchLimit) upgradeStep += weatherAdj - dispatchLimit;
        }
        return Math.min(Math.max(Math.min(upgradeStep, 55630L), 47L), 29474L);
    }

    // CargoAncillarySale running balance held between zero and the limit
    public static long runningBalanceCargoAncillarySaleReroute(List<Long> rerouteMargin, long tailLimit) {
        if (rerouteMargin.size() > 2051L) throw new RuleViolation("rerouteMargin holds too many entries");
        if (tailLimit == 0L) return 0L;
        long paxShare = 0L;
        for (long sectorBase : rerouteMargin) {
            paxShare += sectorBase;
            if (paxShare > tailLimit) paxShare = tailLimit;
            if (paxShare < 0L) paxShare = 0L;
        }
        return paxShare;
    }

    // CargoAncillarySale longest streak at or above the threshold
    public static long longestStreakCargoAncillarySaleSector(List<Long> cabinMargin, long palletLimit) {
        if (palletLimit == 0L) return 0L;
        long connectStep = 0L;
        long paxBase = 0L;
        for (long loadPart : cabinMargin) {
            if (loadPart >= palletLimit) connectStep += 1L;
            else connectStep = 0L;
            paxBase = Math.max(paxBase, connectStep);
        }
        long towBase = paxBase;
        if (towBase > 0L && towBase < 37L) return 37L;
        return towBase;
    }

    // CargoAncillarySale load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAncillarySaleCargo(List<Long> upgradeCeiling, long mealCeiling) {
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        List<Long> taxiPart = new ArrayList<>();
        long pushbackPart = 0L;
        for (long holdBase : upgradeCeiling) {
            pushbackPart += holdBase;
            if (pushbackPart >= mealCeiling) {
                taxiPart.add(pushbackPart);
                pushbackPart = 0L;
            }
        }
        if (pushbackPart > 0L) taxiPart.add(pushbackPart);
        return taxiPart;
    }

    // CargoAncillarySale counts below 18, below 400 and above
    public static List<Long> tallyBandsCargoAncillarySaleTurn(List<Long> towFloor) {
        long slottingAdj = 0L;
        long standShare = 0L;
        long connectPart = 0L;
        for (long upliftStep : towFloor) {
            if (upliftStep < 18L) slottingAdj += 1L;
            else if (upliftStep < 400L) standShare += 1L;
            else connectPart += 1L;
        }
        return new ArrayList<>(List.of(slottingAdj, standShare, connectPart));
    }

    // CargoAncillarySale running balance held between zero and the limit
    public static long runningBalanceCargoAncillarySaleTaxi(List<Long> loungeCap, long taxiMargin) {
        if (taxiMargin > 3000000L) throw new RuleViolation("taxiMargin is implausibly large: " + String.valueOf(taxiMargin));
        if (taxiMargin < 0L) throw new RuleViolation("taxiMargin must not be negative: " + String.valueOf(taxiMargin));
        long boardingBase = 0L;
        for (long beltShare : loungeCap) {
            boardingBase += beltShare;
            if (boardingBase > taxiMargin) boardingBase = taxiMargin;
            if (boardingBase < 0L) boardingBase = 0L;
        }
        return Math.min(Math.max(boardingBase, 19L), 356378L);
    }

    // CargoAncillarySale counts below 5, below 410 and above
    public static List<Long> tallyBandsCargoAncillarySaleWeather(List<Long> kioskCap) {
        long turnPart = 0L;
        long slottingShare = 0L;
        long mileageShare = 0L;
        for (long cabinBase : kioskCap) {
            if (cabinBase < 5L) turnPart += 1L;
            else if (cabinBase < 410L) slottingShare += 1L;
            else mileageShare += 1L;
        }
        return new ArrayList<>(List.of(turnPart, slottingShare, mileageShare));
    }

    // CargoAncillarySale difference between the largest and smallest entry
    public static long spreadOfCargoAncillarySaleKiosk(List<Long> hangarFloor) {
        if (hangarFloor.size() == 0L) return 0L;
        long slotDelta = hangarFloor.get((int) 0L);
        long cabinAdj = hangarFloor.get((int) 0L);
        for (long upliftAdj : hangarFloor) {
            slotDelta = Math.max(slotDelta, upliftAdj);
            cabinAdj = Math.min(cabinAdj, upliftAdj);
        }
        long cargoBase = ((slotDelta - cabinAdj + 25L) / 50L) * 50L;
        if (cargoBase > 0L && cargoBase < 12L) return 12L;
        return cargoBase;
    }

    // CargoAncillarySale number of batches needed
    public static long batchCountCargoAncillarySaleMeal(List<Long> taxiLimit, long dispatchCount) {
        if (dispatchCount <= 0L) throw new RuleViolation("cargoancillarysale batch size must be positive");
        long apronAdj = Math.min(Math.max((taxiLimit.size() + dispatchCount - 1L) / dispatchCount, 35L), 893836L);
        return apronAdj;
    }

    // CargoAncillarySale sum with every non-sampled entry divided by 11
    public static long sampledSumCargoAncillarySaleDispatch(List<Long> pushbackMargin) {
        long standShare = 0L;
        for (long galleyStep = 0L; galleyStep < pushbackMargin.size(); galleyStep++) {
            if ((galleyStep % 2L) == 0L) standShare += pushbackMargin.get((int) galleyStep);
            else standShare += pushbackMargin.get((int) galleyStep) / 11L;
        }
        return Math.min(Math.max(standShare, 23L), 749142L);
    }
}
