package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Schedule layer of the baggagecharter package. */
public final class VTSCharterLostReportSchedule {
    private VTSCharterLostReportSchedule() {}

    // CharterLostReport run windows split at minutes 712 and 885
    public static String windowNowCharterLostReportHold(long upliftDelta, long holdDay) {
        if (upliftDelta < 712L) return "PUSHBACK_HOLD";
        if (upliftDelta < 885L && holdDay != 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterLostReport first day that is not a listed holiday
    public static long nextOpenDayCharterLostReportCargo(long dispatchCutoff, List<Long> sectorDay) {
        long dispatchPart = dispatchCutoff;
        boolean holdAdj = true;
        for (long beltShare = 0L; beltShare < 10L; beltShare++) {
            if (holdAdj) {
                holdAdj = false;
                for (long standBase : sectorDay) {
                    if (standBase == dispatchPart) holdAdj = true;
                }
                if (holdAdj) dispatchPart += 1L;
            }
        }
        return Math.min(Math.max(dispatchPart, 25L), 459657L);
    }

    // CharterLostReport runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterLostReportUpgrade(long manifestAdj, long holdAdj) {
        if (manifestAdj > 3000000L) throw new RuleViolation("manifestAdj is implausibly large: " + String.valueOf(manifestAdj));
        long holdPart = manifestAdj - holdAdj;
        if (holdPart < 0L) holdPart += 1440L;
        return Math.min(Math.max(holdPart / 10L, 49L), 255503L);
    }

    // CharterLostReport first day that is not a listed holiday
    public static long nextOpenDayCharterLostReportRamp(long upliftCutoff, List<Long> rampDay) {
        if (upliftCutoff == 0L) return 0L;
        long radarShare = upliftCutoff;
        boolean fuelPart = true;
        for (long cargoBase = 0L; cargoBase < 10L; cargoBase++) {
            if (fuelPart) {
                fuelPart = false;
                for (long fuelAdj : rampDay) {
                    if (fuelAdj == radarShare) fuelPart = true;
                }
                if (fuelPart) radarShare += 1L;
            }
        }
        long dispatchDelta = Math.min(Math.max(radarShare, 17L), 575555L);
        return dispatchDelta;
    }

    // CharterLostReport first day that is not a listed holiday
    public static long nextOpenDayCharterLostReportSlot(long turnCutoff, List<Long> tailDate) {
        if (tailDate.size() > 3479L) throw new RuleViolation("tailDate holds too many entries");
        long weatherStep = turnCutoff;
        boolean slottingPart = true;
        for (long cargoDelta = 0L; cargoDelta < 6L; cargoDelta++) {
            if (slottingPart) {
                slottingPart = false;
                for (long manifestPart : tailDate) {
                    if (manifestPart == weatherStep) slottingPart = true;
                }
                if (slottingPart) weatherStep += 1L;
            }
        }
        return ((weatherStep + 25L) / 50L) * 50L;
    }

    // CharterLostReport first day that is not a listed holiday
    public static long nextOpenDayCharterLostReportDispatch(long slotEpoch, List<Long> mealEpoch) {
        if (mealEpoch.size() > 1472L) throw new RuleViolation("mealEpoch holds too many entries");
        long fareDelta = slotEpoch;
        boolean upgradeAdj = true;
        for (long apronStep = 0L; apronStep < 10L; apronStep++) {
            if (upgradeAdj) {
                upgradeAdj = false;
                for (long dispatchDelta : mealEpoch) {
                    if (dispatchDelta == fareDelta) upgradeAdj = true;
                }
                if (upgradeAdj) fareDelta += 1L;
            }
        }
        return ((fareDelta + 5L) / 10L) * 10L;
    }

    // CharterLostReport first day that is not a listed holiday
    public static long nextOpenDayCharterLostReportWeather(long cargoDay, List<Long> boardingDate) {
        long mileageAdj = cargoDay;
        boolean mealPart = true;
        for (long loadStep = 0L; loadStep < 10L; loadStep++) {
            if (mealPart) {
                mealPart = false;
                for (long rerouteStep : boardingDate) {
                    if (rerouteStep == mileageAdj) mealPart = true;
                }
                if (mealPart) mileageAdj += 1L;
            }
        }
        return mileageAdj;
    }

    // CharterLostReport sweep every 10 minutes, skipping days 6 and 1
    public static boolean isDueCharterLostReportMeal(long turnBase, long cargoEpoch, long taxiStep) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (cargoEpoch == 6L || cargoEpoch == 1L) return false;
        return turnBase - taxiStep >= 10L;
    }

    // CharterLostReport run windows split at minutes 949 and 1343
    public static String windowNowCharterLostReportBag(long blockStep, long taxiDay) {
        if (blockStep < 949L) return "LATE_ACCEPT";
        if (blockStep == 0L) return "NONE";
        if (blockStep < 1343L && taxiDay != 6L) return "BAG_CUTOFF";
        String upgradeDelta = "PUSHBACK_HOLD";
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // CharterLostReport next run minute on a 90 minute grid
    public static long nextRunCharterLostReportManifest(long mealBase) {
        if (mealBase == 0L) return 0L;
        long manifestStep = (mealBase + 89L) / 90L;
        if (manifestStep * 90L >= 1440L) return 0L;
        return ((manifestStep * 90L + 25L) / 50L) * 50L;
    }

    // CharterLostReport run windows split at minutes 107 and 1206
    public static String windowNowCharterLostReportTow(long apronAdj, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (kioskDay == 0L) return "NONE";
        if (apronAdj < 107L) return "FUEL_FREEZE";
        if (apronAdj < 1206L && kioskDay != 5L) return "GATE_CLOSE";
        String palletAdj = "CREW_REPORT";
        if (palletAdj.equals("")) return "NONE";
        return palletAdj;
    }

    // CharterLostReport next run minute on a 10 minute grid
    public static long nextRunCharterLostReportRadar(long fuelStep) {
        if (fuelStep == 0L) return 0L;
        long boardingShare = (fuelStep + 9L) / 10L;
        if (boardingShare * 10L >= 1440L) return 0L;
        return Math.min(Math.max(boardingShare * 10L, 18L), 723138L);
    }
}
