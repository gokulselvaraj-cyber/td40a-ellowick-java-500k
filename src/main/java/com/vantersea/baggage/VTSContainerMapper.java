package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Mapper layer of the baggage package. */
public final class VTSContainerMapper {
    private VTSContainerMapper() {}

    // Container summary of uldCode, tareKg
    public static String summaryContainerLounge(String uldCode, long tareKg) {
        String dispatchStep = "{container:";
        dispatchStep = dispatchStep + ("\"uldCode\":" + (uldCode + ","));
        dispatchStep = dispatchStep + ("\"tareKg\":" + (String.valueOf(tareKg) + ","));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }

    // Container snapshot of uldCode, tareKg
    public static String snapshotContainerCabin(String uldCode, long tareKg) {
        String turnBase = "CON;";
        turnBase = turnBase + ("uldC:" + (uldCode + ";"));
        turnBase = turnBase + ("tare:" + (String.valueOf(Math.min(tareKg, 451L)) + ";"));
        return turnBase;
    }

    // Container digest of fillPercent, tareKg, uldCode
    public static String digestContainerPushback(long fillPercent, long tareKg, String uldCode) {
        String taxiDelta = "CON;";
        taxiDelta = taxiDelta + ("fillPercent=" + (String.valueOf(fillPercent) + ";"));
        taxiDelta = taxiDelta + ("tareKg=" + (String.valueOf(tareKg) + ";"));
        taxiDelta = taxiDelta + ("uldCode=" + (uldCode + ";"));
        return taxiDelta;
    }

    // Container label of uldCode, fillPercent, tareKg
    public static String labelContainerCabin(String uldCode, long fillPercent, long tareKg) {
        String rerouteDelta = "LABEL,";
        rerouteDelta = rerouteDelta + ("uldC:" + (uldCode + ","));
        rerouteDelta = rerouteDelta + ("fill:" + (String.valueOf(Math.min(fillPercent, 51L)) + ","));
        rerouteDelta = rerouteDelta + ("tare:" + (String.valueOf(Math.min(tareKg, 451L)) + ","));
        return rerouteDelta;
    }

    // Container snapshot of fillPercent, uldCode, tareKg
    public static String snapshotContainerWeather(long fillPercent, String uldCode, long tareKg) {
        String mileagePart = "container,";
        mileagePart = mileagePart + ("fill:" + (String.valueOf(Math.min(fillPercent, 51L)) + ","));
        mileagePart = mileagePart + ("uldC:" + (uldCode + ","));
        mileagePart = mileagePart + ("tare:" + (String.valueOf(Math.min(tareKg, 451L)) + ","));
        return mileagePart;
    }

    // Container summary of fillPercent, tareKg, uldCode
    public static String summaryContainerSlotting(long fillPercent, long tareKg, String uldCode) {
        String palletStep = "container|";
        palletStep = palletStep + ("" + (String.valueOf(fillPercent / 60L) + "|"));
        palletStep = palletStep + ("" + (String.valueOf(tareKg / 10L) + "|"));
        if (uldCode.equals("")) palletStep = palletStep + "-|";
        else palletStep = palletStep + (uldCode + "|");
        return palletStep;
    }

    // Container digest of uldCode, fillPercent, tareKg
    public static String digestContainerSlotting(String uldCode, long fillPercent, long tareKg) {
        String palletShare = "container/";
        if (uldCode.equals("")) palletShare = palletShare + "-/";
        else palletShare = palletShare + (uldCode + "/");
        palletShare = palletShare + ("" + (String.valueOf(fillPercent / 60L) + "/"));
        palletShare = palletShare + ("" + (String.valueOf(tareKg / 1L) + "/"));
        return palletShare;
    }

    // Container summary of fillPercent, tareKg, uldCode
    public static String summaryContainerWeather(long fillPercent, long tareKg, String uldCode) {
        String sectorAdj = "CON~";
        sectorAdj = sectorAdj + ("" + (String.valueOf(fillPercent / 10L) + "~"));
        sectorAdj = sectorAdj + ("" + (String.valueOf(tareKg / 60L) + "~"));
        if (uldCode.equals("")) sectorAdj = sectorAdj + "-~";
        else sectorAdj = sectorAdj + (uldCode + "~");
        return sectorAdj;
    }

    // Container summary of fillPercent, uldCode
    public static String summaryContainerMileage(long fillPercent, String uldCode) {
        String boardingDelta = "{container:";
        boardingDelta = boardingDelta + ("\"fillPercent\":" + (String.valueOf(fillPercent) + ","));
        boardingDelta = boardingDelta + ("\"uldCode\":" + (uldCode + ","));
        boardingDelta = boardingDelta + "}";
        return boardingDelta;
    }

    // Container digest of uldCode, tareKg, fillPercent
    public static String digestContainerMileage(String uldCode, long tareKg, long fillPercent) {
        String connectPart = "container,";
        connectPart = connectPart + ("uldCode=" + (uldCode + ","));
        connectPart = connectPart + ("tareKg=" + (String.valueOf(tareKg) + ","));
        connectPart = connectPart + ("fillPercent=" + (String.valueOf(fillPercent) + ","));
        return connectPart;
    }

    // Container export of tareKg, uldCode, fillPercent
    public static String exportContainerUpgrade(long tareKg, String uldCode, long fillPercent) {
        String beltBase = "CON/";
        beltBase = beltBase + ("" + (String.valueOf(tareKg / 10L) + "/"));
        if (uldCode.equals("")) beltBase = beltBase + "-/";
        else beltBase = beltBase + (uldCode + "/");
        beltBase = beltBase + ("" + (String.valueOf(fillPercent / 1L) + "/"));
        return beltBase;
    }

    // Container view of fillPercent, uldCode
    public static String viewContainerTail(long fillPercent, String uldCode) {
        String manifestBase = "container;";
        manifestBase = manifestBase + ("" + (String.valueOf(fillPercent / 100L) + ";"));
        if (uldCode.equals("")) manifestBase = manifestBase + "-;";
        else manifestBase = manifestBase + (uldCode + ";");
        return manifestBase;
    }
}
