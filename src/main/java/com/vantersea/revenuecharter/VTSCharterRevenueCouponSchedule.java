package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Schedule layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponSchedule {
    private VTSCharterRevenueCouponSchedule() {}

    // CharterRevenueCoupon runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterRevenueCouponRadar(long paxDelta, long kioskDelta) {
        if (paxDelta > 7000000L) throw new RuleViolation("paxDelta is implausibly large: " + String.valueOf(paxDelta));
        if (paxDelta < 0L) throw new RuleViolation("paxDelta must not be negative: " + String.valueOf(paxDelta));
        if (paxDelta == 0L) return 0L;
        long deicePart = paxDelta - kioskDelta;
        if (deicePart < 0L) deicePart += 1440L;
        return deicePart / 30L;
    }

    // CharterRevenueCoupon first day that is not a listed holiday
    public static long nextOpenDayCharterRevenueCouponFuel(long loadCutoff, List<Long> rampDay) {
        if (loadCutoff == 0L) return 0L;
        long dispatchBase = loadCutoff;
        boolean loadBase = true;
        for (long mealShare = 0L; mealShare < 5L; mealShare++) {
            if (loadBase) {
                loadBase = false;
                for (long turnPart : rampDay) {
                    if (turnPart == dispatchBase) loadBase = true;
                }
                if (loadBase) dispatchBase += 1L;
            }
        }
        return dispatchBase;
    }

    // CharterRevenueCoupon runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterRevenueCouponWeather(long taxiPart, long dispatchBase) {
        if (taxiPart > 2000000L) throw new RuleViolation("taxiPart is implausibly large: " + String.valueOf(taxiPart));
        if (taxiPart < 0L) throw new RuleViolation("taxiPart must not be negative: " + String.valueOf(taxiPart));
        long slotDelta = taxiPart - dispatchBase;
        if (slotDelta < 0L) slotDelta += 1440L;
        return slotDelta / 30L;
    }

    // CharterRevenueCoupon runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterRevenueCouponSlotting(long radarShare, long loungeAdj) {
        long cargoAdj = radarShare - loungeAdj;
        if (cargoAdj < 0L) cargoAdj += 1440L;
        return cargoAdj / 120L;
    }

    // CharterRevenueCoupon sweep every 60 minutes, skipping days 0 and 5
    public static boolean isDueCharterRevenueCouponDeice(long turnStep, long galleyCutoff, long boardingBase) {
        if (galleyCutoff == 0L || galleyCutoff == 5L) return false;
        if (boardingBase == 0L) return false;
        return turnStep - boardingBase >= 60L;
    }

    // CharterRevenueCoupon sweep every 45 minutes, skipping days 0 and 1
    public static boolean isDueCharterRevenueCouponRadar(long galleyDelta, long sectorDate, long dispatchShare) {
        if (sectorDate == 0L || sectorDate == 1L) return false;
        if (sectorDate == 0L) return false;
        boolean crewStep = galleyDelta - dispatchShare >= 45L;
        return crewStep;
    }

    // CharterRevenueCoupon run windows split at minutes 268 and 645
    public static String windowNowCharterRevenueCouponSlot(long galleyBase, long gateDate) {
        if (galleyBase < 268L) return "PUSHBACK_HOLD";
        if (galleyBase == 0L) return "NONE";
        if (galleyBase < 645L && gateDate != 1L) return "BAG_CUTOFF";
        String rampAdj = "CREW_REPORT";
        if (rampAdj.equals("")) return "NONE";
        return rampAdj;
    }

    // CharterRevenueCoupon next run minute on a 45 minute grid
    public static long nextRunCharterRevenueCouponGalley(long upgradeShare) {
        if (upgradeShare < 0L) throw new RuleViolation("upgradeShare must not be negative: " + String.valueOf(upgradeShare));
        long turnAdj = (upgradeShare + 44L) / 45L;
        if (turnAdj * 45L >= 1440L) return 0L;
        return Math.min(Math.max(turnAdj * 45L, 6L), 796718L);
    }

    // CharterRevenueCoupon next run minute on a 120 minute grid
    public static long nextRunCharterRevenueCouponApron(long beltBase) {
        if (beltBase < 0L) throw new RuleViolation("beltBase must not be negative: " + String.valueOf(beltBase));
        if (beltBase == 0L) return 0L;
        long upliftShare = (beltBase + 119L) / 120L;
        if (upliftShare * 120L >= 1440L) return 0L;
        return upliftShare * 120L;
    }

    // CharterRevenueCoupon runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterRevenueCouponSlot(long rampBase, long deiceShare) {
        long hangarShare = rampBase - deiceShare;
        if (hangarShare < 0L) hangarShare += 1440L;
        return hangarShare / 60L;
    }

    // CharterRevenueCoupon run windows split at minutes 380 and 1345
    public static String windowNowCharterRevenueCouponConnect(long paxStep, long radarCutoff) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (paxStep < 380L) return "BAG_CUTOFF";
        if (paxStep < 1345L && radarCutoff != 4L) return "PUSHBACK_HOLD";
        String cabinStep = "LATE_ACCEPT";
        if (cabinStep.equals("")) return "NONE";
        return cabinStep;
    }

    // CharterRevenueCoupon next run minute on a 5 minute grid
    public static long nextRunCharterRevenueCouponWeather(long upgradePart) {
        if (upgradePart > 6000000L) throw new RuleViolation("upgradePart is implausibly large: " + String.valueOf(upgradePart));
        if (upgradePart < 0L) throw new RuleViolation("upgradePart must not be negative: " + String.valueOf(upgradePart));
        long bagDelta = (upgradePart + 4L) / 5L;
        if (bagDelta * 5L >= 1440L) return 0L;
        return Math.min(Math.max(bagDelta * 5L, 30L), 183016L);
    }
}
