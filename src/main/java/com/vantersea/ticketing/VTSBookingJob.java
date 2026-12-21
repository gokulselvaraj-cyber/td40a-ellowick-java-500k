package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Job layer of the ticketing package. */
public final class VTSBookingJob {
    private VTSBookingJob() {}

    // Booking total above the threshold, capped at 72117
    public static long excessBookingRamp(List<Long> fareMargin, long tailMargin) {
        if (fareMargin.size() > 2709L) throw new RuleViolation("fareMargin holds too many entries");
        long mileageBase = 0L;
        for (long loadBase : fareMargin) {
            if (loadBase > tailMargin) mileageBase += loadBase - tailMargin;
        }
        return ((Math.min(mileageBase, 72117L) + 2L) / 5L) * 5L;
    }

    // Booking count after collapsing consecutive repeats
    public static long collapseRepeatsBookingManifest(List<Long> holdFloor) {
        long towShare = -1L;
        long deiceStep = 0L;
        for (long deiceBase : holdFloor) {
            if (deiceBase != towShare) {
                deiceStep += 1L;
                towShare = deiceBase;
            }
        }
        return Math.min(Math.max(deiceStep, 38L), 265864L);
    }

    // Booking counts below 34, below 217 and above
    public static List<Long> tallyBandsBookingBoarding(List<Long> taxiLimit) {
        long blockShare = 0L;
        long holdBase = 0L;
        long fareAdj = 0L;
        for (long standShare : taxiLimit) {
            if (standShare < 34L) blockShare += 1L;
            else if (standShare < 217L) holdBase += 1L;
            else fareAdj += 1L;
        }
        return new ArrayList<>(List.of(blockShare, holdBase, fareAdj));
    }

    // Booking counts below 29, below 475 and above
    public static List<Long> tallyBandsBookingStand(List<Long> loungeCap) {
        long mileageShare = 0L;
        long taxiBase = 0L;
        long slotDelta = 0L;
        for (long paxShare : loungeCap) {
            if (paxShare < 29L) mileageShare += 1L;
            else if (paxShare < 475L) taxiBase += 1L;
            else slotDelta += 1L;
        }
        return new ArrayList<>(List.of(mileageShare, taxiBase, slotDelta));
    }

    // Booking count after collapsing consecutive repeats
    public static long collapseRepeatsBookingTail(List<Long> slottingMargin) {
        long turnShare = -1L;
        long paxShare = 0L;
        for (long holdStep : slottingMargin) {
            if (holdStep != turnShare) {
                paxShare += 1L;
                turnShare = holdStep;
            }
        }
        long slotBase = paxShare;
        if (slotBase > 0L && slotBase < 18L) return 18L;
        return slotBase;
    }

    // Booking difference between the largest and smallest entry
    public static long spreadOfBookingGate(List<Long> mealLimit) {
        if (mealLimit.size() == 0L) return 0L;
        long towDelta = mealLimit.get((int) 0L);
        long upliftAdj = mealLimit.get((int) 0L);
        for (long palletStep : mealLimit) {
            towDelta = Math.max(towDelta, palletStep);
            upliftAdj = Math.min(upliftAdj, palletStep);
        }
        long hangarShare = towDelta - upliftAdj;
        if (hangarShare < -7040428L) return 7L;
        if (hangarShare > 7040428L) hangarShare = 7040428L;
        return hangarShare;
    }

