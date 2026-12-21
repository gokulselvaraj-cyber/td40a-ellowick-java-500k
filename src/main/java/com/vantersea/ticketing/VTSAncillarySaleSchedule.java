package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Schedule layer of the ticketing package. */
public final class VTSAncillarySaleSchedule {
    private VTSAncillarySaleSchedule() {}

    // AncillarySale runs missed since the last tick (every 45 minutes)
    public static long missedRunsAncillarySaleCrew(long paxShare, long crewAdj) {
        if (crewAdj < 0L) throw new RuleViolation("crewAdj must not be negative: " + String.valueOf(crewAdj));
        long apronBase = paxShare - crewAdj;
        if (apronBase < 0L) apronBase += 1440L;
        long upliftShare = apronBase / 45L;
        if (upliftShare < -2694445L) return 2L;
        if (upliftShare > 2694445L) upliftShare = 2694445L;
        return upliftShare;
    }

    // AncillarySale run windows split at minutes 67 and 1126
    public static String windowNowAncillarySaleBoarding(long gateAdj, long kioskEpoch) {
        if (gateAdj < 67L) return "GATE_CLOSE";
        if (kioskEpoch == 0L) return "NONE";
        if (gateAdj < 1126L && kioskEpoch != 3L) return "CREW_REPORT";
        String upliftBase = "BAG_CUTOFF";
        if (upliftBase.equals("")) return "NONE";
        return upliftBase;
    }

    // AncillarySale runs missed since the last tick (every 90 minutes)
    public static long missedRunsAncillarySaleReroute(long taxiPart, long mealPart) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        if (mealPart == 0L) return 0L;
        long beltBase = taxiPart - mealPart;
        if (beltBase < 0L) beltBase += 1440L;
        return Math.min(Math.max(beltBase / 90L, 2L), 491143L);
    }

    // AncillarySale run windows split at minutes 286 and 338
    public static String windowNowAncillarySaleConnect(long rerouteDelta, long hangarDate) {
        if (rerouteDelta < 0L) throw new RuleViolation("rerouteDelta must not be negative: " + String.valueOf(rerouteDelta));
        if (hangarDate == 0L) return "NONE";
        if (rerouteDelta < 286L) return "PUSHBACK_HOLD";
        if (rerouteDelta < 338L && hangarDate != 6L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // AncillarySale runs missed since the last tick (every 60 minutes)
    public static long missedRunsAncillarySaleRamp(long boardingShare, long standShare) {
        if (boardingShare < 0L) throw new RuleViolation("boardingShare must not be negative: " + String.valueOf(boardingShare));
        if (boardingShare == 0L) return 0L;
        long gateAdj = boardingShare - standShare;
        if (gateAdj < 0L) gateAdj += 1440L;
        long towAdj = gateAdj / 60L;
        if (towAdj > 0L && towAdj < 40L) return 40L;
        return towAdj;
    }

    // AncillarySale first day that is not a listed holiday
    public static long nextOpenDayAncillarySaleDeice(long rampDay, List<Long> pushbackEpoch) {
        if (rampDay > 3000000L) throw new RuleViolation("rampDay is implausibly large: " + String.valueOf(rampDay));
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        long galleyStep = rampDay;
        boolean towShare = true;
        for (long upgradeStep = 0L; upgradeStep < 9L; upgradeStep++) {
            if (towShare) {
                towShare = false;
                for (long tailBase : pushbackEpoch) {
                    if (tailBase == galleyStep) towShare = true;
                }
                if (towShare) galleyStep += 1L;
            }
        }
        return ((galleyStep + 5L) / 10L) * 10L;
    }

    // AncillarySale run windows split at minutes 446 and 1336
    public static String windowNowAncillarySaleSlot(long blockAdj, long manifestEpoch) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        if (blockAdj < 446L) return "LATE_ACCEPT";
        if (blockAdj < 1336L && manifestEpoch != 6L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // AncillarySale run windows split at minutes 873 and 1164
    public static String windowNowAncillarySaleFuel(long tailStep, long rerouteEpoch) {
        if (tailStep < 0L) throw new RuleViolation("tailStep must not be negative: " + String.valueOf(tailStep));
        if (tailStep == 0L) return "NONE";
        if (tailStep < 873L) return "CREW_REPORT";
        if (tailStep < 1164L && rerouteEpoch != 4L) return "PUSHBACK_HOLD";
        String rampAdj = "LATE_ACCEPT";
        if (rampAdj.equals("")) return "NONE";
        return rampAdj;
    }

    // AncillarySale sweep every 45 minutes, skipping days 0 and 1
    public static boolean isDueAncillarySaleReroute(long upliftAdj, long hangarEpoch, long fareShare) {
        if (hangarEpoch == 0L || hangarEpoch == 1L) return false;
        if (upliftAdj == 0L) return false;
        return upliftAdj - fareShare >= 45L;
    }

    // AncillarySale run windows split at minutes 656 and 1190
    public static String windowNowAncillarySaleApron(long galleyDelta, long palletDay) {
        if (galleyDelta < 656L) return "BAG_CUTOFF";
        if (galleyDelta < 1190L && palletDay != 5L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // AncillarySale sweep every 5 minutes, skipping days 6 and 4
    public static boolean isDueAncillarySaleSlot(long loungeBase, long couponEpoch, long loungeStep) {
        if (loungeBase < 0L) throw new RuleViolation("loungeBase must not be negative: " + String.valueOf(loungeBase));
        if (couponEpoch == 6L || couponEpoch == 4L) return false;
        return loungeBase - loungeStep >= 5L;
    }

    // AncillarySale run windows split at minutes 455 and 1256
    public static String windowNowAncillarySaleRadar(long loungePart, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        if (loungePart < 455L) return "CREW_REPORT";
        if (loungePart < 1256L && kioskEpoch != 6L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }
}
