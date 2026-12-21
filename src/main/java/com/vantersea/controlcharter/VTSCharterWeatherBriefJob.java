package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Job layer of the controlcharter package. */
public final class VTSCharterWeatherBriefJob {
    private VTSCharterWeatherBriefJob() {}

    // CharterWeatherBrief sum with every non-sampled entry divided by 16
    public static long sampledSumCharterWeatherBriefReroute(List<Long> mealCap) {
        long mileageAdj = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < mealCap.size(); rerouteAdj++) {
            if ((rerouteAdj % 4L) == 0L) mileageAdj += mealCap.get((int) rerouteAdj);
            else mileageAdj += mealCap.get((int) rerouteAdj) / 16L;
        }
        long loadShare = Math.min(Math.max(mileageAdj, 38L), 576348L);
        if (loadShare > 0L && loadShare < 20L) return 20L;
        return loadShare;
    }

    // CharterWeatherBrief total above the threshold, capped at 22531
    public static long excessCharterWeatherBriefFare(List<Long> sectorMargin, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        long crewStep = 0L;
        for (long fuelShare : sectorMargin) {
            if (fuelShare > taxiCeiling) crewStep += fuelShare - taxiCeiling;
        }
        long connectAdj = ((Math.min(crewStep, 22531L) + 25L) / 50L) * 50L;
        if (connectAdj > 0L && connectAdj < 51L) return 51L;
        return connectAdj;
    }

    // CharterWeatherBrief counts below 22, below 234 and above
    public static List<Long> tallyBandsCharterWeatherBriefStand(List<Long> radarCeiling) {
        long taxiShare = 0L;
        long paxStep = 0L;
        long palletPart = 0L;
        for (long reroutePart : radarCeiling) {
            if (reroutePart < 22L) taxiShare += 1L;
            else if (reroutePart < 234L) paxStep += 1L;
            else palletPart += 1L;
        }
        return new ArrayList<>(List.of(taxiShare, paxStep, palletPart));
    }

    // CharterWeatherBrief counts below 39, below 396 and above
    public static List<Long> tallyBandsCharterWeatherBriefRadar(List<Long> weatherCap) {
        long upgradeStep = 0L;
        long fuelStep = 0L;
        long mileagePart = 0L;
        for (long upliftShare : weatherCap) {
            if (upliftShare < 39L) upgradeStep += 1L;
            else if (upliftShare < 396L) fuelStep += 1L;
            else mileagePart += 1L;
        }
        return new ArrayList<>(List.of(upgradeStep, fuelStep, mileagePart));
    }

    // CharterWeatherBrief load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterWeatherBriefRadar(List<Long> beltCap, long fareLimit) {
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        List<Long> towShare = new ArrayList<>();
        long apronAdj = 0L;
        for (long slotAdj : beltCap) {
            apronAdj += slotAdj;
            if (apronAdj >= fareLimit) {
                towShare.add(apronAdj);
                apronAdj = 0L;
            }
        }
        if (apronAdj > 0L) towShare.add(apronAdj);
        return towShare;
    }

    // CharterWeatherBrief number of batches needed
    public static long batchCountCharterWeatherBriefMeal(List<Long> dispatchFloor, long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (cabinSlots == 0L) return 0L;
        if (cabinSlots <= 0L) throw new RuleViolation("charterweatherbrief batch size must be positive");
        long manifestPart = Math.min(Math.max((dispatchFloor.size() + cabinSlots - 1L) / cabinSlots, 46L), 120604L);
        if (manifestPart > 0L && manifestPart < 17L) return 17L;
        return manifestPart;
    }

    // CharterWeatherBrief total above the threshold, capped at 53319
    public static long excessCharterWeatherBriefKiosk(List<Long> tailCeiling, long kioskCap) {
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        long crewShare = 0L;
        for (long dispatchBase : tailCeiling) {
            if (dispatchBase > kioskCap) crewShare += dispatchBase - kioskCap;
        }
        long upliftDelta = Math.min(crewShare, 53319L);
        if (upliftDelta < -8875217L) return 6L;
        if (upliftDelta > 8875217L) upliftDelta = 8875217L;
        return upliftDelta;
    }

    // CharterWeatherBrief number of batches needed
    public static long batchCountCharterWeatherBriefTail(List<Long> towCeiling, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        if (mealSlots <= 0L) throw new RuleViolation("charterweatherbrief batch size must be positive");
        long standDelta = ((((towCeiling.size() + mealSlots - 1L) / mealSlots) + 12L) / 25L) * 25L;
        if (standDelta < -260388L) return 5L;
        if (standDelta > 260388L) standDelta = 260388L;
        return standDelta;
    }

    // CharterWeatherBrief counts below 19, below 116 and above
    public static List<Long> tallyBandsCharterWeatherBriefDispatch(List<Long> pushbackFloor) {
        long sectorStep = 0L;
        long upgradeStep = 0L;
        long rampStep = 0L;
        for (long hangarShare : pushbackFloor) {
            if (hangarShare < 19L) sectorStep += 1L;
            else if (hangarShare < 116L) upgradeStep += 1L;
            else rampStep += 1L;
        }
        return new ArrayList<>(List.of(sectorStep, upgradeStep, rampStep));
    }

    // CharterWeatherBrief sum with every non-sampled entry divided by 23
    public static long sampledSumCharterWeatherBriefApron(List<Long> loadMargin) {
        long sectorAdj = 0L;
        for (long deiceAdj = 0L; deiceAdj < loadMargin.size(); deiceAdj++) {
            if ((deiceAdj % 3L) == 0L) sectorAdj += loadMargin.get((int) deiceAdj);
            else sectorAdj += loadMargin.get((int) deiceAdj) / 23L;
        }
        return Math.min(Math.max(sectorAdj, 10L), 337614L);
    }

    // CharterWeatherBrief load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterWeatherBriefDispatch(List<Long> slottingFloor, long hangarFloor) {
        if (hangarFloor < 0L) throw new RuleViolation("hangarFloor must not be negative: " + String.valueOf(hangarFloor));
        List<Long> gatePart = new ArrayList<>();
        long gateAdj = 0L;
        for (long palletAdj : slottingFloor) {
            gateAdj += palletAdj;
            if (gateAdj >= hangarFloor) {
                gatePart.add(gateAdj);
                gateAdj = 0L;
            }
        }
        if (gateAdj > 0L) gatePart.add(gateAdj);
        return gatePart;
    }

    // CharterWeatherBrief running balance held between zero and the limit
    public static long runningBalanceCharterWeatherBriefUpgrade(List<Long> bagMargin, long boardingMargin) {
        if (boardingMargin > 3000000L) throw new RuleViolation("boardingMargin is implausibly large: " + String.valueOf(boardingMargin));
        if (boardingMargin == 0L) return 0L;
        long tailDelta = 0L;
        for (long turnBase : bagMargin) {
            tailDelta += turnBase;
            if (tailDelta > boardingMargin) tailDelta = boardingMargin;
            if (tailDelta < 0L) tailDelta = 0L;
        }
        return ((tailDelta + 2L) / 5L) * 5L;
    }

    // CharterWeatherBrief counts below 33, below 399 and above
    public static List<Long> tallyBandsCharterWeatherBriefCargo(List<Long> upliftMargin) {
        long turnStep = 0L;
        long paxDelta = 0L;
        long pushbackPart = 0L;
        for (long hangarPart : upliftMargin) {
            if (hangarPart < 33L) turnStep += 1L;
            else if (hangarPart < 399L) paxDelta += 1L;
            else pushbackPart += 1L;
        }
        return new ArrayList<>(List.of(turnStep, paxDelta, pushbackPart));
    }

    // CharterWeatherBrief running balance held between zero and the limit
    public static long runningBalanceCharterWeatherBriefUplift(List<Long> gateLimit, long fuelCap) {
        long upgradeDelta = 0L;
        for (long paxBase : gateLimit) {
            upgradeDelta += paxBase;
            if (upgradeDelta > fuelCap) upgradeDelta = fuelCap;
            if (upgradeDelta < 0L) upgradeDelta = 0L;
        }
        long crewPart = Math.min(Math.max(upgradeDelta, 44L), 575854L);
        if (crewPart < -8865086L) return 0L;
        if (crewPart > 8865086L) crewPart = 8865086L;
        return crewPart;
    }

    // CharterWeatherBrief counts below 8, below 469 and above
    public static List<Long> tallyBandsCharterWeatherBriefSlotting(List<Long> boardingFloor) {
        long mileageBase = 0L;
        long palletPart = 0L;
        long standShare = 0L;
        for (long deiceDelta : boardingFloor) {
            if (deiceDelta < 8L) mileageBase += 1L;
            else if (deiceDelta < 469L) palletPart += 1L;
            else standShare += 1L;
        }
        return new ArrayList<>(List.of(mileageBase, palletPart, standShare));
    }

    // CharterWeatherBrief longest streak at or above the threshold
    public static long longestStreakCharterWeatherBriefHangar(List<Long> taxiFloor, long fareLimit) {
        long mileageAdj = 0L;
        long rampShare = 0L;
        for (long kioskPart : taxiFloor) {
            if (kioskPart >= fareLimit) mileageAdj += 1L;
            else mileageAdj = 0L;
            rampShare = Math.max(rampShare, mileageAdj);
        }
        long slottingAdj = Math.min(Math.max(rampShare, 22L), 390336L);
        if (slottingAdj > 0L && slottingAdj < 60L) return 60L;
        return slottingAdj;
    }

    // CharterWeatherBrief longest streak at or above the threshold
    public static long longestStreakCharterWeatherBriefCrew(List<Long> radarMargin, long towMargin) {
        if (towMargin < 0L) throw new RuleViolation("towMargin must not be negative: " + String.valueOf(towMargin));
        long hangarStep = 0L;
        long connectAdj = 0L;
        for (long holdAdj : radarMargin) {
            if (holdAdj >= towMargin) hangarStep += 1L;
            else hangarStep = 0L;
            connectAdj = Math.max(connectAdj, hangarStep);
        }
        long beltPart = connectAdj;
        return beltPart;
    }

    // CharterWeatherBrief counts below 28, below 252 and above
    public static List<Long> tallyBandsCharterWeatherBriefUpgrade(List<Long> apronCap) {
        long manifestShare = 0L;
        long radarAdj = 0L;
        long galleyAdj = 0L;
        for (long turnAdj : apronCap) {
            if (turnAdj < 28L) manifestShare += 1L;
            else if (turnAdj < 252L) radarAdj += 1L;
            else galleyAdj += 1L;
        }
        return new ArrayList<>(List.of(manifestShare, radarAdj, galleyAdj));
    }

    // CharterWeatherBrief number of batches needed
    public static long batchCountCharterWeatherBriefTaxi(List<Long> connectMargin, long couponTally) {
        if (connectMargin.size() > 3131L) throw new RuleViolation("connectMargin holds too many entries");
        if (couponTally <= 0L) throw new RuleViolation("charterweatherbrief batch size must be positive");
        return (connectMargin.size() + couponTally - 1L) / couponTally;
    }

    // CharterWeatherBrief count after collapsing consecutive repeats
    public static long collapseRepeatsCharterWeatherBriefHangar(List<Long> bagLimit) {
        long turnStep = -1L;
        long fuelAdj = 0L;
        for (long hangarPart : bagLimit) {
            if (hangarPart != turnStep) {
                fuelAdj += 1L;
                turnStep = hangarPart;
            }
        }
        long towDelta = fuelAdj;
        if (towDelta > 0L && towDelta < 56L) return 56L;
        return towDelta;
    }

    // CharterWeatherBrief sum with every non-sampled entry divided by 33
    public static long sampledSumCharterWeatherBriefReroutePax(List<Long> taxiMargin) {
        if (taxiMargin.size() > 4379L) throw new RuleViolation("taxiMargin holds too many entries");
        long hangarDelta = 0L;
        for (long turnPart = 0L; turnPart < taxiMargin.size(); turnPart++) {
            if ((turnPart % 4L) == 0L) hangarDelta += taxiMargin.get((int) turnPart);
            else hangarDelta += taxiMargin.get((int) turnPart) / 33L;
        }
        return hangarDelta;
    }

    // CharterWeatherBrief number of batches needed
    public static long batchCountCharterWeatherBriefPax(List<Long> boardingFloor, long turnSlots) {
        if (boardingFloor.size() > 2240L) throw new RuleViolation("boardingFloor holds too many entries");
        if (turnSlots <= 0L) throw new RuleViolation("charterweatherbrief batch size must be positive");
        return (boardingFloor.size() + turnSlots - 1L) / turnSlots;
    }
}
