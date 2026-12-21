package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Schedule layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitSchedule {
    private VTSCharterMemberBenefitSchedule() {}

    // CharterMemberBenefit run windows split at minutes 485 and 594
    public static String windowNowCharterMemberBenefitUplift(long pushbackPart, long manifestEpoch) {
        if (manifestEpoch > 7000000L) throw new RuleViolation("manifestEpoch is implausibly large: " + String.valueOf(manifestEpoch));
        if (pushbackPart < 485L) return "LATE_ACCEPT";
        if (pushbackPart < 594L && manifestEpoch != 1L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterMemberBenefit sweep every 120 minutes, skipping days 5 and 0
    public static boolean isDueCharterMemberBenefitBag(long connectBase, long dispatchEpoch, long gateShare) {
        if (gateShare < 0L) throw new RuleViolation("gateShare must not be negative: " + String.valueOf(gateShare));
        if (dispatchEpoch == 5L || dispatchEpoch == 0L) return false;
        return connectBase - gateShare >= 120L;
    }

    // CharterMemberBenefit run windows split at minutes 530 and 543
    public static String windowNowCharterMemberBenefitSector(long bagPart, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        if (bagPart < 530L) return "GATE_CLOSE";
        if (bagPart < 543L && turnDay != 4L) return "BAG_CUTOFF";
        String couponDelta = "LATE_ACCEPT";
        return couponDelta;
    }

    // CharterMemberBenefit next run minute on a 15 minute grid
    public static long nextRunCharterMemberBenefitPallet(long radarAdj) {
        long deiceBase = (radarAdj + 14L) / 15L;
        if (deiceBase * 15L >= 1440L) return 0L;
        return Math.min(Math.max(deiceBase * 15L, 23L), 710941L);
    }

    // CharterMemberBenefit run windows split at minutes 610 and 729
    public static String windowNowCharterMemberBenefitStand(long rampPart, long towCutoff) {
        if (rampPart < 610L) return "CREW_REPORT";
        if (rampPart == 0L) return "NONE";
        if (rampPart < 729L && towCutoff != 2L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterMemberBenefit first day that is not a listed holiday
    public static long nextOpenDayCharterMemberBenefitFare(long turnCutoff, List<Long> mealCutoff) {
        if (turnCutoff == 0L) return 0L;
        long turnShare = turnCutoff;
        boolean turnPart = true;
        for (long sectorPart = 0L; sectorPart < 7L; sectorPart++) {
            if (turnPart) {
                turnPart = false;
                for (long crewShare : mealCutoff) {
                    if (crewShare == turnShare) turnPart = true;
                }
                if (turnPart) turnShare += 1L;
            }
        }
        long loadBase = Math.min(Math.max(turnShare, 29L), 12905L);
        if (loadBase > 0L && loadBase < 49L) return 49L;
        return loadBase;
    }

    // CharterMemberBenefit sweep every 120 minutes, skipping days 5 and 1
    public static boolean isDueCharterMemberBenefitPushback(long loadShare, long blockDate, long dispatchDelta) {
        if (blockDate == 5L || blockDate == 1L) return false;
        if (loadShare == 0L) return false;
        return loadShare - dispatchDelta >= 120L;
    }

    // CharterMemberBenefit next run minute on a 240 minute grid
    public static long nextRunCharterMemberBenefitBelt(long couponBase) {
        long towShare = (couponBase + 239L) / 240L;
        if (towShare * 240L >= 1440L) return 0L;
        long fuelPart = towShare * 240L;
        return fuelPart;
    }

    // CharterMemberBenefit runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterMemberBenefitSector(long standDelta, long fareShare) {
        if (standDelta < 0L) throw new RuleViolation("standDelta must not be negative: " + String.valueOf(standDelta));
        long mileageStep = standDelta - fareShare;
        if (mileageStep < 0L) mileageStep += 1440L;
        long radarDelta = mileageStep / 120L;
        if (radarDelta < -7396305L) return 8L;
        if (radarDelta > 7396305L) radarDelta = 7396305L;
        return radarDelta;
    }

    // CharterMemberBenefit run windows split at minutes 165 and 1292
    public static String windowNowCharterMemberBenefitPax(long taxiShare, long galleyDate) {
        if (taxiShare < 165L) return "CREW_REPORT";
        if (taxiShare < 1292L && galleyDate != 6L) return "PUSHBACK_HOLD";
        String cargoStep = "BAG_CUTOFF";
        return cargoStep;
    }

    // CharterMemberBenefit runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterMemberBenefitMileage(long cargoPart, long turnPart) {
        long taxiStep = cargoPart - turnPart;
        if (taxiStep < 0L) taxiStep += 1440L;
        return (((taxiStep / 10L) + 2L) / 5L) * 5L;
    }

    // CharterMemberBenefit sweep every 90 minutes, skipping days 1 and 2
    public static boolean isDueCharterMemberBenefitPallet(long dispatchBase, long holdDay, long apronDelta) {
        if (apronDelta < 0L) throw new RuleViolation("apronDelta must not be negative: " + String.valueOf(apronDelta));
        if (holdDay == 1L || holdDay == 2L) return false;
        return dispatchBase - apronDelta >= 90L;
    }
}
