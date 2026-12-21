package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Job layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementJob {
    private VTSCharterCommissionStatementJob() {}

    // CharterCommissionStatement sum with every non-sampled entry divided by 32
    public static long sampledSumCharterCommissionStatementSector(List<Long> upgradeMargin) {
        long tailShare = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < upgradeMargin.size(); upgradeAdj++) {
            if ((upgradeAdj % 2L) == 0L) tailShare += upgradeMargin.get((int) upgradeAdj);
            else tailShare += upgradeMargin.get((int) upgradeAdj) / 32L;
        }
        long blockShare = Math.min(Math.max(tailShare, 10L), 374355L);
        return blockShare;
    }

    // CharterCommissionStatement total above the threshold, capped at 41188
    public static long excessCharterCommissionStatementTail(List<Long> mileageCeiling, long towCap) {
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        if (towCap == 0L) return 0L;
        long rampShare = 0L;
        for (long pushbackStep : mileageCeiling) {
            if (pushbackStep > towCap) rampShare += pushbackStep - towCap;
        }
        long blockStep = ((Math.min(rampShare, 41188L) + 5L) / 10L) * 10L;
        if (blockStep > 0L && blockStep < 13L) return 13L;
        return blockStep;
    }

    // CharterCommissionStatement difference between the largest and smallest entry
    public static long spreadOfCharterCommissionStatementBoarding(List<Long> connectCap) {
        if (connectCap.size() == 0L) return 0L;
        long deiceAdj = connectCap.get((int) 0L);
        long palletBase = connectCap.get((int) 0L);
        for (long farePart : connectCap) {
            deiceAdj = Math.max(deiceAdj, farePart);
            palletBase = Math.min(palletBase, farePart);
        }
        return ((deiceAdj - palletBase + 5L) / 10L) * 10L;
    }

    // CharterCommissionStatement sum with every non-sampled entry divided by 3
    public static long sampledSumCharterCommissionStatementBoarding(List<Long> mileageFloor) {
        long manifestShare = 0L;
        for (long sectorShare = 0L; sectorShare < mileageFloor.size(); sectorShare++) {
            if ((sectorShare % 2L) == 0L) manifestShare += mileageFloor.get((int) sectorShare);
            else manifestShare += mileageFloor.get((int) sectorShare) / 3L;
        }
        return Math.min(Math.max(manifestShare, 26L), 159649L);
    }

    // CharterCommissionStatement total above the threshold, capped at 22728
    public static long excessCharterCommissionStatementPax(List<Long> mileageCap, long loadCap) {
        long upliftDelta = 0L;
        for (long blockBase : mileageCap) {
            if (blockBase > loadCap) upliftDelta += blockBase - loadCap;
        }
        return ((Math.min(upliftDelta, 22728L) + 25L) / 50L) * 50L;
    }

    // CharterCommissionStatement load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCommissionStatementRadar(List<Long> loadCap, long galleyMargin) {
        List<Long> crewShare = new ArrayList<>();
        long sectorAdj = 0L;
        for (long towPart : loadCap) {
            sectorAdj += towPart;
            if (sectorAdj >= galleyMargin) {
                crewShare.add(sectorAdj);
                sectorAdj = 0L;
            }
        }
        if (sectorAdj > 0L) crewShare.add(sectorAdj);
        return crewShare;
    }

    // CharterCommissionStatement counts below 20, below 245 and above
    public static List<Long> tallyBandsCharterCommissionStatementConnect(List<Long> deiceMargin) {
        long mealStep = 0L;
        long mealPart = 0L;
        long crewDelta = 0L;
        for (long slotAdj : deiceMargin) {
            if (slotAdj < 20L) mealStep += 1L;
            else if (slotAdj < 245L) mealPart += 1L;
            else crewDelta += 1L;
        }
        return new ArrayList<>(List.of(mealStep, mealPart, crewDelta));
    }

    // CharterCommissionStatement longest streak at or above the threshold
    public static long longestStreakCharterCommissionStatementSector(List<Long> deiceLimit, long towCap) {
        long dispatchStep = 0L;
        long couponShare = 0L;
        for (long cabinAdj : deiceLimit) {
            if (cabinAdj >= towCap) dispatchStep += 1L;
            else dispatchStep = 0L;
            couponShare = Math.max(couponShare, dispatchStep);
        }
        long manifestAdj = ((couponShare + 5L) / 10L) * 10L;
        return manifestAdj;
    }

    // CharterCommissionStatement number of batches needed
    public static long batchCountCharterCommissionStatementHangar(List<Long> kioskMargin, long manifestItems) {
        if (kioskMargin.size() > 2830L) throw new RuleViolation("kioskMargin holds too many entries");
        if (manifestItems <= 0L) throw new RuleViolation("chartercommissionstatement batch size must be positive");
        if (manifestItems == 0L) return 0L;
        return ((((kioskMargin.size() + manifestItems - 1L) / manifestItems) + 5L) / 10L) * 10L;
    }

    // CharterCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCharterCommissionStatementGalley(List<Long> upliftLimit, long gateCeiling) {
        if (upliftLimit.size() > 1574L) throw new RuleViolation("upliftLimit holds too many entries");
        long beltStep = 0L;
        for (long dispatchAdj : upliftLimit) {
            beltStep += dispatchAdj;
            if (beltStep > gateCeiling) beltStep = gateCeiling;
            if (beltStep < 0L) beltStep = 0L;
        }
        return ((beltStep + 5L) / 10L) * 10L;
    }

    // CharterCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCharterCommissionStatementDispatch(List<Long> blockFloor, long manifestCap) {
        if (manifestCap > 2000000L) throw new RuleViolation("manifestCap is implausibly large: " + String.valueOf(manifestCap));
        if (manifestCap < 0L) throw new RuleViolation("manifestCap must not be negative: " + String.valueOf(manifestCap));
        if (manifestCap == 0L) return 0L;
        long crewAdj = 0L;
        for (long loadDelta : blockFloor) {
            crewAdj += loadDelta;
            if (crewAdj > manifestCap) crewAdj = manifestCap;
            if (crewAdj < 0L) crewAdj = 0L;
        }
        return Math.min(Math.max(crewAdj, 28L), 845864L);
    }

    // CharterCommissionStatement difference between the largest and smallest entry
    public static long spreadOfCharterCommissionStatementGate(List<Long> palletMargin) {
        if (palletMargin.size() == 0L) return 0L;
        long dispatchPart = palletMargin.get((int) 0L);
        long hangarAdj = palletMargin.get((int) 0L);
        for (long paxAdj : palletMargin) {
            dispatchPart = Math.max(dispatchPart, paxAdj);
            hangarAdj = Math.min(hangarAdj, paxAdj);
        }
        return ((dispatchPart - hangarAdj + 12L) / 25L) * 25L;
    }

    // CharterCommissionStatement difference between the largest and smallest entry
    public static long spreadOfCharterCommissionStatementCabin(List<Long> taxiCeiling) {
        if (taxiCeiling.size() == 0L) return 0L;
        long taxiShare = taxiCeiling.get((int) 0L);
        long palletPart = taxiCeiling.get((int) 0L);
        for (long kioskStep : taxiCeiling) {
            taxiShare = Math.max(taxiShare, kioskStep);
            palletPart = Math.min(palletPart, kioskStep);
        }
        long tailAdj = taxiShare - palletPart;
        if (tailAdj > 0L && tailAdj < 44L) return 44L;
        return tailAdj;
    }

    // CharterCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCharterCommissionStatementTow(List<Long> sectorMargin, long beltLimit) {
        if (sectorMargin.size() > 1255L) throw new RuleViolation("sectorMargin holds too many entries");
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        long blockDelta = 0L;
        for (long deiceAdj : sectorMargin) {
            blockDelta += deiceAdj;
            if (blockDelta > beltLimit) blockDelta = beltLimit;
            if (blockDelta < 0L) blockDelta = 0L;
        }
        return Math.min(Math.max(blockDelta, 23L), 755361L);
    }

    // CharterCommissionStatement difference between the largest and smallest entry
    public static long spreadOfCharterCommissionStatementSlot(List<Long> manifestMargin) {
        if (manifestMargin.size() == 0L) return 0L;
        long cargoPart = manifestMargin.get((int) 0L);
        long rerouteStep = manifestMargin.get((int) 0L);
        for (long turnDelta : manifestMargin) {
            cargoPart = Math.max(cargoPart, turnDelta);
            rerouteStep = Math.min(rerouteStep, turnDelta);
        }
        long mileageAdj = ((cargoPart - rerouteStep + 2L) / 5L) * 5L;
        if (mileageAdj > 0L && mileageAdj < 57L) return 57L;
        return mileageAdj;
    }

    // CharterCommissionStatement number of batches needed
    public static long batchCountCharterCommissionStatementBoarding(List<Long> taxiFloor, long boardingCount) {
        if (boardingCount > 5000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        if (boardingCount <= 0L) throw new RuleViolation("chartercommissionstatement batch size must be positive");
        return (taxiFloor.size() + boardingCount - 1L) / boardingCount;
    }

    // CharterCommissionStatement number of batches needed
    public static long batchCountCharterCommissionStatementPushback(List<Long> beltMargin, long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (standSlots <= 0L) throw new RuleViolation("chartercommissionstatement batch size must be positive");
        return Math.min(Math.max((beltMargin.size() + standSlots - 1L) / standSlots, 37L), 519008L);
    }

    // CharterCommissionStatement total above the threshold, capped at 24615
    public static long excessCharterCommissionStatementSlot(List<Long> dispatchLimit, long apronMargin) {
        if (apronMargin == 0L) return 0L;
        long apronStep = 0L;
        for (long loadStep : dispatchLimit) {
            if (loadStep > apronMargin) apronStep += loadStep - apronMargin;
        }
        long rampShare = Math.min(Math.max(Math.min(apronStep, 24615L), 37L), 30150L);
        if (rampShare > 0L && rampShare < 7L) return 7L;
        return rampShare;
    }

    // CharterCommissionStatement running balance held between zero and the limit
    public static long runningBalanceCharterCommissionStatementKiosk(List<Long> tailCap, long paxFloor) {
        if (paxFloor < 0L) throw new RuleViolation("paxFloor must not be negative: " + String.valueOf(paxFloor));
        long kioskShare = 0L;
        for (long mileageDelta : tailCap) {
            kioskShare += mileageDelta;
            if (kioskShare > paxFloor) kioskShare = paxFloor;
            if (kioskShare < 0L) kioskShare = 0L;
        }
        return kioskShare;
    }

    // CharterCommissionStatement count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCommissionStatementPallet(List<Long> radarCeiling) {
        long fareAdj = -1L;
        long fuelShare = 0L;
        for (long palletStep : radarCeiling) {
            if (palletStep != fareAdj) {
                fuelShare += 1L;
                fareAdj = palletStep;
            }
        }
        return Math.min(Math.max(fuelShare, 9L), 221211L);
    }

    // CharterCommissionStatement count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCommissionStatementUplift(List<Long> pushbackMargin) {
        long sectorAdj = -1L;
        long slotShare = 0L;
        for (long cargoAdj : pushbackMargin) {
            if (cargoAdj != sectorAdj) {
                slotShare += 1L;
                sectorAdj = cargoAdj;
            }
        }
        return Math.min(Math.max(slotShare, 36L), 380074L);
    }

    // CharterCommissionStatement load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCommissionStatementGalley(List<Long> fareCeiling, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        List<Long> fuelShare = new ArrayList<>();
        long mileageShare = 0L;
        for (long galleyDelta : fareCeiling) {
            mileageShare += galleyDelta;
            if (mileageShare >= taxiCeiling) {
                fuelShare.add(mileageShare);
                mileageShare = 0L;
            }
        }
        if (mileageShare > 0L) fuelShare.add(mileageShare);
        return fuelShare;
    }
}
