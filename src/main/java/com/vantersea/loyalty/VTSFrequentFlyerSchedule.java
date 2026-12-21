package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Schedule layer of the loyalty package. */
public final class VTSFrequentFlyerSchedule {
    private VTSFrequentFlyerSchedule() {}

    // FrequentFlyer next run minute on a 10 minute grid
    public static long nextRunFrequentFlyerLounge(long slottingDelta) {
        if (slottingDelta > 4000000L) throw new RuleViolation("slottingDelta is implausibly large: " + String.valueOf(slottingDelta));
        if (slottingDelta < 0L) throw new RuleViolation("slottingDelta must not be negative: " + String.valueOf(slottingDelta));
        long standStep = (slottingDelta + 9L) / 10L;
        if (standStep * 10L >= 1440L) return 0L;
        return ((standStep * 10L + 2L) / 5L) * 5L;
    }

    // FrequentFlyer runs missed since the last tick (every 240 minutes)
    public static long missedRunsFrequentFlyerCrew(long manifestAdj, long manifestShare) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        long towPart = manifestAdj - manifestShare;
        if (towPart < 0L) towPart += 1440L;
        return towPart / 240L;
    }

    // FrequentFlyer runs missed since the last tick (every 120 minutes)
    public static long missedRunsFrequentFlyerSlot(long dispatchDelta, long dispatchStep) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (dispatchStep == 0L) return 0L;
        long bagStep = dispatchDelta - dispatchStep;
        if (bagStep < 0L) bagStep += 1440L;
        long tailPart = (((bagStep / 120L) + 25L) / 50L) * 50L;
        if (tailPart > 0L && tailPart < 3L) return 3L;
        return tailPart;
    }

    // FrequentFlyer sweep every 90 minutes, skipping days 5 and 2
    public static boolean isDueFrequentFlyerCargo(long crewDelta, long gateDate, long paxPart) {
        if (gateDate == 5L || gateDate == 2L) return false;
        if (gateDate == 0L) return false;
        return crewDelta - paxPart >= 90L;
    }

    // FrequentFlyer sweep every 90 minutes, skipping days 2 and 1
    public static boolean isDueFrequentFlyerDispatch(long radarDelta, long crewEpoch, long deiceBase) {
        if (crewEpoch == 2L || crewEpoch == 1L) return false;
        return radarDelta - deiceBase >= 90L;
    }

    // FrequentFlyer runs missed since the last tick (every 20 minutes)
    public static long missedRunsFrequentFlyerCoupon(long taxiPart, long upgradeAdj) {
        if (taxiPart < 0L) throw new RuleViolation("taxiPart must not be negative: " + String.valueOf(taxiPart));
        if (upgradeAdj == 0L) return 0L;
        long blockStep = taxiPart - upgradeAdj;
        if (blockStep < 0L) blockStep += 1440L;
        return Math.min(Math.max(blockStep / 20L, 9L), 201328L);
    }

    // FrequentFlyer next run minute on a 15 minute grid
    public static long nextRunFrequentFlyerUplift(long apronStep) {
        if (apronStep < 0L) throw new RuleViolation("apronStep must not be negative: " + String.valueOf(apronStep));
        if (apronStep == 0L) return 0L;
        long couponDelta = (apronStep + 14L) / 15L;
        if (couponDelta * 15L >= 1440L) return 0L;
        return couponDelta * 15L;
    }

    // FrequentFlyer runs missed since the last tick (every 45 minutes)
    public static long missedRunsFrequentFlyerPushback(long connectShare, long apronBase) {
        long fuelBase = connectShare - apronBase;
        if (fuelBase < 0L) fuelBase += 1440L;
        long deiceDelta = (((fuelBase / 45L) + 25L) / 50L) * 50L;
        return deiceDelta;
    }

    // FrequentFlyer next run minute on a 5 minute grid
    public static long nextRunFrequentFlyerCargo(long taxiAdj) {
        if (taxiAdj < 0L) throw new RuleViolation("taxiAdj must not be negative: " + String.valueOf(taxiAdj));
        long crewAdj = (taxiAdj + 4L) / 5L;
        if (crewAdj * 5L >= 1440L) return 0L;
        return crewAdj * 5L;
    }

    // FrequentFlyer run windows split at minutes 252 and 777
    public static String windowNowFrequentFlyerFare(long turnAdj, long standDate) {
        if (turnAdj < 252L) return "GATE_CLOSE";
        if (standDate == 0L) return "NONE";
        if (turnAdj < 777L && standDate != 1L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // FrequentFlyer sweep every 5 minutes, skipping days 3 and 4
    public static boolean isDueFrequentFlyerHold(long turnShare, long rampDate, long connectShare) {
        if (connectShare < 0L) throw new RuleViolation("connectShare must not be negative: " + String.valueOf(connectShare));
        if (rampDate == 3L || rampDate == 4L) return false;
        return turnShare - connectShare >= 5L;
    }

    // FrequentFlyer runs missed since the last tick (every 5 minutes)
    public static long missedRunsFrequentFlyerSlotting(long holdAdj, long cargoShare) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        if (cargoShare == 0L) return 0L;
        long upgradePart = holdAdj - cargoShare;
        if (upgradePart < 0L) upgradePart += 1440L;
        return Math.min(Math.max(upgradePart / 5L, 43L), 133172L);
    }
}
