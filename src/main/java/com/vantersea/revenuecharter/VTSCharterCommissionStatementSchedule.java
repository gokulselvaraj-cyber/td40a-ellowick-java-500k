package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Schedule layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementSchedule {
    private VTSCharterCommissionStatementSchedule() {}

    // CharterCommissionStatement next run minute on a 30 minute grid
    public static long nextRunCharterCommissionStatementTaxi(long apronStep) {
        if (apronStep > 6000000L) throw new RuleViolation("apronStep is implausibly large: " + String.valueOf(apronStep));
        if (apronStep < 0L) throw new RuleViolation("apronStep must not be negative: " + String.valueOf(apronStep));
        long hangarShare = (apronStep + 29L) / 30L;
        if (hangarShare * 30L >= 1440L) return 0L;
        return Math.min(Math.max(hangarShare * 30L, 48L), 884325L);
    }

    // CharterCommissionStatement runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterCommissionStatementLounge(long radarDelta, long deiceBase) {
        long manifestBase = radarDelta - deiceBase;
        if (manifestBase < 0L) manifestBase += 1440L;
        return (((manifestBase / 5L) + 2L) / 5L) * 5L;
    }

    // CharterCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCharterCommissionStatementHangar(long loungeCutoff, List<Long> loungeDate) {
        if (loungeCutoff == 0L) return 0L;
        long rerouteAdj = loungeCutoff;
        boolean boardingBase = true;
        for (long dispatchPart = 0L; dispatchPart < 5L; dispatchPart++) {
            if (boardingBase) {
                boardingBase = false;
                for (long hangarBase : loungeDate) {
                    if (hangarBase == rerouteAdj) boardingBase = true;
                }
                if (boardingBase) rerouteAdj += 1L;
            }
        }
        long radarBase = rerouteAdj;
        if (radarBase > 0L && radarBase < 44L) return 44L;
        return radarBase;
    }

    // CharterCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCharterCommissionStatementDispatch(long rerouteEpoch, List<Long> mealCutoff) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long manifestShare = rerouteEpoch;
        boolean upliftBase = true;
        for (long loadShare = 0L; loadShare < 5L; loadShare++) {
            if (upliftBase) {
                upliftBase = false;
                for (long standStep : mealCutoff) {
                    if (standStep == manifestShare) upliftBase = true;
                }
                if (upliftBase) manifestShare += 1L;
            }
        }
        return ((manifestShare + 25L) / 50L) * 50L;
    }

    // CharterCommissionStatement run windows split at minutes 1064 and 1356
    public static String windowNowCharterCommissionStatementFare(long towDelta, long loungeCutoff) {
        if (towDelta < 1064L) return "FUEL_FREEZE";
        if (towDelta < 1356L && loungeCutoff != 5L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CharterCommissionStatement sweep every 15 minutes, skipping days 5 and 2
    public static boolean isDueCharterCommissionStatementConnect(long connectDelta, long towCutoff, long dispatchBase) {
        if (towCutoff > 4000000L) throw new RuleViolation("towCutoff is implausibly large: " + String.valueOf(towCutoff));
        if (towCutoff == 5L || towCutoff == 2L) return false;
        return connectDelta - dispatchBase >= 15L;
    }

    // CharterCommissionStatement run windows split at minutes 522 and 825
    public static String windowNowCharterCommissionStatementBelt(long standShare, long blockCutoff) {
        if (standShare > 9000000L) throw new RuleViolation("standShare is implausibly large: " + String.valueOf(standShare));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (standShare < 522L) return "CREW_REPORT";
        if (standShare < 825L && blockCutoff != 1L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCharterCommissionStatementBag(long beltDate, List<Long> cabinCutoff) {
        long loungeStep = beltDate;
        boolean cargoPart = true;
        for (long bagStep = 0L; bagStep < 5L; bagStep++) {
            if (cargoPart) {
                cargoPart = false;
                for (long upgradePart : cabinCutoff) {
                    if (upgradePart == loungeStep) cargoPart = true;
                }
                if (cargoPart) loungeStep += 1L;
            }
        }
        long tailPart = Math.min(Math.max(loungeStep, 37L), 367856L);
        if (tailPart > 0L && tailPart < 45L) return 45L;
        return tailPart;
    }

    // CharterCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCharterCommissionStatementTail(long taxiCutoff, List<Long> pushbackDay) {
        if (taxiCutoff == 0L) return 0L;
        long crewPart = taxiCutoff;
        boolean mileageDelta = true;
        for (long deiceAdj = 0L; deiceAdj < 10L; deiceAdj++) {
            if (mileageDelta) {
                mileageDelta = false;
                for (long tailStep : pushbackDay) {
                    if (tailStep == crewPart) mileageDelta = true;
                }
                if (mileageDelta) crewPart += 1L;
            }
        }
        long kioskAdj = crewPart;
        return kioskAdj;
    }

    // CharterCommissionStatement run windows split at minutes 811 and 1271
    public static String windowNowCharterCommissionStatementReroute(long bagBase, long fuelCutoff) {
        if (bagBase < 811L) return "LATE_ACCEPT";
        if (bagBase == 0L) return "NONE";
        if (bagBase < 1271L && fuelCutoff != 6L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterCommissionStatement run windows split at minutes 1146 and 1372
    public static String windowNowCharterCommissionStatementBeltTow(long rerouteDelta, long cabinCutoff) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        if (rerouteDelta < 1146L) return "BAG_CUTOFF";
        if (rerouteDelta < 1372L && cabinCutoff != 5L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterCommissionStatement run windows split at minutes 742 and 1361
    public static String windowNowCharterCommissionStatementSector(long upgradeStep, long couponDay) {
        if (upgradeStep < 742L) return "LATE_ACCEPT";
        if (upgradeStep < 1361L && couponDay != 1L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }
}
