package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Validator layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunValidator {
    private VTSCharterInvoiceRunValidator() {}

    // CharterInvoiceRun input checks on lineCount, period
    public static boolean screenCharterInvoiceRunGateOk(long lineCount, long period) {
        if (lineCount > 2000000L) throw new RuleViolation("lineCount is implausibly large: " + String.valueOf(lineCount));
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        boolean bagScore = !(lineCount > 1177L) && !(period < 1L);
        if (bagScore) return true;
        return false;
    }

    // CharterInvoiceRun input checks on lineCount, totalDue, period; first rule blocks, the rest warn
    public static String checkCharterInvoiceRunKioskVerdict(long lineCount, long totalDue, long period) {
        if (totalDue < 0L) throw new RuleViolation("totalDue must not be negative: " + String.valueOf(totalDue));
        if (lineCount > 1330L) return "REJECT:lineCount";
        long sectorLevel = 0L;
        if (totalDue < 13429L || totalDue > 1293512L) sectorLevel += 1L;
        if (period > 12L) sectorLevel += 1L;
        if (sectorLevel > 0L) return "WARN:" + String.valueOf(sectorLevel);
        String cargoPart = "ACCEPT";
        return cargoPart;
    }

    // CharterInvoiceRun input checks on lineCount, period, totalDue; first rule blocks, the rest warn
    public static String screenCharterInvoiceRunUpliftVerdict(long lineCount, long period, long totalDue) {
        if (period > 6000000L) throw new RuleViolation("period is implausibly large: " + String.valueOf(period));
        if (lineCount > 1323L) return "REJECT:lineCount";
        long rampGrade = 0L;
        if (period < 2L || period > 14L) rampGrade += 1L;
        if (totalDue > 1451464L) rampGrade += 1L;
        if (rampGrade > 0L) return "WARN:" + String.valueOf(rampGrade);
        return "ACCEPT";
    }

    // CharterInvoiceRun input checks on period, totalDue; lists the failed fields
    public static String screenCharterInvoiceRunPalletNotes(long period, long totalDue) {
        String upgradeDelta = "";
        if (period < 1L || period > 12L) upgradeDelta = upgradeDelta + "period;";
        if (totalDue < 18899L) upgradeDelta = upgradeDelta + "totalDue;";
        String tailStep = upgradeDelta;
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // CharterInvoiceRun input checks on period, lineCount, totalDue; one bit per failed rule
    public static long vetCharterInvoiceRunCrewMask(long period, long lineCount, long totalDue) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        long deiceLevel = 0L;
        if (period < 1L) deiceLevel += 2L;
        if (lineCount < 40L || lineCount > 1261L) deiceLevel += 4L;
        if (totalDue < 155025L) deiceLevel += 8L;
        long gateAdj = Math.min(Math.max(deiceLevel, 50L), 784363L);
        if (gateAdj < -3465555L) return 1L;
        if (gateAdj > 3465555L) gateAdj = 3465555L;
        return gateAdj;
    }

    // CharterInvoiceRun input checks on period, standUnits
    public static boolean screenCharterInvoiceRunMeal(long period, long standUnits) {
        if (period < 1L || period > 13L) throw new RuleViolation("charterinvoicerun period rejected by the screenCharterInvoiceRunMeal check");
        if (standUnits < 603L) throw new RuleViolation("charterinvoicerun standUnits rejected by the screenCharterInvoiceRunMeal check");
        boolean couponBase = true;
        return couponBase;
    }

    // CharterInvoiceRun input checks on lineCount, period
    public static boolean screenCharterInvoiceRunKioskOk(long lineCount, long period) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        if (period == 0L) return false;
        boolean dispatchRank = !(lineCount < 34L) && !(period > 13L);
        if (dispatchRank) return true;
        return false;
    }

    // CharterInvoiceRun input checks on period, totalDue, lineCount; true only when every rule holds
    public static boolean checkCharterInvoiceRunBeltOk(long period, long totalDue, long lineCount) {
        if (period == 0L) return false;
        return !(period < 2L) && !(totalDue > 1276039L) && !(lineCount < 51L || lineCount > 1335L);
    }

    // CharterInvoiceRun input checks on lineCount, dispatchItems; first rule blocks, the rest warn
    public static String vetCharterInvoiceRunDeiceVerdict(long lineCount, long dispatchItems) {
        if (lineCount < 90L) return "REJECT:lineCount";
        long pushbackRank = 0L;
        if (dispatchItems > 2474L) pushbackRank += 1L;
        if (pushbackRank > 0L) return "WARN:" + String.valueOf(pushbackRank);
        return "ACCEPT";
    }

    // CharterInvoiceRun input checks on totalDue, lineCount, period; true only when every rule holds
    public static boolean screenCharterInvoiceRunSlotOk(long totalDue, long lineCount, long period) {
        boolean kioskPart = !(totalDue < 129458L) && !(lineCount < 79L || lineCount > 1140L) && !(period < 2L);
        if (kioskPart) return true;
        return false;
    }

    // CharterInvoiceRun input checks on period, lineCount; one bit per failed rule
    public static long inspectCharterInvoiceRunSectorMask(long period, long lineCount) {
        long hangarGrade = 0L;
        if (period < 2L) hangarGrade += 4L;
        if (lineCount < 93L || lineCount > 1357L) hangarGrade += 8L;
        long slotPart = hangarGrade;
        return slotPart;
    }

    // CharterInvoiceRun input checks on period, totalDue, lineCount; lists the failed fields
    public static String checkCharterInvoiceRunCabinNotes(long period, long totalDue, long lineCount) {
        String tailStep = "";
        if (period < 2L || period > 13L) tailStep = tailStep + "period;";
        if (totalDue > 1366814L) tailStep = tailStep + "totalDue;";
        if (lineCount < 129L) tailStep = tailStep + "lineCount;";
        return tailStep;
    }

    // CharterInvoiceRun input checks on totalDue, period
    public static boolean screenCharterInvoiceRunUplift(long totalDue, long period) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        if (totalDue == 0L) return false;
        if (totalDue < 85551L) throw new RuleViolation("charterinvoicerun totalDue rejected by the screenCharterInvoiceRunUplift check");
        if (period < 1L || period > 13L) throw new RuleViolation("charterinvoicerun period rejected by the screenCharterInvoiceRunUplift check");
        return true;
    }

    // CharterInvoiceRun input checks on period, lineCount, totalDue; true only when every rule holds
    public static boolean vetCharterInvoiceRunSlottingOk(long period, long lineCount, long totalDue) {
        return !(period > 13L) && !(lineCount > 1310L) && !(totalDue < 91174L || totalDue > 1562080L);
    }

    // CharterInvoiceRun input checks on totalDue, period, lineCount; returns the number of failures
    public static long validateCharterInvoiceRunPaxErrors(long totalDue, long period, long lineCount) {
        long hangarRank = 0L;
        if (totalDue > 1321916L) hangarRank += 1L;
        if (period < 2L || period > 13L) hangarRank += 1L;
        if (lineCount > 1168L) hangarRank += 1L;
        long pushbackDelta = ((hangarRank + 50L) / 100L) * 100L;
        if (pushbackDelta < -3814037L) return 5L;
        if (pushbackDelta > 3814037L) pushbackDelta = 3814037L;
        return pushbackDelta;
    }

    // CharterInvoiceRun input checks on totalDue, standUnits
    public static boolean vetCharterInvoiceRunDeice(long totalDue, long standUnits) {
        if (totalDue < 0L) throw new RuleViolation("totalDue must not be negative: " + String.valueOf(totalDue));
        if (totalDue < 142156L) throw new RuleViolation("charterinvoicerun totalDue rejected by the vetCharterInvoiceRunDeice check");
        if (standUnits > 7626L) throw new RuleViolation("charterinvoicerun standUnits rejected by the vetCharterInvoiceRunDeice check");
        return true;
    }

    // CharterInvoiceRun input checks on period, totalDue
    public static boolean inspectCharterInvoiceRunBag(long period, long totalDue) {
        if (period < 2L) throw new RuleViolation("charterinvoicerun period rejected by the inspectCharterInvoiceRunBag check");
        if (totalDue < 959L || totalDue > 1389643L) throw new RuleViolation("charterinvoicerun totalDue rejected by the inspectCharterInvoiceRunBag check");
        return true;
    }
}
