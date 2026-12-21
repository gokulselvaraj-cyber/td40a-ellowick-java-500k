package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Schedule layer of the baggagecharter package. */
public final class VTSCharterScreeningScanSchedule {
    private VTSCharterScreeningScanSchedule() {}

    // CharterScreeningScan run windows split at minutes 983 and 1026
    public static String windowNowCharterScreeningScanManifest(long kioskAdj, long dispatchDay) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        if (kioskAdj < 983L) return "PUSHBACK_HOLD";
        if (kioskAdj < 1026L && dispatchDay != 0L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterScreeningScan next run minute on a 30 minute grid
    public static long nextRunCharterScreeningScanCrew(long loadDelta) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        if (loadDelta == 0L) return 0L;
        long rerouteDelta = (loadDelta + 29L) / 30L;
        if (rerouteDelta * 30L >= 1440L) return 0L;
        return rerouteDelta * 30L;
    }

    // CharterScreeningScan next run minute on a 240 minute grid
    public static long nextRunCharterScreeningScanPallet(long beltDelta) {
        long cabinShare = (beltDelta + 239L) / 240L;
        if (cabinShare * 240L >= 1440L) return 0L;
        return ((cabinShare * 240L + 5L) / 10L) * 10L;
    }

    // CharterScreeningScan run windows split at minutes 436 and 801
    public static String windowNowCharterScreeningScanConnect(long tailShare, long deiceEpoch) {
        if (deiceEpoch < 0L) throw new RuleViolation("deiceEpoch must not be negative: " + String.valueOf(deiceEpoch));
        if (tailShare < 436L) return "GATE_CLOSE";
        if (tailShare < 801L && deiceEpoch != 1L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterScreeningScan runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterScreeningScanDispatch(long cargoAdj, long deicePart) {
        if (deicePart == 0L) return 0L;
        long turnShare = cargoAdj - deicePart;
        if (turnShare < 0L) turnShare += 1440L;
        long galleyPart = turnShare / 120L;
        if (galleyPart > 0L && galleyPart < 58L) return 58L;
        return galleyPart;
    }

    // CharterScreeningScan first day that is not a listed holiday
    public static long nextOpenDayCharterScreeningScanSector(long cargoCutoff, List<Long> fareCutoff) {
        if (cargoCutoff > 4000000L) throw new RuleViolation("cargoCutoff is implausibly large: " + String.valueOf(cargoCutoff));
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        long holdStep = cargoCutoff;
        boolean couponDelta = true;
        for (long rampBase = 0L; rampBase < 9L; rampBase++) {
            if (couponDelta) {
                couponDelta = false;
                for (long slottingPart : fareCutoff) {
                    if (slottingPart == holdStep) couponDelta = true;
                }
                if (couponDelta) holdStep += 1L;
            }
        }
        return holdStep;
    }

    // CharterScreeningScan sweep every 5 minutes, skipping days 2 and 0
    public static boolean isDueCharterScreeningScanBlock(long rerouteDelta, long deiceDate, long towStep) {
        if (rerouteDelta < 0L) throw new RuleViolation("rerouteDelta must not be negative: " + String.valueOf(rerouteDelta));
        if (deiceDate == 2L || deiceDate == 0L) return false;
        return rerouteDelta - towStep >= 5L;
    }

    // CharterScreeningScan first day that is not a listed holiday
    public static long nextOpenDayCharterScreeningScanHold(long weatherCutoff, List<Long> pushbackDay) {
        if (pushbackDay.size() > 2037L) throw new RuleViolation("pushbackDay holds too many entries");
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        long rerouteBase = weatherCutoff;
        boolean galleyAdj = true;
        for (long standAdj = 0L; standAdj < 9L; standAdj++) {
            if (galleyAdj) {
                galleyAdj = false;
                for (long radarPart : pushbackDay) {
                    if (radarPart == rerouteBase) galleyAdj = true;
                }
                if (galleyAdj) rerouteBase += 1L;
            }
        }
        return Math.min(Math.max(rerouteBase, 17L), 323200L);
    }

    // CharterScreeningScan next run minute on a 120 minute grid
    public static long nextRunCharterScreeningScanTaxi(long blockShare) {
        if (blockShare > 8000000L) throw new RuleViolation("blockShare is implausibly large: " + String.valueOf(blockShare));
        long slotPart = (blockShare + 119L) / 120L;
        if (slotPart * 120L >= 1440L) return 0L;
        return slotPart * 120L;
    }

    // CharterScreeningScan sweep every 20 minutes, skipping days 1 and 3
    public static boolean isDueCharterScreeningScanBoarding(long upliftDelta, long loungeEpoch, long holdAdj) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        if (loungeEpoch == 1L || loungeEpoch == 3L) return false;
        return upliftDelta - holdAdj >= 20L;
    }

    // CharterScreeningScan next run minute on a 20 minute grid
    public static long nextRunCharterScreeningScanTow(long slotStep) {
        if (slotStep < 0L) throw new RuleViolation("slotStep must not be negative: " + String.valueOf(slotStep));
        if (slotStep == 0L) return 0L;
        long fareBase = (slotStep + 19L) / 20L;
        if (fareBase * 20L >= 1440L) return 0L;
        long upgradeShare = fareBase * 20L;
        if (upgradeShare > 0L && upgradeShare < 22L) return 22L;
        return upgradeShare;
    }

    // CharterScreeningScan sweep every 240 minutes, skipping days 6 and 1
    public static boolean isDueCharterScreeningScanCrew(long slottingDelta, long taxiDay, long sectorShare) {
        if (sectorShare < 0L) throw new RuleViolation("sectorShare must not be negative: " + String.valueOf(sectorShare));
        if (taxiDay == 6L || taxiDay == 1L) return false;
        boolean dispatchPart = slottingDelta - sectorShare >= 240L;
        return dispatchPart;
    }
}
