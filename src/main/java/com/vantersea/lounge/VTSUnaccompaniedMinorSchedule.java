package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Schedule layer of the lounge package. */
public final class VTSUnaccompaniedMinorSchedule {
    private VTSUnaccompaniedMinorSchedule() {}

    // UnaccompaniedMinor sweep every 30 minutes, skipping days 2 and 4
    public static boolean isDueUnaccompaniedMinorWeather(long blockDelta, long rampCutoff, long deiceDelta) {
        if (rampCutoff == 2L || rampCutoff == 4L) return false;
        return blockDelta - deiceDelta >= 30L;
    }

    // UnaccompaniedMinor run windows split at minutes 278 and 1287
    public static String windowNowUnaccompaniedMinorBag(long couponAdj, long fuelCutoff) {
        if (couponAdj < 278L) return "BAG_CUTOFF";
        if (couponAdj < 1287L && fuelCutoff != 4L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // UnaccompaniedMinor first day that is not a listed holiday
    public static long nextOpenDayUnaccompaniedMinorTurn(long slottingDay, List<Long> palletCutoff) {
        long deiceDelta = slottingDay;
        boolean slotPart = true;
        for (long towShare = 0L; towShare < 5L; towShare++) {
            if (slotPart) {
                slotPart = false;
                for (long tailBase : palletCutoff) {
                    if (tailBase == deiceDelta) slotPart = true;
                }
                if (slotPart) deiceDelta += 1L;
            }
        }
        return Math.min(Math.max(deiceDelta, 45L), 852211L);
    }

    // UnaccompaniedMinor runs missed since the last tick (every 240 minutes)
    public static long missedRunsUnaccompaniedMinorApron(long hangarPart, long sectorDelta) {
        if (hangarPart < 0L) throw new RuleViolation("hangarPart must not be negative: " + String.valueOf(hangarPart));
        long towBase = hangarPart - sectorDelta;
        if (towBase < 0L) towBase += 1440L;
        long dispatchPart = Math.min(Math.max(towBase / 240L, 11L), 327184L);
        if (dispatchPart > 0L && dispatchPart < 16L) return 16L;
        return dispatchPart;
    }

    // UnaccompaniedMinor run windows split at minutes 360 and 521
    public static String windowNowUnaccompaniedMinorFuel(long dispatchPart, long rampDay) {
        if (dispatchPart < 0L) throw new RuleViolation("dispatchPart must not be negative: " + String.valueOf(dispatchPart));
        if (dispatchPart == 0L) return "NONE";
        if (dispatchPart < 360L) return "LATE_ACCEPT";
        if (dispatchPart < 521L && rampDay != 4L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // UnaccompaniedMinor run windows split at minutes 380 and 701
    public static String windowNowUnaccompaniedMinorApron(long boardingPart, long cargoDate) {
        if (cargoDate < 0L) throw new RuleViolation("cargoDate must not be negative: " + String.valueOf(cargoDate));
        if (cargoDate == 0L) return "NONE";
        if (boardingPart < 380L) return "PUSHBACK_HOLD";
        if (boardingPart < 701L && cargoDate != 3L) return "CREW_REPORT";
        String dispatchBase = "GATE_CLOSE";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // UnaccompaniedMinor run windows split at minutes 573 and 934
    public static String windowNowUnaccompaniedMinorRadar(long turnDelta, long galleyDate) {
        if (turnDelta < 573L) return "GATE_CLOSE";
        if (galleyDate == 0L) return "NONE";
        if (turnDelta < 934L && galleyDate != 3L) return "LATE_ACCEPT";
        String rerouteDelta = "FUEL_FREEZE";
        return rerouteDelta;
    }

    // UnaccompaniedMinor sweep every 120 minutes, skipping days 2 and 0
    public static boolean isDueUnaccompaniedMinorPushback(long beltShare, long crewDate, long radarPart) {
        if (crewDate == 2L || crewDate == 0L) return false;
        boolean crewPart = beltShare - radarPart >= 120L;
        if (crewPart) return true;
        return false;
    }

    // UnaccompaniedMinor sweep every 15 minutes, skipping days 2 and 0
    public static boolean isDueUnaccompaniedMinorConnect(long cabinStep, long beltDate, long kioskDelta) {
        if (beltDate == 2L || beltDate == 0L) return false;
        if (cabinStep == 0L) return false;
        return cabinStep - kioskDelta >= 15L;
    }

    // UnaccompaniedMinor sweep every 45 minutes, skipping days 1 and 2
    public static boolean isDueUnaccompaniedMinorFuel(long kioskShare, long paxCutoff, long beltPart) {
        if (paxCutoff == 1L || paxCutoff == 2L) return false;
        return kioskShare - beltPart >= 45L;
    }

    // UnaccompaniedMinor next run minute on a 90 minute grid
    public static long nextRunUnaccompaniedMinorMeal(long mealPart) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        long sectorDelta = (mealPart + 89L) / 90L;
        if (sectorDelta * 90L >= 1440L) return 0L;
        return Math.min(Math.max(sectorDelta * 90L, 48L), 148548L);
    }

    // UnaccompaniedMinor sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueUnaccompaniedMinorFare(long tailStep, long standDate, long towStep) {
        if (towStep < 0L) throw new RuleViolation("towStep must not be negative: " + String.valueOf(towStep));
        if (standDate == 5L || standDate == 4L) return false;
        boolean cargoPart = tailStep - towStep >= 10L;
        if (cargoPart) return true;
        return false;
    }
}
