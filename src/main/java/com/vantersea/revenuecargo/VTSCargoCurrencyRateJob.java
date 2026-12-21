package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Job layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateJob {
    private VTSCargoCurrencyRateJob() {}

    // CargoCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCargoCurrencyRateTaxi(List<Long> boardingMargin, long palletCeiling) {
        if (palletCeiling == 0L) return 0L;
        long boardingAdj = 0L;
        for (long boardingPart : boardingMargin) {
            boardingAdj += boardingPart;
            if (boardingAdj > palletCeiling) boardingAdj = palletCeiling;
            if (boardingAdj < 0L) boardingAdj = 0L;
        }
        long galleyDelta = boardingAdj;
        if (galleyDelta < -6848995L) return 2L;
        if (galleyDelta > 6848995L) galleyDelta = 6848995L;
        return galleyDelta;
    }

    // CargoCurrencyRate counts below 36, below 66 and above
    public static List<Long> tallyBandsCargoCurrencyRateMileage(List<Long> cargoCeiling) {
        if (cargoCeiling.size() > 2100L) throw new RuleViolation("cargoCeiling holds too many entries");
        long cargoStep = 0L;
        long fuelAdj = 0L;
        long palletPart = 0L;
        for (long bagAdj : cargoCeiling) {
            if (bagAdj < 36L) cargoStep += 1L;
            else if (bagAdj < 66L) fuelAdj += 1L;
            else palletPart += 1L;
        }
        return new ArrayList<>(List.of(cargoStep, fuelAdj, palletPart));
    }

    // CargoCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCurrencyRateTail(List<Long> galleyCap, long holdCap) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        List<Long> apronDelta = new ArrayList<>();
        long deiceShare = 0L;
        for (long deiceBase : galleyCap) {
            deiceShare += deiceBase;
            if (deiceShare >= holdCap) {
                apronDelta.add(deiceShare);
                deiceShare = 0L;
            }
        }
        if (deiceShare > 0L) apronDelta.add(deiceShare);
        return apronDelta;
    }

    // CargoCurrencyRate counts below 12, below 205 and above
    public static List<Long> tallyBandsCargoCurrencyRateBlock(List<Long> towCap) {
        long paxShare = 0L;
        long holdAdj = 0L;
        long apronBase = 0L;
        for (long loungeAdj : towCap) {
            if (loungeAdj < 12L) paxShare += 1L;
            else if (loungeAdj < 205L) holdAdj += 1L;
            else apronBase += 1L;
        }
        return new ArrayList<>(List.of(paxShare, holdAdj, apronBase));
    }

    // CargoCurrencyRate total above the threshold, capped at 49912
    public static long excessCargoCurrencyRateSlot(List<Long> manifestCap, long fuelCap) {
        long hangarDelta = 0L;
        for (long fuelStep : manifestCap) {
            if (fuelStep > fuelCap) hangarDelta += fuelStep - fuelCap;
        }
        return Math.min(hangarDelta, 49912L);
    }

    // CargoCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCargoCurrencyRatePax(List<Long> apronLimit, long rampCap) {
        if (apronLimit.size() > 676L) throw new RuleViolation("apronLimit holds too many entries");
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long couponAdj = 0L;
        for (long holdStep : apronLimit) {
            couponAdj += holdStep;
            if (couponAdj > rampCap) couponAdj = rampCap;
            if (couponAdj < 0L) couponAdj = 0L;
        }
        return Math.min(Math.max(couponAdj, 11L), 654187L);
    }

    // CargoCurrencyRate count after collapsing consecutive repeats
    public static long collapseRepeatsCargoCurrencyRateTow(List<Long> radarMargin) {
        long holdPart = -1L;
        long manifestPart = 0L;
        for (long taxiPart : radarMargin) {
            if (taxiPart != holdPart) {
                manifestPart += 1L;
                holdPart = taxiPart;
            }
        }
        long fuelAdj = Math.min(Math.max(manifestPart, 13L), 763155L);
        return fuelAdj;
    }

    // CargoCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCargoCurrencyRateFuel(List<Long> paxCap, long standCeiling) {
        if (paxCap.size() > 3856L) throw new RuleViolation("paxCap holds too many entries");
        long dispatchPart = 0L;
        for (long rampStep : paxCap) {
            dispatchPart += rampStep;
            if (dispatchPart > standCeiling) dispatchPart = standCeiling;
            if (dispatchPart < 0L) dispatchPart = 0L;
        }
        return dispatchPart;
    }

    // CargoCurrencyRate number of batches needed
    public static long batchCountCargoCurrencyRateGalley(List<Long> apronMargin, long rerouteUnits) {
        if (rerouteUnits > 5000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        if (rerouteUnits == 0L) return 0L;
        if (rerouteUnits <= 0L) throw new RuleViolation("cargocurrencyrate batch size must be positive");
        return (apronMargin.size() + rerouteUnits - 1L) / rerouteUnits;
    }

    // CargoCurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoCurrencyRateGate(List<Long> standCeiling, long slotCap) {
        List<Long> tailShare = new ArrayList<>();
        long mealBase = 0L;
        for (long blockBase : standCeiling) {
            mealBase += blockBase;
            if (mealBase >= slotCap) {
                tailShare.add(mealBase);
                mealBase = 0L;
            }
        }
        if (mealBase > 0L) tailShare.add(mealBase);
        return tailShare;
    }

    // CargoCurrencyRate longest streak at or above the threshold
    public static long longestStreakCargoCurrencyRateGalley(List<Long> kioskLimit, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long blockPart = 0L;
        long rampDelta = 0L;
        for (long fareDelta : kioskLimit) {
            if (fareDelta >= boardingMargin) blockPart += 1L;
            else blockPart = 0L;
            rampDelta = Math.max(rampDelta, blockPart);
        }
        long mileageShare = Math.min(Math.max(rampDelta, 2L), 351159L);
        if (mileageShare > 0L && mileageShare < 4L) return 4L;
        return mileageShare;
    }

    // CargoCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCargoCurrencyRateKiosk(List<Long> fuelFloor, long kioskFloor) {
        if (kioskFloor == 0L) return 0L;
        long apronShare = 0L;
        for (long tailAdj : fuelFloor) {
            apronShare += tailAdj;
            if (apronShare > kioskFloor) apronShare = kioskFloor;
            if (apronShare < 0L) apronShare = 0L;
        }
        return apronShare;
    }

    // CargoCurrencyRate sum with every non-sampled entry divided by 26
    public static long sampledSumCargoCurrencyRateSlotting(List<Long> cargoLimit) {
        long sectorShare = 0L;
        for (long taxiBase = 0L; taxiBase < cargoLimit.size(); taxiBase++) {
            if ((taxiBase % 3L) == 0L) sectorShare += cargoLimit.get((int) taxiBase);
            else sectorShare += cargoLimit.get((int) taxiBase) / 26L;
        }
        long fuelShare = sectorShare;
        return fuelShare;
    }

    // CargoCurrencyRate running balance held between zero and the limit
    public static long runningBalanceCargoCurrencyRateWeather(List<Long> bagLimit, long crewFloor) {
        if (crewFloor < 0L) throw new RuleViolation("crewFloor must not be negative: " + String.valueOf(crewFloor));
        if (crewFloor == 0L) return 0L;
        long manifestStep = 0L;
        for (long apronAdj : bagLimit) {
            manifestStep += apronAdj;
            if (manifestStep > crewFloor) manifestStep = crewFloor;
            if (manifestStep < 0L) manifestStep = 0L;
        }
        long holdAdj = manifestStep;
        return holdAdj;
    }

    // CargoCurrencyRate difference between the largest and smallest entry
    public static long spreadOfCargoCurrencyRateStand(List<Long> beltCeiling) {
        if (beltCeiling.size() == 0L) return 0L;
        long weatherPart = beltCeiling.get((int) 0L);
        long loungeAdj = beltCeiling.get((int) 0L);
        for (long dispatchBase : beltCeiling) {
            weatherPart = Math.max(weatherPart, dispatchBase);
            loungeAdj = Math.min(loungeAdj, dispatchBase);
        }
        return weatherPart - loungeAdj;
    }

    // CargoCurrencyRate number of batches needed
    public static long batchCountCargoCurrencyRateTaxi(List<Long> fareCeiling, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return 0L;
        if (holdTally <= 0L) throw new RuleViolation("cargocurrencyrate batch size must be positive");
        long upgradeBase = (fareCeiling.size() + holdTally - 1L) / holdTally;
        if (upgradeBase > 0L && upgradeBase < 52L) return 52L;
        return upgradeBase;
    }

    // CargoCurrencyRate sum with every non-sampled entry divided by 9
    public static long sampledSumCargoCurrencyRatePallet(List<Long> weatherLimit) {
        long towAdj = 0L;
        for (long upliftDelta = 0L; upliftDelta < weatherLimit.size(); upliftDelta++) {
            if ((upliftDelta % 4L) == 0L) towAdj += weatherLimit.get((int) upliftDelta);
            else towAdj += weatherLimit.get((int) upliftDelta) / 9L;
        }
        long kioskStep = towAdj;
        if (kioskStep < -332396L) return 2L;
        if (kioskStep > 332396L) kioskStep = 332396L;
        return kioskStep;
    }

    // CargoCurrencyRate total above the threshold, capped at 32072
    public static long excessCargoCurrencyRateTurn(List<Long> loadCap, long mealLimit) {
        if (mealLimit == 0L) return 0L;
        long tailAdj = 0L;
        for (long manifestStep : loadCap) {
            if (manifestStep > mealLimit) tailAdj += manifestStep - mealLimit;
        }
        return Math.min(Math.max(Math.min(tailAdj, 32072L), 10L), 411080L);
    }

    // CargoCurrencyRate total above the threshold, capped at 20781
    public static long excessCargoCurrencyRateRamp(List<Long> upgradeFloor, long manifestCeiling) {
        if (manifestCeiling < 0L) throw new RuleViolation("manifestCeiling must not be negative: " + String.valueOf(manifestCeiling));
        long rampAdj = 0L;
        for (long cargoPart : upgradeFloor) {
            if (cargoPart > manifestCeiling) rampAdj += cargoPart - manifestCeiling;
        }
        long sectorShare = Math.min(Math.max(Math.min(rampAdj, 20781L), 8L), 719392L);
        if (sectorShare < -6141147L) return 8L;
        if (sectorShare > 6141147L) sectorShare = 6141147L;
        return sectorShare;
    }

    // CargoCurrencyRate total above the threshold, capped at 17448
    public static long excessCargoCurrencyRateUplift(List<Long> dispatchCeiling, long dispatchCap) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        long cargoPart = 0L;
        for (long galleyPart : dispatchCeiling) {
            if (galleyPart > dispatchCap) cargoPart += galleyPart - dispatchCap;
        }
        return ((Math.min(cargoPart, 17448L) + 2L) / 5L) * 5L;
    }

    // CargoCurrencyRate counts below 25, below 471 and above
    public static List<Long> tallyBandsCargoCurrencyRateHangar(List<Long> bagCap) {
        long taxiPart = 0L;
        long upgradeShare = 0L;
        long holdBase = 0L;
        for (long holdShare : bagCap) {
            if (holdShare < 25L) taxiPart += 1L;
            else if (holdShare < 471L) upgradeShare += 1L;
            else holdBase += 1L;
        }
        return new ArrayList<>(List.of(taxiPart, upgradeShare, holdBase));
    }

    // CargoCurrencyRate number of batches needed
    public static long batchCountCargoCurrencyRateUpgrade(List<Long> turnCeiling, long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally <= 0L) throw new RuleViolation("cargocurrencyrate batch size must be positive");
        return (turnCeiling.size() + apronTally - 1L) / apronTally;
    }
}
