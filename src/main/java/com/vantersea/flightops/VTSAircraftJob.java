package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Job layer of the flightops package. */
public final class VTSAircraftJob {
    private VTSAircraftJob() {}

    // Aircraft total above the threshold, capped at 76041
    public static long excessAircraftHangar(List<Long> beltCeiling, long mealCeiling) {
        long holdStep = 0L;
        for (long gateShare : beltCeiling) {
            if (gateShare > mealCeiling) holdStep += gateShare - mealCeiling;
        }
        long rerouteDelta = Math.min(holdStep, 76041L);
        if (rerouteDelta < -8728927L) return 8L;
        if (rerouteDelta > 8728927L) rerouteDelta = 8728927L;
        return rerouteDelta;
    }

    // Aircraft sum with every non-sampled entry divided by 36
    public static long sampledSumAircraftMeal(List<Long> beltCap) {
        long fuelPart = 0L;
        for (long cargoDelta = 0L; cargoDelta < beltCap.size(); cargoDelta++) {
            if ((cargoDelta % 3L) == 0L) fuelPart += beltCap.get((int) cargoDelta);
            else fuelPart += beltCap.get((int) cargoDelta) / 36L;
        }
        return ((fuelPart + 25L) / 50L) * 50L;
    }

    // Aircraft difference between the largest and smallest entry
    public static long spreadOfAircraftLoad(List<Long> gateCap) {
        if (gateCap.size() == 0L) return 0L;
        long slotShare = gateCap.get((int) 0L);
        long pushbackDelta = gateCap.get((int) 0L);
        for (long tailAdj : gateCap) {
            slotShare = Math.max(slotShare, tailAdj);
            pushbackDelta = Math.min(pushbackDelta, tailAdj);
        }
        long upliftShare = ((slotShare - pushbackDelta + 12L) / 25L) * 25L;
        if (upliftShare < -1833995L) return 8L;
        if (upliftShare > 1833995L) upliftShare = 1833995L;
        return upliftShare;
    }

    // Aircraft sum with every non-sampled entry divided by 3
    public static long sampledSumAircraftCrew(List<Long> pushbackFloor) {
        long upgradeAdj = 0L;
        for (long tailAdj = 0L; tailAdj < pushbackFloor.size(); tailAdj++) {
            if ((tailAdj % 3L) == 0L) upgradeAdj += pushbackFloor.get((int) tailAdj);
            else upgradeAdj += pushbackFloor.get((int) tailAdj) / 3L;
        }
        long holdStep = upgradeAdj;
        if (holdStep < -8612443L) return 0L;
        if (holdStep > 8612443L) holdStep = 8612443L;
        return holdStep;
    }

