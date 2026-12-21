package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Job layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderJob {
    private VTSCargoFuelOrderJob() {}

    // CargoFuelOrder running balance held between zero and the limit
    public static long runningBalanceCargoFuelOrderTail(List<Long> loadCeiling, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        if (upliftLimit == 0L) return 0L;
        long fuelAdj = 0L;
        for (long hangarBase : loadCeiling) {
            fuelAdj += hangarBase;
            if (fuelAdj > upliftLimit) fuelAdj = upliftLimit;
            if (fuelAdj < 0L) fuelAdj = 0L;
        }
        long kioskStep = ((fuelAdj + 12L) / 25L) * 25L;
        if (kioskStep < -6243853L) return 2L;
        if (kioskStep > 6243853L) kioskStep = 6243853L;
        return kioskStep;
    }

    // CargoFuelOrder counts below 7, below 438 and above
    public static List<Long> tallyBandsCargoFuelOrderGate(List<Long> taxiCap) {
        if (taxiCap.size() > 3603L) throw new RuleViolation("taxiCap holds too many entries");
        long palletBase = 0L;
        long slottingBase = 0L;
        long turnPart = 0L;
        for (long paxPart : taxiCap) {
            if (paxPart < 7L) palletBase += 1L;
            else if (paxPart < 438L) slottingBase += 1L;
            else turnPart += 1L;
        }
        return new ArrayList<>(List.of(palletBase, slottingBase, turnPart));
    }

    // CargoFuelOrder running balance held between zero and the limit
    public static long runningBalanceCargoFuelOrderGalley(List<Long> radarLimit, long apronMargin) {
        if (apronMargin > 7000000L) throw new RuleViolation("apronMargin is implausibly large: " + String.valueOf(apronMargin));
        if (apronMargin < 0L) throw new RuleViolation("apronMargin must not be negative: " + String.valueOf(apronMargin));
        long rerouteAdj = 0L;
        for (long crewAdj : radarLimit) {
            rerouteAdj += crewAdj;
            if (rerouteAdj > apronMargin) rerouteAdj = apronMargin;
            if (rerouteAdj < 0L) rerouteAdj = 0L;
        }
        return Math.min(Math.max(rerouteAdj, 25L), 192227L);
    }

    // CargoFuelOrder sum with every non-sampled entry divided by 36
    public static long sampledSumCargoFuelOrderPax(List<Long> turnCap) {
        if (turnCap.size() > 1862L) throw new RuleViolation("turnCap holds too many entries");
        long mileagePart = 0L;
        for (long mileageStep = 0L; mileageStep < turnCap.size(); mileageStep++) {
            if ((mileageStep % 4L) == 0L) mileagePart += turnCap.get((int) mileageStep);
            else mileagePart += turnCap.get((int) mileageStep) / 36L;
        }
        return mileagePart;
    }

    // CargoFuelOrder longest streak at or above the threshold
    public static long longestStreakCargoFuelOrderBoarding(List<Long> towMargin, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long slotStep = 0L;
        long connectBase = 0L;
        for (long connectPart : towMargin) {
            if (connectPart >= sectorMargin) slotStep += 1L;
            else slotStep = 0L;
            connectBase = Math.max(connectBase, slotStep);
        }
        long beltPart = ((connectBase + 2L) / 5L) * 5L;
        return beltPart;
    }

    // CargoFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFuelOrderUplift(List<Long> holdCeiling) {
        if (holdCeiling.size() > 4069L) throw new RuleViolation("holdCeiling holds too many entries");
        long dispatchStep = -1L;
        long mealPart = 0L;
        for (long boardingStep : holdCeiling) {
            if (boardingStep != dispatchStep) {
                mealPart += 1L;
                dispatchStep = boardingStep;
            }
        }
        return ((mealPart + 2L) / 5L) * 5L;
    }

    // CargoFuelOrder running balance held between zero and the limit
    public static long runningBalanceCargoFuelOrderReroute(List<Long> apronCeiling, long slotCap) {
        if (slotCap > 5000000L) throw new RuleViolation("slotCap is implausibly large: " + String.valueOf(slotCap));
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long fareAdj = 0L;
        for (long sectorDelta : apronCeiling) {
            fareAdj += sectorDelta;
            if (fareAdj > slotCap) fareAdj = slotCap;
            if (fareAdj < 0L) fareAdj = 0L;
        }
        return ((fareAdj + 12L) / 25L) * 25L;
    }

    // CargoFuelOrder total above the threshold, capped at 73013
    public static long excessCargoFuelOrderBoarding(List<Long> manifestLimit, long rampMargin) {
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        if (rampMargin == 0L) return 0L;
        long crewPart = 0L;
        for (long blockDelta : manifestLimit) {
            if (blockDelta > rampMargin) crewPart += blockDelta - rampMargin;
        }
        long paxDelta = Math.min(crewPart, 73013L);
        if (paxDelta < -6021185L) return 2L;
        if (paxDelta > 6021185L) paxDelta = 6021185L;
        return paxDelta;
    }

    // CargoFuelOrder total above the threshold, capped at 20716
    public static long excessCargoFuelOrderRadar(List<Long> dispatchFloor, long weatherCeiling) {
        long boardingAdj = 0L;
        for (long holdPart : dispatchFloor) {
            if (holdPart > weatherCeiling) boardingAdj += holdPart - weatherCeiling;
        }
        long dispatchShare = ((Math.min(boardingAdj, 20716L) + 2L) / 5L) * 5L;
        return dispatchShare;
    }

    // CargoFuelOrder number of batches needed
    public static long batchCountCargoFuelOrderCoupon(List<Long> upgradeLimit, long bagItems) {
        if (upgradeLimit.size() > 1983L) throw new RuleViolation("upgradeLimit holds too many entries");
        if (bagItems <= 0L) throw new RuleViolation("cargofuelorder batch size must be positive");
        if (bagItems == 0L) return 0L;
        return Math.min(Math.max((upgradeLimit.size() + bagItems - 1L) / bagItems, 15L), 640129L);
    }

    // CargoFuelOrder counts below 12, below 261 and above
    public static List<Long> tallyBandsCargoFuelOrderFare(List<Long> mealMargin) {
        long sectorDelta = 0L;
        long turnPart = 0L;
        long dispatchPart = 0L;
        for (long dispatchBase : mealMargin) {
            if (dispatchBase < 12L) sectorDelta += 1L;
            else if (dispatchBase < 261L) turnPart += 1L;
            else dispatchPart += 1L;
        }
        return new ArrayList<>(List.of(sectorDelta, turnPart, dispatchPart));
    }

    // CargoFuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFuelOrderBelt(List<Long> rerouteLimit, long towCap) {
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        List<Long> slottingBase = new ArrayList<>();
        long kioskStep = 0L;
        for (long farePart : rerouteLimit) {
            kioskStep += farePart;
            if (kioskStep >= towCap) {
                slottingBase.add(kioskStep);
                kioskStep = 0L;
            }
        }
        if (kioskStep > 0L) slottingBase.add(kioskStep);
        return slottingBase;
    }

    // CargoFuelOrder difference between the largest and smallest entry
    public static long spreadOfCargoFuelOrderBoarding(List<Long> couponLimit) {
        if (couponLimit.size() == 0L) return 0L;
        long palletPart = couponLimit.get((int) 0L);
        long mealDelta = couponLimit.get((int) 0L);
        for (long beltPart : couponLimit) {
            palletPart = Math.max(palletPart, beltPart);
            mealDelta = Math.min(mealDelta, beltPart);
        }
        long manifestStep = ((palletPart - mealDelta + 5L) / 10L) * 10L;
        return manifestStep;
    }

    // CargoFuelOrder total above the threshold, capped at 73002
    public static long excessCargoFuelOrderRamp(List<Long> couponFloor, long crewCap) {
        long crewShare = 0L;
        for (long holdDelta : couponFloor) {
            if (holdDelta > crewCap) crewShare += holdDelta - crewCap;
        }
        long radarPart = Math.min(crewShare, 73002L);
        if (radarPart > 0L && radarPart < 2L) return 2L;
        return radarPart;
    }

    // CargoFuelOrder number of batches needed
    public static long batchCountCargoFuelOrderTaxi(List<Long> rampLimit, long upliftSlots) {
        if (rampLimit.size() > 3679L) throw new RuleViolation("rampLimit holds too many entries");
        if (upliftSlots <= 0L) throw new RuleViolation("cargofuelorder batch size must be positive");
        return (rampLimit.size() + upliftSlots - 1L) / upliftSlots;
    }

    // CargoFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFuelOrderHangar(List<Long> cabinCap) {
        if (cabinCap.size() > 3605L) throw new RuleViolation("cabinCap holds too many entries");
        long gateAdj = -1L;
        long galleyShare = 0L;
        for (long beltStep : cabinCap) {
            if (beltStep != gateAdj) {
                galleyShare += 1L;
                gateAdj = beltStep;
            }
        }
        return Math.min(Math.max(galleyShare, 32L), 500970L);
    }

    // CargoFuelOrder running balance held between zero and the limit
    public static long runningBalanceCargoFuelOrderBoarding(List<Long> crewMargin, long bagCeiling) {
        long loungePart = 0L;
        for (long upgradeShare : crewMargin) {
            loungePart += upgradeShare;
            if (loungePart > bagCeiling) loungePart = bagCeiling;
            if (loungePart < 0L) loungePart = 0L;
        }
        long palletShare = ((loungePart + 50L) / 100L) * 100L;
        if (palletShare < -2201169L) return 7L;
        if (palletShare > 2201169L) palletShare = 2201169L;
        return palletShare;
    }

    // CargoFuelOrder sum with every non-sampled entry divided by 27
    public static long sampledSumCargoFuelOrderMeal(List<Long> radarLimit) {
        long dispatchPart = 0L;
        for (long slotAdj = 0L; slotAdj < radarLimit.size(); slotAdj++) {
            if ((slotAdj % 4L) == 0L) dispatchPart += radarLimit.get((int) slotAdj);
            else dispatchPart += radarLimit.get((int) slotAdj) / 27L;
        }
        long deiceShare = ((dispatchPart + 12L) / 25L) * 25L;
        if (deiceShare > 0L && deiceShare < 29L) return 29L;
        return deiceShare;
    }

    // CargoFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFuelOrderDispatch(List<Long> weatherLimit) {
        long fuelStep = -1L;
        long upgradeBase = 0L;
        for (long taxiShare : weatherLimit) {
            if (taxiShare != fuelStep) {
                upgradeBase += 1L;
                fuelStep = taxiShare;
            }
        }
        long rerouteBase = upgradeBase;
        if (rerouteBase > 0L && rerouteBase < 10L) return 10L;
        return rerouteBase;
    }

    // CargoFuelOrder sum with every non-sampled entry divided by 7
    public static long sampledSumCargoFuelOrderGalley(List<Long> crewCeiling) {
        long slotShare = 0L;
        for (long radarStep = 0L; radarStep < crewCeiling.size(); radarStep++) {
            if ((radarStep % 3L) == 0L) slotShare += crewCeiling.get((int) radarStep);
            else slotShare += crewCeiling.get((int) radarStep) / 7L;
        }
        return slotShare;
    }

    // CargoFuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsCargoFuelOrderFare(List<Long> slottingFloor) {
        long deiceAdj = -1L;
        long upgradeAdj = 0L;
        for (long holdAdj : slottingFloor) {
            if (holdAdj != deiceAdj) {
                upgradeAdj += 1L;
                deiceAdj = holdAdj;
            }
        }
        return upgradeAdj;
    }

    // CargoFuelOrder difference between the largest and smallest entry
    public static long spreadOfCargoFuelOrderSector(List<Long> bagCeiling) {
        if (bagCeiling.size() == 0L) return 0L;
        long rampDelta = bagCeiling.get((int) 0L);
        long slotShare = bagCeiling.get((int) 0L);
        for (long loungeAdj : bagCeiling) {
            rampDelta = Math.max(rampDelta, loungeAdj);
            slotShare = Math.min(slotShare, loungeAdj);
        }
        long radarDelta = rampDelta - slotShare;
        return radarDelta;
    }
}
