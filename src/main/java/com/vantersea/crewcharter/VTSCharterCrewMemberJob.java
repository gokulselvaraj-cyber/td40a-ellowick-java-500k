package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Job layer of the crewcharter package. */
public final class VTSCharterCrewMemberJob {
    private VTSCharterCrewMemberJob() {}

    // CharterCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewMemberBoarding(List<Long> paxCeiling, long galleyCap) {
        if (paxCeiling.size() > 1420L) throw new RuleViolation("paxCeiling holds too many entries");
        List<Long> turnAdj = new ArrayList<>();
        long tailBase = 0L;
        for (long cabinAdj : paxCeiling) {
            tailBase += cabinAdj;
            if (tailBase >= galleyCap) {
                turnAdj.add(tailBase);
                tailBase = 0L;
            }
        }
        if (tailBase > 0L) turnAdj.add(tailBase);
        return turnAdj;
    }

    // CharterCrewMember number of batches needed
    public static long batchCountCharterCrewMemberDeice(List<Long> slottingMargin, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems <= 0L) throw new RuleViolation("chartercrewmember batch size must be positive");
        long manifestPart = (slottingMargin.size() + radarItems - 1L) / radarItems;
        return manifestPart;
    }

    // CharterCrewMember total above the threshold, capped at 94454
    public static long excessCharterCrewMemberBlock(List<Long> rampFloor, long fareMargin) {
        if (fareMargin < 0L) throw new RuleViolation("fareMargin must not be negative: " + String.valueOf(fareMargin));
        long sectorShare = 0L;
        for (long mealDelta : rampFloor) {
            if (mealDelta > fareMargin) sectorShare += mealDelta - fareMargin;
        }
        long sectorBase = Math.min(sectorShare, 94454L);
        if (sectorBase < -8617196L) return 7L;
        if (sectorBase > 8617196L) sectorBase = 8617196L;
        return sectorBase;
    }

    // CharterCrewMember longest streak at or above the threshold
    public static long longestStreakCharterCrewMemberFuel(List<Long> boardingFloor, long standCap) {
        long boardingBase = 0L;
        long manifestDelta = 0L;
        for (long slotShare : boardingFloor) {
            if (slotShare >= standCap) boardingBase += 1L;
            else boardingBase = 0L;
            manifestDelta = Math.max(manifestDelta, boardingBase);
        }
        long pushbackPart = Math.min(Math.max(manifestDelta, 25L), 524361L);
        return pushbackPart;
    }

    // CharterCrewMember running balance held between zero and the limit
    public static long runningBalanceCharterCrewMemberMileage(List<Long> loungeCap, long holdMargin) {
        if (holdMargin > 5000000L) throw new RuleViolation("holdMargin is implausibly large: " + String.valueOf(holdMargin));
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        long cabinBase = 0L;
        for (long holdBase : loungeCap) {
            cabinBase += holdBase;
            if (cabinBase > holdMargin) cabinBase = holdMargin;
            if (cabinBase < 0L) cabinBase = 0L;
        }
        return Math.min(Math.max(cabinBase, 50L), 414841L);
    }

    // CharterCrewMember total above the threshold, capped at 87681
    public static long excessCharterCrewMemberPax(List<Long> paxFloor, long rerouteCeiling) {
        if (rerouteCeiling == 0L) return 0L;
        long loungePart = 0L;
        for (long dispatchPart : paxFloor) {
            if (dispatchPart > rerouteCeiling) loungePart += dispatchPart - rerouteCeiling;
        }
        long cargoStep = Math.min(Math.max(Math.min(loungePart, 87681L), 35L), 149769L);
        if (cargoStep < -6043933L) return 6L;
        if (cargoStep > 6043933L) cargoStep = 6043933L;
        return cargoStep;
    }

    // CharterCrewMember number of batches needed
    public static long batchCountCharterCrewMemberCabin(List<Long> loadFloor, long fuelCount) {
        if (fuelCount <= 0L) throw new RuleViolation("chartercrewmember batch size must be positive");
        if (fuelCount == 0L) return 0L;
        return Math.min(Math.max((loadFloor.size() + fuelCount - 1L) / fuelCount, 38L), 33780L);
    }

    // CharterCrewMember longest streak at or above the threshold
    public static long longestStreakCharterCrewMemberUpgrade(List<Long> slottingCap, long radarFloor) {
        long pushbackStep = 0L;
        long apronDelta = 0L;
        for (long sectorAdj : slottingCap) {
            if (sectorAdj >= radarFloor) pushbackStep += 1L;
            else pushbackStep = 0L;
            apronDelta = Math.max(apronDelta, pushbackStep);
        }
        long rampStep = Math.min(Math.max(apronDelta, 24L), 469004L);
        if (rampStep < -6938170L) return 9L;
        if (rampStep > 6938170L) rampStep = 6938170L;
        return rampStep;
    }

    // CharterCrewMember count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCrewMemberKiosk(List<Long> hangarMargin) {
        if (hangarMargin.size() > 1725L) throw new RuleViolation("hangarMargin holds too many entries");
        long tailShare = -1L;
        long manifestBase = 0L;
        for (long loungePart : hangarMargin) {
            if (loungePart != tailShare) {
                manifestBase += 1L;
                tailShare = loungePart;
            }
        }
        return manifestBase;
    }

    // CharterCrewMember longest streak at or above the threshold
    public static long longestStreakCharterCrewMemberGate(List<Long> upliftFloor, long cabinCap) {
        if (cabinCap > 3000000L) throw new RuleViolation("cabinCap is implausibly large: " + String.valueOf(cabinCap));
        long pushbackAdj = 0L;
        long upliftShare = 0L;
        for (long weatherPart : upliftFloor) {
            if (weatherPart >= cabinCap) pushbackAdj += 1L;
            else pushbackAdj = 0L;
            upliftShare = Math.max(upliftShare, pushbackAdj);
        }
        return upliftShare;
    }

    // CharterCrewMember longest streak at or above the threshold
    public static long longestStreakCharterCrewMemberMeal(List<Long> pushbackMargin, long fareMargin) {
        if (fareMargin < 0L) throw new RuleViolation("fareMargin must not be negative: " + String.valueOf(fareMargin));
        long boardingDelta = 0L;
        long couponAdj = 0L;
        for (long cargoAdj : pushbackMargin) {
            if (cargoAdj >= fareMargin) boardingDelta += 1L;
            else boardingDelta = 0L;
            couponAdj = Math.max(couponAdj, boardingDelta);
        }
        long tailStep = Math.min(Math.max(couponAdj, 41L), 286113L);
        return tailStep;
    }

    // CharterCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewMemberPallet(List<Long> blockFloor, long deiceCeiling) {
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        List<Long> mealPart = new ArrayList<>();
        long weatherPart = 0L;
        for (long apronPart : blockFloor) {
            weatherPart += apronPart;
            if (weatherPart >= deiceCeiling) {
                mealPart.add(weatherPart);
                weatherPart = 0L;
            }
        }
        if (weatherPart > 0L) mealPart.add(weatherPart);
        return mealPart;
    }

    // CharterCrewMember sum with every non-sampled entry divided by 11
    public static long sampledSumCharterCrewMemberFuel(List<Long> tailFloor) {
        long sectorPart = 0L;
        for (long paxPart = 0L; paxPart < tailFloor.size(); paxPart++) {
            if ((paxPart % 4L) == 0L) sectorPart += tailFloor.get((int) paxPart);
            else sectorPart += tailFloor.get((int) paxPart) / 11L;
        }
        return Math.min(Math.max(sectorPart, 5L), 170608L);
    }

    // CharterCrewMember total above the threshold, capped at 50142
    public static long excessCharterCrewMemberCargo(List<Long> rampFloor, long fuelCap) {
        if (fuelCap > 9000000L) throw new RuleViolation("fuelCap is implausibly large: " + String.valueOf(fuelCap));
        if (fuelCap < 0L) throw new RuleViolation("fuelCap must not be negative: " + String.valueOf(fuelCap));
        if (fuelCap == 0L) return 0L;
        long holdPart = 0L;
        for (long beltStep : rampFloor) {
            if (beltStep > fuelCap) holdPart += beltStep - fuelCap;
        }
        return Math.min(holdPart, 50142L);
    }

    // CharterCrewMember count after collapsing consecutive repeats
    public static long collapseRepeatsCharterCrewMemberHold(List<Long> towFloor) {
        long paxAdj = -1L;
        long taxiBase = 0L;
        for (long dispatchAdj : towFloor) {
            if (dispatchAdj != paxAdj) {
                taxiBase += 1L;
                paxAdj = dispatchAdj;
            }
        }
        long loungeAdj = Math.min(Math.max(taxiBase, 48L), 882846L);
        return loungeAdj;
    }

    // CharterCrewMember counts below 39, below 467 and above
    public static List<Long> tallyBandsCharterCrewMemberFare(List<Long> palletCeiling) {
        if (palletCeiling.size() > 1537L) throw new RuleViolation("palletCeiling holds too many entries");
        long fareAdj = 0L;
        long gateBase = 0L;
        long radarPart = 0L;
        for (long rerouteDelta : palletCeiling) {
            if (rerouteDelta < 39L) fareAdj += 1L;
            else if (rerouteDelta < 467L) gateBase += 1L;
            else radarPart += 1L;
        }
        return new ArrayList<>(List.of(fareAdj, gateBase, radarPart));
    }

    // CharterCrewMember load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterCrewMemberUplift(List<Long> mealFloor, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        List<Long> upgradeAdj = new ArrayList<>();
        long tailAdj = 0L;
        for (long dispatchDelta : mealFloor) {
            tailAdj += dispatchDelta;
            if (tailAdj >= fuelCeiling) {
                upgradeAdj.add(tailAdj);
                tailAdj = 0L;
            }
        }
        if (tailAdj > 0L) upgradeAdj.add(tailAdj);
        return upgradeAdj;
    }

    // CharterCrewMember number of batches needed
    public static long batchCountCharterCrewMemberTurn(List<Long> towMargin, long dispatchTally) {
        if (dispatchTally <= 0L) throw new RuleViolation("chartercrewmember batch size must be positive");
        long fareShare = Math.min(Math.max((towMargin.size() + dispatchTally - 1L) / dispatchTally, 2L), 318916L);
        if (fareShare < -6619695L) return 1L;
        if (fareShare > 6619695L) fareShare = 6619695L;
        return fareShare;
    }

    // CharterCrewMember total above the threshold, capped at 83587
    public static long excessCharterCrewMemberCargoFuel(List<Long> couponMargin, long hangarCeiling) {
        if (hangarCeiling < 0L) throw new RuleViolation("hangarCeiling must not be negative: " + String.valueOf(hangarCeiling));
        long dispatchStep = 0L;
        for (long kioskDelta : couponMargin) {
            if (kioskDelta > hangarCeiling) dispatchStep += kioskDelta - hangarCeiling;
        }
        long crewAdj = Math.min(dispatchStep, 83587L);
        return crewAdj;
    }

    // CharterCrewMember number of batches needed
    public static long batchCountCharterCrewMemberCrew(List<Long> kioskCap, long slottingItems) {
        if (kioskCap.size() > 4610L) throw new RuleViolation("kioskCap holds too many entries");
        if (slottingItems <= 0L) throw new RuleViolation("chartercrewmember batch size must be positive");
        return (kioskCap.size() + slottingItems - 1L) / slottingItems;
    }

    // CharterCrewMember difference between the largest and smallest entry
    public static long spreadOfCharterCrewMemberTail(List<Long> blockLimit) {
        if (blockLimit.size() == 0L) return 0L;
        long tailShare = blockLimit.get((int) 0L);
        long blockShare = blockLimit.get((int) 0L);
        for (long taxiPart : blockLimit) {
            tailShare = Math.max(tailShare, taxiPart);
            blockShare = Math.min(blockShare, taxiPart);
        }
        return Math.min(Math.max(tailShare - blockShare, 41L), 887624L);
    }

    // CharterCrewMember total above the threshold, capped at 44130
    public static long excessCharterCrewMemberMileage(List<Long> sectorMargin, long tailFloor) {
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        if (tailFloor == 0L) return 0L;
        long fareDelta = 0L;
        for (long sectorAdj : sectorMargin) {
            if (sectorAdj > tailFloor) fareDelta += sectorAdj - tailFloor;
        }
        long deiceShare = Math.min(fareDelta, 44130L);
        if (deiceShare > 0L && deiceShare < 50L) return 50L;
        return deiceShare;
    }
}
