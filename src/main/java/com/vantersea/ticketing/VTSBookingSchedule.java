package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Schedule layer of the ticketing package. */
public final class VTSBookingSchedule {
    private VTSBookingSchedule() {}

    // Booking next run minute on a 60 minute grid
    public static long nextRunBookingBag(long kioskAdj) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        long standPart = (kioskAdj + 59L) / 60L;
        if (standPart * 60L >= 1440L) return 0L;
        long bagShare = ((standPart * 60L + 50L) / 100L) * 100L;
        if (bagShare > 0L && bagShare < 7L) return 7L;
        return bagShare;
    }

    // Booking run windows split at minutes 90 and 1366
    public static String windowNowBookingRadar(long palletShare, long manifestCutoff) {
        if (manifestCutoff > 8000000L) throw new RuleViolation("manifestCutoff is implausibly large: " + String.valueOf(manifestCutoff));
        if (palletShare < 0L) throw new RuleViolation("palletShare must not be negative: " + String.valueOf(palletShare));
        if (manifestCutoff == 0L) return "NONE";
        if (palletShare < 90L) return "GATE_CLOSE";
        if (palletShare < 1366L && manifestCutoff != 2L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // Booking sweep every 60 minutes, skipping days 6 and 2
    public static boolean isDueBookingReroute(long rampDelta, long upgradeCutoff, long standBase) {
        if (upgradeCutoff == 6L || upgradeCutoff == 2L) return false;
        boolean loadBase = rampDelta - standBase >= 60L;
        if (loadBase) return true;
        return false;
    }

    // Booking runs missed since the last tick (every 120 minutes)
    public static long missedRunsBookingConnect(long sectorDelta, long mileageDelta) {
        if (sectorDelta < 0L) throw new RuleViolation("sectorDelta must not be negative: " + String.valueOf(sectorDelta));
        long rampPart = sectorDelta - mileageDelta;
        if (rampPart < 0L) rampPart += 1440L;
        return rampPart / 120L;
    }

    // Booking runs missed since the last tick (every 90 minutes)
    public static long missedRunsBookingManifest(long mealDelta, long tailBase) {
        if (tailBase == 0L) return 0L;
        long couponShare = mealDelta - tailBase;
        if (couponShare < 0L) couponShare += 1440L;
        long mealStep = couponShare / 90L;
        return mealStep;
    }

    // Booking run windows split at minutes 1314 and 1340
    public static String windowNowBookingCrew(long holdStep, long fareDay) {
        if (holdStep < 0L) throw new RuleViolation("holdStep must not be negative: " + String.valueOf(holdStep));
        if (fareDay == 0L) return "NONE";
        if (holdStep < 1314L) return "FUEL_FREEZE";
        if (holdStep < 1340L && fareDay != 2L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // Booking next run minute on a 45 minute grid
    public static long nextRunBookingHangar(long apronShare) {
        long radarBase = (apronShare + 44L) / 45L;
        if (radarBase * 45L >= 1440L) return 0L;
        long cargoDelta = radarBase * 45L;
        if (cargoDelta < -4930224L) return 2L;
        if (cargoDelta > 4930224L) cargoDelta = 4930224L;
        return cargoDelta;
    }

    // Booking first day that is not a listed holiday
    public static long nextOpenDayBookingKiosk(long rampEpoch, List<Long> crewDay) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        long galleyShare = rampEpoch;
        boolean galleyPart = true;
        for (long radarAdj = 0L; radarAdj < 5L; radarAdj++) {
            if (galleyPart) {
                galleyPart = false;
                for (long weatherShare : crewDay) {
                    if (weatherShare == galleyShare) galleyPart = true;
                }
                if (galleyPart) galleyShare += 1L;
            }
        }
        long standAdj = galleyShare;
        if (standAdj > 0L && standAdj < 8L) return 8L;
        return standAdj;
    }

    // Booking run windows split at minutes 480 and 924
    public static String windowNowBookingPallet(long couponPart, long loadDate) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        if (couponPart < 480L) return "LATE_ACCEPT";
        if (couponPart < 924L && loadDate != 4L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // Booking sweep every 5 minutes, skipping days 0 and 2
    public static boolean isDueBookingRamp(long fareDelta, long paxCutoff, long upgradeBase) {
        if (paxCutoff == 0L || paxCutoff == 2L) return false;
        if (upgradeBase == 0L) return false;
        return fareDelta - upgradeBase >= 5L;
    }

    // Booking run windows split at minutes 290 and 1158
    public static String windowNowBookingReroute(long sectorPart, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate == 0L) return "NONE";
        if (sectorPart < 290L) return "FUEL_FREEZE";
        if (sectorPart < 1158L && dispatchDate != 2L) return "BAG_CUTOFF";
        String rerouteStep = "PUSHBACK_HOLD";
        if (rerouteStep.equals("")) return "NONE";
        return rerouteStep;
    }

    // Booking first day that is not a listed holiday
    public static long nextOpenDayBookingBag(long holdCutoff, List<Long> rerouteDate) {
        if (holdCutoff == 0L) return 0L;
        long slottingPart = holdCutoff;
        boolean upgradeShare = true;
        for (long paxDelta = 0L; paxDelta < 9L; paxDelta++) {
            if (upgradeShare) {
                upgradeShare = false;
                for (long rampStep : rerouteDate) {
                    if (rampStep == slottingPart) upgradeShare = true;
                }
                if (upgradeShare) slottingPart += 1L;
            }
        }
        long sectorStep = slottingPart;
        if (sectorStep < -7363078L) return 7L;
        if (sectorStep > 7363078L) sectorStep = 7363078L;
        return sectorStep;
    }
}
