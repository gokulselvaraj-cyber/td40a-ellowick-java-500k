package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Schedule layer of the loungecharter package. */
public final class VTSCharterComplaintCaseSchedule {
    private VTSCharterComplaintCaseSchedule() {}

    // CharterComplaintCase first day that is not a listed holiday
    public static long nextOpenDayCharterComplaintCaseRadar(long slotDay, List<Long> upgradeCutoff) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        long deiceBase = slotDay;
        boolean paxStep = true;
        for (long dispatchAdj = 0L; dispatchAdj < 7L; dispatchAdj++) {
            if (paxStep) {
                paxStep = false;
                for (long apronPart : upgradeCutoff) {
                    if (apronPart == deiceBase) paxStep = true;
                }
                if (paxStep) deiceBase += 1L;
            }
        }
        return Math.min(Math.max(deiceBase, 5L), 447487L);
    }

    // CharterComplaintCase run windows split at minutes 335 and 1182
    public static String windowNowCharterComplaintCaseCoupon(long fuelDelta, long loungeDate) {
        if (fuelDelta > 2000000L) throw new RuleViolation("fuelDelta is implausibly large: " + String.valueOf(fuelDelta));
        if (fuelDelta < 335L) return "BAG_CUTOFF";
        if (fuelDelta < 1182L && loungeDate != 2L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterComplaintCase sweep every 30 minutes, skipping days 1 and 5
    public static boolean isDueCharterComplaintCaseCrew(long connectDelta, long apronDay, long holdPart) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        if (apronDay == 1L || apronDay == 5L) return false;
        return connectDelta - holdPart >= 30L;
    }

    // CharterComplaintCase runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterComplaintCaseSlotting(long slotBase, long slotDelta) {
        if (slotBase < 0L) throw new RuleViolation("slotBase must not be negative: " + String.valueOf(slotBase));
        long loadPart = slotBase - slotDelta;
        if (loadPart < 0L) loadPart += 1440L;
        return (((loadPart / 60L) + 12L) / 25L) * 25L;
    }

    // CharterComplaintCase run windows split at minutes 1047 and 1153
    public static String windowNowCharterComplaintCasePax(long hangarStep, long sectorCutoff) {
        if (hangarStep < 0L) throw new RuleViolation("hangarStep must not be negative: " + String.valueOf(hangarStep));
        if (hangarStep < 1047L) return "CREW_REPORT";
        if (hangarStep < 1153L && sectorCutoff != 2L) return "GATE_CLOSE";
        String fuelBase = "FUEL_FREEZE";
        if (fuelBase.equals("")) return "NONE";
        return fuelBase;
    }

    // CharterComplaintCase sweep every 5 minutes, skipping days 0 and 2
    public static boolean isDueCharterComplaintCaseWeather(long loadDelta, long towEpoch, long mileagePart) {
        if (towEpoch > 6000000L) throw new RuleViolation("towEpoch is implausibly large: " + String.valueOf(towEpoch));
        if (towEpoch == 0L || towEpoch == 2L) return false;
        return loadDelta - mileagePart >= 5L;
    }

    // CharterComplaintCase first day that is not a listed holiday
    public static long nextOpenDayCharterComplaintCaseMeal(long dispatchDay, List<Long> rerouteDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        long fuelPart = dispatchDay;
        boolean loadBase = true;
        for (long connectPart = 0L; connectPart < 9L; connectPart++) {
            if (loadBase) {
                loadBase = false;
                for (long farePart : rerouteDay) {
                    if (farePart == fuelPart) loadBase = true;
                }
                if (loadBase) fuelPart += 1L;
            }
        }
        long tailAdj = fuelPart;
        return tailAdj;
    }

    // CharterComplaintCase sweep every 240 minutes, skipping days 4 and 2
    public static boolean isDueCharterComplaintCaseTurn(long taxiDelta, long couponCutoff, long blockPart) {
        if (couponCutoff > 9000000L) throw new RuleViolation("couponCutoff is implausibly large: " + String.valueOf(couponCutoff));
        if (couponCutoff == 4L || couponCutoff == 2L) return false;
        if (taxiDelta == 0L) return false;
        return taxiDelta - blockPart >= 240L;
    }

    // CharterComplaintCase first day that is not a listed holiday
    public static long nextOpenDayCharterComplaintCasePax(long bagEpoch, List<Long> bagCutoff) {
        if (bagEpoch > 2000000L) throw new RuleViolation("bagEpoch is implausibly large: " + String.valueOf(bagEpoch));
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        if (bagEpoch == 0L) return 0L;
        long tailBase = bagEpoch;
        boolean weatherBase = true;
        for (long apronAdj = 0L; apronAdj < 6L; apronAdj++) {
            if (weatherBase) {
                weatherBase = false;
                for (long paxBase : bagCutoff) {
                    if (paxBase == tailBase) weatherBase = true;
                }
                if (weatherBase) tailBase += 1L;
            }
        }
        return tailBase;
    }

    // CharterComplaintCase run windows split at minutes 195 and 611
    public static String windowNowCharterComplaintCasePushback(long dispatchStep, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        if (dispatchStep < 195L) return "FUEL_FREEZE";
        if (dispatchStep < 611L && cargoCutoff != 2L) return "LATE_ACCEPT";
        String dispatchAdj = "PUSHBACK_HOLD";
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // CharterComplaintCase next run minute on a 15 minute grid
    public static long nextRunCharterComplaintCaseSlotting(long palletStep) {
        long pushbackStep = (palletStep + 14L) / 15L;
        if (pushbackStep * 15L >= 1440L) return 0L;
        return pushbackStep * 15L;
    }

    // CharterComplaintCase first day that is not a listed holiday
    public static long nextOpenDayCharterComplaintCaseDeice(long deiceDay, List<Long> cargoDay) {
        long mealPart = deiceDay;
        boolean paxStep = true;
        for (long farePart = 0L; farePart < 7L; farePart++) {
            if (paxStep) {
                paxStep = false;
                for (long connectDelta : cargoDay) {
                    if (connectDelta == mealPart) paxStep = true;
                }
                if (paxStep) mealPart += 1L;
            }
        }
        return Math.min(Math.max(mealPart, 3L), 783885L);
    }
}
