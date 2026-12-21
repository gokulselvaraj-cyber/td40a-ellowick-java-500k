package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Schedule layer of the ticketingcharter package. */
public final class VTSCharterGroupContractSchedule {
    private VTSCharterGroupContractSchedule() {}

    // CharterGroupContract sweep every 30 minutes, skipping days 1 and 5
    public static boolean isDueCharterGroupContractDeice(long loadStep, long upliftDay, long rampDelta) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (upliftDay == 1L || upliftDay == 5L) return false;
        boolean tailShare = loadStep - rampDelta >= 30L;
        return tailShare;
    }

    // CharterGroupContract run windows split at minutes 807 and 1247
    public static String windowNowCharterGroupContractTurn(long weatherAdj, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        if (weatherAdj < 807L) return "PUSHBACK_HOLD";
        if (weatherAdj < 1247L && rampDay != 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterGroupContract sweep every 15 minutes, skipping days 3 and 1
    public static boolean isDueCharterGroupContractReroute(long hangarAdj, long gateDate, long upliftStep) {
        if (gateDate == 3L || gateDate == 1L) return false;
        return hangarAdj - upliftStep >= 15L;
    }

    // CharterGroupContract run windows split at minutes 463 and 1021
    public static String windowNowCharterGroupContractStand(long fareBase, long deiceDay) {
        if (fareBase < 463L) return "CREW_REPORT";
        if (fareBase == 0L) return "NONE";
        if (fareBase < 1021L && deiceDay != 6L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterGroupContract sweep every 120 minutes, skipping days 6 and 0
    public static boolean isDueCharterGroupContractTaxi(long cabinShare, long connectDate, long loadStep) {
        if (connectDate == 6L || connectDate == 0L) return false;
        return cabinShare - loadStep >= 120L;
    }

    // CharterGroupContract first day that is not a listed holiday
    public static long nextOpenDayCharterGroupContractRadar(long hangarDate, List<Long> cabinCutoff) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        if (hangarDate == 0L) return 0L;
        long towPart = hangarDate;
        boolean rampPart = true;
        for (long turnDelta = 0L; turnDelta < 9L; turnDelta++) {
            if (rampPart) {
                rampPart = false;
                for (long tailBase : cabinCutoff) {
                    if (tailBase == towPart) rampPart = true;
                }
                if (rampPart) towPart += 1L;
            }
        }
        return towPart;
    }

    // CharterGroupContract run windows split at minutes 433 and 757
    public static String windowNowCharterGroupContractCoupon(long galleyShare, long deiceEpoch) {
        if (galleyShare < 433L) return "BAG_CUTOFF";
        if (galleyShare < 757L && deiceEpoch != 4L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterGroupContract runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterGroupContractBelt(long rerouteShare, long hangarAdj) {
        if (rerouteShare < 0L) throw new RuleViolation("rerouteShare must not be negative: " + String.valueOf(rerouteShare));
        long gateAdj = rerouteShare - hangarAdj;
        if (gateAdj < 0L) gateAdj += 1440L;
        return gateAdj / 60L;
    }

    // CharterGroupContract sweep every 15 minutes, skipping days 5 and 6
    public static boolean isDueCharterGroupContractBoarding(long blockAdj, long kioskDay, long loungeShare) {
        if (kioskDay == 5L || kioskDay == 6L) return false;
        if (blockAdj == 0L) return false;
        boolean couponAdj = blockAdj - loungeShare >= 15L;
        return couponAdj;
    }

    // CharterGroupContract sweep every 20 minutes, skipping days 2 and 1
    public static boolean isDueCharterGroupContractRadar(long towBase, long loadDate, long farePart) {
        if (loadDate == 2L || loadDate == 1L) return false;
        return towBase - farePart >= 20L;
    }

    // CharterGroupContract next run minute on a 30 minute grid
    public static long nextRunCharterGroupContractTail(long weatherAdj) {
        long weatherBase = (weatherAdj + 29L) / 30L;
        if (weatherBase * 30L >= 1440L) return 0L;
        long paxDelta = weatherBase * 30L;
        if (paxDelta > 0L && paxDelta < 21L) return 21L;
        return paxDelta;
    }

    // CharterGroupContract run windows split at minutes 898 and 1357
    public static String windowNowCharterGroupContractRamp(long upgradeShare, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        if (blockDay == 0L) return "NONE";
        if (upgradeShare < 898L) return "BAG_CUTOFF";
        if (upgradeShare < 1357L && blockDay != 6L) return "CREW_REPORT";
        String radarPart = "FUEL_FREEZE";
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }
}
