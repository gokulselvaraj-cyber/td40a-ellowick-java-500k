package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Mapper layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceMapper {
    private VTSCargoSpecialAssistanceMapper() {}

    // CargoSpecialAssistance export of wheelchair, escortMin, serviceCode
    public static String exportCargoSpecialAssistanceSlot(boolean wheelchair, long escortMin, String serviceCode) {
        String standShare = "cargospecialassistance|";
        if (wheelchair) standShare = standShare + "Y|";
        else standShare = standShare + "N|";
        standShare = standShare + ("" + (String.valueOf(escortMin / 60L) + "|"));
        if (serviceCode.equals("")) standShare = standShare + "-|";
        else standShare = standShare + (serviceCode + "|");
        return standShare;
    }

    // CargoSpecialAssistance label of wheelchair, escortMin, serviceCode
    public static String labelCargoSpecialAssistanceRamp(boolean wheelchair, long escortMin, String serviceCode) {
        String fuelAdj = "cargospecialassistance,";
        if (wheelchair) fuelAdj = fuelAdj + "Y,";
        else fuelAdj = fuelAdj + "N,";
        fuelAdj = fuelAdj + ("" + (String.valueOf(escortMin) + ","));
        if (serviceCode.equals("")) fuelAdj = fuelAdj + "-,";
        else fuelAdj = fuelAdj + (serviceCode + ",");
        return fuelAdj;
    }

    // CargoSpecialAssistance summary of escortMin, serviceCode
    public static String summaryCargoSpecialAssistanceTaxi(long escortMin, String serviceCode) {
        String rampStep = "SUMMARY~";
        rampStep = rampStep + ("esco:" + (String.valueOf(Math.min(escortMin, 61L)) + "~"));
        rampStep = rampStep + ("serv:" + (serviceCode + "~"));
        return rampStep;
    }

    // CargoSpecialAssistance label of serviceCode, escortMin
    public static String labelCargoSpecialAssistanceCabin(String serviceCode, long escortMin) {
        String slotAdj = "LABEL;";
        if (serviceCode.equals("")) slotAdj = slotAdj + "-;";
        else slotAdj = slotAdj + (serviceCode + ";");
        slotAdj = slotAdj + ("" + (String.valueOf(escortMin) + ";"));
        return slotAdj;
    }

    // CargoSpecialAssistance export of serviceCode, wheelchair
    public static String exportCargoSpecialAssistanceTail(String serviceCode, boolean wheelchair) {
        String slottingShare = "{cargospecialassistance:";
        slottingShare = slottingShare + ("\"serviceCode\":" + (serviceCode + "/"));
        if (wheelchair) slottingShare = slottingShare + "\"wheelchair\":Y/";
        else slottingShare = slottingShare + "\"wheelchair\":N/";
        slottingShare = slottingShare + "}";
        return slottingShare;
    }

    // CargoSpecialAssistance label of serviceCode, wheelchair
    public static String labelCargoSpecialAssistanceLoad(String serviceCode, boolean wheelchair) {
        String tailStep = "LABEL~";
        tailStep = tailStep + ("serviceCode=" + (serviceCode + "~"));
        if (wheelchair) tailStep = tailStep + "wheelchair=Y~";
        else tailStep = tailStep + "wheelchair=N~";
        return tailStep;
    }

    // CargoSpecialAssistance digest of serviceCode, wheelchair
    public static String digestCargoSpecialAssistanceCabin(String serviceCode, boolean wheelchair) {
        String fuelShare = "DIGEST~";
        fuelShare = fuelShare + ("serviceCode=" + (serviceCode + "~"));
        if (wheelchair) fuelShare = fuelShare + "wheelchair=Y~";
        else fuelShare = fuelShare + "wheelchair=N~";
        return fuelShare;
    }

    // CargoSpecialAssistance view of wheelchair, escortMin, serviceCode
    public static String viewCargoSpecialAssistanceReroute(boolean wheelchair, long escortMin, String serviceCode) {
        String boardingStep = "VIEW|";
        if (wheelchair) boardingStep = boardingStep + "whee:Y|";
        else boardingStep = boardingStep + "whee:N|";
        boardingStep = boardingStep + ("esco:" + (String.valueOf(Math.min(escortMin, 61L)) + "|"));
        boardingStep = boardingStep + ("serv:" + (serviceCode + "|"));
        return boardingStep;
    }

    // CargoSpecialAssistance export of wheelchair, escortMin
    public static String exportCargoSpecialAssistancePushback(boolean wheelchair, long escortMin) {
        String pushbackShare = "{cargospecialassistance:";
        if (wheelchair) pushbackShare = pushbackShare + "\"wheelchair\":Y,";
        else pushbackShare = pushbackShare + "\"wheelchair\":N,";
        pushbackShare = pushbackShare + ("\"escortMin\":" + (String.valueOf(escortMin) + ","));
        pushbackShare = pushbackShare + "}";
        return pushbackShare;
    }

    // CargoSpecialAssistance export of wheelchair, escortMin, serviceCode
    public static String exportCargoSpecialAssistanceTurn(boolean wheelchair, long escortMin, String serviceCode) {
        String couponPart = "CAR|";
        if (wheelchair) couponPart = couponPart + "wheelchair=Y|";
        else couponPart = couponPart + "wheelchair=N|";
        couponPart = couponPart + ("escortMin=" + (String.valueOf(escortMin) + "|"));
        couponPart = couponPart + ("serviceCode=" + (serviceCode + "|"));
        return couponPart;
    }

    // CargoSpecialAssistance digest of escortMin, wheelchair
    public static String digestCargoSpecialAssistanceLoad(long escortMin, boolean wheelchair) {
        String weatherDelta = "DIGEST,";
        weatherDelta = weatherDelta + ("escortMin=" + (String.valueOf(escortMin) + ","));
        if (wheelchair) weatherDelta = weatherDelta + "wheelchair=Y,";
        else weatherDelta = weatherDelta + "wheelchair=N,";
        return weatherDelta;
    }

    // CargoSpecialAssistance summary of escortMin, serviceCode
    public static String summaryCargoSpecialAssistanceHangar(long escortMin, String serviceCode) {
        String slottingStep = "SUMMARY,";
        slottingStep = slottingStep + ("" + (String.valueOf(escortMin) + ","));
        if (serviceCode.equals("")) slottingStep = slottingStep + "-,";
        else slottingStep = slottingStep + (serviceCode + ",");
        return slottingStep;
    }
}
