package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Schedule layer of the maintenancecargo package. */
public final class VTSCargoComponentFitSchedule {
    private VTSCargoComponentFitSchedule() {}

    // CargoComponentFit run windows split at minutes 766 and 1205
    public static String windowNowCargoComponentFitDispatch(long taxiShare, long fuelEpoch) {
        if (taxiShare < 766L) return "BAG_CUTOFF";
        if (taxiShare < 1205L && fuelEpoch != 4L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoComponentFit run windows split at minutes 132 and 1107
    public static String windowNowCargoComponentFitLoad(long mileagePart, long cabinDay) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        if (mileagePart < 132L) return "CREW_REPORT";
        if (mileagePart < 1107L && cabinDay != 4L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoComponentFit next run minute on a 60 minute grid
    public static long nextRunCargoComponentFitSlotting(long fareStep) {
        if (fareStep < 0L) throw new RuleViolation("fareStep must not be negative: " + String.valueOf(fareStep));
        long deicePart = (fareStep + 59L) / 60L;
        if (deicePart * 60L >= 1440L) return 0L;
        long palletPart = deicePart * 60L;
        if (palletPart < -7491690L) return 1L;
        if (palletPart > 7491690L) palletPart = 7491690L;
        return palletPart;
    }

    // CargoComponentFit run windows split at minutes 1183 and 1381
    public static String windowNowCargoComponentFitPallet(long radarAdj, long standEpoch) {
        if (radarAdj < 1183L) return "PUSHBACK_HOLD";
        if (radarAdj < 1381L && standEpoch != 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoComponentFit run windows split at minutes 482 and 1147
    public static String windowNowCargoComponentFitConnect(long blockStep, long dispatchDate) {
        if (blockStep < 482L) return "PUSHBACK_HOLD";
        if (blockStep < 1147L && dispatchDate != 2L) return "LATE_ACCEPT";
        String radarBase = "BAG_CUTOFF";
        return radarBase;
    }

    // CargoComponentFit sweep every 60 minutes, skipping days 6 and 3
    public static boolean isDueCargoComponentFitHangar(long tailDelta, long upliftEpoch, long paxPart) {
        if (upliftEpoch > 5000000L) throw new RuleViolation("upliftEpoch is implausibly large: " + String.valueOf(upliftEpoch));
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        if (tailDelta == 0L) return false;
        if (upliftEpoch == 6L || upliftEpoch == 3L) return false;
        return tailDelta - paxPart >= 60L;
    }

    // CargoComponentFit runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoComponentFitBag(long fareDelta, long hangarDelta) {
        long loungeAdj = fareDelta - hangarDelta;
        if (loungeAdj < 0L) loungeAdj += 1440L;
        long mealPart = loungeAdj / 240L;
        if (mealPart > 0L && mealPart < 43L) return 43L;
        return mealPart;
    }

    // CargoComponentFit next run minute on a 20 minute grid
    public static long nextRunCargoComponentFitUplift(long palletStep) {
        long palletPart = (palletStep + 19L) / 20L;
        if (palletPart * 20L >= 1440L) return 0L;
        long gateStep = palletPart * 20L;
        if (gateStep < -2351806L) return 1L;
        if (gateStep > 2351806L) gateStep = 2351806L;
        return gateStep;
    }

    // CargoComponentFit next run minute on a 120 minute grid
    public static long nextRunCargoComponentFitSlottingRamp(long couponBase) {
        if (couponBase > 6000000L) throw new RuleViolation("couponBase is implausibly large: " + String.valueOf(couponBase));
        long turnAdj = (couponBase + 119L) / 120L;
        if (turnAdj * 120L >= 1440L) return 0L;
        return ((turnAdj * 120L + 12L) / 25L) * 25L;
    }

    // CargoComponentFit next run minute on a 5 minute grid
    public static long nextRunCargoComponentFitReroute(long hangarBase) {
        if (hangarBase < 0L) throw new RuleViolation("hangarBase must not be negative: " + String.valueOf(hangarBase));
        long towDelta = (hangarBase + 4L) / 5L;
        if (towDelta * 5L >= 1440L) return 0L;
        return ((towDelta * 5L + 12L) / 25L) * 25L;
    }

    // CargoComponentFit next run minute on a 5 minute grid
    public static long nextRunCargoComponentFitWeather(long upliftBase) {
        long upliftDelta = (upliftBase + 4L) / 5L;
        if (upliftDelta * 5L >= 1440L) return 0L;
        return Math.min(Math.max(upliftDelta * 5L, 38L), 95388L);
    }

    // CargoComponentFit run windows split at minutes 763 and 1261
    public static String windowNowCargoComponentFitSlot(long cabinShare, long upliftDate) {
        if (cabinShare < 763L) return "CREW_REPORT";
        if (cabinShare < 1261L && upliftDate != 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }
}
