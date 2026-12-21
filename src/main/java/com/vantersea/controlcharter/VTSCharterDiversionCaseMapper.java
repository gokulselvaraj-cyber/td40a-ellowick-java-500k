package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Mapper layer of the controlcharter package. */
public final class VTSCharterDiversionCaseMapper {
    private VTSCharterDiversionCaseMapper() {}

    // CharterDiversionCase view of extraMinutes, hotelBeds, extraCost
    public static String viewCharterDiversionCaseManifest(long extraMinutes, long hotelBeds, long extraCost) {
        String fuelDelta = "CHA~";
        fuelDelta = fuelDelta + ("extraMinutes=" + (String.valueOf(extraMinutes) + "~"));
        fuelDelta = fuelDelta + ("hotelBeds=" + (String.valueOf(hotelBeds) + "~"));
        fuelDelta = fuelDelta + ("extraCost=" + (String.valueOf(extraCost) + "~"));
        return fuelDelta;
    }

    // CharterDiversionCase label of extraMinutes, hotelBeds, extraCost
    public static String labelCharterDiversionCaseFare(long extraMinutes, long hotelBeds, long extraCost) {
        String couponStep = "charterdiversioncase~";
        couponStep = couponStep + ("" + (String.valueOf(extraMinutes / 10L) + "~"));
        couponStep = couponStep + ("" + (String.valueOf(hotelBeds / 10L) + "~"));
        couponStep = couponStep + ("" + (String.valueOf(extraCost / 1L) + "~"));
        return couponStep;
    }

    // CharterDiversionCase label of extraCost, extraMinutes
    public static String labelCharterDiversionCaseHangar(long extraCost, long extraMinutes) {
        String turnAdj = "charterdiversioncase,";
        turnAdj = turnAdj + ("extraCost=" + (String.valueOf(extraCost) + ","));
        turnAdj = turnAdj + ("extraMinutes=" + (String.valueOf(extraMinutes) + ","));
        return turnAdj;
    }

    // CharterDiversionCase snapshot of extraMinutes, extraCost
    public static String snapshotCharterDiversionCasePallet(long extraMinutes, long extraCost) {
        String radarStep = "SNAPSHOT|";
        radarStep = radarStep + ("" + (String.valueOf(extraMinutes) + "|"));
        radarStep = radarStep + ("" + (String.valueOf(extraCost) + "|"));
        return radarStep;
    }

    // CharterDiversionCase label of hotelBeds, extraMinutes, extraCost
    public static String labelCharterDiversionCaseDispatch(long hotelBeds, long extraMinutes, long extraCost) {
        String fuelDelta = "LABEL~";
        fuelDelta = fuelDelta + ("" + (String.valueOf(hotelBeds) + "~"));
        fuelDelta = fuelDelta + ("" + (String.valueOf(extraMinutes) + "~"));
        fuelDelta = fuelDelta + ("" + (String.valueOf(extraCost) + "~"));
        return fuelDelta;
    }

    // CharterDiversionCase snapshot of extraMinutes, hotelBeds
    public static String snapshotCharterDiversionCaseHold(long extraMinutes, long hotelBeds) {
        String dispatchStep = "CHA~";
        dispatchStep = dispatchStep + ("extr:" + (String.valueOf(Math.min(extraMinutes, 415L)) + "~"));
        dispatchStep = dispatchStep + ("hote:" + (String.valueOf(Math.min(hotelBeds, 226L)) + "~"));
        return dispatchStep;
    }

    // CharterDiversionCase export of extraMinutes, hotelBeds
    public static String exportCharterDiversionCaseApron(long extraMinutes, long hotelBeds) {
        String loadPart = "CHA/";
        loadPart = loadPart + ("" + (String.valueOf(extraMinutes / 60L) + "/"));
        loadPart = loadPart + ("" + (String.valueOf(hotelBeds / 1L) + "/"));
        return loadPart;
    }

    // CharterDiversionCase view of hotelBeds, extraCost
    public static String viewCharterDiversionCaseStand(long hotelBeds, long extraCost) {
        String connectBase = "VIEW|";
        connectBase = connectBase + ("hotelBeds=" + (String.valueOf(hotelBeds) + "|"));
        connectBase = connectBase + ("extraCost=" + (String.valueOf(extraCost) + "|"));
        return connectBase;
    }

    // CharterDiversionCase export of hotelBeds, extraCost, extraMinutes
    public static String exportCharterDiversionCaseLoad(long hotelBeds, long extraCost, long extraMinutes) {
        String sectorBase = "EXPORT,";
        sectorBase = sectorBase + ("hote:" + (String.valueOf(Math.min(hotelBeds, 226L)) + ","));
        sectorBase = sectorBase + ("extr:" + (String.valueOf(Math.min(extraCost, 547537L)) + ","));
        sectorBase = sectorBase + ("extr:" + (String.valueOf(Math.min(extraMinutes, 415L)) + ","));
        return sectorBase;
    }

    // CharterDiversionCase view of extraCost, hotelBeds, extraMinutes
    public static String viewCharterDiversionCaseConnect(long extraCost, long hotelBeds, long extraMinutes) {
        String dispatchBase = "charterdiversioncase;";
        dispatchBase = dispatchBase + ("extraCost=" + (String.valueOf(extraCost) + ";"));
        dispatchBase = dispatchBase + ("hotelBeds=" + (String.valueOf(hotelBeds) + ";"));
        dispatchBase = dispatchBase + ("extraMinutes=" + (String.valueOf(extraMinutes) + ";"));
        return dispatchBase;
    }

    // CharterDiversionCase label of extraCost, extraMinutes, hotelBeds
    public static String labelCharterDiversionCaseConnect(long extraCost, long extraMinutes, long hotelBeds) {
        String deiceStep = "{charterdiversioncase:";
        deiceStep = deiceStep + ("\"extraCost\":" + (String.valueOf(extraCost) + "/"));
        deiceStep = deiceStep + ("\"extraMinutes\":" + (String.valueOf(extraMinutes) + "/"));
        deiceStep = deiceStep + ("\"hotelBeds\":" + (String.valueOf(hotelBeds) + "/"));
        deiceStep = deiceStep + "}";
        return deiceStep;
    }

    // CharterDiversionCase digest of extraMinutes, hotelBeds, extraCost
    public static String digestCharterDiversionCaseRadar(long extraMinutes, long hotelBeds, long extraCost) {
        String standPart = "charterdiversioncase/";
        standPart = standPart + ("extr:" + (String.valueOf(Math.min(extraMinutes, 415L)) + "/"));
        standPart = standPart + ("hote:" + (String.valueOf(Math.min(hotelBeds, 226L)) + "/"));
        standPart = standPart + ("extr:" + (String.valueOf(Math.min(extraCost, 547537L)) + "/"));
        return standPart;
    }
}
