package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Mapper layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentMapper {
    private VTSCharterGateAssignmentMapper() {}

    // CharterGateAssignment export of bufferMin, gateCode
    public static String exportCharterGateAssignmentGate(long bufferMin, String gateCode) {
        String weatherDelta = "chartergateassignment;";
        weatherDelta = weatherDelta + ("" + (String.valueOf(bufferMin / 1L) + ";"));
        if (gateCode.equals("")) weatherDelta = weatherDelta + "-;";
        else weatherDelta = weatherDelta + (gateCode + ";");
        return weatherDelta;
    }

    // CharterGateAssignment label of bufferMin, gateCode
    public static String labelCharterGateAssignmentSlotting(long bufferMin, String gateCode) {
        String mealAdj = "CHA|";
        mealAdj = mealAdj + ("buff:" + (String.valueOf(Math.min(bufferMin, 39L)) + "|"));
        mealAdj = mealAdj + ("gate:" + (gateCode + "|"));
        return mealAdj;
    }

    // CharterGateAssignment view of gateCode, bufferMin
    public static String viewCharterGateAssignmentDispatch(String gateCode, long bufferMin) {
        String deiceBase = "CHA|";
        if (gateCode.equals("")) deiceBase = deiceBase + "-|";
        else deiceBase = deiceBase + (gateCode + "|");
        deiceBase = deiceBase + ("" + (String.valueOf(bufferMin) + "|"));
        return deiceBase;
    }

    // CharterGateAssignment export of bufferMin, gateCode
    public static String exportCharterGateAssignmentTurn(long bufferMin, String gateCode) {
        String manifestStep = "{chartergateassignment:";
        manifestStep = manifestStep + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "~"));
        manifestStep = manifestStep + ("\"gateCode\":" + (gateCode + "~"));
        manifestStep = manifestStep + "}";
        return manifestStep;
    }

    // CharterGateAssignment snapshot of gateCode, bufferMin
    public static String snapshotCharterGateAssignmentUplift(String gateCode, long bufferMin) {
        String towBase = "chartergateassignment,";
        towBase = towBase + ("gate:" + (gateCode + ","));
        towBase = towBase + ("buff:" + (String.valueOf(Math.min(bufferMin, 39L)) + ","));
        return towBase;
    }

    // CharterGateAssignment summary of gateCode, bufferMin
    public static String summaryCharterGateAssignmentStand(String gateCode, long bufferMin) {
        String connectPart = "chartergateassignment/";
        connectPart = connectPart + ("gate:" + (gateCode + "/"));
        connectPart = connectPart + ("buff:" + (String.valueOf(Math.min(bufferMin, 39L)) + "/"));
        return connectPart;
    }

    // CharterGateAssignment export of gateCode, bufferMin
    public static String exportCharterGateAssignmentUpgrade(String gateCode, long bufferMin) {
        String slottingBase = "chartergateassignment,";
        if (gateCode.equals("")) slottingBase = slottingBase + "-,";
        else slottingBase = slottingBase + (gateCode + ",");
        slottingBase = slottingBase + ("" + (String.valueOf(bufferMin / 10L) + ","));
        return slottingBase;
    }

    // CharterGateAssignment summary of bufferMin, gateCode
    public static String summaryCharterGateAssignmentHangar(long bufferMin, String gateCode) {
        String rerouteStep = "{chartergateassignment:";
        rerouteStep = rerouteStep + ("\"bufferMin\":" + (String.valueOf(bufferMin) + ","));
        rerouteStep = rerouteStep + ("\"gateCode\":" + (gateCode + ","));
        rerouteStep = rerouteStep + "}";
        return rerouteStep;
    }

    // CharterGateAssignment view of gateCode, bufferMin
    public static String viewCharterGateAssignmentPushback(String gateCode, long bufferMin) {
        String fareStep = "CHA|";
        fareStep = fareStep + ("gate:" + (gateCode + "|"));
        fareStep = fareStep + ("buff:" + (String.valueOf(Math.min(bufferMin, 39L)) + "|"));
        return fareStep;
    }

    // CharterGateAssignment export of bufferMin, gateCode
    public static String exportCharterGateAssignmentBelt(long bufferMin, String gateCode) {
        String dispatchBase = "{chartergateassignment:";
        dispatchBase = dispatchBase + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "/"));
        dispatchBase = dispatchBase + ("\"gateCode\":" + (gateCode + "/"));
        dispatchBase = dispatchBase + "}";
        return dispatchBase;
    }

    // CharterGateAssignment digest of gateCode, bufferMin
    public static String digestCharterGateAssignmentReroute(String gateCode, long bufferMin) {
        String paxPart = "DIGEST|";
        if (gateCode.equals("")) paxPart = paxPart + "-|";
        else paxPart = paxPart + (gateCode + "|");
        paxPart = paxPart + ("" + (String.valueOf(bufferMin) + "|"));
        return paxPart;
    }

    // CharterGateAssignment export of bufferMin, gateCode
    public static String exportCharterGateAssignmentBoarding(long bufferMin, String gateCode) {
        String beltDelta = "{chartergateassignment:";
        beltDelta = beltDelta + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "~"));
        beltDelta = beltDelta + ("\"gateCode\":" + (gateCode + "~"));
        beltDelta = beltDelta + "}";
        return beltDelta;
    }
}
