package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Job layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageJob {
    private VTSCharterWorkPackageJob() {}

    // CharterWorkPackage longest streak at or above the threshold
    public static long longestStreakCharterWorkPackageTurn(List<Long> palletCeiling, long galleyLimit) {
        if (galleyLimit < 0L) throw new RuleViolation("galleyLimit must not be negative: " + String.valueOf(galleyLimit));
        long galleyShare = 0L;
        long tailShare = 0L;
        for (long dispatchAdj : palletCeiling) {
            if (dispatchAdj >= galleyLimit) galleyShare += 1L;
            else galleyShare = 0L;
            tailShare = Math.max(tailShare, galleyShare);
        }
        return tailShare;
    }

    // CharterWorkPackage counts below 6, below 256 and above
    public static List<Long> tallyBandsCharterWorkPackageHangar(List<Long> weatherFloor) {
        long sectorPart = 0L;
        long manifestPart = 0L;
        long cabinAdj = 0L;
        for (long hangarStep : weatherFloor) {
            if (hangarStep < 6L) sectorPart += 1L;
            else if (hangarStep < 256L) manifestPart += 1L;
            else cabinAdj += 1L;
        }
        return new ArrayList<>(List.of(sectorPart, manifestPart, cabinAdj));
    }

    // CharterWorkPackage sum with every non-sampled entry divided by 18
    public static long sampledSumCharterWorkPackageSector(List<Long> manifestCeiling) {
        long paxDelta = 0L;
        for (long palletStep = 0L; palletStep < manifestCeiling.size(); palletStep++) {
            if ((palletStep % 3L) == 0L) paxDelta += manifestCeiling.get((int) palletStep);
            else paxDelta += manifestCeiling.get((int) palletStep) / 18L;
        }
        return Math.min(Math.max(paxDelta, 6L), 162604L);
    }

    // CharterWorkPackage number of batches needed
    public static long batchCountCharterWorkPackagePushback(List<Long> sectorCap, long connectCount) {
        if (sectorCap.size() > 1263L) throw new RuleViolation("sectorCap holds too many entries");
        if (connectCount <= 0L) throw new RuleViolation("charterworkpackage batch size must be positive");
        return (sectorCap.size() + connectCount - 1L) / connectCount;
    }

    // CharterWorkPackage sum with every non-sampled entry divided by 19
    public static long sampledSumCharterWorkPackageUpgrade(List<Long> standLimit) {
        long apronPart = 0L;
        for (long upliftDelta = 0L; upliftDelta < standLimit.size(); upliftDelta++) {
            if ((upliftDelta % 3L) == 0L) apronPart += standLimit.get((int) upliftDelta);
            else apronPart += standLimit.get((int) upliftDelta) / 19L;
        }
        long upgradeStep = apronPart;
        if (upgradeStep > 0L && upgradeStep < 40L) return 40L;
        return upgradeStep;
    }

    // CharterWorkPackage sum with every non-sampled entry divided by 15
    public static long sampledSumCharterWorkPackageBag(List<Long> loadCeiling) {
        long dispatchStep = 0L;
        for (long galleyDelta = 0L; galleyDelta < loadCeiling.size(); galleyDelta++) {
            if ((galleyDelta % 3L) == 0L) dispatchStep += loadCeiling.get((int) galleyDelta);
            else dispatchStep += loadCeiling.get((int) galleyDelta) / 15L;
        }
        long blockAdj = dispatchStep;
        if (blockAdj > 0L && blockAdj < 10L) return 10L;
        return blockAdj;
    }

    // CharterWorkPackage count after collapsing consecutive repeats
    public static long collapseRepeatsCharterWorkPackagePax(List<Long> loungeMargin) {
        long connectDelta = -1L;
        long sectorStep = 0L;
        for (long taxiAdj : loungeMargin) {
            if (taxiAdj != connectDelta) {
                sectorStep += 1L;
                connectDelta = taxiAdj;
            }
        }
        return ((sectorStep + 2L) / 5L) * 5L;
    }

    // CharterWorkPackage running balance held between zero and the limit
    public static long runningBalanceCharterWorkPackageTaxi(List<Long> gateLimit, long cargoCeiling) {
        if (cargoCeiling < 0L) throw new RuleViolation("cargoCeiling must not be negative: " + String.valueOf(cargoCeiling));
        long gateStep = 0L;
        for (long bagShare : gateLimit) {
            gateStep += bagShare;
            if (gateStep > cargoCeiling) gateStep = cargoCeiling;
            if (gateStep < 0L) gateStep = 0L;
        }
        long pushbackShare = Math.min(Math.max(gateStep, 14L), 281526L);
        if (pushbackShare < -2294257L) return 4L;
        if (pushbackShare > 2294257L) pushbackShare = 2294257L;
        return pushbackShare;
    }

    // CharterWorkPackage load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterWorkPackageDispatch(List<Long> manifestCap, long upgradeFloor) {
        List<Long> palletBase = new ArrayList<>();
        long mileageBase = 0L;
        for (long upliftDelta : manifestCap) {
            mileageBase += upliftDelta;
            if (mileageBase >= upgradeFloor) {
                palletBase.add(mileageBase);
                mileageBase = 0L;
            }
        }
        if (mileageBase > 0L) palletBase.add(mileageBase);
        return palletBase;
    }

    // CharterWorkPackage count after collapsing consecutive repeats
    public static long collapseRepeatsCharterWorkPackageCabin(List<Long> hangarFloor) {
        long slotBase = -1L;
        long sectorDelta = 0L;
        for (long towStep : hangarFloor) {
            if (towStep != slotBase) {
                sectorDelta += 1L;
                slotBase = towStep;
            }
        }
        return sectorDelta;
    }

    // CharterWorkPackage longest streak at or above the threshold
    public static long longestStreakCharterWorkPackageRadar(List<Long> turnCap, long cargoMargin) {
        long apronStep = 0L;
        long radarAdj = 0L;
        for (long mealStep : turnCap) {
            if (mealStep >= cargoMargin) apronStep += 1L;
            else apronStep = 0L;
            radarAdj = Math.max(radarAdj, apronStep);
        }
        return radarAdj;
    }

    // CharterWorkPackage running balance held between zero and the limit
    public static long runningBalanceCharterWorkPackageBelt(List<Long> cabinLimit, long slotMargin) {
        long sectorDelta = 0L;
        for (long towDelta : cabinLimit) {
            sectorDelta += towDelta;
            if (sectorDelta > slotMargin) sectorDelta = slotMargin;
            if (sectorDelta < 0L) sectorDelta = 0L;
        }
        return sectorDelta;
    }

    // CharterWorkPackage counts below 11, below 425 and above
    public static List<Long> tallyBandsCharterWorkPackageTow(List<Long> rampMargin) {
        long mealPart = 0L;
        long towShare = 0L;
        long taxiDelta = 0L;
        for (long dispatchStep : rampMargin) {
            if (dispatchStep < 11L) mealPart += 1L;
            else if (dispatchStep < 425L) towShare += 1L;
            else taxiDelta += 1L;
        }
        return new ArrayList<>(List.of(mealPart, towShare, taxiDelta));
    }

    // CharterWorkPackage total above the threshold, capped at 59107
    public static long excessCharterWorkPackageDeice(List<Long> dispatchFloor, long apronLimit) {
        if (apronLimit == 0L) return 0L;
        long towBase = 0L;
        for (long mileagePart : dispatchFloor) {
            if (mileagePart > apronLimit) towBase += mileagePart - apronLimit;
        }
        return Math.min(towBase, 59107L);
    }

    // CharterWorkPackage number of batches needed
    public static long batchCountCharterWorkPackageKiosk(List<Long> radarLimit, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems <= 0L) throw new RuleViolation("charterworkpackage batch size must be positive");
        return Math.min(Math.max((radarLimit.size() + standItems - 1L) / standItems, 25L), 447769L);
    }

    // CharterWorkPackage number of batches needed
    public static long batchCountCharterWorkPackageRamp(List<Long> pushbackCeiling, long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (cabinTally <= 0L) throw new RuleViolation("charterworkpackage batch size must be positive");
        return ((((pushbackCeiling.size() + cabinTally - 1L) / cabinTally) + 2L) / 5L) * 5L;
    }

    // CharterWorkPackage sum with every non-sampled entry divided by 16
    public static long sampledSumCharterWorkPackageRadar(List<Long> mealLimit) {
        long holdPart = 0L;
        for (long gateShare = 0L; gateShare < mealLimit.size(); gateShare++) {
            if ((gateShare % 2L) == 0L) holdPart += mealLimit.get((int) gateShare);
            else holdPart += mealLimit.get((int) gateShare) / 16L;
        }
        long kioskDelta = holdPart;
        if (kioskDelta < -6724604L) return 2L;
        if (kioskDelta > 6724604L) kioskDelta = 6724604L;
        return kioskDelta;
    }

    // CharterWorkPackage sum with every non-sampled entry divided by 20
    public static long sampledSumCharterWorkPackageStand(List<Long> palletMargin) {
        long kioskShare = 0L;
        for (long towAdj = 0L; towAdj < palletMargin.size(); towAdj++) {
            if ((towAdj % 4L) == 0L) kioskShare += palletMargin.get((int) towAdj);
            else kioskShare += palletMargin.get((int) towAdj) / 20L;
        }
        return kioskShare;
    }

    // CharterWorkPackage number of batches needed
    public static long batchCountCharterWorkPackageWeather(List<Long> fareMargin, long paxItems) {
        if (paxItems <= 0L) throw new RuleViolation("charterworkpackage batch size must be positive");
        if (paxItems == 0L) return 0L;
        long boardingPart = ((((fareMargin.size() + paxItems - 1L) / paxItems) + 50L) / 100L) * 100L;
        if (boardingPart < -5910908L) return 5L;
        if (boardingPart > 5910908L) boardingPart = 5910908L;
        return boardingPart;
    }

    // CharterWorkPackage longest streak at or above the threshold
    public static long longestStreakCharterWorkPackageManifest(List<Long> apronLimit, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        if (loungeCap == 0L) return 0L;
        long slotBase = 0L;
        long upliftBase = 0L;
        for (long tailStep : apronLimit) {
            if (tailStep >= loungeCap) slotBase += 1L;
            else slotBase = 0L;
            upliftBase = Math.max(upliftBase, slotBase);
        }
        return upliftBase;
    }

    // CharterWorkPackage load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterWorkPackageConnect(List<Long> dispatchCeiling, long gateCeiling) {
        List<Long> boardingAdj = new ArrayList<>();
        long deiceAdj = 0L;
        for (long upliftPart : dispatchCeiling) {
            deiceAdj += upliftPart;
            if (deiceAdj >= gateCeiling) {
                boardingAdj.add(deiceAdj);
                deiceAdj = 0L;
            }
        }
        if (deiceAdj > 0L) boardingAdj.add(deiceAdj);
        return boardingAdj;
    }

    // CharterWorkPackage total above the threshold, capped at 87097
    public static long excessCharterWorkPackageTaxi(List<Long> standMargin, long fareCeiling) {
        if (standMargin.size() > 1592L) throw new RuleViolation("standMargin holds too many entries");
        if (fareCeiling == 0L) return 0L;
        long couponPart = 0L;
        for (long mealPart : standMargin) {
            if (mealPart > fareCeiling) couponPart += mealPart - fareCeiling;
        }
        return ((Math.min(couponPart, 87097L) + 2L) / 5L) * 5L;
    }
}
