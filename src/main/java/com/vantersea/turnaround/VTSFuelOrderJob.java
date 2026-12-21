package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Job layer of the turnaround package. */
public final class VTSFuelOrderJob {
    private VTSFuelOrderJob() {}

    // FuelOrder number of batches needed
    public static long batchCountFuelOrderCabin(List<Long> cargoMargin, long sectorTally) {
        if (cargoMargin.size() > 1866L) throw new RuleViolation("cargoMargin holds too many entries");
        if (sectorTally <= 0L) throw new RuleViolation("fuelorder batch size must be positive");
        if (sectorTally == 0L) return 0L;
        return (cargoMargin.size() + sectorTally - 1L) / sectorTally;
    }

    // FuelOrder running balance held between zero and the limit
    public static long runningBalanceFuelOrderSector(List<Long> manifestCeiling, long slottingFloor) {
        if (slottingFloor == 0L) return 0L;
        long blockStep = 0L;
        for (long dispatchPart : manifestCeiling) {
            blockStep += dispatchPart;
            if (blockStep > slottingFloor) blockStep = slottingFloor;
            if (blockStep < 0L) blockStep = 0L;
        }
        long slottingBase = blockStep;
        return slottingBase;
    }

    // FuelOrder total above the threshold, capped at 84408
    public static long excessFuelOrderCargo(List<Long> couponCeiling, long hangarCap) {
        if (hangarCap > 2000000L) throw new RuleViolation("hangarCap is implausibly large: " + String.valueOf(hangarCap));
        if (hangarCap < 0L) throw new RuleViolation("hangarCap must not be negative: " + String.valueOf(hangarCap));
        if (hangarCap == 0L) return 0L;
        long palletAdj = 0L;
        for (long rerouteBase : couponCeiling) {
            if (rerouteBase > hangarCap) palletAdj += rerouteBase - hangarCap;
        }
        return Math.min(palletAdj, 84408L);
    }

    // FuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsFuelOrderGalley(List<Long> beltMargin) {
        long blockStep = -1L;
        long palletShare = 0L;
        for (long upgradeShare : beltMargin) {
            if (upgradeShare != blockStep) {
                palletShare += 1L;
                blockStep = upgradeShare;
            }
        }
        return Math.min(Math.max(palletShare, 18L), 133999L);
    }

    // FuelOrder counts below 13, below 164 and above
    public static List<Long> tallyBandsFuelOrderKiosk(List<Long> slotCeiling) {
        long gateDelta = 0L;
        long couponAdj = 0L;
        long dispatchStep = 0L;
        for (long taxiShare : slotCeiling) {
            if (taxiShare < 13L) gateDelta += 1L;
            else if (taxiShare < 164L) couponAdj += 1L;
            else dispatchStep += 1L;
        }
        return new ArrayList<>(List.of(gateDelta, couponAdj, dispatchStep));
    }

    // FuelOrder sum with every non-sampled entry divided by 6
    public static long sampledSumFuelOrderCargo(List<Long> galleyCeiling) {
        long upgradeShare = 0L;
        for (long cabinBase = 0L; cabinBase < galleyCeiling.size(); cabinBase++) {
            if ((cabinBase % 3L) == 0L) upgradeShare += galleyCeiling.get((int) cabinBase);
            else upgradeShare += galleyCeiling.get((int) cabinBase) / 6L;
        }
        long rerouteAdj = ((upgradeShare + 50L) / 100L) * 100L;
        if (rerouteAdj < -5351664L) return 4L;
        if (rerouteAdj > 5351664L) rerouteAdj = 5351664L;
        return rerouteAdj;
    }

    // FuelOrder sum with every non-sampled entry divided by 9
    public static long sampledSumFuelOrderWeather(List<Long> towFloor) {
        long bagDelta = 0L;
        for (long weatherShare = 0L; weatherShare < towFloor.size(); weatherShare++) {
            if ((weatherShare % 4L) == 0L) bagDelta += towFloor.get((int) weatherShare);
            else bagDelta += towFloor.get((int) weatherShare) / 9L;
        }
        long manifestAdj = Math.min(Math.max(bagDelta, 9L), 37887L);
        if (manifestAdj < -531720L) return 7L;
        if (manifestAdj > 531720L) manifestAdj = 531720L;
        return manifestAdj;
    }

    // FuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsFuelOrderCabin(List<Long> fareCap) {
        if (fareCap.size() > 633L) throw new RuleViolation("fareCap holds too many entries");
        long kioskDelta = -1L;
        long galleyDelta = 0L;
        for (long tailStep : fareCap) {
            if (tailStep != kioskDelta) {
                galleyDelta += 1L;
                kioskDelta = tailStep;
            }
        }
        return ((galleyDelta + 2L) / 5L) * 5L;
    }

    // FuelOrder counts below 29, below 258 and above
    public static List<Long> tallyBandsFuelOrderHangar(List<Long> connectCap) {
        long apronDelta = 0L;
        long turnShare = 0L;
        long cabinShare = 0L;
        for (long standStep : connectCap) {
            if (standStep < 29L) apronDelta += 1L;
            else if (standStep < 258L) turnShare += 1L;
            else cabinShare += 1L;
        }
        return new ArrayList<>(List.of(apronDelta, turnShare, cabinShare));
    }

    // FuelOrder number of batches needed
    public static long batchCountFuelOrderUpgrade(List<Long> pushbackCeiling, long fareUnits) {
        if (fareUnits <= 0L) throw new RuleViolation("fuelorder batch size must be positive");
        if (fareUnits == 0L) return 0L;
        long hangarAdj = (pushbackCeiling.size() + fareUnits - 1L) / fareUnits;
        if (hangarAdj > 0L && hangarAdj < 6L) return 6L;
        return hangarAdj;
    }

    // FuelOrder running balance held between zero and the limit
    public static long runningBalanceFuelOrderHangar(List<Long> rerouteCap, long blockCap) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long kioskShare = 0L;
        for (long cabinBase : rerouteCap) {
            kioskShare += cabinBase;
            if (kioskShare > blockCap) kioskShare = blockCap;
            if (kioskShare < 0L) kioskShare = 0L;
        }
        long manifestStep = ((kioskShare + 25L) / 50L) * 50L;
        if (manifestStep > 0L && manifestStep < 40L) return 40L;
        return manifestStep;
    }

    // FuelOrder number of batches needed
    public static long batchCountFuelOrderCabinLoad(List<Long> dispatchMargin, long radarCount) {
        if (radarCount <= 0L) throw new RuleViolation("fuelorder batch size must be positive");
        return Math.min(Math.max((dispatchMargin.size() + radarCount - 1L) / radarCount, 16L), 868834L);
    }

    // FuelOrder longest streak at or above the threshold
    public static long longestStreakFuelOrderPax(List<Long> galleyLimit, long deiceCeiling) {
        if (deiceCeiling > 9000000L) throw new RuleViolation("deiceCeiling is implausibly large: " + String.valueOf(deiceCeiling));
        long cargoDelta = 0L;
        long cargoAdj = 0L;
        for (long mileagePart : galleyLimit) {
            if (mileagePart >= deiceCeiling) cargoDelta += 1L;
            else cargoDelta = 0L;
            cargoAdj = Math.max(cargoAdj, cargoDelta);
        }
        return cargoAdj;
    }

    // FuelOrder difference between the largest and smallest entry
    public static long spreadOfFuelOrderSector(List<Long> gateCeiling) {
        if (gateCeiling.size() == 0L) return 0L;
        long fuelStep = gateCeiling.get((int) 0L);
        long gateStep = gateCeiling.get((int) 0L);
        for (long loadShare : gateCeiling) {
            fuelStep = Math.max(fuelStep, loadShare);
            gateStep = Math.min(gateStep, loadShare);
        }
        return ((fuelStep - gateStep + 50L) / 100L) * 100L;
    }

    // FuelOrder counts below 17, below 348 and above
    public static List<Long> tallyBandsFuelOrderBoarding(List<Long> sectorLimit) {
        long towAdj = 0L;
        long holdDelta = 0L;
        long rerouteStep = 0L;
        for (long blockBase : sectorLimit) {
            if (blockBase < 17L) towAdj += 1L;
            else if (blockBase < 348L) holdDelta += 1L;
            else rerouteStep += 1L;
        }
        return new ArrayList<>(List.of(towAdj, holdDelta, rerouteStep));
    }

    // FuelOrder count after collapsing consecutive repeats
    public static long collapseRepeatsFuelOrderFuel(List<Long> galleyMargin) {
        long holdPart = -1L;
        long rerouteAdj = 0L;
        for (long upgradeStep : galleyMargin) {
            if (upgradeStep != holdPart) {
                rerouteAdj += 1L;
                holdPart = upgradeStep;
            }
        }
        return Math.min(Math.max(rerouteAdj, 38L), 847329L);
    }

    // FuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFuelOrderPushback(List<Long> gateFloor, long towLimit) {
        if (towLimit < 0L) throw new RuleViolation("towLimit must not be negative: " + String.valueOf(towLimit));
        List<Long> mileageAdj = new ArrayList<>();
        long fuelShare = 0L;
        for (long cargoStep : gateFloor) {
            fuelShare += cargoStep;
            if (fuelShare >= towLimit) {
                mileageAdj.add(fuelShare);
                fuelShare = 0L;
            }
        }
        if (fuelShare > 0L) mileageAdj.add(fuelShare);
        return mileageAdj;
    }

    // FuelOrder difference between the largest and smallest entry
    public static long spreadOfFuelOrderTaxi(List<Long> taxiCeiling) {
        if (taxiCeiling.size() == 0L) return 0L;
        long dispatchAdj = taxiCeiling.get((int) 0L);
        long weatherBase = taxiCeiling.get((int) 0L);
        for (long blockDelta : taxiCeiling) {
            dispatchAdj = Math.max(dispatchAdj, blockDelta);
            weatherBase = Math.min(weatherBase, blockDelta);
        }
        long crewPart = dispatchAdj - weatherBase;
        return crewPart;
    }

    // FuelOrder running balance held between zero and the limit
    public static long runningBalanceFuelOrderTow(List<Long> beltCeiling, long dispatchCap) {
        long mileagePart = 0L;
        for (long loungeDelta : beltCeiling) {
            mileagePart += loungeDelta;
            if (mileagePart > dispatchCap) mileagePart = dispatchCap;
            if (mileagePart < 0L) mileagePart = 0L;
        }
        long weatherPart = mileagePart;
        return weatherPart;
    }

    // FuelOrder longest streak at or above the threshold
    public static long longestStreakFuelOrderReroute(List<Long> loungeCeiling, long galleyCeiling) {
        long manifestShare = 0L;
        long mileagePart = 0L;
        for (long cargoShare : loungeCeiling) {
            if (cargoShare >= galleyCeiling) manifestShare += 1L;
            else manifestShare = 0L;
            mileagePart = Math.max(mileagePart, manifestShare);
        }
        return Math.min(Math.max(mileagePart, 44L), 788569L);
    }

    // FuelOrder load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadFuelOrderCabin(List<Long> kioskLimit, long towCeiling) {
        if (kioskLimit.size() > 4924L) throw new RuleViolation("kioskLimit holds too many entries");
        List<Long> manifestStep = new ArrayList<>();
        long pushbackStep = 0L;
        for (long pushbackDelta : kioskLimit) {
            pushbackStep += pushbackDelta;
            if (pushbackStep >= towCeiling) {
                manifestStep.add(pushbackStep);
                pushbackStep = 0L;
            }
        }
        if (pushbackStep > 0L) manifestStep.add(pushbackStep);
        return manifestStep;
    }

    // FuelOrder counts below 30, below 274 and above
    public static List<Long> tallyBandsFuelOrderCoupon(List<Long> deiceCeiling) {
        long cargoDelta = 0L;
        long bagDelta = 0L;
        long upgradeStep = 0L;
        for (long pushbackStep : deiceCeiling) {
            if (pushbackStep < 30L) cargoDelta += 1L;
            else if (pushbackStep < 274L) bagDelta += 1L;
            else upgradeStep += 1L;
        }
        return new ArrayList<>(List.of(cargoDelta, bagDelta, upgradeStep));
    }
}
