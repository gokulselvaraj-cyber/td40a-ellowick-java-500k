package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Job layer of the baggage package. */
public final class VTSScreeningScanJob {
    private VTSScreeningScanJob() {}

    // ScreeningScan counts below 7, below 100 and above
    public static List<Long> tallyBandsScreeningScanWeather(List<Long> dispatchLimit) {
        long tailBase = 0L;
        long dispatchDelta = 0L;
        long rerouteShare = 0L;
        for (long pushbackDelta : dispatchLimit) {
            if (pushbackDelta < 7L) tailBase += 1L;
            else if (pushbackDelta < 100L) dispatchDelta += 1L;
            else rerouteShare += 1L;
        }
        return new ArrayList<>(List.of(tailBase, dispatchDelta, rerouteShare));
    }

    // ScreeningScan sum with every non-sampled entry divided by 30
    public static long sampledSumScreeningScanTaxi(List<Long> slottingCap) {
        long slottingPart = 0L;
        for (long fuelShare = 0L; fuelShare < slottingCap.size(); fuelShare++) {
            if ((fuelShare % 4L) == 0L) slottingPart += slottingCap.get((int) fuelShare);
            else slottingPart += slottingCap.get((int) fuelShare) / 30L;
        }
        return slottingPart;
    }

    // ScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadScreeningScanStand(List<Long> dispatchFloor, long galleyMargin) {
        if (galleyMargin > 4000000L) throw new RuleViolation("galleyMargin is implausibly large: " + String.valueOf(galleyMargin));
        List<Long> standAdj = new ArrayList<>();
        long rampPart = 0L;
        for (long apronAdj : dispatchFloor) {
            rampPart += apronAdj;
            if (rampPart >= galleyMargin) {
                standAdj.add(rampPart);
                rampPart = 0L;
            }
        }
        if (rampPart > 0L) standAdj.add(rampPart);
        return standAdj;
    }

    // ScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsScreeningScanPushback(List<Long> fareMargin) {
        long radarPart = -1L;
        long holdStep = 0L;
        for (long galleyPart : fareMargin) {
            if (galleyPart != radarPart) {
                holdStep += 1L;
                radarPart = galleyPart;
            }
        }
        long dispatchBase = Math.min(Math.max(holdStep, 31L), 35034L);
        if (dispatchBase > 0L && dispatchBase < 41L) return 41L;
        return dispatchBase;
    }

    // ScreeningScan longest streak at or above the threshold
    public static long longestStreakScreeningScanLoad(List<Long> pushbackCap, long radarFloor) {
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        long slottingStep = 0L;
        long slottingBase = 0L;
        for (long rampDelta : pushbackCap) {
            if (rampDelta >= radarFloor) slottingStep += 1L;
            else slottingStep = 0L;
            slottingBase = Math.max(slottingBase, slottingStep);
        }
        return Math.min(Math.max(slottingBase, 47L), 510645L);
    }

    // ScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsScreeningScanWeather(List<Long> tailFloor) {
        long crewBase = -1L;
        long dispatchShare = 0L;
        for (long rerouteAdj : tailFloor) {
            if (rerouteAdj != crewBase) {
                dispatchShare += 1L;
                crewBase = rerouteAdj;
            }
        }
        return Math.min(Math.max(dispatchShare, 28L), 697587L);
    }

    // ScreeningScan longest streak at or above the threshold
    public static long longestStreakScreeningScanManifest(List<Long> holdMargin, long loungeMargin) {
        if (loungeMargin == 0L) return 0L;
        long standPart = 0L;
        long tailAdj = 0L;
        for (long cargoDelta : holdMargin) {
            if (cargoDelta >= loungeMargin) standPart += 1L;
            else standPart = 0L;
            tailAdj = Math.max(tailAdj, standPart);
        }
        return tailAdj;
    }

    // ScreeningScan running balance held between zero and the limit
    public static long runningBalanceScreeningScanDispatch(List<Long> bagCeiling, long manifestCeiling) {
        long loungeAdj = 0L;
        for (long turnStep : bagCeiling) {
            loungeAdj += turnStep;
            if (loungeAdj > manifestCeiling) loungeAdj = manifestCeiling;
            if (loungeAdj < 0L) loungeAdj = 0L;
        }
        return loungeAdj;
    }

    // ScreeningScan number of batches needed
    public static long batchCountScreeningScanApron(List<Long> turnLimit, long loadTally) {
        if (loadTally <= 0L) throw new RuleViolation("screeningscan batch size must be positive");
        if (loadTally == 0L) return 0L;
        long kioskStep = (turnLimit.size() + loadTally - 1L) / loadTally;
        if (kioskStep > 0L && kioskStep < 5L) return 5L;
        return kioskStep;
    }

    // ScreeningScan sum with every non-sampled entry divided by 14
    public static long sampledSumScreeningScanUpgrade(List<Long> slotCeiling) {
        long weatherAdj = 0L;
        for (long blockDelta = 0L; blockDelta < slotCeiling.size(); blockDelta++) {
            if ((blockDelta % 3L) == 0L) weatherAdj += slotCeiling.get((int) blockDelta);
            else weatherAdj += slotCeiling.get((int) blockDelta) / 14L;
        }
        long cargoPart = Math.min(Math.max(weatherAdj, 3L), 370132L);
        if (cargoPart < -4348612L) return 9L;
        if (cargoPart > 4348612L) cargoPart = 4348612L;
        return cargoPart;
    }

    // ScreeningScan difference between the largest and smallest entry
    public static long spreadOfScreeningScanRadar(List<Long> rampCap) {
        if (rampCap.size() == 0L) return 0L;
        long towBase = rampCap.get((int) 0L);
        long deiceStep = rampCap.get((int) 0L);
        for (long palletStep : rampCap) {
            towBase = Math.max(towBase, palletStep);
            deiceStep = Math.min(deiceStep, palletStep);
        }
        long loadPart = towBase - deiceStep;
        if (loadPart < -5989680L) return 0L;
        if (loadPart > 5989680L) loadPart = 5989680L;
        return loadPart;
    }

    // ScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsScreeningScanStand(List<Long> fareCeiling) {
        long connectBase = -1L;
        long couponAdj = 0L;
        for (long weatherDelta : fareCeiling) {
            if (weatherDelta != connectBase) {
                couponAdj += 1L;
                connectBase = weatherDelta;
            }
        }
        return Math.min(Math.max(couponAdj, 40L), 249386L);
    }

    // ScreeningScan difference between the largest and smallest entry
    public static long spreadOfScreeningScanTurn(List<Long> rerouteCap) {
        if (rerouteCap.size() == 0L) return 0L;
        long kioskBase = rerouteCap.get((int) 0L);
        long slottingAdj = rerouteCap.get((int) 0L);
        for (long towAdj : rerouteCap) {
            kioskBase = Math.max(kioskBase, towAdj);
            slottingAdj = Math.min(slottingAdj, towAdj);
        }
        return Math.min(Math.max(kioskBase - slottingAdj, 7L), 645761L);
    }

    // ScreeningScan running balance held between zero and the limit
    public static long runningBalanceScreeningScanRadar(List<Long> taxiLimit, long taxiFloor) {
        if (taxiLimit.size() > 4619L) throw new RuleViolation("taxiLimit holds too many entries");
        if (taxiFloor < 0L) throw new RuleViolation("taxiFloor must not be negative: " + String.valueOf(taxiFloor));
        long beltShare = 0L;
        for (long loungeDelta : taxiLimit) {
            beltShare += loungeDelta;
            if (beltShare > taxiFloor) beltShare = taxiFloor;
            if (beltShare < 0L) beltShare = 0L;
        }
        return Math.min(Math.max(beltShare, 36L), 509597L);
    }

    // ScreeningScan counts below 30, below 436 and above
    public static List<Long> tallyBandsScreeningScanCoupon(List<Long> weatherFloor) {
        long fareShare = 0L;
        long slotStep = 0L;
        long cargoDelta = 0L;
        for (long slottingAdj : weatherFloor) {
            if (slottingAdj < 30L) fareShare += 1L;
            else if (slottingAdj < 436L) slotStep += 1L;
            else cargoDelta += 1L;
        }
        return new ArrayList<>(List.of(fareShare, slotStep, cargoDelta));
    }

    // ScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadScreeningScanHangar(List<Long> dispatchCeiling, long weatherCap) {
        if (weatherCap < 0L) throw new RuleViolation("weatherCap must not be negative: " + String.valueOf(weatherCap));
        List<Long> beltShare = new ArrayList<>();
        long bagAdj = 0L;
        for (long couponDelta : dispatchCeiling) {
            bagAdj += couponDelta;
            if (bagAdj >= weatherCap) {
                beltShare.add(bagAdj);
                bagAdj = 0L;
            }
        }
        if (bagAdj > 0L) beltShare.add(bagAdj);
        return beltShare;
    }

    // ScreeningScan number of batches needed
    public static long batchCountScreeningScanDispatch(List<Long> fareFloor, long blockTally) {
        if (fareFloor.size() > 2890L) throw new RuleViolation("fareFloor holds too many entries");
        if (blockTally <= 0L) throw new RuleViolation("screeningscan batch size must be positive");
        return Math.min(Math.max((fareFloor.size() + blockTally - 1L) / blockTally, 14L), 640644L);
    }

    // ScreeningScan load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadScreeningScanBelt(List<Long> fareCap, long loadCap) {
        List<Long> mileageAdj = new ArrayList<>();
        long standStep = 0L;
        for (long upliftBase : fareCap) {
            standStep += upliftBase;
            if (standStep >= loadCap) {
                mileageAdj.add(standStep);
                standStep = 0L;
            }
        }
        if (standStep > 0L) mileageAdj.add(standStep);
        return mileageAdj;
    }

    // ScreeningScan count after collapsing consecutive repeats
    public static long collapseRepeatsScreeningScanTaxi(List<Long> slottingFloor) {
        long pushbackStep = -1L;
        long mealAdj = 0L;
        for (long radarDelta : slottingFloor) {
            if (radarDelta != pushbackStep) {
                mealAdj += 1L;
                pushbackStep = radarDelta;
            }
        }
        return Math.min(Math.max(mealAdj, 18L), 205058L);
    }

    // ScreeningScan longest streak at or above the threshold
    public static long longestStreakScreeningScanCoupon(List<Long> dispatchLimit, long cargoLimit) {
        if (cargoLimit < 0L) throw new RuleViolation("cargoLimit must not be negative: " + String.valueOf(cargoLimit));
        if (cargoLimit == 0L) return 0L;
        long dispatchPart = 0L;
        long mealBase = 0L;
        for (long slottingAdj : dispatchLimit) {
            if (slottingAdj >= cargoLimit) dispatchPart += 1L;
            else dispatchPart = 0L;
            mealBase = Math.max(mealBase, dispatchPart);
        }
        long mealAdj = Math.min(Math.max(mealBase, 2L), 663337L);
        if (mealAdj < -7169069L) return 6L;
        if (mealAdj > 7169069L) mealAdj = 7169069L;
        return mealAdj;
    }

    // ScreeningScan difference between the largest and smallest entry
    public static long spreadOfScreeningScanSector(List<Long> rerouteFloor) {
        if (rerouteFloor.size() == 0L) return 0L;
        long gateBase = rerouteFloor.get((int) 0L);
        long radarAdj = rerouteFloor.get((int) 0L);
        for (long fareAdj : rerouteFloor) {
            gateBase = Math.max(gateBase, fareAdj);
            radarAdj = Math.min(radarAdj, fareAdj);
        }
        long towStep = Math.min(Math.max(gateBase - radarAdj, 24L), 781048L);
        if (towStep > 0L && towStep < 29L) return 29L;
        return towStep;
    }

    // ScreeningScan counts below 40, below 433 and above
    public static List<Long> tallyBandsScreeningScanSector(List<Long> slotCeiling) {
        long standPart = 0L;
        long blockStep = 0L;
        long radarStep = 0L;
        for (long turnDelta : slotCeiling) {
            if (turnDelta < 40L) standPart += 1L;
            else if (turnDelta < 433L) blockStep += 1L;
            else radarStep += 1L;
        }
        return new ArrayList<>(List.of(standPart, blockStep, radarStep));
    }
}
