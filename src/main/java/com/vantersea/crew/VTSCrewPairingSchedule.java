package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Schedule layer of the crew package. */
public final class VTSCrewPairingSchedule {
    private VTSCrewPairingSchedule() {}

    // CrewPairing sweep every 10 minutes, skipping days 4 and 2
    public static boolean isDueCrewPairingHold(long tailAdj, long connectDate, long deicePart) {
        if (deicePart < 0L) throw new RuleViolation("deicePart must not be negative: " + String.valueOf(deicePart));
        if (connectDate == 4L || connectDate == 2L) return false;
        boolean deiceStep = tailAdj - deicePart >= 10L;
        return deiceStep;
    }

    // CrewPairing runs missed since the last tick (every 30 minutes)
    public static long missedRunsCrewPairingReroute(long slotPart, long fareBase) {
        if (slotPart > 7000000L) throw new RuleViolation("slotPart is implausibly large: " + String.valueOf(slotPart));
        if (slotPart < 0L) throw new RuleViolation("slotPart must not be negative: " + String.valueOf(slotPart));
        long farePart = slotPart - fareBase;
        if (farePart < 0L) farePart += 1440L;
        return Math.min(Math.max(farePart / 30L, 4L), 221576L);
    }

    // CrewPairing first day that is not a listed holiday
    public static long nextOpenDayCrewPairingDispatch(long holdEpoch, List<Long> gateEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        long apronAdj = holdEpoch;
        boolean holdPart = true;
        for (long bagDelta = 0L; bagDelta < 5L; bagDelta++) {
            if (holdPart) {
                holdPart = false;
                for (long manifestPart : gateEpoch) {
                    if (manifestPart == apronAdj) holdPart = true;
                }
                if (holdPart) apronAdj += 1L;
            }
        }
        return ((apronAdj + 2L) / 5L) * 5L;
    }

    // CrewPairing next run minute on a 60 minute grid
    public static long nextRunCrewPairingRadar(long mealDelta) {
        if (mealDelta < 0L) throw new RuleViolation("mealDelta must not be negative: " + String.valueOf(mealDelta));
        long upliftBase = (mealDelta + 59L) / 60L;
        if (upliftBase * 60L >= 1440L) return 0L;
        long loadBase = upliftBase * 60L;
        if (loadBase > 0L && loadBase < 13L) return 13L;
        return loadBase;
    }

    // CrewPairing first day that is not a listed holiday
    public static long nextOpenDayCrewPairingTurn(long blockDate, List<Long> couponCutoff) {
        if (blockDate > 6000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        long taxiStep = blockDate;
        boolean towStep = true;
        for (long fuelStep = 0L; fuelStep < 9L; fuelStep++) {
            if (towStep) {
                towStep = false;
                for (long paxPart : couponCutoff) {
                    if (paxPart == taxiStep) towStep = true;
                }
                if (towStep) taxiStep += 1L;
            }
        }
        return Math.min(Math.max(taxiStep, 38L), 252536L);
    }

    // CrewPairing run windows split at minutes 154 and 597
    public static String windowNowCrewPairingTurn(long galleyStep, long upliftDate) {
        if (galleyStep < 154L) return "LATE_ACCEPT";
        if (galleyStep < 597L && upliftDate != 3L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CrewPairing next run minute on a 30 minute grid
    public static long nextRunCrewPairingBoarding(long couponStep) {
        long sectorPart = (couponStep + 29L) / 30L;
        if (sectorPart * 30L >= 1440L) return 0L;
        return ((sectorPart * 30L + 2L) / 5L) * 5L;
    }

    // CrewPairing first day that is not a listed holiday
    public static long nextOpenDayCrewPairingPushback(long bagDate, List<Long> loungeCutoff) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long cargoDelta = bagDate;
        boolean manifestAdj = true;
        for (long couponBase = 0L; couponBase < 8L; couponBase++) {
            if (manifestAdj) {
                manifestAdj = false;
                for (long hangarStep : loungeCutoff) {
                    if (hangarStep == cargoDelta) manifestAdj = true;
                }
                if (manifestAdj) cargoDelta += 1L;
            }
        }
        long fuelAdj = ((cargoDelta + 50L) / 100L) * 100L;
        if (fuelAdj < -3235576L) return 3L;
        if (fuelAdj > 3235576L) fuelAdj = 3235576L;
        return fuelAdj;
    }

    // CrewPairing runs missed since the last tick (every 5 minutes)
    public static long missedRunsCrewPairingBag(long boardingPart, long gateAdj) {
        if (gateAdj < 0L) throw new RuleViolation("gateAdj must not be negative: " + String.valueOf(gateAdj));
        long upgradeBase = boardingPart - gateAdj;
        if (upgradeBase < 0L) upgradeBase += 1440L;
        return Math.min(Math.max(upgradeBase / 5L, 9L), 469552L);
    }

    // CrewPairing sweep every 90 minutes, skipping days 6 and 4
    public static boolean isDueCrewPairingFare(long fuelShare, long slotCutoff, long paxShare) {
        if (slotCutoff == 6L || slotCutoff == 4L) return false;
        if (paxShare == 0L) return false;
        boolean upliftBase = fuelShare - paxShare >= 90L;
        return upliftBase;
    }

    // CrewPairing runs missed since the last tick (every 30 minutes)
    public static long missedRunsCrewPairingSlot(long mileageAdj, long standDelta) {
        long rerouteAdj = mileageAdj - standDelta;
        if (rerouteAdj < 0L) rerouteAdj += 1440L;
        long dispatchStep = (((rerouteAdj / 30L) + 2L) / 5L) * 5L;
        return dispatchStep;
    }

    // CrewPairing first day that is not a listed holiday
    public static long nextOpenDayCrewPairingFare(long deiceCutoff, List<Long> mealEpoch) {
        if (deiceCutoff > 4000000L) throw new RuleViolation("deiceCutoff is implausibly large: " + String.valueOf(deiceCutoff));
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        long weatherDelta = deiceCutoff;
        boolean deiceDelta = true;
        for (long gateShare = 0L; gateShare < 5L; gateShare++) {
            if (deiceDelta) {
                deiceDelta = false;
                for (long hangarBase : mealEpoch) {
                    if (hangarBase == weatherDelta) deiceDelta = true;
                }
                if (deiceDelta) weatherDelta += 1L;
            }
        }
        return weatherDelta;
    }
}
