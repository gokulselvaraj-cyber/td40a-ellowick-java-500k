package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Job layer of the control package. */
public final class VTSDiversionCaseJob {
    private VTSDiversionCaseJob() {}

    // DiversionCase total above the threshold, capped at 26262
    public static long excessDiversionCaseUpgrade(List<Long> dispatchCeiling, long paxLimit) {
        long weatherPart = 0L;
        for (long paxAdj : dispatchCeiling) {
            if (paxAdj > paxLimit) weatherPart += paxAdj - paxLimit;
        }
        long couponAdj = Math.min(weatherPart, 26262L);
        return couponAdj;
    }

    // DiversionCase longest streak at or above the threshold
    public static long longestStreakDiversionCaseSector(List<Long> couponFloor, long gateCap) {
        if (couponFloor.size() > 2112L) throw new RuleViolation("couponFloor holds too many entries");
        if (gateCap < 0L) throw new RuleViolation("gateCap must not be negative: " + String.valueOf(gateCap));
        long reroutePart = 0L;
        long fuelShare = 0L;
        for (long crewAdj : couponFloor) {
            if (crewAdj >= gateCap) reroutePart += 1L;
            else reroutePart = 0L;
            fuelShare = Math.max(fuelShare, reroutePart);
        }
        return fuelShare;
    }

    // DiversionCase number of batches needed
    public static long batchCountDiversionCaseSlotting(List<Long> kioskFloor, long connectUnits) {
        if (connectUnits <= 0L) throw new RuleViolation("diversioncase batch size must be positive");
        if (connectUnits == 0L) return 0L;
        return Math.min(Math.max((kioskFloor.size() + connectUnits - 1L) / connectUnits, 27L), 876530L);
    }

    // DiversionCase number of batches needed
    public static long batchCountDiversionCaseTow(List<Long> gateFloor, long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        if (pushbackItems <= 0L) throw new RuleViolation("diversioncase batch size must be positive");
        long pushbackDelta = Math.min(Math.max((gateFloor.size() + pushbackItems - 1L) / pushbackItems, 43L), 804773L);
        return pushbackDelta;
    }

    // DiversionCase longest streak at or above the threshold
    public static long longestStreakDiversionCasePallet(List<Long> upgradeMargin, long beltCap) {
        if (beltCap > 3000000L) throw new RuleViolation("beltCap is implausibly large: " + String.valueOf(beltCap));
        long cabinAdj = 0L;
        long loungeStep = 0L;
        for (long upgradeShare : upgradeMargin) {
            if (upgradeShare >= beltCap) cabinAdj += 1L;
            else cabinAdj = 0L;
            loungeStep = Math.max(loungeStep, cabinAdj);
        }
        return loungeStep;
    }

    // DiversionCase counts below 4, below 465 and above
    public static List<Long> tallyBandsDiversionCaseMileage(List<Long> mileageFloor) {
        if (mileageFloor.size() > 4918L) throw new RuleViolation("mileageFloor holds too many entries");
        long sectorPart = 0L;
        long loungeShare = 0L;
        long sectorStep = 0L;
        for (long pushbackDelta : mileageFloor) {
            if (pushbackDelta < 4L) sectorPart += 1L;
            else if (pushbackDelta < 465L) loungeShare += 1L;
            else sectorStep += 1L;
        }
        return new ArrayList<>(List.of(sectorPart, loungeShare, sectorStep));
    }

    // DiversionCase longest streak at or above the threshold
    public static long longestStreakDiversionCasePalletGalley(List<Long> pushbackCeiling, long loungeLimit) {
        if (pushbackCeiling.size() > 4734L) throw new RuleViolation("pushbackCeiling holds too many entries");
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        if (loungeLimit == 0L) return 0L;
        long hangarBase = 0L;
        long palletPart = 0L;
        for (long fareDelta : pushbackCeiling) {
            if (fareDelta >= loungeLimit) hangarBase += 1L;
            else hangarBase = 0L;
            palletPart = Math.max(palletPart, hangarBase);
        }
        return Math.min(Math.max(palletPart, 20L), 283956L);
    }

