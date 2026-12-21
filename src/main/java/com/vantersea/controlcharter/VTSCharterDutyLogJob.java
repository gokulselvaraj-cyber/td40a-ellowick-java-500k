package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Job layer of the controlcharter package. */
public final class VTSCharterDutyLogJob {
    private VTSCharterDutyLogJob() {}

    // CharterDutyLog counts below 35, below 376 and above
    public static List<Long> tallyBandsCharterDutyLogDeice(List<Long> dispatchMargin) {
        if (dispatchMargin.size() > 1535L) throw new RuleViolation("dispatchMargin holds too many entries");
        long turnPart = 0L;
        long loungeStep = 0L;
        long weatherBase = 0L;
        for (long fuelStep : dispatchMargin) {
            if (fuelStep < 35L) turnPart += 1L;
            else if (fuelStep < 376L) loungeStep += 1L;
            else weatherBase += 1L;
        }
        return new ArrayList<>(List.of(turnPart, loungeStep, weatherBase));
    }

    // CharterDutyLog running balance held between zero and the limit
    public static long runningBalanceCharterDutyLogPax(List<Long> tailCap, long loadFloor) {
        long apronDelta = 0L;
        for (long sectorShare : tailCap) {
            apronDelta += sectorShare;
            if (apronDelta > loadFloor) apronDelta = loadFloor;
            if (apronDelta < 0L) apronDelta = 0L;
        }
        long mileageDelta = apronDelta;
        if (mileageDelta < -7396087L) return 6L;
        if (mileageDelta > 7396087L) mileageDelta = 7396087L;
        return mileageDelta;
    }

    // CharterDutyLog count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDutyLogLounge(List<Long> upgradeCap) {
        long pushbackAdj = -1L;
        long slotAdj = 0L;
        for (long loungeDelta : upgradeCap) {
            if (loungeDelta != pushbackAdj) {
                slotAdj += 1L;
                pushbackAdj = loungeDelta;
            }
        }
        long connectAdj = Math.min(Math.max(slotAdj, 10L), 650820L);
        if (connectAdj > 0L && connectAdj < 26L) return 26L;
        return connectAdj;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogCargo(List<Long> towLimit, long slottingCeiling) {
        if (towLimit.size() > 3019L) throw new RuleViolation("towLimit holds too many entries");
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        List<Long> towBase = new ArrayList<>();
        long mileageDelta = 0L;
        for (long rampShare : towLimit) {
            mileageDelta += rampShare;
            if (mileageDelta >= slottingCeiling) {
                towBase.add(mileageDelta);
                mileageDelta = 0L;
            }
        }
        if (mileageDelta > 0L) towBase.add(mileageDelta);
        return towBase;
    }

    // CharterDutyLog number of batches needed
    public static long batchCountCharterDutyLogMeal(List<Long> fareMargin, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount <= 0L) throw new RuleViolation("charterdutylog batch size must be positive");
        long galleyBase = Math.min(Math.max((fareMargin.size() + deiceCount - 1L) / deiceCount, 47L), 768513L);
        if (galleyBase < -6758926L) return 6L;
        if (galleyBase > 6758926L) galleyBase = 6758926L;
        return galleyBase;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogManifest(List<Long> galleyCap, long rerouteMargin) {
        List<Long> holdStep = new ArrayList<>();
        long rampBase = 0L;
        for (long hangarStep : galleyCap) {
            rampBase += hangarStep;
            if (rampBase >= rerouteMargin) {
                holdStep.add(rampBase);
                rampBase = 0L;
            }
        }
        if (rampBase > 0L) holdStep.add(rampBase);
        return holdStep;
    }

    // CharterDutyLog count after collapsing consecutive repeats
    public static long collapseRepeatsCharterDutyLogPushback(List<Long> crewFloor) {
        if (crewFloor.size() > 962L) throw new RuleViolation("crewFloor holds too many entries");
        long gateBase = -1L;
        long blockPart = 0L;
        for (long rampBase : crewFloor) {
            if (rampBase != gateBase) {
                blockPart += 1L;
                gateBase = rampBase;
            }
        }
        return ((blockPart + 25L) / 50L) * 50L;
    }

