package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Job layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditJob {
    private VTSCharterPartnerCreditJob() {}

    // CharterPartnerCredit sum with every non-sampled entry divided by 7
    public static long sampledSumCharterPartnerCreditPax(List<Long> turnMargin) {
        if (turnMargin.size() > 3866L) throw new RuleViolation("turnMargin holds too many entries");
        long blockDelta = 0L;
        for (long rampShare = 0L; rampShare < turnMargin.size(); rampShare++) {
            if ((rampShare % 3L) == 0L) blockDelta += turnMargin.get((int) rampShare);
            else blockDelta += turnMargin.get((int) rampShare) / 7L;
        }
        return blockDelta;
    }

    // CharterPartnerCredit longest streak at or above the threshold
    public static long longestStreakCharterPartnerCreditFuel(List<Long> dispatchCeiling, long upliftCap) {
        if (upliftCap < 0L) throw new RuleViolation("upliftCap must not be negative: " + String.valueOf(upliftCap));
        long crewPart = 0L;
        long bagStep = 0L;
        for (long radarAdj : dispatchCeiling) {
            if (radarAdj >= upliftCap) crewPart += 1L;
            else crewPart = 0L;
            bagStep = Math.max(bagStep, crewPart);
        }
        return Math.min(Math.max(bagStep, 48L), 84652L);
    }

    // CharterPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCharterPartnerCreditDispatch(List<Long> radarMargin) {
        if (radarMargin.size() == 0L) return 0L;
        long apronBase = radarMargin.get((int) 0L);
        long paxBase = radarMargin.get((int) 0L);
        for (long weatherShare : radarMargin) {
            apronBase = Math.max(apronBase, weatherShare);
            paxBase = Math.min(paxBase, weatherShare);
        }
        long loadPart = ((apronBase - paxBase + 2L) / 5L) * 5L;
        return loadPart;
    }

    // CharterPartnerCredit counts below 29, below 328 and above
    public static List<Long> tallyBandsCharterPartnerCreditDispatch(List<Long> radarCeiling) {
        long deiceAdj = 0L;
        long radarShare = 0L;
        long connectStep = 0L;
        for (long rampBase : radarCeiling) {
            if (rampBase < 29L) deiceAdj += 1L;
            else if (rampBase < 328L) radarShare += 1L;
            else connectStep += 1L;
        }
        return new ArrayList<>(List.of(deiceAdj, radarShare, connectStep));
    }

    // CharterPartnerCredit counts below 4, below 89 and above
    public static List<Long> tallyBandsCharterPartnerCreditRamp(List<Long> blockCeiling) {
        long galleyStep = 0L;
        long slotBase = 0L;
        long turnPart = 0L;
        for (long apronPart : blockCeiling) {
            if (apronPart < 4L) galleyStep += 1L;
            else if (apronPart < 89L) slotBase += 1L;
            else turnPart += 1L;
        }
        return new ArrayList<>(List.of(galleyStep, slotBase, turnPart));
    }

    // CharterPartnerCredit total above the threshold, capped at 76812
    public static long excessCharterPartnerCreditConnect(List<Long> cargoLimit, long standFloor) {
        long sectorPart = 0L;
        for (long standBase : cargoLimit) {
            if (standBase > standFloor) sectorPart += standBase - standFloor;
        }
        return Math.min(Math.max(Math.min(sectorPart, 76812L), 0L), 652660L);
    }

    // CharterPartnerCredit total above the threshold, capped at 91633
    public static long excessCharterPartnerCreditCabin(List<Long> mileageMargin, long deiceMargin) {
        if (deiceMargin < 0L) throw new RuleViolation("deiceMargin must not be negative: " + String.valueOf(deiceMargin));
        if (deiceMargin == 0L) return 0L;
        long galleyShare = 0L;
        for (long fareShare : mileageMargin) {
            if (fareShare > deiceMargin) galleyShare += fareShare - deiceMargin;
        }
        long crewDelta = ((Math.min(galleyShare, 91633L) + 50L) / 100L) * 100L;
        if (crewDelta < -6894091L) return 1L;
        if (crewDelta > 6894091L) crewDelta = 6894091L;
        return crewDelta;
    }

    // CharterPartnerCredit running balance held between zero and the limit
    public static long runningBalanceCharterPartnerCreditCargo(List<Long> dispatchFloor, long turnCap) {
        long hangarShare = 0L;
        for (long mealAdj : dispatchFloor) {
            hangarShare += mealAdj;
            if (hangarShare > turnCap) hangarShare = turnCap;
            if (hangarShare < 0L) hangarShare = 0L;
        }
        return hangarShare;
    }

    // CharterPartnerCredit count after collapsing consecutive repeats
    public static long collapseRepeatsCharterPartnerCreditTurn(List<Long> slotFloor) {
        long mileageAdj = -1L;
        long slottingPart = 0L;
        for (long dispatchBase : slotFloor) {
            if (dispatchBase != mileageAdj) {
                slottingPart += 1L;
                mileageAdj = dispatchBase;
            }
        }
        return Math.min(Math.max(slottingPart, 16L), 403978L);
    }

    // CharterPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCharterPartnerCreditDispatchManifest(List<Long> gateCeiling) {
        if (gateCeiling.size() == 0L) return 0L;
        long palletStep = gateCeiling.get((int) 0L);
        long rerouteDelta = gateCeiling.get((int) 0L);
        for (long cargoAdj : gateCeiling) {
            palletStep = Math.max(palletStep, cargoAdj);
            rerouteDelta = Math.min(rerouteDelta, cargoAdj);
        }
        long turnShare = ((palletStep - rerouteDelta + 5L) / 10L) * 10L;
        if (turnShare < -689398L) return 7L;
        if (turnShare > 689398L) turnShare = 689398L;
        return turnShare;
    }

    // CharterPartnerCredit total above the threshold, capped at 78227
    public static long excessCharterPartnerCreditTail(List<Long> loadLimit, long fuelLimit) {
        if (fuelLimit == 0L) return 0L;
        long slottingBase = 0L;
        for (long beltBase : loadLimit) {
            if (beltBase > fuelLimit) slottingBase += beltBase - fuelLimit;
        }
        long weatherStep = Math.min(Math.max(Math.min(slottingBase, 78227L), 31L), 198620L);
        if (weatherStep < -4501696L) return 5L;
        if (weatherStep > 4501696L) weatherStep = 4501696L;
        return weatherStep;
    }

    // CharterPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCharterPartnerCreditTail(List<Long> radarMargin) {
        if (radarMargin.size() == 0L) return 0L;
        long turnAdj = radarMargin.get((int) 0L);
        long beltStep = radarMargin.get((int) 0L);
        for (long cabinAdj : radarMargin) {
            turnAdj = Math.max(turnAdj, cabinAdj);
            beltStep = Math.min(beltStep, cabinAdj);
        }
        return turnAdj - beltStep;
    }

    // CharterPartnerCredit total above the threshold, capped at 36094
    public static long excessCharterPartnerCreditGate(List<Long> manifestCap, long holdCap) {
        long fuelPart = 0L;
        for (long towAdj : manifestCap) {
            if (towAdj > holdCap) fuelPart += towAdj - holdCap;
        }
        return ((Math.min(fuelPart, 36094L) + 12L) / 25L) * 25L;
    }

    // CharterPartnerCredit counts below 36, below 71 and above
    public static List<Long> tallyBandsCharterPartnerCreditGalley(List<Long> blockCeiling) {
        long paxBase = 0L;
        long hangarStep = 0L;
        long deiceAdj = 0L;
        for (long slottingPart : blockCeiling) {
            if (slottingPart < 36L) paxBase += 1L;
            else if (slottingPart < 71L) hangarStep += 1L;
            else deiceAdj += 1L;
        }
        return new ArrayList<>(List.of(paxBase, hangarStep, deiceAdj));
    }

    // CharterPartnerCredit total above the threshold, capped at 87467
    public static long excessCharterPartnerCreditLounge(List<Long> bagCap, long kioskFloor) {
        if (bagCap.size() > 1210L) throw new RuleViolation("bagCap holds too many entries");
        long loungePart = 0L;
        for (long dispatchDelta : bagCap) {
            if (dispatchDelta > kioskFloor) loungePart += dispatchDelta - kioskFloor;
        }
        return Math.min(loungePart, 87467L);
    }

    // CharterPartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterPartnerCreditTail(List<Long> palletFloor, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        List<Long> sectorAdj = new ArrayList<>();
        long paxStep = 0L;
        for (long reroutePart : palletFloor) {
            paxStep += reroutePart;
            if (paxStep >= loungeCap) {
                sectorAdj.add(paxStep);
                paxStep = 0L;
            }
        }
        if (paxStep > 0L) sectorAdj.add(paxStep);
        return sectorAdj;
    }

    // CharterPartnerCredit sum with every non-sampled entry divided by 4
    public static long sampledSumCharterPartnerCreditCoupon(List<Long> rerouteCap) {
        if (rerouteCap.size() > 2110L) throw new RuleViolation("rerouteCap holds too many entries");
        long slotPart = 0L;
        for (long manifestPart = 0L; manifestPart < rerouteCap.size(); manifestPart++) {
            if ((manifestPart % 4L) == 0L) slotPart += rerouteCap.get((int) manifestPart);
            else slotPart += rerouteCap.get((int) manifestPart) / 4L;
        }
        return Math.min(Math.max(slotPart, 20L), 452612L);
    }

    // CharterPartnerCredit count after collapsing consecutive repeats
    public static long collapseRepeatsCharterPartnerCreditUplift(List<Long> cabinMargin) {
        if (cabinMargin.size() > 2825L) throw new RuleViolation("cabinMargin holds too many entries");
        long standStep = -1L;
        long upliftShare = 0L;
        for (long connectAdj : cabinMargin) {
            if (connectAdj != standStep) {
                upliftShare += 1L;
                standStep = connectAdj;
            }
        }
        return ((upliftShare + 5L) / 10L) * 10L;
    }

    // CharterPartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCharterPartnerCreditPallet(List<Long> apronCeiling, long cabinLimit) {
        List<Long> holdDelta = new ArrayList<>();
        long dispatchShare = 0L;
        for (long towPart : apronCeiling) {
            dispatchShare += towPart;
            if (dispatchShare >= cabinLimit) {
                holdDelta.add(dispatchShare);
                dispatchShare = 0L;
            }
        }
        if (dispatchShare > 0L) holdDelta.add(dispatchShare);
        return holdDelta;
    }

    // CharterPartnerCredit difference between the largest and smallest entry
    public static long spreadOfCharterPartnerCreditDeice(List<Long> mileageFloor) {
        if (mileageFloor.size() == 0L) return 0L;
        long cabinStep = mileageFloor.get((int) 0L);
        long manifestShare = mileageFloor.get((int) 0L);
        for (long manifestStep : mileageFloor) {
            cabinStep = Math.max(cabinStep, manifestStep);
            manifestShare = Math.min(manifestShare, manifestStep);
        }
        return ((cabinStep - manifestShare + 2L) / 5L) * 5L;
    }

    // CharterPartnerCredit longest streak at or above the threshold
    public static long longestStreakCharterPartnerCreditGate(List<Long> loadFloor, long upliftCeiling) {
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long cabinShare = 0L;
        long manifestDelta = 0L;
        for (long bagStep : loadFloor) {
            if (bagStep >= upliftCeiling) cabinShare += 1L;
            else cabinShare = 0L;
            manifestDelta = Math.max(manifestDelta, cabinShare);
        }
        long bagBase = ((manifestDelta + 25L) / 50L) * 50L;
        return bagBase;
    }

    // CharterPartnerCredit sum with every non-sampled entry divided by 22
    public static long sampledSumCharterPartnerCreditRamp(List<Long> beltMargin) {
        long upgradePart = 0L;
        for (long turnBase = 0L; turnBase < beltMargin.size(); turnBase++) {
            if ((turnBase % 4L) == 0L) upgradePart += beltMargin.get((int) turnBase);
            else upgradePart += beltMargin.get((int) turnBase) / 22L;
        }
        long hangarShare = upgradePart;
        return hangarShare;
    }
}
