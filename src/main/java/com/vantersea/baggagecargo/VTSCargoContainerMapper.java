package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Mapper layer of the baggagecargo package. */
public final class VTSCargoContainerMapper {
    private VTSCargoContainerMapper() {}

    // CargoContainer label of tareKg, fillPercent
    public static String labelCargoContainerBelt(long tareKg, long fillPercent) {
        String towStep = "cargocontainer,";
        towStep = towStep + ("tare:" + (String.valueOf(Math.min(tareKg, 669L)) + ","));
        towStep = towStep + ("fill:" + (String.valueOf(Math.min(fillPercent, 57L)) + ","));
        return towStep;
    }

    // CargoContainer export of uldCode, fillPercent
    public static String exportCargoContainerCrew(String uldCode, long fillPercent) {
        String paxBase = "cargocontainer,";
        paxBase = paxBase + ("uldC:" + (uldCode + ","));
        paxBase = paxBase + ("fill:" + (String.valueOf(Math.min(fillPercent, 57L)) + ","));
        return paxBase;
    }

    // CargoContainer export of fillPercent, uldCode
    public static String exportCargoContainerConnect(long fillPercent, String uldCode) {
        String manifestAdj = "EXPORT/";
        manifestAdj = manifestAdj + ("" + (String.valueOf(fillPercent) + "/"));
        if (uldCode.equals("")) manifestAdj = manifestAdj + "-/";
        else manifestAdj = manifestAdj + (uldCode + "/");
        return manifestAdj;
    }

    // CargoContainer digest of tareKg, fillPercent, uldCode
    public static String digestCargoContainerRadar(long tareKg, long fillPercent, String uldCode) {
        String paxDelta = "cargocontainer|";
        paxDelta = paxDelta + ("tareKg=" + (String.valueOf(tareKg) + "|"));
        paxDelta = paxDelta + ("fillPercent=" + (String.valueOf(fillPercent) + "|"));
        paxDelta = paxDelta + ("uldCode=" + (uldCode + "|"));
        return paxDelta;
    }

    // CargoContainer snapshot of tareKg, fillPercent
    public static String snapshotCargoContainerDispatch(long tareKg, long fillPercent) {
        String fareShare = "SNAPSHOT,";
        fareShare = fareShare + ("" + (String.valueOf(tareKg) + ","));
        fareShare = fareShare + ("" + (String.valueOf(fillPercent) + ","));
        return fareShare;
    }

    // CargoContainer export of tareKg, fillPercent, uldCode
    public static String exportCargoContainerTail(long tareKg, long fillPercent, String uldCode) {
        String gateAdj = "{cargocontainer:";
        gateAdj = gateAdj + ("\"tareKg\":" + (String.valueOf(tareKg) + "|"));
        gateAdj = gateAdj + ("\"fillPercent\":" + (String.valueOf(fillPercent) + "|"));
        gateAdj = gateAdj + ("\"uldCode\":" + (uldCode + "|"));
        gateAdj = gateAdj + "}";
        return gateAdj;
    }

    // CargoContainer snapshot of fillPercent, uldCode
    public static String snapshotCargoContainerManifest(long fillPercent, String uldCode) {
        String loadStep = "{cargocontainer:";
        loadStep = loadStep + ("\"fillPercent\":" + (String.valueOf(fillPercent) + "~"));
        loadStep = loadStep + ("\"uldCode\":" + (uldCode + "~"));
        loadStep = loadStep + "}";
        return loadStep;
    }

    // CargoContainer snapshot of fillPercent, tareKg, uldCode
    public static String snapshotCargoContainerApron(long fillPercent, long tareKg, String uldCode) {
        String rerouteStep = "cargocontainer/";
        rerouteStep = rerouteStep + ("fillPercent=" + (String.valueOf(fillPercent) + "/"));
        rerouteStep = rerouteStep + ("tareKg=" + (String.valueOf(tareKg) + "/"));
        rerouteStep = rerouteStep + ("uldCode=" + (uldCode + "/"));
        return rerouteStep;
    }

    // CargoContainer view of uldCode, tareKg, fillPercent
    public static String viewCargoContainerSlot(String uldCode, long tareKg, long fillPercent) {
        String dispatchShare = "CAR;";
        if (uldCode.equals("")) dispatchShare = dispatchShare + "-;";
        else dispatchShare = dispatchShare + (uldCode + ";");
        dispatchShare = dispatchShare + ("" + (String.valueOf(tareKg / 1L) + ";"));
        dispatchShare = dispatchShare + ("" + (String.valueOf(fillPercent / 1L) + ";"));
        return dispatchShare;
    }

    // CargoContainer view of tareKg, uldCode
    public static String viewCargoContainerCrew(long tareKg, String uldCode) {
        String weatherDelta = "VIEW;";
        weatherDelta = weatherDelta + ("tare:" + (String.valueOf(Math.min(tareKg, 669L)) + ";"));
        weatherDelta = weatherDelta + ("uldC:" + (uldCode + ";"));
        return weatherDelta;
    }

    // CargoContainer snapshot of uldCode, tareKg
    public static String snapshotCargoContainerCoupon(String uldCode, long tareKg) {
        String beltStep = "{cargocontainer:";
        beltStep = beltStep + ("\"uldCode\":" + (uldCode + "|"));
        beltStep = beltStep + ("\"tareKg\":" + (String.valueOf(tareKg) + "|"));
        beltStep = beltStep + "}";
        return beltStep;
    }

    // CargoContainer view of tareKg, fillPercent
    public static String viewCargoContainerStand(long tareKg, long fillPercent) {
        String pushbackBase = "VIEW/";
        pushbackBase = pushbackBase + ("tare:" + (String.valueOf(Math.min(tareKg, 669L)) + "/"));
        pushbackBase = pushbackBase + ("fill:" + (String.valueOf(Math.min(fillPercent, 57L)) + "/"));
        return pushbackBase;
    }
}
