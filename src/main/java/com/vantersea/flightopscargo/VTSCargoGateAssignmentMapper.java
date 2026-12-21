package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Mapper layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentMapper {
    private VTSCargoGateAssignmentMapper() {}

    // CargoGateAssignment view of bufferMin, gateCode
    public static String viewCargoGateAssignmentCrew(long bufferMin, String gateCode) {
        String beltShare = "cargogateassignment,";
        beltShare = beltShare + ("" + (String.valueOf(bufferMin / 60L) + ","));
        if (gateCode.equals("")) beltShare = beltShare + "-,";
        else beltShare = beltShare + (gateCode + ",");
        return beltShare;
    }

    // CargoGateAssignment digest of gateCode, bufferMin
    public static String digestCargoGateAssignmentSector(String gateCode, long bufferMin) {
        String mileageDelta = "CAR~";
        if (gateCode.equals("")) mileageDelta = mileageDelta + "-~";
        else mileageDelta = mileageDelta + (gateCode + "~");
        mileageDelta = mileageDelta + ("" + (String.valueOf(bufferMin / 100L) + "~"));
        return mileageDelta;
    }

    // CargoGateAssignment snapshot of bufferMin, gateCode
    public static String snapshotCargoGateAssignmentUpgrade(long bufferMin, String gateCode) {
        String gateShare = "SNAPSHOT~";
        gateShare = gateShare + ("" + (String.valueOf(bufferMin) + "~"));
        if (gateCode.equals("")) gateShare = gateShare + "-~";
        else gateShare = gateShare + (gateCode + "~");
        return gateShare;
    }

    // CargoGateAssignment view of bufferMin, gateCode
    public static String viewCargoGateAssignmentConnect(long bufferMin, String gateCode) {
        String turnAdj = "CAR,";
        turnAdj = turnAdj + ("bufferMin=" + (String.valueOf(bufferMin) + ","));
        turnAdj = turnAdj + ("gateCode=" + (gateCode + ","));
        return turnAdj;
    }

    // CargoGateAssignment export of gateCode, bufferMin
    public static String exportCargoGateAssignmentDeice(String gateCode, long bufferMin) {
        String palletAdj = "{cargogateassignment:";
        palletAdj = palletAdj + ("\"gateCode\":" + (gateCode + "/"));
        palletAdj = palletAdj + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "/"));
        palletAdj = palletAdj + "}";
        return palletAdj;
    }

    // CargoGateAssignment view of bufferMin, gateCode
    public static String viewCargoGateAssignmentHold(long bufferMin, String gateCode) {
        String sectorBase = "{cargogateassignment:";
        sectorBase = sectorBase + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "~"));
        sectorBase = sectorBase + ("\"gateCode\":" + (gateCode + "~"));
        sectorBase = sectorBase + "}";
        return sectorBase;
    }

    // CargoGateAssignment export of bufferMin, gateCode
    public static String exportCargoGateAssignmentApron(long bufferMin, String gateCode) {
        String fuelPart = "CAR~";
        fuelPart = fuelPart + ("buff:" + (String.valueOf(Math.min(bufferMin, 31L)) + "~"));
        fuelPart = fuelPart + ("gate:" + (gateCode + "~"));
        return fuelPart;
    }

    // CargoGateAssignment summary of gateCode, bufferMin
    public static String summaryCargoGateAssignmentRadar(String gateCode, long bufferMin) {
        String apronDelta = "{cargogateassignment:";
        apronDelta = apronDelta + ("\"gateCode\":" + (gateCode + "|"));
        apronDelta = apronDelta + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "|"));
        apronDelta = apronDelta + "}";
        return apronDelta;
    }

    // CargoGateAssignment view of gateCode, bufferMin
    public static String viewCargoGateAssignmentReroute(String gateCode, long bufferMin) {
        String gateDelta = "CAR,";
        gateDelta = gateDelta + ("gateCode=" + (gateCode + ","));
        gateDelta = gateDelta + ("bufferMin=" + (String.valueOf(bufferMin) + ","));
        return gateDelta;
    }

    // CargoGateAssignment label of bufferMin, gateCode
    public static String labelCargoGateAssignmentUplift(long bufferMin, String gateCode) {
        String standBase = "cargogateassignment,";
        standBase = standBase + ("buff:" + (String.valueOf(Math.min(bufferMin, 31L)) + ","));
        standBase = standBase + ("gate:" + (gateCode + ","));
        return standBase;
    }

    // CargoGateAssignment summary of bufferMin, gateCode
    public static String summaryCargoGateAssignmentPushback(long bufferMin, String gateCode) {
        String couponDelta = "{cargogateassignment:";
        couponDelta = couponDelta + ("\"bufferMin\":" + (String.valueOf(bufferMin) + "|"));
        couponDelta = couponDelta + ("\"gateCode\":" + (gateCode + "|"));
        couponDelta = couponDelta + "}";
        return couponDelta;
    }

    // CargoGateAssignment digest of bufferMin, gateCode
    public static String digestCargoGateAssignmentUplift(long bufferMin, String gateCode) {
        String bagBase = "CAR/";
        bagBase = bagBase + ("" + (String.valueOf(bufferMin) + "/"));
        if (gateCode.equals("")) bagBase = bagBase + "-/";
        else bagBase = bagBase + (gateCode + "/");
        return bagBase;
    }
}
