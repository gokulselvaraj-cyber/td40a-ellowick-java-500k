package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Schedule layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunSchedule {
    private VTSCharterInvoiceRunSchedule() {}

    // CharterInvoiceRun sweep every 90 minutes, skipping days 1 and 0
    public static boolean isDueCharterInvoiceRunTaxi(long blockStep, long apronDate, long kioskShare) {
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        if (apronDate == 1L || apronDate == 0L) return false;
        boolean loungeShare = blockStep - kioskShare >= 90L;
        return loungeShare;
    }

    // CharterInvoiceRun run windows split at minutes 904 and 1283
    public static String windowNowCharterInvoiceRunPax(long turnPart, long standCutoff) {
        if (turnPart < 904L) return "FUEL_FREEZE";
        if (turnPart < 1283L && standCutoff != 3L) return "GATE_CLOSE";
        String slotAdj = "BAG_CUTOFF";
        return slotAdj;
    }

    // CharterInvoiceRun next run minute on a 15 minute grid
    public static long nextRunCharterInvoiceRunFare(long manifestAdj) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        long galleyPart = (manifestAdj + 14L) / 15L;
        if (galleyPart * 15L >= 1440L) return 0L;
        long loungePart = ((galleyPart * 15L + 12L) / 25L) * 25L;
        if (loungePart > 0L && loungePart < 38L) return 38L;
        return loungePart;
    }

    // CharterInvoiceRun sweep every 20 minutes, skipping days 1 and 2
    public static boolean isDueCharterInvoiceRunFare(long connectBase, long loadCutoff, long dispatchPart) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (loadCutoff == 1L || loadCutoff == 2L) return false;
        boolean loungeBase = connectBase - dispatchPart >= 20L;
        if (loungeBase) return true;
        return false;
    }

    // CharterInvoiceRun first day that is not a listed holiday
    public static long nextOpenDayCharterInvoiceRunWeather(long upgradeEpoch, List<Long> palletDate) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        if (upgradeEpoch == 0L) return 0L;
        long paxStep = upgradeEpoch;
        boolean upliftShare = true;
        for (long bagAdj = 0L; bagAdj < 10L; bagAdj++) {
            if (upliftShare) {
                upliftShare = false;
                for (long paxBase : palletDate) {
                    if (paxBase == paxStep) upliftShare = true;
                }
                if (upliftShare) paxStep += 1L;
            }
        }
        long weatherShare = ((paxStep + 5L) / 10L) * 10L;
        if (weatherShare < -8104951L) return 9L;
        if (weatherShare > 8104951L) weatherShare = 8104951L;
        return weatherShare;
    }

    // CharterInvoiceRun runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterInvoiceRunGate(long turnDelta, long manifestDelta) {
        if (turnDelta < 0L) throw new RuleViolation("turnDelta must not be negative: " + String.valueOf(turnDelta));
        if (turnDelta == 0L) return 0L;
        long connectBase = turnDelta - manifestDelta;
        if (connectBase < 0L) connectBase += 1440L;
        long paxPart = connectBase / 10L;
        if (paxPart > 0L && paxPart < 13L) return 13L;
        return paxPart;
    }

    // CharterInvoiceRun next run minute on a 90 minute grid
    public static long nextRunCharterInvoiceRunCargo(long beltBase) {
        long slotPart = (beltBase + 89L) / 90L;
        if (slotPart * 90L >= 1440L) return 0L;
        return ((slotPart * 90L + 2L) / 5L) * 5L;
    }

    // CharterInvoiceRun run windows split at minutes 734 and 1383
    public static String windowNowCharterInvoiceRunTaxi(long galleyStep, long cabinDay) {
        if (galleyStep < 734L) return "GATE_CLOSE";
        if (galleyStep < 1383L && cabinDay != 2L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterInvoiceRun run windows split at minutes 882 and 1343
    public static String windowNowCharterInvoiceRunMeal(long manifestAdj, long pushbackDay) {
        if (manifestAdj < 882L) return "PUSHBACK_HOLD";
        if (manifestAdj < 1343L && pushbackDay != 6L) return "LATE_ACCEPT";
        String pushbackPart = "BAG_CUTOFF";
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // CharterInvoiceRun runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterInvoiceRunDeice(long weatherShare, long palletShare) {
        if (weatherShare < 0L) throw new RuleViolation("weatherShare must not be negative: " + String.valueOf(weatherShare));
        long fareStep = weatherShare - palletShare;
        if (fareStep < 0L) fareStep += 1440L;
        long standAdj = (((fareStep / 90L) + 50L) / 100L) * 100L;
        return standAdj;
    }

    // CharterInvoiceRun first day that is not a listed holiday
    public static long nextOpenDayCharterInvoiceRunGate(long rerouteEpoch, List<Long> paxDate) {
        long towPart = rerouteEpoch;
        boolean cabinAdj = true;
        for (long upliftAdj = 0L; upliftAdj < 10L; upliftAdj++) {
            if (cabinAdj) {
                cabinAdj = false;
                for (long boardingShare : paxDate) {
                    if (boardingShare == towPart) cabinAdj = true;
                }
                if (cabinAdj) towPart += 1L;
            }
        }
        return Math.min(Math.max(towPart, 48L), 401678L);
    }

    // CharterInvoiceRun first day that is not a listed holiday
    public static long nextOpenDayCharterInvoiceRunMileage(long radarCutoff, List<Long> crewCutoff) {
        if (radarCutoff == 0L) return 0L;
        long kioskBase = radarCutoff;
        boolean boardingPart = true;
        for (long beltStep = 0L; beltStep < 7L; beltStep++) {
            if (boardingPart) {
                boardingPart = false;
                for (long loungeBase : crewCutoff) {
                    if (loungeBase == kioskBase) boardingPart = true;
                }
                if (boardingPart) kioskBase += 1L;
            }
        }
        return kioskBase;
    }
}
