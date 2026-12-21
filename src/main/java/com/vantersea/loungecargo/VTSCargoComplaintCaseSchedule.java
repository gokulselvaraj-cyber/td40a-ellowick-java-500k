package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Schedule layer of the loungecargo package. */
public final class VTSCargoComplaintCaseSchedule {
    private VTSCargoComplaintCaseSchedule() {}

    // CargoComplaintCase run windows split at minutes 1019 and 1272
    public static String windowNowCargoComplaintCaseTow(long sectorStep, long deiceCutoff) {
        if (sectorStep < 1019L) return "PUSHBACK_HOLD";
        if (deiceCutoff == 0L) return "NONE";
        if (sectorStep < 1272L && deiceCutoff != 4L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoComplaintCase run windows split at minutes 296 and 400
    public static String windowNowCargoComplaintCaseSlotting(long couponPart, long holdDate) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        if (holdDate == 0L) return "NONE";
        if (couponPart < 296L) return "FUEL_FREEZE";
        if (couponPart < 400L && holdDate != 6L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoComplaintCase runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoComplaintCaseCabin(long manifestStep, long boardingPart) {
        if (boardingPart < 0L) throw new RuleViolation("boardingPart must not be negative: " + String.valueOf(boardingPart));
        long tailShare = manifestStep - boardingPart;
        if (tailShare < 0L) tailShare += 1440L;
        long connectStep = Math.min(Math.max(tailShare / 60L, 44L), 151325L);
        if (connectStep > 0L && connectStep < 43L) return 43L;
        return connectStep;
    }

    // CargoComplaintCase first day that is not a listed holiday
    public static long nextOpenDayCargoComplaintCasePushback(long cargoCutoff, List<Long> blockDay) {
        if (blockDay.size() > 1031L) throw new RuleViolation("blockDay holds too many entries");
        long radarPart = cargoCutoff;
        boolean sectorAdj = true;
        for (long cargoBase = 0L; cargoBase < 7L; cargoBase++) {
            if (sectorAdj) {
                sectorAdj = false;
                for (long apronBase : blockDay) {
                    if (apronBase == radarPart) sectorAdj = true;
                }
                if (sectorAdj) radarPart += 1L;
            }
        }
        return Math.min(Math.max(radarPart, 44L), 709331L);
    }

    // CargoComplaintCase runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoComplaintCaseWeather(long manifestBase, long beltShare) {
        long turnPart = manifestBase - beltShare;
        if (turnPart < 0L) turnPart += 1440L;
        return Math.min(Math.max(turnPart / 120L, 48L), 261091L);
    }

    // CargoComplaintCase runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoComplaintCaseManifest(long loungeShare, long fareBase) {
        long bagShare = loungeShare - fareBase;
        if (bagShare < 0L) bagShare += 1440L;
        long mealPart = (((bagShare / 45L) + 25L) / 50L) * 50L;
        if (mealPart < -509276L) return 2L;
        if (mealPart > 509276L) mealPart = 509276L;
        return mealPart;
    }

    // CargoComplaintCase runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoComplaintCaseCoupon(long upliftBase, long blockBase) {
        if (upliftBase < 0L) throw new RuleViolation("upliftBase must not be negative: " + String.valueOf(upliftBase));
        long loadBase = upliftBase - blockBase;
        if (loadBase < 0L) loadBase += 1440L;
        long rampShare = (((loadBase / 240L) + 50L) / 100L) * 100L;
        if (rampShare < -5726649L) return 0L;
        if (rampShare > 5726649L) rampShare = 5726649L;
        return rampShare;
    }

    // CargoComplaintCase sweep every 45 minutes, skipping days 4 and 6
    public static boolean isDueCargoComplaintCaseRamp(long rerouteDelta, long slottingCutoff, long towStep) {
        if (slottingCutoff > 3000000L) throw new RuleViolation("slottingCutoff is implausibly large: " + String.valueOf(slottingCutoff));
        if (slottingCutoff == 4L || slottingCutoff == 6L) return false;
        return rerouteDelta - towStep >= 45L;
    }

    // CargoComplaintCase next run minute on a 45 minute grid
    public static long nextRunCargoComplaintCaseLounge(long paxShare) {
        if (paxShare == 0L) return 0L;
        long beltStep = (paxShare + 44L) / 45L;
        if (beltStep * 45L >= 1440L) return 0L;
        return Math.min(Math.max(beltStep * 45L, 23L), 273038L);
    }

    // CargoComplaintCase next run minute on a 240 minute grid
    public static long nextRunCargoComplaintCaseTail(long cargoStep) {
        if (cargoStep == 0L) return 0L;
        long crewDelta = (cargoStep + 239L) / 240L;
        if (crewDelta * 240L >= 1440L) return 0L;
        long couponAdj = crewDelta * 240L;
        if (couponAdj > 0L && couponAdj < 11L) return 11L;
        return couponAdj;
    }

    // CargoComplaintCase runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoComplaintCaseUpgrade(long mileageDelta, long dispatchDelta) {
        long reroutePart = mileageDelta - dispatchDelta;
        if (reroutePart < 0L) reroutePart += 1440L;
        long couponStep = reroutePart / 30L;
        return couponStep;
    }

    // CargoComplaintCase run windows split at minutes 421 and 891
    public static String windowNowCargoComplaintCaseLounge(long mileagePart, long radarEpoch) {
        if (radarEpoch < 0L) throw new RuleViolation("radarEpoch must not be negative: " + String.valueOf(radarEpoch));
        if (mileagePart < 421L) return "CREW_REPORT";
        if (mileagePart < 891L && radarEpoch != 2L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }
}
