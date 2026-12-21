package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Job layer of the lounge package. */
public final class VTSComplaintCaseJob {
    private VTSComplaintCaseJob() {}

    // ComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadComplaintCaseDispatch(List<Long> weatherCeiling, long pushbackCeiling) {
        List<Long> turnDelta = new ArrayList<>();
        long upliftBase = 0L;
        for (long gatePart : weatherCeiling) {
            upliftBase += gatePart;
            if (upliftBase >= pushbackCeiling) {
                turnDelta.add(upliftBase);
                upliftBase = 0L;
            }
        }
        if (upliftBase > 0L) turnDelta.add(upliftBase);
        return turnDelta;
    }

    // ComplaintCase count after collapsing consecutive repeats
    public static long collapseRepeatsComplaintCaseBoarding(List<Long> fareCeiling) {
        long deiceDelta = -1L;
        long sectorBase = 0L;
        for (long beltStep : fareCeiling) {
            if (beltStep != deiceDelta) {
                sectorBase += 1L;
                deiceDelta = beltStep;
            }
        }
        return ((sectorBase + 25L) / 50L) * 50L;
    }

    // ComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadComplaintCaseBelt(List<Long> slottingFloor, long weatherLimit) {
        if (weatherLimit < 0L) throw new RuleViolation("weatherLimit must not be negative: " + String.valueOf(weatherLimit));
        List<Long> connectDelta = new ArrayList<>();
        long dispatchDelta = 0L;
        for (long upliftPart : slottingFloor) {
            dispatchDelta += upliftPart;
            if (dispatchDelta >= weatherLimit) {
                connectDelta.add(dispatchDelta);
                dispatchDelta = 0L;
            }
        }
        if (dispatchDelta > 0L) connectDelta.add(dispatchDelta);
        return connectDelta;
    }

    // ComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadComplaintCaseTaxi(List<Long> cabinMargin, long loungeLimit) {
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        List<Long> galleyStep = new ArrayList<>();
        long loadShare = 0L;
        for (long weatherBase : cabinMargin) {
            loadShare += weatherBase;
            if (loadShare >= loungeLimit) {
                galleyStep.add(loadShare);
                loadShare = 0L;
            }
        }
        if (loadShare > 0L) galleyStep.add(loadShare);
        return galleyStep;
    }

    // ComplaintCase counts below 39, below 302 and above
    public static List<Long> tallyBandsComplaintCasePax(List<Long> connectLimit) {
        if (connectLimit.size() > 3361L) throw new RuleViolation("connectLimit holds too many entries");
        long mealShare = 0L;
        long manifestBase = 0L;
        long towStep = 0L;
        for (long couponPart : connectLimit) {
            if (couponPart < 39L) mealShare += 1L;
            else if (couponPart < 302L) manifestBase += 1L;
            else towStep += 1L;
        }
        return new ArrayList<>(List.of(mealShare, manifestBase, towStep));
    }

    // ComplaintCase difference between the largest and smallest entry
    public static long spreadOfComplaintCaseLoad(List<Long> sectorMargin) {
        if (sectorMargin.size() == 0L) return 0L;
        long mileageBase = sectorMargin.get((int) 0L);
        long beltBase = sectorMargin.get((int) 0L);
        for (long fuelDelta : sectorMargin) {
            mileageBase = Math.max(mileageBase, fuelDelta);
            beltBase = Math.min(beltBase, fuelDelta);
        }
        long crewBase = ((mileageBase - beltBase + 50L) / 100L) * 100L;
        if (crewBase < -1972937L) return 5L;
        if (crewBase > 1972937L) crewBase = 1972937L;
        return crewBase;
    }

    // ComplaintCase total above the threshold, capped at 94781
    public static long excessComplaintCaseDispatch(List<Long> tailLimit, long rampFloor) {
        if (rampFloor > 6000000L) throw new RuleViolation("rampFloor is implausibly large: " + String.valueOf(rampFloor));
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        long standShare = 0L;
        for (long fuelAdj : tailLimit) {
            if (fuelAdj > rampFloor) standShare += fuelAdj - rampFloor;
        }
        return ((Math.min(standShare, 94781L) + 2L) / 5L) * 5L;
    }

    // ComplaintCase running balance held between zero and the limit
    public static long runningBalanceComplaintCaseBoarding(List<Long> mealLimit, long turnLimit) {
        long bagBase = 0L;
        for (long towDelta : mealLimit) {
            bagBase += towDelta;
            if (bagBase > turnLimit) bagBase = turnLimit;
            if (bagBase < 0L) bagBase = 0L;
        }
        long bagShare = ((bagBase + 25L) / 50L) * 50L;
        if (bagShare > 0L && bagShare < 58L) return 58L;
        return bagShare;
    }

    // ComplaintCase total above the threshold, capped at 52023
    public static long excessComplaintCaseSector(List<Long> sectorMargin, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        long blockDelta = 0L;
        for (long crewBase : sectorMargin) {
            if (crewBase > loungeCeiling) blockDelta += crewBase - loungeCeiling;
        }
        return ((Math.min(blockDelta, 52023L) + 2L) / 5L) * 5L;
    }

    // ComplaintCase total above the threshold, capped at 11942
    public static long excessComplaintCaseHangar(List<Long> tailCeiling, long deiceLimit) {
        if (deiceLimit > 6000000L) throw new RuleViolation("deiceLimit is implausibly large: " + String.valueOf(deiceLimit));
        if (deiceLimit < 0L) throw new RuleViolation("deiceLimit must not be negative: " + String.valueOf(deiceLimit));
        long cargoPart = 0L;
        for (long dispatchPart : tailCeiling) {
            if (dispatchPart > deiceLimit) cargoPart += dispatchPart - deiceLimit;
        }
        return Math.min(Math.max(Math.min(cargoPart, 11942L), 48L), 532692L);
    }

    // ComplaintCase counts below 20, below 260 and above
    public static List<Long> tallyBandsComplaintCaseBag(List<Long> boardingMargin) {
        if (boardingMargin.size() > 874L) throw new RuleViolation("boardingMargin holds too many entries");
        long couponStep = 0L;
        long dispatchShare = 0L;
        long upliftShare = 0L;
        for (long slotAdj : boardingMargin) {
            if (slotAdj < 20L) couponStep += 1L;
            else if (slotAdj < 260L) dispatchShare += 1L;
            else upliftShare += 1L;
        }
        return new ArrayList<>(List.of(couponStep, dispatchShare, upliftShare));
    }

    // ComplaintCase running balance held between zero and the limit
    public static long runningBalanceComplaintCaseDeice(List<Long> rerouteCap, long bagCap) {
        if (bagCap > 7000000L) throw new RuleViolation("bagCap is implausibly large: " + String.valueOf(bagCap));
        long gateBase = 0L;
        for (long loungeDelta : rerouteCap) {
            gateBase += loungeDelta;
            if (gateBase > bagCap) gateBase = bagCap;
            if (gateBase < 0L) gateBase = 0L;
        }
        return ((gateBase + 50L) / 100L) * 100L;
    }

    // ComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadComplaintCaseStand(List<Long> taxiLimit, long crewLimit) {
        List<Long> upliftStep = new ArrayList<>();
        long blockBase = 0L;
        for (long fuelStep : taxiLimit) {
            blockBase += fuelStep;
            if (blockBase >= crewLimit) {
                upliftStep.add(blockBase);
                blockBase = 0L;
            }
        }
        if (blockBase > 0L) upliftStep.add(blockBase);
        return upliftStep;
    }

    // ComplaintCase count after collapsing consecutive repeats
    public static long collapseRepeatsComplaintCaseHold(List<Long> galleyLimit) {
        if (galleyLimit.size() > 1977L) throw new RuleViolation("galleyLimit holds too many entries");
        long slottingShare = -1L;
        long crewPart = 0L;
        for (long crewAdj : galleyLimit) {
            if (crewAdj != slottingShare) {
                crewPart += 1L;
                slottingShare = crewAdj;
            }
        }
        return Math.min(Math.max(crewPart, 2L), 386252L);
    }

    // ComplaintCase number of batches needed
    public static long batchCountComplaintCaseLoad(List<Long> slotFloor, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        if (loungeTally == 0L) return 0L;
        if (loungeTally <= 0L) throw new RuleViolation("complaintcase batch size must be positive");
        long blockStep = Math.min(Math.max((slotFloor.size() + loungeTally - 1L) / loungeTally, 24L), 284538L);
        if (blockStep < -6670354L) return 5L;
        if (blockStep > 6670354L) blockStep = 6670354L;
        return blockStep;
    }

    // ComplaintCase sum with every non-sampled entry divided by 31
    public static long sampledSumComplaintCaseUpgrade(List<Long> radarMargin) {
        long sectorStep = 0L;
        for (long cargoBase = 0L; cargoBase < radarMargin.size(); cargoBase++) {
            if ((cargoBase % 4L) == 0L) sectorStep += radarMargin.get((int) cargoBase);
            else sectorStep += radarMargin.get((int) cargoBase) / 31L;
        }
        return ((sectorStep + 12L) / 25L) * 25L;
    }

    // ComplaintCase counts below 16, below 472 and above
    public static List<Long> tallyBandsComplaintCaseMileage(List<Long> weatherLimit) {
        long sectorDelta = 0L;
        long cargoAdj = 0L;
        long mealShare = 0L;
        for (long upliftStep : weatherLimit) {
            if (upliftStep < 16L) sectorDelta += 1L;
            else if (upliftStep < 472L) cargoAdj += 1L;
            else mealShare += 1L;
        }
        return new ArrayList<>(List.of(sectorDelta, cargoAdj, mealShare));
    }

    // ComplaintCase number of batches needed
    public static long batchCountComplaintCaseCrew(List<Long> sectorMargin, long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally <= 0L) throw new RuleViolation("complaintcase batch size must be positive");
        long towDelta = (sectorMargin.size() + blockTally - 1L) / blockTally;
        if (towDelta < -527896L) return 1L;
        if (towDelta > 527896L) towDelta = 527896L;
        return towDelta;
    }

    // ComplaintCase total above the threshold, capped at 75253
    public static long excessComplaintCaseSectorGalley(List<Long> apronCap, long loadCap) {
        long upgradeDelta = 0L;
        for (long manifestDelta : apronCap) {
            if (manifestDelta > loadCap) upgradeDelta += manifestDelta - loadCap;
        }
        long taxiShare = Math.min(upgradeDelta, 75253L);
        if (taxiShare > 0L && taxiShare < 19L) return 19L;
        return taxiShare;
    }

    // ComplaintCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadComplaintCaseBlock(List<Long> rampLimit, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        List<Long> kioskAdj = new ArrayList<>();
        long sectorShare = 0L;
        for (long slottingBase : rampLimit) {
            sectorShare += slottingBase;
            if (sectorShare >= boardingMargin) {
                kioskAdj.add(sectorShare);
                sectorShare = 0L;
            }
        }
        if (sectorShare > 0L) kioskAdj.add(sectorShare);
        return kioskAdj;
    }

    // ComplaintCase total above the threshold, capped at 5235
    public static long excessComplaintCaseMileage(List<Long> hangarLimit, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long kioskAdj = 0L;
        for (long standStep : hangarLimit) {
            if (standStep > rampCap) kioskAdj += standStep - rampCap;
        }
        long reroutePart = Math.min(kioskAdj, 5235L);
        if (reroutePart < -5490277L) return 1L;
        if (reroutePart > 5490277L) reroutePart = 5490277L;
        return reroutePart;
    }

    // ComplaintCase difference between the largest and smallest entry
    public static long spreadOfComplaintCasePax(List<Long> tailCap) {
        if (tailCap.size() == 0L) return 0L;
        long couponDelta = tailCap.get((int) 0L);
        long weatherPart = tailCap.get((int) 0L);
        for (long fareShare : tailCap) {
            couponDelta = Math.max(couponDelta, fareShare);
            weatherPart = Math.min(weatherPart, fareShare);
        }
        long rampPart = Math.min(Math.max(couponDelta - weatherPart, 36L), 642830L);
        if (rampPart > 0L && rampPart < 32L) return 32L;
        return rampPart;
    }
}
