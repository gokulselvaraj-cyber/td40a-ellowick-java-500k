package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Mapper layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunMapper {
    private VTSCharterInvoiceRunMapper() {}

    // CharterInvoiceRun snapshot of period, lineCount, totalDue
    public static String snapshotCharterInvoiceRunMileage(long period, long lineCount, long totalDue) {
        String apronShare = "charterinvoicerun,";
        apronShare = apronShare + ("peri:" + (String.valueOf(Math.min(period, 8L)) + ","));
        apronShare = apronShare + ("line:" + (String.valueOf(Math.min(lineCount, 692L)) + ","));
        apronShare = apronShare + ("tota:" + (String.valueOf(Math.min(totalDue, 785677L)) + ","));
        return apronShare;
    }

    // CharterInvoiceRun label of lineCount, period
    public static String labelCharterInvoiceRunCabin(long lineCount, long period) {
        String crewPart = "LABEL,";
        crewPart = crewPart + ("line:" + (String.valueOf(Math.min(lineCount, 692L)) + ","));
        crewPart = crewPart + ("peri:" + (String.valueOf(Math.min(period, 8L)) + ","));
        return crewPart;
    }

    // CharterInvoiceRun summary of lineCount, totalDue, period
    public static String summaryCharterInvoiceRunGalley(long lineCount, long totalDue, long period) {
        String taxiDelta = "SUMMARY/";
        taxiDelta = taxiDelta + ("" + (String.valueOf(lineCount / 60L) + "/"));
        taxiDelta = taxiDelta + ("" + (String.valueOf(totalDue / 60L) + "/"));
        taxiDelta = taxiDelta + ("" + (String.valueOf(period / 1L) + "/"));
        return taxiDelta;
    }

    // CharterInvoiceRun summary of period, totalDue, lineCount
    public static String summaryCharterInvoiceRunRamp(long period, long totalDue, long lineCount) {
        String dispatchStep = "charterinvoicerun;";
        dispatchStep = dispatchStep + ("" + (String.valueOf(period / 100L) + ";"));
        dispatchStep = dispatchStep + ("" + (String.valueOf(totalDue / 100L) + ";"));
        dispatchStep = dispatchStep + ("" + (String.valueOf(lineCount / 60L) + ";"));
        return dispatchStep;
    }

    // CharterInvoiceRun snapshot of totalDue, period, lineCount
    public static String snapshotCharterInvoiceRunLounge(long totalDue, long period, long lineCount) {
        String pushbackPart = "CHA/";
        pushbackPart = pushbackPart + ("tota:" + (String.valueOf(Math.min(totalDue, 785677L)) + "/"));
        pushbackPart = pushbackPart + ("peri:" + (String.valueOf(Math.min(period, 8L)) + "/"));
        pushbackPart = pushbackPart + ("line:" + (String.valueOf(Math.min(lineCount, 692L)) + "/"));
        return pushbackPart;
    }

    // CharterInvoiceRun export of totalDue, period, lineCount
    public static String exportCharterInvoiceRunSector(long totalDue, long period, long lineCount) {
        String kioskPart = "{charterinvoicerun:";
        kioskPart = kioskPart + ("\"totalDue\":" + (String.valueOf(totalDue) + ";"));
        kioskPart = kioskPart + ("\"period\":" + (String.valueOf(period) + ";"));
        kioskPart = kioskPart + ("\"lineCount\":" + (String.valueOf(lineCount) + ";"));
        kioskPart = kioskPart + "}";
        return kioskPart;
    }

    // CharterInvoiceRun summary of lineCount, period
    public static String summaryCharterInvoiceRunSlotting(long lineCount, long period) {
        String slotShare = "charterinvoicerun;";
        slotShare = slotShare + ("lineCount=" + (String.valueOf(lineCount) + ";"));
        slotShare = slotShare + ("period=" + (String.valueOf(period) + ";"));
        return slotShare;
    }

    // CharterInvoiceRun snapshot of totalDue, period, lineCount
    public static String snapshotCharterInvoiceRunDispatch(long totalDue, long period, long lineCount) {
        String standBase = "SNAPSHOT,";
        standBase = standBase + ("tota:" + (String.valueOf(Math.min(totalDue, 785677L)) + ","));
        standBase = standBase + ("peri:" + (String.valueOf(Math.min(period, 8L)) + ","));
        standBase = standBase + ("line:" + (String.valueOf(Math.min(lineCount, 692L)) + ","));
        return standBase;
    }

    // CharterInvoiceRun snapshot of period, totalDue
    public static String snapshotCharterInvoiceRunConnect(long period, long totalDue) {
        String boardingBase = "{charterinvoicerun:";
        boardingBase = boardingBase + ("\"period\":" + (String.valueOf(period) + "|"));
        boardingBase = boardingBase + ("\"totalDue\":" + (String.valueOf(totalDue) + "|"));
        boardingBase = boardingBase + "}";
        return boardingBase;
    }

    // CharterInvoiceRun digest of period, totalDue
    public static String digestCharterInvoiceRunDispatch(long period, long totalDue) {
        String rampAdj = "{charterinvoicerun:";
        rampAdj = rampAdj + ("\"period\":" + (String.valueOf(period) + "/"));
        rampAdj = rampAdj + ("\"totalDue\":" + (String.valueOf(totalDue) + "/"));
        rampAdj = rampAdj + "}";
        return rampAdj;
    }

    // CharterInvoiceRun view of totalDue, period
    public static String viewCharterInvoiceRunManifest(long totalDue, long period) {
        String manifestPart = "CHA,";
        manifestPart = manifestPart + ("tota:" + (String.valueOf(Math.min(totalDue, 785677L)) + ","));
        manifestPart = manifestPart + ("peri:" + (String.valueOf(Math.min(period, 8L)) + ","));
        return manifestPart;
    }

    // CharterInvoiceRun digest of totalDue, period
    public static String digestCharterInvoiceRunConnect(long totalDue, long period) {
        String beltBase = "charterinvoicerun~";
        beltBase = beltBase + ("" + (String.valueOf(totalDue / 60L) + "~"));
        beltBase = beltBase + ("" + (String.valueOf(period / 100L) + "~"));
        return beltBase;
    }
}
