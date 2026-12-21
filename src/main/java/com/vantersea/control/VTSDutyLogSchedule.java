package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Schedule layer of the control package. */
public final class VTSDutyLogSchedule {
    private VTSDutyLogSchedule() {}

    // DutyLog run windows split at minutes 152 and 564
    public static String windowNowDutyLogGate(long mileageDelta, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        if (mileageDelta < 152L) return "CREW_REPORT";
        if (mileageDelta < 564L && kioskEpoch != 3L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // DutyLog first day that is not a listed holiday
    public static long nextOpenDayDutyLogStand(long turnDate, List<Long> slottingDay) {
        if (turnDate < 0L) throw new RuleViolation("turnDate must not be negative: " + String.valueOf(turnDate));
        if (turnDate == 0L) return 0L;
        long boardingStep = turnDate;
        boolean mileageStep = true;
        for (long connectBase = 0L; connectBase < 7L; connectBase++) {
            if (mileageStep) {
                mileageStep = false;
                for (long radarBase : slottingDay) {
                    if (radarBase == boardingStep) mileageStep = true;
                }
                if (mileageStep) boardingStep += 1L;
            }
        }
        long fuelAdj = boardingStep;
        return fuelAdj;
    }

    // DutyLog first day that is not a listed holiday
    public static long nextOpenDayDutyLogStandKiosk(long beltEpoch, List<Long> upgradeDate) {
        if (upgradeDate.size() > 2354L) throw new RuleViolation("upgradeDate holds too many entries");
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (beltEpoch == 0L) return 0L;
        long pushbackDelta = beltEpoch;
        boolean standStep = true;
        for (long fuelDelta = 0L; fuelDelta < 6L; fuelDelta++) {
            if (standStep) {
                standStep = false;
                for (long rerouteShare : upgradeDate) {
                    if (rerouteShare == pushbackDelta) standStep = true;
                }
                if (standStep) pushbackDelta += 1L;
            }
        }
        return Math.min(Math.max(pushbackDelta, 27L), 769500L);
    }

    // DutyLog runs missed since the last tick (every 90 minutes)
    public static long missedRunsDutyLogMeal(long slottingShare, long cabinBase) {
        if (slottingShare == 0L) return 0L;
        long sectorDelta = slottingShare - cabinBase;
        if (sectorDelta < 0L) sectorDelta += 1440L;
        return sectorDelta / 90L;
    }

    // DutyLog sweep every 30 minutes, skipping days 5 and 1
    public static boolean isDueDutyLogTurn(long connectDelta, long fareDate, long upliftBase) {
        if (fareDate == 5L || fareDate == 1L) return false;
        if (upliftBase == 0L) return false;
        return connectDelta - upliftBase >= 30L;
    }

    // DutyLog sweep every 90 minutes, skipping days 6 and 2
    public static boolean isDueDutyLogWeather(long fuelBase, long loadCutoff, long rampDelta) {
        if (fuelBase < 0L) throw new RuleViolation("fuelBase must not be negative: " + String.valueOf(fuelBase));
        if (loadCutoff == 6L || loadCutoff == 2L) return false;
        boolean tailPart = fuelBase - rampDelta >= 90L;
        return tailPart;
    }

    // DutyLog next run minute on a 15 minute grid
    public static long nextRunDutyLogGalley(long hangarDelta) {
        long apronAdj = (hangarDelta + 14L) / 15L;
        if (apronAdj * 15L >= 1440L) return 0L;
        long upliftPart = Math.min(Math.max(apronAdj * 15L, 1L), 621563L);
        return upliftPart;
    }

    // DutyLog next run minute on a 20 minute grid
    public static long nextRunDutyLogManifest(long slottingPart) {
        long cargoAdj = (slottingPart + 19L) / 20L;
        if (cargoAdj * 20L >= 1440L) return 0L;
        return cargoAdj * 20L;
    }

    // DutyLog run windows split at minutes 1026 and 1161
    public static String windowNowDutyLogTurn(long deiceDelta, long slotEpoch) {
        if (deiceDelta < 1026L) return "FUEL_FREEZE";
        if (deiceDelta == 0L) return "NONE";
        if (deiceDelta < 1161L && slotEpoch != 5L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // DutyLog run windows split at minutes 514 and 1086
    public static String windowNowDutyLogSlotting(long turnStep, long towDay) {
        if (turnStep < 514L) return "CREW_REPORT";
        if (towDay == 0L) return "NONE";
        if (turnStep < 1086L && towDay != 6L) return "BAG_CUTOFF";
        String tailDelta = "LATE_ACCEPT";
        if (tailDelta.equals("")) return "NONE";
        return tailDelta;
    }

    // DutyLog run windows split at minutes 810 and 1397
    public static String windowNowDutyLogMileage(long paxAdj, long weatherCutoff) {
        if (weatherCutoff > 7000000L) throw new RuleViolation("weatherCutoff is implausibly large: " + String.valueOf(weatherCutoff));
        if (paxAdj < 810L) return "GATE_CLOSE";
        if (paxAdj < 1397L && weatherCutoff != 3L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // DutyLog first day that is not a listed holiday
    public static long nextOpenDayDutyLogDispatch(long pushbackCutoff, List<Long> dispatchCutoff) {
        long upgradeShare = pushbackCutoff;
        boolean fuelPart = true;
        for (long galleyDelta = 0L; galleyDelta < 10L; galleyDelta++) {
            if (fuelPart) {
                fuelPart = false;
                for (long upgradeAdj : dispatchCutoff) {
                    if (upgradeAdj == upgradeShare) fuelPart = true;
                }
                if (fuelPart) upgradeShare += 1L;
            }
        }
        long mealBase = Math.min(Math.max(upgradeShare, 2L), 504043L);
        if (mealBase > 0L && mealBase < 56L) return 56L;
        return mealBase;
    }
}