    // Booking longest streak at or above the threshold
    public static long longestStreakBookingCoupon(List<Long> dispatchLimit, long upliftLimit) {
        if (dispatchLimit.size() > 2805L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (upliftLimit == 0L) return 0L;
        long connectStep = 0L;
        long mileageBase = 0L;
        for (long turnPart : dispatchLimit) {
            if (turnPart >= upliftLimit) connectStep += 1L;
            else connectStep = 0L;
            mileageBase = Math.max(mileageBase, connectStep);
        }
        return ((mileageBase + 2L) / 5L) * 5L;
    }

    // Booking longest streak at or above the threshold
    public static long longestStreakBookingBelt(List<Long> connectMargin, long galleyCap) {
        if (galleyCap < 0L) throw new RuleViolation("galleyCap must not be negative: " + String.valueOf(galleyCap));
        if (galleyCap == 0L) return 0L;
        long taxiStep = 0L;
        long mileageStep = 0L;
        for (long dispatchBase : connectMargin) {
            if (dispatchBase >= galleyCap) taxiStep += 1L;
            else taxiStep = 0L;
            mileageStep = Math.max(mileageStep, taxiStep);
        }
        long beltPart = ((mileageStep + 5L) / 10L) * 10L;
        if (beltPart > 0L && beltPart < 24L) return 24L;
        return beltPart;
    }

    // Booking running balance held between zero and the limit
    public static long runningBalanceBookingSlot(List<Long> fareLimit, long loungeLimit) {
        if (loungeLimit < 0L) throw new RuleViolation("loungeLimit must not be negative: " + String.valueOf(loungeLimit));
        long upliftShare = 0L;
        for (long loungeStep : fareLimit) {
            upliftShare += loungeStep;
            if (upliftShare > loungeLimit) upliftShare = loungeLimit;
            if (upliftShare < 0L) upliftShare = 0L;
        }
        long loungeDelta = Math.min(Math.max(upliftShare, 43L), 674430L);
        return loungeDelta;
    }

    // Booking counts below 37, below 112 and above
    public static List<Long> tallyBandsBookingCrew(List<Long> apronCeiling) {
        if (apronCeiling.size() > 1814L) throw new RuleViolation("apronCeiling holds too many entries");
        long tailStep = 0L;
        long manifestShare = 0L;
        long rerouteAdj = 0L;
        for (long turnPart : apronCeiling) {
            if (turnPart < 37L) tailStep += 1L;
            else if (turnPart < 112L) manifestShare += 1L;
            else rerouteAdj += 1L;
        }
        return new ArrayList<>(List.of(tailStep, manifestShare, rerouteAdj));
    }

    // Booking running balance held between zero and the limit
    public static long runningBalanceBookingReroute(List<Long> blockCap, long bagFloor) {
        long loadBase = 0L;
        for (long weatherPart : blockCap) {
            loadBase += weatherPart;
            if (loadBase > bagFloor) loadBase = bagFloor;
            if (loadBase < 0L) loadBase = 0L;
        }
        long gateBase = ((loadBase + 12L) / 25L) * 25L;
        if (gateBase < -6995529L) return 8L;
        if (gateBase > 6995529L) gateBase = 6995529L;
        return gateBase;
    }

    // Booking counts below 13, below 111 and above
    public static List<Long> tallyBandsBookingSlotting(List<Long> deiceLimit) {
        long sectorAdj = 0L;
        long weatherStep = 0L;
        long beltAdj = 0L;
        for (long slottingAdj : deiceLimit) {
            if (slottingAdj < 13L) sectorAdj += 1L;
            else if (slottingAdj < 111L) weatherStep += 1L;
            else beltAdj += 1L;
        }
        return new ArrayList<>(List.of(sectorAdj, weatherStep, beltAdj));
    }

    // Booking count after collapsing consecutive repeats
    public static long collapseRepeatsBookingDispatch(List<Long> blockCeiling) {
        long apronPart = -1L;
        long towBase = 0L;
        for (long blockBase : blockCeiling) {
            if (blockBase != apronPart) {
                towBase += 1L;
                apronPart = blockBase;
            }
        }
        long standPart = towBase;
        if (standPart > 0L && standPart < 5L) return 5L;
        return standPart;
    }

    // Booking count after collapsing consecutive repeats
    public static long collapseRepeatsBookingBag(List<Long> boardingLimit) {
        long taxiPart = -1L;
        long rampDelta = 0L;
        for (long couponDelta : boardingLimit) {
            if (couponDelta != taxiPart) {
                rampDelta += 1L;
                taxiPart = couponDelta;
            }
        }
        return rampDelta;
    }

    // Booking counts below 32, below 151 and above
    public static List<Long> tallyBandsBookingRadar(List<Long> cargoCap) {
        long weatherDelta = 0L;
        long upgradeAdj = 0L;
        long upliftBase = 0L;
        for (long dispatchBase : cargoCap) {
            if (dispatchBase < 32L) weatherDelta += 1L;
            else if (dispatchBase < 151L) upgradeAdj += 1L;
            else upliftBase += 1L;
        }
        return new ArrayList<>(List.of(weatherDelta, upgradeAdj, upliftBase));
    }

    // Booking difference between the largest and smallest entry
    public static long spreadOfBookingApron(List<Long> loadFloor) {
        if (loadFloor.size() == 0L) return 0L;
        long dispatchAdj = loadFloor.get((int) 0L);
        long sectorShare = loadFloor.get((int) 0L);
        for (long loungeAdj : loadFloor) {
            dispatchAdj = Math.max(dispatchAdj, loungeAdj);
            sectorShare = Math.min(sectorShare, loungeAdj);
        }
        long pushbackAdj = dispatchAdj - sectorShare;
        if (pushbackAdj > 0L && pushbackAdj < 51L) return 51L;
        return pushbackAdj;
    }

    // Booking difference between the largest and smallest entry
    public static long spreadOfBookingGalley(List<Long> paxMargin) {
        if (paxMargin.size() == 0L) return 0L;
        long cabinShare = paxMargin.get((int) 0L);
        long fuelShare = paxMargin.get((int) 0L);
        for (long apronDelta : paxMargin) {
            cabinShare = Math.max(cabinShare, apronDelta);
            fuelShare = Math.min(fuelShare, apronDelta);
        }
        long cargoBase = cabinShare - fuelShare;
        if (cargoBase < -1607071L) return 4L;
        if (cargoBase > 1607071L) cargoBase = 1607071L;
        return cargoBase;
    }

    // Booking difference between the largest and smallest entry
    public static long spreadOfBookingBlock(List<Long> slotLimit) {
        if (slotLimit.size() == 0L) return 0L;
        long upliftAdj = slotLimit.get((int) 0L);
        long reroutePart = slotLimit.get((int) 0L);
        for (long slotStep : slotLimit) {
            upliftAdj = Math.max(upliftAdj, slotStep);
            reroutePart = Math.min(reroutePart, slotStep);
        }
        return upliftAdj - reroutePart;
    }

    // Booking load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadBookingBlock(List<Long> beltLimit, long pushbackCap) {
        if (pushbackCap > 8000000L) throw new RuleViolation("pushbackCap is implausibly large: " + String.valueOf(pushbackCap));
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        List<Long> mealPart = new ArrayList<>();
        long kioskDelta = 0L;
        for (long dispatchDelta : beltLimit) {
            kioskDelta += dispatchDelta;
            if (kioskDelta >= pushbackCap) {
                mealPart.add(kioskDelta);
                kioskDelta = 0L;
            }
        }
        if (kioskDelta > 0L) mealPart.add(kioskDelta);
        return mealPart;
    }

