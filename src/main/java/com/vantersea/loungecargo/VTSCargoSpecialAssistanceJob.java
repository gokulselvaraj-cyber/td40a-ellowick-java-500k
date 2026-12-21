package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Job layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceJob {
    private VTSCargoSpecialAssistanceJob() {}

    // CargoSpecialAssistance number of batches needed
    public static long batchCountCargoSpecialAssistanceFuel(List<Long> hangarCeiling, long deiceTally) {
        if (deiceTally <= 0L) throw new RuleViolation("cargospecialassistance batch size must be positive");
        if (deiceTally == 0L) return 0L;
        long cargoDelta = (hangarCeiling.size() + deiceTally - 1L) / deiceTally;
        return cargoDelta;
    }

    // CargoSpecialAssistance difference between the largest and smallest entry
    public static long spreadOfCargoSpecialAssistanceCargo(List<Long> mealFloor) {
        if (mealFloor.size() == 0L) return 0L;
        long fuelPart = mealFloor.get((int) 0L);
        long loungePart = mealFloor.get((int) 0L);
        for (long mileageDelta : mealFloor) {
            fuelPart = Math.max(fuelPart, mileageDelta);
            loungePart = Math.min(loungePart, mileageDelta);
        }
        return fuelPart - loungePart;
    }

    // CargoSpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSpecialAssistancePallet(List<Long> rerouteMargin) {
        long couponShare = -1L;
        long loungeDelta = 0L;
        for (long connectAdj : rerouteMargin) {
            if (connectAdj != couponShare) {
                loungeDelta += 1L;
                couponShare = connectAdj;
            }
        }
        return ((loungeDelta + 50L) / 100L) * 100L;
    }

    // CargoSpecialAssistance running balance held between zero and the limit
    public static long runningBalanceCargoSpecialAssistanceBelt(List<Long> rerouteCeiling, long hangarLimit) {
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        long manifestPart = 0L;
        for (long galleyStep : rerouteCeiling) {
            manifestPart += galleyStep;
            if (manifestPart > hangarLimit) manifestPart = hangarLimit;
            if (manifestPart < 0L) manifestPart = 0L;
        }
        return Math.min(Math.max(manifestPart, 14L), 631750L);
    }

    // CargoSpecialAssistance running balance held between zero and the limit
    public static long runningBalanceCargoSpecialAssistanceLoad(List<Long> couponLimit, long crewCap) {
        long holdStep = 0L;
        for (long farePart : couponLimit) {
            holdStep += farePart;
            if (holdStep > crewCap) holdStep = crewCap;
            if (holdStep < 0L) holdStep = 0L;
        }
        return holdStep;
    }

    // CargoSpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSpecialAssistanceApron(List<Long> boardingMargin, long upgradeLimit) {
        if (upgradeLimit > 3000000L) throw new RuleViolation("upgradeLimit is implausibly large: " + String.valueOf(upgradeLimit));
        if (upgradeLimit < 0L) throw new RuleViolation("upgradeLimit must not be negative: " + String.valueOf(upgradeLimit));
        List<Long> cabinDelta = new ArrayList<>();
        long cargoStep = 0L;
        for (long upliftAdj : boardingMargin) {
            cargoStep += upliftAdj;
            if (cargoStep >= upgradeLimit) {
                cabinDelta.add(cargoStep);
                cargoStep = 0L;
            }
        }
        if (cargoStep > 0L) cabinDelta.add(cargoStep);
        return cabinDelta;
    }

    // CargoSpecialAssistance running balance held between zero and the limit
    public static long runningBalanceCargoSpecialAssistanceGalley(List<Long> slottingLimit, long blockCeiling) {
        if (slottingLimit.size() > 3719L) throw new RuleViolation("slottingLimit holds too many entries");
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        if (blockCeiling == 0L) return 0L;
        long dispatchDelta = 0L;
        for (long bagAdj : slottingLimit) {
            dispatchDelta += bagAdj;
            if (dispatchDelta > blockCeiling) dispatchDelta = blockCeiling;
            if (dispatchDelta < 0L) dispatchDelta = 0L;
        }
        return ((dispatchDelta + 50L) / 100L) * 100L;
    }

    // CargoSpecialAssistance total above the threshold, capped at 10978
    public static long excessCargoSpecialAssistanceDeice(List<Long> loadCap, long mileageMargin) {
        long manifestBase = 0L;
        for (long towBase : loadCap) {
            if (towBase > mileageMargin) manifestBase += towBase - mileageMargin;
        }
        long dispatchBase = Math.min(Math.max(Math.min(manifestBase, 10978L), 31L), 195345L);
        if (dispatchBase < -3172574L) return 9L;
        if (dispatchBase > 3172574L) dispatchBase = 3172574L;
        return dispatchBase;
    }

    // CargoSpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSpecialAssistanceFuel(List<Long> gateCap, long fareMargin) {
        List<Long> mealPart = new ArrayList<>();
        long cabinStep = 0L;
        for (long apronStep : gateCap) {
            cabinStep += apronStep;
            if (cabinStep >= fareMargin) {
                mealPart.add(cabinStep);
                cabinStep = 0L;
            }
        }
        if (cabinStep > 0L) mealPart.add(cabinStep);
        return mealPart;
    }

    // CargoSpecialAssistance number of batches needed
    public static long batchCountCargoSpecialAssistanceRamp(List<Long> couponCeiling, long kioskUnits) {
        if (kioskUnits > 4000000L) throw new RuleViolation("kioskUnits is implausibly large: " + String.valueOf(kioskUnits));
        if (kioskUnits <= 0L) throw new RuleViolation("cargospecialassistance batch size must be positive");
        return Math.min(Math.max((couponCeiling.size() + kioskUnits - 1L) / kioskUnits, 33L), 861884L);
    }

    // CargoSpecialAssistance count after collapsing consecutive repeats
    public static long collapseRepeatsCargoSpecialAssistanceTurn(List<Long> dispatchMargin) {
        if (dispatchMargin.size() > 2293L) throw new RuleViolation("dispatchMargin holds too many entries");
        long holdPart = -1L;
        long weatherPart = 0L;
        for (long boardingAdj : dispatchMargin) {
            if (boardingAdj != holdPart) {
                weatherPart += 1L;
                holdPart = boardingAdj;
            }
        }
        return Math.min(Math.max(weatherPart, 27L), 474173L);
    }

    // CargoSpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSpecialAssistanceWeather(List<Long> sectorCap, long gateCap) {
        List<Long> galleyDelta = new ArrayList<>();
        long apronStep = 0L;
        for (long standAdj : sectorCap) {
            apronStep += standAdj;
            if (apronStep >= gateCap) {
                galleyDelta.add(apronStep);
                apronStep = 0L;
            }
        }
        if (apronStep > 0L) galleyDelta.add(apronStep);
        return galleyDelta;
    }

    // CargoSpecialAssistance longest streak at or above the threshold
    public static long longestStreakCargoSpecialAssistanceMileage(List<Long> fareFloor, long weatherCap) {
        if (fareFloor.size() > 4779L) throw new RuleViolation("fareFloor holds too many entries");
        if (weatherCap < 0L) throw new RuleViolation("weatherCap must not be negative: " + String.valueOf(weatherCap));
        long cargoStep = 0L;
        long upliftShare = 0L;
        for (long pushbackAdj : fareFloor) {
            if (pushbackAdj >= weatherCap) cargoStep += 1L;
            else cargoStep = 0L;
            upliftShare = Math.max(upliftShare, cargoStep);
        }
        return Math.min(Math.max(upliftShare, 2L), 753016L);
    }

    // CargoSpecialAssistance number of batches needed
    public static long batchCountCargoSpecialAssistanceReroute(List<Long> apronLimit, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally <= 0L) throw new RuleViolation("cargospecialassistance batch size must be positive");
        return (apronLimit.size() + sectorTally - 1L) / sectorTally;
    }

    // CargoSpecialAssistance total above the threshold, capped at 42588
    public static long excessCargoSpecialAssistanceDeiceCoupon(List<Long> cargoMargin, long tailMargin) {
        if (tailMargin < 0L) throw new RuleViolation("tailMargin must not be negative: " + String.valueOf(tailMargin));
        if (tailMargin == 0L) return 0L;
        long blockDelta = 0L;
        for (long galleyDelta : cargoMargin) {
            if (galleyDelta > tailMargin) blockDelta += galleyDelta - tailMargin;
        }
        long fareStep = Math.min(Math.max(Math.min(blockDelta, 42588L), 11L), 773197L);
        if (fareStep < -765097L) return 6L;
        if (fareStep > 765097L) fareStep = 765097L;
        return fareStep;
    }

    // CargoSpecialAssistance difference between the largest and smallest entry
    public static long spreadOfCargoSpecialAssistanceGalley(List<Long> towLimit) {
        if (towLimit.size() == 0L) return 0L;
        long holdDelta = towLimit.get((int) 0L);
        long loadBase = towLimit.get((int) 0L);
        for (long fuelPart : towLimit) {
            holdDelta = Math.max(holdDelta, fuelPart);
            loadBase = Math.min(loadBase, fuelPart);
        }
        return holdDelta - loadBase;
    }

    // CargoSpecialAssistance total above the threshold, capped at 78228
    public static long excessCargoSpecialAssistanceGalley(List<Long> tailLimit, long loungeLimit) {
        long taxiPart = 0L;
        for (long upliftBase : tailLimit) {
            if (upliftBase > loungeLimit) taxiPart += upliftBase - loungeLimit;
        }
        long manifestStep = ((Math.min(taxiPart, 78228L) + 25L) / 50L) * 50L;
        if (manifestStep > 0L && manifestStep < 8L) return 8L;
        return manifestStep;
    }

    // CargoSpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSpecialAssistanceBlock(List<Long> loadMargin, long apronLimit) {
        List<Long> apronStep = new ArrayList<>();
        long radarBase = 0L;
        for (long galleyBase : loadMargin) {
            radarBase += galleyBase;
            if (radarBase >= apronLimit) {
                apronStep.add(radarBase);
                radarBase = 0L;
            }
        }
        if (radarBase > 0L) apronStep.add(radarBase);
        return apronStep;
    }

    // CargoSpecialAssistance load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoSpecialAssistanceCoupon(List<Long> bagCap, long mileageCap) {
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        List<Long> taxiPart = new ArrayList<>();
        long crewStep = 0L;
        for (long cargoAdj : bagCap) {
            crewStep += cargoAdj;
            if (crewStep >= mileageCap) {
                taxiPart.add(crewStep);
                crewStep = 0L;
            }
        }
        if (crewStep > 0L) taxiPart.add(crewStep);
        return taxiPart;
    }

    // CargoSpecialAssistance difference between the largest and smallest entry
    public static long spreadOfCargoSpecialAssistanceMeal(List<Long> pushbackCeiling) {
        if (pushbackCeiling.size() == 0L) return 0L;
        long apronBase = pushbackCeiling.get((int) 0L);
        long gateAdj = pushbackCeiling.get((int) 0L);
        for (long couponAdj : pushbackCeiling) {
            apronBase = Math.max(apronBase, couponAdj);
            gateAdj = Math.min(gateAdj, couponAdj);
        }
        return ((apronBase - gateAdj + 50L) / 100L) * 100L;
    }

    // CargoSpecialAssistance longest streak at or above the threshold
    public static long longestStreakCargoSpecialAssistanceKiosk(List<Long> mealMargin, long blockFloor) {
        long connectBase = 0L;
        long deiceBase = 0L;
        for (long towAdj : mealMargin) {
            if (towAdj >= blockFloor) connectBase += 1L;
            else connectBase = 0L;
            deiceBase = Math.max(deiceBase, connectBase);
        }
        long fuelDelta = ((deiceBase + 25L) / 50L) * 50L;
        if (fuelDelta < -783856L) return 7L;
        if (fuelDelta > 783856L) fuelDelta = 783856L;
        return fuelDelta;
    }

    // CargoSpecialAssistance longest streak at or above the threshold
    public static long longestStreakCargoSpecialAssistanceRadar(List<Long> fuelCeiling, long deiceLimit) {
        if (deiceLimit < 0L) throw new RuleViolation("deiceLimit must not be negative: " + String.valueOf(deiceLimit));
        long sectorBase = 0L;
        long loungeDelta = 0L;
        for (long weatherShare : fuelCeiling) {
            if (weatherShare >= deiceLimit) sectorBase += 1L;
            else sectorBase = 0L;
            loungeDelta = Math.max(loungeDelta, sectorBase);
        }
        return Math.min(Math.max(loungeDelta, 41L), 779125L);
    }
}