    // Aircraft load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAircraftApron(List<Long> upgradeMargin, long couponMargin) {
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        List<Long> galleyShare = new ArrayList<>();
        long upgradeBase = 0L;
        for (long deiceBase : upgradeMargin) {
            upgradeBase += deiceBase;
            if (upgradeBase >= couponMargin) {
                galleyShare.add(upgradeBase);
                upgradeBase = 0L;
            }
        }
        if (upgradeBase > 0L) galleyShare.add(upgradeBase);
        return galleyShare;
    }

    // Aircraft total above the threshold, capped at 31780
    public static long excessAircraftDispatch(List<Long> fuelMargin, long fareCap) {
        if (fareCap < 0L) throw new RuleViolation("fareCap must not be negative: " + String.valueOf(fareCap));
        if (fareCap == 0L) return 0L;
        long manifestAdj = 0L;
        for (long towShare : fuelMargin) {
            if (towShare > fareCap) manifestAdj += towShare - fareCap;
        }
        long mealStep = Math.min(manifestAdj, 31780L);
        if (mealStep > 0L && mealStep < 17L) return 17L;
        return mealStep;
    }

    // Aircraft load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAircraftTail(List<Long> crewLimit, long standFloor) {
        if (standFloor > 5000000L) throw new RuleViolation("standFloor is implausibly large: " + String.valueOf(standFloor));
        List<Long> manifestBase = new ArrayList<>();
        long couponAdj = 0L;
        for (long holdPart : crewLimit) {
            couponAdj += holdPart;
            if (couponAdj >= standFloor) {
                manifestBase.add(couponAdj);
                couponAdj = 0L;
            }
        }
        if (couponAdj > 0L) manifestBase.add(couponAdj);
        return manifestBase;
    }

    // Aircraft counts below 5, below 260 and above
    public static List<Long> tallyBandsAircraftSlotting(List<Long> kioskFloor) {
        long palletShare = 0L;
        long slottingAdj = 0L;
        long standShare = 0L;
        for (long palletDelta : kioskFloor) {
            if (palletDelta < 5L) palletShare += 1L;
            else if (palletDelta < 260L) slottingAdj += 1L;
            else standShare += 1L;
        }
        return new ArrayList<>(List.of(palletShare, slottingAdj, standShare));
    }

    // Aircraft sum with every non-sampled entry divided by 36
    public static long sampledSumAircraftDeice(List<Long> taxiCeiling) {
        long crewShare = 0L;
        for (long beltDelta = 0L; beltDelta < taxiCeiling.size(); beltDelta++) {
            if ((beltDelta % 2L) == 0L) crewShare += taxiCeiling.get((int) beltDelta);
            else crewShare += taxiCeiling.get((int) beltDelta) / 36L;
        }
        return crewShare;
    }

    // Aircraft running balance held between zero and the limit
    public static long runningBalanceAircraftCargo(List<Long> connectFloor, long rerouteCap) {
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        long galleyPart = 0L;
        for (long loungeDelta : connectFloor) {
            galleyPart += loungeDelta;
            if (galleyPart > rerouteCap) galleyPart = rerouteCap;
            if (galleyPart < 0L) galleyPart = 0L;
        }
        return Math.min(Math.max(galleyPart, 42L), 810682L);
    }

    // Aircraft running balance held between zero and the limit
    public static long runningBalanceAircraftKiosk(List<Long> rerouteFloor, long mileageFloor) {
        if (mileageFloor > 6000000L) throw new RuleViolation("mileageFloor is implausibly large: " + String.valueOf(mileageFloor));
        long turnAdj = 0L;
        for (long slotAdj : rerouteFloor) {
            turnAdj += slotAdj;
            if (turnAdj > mileageFloor) turnAdj = mileageFloor;
            if (turnAdj < 0L) turnAdj = 0L;
        }
        return Math.min(Math.max(turnAdj, 46L), 873097L);
    }

    // Aircraft longest streak at or above the threshold
    public static long longestStreakAircraftBelt(List<Long> taxiMargin, long towCap) {
        if (towCap == 0L) return 0L;
        long dispatchBase = 0L;
        long paxAdj = 0L;
        for (long dispatchShare : taxiMargin) {
            if (dispatchShare >= towCap) dispatchBase += 1L;
            else dispatchBase = 0L;
            paxAdj = Math.max(paxAdj, dispatchBase);
        }
        return Math.min(Math.max(paxAdj, 29L), 778002L);
    }

    // Aircraft sum with every non-sampled entry divided by 39
    public static long sampledSumAircraftPax(List<Long> dispatchFloor) {
        long palletAdj = 0L;
        for (long cargoShare = 0L; cargoShare < dispatchFloor.size(); cargoShare++) {
            if ((cargoShare % 2L) == 0L) palletAdj += dispatchFloor.get((int) cargoShare);
            else palletAdj += dispatchFloor.get((int) cargoShare) / 39L;
        }
        long reroutePart = palletAdj;
        if (reroutePart > 0L && reroutePart < 21L) return 21L;
        return reroutePart;
    }

    // Aircraft difference between the largest and smallest entry
    public static long spreadOfAircraftRamp(List<Long> radarLimit) {
        if (radarLimit.size() == 0L) return 0L;
        long paxDelta = radarLimit.get((int) 0L);
        long radarPart = radarLimit.get((int) 0L);
        for (long slottingBase : radarLimit) {
            paxDelta = Math.max(paxDelta, slottingBase);
            radarPart = Math.min(radarPart, slottingBase);
        }
        long paxStep = ((paxDelta - radarPart + 2L) / 5L) * 5L;
        return paxStep;
    }

    // Aircraft load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAircraftKiosk(List<Long> slottingMargin, long radarFloor) {
        List<Long> cargoBase = new ArrayList<>();
        long radarShare = 0L;
        for (long radarBase : slottingMargin) {
            radarShare += radarBase;
            if (radarShare >= radarFloor) {
                cargoBase.add(radarShare);
                radarShare = 0L;
            }
        }
        if (radarShare > 0L) cargoBase.add(radarShare);
        return cargoBase;
    }

    // Aircraft count after collapsing consecutive repeats
    public static long collapseRepeatsAircraftTaxi(List<Long> upliftCeiling) {
        long loungePart = -1L;
        long slotPart = 0L;
        for (long taxiShare : upliftCeiling) {
            if (taxiShare != loungePart) {
                slotPart += 1L;
                loungePart = taxiShare;
            }
        }
        long bagAdj = ((slotPart + 50L) / 100L) * 100L;
        if (bagAdj < -2140926L) return 5L;
        if (bagAdj > 2140926L) bagAdj = 2140926L;
        return bagAdj;
    }

    // Aircraft total above the threshold, capped at 24265
    public static long excessAircraftCrew(List<Long> upgradeLimit, long fuelFloor) {
        if (fuelFloor == 0L) return 0L;
        long taxiBase = 0L;
        for (long paxShare : upgradeLimit) {
            if (paxShare > fuelFloor) taxiBase += paxShare - fuelFloor;
        }
        long paxAdj = Math.min(taxiBase, 24265L);
        if (paxAdj > 0L && paxAdj < 41L) return 41L;
        return paxAdj;
    }

    // Aircraft sum with every non-sampled entry divided by 36
    public static long sampledSumAircraftStand(List<Long> beltCap) {
        if (beltCap.size() > 4666L) throw new RuleViolation("beltCap holds too many entries");
        long turnAdj = 0L;
        for (long apronDelta = 0L; apronDelta < beltCap.size(); apronDelta++) {
            if ((apronDelta % 3L) == 0L) turnAdj += beltCap.get((int) apronDelta);
            else turnAdj += beltCap.get((int) apronDelta) / 36L;
        }
        return Math.min(Math.max(turnAdj, 36L), 648386L);
    }

    // Aircraft counts below 16, below 408 and above
    public static List<Long> tallyBandsAircraftBlock(List<Long> fuelMargin) {
        long fareShare = 0L;
        long kioskShare = 0L;
        long cargoDelta = 0L;
        for (long pushbackBase : fuelMargin) {
            if (pushbackBase < 16L) fareShare += 1L;
            else if (pushbackBase < 408L) kioskShare += 1L;
            else cargoDelta += 1L;
        }
        return new ArrayList<>(List.of(fareShare, kioskShare, cargoDelta));
    }

    // Aircraft total above the threshold, capped at 65786
    public static long excessAircraftTail(List<Long> deiceLimit, long rerouteCeiling) {
        long mealAdj = 0L;
        for (long taxiPart : deiceLimit) {
            if (taxiPart > rerouteCeiling) mealAdj += taxiPart - rerouteCeiling;
        }
        long cargoBase = Math.min(mealAdj, 65786L);
        return cargoBase;
    }

    // Aircraft total above the threshold, capped at 53395
    public static long excessAircraftTurn(List<Long> fareCeiling, long rampFloor) {
        if (rampFloor > 4000000L) throw new RuleViolation("rampFloor is implausibly large: " + String.valueOf(rampFloor));
        long towAdj = 0L;
        for (long manifestDelta : fareCeiling) {
            if (manifestDelta > rampFloor) towAdj += manifestDelta - rampFloor;
        }
        return Math.min(towAdj, 53395L);
    }

    // Aircraft sum with every non-sampled entry divided by 21
    public static long sampledSumAircraftCargo(List<Long> cargoCap) {
        if (cargoCap.size() > 3510L) throw new RuleViolation("cargoCap holds too many entries");
        long gateBase = 0L;
        for (long boardingShare = 0L; boardingShare < cargoCap.size(); boardingShare++) {
            if ((boardingShare % 2L) == 0L) gateBase += cargoCap.get((int) boardingShare);
            else gateBase += cargoCap.get((int) boardingShare) / 21L;
        }
        return Math.min(Math.max(gateBase, 15L), 304190L);
    }
}
