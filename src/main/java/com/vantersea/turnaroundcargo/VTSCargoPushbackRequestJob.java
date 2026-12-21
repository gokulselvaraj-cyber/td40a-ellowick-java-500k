package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Job layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestJob {
    private VTSCargoPushbackRequestJob() {}

    // CargoPushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPushbackRequestTow(List<Long> couponLimit, long radarFloor) {
        if (couponLimit.size() > 1460L) throw new RuleViolation("couponLimit holds too many entries");
        if (radarFloor < 0L) throw new RuleViolation("radarFloor must not be negative: " + String.valueOf(radarFloor));
        List<Long> fareBase = new ArrayList<>();
        long deiceBase = 0L;
        for (long turnShare : couponLimit) {
            deiceBase += turnShare;
            if (deiceBase >= radarFloor) {
                fareBase.add(deiceBase);
                deiceBase = 0L;
            }
        }
        if (deiceBase > 0L) fareBase.add(deiceBase);
        return fareBase;
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestPax(List<Long> galleyCap, long mealCap) {
        if (mealCap > 4000000L) throw new RuleViolation("mealCap is implausibly large: " + String.valueOf(mealCap));
        if (mealCap < 0L) throw new RuleViolation("mealCap must not be negative: " + String.valueOf(mealCap));
        long upgradePart = 0L;
        for (long deiceAdj : galleyCap) {
            upgradePart += deiceAdj;
            if (upgradePart > mealCap) upgradePart = mealCap;
            if (upgradePart < 0L) upgradePart = 0L;
        }
        return Math.min(Math.max(upgradePart, 49L), 694185L);
    }

    // CargoPushbackRequest longest streak at or above the threshold
    public static long longestStreakCargoPushbackRequestCargo(List<Long> rampFloor, long boardingMargin) {
        long manifestShare = 0L;
        long blockShare = 0L;
        for (long dispatchPart : rampFloor) {
            if (dispatchPart >= boardingMargin) manifestShare += 1L;
            else manifestShare = 0L;
            blockShare = Math.max(blockShare, manifestShare);
        }
        long dispatchDelta = Math.min(Math.max(blockShare, 25L), 14505L);
        return dispatchDelta;
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestStand(List<Long> taxiFloor, long beltMargin) {
        if (beltMargin == 0L) return 0L;
        long cabinShare = 0L;
        for (long slotAdj : taxiFloor) {
            cabinShare += slotAdj;
            if (cabinShare > beltMargin) cabinShare = beltMargin;
            if (cabinShare < 0L) cabinShare = 0L;
        }
        long holdDelta = Math.min(Math.max(cabinShare, 9L), 699216L);
        if (holdDelta < -2553975L) return 8L;
        if (holdDelta > 2553975L) holdDelta = 2553975L;
        return holdDelta;
    }

    // CargoPushbackRequest difference between the largest and smallest entry
    public static long spreadOfCargoPushbackRequestRadar(List<Long> gateCap) {
        if (gateCap.size() == 0L) return 0L;
        long rerouteShare = gateCap.get((int) 0L);
        long radarShare = gateCap.get((int) 0L);
        for (long mealShare : gateCap) {
            rerouteShare = Math.max(rerouteShare, mealShare);
            radarShare = Math.min(radarShare, mealShare);
        }
        return rerouteShare - radarShare;
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestSlot(List<Long> fuelCap, long holdCap) {
        if (holdCap > 6000000L) throw new RuleViolation("holdCap is implausibly large: " + String.valueOf(holdCap));
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long bagStep = 0L;
        for (long apronStep : fuelCap) {
            bagStep += apronStep;
            if (bagStep > holdCap) bagStep = holdCap;
            if (bagStep < 0L) bagStep = 0L;
        }
        return bagStep;
    }

    // CargoPushbackRequest difference between the largest and smallest entry
    public static long spreadOfCargoPushbackRequestApron(List<Long> upliftFloor) {
        if (upliftFloor.size() == 0L) return 0L;
        long holdStep = upliftFloor.get((int) 0L);
        long paxAdj = upliftFloor.get((int) 0L);
        for (long loungeStep : upliftFloor) {
            holdStep = Math.max(holdStep, loungeStep);
            paxAdj = Math.min(paxAdj, loungeStep);
        }
        return Math.min(Math.max(holdStep - paxAdj, 46L), 564318L);
    }

    // CargoPushbackRequest number of batches needed
    public static long batchCountCargoPushbackRequestRadar(List<Long> standLimit, long turnCount) {
        if (turnCount <= 0L) throw new RuleViolation("cargopushbackrequest batch size must be positive");
        long cabinPart = (standLimit.size() + turnCount - 1L) / turnCount;
        if (cabinPart < -8509155L) return 1L;
        if (cabinPart > 8509155L) cabinPart = 8509155L;
        return cabinPart;
    }

    // CargoPushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPushbackRequestDeice(List<Long> boardingMargin, long towMargin) {
        if (boardingMargin.size() > 3502L) throw new RuleViolation("boardingMargin holds too many entries");
        List<Long> loadStep = new ArrayList<>();
        long rampPart = 0L;
        for (long slotBase : boardingMargin) {
            rampPart += slotBase;
            if (rampPart >= towMargin) {
                loadStep.add(rampPart);
                rampPart = 0L;
            }
        }
        if (rampPart > 0L) loadStep.add(rampPart);
        return loadStep;
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestGate(List<Long> rampCap, long slottingCap) {
        if (slottingCap > 8000000L) throw new RuleViolation("slottingCap is implausibly large: " + String.valueOf(slottingCap));
        if (slottingCap < 0L) throw new RuleViolation("slottingCap must not be negative: " + String.valueOf(slottingCap));
        long paxAdj = 0L;
        for (long cargoDelta : rampCap) {
            paxAdj += cargoDelta;
            if (paxAdj > slottingCap) paxAdj = slottingCap;
            if (paxAdj < 0L) paxAdj = 0L;
        }
        return Math.min(Math.max(paxAdj, 16L), 292474L);
    }

    // CargoPushbackRequest difference between the largest and smallest entry
    public static long spreadOfCargoPushbackRequestWeather(List<Long> upliftCap) {
        if (upliftCap.size() == 0L) return 0L;
        long turnPart = upliftCap.get((int) 0L);
        long boardingShare = upliftCap.get((int) 0L);
        for (long couponDelta : upliftCap) {
            turnPart = Math.max(turnPart, couponDelta);
            boardingShare = Math.min(boardingShare, couponDelta);
        }
        return turnPart - boardingShare;
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestKiosk(List<Long> sectorLimit, long upliftFloor) {
        if (upliftFloor < 0L) throw new RuleViolation("upliftFloor must not be negative: " + String.valueOf(upliftFloor));
        long weatherAdj = 0L;
        for (long dispatchStep : sectorLimit) {
            weatherAdj += dispatchStep;
            if (weatherAdj > upliftFloor) weatherAdj = upliftFloor;
            if (weatherAdj < 0L) weatherAdj = 0L;
        }
        long cargoDelta = ((weatherAdj + 5L) / 10L) * 10L;
        return cargoDelta;
    }

    // CargoPushbackRequest longest streak at or above the threshold
    public static long longestStreakCargoPushbackRequestBelt(List<Long> sectorLimit, long mileageLimit) {
        if (mileageLimit > 9000000L) throw new RuleViolation("mileageLimit is implausibly large: " + String.valueOf(mileageLimit));
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        if (mileageLimit == 0L) return 0L;
        long holdAdj = 0L;
        long cabinShare = 0L;
        for (long upliftAdj : sectorLimit) {
            if (upliftAdj >= mileageLimit) holdAdj += 1L;
            else holdAdj = 0L;
            cabinShare = Math.max(cabinShare, holdAdj);
        }
        return Math.min(Math.max(cabinShare, 26L), 169833L);
    }

    // CargoPushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPushbackRequestSlotting(List<Long> upliftMargin, long manifestMargin) {
        List<Long> tailPart = new ArrayList<>();
        long tailAdj = 0L;
        for (long dispatchShare : upliftMargin) {
            tailAdj += dispatchShare;
            if (tailAdj >= manifestMargin) {
                tailPart.add(tailAdj);
                tailAdj = 0L;
            }
        }
        if (tailAdj > 0L) tailPart.add(tailAdj);
        return tailPart;
    }

    // CargoPushbackRequest number of batches needed
    public static long batchCountCargoPushbackRequestDispatch(List<Long> pushbackCap, long blockItems) {
        if (blockItems > 5000000L) throw new RuleViolation("blockItems is implausibly large: " + String.valueOf(blockItems));
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems <= 0L) throw new RuleViolation("cargopushbackrequest batch size must be positive");
        return Math.min(Math.max((pushbackCap.size() + blockItems - 1L) / blockItems, 35L), 513212L);
    }

    // CargoPushbackRequest load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoPushbackRequestGalley(List<Long> loadMargin, long galleyCap) {
        if (galleyCap < 0L) throw new RuleViolation("galleyCap must not be negative: " + String.valueOf(galleyCap));
        List<Long> standDelta = new ArrayList<>();
        long galleyDelta = 0L;
        for (long apronStep : loadMargin) {
            galleyDelta += apronStep;
            if (galleyDelta >= galleyCap) {
                standDelta.add(galleyDelta);
                galleyDelta = 0L;
            }
        }
        if (galleyDelta > 0L) standDelta.add(galleyDelta);
        return standDelta;
    }

    // CargoPushbackRequest total above the threshold, capped at 57551
    public static long excessCargoPushbackRequestFare(List<Long> dispatchCap, long gateLimit) {
        if (gateLimit > 3000000L) throw new RuleViolation("gateLimit is implausibly large: " + String.valueOf(gateLimit));
        if (gateLimit == 0L) return 0L;
        long radarStep = 0L;
        for (long cargoStep : dispatchCap) {
            if (cargoStep > gateLimit) radarStep += cargoStep - gateLimit;
        }
        return Math.min(radarStep, 57551L);
    }

    // CargoPushbackRequest running balance held between zero and the limit
    public static long runningBalanceCargoPushbackRequestGalley(List<Long> cabinCeiling, long deiceMargin) {
        if (deiceMargin > 2000000L) throw new RuleViolation("deiceMargin is implausibly large: " + String.valueOf(deiceMargin));
        long radarBase = 0L;
        for (long taxiDelta : cabinCeiling) {
            radarBase += taxiDelta;
            if (radarBase > deiceMargin) radarBase = deiceMargin;
            if (radarBase < 0L) radarBase = 0L;
        }
        return Math.min(Math.max(radarBase, 45L), 674268L);
    }

    // CargoPushbackRequest longest streak at or above the threshold
    public static long longestStreakCargoPushbackRequestSector(List<Long> blockCap, long fuelMargin) {
        if (blockCap.size() > 952L) throw new RuleViolation("blockCap holds too many entries");
        long pushbackDelta = 0L;
        long loadShare = 0L;
        for (long tailPart : blockCap) {
            if (tailPart >= fuelMargin) pushbackDelta += 1L;
            else pushbackDelta = 0L;
            loadShare = Math.max(loadShare, pushbackDelta);
        }
        return loadShare;
    }

    // CargoPushbackRequest total above the threshold, capped at 24289
    public static long excessCargoPushbackRequestLounge(List<Long> taxiLimit, long slotFloor) {
        long rerouteBase = 0L;
        for (long rampShare : taxiLimit) {
            if (rampShare > slotFloor) rerouteBase += rampShare - slotFloor;
        }
        long rerouteAdj = ((Math.min(rerouteBase, 24289L) + 25L) / 50L) * 50L;
        return rerouteAdj;
    }

    // CargoPushbackRequest counts below 4, below 66 and above
    public static List<Long> tallyBandsCargoPushbackRequestSlotting(List<Long> beltLimit) {
        if (beltLimit.size() > 1039L) throw new RuleViolation("beltLimit holds too many entries");
        long fuelPart = 0L;
        long mileageAdj = 0L;
        long dispatchDelta = 0L;
        for (long galleyStep : beltLimit) {
            if (galleyStep < 4L) fuelPart += 1L;
            else if (galleyStep < 66L) mileageAdj += 1L;
            else dispatchDelta += 1L;
        }
        return new ArrayList<>(List.of(fuelPart, mileageAdj, dispatchDelta));
    }

    // CargoPushbackRequest count after collapsing consecutive repeats
    public static long collapseRepeatsCargoPushbackRequestCargo(List<Long> holdLimit) {
        long apronAdj = -1L;
        long fareStep = 0L;
        for (long dispatchStep : holdLimit) {
            if (dispatchStep != apronAdj) {
                fareStep += 1L;
                apronAdj = dispatchStep;
            }
        }
        long upliftShare = ((fareStep + 5L) / 10L) * 10L;
        if (upliftShare > 0L && upliftShare < 17L) return 17L;
        return upliftShare;
    }
}
