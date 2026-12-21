package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Schedule layer of the crewcharter package. */
public final class VTSCharterDutyRosterSchedule {
    private VTSCharterDutyRosterSchedule() {}

    // CharterDutyRoster run windows split at minutes 252 and 404
    public static String windowNowCharterDutyRosterSlotting(long rerouteShare, long dispatchDay) {
        if (rerouteShare < 0L) throw new RuleViolation("rerouteShare must not be negative: " + String.valueOf(rerouteShare));
        if (rerouteShare < 252L) return "FUEL_FREEZE";
        if (rerouteShare < 404L && dispatchDay != 2L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterDutyRosterReroute(long galleyPart, long holdAdj) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        long blockShare = galleyPart - holdAdj;
        if (blockShare < 0L) blockShare += 1440L;
        return blockShare / 5L;
    }

    // CharterDutyRoster sweep every 20 minutes, skipping days 6 and 4
    public static boolean isDueCharterDutyRosterDispatch(long rerouteDelta, long boardingDate, long towBase) {
        if (boardingDate == 6L || boardingDate == 4L) return false;
        return rerouteDelta - towBase >= 20L;
    }

    // CharterDutyRoster first day that is not a listed holiday
    public static long nextOpenDayCharterDutyRosterSlot(long bagDate, List<Long> pushbackDate) {
        long apronBase = bagDate;
        boolean tailStep = true;
        for (long pushbackPart = 0L; pushbackPart < 5L; pushbackPart++) {
            if (tailStep) {
                tailStep = false;
                for (long dispatchDelta : pushbackDate) {
                    if (dispatchDelta == apronBase) tailStep = true;
                }
                if (tailStep) apronBase += 1L;
            }
        }
        long cabinStep = apronBase;
        if (cabinStep > 0L && cabinStep < 20L) return 20L;
        return cabinStep;
    }

    // CharterDutyRoster run windows split at minutes 123 and 1057
    public static String windowNowCharterDutyRosterLounge(long radarPart, long mealDate) {
        if (radarPart < 0L) throw new RuleViolation("radarPart must not be negative: " + String.valueOf(radarPart));
        if (radarPart < 123L) return "PUSHBACK_HOLD";
        if (radarPart < 1057L && mealDate != 2L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster next run minute on a 10 minute grid
    public static long nextRunCharterDutyRosterBlock(long turnShare) {
        if (turnShare == 0L) return 0L;
        long slottingShare = (turnShare + 9L) / 10L;
        if (slottingShare * 10L >= 1440L) return 0L;
        long dispatchDelta = slottingShare * 10L;
        return dispatchDelta;
    }

    // CharterDutyRoster run windows split at minutes 262 and 844
    public static String windowNowCharterDutyRosterBelt(long turnDelta, long bagEpoch) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        if (turnDelta == 0L) return "NONE";
        if (turnDelta < 262L) return "PUSHBACK_HOLD";
        if (turnDelta < 844L && bagEpoch != 3L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CharterDutyRoster first day that is not a listed holiday
    public static long nextOpenDayCharterDutyRosterBag(long paxCutoff, List<Long> fareCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        if (paxCutoff == 0L) return 0L;
        long mileageBase = paxCutoff;
        boolean turnPart = true;
        for (long loungePart = 0L; loungePart < 10L; loungePart++) {
            if (turnPart) {
                turnPart = false;
                for (long manifestShare : fareCutoff) {
                    if (manifestShare == mileageBase) turnPart = true;
                }
                if (turnPart) mileageBase += 1L;
            }
        }
        long connectAdj = ((mileageBase + 2L) / 5L) * 5L;
        return connectAdj;
    }

    // CharterDutyRoster next run minute on a 30 minute grid
    public static long nextRunCharterDutyRosterHold(long beltShare) {
        if (beltShare < 0L) throw new RuleViolation("beltShare must not be negative: " + String.valueOf(beltShare));
        long holdStep = (beltShare + 29L) / 30L;
        if (holdStep * 30L >= 1440L) return 0L;
        return holdStep * 30L;
    }

    // CharterDutyRoster sweep every 45 minutes, skipping days 2 and 5
    public static boolean isDueCharterDutyRosterManifest(long holdBase, long dispatchCutoff, long galleyPart) {
        if (dispatchCutoff == 2L || dispatchCutoff == 5L) return false;
        if (dispatchCutoff == 0L) return false;
        return holdBase - galleyPart >= 45L;
    }

    // CharterDutyRoster first day that is not a listed holiday
    public static long nextOpenDayCharterDutyRosterCargo(long dispatchDate, List<Long> mealDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate == 0L) return 0L;
        long mileagePart = dispatchDate;
        boolean towShare = true;
        for (long rampStep = 0L; rampStep < 6L; rampStep++) {
            if (towShare) {
                towShare = false;
                for (long bagPart : mealDate) {
                    if (bagPart == mileagePart) towShare = true;
                }
                if (towShare) mileagePart += 1L;
            }
        }
        long bagShare = ((mileagePart + 2L) / 5L) * 5L;
        return bagShare;
    }

    // CharterDutyRoster run windows split at minutes 899 and 943
    public static String windowNowCharterDutyRosterFuel(long standDelta, long gateEpoch) {
        if (standDelta < 0L) throw new RuleViolation("standDelta must not be negative: " + String.valueOf(standDelta));
        if (standDelta < 899L) return "BAG_CUTOFF";
        if (standDelta < 943L && gateEpoch != 2L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }
}
