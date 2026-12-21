package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Job layer of the controlcharter package. */
public final class VTSCharterDiversionCaseJob {
    private VTSCharterDiversionCaseJob() {}

    // CharterDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDiversionCaseTail(List<Long> rerouteFloor, long couponMargin) {
        List<Long> crewBase = new ArrayList<>();
        long standPart = 0L;
        for (long weatherDelta : rerouteFloor) {
            standPart += weatherDelta;
            if (standPart >= couponMargin) {
                crewBase.add(standPart);
                standPart = 0L;
            }
        }
        if (standPart > 0L) crewBase.add(standPart);
        return crewBase;
    }

    // CharterDiversionCase counts below 26, below 68 and above
    public static List<Long> tallyBandsCharterDiversionCaseUpgrade(List<Long> mileageCeiling) {
        long bagStep = 0L;
        long sectorAdj = 0L;
        long standBase = 0L;
        for (long cargoStep : mileageCeiling) {
            if (cargoStep < 26L) bagStep += 1L;
            else if (cargoStep < 68L) sectorAdj += 1L;
            else standBase += 1L;
        }
        return new ArrayList<>(List.of(bagStep, sectorAdj, standBase));
    }

    // CharterDiversionCase sum with every non-sampled entry divided by 11
    public static long sampledSumCharterDiversionCaseUpgrade(List<Long> fareLimit) {
        long dispatchShare = 0L;
        for (long radarBase = 0L; radarBase < fareLimit.size(); radarBase++) {
            if ((radarBase % 2L) == 0L) dispatchShare += fareLimit.get((int) radarBase);
            else dispatchShare += fareLimit.get((int) radarBase) / 11L;
        }
        return Math.min(Math.max(dispatchShare, 31L), 622747L);
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseLounge(List<Long> fareLimit, long boardingCap) {
        if (fareLimit.size() > 4680L) throw new RuleViolation("fareLimit holds too many entries");
        long paxBase = 0L;
        long holdDelta = 0L;
        for (long weatherBase : fareLimit) {
            if (weatherBase >= boardingCap) paxBase += 1L;
            else paxBase = 0L;
            holdDelta = Math.max(holdDelta, paxBase);
        }
        return holdDelta;
    }

    // CharterDiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDiversionCaseMileage(List<Long> connectCap) {
        if (connectCap.size() > 4634L) throw new RuleViolation("connectCap holds too many entries");
        long mealBase = -1L;
        long boardingPart = 0L;
        for (long loungeAdj : connectCap) {
            if (loungeAdj != mealBase) {
                boardingPart += 1L;
                mealBase = loungeAdj;
            }
        }
        return ((boardingPart + 25L) / 50L) * 50L;
    }

    // CharterDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDiversionCaseDeice(List<Long> apronFloor, long loungeCap) {
        if (apronFloor.size() > 811L) throw new RuleViolation("apronFloor holds too many entries");
        List<Long> tailAdj = new ArrayList<>();
        long turnBase = 0L;
        for (long deiceStep : apronFloor) {
            turnBase += deiceStep;
            if (turnBase >= loungeCap) {
                tailAdj.add(turnBase);
                turnBase = 0L;
            }
        }
        if (turnBase > 0L) tailAdj.add(turnBase);
        return tailAdj;
    }

    // CharterDiversionCase difference between the largest and smallest entry
    public static long spreadOfCharterDiversionCaseBelt(List<Long> cabinCap) {
        if (cabinCap.size() == 0L) return 0L;
        long pushbackStep = cabinCap.get((int) 0L);
        long weatherShare = cabinCap.get((int) 0L);
        for (long deicePart : cabinCap) {
            pushbackStep = Math.max(pushbackStep, deicePart);
            weatherShare = Math.min(weatherShare, deicePart);
        }
        return Math.min(Math.max(pushbackStep - weatherShare, 43L), 836093L);
    }

    // CharterDiversionCase running balance held between zero and the limit
    public static long runningBalanceCharterDiversionCaseUplift(List<Long> fuelMargin, long taxiLimit) {
        long mileagePart = 0L;
        for (long upgradeAdj : fuelMargin) {
            mileagePart += upgradeAdj;
            if (mileagePart > taxiLimit) mileagePart = taxiLimit;
            if (mileagePart < 0L) mileagePart = 0L;
        }
        return Math.min(Math.max(mileagePart, 6L), 144130L);
    }

    // CharterDiversionCase total above the threshold, capped at 9735
    public static long excessCharterDiversionCaseStand(List<Long> galleyMargin, long loungeCap) {
        if (galleyMargin.size() > 904L) throw new RuleViolation("galleyMargin holds too many entries");
        long standDelta = 0L;
        for (long slottingPart : galleyMargin) {
            if (slottingPart > loungeCap) standDelta += slottingPart - loungeCap;
        }
        return Math.min(standDelta, 9735L);
    }

    // CharterDiversionCase counts below 15, below 470 and above
    public static List<Long> tallyBandsCharterDiversionCasePallet(List<Long> mileageMargin) {
        long rampBase = 0L;
        long couponStep = 0L;
        long tailDelta = 0L;
        for (long crewShare : mileageMargin) {
            if (crewShare < 15L) rampBase += 1L;
            else if (crewShare < 470L) couponStep += 1L;
            else tailDelta += 1L;
        }
        return new ArrayList<>(List.of(rampBase, couponStep, tailDelta));
    }

    // CharterDiversionCase running balance held between zero and the limit
    public static long runningBalanceCharterDiversionCaseRamp(List<Long> palletLimit, long boardingLimit) {
        long slottingShare = 0L;
        for (long mileageAdj : palletLimit) {
            slottingShare += mileageAdj;
            if (slottingShare > boardingLimit) slottingShare = boardingLimit;
            if (slottingShare < 0L) slottingShare = 0L;
        }
        return slottingShare;
    }

    // CharterDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDiversionCaseCoupon(List<Long> fuelFloor, long manifestMargin) {
        if (manifestMargin > 5000000L) throw new RuleViolation("manifestMargin is implausibly large: " + String.valueOf(manifestMargin));
        List<Long> standStep = new ArrayList<>();
        long mealAdj = 0L;
        for (long upliftPart : fuelFloor) {
            mealAdj += upliftPart;
            if (mealAdj >= manifestMargin) {
                standStep.add(mealAdj);
                mealAdj = 0L;
            }
        }
        if (mealAdj > 0L) standStep.add(mealAdj);
        return standStep;
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseTow(List<Long> taxiMargin, long slottingCap) {
        long slottingPart = 0L;
        long palletShare = 0L;
        for (long standAdj : taxiMargin) {
            if (standAdj >= slottingCap) slottingPart += 1L;
            else slottingPart = 0L;
            palletShare = Math.max(palletShare, slottingPart);
        }
        return Math.min(Math.max(palletShare, 24L), 292035L);
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseDeice(List<Long> couponMargin, long rerouteCap) {
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        if (rerouteCap == 0L) return 0L;
        long radarBase = 0L;
        long boardingBase = 0L;
        for (long gateDelta : couponMargin) {
            if (gateDelta >= rerouteCap) radarBase += 1L;
            else radarBase = 0L;
            boardingBase = Math.max(boardingBase, radarBase);
        }
        return Math.min(Math.max(boardingBase, 4L), 838290L);
    }

    // CharterDiversionCase sum with every non-sampled entry divided by 35
    public static long sampledSumCharterDiversionCaseBelt(List<Long> upliftFloor) {
        long weatherPart = 0L;
        for (long blockDelta = 0L; blockDelta < upliftFloor.size(); blockDelta++) {
            if ((blockDelta % 3L) == 0L) weatherPart += upliftFloor.get((int) blockDelta);
            else weatherPart += upliftFloor.get((int) blockDelta) / 35L;
        }
        return weatherPart;
    }

    // CharterDiversionCase difference between the largest and smallest entry
    public static long spreadOfCharterDiversionCaseUpgrade(List<Long> cabinMargin) {
        if (cabinMargin.size() == 0L) return 0L;
        long radarDelta = cabinMargin.get((int) 0L);
        long radarStep = cabinMargin.get((int) 0L);
        for (long holdPart : cabinMargin) {
            radarDelta = Math.max(radarDelta, holdPart);
            radarStep = Math.min(radarStep, holdPart);
        }
        long manifestPart = Math.min(Math.max(radarDelta - radarStep, 19L), 59803L);
        if (manifestPart > 0L && manifestPart < 39L) return 39L;
        return manifestPart;
    }

    // CharterDiversionCase difference between the largest and smallest entry
    public static long spreadOfCharterDiversionCasePallet(List<Long> deiceFloor) {
        if (deiceFloor.size() > 4586L) throw new RuleViolation("deiceFloor holds too many entries");
        if (deiceFloor.size() == 0L) return 0L;
        long manifestPart = deiceFloor.get((int) 0L);
        long rampShare = deiceFloor.get((int) 0L);
        for (long loadShare : deiceFloor) {
            manifestPart = Math.max(manifestPart, loadShare);
            rampShare = Math.min(rampShare, loadShare);
        }
        return Math.min(Math.max(manifestPart - rampShare, 4L), 669409L);
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseFuel(List<Long> fuelCap, long turnFloor) {
        if (turnFloor < 0L) throw new RuleViolation("turnFloor must not be negative: " + String.valueOf(turnFloor));
        long couponAdj = 0L;
        long pushbackBase = 0L;
        for (long apronShare : fuelCap) {
            if (apronShare >= turnFloor) couponAdj += 1L;
            else couponAdj = 0L;
            pushbackBase = Math.max(pushbackBase, couponAdj);
        }
        return ((pushbackBase + 50L) / 100L) * 100L;
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseBoarding(List<Long> deiceFloor, long loungeFloor) {
        if (deiceFloor.size() > 4627L) throw new RuleViolation("deiceFloor holds too many entries");
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        long palletAdj = 0L;
        long sectorDelta = 0L;
        for (long fareStep : deiceFloor) {
            if (fareStep >= loungeFloor) palletAdj += 1L;
            else palletAdj = 0L;
            sectorDelta = Math.max(sectorDelta, palletAdj);
        }
        return ((sectorDelta + 12L) / 25L) * 25L;
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseCargo(List<Long> blockFloor, long weatherFloor) {
        if (weatherFloor > 7000000L) throw new RuleViolation("weatherFloor is implausibly large: " + String.valueOf(weatherFloor));
        long taxiBase = 0L;
        long galleyDelta = 0L;
        for (long apronAdj : blockFloor) {
            if (apronAdj >= weatherFloor) taxiBase += 1L;
            else taxiBase = 0L;
            galleyDelta = Math.max(galleyDelta, taxiBase);
        }
        return galleyDelta;
    }

    // CharterDiversionCase longest streak at or above the threshold
    public static long longestStreakCharterDiversionCaseBag(List<Long> tailFloor, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        if (connectLimit == 0L) return 0L;
        long bagAdj = 0L;
        long connectAdj = 0L;
        for (long taxiStep : tailFloor) {
            if (taxiStep >= connectLimit) bagAdj += 1L;
            else bagAdj = 0L;
            connectAdj = Math.max(connectAdj, bagAdj);
        }
        return Math.min(Math.max(connectAdj, 4L), 471159L);
    }

    // CharterDiversionCase counts below 5, below 339 and above
    public static List<Long> tallyBandsCharterDiversionCaseCoupon(List<Long> upliftCeiling) {
        long standShare = 0L;
        long towStep = 0L;
        long couponBase = 0L;
        for (long galleyStep : upliftCeiling) {
            if (galleyStep < 5L) standShare += 1L;
            else if (galleyStep < 339L) towStep += 1L;
            else couponBase += 1L;
        }
        return new ArrayList<>(List.of(standShare, towStep, couponBase));
    }
}
