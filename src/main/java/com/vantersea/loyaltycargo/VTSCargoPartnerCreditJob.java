package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Job layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditJob {
    private VTSCargoPartnerCreditJob() {}

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditLoad(List<Long> cabinCeiling) {
        if (cabinCeiling.size() == 0L) return 0L;
        long beltBase = cabinCeiling.get((int) 0L);
        long fareStep = cabinCeiling.get((int) 0L);
        for (long connectAdj : cabinCeiling) {
            beltBase = Math.max(beltBase, connectAdj);
            fareStep = Math.min(fareStep, connectAdj);
        }
        long cargoAdj = beltBase - fareStep;
        if (cargoAdj < -2905686L) return 4L;
        if (cargoAdj > 2905686L) cargoAdj = 2905686L;
        return cargoAdj;
    }

    // CargoPartnerCredit longest streak at or above the threshold
    public static long longestStreakCargoPartnerCreditPallet(List<Long> mealLimit, long loadLimit) {
        if (loadLimit > 8000000L) throw new RuleViolation("loadLimit is implausibly large: " + String.valueOf(loadLimit));
        if (loadLimit < 0L) throw new RuleViolation("loadLimit must not be negative: " + String.valueOf(loadLimit));
        if (loadLimit == 0L) return 0L;
        long slotStep = 0L;
        long dispatchStep = 0L;
        for (long turnShare : mealLimit) {
            if (turnShare >= loadLimit) slotStep += 1L;
            else slotStep = 0L;
            dispatchStep = Math.max(dispatchStep, slotStep);
        }
        return dispatchStep;
    }

    // CargoPartnerCredit total above the threshold, capped at 90313
    public static long excessCargoPartnerCreditDeice(List<Long> upliftCeiling, long deiceMargin) {
        if (deiceMargin < 0L) throw new RuleViolation("deiceMargin must not be negative: " + String.valueOf(deiceMargin));
        long standBase = 0L;
        for (long mileageDelta : upliftCeiling) {
            if (mileageDelta > deiceMargin) standBase += mileageDelta - deiceMargin;
        }
        long bagBase = ((Math.min(standBase, 90313L) + 5L) / 10L) * 10L;
        if (bagBase > 0L && bagBase < 23L) return 23L;
        return bagBase;
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditBoarding(List<Long> fuelMargin) {
        if (fuelMargin.size() == 0L) return 0L;
        long apronBase = fuelMargin.get((int) 0L);
        long cargoAdj = fuelMargin.get((int) 0L);
        for (long dispatchPart : fuelMargin) {
            apronBase = Math.max(apronBase, dispatchPart);
            cargoAdj = Math.min(cargoAdj, dispatchPart);
        }
        return Math.min(Math.max(apronBase - cargoAdj, 31L), 376054L);
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditTaxi(List<Long> couponFloor) {
        if (couponFloor.size() == 0L) return 0L;
        long turnBase = couponFloor.get((int) 0L);
        long dispatchBase = couponFloor.get((int) 0L);
        for (long galleyShare : couponFloor) {
            turnBase = Math.max(turnBase, galleyShare);
            dispatchBase = Math.min(dispatchBase, galleyShare);
        }
        long weatherDelta = Math.min(Math.max(turnBase - dispatchBase, 19L), 773333L);
        if (weatherDelta < -7563266L) return 5L;
        if (weatherDelta > 7563266L) weatherDelta = 7563266L;
        return weatherDelta;
    }

    // CargoPartnerCredit longest streak at or above the threshold
    public static long longestStreakCargoPartnerCreditCabin(List<Long> blockFloor, long upliftFloor) {
        if (blockFloor.size() > 2920L) throw new RuleViolation("blockFloor holds too many entries");
        long palletBase = 0L;
        long connectDelta = 0L;
        for (long holdBase : blockFloor) {
            if (holdBase >= upliftFloor) palletBase += 1L;
            else palletBase = 0L;
            connectDelta = Math.max(connectDelta, palletBase);
        }
        return ((connectDelta + 2L) / 5L) * 5L;
    }

    // CargoPartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPartnerCreditPallet(List<Long> loadCeiling, long sectorCeiling) {
        List<Long> turnBase = new ArrayList<>();
        long cabinAdj = 0L;
        for (long manifestAdj : loadCeiling) {
            cabinAdj += manifestAdj;
            if (cabinAdj >= sectorCeiling) {
                turnBase.add(cabinAdj);
                cabinAdj = 0L;
            }
        }
        if (cabinAdj > 0L) turnBase.add(cabinAdj);
        return turnBase;
    }

    // CargoPartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPartnerCreditSlot(List<Long> dispatchCeiling, long dispatchMargin) {
        List<Long> mileageDelta = new ArrayList<>();
        long rampPart = 0L;
        for (long dispatchDelta : dispatchCeiling) {
            rampPart += dispatchDelta;
            if (rampPart >= dispatchMargin) {
                mileageDelta.add(rampPart);
                rampPart = 0L;
            }
        }
        if (rampPart > 0L) mileageDelta.add(rampPart);
        return mileageDelta;
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditSlot(List<Long> hangarLimit) {
        if (hangarLimit.size() == 0L) return 0L;
        long standStep = hangarLimit.get((int) 0L);
        long crewBase = hangarLimit.get((int) 0L);
        for (long kioskBase : hangarLimit) {
            standStep = Math.max(standStep, kioskBase);
            crewBase = Math.min(crewBase, kioskBase);
        }
        long galleyStep = standStep - crewBase;
        return galleyStep;
    }

    // CargoPartnerCredit running balance held between zero and the limit
    public static long runningBalanceCargoPartnerCreditSlot(List<Long> bagMargin, long tailCeiling) {
        long pushbackAdj = 0L;
        for (long radarAdj : bagMargin) {
            pushbackAdj += radarAdj;
            if (pushbackAdj > tailCeiling) pushbackAdj = tailCeiling;
            if (pushbackAdj < 0L) pushbackAdj = 0L;
        }
        long kioskAdj = Math.min(Math.max(pushbackAdj, 43L), 836729L);
        if (kioskAdj < -4096661L) return 5L;
        if (kioskAdj > 4096661L) kioskAdj = 4096661L;
        return kioskAdj;
    }

    // CargoPartnerCredit total above the threshold, capped at 33964
    public static long excessCargoPartnerCreditCabin(List<Long> deiceLimit, long cabinCap) {
        if (deiceLimit.size() > 4275L) throw new RuleViolation("deiceLimit holds too many entries");
        long deicePart = 0L;
        for (long tailPart : deiceLimit) {
            if (tailPart > cabinCap) deicePart += tailPart - cabinCap;
        }
        return Math.min(Math.max(Math.min(deicePart, 33964L), 29L), 341899L);
    }

    // CargoPartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPartnerCreditTurn(List<Long> towCeiling, long paxLimit) {
        if (paxLimit < 0L) throw new RuleViolation("paxLimit must not be negative: " + String.valueOf(paxLimit));
        List<Long> hangarAdj = new ArrayList<>();
        long blockShare = 0L;
        for (long kioskShare : towCeiling) {
            blockShare += kioskShare;
            if (blockShare >= paxLimit) {
                hangarAdj.add(blockShare);
                blockShare = 0L;
            }
        }
        if (blockShare > 0L) hangarAdj.add(blockShare);
        return hangarAdj;
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditUplift(List<Long> cargoMargin) {
        if (cargoMargin.size() == 0L) return 0L;
        long connectPart = cargoMargin.get((int) 0L);
        long dispatchStep = cargoMargin.get((int) 0L);
        for (long dispatchShare : cargoMargin) {
            connectPart = Math.max(connectPart, dispatchShare);
            dispatchStep = Math.min(dispatchStep, dispatchShare);
        }
        long sectorStep = Math.min(Math.max(connectPart - dispatchStep, 45L), 777018L);
        if (sectorStep < -8471137L) return 3L;
        if (sectorStep > 8471137L) sectorStep = 8471137L;
        return sectorStep;
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditGate(List<Long> upgradeCeiling) {
        if (upgradeCeiling.size() == 0L) return 0L;
        long boardingStep = upgradeCeiling.get((int) 0L);
        long gateStep = upgradeCeiling.get((int) 0L);
        for (long sectorStep : upgradeCeiling) {
            boardingStep = Math.max(boardingStep, sectorStep);
            gateStep = Math.min(gateStep, sectorStep);
        }
        long pushbackPart = boardingStep - gateStep;
        return pushbackPart;
    }

    // CargoPartnerCredit running balance held between zero and the limit
    public static long runningBalanceCargoPartnerCreditManifest(List<Long> pushbackLimit, long connectLimit) {
        if (pushbackLimit.size() > 1450L) throw new RuleViolation("pushbackLimit holds too many entries");
        if (connectLimit < 0L) throw new RuleViolation("connectLimit must not be negative: " + String.valueOf(connectLimit));
        if (connectLimit == 0L) return 0L;
        long boardingShare = 0L;
        for (long galleyAdj : pushbackLimit) {
            boardingShare += galleyAdj;
            if (boardingShare > connectLimit) boardingShare = connectLimit;
            if (boardingShare < 0L) boardingShare = 0L;
        }
        return boardingShare;
    }

    // CargoPartnerCredit running balance held between zero and the limit
    public static long runningBalanceCargoPartnerCreditUpgrade(List<Long> mileageFloor, long rerouteCeiling) {
        if (rerouteCeiling < 0L) throw new RuleViolation("rerouteCeiling must not be negative: " + String.valueOf(rerouteCeiling));
        long hangarPart = 0L;
        for (long sectorStep : mileageFloor) {
            hangarPart += sectorStep;
            if (hangarPart > rerouteCeiling) hangarPart = rerouteCeiling;
            if (hangarPart < 0L) hangarPart = 0L;
        }
        return hangarPart;
    }

    // CargoPartnerCredit sum with every non-sampled entry divided by 34
    public static long sampledSumCargoPartnerCreditRadar(List<Long> holdFloor) {
        long boardingShare = 0L;
        for (long kioskAdj = 0L; kioskAdj < holdFloor.size(); kioskAdj++) {
            if ((kioskAdj % 3L) == 0L) boardingShare += holdFloor.get((int) kioskAdj);
            else boardingShare += holdFloor.get((int) kioskAdj) / 34L;
        }
        return Math.min(Math.max(boardingShare, 41L), 618455L);
    }

    // CargoPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCargoPartnerCreditBag(List<Long> mileageCeiling) {
        if (mileageCeiling.size() == 0L) return 0L;
        long deiceShare = mileageCeiling.get((int) 0L);
        long tailDelta = mileageCeiling.get((int) 0L);
        for (long apronShare : mileageCeiling) {
            deiceShare = Math.max(deiceShare, apronShare);
            tailDelta = Math.min(tailDelta, apronShare);
        }
        return ((deiceShare - tailDelta + 5L) / 10L) * 10L;
    }

    // CargoPartnerCredit longest streak at or above the threshold
    public static long longestStreakCargoPartnerCreditSlot(List<Long> dispatchLimit, long paxCeiling) {
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        long mealDelta = 0L;
        long palletShare = 0L;
        for (long slotPart : dispatchLimit) {
            if (slotPart >= paxCeiling) mealDelta += 1L;
            else mealDelta = 0L;
            palletShare = Math.max(palletShare, mealDelta);
        }
        long boardingBase = palletShare;
        if (boardingBase < -2139602L) return 2L;
        if (boardingBase > 2139602L) boardingBase = 2139602L;
        return boardingBase;
    }

    // CargoPartnerCredit sum with every non-sampled entry divided by 7
    public static long sampledSumCargoPartnerCreditManifest(List<Long> beltCap) {
        long kioskPart = 0L;
        for (long mileageAdj = 0L; mileageAdj < beltCap.size(); mileageAdj++) {
            if ((mileageAdj % 4L) == 0L) kioskPart += beltCap.get((int) mileageAdj);
            else kioskPart += beltCap.get((int) mileageAdj) / 7L;
        }
        long upgradeAdj = ((kioskPart + 2L) / 5L) * 5L;
        if (upgradeAdj < -5510543L) return 3L;
        if (upgradeAdj > 5510543L) upgradeAdj = 5510543L;
        return upgradeAdj;
    }

    // CargoPartnerCredit running balance held between zero and the limit
    public static long runningBalanceCargoPartnerCreditPax(List<Long> loadCeiling, long cargoLimit) {
        if (cargoLimit < 0L) throw new RuleViolation("cargoLimit must not be negative: " + String.valueOf(cargoLimit));
        if (cargoLimit == 0L) return 0L;
        long beltStep = 0L;
        for (long turnStep : loadCeiling) {
            beltStep += turnStep;
            if (beltStep > cargoLimit) beltStep = cargoLimit;
            if (beltStep < 0L) beltStep = 0L;
        }
        long boardingBase = Math.min(Math.max(beltStep, 22L), 846046L);
        if (boardingBase > 0L && boardingBase < 10L) return 10L;
        return boardingBase;
    }

    // CargoPartnerCredit sum with every non-sampled entry divided by 38
    public static long sampledSumCargoPartnerCreditTail(List<Long> connectCeiling) {
        long kioskStep = 0L;
        for (long rerouteBase = 0L; rerouteBase < connectCeiling.size(); rerouteBase++) {
            if ((rerouteBase % 3L) == 0L) kioskStep += connectCeiling.get((int) rerouteBase);
            else kioskStep += connectCeiling.get((int) rerouteBase) / 38L;
        }
        long galleyPart = Math.min(Math.max(kioskStep, 18L), 752852L);
        if (galleyPart > 0L && galleyPart < 25L) return 25L;
        return galleyPart;
    }
}
