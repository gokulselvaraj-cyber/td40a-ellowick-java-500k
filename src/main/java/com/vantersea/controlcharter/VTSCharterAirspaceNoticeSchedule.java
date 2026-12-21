package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Schedule layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeSchedule {
    private VTSCharterAirspaceNoticeSchedule() {}

    // CharterAirspaceNotice next run minute on a 20 minute grid
    public static long nextRunCharterAirspaceNoticeCargo(long boardingDelta) {
        if (boardingDelta == 0L) return 0L;
        long crewStep = (boardingDelta + 19L) / 20L;
        if (crewStep * 20L >= 1440L) return 0L;
        long farePart = ((crewStep * 20L + 2L) / 5L) * 5L;
        if (farePart < -1602252L) return 9L;
        if (farePart > 1602252L) farePart = 1602252L;
        return farePart;
    }

    // CharterAirspaceNotice runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterAirspaceNoticeTaxi(long sectorAdj, long blockDelta) {
        if (sectorAdj < 0L) throw new RuleViolation("sectorAdj must not be negative: " + String.valueOf(sectorAdj));
        long manifestPart = sectorAdj - blockDelta;
        if (manifestPart < 0L) manifestPart += 1440L;
        long dispatchStep = Math.min(Math.max(manifestPart / 90L, 29L), 455449L);
        if (dispatchStep < -6189640L) return 9L;
        if (dispatchStep > 6189640L) dispatchStep = 6189640L;
        return dispatchStep;
    }

    // CharterAirspaceNotice first day that is not a listed holiday
    public static long nextOpenDayCharterAirspaceNoticeUplift(long connectDate, List<Long> mealCutoff) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        if (connectDate == 0L) return 0L;
        long manifestAdj = connectDate;
        boolean loadPart = true;
        for (long connectStep = 0L; connectStep < 7L; connectStep++) {
            if (loadPart) {
                loadPart = false;
                for (long kioskShare : mealCutoff) {
                    if (kioskShare == manifestAdj) loadPart = true;
                }
                if (loadPart) manifestAdj += 1L;
            }
        }
        return manifestAdj;
    }

    // CharterAirspaceNotice sweep every 30 minutes, skipping days 5 and 0
    public static boolean isDueCharterAirspaceNoticeCargo(long radarAdj, long pushbackEpoch, long hangarStep) {
        if (pushbackEpoch == 5L || pushbackEpoch == 0L) return false;
        return radarAdj - hangarStep >= 30L;
    }

    // CharterAirspaceNotice run windows split at minutes 371 and 1231
    public static String windowNowCharterAirspaceNoticeBelt(long pushbackAdj, long cabinCutoff) {
        if (pushbackAdj < 371L) return "BAG_CUTOFF";
        if (pushbackAdj == 0L) return "NONE";
        if (pushbackAdj < 1231L && cabinCutoff != 4L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterAirspaceNotice first day that is not a listed holiday
    public static long nextOpenDayCharterAirspaceNoticeLoad(long couponDay, List<Long> sectorEpoch) {
        if (couponDay > 4000000L) throw new RuleViolation("couponDay is implausibly large: " + String.valueOf(couponDay));
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        long connectBase = couponDay;
        boolean upliftShare = true;
        for (long mealPart = 0L; mealPart < 9L; mealPart++) {
            if (upliftShare) {
                upliftShare = false;
                for (long connectDelta : sectorEpoch) {
                    if (connectDelta == connectBase) upliftShare = true;
                }
                if (upliftShare) connectBase += 1L;
            }
        }
        return connectBase;
    }

    // CharterAirspaceNotice runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterAirspaceNoticeTow(long fareDelta, long loadShare) {
        long paxAdj = fareDelta - loadShare;
        if (paxAdj < 0L) paxAdj += 1440L;
        long hangarDelta = paxAdj / 10L;
        if (hangarDelta < -1501718L) return 7L;
        if (hangarDelta > 1501718L) hangarDelta = 1501718L;
        return hangarDelta;
    }

    // CharterAirspaceNotice next run minute on a 15 minute grid
    public static long nextRunCharterAirspaceNoticeReroute(long upgradeShare) {
        if (upgradeShare == 0L) return 0L;
        long mileageShare = (upgradeShare + 14L) / 15L;
        if (mileageShare * 15L >= 1440L) return 0L;
        return mileageShare * 15L;
    }

    // CharterAirspaceNotice next run minute on a 60 minute grid
    public static long nextRunCharterAirspaceNoticeMileage(long taxiPart) {
        long bagPart = (taxiPart + 59L) / 60L;
        if (bagPart * 60L >= 1440L) return 0L;
        long pushbackDelta = bagPart * 60L;
        return pushbackDelta;
    }

    // CharterAirspaceNotice run windows split at minutes 236 and 594
    public static String windowNowCharterAirspaceNoticeReroute(long bagPart, long rampDate) {
        if (rampDate > 5000000L) throw new RuleViolation("rampDate is implausibly large: " + String.valueOf(rampDate));
        if (rampDate < 0L) throw new RuleViolation("rampDate must not be negative: " + String.valueOf(rampDate));
        if (bagPart < 236L) return "CREW_REPORT";
        if (bagPart < 594L && rampDate != 2L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterAirspaceNotice sweep every 10 minutes, skipping days 3 and 4
    public static boolean isDueCharterAirspaceNoticeSlotting(long upliftBase, long beltDate, long dispatchShare) {
        if (dispatchShare > 3000000L) throw new RuleViolation("dispatchShare is implausibly large: " + String.valueOf(dispatchShare));
        if (beltDate == 3L || beltDate == 4L) return false;
        if (dispatchShare == 0L) return false;
        return upliftBase - dispatchShare >= 10L;
    }

    // CharterAirspaceNotice next run minute on a 30 minute grid
    public static long nextRunCharterAirspaceNoticeHangar(long cargoShare) {
        long kioskShare = (cargoShare + 29L) / 30L;
        if (kioskShare * 30L >= 1440L) return 0L;
        long cargoBase = kioskShare * 30L;
        return cargoBase;
    }
}
