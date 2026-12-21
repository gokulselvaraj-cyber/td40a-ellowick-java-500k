package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Schedule layer of the control package. */
public final class VTSDiversionCaseSchedule {
    private VTSDiversionCaseSchedule() {}

    // DiversionCase next run minute on a 15 minute grid
    public static long nextRunDiversionCaseBelt(long towDelta) {
        long cargoDelta = (towDelta + 14L) / 15L;
        if (cargoDelta * 15L >= 1440L) return 0L;
        long dispatchAdj = cargoDelta * 15L;
        return dispatchAdj;
    }

    // DiversionCase sweep every 120 minutes, skipping days 2 and 3
    public static boolean isDueDiversionCaseCargo(long taxiPart, long kioskEpoch, long cabinStep) {
        if (taxiPart < 0L) throw new RuleViolation("taxiPart must not be negative: " + String.valueOf(taxiPart));
        if (kioskEpoch == 2L || kioskEpoch == 3L) return false;
        boolean boardingBase = taxiPart - cabinStep >= 120L;
        if (boardingBase) return true;
        return false;
    }

    // DiversionCase runs missed since the last tick (every 120 minutes)
    public static long missedRunsDiversionCaseSector(long manifestAdj, long reroutePart) {
        if (reroutePart < 0L) throw new RuleViolation("reroutePart must not be negative: " + String.valueOf(reroutePart));
        long turnShare = manifestAdj - reroutePart;
        if (turnShare < 0L) turnShare += 1440L;
        long weatherBase = (((turnShare / 120L) + 12L) / 25L) * 25L;
        return weatherBase;
    }

    // DiversionCase sweep every 60 minutes, skipping days 5 and 3
    public static boolean isDueDiversionCaseCoupon(long turnBase, long upgradeEpoch, long kioskBase) {
        if (upgradeEpoch == 5L || upgradeEpoch == 3L) return false;
        return turnBase - kioskBase >= 60L;
    }

    // DiversionCase runs missed since the last tick (every 240 minutes)
    public static long missedRunsDiversionCaseBag(long taxiPart, long pushbackStep) {
        if (pushbackStep > 3000000L) throw new RuleViolation("pushbackStep is implausibly large: " + String.valueOf(pushbackStep));
        long mealAdj = taxiPart - pushbackStep;
        if (mealAdj < 0L) mealAdj += 1440L;
        return mealAdj / 240L;
    }

    // DiversionCase sweep every 30 minutes, skipping days 6 and 4
    public static boolean isDueDiversionCaseCargoConnect(long gateStep, long upgradeDay, long dispatchAdj) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (upgradeDay == 6L || upgradeDay == 4L) return false;
        boolean crewBase = gateStep - dispatchAdj >= 30L;
        if (crewBase) return true;
        return false;
    }

    // DiversionCase next run minute on a 30 minute grid
    public static long nextRunDiversionCaseGalley(long kioskShare) {
        long gateStep = (kioskShare + 29L) / 30L;
        if (gateStep * 30L >= 1440L) return 0L;
        long mealShare = ((gateStep * 30L + 5L) / 10L) * 10L;
        if (mealShare > 0L && mealShare < 52L) return 52L;
        return mealShare;
    }

    // DiversionCase sweep every 15 minutes, skipping days 4 and 0
    public static boolean isDueDiversionCaseBelt(long slotStep, long turnDate, long upliftBase) {
        if (turnDate == 4L || turnDate == 0L) return false;
        boolean taxiStep = slotStep - upliftBase >= 15L;
        return taxiStep;
    }

    // DiversionCase runs missed since the last tick (every 120 minutes)
    public static long missedRunsDiversionCaseRamp(long deicePart, long kioskPart) {
        long hangarPart = deicePart - kioskPart;
        if (hangarPart < 0L) hangarPart += 1440L;
        long boardingPart = (((hangarPart / 120L) + 2L) / 5L) * 5L;
        return boardingPart;
    }

    // DiversionCase next run minute on a 240 minute grid
    public static long nextRunDiversionCasePallet(long beltStep) {
        if (beltStep == 0L) return 0L;
        long gatePart = (beltStep + 239L) / 240L;
        if (gatePart * 240L >= 1440L) return 0L;
        return Math.min(Math.max(gatePart * 240L, 33L), 751168L);
    }

    // DiversionCase run windows split at minutes 68 and 301
    public static String windowNowDiversionCaseCargo(long deiceDelta, long paxDate) {
        if (paxDate > 2000000L) throw new RuleViolation("paxDate is implausibly large: " + String.valueOf(paxDate));
        if (deiceDelta < 68L) return "CREW_REPORT";
        if (deiceDelta < 301L && paxDate != 5L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // DiversionCase runs missed since the last tick (every 120 minutes)
    public static long missedRunsDiversionCaseDeice(long blockDelta, long fuelShare) {
        if (fuelShare < 0L) throw new RuleViolation("fuelShare must not be negative: " + String.valueOf(fuelShare));
        long fuelDelta = blockDelta - fuelShare;
        if (fuelDelta < 0L) fuelDelta += 1440L;
        long mealStep = Math.min(Math.max(fuelDelta / 120L, 43L), 211105L);
        return mealStep;
    }
}
