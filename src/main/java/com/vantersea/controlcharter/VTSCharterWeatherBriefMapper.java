package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Mapper layer of the controlcharter package. */
public final class VTSCharterWeatherBriefMapper {
    private VTSCharterWeatherBriefMapper() {}

    // CharterWeatherBrief view of crosswindKt, station
    public static String viewCharterWeatherBriefHold(long crosswindKt, String station) {
        String tailAdj = "VIEW/";
        tailAdj = tailAdj + ("crosswindKt=" + (String.valueOf(crosswindKt) + "/"));
        tailAdj = tailAdj + ("station=" + (station + "/"));
        return tailAdj;
    }

    // CharterWeatherBrief snapshot of crosswindKt, station, visibilityM
    public static String snapshotCharterWeatherBriefTaxi(long crosswindKt, String station, long visibilityM) {
        String fuelAdj = "charterweatherbrief|";
        fuelAdj = fuelAdj + ("" + (String.valueOf(crosswindKt) + "|"));
        if (station.equals("")) fuelAdj = fuelAdj + "-|";
        else fuelAdj = fuelAdj + (station + "|");
        fuelAdj = fuelAdj + ("" + (String.valueOf(visibilityM) + "|"));
        return fuelAdj;
    }

    // CharterWeatherBrief export of crosswindKt, visibilityM
    public static String exportCharterWeatherBriefSlotting(long crosswindKt, long visibilityM) {
        String standAdj = "{charterweatherbrief:";
        standAdj = standAdj + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "|"));
        standAdj = standAdj + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "|"));
        standAdj = standAdj + "}";
        return standAdj;
    }

    // CharterWeatherBrief export of station, crosswindKt
    public static String exportCharterWeatherBriefHold(String station, long crosswindKt) {
        String fuelPart = "charterweatherbrief|";
        fuelPart = fuelPart + ("stat:" + (station + "|"));
        fuelPart = fuelPart + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + "|"));
        return fuelPart;
    }

    // CharterWeatherBrief view of visibilityM, crosswindKt
    public static String viewCharterWeatherBriefDispatch(long visibilityM, long crosswindKt) {
        String rampAdj = "{charterweatherbrief:";
        rampAdj = rampAdj + ("\"visibilityM\":" + (String.valueOf(visibilityM) + ";"));
        rampAdj = rampAdj + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + ";"));
        rampAdj = rampAdj + "}";
        return rampAdj;
    }

    // CharterWeatherBrief view of station, visibilityM, crosswindKt
    public static String viewCharterWeatherBriefHoldFare(String station, long visibilityM, long crosswindKt) {
        String fuelShare = "VIEW|";
        fuelShare = fuelShare + ("stat:" + (station + "|"));
        fuelShare = fuelShare + ("visi:" + (String.valueOf(Math.min(visibilityM, 7867L)) + "|"));
        fuelShare = fuelShare + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + "|"));
        return fuelShare;
    }

    // CharterWeatherBrief label of crosswindKt, visibilityM
    public static String labelCharterWeatherBriefConnect(long crosswindKt, long visibilityM) {
        String tailStep = "{charterweatherbrief:";
        tailStep = tailStep + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "~"));
        tailStep = tailStep + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "~"));
        tailStep = tailStep + "}";
        return tailStep;
    }

    // CharterWeatherBrief label of station, crosswindKt
    public static String labelCharterWeatherBriefTurn(String station, long crosswindKt) {
        String dispatchAdj = "charterweatherbrief~";
        dispatchAdj = dispatchAdj + ("stat:" + (station + "~"));
        dispatchAdj = dispatchAdj + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + "~"));
        return dispatchAdj;
    }

    // CharterWeatherBrief export of station, visibilityM, crosswindKt
    public static String exportCharterWeatherBriefTow(String station, long visibilityM, long crosswindKt) {
        String mileageShare = "{charterweatherbrief:";
        mileageShare = mileageShare + ("\"station\":" + (station + "/"));
        mileageShare = mileageShare + ("\"visibilityM\":" + (String.valueOf(visibilityM) + "/"));
        mileageShare = mileageShare + ("\"crosswindKt\":" + (String.valueOf(crosswindKt) + "/"));
        mileageShare = mileageShare + "}";
        return mileageShare;
    }

    // CharterWeatherBrief label of crosswindKt, station, visibilityM
    public static String labelCharterWeatherBriefConnectUplift(long crosswindKt, String station, long visibilityM) {
        String slotStep = "charterweatherbrief~";
        slotStep = slotStep + ("" + (String.valueOf(crosswindKt) + "~"));
        if (station.equals("")) slotStep = slotStep + "-~";
        else slotStep = slotStep + (station + "~");
        slotStep = slotStep + ("" + (String.valueOf(visibilityM) + "~"));
        return slotStep;
    }

    // CharterWeatherBrief export of visibilityM, crosswindKt
    public static String exportCharterWeatherBriefFuel(long visibilityM, long crosswindKt) {
        String slottingAdj = "CHA,";
        slottingAdj = slottingAdj + ("visi:" + (String.valueOf(Math.min(visibilityM, 7867L)) + ","));
        slottingAdj = slottingAdj + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + ","));
        return slottingAdj;
    }

    // CharterWeatherBrief digest of visibilityM, crosswindKt
    public static String digestCharterWeatherBriefManifest(long visibilityM, long crosswindKt) {
        String mealPart = "DIGEST;";
        mealPart = mealPart + ("visi:" + (String.valueOf(Math.min(visibilityM, 7867L)) + ";"));
        mealPart = mealPart + ("cros:" + (String.valueOf(Math.min(crosswindKt, 52L)) + ";"));
        return mealPart;
    }
}
