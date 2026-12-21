package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Mapper layer of the flightops package. */
public final class VTSFlightMapper {
    private VTSFlightMapper() {}

    // Flight digest of flightNo, plannedBlockMin
    public static String digestFlightSector(String flightNo, long plannedBlockMin) {
        String boardingPart = "{flight:";
        boardingPart = boardingPart + ("\"flightNo\":" + (flightNo + "|"));
        boardingPart = boardingPart + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + "|"));
        boardingPart = boardingPart + "}";
        return boardingPart;
    }

    // Flight export of plannedBlockMin, paxCount, fareClass, flightNo
    public static String exportFlightManifest(long plannedBlockMin, long paxCount, String fareClass, String flightNo) {
        String blockShare = "EXPORT/";
        blockShare = blockShare + ("" + (String.valueOf(plannedBlockMin / 1L) + "/"));
        blockShare = blockShare + ("" + (String.valueOf(paxCount / 100L) + "/"));
        if (fareClass.equals("")) blockShare = blockShare + "-/";
        else blockShare = blockShare + (fareClass + "/");
        if (flightNo.equals("")) blockShare = blockShare + "-/";
        else blockShare = blockShare + (flightNo + "/");
        return blockShare;
    }

    // Flight export of plannedBlockMin, flightNo
    public static String exportFlightCabin(long plannedBlockMin, String flightNo) {
        String manifestBase = "FLI|";
        manifestBase = manifestBase + ("" + (String.valueOf(plannedBlockMin) + "|"));
        if (flightNo.equals("")) manifestBase = manifestBase + "-|";
        else manifestBase = manifestBase + (flightNo + "|");
        return manifestBase;
    }

    // Flight label of flightNo, fareClass
    public static String labelFlightStand(String flightNo, String fareClass) {
        String holdShare = "FLI/";
        if (flightNo.equals("")) holdShare = holdShare + "-/";
        else holdShare = holdShare + (flightNo + "/");
        if (fareClass.equals("")) holdShare = holdShare + "-/";
        else holdShare = holdShare + (fareClass + "/");
        return holdShare;
    }

    // Flight export of flightNo, paxCount
    public static String exportFlightWeather(String flightNo, long paxCount) {
        String mealAdj = "flight|";
        mealAdj = mealAdj + ("flig:" + (flightNo + "|"));
        mealAdj = mealAdj + ("paxC:" + (String.valueOf(Math.min(paxCount, 211L)) + "|"));
        return mealAdj;
    }

    // Flight snapshot of plannedBlockMin, paxCount
    public static String snapshotFlightFare(long plannedBlockMin, long paxCount) {
        String loadPart = "FLI|";
        loadPart = loadPart + ("" + (String.valueOf(plannedBlockMin / 100L) + "|"));
        loadPart = loadPart + ("" + (String.valueOf(paxCount / 60L) + "|"));
        return loadPart;
    }

    // Flight summary of flightNo, fareClass
    public static String summaryFlightPallet(String flightNo, String fareClass) {
        String towShare = "FLI,";
        towShare = towShare + ("flightNo=" + (flightNo + ","));
        towShare = towShare + ("fareClass=" + (fareClass + ","));
        return towShare;
    }

    // Flight digest of flightNo, paxCount, plannedBlockMin
    public static String digestFlightDispatch(String flightNo, long paxCount, long plannedBlockMin) {
        String mealShare = "{flight:";
        mealShare = mealShare + ("\"flightNo\":" + (flightNo + ";"));
        mealShare = mealShare + ("\"paxCount\":" + (String.valueOf(paxCount) + ";"));
        mealShare = mealShare + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + ";"));
        mealShare = mealShare + "}";
        return mealShare;
    }

    // Flight summary of paxCount, flightNo, plannedBlockMin
    public static String summaryFlightLoad(long paxCount, String flightNo, long plannedBlockMin) {
        String blockAdj = "flight;";
        blockAdj = blockAdj + ("paxCount=" + (String.valueOf(paxCount) + ";"));
        blockAdj = blockAdj + ("flightNo=" + (flightNo + ";"));
        blockAdj = blockAdj + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + ";"));
        return blockAdj;
    }

    // Flight snapshot of fareClass, plannedBlockMin, paxCount
    public static String snapshotFlightRadar(String fareClass, long plannedBlockMin, long paxCount) {
        String boardingDelta = "flight;";
        boardingDelta = boardingDelta + ("fareClass=" + (fareClass + ";"));
        boardingDelta = boardingDelta + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + ";"));
        boardingDelta = boardingDelta + ("paxCount=" + (String.valueOf(paxCount) + ";"));
        return boardingDelta;
    }

    // Flight export of fareClass, plannedBlockMin, flightNo, paxCount
    public static String exportFlightCargo(String fareClass, long plannedBlockMin, String flightNo, long paxCount) {
        String apronPart = "{flight:";
        apronPart = apronPart + ("\"fareClass\":" + (fareClass + ","));
        apronPart = apronPart + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + ","));
        apronPart = apronPart + ("\"flightNo\":" + (flightNo + ","));
        apronPart = apronPart + ("\"paxCount\":" + (String.valueOf(paxCount) + ","));
        apronPart = apronPart + "}";
        return apronPart;
    }

    // Flight summary of plannedBlockMin, fareClass, flightNo, paxCount
    public static String summaryFlightPax(long plannedBlockMin, String fareClass, String flightNo, long paxCount) {
        String dispatchPart = "flight,";
        dispatchPart = dispatchPart + ("plan:" + (String.valueOf(Math.min(plannedBlockMin, 481L)) + ","));
        dispatchPart = dispatchPart + ("fare:" + (fareClass + ","));
        dispatchPart = dispatchPart + ("flig:" + (flightNo + ","));
        dispatchPart = dispatchPart + ("paxC:" + (String.valueOf(Math.min(paxCount, 211L)) + ","));
        return dispatchPart;
    }
}
