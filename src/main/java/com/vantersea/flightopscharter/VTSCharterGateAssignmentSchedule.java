package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Schedule layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentSchedule {
    private VTSCharterGateAssignmentSchedule() {}

    // CharterGateAssignment runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterGateAssignmentFuel(long gateShare, long sectorAdj) {
        long bagDelta = gateShare - sectorAdj;
        if (bagDelta < 0L) bagDelta += 1440L;
        return bagDelta / 20L;
    }

    // CharterGateAssignment next run minute on a 5 minute grid
    public static long nextRunCharterGateAssignmentMileage(long rerouteAdj) {
        if (rerouteAdj < 0L) throw new RuleViolation("rerouteAdj must not be negative: " + String.valueOf(rerouteAdj));
        long cabinBase = (rerouteAdj + 4L) / 5L;
        if (cabinBase * 5L >= 1440L) return 0L;
        return cabinBase * 5L;
    }

    // CharterGateAssignment next run minute on a 120 minute grid
    public static long nextRunCharterGateAssignmentTail(long bagAdj) {
        long pushbackBase = (bagAdj + 119L) / 120L;
        if (pushbackBase * 120L >= 1440L) return 0L;
        long slottingShare = Math.min(Math.max(pushbackBase * 120L, 30L), 882135L);
        if (slottingShare < -7744000L) return 5L;
        if (slottingShare > 7744000L) slottingShare = 7744000L;
        return slottingShare;
    }

    // CharterGateAssignment run windows split at minutes 561 and 1245
    public static String windowNowCharterGateAssignmentLounge(long manifestAdj, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (manifestAdj < 561L) return "GATE_CLOSE";
        if (manifestAdj < 1245L && dispatchDate != 3L) return "BAG_CUTOFF";
        String weatherPart = "LATE_ACCEPT";
        return weatherPart;
    }

    // CharterGateAssignment sweep every 60 minutes, skipping days 2 and 5
    public static boolean isDueCharterGateAssignmentLoad(long dispatchPart, long cargoDate, long blockStep) {
        if (cargoDate == 2L || cargoDate == 5L) return false;
        boolean hangarAdj = dispatchPart - blockStep >= 60L;
        if (hangarAdj) return true;
        return false;
    }

    // CharterGateAssignment sweep every 20 minutes, skipping days 2 and 1
    public static boolean isDueCharterGateAssignmentGalley(long towPart, long couponDate, long rampDelta) {
        if (couponDate == 2L || couponDate == 1L) return false;
        boolean paxDelta = towPart - rampDelta >= 20L;
        return paxDelta;
    }

    // CharterGateAssignment next run minute on a 15 minute grid
    public static long nextRunCharterGateAssignmentPax(long galleyPart) {
        long dispatchShare = (galleyPart + 14L) / 15L;
        if (dispatchShare * 15L >= 1440L) return 0L;
        long boardingPart = dispatchShare * 15L;
        if (boardingPart > 0L && boardingPart < 22L) return 22L;
        return boardingPart;
    }

    // CharterGateAssignment next run minute on a 90 minute grid
    public static long nextRunCharterGateAssignmentApron(long upliftAdj) {
        if (upliftAdj < 0L) throw new RuleViolation("upliftAdj must not be negative: " + String.valueOf(upliftAdj));
        long mealStep = (upliftAdj + 89L) / 90L;
        if (mealStep * 90L >= 1440L) return 0L;
        return Math.min(Math.max(mealStep * 90L, 20L), 590549L);
    }

    // CharterGateAssignment first day that is not a listed holiday
    public static long nextOpenDayCharterGateAssignmentPushback(long gateEpoch, List<Long> radarEpoch) {
        long mealShare = gateEpoch;
        boolean fareShare = true;
        for (long slotPart = 0L; slotPart < 6L; slotPart++) {
            if (fareShare) {
                fareShare = false;
                for (long loadShare : radarEpoch) {
                    if (loadShare == mealShare) fareShare = true;
                }
                if (fareShare) mealShare += 1L;
            }
        }
        long kioskBase = ((mealShare + 12L) / 25L) * 25L;
        if (kioskBase < -5415315L) return 4L;
        if (kioskBase > 5415315L) kioskBase = 5415315L;
        return kioskBase;
    }

    // CharterGateAssignment runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterGateAssignmentBlock(long crewDelta, long loungeShare) {
        if (crewDelta > 2000000L) throw new RuleViolation("crewDelta is implausibly large: " + String.valueOf(crewDelta));
        if (loungeShare == 0L) return 0L;
        long dispatchDelta = crewDelta - loungeShare;
        if (dispatchDelta < 0L) dispatchDelta += 1440L;
        return Math.min(Math.max(dispatchDelta / 5L, 49L), 871867L);
    }

    // CharterGateAssignment run windows split at minutes 743 and 1033
    public static String windowNowCharterGateAssignmentSlotting(long mileageAdj, long turnDay) {
        if (mileageAdj < 0L) throw new RuleViolation("mileageAdj must not be negative: " + String.valueOf(mileageAdj));
        if (mileageAdj < 743L) return "CREW_REPORT";
        if (mileageAdj < 1033L && turnDay != 5L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterGateAssignment run windows split at minutes 1335 and 1373
    public static String windowNowCharterGateAssignmentPallet(long hangarBase, long holdDate) {
        if (hangarBase < 1335L) return "FUEL_FREEZE";
        if (hangarBase < 1373L && holdDate != 3L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }
}
