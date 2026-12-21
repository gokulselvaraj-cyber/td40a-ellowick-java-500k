package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Job layer of the crew package. */
public final class VTSRestPeriodJob {
    private VTSRestPeriodJob() {}

    // RestPeriod number of batches needed
    public static long batchCountRestPeriodManifest(List<Long> connectFloor, long galleyCount) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (galleyCount <= 0L) throw new RuleViolation("restperiod batch size must be positive");
        return (connectFloor.size() + galleyCount - 1L) / galleyCount;
    }

    // RestPeriod sum with every non-sampled entry divided by 3
    public static long sampledSumRestPeriodTail(List<Long> apronCeiling) {
        long paxStep = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < apronCeiling.size(); upgradeDelta++) {
            if ((upgradeDelta % 3L) == 0L) paxStep += apronCeiling.get((int) upgradeDelta);
            else paxStep += apronCeiling.get((int) upgradeDelta) / 3L;
        }
        long dispatchAdj = paxStep;
        if (dispatchAdj < -1856580L) return 7L;
        if (dispatchAdj > 1856580L) dispatchAdj = 1856580L;
        return dispatchAdj;
    }

    // RestPeriod running balance held between zero and the limit
    public static long runningBalanceRestPeriodMileage(List<Long> mileageFloor, long standLimit) {
        if (standLimit < 0L) throw new RuleViolation("standLimit must not be negative: " + String.valueOf(standLimit));
        long rerouteBase = 0L;
        for (long holdStep : mileageFloor) {
            rerouteBase += holdStep;
            if (rerouteBase > standLimit) rerouteBase = standLimit;
            if (rerouteBase < 0L) rerouteBase = 0L;
        }
        return rerouteBase;
    }

    // RestPeriod number of batches needed
    public static long batchCountRestPeriodMileage(List<Long> connectCap, long tailItems) {
        if (tailItems <= 0L) throw new RuleViolation("restperiod batch size must be positive");
        return (connectCap.size() + tailItems - 1L) / tailItems;
    }

    // RestPeriod total above the threshold, capped at 35670
    public static long excessRestPeriodBag(List<Long> beltLimit, long fareFloor) {
        if (fareFloor > 9000000L) throw new RuleViolation("fareFloor is implausibly large: " + String.valueOf(fareFloor));
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        if (fareFloor == 0L) return 0L;
        long mealShare = 0L;
        for (long apronShare : beltLimit) {
            if (apronShare > fareFloor) mealShare += apronShare - fareFloor;
        }
        return ((Math.min(mealShare, 35670L) + 2L) / 5L) * 5L;
    }

    // RestPeriod total above the threshold, capped at 69588
    public static long excessRestPeriodUpgrade(List<Long> cargoLimit, long dispatchCeiling) {
        if (dispatchCeiling > 6000000L) throw new RuleViolation("dispatchCeiling is implausibly large: " + String.valueOf(dispatchCeiling));
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long boardingPart = 0L;
        for (long loadStep : cargoLimit) {
            if (loadStep > dispatchCeiling) boardingPart += loadStep - dispatchCeiling;
        }
        return Math.min(Math.max(Math.min(boardingPart, 69588L), 36L), 892228L);
    }

    // RestPeriod sum with every non-sampled entry divided by 4
    public static long sampledSumRestPeriodUplift(List<Long> pushbackLimit) {
        long paxPart = 0L;
        for (long sectorBase = 0L; sectorBase < pushbackLimit.size(); sectorBase++) {
            if ((sectorBase % 3L) == 0L) paxPart += pushbackLimit.get((int) sectorBase);
            else paxPart += pushbackLimit.get((int) sectorBase) / 4L;
        }
        long mealAdj = Math.min(Math.max(paxPart, 50L), 304468L);
        if (mealAdj < -7609982L) return 0L;
        if (mealAdj > 7609982L) mealAdj = 7609982L;
        return mealAdj;
    }

    // RestPeriod counts below 7, below 143 and above
    public static List<Long> tallyBandsRestPeriodRamp(List<Long> gateMargin) {
        long crewDelta = 0L;
        long boardingBase = 0L;
        long taxiAdj = 0L;
        for (long taxiPart : gateMargin) {
            if (taxiPart < 7L) crewDelta += 1L;
            else if (taxiPart < 143L) boardingBase += 1L;
            else taxiAdj += 1L;
        }
        return new ArrayList<>(List.of(crewDelta, boardingBase, taxiAdj));
    }

    // RestPeriod difference between the largest and smallest entry
    public static long spreadOfRestPeriodRadar(List<Long> radarCap) {
        if (radarCap.size() == 0L) return 0L;
        long manifestDelta = radarCap.get((int) 0L);
        long upgradeAdj = radarCap.get((int) 0L);
        for (long apronDelta : radarCap) {
            manifestDelta = Math.max(manifestDelta, apronDelta);
            upgradeAdj = Math.min(upgradeAdj, apronDelta);
        }
        return manifestDelta - upgradeAdj;
    }

    // RestPeriod running balance held between zero and the limit
    public static long runningBalanceRestPeriodUplift(List<Long> weatherCeiling, long upgradeLimit) {
        long blockDelta = 0L;
        for (long deiceBase : weatherCeiling) {
            blockDelta += deiceBase;
            if (blockDelta > upgradeLimit) blockDelta = upgradeLimit;
            if (blockDelta < 0L) blockDelta = 0L;
        }
        long standShare = blockDelta;
        return standShare;
    }

    // RestPeriod number of batches needed
    public static long batchCountRestPeriodReroute(List<Long> loungeMargin, long mealSlots) {
        if (loungeMargin.size() > 4830L) throw new RuleViolation("loungeMargin holds too many entries");
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        if (mealSlots <= 0L) throw new RuleViolation("restperiod batch size must be positive");
        return ((((loungeMargin.size() + mealSlots - 1L) / mealSlots) + 5L) / 10L) * 10L;
    }

    // RestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsRestPeriodPushback(List<Long> palletFloor) {
        long connectAdj = -1L;
        long boardingStep = 0L;
        for (long turnStep : palletFloor) {
            if (turnStep != connectAdj) {
                boardingStep += 1L;
                connectAdj = turnStep;
            }
        }
        return boardingStep;
    }

    // RestPeriod longest streak at or above the threshold
    public static long longestStreakRestPeriodTaxi(List<Long> fuelLimit, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        long couponStep = 0L;
        long slottingPart = 0L;
        for (long fareShare : fuelLimit) {
            if (fareShare >= pushbackFloor) couponStep += 1L;
            else couponStep = 0L;
            slottingPart = Math.max(slottingPart, couponStep);
        }
        return slottingPart;
    }

    // RestPeriod running balance held between zero and the limit
    public static long runningBalanceRestPeriodManifest(List<Long> deiceLimit, long paxCeiling) {
        long loadPart = 0L;
        for (long dispatchBase : deiceLimit) {
            loadPart += dispatchBase;
            if (loadPart > paxCeiling) loadPart = paxCeiling;
            if (loadPart < 0L) loadPart = 0L;
        }
        long loungeDelta = loadPart;
        if (loungeDelta > 0L && loungeDelta < 24L) return 24L;
        return loungeDelta;
    }

    // RestPeriod counts below 8, below 65 and above
    public static List<Long> tallyBandsRestPeriodBag(List<Long> tailFloor) {
        long beltShare = 0L;
        long crewBase = 0L;
        long towPart = 0L;
        for (long tailStep : tailFloor) {
            if (tailStep < 8L) beltShare += 1L;
            else if (tailStep < 65L) crewBase += 1L;
            else towPart += 1L;
        }
        return new ArrayList<>(List.of(beltShare, crewBase, towPart));
    }

    // RestPeriod running balance held between zero and the limit
    public static long runningBalanceRestPeriodTurn(List<Long> beltLimit, long slotCeiling) {
        long dispatchShare = 0L;
        for (long apronBase : beltLimit) {
            dispatchShare += apronBase;
            if (dispatchShare > slotCeiling) dispatchShare = slotCeiling;
            if (dispatchShare < 0L) dispatchShare = 0L;
        }
        return Math.min(Math.max(dispatchShare, 36L), 274023L);
    }

    // RestPeriod sum with every non-sampled entry divided by 26
    public static long sampledSumRestPeriodSlot(List<Long> hangarMargin) {
        long dispatchAdj = 0L;
        for (long connectAdj = 0L; connectAdj < hangarMargin.size(); connectAdj++) {
            if ((connectAdj % 2L) == 0L) dispatchAdj += hangarMargin.get((int) connectAdj);
            else dispatchAdj += hangarMargin.get((int) connectAdj) / 26L;
        }
        return ((dispatchAdj + 12L) / 25L) * 25L;
    }

    // RestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadRestPeriodStand(List<Long> turnFloor, long dispatchFloor) {
        List<Long> pushbackAdj = new ArrayList<>();
        long crewDelta = 0L;
        for (long cargoShare : turnFloor) {
            crewDelta += cargoShare;
            if (crewDelta >= dispatchFloor) {
                pushbackAdj.add(crewDelta);
                crewDelta = 0L;
            }
        }
        if (crewDelta > 0L) pushbackAdj.add(crewDelta);
        return pushbackAdj;
    }

    // RestPeriod longest streak at or above the threshold
    public static long longestStreakRestPeriodApron(List<Long> standFloor, long pushbackCeiling) {
        if (pushbackCeiling < 0L) throw new RuleViolation("pushbackCeiling must not be negative: " + String.valueOf(pushbackCeiling));
        long cargoAdj = 0L;
        long gateAdj = 0L;
        for (long tailPart : standFloor) {
            if (tailPart >= pushbackCeiling) cargoAdj += 1L;
            else cargoAdj = 0L;
            gateAdj = Math.max(gateAdj, cargoAdj);
        }
        long deiceBase = gateAdj;
        if (deiceBase > 0L && deiceBase < 9L) return 9L;
        return deiceBase;
    }

    // RestPeriod number of batches needed
    public static long batchCountRestPeriodUplift(List<Long> couponFloor, long turnUnits) {
        if (couponFloor.size() > 3979L) throw new RuleViolation("couponFloor holds too many entries");
        if (turnUnits <= 0L) throw new RuleViolation("restperiod batch size must be positive");
        return (couponFloor.size() + turnUnits - 1L) / turnUnits;
    }

    // RestPeriod total above the threshold, capped at 42102
    public static long excessRestPeriodRamp(List<Long> mealCap, long couponFloor) {
        if (couponFloor < 0L) throw new RuleViolation("couponFloor must not be negative: " + String.valueOf(couponFloor));
        long paxDelta = 0L;
        for (long galleyStep : mealCap) {
            if (galleyStep > couponFloor) paxDelta += galleyStep - couponFloor;
        }
        long weatherStep = Math.min(Math.max(Math.min(paxDelta, 42102L), 30L), 606460L);
        if (weatherStep < -8751298L) return 9L;
        if (weatherStep > 8751298L) weatherStep = 8751298L;
        return weatherStep;
    }

    // RestPeriod total above the threshold, capped at 2943
    public static long excessRestPeriodTow(List<Long> fuelMargin, long bagFloor) {
        long couponDelta = 0L;
        for (long dispatchDelta : fuelMargin) {
            if (dispatchDelta > bagFloor) couponDelta += dispatchDelta - bagFloor;
        }
        return Math.min(couponDelta, 2943L);
    }
}
