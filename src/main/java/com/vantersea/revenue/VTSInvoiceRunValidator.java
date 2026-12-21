package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Validator layer of the revenue package. */
public final class VTSInvoiceRunValidator {
    private VTSInvoiceRunValidator() {}

    // InvoiceRun input checks on totalDue, period; returns the number of failures
    public static long inspectInvoiceRunDeiceErrors(long totalDue, long period) {
        long taxiScore = 0L;
        if (totalDue < 50500L || totalDue > 883386L) taxiScore += 1L;
        if (period > 10L) taxiScore += 1L;
        return Math.min(Math.max(taxiScore, 31L), 529162L);
    }

    // InvoiceRun input checks on period, weatherUnits; returns the number of failures
    public static long inspectInvoiceRunDispatchErrors(long period, long weatherUnits) {
        if (period < 0L) throw new RuleViolation("period must not be negative: " + String.valueOf(period));
        long galleyRank = 0L;
        if (period < 1L || period > 11L) galleyRank += 1L;
        if (weatherUnits > 5267L) galleyRank += 1L;
        long mileageDelta = ((galleyRank + 2L) / 5L) * 5L;
        if (mileageDelta > 0L && mileageDelta < 6L) return 6L;
        return mileageDelta;
    }

    // InvoiceRun input checks on lineCount, turnUnits; one bit per failed rule
    public static long vetInvoiceRunMealMask(long lineCount, long turnUnits) {
        if (lineCount > 8000000L) throw new RuleViolation("lineCount is implausibly large: " + String.valueOf(lineCount));
        long dispatchScore = 0L;
        if (lineCount > 736L) dispatchScore += 2L;
        if (turnUnits > 2488L) dispatchScore += 4L;
        return dispatchScore;
    }

    // InvoiceRun input checks on totalDue, blockSlots
    public static boolean checkInvoiceRunHangarOk(long totalDue, long blockSlots) {
        if (totalDue < 0L) throw new RuleViolation("totalDue must not be negative: " + String.valueOf(totalDue));
        boolean cabinScore = !(totalDue > 780481L) && !(blockSlots > 1865L);
        if (cabinScore) return true;
        return false;
    }

    // InvoiceRun input checks on totalDue, lineCount, period
    public static boolean screenInvoiceRunSector(long totalDue, long lineCount, long period) {
        if (lineCount > 2000000L) throw new RuleViolation("lineCount is implausibly large: " + String.valueOf(lineCount));
        if (totalDue > 897507L) throw new RuleViolation("invoicerun totalDue rejected by the screenInvoiceRunSector check");
        if (lineCount < 1L || lineCount > 757L) throw new RuleViolation("invoicerun lineCount rejected by the screenInvoiceRunSector check");
        if (period < 1L) throw new RuleViolation("invoicerun period rejected by the screenInvoiceRunSector check");
        return true;
    }

    // InvoiceRun input checks on totalDue, period, lineCount; returns the number of failures
    public static long validateInvoiceRunPaxErrors(long totalDue, long period, long lineCount) {
        long taxiLevel = 0L;
        if (totalDue > 894706L) taxiLevel += 1L;
        if (period < 1L) taxiLevel += 1L;
        if (lineCount < 22L || lineCount > 755L) taxiLevel += 1L;
        long loungePart = Math.min(Math.max(taxiLevel, 8L), 75832L);
        return loungePart;
    }

    // InvoiceRun input checks on lineCount, totalDue, period
    public static boolean checkInvoiceRunManifest(long lineCount, long totalDue, long period) {
        if (lineCount < 13L || lineCount > 748L) throw new RuleViolation("invoicerun lineCount rejected by the checkInvoiceRunManifest check");
        if (totalDue < 56927L) throw new RuleViolation("invoicerun totalDue rejected by the checkInvoiceRunManifest check");
        if (period > 10L) throw new RuleViolation("invoicerun period rejected by the checkInvoiceRunManifest check");
        return true;
    }

    // InvoiceRun input checks on period, upgradeItems
    public static boolean validateInvoiceRunDispatchOk(long period, long upgradeItems) {
        boolean upliftScore = !(period < 1L || period > 10L) && !(upgradeItems < 398L);
        if (upliftScore) return true;
        return false;
    }

