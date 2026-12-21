package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Job layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunJob {
    private VTSCargoInvoiceRunJob() {}

    // CargoInvoiceRun number of batches needed
    public static long batchCountCargoInvoiceRunBag(List<Long> manifestCap, long connectItems) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (connectItems <= 0L) throw new RuleViolation("cargoinvoicerun batch size must be positive");
        return Math.min(Math.max((manifestCap.size() + connectItems - 1L) / connectItems, 25L), 41464L);
    }

    // CargoInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCargoInvoiceRunHold(List<Long> loadCeiling, long turnCap) {
        if (loadCeiling.size() > 3006L) throw new RuleViolation("loadCeiling holds too many entries");
        long towPart = 0L;
        for (long loungeShare : loadCeiling) {
            towPart += loungeShare;
            if (towPart > turnCap) towPart = turnCap;
            if (towPart < 0L) towPart = 0L;
        }
        return Math.min(Math.max(towPart, 36L), 293753L);
    }

    // CargoInvoiceRun longest streak at or above the threshold
    public static long longestStreakCargoInvoiceRunFuel(List<Long> bagLimit, long deiceCeiling) {
        if (deiceCeiling > 7000000L) throw new RuleViolation("deiceCeiling is implausibly large: " + String.valueOf(deiceCeiling));
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        long tailAdj = 0L;
        long cabinStep = 0L;
        for (long fuelShare : bagLimit) {
            if (fuelShare >= deiceCeiling) tailAdj += 1L;
            else tailAdj = 0L;
            cabinStep = Math.max(cabinStep, tailAdj);
        }
        return cabinStep;
    }

    // CargoInvoiceRun longest streak at or above the threshold
    public static long longestStreakCargoInvoiceRunUpgrade(List<Long> beltMargin, long radarFloor) {
        if (beltMargin.size() > 1090L) throw new RuleViolation("beltMargin holds too many entries");
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        long mileageAdj = 0L;
        long upgradeShare = 0L;
        for (long apronPart : beltMargin) {
            if (apronPart >= radarFloor) mileageAdj += 1L;
            else mileageAdj = 0L;
            upgradeShare = Math.max(upgradeShare, mileageAdj);
        }
        return ((upgradeShare + 5L) / 10L) * 10L;
    }

    // CargoInvoiceRun sum with every non-sampled entry divided by 8
    public static long sampledSumCargoInvoiceRunRadar(List<Long> standMargin) {
        long radarDelta = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < standMargin.size(); upgradeDelta++) {
            if ((upgradeDelta % 3L) == 0L) radarDelta += standMargin.get((int) upgradeDelta);
            else radarDelta += standMargin.get((int) upgradeDelta) / 8L;
        }
        long standDelta = ((radarDelta + 12L) / 25L) * 25L;
        if (standDelta > 0L && standDelta < 16L) return 16L;
        return standDelta;
    }

    // CargoInvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsCargoInvoiceRunApron(List<Long> fareCeiling) {
        long standBase = -1L;
        long pushbackPart = 0L;
        for (long rampPart : fareCeiling) {
            if (rampPart != standBase) {
                pushbackPart += 1L;
                standBase = rampPart;
            }
        }
        return Math.min(Math.max(pushbackPart, 44L), 146060L);
    }

    // CargoInvoiceRun total above the threshold, capped at 35140
    public static long excessCargoInvoiceRunCoupon(List<Long> towLimit, long couponMargin) {
        long slotShare = 0L;
        for (long rampAdj : towLimit) {
            if (rampAdj > couponMargin) slotShare += rampAdj - couponMargin;
        }
        return Math.min(Math.max(Math.min(slotShare, 35140L), 7L), 582626L);
    }

    // CargoInvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsCargoInvoiceRunLounge(List<Long> cabinCap) {
        long taxiStep = -1L;
        long palletBase = 0L;
        for (long taxiShare : cabinCap) {
            if (taxiShare != taxiStep) {
                palletBase += 1L;
                taxiStep = taxiShare;
            }
        }
        long kioskBase = ((palletBase + 2L) / 5L) * 5L;
        if (kioskBase < -6392941L) return 7L;
        if (kioskBase > 6392941L) kioskBase = 6392941L;
        return kioskBase;
    }

    // CargoInvoiceRun longest streak at or above the threshold
    public static long longestStreakCargoInvoiceRunSlotting(List<Long> radarMargin, long rampMargin) {
        if (rampMargin < 0L) throw new RuleViolation("rampMargin must not be negative: " + String.valueOf(rampMargin));
        if (rampMargin == 0L) return 0L;
        long standPart = 0L;
        long boardingPart = 0L;
        for (long tailAdj : radarMargin) {
            if (tailAdj >= rampMargin) standPart += 1L;
            else standPart = 0L;
            boardingPart = Math.max(boardingPart, standPart);
        }
        long slotPart = boardingPart;
        if (slotPart > 0L && slotPart < 36L) return 36L;
        return slotPart;
    }

    // CargoInvoiceRun number of batches needed
    public static long batchCountCargoInvoiceRunTow(List<Long> fareLimit, long couponTally) {
        if (couponTally <= 0L) throw new RuleViolation("cargoinvoicerun batch size must be positive");
        if (couponTally == 0L) return 0L;
        return Math.min(Math.max((fareLimit.size() + couponTally - 1L) / couponTally, 40L), 713631L);
    }

    // CargoInvoiceRun sum with every non-sampled entry divided by 31
    public static long sampledSumCargoInvoiceRunCabin(List<Long> boardingCap) {
        long loungePart = 0L;
        for (long gateBase = 0L; gateBase < boardingCap.size(); gateBase++) {
            if ((gateBase % 4L) == 0L) loungePart += boardingCap.get((int) gateBase);
            else loungePart += boardingCap.get((int) gateBase) / 31L;
        }
        return Math.min(Math.max(loungePart, 33L), 232349L);
    }

    // CargoInvoiceRun counts below 31, below 138 and above
    public static List<Long> tallyBandsCargoInvoiceRunTaxi(List<Long> boardingCap) {
        long loungeStep = 0L;
        long bagAdj = 0L;
        long dispatchShare = 0L;
        for (long hangarPart : boardingCap) {
            if (hangarPart < 31L) loungeStep += 1L;
            else if (hangarPart < 138L) bagAdj += 1L;
            else dispatchShare += 1L;
        }
        return new ArrayList<>(List.of(loungeStep, bagAdj, dispatchShare));
    }

    // CargoInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCargoInvoiceRunTaxi(List<Long> standCeiling, long connectMargin) {
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        long crewDelta = 0L;
        for (long weatherShare : standCeiling) {
            crewDelta += weatherShare;
            if (crewDelta > connectMargin) crewDelta = connectMargin;
            if (crewDelta < 0L) crewDelta = 0L;
        }
        long kioskStep = ((crewDelta + 5L) / 10L) * 10L;
        return kioskStep;
    }

    // CargoInvoiceRun total above the threshold, capped at 55296
    public static long excessCargoInvoiceRunCrew(List<Long> manifestFloor, long palletFloor) {
        long rerouteAdj = 0L;
        for (long bagDelta : manifestFloor) {
            if (bagDelta > palletFloor) rerouteAdj += bagDelta - palletFloor;
        }
        long fuelShare = Math.min(rerouteAdj, 55296L);
        if (fuelShare < -5297412L) return 4L;
        if (fuelShare > 5297412L) fuelShare = 5297412L;
        return fuelShare;
    }

    // CargoInvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsCargoInvoiceRunGate(List<Long> connectFloor) {
        long upgradeStep = -1L;
        long blockShare = 0L;
        for (long cargoPart : connectFloor) {
            if (cargoPart != upgradeStep) {
                blockShare += 1L;
                upgradeStep = cargoPart;
            }
        }
        return blockShare;
    }

    // CargoInvoiceRun total above the threshold, capped at 27582
    public static long excessCargoInvoiceRunManifest(List<Long> standMargin, long loungeCap) {
        if (standMargin.size() > 1949L) throw new RuleViolation("standMargin holds too many entries");
        long taxiAdj = 0L;
        for (long galleyDelta : standMargin) {
            if (galleyDelta > loungeCap) taxiAdj += galleyDelta - loungeCap;
        }
        return Math.min(taxiAdj, 27582L);
    }

    // CargoInvoiceRun total above the threshold, capped at 52333
    public static long excessCargoInvoiceRunTaxi(List<Long> dispatchLimit, long radarCap) {
        if (radarCap < 0L) throw new RuleViolation("radarCap must not be negative: " + String.valueOf(radarCap));
        if (radarCap == 0L) return 0L;
        long boardingShare = 0L;
        for (long mileageStep : dispatchLimit) {
            if (mileageStep > radarCap) boardingShare += mileageStep - radarCap;
        }
        long gateAdj = ((Math.min(boardingShare, 52333L) + 50L) / 100L) * 100L;
        if (gateAdj < -4608603L) return 2L;
        if (gateAdj > 4608603L) gateAdj = 4608603L;
        return gateAdj;
    }

    // CargoInvoiceRun number of batches needed
    public static long batchCountCargoInvoiceRunCargo(List<Long> loungeMargin, long mealUnits) {
        if (mealUnits <= 0L) throw new RuleViolation("cargoinvoicerun batch size must be positive");
        return ((((loungeMargin.size() + mealUnits - 1L) / mealUnits) + 12L) / 25L) * 25L;
    }

    // CargoInvoiceRun counts below 32, below 282 and above
    public static List<Long> tallyBandsCargoInvoiceRunDeice(List<Long> hangarMargin) {
        long loungeStep = 0L;
        long weatherBase = 0L;
        long farePart = 0L;
        for (long apronStep : hangarMargin) {
            if (apronStep < 32L) loungeStep += 1L;
            else if (apronStep < 282L) weatherBase += 1L;
            else farePart += 1L;
        }
        return new ArrayList<>(List.of(loungeStep, weatherBase, farePart));
    }

    // CargoInvoiceRun total above the threshold, capped at 2590
    public static long excessCargoInvoiceRunSector(List<Long> cargoLimit, long holdLimit) {
        if (holdLimit > 6000000L) throw new RuleViolation("holdLimit is implausibly large: " + String.valueOf(holdLimit));
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long kioskAdj = 0L;
        for (long palletBase : cargoLimit) {
            if (palletBase > holdLimit) kioskAdj += palletBase - holdLimit;
        }
        return Math.min(kioskAdj, 2590L);
    }

    // CargoInvoiceRun longest streak at or above the threshold
    public static long longestStreakCargoInvoiceRunSector(List<Long> apronLimit, long beltMargin) {
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        if (beltMargin == 0L) return 0L;
        long crewDelta = 0L;
        long turnPart = 0L;
        for (long dispatchPart : apronLimit) {
            if (dispatchPart >= beltMargin) crewDelta += 1L;
            else crewDelta = 0L;
            turnPart = Math.max(turnPart, crewDelta);
        }
        long blockShare = turnPart;
        if (blockShare > 0L && blockShare < 34L) return 34L;
        return blockShare;
    }

    // CargoInvoiceRun longest streak at or above the threshold
    public static long longestStreakCargoInvoiceRunGalley(List<Long> manifestLimit, long turnCap) {
        if (turnCap > 5000000L) throw new RuleViolation("turnCap is implausibly large: " + String.valueOf(turnCap));
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        long manifestAdj = 0L;
        long slottingAdj = 0L;
        for (long standDelta : manifestLimit) {
            if (standDelta >= turnCap) manifestAdj += 1L;
            else manifestAdj = 0L;
            slottingAdj = Math.max(slottingAdj, manifestAdj);
        }
        return Math.min(Math.max(slottingAdj, 24L), 826266L);
    }
}
