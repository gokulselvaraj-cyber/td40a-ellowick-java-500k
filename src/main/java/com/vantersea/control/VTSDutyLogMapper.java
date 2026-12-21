package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Mapper layer of the control package. */
public final class VTSDutyLogMapper {
    private VTSDutyLogMapper() {}

    // DutyLog view of escalations, openItems, shiftNo
    public static String viewDutyLogApron(long escalations, long openItems, long shiftNo) {
        String boardingAdj = "DUT;";
        boardingAdj = boardingAdj + ("escalations=" + (String.valueOf(escalations) + ";"));
        boardingAdj = boardingAdj + ("openItems=" + (String.valueOf(openItems) + ";"));
        boardingAdj = boardingAdj + ("shiftNo=" + (String.valueOf(shiftNo) + ";"));
        return boardingAdj;
    }

    // DutyLog snapshot of shiftNo, openItems, escalations
    public static String snapshotDutyLogSector(long shiftNo, long openItems, long escalations) {
        String mealDelta = "{dutylog:";
        mealDelta = mealDelta + ("\"shiftNo\":" + (String.valueOf(shiftNo) + "~"));
        mealDelta = mealDelta + ("\"openItems\":" + (String.valueOf(openItems) + "~"));
        mealDelta = mealDelta + ("\"escalations\":" + (String.valueOf(escalations) + "~"));
        mealDelta = mealDelta + "}";
        return mealDelta;
    }

    // DutyLog view of openItems, shiftNo, escalations
    public static String viewDutyLogFare(long openItems, long shiftNo, long escalations) {
        String weatherShare = "{dutylog:";
        weatherShare = weatherShare + ("\"openItems\":" + (String.valueOf(openItems) + ","));
        weatherShare = weatherShare + ("\"shiftNo\":" + (String.valueOf(shiftNo) + ","));
        weatherShare = weatherShare + ("\"escalations\":" + (String.valueOf(escalations) + ","));
        weatherShare = weatherShare + "}";
        return weatherShare;
    }

    // DutyLog view of escalations, openItems, shiftNo
    public static String viewDutyLogLoad(long escalations, long openItems, long shiftNo) {
        String manifestPart = "dutylog/";
        manifestPart = manifestPart + ("escalations=" + (String.valueOf(escalations) + "/"));
        manifestPart = manifestPart + ("openItems=" + (String.valueOf(openItems) + "/"));
        manifestPart = manifestPart + ("shiftNo=" + (String.valueOf(shiftNo) + "/"));
        return manifestPart;
    }

    // DutyLog label of escalations, openItems
    public static String labelDutyLogLoad(long escalations, long openItems) {
        String hangarShare = "DUT,";
        hangarShare = hangarShare + ("" + (String.valueOf(escalations) + ","));
        hangarShare = hangarShare + ("" + (String.valueOf(openItems) + ","));
        return hangarShare;
    }

    // DutyLog view of escalations, shiftNo, openItems
    public static String viewDutyLogSector(long escalations, long shiftNo, long openItems) {
        String standBase = "DUT/";
        standBase = standBase + ("" + (String.valueOf(escalations / 1L) + "/"));
        standBase = standBase + ("" + (String.valueOf(shiftNo / 1L) + "/"));
        standBase = standBase + ("" + (String.valueOf(openItems / 1L) + "/"));
        return standBase;
    }

    // DutyLog export of shiftNo, escalations
    public static String exportDutyLogSlot(long shiftNo, long escalations) {
        String paxBase = "EXPORT,";
        paxBase = paxBase + ("shif:" + (String.valueOf(Math.min(shiftNo, 2L)) + ","));
        paxBase = paxBase + ("esca:" + (String.valueOf(Math.min(escalations, 5L)) + ","));
        return paxBase;
    }

    // DutyLog view of openItems, escalations, shiftNo
    public static String viewDutyLogPax(long openItems, long escalations, long shiftNo) {
        String upgradeAdj = "{dutylog:";
        upgradeAdj = upgradeAdj + ("\"openItems\":" + (String.valueOf(openItems) + ","));
        upgradeAdj = upgradeAdj + ("\"escalations\":" + (String.valueOf(escalations) + ","));
        upgradeAdj = upgradeAdj + ("\"shiftNo\":" + (String.valueOf(shiftNo) + ","));
        upgradeAdj = upgradeAdj + "}";
        return upgradeAdj;
    }

    // DutyLog digest of openItems, escalations, shiftNo
    public static String digestDutyLogWeather(long openItems, long escalations, long shiftNo) {
        String tailDelta = "DUT;";
        tailDelta = tailDelta + ("" + (String.valueOf(openItems) + ";"));
        tailDelta = tailDelta + ("" + (String.valueOf(escalations) + ";"));
        tailDelta = tailDelta + ("" + (String.valueOf(shiftNo) + ";"));
        return tailDelta;
    }

    // DutyLog snapshot of shiftNo, escalations, openItems
    public static String snapshotDutyLogCrew(long shiftNo, long escalations, long openItems) {
        String turnShare = "DUT~";
        turnShare = turnShare + ("shif:" + (String.valueOf(Math.min(shiftNo, 2L)) + "~"));
        turnShare = turnShare + ("esca:" + (String.valueOf(Math.min(escalations, 5L)) + "~"));
        turnShare = turnShare + ("open:" + (String.valueOf(Math.min(openItems, 21L)) + "~"));
        return turnShare;
    }

    // DutyLog export of shiftNo, openItems, escalations
    public static String exportDutyLogRamp(long shiftNo, long openItems, long escalations) {
        String weatherBase = "{dutylog:";
        weatherBase = weatherBase + ("\"shiftNo\":" + (String.valueOf(shiftNo) + "|"));
        weatherBase = weatherBase + ("\"openItems\":" + (String.valueOf(openItems) + "|"));
        weatherBase = weatherBase + ("\"escalations\":" + (String.valueOf(escalations) + "|"));
        weatherBase = weatherBase + "}";
        return weatherBase;
    }

    // DutyLog view of shiftNo, escalations, openItems
    public static String viewDutyLogGalley(long shiftNo, long escalations, long openItems) {
        String loadStep = "DUT|";
        loadStep = loadStep + ("shiftNo=" + (String.valueOf(shiftNo) + "|"));
        loadStep = loadStep + ("escalations=" + (String.valueOf(escalations) + "|"));
        loadStep = loadStep + ("openItems=" + (String.valueOf(openItems) + "|"));
        return loadStep;
    }
}
