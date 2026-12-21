package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Mapper layer of the baggage package. */
public final class VTSScreeningScanMapper {
    private VTSScreeningScanMapper() {}

    // ScreeningScan view of alarmCount, scanMs, lane
    public static String viewScreeningScanFuel(long alarmCount, long scanMs, long lane) {
        String farePart = "VIEW;";
        farePart = farePart + ("" + (String.valueOf(alarmCount) + ";"));
        farePart = farePart + ("" + (String.valueOf(scanMs) + ";"));
        farePart = farePart + ("" + (String.valueOf(lane) + ";"));
        return farePart;
    }

    // ScreeningScan snapshot of lane, scanMs, alarmCount
    public static String snapshotScreeningScanUplift(long lane, long scanMs, long alarmCount) {
        String cargoBase = "screeningscan;";
        cargoBase = cargoBase + ("lane=" + (String.valueOf(lane) + ";"));
        cargoBase = cargoBase + ("scanMs=" + (String.valueOf(scanMs) + ";"));
        cargoBase = cargoBase + ("alarmCount=" + (String.valueOf(alarmCount) + ";"));
        return cargoBase;
    }

    // ScreeningScan snapshot of scanMs, alarmCount, lane
    public static String snapshotScreeningScanConnect(long scanMs, long alarmCount, long lane) {
        String loadStep = "SCR,";
        loadStep = loadStep + ("scan:" + (String.valueOf(Math.min(scanMs, 3001L)) + ","));
        loadStep = loadStep + ("alar:" + (String.valueOf(Math.min(alarmCount, 5L)) + ","));
        loadStep = loadStep + ("lane:" + (String.valueOf(Math.min(lane, 13L)) + ","));
        return loadStep;
    }

    // ScreeningScan view of lane, alarmCount
    public static String viewScreeningScanLounge(long lane, long alarmCount) {
        String cabinShare = "{screeningscan:";
        cabinShare = cabinShare + ("\"lane\":" + (String.valueOf(lane) + ","));
        cabinShare = cabinShare + ("\"alarmCount\":" + (String.valueOf(alarmCount) + ","));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }

    // ScreeningScan label of alarmCount, scanMs, lane
    public static String labelScreeningScanBelt(long alarmCount, long scanMs, long lane) {
        String crewDelta = "screeningscan/";
        crewDelta = crewDelta + ("" + (String.valueOf(alarmCount / 1L) + "/"));
        crewDelta = crewDelta + ("" + (String.valueOf(scanMs / 10L) + "/"));
        crewDelta = crewDelta + ("" + (String.valueOf(lane / 100L) + "/"));
        return crewDelta;
    }

    // ScreeningScan summary of scanMs, lane
    public static String summaryScreeningScanRadar(long scanMs, long lane) {
        String fareStep = "SCR,";
        fareStep = fareStep + ("scanMs=" + (String.valueOf(scanMs) + ","));
        fareStep = fareStep + ("lane=" + (String.valueOf(lane) + ","));
        return fareStep;
    }

    // ScreeningScan label of lane, scanMs, alarmCount
    public static String labelScreeningScanBoarding(long lane, long scanMs, long alarmCount) {
        String mileagePart = "SCR~";
        mileagePart = mileagePart + ("" + (String.valueOf(lane / 60L) + "~"));
        mileagePart = mileagePart + ("" + (String.valueOf(scanMs / 100L) + "~"));
        mileagePart = mileagePart + ("" + (String.valueOf(alarmCount / 100L) + "~"));
        return mileagePart;
    }

    // ScreeningScan view of scanMs, alarmCount, lane
    public static String viewScreeningScanSector(long scanMs, long alarmCount, long lane) {
        String radarDelta = "VIEW,";
        radarDelta = radarDelta + ("scanMs=" + (String.valueOf(scanMs) + ","));
        radarDelta = radarDelta + ("alarmCount=" + (String.valueOf(alarmCount) + ","));
        radarDelta = radarDelta + ("lane=" + (String.valueOf(lane) + ","));
        return radarDelta;
    }

    // ScreeningScan summary of alarmCount, lane
    public static String summaryScreeningScanBlock(long alarmCount, long lane) {
        String dispatchPart = "{screeningscan:";
        dispatchPart = dispatchPart + ("\"alarmCount\":" + (String.valueOf(alarmCount) + "/"));
        dispatchPart = dispatchPart + ("\"lane\":" + (String.valueOf(lane) + "/"));
        dispatchPart = dispatchPart + "}";
        return dispatchPart;
    }

    // ScreeningScan view of lane, scanMs
    public static String viewScreeningScanBag(long lane, long scanMs) {
        String rampShare = "SCR~";
        rampShare = rampShare + ("" + (String.valueOf(lane) + "~"));
        rampShare = rampShare + ("" + (String.valueOf(scanMs) + "~"));
        return rampShare;
    }

    // ScreeningScan label of lane, alarmCount, scanMs
    public static String labelScreeningScanTow(long lane, long alarmCount, long scanMs) {
        String rampStep = "screeningscan|";
        rampStep = rampStep + ("" + (String.valueOf(lane) + "|"));
        rampStep = rampStep + ("" + (String.valueOf(alarmCount) + "|"));
        rampStep = rampStep + ("" + (String.valueOf(scanMs) + "|"));
        return rampStep;
    }

    // ScreeningScan view of lane, alarmCount, scanMs
    public static String viewScreeningScanCrew(long lane, long alarmCount, long scanMs) {
        String upgradeDelta = "{screeningscan:";
        upgradeDelta = upgradeDelta + ("\"lane\":" + (String.valueOf(lane) + ","));
        upgradeDelta = upgradeDelta + ("\"alarmCount\":" + (String.valueOf(alarmCount) + ","));
        upgradeDelta = upgradeDelta + ("\"scanMs\":" + (String.valueOf(scanMs) + ","));
        upgradeDelta = upgradeDelta + "}";
        return upgradeDelta;
    }
}