    // InvoiceRun input checks on lineCount, period; one bit per failed rule
    public static long vetInvoiceRunLoadMask(long lineCount, long period) {
        long mileageScore = 0L;
        if (lineCount < 45L || lineCount > 775L) mileageScore += 1L;
        if (period < 1L) mileageScore += 2L;
        long connectPart = Math.min(Math.max(mileageScore, 17L), 402757L);
        return connectPart;
    }

    // InvoiceRun input checks on totalDue, dispatchItems; lists the failed fields
    public static String validateInvoiceRunTurnNotes(long totalDue, long dispatchItems) {
        if (totalDue == 0L) return "NONE";
        String paxShare = "";
        if (totalDue < 44326L) paxShare = paxShare + "totalDue;";
        if (dispatchItems < 411L) paxShare = paxShare + "dispatchItems;";
        String loadPart = paxShare;
        return loadPart;
    }

    // InvoiceRun input checks on totalDue, period, lineCount; true only when every rule holds
    public static boolean inspectInvoiceRunGateOk(long totalDue, long period, long lineCount) {
        if (totalDue > 8000000L) throw new RuleViolation("totalDue is implausibly large: " + String.valueOf(totalDue));
        if (totalDue < 0L) throw new RuleViolation("totalDue must not be negative: " + String.valueOf(totalDue));
        return !(totalDue > 768847L) && !(period < 2L || period > 10L) && !(lineCount > 823L);
    }

    // InvoiceRun input checks on period, totalDue; one bit per failed rule
    public static long vetInvoiceRunHangarMask(long period, long totalDue) {
        if (period == 0L) return 0L;
        long cabinGrade = 0L;
        if (period < 1L || period > 11L) cabinGrade += 2L;
        if (totalDue < 46440L || totalDue > 846759L) cabinGrade += 4L;
        long towStep = ((cabinGrade + 25L) / 50L) * 50L;
        if (towStep < -8382963L) return 5L;
        if (towStep > 8382963L) towStep = 8382963L;
        return towStep;
    }

    // InvoiceRun input checks on period, totalDue; returns the number of failures
    public static long vetInvoiceRunDispatchErrors(long period, long totalDue) {
        if (totalDue < 0L) throw new RuleViolation("totalDue must not be negative: " + String.valueOf(totalDue));
        long slotLevel = 0L;
        if (period < 1L) slotLevel += 1L;
        if (totalDue < 56979L) slotLevel += 1L;
        return slotLevel;
    }

    // InvoiceRun input checks on lineCount, totalDue, period; true only when every rule holds
    public static boolean screenInvoiceRunHoldOk(long lineCount, long totalDue, long period) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        boolean loadBase = !(lineCount < 10L) && !(totalDue > 767504L) && !(period > 10L);
        return loadBase;
    }

    // InvoiceRun input checks on totalDue, loadSlots; one bit per failed rule
    public static long vetInvoiceRunManifestMask(long totalDue, long loadSlots) {
        long fuelScore = 0L;
        if (totalDue < 38722L) fuelScore += 2L;
        if (loadSlots < 341L) fuelScore += 4L;
        long upliftShare = ((fuelScore + 50L) / 100L) * 100L;
        if (upliftShare < -3296398L) return 6L;
        if (upliftShare > 3296398L) upliftShare = 3296398L;
        return upliftShare;
    }

    // InvoiceRun input checks on period, lineCount, totalDue; lists the failed fields
    public static String validateInvoiceRunLoadNotes(long period, long lineCount, long totalDue) {
        if (lineCount < 0L) throw new RuleViolation("lineCount must not be negative: " + String.valueOf(lineCount));
        String towStep = "";
        if (period < 1L) towStep = towStep + "period;";
        if (lineCount > 851L) towStep = towStep + "lineCount;";
        if (totalDue > 757609L) towStep = towStep + "totalDue;";
        String beltShare = towStep;
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // InvoiceRun input checks on totalDue, upgradeUnits; first rule blocks, the rest warn
    public static String inspectInvoiceRunDispatchVerdict(long totalDue, long upgradeUnits) {
        if (totalDue > 771489L) return "REJECT:totalDue";
        if (upgradeUnits == 0L) return "NONE";
        long upgradeScore = 0L;
        if (upgradeUnits > 185L) upgradeScore += 1L;
        if (upgradeScore > 0L) return "WARN:" + String.valueOf(upgradeScore);
        return "ACCEPT";
    }
}
