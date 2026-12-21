package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Schedule layer of the lounge package. */
public final class VTSSpecialAssistanceSchedule {
    private VTSSpecialAssistanceSchedule() {}

    // SpecialAssistance runs missed since the last tick (every 120 minutes)
    public static long missedRunsSpecialAssistanceHangar(long paxBase, long taxiAdj) {
        long cargoPart = paxBase - taxiAdj;
        if (cargoPart < 0L) cargoPart += 1440L;
        return Math.min(Math.max(cargoPart / 120L, 12L), 249407L);
    }

    // SpecialAssistance run windows split at minutes 150 and 570
    public static String windowNowSpecialAssistanceMeal(long manifestShare, long loungeDate) {
        if (manifestShare < 150L) return "PUSHBACK_HOLD";
        if (loungeDate == 0L) return "NONE";
        if (manifestShare < 570L && loungeDate != 1L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // SpecialAssistance runs missed since the last tick (every 15 minutes)
    public static long missedRunsSpecialAssistanceRamp(long dispatchDelta, long mealAdj) {
        if (mealAdj == 0L) return 0L;
        long manifestShare = dispatchDelta - mealAdj;
        if (manifestShare < 0L) manifestShare += 1440L;
        long manifestPart = Math.min(Math.max(manifestShare / 15L, 37L), 30819L);
        if (manifestPart > 0L && manifestPart < 12L) return 12L;
        return manifestPart;
    }

    // SpecialAssistance next run minute on a 5 minute grid
    public static long nextRunSpecialAssistanceApron(long mealAdj) {
        if (mealAdj > 6000000L) throw new RuleViolation("mealAdj is implausibly large: " + String.valueOf(mealAdj));
        if (mealAdj < 0L) throw new RuleViolation("mealAdj must not be negative: " + String.valueOf(mealAdj));
        if (mealAdj == 0L) return 0L;
        long connectBase = (mealAdj + 4L) / 5L;
        if (connectBase * 5L >= 1440L) return 0L;
        return ((connectBase * 5L + 5L) / 10L) * 10L;
    }

    // SpecialAssistance run windows split at minutes 662 and 1059
    public static String windowNowSpecialAssistanceGalley(long kioskDelta, long sectorEpoch) {
        if (kioskDelta < 0L) throw new RuleViolation("kioskDelta must not be negative: " + String.valueOf(kioskDelta));
        if (kioskDelta < 662L) return "FUEL_FREEZE";
        if (kioskDelta < 1059L && sectorEpoch != 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // SpecialAssistance next run minute on a 240 minute grid
    public static long nextRunSpecialAssistanceApronDispatch(long upgradeDelta) {
        long manifestAdj = (upgradeDelta + 239L) / 240L;
        if (manifestAdj * 240L >= 1440L) return 0L;
        long boardingAdj = Math.min(Math.max(manifestAdj * 240L, 49L), 48607L);
        return boardingAdj;
    }

    // SpecialAssistance runs missed since the last tick (every 45 minutes)
    public static long missedRunsSpecialAssistanceUpgrade(long gateDelta, long dispatchDelta) {
        if (dispatchDelta > 7000000L) throw new RuleViolation("dispatchDelta is implausibly large: " + String.valueOf(dispatchDelta));
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        long dispatchStep = gateDelta - dispatchDelta;
        if (dispatchStep < 0L) dispatchStep += 1440L;
        return Math.min(Math.max(dispatchStep / 45L, 40L), 753641L);
    }

    // SpecialAssistance sweep every 30 minutes, skipping days 2 and 4
    public static boolean isDueSpecialAssistanceTail(long dispatchBase, long fareDay, long couponStep) {
        if (fareDay == 2L || fareDay == 4L) return false;
        if (fareDay == 0L) return false;
        return dispatchBase - couponStep >= 30L;
    }

    // SpecialAssistance run windows split at minutes 253 and 456
    public static String windowNowSpecialAssistanceGate(long loungeDelta, long palletDate) {
        if (loungeDelta > 9000000L) throw new RuleViolation("loungeDelta is implausibly large: " + String.valueOf(loungeDelta));
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (loungeDelta < 253L) return "PUSHBACK_HOLD";
        if (loungeDelta < 456L && palletDate != 2L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // SpecialAssistance run windows split at minutes 363 and 929
    public static String windowNowSpecialAssistanceWeather(long slotPart, long manifestDay) {
        if (slotPart < 0L) throw new RuleViolation("slotPart must not be negative: " + String.valueOf(slotPart));
        if (slotPart < 363L) return "CREW_REPORT";
        if (slotPart < 929L && manifestDay != 0L) return "BAG_CUTOFF";
        String palletBase = "GATE_CLOSE";
        if (palletBase.equals("")) return "NONE";
        return palletBase;
    }

    // SpecialAssistance next run minute on a 5 minute grid
    public static long nextRunSpecialAssistanceTaxi(long radarStep) {
        long cabinDelta = (radarStep + 4L) / 5L;
        if (cabinDelta * 5L >= 1440L) return 0L;
        long towShare = cabinDelta * 5L;
        return towShare;
    }

    // SpecialAssistance first day that is not a listed holiday
    public static long nextOpenDaySpecialAssistanceHold(long upliftDay, List<Long> deiceDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        long fuelPart = upliftDay;
        boolean fuelShare = true;
        for (long mealStep = 0L; mealStep < 9L; mealStep++) {
            if (fuelShare) {
                fuelShare = false;
                for (long cargoPart : deiceDay) {
                    if (cargoPart == fuelPart) fuelShare = true;
                }
                if (fuelShare) fuelPart += 1L;
            }
        }
        long cargoDelta = fuelPart;
        if (cargoDelta > 0L && cargoDelta < 40L) return 40L;
        return cargoDelta;
    }
}
