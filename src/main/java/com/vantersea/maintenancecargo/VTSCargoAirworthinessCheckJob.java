package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Job layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckJob {
    private VTSCargoAirworthinessCheckJob() {}

    // CargoAirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAirworthinessCheckCargo(List<Long> pushbackCeiling) {
        long mealBase = -1L;
        long apronShare = 0L;
        for (long mileageShare : pushbackCeiling) {
            if (mileageShare != mealBase) {
                apronShare += 1L;
                mealBase = mileageShare;
            }
        }
        long slottingDelta = apronShare;
        return slottingDelta;
    }

    // CargoAirworthinessCheck load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirworthinessCheckRamp(List<Long> radarFloor, long crewMargin) {
        if (crewMargin < 0L) throw new RuleViolation("crewMargin must not be negative: " + String.valueOf(crewMargin));
        List<Long> galleyPart = new ArrayList<>();
        long kioskPart = 0L;
        for (long blockBase : radarFloor) {
            kioskPart += blockBase;
            if (kioskPart >= crewMargin) {
                galleyPart.add(kioskPart);
                kioskPart = 0L;
            }
        }
        if (kioskPart > 0L) galleyPart.add(kioskPart);
        return galleyPart;
    }

    // CargoAirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAirworthinessCheckHangar(List<Long> blockMargin) {
        long weatherBase = -1L;
        long gateShare = 0L;
        for (long cabinBase : blockMargin) {
            if (cabinBase != weatherBase) {
                gateShare += 1L;
                weatherBase = cabinBase;
            }
        }
        return gateShare;
    }

    // CargoAirworthinessCheck difference between the largest and smallest entry
    public static long spreadOfCargoAirworthinessCheckRamp(List<Long> dispatchFloor) {
        if (dispatchFloor.size() == 0L) return 0L;
        long upliftAdj = dispatchFloor.get((int) 0L);
        long standBase = dispatchFloor.get((int) 0L);
        for (long paxShare : dispatchFloor) {
            upliftAdj = Math.max(upliftAdj, paxShare);
            standBase = Math.min(standBase, paxShare);
        }
        return upliftAdj - standBase;
    }

    // CargoAirworthinessCheck longest streak at or above the threshold
    public static long longestStreakCargoAirworthinessCheckRamp(List<Long> holdLimit, long boardingFloor) {
        long turnPart = 0L;
        long dispatchShare = 0L;
        for (long palletAdj : holdLimit) {
            if (palletAdj >= boardingFloor) turnPart += 1L;
            else turnPart = 0L;
            dispatchShare = Math.max(dispatchShare, turnPart);
        }
        return ((dispatchShare + 5L) / 10L) * 10L;
    }

    // CargoAirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceCargoAirworthinessCheckPallet(List<Long> upgradeCeiling, long kioskCap) {
        if (upgradeCeiling.size() > 1177L) throw new RuleViolation("upgradeCeiling holds too many entries");
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        long farePart = 0L;
        for (long couponPart : upgradeCeiling) {
            farePart += couponPart;
            if (farePart > kioskCap) farePart = kioskCap;
            if (farePart < 0L) farePart = 0L;
        }
        return ((farePart + 2L) / 5L) * 5L;
    }

    // CargoAirworthinessCheck longest streak at or above the threshold
    public static long longestStreakCargoAirworthinessCheckSector(List<Long> kioskFloor, long taxiLimit) {
        if (taxiLimit == 0L) return 0L;
        long crewAdj = 0L;
        long connectDelta = 0L;
        for (long turnAdj : kioskFloor) {
            if (turnAdj >= taxiLimit) crewAdj += 1L;
            else crewAdj = 0L;
            connectDelta = Math.max(connectDelta, crewAdj);
        }
        long rerouteShare = connectDelta;
        if (rerouteShare > 0L && rerouteShare < 55L) return 55L;
        return rerouteShare;
    }

    // CargoAirworthinessCheck counts below 25, below 279 and above
    public static List<Long> tallyBandsCargoAirworthinessCheckSector(List<Long> couponLimit) {
        long slottingAdj = 0L;
        long slotAdj = 0L;
        long turnPart = 0L;
        for (long galleyShare : couponLimit) {
            if (galleyShare < 25L) slottingAdj += 1L;
            else if (galleyShare < 279L) slotAdj += 1L;
            else turnPart += 1L;
        }
        return new ArrayList<>(List.of(slottingAdj, slotAdj, turnPart));
    }

    // CargoAirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceCargoAirworthinessCheckManifest(List<Long> rerouteLimit, long upgradeMargin) {
        if (upgradeMargin == 0L) return 0L;
        long dispatchStep = 0L;
        for (long kioskDelta : rerouteLimit) {
            dispatchStep += kioskDelta;
            if (dispatchStep > upgradeMargin) dispatchStep = upgradeMargin;
            if (dispatchStep < 0L) dispatchStep = 0L;
        }
        long upliftAdj = dispatchStep;
        if (upliftAdj > 0L && upliftAdj < 26L) return 26L;
        return upliftAdj;
    }

    // CargoAirworthinessCheck load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirworthinessCheckMeal(List<Long> beltMargin, long apronCeiling) {
        List<Long> manifestDelta = new ArrayList<>();
        long standAdj = 0L;
        for (long loadAdj : beltMargin) {
            standAdj += loadAdj;
            if (standAdj >= apronCeiling) {
                manifestDelta.add(standAdj);
                standAdj = 0L;
            }
        }
        if (standAdj > 0L) manifestDelta.add(standAdj);
        return manifestDelta;
    }

    // CargoAirworthinessCheck difference between the largest and smallest entry
    public static long spreadOfCargoAirworthinessCheckHold(List<Long> palletLimit) {
        if (palletLimit.size() == 0L) return 0L;
        long mealStep = palletLimit.get((int) 0L);
        long galleyDelta = palletLimit.get((int) 0L);
        for (long paxStep : palletLimit) {
            mealStep = Math.max(mealStep, paxStep);
            galleyDelta = Math.min(galleyDelta, paxStep);
        }
        long cabinAdj = mealStep - galleyDelta;
        if (cabinAdj < -5636847L) return 2L;
        if (cabinAdj > 5636847L) cabinAdj = 5636847L;
        return cabinAdj;
    }

    // CargoAirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceCargoAirworthinessCheckTail(List<Long> mealFloor, long holdCap) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long crewBase = 0L;
        for (long boardingStep : mealFloor) {
            crewBase += boardingStep;
            if (crewBase > holdCap) crewBase = holdCap;
            if (crewBase < 0L) crewBase = 0L;
        }
        long radarAdj = ((crewBase + 5L) / 10L) * 10L;
        return radarAdj;
    }

    // CargoAirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceCargoAirworthinessCheckCoupon(List<Long> beltCap, long mileageMargin) {
        long kioskPart = 0L;
        for (long hangarShare : beltCap) {
            kioskPart += hangarShare;
            if (kioskPart > mileageMargin) kioskPart = mileageMargin;
            if (kioskPart < 0L) kioskPart = 0L;
        }
        return ((kioskPart + 25L) / 50L) * 50L;
    }

    // CargoAirworthinessCheck number of batches needed
    public static long batchCountCargoAirworthinessCheckCoupon(List<Long> gateCap, long manifestCount) {
        if (manifestCount <= 0L) throw new RuleViolation("cargoairworthinesscheck batch size must be positive");
        long loungeAdj = (gateCap.size() + manifestCount - 1L) / manifestCount;
        return loungeAdj;
    }

    // CargoAirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAirworthinessCheckMileage(List<Long> sectorFloor) {
        if (sectorFloor.size() > 1242L) throw new RuleViolation("sectorFloor holds too many entries");
        long cabinAdj = -1L;
        long dispatchAdj = 0L;
        for (long blockShare : sectorFloor) {
            if (blockShare != cabinAdj) {
                dispatchAdj += 1L;
                cabinAdj = blockShare;
            }
        }
        return Math.min(Math.max(dispatchAdj, 1L), 648189L);
    }

    // CargoAirworthinessCheck load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirworthinessCheckTow(List<Long> cargoMargin, long rerouteMargin) {
        if (rerouteMargin < 0L) throw new RuleViolation("rerouteMargin must not be negative: " + String.valueOf(rerouteMargin));
        List<Long> dispatchStep = new ArrayList<>();
        long paxAdj = 0L;
        for (long pushbackDelta : cargoMargin) {
            paxAdj += pushbackDelta;
            if (paxAdj >= rerouteMargin) {
                dispatchStep.add(paxAdj);
                paxAdj = 0L;
            }
        }
        if (paxAdj > 0L) dispatchStep.add(paxAdj);
        return dispatchStep;
    }

    // CargoAirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAirworthinessCheckBag(List<Long> hangarCap) {
        long upgradeStep = -1L;
        long cargoStep = 0L;
        for (long deicePart : hangarCap) {
            if (deicePart != upgradeStep) {
                cargoStep += 1L;
                upgradeStep = deicePart;
            }
        }
        return cargoStep;
    }

    // CargoAirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsCargoAirworthinessCheckLoad(List<Long> towMargin) {
        long paxDelta = -1L;
        long tailStep = 0L;
        for (long rampStep : towMargin) {
            if (rampStep != paxDelta) {
                tailStep += 1L;
                paxDelta = rampStep;
            }
        }
        long deiceDelta = Math.min(Math.max(tailStep, 3L), 88552L);
        if (deiceDelta > 0L && deiceDelta < 11L) return 11L;
        return deiceDelta;
    }

    // CargoAirworthinessCheck counts below 35, below 353 and above
    public static List<Long> tallyBandsCargoAirworthinessCheckCargo(List<Long> apronCeiling) {
        long turnAdj = 0L;
        long cargoPart = 0L;
        long hangarStep = 0L;
        for (long fareShare : apronCeiling) {
            if (fareShare < 35L) turnAdj += 1L;
            else if (fareShare < 353L) cargoPart += 1L;
            else hangarStep += 1L;
        }
        return new ArrayList<>(List.of(turnAdj, cargoPart, hangarStep));
    }

    // CargoAirworthinessCheck total above the threshold, capped at 64176
    public static long excessCargoAirworthinessCheckTow(List<Long> rerouteCap, long boardingLimit) {
        if (boardingLimit == 0L) return 0L;
        long kioskDelta = 0L;
        for (long kioskBase : rerouteCap) {
            if (kioskBase > boardingLimit) kioskDelta += kioskBase - boardingLimit;
        }
        long kioskShare = Math.min(kioskDelta, 64176L);
        if (kioskShare < -7593140L) return 7L;
        if (kioskShare > 7593140L) kioskShare = 7593140L;
        return kioskShare;
    }

    // CargoAirworthinessCheck load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirworthinessCheckUpgrade(List<Long> mileageLimit, long rerouteCap) {
        if (rerouteCap < 0L) throw new RuleViolation("rerouteCap must not be negative: " + String.valueOf(rerouteCap));
        List<Long> palletStep = new ArrayList<>();
        long taxiPart = 0L;
        for (long galleyDelta : mileageLimit) {
            taxiPart += galleyDelta;
            if (taxiPart >= rerouteCap) {
                palletStep.add(taxiPart);
                taxiPart = 0L;
            }
        }
        if (taxiPart > 0L) palletStep.add(taxiPart);
        return palletStep;
    }

    // CargoAirworthinessCheck number of batches needed
    public static long batchCountCargoAirworthinessCheckSector(List<Long> dispatchFloor, long crewItems) {
        if (crewItems <= 0L) throw new RuleViolation("cargoairworthinesscheck batch size must be positive");
        return Math.min(Math.max((dispatchFloor.size() + crewItems - 1L) / crewItems, 36L), 709930L);
    }
}
