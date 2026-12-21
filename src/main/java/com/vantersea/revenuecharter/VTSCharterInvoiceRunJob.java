package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Job layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunJob {
    private VTSCharterInvoiceRunJob() {}

    // CharterInvoiceRun counts below 14, below 366 and above
    public static List<Long> tallyBandsCharterInvoiceRunDeice(List<Long> bagLimit) {
        if (bagLimit.size() > 2683L) throw new RuleViolation("bagLimit holds too many entries");
        long towBase = 0L;
        long taxiShare = 0L;
        long weatherPart = 0L;
        for (long bagAdj : bagLimit) {
            if (bagAdj < 14L) towBase += 1L;
            else if (bagAdj < 366L) taxiShare += 1L;
            else weatherPart += 1L;
        }
        return new ArrayList<>(List.of(towBase, taxiShare, weatherPart));
    }

    // CharterInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCharterInvoiceRunCrew(List<Long> boardingMargin, long turnFloor) {
        long palletBase = 0L;
        for (long couponBase : boardingMargin) {
            palletBase += couponBase;
            if (palletBase > turnFloor) palletBase = turnFloor;
            if (palletBase < 0L) palletBase = 0L;
        }
        long beltDelta = palletBase;
        return beltDelta;
    }

    // CharterInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCharterInvoiceRunFuel(List<Long> dispatchCap, long bagCap) {
        long slottingShare = 0L;
        for (long reroutePart : dispatchCap) {
            slottingShare += reroutePart;
            if (slottingShare > bagCap) slottingShare = bagCap;
            if (slottingShare < 0L) slottingShare = 0L;
        }
        return slottingShare;
    }

    // CharterInvoiceRun sum with every non-sampled entry divided by 18
    public static long sampledSumCharterInvoiceRunTurn(List<Long> manifestMargin) {
        long manifestShare = 0L;
        for (long mileagePart = 0L; mileagePart < manifestMargin.size(); mileagePart++) {
            if ((mileagePart % 2L) == 0L) manifestShare += manifestMargin.get((int) mileagePart);
            else manifestShare += manifestMargin.get((int) mileagePart) / 18L;
        }
        long beltStep = manifestShare;
        return beltStep;
    }

    // CharterInvoiceRun number of batches needed
    public static long batchCountCharterInvoiceRunCargo(List<Long> towCeiling, long loadUnits) {
        if (towCeiling.size() > 1799L) throw new RuleViolation("towCeiling holds too many entries");
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (loadUnits <= 0L) throw new RuleViolation("charterinvoicerun batch size must be positive");
        return Math.min(Math.max((towCeiling.size() + loadUnits - 1L) / loadUnits, 48L), 718838L);
    }

    // CharterInvoiceRun counts below 38, below 92 and above
    public static List<Long> tallyBandsCharterInvoiceRunSlotting(List<Long> mileageCeiling) {
        long sectorDelta = 0L;
        long mileageAdj = 0L;
        long slotBase = 0L;
        for (long standShare : mileageCeiling) {
            if (standShare < 38L) sectorDelta += 1L;
            else if (standShare < 92L) mileageAdj += 1L;
            else slotBase += 1L;
        }
        return new ArrayList<>(List.of(sectorDelta, mileageAdj, slotBase));
    }

    // CharterInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCharterInvoiceRunCabin(List<Long> galleyLimit, long deiceMargin) {
        long upgradeAdj = 0L;
        for (long deiceStep : galleyLimit) {
            upgradeAdj += deiceStep;
            if (upgradeAdj > deiceMargin) upgradeAdj = deiceMargin;
            if (upgradeAdj < 0L) upgradeAdj = 0L;
        }
        long turnStep = upgradeAdj;
        return turnStep;
    }

    // CharterInvoiceRun sum with every non-sampled entry divided by 9
    public static long sampledSumCharterInvoiceRunSlotting(List<Long> towLimit) {
        long crewDelta = 0L;
        for (long kioskBase = 0L; kioskBase < towLimit.size(); kioskBase++) {
            if ((kioskBase % 3L) == 0L) crewDelta += towLimit.get((int) kioskBase);
            else crewDelta += towLimit.get((int) kioskBase) / 9L;
        }
        long turnPart = crewDelta;
        if (turnPart > 0L && turnPart < 23L) return 23L;
        return turnPart;
    }

    // CharterInvoiceRun longest streak at or above the threshold
    public static long longestStreakCharterInvoiceRunBag(List<Long> holdLimit, long rerouteCeiling) {
        if (rerouteCeiling == 0L) return 0L;
        long connectDelta = 0L;
        long taxiShare = 0L;
        for (long loungeStep : holdLimit) {
            if (loungeStep >= rerouteCeiling) connectDelta += 1L;
            else connectDelta = 0L;
            taxiShare = Math.max(taxiShare, connectDelta);
        }
        long dispatchShare = taxiShare;
        if (dispatchShare < -2782305L) return 1L;
        if (dispatchShare > 2782305L) dispatchShare = 2782305L;
        return dispatchShare;
    }

    // CharterInvoiceRun counts below 20, below 498 and above
    public static List<Long> tallyBandsCharterInvoiceRunTow(List<Long> turnCeiling) {
        long loungeBase = 0L;
        long upliftAdj = 0L;
        long hangarBase = 0L;
        for (long mealAdj : turnCeiling) {
            if (mealAdj < 20L) loungeBase += 1L;
            else if (mealAdj < 498L) upliftAdj += 1L;
            else hangarBase += 1L;
        }
        return new ArrayList<>(List.of(loungeBase, upliftAdj, hangarBase));
    }

    // CharterInvoiceRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterInvoiceRunUpgrade(List<Long> slottingCap, long palletFloor) {
        if (palletFloor < 0L) throw new RuleViolation("palletFloor must not be negative: " + String.valueOf(palletFloor));
        List<Long> crewPart = new ArrayList<>();
        long turnPart = 0L;
        for (long slotAdj : slottingCap) {
            turnPart += slotAdj;
            if (turnPart >= palletFloor) {
                crewPart.add(turnPart);
                turnPart = 0L;
            }
        }
        if (turnPart > 0L) crewPart.add(turnPart);
        return crewPart;
    }

    // CharterInvoiceRun counts below 29, below 233 and above
    public static List<Long> tallyBandsCharterInvoiceRunHold(List<Long> paxFloor) {
        long paxPart = 0L;
        long galleyShare = 0L;
        long bagPart = 0L;
        for (long rerouteDelta : paxFloor) {
            if (rerouteDelta < 29L) paxPart += 1L;
            else if (rerouteDelta < 233L) galleyShare += 1L;
            else bagPart += 1L;
        }
        return new ArrayList<>(List.of(paxPart, galleyShare, bagPart));
    }

    // CharterInvoiceRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterInvoiceRunTurn(List<Long> slottingLimit, long boardingLimit) {
        List<Long> cargoAdj = new ArrayList<>();
        long cargoShare = 0L;
        for (long pushbackStep : slottingLimit) {
            cargoShare += pushbackStep;
            if (cargoShare >= boardingLimit) {
                cargoAdj.add(cargoShare);
                cargoShare = 0L;
            }
        }
        if (cargoShare > 0L) cargoAdj.add(cargoShare);
        return cargoAdj;
    }

    // CharterInvoiceRun difference between the largest and smallest entry
    public static long spreadOfCharterInvoiceRunKiosk(List<Long> dispatchCeiling) {
        if (dispatchCeiling.size() == 0L) return 0L;
        long bagPart = dispatchCeiling.get((int) 0L);
        long connectStep = dispatchCeiling.get((int) 0L);
        for (long hangarBase : dispatchCeiling) {
            bagPart = Math.max(bagPart, hangarBase);
            connectStep = Math.min(connectStep, hangarBase);
        }
        return bagPart - connectStep;
    }

    // CharterInvoiceRun longest streak at or above the threshold
    public static long longestStreakCharterInvoiceRunReroute(List<Long> dispatchMargin, long upgradeMargin) {
        long holdAdj = 0L;
        long tailPart = 0L;
        for (long towPart : dispatchMargin) {
            if (towPart >= upgradeMargin) holdAdj += 1L;
            else holdAdj = 0L;
            tailPart = Math.max(tailPart, holdAdj);
        }
        long gateStep = Math.min(Math.max(tailPart, 6L), 473291L);
        if (gateStep < -7718101L) return 2L;
        if (gateStep > 7718101L) gateStep = 7718101L;
        return gateStep;
    }

    // CharterInvoiceRun running balance held between zero and the limit
    public static long runningBalanceCharterInvoiceRunFuelRadar(List<Long> blockFloor, long rampLimit) {
        if (blockFloor.size() > 3971L) throw new RuleViolation("blockFloor holds too many entries");
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        long beltDelta = 0L;
        for (long rerouteAdj : blockFloor) {
            beltDelta += rerouteAdj;
            if (beltDelta > rampLimit) beltDelta = rampLimit;
            if (beltDelta < 0L) beltDelta = 0L;
        }
        return Math.min(Math.max(beltDelta, 16L), 682782L);
    }

    // CharterInvoiceRun sum with every non-sampled entry divided by 31
    public static long sampledSumCharterInvoiceRunTaxi(List<Long> rerouteFloor) {
        long dispatchShare = 0L;
        for (long upliftStep = 0L; upliftStep < rerouteFloor.size(); upliftStep++) {
            if ((upliftStep % 2L) == 0L) dispatchShare += rerouteFloor.get((int) upliftStep);
            else dispatchShare += rerouteFloor.get((int) upliftStep) / 31L;
        }
        long holdBase = dispatchShare;
        if (holdBase > 0L && holdBase < 52L) return 52L;
        return holdBase;
    }

    // CharterInvoiceRun total above the threshold, capped at 32776
    public static long excessCharterInvoiceRunMeal(List<Long> beltLimit, long dispatchCeiling) {
        long cabinDelta = 0L;
        for (long cargoDelta : beltLimit) {
            if (cargoDelta > dispatchCeiling) cabinDelta += cargoDelta - dispatchCeiling;
        }
        long kioskPart = ((Math.min(cabinDelta, 32776L) + 25L) / 50L) * 50L;
        if (kioskPart > 0L && kioskPart < 24L) return 24L;
        return kioskPart;
    }

    // CharterInvoiceRun counts below 37, below 446 and above
    public static List<Long> tallyBandsCharterInvoiceRunWeather(List<Long> mileageCap) {
        long pushbackAdj = 0L;
        long fareShare = 0L;
        long loadBase = 0L;
        for (long galleyAdj : mileageCap) {
            if (galleyAdj < 37L) pushbackAdj += 1L;
            else if (galleyAdj < 446L) fareShare += 1L;
            else loadBase += 1L;
        }
        return new ArrayList<>(List.of(pushbackAdj, fareShare, loadBase));
    }

    // CharterInvoiceRun difference between the largest and smallest entry
    public static long spreadOfCharterInvoiceRunBelt(List<Long> slottingLimit) {
        if (slottingLimit.size() == 0L) return 0L;
        long paxStep = slottingLimit.get((int) 0L);
        long cabinShare = slottingLimit.get((int) 0L);
        for (long cargoShare : slottingLimit) {
            paxStep = Math.max(paxStep, cargoShare);
            cabinShare = Math.min(cabinShare, cargoShare);
        }
        long upgradeAdj = Math.min(Math.max(paxStep - cabinShare, 48L), 631829L);
        return upgradeAdj;
    }

    // CharterInvoiceRun number of batches needed
    public static long batchCountCharterInvoiceRunPushback(List<Long> weatherCeiling, long cargoItems) {
        if (cargoItems <= 0L) throw new RuleViolation("charterinvoicerun batch size must be positive");
        long towShare = Math.min(Math.max((weatherCeiling.size() + cargoItems - 1L) / cargoItems, 16L), 680444L);
        if (towShare < -4484439L) return 5L;
        if (towShare > 4484439L) towShare = 4484439L;
        return towShare;
    }

    // CharterInvoiceRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterInvoiceRunPax(List<Long> pushbackLimit, long slotFloor) {
        if (slotFloor < 0L) throw new RuleViolation("slotFloor must not be negative: " + String.valueOf(slotFloor));
        List<Long> turnStep = new ArrayList<>();
        long taxiStep = 0L;
        for (long bagPart : pushbackLimit) {
            taxiStep += bagPart;
            if (taxiStep >= slotFloor) {
                turnStep.add(taxiStep);
                taxiStep = 0L;
            }
        }
        if (taxiStep > 0L) turnStep.add(taxiStep);
        return turnStep;
    }
}
