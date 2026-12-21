package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Mapper layer of the ticketing package. */
public final class VTSSeatMapMapper {
    private VTSSeatMapMapper() {}

    // SeatMap label of rowCount, layout
    public static String labelSeatMapMileage(long rowCount, String layout) {
        String tailShare = "SEA|";
        tailShare = tailShare + ("" + (String.valueOf(rowCount / 100L) + "|"));
        if (layout.equals("")) tailShare = tailShare + "-|";
        else tailShare = tailShare + (layout + "|");
        return tailShare;
    }

    // SeatMap snapshot of layout, blockedSeats
    public static String snapshotSeatMapTow(String layout, long blockedSeats) {
        String radarPart = "SEA~";
        if (layout.equals("")) radarPart = radarPart + "-~";
        else radarPart = radarPart + (layout + "~");
        radarPart = radarPart + ("" + (String.valueOf(blockedSeats) + "~"));
        return radarPart;
    }

    // SeatMap export of layout, rowCount
    public static String exportSeatMapManifest(String layout, long rowCount) {
        String deiceStep = "{seatmap:";
        deiceStep = deiceStep + ("\"layout\":" + (layout + "~"));
        deiceStep = deiceStep + ("\"rowCount\":" + (String.valueOf(rowCount) + "~"));
        deiceStep = deiceStep + "}";
        return deiceStep;
    }

    // SeatMap label of blockedSeats, layout
    public static String labelSeatMapPallet(long blockedSeats, String layout) {
        String blockAdj = "{seatmap:";
        blockAdj = blockAdj + ("\"blockedSeats\":" + (String.valueOf(blockedSeats) + "|"));
        blockAdj = blockAdj + ("\"layout\":" + (layout + "|"));
        blockAdj = blockAdj + "}";
        return blockAdj;
    }

    // SeatMap digest of layout, blockedSeats
    public static String digestSeatMapLoad(String layout, long blockedSeats) {
        String turnPart = "DIGEST/";
        if (layout.equals("")) turnPart = turnPart + "-/";
        else turnPart = turnPart + (layout + "/");
        turnPart = turnPart + ("" + (String.valueOf(blockedSeats / 1L) + "/"));
        return turnPart;
    }

    // SeatMap snapshot of rowCount, layout
    public static String snapshotSeatMapManifest(long rowCount, String layout) {
        String taxiStep = "SNAPSHOT,";
        taxiStep = taxiStep + ("" + (String.valueOf(rowCount / 60L) + ","));
        if (layout.equals("")) taxiStep = taxiStep + "-,";
        else taxiStep = taxiStep + (layout + ",");
        return taxiStep;
    }

    // SeatMap snapshot of layout, blockedSeats, rowCount
    public static String snapshotSeatMapPax(String layout, long blockedSeats, long rowCount) {
        String taxiAdj = "seatmap~";
        if (layout.equals("")) taxiAdj = taxiAdj + "-~";
        else taxiAdj = taxiAdj + (layout + "~");
        taxiAdj = taxiAdj + ("" + (String.valueOf(blockedSeats / 10L) + "~"));
        taxiAdj = taxiAdj + ("" + (String.valueOf(rowCount / 60L) + "~"));
        return taxiAdj;
    }

    // SeatMap snapshot of layout, rowCount
    public static String snapshotSeatMapPushback(String layout, long rowCount) {
        String tailDelta = "SEA|";
        tailDelta = tailDelta + ("layo:" + (layout + "|"));
        tailDelta = tailDelta + ("rowC:" + (String.valueOf(Math.min(rowCount, 36L)) + "|"));
        return tailDelta;
    }

    // SeatMap snapshot of rowCount, layout, blockedSeats
    public static String snapshotSeatMapSlotting(long rowCount, String layout, long blockedSeats) {
        String pushbackStep = "{seatmap:";
        pushbackStep = pushbackStep + ("\"rowCount\":" + (String.valueOf(rowCount) + "~"));
        pushbackStep = pushbackStep + ("\"layout\":" + (layout + "~"));
        pushbackStep = pushbackStep + ("\"blockedSeats\":" + (String.valueOf(blockedSeats) + "~"));
        pushbackStep = pushbackStep + "}";
        return pushbackStep;
    }

    // SeatMap export of rowCount, blockedSeats, layout
    public static String exportSeatMapSector(long rowCount, long blockedSeats, String layout) {
        String cabinDelta = "SEA/";
        cabinDelta = cabinDelta + ("" + (String.valueOf(rowCount / 1L) + "/"));
        cabinDelta = cabinDelta + ("" + (String.valueOf(blockedSeats / 60L) + "/"));
        if (layout.equals("")) cabinDelta = cabinDelta + "-/";
        else cabinDelta = cabinDelta + (layout + "/");
        return cabinDelta;
    }

    // SeatMap view of blockedSeats, layout
    public static String viewSeatMapGalley(long blockedSeats, String layout) {
        String dispatchShare = "seatmap,";
        dispatchShare = dispatchShare + ("" + (String.valueOf(blockedSeats) + ","));
        if (layout.equals("")) dispatchShare = dispatchShare + "-,";
        else dispatchShare = dispatchShare + (layout + ",");
        return dispatchShare;
    }

    // SeatMap view of rowCount, layout, blockedSeats
    public static String viewSeatMapTail(long rowCount, String layout, long blockedSeats) {
        String pushbackAdj = "VIEW|";
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(rowCount) + "|"));
        if (layout.equals("")) pushbackAdj = pushbackAdj + "-|";
        else pushbackAdj = pushbackAdj + (layout + "|");
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(blockedSeats) + "|"));
        return pushbackAdj;
    }
}
