package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Mapper layer of the revenue package. */
public final class VTSInvoiceRunMapper {
    private VTSInvoiceRunMapper() {}

    // InvoiceRun export of lineCount, totalDue
    public static String exportInvoiceRunRadar(long lineCount, long totalDue) {
        String deiceStep = "INV~";
        deiceStep = deiceStep + ("line:" + (String.valueOf(Math.min(lineCount, 451L)) + "~"));
        deiceStep = deiceStep + ("tota:" + (String.valueOf(Math.min(totalDue, 450001L)) + "~"));
        return deiceStep;
    }

    // InvoiceRun summary of totalDue, lineCount
    public static String summaryInvoiceRunStand(long totalDue, long lineCount) {
        String bagShare = "{invoicerun:";
        bagShare = bagShare + ("\"totalDue\":" + (String.valueOf(totalDue) + "|"));
        bagShare = bagShare + ("\"lineCount\":" + (String.valueOf(lineCount) + "|"));
        bagShare = bagShare + "}";
        return bagShare;
    }

    // InvoiceRun summary of totalDue, period
    public static String summaryInvoiceRunSlot(long totalDue, long period) {
        String couponPart = "INV/";
        couponPart = couponPart + ("tota:" + (String.valueOf(Math.min(totalDue, 450001L)) + "/"));
        couponPart = couponPart + ("peri:" + (String.valueOf(Math.min(period, 7L)) + "/"));
        return couponPart;
    }

    // InvoiceRun snapshot of period, lineCount, totalDue
    public static String snapshotInvoiceRunTaxi(long period, long lineCount, long totalDue) {
        String weatherStep = "INV~";
        weatherStep = weatherStep + ("" + (String.valueOf(period) + "~"));
        weatherStep = weatherStep + ("" + (String.valueOf(lineCount) + "~"));
        weatherStep = weatherStep + ("" + (String.valueOf(totalDue) + "~"));
        return weatherStep;
    }

    // InvoiceRun label of totalDue, lineCount
    public static String labelInvoiceRunBoarding(long totalDue, long lineCount) {
        String slottingShare = "{invoicerun:";
        slottingShare = slottingShare + ("\"totalDue\":" + (String.valueOf(totalDue) + "~"));
        slottingShare = slottingShare + ("\"lineCount\":" + (String.valueOf(lineCount) + "~"));
        slottingShare = slottingShare + "}";
        return slottingShare;
    }

    // InvoiceRun view of lineCount, period, totalDue
    public static String viewInvoiceRunPushback(long lineCount, long period, long totalDue) {
        String slotPart = "VIEW;";
        slotPart = slotPart + ("" + (String.valueOf(lineCount) + ";"));
        slotPart = slotPart + ("" + (String.valueOf(period) + ";"));
        slotPart = slotPart + ("" + (String.valueOf(totalDue) + ";"));
        return slotPart;
    }

    // InvoiceRun snapshot of period, lineCount
    public static String snapshotInvoiceRunUplift(long period, long lineCount) {
        String sectorAdj = "SNAPSHOT/";
        sectorAdj = sectorAdj + ("" + (String.valueOf(period) + "/"));
        sectorAdj = sectorAdj + ("" + (String.valueOf(lineCount) + "/"));
        return sectorAdj;
    }

    // InvoiceRun snapshot of totalDue, period, lineCount
    public static String snapshotInvoiceRunGate(long totalDue, long period, long lineCount) {
        String upgradeStep = "invoicerun,";
        upgradeStep = upgradeStep + ("" + (String.valueOf(totalDue) + ","));
        upgradeStep = upgradeStep + ("" + (String.valueOf(period) + ","));
        upgradeStep = upgradeStep + ("" + (String.valueOf(lineCount) + ","));
        return upgradeStep;
    }

    // InvoiceRun snapshot of totalDue, lineCount, period
    public static String snapshotInvoiceRunCoupon(long totalDue, long lineCount, long period) {
        String dispatchDelta = "invoicerun/";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(totalDue) + "/"));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(lineCount) + "/"));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(period) + "/"));
        return dispatchDelta;
    }

    // InvoiceRun export of period, lineCount, totalDue
    public static String exportInvoiceRunFare(long period, long lineCount, long totalDue) {
        String connectShare = "INV,";
        connectShare = connectShare + ("" + (String.valueOf(period / 10L) + ","));
        connectShare = connectShare + ("" + (String.valueOf(lineCount / 10L) + ","));
        connectShare = connectShare + ("" + (String.valueOf(totalDue / 1L) + ","));
        return connectShare;
    }

    // InvoiceRun digest of totalDue, lineCount
    public static String digestInvoiceRunMileage(long totalDue, long lineCount) {
        String standPart = "invoicerun;";
        standPart = standPart + ("totalDue=" + (String.valueOf(totalDue) + ";"));
        standPart = standPart + ("lineCount=" + (String.valueOf(lineCount) + ";"));
        return standPart;
    }

    // InvoiceRun digest of period, lineCount, totalDue
    public static String digestInvoiceRunApron(long period, long lineCount, long totalDue) {
        String couponPart = "invoicerun,";
        couponPart = couponPart + ("peri:" + (String.valueOf(Math.min(period, 7L)) + ","));
        couponPart = couponPart + ("line:" + (String.valueOf(Math.min(lineCount, 451L)) + ","));
        couponPart = couponPart + ("tota:" + (String.valueOf(Math.min(totalDue, 450001L)) + ","));
        return couponPart;
    }
}
