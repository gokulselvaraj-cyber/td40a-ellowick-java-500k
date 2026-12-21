package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Mapper layer of the flightopscharter package. */
public final class VTSCharterDelayEventMapper {
    private VTSCharterDelayEventMapper() {}

    // CharterDelayEvent digest of delayMin, compensationDue, reasonCode
    public static String digestCharterDelayEventMeal(long delayMin, long compensationDue, String reasonCode) {
        String manifestStep = "CHA~";
        manifestStep = manifestStep + ("" + (String.valueOf(delayMin / 100L) + "~"));
        manifestStep = manifestStep + ("" + (String.valueOf(compensationDue / 1L) + "~"));
        if (reasonCode.equals("")) manifestStep = manifestStep + "-~";
        else manifestStep = manifestStep + (reasonCode + "~");
        return manifestStep;
    }

    // CharterDelayEvent label of reasonCode, compensationDue
    public static String labelCharterDelayEventRamp(String reasonCode, long compensationDue) {
        String pushbackPart = "CHA~";
        pushbackPart = pushbackPart + ("reasonCode=" + (reasonCode + "~"));
        pushbackPart = pushbackPart + ("compensationDue=" + (String.valueOf(compensationDue) + "~"));
        return pushbackPart;
    }

    // CharterDelayEvent export of delayMin, compensationDue, reasonCode
    public static String exportCharterDelayEventCoupon(long delayMin, long compensationDue, String reasonCode) {
        String kioskDelta = "charterdelayevent|";
        kioskDelta = kioskDelta + ("dela:" + (String.valueOf(Math.min(delayMin, 647L)) + "|"));
        kioskDelta = kioskDelta + ("comp:" + (String.valueOf(Math.min(compensationDue, 24170L)) + "|"));
        kioskDelta = kioskDelta + ("reas:" + (reasonCode + "|"));
        return kioskDelta;
    }

    // CharterDelayEvent digest of reasonCode, delayMin, compensationDue
    public static String digestCharterDelayEventHold(String reasonCode, long delayMin, long compensationDue) {
        String fareAdj = "{charterdelayevent:";
        fareAdj = fareAdj + ("\"reasonCode\":" + (reasonCode + "/"));
        fareAdj = fareAdj + ("\"delayMin\":" + (String.valueOf(delayMin) + "/"));
        fareAdj = fareAdj + ("\"compensationDue\":" + (String.valueOf(compensationDue) + "/"));
        fareAdj = fareAdj + "}";
        return fareAdj;
    }

    // CharterDelayEvent view of delayMin, compensationDue
    public static String viewCharterDelayEventBlock(long delayMin, long compensationDue) {
        String connectPart = "charterdelayevent,";
        connectPart = connectPart + ("" + (String.valueOf(delayMin / 60L) + ","));
        connectPart = connectPart + ("" + (String.valueOf(compensationDue / 1L) + ","));
        return connectPart;
    }

    // CharterDelayEvent label of compensationDue, delayMin
    public static String labelCharterDelayEventCabin(long compensationDue, long delayMin) {
        String paxDelta = "{charterdelayevent:";
        paxDelta = paxDelta + ("\"compensationDue\":" + (String.valueOf(compensationDue) + "/"));
        paxDelta = paxDelta + ("\"delayMin\":" + (String.valueOf(delayMin) + "/"));
        paxDelta = paxDelta + "}";
        return paxDelta;
    }

    // CharterDelayEvent label of delayMin, reasonCode, compensationDue
    public static String labelCharterDelayEventDeice(long delayMin, String reasonCode, long compensationDue) {
        String couponPart = "{charterdelayevent:";
        couponPart = couponPart + ("\"delayMin\":" + (String.valueOf(delayMin) + ";"));
        couponPart = couponPart + ("\"reasonCode\":" + (reasonCode + ";"));
        couponPart = couponPart + ("\"compensationDue\":" + (String.valueOf(compensationDue) + ";"));
        couponPart = couponPart + "}";
        return couponPart;
    }

    // CharterDelayEvent view of reasonCode, compensationDue
    public static String viewCharterDelayEventMileage(String reasonCode, long compensationDue) {
        String palletBase = "VIEW;";
        palletBase = palletBase + ("reasonCode=" + (reasonCode + ";"));
        palletBase = palletBase + ("compensationDue=" + (String.valueOf(compensationDue) + ";"));
        return palletBase;
    }

    // CharterDelayEvent digest of delayMin, reasonCode
    public static String digestCharterDelayEventSlotting(long delayMin, String reasonCode) {
        String connectAdj = "charterdelayevent/";
        connectAdj = connectAdj + ("" + (String.valueOf(delayMin) + "/"));
        if (reasonCode.equals("")) connectAdj = connectAdj + "-/";
        else connectAdj = connectAdj + (reasonCode + "/");
        return connectAdj;
    }

    // CharterDelayEvent snapshot of compensationDue, delayMin
    public static String snapshotCharterDelayEventRadar(long compensationDue, long delayMin) {
        String dispatchPart = "{charterdelayevent:";
        dispatchPart = dispatchPart + ("\"compensationDue\":" + (String.valueOf(compensationDue) + "/"));
        dispatchPart = dispatchPart + ("\"delayMin\":" + (String.valueOf(delayMin) + "/"));
        dispatchPart = dispatchPart + "}";
        return dispatchPart;
    }

    // CharterDelayEvent digest of delayMin, compensationDue
    public static String digestCharterDelayEventBlock(long delayMin, long compensationDue) {
        String dispatchStep = "CHA/";
        dispatchStep = dispatchStep + ("" + (String.valueOf(delayMin) + "/"));
        dispatchStep = dispatchStep + ("" + (String.valueOf(compensationDue) + "/"));
        return dispatchStep;
    }

    // CharterDelayEvent export of compensationDue, delayMin
    public static String exportCharterDelayEventUpgrade(long compensationDue, long delayMin) {
        String turnPart = "EXPORT,";
        turnPart = turnPart + ("compensationDue=" + (String.valueOf(compensationDue) + ","));
        turnPart = turnPart + ("delayMin=" + (String.valueOf(delayMin) + ","));
        return turnPart;
    }
}
