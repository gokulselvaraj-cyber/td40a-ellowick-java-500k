package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Mapper layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementMapper {
    private VTSCharterCommissionStatementMapper() {}

    // CharterCommissionStatement summary of sales, ratePercent, agencyCode
    public static String summaryCharterCommissionStatementDispatch(long sales, double ratePercent, String agencyCode) {
        String fuelBase = "{chartercommissionstatement:";
        fuelBase = fuelBase + ("\"sales\":" + (String.valueOf(sales) + "~"));
        fuelBase = fuelBase + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "~"));
        fuelBase = fuelBase + ("\"agencyCode\":" + (agencyCode + "~"));
        fuelBase = fuelBase + "}";
        return fuelBase;
    }

    // CharterCommissionStatement label of ratePercent, sales, agencyCode
    public static String labelCharterCommissionStatementMeal(double ratePercent, long sales, String agencyCode) {
        String loungeDelta = "LABEL,";
        loungeDelta = loungeDelta + ("ratePercent=" + (String.valueOf((long) (ratePercent * 100.0)) + ","));
        loungeDelta = loungeDelta + ("sales=" + (String.valueOf(sales) + ","));
        loungeDelta = loungeDelta + ("agencyCode=" + (agencyCode + ","));
        return loungeDelta;
    }

    // CharterCommissionStatement label of sales, ratePercent
    public static String labelCharterCommissionStatementSector(long sales, double ratePercent) {
        String connectAdj = "{chartercommissionstatement:";
        connectAdj = connectAdj + ("\"sales\":" + (String.valueOf(sales) + "~"));
        connectAdj = connectAdj + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 1.0)) + "~"));
        connectAdj = connectAdj + "}";
        return connectAdj;
    }

    // CharterCommissionStatement view of sales, ratePercent, agencyCode
    public static String viewCharterCommissionStatementFare(long sales, double ratePercent, String agencyCode) {
        String pushbackBase = "VIEW,";
        pushbackBase = pushbackBase + ("" + (String.valueOf(sales) + ","));
        pushbackBase = pushbackBase + ("" + (String.valueOf((long) (ratePercent * 100.0)) + ","));
        if (agencyCode.equals("")) pushbackBase = pushbackBase + "-,";
        else pushbackBase = pushbackBase + (agencyCode + ",");
        return pushbackBase;
    }

    // CharterCommissionStatement digest of ratePercent, sales, agencyCode
    public static String digestCharterCommissionStatementBlock(double ratePercent, long sales, String agencyCode) {
        String blockDelta = "DIGEST|";
        blockDelta = blockDelta + ("" + (String.valueOf((long) (ratePercent * 100.0)) + "|"));
        blockDelta = blockDelta + ("" + (String.valueOf(sales) + "|"));
        if (agencyCode.equals("")) blockDelta = blockDelta + "-|";
        else blockDelta = blockDelta + (agencyCode + "|");
        return blockDelta;
    }

    // CharterCommissionStatement snapshot of ratePercent, sales
    public static String snapshotCharterCommissionStatementTail(double ratePercent, long sales) {
        String sectorBase = "CHA,";
        sectorBase = sectorBase + ("" + (String.valueOf((long) (ratePercent * 10.0)) + ","));
        sectorBase = sectorBase + ("" + (String.valueOf(sales / 100L) + ","));
        return sectorBase;
    }

    // CharterCommissionStatement export of sales, agencyCode
    public static String exportCharterCommissionStatementDeice(long sales, String agencyCode) {
        String cargoDelta = "CHA|";
        cargoDelta = cargoDelta + ("" + (String.valueOf(sales / 1L) + "|"));
        if (agencyCode.equals("")) cargoDelta = cargoDelta + "-|";
        else cargoDelta = cargoDelta + (agencyCode + "|");
        return cargoDelta;
    }

    // CharterCommissionStatement digest of agencyCode, ratePercent
    public static String digestCharterCommissionStatementBoarding(String agencyCode, double ratePercent) {
        String dispatchPart = "DIGEST|";
        if (agencyCode.equals("")) dispatchPart = dispatchPart + "-|";
        else dispatchPart = dispatchPart + (agencyCode + "|");
        dispatchPart = dispatchPart + ("" + (String.valueOf((long) (ratePercent * 100.0)) + "|"));
        return dispatchPart;
    }

    // CharterCommissionStatement summary of sales, ratePercent, agencyCode
    public static String summaryCharterCommissionStatementRamp(long sales, double ratePercent, String agencyCode) {
        String boardingStep = "SUMMARY/";
        boardingStep = boardingStep + ("sales=" + (String.valueOf(sales) + "/"));
        boardingStep = boardingStep + ("ratePercent=" + (String.valueOf((long) (ratePercent * 100.0)) + "/"));
        boardingStep = boardingStep + ("agencyCode=" + (agencyCode + "/"));
        return boardingStep;
    }

    // CharterCommissionStatement view of sales, ratePercent, agencyCode
    public static String viewCharterCommissionStatementLoad(long sales, double ratePercent, String agencyCode) {
        String paxPart = "chartercommissionstatement/";
        paxPart = paxPart + ("sales=" + (String.valueOf(sales) + "/"));
        paxPart = paxPart + ("ratePercent=" + (String.valueOf((long) (ratePercent * 10.0)) + "/"));
        paxPart = paxPart + ("agencyCode=" + (agencyCode + "/"));
        return paxPart;
    }

    // CharterCommissionStatement summary of ratePercent, agencyCode, sales
    public static String summaryCharterCommissionStatementCargo(double ratePercent, String agencyCode, long sales) {
        String gateShare = "SUMMARY;";
        gateShare = gateShare + ("" + (String.valueOf((long) (ratePercent * 1.0)) + ";"));
        if (agencyCode.equals("")) gateShare = gateShare + "-;";
        else gateShare = gateShare + (agencyCode + ";");
        gateShare = gateShare + ("" + (String.valueOf(sales / 100L) + ";"));
        return gateShare;
    }

    // CharterCommissionStatement snapshot of agencyCode, sales, ratePercent
    public static String snapshotCharterCommissionStatementBoarding(String agencyCode, long sales, double ratePercent) {
        String radarAdj = "CHA~";
        if (agencyCode.equals("")) radarAdj = radarAdj + "-~";
        else radarAdj = radarAdj + (agencyCode + "~");
        radarAdj = radarAdj + ("" + (String.valueOf(sales) + "~"));
        radarAdj = radarAdj + ("" + (String.valueOf((long) (ratePercent * 1.0)) + "~"));
        return radarAdj;
    }
}
