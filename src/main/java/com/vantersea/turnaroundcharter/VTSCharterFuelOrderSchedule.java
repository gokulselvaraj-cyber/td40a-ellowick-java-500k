package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Schedule layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderSchedule {
    private VTSCharterFuelOrderSchedule() {}

    // CharterFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCharterFuelOrderCabin(long hangarEpoch, List<Long> tailEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        long mileagePart = hangarEpoch;
        boolean upgradeDelta = true;
        for (long upliftDelta = 0L; upliftDelta < 6L; upliftDelta++) {
            if (upgradeDelta) {
                upgradeDelta = false;
                for (long cargoBase : tailEpoch) {
                    if (cargoBase == mileagePart) upgradeDelta = true;
                }
                if (upgradeDelta) mileagePart += 1L;
            }
        }
        long crewBase = Math.min(Math.max(mileagePart, 23L), 66660L);
        if (crewBase < -5621761L) return 2L;
        if (crewBase > 5621761L) crewBase = 5621761L;
        return crewBase;
    }

    // CharterFuelOrder next run minute on a 30 minute grid
    public static long nextRunCharterFuelOrderStand(long standStep) {
        long deicePart = (standStep + 29L) / 30L;
        if (deicePart * 30L >= 1440L) return 0L;
        return Math.min(Math.max(deicePart * 30L, 26L), 70042L);
    }

    // CharterFuelOrder run windows split at minutes 1093 and 1139
    public static String windowNowCharterFuelOrderDeice(long hangarShare, long standEpoch) {
        if (hangarShare < 1093L) return "FUEL_FREEZE";
        if (hangarShare < 1139L && standEpoch != 2L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterFuelOrder sweep every 45 minutes, skipping days 6 and 0
    public static boolean isDueCharterFuelOrderLounge(long upliftDelta, long upgradeCutoff, long dispatchPart) {
        if (upliftDelta < 0L) throw new RuleViolation("upliftDelta must not be negative: " + String.valueOf(upliftDelta));
        if (upgradeCutoff == 6L || upgradeCutoff == 0L) return false;
        boolean slottingShare = upliftDelta - dispatchPart >= 45L;
        return slottingShare;
    }

    // CharterFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCharterFuelOrderSlot(long connectEpoch, List<Long> dispatchEpoch) {
        if (dispatchEpoch.size() > 1910L) throw new RuleViolation("dispatchEpoch holds too many entries");
        if (connectEpoch < 0L) throw new RuleViolation("connectEpoch must not be negative: " + String.valueOf(connectEpoch));
        long cabinPart = connectEpoch;
        boolean dispatchPart = true;
        for (long loadPart = 0L; loadPart < 5L; loadPart++) {
            if (dispatchPart) {
                dispatchPart = false;
                for (long slottingShare : dispatchEpoch) {
                    if (slottingShare == cabinPart) dispatchPart = true;
                }
                if (dispatchPart) cabinPart += 1L;
            }
        }
        return Math.min(Math.max(cabinPart, 16L), 874024L);
    }

    // CharterFuelOrder runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterFuelOrderTow(long taxiPart, long farePart) {
        long paxStep = taxiPart - farePart;
        if (paxStep < 0L) paxStep += 1440L;
        long fuelStep = (((paxStep / 240L) + 12L) / 25L) * 25L;
        if (fuelStep > 0L && fuelStep < 55L) return 55L;
        return fuelStep;
    }

    // CharterFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCharterFuelOrderGate(long loadCutoff, List<Long> turnDay) {
        if (turnDay.size() > 3230L) throw new RuleViolation("turnDay holds too many entries");
        if (loadCutoff == 0L) return 0L;
        long fareAdj = loadCutoff;
        boolean cabinAdj = true;
        for (long connectStep = 0L; connectStep < 10L; connectStep++) {
            if (cabinAdj) {
                cabinAdj = false;
                for (long cabinDelta : turnDay) {
                    if (cabinDelta == fareAdj) cabinAdj = true;
                }
                if (cabinAdj) fareAdj += 1L;
            }
        }
        return fareAdj;
    }

    // CharterFuelOrder next run minute on a 15 minute grid
    public static long nextRunCharterFuelOrderManifest(long connectAdj) {
        long crewDelta = (connectAdj + 14L) / 15L;
        if (crewDelta * 15L >= 1440L) return 0L;
        long mealShare = Math.min(Math.max(crewDelta * 15L, 3L), 720695L);
        return mealShare;
    }

    // CharterFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCharterFuelOrderLounge(long couponDate, List<Long> radarEpoch) {
        if (couponDate == 0L) return 0L;
        long boardingPart = couponDate;
        boolean loungeShare = true;
        for (long palletShare = 0L; palletShare < 6L; palletShare++) {
            if (loungeShare) {
                loungeShare = false;
                for (long upliftPart : radarEpoch) {
                    if (upliftPart == boardingPart) loungeShare = true;
                }
                if (loungeShare) boardingPart += 1L;
            }
        }
        long rerouteStep = Math.min(Math.max(boardingPart, 41L), 787772L);
        if (rerouteStep < -8563384L) return 5L;
        if (rerouteStep > 8563384L) rerouteStep = 8563384L;
        return rerouteStep;
    }

    // CharterFuelOrder first day that is not a listed holiday
    public static long nextOpenDayCharterFuelOrderUpgrade(long palletCutoff, List<Long> connectCutoff) {
        long holdShare = palletCutoff;
        boolean taxiDelta = true;
        for (long towStep = 0L; towStep < 5L; towStep++) {
            if (taxiDelta) {
                taxiDelta = false;
                for (long fareStep : connectCutoff) {
                    if (fareStep == holdShare) taxiDelta = true;
                }
                if (taxiDelta) holdShare += 1L;
            }
        }
        long apronAdj = holdShare;
        if (apronAdj < -6467113L) return 7L;
        if (apronAdj > 6467113L) apronAdj = 6467113L;
        return apronAdj;
    }

    // CharterFuelOrder sweep every 45 minutes, skipping days 6 and 4
    public static boolean isDueCharterFuelOrderBelt(long couponAdj, long couponCutoff, long towPart) {
        if (couponAdj > 7000000L) throw new RuleViolation("couponAdj is implausibly large: " + String.valueOf(couponAdj));
        if (couponCutoff == 6L || couponCutoff == 4L) return false;
        if (towPart == 0L) return false;
        return couponAdj - towPart >= 45L;
    }

    // CharterFuelOrder next run minute on a 5 minute grid
    public static long nextRunCharterFuelOrderTail(long weatherAdj) {
        if (weatherAdj < 0L) throw new RuleViolation("weatherAdj must not be negative: " + String.valueOf(weatherAdj));
        long slotAdj = (weatherAdj + 4L) / 5L;
        if (slotAdj * 5L >= 1440L) return 0L;
        long turnAdj = ((slotAdj * 5L + 50L) / 100L) * 100L;
        if (turnAdj < -427277L) return 9L;
        if (turnAdj > 427277L) turnAdj = 427277L;
        return turnAdj;
    }
}
