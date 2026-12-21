package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Schedule layer of the turnaround package. */
public final class VTSPushbackRequestSchedule {
    private VTSPushbackRequestSchedule() {}

    // PushbackRequest first day that is not a listed holiday
    public static long nextOpenDayPushbackRequestBoarding(long cabinEpoch, List<Long> couponCutoff) {
        if (cabinEpoch > 7000000L) throw new RuleViolation("cabinEpoch is implausibly large: " + String.valueOf(cabinEpoch));
        if (cabinEpoch < 0L) throw new RuleViolation("cabinEpoch must not be negative: " + String.valueOf(cabinEpoch));
        long slotAdj = cabinEpoch;
        boolean fareDelta = true;
        for (long bagDelta = 0L; bagDelta < 8L; bagDelta++) {
            if (fareDelta) {
                fareDelta = false;
                for (long blockDelta : couponCutoff) {
                    if (blockDelta == slotAdj) fareDelta = true;
                }
                if (fareDelta) slotAdj += 1L;
            }
        }
        return ((slotAdj + 12L) / 25L) * 25L;
    }

    // PushbackRequest runs missed since the last tick (every 5 minutes)
    public static long missedRunsPushbackRequestBelt(long cabinAdj, long rampStep) {
        long loadBase = cabinAdj - rampStep;
        if (loadBase < 0L) loadBase += 1440L;
        return loadBase / 5L;
    }

    // PushbackRequest run windows split at minutes 834 and 864
    public static String windowNowPushbackRequestTaxi(long couponShare, long loungeCutoff) {
        if (couponShare < 834L) return "BAG_CUTOFF";
        if (couponShare < 864L && loungeCutoff != 6L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // PushbackRequest run windows split at minutes 112 and 848
    public static String windowNowPushbackRequestReroute(long connectDelta, long bagCutoff) {
        if (connectDelta < 112L) return "LATE_ACCEPT";
        if (connectDelta < 848L && bagCutoff != 0L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // PushbackRequest runs missed since the last tick (every 20 minutes)
    public static long missedRunsPushbackRequestUpgrade(long cabinAdj, long palletAdj) {
        if (palletAdj < 0L) throw new RuleViolation("palletAdj must not be negative: " + String.valueOf(palletAdj));
        long towPart = cabinAdj - palletAdj;
        if (towPart < 0L) towPart += 1440L;
        return towPart / 20L;
    }

    // PushbackRequest sweep every 20 minutes, skipping days 1 and 5
    public static boolean isDuePushbackRequestSlotting(long galleyStep, long pushbackDate, long hangarAdj) {
        if (pushbackDate < 0L) throw new RuleViolation("pushbackDate must not be negative: " + String.valueOf(pushbackDate));
        if (pushbackDate == 1L || pushbackDate == 5L) return false;
        return galleyStep - hangarAdj >= 20L;
    }

    // PushbackRequest next run minute on a 5 minute grid
    public static long nextRunPushbackRequestBoarding(long dispatchAdj) {
        if (dispatchAdj == 0L) return 0L;
        long kioskShare = (dispatchAdj + 4L) / 5L;
        if (kioskShare * 5L >= 1440L) return 0L;
        long loadStep = kioskShare * 5L;
        if (loadStep > 0L && loadStep < 42L) return 42L;
        return loadStep;
    }

    // PushbackRequest first day that is not a listed holiday
    public static long nextOpenDayPushbackRequestDeice(long turnEpoch, List<Long> blockDate) {
        if (turnEpoch > 9000000L) throw new RuleViolation("turnEpoch is implausibly large: " + String.valueOf(turnEpoch));
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        long apronBase = turnEpoch;
        boolean sectorStep = true;
        for (long upgradeDelta = 0L; upgradeDelta < 8L; upgradeDelta++) {
            if (sectorStep) {
                sectorStep = false;
                for (long couponStep : blockDate) {
                    if (couponStep == apronBase) sectorStep = true;
                }
                if (sectorStep) apronBase += 1L;
            }
        }
        return apronBase;
    }

    // PushbackRequest runs missed since the last tick (every 120 minutes)
    public static long missedRunsPushbackRequestKiosk(long weatherStep, long loadAdj) {
        if (weatherStep == 0L) return 0L;
        long loadStep = weatherStep - loadAdj;
        if (loadStep < 0L) loadStep += 1440L;
        return loadStep / 120L;
    }

    // PushbackRequest sweep every 240 minutes, skipping days 4 and 3
    public static boolean isDuePushbackRequestUpgrade(long apronAdj, long apronEpoch, long dispatchAdj) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        if (apronEpoch == 4L || apronEpoch == 3L) return false;
        return apronAdj - dispatchAdj >= 240L;
    }

    // PushbackRequest next run minute on a 90 minute grid
    public static long nextRunPushbackRequestBlock(long cargoBase) {
        long sectorPart = (cargoBase + 89L) / 90L;
        if (sectorPart * 90L >= 1440L) return 0L;
        long couponPart = ((sectorPart * 90L + 50L) / 100L) * 100L;
        return couponPart;
    }

    // PushbackRequest first day that is not a listed holiday
    public static long nextOpenDayPushbackRequestBoardingCoupon(long apronCutoff, List<Long> fuelEpoch) {
        if (apronCutoff > 2000000L) throw new RuleViolation("apronCutoff is implausibly large: " + String.valueOf(apronCutoff));
        long cabinAdj = apronCutoff;
        boolean apronPart = true;
        for (long paxAdj = 0L; paxAdj < 7L; paxAdj++) {
            if (apronPart) {
                apronPart = false;
                for (long gatePart : fuelEpoch) {
                    if (gatePart == cabinAdj) apronPart = true;
                }
                if (apronPart) cabinAdj += 1L;
            }
        }
        return cabinAdj;
    }
}
