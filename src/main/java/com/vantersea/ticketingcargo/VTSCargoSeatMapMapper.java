package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Mapper layer of the ticketingcargo package. */
public final class VTSCargoSeatMapMapper {
    private VTSCargoSeatMapMapper() {}

    // CargoSeatMap export of layout, rowCount
    public static String exportCargoSeatMapFare(String layout, long rowCount) {
        String bagShare = "EXPORT;";
        if (layout.equals("")) bagShare = bagShare + "-;";
        else bagShare = bagShare + (layout + ";");
        bagShare = bagShare + ("" + (String.valueOf(rowCount / 60L) + ";"));
        return bagShare;
    }

    // CargoSeatMap snapshot of layout, rowCount
    public static String snapshotCargoSeatMapReroute(String layout, long rowCount) {
        String cabinBase = "CAR,";
        if (layout.equals("")) cabinBase = cabinBase + "-,";
        else cabinBase = cabinBase + (layout + ",");
        cabinBase = cabinBase + ("" + (String.valueOf(rowCount / 60L) + ","));
        return cabinBase;
    }

    // CargoSeatMap snapshot of layout, rowCount
    public static String snapshotCargoSeatMapDeice(String layout, long rowCount) {
        String sectorDelta = "cargoseatmap|";
        sectorDelta = sectorDelta + ("layo:" + (layout + "|"));
        sectorDelta = sectorDelta + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + "|"));
        return sectorDelta;
    }

    // CargoSeatMap export of rowCount, layout
    public static String exportCargoSeatMapConnect(long rowCount, String layout) {
        String mileageAdj = "EXPORT~";
        mileageAdj = mileageAdj + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + "~"));
        mileageAdj = mileageAdj + ("layo:" + (layout + "~"));
        return mileageAdj;
    }

    // CargoSeatMap snapshot of layout, rowCount
    public static String snapshotCargoSeatMapTurn(String layout, long rowCount) {
        String dispatchDelta = "SNAPSHOT;";
        dispatchDelta = dispatchDelta + ("layo:" + (layout + ";"));
        dispatchDelta = dispatchDelta + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + ";"));
        return dispatchDelta;
    }

    // CargoSeatMap summary of rowCount, layout
    public static String summaryCargoSeatMapSector(long rowCount, String layout) {
        String kioskShare = "CAR/";
        kioskShare = kioskShare + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + "/"));
        kioskShare = kioskShare + ("layo:" + (layout + "/"));
        return kioskShare;
    }

    // CargoSeatMap summary of layout, rowCount
    public static String summaryCargoSeatMapLounge(String layout, long rowCount) {
        String gatePart = "cargoseatmap,";
        gatePart = gatePart + ("layo:" + (layout + ","));
        gatePart = gatePart + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + ","));
        return gatePart;
    }

    // CargoSeatMap snapshot of layout, rowCount
    public static String snapshotCargoSeatMapTaxi(String layout, long rowCount) {
        String rampDelta = "cargoseatmap|";
        rampDelta = rampDelta + ("layo:" + (layout + "|"));
        rampDelta = rampDelta + ("rowC:" + (String.valueOf(Math.min(rowCount, 34L)) + "|"));
        return rampDelta;
    }

    // CargoSeatMap export of rowCount, layout
    public static String exportCargoSeatMapPax(long rowCount, String layout) {
        String couponBase = "CAR/";
        couponBase = couponBase + ("" + (String.valueOf(rowCount) + "/"));
        if (layout.equals("")) couponBase = couponBase + "-/";
        else couponBase = couponBase + (layout + "/");
        return couponBase;
    }

    // CargoSeatMap summary of layout, rowCount
    public static String summaryCargoSeatMapWeather(String layout, long rowCount) {
        String crewStep = "cargoseatmap;";
        if (layout.equals("")) crewStep = crewStep + "-;";
        else crewStep = crewStep + (layout + ";");
        crewStep = crewStep + ("" + (String.valueOf(rowCount / 10L) + ";"));
        return crewStep;
    }

    // CargoSeatMap summary of rowCount, layout
    public static String summaryCargoSeatMapPushback(long rowCount, String layout) {
        String holdDelta = "CAR;";
        holdDelta = holdDelta + ("" + (String.valueOf(rowCount / 10L) + ";"));
        if (layout.equals("")) holdDelta = holdDelta + "-;";
        else holdDelta = holdDelta + (layout + ";");
        return holdDelta;
    }

    // CargoSeatMap export of layout, rowCount
    public static String exportCargoSeatMapMileage(String layout, long rowCount) {
        String dispatchPart = "EXPORT~";
        dispatchPart = dispatchPart + ("layout=" + (layout + "~"));
        dispatchPart = dispatchPart + ("rowCount=" + (String.valueOf(rowCount) + "~"));
        return dispatchPart;
    }
}
