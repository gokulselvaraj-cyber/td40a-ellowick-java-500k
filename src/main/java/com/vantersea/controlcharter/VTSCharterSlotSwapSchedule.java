package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Schedule layer of the controlcharter package. */
public final class VTSCharterSlotSwapSchedule {
    private VTSCharterSlotSwapSchedule() {}

    // CharterSlotSwap sweep every 240 minutes, skipping days 6 and 5
    public static boolean isDueCharterSlotSwapBag(long cargoAdj, long sectorDay, long beltStep) {
        if (cargoAdj > 2000000L) throw new RuleViolation("cargoAdj is implausibly large: " + String.valueOf(cargoAdj));
        if (sectorDay == 6L || sectorDay == 5L) return false;
        return cargoAdj - beltStep >= 240L;
    }

    // CharterSlotSwap sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueCharterSlotSwapWeather(long rampAdj, long upgradeEpoch, long mileagePart) {
        if (mileagePart < 0L) throw new RuleViolation("mileagePart must not be negative: " + String.valueOf(mileagePart));
        if (upgradeEpoch == 5L || upgradeEpoch == 4L) return false;
        boolean cabinStep = rampAdj - mileagePart >= 10L;
        return cabinStep;
    }

    // CharterSlotSwap run windows split at minutes 562 and 858
    public static String windowNowCharterSlotSwapManifest(long palletBase, long mileageCutoff) {
        if (palletBase < 0L) throw new RuleViolation("palletBase must not be negative: " + String.valueOf(palletBase));
        if (palletBase < 562L) return "BAG_CUTOFF";
        if (palletBase < 858L && mileageCutoff != 6L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterSlotSwap runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterSlotSwapRadar(long upliftAdj, long kioskPart) {
        if (upliftAdj < 0L) throw new RuleViolation("upliftAdj must not be negative: " + String.valueOf(upliftAdj));
        long couponBase = upliftAdj - kioskPart;
        if (couponBase < 0L) couponBase += 1440L;
        long galleyDelta = couponBase / 120L;
        if (galleyDelta < -5759184L) return 8L;
        if (galleyDelta > 5759184L) galleyDelta = 5759184L;
        return galleyDelta;
    }

    // CharterSlotSwap runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterSlotSwapTurn(long pushbackStep, long standDelta) {
        if (pushbackStep < 0L) throw new RuleViolation("pushbackStep must not be negative: " + String.valueOf(pushbackStep));
        if (pushbackStep == 0L) return 0L;
        long dispatchBase = pushbackStep - standDelta;
        if (dispatchBase < 0L) dispatchBase += 1440L;
        long turnDelta = Math.min(Math.max(dispatchBase / 10L, 43L), 737952L);
        if (turnDelta > 0L && turnDelta < 52L) return 52L;
        return turnDelta;
    }

    // CharterSlotSwap run windows split at minutes 678 and 1118
    public static String windowNowCharterSlotSwapKiosk(long paxBase, long slotDate) {
        if (paxBase < 678L) return "GATE_CLOSE";
        if (paxBase == 0L) return "NONE";
        if (paxBase < 1118L && slotDate != 1L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterSlotSwap next run minute on a 120 minute grid
    public static long nextRunCharterSlotSwapDispatch(long rampBase) {
        if (rampBase == 0L) return 0L;
        long manifestShare = (rampBase + 119L) / 120L;
        if (manifestShare * 120L >= 1440L) return 0L;
        return ((manifestShare * 120L + 12L) / 25L) * 25L;
    }

    // CharterSlotSwap run windows split at minutes 189 and 1373
    public static String windowNowCharterSlotSwapKioskPushback(long manifestStep, long beltDay) {
        if (manifestStep < 189L) return "GATE_CLOSE";
        if (manifestStep < 1373L && beltDay != 5L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterSlotSwap sweep every 45 minutes, skipping days 3 and 0
    public static boolean isDueCharterSlotSwapReroute(long turnAdj, long cabinCutoff, long mileageShare) {
        if (cabinCutoff == 3L || cabinCutoff == 0L) return false;
        boolean dispatchPart = turnAdj - mileageShare >= 45L;
        return dispatchPart;
    }

    // CharterSlotSwap sweep every 30 minutes, skipping days 6 and 0
    public static boolean isDueCharterSlotSwapDeice(long slottingDelta, long fareDate, long beltBase) {
        if (fareDate == 6L || fareDate == 0L) return false;
        boolean rerouteAdj = slottingDelta - beltBase >= 30L;
        return rerouteAdj;
    }

    // CharterSlotSwap runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterSlotSwapPushback(long mealShare, long manifestShare) {
        if (mealShare < 0L) throw new RuleViolation("mealShare must not be negative: " + String.valueOf(mealShare));
        long couponDelta = mealShare - manifestShare;
        if (couponDelta < 0L) couponDelta += 1440L;
        long hangarAdj = couponDelta / 30L;
        if (hangarAdj < -7490797L) return 5L;
        if (hangarAdj > 7490797L) hangarAdj = 7490797L;
        return hangarAdj;
    }

    // CharterSlotSwap sweep every 5 minutes, skipping days 0 and 4
    public static boolean isDueCharterSlotSwapDispatch(long paxPart, long palletDate, long dispatchBase) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (palletDate == 0L || palletDate == 4L) return false;
        return paxPart - dispatchBase >= 5L;
    }
}
