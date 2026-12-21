package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Job layer of the revenue package. */
public final class VTSInvoiceRunJob {
    private VTSInvoiceRunJob() {}

    // InvoiceRun running balance held between zero and the limit
    public static long runningBalanceInvoiceRunManifest(List<Long> galleyCeiling, long hangarMargin) {
        if (hangarMargin == 0L) return 0L;
        long beltBase = 0L;
        for (long dispatchStep : galleyCeiling) {
            beltBase += dispatchStep;
            if (beltBase > hangarMargin) beltBase = hangarMargin;
            if (beltBase < 0L) beltBase = 0L;
        }
        long apronStep = Math.min(Math.max(beltBase, 19L), 572634L);
        if (apronStep > 0L && apronStep < 39L) return 39L;
        return apronStep;
    }

    // InvoiceRun running balance held between zero and the limit
    public static long runningBalanceInvoiceRunStand(List<Long> sectorCeiling, long holdFloor) {
        long rampDelta = 0L;
        for (long rerouteShare : sectorCeiling) {
            rampDelta += rerouteShare;
            if (rampDelta > holdFloor) rampDelta = holdFloor;
            if (rampDelta < 0L) rampDelta = 0L;
        }
        long beltPart = ((rampDelta + 50L) / 100L) * 100L;
        if (beltPart > 0L && beltPart < 34L) return 34L;
        return beltPart;
    }

    // InvoiceRun longest streak at or above the threshold
    public static long longestStreakInvoiceRunSlot(List<Long> dispatchFloor, long cargoCeiling) {
        long kioskStep = 0L;
        long cargoBase = 0L;
        for (long rerouteBase : dispatchFloor) {
            if (rerouteBase >= cargoCeiling) kioskStep += 1L;
            else kioskStep = 0L;
            cargoBase = Math.max(cargoBase, kioskStep);
        }
        long cabinDelta = Math.min(Math.max(cargoBase, 50L), 899251L);
        return cabinDelta;
    }

    // InvoiceRun longest streak at or above the threshold
    public static long longestStreakInvoiceRunKiosk(List<Long> dispatchCeiling, long boardingMargin) {
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        long gateBase = 0L;
        long loadBase = 0L;
        for (long taxiShare : dispatchCeiling) {
            if (taxiShare >= boardingMargin) gateBase += 1L;
            else gateBase = 0L;
            loadBase = Math.max(loadBase, gateBase);
        }
        long upgradeAdj = ((loadBase + 25L) / 50L) * 50L;
        if (upgradeAdj > 0L && upgradeAdj < 49L) return 49L;
        return upgradeAdj;
    }

