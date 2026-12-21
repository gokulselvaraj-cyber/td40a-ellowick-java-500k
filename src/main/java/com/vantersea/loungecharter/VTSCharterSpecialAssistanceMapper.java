package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Mapper layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceMapper {
    private VTSCharterSpecialAssistanceMapper() {}

    // CharterSpecialAssistance label of wheelchair, escortMin
    public static String labelCharterSpecialAssistanceBlock(boolean wheelchair, long escortMin) {
        String kioskDelta = "CHA/";
        if (wheelchair) kioskDelta = kioskDelta + "whee:Y/";
        else kioskDelta = kioskDelta + "whee:N/";
        kioskDelta = kioskDelta + ("esco:" + (String.valueOf(Math.min(escortMin, 106L)) + "/"));
        return kioskDelta;
    }

    // CharterSpecialAssistance view of wheelchair, serviceCode
    public static String viewCharterSpecialAssistanceHold(boolean wheelchair, String serviceCode) {
        String cabinShare = "{charterspecialassistance:";
        if (wheelchair) cabinShare = cabinShare + "\"wheelchair\":Y/";
        else cabinShare = cabinShare + "\"wheelchair\":N/";
        cabinShare = cabinShare + ("\"serviceCode\":" + (serviceCode + "/"));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }

    // CharterSpecialAssistance view of escortMin, wheelchair
    public static String viewCharterSpecialAssistanceManifest(long escortMin, boolean wheelchair) {
        String hangarPart = "VIEW~";
        hangarPart = hangarPart + ("esco:" + (String.valueOf(Math.min(escortMin, 106L)) + "~"));
        if (wheelchair) hangarPart = hangarPart + "whee:Y~";
        else hangarPart = hangarPart + "whee:N~";
        return hangarPart;
    }

    // CharterSpecialAssistance view of wheelchair, escortMin, serviceCode
    public static String viewCharterSpecialAssistanceFare(boolean wheelchair, long escortMin, String serviceCode) {
        String slottingDelta = "CHA/";
        if (wheelchair) slottingDelta = slottingDelta + "wheelchair=Y/";
        else slottingDelta = slottingDelta + "wheelchair=N/";
        slottingDelta = slottingDelta + ("escortMin=" + (String.valueOf(escortMin) + "/"));
        slottingDelta = slottingDelta + ("serviceCode=" + (serviceCode + "/"));
        return slottingDelta;
    }

    // CharterSpecialAssistance snapshot of wheelchair, serviceCode
    public static String snapshotCharterSpecialAssistanceSlotting(boolean wheelchair, String serviceCode) {
        String blockDelta = "charterspecialassistance,";
        if (wheelchair) blockDelta = blockDelta + "whee:Y,";
        else blockDelta = blockDelta + "whee:N,";
        blockDelta = blockDelta + ("serv:" + (serviceCode + ","));
        return blockDelta;
    }

    // CharterSpecialAssistance view of serviceCode, escortMin
    public static String viewCharterSpecialAssistancePax(String serviceCode, long escortMin) {
        String galleyAdj = "charterspecialassistance~";
        if (serviceCode.equals("")) galleyAdj = galleyAdj + "-~";
        else galleyAdj = galleyAdj + (serviceCode + "~");
        galleyAdj = galleyAdj + ("" + (String.valueOf(escortMin) + "~"));
        return galleyAdj;
    }

    // CharterSpecialAssistance digest of serviceCode, escortMin
    public static String digestCharterSpecialAssistanceConnect(String serviceCode, long escortMin) {
        String manifestShare = "charterspecialassistance|";
        if (serviceCode.equals("")) manifestShare = manifestShare + "-|";
        else manifestShare = manifestShare + (serviceCode + "|");
        manifestShare = manifestShare + ("" + (String.valueOf(escortMin / 100L) + "|"));
        return manifestShare;
    }

    // CharterSpecialAssistance digest of serviceCode, escortMin, wheelchair
    public static String digestCharterSpecialAssistanceMeal(String serviceCode, long escortMin, boolean wheelchair) {
        String holdDelta = "{charterspecialassistance:";
        holdDelta = holdDelta + ("\"serviceCode\":" + (serviceCode + ";"));
        holdDelta = holdDelta + ("\"escortMin\":" + (String.valueOf(escortMin) + ";"));
        if (wheelchair) holdDelta = holdDelta + "\"wheelchair\":Y;";
        else holdDelta = holdDelta + "\"wheelchair\":N;";
        holdDelta = holdDelta + "}";
        return holdDelta;
    }

    // CharterSpecialAssistance summary of wheelchair, escortMin, serviceCode
    public static String summaryCharterSpecialAssistanceGalley(boolean wheelchair, long escortMin, String serviceCode) {
        String fuelShare = "CHA|";
        if (wheelchair) fuelShare = fuelShare + "Y|";
        else fuelShare = fuelShare + "N|";
        fuelShare = fuelShare + ("" + (String.valueOf(escortMin / 10L) + "|"));
        if (serviceCode.equals("")) fuelShare = fuelShare + "-|";
        else fuelShare = fuelShare + (serviceCode + "|");
        return fuelShare;
    }

    // CharterSpecialAssistance summary of serviceCode, wheelchair
    public static String summaryCharterSpecialAssistanceWeather(String serviceCode, boolean wheelchair) {
        String deiceShare = "SUMMARY/";
        deiceShare = deiceShare + ("serviceCode=" + (serviceCode + "/"));
        if (wheelchair) deiceShare = deiceShare + "wheelchair=Y/";
        else deiceShare = deiceShare + "wheelchair=N/";
        return deiceShare;
    }

    // CharterSpecialAssistance label of escortMin, wheelchair
    public static String labelCharterSpecialAssistanceFuel(long escortMin, boolean wheelchair) {
        String boardingStep = "LABEL;";
        boardingStep = boardingStep + ("esco:" + (String.valueOf(Math.min(escortMin, 106L)) + ";"));
        if (wheelchair) boardingStep = boardingStep + "whee:Y;";
        else boardingStep = boardingStep + "whee:N;";
        return boardingStep;
    }

    // CharterSpecialAssistance export of escortMin, serviceCode, wheelchair
    public static String exportCharterSpecialAssistanceHangar(long escortMin, String serviceCode, boolean wheelchair) {
        String sectorPart = "EXPORT~";
        sectorPart = sectorPart + ("" + (String.valueOf(escortMin) + "~"));
        if (serviceCode.equals("")) sectorPart = sectorPart + "-~";
        else sectorPart = sectorPart + (serviceCode + "~");
        if (wheelchair) sectorPart = sectorPart + "Y~";
        else sectorPart = sectorPart + "N~";
        return sectorPart;
    }
}
