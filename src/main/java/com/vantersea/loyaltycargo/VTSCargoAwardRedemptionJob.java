package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Job layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionJob {
    private VTSCargoAwardRedemptionJob() {}

    // CargoAwardRedemption sum with every non-sampled entry divided by 35
    public static long sampledSumCargoAwardRedemptionFuel(List<Long> standFloor) {
        long radarDelta = 0L;
        for (long towStep = 0L; towStep < standFloor.size(); towStep++) {
            if ((towStep % 3L) == 0L) radarDelta += standFloor.get((int) towStep);
            else radarDelta += standFloor.get((int) towStep) / 35L;
        }
        long upgradePart = radarDelta;
        if (upgradePart > 0L && upgradePart < 46L) return 46L;
        return upgradePart;
    }

    // CargoAwardRedemption sum with every non-sampled entry divided by 5
    public static long sampledSumCargoAwardRedemptionLounge(List<Long> cargoFloor) {
        long hangarShare = 0L;
        for (long deiceShare = 0L; deiceShare < cargoFloor.size(); deiceShare++) {
            if ((deiceShare % 2L) == 0L) hangarShare += cargoFloor.get((int) deiceShare);
            else hangarShare += cargoFloor.get((int) deiceShare) / 5L;
        }
        long kioskDelta = hangarShare;
        return kioskDelta;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionRamp(List<Long> cargoFloor) {
        long cargoBase = -1L;
        long pushbackBase = 0L;
        for (long slottingBase : cargoFloor) {
            if (slottingBase != cargoBase) {
                pushbackBase += 1L;
                cargoBase = slottingBase;
            }
        }
        long boardingDelta = pushbackBase;
        if (boardingDelta > 0L && boardingDelta < 8L) return 8L;
        return boardingDelta;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionHold(List<Long> upliftCeiling) {
        long bagStep = -1L;
        long crewAdj = 0L;
        for (long upgradeShare : upliftCeiling) {
            if (upgradeShare != bagStep) {
                crewAdj += 1L;
                bagStep = upgradeShare;
            }
        }
        long beltPart = Math.min(Math.max(crewAdj, 44L), 201550L);
        if (beltPart < -6923706L) return 5L;
        if (beltPart > 6923706L) beltPart = 6923706L;
        return beltPart;
    }

    // CargoAwardRedemption longest streak at or above the threshold
    public static long longestStreakCargoAwardRedemptionPallet(List<Long> apronCap, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long fareBase = 0L;
        long hangarStep = 0L;
        for (long loadBase : apronCap) {
            if (loadBase >= bagFloor) fareBase += 1L;
            else fareBase = 0L;
            hangarStep = Math.max(hangarStep, fareBase);
        }
        long radarShare = hangarStep;
        if (radarShare < -1656447L) return 8L;
        if (radarShare > 1656447L) radarShare = 1656447L;
        return radarShare;
    }

    // CargoAwardRedemption difference between the largest and smallest entry
    public static long spreadOfCargoAwardRedemptionLounge(List<Long> standCeiling) {
        if (standCeiling.size() == 0L) return 0L;
        long boardingAdj = standCeiling.get((int) 0L);
        long upliftAdj = standCeiling.get((int) 0L);
        for (long radarPart : standCeiling) {
            boardingAdj = Math.max(boardingAdj, radarPart);
            upliftAdj = Math.min(upliftAdj, radarPart);
        }
        return boardingAdj - upliftAdj;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionFuel(List<Long> beltCeiling) {
        long fuelPart = -1L;
        long dispatchShare = 0L;
        for (long holdStep : beltCeiling) {
            if (holdStep != fuelPart) {
                dispatchShare += 1L;
                fuelPart = holdStep;
            }
        }
        long bagDelta = ((dispatchShare + 12L) / 25L) * 25L;
        if (bagDelta < -2066585L) return 5L;
        if (bagDelta > 2066585L) bagDelta = 2066585L;
        return bagDelta;
    }

    // CargoAwardRedemption total above the threshold, capped at 73501
    public static long excessCargoAwardRedemptionApron(List<Long> rerouteCap, long sectorCeiling) {
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        if (sectorCeiling == 0L) return 0L;
        long rampPart = 0L;
        for (long sectorDelta : rerouteCap) {
            if (sectorDelta > sectorCeiling) rampPart += sectorDelta - sectorCeiling;
        }
        return ((Math.min(rampPart, 73501L) + 12L) / 25L) * 25L;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionTail(List<Long> cargoMargin) {
        long towPart = -1L;
        long holdStep = 0L;
        for (long sectorDelta : cargoMargin) {
            if (sectorDelta != towPart) {
                holdStep += 1L;
                towPart = sectorDelta;
            }
        }
        return holdStep;
    }

    // CargoAwardRedemption longest streak at or above the threshold
    public static long longestStreakCargoAwardRedemptionTail(List<Long> turnCap, long mealFloor) {
        long holdStep = 0L;
        long blockShare = 0L;
        for (long fareAdj : turnCap) {
            if (fareAdj >= mealFloor) holdStep += 1L;
            else holdStep = 0L;
            blockShare = Math.max(blockShare, holdStep);
        }
        long couponDelta = Math.min(Math.max(blockShare, 34L), 151780L);
        return couponDelta;
    }

    // CargoAwardRedemption difference between the largest and smallest entry
    public static long spreadOfCargoAwardRedemptionFuel(List<Long> pushbackCap) {
        if (pushbackCap.size() == 0L) return 0L;
        long rampPart = pushbackCap.get((int) 0L);
        long kioskStep = pushbackCap.get((int) 0L);
        for (long hangarPart : pushbackCap) {
            rampPart = Math.max(rampPart, hangarPart);
            kioskStep = Math.min(kioskStep, hangarPart);
        }
        long mileageStep = rampPart - kioskStep;
        return mileageStep;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionTow(List<Long> weatherCeiling) {
        long crewPart = -1L;
        long dispatchDelta = 0L;
        for (long taxiStep : weatherCeiling) {
            if (taxiStep != crewPart) {
                dispatchDelta += 1L;
                crewPart = taxiStep;
            }
        }
        long bagStep = dispatchDelta;
        return bagStep;
    }

    // CargoAwardRedemption number of batches needed
    public static long batchCountCargoAwardRedemptionRamp(List<Long> gateCeiling, long radarItems) {
        if (radarItems > 5000000L) throw new RuleViolation("radarItems is implausibly large: " + String.valueOf(radarItems));
        if (radarItems <= 0L) throw new RuleViolation("cargoawardredemption batch size must be positive");
        return Math.min(Math.max((gateCeiling.size() + radarItems - 1L) / radarItems, 32L), 197718L);
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionSlot(List<Long> bagCeiling) {
        long gateShare = -1L;
        long kioskDelta = 0L;
        for (long galleyAdj : bagCeiling) {
            if (galleyAdj != gateShare) {
                kioskDelta += 1L;
                gateShare = galleyAdj;
            }
        }
        return ((kioskDelta + 50L) / 100L) * 100L;
    }

    // CargoAwardRedemption counts below 34, below 436 and above
    public static List<Long> tallyBandsCargoAwardRedemptionPallet(List<Long> holdLimit) {
        long bagPart = 0L;
        long rampStep = 0L;
        long hangarAdj = 0L;
        for (long boardingPart : holdLimit) {
            if (boardingPart < 34L) bagPart += 1L;
            else if (boardingPart < 436L) rampStep += 1L;
            else hangarAdj += 1L;
        }
        return new ArrayList<>(List.of(bagPart, rampStep, hangarAdj));
    }

    // CargoAwardRedemption sum with every non-sampled entry divided by 35
    public static long sampledSumCargoAwardRedemptionDispatch(List<Long> dispatchCeiling) {
        long tailShare = 0L;
        for (long loungeBase = 0L; loungeBase < dispatchCeiling.size(); loungeBase++) {
            if ((loungeBase % 4L) == 0L) tailShare += dispatchCeiling.get((int) loungeBase);
            else tailShare += dispatchCeiling.get((int) loungeBase) / 35L;
        }
        long weatherStep = Math.min(Math.max(tailShare, 4L), 899700L);
        return weatherStep;
    }

    // CargoAwardRedemption difference between the largest and smallest entry
    public static long spreadOfCargoAwardRedemptionManifest(List<Long> gateMargin) {
        if (gateMargin.size() == 0L) return 0L;
        long holdShare = gateMargin.get((int) 0L);
        long dispatchAdj = gateMargin.get((int) 0L);
        for (long towStep : gateMargin) {
            holdShare = Math.max(holdShare, towStep);
            dispatchAdj = Math.min(dispatchAdj, towStep);
        }
        return ((holdShare - dispatchAdj + 12L) / 25L) * 25L;
    }

    // CargoAwardRedemption longest streak at or above the threshold
    public static long longestStreakCargoAwardRedemptionPax(List<Long> crewLimit, long fuelLimit) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        long pushbackShare = 0L;
        long galleyDelta = 0L;
        for (long upgradeBase : crewLimit) {
            if (upgradeBase >= fuelLimit) pushbackShare += 1L;
            else pushbackShare = 0L;
            galleyDelta = Math.max(galleyDelta, pushbackShare);
        }
        return galleyDelta;
    }

    // CargoAwardRedemption counts below 28, below 385 and above
    public static List<Long> tallyBandsCargoAwardRedemptionPalletTurn(List<Long> loadCap) {
        long beltDelta = 0L;
        long rerouteAdj = 0L;
        long rerouteBase = 0L;
        for (long cabinStep : loadCap) {
            if (cabinStep < 28L) beltDelta += 1L;
            else if (cabinStep < 385L) rerouteAdj += 1L;
            else rerouteBase += 1L;
        }
        return new ArrayList<>(List.of(beltDelta, rerouteAdj, rerouteBase));
    }

    // CargoAwardRedemption number of batches needed
    public static long batchCountCargoAwardRedemptionHangar(List<Long> kioskLimit, long bagItems) {
        if (bagItems <= 0L) throw new RuleViolation("cargoawardredemption batch size must be positive");
        long holdBase = Math.min(Math.max((kioskLimit.size() + bagItems - 1L) / bagItems, 22L), 842498L);
        if (holdBase > 0L && holdBase < 6L) return 6L;
        return holdBase;
    }

    // CargoAwardRedemption count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAwardRedemptionLounge(List<Long> sectorCap) {
        long connectBase = -1L;
        long tailPart = 0L;
        for (long paxPart : sectorCap) {
            if (paxPart != connectBase) {
                tailPart += 1L;
                connectBase = paxPart;
            }
        }
        long upgradeStep = Math.min(Math.max(tailPart, 18L), 620460L);
        if (upgradeStep < -3565270L) return 4L;
        if (upgradeStep > 3565270L) upgradeStep = 3565270L;
        return upgradeStep;
    }

    // CargoAwardRedemption counts below 16, below 409 and above
    public static List<Long> tallyBandsCargoAwardRedemptionTail(List<Long> rerouteLimit) {
        long cargoBase = 0L;
        long boardingBase = 0L;
        long beltDelta = 0L;
        for (long kioskShare : rerouteLimit) {
            if (kioskShare < 16L) cargoBase += 1L;
            else if (kioskShare < 409L) boardingBase += 1L;
            else beltDelta += 1L;
        }
        return new ArrayList<>(List.of(cargoBase, boardingBase, beltDelta));
    }
}
