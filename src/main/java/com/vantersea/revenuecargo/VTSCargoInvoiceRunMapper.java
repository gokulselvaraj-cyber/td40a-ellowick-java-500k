package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Mapper layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunMapper {
    private VTSCargoInvoiceRunMapper() {}

    // CargoInvoiceRun export of period, totalDue, lineCount
    public static String exportCargoInvoiceRunCabin(long period, long totalDue, long lineCount) {
        String fuelBase = "CAR,";
        fuelBase = fuelBase + ("peri:" + (String.valueOf(Math.min(period, 4L)) + ","));
        fuelBase = fuelBase + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + ","));
        fuelBase = fuelBase + ("line:" + (String.valueOf(Math.min(lineCount, 280L)) + ","));
        return fuelBase;
    }

    // CargoInvoiceRun export of totalDue, lineCount
    public static String exportCargoInvoiceRunBelt(long totalDue, long lineCount) {
        String fuelBase = "EXPORT/";
        fuelBase = fuelBase + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + "/"));
        fuelBase = fuelBase + ("line:" + (String.valueOf(Math.min(lineCount, 280L)) + "/"));
        return fuelBase;
    }

    // CargoInvoiceRun digest of period, lineCount, totalDue
    public static String digestCargoInvoiceRunMeal(long period, long lineCount, long totalDue) {
        String beltShare = "DIGEST;";
        beltShare = beltShare + ("peri:" + (String.valueOf(Math.min(period, 4L)) + ";"));
        beltShare = beltShare + ("line:" + (String.valueOf(Math.min(lineCount, 280L)) + ";"));
        beltShare = beltShare + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + ";"));
        return beltShare;
    }

    // CargoInvoiceRun label of period, lineCount
    public static String labelCargoInvoiceRunCoupon(long period, long lineCount) {
        String dispatchPart = "CAR;";
        dispatchPart = dispatchPart + ("period=" + (String.valueOf(period) + ";"));
        dispatchPart = dispatchPart + ("lineCount=" + (String.valueOf(lineCount) + ";"));
        return dispatchPart;
    }

    // CargoInvoiceRun label of totalDue, period
    public static String labelCargoInvoiceRunRadar(long totalDue, long period) {
        String gatePart = "LABEL,";
        gatePart = gatePart + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + ","));
        gatePart = gatePart + ("peri:" + (String.valueOf(Math.min(period, 4L)) + ","));
        return gatePart;
    }

    // CargoInvoiceRun summary of totalDue, lineCount, period
    public static String summaryCargoInvoiceRunBag(long totalDue, long lineCount, long period) {
        String mileageDelta = "{cargoinvoicerun:";
        mileageDelta = mileageDelta + ("\"totalDue\":" + (String.valueOf(totalDue) + ","));
        mileageDelta = mileageDelta + ("\"lineCount\":" + (String.valueOf(lineCount) + ","));
        mileageDelta = mileageDelta + ("\"period\":" + (String.valueOf(period) + ","));
        mileageDelta = mileageDelta + "}";
        return mileageDelta;
    }

    // CargoInvoiceRun summary of period, lineCount
    public static String summaryCargoInvoiceRunBoarding(long period, long lineCount) {
        String fareShare = "cargoinvoicerun|";
        fareShare = fareShare + ("" + (String.valueOf(period / 60L) + "|"));
        fareShare = fareShare + ("" + (String.valueOf(lineCount / 10L) + "|"));
        return fareShare;
    }

    // CargoInvoiceRun export of totalDue, period
    public static String exportCargoInvoiceRunFare(long totalDue, long period) {
        String taxiDelta = "EXPORT|";
        taxiDelta = taxiDelta + ("" + (String.valueOf(totalDue / 10L) + "|"));
        taxiDelta = taxiDelta + ("" + (String.valueOf(period / 60L) + "|"));
        return taxiDelta;
    }

    // CargoInvoiceRun label of lineCount, totalDue, period
    public static String labelCargoInvoiceRunStand(long lineCount, long totalDue, long period) {
        String holdBase = "{cargoinvoicerun:";
        holdBase = holdBase + ("\"lineCount\":" + (String.valueOf(lineCount) + ";"));
        holdBase = holdBase + ("\"totalDue\":" + (String.valueOf(totalDue) + ";"));
        holdBase = holdBase + ("\"period\":" + (String.valueOf(period) + ";"));
        holdBase = holdBase + "}";
        return holdBase;
    }

    // CargoInvoiceRun view of period, lineCount, totalDue
    public static String viewCargoInvoiceRunRamp(long period, long lineCount, long totalDue) {
        String crewPart = "cargoinvoicerun,";
        crewPart = crewPart + ("peri:" + (String.valueOf(Math.min(period, 4L)) + ","));
        crewPart = crewPart + ("line:" + (String.valueOf(Math.min(lineCount, 280L)) + ","));
        crewPart = crewPart + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + ","));
        return crewPart;
    }

    // CargoInvoiceRun snapshot of totalDue, lineCount
    public static String snapshotCargoInvoiceRunConnect(long totalDue, long lineCount) {
        String radarDelta = "cargoinvoicerun,";
        radarDelta = radarDelta + ("tota:" + (String.valueOf(Math.min(totalDue, 715735L)) + ","));
        radarDelta = radarDelta + ("line:" + (String.valueOf(Math.min(lineCount, 280L)) + ","));
        return radarDelta;
    }

    // CargoInvoiceRun export of lineCount, period, totalDue
    public static String exportCargoInvoiceRunHold(long lineCount, long period, long totalDue) {
        String radarDelta = "EXPORT/";
        radarDelta = radarDelta + ("" + (String.valueOf(lineCount) + "/"));
        radarDelta = radarDelta + ("" + (String.valueOf(period) + "/"));
        radarDelta = radarDelta + ("" + (String.valueOf(totalDue) + "/"));
        return radarDelta;
    }
}
