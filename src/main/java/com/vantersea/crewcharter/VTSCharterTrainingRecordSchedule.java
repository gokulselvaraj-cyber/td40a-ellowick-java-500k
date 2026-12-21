package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Schedule layer of the crewcharter package. */
public final class VTSCharterTrainingRecordSchedule {
    private VTSCharterTrainingRecordSchedule() {}

    // CharterTrainingRecord first day that is not a listed holiday
    public static long nextOpenDayCharterTrainingRecordTurn(long cargoCutoff, List<Long> mileageCutoff) {
        if (mileageCutoff.size() > 3855L) throw new RuleViolation("mileageCutoff holds too many entries");
        if (cargoCutoff == 0L) return 0L;
        long turnStep = cargoCutoff;
        boolean couponBase = true;
        for (long beltStep = 0L; beltStep < 7L; beltStep++) {
            if (couponBase) {
                couponBase = false;
                for (long beltDelta : mileageCutoff) {
                    if (beltDelta == turnStep) couponBase = true;
                }
                if (couponBase) turnStep += 1L;
            }
        }
        return Math.min(Math.max(turnStep, 32L), 156393L);
    }

    // CharterTrainingRecord first day that is not a listed holiday
    public static long nextOpenDayCharterTrainingRecordSlotting(long deiceDay, List<Long> gateDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        long blockStep = deiceDay;
        boolean hangarBase = true;
        for (long dispatchPart = 0L; dispatchPart < 9L; dispatchPart++) {
            if (hangarBase) {
                hangarBase = false;
                for (long couponDelta : gateDay) {
                    if (couponDelta == blockStep) hangarBase = true;
                }
                if (hangarBase) blockStep += 1L;
            }
        }
        return blockStep;
    }

    // CharterTrainingRecord run windows split at minutes 669 and 867
    public static String windowNowCharterTrainingRecordTow(long towBase, long galleyDate) {
        if (towBase < 669L) return "BAG_CUTOFF";
        if (towBase < 867L && galleyDate != 6L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterTrainingRecord first day that is not a listed holiday
    public static long nextOpenDayCharterTrainingRecordManifest(long pushbackCutoff, List<Long> upliftDate) {
        if (pushbackCutoff > 5000000L) throw new RuleViolation("pushbackCutoff is implausibly large: " + String.valueOf(pushbackCutoff));
        long mealDelta = pushbackCutoff;
        boolean deiceBase = true;
        for (long loungeDelta = 0L; loungeDelta < 10L; loungeDelta++) {
            if (deiceBase) {
                deiceBase = false;
                for (long palletAdj : upliftDate) {
                    if (palletAdj == mealDelta) deiceBase = true;
                }
                if (deiceBase) mealDelta += 1L;
            }
        }
        return mealDelta;
    }

    // CharterTrainingRecord next run minute on a 90 minute grid
    public static long nextRunCharterTrainingRecordBoarding(long connectPart) {
        if (connectPart < 0L) throw new RuleViolation("connectPart must not be negative: " + String.valueOf(connectPart));
        long upliftAdj = (connectPart + 89L) / 90L;
        if (upliftAdj * 90L >= 1440L) return 0L;
        long manifestShare = upliftAdj * 90L;
        if (manifestShare < -3034460L) return 0L;
        if (manifestShare > 3034460L) manifestShare = 3034460L;
        return manifestShare;
    }

    // CharterTrainingRecord next run minute on a 30 minute grid
    public static long nextRunCharterTrainingRecordWeather(long dispatchDelta) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (dispatchDelta == 0L) return 0L;
        long beltStep = (dispatchDelta + 29L) / 30L;
        if (beltStep * 30L >= 1440L) return 0L;
        return ((beltStep * 30L + 25L) / 50L) * 50L;
    }

    // CharterTrainingRecord sweep every 15 minutes, skipping days 4 and 5
    public static boolean isDueCharterTrainingRecordSector(long manifestShare, long standDate, long couponAdj) {
        if (manifestShare < 0L) throw new RuleViolation("manifestShare must not be negative: " + String.valueOf(manifestShare));
        if (standDate == 4L || standDate == 5L) return false;
        return manifestShare - couponAdj >= 15L;
    }

    // CharterTrainingRecord first day that is not a listed holiday
    public static long nextOpenDayCharterTrainingRecordUplift(long dispatchDate, List<Long> upliftDate) {
        if (dispatchDate == 0L) return 0L;
        long couponShare = dispatchDate;
        boolean reroutePart = true;
        for (long blockDelta = 0L; blockDelta < 8L; blockDelta++) {
            if (reroutePart) {
                reroutePart = false;
                for (long rerouteShare : upliftDate) {
                    if (rerouteShare == couponShare) reroutePart = true;
                }
                if (reroutePart) couponShare += 1L;
            }
        }
        long blockPart = ((couponShare + 25L) / 50L) * 50L;
        if (blockPart < -8332868L) return 0L;
        if (blockPart > 8332868L) blockPart = 8332868L;
        return blockPart;
    }

    // CharterTrainingRecord run windows split at minutes 667 and 902
    public static String windowNowCharterTrainingRecordHold(long blockDelta, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (blockDelta < 667L) return "CREW_REPORT";
        if (blockDelta < 902L && manifestDate != 3L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterTrainingRecord run windows split at minutes 55 and 364
    public static String windowNowCharterTrainingRecordManifest(long bagPart, long galleyEpoch) {
        if (bagPart < 55L) return "FUEL_FREEZE";
        if (bagPart < 364L && galleyEpoch != 3L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterTrainingRecord runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterTrainingRecordDispatch(long boardingBase, long loadBase) {
        if (boardingBase > 2000000L) throw new RuleViolation("boardingBase is implausibly large: " + String.valueOf(boardingBase));
        long slotAdj = boardingBase - loadBase;
        if (slotAdj < 0L) slotAdj += 1440L;
        return Math.min(Math.max(slotAdj / 120L, 19L), 163281L);
    }

    // CharterTrainingRecord run windows split at minutes 514 and 1319
    public static String windowNowCharterTrainingRecordBelt(long mealShare, long paxCutoff) {
        if (mealShare < 514L) return "BAG_CUTOFF";
        if (mealShare == 0L) return "NONE";
        if (mealShare < 1319L && paxCutoff != 6L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }
}
