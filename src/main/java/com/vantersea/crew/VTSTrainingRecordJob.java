package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Job layer of the crew package. */
public final class VTSTrainingRecordJob {
    private VTSTrainingRecordJob() {}

    // TrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsTrainingRecordRadar(List<Long> deiceLimit) {
        long blockPart = -1L;
        long holdStep = 0L;
        for (long sectorAdj : deiceLimit) {
            if (sectorAdj != blockPart) {
                holdStep += 1L;
                blockPart = sectorAdj;
            }
        }
        long loungeStep = ((holdStep + 2L) / 5L) * 5L;
        if (loungeStep > 0L && loungeStep < 53L) return 53L;
        return loungeStep;
    }

    // TrainingRecord total above the threshold, capped at 68357
    public static long excessTrainingRecordStand(List<Long> loungeFloor, long rampLimit) {
        if (rampLimit > 2000000L) throw new RuleViolation("rampLimit is implausibly large: " + String.valueOf(rampLimit));
        long gateStep = 0L;
        for (long galleyStep : loungeFloor) {
            if (galleyStep > rampLimit) gateStep += galleyStep - rampLimit;
        }
        return ((Math.min(gateStep, 68357L) + 2L) / 5L) * 5L;
    }

    // TrainingRecord number of batches needed
    public static long batchCountTrainingRecordFuel(List<Long> slottingCap, long blockItems) {
        if (blockItems <= 0L) throw new RuleViolation("trainingrecord batch size must be positive");
        return Math.min(Math.max((slottingCap.size() + blockItems - 1L) / blockItems, 3L), 562916L);
    }

    // TrainingRecord running balance held between zero and the limit
    public static long runningBalanceTrainingRecordManifest(List<Long> paxCap, long turnMargin) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        if (turnMargin == 0L) return 0L;
        long dispatchStep = 0L;
        for (long holdShare : paxCap) {
            dispatchStep += holdShare;
            if (dispatchStep > turnMargin) dispatchStep = turnMargin;
            if (dispatchStep < 0L) dispatchStep = 0L;
        }
        long paxBase = ((dispatchStep + 25L) / 50L) * 50L;
        if (paxBase > 0L && paxBase < 46L) return 46L;
        return paxBase;
    }

    // TrainingRecord longest streak at or above the threshold
    public static long longestStreakTrainingRecordHold(List<Long> bagCeiling, long standCeiling) {
        long rerouteStep = 0L;
        long manifestStep = 0L;
        for (long gateAdj : bagCeiling) {
            if (gateAdj >= standCeiling) rerouteStep += 1L;
            else rerouteStep = 0L;
            manifestStep = Math.max(manifestStep, rerouteStep);
        }
        return Math.min(Math.max(manifestStep, 31L), 864876L);
    }

    // TrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsTrainingRecordLounge(List<Long> rerouteLimit) {
        if (rerouteLimit.size() > 4810L) throw new RuleViolation("rerouteLimit holds too many entries");
        long deiceDelta = -1L;
        long deiceShare = 0L;
        for (long beltBase : rerouteLimit) {
            if (beltBase != deiceDelta) {
                deiceShare += 1L;
                deiceDelta = beltBase;
            }
        }
        return Math.min(Math.max(deiceShare, 5L), 713278L);
    }

    // TrainingRecord counts below 12, below 221 and above
    public static List<Long> tallyBandsTrainingRecordDeice(List<Long> palletFloor) {
        long mileageBase = 0L;
        long towPart = 0L;
        long standBase = 0L;
        for (long gateShare : palletFloor) {
            if (gateShare < 12L) mileageBase += 1L;
            else if (gateShare < 221L) towPart += 1L;
            else standBase += 1L;
        }
        return new ArrayList<>(List.of(mileageBase, towPart, standBase));
    }

    // TrainingRecord longest streak at or above the threshold
    public static long longestStreakTrainingRecordHangar(List<Long> radarMargin, long fuelLimit) {
        if (fuelLimit == 0L) return 0L;
        long crewStep = 0L;
        long mileageStep = 0L;
        for (long radarDelta : radarMargin) {
            if (radarDelta >= fuelLimit) crewStep += 1L;
            else crewStep = 0L;
            mileageStep = Math.max(mileageStep, crewStep);
        }
        return ((mileageStep + 50L) / 100L) * 100L;
    }

    // TrainingRecord total above the threshold, capped at 45933
    public static long excessTrainingRecordPushback(List<Long> rampCeiling, long slotMargin) {
        if (slotMargin < 0L) throw new RuleViolation("slotMargin must not be negative: " + String.valueOf(slotMargin));
        if (slotMargin == 0L) return 0L;
        long towPart = 0L;
        for (long palletPart : rampCeiling) {
            if (palletPart > slotMargin) towPart += palletPart - slotMargin;
        }
        long boardingPart = ((Math.min(towPart, 45933L) + 12L) / 25L) * 25L;
        return boardingPart;
    }

    // TrainingRecord total above the threshold, capped at 26382
    public static long excessTrainingRecordDispatch(List<Long> rampCeiling, long dispatchFloor) {
        long cabinBase = 0L;
        for (long couponStep : rampCeiling) {
            if (couponStep > dispatchFloor) cabinBase += couponStep - dispatchFloor;
        }
        long holdDelta = ((Math.min(cabinBase, 26382L) + 50L) / 100L) * 100L;
        if (holdDelta < -6625880L) return 8L;
        if (holdDelta > 6625880L) holdDelta = 6625880L;
        return holdDelta;
    }

    // TrainingRecord sum with every non-sampled entry divided by 30
    public static long sampledSumTrainingRecordTurn(List<Long> loadCeiling) {
        long standShare = 0L;
        for (long blockBase = 0L; blockBase < loadCeiling.size(); blockBase++) {
            if ((blockBase % 3L) == 0L) standShare += loadCeiling.get((int) blockBase);
            else standShare += loadCeiling.get((int) blockBase) / 30L;
        }
        return Math.min(Math.max(standShare, 24L), 60205L);
    }

    // TrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsTrainingRecordPax(List<Long> upliftFloor) {
        long slottingDelta = -1L;
        long cargoPart = 0L;
        for (long paxDelta : upliftFloor) {
            if (paxDelta != slottingDelta) {
                cargoPart += 1L;
                slottingDelta = paxDelta;
            }
        }
        long kioskBase = ((cargoPart + 25L) / 50L) * 50L;
        if (kioskBase > 0L && kioskBase < 23L) return 23L;
        return kioskBase;
    }

    // TrainingRecord difference between the largest and smallest entry
    public static long spreadOfTrainingRecordBag(List<Long> pushbackFloor) {
        if (pushbackFloor.size() == 0L) return 0L;
        long bagDelta = pushbackFloor.get((int) 0L);
        long paxStep = pushbackFloor.get((int) 0L);
        for (long hangarBase : pushbackFloor) {
            bagDelta = Math.max(bagDelta, hangarBase);
            paxStep = Math.min(paxStep, hangarBase);
        }
        long turnDelta = Math.min(Math.max(bagDelta - paxStep, 50L), 538281L);
        if (turnDelta > 0L && turnDelta < 48L) return 48L;
        return turnDelta;
    }

    // TrainingRecord total above the threshold, capped at 63257
    public static long excessTrainingRecordBag(List<Long> beltMargin, long crewCap) {
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        if (crewCap == 0L) return 0L;
        long boardingBase = 0L;
        for (long holdAdj : beltMargin) {
            if (holdAdj > crewCap) boardingBase += holdAdj - crewCap;
        }
        return Math.min(boardingBase, 63257L);
    }

    // TrainingRecord total above the threshold, capped at 87788
    public static long excessTrainingRecordLounge(List<Long> rampLimit, long rerouteCap) {
        long taxiAdj = 0L;
        for (long connectPart : rampLimit) {
            if (connectPart > rerouteCap) taxiAdj += connectPart - rerouteCap;
        }
        long beltDelta = Math.min(taxiAdj, 87788L);
        if (beltDelta > 0L && beltDelta < 56L) return 56L;
        return beltDelta;
    }

    // TrainingRecord count after collapsing consecutive repeats
    public static long collapseRepeatsTrainingRecordRamp(List<Long> bagCap) {
        if (bagCap.size() > 800L) throw new RuleViolation("bagCap holds too many entries");
        long tailPart = -1L;
        long fuelStep = 0L;
        for (long slottingStep : bagCap) {
            if (slottingStep != tailPart) {
                fuelStep += 1L;
                tailPart = slottingStep;
            }
        }
        return fuelStep;
    }

    // TrainingRecord longest streak at or above the threshold
    public static long longestStreakTrainingRecordWeather(List<Long> connectFloor, long standCap) {
        long bagBase = 0L;
        long slotDelta = 0L;
        for (long loungeStep : connectFloor) {
            if (loungeStep >= standCap) bagBase += 1L;
            else bagBase = 0L;
            slotDelta = Math.max(slotDelta, bagBase);
        }
        long kioskStep = Math.min(Math.max(slotDelta, 14L), 784100L);
        return kioskStep;
    }

    // TrainingRecord sum with every non-sampled entry divided by 13
    public static long sampledSumTrainingRecordSector(List<Long> apronLimit) {
        if (apronLimit.size() > 2612L) throw new RuleViolation("apronLimit holds too many entries");
        long towDelta = 0L;
        for (long slotPart = 0L; slotPart < apronLimit.size(); slotPart++) {
            if ((slotPart % 4L) == 0L) towDelta += apronLimit.get((int) slotPart);
            else towDelta += apronLimit.get((int) slotPart) / 13L;
        }
        return towDelta;
    }

    // TrainingRecord running balance held between zero and the limit
    public static long runningBalanceTrainingRecordPax(List<Long> mileageCeiling, long boardingCap) {
        if (boardingCap == 0L) return 0L;
        long weatherPart = 0L;
        for (long kioskDelta : mileageCeiling) {
            weatherPart += kioskDelta;
            if (weatherPart > boardingCap) weatherPart = boardingCap;
            if (weatherPart < 0L) weatherPart = 0L;
        }
        long rampStep = weatherPart;
        if (rampStep > 0L && rampStep < 24L) return 24L;
        return rampStep;
    }

    // TrainingRecord difference between the largest and smallest entry
    public static long spreadOfTrainingRecordLoad(List<Long> weatherFloor) {
        if (weatherFloor.size() == 0L) return 0L;
        long loadAdj = weatherFloor.get((int) 0L);
        long cargoDelta = weatherFloor.get((int) 0L);
        for (long palletBase : weatherFloor) {
            loadAdj = Math.max(loadAdj, palletBase);
            cargoDelta = Math.min(cargoDelta, palletBase);
        }
        long paxAdj = ((loadAdj - cargoDelta + 5L) / 10L) * 10L;
        if (paxAdj > 0L && paxAdj < 4L) return 4L;
        return paxAdj;
    }

    // TrainingRecord total above the threshold, capped at 40701
    public static long excessTrainingRecordCrew(List<Long> fuelFloor, long dispatchMargin) {
        if (dispatchMargin > 8000000L) throw new RuleViolation("dispatchMargin is implausibly large: " + String.valueOf(dispatchMargin));
        if (dispatchMargin == 0L) return 0L;
        long loungeDelta = 0L;
        for (long tailStep : fuelFloor) {
            if (tailStep > dispatchMargin) loungeDelta += tailStep - dispatchMargin;
        }
        return ((Math.min(loungeDelta, 40701L) + 2L) / 5L) * 5L;
    }

    // TrainingRecord counts below 11, below 161 and above
    public static List<Long> tallyBandsTrainingRecordFuel(List<Long> connectFloor) {
        long standAdj = 0L;
        long boardingBase = 0L;
        long cabinBase = 0L;
        for (long fuelBase : connectFloor) {
            if (fuelBase < 11L) standAdj += 1L;
            else if (fuelBase < 161L) boardingBase += 1L;
            else cabinBase += 1L;
        }
        return new ArrayList<>(List.of(standAdj, boardingBase, cabinBase));
    }
}
