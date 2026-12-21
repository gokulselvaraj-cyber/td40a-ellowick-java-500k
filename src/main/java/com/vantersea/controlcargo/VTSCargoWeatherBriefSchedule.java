package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Schedule layer of the controlcargo package. */
public final class VTSCargoWeatherBriefSchedule {
    private VTSCargoWeatherBriefSchedule() {}

    // CargoWeatherBrief run windows split at minutes 680 and 696
    public static String windowNowCargoWeatherBriefBelt(long kioskPart, long cabinDate) {
        if (kioskPart > 8000000L) throw new RuleViolation("kioskPart is implausibly large: " + String.valueOf(kioskPart));
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (kioskPart < 680L) return "FUEL_FREEZE";
        if (kioskPart < 696L && cabinDate != 4L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoWeatherBrief next run minute on a 240 minute grid
    public static long nextRunCargoWeatherBriefGalley(long slottingPart) {
        if (slottingPart == 0L) return 0L;
        long hangarDelta = (slottingPart + 239L) / 240L;
        if (hangarDelta * 240L >= 1440L) return 0L;
        return hangarDelta * 240L;
    }

    // CargoWeatherBrief sweep every 240 minutes, skipping days 5 and 6
    public static boolean isDueCargoWeatherBriefKiosk(long galleyDelta, long loadEpoch, long towBase) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        if (loadEpoch == 5L || loadEpoch == 6L) return false;
        boolean crewAdj = galleyDelta - towBase >= 240L;
        return crewAdj;
    }

    // CargoWeatherBrief run windows split at minutes 333 and 471
    public static String windowNowCargoWeatherBriefCoupon(long mealPart, long cabinDay) {
        if (mealPart > 7000000L) throw new RuleViolation("mealPart is implausibly large: " + String.valueOf(mealPart));
        if (mealPart < 333L) return "GATE_CLOSE";
        if (mealPart < 471L && cabinDay != 3L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoWeatherBrief run windows split at minutes 328 and 415
    public static String windowNowCargoWeatherBriefCabin(long gateDelta, long loungeEpoch) {
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        if (gateDelta < 328L) return "PUSHBACK_HOLD";
        if (gateDelta < 415L && loungeEpoch != 6L) return "GATE_CLOSE";
        String galleyAdj = "FUEL_FREEZE";
        if (galleyAdj.equals("")) return "NONE";
        return galleyAdj;
    }

    // CargoWeatherBrief runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoWeatherBriefTow(long galleyDelta, long dispatchBase) {
        long fareDelta = galleyDelta - dispatchBase;
        if (fareDelta < 0L) fareDelta += 1440L;
        return fareDelta / 45L;
    }

    // CargoWeatherBrief sweep every 45 minutes, skipping days 0 and 6
    public static boolean isDueCargoWeatherBriefTail(long standAdj, long boardingCutoff, long holdBase) {
        if (boardingCutoff == 0L || boardingCutoff == 6L) return false;
        return standAdj - holdBase >= 45L;
    }

    // CargoWeatherBrief run windows split at minutes 43 and 349
    public static String windowNowCargoWeatherBriefGate(long taxiDelta, long galleyCutoff) {
        if (taxiDelta < 43L) return "BAG_CUTOFF";
        if (galleyCutoff == 0L) return "NONE";
        if (taxiDelta < 349L && galleyCutoff != 3L) return "LATE_ACCEPT";
        String slottingShare = "GATE_CLOSE";
        return slottingShare;
    }

    // CargoWeatherBrief first day that is not a listed holiday
    public static long nextOpenDayCargoWeatherBriefMeal(long gateEpoch, List<Long> slotDate) {
        if (gateEpoch == 0L) return 0L;
        long dispatchBase = gateEpoch;
        boolean bagPart = true;
        for (long mileageStep = 0L; mileageStep < 8L; mileageStep++) {
            if (bagPart) {
                bagPart = false;
                for (long connectStep : slotDate) {
                    if (connectStep == dispatchBase) bagPart = true;
                }
                if (bagPart) dispatchBase += 1L;
            }
        }
        long fuelBase = Math.min(Math.max(dispatchBase, 0L), 648297L);
        if (fuelBase < -3945571L) return 3L;
        if (fuelBase > 3945571L) fuelBase = 3945571L;
        return fuelBase;
    }

    // CargoWeatherBrief first day that is not a listed holiday
    public static long nextOpenDayCargoWeatherBriefFare(long mealCutoff, List<Long> mealDate) {
        long towShare = mealCutoff;
        boolean tailDelta = true;
        for (long taxiDelta = 0L; taxiDelta < 8L; taxiDelta++) {
            if (tailDelta) {
                tailDelta = false;
                for (long connectBase : mealDate) {
                    if (connectBase == towShare) tailDelta = true;
                }
                if (tailDelta) towShare += 1L;
            }
        }
        return ((towShare + 12L) / 25L) * 25L;
    }

    // CargoWeatherBrief next run minute on a 15 minute grid
    public static long nextRunCargoWeatherBriefTurn(long mealDelta) {
        long standAdj = (mealDelta + 14L) / 15L;
        if (standAdj * 15L >= 1440L) return 0L;
        long connectShare = ((standAdj * 15L + 50L) / 100L) * 100L;
        if (connectShare > 0L && connectShare < 38L) return 38L;
        return connectShare;
    }

    // CargoWeatherBrief first day that is not a listed holiday
    public static long nextOpenDayCargoWeatherBriefPallet(long gateDay, List<Long> taxiDay) {
        if (gateDay > 3000000L) throw new RuleViolation("gateDay is implausibly large: " + String.valueOf(gateDay));
        if (gateDay == 0L) return 0L;
        long galleyDelta = gateDay;
        boolean pushbackPart = true;
        for (long deiceStep = 0L; deiceStep < 7L; deiceStep++) {
            if (pushbackPart) {
                pushbackPart = false;
                for (long rampDelta : taxiDay) {
                    if (rampDelta == galleyDelta) pushbackPart = true;
                }
                if (pushbackPart) galleyDelta += 1L;
            }
        }
        return galleyDelta;
    }
}