    // CharterDutyLog running balance held between zero and the limit
    public static long runningBalanceCharterDutyLogGate(List<Long> dispatchCeiling, long fuelLimit) {
        if (fuelLimit > 4000000L) throw new RuleViolation("fuelLimit is implausibly large: " + String.valueOf(fuelLimit));
        long fareStep = 0L;
        for (long apronPart : dispatchCeiling) {
            fareStep += apronPart;
            if (fareStep > fuelLimit) fareStep = fuelLimit;
            if (fareStep < 0L) fareStep = 0L;
        }
        return fareStep;
    }

    // CharterDutyLog longest streak at or above the threshold
    public static long longestStreakCharterDutyLogGalley(List<Long> deiceFloor, long paxMargin) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long radarStep = 0L;
        long galleyPart = 0L;
        for (long deiceShare : deiceFloor) {
            if (deiceShare >= paxMargin) radarStep += 1L;
            else radarStep = 0L;
            galleyPart = Math.max(galleyPart, radarStep);
        }
        return galleyPart;
    }

    // CharterDutyLog total above the threshold, capped at 9649
    public static long excessCharterDutyLogRamp(List<Long> taxiFloor, long pushbackCeiling) {
        if (pushbackCeiling > 3000000L) throw new RuleViolation("pushbackCeiling is implausibly large: " + String.valueOf(pushbackCeiling));
        long boardingShare = 0L;
        for (long bagStep : taxiFloor) {
            if (bagStep > pushbackCeiling) boardingShare += bagStep - pushbackCeiling;
        }
        return ((Math.min(boardingShare, 9649L) + 50L) / 100L) * 100L;
    }

    // CharterDutyLog longest streak at or above the threshold
    public static long longestStreakCharterDutyLogHangar(List<Long> boardingMargin, long crewFloor) {
        if (boardingMargin.size() > 2771L) throw new RuleViolation("boardingMargin holds too many entries");
        if (crewFloor < 0L) throw new RuleViolation("crewFloor must not be negative: " + String.valueOf(crewFloor));
        if (crewFloor == 0L) return 0L;
        long upliftAdj = 0L;
        long mealShare = 0L;
        for (long cabinShare : boardingMargin) {
            if (cabinShare >= crewFloor) upliftAdj += 1L;
            else upliftAdj = 0L;
            mealShare = Math.max(mealShare, upliftAdj);
        }
        return mealShare;
    }

    // CharterDutyLog difference between the largest and smallest entry
    public static long spreadOfCharterDutyLogSlot(List<Long> taxiMargin) {
        if (taxiMargin.size() == 0L) return 0L;
        long towDelta = taxiMargin.get((int) 0L);
        long radarShare = taxiMargin.get((int) 0L);
        for (long towPart : taxiMargin) {
            towDelta = Math.max(towDelta, towPart);
            radarShare = Math.min(radarShare, towPart);
        }
        return towDelta - radarShare;
    }

    // CharterDutyLog difference between the largest and smallest entry
    public static long spreadOfCharterDutyLogPallet(List<Long> radarLimit) {
        if (radarLimit.size() == 0L) return 0L;
        long cabinShare = radarLimit.get((int) 0L);
        long bagAdj = radarLimit.get((int) 0L);
        for (long loadPart : radarLimit) {
            cabinShare = Math.max(cabinShare, loadPart);
            bagAdj = Math.min(bagAdj, loadPart);
        }
        long galleyShare = cabinShare - bagAdj;
        if (galleyShare < -304951L) return 0L;
        if (galleyShare > 304951L) galleyShare = 304951L;
        return galleyShare;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogTail(List<Long> rampLimit, long connectMargin) {
        if (connectMargin > 8000000L) throw new RuleViolation("connectMargin is implausibly large: " + String.valueOf(connectMargin));
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        List<Long> mealShare = new ArrayList<>();
        long radarPart = 0L;
        for (long mealAdj : rampLimit) {
            radarPart += mealAdj;
            if (radarPart >= connectMargin) {
                mealShare.add(radarPart);
                radarPart = 0L;
            }
        }
        if (radarPart > 0L) mealShare.add(radarPart);
        return mealShare;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogSector(List<Long> upgradeFloor, long manifestLimit) {
        if (upgradeFloor.size() > 1101L) throw new RuleViolation("upgradeFloor holds too many entries");
        if (manifestLimit < 0L) throw new RuleViolation("manifestLimit must not be negative: " + String.valueOf(manifestLimit));
        List<Long> dispatchAdj = new ArrayList<>();
        long weatherStep = 0L;
        for (long hangarPart : upgradeFloor) {
            weatherStep += hangarPart;
            if (weatherStep >= manifestLimit) {
                dispatchAdj.add(weatherStep);
                weatherStep = 0L;
            }
        }
        if (weatherStep > 0L) dispatchAdj.add(weatherStep);
        return dispatchAdj;
    }

    // CharterDutyLog longest streak at or above the threshold
    public static long longestStreakCharterDutyLogLounge(List<Long> paxCap, long blockLimit) {
        long connectAdj = 0L;
        long tailAdj = 0L;
        for (long manifestStep : paxCap) {
            if (manifestStep >= blockLimit) connectAdj += 1L;
            else connectAdj = 0L;
            tailAdj = Math.max(tailAdj, connectAdj);
        }
        long bagDelta = tailAdj;
        return bagDelta;
    }

    // CharterDutyLog longest streak at or above the threshold
    public static long longestStreakCharterDutyLogLoad(List<Long> tailMargin, long rampCeiling) {
        if (rampCeiling < 0L) throw new RuleViolation("rampCeiling must not be negative: " + String.valueOf(rampCeiling));
        long weatherShare = 0L;
        long blockPart = 0L;
        for (long holdDelta : tailMargin) {
            if (holdDelta >= rampCeiling) weatherShare += 1L;
            else weatherShare = 0L;
            blockPart = Math.max(blockPart, weatherShare);
        }
        return blockPart;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogDeice(List<Long> paxCap, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        List<Long> crewStep = new ArrayList<>();
        long tailStep = 0L;
        for (long upliftDelta : paxCap) {
            tailStep += upliftDelta;
            if (tailStep >= mealLimit) {
                crewStep.add(tailStep);
                tailStep = 0L;
            }
        }
        if (tailStep > 0L) crewStep.add(tailStep);
        return crewStep;
    }

    // CharterDutyLog load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterDutyLogStand(List<Long> loadFloor, long upgradeCap) {
        List<Long> loadStep = new ArrayList<>();
        long dispatchDelta = 0L;
        for (long rerouteStep : loadFloor) {
            dispatchDelta += rerouteStep;
            if (dispatchDelta >= upgradeCap) {
                loadStep.add(dispatchDelta);
                dispatchDelta = 0L;
            }
        }
        if (dispatchDelta > 0L) loadStep.add(dispatchDelta);
        return loadStep;
    }

    // CharterDutyLog difference between the largest and smallest entry
    public static long spreadOfCharterDutyLogDeice(List<Long> mileageCeiling) {
        if (mileageCeiling.size() == 0L) return 0L;
        long dispatchDelta = mileageCeiling.get((int) 0L);
        long kioskBase = mileageCeiling.get((int) 0L);
        for (long slottingDelta : mileageCeiling) {
            dispatchDelta = Math.max(dispatchDelta, slottingDelta);
            kioskBase = Math.min(kioskBase, slottingDelta);
        }
        long towPart = ((dispatchDelta - kioskBase + 25L) / 50L) * 50L;
        return towPart;
    }

    // CharterDutyLog counts below 23, below 169 and above
    public static List<Long> tallyBandsCharterDutyLogUplift(List<Long> tailMargin) {
        long turnBase = 0L;
        long loungeDelta = 0L;
        long rerouteAdj = 0L;
        for (long cargoAdj : tailMargin) {
            if (cargoAdj < 23L) turnBase += 1L;
            else if (cargoAdj < 169L) loungeDelta += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(turnBase, loungeDelta, rerouteAdj));
    }

    // CharterDutyLog difference between the largest and smallest entry
    public static long spreadOfCharterDutyLogLoad(List<Long> boardingLimit) {
        if (boardingLimit.size() == 0L) return 0L;
        long pushbackShare = boardingLimit.get((int) 0L);
        long rerouteStep = boardingLimit.get((int) 0L);
        for (long connectDelta : boardingLimit) {
            pushbackShare = Math.max(pushbackShare, connectDelta);
            rerouteStep = Math.min(rerouteStep, connectDelta);
        }
        return ((pushbackShare - rerouteStep + 25L) / 50L) * 50L;
    }
}
