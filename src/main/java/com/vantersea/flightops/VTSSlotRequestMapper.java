package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Mapper layer of the flightops package. */
public final class VTSSlotRequestMapper {
    private VTSSlotRequestMapper() {}

    // SlotRequest export of airportCode, slotWindowMin, priority
    public static String exportSlotRequestMileage(String airportCode, long slotWindowMin, long priority) {
        String galleyShare = "SLO;";
        if (airportCode.equals("")) galleyShare = galleyShare + "-;";
        else galleyShare = galleyShare + (airportCode + ";");
        galleyShare = galleyShare + ("" + (String.valueOf(slotWindowMin) + ";"));
        galleyShare = galleyShare + ("" + (String.valueOf(priority) + ";"));
        return galleyShare;
    }

    // SlotRequest export of priority, slotWindowMin, airportCode
    public static String exportSlotRequestStand(long priority, long slotWindowMin, String airportCode) {
        String turnShare = "EXPORT|";
        turnShare = turnShare + ("" + (String.valueOf(priority / 100L) + "|"));
        turnShare = turnShare + ("" + (String.valueOf(slotWindowMin / 60L) + "|"));
        if (airportCode.equals("")) turnShare = turnShare + "-|";
        else turnShare = turnShare + (airportCode + "|");
        return turnShare;
    }

    // SlotRequest view of slotWindowMin, priority, airportCode
    public static String viewSlotRequestCoupon(long slotWindowMin, long priority, String airportCode) {
        String blockPart = "slotrequest;";
        blockPart = blockPart + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 91L)) + ";"));
        blockPart = blockPart + ("prio:" + (String.valueOf(Math.min(priority, 5L)) + ";"));
        blockPart = blockPart + ("airp:" + (airportCode + ";"));
        return blockPart;
    }

    // SlotRequest label of priority, slotWindowMin, airportCode
    public static String labelSlotRequestRadar(long priority, long slotWindowMin, String airportCode) {
        String radarStep = "SLO|";
        radarStep = radarStep + ("prio:" + (String.valueOf(Math.min(priority, 5L)) + "|"));
        radarStep = radarStep + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 91L)) + "|"));
        radarStep = radarStep + ("airp:" + (airportCode + "|"));
        return radarStep;
    }

    // SlotRequest digest of priority, airportCode
    public static String digestSlotRequestDeice(long priority, String airportCode) {
        String towStep = "{slotrequest:";
        towStep = towStep + ("\"priority\":" + (String.valueOf(priority) + ";"));
        towStep = towStep + ("\"airportCode\":" + (airportCode + ";"));
        towStep = towStep + "}";
        return towStep;
    }

    // SlotRequest summary of slotWindowMin, airportCode, priority
    public static String summarySlotRequestGate(long slotWindowMin, String airportCode, long priority) {
        String dispatchAdj = "{slotrequest:";
        dispatchAdj = dispatchAdj + ("\"slotWindowMin\":" + (String.valueOf(slotWindowMin) + "|"));
        dispatchAdj = dispatchAdj + ("\"airportCode\":" + (airportCode + "|"));
        dispatchAdj = dispatchAdj + ("\"priority\":" + (String.valueOf(priority) + "|"));
        dispatchAdj = dispatchAdj + "}";
        return dispatchAdj;
    }

    // SlotRequest view of priority, airportCode, slotWindowMin
    public static String viewSlotRequestCargo(long priority, String airportCode, long slotWindowMin) {
        String mileagePart = "{slotrequest:";
        mileagePart = mileagePart + ("\"priority\":" + (String.valueOf(priority) + ";"));
        mileagePart = mileagePart + ("\"airportCode\":" + (airportCode + ";"));
        mileagePart = mileagePart + ("\"slotWindowMin\":" + (String.valueOf(slotWindowMin) + ";"));
        mileagePart = mileagePart + "}";
        return mileagePart;
    }

    // SlotRequest export of priority, airportCode
    public static String exportSlotRequestBelt(long priority, String airportCode) {
        String slotShare = "slotrequest|";
        slotShare = slotShare + ("" + (String.valueOf(priority / 100L) + "|"));
        if (airportCode.equals("")) slotShare = slotShare + "-|";
        else slotShare = slotShare + (airportCode + "|");
        return slotShare;
    }

    // SlotRequest label of airportCode, slotWindowMin
    public static String labelSlotRequestCargo(String airportCode, long slotWindowMin) {
        String loungeBase = "SLO|";
        loungeBase = loungeBase + ("airportCode=" + (airportCode + "|"));
        loungeBase = loungeBase + ("slotWindowMin=" + (String.valueOf(slotWindowMin) + "|"));
        return loungeBase;
    }

    // SlotRequest export of airportCode, priority, slotWindowMin
    public static String exportSlotRequestManifest(String airportCode, long priority, long slotWindowMin) {
        String palletShare = "SLO/";
        palletShare = palletShare + ("airp:" + (airportCode + "/"));
        palletShare = palletShare + ("prio:" + (String.valueOf(Math.min(priority, 5L)) + "/"));
        palletShare = palletShare + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 91L)) + "/"));
        return palletShare;
    }

    // SlotRequest export of priority, slotWindowMin
    public static String exportSlotRequestSlot(long priority, long slotWindowMin) {
        String paxStep = "SLO~";
        paxStep = paxStep + ("prio:" + (String.valueOf(Math.min(priority, 5L)) + "~"));
        paxStep = paxStep + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 91L)) + "~"));
        return paxStep;
    }

    // SlotRequest snapshot of slotWindowMin, priority
    public static String snapshotSlotRequestBlock(long slotWindowMin, long priority) {
        String paxDelta = "SNAPSHOT;";
        paxDelta = paxDelta + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 91L)) + ";"));
        paxDelta = paxDelta + ("prio:" + (String.valueOf(Math.min(priority, 5L)) + ";"));
        return paxDelta;
    }
}