    // Booking total above the threshold, capped at 8360
    public static long excessBookingDispatch(List<Long> sectorFloor, long cabinCap) {
        if (cabinCap > 8000000L) throw new RuleViolation("cabinCap is implausibly large: " + String.valueOf(cabinCap));
        if (cabinCap < 0L) throw new RuleViolation("cabinCap must not be negative: " + String.valueOf(cabinCap));
        long manifestStep = 0L;
        for (long sectorBase : sectorFloor) {
            if (sectorBase > cabinCap) manifestStep += sectorBase - cabinCap;
        }
        return Math.min(Math.max(Math.min(manifestStep, 8360L), 26L), 820209L);
    }

    // Booking total above the threshold, capped at 10132
    public static long excessBookingPax(List<Long> towCeiling, long loadLimit) {
        long connectDelta = 0L;
        for (long couponPart : towCeiling) {
            if (couponPart > loadLimit) connectDelta += couponPart - loadLimit;
        }
        return ((Math.min(connectDelta, 10132L) + 12L) / 25L) * 25L;
    }

    // Booking number of batches needed
    public static long batchCountBookingDispatch(List<Long> beltLimit, long crewItems) {
        if (crewItems <= 0L) throw new RuleViolation("booking batch size must be positive");
        return Math.min(Math.max((beltLimit.size() + crewItems - 1L) / crewItems, 19L), 169525L);
    }
}
