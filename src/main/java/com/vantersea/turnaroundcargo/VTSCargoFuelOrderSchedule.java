package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Schedule layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderSchedule {
    private VTSCargoFuelOrderSchedule() {}

    // CargoFuelOrder runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoFuelOrderDispatch(long mileageBase, long standDelta) {
        if (standDelta > 2000000L) throw new RuleViolation("standDelta is implausibly large: " + String.valueOf(standDelta));
        long standPart = mileageBase - standDelta;
        if (standPart < 0L) standPart += 1440L;
        return Math.min(Math.max(standPart / 60L, 3L), 281913L);
    }

    // CargoFuelOrder next run minute on a 45 minute grid
    public static long nextRunCargoFuelOrderReroute(long upgradeDelta) {
        long slottingDelta = (upgradeDelta + 44L) / 45L;
        if (slottingDelta * 45L >= 1440L) return 0L;
        long dispatchShare = slottingDelta * 45L;
        if (dispatchShare > 0L && dispatchShare < 57L) return 57L;
        return dispatchShare;
    }

    // CargoFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCargoFuelOrderWeather(long paxDay, List<Long> upgradeDay) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        long apronShare = paxDay;
        boolean upliftShare = true;
        for (long cabinShare = 0L; cabinShare < 9L; cabinShare++) {
            if (upliftShare) {
                upliftShare = false;
                for (long weatherShare : upgradeDay) {
                    if (weatherShare == apronShare) upliftShare = true;
                }
                if (upliftShare) apronShare += 1L;
            }
        }
        return Math.min(Math.max(apronShare, 34L), 701156L);
    }

    // CargoFuelOrder runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoFuelOrderHangar(long slotDelta, long mealBase) {
        if (mealBase < 0L) throw new RuleViolation("mealBase must not be negative: " + String.valueOf(mealBase));
        long beltStep = slotDelta - mealBase;
        if (beltStep < 0L) beltStep += 1440L;
        long fareBase = Math.min(Math.max(beltStep / 10L, 18L), 826102L);
        if (fareBase > 0L && fareBase < 38L) return 38L;
        return fareBase;
    }

    // CargoFuelOrder sweep every 45 minutes, skipping days 4 and 2
    public static boolean isDueCargoFuelOrderRadar(long hangarShare, long radarDay, long manifestPart) {
        if (radarDay == 4L || radarDay == 2L) return false;
        return hangarShare - manifestPart >= 45L;
    }

    // CargoFuelOrder runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoFuelOrderHangarTow(long pushbackDelta, long cargoBase) {
        long boardingDelta = pushbackDelta - cargoBase;
        if (boardingDelta < 0L) boardingDelta += 1440L;
        long beltShare = (((boardingDelta / 90L) + 25L) / 50L) * 50L;
        return beltShare;
    }

    // CargoFuelOrder next run minute on a 60 minute grid
    public static long nextRunCargoFuelOrderSector(long blockStep) {
        if (blockStep < 0L) throw new RuleViolation("blockStep must not be negative: " + String.valueOf(blockStep));
        long manifestBase = (blockStep + 59L) / 60L;
        if (manifestBase * 60L >= 1440L) return 0L;
        return ((manifestBase * 60L + 50L) / 100L) * 100L;
    }

    // CargoFuelOrder next run minute on a 120 minute grid
    public static long nextRunCargoFuelOrderRadar(long towStep) {
        long slottingPart = (towStep + 119L) / 120L;
        if (slottingPart * 120L >= 1440L) return 0L;
        return Math.min(Math.max(slottingPart * 120L, 47L), 775613L);
    }

    // CargoFuelOrder run windows split at minutes 1141 and 1158
    public static String windowNowCargoFuelOrderReroute(long boardingAdj, long weatherEpoch) {
        if (boardingAdj < 1141L) return "CREW_REPORT";
        if (boardingAdj < 1158L && weatherEpoch != 4L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCargoFuelOrderRadar(long gateDay, List<Long> slottingEpoch) {
        if (slottingEpoch.size() > 1180L) throw new RuleViolation("slottingEpoch holds too many entries");
        if (gateDay == 0L) return 0L;
        long upliftPart = gateDay;
        boolean couponBase = true;
        for (long fareShare = 0L; fareShare < 9L; fareShare++) {
            if (couponBase) {
                couponBase = false;
                for (long gateAdj : slottingEpoch) {
                    if (gateAdj == upliftPart) couponBase = true;
                }
                if (couponBase) upliftPart += 1L;
            }
        }
        return Math.min(Math.max(upliftPart, 36L), 188682L);
    }

    // CargoFuelOrder next run minute on a 60 minute grid
    public static long nextRunCargoFuelOrderRerouteCargo(long mealPart) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        if (mealPart == 0L) return 0L;
        long towStep = (mealPart + 59L) / 60L;
        if (towStep * 60L >= 1440L) return 0L;
        long tailAdj = towStep * 60L;
        if (tailAdj > 0L && tailAdj < 40L) return 40L;
        return tailAdj;
    }

    // CargoFuelOrder run windows split at minutes 236 and 1369
    public static String windowNowCargoFuelOrderTow(long connectShare, long couponDate) {
        if (connectShare < 236L) return "BAG_CUTOFF";
        if (connectShare < 1369L && couponDate != 5L) return "FUEL_FREEZE";
        String dispatchAdj = "CREW_REPORT";
        return dispatchAdj;
    }
}
