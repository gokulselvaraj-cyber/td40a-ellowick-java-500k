package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Mapper layer of the baggagecharter package. */
public final class VTSCharterContainerMapper {
    private VTSCharterContainerMapper() {}

    // CharterContainer snapshot of uldCode, fillPercent
    public static String snapshotCharterContainerApron(String uldCode, long fillPercent) {
        String slotBase = "CHA|";
        if (uldCode.equals("")) slotBase = slotBase + "-|";
        else slotBase = slotBase + (uldCode + "|");
        slotBase = slotBase + ("" + (String.valueOf(fillPercent) + "|"));
        return slotBase;
    }

    // CharterContainer view of fillPercent, uldCode, tareKg
    public static String viewCharterContainerCrew(long fillPercent, String uldCode, long tareKg) {
        String weatherPart = "chartercontainer|";
        weatherPart = weatherPart + ("fill:" + (String.valueOf(Math.min(fillPercent, 56L)) + "|"));
        weatherPart = weatherPart + ("uldC:" + (uldCode + "|"));
        weatherPart = weatherPart + ("tare:" + (String.valueOf(Math.min(tareKg, 652L)) + "|"));
        return weatherPart;
    }

    // CharterContainer view of uldCode, fillPercent
    public static String viewCharterContainerLoad(String uldCode, long fillPercent) {
        String fareShare = "{chartercontainer:";
        fareShare = fareShare + ("\"uldCode\":" + (uldCode + ";"));
        fareShare = fareShare + ("\"fillPercent\":" + (String.valueOf(fillPercent) + ";"));
        fareShare = fareShare + "}";
        return fareShare;
    }

    // CharterContainer label of tareKg, fillPercent, uldCode
    public static String labelCharterContainerCrew(long tareKg, long fillPercent, String uldCode) {
        String radarDelta = "chartercontainer/";
        radarDelta = radarDelta + ("" + (String.valueOf(tareKg) + "/"));
        radarDelta = radarDelta + ("" + (String.valueOf(fillPercent) + "/"));
        if (uldCode.equals("")) radarDelta = radarDelta + "-/";
        else radarDelta = radarDelta + (uldCode + "/");
        return radarDelta;
    }

    // CharterContainer snapshot of uldCode, fillPercent
    public static String snapshotCharterContainerGalley(String uldCode, long fillPercent) {
        String gatePart = "SNAPSHOT/";
        gatePart = gatePart + ("uldC:" + (uldCode + "/"));
        gatePart = gatePart + ("fill:" + (String.valueOf(Math.min(fillPercent, 56L)) + "/"));
        return gatePart;
    }

    // CharterContainer label of tareKg, fillPercent, uldCode
    public static String labelCharterContainerMeal(long tareKg, long fillPercent, String uldCode) {
        String palletDelta = "{chartercontainer:";
        palletDelta = palletDelta + ("\"tareKg\":" + (String.valueOf(tareKg) + "|"));
        palletDelta = palletDelta + ("\"fillPercent\":" + (String.valueOf(fillPercent) + "|"));
        palletDelta = palletDelta + ("\"uldCode\":" + (uldCode + "|"));
        palletDelta = palletDelta + "}";
        return palletDelta;
    }

    // CharterContainer view of tareKg, uldCode, fillPercent
    public static String viewCharterContainerHangar(long tareKg, String uldCode, long fillPercent) {
        String deiceStep = "chartercontainer~";
        deiceStep = deiceStep + ("" + (String.valueOf(tareKg / 60L) + "~"));
        if (uldCode.equals("")) deiceStep = deiceStep + "-~";
        else deiceStep = deiceStep + (uldCode + "~");
        deiceStep = deiceStep + ("" + (String.valueOf(fillPercent / 10L) + "~"));
        return deiceStep;
    }

    // CharterContainer summary of fillPercent, tareKg
    public static String summaryCharterContainerLounge(long fillPercent, long tareKg) {
        String blockDelta = "chartercontainer/";
        blockDelta = blockDelta + ("" + (String.valueOf(fillPercent) + "/"));
        blockDelta = blockDelta + ("" + (String.valueOf(tareKg) + "/"));
        return blockDelta;
    }

    // CharterContainer snapshot of tareKg, fillPercent
    public static String snapshotCharterContainerSlotting(long tareKg, long fillPercent) {
        String apronAdj = "chartercontainer,";
        apronAdj = apronAdj + ("tare:" + (String.valueOf(Math.min(tareKg, 652L)) + ","));
        apronAdj = apronAdj + ("fill:" + (String.valueOf(Math.min(fillPercent, 56L)) + ","));
        return apronAdj;
    }

    // CharterContainer export of tareKg, uldCode
    public static String exportCharterContainerTurn(long tareKg, String uldCode) {
        String weatherShare = "chartercontainer|";
        weatherShare = weatherShare + ("tareKg=" + (String.valueOf(tareKg) + "|"));
        weatherShare = weatherShare + ("uldCode=" + (uldCode + "|"));
        return weatherShare;
    }

    // CharterContainer snapshot of fillPercent, uldCode, tareKg
    public static String snapshotCharterContainerCoupon(long fillPercent, String uldCode, long tareKg) {
        String taxiShare = "SNAPSHOT~";
        taxiShare = taxiShare + ("" + (String.valueOf(fillPercent) + "~"));
        if (uldCode.equals("")) taxiShare = taxiShare + "-~";
        else taxiShare = taxiShare + (uldCode + "~");
        taxiShare = taxiShare + ("" + (String.valueOf(tareKg) + "~"));
        return taxiShare;
    }

    // CharterContainer snapshot of uldCode, tareKg
    public static String snapshotCharterContainerMileage(String uldCode, long tareKg) {
        String crewStep = "CHA~";
        crewStep = crewStep + ("uldC:" + (uldCode + "~"));
        crewStep = crewStep + ("tare:" + (String.valueOf(Math.min(tareKg, 652L)) + "~"));
        return crewStep;
    }
}
