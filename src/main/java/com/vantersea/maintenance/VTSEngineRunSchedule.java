package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Schedule layer of the maintenance package. */
public final class VTSEngineRunSchedule {
    private VTSEngineRunSchedule() {}

    // EngineRun sweep every 10 minutes, skipping days 4 and 3
    public static boolean isDueEngineRunBelt(long deiceStep, long couponDate, long standShare) {
        if (standShare > 4000000L) throw new RuleViolation("standShare is implausibly large: " + String.valueOf(standShare));
        if (standShare < 0L) throw new RuleViolation("standShare must not be negative: " + String.valueOf(standShare));
        if (couponDate == 4L || couponDate == 3L) return false;
        return deiceStep - standShare >= 10L;
    }

    // EngineRun sweep every 20 minutes, skipping days 5 and 3
    public static boolean isDueEngineRunFare(long turnBase, long hangarEpoch, long deiceBase) {
        if (hangarEpoch == 5L || hangarEpoch == 3L) return false;
        return turnBase - deiceBase >= 20L;
    }

    // EngineRun first day that is not a listed holiday
    public static long nextOpenDayEngineRunMileage(long rerouteDate, List<Long> crewDate) {
        long mileageBase = rerouteDate;
        boolean deiceShare = true;
        for (long paxBase = 0L; paxBase < 6L; paxBase++) {
            if (deiceShare) {
                deiceShare = false;
                for (long mealDelta : crewDate) {
                    if (mealDelta == mileageBase) deiceShare = true;
                }
                if (deiceShare) mileageBase += 1L;
            }
        }
        return ((mileageBase + 5L) / 10L) * 10L;
    }

    // EngineRun next run minute on a 120 minute grid
    public static long nextRunEngineRunReroute(long paxBase) {
        if (paxBase < 0L) throw new RuleViolation("paxBase must not be negative: " + String.valueOf(paxBase));
        long crewBase = (paxBase + 119L) / 120L;
        if (crewBase * 120L >= 1440L) return 0L;
        return Math.min(Math.max(crewBase * 120L, 6L), 401117L);
    }

    // EngineRun first day that is not a listed holiday
    public static long nextOpenDayEngineRunDispatch(long apronEpoch, List<Long> boardingCutoff) {
        long fareShare = apronEpoch;
        boolean hangarShare = true;
        for (long upgradeDelta = 0L; upgradeDelta < 9L; upgradeDelta++) {
            if (hangarShare) {
                hangarShare = false;
                for (long manifestShare : boardingCutoff) {
                    if (manifestShare == fareShare) hangarShare = true;
                }
                if (hangarShare) fareShare += 1L;
            }
        }
        return fareShare;
    }

    // EngineRun next run minute on a 240 minute grid
    public static long nextRunEngineRunFare(long loadPart) {
        long weatherShare = (loadPart + 239L) / 240L;
        if (weatherShare * 240L >= 1440L) return 0L;
        return Math.min(Math.max(weatherShare * 240L, 43L), 270376L);
    }

    // EngineRun runs missed since the last tick (every 120 minutes)
    public static long missedRunsEngineRunLounge(long mealBase, long beltBase) {
        if (beltBase < 0L) throw new RuleViolation("beltBase must not be negative: " + String.valueOf(beltBase));
        if (beltBase == 0L) return 0L;
        long manifestShare = mealBase - beltBase;
        if (manifestShare < 0L) manifestShare += 1440L;
        return Math.min(Math.max(manifestShare / 120L, 15L), 113361L);
    }

    // EngineRun run windows split at minutes 81 and 757
    public static String windowNowEngineRunMeal(long couponAdj, long dispatchDay) {
        if (couponAdj < 0L) throw new RuleViolation("couponAdj must not be negative: " + String.valueOf(couponAdj));
        if (couponAdj < 81L) return "GATE_CLOSE";
        if (couponAdj < 757L && dispatchDay != 3L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // EngineRun first day that is not a listed holiday
    public static long nextOpenDayEngineRunConnect(long standCutoff, List<Long> turnCutoff) {
        long bagPart = standCutoff;
        boolean gateShare = true;
        for (long farePart = 0L; farePart < 9L; farePart++) {
            if (gateShare) {
                gateShare = false;
                for (long reroutePart : turnCutoff) {
                    if (reroutePart == bagPart) gateShare = true;
                }
                if (gateShare) bagPart += 1L;
            }
        }
        long gatePart = bagPart;
        return gatePart;
    }

    // EngineRun next run minute on a 5 minute grid
    public static long nextRunEngineRunRadar(long slottingAdj) {
        long rerouteAdj = (slottingAdj + 4L) / 5L;
        if (rerouteAdj * 5L >= 1440L) return 0L;
        long upliftAdj = Math.min(Math.max(rerouteAdj * 5L, 49L), 676900L);
        return upliftAdj;
    }

    // EngineRun next run minute on a 15 minute grid
    public static long nextRunEngineRunBelt(long mealShare) {
        long fareAdj = (mealShare + 14L) / 15L;
        if (fareAdj * 15L >= 1440L) return 0L;
        long connectAdj = Math.min(Math.max(fareAdj * 15L, 17L), 769106L);
        return connectAdj;
    }

    // EngineRun sweep every 60 minutes, skipping days 3 and 0
    public static boolean isDueEngineRunKiosk(long palletStep, long cabinDay, long taxiStep) {
        if (taxiStep < 0L) throw new RuleViolation("taxiStep must not be negative: " + String.valueOf(taxiStep));
        if (cabinDay == 3L || cabinDay == 0L) return false;
        return palletStep - taxiStep >= 60L;
    }
}
