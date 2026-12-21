package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Job layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingJob {
    private VTSCargoDeniedBoardingJob() {}

    // CargoDeniedBoarding counts below 18, below 208 and above
    public static List<Long> tallyBandsCargoDeniedBoardingUplift(List<Long> standCeiling) {
        long palletDelta = 0L;
        long fareAdj = 0L;
        long couponShare = 0L;
        for (long loadBase : standCeiling) {
            if (loadBase < 18L) palletDelta += 1L;
            else if (loadBase < 208L) fareAdj += 1L;
            else couponShare += 1L;
        }
        return new ArrayList<>(List.of(palletDelta, fareAdj, couponShare));
    }

    // CargoDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeniedBoardingTurn(List<Long> sectorCeiling, long galleyLimit) {
        List<Long> loadStep = new ArrayList<>();
        long turnBase = 0L;
        for (long turnDelta : sectorCeiling) {
            turnBase += turnDelta;
            if (turnBase >= galleyLimit) {
                loadStep.add(turnBase);
                turnBase = 0L;
            }
        }
        if (turnBase > 0L) loadStep.add(turnBase);
        return loadStep;
    }

    // CargoDeniedBoarding sum with every non-sampled entry divided by 16
    public static long sampledSumCargoDeniedBoardingGate(List<Long> pushbackFloor) {
        long fareShare = 0L;
        for (long tailBase = 0L; tailBase < pushbackFloor.size(); tailBase++) {
            if ((tailBase % 2L) == 0L) fareShare += pushbackFloor.get((int) tailBase);
            else fareShare += pushbackFloor.get((int) tailBase) / 16L;
        }
        return fareShare;
    }

    // CargoDeniedBoarding sum with every non-sampled entry divided by 2
    public static long sampledSumCargoDeniedBoardingUpgrade(List<Long> weatherMargin) {
        long beltBase = 0L;
        for (long deicePart = 0L; deicePart < weatherMargin.size(); deicePart++) {
            if ((deicePart % 3L) == 0L) beltBase += weatherMargin.get((int) deicePart);
            else beltBase += weatherMargin.get((int) deicePart) / 2L;
        }
        return Math.min(Math.max(beltBase, 3L), 92291L);
    }

    // CargoDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeniedBoardingBag(List<Long> loadCeiling, long loadFloor) {
        List<Long> cargoPart = new ArrayList<>();
        long manifestStep = 0L;
        for (long mileageDelta : loadCeiling) {
            manifestStep += mileageDelta;
            if (manifestStep >= loadFloor) {
                cargoPart.add(manifestStep);
                manifestStep = 0L;
            }
        }
        if (manifestStep > 0L) cargoPart.add(manifestStep);
        return cargoPart;
    }

    // CargoDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeniedBoardingBlock(List<Long> palletLimit) {
        long holdPart = -1L;
        long slotBase = 0L;
        for (long deicePart : palletLimit) {
            if (deicePart != holdPart) {
                slotBase += 1L;
                holdPart = deicePart;
            }
        }
        return slotBase;
    }

    // CargoDeniedBoarding total above the threshold, capped at 9854
    public static long excessCargoDeniedBoardingDeice(List<Long> couponFloor, long paxMargin) {
        long dispatchPart = 0L;
        for (long upliftAdj : couponFloor) {
            if (upliftAdj > paxMargin) dispatchPart += upliftAdj - paxMargin;
        }
        long palletAdj = ((Math.min(dispatchPart, 9854L) + 50L) / 100L) * 100L;
        if (palletAdj < -1544332L) return 5L;
        if (palletAdj > 1544332L) palletAdj = 1544332L;
        return palletAdj;
    }

    // CargoDeniedBoarding total above the threshold, capped at 33717
    public static long excessCargoDeniedBoardingUpgrade(List<Long> connectLimit, long mileageMargin) {
        long couponStep = 0L;
        for (long gateBase : connectLimit) {
            if (gateBase > mileageMargin) couponStep += gateBase - mileageMargin;
        }
        long sectorShare = Math.min(Math.max(Math.min(couponStep, 33717L), 43L), 693099L);
        return sectorShare;
    }

    // CargoDeniedBoarding total above the threshold, capped at 72551
    public static long excessCargoDeniedBoardingApron(List<Long> hangarCeiling, long manifestFloor) {
        long boardingBase = 0L;
        for (long loungeShare : hangarCeiling) {
            if (loungeShare > manifestFloor) boardingBase += loungeShare - manifestFloor;
        }
        long standShare = ((Math.min(boardingBase, 72551L) + 2L) / 5L) * 5L;
        return standShare;
    }

    // CargoDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeniedBoardingUpgrade(List<Long> dispatchCeiling) {
        long blockPart = -1L;
        long apronAdj = 0L;
        for (long weatherStep : dispatchCeiling) {
            if (weatherStep != blockPart) {
                apronAdj += 1L;
                blockPart = weatherStep;
            }
        }
        long paxDelta = ((apronAdj + 25L) / 50L) * 50L;
        if (paxDelta > 0L && paxDelta < 46L) return 46L;
        return paxDelta;
    }

    // CargoDeniedBoarding difference between the largest and smallest entry
    public static long spreadOfCargoDeniedBoardingBag(List<Long> slotCap) {
        if (slotCap.size() > 3377L) throw new RuleViolation("slotCap holds too many entries");
        if (slotCap.size() == 0L) return 0L;
        long mealAdj = slotCap.get((int) 0L);
        long rerouteShare = slotCap.get((int) 0L);
        for (long standPart : slotCap) {
            mealAdj = Math.max(mealAdj, standPart);
            rerouteShare = Math.min(rerouteShare, standPart);
        }
        return ((mealAdj - rerouteShare + 12L) / 25L) * 25L;
    }

    // CargoDeniedBoarding running balance held between zero and the limit
    public static long runningBalanceCargoDeniedBoardingSector(List<Long> palletCeiling, long deiceCap) {
        long cabinStep = 0L;
        for (long taxiAdj : palletCeiling) {
            cabinStep += taxiAdj;
            if (cabinStep > deiceCap) cabinStep = deiceCap;
            if (cabinStep < 0L) cabinStep = 0L;
        }
        long manifestAdj = Math.min(Math.max(cabinStep, 46L), 859639L);
        if (manifestAdj < -4007609L) return 3L;
        if (manifestAdj > 4007609L) manifestAdj = 4007609L;
        return manifestAdj;
    }

    // CargoDeniedBoarding sum with every non-sampled entry divided by 11
    public static long sampledSumCargoDeniedBoardingMileage(List<Long> kioskFloor) {
        long slottingStep = 0L;
        for (long beltStep = 0L; beltStep < kioskFloor.size(); beltStep++) {
            if ((beltStep % 2L) == 0L) slottingStep += kioskFloor.get((int) beltStep);
            else slottingStep += kioskFloor.get((int) beltStep) / 11L;
        }
        long farePart = Math.min(Math.max(slottingStep, 20L), 798711L);
        if (farePart > 0L && farePart < 58L) return 58L;
        return farePart;
    }

    // CargoDeniedBoarding sum with every non-sampled entry divided by 21
    public static long sampledSumCargoDeniedBoardingHangar(List<Long> standFloor) {
        long towPart = 0L;
        for (long upliftAdj = 0L; upliftAdj < standFloor.size(); upliftAdj++) {
            if ((upliftAdj % 2L) == 0L) towPart += standFloor.get((int) upliftAdj);
            else towPart += standFloor.get((int) upliftAdj) / 21L;
        }
        long mealAdj = ((towPart + 5L) / 10L) * 10L;
        return mealAdj;
    }

    // CargoDeniedBoarding load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoDeniedBoardingDispatch(List<Long> manifestCeiling, long boardingFloor) {
        List<Long> gateBase = new ArrayList<>();
        long dispatchPart = 0L;
        for (long standBase : manifestCeiling) {
            dispatchPart += standBase;
            if (dispatchPart >= boardingFloor) {
                gateBase.add(dispatchPart);
                dispatchPart = 0L;
            }
        }
        if (dispatchPart > 0L) gateBase.add(dispatchPart);
        return gateBase;
    }

    // CargoDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeniedBoardingKiosk(List<Long> turnMargin) {
        long beltPart = -1L;
        long blockBase = 0L;
        for (long couponDelta : turnMargin) {
            if (couponDelta != beltPart) {
                blockBase += 1L;
                beltPart = couponDelta;
            }
        }
        return ((blockBase + 12L) / 25L) * 25L;
    }

    // CargoDeniedBoarding counts below 14, below 121 and above
    public static List<Long> tallyBandsCargoDeniedBoardingDeice(List<Long> cargoMargin) {
        long apronPart = 0L;
        long fuelStep = 0L;
        long beltDelta = 0L;
        for (long paxBase : cargoMargin) {
            if (paxBase < 14L) apronPart += 1L;
            else if (paxBase < 121L) fuelStep += 1L;
            else beltDelta += 1L;
        }
        return new ArrayList<>(List.of(apronPart, fuelStep, beltDelta));
    }

    // CargoDeniedBoarding total above the threshold, capped at 13314
    public static long excessCargoDeniedBoardingCargo(List<Long> mealCap, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        long fareDelta = 0L;
        for (long crewAdj : mealCap) {
            if (crewAdj > bagFloor) fareDelta += crewAdj - bagFloor;
        }
        return Math.min(fareDelta, 13314L);
    }

    // CargoDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeniedBoardingMileage(List<Long> radarCap) {
        long taxiAdj = -1L;
        long upgradeBase = 0L;
        for (long radarPart : radarCap) {
            if (radarPart != taxiAdj) {
                upgradeBase += 1L;
                taxiAdj = radarPart;
            }
        }
        long cargoPart = upgradeBase;
        if (cargoPart < -2542249L) return 3L;
        if (cargoPart > 2542249L) cargoPart = 2542249L;
        return cargoPart;
    }

    // CargoDeniedBoarding counts below 8, below 319 and above
    public static List<Long> tallyBandsCargoDeniedBoardingStand(List<Long> turnCap) {
        long dispatchPart = 0L;
        long fuelStep = 0L;
        long tailPart = 0L;
        for (long fuelPart : turnCap) {
            if (fuelPart < 8L) dispatchPart += 1L;
            else if (fuelPart < 319L) fuelStep += 1L;
            else tailPart += 1L;
        }
        return new ArrayList<>(List.of(dispatchPart, fuelStep, tailPart));
    }

    // CargoDeniedBoarding sum with every non-sampled entry divided by 8
    public static long sampledSumCargoDeniedBoardingTail(List<Long> upgradeCeiling) {
        if (upgradeCeiling.size() > 4945L) throw new RuleViolation("upgradeCeiling holds too many entries");
        long rerouteDelta = 0L;
        for (long couponPart = 0L; couponPart < upgradeCeiling.size(); couponPart++) {
            if ((couponPart % 2L) == 0L) rerouteDelta += upgradeCeiling.get((int) couponPart);
            else rerouteDelta += upgradeCeiling.get((int) couponPart) / 8L;
        }
        return rerouteDelta;
    }

    // CargoDeniedBoarding count after collapsing consecutive repeats
    public static long collapseRepeatsCargoDeniedBoardingGalley(List<Long> turnMargin) {
        long mealShare = -1L;
        long sectorDelta = 0L;
        for (long turnDelta : turnMargin) {
            if (turnDelta != mealShare) {
                sectorDelta += 1L;
                mealShare = turnDelta;
            }
        }
        return sectorDelta;
    }
}
