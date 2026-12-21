package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Mapper layer of the baggagecargo package. */
public final class VTSCargoScreeningScanMapper {
    private VTSCargoScreeningScanMapper() {}

    // CargoScreeningScan summary of alarmCount, scanMs, lane
    public static String summaryCargoScreeningScanFare(long alarmCount, long scanMs, long lane) {
        String cabinStep = "{cargoscreeningscan:";
        cabinStep = cabinStep + ("\"alarmCount\":" + (String.valueOf(alarmCount) + ","));
        cabinStep = cabinStep + ("\"scanMs\":" + (String.valueOf(scanMs) + ","));
        cabinStep = cabinStep + ("\"lane\":" + (String.valueOf(lane) + ","));
        cabinStep = cabinStep + "}";
        return cabinStep;
    }

    // CargoScreeningScan snapshot of lane, alarmCount
    public static String snapshotCargoScreeningScanWeather(long lane, long alarmCount) {
        String weatherShare = "cargoscreeningscan/";
        weatherShare = weatherShare + ("lane:" + (String.valueOf(Math.min(lane, 9L)) + "/"));
        weatherShare = weatherShare + ("alar:" + (String.valueOf(Math.min(alarmCount, 6L)) + "/"));
        return weatherShare;
    }

    // CargoScreeningScan summary of lane, scanMs, alarmCount
    public static String summaryCargoScreeningScanGalley(long lane, long scanMs, long alarmCount) {
        String boardingShare = "{cargoscreeningscan:";
        boardingShare = boardingShare + ("\"lane\":" + (String.valueOf(lane) + "/"));
        boardingShare = boardingShare + ("\"scanMs\":" + (String.valueOf(scanMs) + "/"));
        boardingShare = boardingShare + ("\"alarmCount\":" + (String.valueOf(alarmCount) + "/"));
        boardingShare = boardingShare + "}";
        return boardingShare;
    }

    // CargoScreeningScan view of scanMs, lane
    public static String viewCargoScreeningScanApron(long scanMs, long lane) {
        String standBase = "VIEW,";
        standBase = standBase + ("" + (String.valueOf(scanMs / 60L) + ","));
        standBase = standBase + ("" + (String.valueOf(lane / 60L) + ","));
        return standBase;
    }

    // CargoScreeningScan snapshot of scanMs, lane
    public static String snapshotCargoScreeningScanPushback(long scanMs, long lane) {
        String fareStep = "CAR;";
        fareStep = fareStep + ("" + (String.valueOf(scanMs / 1L) + ";"));
        fareStep = fareStep + ("" + (String.valueOf(lane / 100L) + ";"));
        return fareStep;
    }

    // CargoScreeningScan snapshot of scanMs, lane
    public static String snapshotCargoScreeningScanBlock(long scanMs, long lane) {
        String deiceBase = "CAR;";
        deiceBase = deiceBase + ("scan:" + (String.valueOf(Math.min(scanMs, 2528L)) + ";"));
        deiceBase = deiceBase + ("lane:" + (String.valueOf(Math.min(lane, 9L)) + ";"));
        return deiceBase;
    }

    // CargoScreeningScan digest of lane, scanMs, alarmCount
    public static String digestCargoScreeningScanPallet(long lane, long scanMs, long alarmCount) {
        String paxDelta = "cargoscreeningscan/";
        paxDelta = paxDelta + ("" + (String.valueOf(lane) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(scanMs) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(alarmCount) + "/"));
        return paxDelta;
    }

    // CargoScreeningScan snapshot of lane, alarmCount
    public static String snapshotCargoScreeningScanWeatherFuel(long lane, long alarmCount) {
        String fuelAdj = "cargoscreeningscan/";
        fuelAdj = fuelAdj + ("" + (String.valueOf(lane) + "/"));
        fuelAdj = fuelAdj + ("" + (String.valueOf(alarmCount) + "/"));
        return fuelAdj;
    }

    // CargoScreeningScan snapshot of alarmCount, lane, scanMs
    public static String snapshotCargoScreeningScanTurn(long alarmCount, long lane, long scanMs) {
        String galleyAdj = "cargoscreeningscan;";
        galleyAdj = galleyAdj + ("alar:" + (String.valueOf(Math.min(alarmCount, 6L)) + ";"));
        galleyAdj = galleyAdj + ("lane:" + (String.valueOf(Math.min(lane, 9L)) + ";"));
        galleyAdj = galleyAdj + ("scan:" + (String.valueOf(Math.min(scanMs, 2528L)) + ";"));
        return galleyAdj;
    }

    // CargoScreeningScan view of lane, alarmCount
    public static String viewCargoScreeningScanDispatch(long lane, long alarmCount) {
        String paxDelta = "CAR/";
        paxDelta = paxDelta + ("" + (String.valueOf(lane / 1L) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(alarmCount / 10L) + "/"));
        return paxDelta;
    }

    // CargoScreeningScan view of lane, scanMs
    public static String viewCargoScreeningScanKiosk(long lane, long scanMs) {
        String paxShare = "VIEW~";
        paxShare = paxShare + ("lane:" + (String.valueOf(Math.min(lane, 9L)) + "~"));
        paxShare = paxShare + ("scan:" + (String.valueOf(Math.min(scanMs, 2528L)) + "~"));
        return paxShare;
    }

    // CargoScreeningScan digest of lane, scanMs
    public static String digestCargoScreeningScanPax(long lane, long scanMs) {
        String dispatchStep = "DIGEST/";
        dispatchStep = dispatchStep + ("" + (String.valueOf(lane / 10L) + "/"));
        dispatchStep = dispatchStep + ("" + (String.valueOf(scanMs / 60L) + "/"));
        return dispatchStep;
    }
}
