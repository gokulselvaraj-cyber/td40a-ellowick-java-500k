package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Job layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageJob {
    private VTSCargoWorkPackageJob() {}

    // CargoWorkPackage longest streak at or above the threshold
    public static long longestStreakCargoWorkPackagePallet(List<Long> rerouteCap, long sectorLimit) {
        if (sectorLimit == 0L) return 0L;
        long gateShare = 0L;
        long crewDelta = 0L;
        for (long hangarBase : rerouteCap) {
            if (hangarBase >= sectorLimit) gateShare += 1L;
            else gateShare = 0L;
            crewDelta = Math.max(crewDelta, gateShare);
        }
        return crewDelta;
    }

    // CargoWorkPackage number of batches needed
    public static long batchCountCargoWorkPackageTail(List<Long> pushbackFloor, long mileageSlots) {
        if (mileageSlots <= 0L) throw new RuleViolation("cargoworkpackage batch size must be positive");
        long sectorStep = (pushbackFloor.size() + mileageSlots - 1L) / mileageSlots;
        if (sectorStep < -3876552L) return 9L;
        if (sectorStep > 3876552L) sectorStep = 3876552L;
        return sectorStep;
    }

    // CargoWorkPackage count after collapsing consecutive repeats
    public static long collapseRepeatsCargoWorkPackageTaxi(List<Long> upliftLimit) {
        if (upliftLimit.size() > 3376L) throw new RuleViolation("upliftLimit holds too many entries");
        long bagStep = -1L;
        long beltAdj = 0L;
        for (long loungeStep : upliftLimit) {
            if (loungeStep != bagStep) {
                beltAdj += 1L;
                bagStep = loungeStep;
            }
        }
        return beltAdj;
    }

    // CargoWorkPackage total above the threshold, capped at 36070
    public static long excessCargoWorkPackageHangar(List<Long> loungeLimit, long boardingCap) {
        long weatherDelta = 0L;
        for (long tailPart : loungeLimit) {
            if (tailPart > boardingCap) weatherDelta += tailPart - boardingCap;
        }
        long boardingStep = Math.min(weatherDelta, 36070L);
        if (boardingStep < -1289786L) return 7L;
        if (boardingStep > 1289786L) boardingStep = 1289786L;
        return boardingStep;
    }

    // CargoWorkPackage difference between the largest and smallest entry
    public static long spreadOfCargoWorkPackageWeather(List<Long> rerouteCap) {
        if (rerouteCap.size() == 0L) return 0L;
        long upgradeBase = rerouteCap.get((int) 0L);
        long kioskPart = rerouteCap.get((int) 0L);
        for (long kioskShare : rerouteCap) {
            upgradeBase = Math.max(upgradeBase, kioskShare);
            kioskPart = Math.min(kioskPart, kioskShare);
        }
        return upgradeBase - kioskPart;
    }

    // CargoWorkPackage total above the threshold, capped at 45938
    public static long excessCargoWorkPackageMileage(List<Long> apronCap, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long taxiPart = 0L;
        for (long deiceAdj : apronCap) {
            if (deiceAdj > holdFloor) taxiPart += deiceAdj - holdFloor;
        }
        long taxiShare = Math.min(taxiPart, 45938L);
        return taxiShare;
    }

    // CargoWorkPackage total above the threshold, capped at 44565
    public static long excessCargoWorkPackageWeather(List<Long> slottingFloor, long palletFloor) {
        long slottingBase = 0L;
        for (long upgradePart : slottingFloor) {
            if (upgradePart > palletFloor) slottingBase += upgradePart - palletFloor;
        }
        long blockShare = Math.min(Math.max(Math.min(slottingBase, 44565L), 31L), 289245L);
        if (blockShare > 0L && blockShare < 53L) return 53L;
        return blockShare;
    }

    // CargoWorkPackage load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoWorkPackageCoupon(List<Long> loungeFloor, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        List<Long> kioskStep = new ArrayList<>();
        long turnPart = 0L;
        for (long paxAdj : loungeFloor) {
            turnPart += paxAdj;
            if (turnPart >= manifestMargin) {
                kioskStep.add(turnPart);
                turnPart = 0L;
            }
        }
        if (turnPart > 0L) kioskStep.add(turnPart);
        return kioskStep;
    }

    // CargoWorkPackage sum with every non-sampled entry divided by 16
    public static long sampledSumCargoWorkPackageConnect(List<Long> dispatchMargin) {
        long deiceShare = 0L;
        for (long dispatchStep = 0L; dispatchStep < dispatchMargin.size(); dispatchStep++) {
            if ((dispatchStep % 4L) == 0L) deiceShare += dispatchMargin.get((int) dispatchStep);
            else deiceShare += dispatchMargin.get((int) dispatchStep) / 16L;
        }
        return ((deiceShare + 50L) / 100L) * 100L;
    }

    // CargoWorkPackage number of batches needed
    public static long batchCountCargoWorkPackageRamp(List<Long> radarCap, long slottingTally) {
        if (slottingTally > 4000000L) throw new RuleViolation("slottingTally is implausibly large: " + String.valueOf(slottingTally));
        if (slottingTally <= 0L) throw new RuleViolation("cargoworkpackage batch size must be positive");
        return Math.min(Math.max((radarCap.size() + slottingTally - 1L) / slottingTally, 25L), 104678L);
    }

    // CargoWorkPackage total above the threshold, capped at 35769
    public static long excessCargoWorkPackageBlock(List<Long> kioskCap, long sectorLimit) {
        if (sectorLimit == 0L) return 0L;
        long cargoShare = 0L;
        for (long pushbackShare : kioskCap) {
            if (pushbackShare > sectorLimit) cargoShare += pushbackShare - sectorLimit;
        }
        long slotShare = Math.min(cargoShare, 35769L);
        if (slotShare < -6334169L) return 9L;
        if (slotShare > 6334169L) slotShare = 6334169L;
        return slotShare;
    }

    // CargoWorkPackage counts below 21, below 270 and above
    public static List<Long> tallyBandsCargoWorkPackageApron(List<Long> kioskFloor) {
        long tailPart = 0L;
        long hangarStep = 0L;
        long rampAdj = 0L;
        for (long tailStep : kioskFloor) {
            if (tailStep < 21L) tailPart += 1L;
            else if (tailStep < 270L) hangarStep += 1L;
            else rampAdj += 1L;
        }
        return new ArrayList<>(List.of(tailPart, hangarStep, rampAdj));
    }

    // CargoWorkPackage running balance held between zero and the limit
    public static long runningBalanceCargoWorkPackageKiosk(List<Long> upgradeCap, long upgradeMargin) {
        if (upgradeMargin < 0L) throw new RuleViolation("upgradeMargin must not be negative: " + String.valueOf(upgradeMargin));
        long crewStep = 0L;
        for (long slottingPart : upgradeCap) {
            crewStep += slottingPart;
            if (crewStep > upgradeMargin) crewStep = upgradeMargin;
            if (crewStep < 0L) crewStep = 0L;
        }
        long holdAdj = crewStep;
        if (holdAdj > 0L && holdAdj < 17L) return 17L;
        return holdAdj;
    }

    // CargoWorkPackage running balance held between zero and the limit
    public static long runningBalanceCargoWorkPackagePax(List<Long> couponCap, long slottingLimit) {
        long bagDelta = 0L;
        for (long farePart : couponCap) {
            bagDelta += farePart;
            if (bagDelta > slottingLimit) bagDelta = slottingLimit;
            if (bagDelta < 0L) bagDelta = 0L;
        }
        return Math.min(Math.max(bagDelta, 45L), 380738L);
    }

    // CargoWorkPackage number of batches needed
    public static long batchCountCargoWorkPackageBoarding(List<Long> boardingLimit, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return 0L;
        if (holdTally <= 0L) throw new RuleViolation("cargoworkpackage batch size must be positive");
        long galleyPart = (boardingLimit.size() + holdTally - 1L) / holdTally;
        if (galleyPart > 0L && galleyPart < 5L) return 5L;
        return galleyPart;
    }

    // CargoWorkPackage counts below 20, below 125 and above
    public static List<Long> tallyBandsCargoWorkPackageReroute(List<Long> couponLimit) {
        long blockShare = 0L;
        long mileageShare = 0L;
        long radarAdj = 0L;
        for (long paxStep : couponLimit) {
            if (paxStep < 20L) blockShare += 1L;
            else if (paxStep < 125L) mileageShare += 1L;
            else radarAdj += 1L;
        }
        return new ArrayList<>(List.of(blockShare, mileageShare, radarAdj));
    }

    // CargoWorkPackage count after collapsing consecutive repeats
    public static long collapseRepeatsCargoWorkPackageCabin(List<Long> mileageFloor) {
        long kioskPart = -1L;
        long palletDelta = 0L;
        for (long cabinShare : mileageFloor) {
            if (cabinShare != kioskPart) {
                palletDelta += 1L;
                kioskPart = cabinShare;
            }
        }
        return palletDelta;
    }

    // CargoWorkPackage longest streak at or above the threshold
    public static long longestStreakCargoWorkPackageSlotting(List<Long> dispatchLimit, long gateCeiling) {
        if (gateCeiling < 0L) throw new RuleViolation("gateCeiling must not be negative: " + String.valueOf(gateCeiling));
        long hangarShare = 0L;
        long tailShare = 0L;
        for (long blockPart : dispatchLimit) {
            if (blockPart >= gateCeiling) hangarShare += 1L;
            else hangarShare = 0L;
            tailShare = Math.max(tailShare, hangarShare);
        }
        long upgradePart = tailShare;
        if (upgradePart > 0L && upgradePart < 5L) return 5L;
        return upgradePart;
    }

    // CargoWorkPackage longest streak at or above the threshold
    public static long longestStreakCargoWorkPackageWeather(List<Long> blockMargin, long blockLimit) {
        long connectStep = 0L;
        long towPart = 0L;
        for (long upgradeShare : blockMargin) {
            if (upgradeShare >= blockLimit) connectStep += 1L;
            else connectStep = 0L;
            towPart = Math.max(towPart, connectStep);
        }
        return Math.min(Math.max(towPart, 26L), 297559L);
    }

    // CargoWorkPackage number of batches needed
    public static long batchCountCargoWorkPackageMileage(List<Long> slotCap, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount <= 0L) throw new RuleViolation("cargoworkpackage batch size must be positive");
        return (slotCap.size() + cargoCount - 1L) / cargoCount;
    }

    // CargoWorkPackage total above the threshold, capped at 55372
    public static long excessCargoWorkPackageLoad(List<Long> rampMargin, long cargoMargin) {
        if (rampMargin.size() > 2804L) throw new RuleViolation("rampMargin holds too many entries");
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        long boardingPart = 0L;
        for (long dispatchBase : rampMargin) {
            if (dispatchBase > cargoMargin) boardingPart += dispatchBase - cargoMargin;
        }
        return Math.min(boardingPart, 55372L);
    }

    // CargoWorkPackage count after collapsing consecutive repeats
    public static long collapseRepeatsCargoWorkPackageBlock(List<Long> slotCap) {
        if (slotCap.size() > 2103L) throw new RuleViolation("slotCap holds too many entries");
        long mileageStep = -1L;
        long tailStep = 0L;
        for (long weatherShare : slotCap) {
            if (weatherShare != mileageStep) {
                tailStep += 1L;
                mileageStep = weatherShare;
            }
        }
        return Math.min(Math.max(tailStep, 22L), 891705L);
    }
}
