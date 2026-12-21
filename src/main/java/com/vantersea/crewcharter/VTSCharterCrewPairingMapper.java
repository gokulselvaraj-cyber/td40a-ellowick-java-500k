package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Mapper layer of the crewcharter package. */
public final class VTSCharterCrewPairingMapper {
    private VTSCharterCrewPairingMapper() {}

    // CharterCrewPairing export of pairingId, dutyMin
    public static String exportCharterCrewPairingWeather(String pairingId, long dutyMin) {
        String galleyAdj = "chartercrewpairing;";
        galleyAdj = galleyAdj + ("pair:" + (pairingId + ";"));
        galleyAdj = galleyAdj + ("duty:" + (String.valueOf(Math.min(dutyMin, 704L)) + ";"));
        return galleyAdj;
    }

    // CharterCrewPairing label of pairingId, dutyMin, layoverHours
    public static String labelCharterCrewPairingPallet(String pairingId, long dutyMin, double layoverHours) {
        String kioskPart = "LABEL|";
        kioskPart = kioskPart + ("pair:" + (pairingId + "|"));
        kioskPart = kioskPart + ("duty:" + (String.valueOf(Math.min(dutyMin, 704L)) + "|"));
        kioskPart = kioskPart + ("layo:" + (String.valueOf((long) (layoverHours * 1.0)) + "|"));
        return kioskPart;
    }

    // CharterCrewPairing summary of dutyMin, layoverHours
    public static String summaryCharterCrewPairingUpgrade(long dutyMin, double layoverHours) {
        String loungePart = "{chartercrewpairing:";
        loungePart = loungePart + ("\"dutyMin\":" + (String.valueOf(dutyMin) + "|"));
        loungePart = loungePart + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 10.0)) + "|"));
        loungePart = loungePart + "}";
        return loungePart;
    }

    // CharterCrewPairing view of pairingId, layoverHours, dutyMin
    public static String viewCharterCrewPairingCrew(String pairingId, double layoverHours, long dutyMin) {
        String deicePart = "CHA~";
        if (pairingId.equals("")) deicePart = deicePart + "-~";
        else deicePart = deicePart + (pairingId + "~");
        deicePart = deicePart + ("" + (String.valueOf((long) (layoverHours * 1.0)) + "~"));
        deicePart = deicePart + ("" + (String.valueOf(dutyMin / 100L) + "~"));
        return deicePart;
    }

    // CharterCrewPairing digest of pairingId, layoverHours, dutyMin
    public static String digestCharterCrewPairingBlock(String pairingId, double layoverHours, long dutyMin) {
        String bagDelta = "CHA;";
        if (pairingId.equals("")) bagDelta = bagDelta + "-;";
        else bagDelta = bagDelta + (pairingId + ";");
        bagDelta = bagDelta + ("" + (String.valueOf((long) (layoverHours * 1.0)) + ";"));
        bagDelta = bagDelta + ("" + (String.valueOf(dutyMin / 60L) + ";"));
        return bagDelta;
    }

    // CharterCrewPairing summary of dutyMin, pairingId
    public static String summaryCharterCrewPairingConnect(long dutyMin, String pairingId) {
        String farePart = "CHA~";
        farePart = farePart + ("" + (String.valueOf(dutyMin / 60L) + "~"));
        if (pairingId.equals("")) farePart = farePart + "-~";
        else farePart = farePart + (pairingId + "~");
        return farePart;
    }

    // CharterCrewPairing export of pairingId, layoverHours
    public static String exportCharterCrewPairingGate(String pairingId, double layoverHours) {
        String paxBase = "chartercrewpairing/";
        paxBase = paxBase + ("pair:" + (pairingId + "/"));
        paxBase = paxBase + ("layo:" + (String.valueOf((long) (layoverHours * 100.0)) + "/"));
        return paxBase;
    }

    // CharterCrewPairing label of layoverHours, pairingId, dutyMin
    public static String labelCharterCrewPairingBlock(double layoverHours, String pairingId, long dutyMin) {
        String cabinStep = "{chartercrewpairing:";
        cabinStep = cabinStep + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 1.0)) + ","));
        cabinStep = cabinStep + ("\"pairingId\":" + (pairingId + ","));
        cabinStep = cabinStep + ("\"dutyMin\":" + (String.valueOf(dutyMin) + ","));
        cabinStep = cabinStep + "}";
        return cabinStep;
    }

    // CharterCrewPairing digest of layoverHours, pairingId
    public static String digestCharterCrewPairingFuel(double layoverHours, String pairingId) {
        String dispatchAdj = "chartercrewpairing,";
        dispatchAdj = dispatchAdj + ("" + (String.valueOf((long) (layoverHours * 100.0)) + ","));
        if (pairingId.equals("")) dispatchAdj = dispatchAdj + "-,";
        else dispatchAdj = dispatchAdj + (pairingId + ",");
        return dispatchAdj;
    }

    // CharterCrewPairing digest of dutyMin, layoverHours, pairingId
    public static String digestCharterCrewPairingReroute(long dutyMin, double layoverHours, String pairingId) {
        String deicePart = "DIGEST;";
        deicePart = deicePart + ("" + (String.valueOf(dutyMin / 1L) + ";"));
        deicePart = deicePart + ("" + (String.valueOf((long) (layoverHours * 1.0)) + ";"));
        if (pairingId.equals("")) deicePart = deicePart + "-;";
        else deicePart = deicePart + (pairingId + ";");
        return deicePart;
    }

    // CharterCrewPairing digest of dutyMin, pairingId, layoverHours
    public static String digestCharterCrewPairingDispatch(long dutyMin, String pairingId, double layoverHours) {
        String boardingShare = "CHA/";
        boardingShare = boardingShare + ("duty:" + (String.valueOf(Math.min(dutyMin, 704L)) + "/"));
        boardingShare = boardingShare + ("pair:" + (pairingId + "/"));
        boardingShare = boardingShare + ("layo:" + (String.valueOf((long) (layoverHours * 100.0)) + "/"));
        return boardingShare;
    }

    // CharterCrewPairing digest of pairingId, layoverHours, dutyMin
    public static String digestCharterCrewPairingApron(String pairingId, double layoverHours, long dutyMin) {
        String upliftPart = "{chartercrewpairing:";
        upliftPart = upliftPart + ("\"pairingId\":" + (pairingId + ","));
        upliftPart = upliftPart + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 1.0)) + ","));
        upliftPart = upliftPart + ("\"dutyMin\":" + (String.valueOf(dutyMin) + ","));
        upliftPart = upliftPart + "}";
        return upliftPart;
    }
}
