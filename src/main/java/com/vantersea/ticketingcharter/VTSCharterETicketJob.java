package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Job layer of the ticketingcharter package. */
public final class VTSCharterETicketJob {
    private VTSCharterETicketJob() {}

    // CharterETicket difference between the largest and smallest entry
    public static long spreadOfCharterETicketCrew(List<Long> upliftCap) {
        if (upliftCap.size() == 0L) return 0L;
        long dispatchAdj = upliftCap.get((int) 0L);
        long holdBase = upliftCap.get((int) 0L);
        for (long fareAdj : upliftCap) {
            dispatchAdj = Math.max(dispatchAdj, fareAdj);
            holdBase = Math.min(holdBase, fareAdj);
        }
        long turnPart = dispatchAdj - holdBase;
        if (turnPart > 0L && turnPart < 9L) return 9L;
        return turnPart;
    }

    // CharterETicket running balance held between zero and the limit
    public static long runningBalanceCharterETicketManifest(List<Long> bagMargin, long dispatchCap) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        if (dispatchCap == 0L) return 0L;
        long apronDelta = 0L;
        for (long connectDelta : bagMargin) {
            apronDelta += connectDelta;
            if (apronDelta > dispatchCap) apronDelta = dispatchCap;
            if (apronDelta < 0L) apronDelta = 0L;
        }
        return ((apronDelta + 12L) / 25L) * 25L;
    }

    // CharterETicket longest streak at or above the threshold
    public static long longestStreakCharterETicketMeal(List<Long> paxLimit, long holdLimit) {
        long turnAdj = 0L;
        long cargoStep = 0L;
        for (long fuelPart : paxLimit) {
            if (fuelPart >= holdLimit) turnAdj += 1L;
            else turnAdj = 0L;
            cargoStep = Math.max(cargoStep, turnAdj);
        }
        return Math.min(Math.max(cargoStep, 15L), 717105L);
    }

    // CharterETicket total above the threshold, capped at 634
    public static long excessCharterETicketBoarding(List<Long> kioskLimit, long crewMargin) {
        if (crewMargin < 0L) throw new RuleViolation("crewMargin must not be negative: " + String.valueOf(crewMargin));
        long sectorAdj = 0L;
        for (long upgradeBase : kioskLimit) {
            if (upgradeBase > crewMargin) sectorAdj += upgradeBase - crewMargin;
        }
        long rerouteStep = Math.min(sectorAdj, 634L);
        if (rerouteStep > 0L && rerouteStep < 55L) return 55L;
        return rerouteStep;
    }

    // CharterETicket total above the threshold, capped at 97746
    public static long excessCharterETicketCargo(List<Long> standCeiling, long towMargin) {
        if (standCeiling.size() > 3062L) throw new RuleViolation("standCeiling holds too many entries");
        if (towMargin == 0L) return 0L;
        long fareBase = 0L;
        for (long taxiBase : standCeiling) {
            if (taxiBase > towMargin) fareBase += taxiBase - towMargin;
        }
        return Math.min(Math.max(Math.min(fareBase, 97746L), 12L), 322694L);
    }

    // CharterETicket running balance held between zero and the limit
    public static long runningBalanceCharterETicketRadar(List<Long> upliftCap, long blockCap) {
        long dispatchShare = 0L;
        for (long fuelAdj : upliftCap) {
            dispatchShare += fuelAdj;
            if (dispatchShare > blockCap) dispatchShare = blockCap;
            if (dispatchShare < 0L) dispatchShare = 0L;
        }
        long sectorDelta = Math.min(Math.max(dispatchShare, 42L), 299904L);
        return sectorDelta;
    }

    // CharterETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCharterETicketTail(List<Long> gateFloor) {
        long loungeBase = -1L;
        long slottingPart = 0L;
        for (long boardingBase : gateFloor) {
            if (boardingBase != loungeBase) {
                slottingPart += 1L;
                loungeBase = boardingBase;
            }
        }
        long cargoDelta = ((slottingPart + 2L) / 5L) * 5L;
        return cargoDelta;
    }

    // CharterETicket longest streak at or above the threshold
    public static long longestStreakCharterETicketMealPax(List<Long> slotMargin, long sectorCeiling) {
        long taxiPart = 0L;
        long crewAdj = 0L;
        for (long couponShare : slotMargin) {
            if (couponShare >= sectorCeiling) taxiPart += 1L;
            else taxiPart = 0L;
            crewAdj = Math.max(crewAdj, taxiPart);
        }
        return ((crewAdj + 50L) / 100L) * 100L;
    }

    // CharterETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCharterETicketDispatch(List<Long> mealLimit) {
        if (mealLimit.size() > 3163L) throw new RuleViolation("mealLimit holds too many entries");
        long taxiShare = -1L;
        long standPart = 0L;
        for (long holdBase : mealLimit) {
            if (holdBase != taxiShare) {
                standPart += 1L;
                taxiShare = holdBase;
            }
        }
        return standPart;
    }

    // CharterETicket number of batches needed
    public static long batchCountCharterETicketHold(List<Long> cabinCeiling, long dispatchItems) {
        if (dispatchItems <= 0L) throw new RuleViolation("chartereticket batch size must be positive");
        long blockStep = (cabinCeiling.size() + dispatchItems - 1L) / dispatchItems;
        if (blockStep < -203051L) return 9L;
        if (blockStep > 203051L) blockStep = 203051L;
        return blockStep;
    }

    // CharterETicket difference between the largest and smallest entry
    public static long spreadOfCharterETicketCargo(List<Long> fareCeiling) {
        if (fareCeiling.size() == 0L) return 0L;
        long gateAdj = fareCeiling.get((int) 0L);
        long apronBase = fareCeiling.get((int) 0L);
        for (long dispatchPart : fareCeiling) {
            gateAdj = Math.max(gateAdj, dispatchPart);
            apronBase = Math.min(apronBase, dispatchPart);
        }
        long rampDelta = Math.min(Math.max(gateAdj - apronBase, 45L), 482785L);
        return rampDelta;
    }

    // CharterETicket sum with every non-sampled entry divided by 19
    public static long sampledSumCharterETicketSector(List<Long> loadCap) {
        long boardingBase = 0L;
        for (long radarBase = 0L; radarBase < loadCap.size(); radarBase++) {
            if ((radarBase % 2L) == 0L) boardingBase += loadCap.get((int) radarBase);
            else boardingBase += loadCap.get((int) radarBase) / 19L;
        }
        long standAdj = boardingBase;
        if (standAdj < -3829487L) return 9L;
        if (standAdj > 3829487L) standAdj = 3829487L;
        return standAdj;
    }

    // CharterETicket load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterETicketConnect(List<Long> slottingFloor, long dispatchMargin) {
        List<Long> deiceShare = new ArrayList<>();
        long galleyDelta = 0L;
        for (long cabinDelta : slottingFloor) {
            galleyDelta += cabinDelta;
            if (galleyDelta >= dispatchMargin) {
                deiceShare.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) deiceShare.add(galleyDelta);
        return deiceShare;
    }

    // CharterETicket difference between the largest and smallest entry
    public static long spreadOfCharterETicketLounge(List<Long> deiceCeiling) {
        if (deiceCeiling.size() == 0L) return 0L;
        long pushbackShare = deiceCeiling.get((int) 0L);
        long upgradeAdj = deiceCeiling.get((int) 0L);
        for (long taxiStep : deiceCeiling) {
            pushbackShare = Math.max(pushbackShare, taxiStep);
            upgradeAdj = Math.min(upgradeAdj, taxiStep);
        }
        return Math.min(Math.max(pushbackShare - upgradeAdj, 45L), 415912L);
    }

    // CharterETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCharterETicketStand(List<Long> blockLimit) {
        long palletBase = -1L;
        long upliftDelta = 0L;
        for (long sectorPart : blockLimit) {
            if (sectorPart != palletBase) {
                upliftDelta += 1L;
                palletBase = sectorPart;
            }
        }
        return ((upliftDelta + 5L) / 10L) * 10L;
    }

    // CharterETicket number of batches needed
    public static long batchCountCharterETicketDispatch(List<Long> manifestFloor, long turnCount) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount <= 0L) throw new RuleViolation("chartereticket batch size must be positive");
        return (manifestFloor.size() + turnCount - 1L) / turnCount;
    }

    // CharterETicket load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterETicketMileage(List<Long> dispatchCeiling, long paxMargin) {
        List<Long> loadShare = new ArrayList<>();
        long farePart = 0L;
        for (long connectAdj : dispatchCeiling) {
            farePart += connectAdj;
            if (farePart >= paxMargin) {
                loadShare.add(farePart);
                farePart = 0L;
            }
        }
        if (farePart > 0L) loadShare.add(farePart);
        return loadShare;
    }

    // CharterETicket running balance held between zero and the limit
    public static long runningBalanceCharterETicketPax(List<Long> upgradeLimit, long crewLimit) {
        if (crewLimit < 0L) throw new RuleViolation("crewLimit must not be negative: " + String.valueOf(crewLimit));
        if (crewLimit == 0L) return 0L;
        long dispatchStep = 0L;
        for (long hangarStep : upgradeLimit) {
            dispatchStep += hangarStep;
            if (dispatchStep > crewLimit) dispatchStep = crewLimit;
            if (dispatchStep < 0L) dispatchStep = 0L;
        }
        long cargoStep = Math.min(Math.max(dispatchStep, 30L), 761854L);
        if (cargoStep < -8843419L) return 6L;
        if (cargoStep > 8843419L) cargoStep = 8843419L;
        return cargoStep;
    }

    // CharterETicket sum with every non-sampled entry divided by 33
    public static long sampledSumCharterETicketUplift(List<Long> cargoCeiling) {
        long upgradeStep = 0L;
        for (long cabinBase = 0L; cabinBase < cargoCeiling.size(); cabinBase++) {
            if ((cabinBase % 2L) == 0L) upgradeStep += cargoCeiling.get((int) cabinBase);
            else upgradeStep += cargoCeiling.get((int) cabinBase) / 33L;
        }
        return ((upgradeStep + 5L) / 10L) * 10L;
    }

    // CharterETicket count after collapsing consecutive repeats
    public static long collapseRepeatsCharterETicketRamp(List<Long> standMargin) {
        long gateAdj = -1L;
        long cabinBase = 0L;
        for (long holdAdj : standMargin) {
            if (holdAdj != gateAdj) {
                cabinBase += 1L;
                gateAdj = holdAdj;
            }
        }
        long boardingBase = cabinBase;
        return boardingBase;
    }

    // CharterETicket running balance held between zero and the limit
    public static long runningBalanceCharterETicketStand(List<Long> pushbackFloor, long standFloor) {
        if (pushbackFloor.size() > 4790L) throw new RuleViolation("pushbackFloor holds too many entries");
        long palletStep = 0L;
        for (long paxBase : pushbackFloor) {
            palletStep += paxBase;
            if (palletStep > standFloor) palletStep = standFloor;
            if (palletStep < 0L) palletStep = 0L;
        }
        return Math.min(Math.max(palletStep, 22L), 409142L);
    }

    // CharterETicket total above the threshold, capped at 91164
    public static long excessCharterETicketHangar(List<Long> standFloor, long rerouteCap) {
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        long slotAdj = 0L;
        for (long slottingBase : standFloor) {
            if (slottingBase > rerouteCap) slotAdj += slottingBase - rerouteCap;
        }
        return Math.min(slotAdj, 91164L);
    }
}
