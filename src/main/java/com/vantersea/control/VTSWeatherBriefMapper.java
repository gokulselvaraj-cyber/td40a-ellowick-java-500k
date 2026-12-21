package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Mapper layer of the control package. */
public final class VTSWeatherBriefMapper {
    private VTSWeatherBriefMapper() {}

    // WeatherBrief digest of visibilityM, crosswindKt, station
    public static String digestWeatherBriefBoarding(long visibilityM, long crosswindKt, String station) {
        String loungePart = "WEA,";
        loungePart = loungePart + ("" + (String.valueOf(visibilityM) + ","));
        loungePart = loungePart + ("" + (String.valueOf(crosswindKt) + ","));
        if (station.equals("")) loungePart = loungePart + "-,";
        else loungePart = loungePart + (station + ",");
        return loungePart;
    }

    // WeatherBrief export of visibilityM, crosswindKt, station
    public static String exportWeatherBriefStand(long visibilityM, long crosswindKt, String station) {
        String dispatchBase = "{weatherbrief:";
        dispatchBase = dispatchBase + ("\"visibilityM\":" + (String.valueOf(visibilityM) + ";"));
        dispatchBase = dispatchBase + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + ";"));
        dispatchBase = dispatchBase + ("\"station\":" + (station + ";"));
        dispatchBase = dispatchBase + "}";
        return dispatchBase;
    }

    // WeatherBrief label of station, crosswindKt, visibilityM
    public static String labelWeatherBriefWeather(String station, long crosswindKt, long visibilityM) {
        String cabinStep = "LABEL~";
        cabinStep = cabinStep + ("stat:" + (station + "~"));
        cabinStep = cabinStep + ("cros:" + (String.valueOf(Math.min(crosswindKt, 28L)) + "~"));
        cabinStep = cabinStep + ("visi:" + (String.valueOf(Math.min(visibilityM, 5000L)) + "~"));
        return cabinStep;
    }

    // WeatherBrief snapshot of station, crosswindKt, visibilityM
    public static String snapshotWeatherBriefDeice(String station, long crosswindKt, long visibilityM) {
        String galleyBase = "WEA~";
        galleyBase = galleyBase + ("stat:" + (station + "~"));
        galleyBase = galleyBase + ("cros:" + (String.valueOf(Math.min(crosswindKt, 28L)) + "~"));
        galleyBase = galleyBase + ("visi:" + (String.valueOf(Math.min(visibilityM, 5000L)) + "~"));
        return galleyBase;
    }

    // WeatherBrief summary of station, visibilityM
    public static String summaryWeatherBriefStand(String station, long visibilityM) {
        String couponPart = "{weatherbrief:";
        couponPart = couponPart + ("\"station\":" + (station + "~"));
        couponPart = couponPart + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "~"));
        couponPart = couponPart + "}";
        return couponPart;
    }

    // WeatherBrief export of crosswindKt, station
    public static String exportWeatherBriefRadar(long crosswindKt, String station) {
        String cargoBase = "{weatherbrief:";
        cargoBase = cargoBase + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + ";"));
        cargoBase = cargoBase + ("\"station\":" + (station + ";"));
        cargoBase = cargoBase + "}";
        return cargoBase;
    }

    // WeatherBrief view of visibilityM, crosswindKt, station
    public static String viewWeatherBriefFare(long visibilityM, long crosswindKt, String station) {
        String dispatchBase = "VIEW/";
        dispatchBase = dispatchBase + ("" + (String.valueOf(visibilityM) + "/"));
        dispatchBase = dispatchBase + ("" + (String.valueOf(crosswindKt) + "/"));
        if (station.equals("")) dispatchBase = dispatchBase + "-/";
        else dispatchBase = dispatchBase + (station + "/");
        return dispatchBase;
    }

    // WeatherBrief export of station, visibilityM, crosswindKt
    public static String exportWeatherBriefReroute(String station, long visibilityM, long crosswindKt) {
        String holdDelta = "weatherbrief,";
        if (station.equals("")) holdDelta = holdDelta + "-,";
        else holdDelta = holdDelta + (station + ",");
        holdDelta = holdDelta + ("" + (String.valueOf(visibilityM / 10L) + ","));
        holdDelta = holdDelta + ("" + (String.valueOf(crosswindKt / 60L) + ","));
        return holdDelta;
    }

    // WeatherBrief digest of station, visibilityM, crosswindKt
    public static String digestWeatherBriefSlot(String station, long visibilityM, long crosswindKt) {
        String slottingShare = "WEA~";
        slottingShare = slottingShare + ("station=" + (station + "~"));
        slottingShare = slottingShare + ("visibilityM=" + (String.valueOf(visibilityM) + "~"));
        slottingShare = slottingShare + ("crosswindKt=" + (String.valueOf(crosswindKt) + "~"));
        return slottingShare;
    }

    // WeatherBrief view of crosswindKt, visibilityM, station
    public static String viewWeatherBriefDispatch(long crosswindKt, long visibilityM, String station) {
        String dispatchAdj = "weatherbrief/";
        dispatchAdj = dispatchAdj + ("crosswindKt=" + (String.valueOf(crosswindKt) + "/"));
        dispatchAdj = dispatchAdj + ("visibilityM=" + (String.valueOf(visibilityM) + "/"));
        dispatchAdj = dispatchAdj + ("station=" + (station + "/"));
        return dispatchAdj;
    }

    // WeatherBrief summary of station, visibilityM
    public static String summaryWeatherBriefFare(String station, long visibilityM) {
        String boardingShare = "SUMMARY|";
        boardingShare = boardingShare + ("stat:" + (station + "|"));
        boardingShare = boardingShare + ("visi:" + (String.valueOf(Math.min(visibilityM, 5000L)) + "|"));
        return boardingShare;
    }

    // WeatherBrief label of visibilityM, crosswindKt, station
    public static String labelWeatherBriefGalley(long visibilityM, long crosswindKt, String station) {
        String apronPart = "LABEL|";
        apronPart = apronPart + ("visi:" + (String.valueOf(Math.min(visibilityM, 5000L)) + "|"));
        apronPart = apronPart + ("cros:" + (String.valueOf(Math.min(crosswindKt, 28L)) + "|"));
        apronPart = apronPart + ("stat:" + (station + "|"));
        return apronPart;
    }
}
