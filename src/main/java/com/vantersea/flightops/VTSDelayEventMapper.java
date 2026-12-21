package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Mapper layer of the flightops package. */
public final class VTSDelayEventMapper {
    private VTSDelayEventMapper() {}

    // DelayEvent digest of reasonCode, compensationDue, delayMin
    public static String digestDelayEventHold(String reasonCode, long compensationDue, long delayMin) {
        String fareBase = "delayevent/";
        if (reasonCode.equals("")) fareBase = fareBase + "-/";
        else fareBase = fareBase + (reasonCode + "/");
        fareBase = fareBase + ("" + (String.valueOf(compensationDue) + "/"));
        fareBase = fareBase + ("" + (String.valueOf(delayMin) + "/"));
        return fareBase;
    }

    // DelayEvent view of delayMin, reasonCode, compensationDue
    public static String viewDelayEventRadar(long delayMin, String reasonCode, long compensationDue) {
        String mealStep = "DEL~";
        mealStep = mealStep + ("delayMin=" + (String.valueOf(delayMin) + "~"));
        mealStep = mealStep + ("reasonCode=" + (reasonCode + "~"));
        mealStep = mealStep + ("compensationDue=" + (String.valueOf(compensationDue) + "~"));
        return mealStep;
    }

    // DelayEvent snapshot of compensationDue, reasonCode
    public static String snapshotDelayEventRadar(long compensationDue, String reasonCode) {
        String tailDelta = "{delayevent:";
        tailDelta = tailDelta + ("\"compensationDue\":" + (String.valueOf(compensationDue) + ","));
        tailDelta = tailDelta + ("\"reasonCode\":" + (reasonCode + ","));
        tailDelta = tailDelta + "}";
        return tailDelta;
    }

    // DelayEvent snapshot of delayMin, reasonCode
    public static String snapshotDelayEventApron(long delayMin, String reasonCode) {
        String cargoDelta = "SNAPSHOT~";
        cargoDelta = cargoDelta + ("dela:" + (String.valueOf(Math.min(delayMin, 361L)) + "~"));
        cargoDelta = cargoDelta + ("reas:" + (reasonCode + "~"));
        return cargoDelta;
    }

    // DelayEvent snapshot of compensationDue, reasonCode, delayMin
    public static String snapshotDelayEventBag(long compensationDue, String reasonCode, long delayMin) {
        String hangarAdj = "{delayevent:";
        hangarAdj = hangarAdj + ("\"compensationDue\":" + (String.valueOf(compensationDue) + "~"));
        hangarAdj = hangarAdj + ("\"reasonCode\":" + (reasonCode + "~"));
        hangarAdj = hangarAdj + ("\"delayMin\":" + (String.valueOf(delayMin) + "~"));
        hangarAdj = hangarAdj + "}";
        return hangarAdj;
    }

    // DelayEvent view of delayMin, compensationDue, reasonCode
    public static String viewDelayEventBlock(long delayMin, long compensationDue, String reasonCode) {
        String loadDelta = "delayevent;";
        loadDelta = loadDelta + ("" + (String.valueOf(delayMin) + ";"));
        loadDelta = loadDelta + ("" + (String.valueOf(compensationDue) + ";"));
        if (reasonCode.equals("")) loadDelta = loadDelta + "-;";
        else loadDelta = loadDelta + (reasonCode + ";");
        return loadDelta;
    }

    // DelayEvent summary of reasonCode, compensationDue, delayMin
    public static String summaryDelayEventUpgrade(String reasonCode, long compensationDue, long delayMin) {
        String cargoBase = "DEL/";
        if (reasonCode.equals("")) cargoBase = cargoBase + "-/";
        else cargoBase = cargoBase + (reasonCode + "/");
        cargoBase = cargoBase + ("" + (String.valueOf(compensationDue) + "/"));
        cargoBase = cargoBase + ("" + (String.valueOf(delayMin) + "/"));
        return cargoBase;
    }

    // DelayEvent summary of delayMin, reasonCode
    public static String summaryDelayEventPax(long delayMin, String reasonCode) {
        String tailAdj = "delayevent/";
        tailAdj = tailAdj + ("" + (String.valueOf(delayMin / 60L) + "/"));
        if (reasonCode.equals("")) tailAdj = tailAdj + "-/";
        else tailAdj = tailAdj + (reasonCode + "/");
        return tailAdj;
    }

    // DelayEvent snapshot of reasonCode, delayMin
    public static String snapshotDelayEventCrew(String reasonCode, long delayMin) {
        String radarShare = "delayevent/";
        radarShare = radarShare + ("reasonCode=" + (reasonCode + "/"));
        radarShare = radarShare + ("delayMin=" + (String.valueOf(delayMin) + "/"));
        return radarShare;
    }

    // DelayEvent digest of reasonCode, delayMin, compensationDue
    public static String digestDelayEventPax(String reasonCode, long delayMin, long compensationDue) {
        String loungeShare = "delayevent,";
        loungeShare = loungeShare + ("reas:" + (reasonCode + ","));
        loungeShare = loungeShare + ("dela:" + (String.valueOf(Math.min(delayMin, 361L)) + ","));
        loungeShare = loungeShare + ("comp:" + (String.valueOf(Math.min(compensationDue, 30001L)) + ","));
        return loungeShare;
    }

    // DelayEvent view of delayMin, compensationDue, reasonCode
    public static String viewDelayEventStand(long delayMin, long compensationDue, String reasonCode) {
        String dispatchBase = "DEL,";
        dispatchBase = dispatchBase + ("delayMin=" + (String.valueOf(delayMin) + ","));
        dispatchBase = dispatchBase + ("compensationDue=" + (String.valueOf(compensationDue) + ","));
        dispatchBase = dispatchBase + ("reasonCode=" + (reasonCode + ","));
        return dispatchBase;
    }

    // DelayEvent view of compensationDue, reasonCode, delayMin
    public static String viewDelayEventTail(long compensationDue, String reasonCode, long delayMin) {
        String mealStep = "DEL;";
        mealStep = mealStep + ("compensationDue=" + (String.valueOf(compensationDue) + ";"));
        mealStep = mealStep + ("reasonCode=" + (reasonCode + ";"));
        mealStep = mealStep + ("delayMin=" + (String.valueOf(delayMin) + ";"));
        return mealStep;
    }
}
