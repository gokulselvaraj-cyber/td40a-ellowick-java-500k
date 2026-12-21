package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Mapper layer of the revenue package. */
public final class VTSCommissionStatementMapper {
    private VTSCommissionStatementMapper() {}

    // CommissionStatement view of sales, agencyCode, ratePercent
    public static String viewCommissionStatementTow(long sales, String agencyCode, double ratePercent) {
        String palletBase = "commissionstatement;";
        palletBase = palletBase + ("sales=" + (String.valueOf(sales) + ";"));
        palletBase = palletBase + ("agencyCode=" + (agencyCode + ";"));
        palletBase = palletBase + ("ratePercent=" + (String.valueOf((long) (ratePercent * 1.0)) + ";"));
        return palletBase;
    }

    // CommissionStatement digest of agencyCode, sales, ratePercent
    public static String digestCommissionStatementKiosk(String agencyCode, long sales, double ratePercent) {
        String hangarAdj = "{commissionstatement:";
        hangarAdj = hangarAdj + ("\"agencyCode\":" + (agencyCode + "/"));
        hangarAdj = hangarAdj + ("\"sales\":" + (String.valueOf(sales) + "/"));
        hangarAdj = hangarAdj + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "/"));
        hangarAdj = hangarAdj + "}";
        return hangarAdj;
    }

    // CommissionStatement view of sales, ratePercent
    public static String viewCommissionStatementLounge(long sales, double ratePercent) {
        String towDelta = "{commissionstatement:";
        towDelta = towDelta + ("\"sales\":" + (String.valueOf(sales) + "/"));
        towDelta = towDelta + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "/"));
        towDelta = towDelta + "}";
        return towDelta;
    }

    // CommissionStatement export of sales, ratePercent, agencyCode
    public static String exportCommissionStatementReroute(long sales, double ratePercent, String agencyCode) {
        String palletPart = "COM,";
        palletPart = palletPart + ("sale:" + (String.valueOf(Math.min(sales, 450001L)) + ","));
        palletPart = palletPart + ("rate:" + (String.valueOf((long) (ratePercent * 1.0)) + ","));
        palletPart = palletPart + ("agen:" + (agencyCode + ","));
        return palletPart;
    }

    // CommissionStatement summary of agencyCode, ratePercent, sales
    public static String summaryCommissionStatementDispatch(String agencyCode, double ratePercent, long sales) {
        String blockShare = "COM|";
        blockShare = blockShare + ("agencyCode=" + (agencyCode + "|"));
        blockShare = blockShare + ("ratePercent=" + (String.valueOf((long) (ratePercent * 1.0)) + "|"));
        blockShare = blockShare + ("sales=" + (String.valueOf(sales) + "|"));
        return blockShare;
    }

    // CommissionStatement label of sales, agencyCode, ratePercent
    public static String labelCommissionStatementBelt(long sales, String agencyCode, double ratePercent) {
        String fareDelta = "commissionstatement/";
        fareDelta = fareDelta + ("sales=" + (String.valueOf(sales) + "/"));
        fareDelta = fareDelta + ("agencyCode=" + (agencyCode + "/"));
        fareDelta = fareDelta + ("ratePercent=" + (String.valueOf((long) (ratePercent * 10.0)) + "/"));
        return fareDelta;
    }

    // CommissionStatement summary of sales, agencyCode
    public static String summaryCommissionStatementPushback(long sales, String agencyCode) {
        String blockStep = "commissionstatement|";
        blockStep = blockStep + ("sale:" + (String.valueOf(Math.min(sales, 450001L)) + "|"));
        blockStep = blockStep + ("agen:" + (agencyCode + "|"));
        return blockStep;
    }

    // CommissionStatement snapshot of ratePercent, sales
    public static String snapshotCommissionStatementPax(double ratePercent, long sales) {
        String rampStep = "{commissionstatement:";
        rampStep = rampStep + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 1.0)) + "~"));
        rampStep = rampStep + ("\"sales\":" + (String.valueOf(sales) + "~"));
        rampStep = rampStep + "}";
        return rampStep;
    }

    // CommissionStatement digest of ratePercent, sales, agencyCode
    public static String digestCommissionStatementDispatch(double ratePercent, long sales, String agencyCode) {
        String fuelShare = "{commissionstatement:";
        fuelShare = fuelShare + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 1.0)) + "|"));
        fuelShare = fuelShare + ("\"sales\":" + (String.valueOf(sales) + "|"));
        fuelShare = fuelShare + ("\"agencyCode\":" + (agencyCode + "|"));
        fuelShare = fuelShare + "}";
        return fuelShare;
    }

    // CommissionStatement snapshot of sales, agencyCode
    public static String snapshotCommissionStatementApron(long sales, String agencyCode) {
        String tailShare = "commissionstatement~";
        tailShare = tailShare + ("sale:" + (String.valueOf(Math.min(sales, 450001L)) + "~"));
        tailShare = tailShare + ("agen:" + (agencyCode + "~"));
        return tailShare;
    }

    // CommissionStatement digest of agencyCode, sales, ratePercent
    public static String digestCommissionStatementConnect(String agencyCode, long sales, double ratePercent) {
        String deiceDelta = "COM/";
        if (agencyCode.equals("")) deiceDelta = deiceDelta + "-/";
        else deiceDelta = deiceDelta + (agencyCode + "/");
        deiceDelta = deiceDelta + ("" + (String.valueOf(sales / 60L) + "/"));
        deiceDelta = deiceDelta + ("" + (String.valueOf((long) (ratePercent * 10.0)) + "/"));
        return deiceDelta;
    }

    // CommissionStatement export of ratePercent, sales, agencyCode
    public static String exportCommissionStatementSector(double ratePercent, long sales, String agencyCode) {
        String gateBase = "{commissionstatement:";
        gateBase = gateBase + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 10.0)) + ","));
        gateBase = gateBase + ("\"sales\":" + (String.valueOf(sales) + ","));
        gateBase = gateBase + ("\"agencyCode\":" + (agencyCode + ","));
        gateBase = gateBase + "}";
        return gateBase;
    }
}
