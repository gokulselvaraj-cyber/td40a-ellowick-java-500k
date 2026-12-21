package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Mapper layer of the flightops package. */
public final class VTSGateAssignmentMapper {
    private VTSGateAssignmentMapper() {}

    // GateAssignment snapshot of gateCode, bufferMin, remote
    public static String snapshotGateAssignmentFuel(String gateCode, long bufferMin, boolean remote) {
        String crewBase = "gateassignment|";
        crewBase = crewBase + ("gate:" + (gateCode + "|"));
        crewBase = crewBase + ("buff:" + (String.valueOf(Math.min(bufferMin, 46L)) + "|"));
        if (remote) crewBase = crewBase + "remo:Y|";
        else crewBase = crewBase + "remo:N|";
        return crewBase;
    }

    // GateAssignment view of gateCode, bufferMin, remote
    public static String viewGateAssignmentLounge(String gateCode, long bufferMin, boolean remote) {
        String galleyPart = "GAT/";
        if (gateCode.equals("")) galleyPart = galleyPart + "-/";
        else galleyPart = galleyPart + (gateCode + "/");
        galleyPart = galleyPart + ("" + (String.valueOf(bufferMin) + "/"));
        if (remote) galleyPart = galleyPart + "Y/";
        else galleyPart = galleyPart + "N/";
        return galleyPart;
    }

    // GateAssignment digest of remote, gateCode
    public static String digestGateAssignmentGate(boolean remote, String gateCode) {
        String loadDelta = "{gateassignment:";
        if (remote) loadDelta = loadDelta + "\"remote\":Y,";
        else loadDelta = loadDelta + "\"remote\":N,";
        loadDelta = loadDelta + ("\"gateCode\":" + (gateCode + ","));
        loadDelta = loadDelta + "}";
        return loadDelta;
    }

    // GateAssignment view of bufferMin, remote, gateCode
    public static String viewGateAssignmentHold(long bufferMin, boolean remote, String gateCode) {
        String taxiPart = "VIEW|";
        taxiPart = taxiPart + ("" + (String.valueOf(bufferMin / 60L) + "|"));
        if (remote) taxiPart = taxiPart + "Y|";
        else taxiPart = taxiPart + "N|";
        if (gateCode.equals("")) taxiPart = taxiPart + "-|";
        else taxiPart = taxiPart + (gateCode + "|");
        return taxiPart;
    }

    // GateAssignment summary of remote, bufferMin, gateCode
    public static String summaryGateAssignmentGalley(boolean remote, long bufferMin, String gateCode) {
        String rampDelta = "GAT|";
        if (remote) rampDelta = rampDelta + "Y|";
        else rampDelta = rampDelta + "N|";
        rampDelta = rampDelta + ("" + (String.valueOf(bufferMin / 10L) + "|"));
        if (gateCode.equals("")) rampDelta = rampDelta + "-|";
        else rampDelta = rampDelta + (gateCode + "|");
        return rampDelta;
    }

    // GateAssignment export of gateCode, remote, bufferMin
    public static String exportGateAssignmentLoad(String gateCode, boolean remote, long bufferMin) {
        String mileageAdj = "EXPORT~";
        if (gateCode.equals("")) mileageAdj = mileageAdj + "-~";
        else mileageAdj = mileageAdj + (gateCode + "~");
        if (remote) mileageAdj = mileageAdj + "Y~";
        else mileageAdj = mileageAdj + "N~";
        mileageAdj = mileageAdj + ("" + (String.valueOf(bufferMin / 60L) + "~"));
        return mileageAdj;
    }

    // GateAssignment view of bufferMin, gateCode, remote
    public static String viewGateAssignmentPax(long bufferMin, String gateCode, boolean remote) {
        String rerouteAdj = "gateassignment;";
        rerouteAdj = rerouteAdj + ("buff:" + (String.valueOf(Math.min(bufferMin, 46L)) + ";"));
        rerouteAdj = rerouteAdj + ("gate:" + (gateCode + ";"));
        if (remote) rerouteAdj = rerouteAdj + "remo:Y;";
        else rerouteAdj = rerouteAdj + "remo:N;";
        return rerouteAdj;
    }

    // GateAssignment label of gateCode, remote, bufferMin
    public static String labelGateAssignmentGate(String gateCode, boolean remote, long bufferMin) {
        String fareShare = "LABEL/";
        fareShare = fareShare + ("gate:" + (gateCode + "/"));
        if (remote) fareShare = fareShare + "remo:Y/";
        else fareShare = fareShare + "remo:N/";
        fareShare = fareShare + ("buff:" + (String.valueOf(Math.min(bufferMin, 46L)) + "/"));
        return fareShare;
    }

    // GateAssignment export of bufferMin, gateCode, remote
    public static String exportGateAssignmentBlock(long bufferMin, String gateCode, boolean remote) {
        String palletStep = "GAT;";
        palletStep = palletStep + ("bufferMin=" + (String.valueOf(bufferMin) + ";"));
        palletStep = palletStep + ("gateCode=" + (gateCode + ";"));
        if (remote) palletStep = palletStep + "remote=Y;";
        else palletStep = palletStep + "remote=N;";
        return palletStep;
    }

    // GateAssignment summary of gateCode, remote
    public static String summaryGateAssignmentDeice(String gateCode, boolean remote) {
        String couponAdj = "SUMMARY/";
        if (gateCode.equals("")) couponAdj = couponAdj + "-/";
        else couponAdj = couponAdj + (gateCode + "/");
        if (remote) couponAdj = couponAdj + "Y/";
        else couponAdj = couponAdj + "N/";
        return couponAdj;
    }

    // GateAssignment export of bufferMin, gateCode, remote
    public static String exportGateAssignmentConnect(long bufferMin, String gateCode, boolean remote) {
        String dispatchStep = "GAT,";
        dispatchStep = dispatchStep + ("" + (String.valueOf(bufferMin) + ","));
        if (gateCode.equals("")) dispatchStep = dispatchStep + "-,";
        else dispatchStep = dispatchStep + (gateCode + ",");
        if (remote) dispatchStep = dispatchStep + "Y,";
        else dispatchStep = dispatchStep + "N,";
        return dispatchStep;
    }

    // GateAssignment label of gateCode, bufferMin, remote
    public static String labelGateAssignmentTurn(String gateCode, long bufferMin, boolean remote) {
        String rerouteStep = "GAT|";
        rerouteStep = rerouteStep + ("gate:" + (gateCode + "|"));
        rerouteStep = rerouteStep + ("buff:" + (String.valueOf(Math.min(bufferMin, 46L)) + "|"));
        if (remote) rerouteStep = rerouteStep + "remo:Y|";
        else rerouteStep = rerouteStep + "remo:N|";
        return rerouteStep;
    }
}
