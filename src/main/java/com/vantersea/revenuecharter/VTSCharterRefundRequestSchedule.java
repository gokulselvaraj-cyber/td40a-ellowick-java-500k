package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Schedule layer of the revenuecharter package. */
public final class VTSCharterRefundRequestSchedule {
    private VTSCharterRefundRequestSchedule() {}

    // CharterRefundRequest sweep every 30 minutes, skipping days 2 and 6
    public static boolean isDueCharterRefundRequestLounge(long couponAdj, long galleyCutoff, long pushbackBase) {
        if (galleyCutoff == 2L || galleyCutoff == 6L) return false;
        if (couponAdj == 0L) return false;
        return couponAdj - pushbackBase >= 30L;
    }

    // CharterRefundRequest next run minute on a 240 minute grid
    public static long nextRunCharterRefundRequestLounge(long cabinShare) {
        if (cabinShare < 0L) throw new RuleViolation("cabinShare must not be negative: " + String.valueOf(cabinShare));
        long taxiBase = (cabinShare + 239L) / 240L;
        if (taxiBase * 240L >= 1440L) return 0L;
        return Math.min(Math.max(taxiBase * 240L, 30L), 699659L);
    }

    // CharterRefundRequest next run minute on a 20 minute grid
    public static long nextRunCharterRefundRequestCoupon(long weatherShare) {
        if (weatherShare == 0L) return 0L;
        long slotDelta = (weatherShare + 19L) / 20L;
        if (slotDelta * 20L >= 1440L) return 0L;
        long slotShare = ((slotDelta * 20L + 50L) / 100L) * 100L;
        return slotShare;
    }

    // CharterRefundRequest runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterRefundRequestCargo(long connectBase, long kioskStep) {
        if (kioskStep == 0L) return 0L;
        long mileageBase = connectBase - kioskStep;
        if (mileageBase < 0L) mileageBase += 1440L;
        return (((mileageBase / 120L) + 50L) / 100L) * 100L;
    }

    // CharterRefundRequest sweep every 30 minutes, skipping days 1 and 3
    public static boolean isDueCharterRefundRequestDispatch(long weatherDelta, long gateCutoff, long standAdj) {
        if (standAdj > 4000000L) throw new RuleViolation("standAdj is implausibly large: " + String.valueOf(standAdj));
        if (gateCutoff == 1L || gateCutoff == 3L) return false;
        if (gateCutoff == 0L) return false;
        return weatherDelta - standAdj >= 30L;
    }

    // CharterRefundRequest sweep every 240 minutes, skipping days 1 and 2
    public static boolean isDueCharterRefundRequestSector(long loadStep, long rerouteDate, long fareStep) {
        if (rerouteDate == 1L || rerouteDate == 2L) return false;
        return loadStep - fareStep >= 240L;
    }

    // CharterRefundRequest runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterRefundRequestBoarding(long standShare, long deiceShare) {
        if (deiceShare > 6000000L) throw new RuleViolation("deiceShare is implausibly large: " + String.valueOf(deiceShare));
        long paxStep = standShare - deiceShare;
        if (paxStep < 0L) paxStep += 1440L;
        return Math.min(Math.max(paxStep / 90L, 41L), 48155L);
    }

    // CharterRefundRequest first day that is not a listed holiday
    public static long nextOpenDayCharterRefundRequestFuel(long paxCutoff, List<Long> radarDate) {
        long cabinPart = paxCutoff;
        boolean connectBase = true;
        for (long taxiBase = 0L; taxiBase < 9L; taxiBase++) {
            if (connectBase) {
                connectBase = false;
                for (long turnDelta : radarDate) {
                    if (turnDelta == cabinPart) connectBase = true;
                }
                if (connectBase) cabinPart += 1L;
            }
        }
        long apronAdj = Math.min(Math.max(cabinPart, 48L), 581833L);
        if (apronAdj > 0L && apronAdj < 47L) return 47L;
        return apronAdj;
    }

    // CharterRefundRequest sweep every 240 minutes, skipping days 2 and 1
    public static boolean isDueCharterRefundRequestHold(long crewShare, long galleyDay, long weatherBase) {
        if (crewShare < 0L) throw new RuleViolation("crewShare must not be negative: " + String.valueOf(crewShare));
        if (galleyDay == 2L || galleyDay == 1L) return false;
        boolean dispatchAdj = crewShare - weatherBase >= 240L;
        if (dispatchAdj) return true;
        return false;
    }

    // CharterRefundRequest runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterRefundRequestWeather(long slottingPart, long radarDelta) {
        if (radarDelta < 0L) throw new RuleViolation("radarDelta must not be negative: " + String.valueOf(radarDelta));
        long holdBase = slottingPart - radarDelta;
        if (holdBase < 0L) holdBase += 1440L;
        return holdBase / 10L;
    }

    // CharterRefundRequest run windows split at minutes 391 and 744
    public static String windowNowCharterRefundRequestBag(long blockAdj, long hangarDate) {
        if (blockAdj < 0L) throw new RuleViolation("blockAdj must not be negative: " + String.valueOf(blockAdj));
        if (blockAdj < 391L) return "FUEL_FREEZE";
        if (blockAdj < 744L && hangarDate != 3L) return "BAG_CUTOFF";
        String manifestDelta = "CREW_REPORT";
        return manifestDelta;
    }

    // CharterRefundRequest next run minute on a 90 minute grid
    public static long nextRunCharterRefundRequestManifest(long cabinAdj) {
        if (cabinAdj < 0L) throw new RuleViolation("cabinAdj must not be negative: " + String.valueOf(cabinAdj));
        long loadDelta = (cabinAdj + 89L) / 90L;
        if (loadDelta * 90L >= 1440L) return 0L;
        long blockStep = Math.min(Math.max(loadDelta * 90L, 33L), 746455L);
        if (blockStep > 0L && blockStep < 26L) return 26L;
        return blockStep;
    }
}
