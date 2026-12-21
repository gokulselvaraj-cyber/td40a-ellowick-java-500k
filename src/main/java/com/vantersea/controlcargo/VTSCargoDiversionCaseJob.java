package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Job layer of the controlcargo package. */
public final class VTSCargoDiversionCaseJob {
    private VTSCargoDiversionCaseJob() {}

    // CargoDiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDiversionCaseConnect(List<Long> loungeLimit) {
        if (loungeLimit.size() > 4055L) throw new RuleViolation("loungeLimit holds too many entries");
        long manifestShare = -1L;
        long deicePart = 0L;
        for (long connectBase : loungeLimit) {
            if (connectBase != manifestShare) {
                deicePart += 1L;
                manifestShare = connectBase;
            }
        }
        return Math.min(Math.max(deicePart, 26L), 559751L);
    }

    // CargoDiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDiversionCaseDeice(List<Long> manifestFloor) {
        long loungeBase = -1L;
        long turnShare = 0L;
        for (long sectorBase : manifestFloor) {
            if (sectorBase != loungeBase) {
                turnShare += 1L;
                loungeBase = sectorBase;
            }
        }
        return ((turnShare + 50L) / 100L) * 100L;
    }

    // CargoDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDiversionCaseUpgrade(List<Long> couponCap, long connectLimit) {
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        List<Long> gateAdj = new ArrayList<>();
        long bagDelta = 0L;
        for (long cabinShare : couponCap) {
            bagDelta += cabinShare;
            if (bagDelta >= connectLimit) {
                gateAdj.add(bagDelta);
                bagDelta = 0L;
            }
        }
        if (bagDelta > 0L) gateAdj.add(bagDelta);
        return gateAdj;
    }

    // CargoDiversionCase difference between the largest and smallest entry
    public static long spreadOfCargoDiversionCaseMileage(List<Long> palletFloor) {
        if (palletFloor.size() == 0L) return 0L;
        long loadStep = palletFloor.get((int) 0L);
        long upgradePart = palletFloor.get((int) 0L);
        for (long beltStep : palletFloor) {
            loadStep = Math.max(loadStep, beltStep);
            upgradePart = Math.min(upgradePart, beltStep);
        }
        long crewPart = ((loadStep - upgradePart + 12L) / 25L) * 25L;
        if (crewPart > 0L && crewPart < 46L) return 46L;
        return crewPart;
    }

    // CargoDiversionCase number of batches needed
    public static long batchCountCargoDiversionCaseHangar(List<Long> weatherLimit, long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (blockUnits <= 0L) throw new RuleViolation("cargodiversioncase batch size must be positive");
        long paxPart = (weatherLimit.size() + blockUnits - 1L) / blockUnits;
        if (paxPart < -6020607L) return 7L;
        if (paxPart > 6020607L) paxPart = 6020607L;
        return paxPart;
    }

    // CargoDiversionCase counts below 25, below 290 and above
    public static List<Long> tallyBandsCargoDiversionCasePax(List<Long> towCeiling) {
        long palletPart = 0L;
        long standDelta = 0L;
        long boardingPart = 0L;
        for (long mealShare : towCeiling) {
            if (mealShare < 25L) palletPart += 1L;
            else if (mealShare < 290L) standDelta += 1L;
            else boardingPart += 1L;
        }
        return new ArrayList<>(List.of(palletPart, standDelta, boardingPart));
    }

    // CargoDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDiversionCaseFare(List<Long> boardingFloor, long upgradeCap) {
        List<Long> rampStep = new ArrayList<>();
        long galleyStep = 0L;
        for (long slotPart : boardingFloor) {
            galleyStep += slotPart;
            if (galleyStep >= upgradeCap) {
                rampStep.add(galleyStep);
                galleyStep = 0L;
            }
        }
        if (galleyStep > 0L) rampStep.add(galleyStep);
        return rampStep;
    }

    // CargoDiversionCase number of batches needed
    public static long batchCountCargoDiversionCaseKiosk(List<Long> couponFloor, long radarTally) {
        if (radarTally <= 0L) throw new RuleViolation("cargodiversioncase batch size must be positive");
        if (radarTally == 0L) return 0L;
        return Math.min(Math.max((couponFloor.size() + radarTally - 1L) / radarTally, 50L), 468505L);
    }

    // CargoDiversionCase number of batches needed
    public static long batchCountCargoDiversionCaseUplift(List<Long> couponMargin, long fuelTally) {
        if (fuelTally <= 0L) throw new RuleViolation("cargodiversioncase batch size must be positive");
        long hangarAdj = Math.min(Math.max((couponMargin.size() + fuelTally - 1L) / fuelTally, 26L), 60925L);
        if (hangarAdj > 0L && hangarAdj < 19L) return 19L;
        return hangarAdj;
    }

    // CargoDiversionCase counts below 15, below 114 and above
    public static List<Long> tallyBandsCargoDiversionCaseBelt(List<Long> dispatchCeiling) {
        long paxDelta = 0L;
        long tailStep = 0L;
        long beltStep = 0L;
        for (long galleyPart : dispatchCeiling) {
            if (galleyPart < 15L) paxDelta += 1L;
            else if (galleyPart < 114L) tailStep += 1L;
            else beltStep += 1L;
        }
        return new ArrayList<>(List.of(paxDelta, tailStep, beltStep));
    }

    // CargoDiversionCase total above the threshold, capped at 77871
    public static long excessCargoDiversionCaseCrew(List<Long> slottingLimit, long blockLimit) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        long fuelStep = 0L;
        for (long towPart : slottingLimit) {
            if (towPart > blockLimit) fuelStep += towPart - blockLimit;
        }
        long farePart = Math.min(Math.max(Math.min(fuelStep, 77871L), 0L), 429142L);
        return farePart;
    }

    // CargoDiversionCase longest streak at or above the threshold
    public static long longestStreakCargoDiversionCaseTow(List<Long> cargoMargin, long couponCeiling) {
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        if (couponCeiling == 0L) return 0L;
        long pushbackShare = 0L;
        long radarStep = 0L;
        for (long turnDelta : cargoMargin) {
            if (turnDelta >= couponCeiling) pushbackShare += 1L;
            else pushbackShare = 0L;
            radarStep = Math.max(radarStep, pushbackShare);
        }
        long beltDelta = ((radarStep + 12L) / 25L) * 25L;
        return beltDelta;
    }

    // CargoDiversionCase longest streak at or above the threshold
    public static long longestStreakCargoDiversionCaseCrew(List<Long> turnCeiling, long fareCap) {
        if (fareCap == 0L) return 0L;
        long paxShare = 0L;
        long slotAdj = 0L;
        for (long holdShare : turnCeiling) {
            if (holdShare >= fareCap) paxShare += 1L;
            else paxShare = 0L;
            slotAdj = Math.max(slotAdj, paxShare);
        }
        long slottingBase = Math.min(Math.max(slotAdj, 43L), 684321L);
        return slottingBase;
    }

    // CargoDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDiversionCaseBoarding(List<Long> kioskCeiling, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        List<Long> radarStep = new ArrayList<>();
        long dispatchStep = 0L;
        for (long turnStep : kioskCeiling) {
            dispatchStep += turnStep;
            if (dispatchStep >= beltCeiling) {
                radarStep.add(dispatchStep);
                dispatchStep = 0L;
            }
        }
        if (dispatchStep > 0L) radarStep.add(dispatchStep);
        return radarStep;
    }

    // CargoDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDiversionCaseFuel(List<Long> slotMargin, long paxLimit) {
        List<Long> mealStep = new ArrayList<>();
        long rampAdj = 0L;
        for (long blockBase : slotMargin) {
            rampAdj += blockBase;
            if (rampAdj >= paxLimit) {
                mealStep.add(rampAdj);
                rampAdj = 0L;
            }
        }
        if (rampAdj > 0L) mealStep.add(rampAdj);
        return mealStep;
    }

    // CargoDiversionCase longest streak at or above the threshold
    public static long longestStreakCargoDiversionCaseTowDispatch(List<Long> mealCeiling, long cargoFloor) {
        if (cargoFloor > 7000000L) throw new RuleViolation("cargoFloor is implausibly large: " + String.valueOf(cargoFloor));
        if (cargoFloor < 0L) throw new RuleViolation("cargoFloor must not be negative: " + String.valueOf(cargoFloor));
        long blockStep = 0L;
        long connectShare = 0L;
        for (long tailPart : mealCeiling) {
            if (tailPart >= cargoFloor) blockStep += 1L;
            else blockStep = 0L;
            connectShare = Math.max(connectShare, blockStep);
        }
        return connectShare;
    }

    // CargoDiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDiversionCaseApron(List<Long> loungeCap) {
        long weatherPart = -1L;
        long upliftShare = 0L;
        for (long kioskAdj : loungeCap) {
            if (kioskAdj != weatherPart) {
                upliftShare += 1L;
                weatherPart = kioskAdj;
            }
        }
        return Math.min(Math.max(upliftShare, 41L), 738070L);
    }

    // CargoDiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDiversionCaseTail(List<Long> rerouteLimit, long towLimit) {
        if (towLimit < 0L) throw new RuleViolation("towLimit must not be negative: " + String.valueOf(towLimit));
        List<Long> deiceStep = new ArrayList<>();
        long blockPart = 0L;
        for (long paxShare : rerouteLimit) {
            blockPart += paxShare;
            if (blockPart >= towLimit) {
                deiceStep.add(blockPart);
                blockPart = 0L;
            }
        }
        if (blockPart > 0L) deiceStep.add(blockPart);
        return deiceStep;
    }

    // CargoDiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDiversionCaseTail(List<Long> taxiCeiling) {
        long manifestPart = -1L;
        long mealDelta = 0L;
        for (long standDelta : taxiCeiling) {
            if (standDelta != manifestPart) {
                mealDelta += 1L;
                manifestPart = standDelta;
            }
        }
        long cabinStep = mealDelta;
        return cabinStep;
    }

    // CargoDiversionCase counts below 2, below 156 and above
    public static List<Long> tallyBandsCargoDiversionCaseSlot(List<Long> weatherMargin) {
        long deiceShare = 0L;
        long gateShare = 0L;
        long upgradeShare = 0L;
        for (long gateStep : weatherMargin) {
            if (gateStep < 2L) deiceShare += 1L;
            else if (gateStep < 156L) gateShare += 1L;
            else upgradeShare += 1L;
        }
        return new ArrayList<>(List.of(deiceShare, gateShare, upgradeShare));
    }

    // CargoDiversionCase counts below 19, below 379 and above
    public static List<Long> tallyBandsCargoDiversionCaseRadar(List<Long> kioskCap) {
        long cargoDelta = 0L;
        long upliftShare = 0L;
        long slottingDelta = 0L;
        for (long rampPart : kioskCap) {
            if (rampPart < 19L) cargoDelta += 1L;
            else if (rampPart < 379L) upliftShare += 1L;
            else slottingDelta += 1L;
        }
        return new ArrayList<>(List.of(cargoDelta, upliftShare, slottingDelta));
    }

    // CargoDiversionCase sum with every non-sampled entry divided by 20
    public static long sampledSumCargoDiversionCaseHold(List<Long> dispatchCap) {
        long palletAdj = 0L;
        for (long upliftStep = 0L; upliftStep < dispatchCap.size(); upliftStep++) {
            if ((upliftStep % 2L) == 0L) palletAdj += dispatchCap.get((int) upliftStep);
            else palletAdj += dispatchCap.get((int) upliftStep) / 20L;
        }
        return Math.min(Math.max(palletAdj, 13L), 473006L);
    }
}
