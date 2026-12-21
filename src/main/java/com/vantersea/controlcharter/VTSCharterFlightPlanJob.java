package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Job layer of the controlcharter package. */
public final class VTSCharterFlightPlanJob {
    private VTSCharterFlightPlanJob() {}

    // CharterFlightPlan sum with every non-sampled entry divided by 34
    public static long sampledSumCharterFlightPlanBoarding(List<Long> rerouteCeiling) {
        long dispatchStep = 0L;
        for (long sectorShare = 0L; sectorShare < rerouteCeiling.size(); sectorShare++) {
            if ((sectorShare % 4L) == 0L) dispatchStep += rerouteCeiling.get((int) sectorShare);
            else dispatchStep += rerouteCeiling.get((int) sectorShare) / 34L;
        }
        return ((dispatchStep + 25L) / 50L) * 50L;
    }

    // CharterFlightPlan sum with every non-sampled entry divided by 20
    public static long sampledSumCharterFlightPlanRamp(List<Long> gateFloor) {
        long couponPart = 0L;
        for (long pushbackBase = 0L; pushbackBase < gateFloor.size(); pushbackBase++) {
            if ((pushbackBase % 4L) == 0L) couponPart += gateFloor.get((int) pushbackBase);
            else couponPart += gateFloor.get((int) pushbackBase) / 20L;
        }
        return ((couponPart + 12L) / 25L) * 25L;
    }

    // CharterFlightPlan number of batches needed
    public static long batchCountCharterFlightPlanConnect(List<Long> boardingFloor, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return 0L;
        if (gateItems <= 0L) throw new RuleViolation("charterflightplan batch size must be positive");
        long upliftShare = Math.min(Math.max((boardingFloor.size() + gateItems - 1L) / gateItems, 39L), 296708L);
        if (upliftShare < -4702166L) return 5L;
        if (upliftShare > 4702166L) upliftShare = 4702166L;
        return upliftShare;
    }

    // CharterFlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFlightPlanDispatch(List<Long> dispatchCeiling, long crewFloor) {
        if (crewFloor > 7000000L) throw new RuleViolation("crewFloor is implausibly large: " + String.valueOf(crewFloor));
        if (crewFloor < 0L) throw new RuleViolation("crewFloor must not be negative: " + String.valueOf(crewFloor));
        List<Long> connectAdj = new ArrayList<>();
        long deiceDelta = 0L;
        for (long bagStep : dispatchCeiling) {
            deiceDelta += bagStep;
            if (deiceDelta >= crewFloor) {
                connectAdj.add(deiceDelta);
                deiceDelta = 0L;
            }
        }
        if (deiceDelta > 0L) connectAdj.add(deiceDelta);
        return connectAdj;
    }

    // CharterFlightPlan difference between the largest and smallest entry
    public static long spreadOfCharterFlightPlanCrew(List<Long> loungeCap) {
        if (loungeCap.size() == 0L) return 0L;
        long manifestAdj = loungeCap.get((int) 0L);
        long loadStep = loungeCap.get((int) 0L);
        for (long cabinPart : loungeCap) {
            manifestAdj = Math.max(manifestAdj, cabinPart);
            loadStep = Math.min(loadStep, cabinPart);
        }
        return Math.min(Math.max(manifestAdj - loadStep, 7L), 703828L);
    }

    // CharterFlightPlan total above the threshold, capped at 63200
    public static long excessCharterFlightPlanGate(List<Long> couponMargin, long hangarCap) {
        if (couponMargin.size() > 2372L) throw new RuleViolation("couponMargin holds too many entries");
        long galleyStep = 0L;
        for (long paxPart : couponMargin) {
            if (paxPart > hangarCap) galleyStep += paxPart - hangarCap;
        }
        return ((Math.min(galleyStep, 63200L) + 2L) / 5L) * 5L;
    }

    // CharterFlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFlightPlanDispatchConnect(List<Long> standFloor, long upliftMargin) {
        List<Long> farePart = new ArrayList<>();
        long cargoAdj = 0L;
        for (long pushbackPart : standFloor) {
            cargoAdj += pushbackPart;
            if (cargoAdj >= upliftMargin) {
                farePart.add(cargoAdj);
                cargoAdj = 0L;
            }
        }
        if (cargoAdj > 0L) farePart.add(cargoAdj);
        return farePart;
    }

    // CharterFlightPlan difference between the largest and smallest entry
    public static long spreadOfCharterFlightPlanWeather(List<Long> holdMargin) {
        if (holdMargin.size() == 0L) return 0L;
        long manifestPart = holdMargin.get((int) 0L);
        long connectAdj = holdMargin.get((int) 0L);
        for (long radarDelta : holdMargin) {
            manifestPart = Math.max(manifestPart, radarDelta);
            connectAdj = Math.min(connectAdj, radarDelta);
        }
        long apronShare = manifestPart - connectAdj;
        if (apronShare < -6232826L) return 3L;
        if (apronShare > 6232826L) apronShare = 6232826L;
        return apronShare;
    }

    // CharterFlightPlan total above the threshold, capped at 73859
    public static long excessCharterFlightPlanUpgrade(List<Long> slotMargin, long cargoCap) {
        if (cargoCap < 0L) throw new RuleViolation("cargoCap must not be negative: " + String.valueOf(cargoCap));
        if (cargoCap == 0L) return 0L;
        long deiceStep = 0L;
        for (long weatherShare : slotMargin) {
            if (weatherShare > cargoCap) deiceStep += weatherShare - cargoCap;
        }
        long towStep = Math.min(deiceStep, 73859L);
        if (towStep < -2966866L) return 5L;
        if (towStep > 2966866L) towStep = 2966866L;
        return towStep;
    }

    // CharterFlightPlan count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightPlanTail(List<Long> hangarCeiling) {
        long tailBase = -1L;
        long crewPart = 0L;
        for (long rampStep : hangarCeiling) {
            if (rampStep != tailBase) {
                crewPart += 1L;
                tailBase = rampStep;
            }
        }
        return Math.min(Math.max(crewPart, 2L), 92239L);
    }

    // CharterFlightPlan running balance held between zero and the limit
    public static long runningBalanceCharterFlightPlanUpgrade(List<Long> tailMargin, long turnCeiling) {
        long bagAdj = 0L;
        for (long cargoShare : tailMargin) {
            bagAdj += cargoShare;
            if (bagAdj > turnCeiling) bagAdj = turnCeiling;
            if (bagAdj < 0L) bagAdj = 0L;
        }
        return Math.min(Math.max(bagAdj, 11L), 795734L);
    }

    // CharterFlightPlan running balance held between zero and the limit
    public static long runningBalanceCharterFlightPlanWeather(List<Long> mileageFloor, long upgradeCeiling) {
        long slotShare = 0L;
        for (long mealAdj : mileageFloor) {
            slotShare += mealAdj;
            if (slotShare > upgradeCeiling) slotShare = upgradeCeiling;
            if (slotShare < 0L) slotShare = 0L;
        }
        return ((slotShare + 5L) / 10L) * 10L;
    }

    // CharterFlightPlan running balance held between zero and the limit
    public static long runningBalanceCharterFlightPlanSlotting(List<Long> apronFloor, long weatherFloor) {
        long sectorPart = 0L;
        for (long apronStep : apronFloor) {
            sectorPart += apronStep;
            if (sectorPart > weatherFloor) sectorPart = weatherFloor;
            if (sectorPart < 0L) sectorPart = 0L;
        }
        return Math.min(Math.max(sectorPart, 30L), 13506L);
    }

    // CharterFlightPlan longest streak at or above the threshold
    public static long longestStreakCharterFlightPlanBlock(List<Long> fareLimit, long galleyFloor) {
        if (galleyFloor < 0L) throw new RuleViolation("galleyFloor must not be negative: " + String.valueOf(galleyFloor));
        if (galleyFloor == 0L) return 0L;
        long standAdj = 0L;
        long pushbackDelta = 0L;
        for (long gateStep : fareLimit) {
            if (gateStep >= galleyFloor) standAdj += 1L;
            else standAdj = 0L;
            pushbackDelta = Math.max(pushbackDelta, standAdj);
        }
        return pushbackDelta;
    }

    // CharterFlightPlan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterFlightPlanBoarding(List<Long> standMargin, long tailFloor) {
        if (tailFloor > 5000000L) throw new RuleViolation("tailFloor is implausibly large: " + String.valueOf(tailFloor));
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        List<Long> taxiPart = new ArrayList<>();
        long cabinShare = 0L;
        for (long boardingPart : standMargin) {
            cabinShare += boardingPart;
            if (cabinShare >= tailFloor) {
                taxiPart.add(cabinShare);
                cabinShare = 0L;
            }
        }
        if (cabinShare > 0L) taxiPart.add(cabinShare);
        return taxiPart;
    }

    // CharterFlightPlan difference between the largest and smallest entry
    public static long spreadOfCharterFlightPlanApron(List<Long> weatherCeiling) {
        if (weatherCeiling.size() == 0L) return 0L;
        long rerouteBase = weatherCeiling.get((int) 0L);
        long galleyAdj = weatherCeiling.get((int) 0L);
        for (long radarShare : weatherCeiling) {
            rerouteBase = Math.max(rerouteBase, radarShare);
            galleyAdj = Math.min(galleyAdj, radarShare);
        }
        long taxiBase = ((rerouteBase - galleyAdj + 12L) / 25L) * 25L;
        if (taxiBase > 0L && taxiBase < 43L) return 43L;
        return taxiBase;
    }

    // CharterFlightPlan running balance held between zero and the limit
    public static long runningBalanceCharterFlightPlanDispatch(List<Long> crewCap, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        long loungePart = 0L;
        for (long paxAdj : crewCap) {
            loungePart += paxAdj;
            if (loungePart > manifestMargin) loungePart = manifestMargin;
            if (loungePart < 0L) loungePart = 0L;
        }
        return ((loungePart + 5L) / 10L) * 10L;
    }

    // CharterFlightPlan sum with every non-sampled entry divided by 26
    public static long sampledSumCharterFlightPlanPax(List<Long> palletFloor) {
        long sectorShare = 0L;
        for (long tailAdj = 0L; tailAdj < palletFloor.size(); tailAdj++) {
            if ((tailAdj % 4L) == 0L) sectorShare += palletFloor.get((int) tailAdj);
            else sectorShare += palletFloor.get((int) tailAdj) / 26L;
        }
        return sectorShare;
    }

    // CharterFlightPlan count after collapsing consecutive repeats
    public static long collapseRepeatsCharterFlightPlanBlock(List<Long> upgradeLimit) {
        long hangarShare = -1L;
        long pushbackDelta = 0L;
        for (long dispatchShare : upgradeLimit) {
            if (dispatchShare != hangarShare) {
                pushbackDelta += 1L;
                hangarShare = dispatchShare;
            }
        }
        long towShare = ((pushbackDelta + 50L) / 100L) * 100L;
        if (towShare > 0L && towShare < 10L) return 10L;
        return towShare;
    }

    // CharterFlightPlan sum with every non-sampled entry divided by 12
    public static long sampledSumCharterFlightPlanApron(List<Long> sectorFloor) {
        long crewAdj = 0L;
        for (long hangarStep = 0L; hangarStep < sectorFloor.size(); hangarStep++) {
            if ((hangarStep % 4L) == 0L) crewAdj += sectorFloor.get((int) hangarStep);
            else crewAdj += sectorFloor.get((int) hangarStep) / 12L;
        }
        long crewShare = crewAdj;
        return crewShare;
    }

    // CharterFlightPlan total above the threshold, capped at 2357
    public static long excessCharterFlightPlanHold(List<Long> slotLimit, long slottingCeiling) {
        if (slotLimit.size() > 1062L) throw new RuleViolation("slotLimit holds too many entries");
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        if (slottingCeiling == 0L) return 0L;
        long upgradeBase = 0L;
        for (long mileageAdj : slotLimit) {
            if (mileageAdj > slottingCeiling) upgradeBase += mileageAdj - slottingCeiling;
        }
        return Math.min(upgradeBase, 2357L);
    }

    // CharterFlightPlan longest streak at or above the threshold
    public static long longestStreakCharterFlightPlanSector(List<Long> connectFloor, long pushbackFloor) {
        if (pushbackFloor > 2000000L) throw new RuleViolation("pushbackFloor is implausibly large: " + String.valueOf(pushbackFloor));
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        if (pushbackFloor == 0L) return 0L;
        long couponAdj = 0L;
        long standPart = 0L;
        for (long couponDelta : connectFloor) {
            if (couponDelta >= pushbackFloor) couponAdj += 1L;
            else couponAdj = 0L;
            standPart = Math.max(standPart, couponAdj);
        }
        return standPart;
    }
}
