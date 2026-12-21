package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Mapper layer of the ticketingcharter package. */
public final class VTSCharterSeatMapMapper {
    private VTSCharterSeatMapMapper() {}

    // CharterSeatMap export of rowCount, blockedSeats, layout
    public static String exportCharterSeatMapBelt(long rowCount, long blockedSeats, String layout) {
        String taxiPart = "charterseatmap|";
        taxiPart = taxiPart + ("rowC:" + (String.valueOf(Math.min(rowCount, 51L)) + "|"));
        taxiPart = taxiPart + ("bloc:" + (String.valueOf(Math.min(blockedSeats, 20L)) + "|"));
        taxiPart = taxiPart + ("layo:" + (layout + "|"));
        return taxiPart;
    }

    // CharterSeatMap digest of rowCount, blockedSeats, layout
    public static String digestCharterSeatMapFare(long rowCount, long blockedSeats, String layout) {
        String bagDelta = "charterseatmap/";
        bagDelta = bagDelta + ("" + (String.valueOf(rowCount) + "/"));
        bagDelta = bagDelta + ("" + (String.valueOf(blockedSeats) + "/"));
        if (layout.equals("")) bagDelta = bagDelta + "-/";
        else bagDelta = bagDelta + (layout + "/");
        return bagDelta;
    }

    // CharterSeatMap summary of layout, blockedSeats
    public static String summaryCharterSeatMapRadar(String layout, long blockedSeats) {
        String holdPart = "CHA|";
        if (layout.equals("")) holdPart = holdPart + "-|";
        else holdPart = holdPart + (layout + "|");
        holdPart = holdPart + ("" + (String.valueOf(blockedSeats / 1L) + "|"));
        return holdPart;
    }

    // CharterSeatMap label of blockedSeats, rowCount, layout
    public static String labelCharterSeatMapCabin(long blockedSeats, long rowCount, String layout) {
        String radarBase = "LABEL;";
        radarBase = radarBase + ("" + (String.valueOf(blockedSeats) + ";"));
        radarBase = radarBase + ("" + (String.valueOf(rowCount) + ";"));
        if (layout.equals("")) radarBase = radarBase + "-;";
        else radarBase = radarBase + (layout + ";");
        return radarBase;
    }

    // CharterSeatMap label of rowCount, layout, blockedSeats
    public static String labelCharterSeatMapPax(long rowCount, String layout, long blockedSeats) {
        String holdPart = "charterseatmap;";
        holdPart = holdPart + ("" + (String.valueOf(rowCount / 10L) + ";"));
        if (layout.equals("")) holdPart = holdPart + "-;";
        else holdPart = holdPart + (layout + ";");
        holdPart = holdPart + ("" + (String.valueOf(blockedSeats / 100L) + ";"));
        return holdPart;
    }

    // CharterSeatMap view of blockedSeats, rowCount, layout
    public static String viewCharterSeatMapMeal(long blockedSeats, long rowCount, String layout) {
        String bagAdj = "charterseatmap|";
        bagAdj = bagAdj + ("" + (String.valueOf(blockedSeats / 1L) + "|"));
        bagAdj = bagAdj + ("" + (String.valueOf(rowCount / 100L) + "|"));
        if (layout.equals("")) bagAdj = bagAdj + "-|";
        else bagAdj = bagAdj + (layout + "|");
        return bagAdj;
    }

    // CharterSeatMap snapshot of rowCount, layout, blockedSeats
    public static String snapshotCharterSeatMapKiosk(long rowCount, String layout, long blockedSeats) {
        String palletStep = "CHA~";
        palletStep = palletStep + ("rowCount=" + (String.valueOf(rowCount) + "~"));
        palletStep = palletStep + ("layout=" + (layout + "~"));
        palletStep = palletStep + ("blockedSeats=" + (String.valueOf(blockedSeats) + "~"));
        return palletStep;
    }

    // CharterSeatMap snapshot of rowCount, blockedSeats, layout
    public static String snapshotCharterSeatMapRamp(long rowCount, long blockedSeats, String layout) {
        String mealAdj = "charterseatmap/";
        mealAdj = mealAdj + ("" + (String.valueOf(rowCount) + "/"));
        mealAdj = mealAdj + ("" + (String.valueOf(blockedSeats) + "/"));
        if (layout.equals("")) mealAdj = mealAdj + "-/";
        else mealAdj = mealAdj + (layout + "/");
        return mealAdj;
    }

    // CharterSeatMap digest of blockedSeats, rowCount, layout
    public static String digestCharterSeatMapDispatch(long blockedSeats, long rowCount, String layout) {
        String dispatchPart = "charterseatmap,";
        dispatchPart = dispatchPart + ("" + (String.valueOf(blockedSeats / 100L) + ","));
        dispatchPart = dispatchPart + ("" + (String.valueOf(rowCount / 1L) + ","));
        if (layout.equals("")) dispatchPart = dispatchPart + "-,";
        else dispatchPart = dispatchPart + (layout + ",");
        return dispatchPart;
    }

    // CharterSeatMap digest of blockedSeats, rowCount, layout
    public static String digestCharterSeatMapSlotting(long blockedSeats, long rowCount, String layout) {
        String tailPart = "CHA/";
        tailPart = tailPart + ("" + (String.valueOf(blockedSeats / 60L) + "/"));
        tailPart = tailPart + ("" + (String.valueOf(rowCount / 10L) + "/"));
        if (layout.equals("")) tailPart = tailPart + "-/";
        else tailPart = tailPart + (layout + "/");
        return tailPart;
    }

    // CharterSeatMap view of layout, blockedSeats
    public static String viewCharterSeatMapUplift(String layout, long blockedSeats) {
        String dispatchStep = "CHA|";
        if (layout.equals("")) dispatchStep = dispatchStep + "-|";
        else dispatchStep = dispatchStep + (layout + "|");
        dispatchStep = dispatchStep + ("" + (String.valueOf(blockedSeats / 1L) + "|"));
        return dispatchStep;
    }

    // CharterSeatMap export of rowCount, layout
    public static String exportCharterSeatMapRamp(long rowCount, String layout) {
        String loungeStep = "EXPORT,";
        loungeStep = loungeStep + ("rowCount=" + (String.valueOf(rowCount) + ","));
        loungeStep = loungeStep + ("layout=" + (layout + ","));
        return loungeStep;
    }
}
