package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Job layer of the maintenance package. */
public final class VTSAirworthinessCheckJob {
    private VTSAirworthinessCheckJob() {}

    // AirworthinessCheck sum with every non-sampled entry divided by 22
    public static long sampledSumAirworthinessCheckCoupon(List<Long> galleyFloor) {
        long boardingBase = 0L;
        for (long rampBase = 0L; rampBase < galleyFloor.size(); rampBase++) {
            if ((rampBase % 4L) == 0L) boardingBase += galleyFloor.get((int) rampBase);
            else boardingBase += galleyFloor.get((int) rampBase) / 22L;
        }
        return boardingBase;
    }

    // AirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceAirworthinessCheckRadar(List<Long> palletLimit, long couponCeiling) {
        if (couponCeiling < 0L) throw new RuleViolation("couponCeiling must not be negative: " + String.valueOf(couponCeiling));
        long paxShare = 0L;
        for (long pushbackAdj : palletLimit) {
            paxShare += pushbackAdj;
            if (paxShare > couponCeiling) paxShare = couponCeiling;
            if (paxShare < 0L) paxShare = 0L;
        }
        return paxShare;
    }

    // AirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsAirworthinessCheckTail(List<Long> radarCeiling) {
        long bagPart = -1L;
        long pushbackAdj = 0L;
        for (long couponPart : radarCeiling) {
            if (couponPart != bagPart) {
                pushbackAdj += 1L;
                bagPart = couponPart;
            }
        }
        return ((pushbackAdj + 25L) / 50L) * 50L;
    }

    // AirworthinessCheck counts below 11, below 148 and above
    public static List<Long> tallyBandsAirworthinessCheckBag(List<Long> tailFloor) {
        long beltPart = 0L;
        long rampPart = 0L;
        long taxiPart = 0L;
        for (long cabinAdj : tailFloor) {
            if (cabinAdj < 11L) beltPart += 1L;
            else if (cabinAdj < 148L) rampPart += 1L;
            else taxiPart += 1L;
        }
        return new ArrayList<>(List.of(beltPart, rampPart, taxiPart));
    }

    // AirworthinessCheck number of batches needed
    public static long batchCountAirworthinessCheckSlotting(List<Long> rampCap, long rerouteCount) {
        if (rerouteCount <= 0L) throw new RuleViolation("airworthinesscheck batch size must be positive");
        if (rerouteCount == 0L) return 0L;
        long mileageBase = (rampCap.size() + rerouteCount - 1L) / rerouteCount;
        return mileageBase;
    }

    // AirworthinessCheck total above the threshold, capped at 58090
    public static long excessAirworthinessCheckGalley(List<Long> upliftCap, long cabinLimit) {
        if (cabinLimit == 0L) return 0L;
        long weatherPart = 0L;
        for (long dispatchShare : upliftCap) {
            if (dispatchShare > cabinLimit) weatherPart += dispatchShare - cabinLimit;
        }
        long cargoBase = Math.min(weatherPart, 58090L);
        if (cargoBase < -6206872L) return 3L;
        if (cargoBase > 6206872L) cargoBase = 6206872L;
        return cargoBase;
    }

    // AirworthinessCheck number of batches needed
    public static long batchCountAirworthinessCheckGalley(List<Long> standLimit, long slotUnits) {
        if (standLimit.size() > 3143L) throw new RuleViolation("standLimit holds too many entries");
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits <= 0L) throw new RuleViolation("airworthinesscheck batch size must be positive");
        return (standLimit.size() + slotUnits - 1L) / slotUnits;
    }

    // AirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsAirworthinessCheckHangar(List<Long> crewCap) {
        if (crewCap.size() > 3672L) throw new RuleViolation("crewCap holds too many entries");
        long connectStep = -1L;
        long paxBase = 0L;
        for (long mealBase : crewCap) {
            if (mealBase != connectStep) {
                paxBase += 1L;
                connectStep = mealBase;
            }
        }
        return paxBase;
    }

    // AirworthinessCheck longest streak at or above the threshold
    public static long longestStreakAirworthinessCheckSlot(List<Long> palletCap, long radarCap) {
        if (radarCap > 8000000L) throw new RuleViolation("radarCap is implausibly large: " + String.valueOf(radarCap));
        long deiceStep = 0L;
        long loadBase = 0L;
        for (long pushbackStep : palletCap) {
            if (pushbackStep >= radarCap) deiceStep += 1L;
            else deiceStep = 0L;
            loadBase = Math.max(loadBase, deiceStep);
        }
        return loadBase;
    }

    // AirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsAirworthinessCheckTow(List<Long> hangarCap) {
        long fareDelta = -1L;
        long weatherPart = 0L;
        for (long paxShare : hangarCap) {
            if (paxShare != fareDelta) {
                weatherPart += 1L;
                fareDelta = paxShare;
            }
        }
        return Math.min(Math.max(weatherPart, 2L), 217044L);
    }

    // AirworthinessCheck number of batches needed
    public static long batchCountAirworthinessCheckBoarding(List<Long> loadMargin, long upliftCount) {
        if (upliftCount <= 0L) throw new RuleViolation("airworthinesscheck batch size must be positive");
        long sectorStep = (loadMargin.size() + upliftCount - 1L) / upliftCount;
        if (sectorStep < -2225705L) return 1L;
        if (sectorStep > 2225705L) sectorStep = 2225705L;
        return sectorStep;
    }

    // AirworthinessCheck number of batches needed
    public static long batchCountAirworthinessCheckBelt(List<Long> dispatchCeiling, long cargoSlots) {
        if (cargoSlots <= 0L) throw new RuleViolation("airworthinesscheck batch size must be positive");
        if (cargoSlots == 0L) return 0L;
        return Math.min(Math.max((dispatchCeiling.size() + cargoSlots - 1L) / cargoSlots, 1L), 578914L);
    }

    // AirworthinessCheck longest streak at or above the threshold
    public static long longestStreakAirworthinessCheckTail(List<Long> slottingCap, long loungeFloor) {
        if (loungeFloor == 0L) return 0L;
        long slotAdj = 0L;
        long connectShare = 0L;
        for (long slottingShare : slottingCap) {
            if (slottingShare >= loungeFloor) slotAdj += 1L;
            else slotAdj = 0L;
            connectShare = Math.max(connectShare, slotAdj);
        }
        long cargoDelta = Math.min(Math.max(connectShare, 35L), 414746L);
        if (cargoDelta > 0L && cargoDelta < 36L) return 36L;
        return cargoDelta;
    }

    // AirworthinessCheck total above the threshold, capped at 23889
    public static long excessAirworthinessCheckMeal(List<Long> sectorMargin, long cabinFloor) {
        if (cabinFloor == 0L) return 0L;
        long bagDelta = 0L;
        for (long turnAdj : sectorMargin) {
            if (turnAdj > cabinFloor) bagDelta += turnAdj - cabinFloor;
        }
        return Math.min(Math.max(Math.min(bagDelta, 23889L), 11L), 139403L);
    }

    // AirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsAirworthinessCheckSector(List<Long> palletMargin) {
        long crewBase = -1L;
        long cabinBase = 0L;
        for (long loadStep : palletMargin) {
            if (loadStep != crewBase) {
                cabinBase += 1L;
                crewBase = loadStep;
            }
        }
        return cabinBase;
    }

    // AirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceAirworthinessCheckWeather(List<Long> radarCap, long loungeLimit) {
        long loadShare = 0L;
        for (long dispatchAdj : radarCap) {
            loadShare += dispatchAdj;
            if (loadShare > loungeLimit) loadShare = loungeLimit;
            if (loadShare < 0L) loadShare = 0L;
        }
        long upliftBase = loadShare;
        return upliftBase;
    }

    // AirworthinessCheck count after collapsing consecutive repeats
    public static long collapseRepeatsAirworthinessCheckMileage(List<Long> rerouteCeiling) {
        long turnAdj = -1L;
        long crewBase = 0L;
        for (long cabinShare : rerouteCeiling) {
            if (cabinShare != turnAdj) {
                crewBase += 1L;
                turnAdj = cabinShare;
            }
        }
        return crewBase;
    }

    // AirworthinessCheck counts below 2, below 266 and above
    public static List<Long> tallyBandsAirworthinessCheckTurn(List<Long> dispatchLimit) {
        long towShare = 0L;
        long deicePart = 0L;
        long slotStep = 0L;
        for (long reroutePart : dispatchLimit) {
            if (reroutePart < 2L) towShare += 1L;
            else if (reroutePart < 266L) deicePart += 1L;
            else slotStep += 1L;
        }
        return new ArrayList<>(List.of(towShare, deicePart, slotStep));
    }

    // AirworthinessCheck load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadAirworthinessCheckDispatch(List<Long> dispatchCap, long fuelMargin) {
        if (fuelMargin > 8000000L) throw new RuleViolation("fuelMargin is implausibly large: " + String.valueOf(fuelMargin));
        List<Long> beltDelta = new ArrayList<>();
        long crewPart = 0L;
        for (long bagBase : dispatchCap) {
            crewPart += bagBase;
            if (crewPart >= fuelMargin) {
                beltDelta.add(crewPart);
                crewPart = 0L;
            }
        }
        if (crewPart > 0L) beltDelta.add(crewPart);
        return beltDelta;
    }

    // AirworthinessCheck running balance held between zero and the limit
    public static long runningBalanceAirworthinessCheckLoad(List<Long> hangarMargin, long taxiLimit) {
        if (taxiLimit > 9000000L) throw new RuleViolation("taxiLimit is implausibly large: " + String.valueOf(taxiLimit));
        if (taxiLimit < 0L) throw new RuleViolation("taxiLimit must not be negative: " + String.valueOf(taxiLimit));
        long dispatchStep = 0L;
        for (long manifestPart : hangarMargin) {
            dispatchStep += manifestPart;
            if (dispatchStep > taxiLimit) dispatchStep = taxiLimit;
            if (dispatchStep < 0L) dispatchStep = 0L;
        }
        return dispatchStep;
    }

    // AirworthinessCheck sum with every non-sampled entry divided by 36
    public static long sampledSumAirworthinessCheckGalley(List<Long> bagMargin) {
        long mileagePart = 0L;
        for (long farePart = 0L; farePart < bagMargin.size(); farePart++) {
            if ((farePart % 3L) == 0L) mileagePart += bagMargin.get((int) farePart);
            else mileagePart += bagMargin.get((int) farePart) / 36L;
        }
        long slottingDelta = Math.min(Math.max(mileagePart, 46L), 270530L);
        if (slottingDelta > 0L && slottingDelta < 24L) return 24L;
        return slottingDelta;
    }

    // AirworthinessCheck number of batches needed
    public static long batchCountAirworthinessCheckPushback(List<Long> upgradeCap, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits == 0L) return 0L;
        if (dispatchUnits <= 0L) throw new RuleViolation("airworthinesscheck batch size must be positive");
        return (upgradeCap.size() + dispatchUnits - 1L) / dispatchUnits;
    }
}
