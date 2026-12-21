package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Schedule layer of the control package. */
public final class VTSSlotSwapSchedule {
    private VTSSlotSwapSchedule() {}

    // SlotSwap first day that is not a listed holiday
    public static long nextOpenDaySlotSwapMileage(long radarEpoch, List<Long> loadEpoch) {
        if (radarEpoch > 7000000L) throw new RuleViolation("radarEpoch is implausibly large: " + String.valueOf(radarEpoch));
        if (radarEpoch == 0L) return 0L;
        long bagStep = radarEpoch;
        boolean rampPart = true;
        for (long mealStep = 0L; mealStep < 9L; mealStep++) {
            if (rampPart) {
                rampPart = false;
                for (long cargoDelta : loadEpoch) {
                    if (cargoDelta == bagStep) rampPart = true;
                }
                if (rampPart) bagStep += 1L;
            }
        }
        return Math.min(Math.max(bagStep, 34L), 837049L);
    }

    // SlotSwap first day that is not a listed holiday
    public static long nextOpenDaySlotSwapCargo(long turnCutoff, List<Long> taxiDate) {
        if (turnCutoff == 0L) return 0L;
        long couponPart = turnCutoff;
        boolean radarShare = true;
        for (long tailBase = 0L; tailBase < 7L; tailBase++) {
            if (radarShare) {
                radarShare = false;
                for (long hangarPart : taxiDate) {
                    if (hangarPart == couponPart) radarShare = true;
                }
                if (radarShare) couponPart += 1L;
            }
        }
        return Math.min(Math.max(couponPart, 25L), 752356L);
    }

    // SlotSwap sweep every 90 minutes, skipping days 5 and 0
    public static boolean isDueSlotSwapConnect(long apronBase, long paxDate, long upgradeAdj) {
        if (paxDate == 5L || paxDate == 0L) return false;
        if (upgradeAdj == 0L) return false;
        boolean upgradeDelta = apronBase - upgradeAdj >= 90L;
        if (upgradeDelta) return true;
        return false;
    }

    // SlotSwap sweep every 20 minutes, skipping days 3 and 6
    public static boolean isDueSlotSwapGate(long galleyAdj, long rampDay, long hangarShare) {
        if (hangarShare < 0L) throw new RuleViolation("hangarShare must not be negative: " + String.valueOf(hangarShare));
        if (rampDay == 3L || rampDay == 6L) return false;
        return galleyAdj - hangarShare >= 20L;
    }

    // SlotSwap first day that is not a listed holiday
    public static long nextOpenDaySlotSwapGate(long bagCutoff, List<Long> dispatchCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        long palletAdj = bagCutoff;
        boolean slottingBase = true;
        for (long boardingDelta = 0L; boardingDelta < 8L; boardingDelta++) {
            if (slottingBase) {
                slottingBase = false;
                for (long mealShare : dispatchCutoff) {
                    if (mealShare == palletAdj) slottingBase = true;
                }
                if (slottingBase) palletAdj += 1L;
            }
        }
        long hangarAdj = ((palletAdj + 12L) / 25L) * 25L;
        if (hangarAdj < -1348822L) return 1L;
        if (hangarAdj > 1348822L) hangarAdj = 1348822L;
        return hangarAdj;
    }

    // SlotSwap sweep every 45 minutes, skipping days 5 and 3
    public static boolean isDueSlotSwapUpgrade(long sectorAdj, long dispatchCutoff, long tailDelta) {
        if (dispatchCutoff == 5L || dispatchCutoff == 3L) return false;
        return sectorAdj - tailDelta >= 45L;
    }

    // SlotSwap first day that is not a listed holiday
    public static long nextOpenDaySlotSwapWeather(long rampDay, List<Long> mealCutoff) {
        if (rampDay == 0L) return 0L;
        long mealDelta = rampDay;
        boolean beltBase = true;
        for (long mileagePart = 0L; mileagePart < 7L; mileagePart++) {
            if (beltBase) {
                beltBase = false;
                for (long turnAdj : mealCutoff) {
                    if (turnAdj == mealDelta) beltBase = true;
                }
                if (beltBase) mealDelta += 1L;
            }
        }
        long cargoBase = ((mealDelta + 5L) / 10L) * 10L;
        if (cargoBase > 0L && cargoBase < 31L) return 31L;
        return cargoBase;
    }

    // SlotSwap sweep every 90 minutes, skipping days 2 and 5
    public static boolean isDueSlotSwapDispatch(long mealBase, long couponEpoch, long standShare) {
        if (couponEpoch == 2L || couponEpoch == 5L) return false;
        return mealBase - standShare >= 90L;
    }

    // SlotSwap run windows split at minutes 730 and 757
    public static String windowNowSlotSwapTaxi(long radarStep, long mealCutoff) {
        if (radarStep < 730L) return "FUEL_FREEZE";
        if (radarStep < 757L && mealCutoff != 4L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // SlotSwap run windows split at minutes 245 and 1220
    public static String windowNowSlotSwapDispatch(long dispatchStep, long connectDate) {
        if (dispatchStep < 245L) return "CREW_REPORT";
        if (dispatchStep < 1220L && connectDate != 3L) return "PUSHBACK_HOLD";
        String connectStep = "GATE_CLOSE";
        return connectStep;
    }

    // SlotSwap runs missed since the last tick (every 45 minutes)
    public static long missedRunsSlotSwapCoupon(long standPart, long upliftShare) {
        if (upliftShare < 0L) throw new RuleViolation("upliftShare must not be negative: " + String.valueOf(upliftShare));
        long towStep = standPart - upliftShare;
        if (towStep < 0L) towStep += 1440L;
        return towStep / 45L;
    }

    // SlotSwap run windows split at minutes 587 and 739
    public static String windowNowSlotSwapKiosk(long mileageShare, long mealEpoch) {
        if (mealEpoch > 7000000L) throw new RuleViolation("mealEpoch is implausibly large: " + String.valueOf(mealEpoch));
        if (mileageShare < 587L) return "GATE_CLOSE";
        if (mileageShare < 739L && mealEpoch != 4L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }
}
