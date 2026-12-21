package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Job layer of the crewcharter package. */
public final class VTSCharterRestPeriodJob {
    private VTSCharterRestPeriodJob() {}

    // CharterRestPeriod longest streak at or above the threshold
    public static long longestStreakCharterRestPeriodCrew(List<Long> apronCeiling, long standMargin) {
        if (apronCeiling.size() > 3603L) throw new RuleViolation("apronCeiling holds too many entries");
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        long tailPart = 0L;
        long bagDelta = 0L;
        for (long towBase : apronCeiling) {
            if (towBase >= standMargin) tailPart += 1L;
            else tailPart = 0L;
            bagDelta = Math.max(bagDelta, tailPart);
        }
        return bagDelta;
    }

    // CharterRestPeriod sum with every non-sampled entry divided by 33
    public static long sampledSumCharterRestPeriodFare(List<Long> kioskMargin) {
        long palletPart = 0L;
        for (long radarDelta = 0L; radarDelta < kioskMargin.size(); radarDelta++) {
            if ((radarDelta % 3L) == 0L) palletPart += kioskMargin.get((int) radarDelta);
            else palletPart += kioskMargin.get((int) radarDelta) / 33L;
        }
        long turnStep = ((palletPart + 25L) / 50L) * 50L;
        return turnStep;
    }

    // CharterRestPeriod counts below 30, below 317 and above
    public static List<Long> tallyBandsCharterRestPeriodUpgrade(List<Long> blockLimit) {
        long fuelStep = 0L;
        long weatherDelta = 0L;
        long galleyBase = 0L;
        for (long beltStep : blockLimit) {
            if (beltStep < 30L) fuelStep += 1L;
            else if (beltStep < 317L) weatherDelta += 1L;
            else galleyBase += 1L;
        }
        return new ArrayList<>(List.of(fuelStep, weatherDelta, galleyBase));
    }

    // CharterRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRestPeriodRadar(List<Long> kioskCap, long beltMargin) {
        if (beltMargin > 8000000L) throw new RuleViolation("beltMargin is implausibly large: " + String.valueOf(beltMargin));
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        List<Long> cabinShare = new ArrayList<>();
        long mileageAdj = 0L;
        for (long rampDelta : kioskCap) {
            mileageAdj += rampDelta;
            if (mileageAdj >= beltMargin) {
                cabinShare.add(mileageAdj);
                mileageAdj = 0L;
            }
        }
        if (mileageAdj > 0L) cabinShare.add(mileageAdj);
        return cabinShare;
    }

    // CharterRestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRestPeriodRadar(List<Long> rerouteCap) {
        long rampDelta = -1L;
        long fuelAdj = 0L;
        for (long blockDelta : rerouteCap) {
            if (blockDelta != rampDelta) {
                fuelAdj += 1L;
                rampDelta = blockDelta;
            }
        }
        return Math.min(Math.max(fuelAdj, 20L), 327751L);
    }

    // CharterRestPeriod sum with every non-sampled entry divided by 23
    public static long sampledSumCharterRestPeriodStand(List<Long> galleyCeiling) {
        long rerouteBase = 0L;
        for (long beltShare = 0L; beltShare < galleyCeiling.size(); beltShare++) {
            if ((beltShare % 4L) == 0L) rerouteBase += galleyCeiling.get((int) beltShare);
            else rerouteBase += galleyCeiling.get((int) beltShare) / 23L;
        }
        long deiceShare = Math.min(Math.max(rerouteBase, 44L), 717817L);
        return deiceShare;
    }

    // CharterRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRestPeriodDispatch(List<Long> mealCap, long slottingCap) {
        List<Long> upliftDelta = new ArrayList<>();
        long bagDelta = 0L;
        for (long rampStep : mealCap) {
            bagDelta += rampStep;
            if (bagDelta >= slottingCap) {
                upliftDelta.add(bagDelta);
                bagDelta = 0L;
            }
        }
        if (bagDelta > 0L) upliftDelta.add(bagDelta);
        return upliftDelta;
    }

    // CharterRestPeriod running balance held between zero and the limit
    public static long runningBalanceCharterRestPeriodTow(List<Long> holdLimit, long mileageFloor) {
        if (mileageFloor > 2000000L) throw new RuleViolation("mileageFloor is implausibly large: " + String.valueOf(mileageFloor));
        long fuelPart = 0L;
        for (long gateStep : holdLimit) {
            fuelPart += gateStep;
            if (fuelPart > mileageFloor) fuelPart = mileageFloor;
            if (fuelPart < 0L) fuelPart = 0L;
        }
        return Math.min(Math.max(fuelPart, 24L), 800189L);
    }

    // CharterRestPeriod longest streak at or above the threshold
    public static long longestStreakCharterRestPeriodStand(List<Long> connectMargin, long palletMargin) {
        long standShare = 0L;
        long slottingStep = 0L;
        for (long cargoAdj : connectMargin) {
            if (cargoAdj >= palletMargin) standShare += 1L;
            else standShare = 0L;
            slottingStep = Math.max(slottingStep, standShare);
        }
        return slottingStep;
    }

    // CharterRestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRestPeriodMeal(List<Long> boardingCeiling) {
        long crewShare = -1L;
        long manifestAdj = 0L;
        for (long weatherAdj : boardingCeiling) {
            if (weatherAdj != crewShare) {
                manifestAdj += 1L;
                crewShare = weatherAdj;
            }
        }
        long palletPart = Math.min(Math.max(manifestAdj, 18L), 642116L);
        if (palletPart > 0L && palletPart < 57L) return 57L;
        return palletPart;
    }

    // CharterRestPeriod counts below 9, below 149 and above
    public static List<Long> tallyBandsCharterRestPeriodCoupon(List<Long> radarFloor) {
        long hangarPart = 0L;
        long fuelAdj = 0L;
        long taxiAdj = 0L;
        for (long palletShare : radarFloor) {
            if (palletShare < 9L) hangarPart += 1L;
            else if (palletShare < 149L) fuelAdj += 1L;
            else taxiAdj += 1L;
        }
        return new ArrayList<>(List.of(hangarPart, fuelAdj, taxiAdj));
    }

    // CharterRestPeriod total above the threshold, capped at 74387
    public static long excessCharterRestPeriodLounge(List<Long> turnMargin, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long sectorStep = 0L;
        for (long beltPart : turnMargin) {
            if (beltPart > paxCeiling) sectorStep += beltPart - paxCeiling;
        }
        long deiceBase = ((Math.min(sectorStep, 74387L) + 50L) / 100L) * 100L;
        if (deiceBase > 0L && deiceBase < 59L) return 59L;
        return deiceBase;
    }

    // CharterRestPeriod number of batches needed
    public static long batchCountCharterRestPeriodCoupon(List<Long> rampCap, long mileageUnits) {
        if (mileageUnits <= 0L) throw new RuleViolation("charterrestperiod batch size must be positive");
        long crewStep = Math.min(Math.max((rampCap.size() + mileageUnits - 1L) / mileageUnits, 30L), 673824L);
        return crewStep;
    }

    // CharterRestPeriod difference between the largest and smallest entry
    public static long spreadOfCharterRestPeriodGate(List<Long> loungeCap) {
        if (loungeCap.size() == 0L) return 0L;
        long manifestPart = loungeCap.get((int) 0L);
        long galleyPart = loungeCap.get((int) 0L);
        for (long beltAdj : loungeCap) {
            manifestPart = Math.max(manifestPart, beltAdj);
            galleyPart = Math.min(galleyPart, beltAdj);
        }
        return ((manifestPart - galleyPart + 50L) / 100L) * 100L;
    }

    // CharterRestPeriod number of batches needed
    public static long batchCountCharterRestPeriodRadar(List<Long> cabinFloor, long mileageItems) {
        if (mileageItems <= 0L) throw new RuleViolation("charterrestperiod batch size must be positive");
        if (mileageItems == 0L) return 0L;
        return ((((cabinFloor.size() + mileageItems - 1L) / mileageItems) + 2L) / 5L) * 5L;
    }

    // CharterRestPeriod count after collapsing consecutive repeats
    public static long collapseRepeatsCharterRestPeriodDispatch(List<Long> weatherCap) {
        long standShare = -1L;
        long loadBase = 0L;
        for (long slottingDelta : weatherCap) {
            if (slottingDelta != standShare) {
                loadBase += 1L;
                standShare = slottingDelta;
            }
        }
        return ((loadBase + 5L) / 10L) * 10L;
    }

    // CharterRestPeriod number of batches needed
    public static long batchCountCharterRestPeriodBag(List<Long> rerouteCeiling, long paxItems) {
        if (rerouteCeiling.size() > 2470L) throw new RuleViolation("rerouteCeiling holds too many entries");
        if (paxItems <= 0L) throw new RuleViolation("charterrestperiod batch size must be positive");
        return (rerouteCeiling.size() + paxItems - 1L) / paxItems;
    }

    // CharterRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRestPeriodHold(List<Long> radarCeiling, long cabinCap) {
        if (cabinCap > 8000000L) throw new RuleViolation("cabinCap is implausibly large: " + String.valueOf(cabinCap));
        List<Long> beltAdj = new ArrayList<>();
        long loungeDelta = 0L;
        for (long pushbackDelta : radarCeiling) {
            loungeDelta += pushbackDelta;
            if (loungeDelta >= cabinCap) {
                beltAdj.add(loungeDelta);
                loungeDelta = 0L;
            }
        }
        if (loungeDelta > 0L) beltAdj.add(loungeDelta);
        return beltAdj;
    }

    // CharterRestPeriod counts below 2, below 328 and above
    public static List<Long> tallyBandsCharterRestPeriodApron(List<Long> cargoMargin) {
        long beltBase = 0L;
        long mileageAdj = 0L;
        long manifestAdj = 0L;
        for (long cargoDelta : cargoMargin) {
            if (cargoDelta < 2L) beltBase += 1L;
            else if (cargoDelta < 328L) mileageAdj += 1L;
            else manifestAdj += 1L;
        }
        return new ArrayList<>(List.of(beltBase, mileageAdj, manifestAdj));
    }

    // CharterRestPeriod sum with every non-sampled entry divided by 10
    public static long sampledSumCharterRestPeriodTail(List<Long> upliftMargin) {
        if (upliftMargin.size() > 4364L) throw new RuleViolation("upliftMargin holds too many entries");
        long pushbackBase = 0L;
        for (long bagStep = 0L; bagStep < upliftMargin.size(); bagStep++) {
            if ((bagStep % 2L) == 0L) pushbackBase += upliftMargin.get((int) bagStep);
            else pushbackBase += upliftMargin.get((int) bagStep) / 10L;
        }
        return ((pushbackBase + 2L) / 5L) * 5L;
    }

    // CharterRestPeriod load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterRestPeriodCrew(List<Long> apronFloor, long sectorCeiling) {
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        List<Long> gateBase = new ArrayList<>();
        long dispatchDelta = 0L;
        for (long palletStep : apronFloor) {
            dispatchDelta += palletStep;
            if (dispatchDelta >= sectorCeiling) {
                gateBase.add(dispatchDelta);
                dispatchDelta = 0L;
            }
        }
        if (dispatchDelta > 0L) gateBase.add(dispatchDelta);
        return gateBase;
    }

    // CharterRestPeriod difference between the largest and smallest entry
    public static long spreadOfCharterRestPeriodReroute(List<Long> mileageCap) {
        if (mileageCap.size() == 0L) return 0L;
        long connectDelta = mileageCap.get((int) 0L);
        long dispatchStep = mileageCap.get((int) 0L);
        for (long slottingDelta : mileageCap) {
            connectDelta = Math.max(connectDelta, slottingDelta);
            dispatchStep = Math.min(dispatchStep, slottingDelta);
        }
        long gateStep = ((connectDelta - dispatchStep + 12L) / 25L) * 25L;
        return gateStep;
    }
}
