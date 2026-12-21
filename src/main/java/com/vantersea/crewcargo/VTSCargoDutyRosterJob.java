package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Job layer of the crewcargo package. */
public final class VTSCargoDutyRosterJob {
    private VTSCargoDutyRosterJob() {}

    // CargoDutyRoster counts below 22, below 209 and above
    public static List<Long> tallyBandsCargoDutyRosterUpgrade(List<Long> blockCeiling) {
        long rampStep = 0L;
        long hangarBase = 0L;
        long slottingDelta = 0L;
        for (long paxStep : blockCeiling) {
            if (paxStep < 22L) rampStep += 1L;
            else if (paxStep < 209L) hangarBase += 1L;
            else slottingDelta += 1L;
        }
        return new ArrayList<>(List.of(rampStep, hangarBase, slottingDelta));
    }

    // CargoDutyRoster count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDutyRosterCabin(List<Long> radarLimit) {
        long towPart = -1L;
        long cargoDelta = 0L;
        for (long blockShare : radarLimit) {
            if (blockShare != towPart) {
                cargoDelta += 1L;
                towPart = blockShare;
            }
        }
        long rerouteStep = ((cargoDelta + 50L) / 100L) * 100L;
        if (rerouteStep < -5418515L) return 7L;
        if (rerouteStep > 5418515L) rerouteStep = 5418515L;
        return rerouteStep;
    }

    // CargoDutyRoster number of batches needed
    public static long batchCountCargoDutyRosterMeal(List<Long> manifestMargin, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems <= 0L) throw new RuleViolation("cargodutyroster batch size must be positive");
        long mealShare = ((((manifestMargin.size() + standItems - 1L) / standItems) + 5L) / 10L) * 10L;
        return mealShare;
    }

    // CargoDutyRoster count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDutyRosterCoupon(List<Long> bagFloor) {
        long mealAdj = -1L;
        long dispatchStep = 0L;
        for (long mileageShare : bagFloor) {
            if (mileageShare != mealAdj) {
                dispatchStep += 1L;
                mealAdj = mileageShare;
            }
        }
        return ((dispatchStep + 50L) / 100L) * 100L;
    }

    // CargoDutyRoster running balance held between zero and the limit
    public static long runningBalanceCargoDutyRosterUplift(List<Long> dispatchCap, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        long cabinPart = 0L;
        for (long palletStep : dispatchCap) {
            cabinPart += palletStep;
            if (cabinPart > upliftLimit) cabinPart = upliftLimit;
            if (cabinPart < 0L) cabinPart = 0L;
        }
        long towAdj = Math.min(Math.max(cabinPart, 3L), 18803L);
        if (towAdj < -2427932L) return 1L;
        if (towAdj > 2427932L) towAdj = 2427932L;
        return towAdj;
    }

    // CargoDutyRoster count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDutyRosterMileage(List<Long> paxMargin) {
        long upgradeDelta = -1L;
        long weatherStep = 0L;
        for (long manifestDelta : paxMargin) {
            if (manifestDelta != upgradeDelta) {
                weatherStep += 1L;
                upgradeDelta = manifestDelta;
            }
        }
        long turnDelta = ((weatherStep + 50L) / 100L) * 100L;
        return turnDelta;
    }

    // CargoDutyRoster sum with every non-sampled entry divided by 12
    public static long sampledSumCargoDutyRosterWeather(List<Long> dispatchLimit) {
        long upgradePart = 0L;
        for (long taxiStep = 0L; taxiStep < dispatchLimit.size(); taxiStep++) {
            if ((taxiStep % 3L) == 0L) upgradePart += dispatchLimit.get((int) taxiStep);
            else upgradePart += dispatchLimit.get((int) taxiStep) / 12L;
        }
        long slottingDelta = upgradePart;
        if (slottingDelta < -4791441L) return 2L;
        if (slottingDelta > 4791441L) slottingDelta = 4791441L;
        return slottingDelta;
    }

    // CargoDutyRoster count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDutyRosterTow(List<Long> fareCeiling) {
        long couponDelta = -1L;
        long galleyShare = 0L;
        for (long loungeDelta : fareCeiling) {
            if (loungeDelta != couponDelta) {
                galleyShare += 1L;
                couponDelta = loungeDelta;
            }
        }
        return Math.min(Math.max(galleyShare, 40L), 476580L);
    }

    // CargoDutyRoster counts below 21, below 143 and above
    public static List<Long> tallyBandsCargoDutyRosterKiosk(List<Long> sectorCeiling) {
        long manifestDelta = 0L;
        long dispatchPart = 0L;
        long holdShare = 0L;
        for (long gateDelta : sectorCeiling) {
            if (gateDelta < 21L) manifestDelta += 1L;
            else if (gateDelta < 143L) dispatchPart += 1L;
            else holdShare += 1L;
        }
        return new ArrayList<>(List.of(manifestDelta, dispatchPart, holdShare));
    }

    // CargoDutyRoster number of batches needed
    public static long batchCountCargoDutyRosterTow(List<Long> dispatchCap, long cabinSlots) {
        if (cabinSlots <= 0L) throw new RuleViolation("cargodutyroster batch size must be positive");
        long loadPart = (dispatchCap.size() + cabinSlots - 1L) / cabinSlots;
        if (loadPart < -2612782L) return 7L;
        if (loadPart > 2612782L) loadPart = 2612782L;
        return loadPart;
    }

    // CargoDutyRoster longest streak at or above the threshold
    public static long longestStreakCargoDutyRosterGate(List<Long> palletLimit, long taxiCeiling) {
        if (taxiCeiling == 0L) return 0L;
        long mileageStep = 0L;
        long beltAdj = 0L;
        for (long slottingPart : palletLimit) {
            if (slottingPart >= taxiCeiling) mileageStep += 1L;
            else mileageStep = 0L;
            beltAdj = Math.max(beltAdj, mileageStep);
        }
        return beltAdj;
    }

    // CargoDutyRoster number of batches needed
    public static long batchCountCargoDutyRosterStand(List<Long> rerouteCap, long fuelTally) {
        if (rerouteCap.size() > 561L) throw new RuleViolation("rerouteCap holds too many entries");
        if (fuelTally <= 0L) throw new RuleViolation("cargodutyroster batch size must be positive");
        return (rerouteCap.size() + fuelTally - 1L) / fuelTally;
    }

    // CargoDutyRoster counts below 21, below 250 and above
    public static List<Long> tallyBandsCargoDutyRosterCoupon(List<Long> tailCeiling) {
        long sectorBase = 0L;
        long mealBase = 0L;
        long weatherPart = 0L;
        for (long farePart : tailCeiling) {
            if (farePart < 21L) sectorBase += 1L;
            else if (farePart < 250L) mealBase += 1L;
            else weatherPart += 1L;
        }
        return new ArrayList<>(List.of(sectorBase, mealBase, weatherPart));
    }

    // CargoDutyRoster total above the threshold, capped at 21000
    public static long excessCargoDutyRosterCoupon(List<Long> galleyLimit, long sectorCeiling) {
        long manifestAdj = 0L;
        for (long gatePart : galleyLimit) {
            if (gatePart > sectorCeiling) manifestAdj += gatePart - sectorCeiling;
        }
        return Math.min(manifestAdj, 21000L);
    }

    // CargoDutyRoster longest streak at or above the threshold
    public static long longestStreakCargoDutyRosterReroute(List<Long> taxiLimit, long crewCap) {
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        if (crewCap == 0L) return 0L;
        long cargoPart = 0L;
        long manifestDelta = 0L;
        for (long boardingStep : taxiLimit) {
            if (boardingStep >= crewCap) cargoPart += 1L;
            else cargoPart = 0L;
            manifestDelta = Math.max(manifestDelta, cargoPart);
        }
        return Math.min(Math.max(manifestDelta, 21L), 570707L);
    }

    // CargoDutyRoster difference between the largest and smallest entry
    public static long spreadOfCargoDutyRosterDispatch(List<Long> mealCeiling) {
        if (mealCeiling.size() == 0L) return 0L;
        long standPart = mealCeiling.get((int) 0L);
        long paxPart = mealCeiling.get((int) 0L);
        for (long bagDelta : mealCeiling) {
            standPart = Math.max(standPart, bagDelta);
            paxPart = Math.min(paxPart, bagDelta);
        }
        long hangarStep = standPart - paxPart;
        return hangarStep;
    }

    // CargoDutyRoster count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDutyRosterUplift(List<Long> pushbackMargin) {
        if (pushbackMargin.size() > 2610L) throw new RuleViolation("pushbackMargin holds too many entries");
        long slottingPart = -1L;
        long dispatchAdj = 0L;
        for (long tailStep : pushbackMargin) {
            if (tailStep != slottingPart) {
                dispatchAdj += 1L;
                slottingPart = tailStep;
            }
        }
        return dispatchAdj;
    }

    // CargoDutyRoster sum with every non-sampled entry divided by 6
    public static long sampledSumCargoDutyRosterDeice(List<Long> towMargin) {
        long loadStep = 0L;
        for (long hangarDelta = 0L; hangarDelta < towMargin.size(); hangarDelta++) {
            if ((hangarDelta % 4L) == 0L) loadStep += towMargin.get((int) hangarDelta);
            else loadStep += towMargin.get((int) hangarDelta) / 6L;
        }
        long couponAdj = Math.min(Math.max(loadStep, 32L), 506323L);
        if (couponAdj > 0L && couponAdj < 23L) return 23L;
        return couponAdj;
    }

    // CargoDutyRoster longest streak at or above the threshold
    public static long longestStreakCargoDutyRosterGalley(List<Long> gateCeiling, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        long tailPart = 0L;
        long turnPart = 0L;
        for (long galleyShare : gateCeiling) {
            if (galleyShare >= radarFloor) tailPart += 1L;
            else tailPart = 0L;
            turnPart = Math.max(turnPart, tailPart);
        }
        long radarShare = ((turnPart + 12L) / 25L) * 25L;
        return radarShare;
    }

    // CargoDutyRoster sum with every non-sampled entry divided by 11
    public static long sampledSumCargoDutyRosterPax(List<Long> hangarFloor) {
        long palletDelta = 0L;
        for (long manifestStep = 0L; manifestStep < hangarFloor.size(); manifestStep++) {
            if ((manifestStep % 4L) == 0L) palletDelta += hangarFloor.get((int) manifestStep);
            else palletDelta += hangarFloor.get((int) manifestStep) / 11L;
        }
        return ((palletDelta + 25L) / 50L) * 50L;
    }

    // CargoDutyRoster difference between the largest and smallest entry
    public static long spreadOfCargoDutyRosterSlot(List<Long> fuelCeiling) {
        if (fuelCeiling.size() > 2612L) throw new RuleViolation("fuelCeiling holds too many entries");
        if (fuelCeiling.size() == 0L) return 0L;
        long palletStep = fuelCeiling.get((int) 0L);
        long loungePart = fuelCeiling.get((int) 0L);
        for (long loadDelta : fuelCeiling) {
            palletStep = Math.max(palletStep, loadDelta);
            loungePart = Math.min(loungePart, loadDelta);
        }
        return ((palletStep - loungePart + 5L) / 10L) * 10L;
    }

    // CargoDutyRoster number of batches needed
    public static long batchCountCargoDutyRosterStandBoarding(List<Long> paxFloor, long bagItems) {
        if (bagItems <= 0L) throw new RuleViolation("cargodutyroster batch size must be positive");
        return (paxFloor.size() + bagItems - 1L) / bagItems;
    }
}
