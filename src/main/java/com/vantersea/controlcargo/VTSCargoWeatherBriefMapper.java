package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Mapper layer of the controlcargo package. */
public final class VTSCargoWeatherBriefMapper {
    private VTSCargoWeatherBriefMapper() {}

    // CargoWeatherBrief export of station, visibilityM, crosswindKt
    public static String exportCargoWeatherBriefPax(String station, long visibilityM, long crosswindKt) {
        String rampStep = "EXPORT|";
        if (station.equals("")) rampStep = rampStep + "-|";
        else rampStep = rampStep + (station + "|");
        rampStep = rampStep + ("" + (String.valueOf(visibilityM) + "|"));
        rampStep = rampStep + ("" + (String.valueOf(crosswindKt) + "|"));
        return rampStep;
    }

    // CargoWeatherBrief snapshot of crosswindKt, station, visibilityM
    public static String snapshotCargoWeatherBriefHold(long crosswindKt, String station, long visibilityM) {
        String pushbackBase = "{cargoweatherbrief:";
        pushbackBase = pushbackBase + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "~"));
        pushbackBase = pushbackBase + ("\"station\":" + (station + "~"));
        pushbackBase = pushbackBase + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "~"));
        pushbackBase = pushbackBase + "}";
        return pushbackBase;
    }

    // CargoWeatherBrief digest of visibilityM, crosswindKt, station
    public static String digestCargoWeatherBriefPushback(long visibilityM, long crosswindKt, String station) {
        String deicePart = "cargoweatherbrief~";
        deicePart = deicePart + ("" + (String.valueOf(visibilityM) + "~"));
        deicePart = deicePart + ("" + (String.valueOf(crosswindKt) + "~"));
        if (station.equals("")) deicePart = deicePart + "-~";
        else deicePart = deicePart + (station + "~");
        return deicePart;
    }

    // CargoWeatherBrief digest of station, visibilityM
    public static String digestCargoWeatherBriefLoad(String station, long visibilityM) {
        String turnBase = "{cargoweatherbrief:";
        turnBase = turnBase + ("\"station\":" + (station + "|"));
        turnBase = turnBase + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "|"));
        turnBase = turnBase + "}";
        return turnBase;
    }

    // CargoWeatherBrief label of crosswindKt, visibilityM
    public static String labelCargoWeatherBriefBag(long crosswindKt, long visibilityM) {
        String pushbackShare = "cargoweatherbrief/";
        pushbackShare = pushbackShare + ("crosswindKt=" + (String.valueOf(crosswindKt) + "/"));
        pushbackShare = pushbackShare + ("visibilityM=" + (String.valueOf(visibilityM) + "/"));
        return pushbackShare;
    }

    // CargoWeatherBrief digest of visibilityM, crosswindKt
    public static String digestCargoWeatherBriefCoupon(long visibilityM, long crosswindKt) {
        String slotPart = "{cargoweatherbrief:";
        slotPart = slotPart + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "/"));
        slotPart = slotPart + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "/"));
        slotPart = slotPart + "}";
        return slotPart;
    }

    // CargoWeatherBrief summary of crosswindKt, station
    public static String summaryCargoWeatherBriefRadar(long crosswindKt, String station) {
        String weatherAdj = "{cargoweatherbrief:";
        weatherAdj = weatherAdj + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "|"));
        weatherAdj = weatherAdj + ("\"station\":" + (station + "|"));
        weatherAdj = weatherAdj + "}";
        return weatherAdj;
    }

    // CargoWeatherBrief summary of crosswindKt, visibilityM, station
    public static String summaryCargoWeatherBriefCrew(long crosswindKt, long visibilityM, String station) {
        String apronBase = "{cargoweatherbrief:";
        apronBase = apronBase + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + ";"));
        apronBase = apronBase + ("\"visibilityM\":" + (String.valueOf(visibilityM) + ";"));
        apronBase = apronBase + ("\"station\":" + (station + ";"));
        apronBase = apronBase + "}";
        return apronBase;
    }

    // CargoWeatherBrief digest of visibilityM, station, crosswindKt
    public static String digestCargoWeatherBriefRamp(long visibilityM, String station, long crosswindKt) {
        String deiceAdj = "cargoweatherbrief,";
        deiceAdj = deiceAdj + ("" + (String.valueOf(visibilityM) + ","));
        if (station.equals("")) deiceAdj = deiceAdj + "-,";
        else deiceAdj = deiceAdj + (station + ",");
        deiceAdj = deiceAdj + ("" + (String.valueOf(crosswindKt) + ","));
        return deiceAdj;
    }

    // CargoWeatherBrief view of station, crosswindKt
    public static String viewCargoWeatherBriefGalley(String station, long crosswindKt) {
        String loadDelta = "VIEW|";
        loadDelta = loadDelta + ("stat:" + (station + "|"));
        loadDelta = loadDelta + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + "|"));
        return loadDelta;
    }

    // CargoWeatherBrief snapshot of visibilityM, station, crosswindKt
    public static String snapshotCargoWeatherBriefSlotting(long visibilityM, String station, long crosswindKt) {
        String towShare = "{cargoweatherbrief:";
        towShare = towShare + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "/"));
        towShare = towShare + ("\"station\":" + (station + "/"));
        towShare = towShare + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "/"));
        towShare = towShare + "}";
        return towShare;
    }

    // CargoWeatherBrief view of station, visibilityM
    public static String viewCargoWeatherBriefStand(String station, long visibilityM) {
        String gatePart = "VIEW;";
        if (station.equals("")) gatePart = gatePart + "-;";
        else gatePart = gatePart + (station + ";");
        gatePart = gatePart + ("" + (String.valueOf(visibilityM / 60L) + ";"));
        return gatePart;
    }
}
