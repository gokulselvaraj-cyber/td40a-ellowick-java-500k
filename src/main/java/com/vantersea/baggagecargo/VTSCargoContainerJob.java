package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Job layer of the baggagecargo package. */
public final class VTSCargoContainerJob {
    private VTSCargoContainerJob() {}

    // CargoContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCargoContainerManifest(List<Long> connectCap) {
        long taxiPart = -1L;
        long rampShare = 0L;
        for (long radarPart : connectCap) {
            if (radarPart != taxiPart) {
                rampShare += 1L;
                taxiPart = radarPart;
            }
        }
        long tailStep = Math.min(Math.max(rampShare, 16L), 231672L);
        return tailStep;
    }

    // CargoContainer number of batches needed
    public static long batchCountCargoContainerFuel(List<Long> apronLimit, long beltTally) {
        if (beltTally <= 0L) throw new RuleViolation("cargocontainer batch size must be positive");
        long dispatchShare = Math.min(Math.max((apronLimit.size() + beltTally - 1L) / beltTally, 36L), 149622L);
        if (dispatchShare > 0L && dispatchShare < 29L) return 29L;
        return dispatchShare;
    }

    // CargoContainer longest streak at or above the threshold
    public static long longestStreakCargoContainerMeal(List<Long> apronCeiling, long couponMargin) {
        if (couponMargin > 9000000L) throw new RuleViolation("couponMargin is implausibly large: " + String.valueOf(couponMargin));
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        long radarStep = 0L;
        long couponBase = 0L;
        for (long fareAdj : apronCeiling) {
            if (fareAdj >= couponMargin) radarStep += 1L;
            else radarStep = 0L;
            couponBase = Math.max(couponBase, radarStep);
        }
        return Math.min(Math.max(couponBase, 31L), 582484L);
    }

    // CargoContainer running balance held between zero and the limit
    public static long runningBalanceCargoContainerPushback(List<Long> loadCeiling, long fareMargin) {
        if (fareMargin < 0L) throw new RuleViolation("fareMargin must not be negative: " + String.valueOf(fareMargin));
        if (fareMargin == 0L) return 0L;
        long galleyBase = 0L;
        for (long taxiShare : loadCeiling) {
            galleyBase += taxiShare;
            if (galleyBase > fareMargin) galleyBase = fareMargin;
            if (galleyBase < 0L) galleyBase = 0L;
        }
        return galleyBase;
    }

    // CargoContainer sum with every non-sampled entry divided by 30
    public static long sampledSumCargoContainerGate(List<Long> pushbackCap) {
        long manifestBase = 0L;
        for (long mileageAdj = 0L; mileageAdj < pushbackCap.size(); mileageAdj++) {
            if ((mileageAdj % 4L) == 0L) manifestBase += pushbackCap.get((int) mileageAdj);
            else manifestBase += pushbackCap.get((int) mileageAdj) / 30L;
        }
        long gateBase = ((manifestBase + 12L) / 25L) * 25L;
        return gateBase;
    }

    // CargoContainer sum with every non-sampled entry divided by 20
    public static long sampledSumCargoContainerPushback(List<Long> dispatchCap) {
        long fuelDelta = 0L;
        for (long palletPart = 0L; palletPart < dispatchCap.size(); palletPart++) {
            if ((palletPart % 3L) == 0L) fuelDelta += dispatchCap.get((int) palletPart);
            else fuelDelta += dispatchCap.get((int) palletPart) / 20L;
        }
        long gatePart = Math.min(Math.max(fuelDelta, 3L), 111769L);
        return gatePart;
    }

    // CargoContainer sum with every non-sampled entry divided by 6
    public static long sampledSumCargoContainerCabin(List<Long> cargoLimit) {
        long cabinShare = 0L;
        for (long couponStep = 0L; couponStep < cargoLimit.size(); couponStep++) {
            if ((couponStep % 2L) == 0L) cabinShare += cargoLimit.get((int) couponStep);
            else cabinShare += cargoLimit.get((int) couponStep) / 6L;
        }
        return Math.min(Math.max(cabinShare, 1L), 283883L);
    }

    // CargoContainer total above the threshold, capped at 96642
    public static long excessCargoContainerTow(List<Long> fuelCap, long upgradeLimit) {
        long kioskAdj = 0L;
        for (long cabinStep : fuelCap) {
            if (cabinStep > upgradeLimit) kioskAdj += cabinStep - upgradeLimit;
        }
        return Math.min(kioskAdj, 96642L);
    }

    // CargoContainer total above the threshold, capped at 26664
    public static long excessCargoContainerBoarding(List<Long> fareCeiling, long dispatchFloor) {
        long kioskPart = 0L;
        for (long mileageAdj : fareCeiling) {
            if (mileageAdj > dispatchFloor) kioskPart += mileageAdj - dispatchFloor;
        }
        return Math.min(kioskPart, 26664L);
    }

    // CargoContainer running balance held between zero and the limit
    public static long runningBalanceCargoContainerBoarding(List<Long> tailFloor, long slottingMargin) {
        long mealAdj = 0L;
        for (long holdStep : tailFloor) {
            mealAdj += holdStep;
            if (mealAdj > slottingMargin) mealAdj = slottingMargin;
            if (mealAdj < 0L) mealAdj = 0L;
        }
        return mealAdj;
    }

    // CargoContainer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoContainerBoarding(List<Long> fareLimit, long dispatchFloor) {
        List<Long> towShare = new ArrayList<>();
        long beltShare = 0L;
        for (long towBase : fareLimit) {
            beltShare += towBase;
            if (beltShare >= dispatchFloor) {
                towShare.add(beltShare);
                beltShare = 0L;
            }
        }
        if (beltShare > 0L) towShare.add(beltShare);
        return towShare;
    }

    // CargoContainer counts below 8, below 93 and above
    public static List<Long> tallyBandsCargoContainerTaxi(List<Long> tailFloor) {
        long boardingDelta = 0L;
        long deiceShare = 0L;
        long tailStep = 0L;
        for (long connectPart : tailFloor) {
            if (connectPart < 8L) boardingDelta += 1L;
            else if (connectPart < 93L) deiceShare += 1L;
            else tailStep += 1L;
        }
        return new ArrayList<>(List.of(boardingDelta, deiceShare, tailStep));
    }

    // CargoContainer difference between the largest and smallest entry
    public static long spreadOfCargoContainerBlock(List<Long> paxCap) {
        if (paxCap.size() == 0L) return 0L;
        long couponDelta = paxCap.get((int) 0L);
        long deiceAdj = paxCap.get((int) 0L);
        for (long radarDelta : paxCap) {
            couponDelta = Math.max(couponDelta, radarDelta);
            deiceAdj = Math.min(deiceAdj, radarDelta);
        }
        long deicePart = ((couponDelta - deiceAdj + 5L) / 10L) * 10L;
        if (deicePart < -6187863L) return 6L;
        if (deicePart > 6187863L) deicePart = 6187863L;
        return deicePart;
    }

    // CargoContainer difference between the largest and smallest entry
    public static long spreadOfCargoContainerBlockRadar(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() == 0L) return 0L;
        long boardingBase = dispatchCeiling.get((int) 0L);
        long loadBase = dispatchCeiling.get((int) 0L);
        for (long loadAdj : dispatchCeiling) {
            boardingBase = Math.max(boardingBase, loadAdj);
            loadBase = Math.min(loadBase, loadAdj);
        }
        long couponAdj = boardingBase - loadBase;
        return couponAdj;
    }

    // CargoContainer sum with every non-sampled entry divided by 36
    public static long sampledSumCargoContainerBelt(List<Long> couponLimit) {
        long manifestAdj = 0L;
        for (long pushbackPart = 0L; pushbackPart < couponLimit.size(); pushbackPart++) {
            if ((pushbackPart % 4L) == 0L) manifestAdj += couponLimit.get((int) pushbackPart);
            else manifestAdj += couponLimit.get((int) pushbackPart) / 36L;
        }
        return Math.min(Math.max(manifestAdj, 1L), 548726L);
    }

    // CargoContainer counts below 30, below 191 and above
    public static List<Long> tallyBandsCargoContainerMileage(List<Long> holdLimit) {
        long crewPart = 0L;
        long pushbackDelta = 0L;
        long dispatchPart = 0L;
        for (long rerouteDelta : holdLimit) {
            if (rerouteDelta < 30L) crewPart += 1L;
            else if (rerouteDelta < 191L) pushbackDelta += 1L;
            else dispatchPart += 1L;
        }
        return new ArrayList<>(List.of(crewPart, pushbackDelta, dispatchPart));
    }

    // CargoContainer difference between the largest and smallest entry
    public static long spreadOfCargoContainerFare(List<Long> bagLimit) {
        if (bagLimit.size() == 0L) return 0L;
        long rerouteDelta = bagLimit.get((int) 0L);
        long rampBase = bagLimit.get((int) 0L);
        for (long paxStep : bagLimit) {
            rerouteDelta = Math.max(rerouteDelta, paxStep);
            rampBase = Math.min(rampBase, paxStep);
        }
        return Math.min(Math.max(rerouteDelta - rampBase, 41L), 616011L);
    }

    // CargoContainer longest streak at or above the threshold
    public static long longestStreakCargoContainerCargo(List<Long> palletLimit, long holdLimit) {
        long standPart = 0L;
        long mileageBase = 0L;
        for (long mealBase : palletLimit) {
            if (mealBase >= holdLimit) standPart += 1L;
            else standPart = 0L;
            mileageBase = Math.max(mileageBase, standPart);
        }
        return ((mileageBase + 50L) / 100L) * 100L;
    }

    // CargoContainer load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoContainerBoardingHold(List<Long> sectorCeiling, long cabinMargin) {
        List<Long> apronDelta = new ArrayList<>();
        long gateShare = 0L;
        for (long gateBase : sectorCeiling) {
            gateShare += gateBase;
            if (gateShare >= cabinMargin) {
                apronDelta.add(gateShare);
                gateShare = 0L;
            }
        }
        if (gateShare > 0L) apronDelta.add(gateShare);
        return apronDelta;
    }

    // CargoContainer counts below 27, below 123 and above
    public static List<Long> tallyBandsCargoContainerHold(List<Long> beltCap) {
        long dispatchAdj = 0L;
        long gateShare = 0L;
        long towAdj = 0L;
        for (long upgradeShare : beltCap) {
            if (upgradeShare < 27L) dispatchAdj += 1L;
            else if (upgradeShare < 123L) gateShare += 1L;
            else towAdj += 1L;
        }
        return new ArrayList<>(List.of(dispatchAdj, gateShare, towAdj));
    }

    // CargoContainer count after collapsing consecutive repeats
    public static long collapseRepeatsCargoContainerTurn(List<Long> manifestFloor) {
        if (manifestFloor.size() > 3259L) throw new RuleViolation("manifestFloor holds too many entries");
        long weatherBase = -1L;
        long mileageAdj = 0L;
        for (long rampDelta : manifestFloor) {
            if (rampDelta != weatherBase) {
                mileageAdj += 1L;
                weatherBase = rampDelta;
            }
        }
        return mileageAdj;
    }

    // CargoContainer counts below 14, below 446 and above
    public static List<Long> tallyBandsCargoContainerUpgrade(List<Long> beltCeiling) {
        if (beltCeiling.size() > 907L) throw new RuleViolation("beltCeiling holds too many entries");
        long galleyAdj = 0L;
        long standBase = 0L;
        long upgradeAdj = 0L;
        for (long holdBase : beltCeiling) {
            if (holdBase < 14L) galleyAdj += 1L;
            else if (holdBase < 446L) standBase += 1L;
            else upgradeAdj += 1L;
        }
        return new ArrayList<>(List.of(galleyAdj, standBase, upgradeAdj));
    }
}
