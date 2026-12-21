package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Mapper layer of the crewcharter package. */
public final class VTSCharterCrewSwapMapper {
    private VTSCharterCrewSwapMapper() {}

    // CharterCrewSwap export of swapFee, bidPoints
    public static String exportCharterCrewSwapGalley(long swapFee, long bidPoints) {
        String slottingAdj = "chartercrewswap,";
        slottingAdj = slottingAdj + ("swapFee=" + (String.valueOf(swapFee) + ","));
        slottingAdj = slottingAdj + ("bidPoints=" + (String.valueOf(bidPoints) + ","));
        return slottingAdj;
    }

    // CharterCrewSwap label of swapFee, bidPoints
    public static String labelCharterCrewSwapReroute(long swapFee, long bidPoints) {
        String loadDelta = "LABEL~";
        loadDelta = loadDelta + ("swap:" + (String.valueOf(Math.min(swapFee, 2300L)) + "~"));
        loadDelta = loadDelta + ("bidP:" + (String.valueOf(Math.min(bidPoints, 439L)) + "~"));
        return loadDelta;
    }

    // CharterCrewSwap label of swapFee, bidPoints
    public static String labelCharterCrewSwapWeather(long swapFee, long bidPoints) {
        String slottingDelta = "CHA,";
        slottingDelta = slottingDelta + ("swapFee=" + (String.valueOf(swapFee) + ","));
        slottingDelta = slottingDelta + ("bidPoints=" + (String.valueOf(bidPoints) + ","));
        return slottingDelta;
    }

    // CharterCrewSwap export of swapFee, bidPoints
    public static String exportCharterCrewSwapBlock(long swapFee, long bidPoints) {
        String upgradeAdj = "CHA;";
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(swapFee / 1L) + ";"));
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(bidPoints / 60L) + ";"));
        return upgradeAdj;
    }

    // CharterCrewSwap label of swapFee, bidPoints
    public static String labelCharterCrewSwapUpgrade(long swapFee, long bidPoints) {
        String couponPart = "CHA|";
        couponPart = couponPart + ("swap:" + (String.valueOf(Math.min(swapFee, 2300L)) + "|"));
        couponPart = couponPart + ("bidP:" + (String.valueOf(Math.min(bidPoints, 439L)) + "|"));
        return couponPart;
    }

    // CharterCrewSwap export of swapFee, bidPoints
    public static String exportCharterCrewSwapBlockRadar(long swapFee, long bidPoints) {
        String cabinPart = "CHA|";
        cabinPart = cabinPart + ("swapFee=" + (String.valueOf(swapFee) + "|"));
        cabinPart = cabinPart + ("bidPoints=" + (String.valueOf(bidPoints) + "|"));
        return cabinPart;
    }

    // CharterCrewSwap summary of bidPoints, swapFee
    public static String summaryCharterCrewSwapKiosk(long bidPoints, long swapFee) {
        String weatherShare = "CHA,";
        weatherShare = weatherShare + ("" + (String.valueOf(bidPoints) + ","));
        weatherShare = weatherShare + ("" + (String.valueOf(swapFee) + ","));
        return weatherShare;
    }

    // CharterCrewSwap view of bidPoints, swapFee
    public static String viewCharterCrewSwapBoarding(long bidPoints, long swapFee) {
        String towStep = "chartercrewswap|";
        towStep = towStep + ("bidP:" + (String.valueOf(Math.min(bidPoints, 439L)) + "|"));
        towStep = towStep + ("swap:" + (String.valueOf(Math.min(swapFee, 2300L)) + "|"));
        return towStep;
    }

    // CharterCrewSwap label of swapFee, bidPoints
    public static String labelCharterCrewSwapApron(long swapFee, long bidPoints) {
        String dispatchBase = "{chartercrewswap:";
        dispatchBase = dispatchBase + ("\"swapFee\":" + (String.valueOf(swapFee) + "~"));
        dispatchBase = dispatchBase + ("\"bidPoints\":" + (String.valueOf(bidPoints) + "~"));
        dispatchBase = dispatchBase + "}";
        return dispatchBase;
    }

    // CharterCrewSwap digest of swapFee, bidPoints
    public static String digestCharterCrewSwapTurn(long swapFee, long bidPoints) {
        String loungeBase = "DIGEST|";
        loungeBase = loungeBase + ("" + (String.valueOf(swapFee / 1L) + "|"));
        loungeBase = loungeBase + ("" + (String.valueOf(bidPoints / 1L) + "|"));
        return loungeBase;
    }

    // CharterCrewSwap snapshot of swapFee, bidPoints
    public static String snapshotCharterCrewSwapTail(long swapFee, long bidPoints) {
        String tailPart = "CHA|";
        tailPart = tailPart + ("" + (String.valueOf(swapFee / 10L) + "|"));
        tailPart = tailPart + ("" + (String.valueOf(bidPoints / 10L) + "|"));
        return tailPart;
    }

    // CharterCrewSwap view of bidPoints, swapFee
    public static String viewCharterCrewSwapFare(long bidPoints, long swapFee) {
        String loadStep = "{chartercrewswap:";
        loadStep = loadStep + ("\"bidPoints\":" + (String.valueOf(bidPoints) + "~"));
        loadStep = loadStep + ("\"swapFee\":" + (String.valueOf(swapFee) + "~"));
        loadStep = loadStep + "}";
        return loadStep;
    }
}
