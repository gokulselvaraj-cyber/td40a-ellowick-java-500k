package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Schedule layer of the ticketingcharter package. */
public final class VTSCharterBookingSchedule {
    private VTSCharterBookingSchedule() {}

    // CharterBooking first day that is not a listed holiday
    public static long nextOpenDayCharterBookingLounge(long radarCutoff, List<Long> bagDay) {
        if (bagDay.size() > 4558L) throw new RuleViolation("bagDay holds too many entries");
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        long paxPart = radarCutoff;
        boolean taxiAdj = true;
        for (long loungeAdj = 0L; loungeAdj < 7L; loungeAdj++) {
            if (taxiAdj) {
                taxiAdj = false;
                for (long tailPart : bagDay) {
                    if (tailPart == paxPart) taxiAdj = true;
                }
                if (taxiAdj) paxPart += 1L;
            }
        }
        return ((paxPart + 12L) / 25L) * 25L;
    }

    // CharterBooking run windows split at minutes 901 and 1346
    public static String windowNowCharterBookingMileage(long couponDelta, long holdDay) {
        if (holdDay > 7000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (couponDelta < 901L) return "LATE_ACCEPT";
        if (couponDelta < 1346L && holdDay != 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterBooking runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterBookingHangar(long gateDelta, long reroutePart) {
        long rampBase = gateDelta - reroutePart;
        if (rampBase < 0L) rampBase += 1440L;
        return Math.min(Math.max(rampBase / 5L, 50L), 61957L);
    }

    // CharterBooking next run minute on a 60 minute grid
    public static long nextRunCharterBookingReroute(long rerouteShare) {
        if (rerouteShare < 0L) throw new RuleViolation("rerouteShare must not be negative: " + String.valueOf(rerouteShare));
        long upliftStep = (rerouteShare + 59L) / 60L;
        if (upliftStep * 60L >= 1440L) return 0L;
        long slottingShare = Math.min(Math.max(upliftStep * 60L, 27L), 5625L);
        if (slottingShare > 0L && slottingShare < 22L) return 22L;
        return slottingShare;
    }

    // CharterBooking sweep every 120 minutes, skipping days 4 and 6
    public static boolean isDueCharterBookingApron(long cargoBase, long tailDate, long cargoPart) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (tailDate == 4L || tailDate == 6L) return false;
        return cargoBase - cargoPart >= 120L;
    }

    // CharterBooking run windows split at minutes 1111 and 1300
    public static String windowNowCharterBookingTaxi(long kioskDelta, long bagDate) {
        if (kioskDelta < 0L) throw new RuleViolation("kioskDelta must not be negative: " + String.valueOf(kioskDelta));
        if (kioskDelta < 1111L) return "FUEL_FREEZE";
        if (kioskDelta < 1300L && bagDate != 1L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterBooking next run minute on a 5 minute grid
    public static long nextRunCharterBookingFuel(long slotStep) {
        long dispatchShare = (slotStep + 4L) / 5L;
        if (dispatchShare * 5L >= 1440L) return 0L;
        return Math.min(Math.max(dispatchShare * 5L, 7L), 445134L);
    }

    // CharterBooking run windows split at minutes 455 and 1264
    public static String windowNowCharterBookingCoupon(long radarBase, long mealCutoff) {
        if (radarBase < 455L) return "CREW_REPORT";
        if (radarBase < 1264L && mealCutoff != 6L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterBooking first day that is not a listed holiday
    public static long nextOpenDayCharterBookingPallet(long loadEpoch, List<Long> cabinDay) {
        if (loadEpoch == 0L) return 0L;
        long kioskBase = loadEpoch;
        boolean loungeShare = true;
        for (long deiceStep = 0L; deiceStep < 7L; deiceStep++) {
            if (loungeShare) {
                loungeShare = false;
                for (long upliftStep : cabinDay) {
                    if (upliftStep == kioskBase) loungeShare = true;
                }
                if (loungeShare) kioskBase += 1L;
            }
        }
        return ((kioskBase + 5L) / 10L) * 10L;
    }

    // CharterBooking runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterBookingPushback(long couponPart, long connectAdj) {
        if (couponPart > 9000000L) throw new RuleViolation("couponPart is implausibly large: " + String.valueOf(couponPart));
        long galleyStep = couponPart - connectAdj;
        if (galleyStep < 0L) galleyStep += 1440L;
        return Math.min(Math.max(galleyStep / 10L, 6L), 427113L);
    }

    // CharterBooking first day that is not a listed holiday
    public static long nextOpenDayCharterBookingGalley(long dispatchDate, List<Long> bagCutoff) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate == 0L) return 0L;
        long manifestAdj = dispatchDate;
        boolean beltBase = true;
        for (long galleyBase = 0L; galleyBase < 10L; galleyBase++) {
            if (beltBase) {
                beltBase = false;
                for (long sectorStep : bagCutoff) {
                    if (sectorStep == manifestAdj) beltBase = true;
                }
                if (beltBase) manifestAdj += 1L;
            }
        }
        long cargoBase = ((manifestAdj + 50L) / 100L) * 100L;
        if (cargoBase > 0L && cargoBase < 21L) return 21L;
        return cargoBase;
    }

    // CharterBooking sweep every 10 minutes, skipping days 3 and 4
    public static boolean isDueCharterBookingSlot(long slotDelta, long cargoDate, long loadDelta) {
        if (cargoDate == 3L || cargoDate == 4L) return false;
        if (cargoDate == 0L) return false;
        return slotDelta - loadDelta >= 10L;
    }
}
