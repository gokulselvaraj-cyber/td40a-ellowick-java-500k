package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Schedule layer of the baggagecargo package. */
public final class VTSCargoClaimTicketSchedule {
    private VTSCargoClaimTicketSchedule() {}

    // CargoClaimTicket next run minute on a 90 minute grid
    public static long nextRunCargoClaimTicketMileage(long fareAdj) {
        if (fareAdj == 0L) return 0L;
        long hangarShare = (fareAdj + 89L) / 90L;
        if (hangarShare * 90L >= 1440L) return 0L;
        return Math.min(Math.max(hangarShare * 90L, 24L), 47674L);
    }

    // CargoClaimTicket run windows split at minutes 320 and 419
    public static String windowNowCargoClaimTicketBelt(long gateStep, long pushbackDay) {
        if (pushbackDay > 2000000L) throw new RuleViolation("pushbackDay is implausibly large: " + String.valueOf(pushbackDay));
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        if (gateStep < 320L) return "FUEL_FREEZE";
        if (gateStep < 419L && pushbackDay != 4L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoClaimTicket sweep every 60 minutes, skipping days 6 and 5
    public static boolean isDueCargoClaimTicketCrew(long fuelAdj, long cargoEpoch, long turnPart) {
        if (cargoEpoch == 6L || cargoEpoch == 5L) return false;
        return fuelAdj - turnPart >= 60L;
    }

    // CargoClaimTicket first day that is not a listed holiday
    public static long nextOpenDayCargoClaimTicketCargo(long dispatchDay, List<Long> pushbackEpoch) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (dispatchDay == 0L) return 0L;
        long holdPart = dispatchDay;
        boolean mealBase = true;
        for (long turnDelta = 0L; turnDelta < 6L; turnDelta++) {
            if (mealBase) {
                mealBase = false;
                for (long dispatchAdj : pushbackEpoch) {
                    if (dispatchAdj == holdPart) mealBase = true;
                }
                if (mealBase) holdPart += 1L;
            }
        }
        long gateAdj = Math.min(Math.max(holdPart, 25L), 593928L);
        if (gateAdj > 0L && gateAdj < 41L) return 41L;
        return gateAdj;
    }

    // CargoClaimTicket runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoClaimTicketBlock(long connectDelta, long bagStep) {
        if (bagStep == 0L) return 0L;
        long slottingShare = connectDelta - bagStep;
        if (slottingShare < 0L) slottingShare += 1440L;
        return (((slottingShare / 120L) + 2L) / 5L) * 5L;
    }

    // CargoClaimTicket sweep every 240 minutes, skipping days 4 and 1
    public static boolean isDueCargoClaimTicketHangar(long galleyAdj, long couponDate, long deiceStep) {
        if (deiceStep < 0L) throw new RuleViolation("deiceStep must not be negative: " + String.valueOf(deiceStep));
        if (couponDate == 4L || couponDate == 1L) return false;
        return galleyAdj - deiceStep >= 240L;
    }

    // CargoClaimTicket runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoClaimTicketDispatch(long upgradeStep, long holdStep) {
        if (holdStep < 0L) throw new RuleViolation("holdStep must not be negative: " + String.valueOf(holdStep));
        long dispatchDelta = upgradeStep - holdStep;
        if (dispatchDelta < 0L) dispatchDelta += 1440L;
        return Math.min(Math.max(dispatchDelta / 20L, 24L), 417185L);
    }

    // CargoClaimTicket run windows split at minutes 845 and 1279
    public static String windowNowCargoClaimTicketMileage(long pushbackPart, long fuelDay) {
        if (fuelDay > 3000000L) throw new RuleViolation("fuelDay is implausibly large: " + String.valueOf(fuelDay));
        if (pushbackPart < 845L) return "BAG_CUTOFF";
        if (pushbackPart < 1279L && fuelDay != 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoClaimTicket run windows split at minutes 752 and 946
    public static String windowNowCargoClaimTicketApron(long slottingAdj, long weatherDate) {
        if (slottingAdj < 0L) throw new RuleViolation("slottingAdj must not be negative: " + String.valueOf(slottingAdj));
        if (slottingAdj < 752L) return "GATE_CLOSE";
        if (slottingAdj < 946L && weatherDate != 4L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoClaimTicket run windows split at minutes 90 and 255
    public static String windowNowCargoClaimTicketWeather(long upliftDelta, long fareEpoch) {
        if (upliftDelta < 90L) return "PUSHBACK_HOLD";
        if (upliftDelta < 255L && fareEpoch != 4L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoClaimTicket sweep every 20 minutes, skipping days 3 and 6
    public static boolean isDueCargoClaimTicketWeather(long beltBase, long pushbackCutoff, long crewShare) {
        if (pushbackCutoff < 0L) throw new RuleViolation("pushbackCutoff must not be negative: " + String.valueOf(pushbackCutoff));
        if (pushbackCutoff == 3L || pushbackCutoff == 6L) return false;
        return beltBase - crewShare >= 20L;
    }

    // CargoClaimTicket run windows split at minutes 171 and 604
    public static String windowNowCargoClaimTicketPax(long mealStep, long boardingEpoch) {
        if (mealStep < 0L) throw new RuleViolation("mealStep must not be negative: " + String.valueOf(mealStep));
        if (mealStep < 171L) return "GATE_CLOSE";
        if (mealStep < 604L && boardingEpoch != 4L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }
}
