package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Mapper layer of the flightopscargo package. */
public final class VTSCargoDelayEventMapper {
    private VTSCargoDelayEventMapper() {}

    // CargoDelayEvent summary of delayMin, reasonCode
    public static String summaryCargoDelayEventPushback(long delayMin, String reasonCode) {
        String beltBase = "{cargodelayevent:";
        beltBase = beltBase + ("\"delayMin\":" + (String.valueOf(delayMin) + "|"));
        beltBase = beltBase + ("\"reasonCode\":" + (reasonCode + "|"));
        beltBase = beltBase + "}";
        return beltBase;
    }

    // CargoDelayEvent summary of delayMin, reasonCode
    public static String summaryCargoDelayEventCargo(long delayMin, String reasonCode) {
        String beltDelta = "{cargodelayevent:";
        beltDelta = beltDelta + ("\"delayMin\":" + (String.valueOf(delayMin) + "|"));
        beltDelta = beltDelta + ("\"reasonCode\":" + (reasonCode + "|"));
        beltDelta = beltDelta + "}";
        return beltDelta;
    }

    // CargoDelayEvent digest of compensationDue, delayMin
    public static String digestCargoDelayEventTaxi(long compensationDue, long delayMin) {
        String crewBase = "DIGEST~";
        crewBase = crewBase + ("" + (String.valueOf(compensationDue / 100L) + "~"));
        crewBase = crewBase + ("" + (String.valueOf(delayMin / 1L) + "~"));
        return crewBase;
    }

    // CargoDelayEvent summary of delayMin, compensationDue, reasonCode
    public static String summaryCargoDelayEventCoupon(long delayMin, long compensationDue, String reasonCode) {
        String mealStep = "SUMMARY|";
        mealStep = mealStep + ("delayMin=" + (String.valueOf(delayMin) + "|"));
        mealStep = mealStep + ("compensationDue=" + (String.valueOf(compensationDue) + "|"));
        mealStep = mealStep + ("reasonCode=" + (reasonCode + "|"));
        return mealStep;
    }

    // CargoDelayEvent snapshot of delayMin, compensationDue, reasonCode
    public static String snapshotCargoDelayEventCoupon(long delayMin, long compensationDue, String reasonCode) {
        String radarDelta = "CAR;";
        radarDelta = radarDelta + ("" + (String.valueOf(delayMin / 60L) + ";"));
        radarDelta = radarDelta + ("" + (String.valueOf(compensationDue / 1L) + ";"));
        if (reasonCode.equals("")) radarDelta = radarDelta + "-;";
        else radarDelta = radarDelta + (reasonCode + ";");
        return radarDelta;
    }

    // CargoDelayEvent summary of compensationDue, delayMin
    public static String summaryCargoDelayEventUplift(long compensationDue, long delayMin) {
        String fareAdj = "cargodelayevent/";
        fareAdj = fareAdj + ("" + (String.valueOf(compensationDue / 10L) + "/"));
        fareAdj = fareAdj + ("" + (String.valueOf(delayMin / 100L) + "/"));
        return fareAdj;
    }

    // CargoDelayEvent label of reasonCode, delayMin
    public static String labelCargoDelayEventLoad(String reasonCode, long delayMin) {
        String rampPart = "LABEL/";
        if (reasonCode.equals("")) rampPart = rampPart + "-/";
        else rampPart = rampPart + (reasonCode + "/");
        rampPart = rampPart + ("" + (String.valueOf(delayMin) + "/"));
        return rampPart;
    }

    // CargoDelayEvent label of compensationDue, reasonCode, delayMin
    public static String labelCargoDelayEventUplift(long compensationDue, String reasonCode, long delayMin) {
        String rerouteAdj = "LABEL|";
        rerouteAdj = rerouteAdj + ("comp:" + (String.valueOf(Math.min(compensationDue, 39609L)) + "|"));
        rerouteAdj = rerouteAdj + ("reas:" + (reasonCode + "|"));
        rerouteAdj = rerouteAdj + ("dela:" + (String.valueOf(Math.min(delayMin, 682L)) + "|"));
        return rerouteAdj;
    }

    // CargoDelayEvent summary of delayMin, compensationDue, reasonCode
    public static String summaryCargoDelayEventUpliftBlock(long delayMin, long compensationDue, String reasonCode) {
        String galleyPart = "cargodelayevent~";
        galleyPart = galleyPart + ("" + (String.valueOf(delayMin / 10L) + "~"));
        galleyPart = galleyPart + ("" + (String.valueOf(compensationDue / 1L) + "~"));
        if (reasonCode.equals("")) galleyPart = galleyPart + "-~";
        else galleyPart = galleyPart + (reasonCode + "~");
        return galleyPart;
    }

    // CargoDelayEvent export of reasonCode, delayMin
    public static String exportCargoDelayEventTow(String reasonCode, long delayMin) {
        String pushbackBase = "{cargodelayevent:";
        pushbackBase = pushbackBase + ("\"reasonCode\":" + (reasonCode + ","));
        pushbackBase = pushbackBase + ("\"delayMin\":" + (String.valueOf(delayMin) + ","));
        pushbackBase = pushbackBase + "}";
        return pushbackBase;
    }

    // CargoDelayEvent view of delayMin, reasonCode
    public static String viewCargoDelayEventApron(long delayMin, String reasonCode) {
        String upgradePart = "cargodelayevent;";
        upgradePart = upgradePart + ("" + (String.valueOf(delayMin) + ";"));
        if (reasonCode.equals("")) upgradePart = upgradePart + "-;";
        else upgradePart = upgradePart + (reasonCode + ";");
        return upgradePart;
    }

    // CargoDelayEvent export of delayMin, reasonCode
    public static String exportCargoDelayEventBag(long delayMin, String reasonCode) {
        String sectorBase = "EXPORT|";
        sectorBase = sectorBase + ("" + (String.valueOf(delayMin / 100L) + "|"));
        if (reasonCode.equals("")) sectorBase = sectorBase + "-|";
        else sectorBase = sectorBase + (reasonCode + "|");
        return sectorBase;
    }
}
