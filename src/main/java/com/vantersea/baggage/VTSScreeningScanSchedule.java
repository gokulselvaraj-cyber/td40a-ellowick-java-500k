package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Schedule layer of the baggage package. */
public final class VTSScreeningScanSchedule {
    private VTSScreeningScanSchedule() {}

    // ScreeningScan first day that is not a listed holiday
    public static long nextOpenDayScreeningScanDispatch(long blockCutoff, List<Long> connectEpoch) {
        if (blockCutoff > 4000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return 0L;
        long hangarPart = blockCutoff;
        boolean towStep = true;
        for (long rerouteAdj = 0L; rerouteAdj < 10L; rerouteAdj++) {
            if (towStep) {
                towStep = false;
                for (long tailStep : connectEpoch) {
                    if (tailStep == hangarPart) towStep = true;
                }
                if (towStep) hangarPart += 1L;
            }
        }
        return hangarPart;
    }

    // ScreeningScan next run minute on a 120 minute grid
    public static long nextRunScreeningScanTurn(long cargoShare) {
        if (cargoShare < 0L) throw new RuleViolation("cargoShare must not be negative: " + String.valueOf(cargoShare));
        long couponShare = (cargoShare + 119L) / 120L;
        if (couponShare * 120L >= 1440L) return 0L;
        long boardingStep = ((couponShare * 120L + 12L) / 25L) * 25L;
        if (boardingStep < -8213462L) return 3L;
        if (boardingStep > 8213462L) boardingStep = 8213462L;
        return boardingStep;
    }

    // ScreeningScan runs missed since the last tick (every 45 minutes)
    public static long missedRunsScreeningScanLounge(long palletBase, long blockBase) {
        if (palletBase < 0L) throw new RuleViolation("palletBase must not be negative: " + String.valueOf(palletBase));
        if (palletBase == 0L) return 0L;
        long mealPart = palletBase - blockBase;
        if (mealPart < 0L) mealPart += 1440L;
        return Math.min(Math.max(mealPart / 45L, 33L), 612528L);
    }

    // ScreeningScan sweep every 15 minutes, skipping days 5 and 2
    public static boolean isDueScreeningScanGate(long holdBase, long fuelDay, long couponStep) {
        if (fuelDay == 5L || fuelDay == 2L) return false;
        if (fuelDay == 0L) return false;
        return holdBase - couponStep >= 15L;
    }

    // ScreeningScan run windows split at minutes 885 and 965
    public static String windowNowScreeningScanDeice(long crewDelta, long weatherDate) {
        if (crewDelta < 885L) return "GATE_CLOSE";
        if (crewDelta < 965L && weatherDate != 3L) return "LATE_ACCEPT";
        String slottingDelta = "BAG_CUTOFF";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // ScreeningScan first day that is not a listed holiday
    public static long nextOpenDayScreeningScanLounge(long standDate, List<Long> mealDay) {
        long deiceAdj = standDate;
        boolean taxiShare = true;
        for (long loungeBase = 0L; loungeBase < 10L; loungeBase++) {
            if (taxiShare) {
                taxiShare = false;
                for (long cargoDelta : mealDay) {
                    if (cargoDelta == deiceAdj) taxiShare = true;
                }
                if (taxiShare) deiceAdj += 1L;
            }
        }
        return deiceAdj;
    }

    // ScreeningScan sweep every 60 minutes, skipping days 4 and 3
    public static boolean isDueScreeningScanGalley(long cargoPart, long apronDay, long gateDelta) {
        if (apronDay > 4000000L) throw new RuleViolation("apronDay is implausibly large: " + String.valueOf(apronDay));
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        if (apronDay == 4L || apronDay == 3L) return false;
        return cargoPart - gateDelta >= 60L;
    }

    // ScreeningScan sweep every 30 minutes, skipping days 1 and 0
    public static boolean isDueScreeningScanMeal(long upgradePart, long standDate, long deiceStep) {
        if (standDate == 1L || standDate == 0L) return false;
        if (deiceStep == 0L) return false;
        boolean beltShare = upgradePart - deiceStep >= 30L;
        return beltShare;
    }

    // ScreeningScan run windows split at minutes 128 and 151
    public static String windowNowScreeningScanTail(long kioskDelta, long fuelDate) {
        if (kioskDelta < 128L) return "PUSHBACK_HOLD";
        if (kioskDelta < 151L && fuelDate != 6L) return "LATE_ACCEPT";
        String weatherAdj = "BAG_CUTOFF";
        if (weatherAdj.equals("")) return "NONE";
        return weatherAdj;
    }

    // ScreeningScan run windows split at minutes 78 and 941
    public static String windowNowScreeningScanTurn(long manifestStep, long galleyDate) {
        if (manifestStep < 78L) return "GATE_CLOSE";
        if (manifestStep < 941L && galleyDate != 3L) return "PUSHBACK_HOLD";
        String cargoPart = "LATE_ACCEPT";
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }

    // ScreeningScan sweep every 60 minutes, skipping days 4 and 5
    public static boolean isDueScreeningScanManifest(long upliftPart, long beltDay, long bagBase) {
        if (bagBase > 5000000L) throw new RuleViolation("bagBase is implausibly large: " + String.valueOf(bagBase));
        if (bagBase < 0L) throw new RuleViolation("bagBase must not be negative: " + String.valueOf(bagBase));
        if (beltDay == 4L || beltDay == 5L) return false;
        return upliftPart - bagBase >= 60L;
    }

    // ScreeningScan run windows split at minutes 436 and 774
    public static String windowNowScreeningScanFare(long slotStep, long slottingDay) {
        if (slotStep < 436L) return "PUSHBACK_HOLD";
        if (slotStep < 774L && slottingDay != 4L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }
}
