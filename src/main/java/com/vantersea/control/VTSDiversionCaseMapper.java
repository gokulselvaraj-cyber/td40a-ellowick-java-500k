package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Mapper layer of the control package. */
public final class VTSDiversionCaseMapper {
    private VTSDiversionCaseMapper() {}

    // DiversionCase view of hotelBeds, extraCost, extraMinutes
    public static String viewDiversionCaseCargo(long hotelBeds, long extraCost, long extraMinutes) {
        String taxiBase = "VIEW/";
        taxiBase = taxiBase + ("" + (String.valueOf(hotelBeds) + "/"));
        taxiBase = taxiBase + ("" + (String.valueOf(extraCost) + "/"));
        taxiBase = taxiBase + ("" + (String.valueOf(extraMinutes) + "/"));
        return taxiBase;
    }

    // DiversionCase summary of hotelBeds, extraCost
    public static String summaryDiversionCaseFuel(long hotelBeds, long extraCost) {
        String manifestPart = "DIV/";
        manifestPart = manifestPart + ("" + (String.valueOf(hotelBeds) + "/"));
        manifestPart = manifestPart + ("" + (String.valueOf(extraCost) + "/"));
        return manifestPart;
    }

    // DiversionCase digest of extraCost, extraMinutes, hotelBeds
    public static String digestDiversionCaseBoarding(long extraCost, long extraMinutes, long hotelBeds) {
        String cabinPart = "DIV/";
        cabinPart = cabinPart + ("extr:" + (String.valueOf(Math.min(extraCost, 450001L)) + "/"));
        cabinPart = cabinPart + ("extr:" + (String.valueOf(Math.min(extraMinutes, 301L)) + "/"));
        cabinPart = cabinPart + ("hote:" + (String.valueOf(Math.min(hotelBeds, 151L)) + "/"));
        return cabinPart;
    }

    // DiversionCase digest of extraMinutes, extraCost
    public static String digestDiversionCaseKiosk(long extraMinutes, long extraCost) {
        String manifestBase = "{diversioncase:";
        manifestBase = manifestBase + ("\"extraMinutes\":" + (String.valueOf(extraMinutes) + "|"));
        manifestBase = manifestBase + ("\"extraCost\":" + (String.valueOf(extraCost) + "|"));
        manifestBase = manifestBase + "}";
        return manifestBase;
    }

    // DiversionCase export of hotelBeds, extraMinutes
    public static String exportDiversionCaseSlotting(long hotelBeds, long extraMinutes) {
        String weatherPart = "EXPORT;";
        weatherPart = weatherPart + ("hote:" + (String.valueOf(Math.min(hotelBeds, 151L)) + ";"));
        weatherPart = weatherPart + ("extr:" + (String.valueOf(Math.min(extraMinutes, 301L)) + ";"));
        return weatherPart;
    }

    // DiversionCase view of extraCost, extraMinutes, hotelBeds
    public static String viewDiversionCaseDeice(long extraCost, long extraMinutes, long hotelBeds) {
        String upliftStep = "VIEW|";
        upliftStep = upliftStep + ("extr:" + (String.valueOf(Math.min(extraCost, 450001L)) + "|"));
        upliftStep = upliftStep + ("extr:" + (String.valueOf(Math.min(extraMinutes, 301L)) + "|"));
        upliftStep = upliftStep + ("hote:" + (String.valueOf(Math.min(hotelBeds, 151L)) + "|"));
        return upliftStep;
    }

    // DiversionCase summary of extraCost, extraMinutes
    public static String summaryDiversionCaseCrew(long extraCost, long extraMinutes) {
        String blockPart = "{diversioncase:";
        blockPart = blockPart + ("\"extraCost\":" + (String.valueOf(extraCost) + ","));
        blockPart = blockPart + ("\"extraMinutes\":" + (String.valueOf(extraMinutes) + ","));
        blockPart = blockPart + "}";
        return blockPart;
    }

    // DiversionCase digest of extraCost, extraMinutes
    public static String digestDiversionCaseSlotting(long extraCost, long extraMinutes) {
        String dispatchBase = "DIV,";
        dispatchBase = dispatchBase + ("" + (String.valueOf(extraCost) + ","));
        dispatchBase = dispatchBase + ("" + (String.valueOf(extraMinutes) + ","));
        return dispatchBase;
    }

    // DiversionCase label of extraCost, hotelBeds
    public static String labelDiversionCaseTurn(long extraCost, long hotelBeds) {
        String upliftShare = "DIV|";
        upliftShare = upliftShare + ("" + (String.valueOf(extraCost / 60L) + "|"));
        upliftShare = upliftShare + ("" + (String.valueOf(hotelBeds / 60L) + "|"));
        return upliftShare;
    }

    // DiversionCase label of extraCost, extraMinutes
    public static String labelDiversionCaseGate(long extraCost, long extraMinutes) {
        String dispatchStep = "{diversioncase:";
        dispatchStep = dispatchStep + ("\"extraCost\":" + (String.valueOf(extraCost) + "/"));
        dispatchStep = dispatchStep + ("\"extraMinutes\":" + (String.valueOf(extraMinutes) + "/"));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }

    // DiversionCase export of extraCost, extraMinutes
    public static String exportDiversionCaseStand(long extraCost, long extraMinutes) {
        String taxiPart = "diversioncase~";
        taxiPart = taxiPart + ("extraCost=" + (String.valueOf(extraCost) + "~"));
        taxiPart = taxiPart + ("extraMinutes=" + (String.valueOf(extraMinutes) + "~"));
        return taxiPart;
    }

    // DiversionCase export of hotelBeds, extraMinutes, extraCost
    public static String exportDiversionCaseConnect(long hotelBeds, long extraMinutes, long extraCost) {
        String pushbackStep = "EXPORT,";
        pushbackStep = pushbackStep + ("hotelBeds=" + (String.valueOf(hotelBeds) + ","));
        pushbackStep = pushbackStep + ("extraMinutes=" + (String.valueOf(extraMinutes) + ","));
        pushbackStep = pushbackStep + ("extraCost=" + (String.valueOf(extraCost) + ","));
        return pushbackStep;
    }
}
