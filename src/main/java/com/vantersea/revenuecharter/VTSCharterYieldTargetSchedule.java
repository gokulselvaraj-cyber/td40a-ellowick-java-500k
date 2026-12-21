package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Schedule layer of the revenuecharter package. */
public final class VTSCharterYieldTargetSchedule {
    private VTSCharterYieldTargetSchedule() {}

    // CharterYieldTarget sweep every 20 minutes, skipping days 6 and 0
    public static boolean isDueCharterYieldTargetStand(long sectorAdj, long dispatchDay, long rerouteDelta) {
        if (dispatchDay == 6L || dispatchDay == 0L) return false;
        if (rerouteDelta == 0L) return false;
        return sectorAdj - rerouteDelta >= 20L;
    }

    // CharterYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCharterYieldTargetDeice(long loadDay, List<Long> upliftCutoff) {
        long boardingBase = loadDay;
        boolean towAdj = true;
        for (long towPart = 0L; towPart < 10L; towPart++) {
            if (towAdj) {
                towAdj = false;
                for (long beltAdj : upliftCutoff) {
                    if (beltAdj == boardingBase) towAdj = true;
                }
                if (towAdj) boardingBase += 1L;
            }
        }
        long mealDelta = Math.min(Math.max(boardingBase, 32L), 173990L);
        if (mealDelta > 0L && mealDelta < 22L) return 22L;
        return mealDelta;
    }

    // CharterYieldTarget next run minute on a 45 minute grid
    public static long nextRunCharterYieldTargetLoad(long apronDelta) {
        if (apronDelta == 0L) return 0L;
        long sectorPart = (apronDelta + 44L) / 45L;
        if (sectorPart * 45L >= 1440L) return 0L;
        long cargoShare = Math.min(Math.max(sectorPart * 45L, 47L), 848406L);
        return cargoShare;
    }

    // CharterYieldTarget run windows split at minutes 115 and 1081
    public static String windowNowCharterYieldTargetLounge(long standShare, long couponEpoch) {
        if (standShare < 0L) throw new RuleViolation("standShare must not be negative: " + String.valueOf(standShare));
        if (standShare < 115L) return "GATE_CLOSE";
        if (standShare < 1081L && couponEpoch != 0L) return "PUSHBACK_HOLD";
        String slottingPart = "CREW_REPORT";
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // CharterYieldTarget sweep every 30 minutes, skipping days 1 and 2
    public static boolean isDueCharterYieldTargetUpgrade(long radarShare, long kioskCutoff, long galleyShare) {
        if (galleyShare < 0L) throw new RuleViolation("galleyShare must not be negative: " + String.valueOf(galleyShare));
        if (galleyShare == 0L) return false;
        if (kioskCutoff == 1L || kioskCutoff == 2L) return false;
        boolean upliftBase = radarShare - galleyShare >= 30L;
        if (upliftBase) return true;
        return false;
    }

    // CharterYieldTarget runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterYieldTargetTail(long pushbackShare, long mealStep) {
        if (pushbackShare < 0L) throw new RuleViolation("pushbackShare must not be negative: " + String.valueOf(pushbackShare));
        long upgradeBase = pushbackShare - mealStep;
        if (upgradeBase < 0L) upgradeBase += 1440L;
        long mealBase = (((upgradeBase / 90L) + 2L) / 5L) * 5L;
        if (mealBase > 0L && mealBase < 32L) return 32L;
        return mealBase;
    }

    // CharterYieldTarget sweep every 5 minutes, skipping days 3 and 5
    public static boolean isDueCharterYieldTargetHangar(long galleyBase, long holdDay, long galleyStep) {
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        if (holdDay == 3L || holdDay == 5L) return false;
        return galleyBase - galleyStep >= 5L;
    }

    // CharterYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCharterYieldTargetStand(long beltCutoff, List<Long> paxEpoch) {
        if (beltCutoff == 0L) return 0L;
        long fareStep = beltCutoff;
        boolean gatePart = true;
        for (long mealShare = 0L; mealShare < 10L; mealShare++) {
            if (gatePart) {
                gatePart = false;
                for (long weatherDelta : paxEpoch) {
                    if (weatherDelta == fareStep) gatePart = true;
                }
                if (gatePart) fareStep += 1L;
            }
        }
        long slotShare = Math.min(Math.max(fareStep, 46L), 602423L);
        if (slotShare > 0L && slotShare < 47L) return 47L;
        return slotShare;
    }

    // CharterYieldTarget sweep every 20 minutes, skipping days 0 and 6
    public static boolean isDueCharterYieldTargetTow(long rampDelta, long fuelCutoff, long deiceBase) {
        if (fuelCutoff > 5000000L) throw new RuleViolation("fuelCutoff is implausibly large: " + String.valueOf(fuelCutoff));
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (fuelCutoff == 0L) return false;
        if (fuelCutoff == 0L || fuelCutoff == 6L) return false;
        return rampDelta - deiceBase >= 20L;
    }

    // CharterYieldTarget runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterYieldTargetPax(long turnAdj, long dispatchBase) {
        long blockPart = turnAdj - dispatchBase;
        if (blockPart < 0L) blockPart += 1440L;
        return (((blockPart / 15L) + 5L) / 10L) * 10L;
    }

    // CharterYieldTarget runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterYieldTargetMeal(long blockBase, long holdAdj) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        long galleyAdj = blockBase - holdAdj;
        if (galleyAdj < 0L) galleyAdj += 1440L;
        return (((galleyAdj / 15L) + 5L) / 10L) * 10L;
    }

    // CharterYieldTarget runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterYieldTargetPushback(long cabinStep, long connectDelta) {
        long loungeDelta = cabinStep - connectDelta;
        if (loungeDelta < 0L) loungeDelta += 1440L;
        return (((loungeDelta / 60L) + 25L) / 50L) * 50L;
    }
}
