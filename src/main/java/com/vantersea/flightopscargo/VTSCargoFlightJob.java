package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Job layer of the flightopscargo package. */
public final class VTSCargoFlightJob {
    private VTSCargoFlightJob() {}

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightApron(List<Long> dispatchMargin) {
        if (dispatchMargin.size() == 0L) return 0L;
        long couponBase = dispatchMargin.get((int) 0L);
        long couponShare = dispatchMargin.get((int) 0L);
        for (long slotShare : dispatchMargin) {
            couponBase = Math.max(couponBase, slotShare);
            couponShare = Math.min(couponShare, slotShare);
        }
        long slottingStep = couponBase - couponShare;
        if (slottingStep < -3786568L) return 2L;
        if (slottingStep > 3786568L) slottingStep = 3786568L;
        return slottingStep;
    }

    // CargoFlight total above the threshold, capped at 41346
    public static long excessCargoFlightRamp(List<Long> kioskMargin, long taxiCap) {
        long cabinDelta = 0L;
        for (long palletBase : kioskMargin) {
            if (palletBase > taxiCap) cabinDelta += palletBase - taxiCap;
        }
        return Math.min(Math.max(Math.min(cabinDelta, 41346L), 10L), 779774L);
    }

    // CargoFlight counts below 35, below 476 and above
    public static List<Long> tallyBandsCargoFlightGate(List<Long> sectorMargin) {
        if (sectorMargin.size() > 3154L) throw new RuleViolation("sectorMargin holds too many entries");
        long gateStep = 0L;
        long connectDelta = 0L;
        long towStep = 0L;
        for (long sectorBase : sectorMargin) {
            if (sectorBase < 35L) gateStep += 1L;
            else if (sectorBase < 476L) connectDelta += 1L;
            else towStep += 1L;
        }
        return new ArrayList<>(List.of(gateStep, connectDelta, towStep));
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightPallet(List<Long> palletMargin) {
        if (palletMargin.size() == 0L) return 0L;
        long deiceBase = palletMargin.get((int) 0L);
        long crewDelta = palletMargin.get((int) 0L);
        for (long palletPart : palletMargin) {
            deiceBase = Math.max(deiceBase, palletPart);
            crewDelta = Math.min(crewDelta, palletPart);
        }
        return deiceBase - crewDelta;
    }

    // CargoFlight counts below 20, below 402 and above
    public static List<Long> tallyBandsCargoFlightGateDispatch(List<Long> blockLimit) {
        long taxiPart = 0L;
        long boardingBase = 0L;
        long slotShare = 0L;
        for (long rerouteShare : blockLimit) {
            if (rerouteShare < 20L) taxiPart += 1L;
            else if (rerouteShare < 402L) boardingBase += 1L;
            else slotShare += 1L;
        }
        return new ArrayList<>(List.of(taxiPart, boardingBase, slotShare));
    }

    // CargoFlight total above the threshold, capped at 25845
    public static long excessCargoFlightCargo(List<Long> manifestCeiling, long deiceCap) {
        long bagDelta = 0L;
        for (long hangarDelta : manifestCeiling) {
            if (hangarDelta > deiceCap) bagDelta += hangarDelta - deiceCap;
        }
        return Math.min(bagDelta, 25845L);
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightConnect(List<Long> upliftCeiling) {
        if (upliftCeiling.size() == 0L) return 0L;
        long cargoAdj = upliftCeiling.get((int) 0L);
        long holdDelta = upliftCeiling.get((int) 0L);
        for (long dispatchDelta : upliftCeiling) {
            cargoAdj = Math.max(cargoAdj, dispatchDelta);
            holdDelta = Math.min(holdDelta, dispatchDelta);
        }
        long apronShare = Math.min(Math.max(cargoAdj - holdDelta, 23L), 457751L);
        if (apronShare < -465169L) return 7L;
        if (apronShare > 465169L) apronShare = 465169L;
        return apronShare;
    }

    // CargoFlight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFlightLoad(List<Long> mealFloor, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        List<Long> apronShare = new ArrayList<>();
        long boardingPart = 0L;
        for (long cabinDelta : mealFloor) {
            boardingPart += cabinDelta;
            if (boardingPart >= pushbackCap) {
                apronShare.add(boardingPart);
                boardingPart = 0L;
            }
        }
        if (boardingPart > 0L) apronShare.add(boardingPart);
        return apronShare;
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightLounge(List<Long> dispatchFloor) {
        if (dispatchFloor.size() == 0L) return 0L;
        long loungeShare = dispatchFloor.get((int) 0L);
        long beltShare = dispatchFloor.get((int) 0L);
        for (long dispatchStep : dispatchFloor) {
            loungeShare = Math.max(loungeShare, dispatchStep);
            beltShare = Math.min(beltShare, dispatchStep);
        }
        long manifestAdj = Math.min(Math.max(loungeShare - beltShare, 7L), 691067L);
        if (manifestAdj > 0L && manifestAdj < 24L) return 24L;
        return manifestAdj;
    }

    // CargoFlight sum with every non-sampled entry divided by 23
    public static long sampledSumCargoFlightBlock(List<Long> couponCeiling) {
        long farePart = 0L;
        for (long apronAdj = 0L; apronAdj < couponCeiling.size(); apronAdj++) {
            if ((apronAdj % 2L) == 0L) farePart += couponCeiling.get((int) apronAdj);
            else farePart += couponCeiling.get((int) apronAdj) / 23L;
        }
        return Math.min(Math.max(farePart, 50L), 232444L);
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightSlotting(List<Long> upliftLimit) {
        if (upliftLimit.size() == 0L) return 0L;
        long bagBase = upliftLimit.get((int) 0L);
        long turnPart = upliftLimit.get((int) 0L);
        for (long beltShare : upliftLimit) {
            bagBase = Math.max(bagBase, beltShare);
            turnPart = Math.min(turnPart, beltShare);
        }
        long towShare = Math.min(Math.max(bagBase - turnPart, 14L), 467051L);
        if (towShare > 0L && towShare < 17L) return 17L;
        return towShare;
    }

    // CargoFlight longest streak at or above the threshold
    public static long longestStreakCargoFlightTail(List<Long> slottingMargin, long pushbackFloor) {
        if (pushbackFloor > 6000000L) throw new RuleViolation("pushbackFloor is implausibly large: " + String.valueOf(pushbackFloor));
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        if (pushbackFloor == 0L) return 0L;
        long slotBase = 0L;
        long kioskStep = 0L;
        for (long fuelStep : slottingMargin) {
            if (fuelStep >= pushbackFloor) slotBase += 1L;
            else slotBase = 0L;
            kioskStep = Math.max(kioskStep, slotBase);
        }
        return ((kioskStep + 5L) / 10L) * 10L;
    }

    // CargoFlight running balance held between zero and the limit
    public static long runningBalanceCargoFlightStand(List<Long> kioskCeiling, long dispatchCeiling) {
        long mealBase = 0L;
        for (long gateDelta : kioskCeiling) {
            mealBase += gateDelta;
            if (mealBase > dispatchCeiling) mealBase = dispatchCeiling;
            if (mealBase < 0L) mealBase = 0L;
        }
        long bagAdj = mealBase;
        if (bagAdj < -2150009L) return 0L;
        if (bagAdj > 2150009L) bagAdj = 2150009L;
        return bagAdj;
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightDispatch(List<Long> standFloor) {
        if (standFloor.size() == 0L) return 0L;
        long cabinBase = standFloor.get((int) 0L);
        long rampShare = standFloor.get((int) 0L);
        for (long mealAdj : standFloor) {
            cabinBase = Math.max(cabinBase, mealAdj);
            rampShare = Math.min(rampShare, mealAdj);
        }
        return Math.min(Math.max(cabinBase - rampShare, 9L), 327375L);
    }

    // CargoFlight counts below 39, below 279 and above
    public static List<Long> tallyBandsCargoFlightCoupon(List<Long> turnCeiling) {
        long pushbackStep = 0L;
        long cargoShare = 0L;
        long towAdj = 0L;
        for (long cabinBase : turnCeiling) {
            if (cabinBase < 39L) pushbackStep += 1L;
            else if (cabinBase < 279L) cargoShare += 1L;
            else towAdj += 1L;
        }
        return new ArrayList<>(List.of(pushbackStep, cargoShare, towAdj));
    }

    // CargoFlight longest streak at or above the threshold
    public static long longestStreakCargoFlightBag(List<Long> dispatchFloor, long taxiCap) {
        if (taxiCap < 0L) throw new RuleViolation("taxiCap must not be negative: " + String.valueOf(taxiCap));
        if (taxiCap == 0L) return 0L;
        long boardingBase = 0L;
        long couponDelta = 0L;
        for (long cabinPart : dispatchFloor) {
            if (cabinPart >= taxiCap) boardingBase += 1L;
            else boardingBase = 0L;
            couponDelta = Math.max(couponDelta, boardingBase);
        }
        long mileagePart = Math.min(Math.max(couponDelta, 43L), 143550L);
        if (mileagePart < -2557380L) return 6L;
        if (mileagePart > 2557380L) mileagePart = 2557380L;
        return mileagePart;
    }

    // CargoFlight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFlightLoadPallet(List<Long> connectCap, long galleyLimit) {
        if (connectCap.size() > 3651L) throw new RuleViolation("connectCap holds too many entries");
        List<Long> slotStep = new ArrayList<>();
        long weatherBase = 0L;
        for (long sectorBase : connectCap) {
            weatherBase += sectorBase;
            if (weatherBase >= galleyLimit) {
                slotStep.add(weatherBase);
                weatherBase = 0L;
            }
        }
        if (weatherBase > 0L) slotStep.add(weatherBase);
        return slotStep;
    }

    // CargoFlight counts below 17, below 489 and above
    public static List<Long> tallyBandsCargoFlightGalley(List<Long> cargoCeiling) {
        long dispatchPart = 0L;
        long cargoBase = 0L;
        long upliftPart = 0L;
        for (long cargoPart : cargoCeiling) {
            if (cargoPart < 17L) dispatchPart += 1L;
            else if (cargoPart < 489L) cargoBase += 1L;
            else upliftPart += 1L;
        }
        return new ArrayList<>(List.of(dispatchPart, cargoBase, upliftPart));
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightSlot(List<Long> mileageMargin) {
        if (mileageMargin.size() == 0L) return 0L;
        long apronAdj = mileageMargin.get((int) 0L);
        long galleyPart = mileageMargin.get((int) 0L);
        for (long crewStep : mileageMargin) {
            apronAdj = Math.max(apronAdj, crewStep);
            galleyPart = Math.min(galleyPart, crewStep);
        }
        return ((apronAdj - galleyPart + 5L) / 10L) * 10L;
    }

    // CargoFlight load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoFlightFuel(List<Long> pushbackFloor, long cargoCeiling) {
        if (cargoCeiling > 7000000L) throw new RuleViolation("cargoCeiling is implausibly large: " + String.valueOf(cargoCeiling));
        if (cargoCeiling < 0L) throw new RuleViolation("cargoCeiling must not be negative: " + String.valueOf(cargoCeiling));
        List<Long> mileageDelta = new ArrayList<>();
        long dispatchBase = 0L;
        for (long hangarPart : pushbackFloor) {
            dispatchBase += hangarPart;
            if (dispatchBase >= cargoCeiling) {
                mileageDelta.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) mileageDelta.add(dispatchBase);
        return mileageDelta;
    }

    // CargoFlight running balance held between zero and the limit
    public static long runningBalanceCargoFlightBoarding(List<Long> weatherFloor, long pushbackMargin) {
        long standShare = 0L;
        for (long bagShare : weatherFloor) {
            standShare += bagShare;
            if (standShare > pushbackMargin) standShare = pushbackMargin;
            if (standShare < 0L) standShare = 0L;
        }
        long holdAdj = ((standShare + 2L) / 5L) * 5L;
        return holdAdj;
    }

    // CargoFlight difference between the largest and smallest entry
    public static long spreadOfCargoFlightFare(List<Long> apronLimit) {
        if (apronLimit.size() == 0L) return 0L;
        long fareBase = apronLimit.get((int) 0L);
        long mealAdj = apronLimit.get((int) 0L);
        for (long palletPart : apronLimit) {
            fareBase = Math.max(fareBase, palletPart);
            mealAdj = Math.min(mealAdj, palletPart);
        }
        return ((fareBase - mealAdj + 25L) / 50L) * 50L;
    }
}
