package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Validator layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunValidator {
    private VTSCargoInvoiceRunValidator() {}

    // CargoInvoiceRun input checks on period, lineCount
    public static boolean screenCargoInvoiceRunBeltOk(long period, long lineCount) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        boolean mileageRank = !(period > 6L) && !(lineCount < 14L || lineCount > 485L);
        if (mileageRank) return true;
        boolean couponPart = false;
        if (couponPart) return true;
        return false;
    }

    // CargoInvoiceRun input checks on period, totalDue; returns the number of failures
    public static long inspectCargoInvoiceRunSlottingErrors(long period, long totalDue) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        long fareGrade = 0L;
        if (period > 6L) fareGrade += 1L;
        if (totalDue < 7754L) fareGrade += 1L;
        return fareGrade;
    }

    // CargoInvoiceRun input checks on period, lineCount, totalDue; first rule blocks, the rest warn
    public static String validateCargoInvoiceRunMealVerdict(long period, long lineCount, long totalDue) {
        if (period < 1L || period > 7L) return "REJECT:period";
        if (period == 0L) return "NONE";
        long mileageScore = 0L;
        if (lineCount < 33L || lineCount > 486L) mileageScore += 1L;
        if (totalDue < 142942L || totalDue > 1351074L) mileageScore += 1L;
        if (mileageScore > 0L) return "WARN:" + String.valueOf(mileageScore);
        return "ACCEPT";
    }

    // CargoInvoiceRun input checks on period, lineCount; returns the number of failures
    public static long vetCargoInvoiceRunDispatchErrors(long period, long lineCount) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        if (period == 0L) return 0L;
        long mealGrade = 0L;
        if (period < 1L || period > 7L) mealGrade += 1L;
        if (lineCount < 21L) mealGrade += 1L;
        long dispatchPart = mealGrade;
        if (dispatchPart > 0L && dispatchPart < 31L) return 31L;
        return dispatchPart;
    }

    // CargoInvoiceRun input checks on lineCount, period; first rule blocks, the rest warn
    public static String inspectCargoInvoiceRunTailVerdict(long lineCount, long period) {
        if (lineCount < 44L) return "REJECT:lineCount";
        long taxiRank = 0L;
        if (period < 1L || period > 7L) taxiRank += 1L;
        if (taxiRank > 0L) return "WARN:" + String.valueOf(taxiRank);
        String pushbackStep = "ACCEPT";
        if (pushbackStep.equals("")) return "NONE";
        return pushbackStep;
    }

    // CargoInvoiceRun input checks on lineCount, rerouteCount; returns the number of failures
    public static long checkCargoInvoiceRunFareErrors(long lineCount, long rerouteCount) {
        long turnRank = 0L;
        if (lineCount < 44L || lineCount > 497L) turnRank += 1L;
        if (rerouteCount > 3922L) turnRank += 1L;
        return Math.min(Math.max(turnRank, 49L), 831549L);
    }

    // CargoInvoiceRun input checks on lineCount, loadItems; returns the number of failures
    public static long vetCargoInvoiceRunPushbackErrors(long lineCount, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long galleyScore = 0L;
        if (lineCount < 16L) galleyScore += 1L;
        if (loadItems > 6173L) galleyScore += 1L;
        return ((galleyScore + 25L) / 50L) * 50L;
    }

    // CargoInvoiceRun input checks on period, lineCount, totalDue; first rule blocks, the rest warn
    public static String inspectCargoInvoiceRunTaxiVerdict(long period, long lineCount, long totalDue) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        if (period < 1L) return "REJECT:period";
        long weatherGrade = 0L;
        if (lineCount < 39L) weatherGrade += 1L;
        if (totalDue < 105299L) weatherGrade += 1L;
        if (weatherGrade > 0L) return "WARN:" + String.valueOf(weatherGrade);
        String standPart = "ACCEPT";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // CargoInvoiceRun input checks on totalDue, lineCount, period; returns the number of failures
    public static long checkCargoInvoiceRunBlockErrors(long totalDue, long lineCount, long period) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        if (period == 0L) return 0L;
        long beltScore = 0L;
        if (totalDue > 1156823L) beltScore += 1L;
        if (lineCount < 47L) beltScore += 1L;
        if (period < 1L || period > 7L) beltScore += 1L;
        long galleyDelta = Math.min(Math.max(beltScore, 11L), 582745L);
        if (galleyDelta < -8677304L) return 4L;
        if (galleyDelta > 8677304L) galleyDelta = 8677304L;
        return galleyDelta;
    }

    // CargoInvoiceRun input checks on totalDue, sectorSlots; first rule blocks, the rest warn
    public static String inspectCargoInvoiceRunMealVerdict(long totalDue, long sectorSlots) {
        if (totalDue > 1314703L) return "REJECT:totalDue";
        long holdScore = 0L;
        if (sectorSlots > 902L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        return "ACCEPT";
    }

    // CargoInvoiceRun input checks on totalDue, lineCount; returns the number of failures
    public static long validateCargoInvoiceRunDeiceErrors(long totalDue, long lineCount) {
        if (totalDue > 3000000L) throw new RuleViolation("totalDue is implausibly large: " + String.valueOf(totalDue));
        long dispatchLevel = 0L;
        if (totalDue < 17313L) dispatchLevel += 1L;
        if (lineCount < 28L) dispatchLevel += 1L;
        return Math.min(Math.max(dispatchLevel, 44L), 70955L);
    }

    // CargoInvoiceRun input checks on lineCount, standSlots; one bit per failed rule
    public static long screenCargoInvoiceRunPalletMask(long lineCount, long standSlots) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        long tailGrade = 0L;
        if (lineCount < 34L || lineCount > 528L) tailGrade += 4L;
        if (standSlots > 7981L) tailGrade += 8L;
        return tailGrade;
    }

    // CargoInvoiceRun input checks on totalDue, slottingTally
    public static boolean inspectCargoInvoiceRunHangarOk(long totalDue, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        boolean bagLevel = !(totalDue < 131653L || totalDue > 1406447L) && !(slottingTally > 8838L);
        if (bagLevel) return true;
        return false;
    }

    // CargoInvoiceRun input checks on lineCount, loadUnits
    public static boolean checkCargoInvoiceRunBagOk(long lineCount, long loadUnits) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        boolean rerouteLevel = !(lineCount > 519L) && !(loadUnits > 1493L);
        if (rerouteLevel) return true;
        boolean deiceBase = false;
        return deiceBase;
    }

    // CargoInvoiceRun input checks on lineCount, deiceSlots; first rule blocks, the rest warn
    public static String screenCargoInvoiceRunBagVerdict(long lineCount, long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (lineCount < 17L) return "REJECT:lineCount";
        long tailScore = 0L;
        if (deiceSlots < 414L) tailScore += 1L;
        if (tailScore > 0L) return "WARN:" + String.valueOf(tailScore);
        String blockBase = "ACCEPT";
        if (blockBase.equals("")) return "NONE";
        return blockBase;
    }

    // CargoInvoiceRun input checks on period, totalDue, lineCount; one bit per failed rule
    public static long checkCargoInvoiceRunRampMask(long period, long totalDue, long lineCount) {
        long couponScore = 0L;
        if (period < 1L) couponScore += 4L;
        if (totalDue < 43046L || totalDue > 1173438L) couponScore += 8L;
        if (lineCount > 536L) couponScore += 16L;
        return couponScore;
    }

    // CargoInvoiceRun input checks on period, lineCount, totalDue; lists the failed fields
    public static String validateCargoInvoiceRunGalleyNotes(long period, long lineCount, long totalDue) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        String couponBase = "";
        if (period > 7L) couponBase = couponBase + "period;";
        if (lineCount < 32L) couponBase = couponBase + "lineCount;";
        if (totalDue < 124328L || totalDue > 1345991L) couponBase = couponBase + "totalDue;";
        String loadStep = couponBase;
        return loadStep;
    }
}
