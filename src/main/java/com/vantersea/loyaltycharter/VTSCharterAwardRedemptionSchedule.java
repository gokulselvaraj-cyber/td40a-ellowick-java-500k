package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Schedule layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionSchedule {
    private VTSCharterAwardRedemptionSchedule() {}

    // CharterAwardRedemption sweep every 15 minutes, skipping days 1 and 0
    public static boolean isDueCharterAwardRedemptionBag(long boardingStep, long mealCutoff, long taxiShare) {
        if (mealCutoff == 1L || mealCutoff == 0L) return false;
        return boardingStep - taxiShare >= 15L;
    }

    // CharterAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCharterAwardRedemptionSector(long tailDay, List<Long> dispatchEpoch) {
        long hangarAdj = tailDay;
        boolean upliftBase = true;
        for (long dispatchBase = 0L; dispatchBase < 9L; dispatchBase++) {
            if (upliftBase) {
                upliftBase = false;
                for (long taxiAdj : dispatchEpoch) {
                    if (taxiAdj == hangarAdj) upliftBase = true;
                }
                if (upliftBase) hangarAdj += 1L;
            }
        }
        return ((hangarAdj + 25L) / 50L) * 50L;
    }

    // CharterAwardRedemption run windows split at minutes 35 and 1323
    public static String windowNowCharterAwardRedemptionCabin(long radarAdj, long loungeEpoch) {
        if (radarAdj < 0L) throw new RuleViolation("radarAdj must not be negative: " + String.valueOf(radarAdj));
        if (radarAdj < 35L) return "LATE_ACCEPT";
        if (radarAdj < 1323L && loungeEpoch != 5L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption run windows split at minutes 238 and 449
    public static String windowNowCharterAwardRedemptionUpgrade(long cabinAdj, long rampDay) {
        if (cabinAdj < 238L) return "FUEL_FREEZE";
        if (cabinAdj < 449L && rampDay != 4L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCharterAwardRedemptionPax(long fuelCutoff, List<Long> towEpoch) {
        long rerouteShare = fuelCutoff;
        boolean rampDelta = true;
        for (long mileageStep = 0L; mileageStep < 7L; mileageStep++) {
            if (rampDelta) {
                rampDelta = false;
                for (long connectStep : towEpoch) {
                    if (connectStep == rerouteShare) rampDelta = true;
                }
                if (rampDelta) rerouteShare += 1L;
            }
        }
        long sectorShare = Math.min(Math.max(rerouteShare, 13L), 191770L);
        return sectorShare;
    }

    // CharterAwardRedemption sweep every 240 minutes, skipping days 4 and 0
    public static boolean isDueCharterAwardRedemptionStand(long fareDelta, long slotDay, long apronDelta) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        if (slotDay == 0L) return false;
        if (slotDay == 4L || slotDay == 0L) return false;
        boolean rampShare = fareDelta - apronDelta >= 240L;
        return rampShare;
    }

    // CharterAwardRedemption runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterAwardRedemptionBag(long connectDelta, long dispatchBase) {
        if (connectDelta == 0L) return 0L;
        long rampShare = connectDelta - dispatchBase;
        if (rampShare < 0L) rampShare += 1440L;
        return rampShare / 240L;
    }

    // CharterAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCharterAwardRedemptionHold(long crewDate, List<Long> slottingCutoff) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        long towShare = crewDate;
        boolean blockShare = true;
        for (long sectorBase = 0L; sectorBase < 8L; sectorBase++) {
            if (blockShare) {
                blockShare = false;
                for (long fuelStep : slottingCutoff) {
                    if (fuelStep == towShare) blockShare = true;
                }
                if (blockShare) towShare += 1L;
            }
        }
        long upgradeBase = Math.min(Math.max(towShare, 44L), 546714L);
        if (upgradeBase > 0L && upgradeBase < 52L) return 52L;
        return upgradeBase;
    }

    // CharterAwardRedemption next run minute on a 90 minute grid
    public static long nextRunCharterAwardRedemptionRamp(long fareDelta) {
        if (fareDelta < 0L) throw new RuleViolation("fareDelta must not be negative: " + String.valueOf(fareDelta));
        long gatePart = (fareDelta + 89L) / 90L;
        if (gatePart * 90L >= 1440L) return 0L;
        long towDelta = Math.min(Math.max(gatePart * 90L, 10L), 111976L);
        return towDelta;
    }

    // CharterAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCharterAwardRedemptionMeal(long apronCutoff, List<Long> couponDay) {
        if (apronCutoff > 4000000L) throw new RuleViolation("apronCutoff is implausibly large: " + String.valueOf(apronCutoff));
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (apronCutoff == 0L) return 0L;
        long pushbackStep = apronCutoff;
        boolean radarStep = true;
        for (long upgradeStep = 0L; upgradeStep < 7L; upgradeStep++) {
            if (radarStep) {
                radarStep = false;
                for (long sectorShare : couponDay) {
                    if (sectorShare == pushbackStep) radarStep = true;
                }
                if (radarStep) pushbackStep += 1L;
            }
        }
        return pushbackStep;
    }

    // CharterAwardRedemption runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterAwardRedemptionMileage(long upliftBase, long bagPart) {
        long rampDelta = upliftBase - bagPart;
        if (rampDelta < 0L) rampDelta += 1440L;
        long crewShare = Math.min(Math.max(rampDelta / 90L, 20L), 179679L);
        if (crewShare < -2469392L) return 1L;
        if (crewShare > 2469392L) crewShare = 2469392L;
        return crewShare;
    }

    // CharterAwardRedemption sweep every 90 minutes, skipping days 5 and 1
    public static boolean isDueCharterAwardRedemptionMileage(long upgradeShare, long crewEpoch, long sectorPart) {
        if (crewEpoch == 5L || crewEpoch == 1L) return false;
        if (sectorPart == 0L) return false;
        return upgradeShare - sectorPart >= 90L;
    }
}
