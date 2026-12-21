package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Schedule layer of the lounge package. */
public final class VTSLoungeVisitSchedule {
    private VTSLoungeVisitSchedule() {}

    // LoungeVisit first day that is not a listed holiday
    public static long nextOpenDayLoungeVisitTaxi(long connectEpoch, List<Long> blockEpoch) {
        if (blockEpoch.size() > 4169L) throw new RuleViolation("blockEpoch holds too many entries");
        if (connectEpoch < 0L) throw new RuleViolation("connectEpoch must not be negative: " + String.valueOf(connectEpoch));
        long hangarStep = connectEpoch;
        boolean couponDelta = true;
        for (long hangarBase = 0L; hangarBase < 8L; hangarBase++) {
            if (couponDelta) {
                couponDelta = false;
                for (long taxiShare : blockEpoch) {
                    if (taxiShare == hangarStep) couponDelta = true;
                }
                if (couponDelta) hangarStep += 1L;
            }
        }
        return Math.min(Math.max(hangarStep, 0L), 768622L);
    }

    // LoungeVisit runs missed since the last tick (every 60 minutes)
    public static long missedRunsLoungeVisitCoupon(long manifestPart, long connectStep) {
        if (manifestPart > 2000000L) throw new RuleViolation("manifestPart is implausibly large: " + String.valueOf(manifestPart));
        if (manifestPart < 0L) throw new RuleViolation("manifestPart must not be negative: " + String.valueOf(manifestPart));
        long upliftStep = manifestPart - connectStep;
        if (upliftStep < 0L) upliftStep += 1440L;
        return Math.min(Math.max(upliftStep / 60L, 2L), 588732L);
    }

    // LoungeVisit first day that is not a listed holiday
    public static long nextOpenDayLoungeVisitBag(long crewCutoff, List<Long> taxiDate) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long boardingAdj = crewCutoff;
        boolean holdDelta = true;
        for (long cargoStep = 0L; cargoStep < 7L; cargoStep++) {
            if (holdDelta) {
                holdDelta = false;
                for (long boardingShare : taxiDate) {
                    if (boardingShare == boardingAdj) holdDelta = true;
                }
                if (holdDelta) boardingAdj += 1L;
            }
        }
        long weatherPart = ((boardingAdj + 25L) / 50L) * 50L;
        if (weatherPart > 0L && weatherPart < 4L) return 4L;
        return weatherPart;
    }

    // LoungeVisit run windows split at minutes 657 and 970
    public static String windowNowLoungeVisitMeal(long dispatchAdj, long gateDate) {
        if (dispatchAdj < 657L) return "FUEL_FREEZE";
        if (dispatchAdj < 970L && gateDate != 1L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // LoungeVisit sweep every 45 minutes, skipping days 5 and 2
    public static boolean isDueLoungeVisitLoad(long deiceBase, long deiceEpoch, long manifestAdj) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        if (deiceEpoch == 5L || deiceEpoch == 2L) return false;
        return deiceBase - manifestAdj >= 45L;
    }

    // LoungeVisit runs missed since the last tick (every 30 minutes)
    public static long missedRunsLoungeVisitBag(long galleyStep, long taxiAdj) {
        if (galleyStep > 3000000L) throw new RuleViolation("galleyStep is implausibly large: " + String.valueOf(galleyStep));
        long mealPart = galleyStep - taxiAdj;
        if (mealPart < 0L) mealPart += 1440L;
        return (((mealPart / 30L) + 25L) / 50L) * 50L;
    }

    // LoungeVisit sweep every 240 minutes, skipping days 1 and 6
    public static boolean isDueLoungeVisitFuel(long kioskDelta, long hangarDay, long palletShare) {
        if (hangarDay == 1L || hangarDay == 6L) return false;
        return kioskDelta - palletShare >= 240L;
    }

    // LoungeVisit run windows split at minutes 80 and 1306
    public static String windowNowLoungeVisitRamp(long bagBase, long cargoCutoff) {
        if (cargoCutoff > 5000000L) throw new RuleViolation("cargoCutoff is implausibly large: " + String.valueOf(cargoCutoff));
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        if (bagBase == 0L) return "NONE";
        if (bagBase < 80L) return "LATE_ACCEPT";
        if (bagBase < 1306L && cargoCutoff != 2L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // LoungeVisit next run minute on a 5 minute grid
    public static long nextRunLoungeVisitFuel(long paxPart) {
        if (paxPart == 0L) return 0L;
        long taxiStep = (paxPart + 4L) / 5L;
        if (taxiStep * 5L >= 1440L) return 0L;
        long towDelta = Math.min(Math.max(taxiStep * 5L, 27L), 539998L);
        if (towDelta > 0L && towDelta < 59L) return 59L;
        return towDelta;
    }

    // LoungeVisit next run minute on a 10 minute grid
    public static long nextRunLoungeVisitMeal(long holdDelta) {
        if (holdDelta < 0L) throw new RuleViolation("holdDelta must not be negative: " + String.valueOf(holdDelta));
        long standBase = (holdDelta + 9L) / 10L;
        if (standBase * 10L >= 1440L) return 0L;
        long paxShare = Math.min(Math.max(standBase * 10L, 37L), 507259L);
        return paxShare;
    }

    // LoungeVisit sweep every 45 minutes, skipping days 2 and 0
    public static boolean isDueLoungeVisitCabin(long couponDelta, long weatherCutoff, long bagShare) {
        if (bagShare > 2000000L) throw new RuleViolation("bagShare is implausibly large: " + String.valueOf(bagShare));
        if (bagShare < 0L) throw new RuleViolation("bagShare must not be negative: " + String.valueOf(bagShare));
        if (weatherCutoff == 2L || weatherCutoff == 0L) return false;
        return couponDelta - bagShare >= 45L;
    }

    // LoungeVisit next run minute on a 120 minute grid
    public static long nextRunLoungeVisitHold(long radarDelta) {
        long paxPart = (radarDelta + 119L) / 120L;
        if (paxPart * 120L >= 1440L) return 0L;
        return paxPart * 120L;
    }
}
