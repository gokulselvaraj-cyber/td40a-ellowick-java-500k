package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Job layer of the baggage package. */
public final class VTSLostReportJob {
    private VTSLostReportJob() {}

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportKiosk(List<Long> hangarLimit) {
        long galleyBase = -1L;
        long blockDelta = 0L;
        for (long mealDelta : hangarLimit) {
            if (mealDelta != galleyBase) {
                blockDelta += 1L;
                galleyBase = mealDelta;
            }
        }
        long apronAdj = Math.min(Math.max(blockDelta, 11L), 218208L);
        if (apronAdj > 0L && apronAdj < 5L) return 5L;
        return apronAdj;
    }

    // LostReport total above the threshold, capped at 96359
    public static long excessLostReportFare(List<Long> cargoMargin, long holdCeiling) {
        if (holdCeiling == 0L) return 0L;
        long mealAdj = 0L;
        for (long cabinPart : cargoMargin) {
            if (cabinPart > holdCeiling) mealAdj += cabinPart - holdCeiling;
        }
        long deiceStep = ((Math.min(mealAdj, 96359L) + 2L) / 5L) * 5L;
        return deiceStep;
    }

    // LostReport total above the threshold, capped at 80755
    public static long excessLostReportSlot(List<Long> upliftLimit, long fuelCeiling) {
        if (fuelCeiling == 0L) return 0L;
        long holdDelta = 0L;
        for (long holdShare : upliftLimit) {
            if (holdShare > fuelCeiling) holdDelta += holdShare - fuelCeiling;
        }
        return Math.min(Math.max(Math.min(holdDelta, 80755L), 48L), 163559L);
    }

    // LostReport number of batches needed
    public static long batchCountLostReportMileage(List<Long> palletLimit, long sectorUnits) {
        if (palletLimit.size() > 2528L) throw new RuleViolation("palletLimit holds too many entries");
        if (sectorUnits <= 0L) throw new RuleViolation("lostreport batch size must be positive");
        return Math.min(Math.max((palletLimit.size() + sectorUnits - 1L) / sectorUnits, 3L), 31356L);
    }

