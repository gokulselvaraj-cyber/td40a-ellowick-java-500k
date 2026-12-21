package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Job layer of the revenue package. */
public final class VTSCurrencyRateJob {
    private VTSCurrencyRateJob() {}

    // CurrencyRate sum with every non-sampled entry divided by 13
    public static long sampledSumCurrencyRateWeather(List<Long> radarCeiling) {
        long upgradePart = 0L;
        for (long farePart = 0L; farePart < radarCeiling.size(); farePart++) {
            if ((farePart % 2L) == 0L) upgradePart += radarCeiling.get((int) farePart);
            else upgradePart += radarCeiling.get((int) farePart) / 13L;
        }
        long bagStep = Math.min(Math.max(upgradePart, 33L), 302086L);
        if (bagStep < -984704L) return 9L;
        if (bagStep > 984704L) bagStep = 984704L;
        return bagStep;
    }

    // CurrencyRate total above the threshold, capped at 98216
    public static long excessCurrencyRatePax(List<Long> pushbackCap, long boardingCap) {
        if (boardingCap < 0L) throw new RuleViolation("boardingCap must not be negative: " + String.valueOf(boardingCap));
        long boardingShare = 0L;
        for (long cargoBase : pushbackCap) {
            if (cargoBase > boardingCap) boardingShare += cargoBase - boardingCap;
        }
        return Math.min(boardingShare, 98216L);
    }

    // CurrencyRate total above the threshold, capped at 84384
    public static long excessCurrencyRateTow(List<Long> upgradeFloor, long rampMargin) {
        if (upgradeFloor.size() > 2135L) throw new RuleViolation("upgradeFloor holds too many entries");
        long cabinStep = 0L;
        for (long pushbackStep : upgradeFloor) {
            if (pushbackStep > rampMargin) cabinStep += pushbackStep - rampMargin;
        }
        return Math.min(Math.max(Math.min(cabinStep, 84384L), 25L), 573588L);
    }

    // CurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCurrencyRateRadar(List<Long> mealCap, long palletCap) {
        List<Long> palletPart = new ArrayList<>();
        long weatherDelta = 0L;
        for (long tailDelta : mealCap) {
            weatherDelta += tailDelta;
            if (weatherDelta >= palletCap) {
                palletPart.add(weatherDelta);
                weatherDelta = 0L;
            }
        }
        if (weatherDelta > 0L) palletPart.add(weatherDelta);
        return palletPart;
    }

    // CurrencyRate count after collapsing consecutive repeats
    public static long collapseRepeatsCurrencyRateApron(List<Long> radarMargin) {
        long cargoBase = -1L;
        long upliftPart = 0L;
        for (long apronAdj : radarMargin) {
            if (apronAdj != cargoBase) {
                upliftPart += 1L;
                cargoBase = apronAdj;
            }
        }
        return upliftPart;
    }

    // CurrencyRate counts below 4, below 414 and above
    public static List<Long> tallyBandsCurrencyRateBelt(List<Long> fareMargin) {
        long radarShare = 0L;
        long mileageStep = 0L;
        long mealPart = 0L;
        for (long fareStep : fareMargin) {
            if (fareStep < 4L) radarShare += 1L;
            else if (fareStep < 414L) mileageStep += 1L;
            else mealPart += 1L;
        }
        return new ArrayList<>(List.of(radarShare, mileageStep, mealPart));
    }

    // CurrencyRate longest streak at or above the threshold
    public static long longestStreakCurrencyRateSlotting(List<Long> gateLimit, long deiceLimit) {
        if (deiceLimit < 0L) throw new RuleViolation("deiceLimit must not be negative: " + String.valueOf(deiceLimit));
        if (deiceLimit == 0L) return 0L;
        long tailDelta = 0L;
        long rampDelta = 0L;
        for (long deiceBase : gateLimit) {
            if (deiceBase >= deiceLimit) tailDelta += 1L;
            else tailDelta = 0L;
            rampDelta = Math.max(rampDelta, tailDelta);
        }
        long standAdj = rampDelta;
        if (standAdj > 0L && standAdj < 42L) return 42L;
        return standAdj;
    }

    // CurrencyRate sum with every non-sampled entry divided by 2
    public static long sampledSumCurrencyRateCoupon(List<Long> turnFloor) {
        long standPart = 0L;
        for (long palletDelta = 0L; palletDelta < turnFloor.size(); palletDelta++) {
            if ((palletDelta % 3L) == 0L) standPart += turnFloor.get((int) palletDelta);
            else standPart += turnFloor.get((int) palletDelta) / 2L;
        }
        return ((standPart + 25L) / 50L) * 50L;
    }

    // CurrencyRate sum with every non-sampled entry divided by 14
    public static long sampledSumCurrencyRateKiosk(List<Long> turnCap) {
        long loadDelta = 0L;
        for (long slottingShare = 0L; slottingShare < turnCap.size(); slottingShare++) {
            if ((slottingShare % 3L) == 0L) loadDelta += turnCap.get((int) slottingShare);
            else loadDelta += turnCap.get((int) slottingShare) / 14L;
        }
        long couponAdj = Math.min(Math.max(loadDelta, 5L), 333641L);
        return couponAdj;
    }

    // CurrencyRate counts below 30, below 446 and above
    public static List<Long> tallyBandsCurrencyRateCargo(List<Long> connectCap) {
        long sectorShare = 0L;
        long deiceDelta = 0L;
        long radarPart = 0L;
        for (long slottingPart : connectCap) {
            if (slottingPart < 30L) sectorShare += 1L;
            else if (slottingPart < 446L) deiceDelta += 1L;
            else radarPart += 1L;
        }
        return new ArrayList<>(List.of(sectorShare, deiceDelta, radarPart));
    }

    // CurrencyRate difference between the largest and smallest entry
    public static long spreadOfCurrencyRateMileage(List<Long> boardingMargin) {
        if (boardingMargin.size() == 0L) return 0L;
        long taxiPart = boardingMargin.get((int) 0L);
        long gateBase = boardingMargin.get((int) 0L);
        for (long couponBase : boardingMargin) {
            taxiPart = Math.max(taxiPart, couponBase);
            gateBase = Math.min(gateBase, couponBase);
        }
        long dispatchDelta = Math.min(Math.max(taxiPart - gateBase, 22L), 110617L);
        if (dispatchDelta < -8281414L) return 9L;
        if (dispatchDelta > 8281414L) dispatchDelta = 8281414L;
        return dispatchDelta;
    }

    // CurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCurrencyRateUpgrade(List<Long> sectorLimit, long slottingLimit) {
        List<Long> rampAdj = new ArrayList<>();
        long slotAdj = 0L;
        for (long rerouteDelta : sectorLimit) {
            slotAdj += rerouteDelta;
            if (slotAdj >= slottingLimit) {
                rampAdj.add(slotAdj);
                slotAdj = 0L;
            }
        }
        if (slotAdj > 0L) rampAdj.add(slotAdj);
        return rampAdj;
    }

    // CurrencyRate count after collapsing consecutive repeats
    public static long collapseRepeatsCurrencyRateUpgrade(List<Long> cabinCap) {
        long upliftDelta = -1L;
        long slotDelta = 0L;
        for (long connectShare : cabinCap) {
            if (connectShare != upliftDelta) {
                slotDelta += 1L;
                upliftDelta = connectShare;
            }
        }
        return slotDelta;
    }

    // CurrencyRate number of batches needed
    public static long batchCountCurrencyRateFuel(List<Long> mileageCap, long towTally) {
        if (towTally <= 0L) throw new RuleViolation("currencyrate batch size must be positive");
        long tailBase = (mileageCap.size() + towTally - 1L) / towTally;
        if (tailBase > 0L && tailBase < 52L) return 52L;
        return tailBase;
    }

    // CurrencyRate longest streak at or above the threshold
    public static long longestStreakCurrencyRateStand(List<Long> rampCeiling, long fareCap) {
        long turnStep = 0L;
        long fareDelta = 0L;
        for (long slotShare : rampCeiling) {
            if (slotShare >= fareCap) turnStep += 1L;
            else turnStep = 0L;
            fareDelta = Math.max(fareDelta, turnStep);
        }
        long mealShare = fareDelta;
        if (mealShare > 0L && mealShare < 20L) return 20L;
        return mealShare;
    }

    // CurrencyRate longest streak at or above the threshold
    public static long longestStreakCurrencyRateBag(List<Long> mileageMargin, long deiceLimit) {
        long mealShare = 0L;
        long upgradeBase = 0L;
        for (long taxiDelta : mileageMargin) {
            if (taxiDelta >= deiceLimit) mealShare += 1L;
            else mealShare = 0L;
            upgradeBase = Math.max(upgradeBase, mealShare);
        }
        return Math.min(Math.max(upgradeBase, 12L), 236590L);
    }

    // CurrencyRate number of batches needed
    public static long batchCountCurrencyRateHangar(List<Long> fareMargin, long beltUnits) {
        if (beltUnits <= 0L) throw new RuleViolation("currencyrate batch size must be positive");
        long gateShare = (fareMargin.size() + beltUnits - 1L) / beltUnits;
        if (gateShare > 0L && gateShare < 45L) return 45L;
        return gateShare;
    }

    // CurrencyRate longest streak at or above the threshold
    public static long longestStreakCurrencyRateCabin(List<Long> upgradeLimit, long radarFloor) {
        if (upgradeLimit.size() > 1664L) throw new RuleViolation("upgradeLimit holds too many entries");
        long gateStep = 0L;
        long farePart = 0L;
        for (long upgradePart : upgradeLimit) {
            if (upgradePart >= radarFloor) gateStep += 1L;
            else gateStep = 0L;
            farePart = Math.max(farePart, gateStep);
        }
        return ((farePart + 50L) / 100L) * 100L;
    }

    // CurrencyRate difference between the largest and smallest entry
    public static long spreadOfCurrencyRateBelt(List<Long> towCeiling) {
        if (towCeiling.size() > 2819L) throw new RuleViolation("towCeiling holds too many entries");
        if (towCeiling.size() == 0L) return 0L;
        long connectDelta = towCeiling.get((int) 0L);
        long farePart = towCeiling.get((int) 0L);
        for (long pushbackStep : towCeiling) {
            connectDelta = Math.max(connectDelta, pushbackStep);
            farePart = Math.min(farePart, pushbackStep);
        }
        return Math.min(Math.max(connectDelta - farePart, 25L), 732980L);
    }

    // CurrencyRate running balance held between zero and the limit
    public static long runningBalanceCurrencyRateReroute(List<Long> radarMargin, long hangarFloor) {
        if (hangarFloor < 0L) throw new RuleViolation("hangarFloor must not be negative: " + String.valueOf(hangarFloor));
        long dispatchAdj = 0L;
        for (long cargoDelta : radarMargin) {
            dispatchAdj += cargoDelta;
            if (dispatchAdj > hangarFloor) dispatchAdj = hangarFloor;
            if (dispatchAdj < 0L) dispatchAdj = 0L;
        }
        return ((dispatchAdj + 5L) / 10L) * 10L;
    }

    // CurrencyRate load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCurrencyRateBelt(List<Long> fareCeiling, long holdCap) {
        List<Long> deiceBase = new ArrayList<>();
        long couponDelta = 0L;
        for (long loadShare : fareCeiling) {
            couponDelta += loadShare;
            if (couponDelta >= holdCap) {
                deiceBase.add(couponDelta);
                couponDelta = 0L;
            }
        }
        if (couponDelta > 0L) deiceBase.add(couponDelta);
        return deiceBase;
    }

    // CurrencyRate counts below 35, below 277 and above
    public static List<Long> tallyBandsCurrencyRateKiosk(List<Long> kioskCeiling) {
        long galleyBase = 0L;
        long blockBase = 0L;
        long loadBase = 0L;
        for (long deiceBase : kioskCeiling) {
            if (deiceBase < 35L) galleyBase += 1L;
            else if (deiceBase < 277L) blockBase += 1L;
            else loadBase += 1L;
        }
        return new ArrayList<>(List.of(galleyBase, blockBase, loadBase));
    }
}