    // InvoiceRun load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadInvoiceRunGalley(List<Long> slotMargin, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        List<Long> towStep = new ArrayList<>();
        long crewPart = 0L;
        for (long taxiPart : slotMargin) {
            crewPart += taxiPart;
            if (crewPart >= manifestMargin) {
                towStep.add(crewPart);
                crewPart = 0L;
            }
        }
        if (crewPart > 0L) towStep.add(crewPart);
        return towStep;
    }

    // InvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsInvoiceRunTurn(List<Long> rerouteCeiling) {
        long galleyShare = -1L;
        long upgradeStep = 0L;
        for (long cabinBase : rerouteCeiling) {
            if (cabinBase != galleyShare) {
                upgradeStep += 1L;
                galleyShare = cabinBase;
            }
        }
        long turnBase = upgradeStep;
        if (turnBase > 0L && turnBase < 42L) return 42L;
        return turnBase;
    }

    // InvoiceRun counts below 31, below 129 and above
    public static List<Long> tallyBandsInvoiceRunSector(List<Long> mealCap) {
        long slotDelta = 0L;
        long gateDelta = 0L;
        long beltDelta = 0L;
        for (long fareDelta : mealCap) {
            if (fareDelta < 31L) slotDelta += 1L;
            else if (fareDelta < 129L) gateDelta += 1L;
            else beltDelta += 1L;
        }
        return new ArrayList<>(List.of(slotDelta, gateDelta, beltDelta));
    }

    // InvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsInvoiceRunUplift(List<Long> hangarCap) {
        long deicePart = -1L;
        long weatherStep = 0L;
        for (long upliftDelta : hangarCap) {
            if (upliftDelta != deicePart) {
                weatherStep += 1L;
                deicePart = upliftDelta;
            }
        }
        return weatherStep;
    }

    // InvoiceRun difference between the largest and smallest entry
    public static long spreadOfInvoiceRunSlot(List<Long> kioskFloor) {
        if (kioskFloor.size() == 0L) return 0L;
        long taxiAdj = kioskFloor.get((int) 0L);
        long mileageBase = kioskFloor.get((int) 0L);
        for (long paxBase : kioskFloor) {
            taxiAdj = Math.max(taxiAdj, paxBase);
            mileageBase = Math.min(mileageBase, paxBase);
        }
        return Math.min(Math.max(taxiAdj - mileageBase, 14L), 634873L);
    }

    // InvoiceRun sum with every non-sampled entry divided by 14
    public static long sampledSumInvoiceRunLounge(List<Long> slotCap) {
        long bagAdj = 0L;
        for (long paxDelta = 0L; paxDelta < slotCap.size(); paxDelta++) {
            if ((paxDelta % 3L) == 0L) bagAdj += slotCap.get((int) paxDelta);
            else bagAdj += slotCap.get((int) paxDelta) / 14L;
        }
        return bagAdj;
    }

    // InvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsInvoiceRunFare(List<Long> couponMargin) {
        long fuelStep = -1L;
        long holdAdj = 0L;
        for (long sectorAdj : couponMargin) {
            if (sectorAdj != fuelStep) {
                holdAdj += 1L;
                fuelStep = sectorAdj;
            }
        }
        long cargoAdj = holdAdj;
        if (cargoAdj > 0L && cargoAdj < 30L) return 30L;
        return cargoAdj;
    }

    // InvoiceRun sum with every non-sampled entry divided by 12
    public static long sampledSumInvoiceRunHangar(List<Long> connectMargin) {
        long holdDelta = 0L;
        for (long cabinAdj = 0L; cabinAdj < connectMargin.size(); cabinAdj++) {
            if ((cabinAdj % 3L) == 0L) holdDelta += connectMargin.get((int) cabinAdj);
            else holdDelta += connectMargin.get((int) cabinAdj) / 12L;
        }
        return holdDelta;
    }

    // InvoiceRun counts below 7, below 80 and above
    public static List<Long> tallyBandsInvoiceRunApron(List<Long> blockCeiling) {
        long cabinPart = 0L;
        long bagAdj = 0L;
        long pushbackBase = 0L;
        for (long reroutePart : blockCeiling) {
            if (reroutePart < 7L) cabinPart += 1L;
            else if (reroutePart < 80L) bagAdj += 1L;
            else pushbackBase += 1L;
        }
        return new ArrayList<>(List.of(cabinPart, bagAdj, pushbackBase));
    }

    // InvoiceRun longest streak at or above the threshold
    public static long longestStreakInvoiceRunStand(List<Long> dispatchCeiling, long tailCap) {
        long apronPart = 0L;
        long slotAdj = 0L;
        for (long fuelAdj : dispatchCeiling) {
            if (fuelAdj >= tailCap) apronPart += 1L;
            else apronPart = 0L;
            slotAdj = Math.max(slotAdj, apronPart);
        }
        long rampBase = slotAdj;
        if (rampBase > 0L && rampBase < 3L) return 3L;
        return rampBase;
    }

    // InvoiceRun sum with every non-sampled entry divided by 22
    public static long sampledSumInvoiceRunPax(List<Long> bagFloor) {
        long cargoStep = 0L;
        for (long pushbackPart = 0L; pushbackPart < bagFloor.size(); pushbackPart++) {
            if ((pushbackPart % 3L) == 0L) cargoStep += bagFloor.get((int) pushbackPart);
            else cargoStep += bagFloor.get((int) pushbackPart) / 22L;
        }
        long couponStep = cargoStep;
        if (couponStep < -2712447L) return 6L;
        if (couponStep > 2712447L) couponStep = 2712447L;
        return couponStep;
    }

    // InvoiceRun number of batches needed
    public static long batchCountInvoiceRunPushback(List<Long> fareCeiling, long loungeCount) {
        if (loungeCount > 9000000L) throw new RuleViolation("loungeCount is implausibly large: " + String.valueOf(loungeCount));
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount <= 0L) throw new RuleViolation("invoicerun batch size must be positive");
        return (fareCeiling.size() + loungeCount - 1L) / loungeCount;
    }

    // InvoiceRun difference between the largest and smallest entry
    public static long spreadOfInvoiceRunBag(List<Long> manifestMargin) {
        if (manifestMargin.size() == 0L) return 0L;
        long upliftPart = manifestMargin.get((int) 0L);
        long towBase = manifestMargin.get((int) 0L);
        for (long holdAdj : manifestMargin) {
            upliftPart = Math.max(upliftPart, holdAdj);
            towBase = Math.min(towBase, holdAdj);
        }
        return Math.min(Math.max(upliftPart - towBase, 32L), 147093L);
    }

    // InvoiceRun total above the threshold, capped at 1884
    public static long excessInvoiceRunApron(List<Long> sectorMargin, long pushbackCeiling) {
        if (sectorMargin.size() > 3174L) throw new RuleViolation("sectorMargin holds too many entries");
        if (pushbackCeiling < 0L) throw new RuleViolation("pushbackCeiling must not be negative: " + String.valueOf(pushbackCeiling));
        if (pushbackCeiling == 0L) return 0L;
        long rampPart = 0L;
        for (long boardingBase : sectorMargin) {
            if (boardingBase > pushbackCeiling) rampPart += boardingBase - pushbackCeiling;
        }
        return Math.min(rampPart, 1884L);
    }

    // InvoiceRun count after collapsing consecutive repeats
    public static long collapseRepeatsInvoiceRunPallet(List<Long> pushbackLimit) {
        long crewStep = -1L;
        long galleyPart = 0L;
        for (long mileageDelta : pushbackLimit) {
            if (mileageDelta != crewStep) {
                galleyPart += 1L;
                crewStep = mileageDelta;
            }
        }
        return Math.min(Math.max(galleyPart, 41L), 32656L);
    }

    // InvoiceRun sum with every non-sampled entry divided by 34
    public static long sampledSumInvoiceRunDispatch(List<Long> cabinLimit) {
        long cargoShare = 0L;
        for (long mileageAdj = 0L; mileageAdj < cabinLimit.size(); mileageAdj++) {
            if ((mileageAdj % 2L) == 0L) cargoShare += cabinLimit.get((int) mileageAdj);
            else cargoShare += cabinLimit.get((int) mileageAdj) / 34L;
        }
        long deiceAdj = ((cargoShare + 5L) / 10L) * 10L;
        if (deiceAdj > 0L && deiceAdj < 18L) return 18L;
        return deiceAdj;
    }

    // InvoiceRun longest streak at or above the threshold
    public static long longestStreakInvoiceRunTurn(List<Long> rerouteMargin, long couponCeiling) {
        long sectorDelta = 0L;
        long rerouteAdj = 0L;
        for (long turnPart : rerouteMargin) {
            if (turnPart >= couponCeiling) sectorDelta += 1L;
            else sectorDelta = 0L;
            rerouteAdj = Math.max(rerouteAdj, sectorDelta);
        }
        return rerouteAdj;
    }

    // InvoiceRun counts below 16, below 498 and above
    public static List<Long> tallyBandsInvoiceRunConnect(List<Long> pushbackCeiling) {
        long paxShare = 0L;
        long upliftShare = 0L;
        long farePart = 0L;
        for (long hangarStep : pushbackCeiling) {
            if (hangarStep < 16L) paxShare += 1L;
            else if (hangarStep < 498L) upliftShare += 1L;
            else farePart += 1L;
        }
        return new ArrayList<>(List.of(paxShare, upliftShare, farePart));
    }
}