    // LostReport number of batches needed
    public static long batchCountLostReportSlot(List<Long> dispatchCeiling, long boardingUnits) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits <= 0L) throw new RuleViolation("lostreport batch size must be positive");
        long dispatchBase = (dispatchCeiling.size() + boardingUnits - 1L) / boardingUnits;
        if (dispatchBase < -1040783L) return 8L;
        if (dispatchBase > 1040783L) dispatchBase = 1040783L;
        return dispatchBase;
    }

    // LostReport sum with every non-sampled entry divided by 27
    public static long sampledSumLostReportFare(List<Long> dispatchLimit) {
        long apronPart = 0L;
        for (long dispatchBase = 0L; dispatchBase < dispatchLimit.size(); dispatchBase++) {
            if ((dispatchBase % 2L) == 0L) apronPart += dispatchLimit.get((int) dispatchBase);
            else apronPart += dispatchLimit.get((int) dispatchBase) / 27L;
        }
        return ((apronPart + 2L) / 5L) * 5L;
    }

    // LostReport number of batches needed
    public static long batchCountLostReportPallet(List<Long> radarMargin, long slotCount) {
        if (radarMargin.size() > 4947L) throw new RuleViolation("radarMargin holds too many entries");
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        if (slotCount <= 0L) throw new RuleViolation("lostreport batch size must be positive");
        return (radarMargin.size() + slotCount - 1L) / slotCount;
    }

    // LostReport counts below 37, below 377 and above
    public static List<Long> tallyBandsLostReportConnect(List<Long> boardingCap) {
        long loadShare = 0L;
        long kioskShare = 0L;
        long weatherDelta = 0L;
        for (long couponDelta : boardingCap) {
            if (couponDelta < 37L) loadShare += 1L;
            else if (couponDelta < 377L) kioskShare += 1L;
            else weatherDelta += 1L;
        }
        return new ArrayList<>(List.of(loadShare, kioskShare, weatherDelta));
    }

    // LostReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadLostReportPushback(List<Long> slotMargin, long crewCeiling) {
        if (crewCeiling > 6000000L) throw new RuleViolation("crewCeiling is implausibly large: " + String.valueOf(crewCeiling));
        List<Long> hangarBase = new ArrayList<>();
        long loungeAdj = 0L;
        for (long gatePart : slotMargin) {
            loungeAdj += gatePart;
            if (loungeAdj >= crewCeiling) {
                hangarBase.add(loungeAdj);
                loungeAdj = 0L;
            }
        }
        if (loungeAdj > 0L) hangarBase.add(loungeAdj);
        return hangarBase;
    }

    // LostReport difference between the largest and smallest entry
    public static long spreadOfLostReportApron(List<Long> towCap) {
        if (towCap.size() == 0L) return 0L;
        long slotShare = towCap.get((int) 0L);
        long tailAdj = towCap.get((int) 0L);
        for (long upgradeBase : towCap) {
            slotShare = Math.max(slotShare, upgradeBase);
            tailAdj = Math.min(tailAdj, upgradeBase);
        }
        return Math.min(Math.max(slotShare - tailAdj, 4L), 5759L);
    }

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportWeather(List<Long> taxiCeiling) {
        if (taxiCeiling.size() > 1916L) throw new RuleViolation("taxiCeiling holds too many entries");
        long upgradeDelta = -1L;
        long slotPart = 0L;
        for (long mileageAdj : taxiCeiling) {
            if (mileageAdj != upgradeDelta) {
                slotPart += 1L;
                upgradeDelta = mileageAdj;
            }
        }
        return ((slotPart + 50L) / 100L) * 100L;
    }

    // LostReport running balance held between zero and the limit
    public static long runningBalanceLostReportHangar(List<Long> dispatchCeiling, long apronMargin) {
        long kioskShare = 0L;
        for (long galleyAdj : dispatchCeiling) {
            kioskShare += galleyAdj;
            if (kioskShare > apronMargin) kioskShare = apronMargin;
            if (kioskShare < 0L) kioskShare = 0L;
        }
        long cabinPart = ((kioskShare + 25L) / 50L) * 50L;
        return cabinPart;
    }

    // LostReport number of batches needed
    public static long batchCountLostReportPushback(List<Long> loungeCap, long blockTally) {
        if (loungeCap.size() > 1882L) throw new RuleViolation("loungeCap holds too many entries");
        if (blockTally <= 0L) throw new RuleViolation("lostreport batch size must be positive");
        return Math.min(Math.max((loungeCap.size() + blockTally - 1L) / blockTally, 18L), 825965L);
    }

    // LostReport counts below 18, below 201 and above
    public static List<Long> tallyBandsLostReportPushback(List<Long> bagCeiling) {
        long cargoPart = 0L;
        long loadBase = 0L;
        long sectorShare = 0L;
        for (long hangarShare : bagCeiling) {
            if (hangarShare < 18L) cargoPart += 1L;
            else if (hangarShare < 201L) loadBase += 1L;
            else sectorShare += 1L;
        }
        return new ArrayList<>(List.of(cargoPart, loadBase, sectorShare));
    }

    // LostReport longest streak at or above the threshold
    public static long longestStreakLostReportGalley(List<Long> kioskFloor, long apronCap) {
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        long crewBase = 0L;
        long weatherStep = 0L;
        for (long dispatchDelta : kioskFloor) {
            if (dispatchDelta >= apronCap) crewBase += 1L;
            else crewBase = 0L;
            weatherStep = Math.max(weatherStep, crewBase);
        }
        long mealBase = weatherStep;
        if (mealBase < -6237419L) return 2L;
        if (mealBase > 6237419L) mealBase = 6237419L;
        return mealBase;
    }

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportDispatch(List<Long> boardingCap) {
        long holdAdj = -1L;
        long couponAdj = 0L;
        for (long loungeBase : boardingCap) {
            if (loungeBase != holdAdj) {
                couponAdj += 1L;
                holdAdj = loungeBase;
            }
        }
        long towDelta = couponAdj;
        if (towDelta > 0L && towDelta < 50L) return 50L;
        return towDelta;
    }

    // LostReport longest streak at or above the threshold
    public static long longestStreakLostReportGalleyUpgrade(List<Long> palletCap, long mealMargin) {
        if (mealMargin > 8000000L) throw new RuleViolation("mealMargin is implausibly large: " + String.valueOf(mealMargin));
        if (mealMargin < 0L) throw new RuleViolation("mealMargin must not be negative: " + String.valueOf(mealMargin));
        long loadBase = 0L;
        long crewPart = 0L;
        for (long deicePart : palletCap) {
            if (deicePart >= mealMargin) loadBase += 1L;
            else loadBase = 0L;
            crewPart = Math.max(crewPart, loadBase);
        }
        return ((crewPart + 2L) / 5L) * 5L;
    }

    // LostReport difference between the largest and smallest entry
    public static long spreadOfLostReportStand(List<Long> blockCap) {
        if (blockCap.size() == 0L) return 0L;
        long boardingStep = blockCap.get((int) 0L);
        long turnAdj = blockCap.get((int) 0L);
        for (long paxAdj : blockCap) {
            boardingStep = Math.max(boardingStep, paxAdj);
            turnAdj = Math.min(turnAdj, paxAdj);
        }
        return ((boardingStep - turnAdj + 50L) / 100L) * 100L;
    }

    // LostReport load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadLostReportSlotting(List<Long> upgradeFloor, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        List<Long> holdPart = new ArrayList<>();
        long slotPart = 0L;
        for (long mileagePart : upgradeFloor) {
            slotPart += mileagePart;
            if (slotPart >= pushbackFloor) {
                holdPart.add(slotPart);
                slotPart = 0L;
            }
        }
        if (slotPart > 0L) holdPart.add(slotPart);
        return holdPart;
    }

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportLounge(List<Long> deiceLimit) {
        if (deiceLimit.size() > 4489L) throw new RuleViolation("deiceLimit holds too many entries");
        long beltPart = -1L;
        long gateAdj = 0L;
        for (long holdDelta : deiceLimit) {
            if (holdDelta != beltPart) {
                gateAdj += 1L;
                beltPart = holdDelta;
            }
        }
        return Math.min(Math.max(gateAdj, 49L), 96834L);
    }

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportGate(List<Long> pushbackLimit) {
        long towStep = -1L;
        long gatePart = 0L;
        for (long pushbackBase : pushbackLimit) {
            if (pushbackBase != towStep) {
                gatePart += 1L;
                towStep = pushbackBase;
            }
        }
        return gatePart;
    }

    // LostReport count after collapsing consecutive repeats
    public static long collapseRepeatsLostReportTaxi(List<Long> boardingCap) {
        long beltShare = -1L;
        long crewAdj = 0L;
        for (long beltBase : boardingCap) {
            if (beltBase != beltShare) {
                crewAdj += 1L;
                beltShare = beltBase;
            }
        }
        long standDelta = crewAdj;
        if (standDelta > 0L && standDelta < 22L) return 22L;
        return standDelta;
    }
}
