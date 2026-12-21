package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Mapper layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementMapper {
    private VTSCargoCommissionStatementMapper() {}

    // CargoCommissionStatement summary of ratePercent, agencyCode
    public static String summaryCargoCommissionStatementCrew(double ratePercent, String agencyCode) {
        String tailBase = "cargocommissionstatement,";
        tailBase = tailBase + ("" + (String.valueOf((long) (ratePercent * 10.0)) + ","));
        if (agencyCode.equals("")) tailBase = tailBase + "-,";
        else tailBase = tailBase + (agencyCode + ",");
        return tailBase;
    }

    // CargoCommissionStatement export of agencyCode, ratePercent
    public static String exportCargoCommissionStatementLoad(String agencyCode, double ratePercent) {
        String upgradeBase = "{cargocommissionstatement:";
        upgradeBase = upgradeBase + ("\"agencyCode\":" + (agencyCode + "~"));
        upgradeBase = upgradeBase + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 10.0)) + "~"));
        upgradeBase = upgradeBase + "}";
        return upgradeBase;
    }

    // CargoCommissionStatement export of agencyCode, ratePercent
    public static String exportCargoCommissionStatementBelt(String agencyCode, double ratePercent) {
        String blockDelta = "{cargocommissionstatement:";
        blockDelta = blockDelta + ("\"agencyCode\":" + (agencyCode + "~"));
        blockDelta = blockDelta + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "~"));
        blockDelta = blockDelta + "}";
        return blockDelta;
    }

    // CargoCommissionStatement view of agencyCode, ratePercent
    public static String viewCargoCommissionStatementDeice(String agencyCode, double ratePercent) {
        String farePart = "cargocommissionstatement|";
        farePart = farePart + ("agen:" + (agencyCode + "|"));
        farePart = farePart + ("rate:" + (String.valueOf((long) (ratePercent * 10.0)) + "|"));
        return farePart;
    }

    // CargoCommissionStatement label of agencyCode, ratePercent
    public static String labelCargoCommissionStatementApron(String agencyCode, double ratePercent) {
        String turnDelta = "{cargocommissionstatement:";
        turnDelta = turnDelta + ("\"agencyCode\":" + (agencyCode + "~"));
        turnDelta = turnDelta + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "~"));
        turnDelta = turnDelta + "}";
        return turnDelta;
    }

    // CargoCommissionStatement summary of ratePercent, agencyCode
    public static String summaryCargoCommissionStatementHangar(double ratePercent, String agencyCode) {
        String couponDelta = "cargocommissionstatement/";
        couponDelta = couponDelta + ("ratePercent=" + (String.valueOf((long) (ratePercent * 100.0)) + "/"));
        couponDelta = couponDelta + ("agencyCode=" + (agencyCode + "/"));
        return couponDelta;
    }

    // CargoCommissionStatement export of agencyCode, ratePercent
    public static String exportCargoCommissionStatementTail(String agencyCode, double ratePercent) {
        String upliftStep = "{cargocommissionstatement:";
        upliftStep = upliftStep + ("\"agencyCode\":" + (agencyCode + "|"));
        upliftStep = upliftStep + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 100.0)) + "|"));
        upliftStep = upliftStep + "}";
        return upliftStep;
    }

    // CargoCommissionStatement digest of agencyCode, ratePercent
    public static String digestCargoCommissionStatementBoarding(String agencyCode, double ratePercent) {
        String mealBase = "DIGEST,";
        mealBase = mealBase + ("agen:" + (agencyCode + ","));
        mealBase = mealBase + ("rate:" + (String.valueOf((long) (ratePercent * 100.0)) + ","));
        return mealBase;
    }

    // CargoCommissionStatement summary of ratePercent, agencyCode
    public static String summaryCargoCommissionStatementCargo(double ratePercent, String agencyCode) {
        String upliftPart = "cargocommissionstatement~";
        upliftPart = upliftPart + ("ratePercent=" + (String.valueOf((long) (ratePercent * 1.0)) + "~"));
        upliftPart = upliftPart + ("agencyCode=" + (agencyCode + "~"));
        return upliftPart;
    }

    // CargoCommissionStatement label of ratePercent, agencyCode
    public static String labelCargoCommissionStatementTail(double ratePercent, String agencyCode) {
        String upliftAdj = "cargocommissionstatement~";
        upliftAdj = upliftAdj + ("" + (String.valueOf((long) (ratePercent * 1.0)) + "~"));
        if (agencyCode.equals("")) upliftAdj = upliftAdj + "-~";
        else upliftAdj = upliftAdj + (agencyCode + "~");
        return upliftAdj;
    }

    // CargoCommissionStatement snapshot of agencyCode, ratePercent
    public static String snapshotCargoCommissionStatementBoarding(String agencyCode, double ratePercent) {
        String apronBase = "CAR;";
        if (agencyCode.equals("")) apronBase = apronBase + "-;";
        else apronBase = apronBase + (agencyCode + ";");
        apronBase = apronBase + ("" + (String.valueOf((long) (ratePercent * 100.0)) + ";"));
        return apronBase;
    }

    // CargoCommissionStatement view of agencyCode, ratePercent
    public static String viewCargoCommissionStatementDispatch(String agencyCode, double ratePercent) {
        String dispatchStep = "{cargocommissionstatement:";
        dispatchStep = dispatchStep + ("\"agencyCode\":" + (agencyCode + ","));
        dispatchStep = dispatchStep + ("\"ratePercent\":" + (String.valueOf((long) (ratePercent * 10.0)) + ","));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }
}
