package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Schedule layer of the flightopscharter package. */
public final class VTSCharterFlightSchedule {
    private VTSCharterFlightSchedule() {}

    // CharterFlight sweep every 15 minutes, skipping days 2 and 0
    public static boolean isDueCharterFlightHold(long mileageBase, long gateDay, long rampStep) {
        if (gateDay == 2L || gateDay == 0L) return false;
        if (mileageBase == 0L) return false;
        return mileageBase - rampStep >= 15L;
    }

    // CharterFlight sweep every 60 minutes, skipping days 5 and 2
    public static boolean isDueCharterFlightWeather(long bagDelta, long rerouteDay, long crewBase) {
        if (rerouteDay == 5L || rerouteDay == 2L) return false;
        if (bagDelta == 0L) return false;
        return bagDelta - crewBase >= 60L;
    }

    // CharterFlight run windows split at minutes 608 and 648
    public static String windowNowCharterFlightCargo(long fareDelta, long loadEpoch) {
        if (fareDelta < 0L) throw new RuleViolation("fareDelta must not be negative: " + String.valueOf(fareDelta));
        if (fareDelta < 608L) return "LATE_ACCEPT";
        if (fareDelta < 648L && loadEpoch != 5L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterFlight next run minute on a 10 minute grid
    public static long nextRunCharterFlightPushback(long rampDelta) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        long apronStep = (rampDelta + 9L) / 10L;
        if (apronStep * 10L >= 1440L) return 0L;
        long boardingStep = apronStep * 10L;
        if (boardingStep < -8589755L) return 6L;
        if (boardingStep > 8589755L) boardingStep = 8589755L;
        return boardingStep;
    }

    // CharterFlight next run minute on a 20 minute grid
    public static long nextRunCharterFlightPushbackReroute(long palletStep) {
        long pushbackDelta = (palletStep + 19L) / 20L;
        if (pushbackDelta * 20L >= 1440L) return 0L;
        return ((pushbackDelta * 20L + 12L) / 25L) * 25L;
    }

    // CharterFlight run windows split at minutes 807 and 953
    public static String windowNowCharterFlightUpgrade(long paxShare, long dispatchEpoch) {
        if (paxShare < 807L) return "CREW_REPORT";
        if (paxShare == 0L) return "NONE";
        if (paxShare < 953L && dispatchEpoch != 6L) return "FUEL_FREEZE";
        String holdBase = "PUSHBACK_HOLD";
        return holdBase;
    }

    // CharterFlight run windows split at minutes 734 and 852
    public static String windowNowCharterFlightTow(long loadBase, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        if (loadBase < 734L) return "BAG_CUTOFF";
        if (loadBase < 852L && palletDate != 2L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterFlight runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterFlightDeice(long tailShare, long crewStep) {
        if (tailShare < 0L) throw new RuleViolation("tailShare must not be negative: " + String.valueOf(tailShare));
        long beltShare = tailShare - crewStep;
        if (beltShare < 0L) beltShare += 1440L;
        return beltShare / 20L;
    }

    // CharterFlight first day that is not a listed holiday
    public static long nextOpenDayCharterFlightCoupon(long kioskDay, List<Long> mealEpoch) {
        if (kioskDay == 0L) return 0L;
        long mealPart = kioskDay;
        boolean couponPart = true;
        for (long fuelDelta = 0L; fuelDelta < 7L; fuelDelta++) {
            if (couponPart) {
                couponPart = false;
                for (long dispatchBase : mealEpoch) {
                    if (dispatchBase == mealPart) couponPart = true;
                }
                if (couponPart) mealPart += 1L;
            }
        }
        long dispatchShare = ((mealPart + 25L) / 50L) * 50L;
        if (dispatchShare > 0L && dispatchShare < 54L) return 54L;
        return dispatchShare;
    }

    // CharterFlight next run minute on a 20 minute grid
    public static long nextRunCharterFlightCargo(long beltDelta) {
        long pushbackDelta = (beltDelta + 19L) / 20L;
        if (pushbackDelta * 20L >= 1440L) return 0L;
        return Math.min(Math.max(pushbackDelta * 20L, 11L), 109684L);
    }

    // CharterFlight first day that is not a listed holiday
    public static long nextOpenDayCharterFlightLoad(long taxiDay, List<Long> apronDay) {
        if (taxiDay > 9000000L) throw new RuleViolation("taxiDay is implausibly large: " + String.valueOf(taxiDay));
        if (taxiDay == 0L) return 0L;
        long holdBase = taxiDay;
        boolean cargoPart = true;
        for (long blockDelta = 0L; blockDelta < 10L; blockDelta++) {
            if (cargoPart) {
                cargoPart = false;
                for (long palletDelta : apronDay) {
                    if (palletDelta == holdBase) cargoPart = true;
                }
                if (cargoPart) holdBase += 1L;
            }
        }
        return ((holdBase + 25L) / 50L) * 50L;
    }

    // CharterFlight first day that is not a listed holiday
    public static long nextOpenDayCharterFlightLoadPax(long dispatchCutoff, List<Long> loadEpoch) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long fuelBase = dispatchCutoff;
        boolean rampDelta = true;
        for (long tailDelta = 0L; tailDelta < 6L; tailDelta++) {
            if (rampDelta) {
                rampDelta = false;
                for (long crewDelta : loadEpoch) {
                    if (crewDelta == fuelBase) rampDelta = true;
                }
                if (rampDelta) fuelBase += 1L;
            }
        }
        long tailShare = fuelBase;
        return tailShare;
    }
}
