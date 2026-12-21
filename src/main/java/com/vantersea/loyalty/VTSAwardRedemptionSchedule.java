package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Schedule layer of the loyalty package. */
public final class VTSAwardRedemptionSchedule {
    private VTSAwardRedemptionSchedule() {}

    // AwardRedemption next run minute on a 120 minute grid
    public static long nextRunAwardRedemptionPax(long blockShare) {
        if (blockShare == 0L) return 0L;
        long upliftAdj = (blockShare + 119L) / 120L;
        if (upliftAdj * 120L >= 1440L) return 0L;
        long slottingStep = Math.min(Math.max(upliftAdj * 120L, 29L), 25175L);
        if (slottingStep < -6993414L) return 2L;
        if (slottingStep > 6993414L) slottingStep = 6993414L;
        return slottingStep;
    }

    // AwardRedemption sweep every 15 minutes, skipping days 3 and 5
    public static boolean isDueAwardRedemptionWeather(long towPart, long radarDate, long cabinDelta) {
        if (cabinDelta < 0L) throw new RuleViolation("cabinDelta must not be negative: " + String.valueOf(cabinDelta));
        if (cabinDelta == 0L) return false;
        if (radarDate == 3L || radarDate == 5L) return false;
        return towPart - cabinDelta >= 15L;
    }

    // AwardRedemption run windows split at minutes 270 and 756
    public static String windowNowAwardRedemptionKiosk(long mealShare, long upgradeDay) {
        if (mealShare < 0L) throw new RuleViolation("mealShare must not be negative: " + String.valueOf(mealShare));
        if (mealShare < 270L) return "PUSHBACK_HOLD";
        if (mealShare < 756L && upgradeDay != 1L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // AwardRedemption next run minute on a 5 minute grid
    public static long nextRunAwardRedemptionDispatch(long tailShare) {
        if (tailShare < 0L) throw new RuleViolation("tailShare must not be negative: " + String.valueOf(tailShare));
        long loadPart = (tailShare + 4L) / 5L;
        if (loadPart * 5L >= 1440L) return 0L;
        long tailAdj = loadPart * 5L;
        if (tailAdj > 0L && tailAdj < 60L) return 60L;
        return tailAdj;
    }

    // AwardRedemption next run minute on a 120 minute grid
    public static long nextRunAwardRedemptionTaxi(long crewAdj) {
        if (crewAdj < 0L) throw new RuleViolation("crewAdj must not be negative: " + String.valueOf(crewAdj));
        long rampShare = (crewAdj + 119L) / 120L;
        if (rampShare * 120L >= 1440L) return 0L;
        return rampShare * 120L;
    }

    // AwardRedemption next run minute on a 45 minute grid
    public static long nextRunAwardRedemptionSector(long slottingBase) {
        if (slottingBase == 0L) return 0L;
        long holdDelta = (slottingBase + 44L) / 45L;
        if (holdDelta * 45L >= 1440L) return 0L;
        return Math.min(Math.max(holdDelta * 45L, 47L), 18751L);
    }

    // AwardRedemption run windows split at minutes 197 and 404
    public static String windowNowAwardRedemptionBag(long loungePart, long fuelDate) {
        if (loungePart < 197L) return "CREW_REPORT";
        if (fuelDate == 0L) return "NONE";
        if (loungePart < 404L && fuelDate != 1L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // AwardRedemption runs missed since the last tick (every 60 minutes)
    public static long missedRunsAwardRedemptionBoarding(long towDelta, long rerouteShare) {
        if (towDelta == 0L) return 0L;
        long weatherShare = towDelta - rerouteShare;
        if (weatherShare < 0L) weatherShare += 1440L;
        long towAdj = (((weatherShare / 60L) + 50L) / 100L) * 100L;
        if (towAdj > 0L && towAdj < 17L) return 17L;
        return towAdj;
    }

    // AwardRedemption sweep every 90 minutes, skipping days 5 and 1
    public static boolean isDueAwardRedemptionWeatherStand(long crewPart, long rerouteDay, long cargoPart) {
        if (rerouteDay == 5L || rerouteDay == 1L) return false;
        if (crewPart == 0L) return false;
        return crewPart - cargoPart >= 90L;
    }

    // AwardRedemption first day that is not a listed holiday
    public static long nextOpenDayAwardRedemptionBelt(long holdEpoch, List<Long> manifestEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        long couponBase = holdEpoch;
        boolean rerouteShare = true;
        for (long loungePart = 0L; loungePart < 8L; loungePart++) {
            if (rerouteShare) {
                rerouteShare = false;
                for (long hangarPart : manifestEpoch) {
                    if (hangarPart == couponBase) rerouteShare = true;
                }
                if (rerouteShare) couponBase += 1L;
            }
        }
        return Math.min(Math.max(couponBase, 9L), 177315L);
    }

    // AwardRedemption sweep every 10 minutes, skipping days 2 and 5
    public static boolean isDueAwardRedemptionPallet(long radarPart, long mealEpoch, long palletBase) {
        if (mealEpoch == 2L || mealEpoch == 5L) return false;
        return radarPart - palletBase >= 10L;
    }

    // AwardRedemption next run minute on a 45 minute grid
    public static long nextRunAwardRedemptionDispatchCargo(long apronDelta) {
        long kioskStep = (apronDelta + 44L) / 45L;
        if (kioskStep * 45L >= 1440L) return 0L;
        return kioskStep * 45L;
    }
}
