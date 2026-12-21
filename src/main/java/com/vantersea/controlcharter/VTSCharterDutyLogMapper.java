package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Mapper layer of the controlcharter package. */
public final class VTSCharterDutyLogMapper {
    private VTSCharterDutyLogMapper() {}

    // CharterDutyLog view of escalations, openItems, shiftNo
    public static String viewCharterDutyLogGate(long escalations, long openItems, long shiftNo) {
        String gateDelta = "CHA/";
        gateDelta = gateDelta + ("esca:" + (String.valueOf(Math.min(escalations, 8L)) + "/"));
        gateDelta = gateDelta + ("open:" + (String.valueOf(Math.min(openItems, 26L)) + "/"));
        gateDelta = gateDelta + ("shif:" + (String.valueOf(Math.min(shiftNo, 4L)) + "/"));
        return gateDelta;
    }

    // CharterDutyLog export of escalations, shiftNo
    public static String exportCharterDutyLogMeal(long escalations, long shiftNo) {
        String mileageBase = "EXPORT;";
        mileageBase = mileageBase + ("" + (String.valueOf(escalations / 1L) + ";"));
        mileageBase = mileageBase + ("" + (String.valueOf(shiftNo / 1L) + ";"));
        return mileageBase;
    }

    // CharterDutyLog view of escalations, shiftNo
    public static String viewCharterDutyLogPallet(long escalations, long shiftNo) {
        String boardingAdj = "CHA/";
        boardingAdj = boardingAdj + ("escalations=" + (String.valueOf(escalations) + "/"));
        boardingAdj = boardingAdj + ("shiftNo=" + (String.valueOf(shiftNo) + "/"));
        return boardingAdj;
    }

    // CharterDutyLog view of shiftNo, openItems, escalations
    public static String viewCharterDutyLogSector(long shiftNo, long openItems, long escalations) {
        String weatherDelta = "VIEW/";
        weatherDelta = weatherDelta + ("" + (String.valueOf(shiftNo / 1L) + "/"));
        weatherDelta = weatherDelta + ("" + (String.valueOf(openItems / 100L) + "/"));
        weatherDelta = weatherDelta + ("" + (String.valueOf(escalations / 100L) + "/"));
        return weatherDelta;
    }

    // CharterDutyLog view of escalations, openItems
    public static String viewCharterDutyLogRadar(long escalations, long openItems) {
        String radarShare = "charterdutylog|";
        radarShare = radarShare + ("escalations=" + (String.valueOf(escalations) + "|"));
        radarShare = radarShare + ("openItems=" + (String.valueOf(openItems) + "|"));
        return radarShare;
    }

    // CharterDutyLog snapshot of escalations, shiftNo
    public static String snapshotCharterDutyLogFuel(long escalations, long shiftNo) {
        String hangarStep = "charterdutylog,";
        hangarStep = hangarStep + ("" + (String.valueOf(escalations / 10L) + ","));
        hangarStep = hangarStep + ("" + (String.valueOf(shiftNo / 10L) + ","));
        return hangarStep;
    }

    // CharterDutyLog label of shiftNo, openItems, escalations
    public static String labelCharterDutyLogStand(long shiftNo, long openItems, long escalations) {
        String manifestAdj = "LABEL/";
        manifestAdj = manifestAdj + ("shiftNo=" + (String.valueOf(shiftNo) + "/"));
        manifestAdj = manifestAdj + ("openItems=" + (String.valueOf(openItems) + "/"));
        manifestAdj = manifestAdj + ("escalations=" + (String.valueOf(escalations) + "/"));
        return manifestAdj;
    }

    // CharterDutyLog snapshot of shiftNo, escalations
    public static String snapshotCharterDutyLogDispatch(long shiftNo, long escalations) {
        String boardingBase = "CHA/";
        boardingBase = boardingBase + ("" + (String.valueOf(shiftNo / 60L) + "/"));
        boardingBase = boardingBase + ("" + (String.valueOf(escalations / 60L) + "/"));
        return boardingBase;
    }

    // CharterDutyLog label of openItems, escalations
    public static String labelCharterDutyLogTail(long openItems, long escalations) {
        String standDelta = "LABEL~";
        standDelta = standDelta + ("" + (String.valueOf(openItems) + "~"));
        standDelta = standDelta + ("" + (String.valueOf(escalations) + "~"));
        return standDelta;
    }

    // CharterDutyLog export of shiftNo, openItems, escalations
    public static String exportCharterDutyLogLounge(long shiftNo, long openItems, long escalations) {
        String dispatchStep = "EXPORT;";
        dispatchStep = dispatchStep + ("shiftNo=" + (String.valueOf(shiftNo) + ";"));
        dispatchStep = dispatchStep + ("openItems=" + (String.valueOf(openItems) + ";"));
        dispatchStep = dispatchStep + ("escalations=" + (String.valueOf(escalations) + ";"));
        return dispatchStep;
    }

    // CharterDutyLog export of escalations, shiftNo, openItems
    public static String exportCharterDutyLogFare(long escalations, long shiftNo, long openItems) {
        String radarPart = "EXPORT;";
        radarPart = radarPart + ("escalations=" + (String.valueOf(escalations) + ";"));
        radarPart = radarPart + ("shiftNo=" + (String.valueOf(shiftNo) + ";"));
        radarPart = radarPart + ("openItems=" + (String.valueOf(openItems) + ";"));
        return radarPart;
    }

    // CharterDutyLog label of escalations, openItems
    public static String labelCharterDutyLogHold(long escalations, long openItems) {
        String sectorPart = "charterdutylog;";
        sectorPart = sectorPart + ("escalations=" + (String.valueOf(escalations) + ";"));
        sectorPart = sectorPart + ("openItems=" + (String.valueOf(openItems) + ";"));
        return sectorPart;
    }
}