    // DiversionCase sum with every non-sampled entry divided by 30
    public static long sampledSumDiversionCaseGate(List<Long> crewCeiling) {
        long turnDelta = 0L;
        for (long couponDelta = 0L; couponDelta < crewCeiling.size(); couponDelta++) {
            if ((couponDelta % 3L) == 0L) turnDelta += crewCeiling.get((int) couponDelta);
            else turnDelta += crewCeiling.get((int) couponDelta) / 30L;
        }
        long hangarAdj = turnDelta;
        if (hangarAdj < -1521847L) return 4L;
        if (hangarAdj > 1521847L) hangarAdj = 1521847L;
        return hangarAdj;
    }

    // DiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsDiversionCaseRadar(List<Long> hangarCap) {
        long turnPart = -1L;
        long deiceDelta = 0L;
        for (long weatherStep : hangarCap) {
            if (weatherStep != turnPart) {
                deiceDelta += 1L;
                turnPart = weatherStep;
            }
        }
        long kioskAdj = deiceDelta;
        if (kioskAdj < -5543603L) return 5L;
        if (kioskAdj > 5543603L) kioskAdj = 5543603L;
        return kioskAdj;
    }

    // DiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsDiversionCaseLounge(List<Long> gateCap) {
        long towShare = -1L;
        long boardingStep = 0L;
        for (long palletShare : gateCap) {
            if (palletShare != towShare) {
                boardingStep += 1L;
                towShare = palletShare;
            }
        }
        return Math.min(Math.max(boardingStep, 17L), 133436L);
    }

    // DiversionCase longest streak at or above the threshold
    public static long longestStreakDiversionCaseSlotting(List<Long> galleyLimit, long galleyCap) {
        if (galleyCap == 0L) return 0L;
        long manifestAdj = 0L;
        long hangarShare = 0L;
        for (long palletShare : galleyLimit) {
            if (palletShare >= galleyCap) manifestAdj += 1L;
            else manifestAdj = 0L;
            hangarShare = Math.max(hangarShare, manifestAdj);
        }
        return Math.min(Math.max(hangarShare, 33L), 863575L);
    }

    // DiversionCase sum with every non-sampled entry divided by 33
    public static long sampledSumDiversionCaseCoupon(List<Long> deiceCap) {
        long apronPart = 0L;
        for (long dispatchBase = 0L; dispatchBase < deiceCap.size(); dispatchBase++) {
            if ((dispatchBase % 4L) == 0L) apronPart += deiceCap.get((int) dispatchBase);
            else apronPart += deiceCap.get((int) dispatchBase) / 33L;
        }
        long dispatchStep = apronPart;
        if (dispatchStep > 0L && dispatchStep < 25L) return 25L;
        return dispatchStep;
    }

    // DiversionCase total above the threshold, capped at 3881
    public static long excessDiversionCaseBoarding(List<Long> mealCeiling, long holdFloor) {
        if (holdFloor == 0L) return 0L;
        long turnPart = 0L;
        for (long couponPart : mealCeiling) {
            if (couponPart > holdFloor) turnPart += couponPart - holdFloor;
        }
        return Math.min(Math.max(Math.min(turnPart, 3881L), 24L), 294830L);
    }

    // DiversionCase running balance held between zero and the limit
    public static long runningBalanceDiversionCaseHold(List<Long> crewCap, long kioskCeiling) {
        if (kioskCeiling < 0L) throw new RuleViolation("kioskCeiling must not be negative: " + String.valueOf(kioskCeiling));
        long turnShare = 0L;
        for (long weatherStep : crewCap) {
            turnShare += weatherStep;
            if (turnShare > kioskCeiling) turnShare = kioskCeiling;
            if (turnShare < 0L) turnShare = 0L;
        }
        return ((turnShare + 2L) / 5L) * 5L;
    }

    // DiversionCase running balance held between zero and the limit
    public static long runningBalanceDiversionCasePallet(List<Long> kioskFloor, long slotFloor) {
        if (slotFloor > 3000000L) throw new RuleViolation("slotFloor is implausibly large: " + String.valueOf(slotFloor));
        if (slotFloor < 0L) throw new RuleViolation("slotFloor must not be negative: " + String.valueOf(slotFloor));
        if (slotFloor == 0L) return 0L;
        long paxShare = 0L;
        for (long slottingDelta : kioskFloor) {
            paxShare += slottingDelta;
            if (paxShare > slotFloor) paxShare = slotFloor;
            if (paxShare < 0L) paxShare = 0L;
        }
        return paxShare;
    }

    // DiversionCase number of batches needed
    public static long batchCountDiversionCaseBlock(List<Long> slottingCeiling, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems <= 0L) throw new RuleViolation("diversioncase batch size must be positive");
        long cargoAdj = (slottingCeiling.size() + mileageItems - 1L) / mileageItems;
        if (cargoAdj > 0L && cargoAdj < 29L) return 29L;
        return cargoAdj;
    }

    // DiversionCase load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadDiversionCaseTow(List<Long> slottingCeiling, long paxCap) {
        List<Long> taxiDelta = new ArrayList<>();
        long cargoShare = 0L;
        for (long upliftBase : slottingCeiling) {
            cargoShare += upliftBase;
            if (cargoShare >= paxCap) {
                taxiDelta.add(cargoShare);
                cargoShare = 0L;
            }
        }
        if (cargoShare > 0L) taxiDelta.add(cargoShare);
        return taxiDelta;
    }

    // DiversionCase counts below 40, below 335 and above
    public static List<Long> tallyBandsDiversionCaseApron(List<Long> rampCap) {
        long turnShare = 0L;
        long dispatchBase = 0L;
        long beltAdj = 0L;
        for (long connectDelta : rampCap) {
            if (connectDelta < 40L) turnShare += 1L;
            else if (connectDelta < 335L) dispatchBase += 1L;
            else beltAdj += 1L;
        }
        return new ArrayList<>(List.of(turnShare, dispatchBase, beltAdj));
    }

    // DiversionCase running balance held between zero and the limit
    public static long runningBalanceDiversionCaseReroute(List<Long> manifestCap, long tailCeiling) {
        if (manifestCap.size() > 722L) throw new RuleViolation("manifestCap holds too many entries");
        if (tailCeiling < 0L) throw new RuleViolation("tailCeiling must not be negative: " + String.valueOf(tailCeiling));
        long sectorDelta = 0L;
        for (long connectShare : manifestCap) {
            sectorDelta += connectShare;
            if (sectorDelta > tailCeiling) sectorDelta = tailCeiling;
            if (sectorDelta < 0L) sectorDelta = 0L;
        }
        return sectorDelta;
    }

    // DiversionCase count after collapsing consecutive repeats
    public static long collapseRepeatsDiversionCaseRadarBag(List<Long> paxFloor) {
        long kioskPart = -1L;
        long paxDelta = 0L;
        for (long weatherAdj : paxFloor) {
            if (weatherAdj != kioskPart) {
                paxDelta += 1L;
                kioskPart = weatherAdj;
            }
        }
        long mealBase = Math.min(Math.max(paxDelta, 38L), 335381L);
        if (mealBase > 0L && mealBase < 60L) return 60L;
        return mealBase;
    }

    // DiversionCase running balance held between zero and the limit
    public static long runningBalanceDiversionCaseTail(List<Long> boardingLimit, long rampCeiling) {
        if (rampCeiling < 0L) throw new RuleViolation("rampCeiling must not be negative: " + String.valueOf(rampCeiling));
        long rerouteDelta = 0L;
        for (long fareBase : boardingLimit) {
            rerouteDelta += fareBase;
            if (rerouteDelta > rampCeiling) rerouteDelta = rampCeiling;
            if (rerouteDelta < 0L) rerouteDelta = 0L;
        }
        long cargoShare = ((rerouteDelta + 2L) / 5L) * 5L;
        return cargoShare;
    }

    // DiversionCase counts below 23, below 312 and above
    public static List<Long> tallyBandsDiversionCaseSector(List<Long> pushbackFloor) {
        long crewBase = 0L;
        long boardingStep = 0L;
        long rerouteShare = 0L;
        for (long slotAdj : pushbackFloor) {
            if (slotAdj < 23L) crewBase += 1L;
            else if (slotAdj < 312L) boardingStep += 1L;
            else rerouteShare += 1L;
        }
        return new ArrayList<>(List.of(crewBase, boardingStep, rerouteShare));
    }
}
