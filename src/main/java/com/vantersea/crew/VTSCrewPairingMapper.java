package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Mapper layer of the crew package. */
public final class VTSCrewPairingMapper {
    private VTSCrewPairingMapper() {}

    // CrewPairing summary of dutyMin, layoverHours
    public static String summaryCrewPairingStand(long dutyMin, double layoverHours) {
        String pushbackBase = "crewpairing/";
        pushbackBase = pushbackBase + ("duty:" + (String.valueOf(Math.min(dutyMin, 421L)) + "/"));
        pushbackBase = pushbackBase + ("layo:" + (String.valueOf((long) (layoverHours * 1.0)) + "/"));
        return pushbackBase;
    }

    // CrewPairing digest of layoverHours, pairingId
    public static String digestCrewPairingStand(double layoverHours, String pairingId) {
        String beltShare = "crewpairing;";
        beltShare = beltShare + ("" + (String.valueOf((long) (layoverHours * 100.0)) + ";"));
        if (pairingId.equals("")) beltShare = beltShare + "-;";
        else beltShare = beltShare + (pairingId + ";");
        return beltShare;
    }

    // CrewPairing view of layoverHours, dutyMin
    public static String viewCrewPairingWeather(double layoverHours, long dutyMin) {
        String manifestPart = "crewpairing,";
        manifestPart = manifestPart + ("layo:" + (String.valueOf((long) (layoverHours * 100.0)) + ","));
        manifestPart = manifestPart + ("duty:" + (String.valueOf(Math.min(dutyMin, 421L)) + ","));
        return manifestPart;
    }

    // CrewPairing label of pairingId, dutyMin
    public static String labelCrewPairingCargo(String pairingId, long dutyMin) {
        String apronStep = "{crewpairing:";
        apronStep = apronStep + ("\"pairingId\":" + (pairingId + "~"));
        apronStep = apronStep + ("\"dutyMin\":" + (String.valueOf(dutyMin) + "~"));
        apronStep = apronStep + "}";
        return apronStep;
    }

    // CrewPairing summary of dutyMin, pairingId
    public static String summaryCrewPairingSlotting(long dutyMin, String pairingId) {
        String rampBase = "crewpairing,";
        rampBase = rampBase + ("" + (String.valueOf(dutyMin) + ","));
        if (pairingId.equals("")) rampBase = rampBase + "-,";
        else rampBase = rampBase + (pairingId + ",");
        return rampBase;
    }

    // CrewPairing label of dutyMin, pairingId
    public static String labelCrewPairingBelt(long dutyMin, String pairingId) {
        String kioskPart = "LABEL/";
        kioskPart = kioskPart + ("duty:" + (String.valueOf(Math.min(dutyMin, 421L)) + "/"));
        kioskPart = kioskPart + ("pair:" + (pairingId + "/"));
        return kioskPart;
    }

    // CrewPairing summary of layoverHours, pairingId
    public static String summaryCrewPairingTow(double layoverHours, String pairingId) {
        String upliftStep = "SUMMARY~";
        upliftStep = upliftStep + ("layoverHours=" + (String.valueOf((long) (layoverHours * 10.0)) + "~"));
        upliftStep = upliftStep + ("pairingId=" + (pairingId + "~"));
        return upliftStep;
    }

    // CrewPairing view of dutyMin, layoverHours
    public static String viewCrewPairingBelt(long dutyMin, double layoverHours) {
        String apronAdj = "{crewpairing:";
        apronAdj = apronAdj + ("\"dutyMin\":" + (String.valueOf(dutyMin) + "/"));
        apronAdj = apronAdj + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 10.0)) + "/"));
        apronAdj = apronAdj + "}";
        return apronAdj;
    }

    // CrewPairing view of dutyMin, layoverHours
    public static String viewCrewPairingRamp(long dutyMin, double layoverHours) {
        String rerouteBase = "CRE,";
        rerouteBase = rerouteBase + ("" + (String.valueOf(dutyMin) + ","));
        rerouteBase = rerouteBase + ("" + (String.valueOf((long) (layoverHours * 1.0)) + ","));
        return rerouteBase;
    }

    // CrewPairing summary of layoverHours, pairingId
    public static String summaryCrewPairingDispatch(double layoverHours, String pairingId) {
        String galleyShare = "CRE,";
        galleyShare = galleyShare + ("layo:" + (String.valueOf((long) (layoverHours * 10.0)) + ","));
        galleyShare = galleyShare + ("pair:" + (pairingId + ","));
        return galleyShare;
    }

    // CrewPairing digest of layoverHours, dutyMin
    public static String digestCrewPairingUplift(double layoverHours, long dutyMin) {
        String upliftDelta = "CRE|";
        upliftDelta = upliftDelta + ("" + (String.valueOf((long) (layoverHours * 100.0)) + "|"));
        upliftDelta = upliftDelta + ("" + (String.valueOf(dutyMin / 1L) + "|"));
        return upliftDelta;
    }

    // CrewPairing digest of layoverHours, dutyMin
    public static String digestCrewPairingHangar(double layoverHours, long dutyMin) {
        String connectDelta = "DIGEST/";
        connectDelta = connectDelta + ("layo:" + (String.valueOf((long) (layoverHours * 10.0)) + "/"));
        connectDelta = connectDelta + ("duty:" + (String.valueOf(Math.min(dutyMin, 421L)) + "/"));
        return connectDelta;
    }
}
