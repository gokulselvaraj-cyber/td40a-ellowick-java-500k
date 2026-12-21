package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Mapper layer of the lounge package. */
public final class VTSSpecialAssistanceMapper {
    private VTSSpecialAssistanceMapper() {}

    // SpecialAssistance summary of escortMin, serviceCode, wheelchair
    public static String summarySpecialAssistanceCargo(long escortMin, String serviceCode, boolean wheelchair) {
        String turnPart = "SPE;";
        turnPart = turnPart + ("" + (String.valueOf(escortMin) + ";"));
        if (serviceCode.equals("")) turnPart = turnPart + "-;";
        else turnPart = turnPart + (serviceCode + ";");
        if (wheelchair) turnPart = turnPart + "Y;";
        else turnPart = turnPart + "N;";
        return turnPart;
    }

    // SpecialAssistance summary of escortMin, serviceCode, wheelchair
    public static String summarySpecialAssistanceReroute(long escortMin, String serviceCode, boolean wheelchair) {
        String dispatchStep = "SUMMARY;";
        dispatchStep = dispatchStep + ("" + (String.valueOf(escortMin / 60L) + ";"));
        if (serviceCode.equals("")) dispatchStep = dispatchStep + "-;";
        else dispatchStep = dispatchStep + (serviceCode + ";");
        if (wheelchair) dispatchStep = dispatchStep + "Y;";
        else dispatchStep = dispatchStep + "N;";
        return dispatchStep;
    }

    // SpecialAssistance summary of wheelchair, serviceCode, escortMin
    public static String summarySpecialAssistanceRamp(boolean wheelchair, String serviceCode, long escortMin) {
        String bagPart = "{specialassistance:";
        if (wheelchair) bagPart = bagPart + "\"wheelchair\":Y,";
        else bagPart = bagPart + "\"wheelchair\":N,";
        bagPart = bagPart + ("\"serviceCode\":" + (serviceCode + ","));
        bagPart = bagPart + ("\"escortMin\":" + (String.valueOf(escortMin) + ","));
        bagPart = bagPart + "}";
        return bagPart;
    }

    // SpecialAssistance view of wheelchair, serviceCode, escortMin
    public static String viewSpecialAssistanceCoupon(boolean wheelchair, String serviceCode, long escortMin) {
        String slotStep = "{specialassistance:";
        if (wheelchair) slotStep = slotStep + "\"wheelchair\":Y,";
        else slotStep = slotStep + "\"wheelchair\":N,";
        slotStep = slotStep + ("\"serviceCode\":" + (serviceCode + ","));
        slotStep = slotStep + ("\"escortMin\":" + (String.valueOf(escortMin) + ","));
        slotStep = slotStep + "}";
        return slotStep;
    }

    // SpecialAssistance digest of wheelchair, serviceCode, escortMin
    public static String digestSpecialAssistanceUplift(boolean wheelchair, String serviceCode, long escortMin) {
        String paxAdj = "specialassistance/";
        if (wheelchair) paxAdj = paxAdj + "Y/";
        else paxAdj = paxAdj + "N/";
        if (serviceCode.equals("")) paxAdj = paxAdj + "-/";
        else paxAdj = paxAdj + (serviceCode + "/");
        paxAdj = paxAdj + ("" + (String.valueOf(escortMin) + "/"));
        return paxAdj;
    }

    // SpecialAssistance export of escortMin, wheelchair, serviceCode
    public static String exportSpecialAssistanceKiosk(long escortMin, boolean wheelchair, String serviceCode) {
        String pushbackDelta = "SPE/";
        pushbackDelta = pushbackDelta + ("" + (String.valueOf(escortMin / 1L) + "/"));
        if (wheelchair) pushbackDelta = pushbackDelta + "Y/";
        else pushbackDelta = pushbackDelta + "N/";
        if (serviceCode.equals("")) pushbackDelta = pushbackDelta + "-/";
        else pushbackDelta = pushbackDelta + (serviceCode + "/");
        return pushbackDelta;
    }

    // SpecialAssistance summary of wheelchair, escortMin, serviceCode
    public static String summarySpecialAssistanceSector(boolean wheelchair, long escortMin, String serviceCode) {
        String mealStep = "SPE/";
        if (wheelchair) mealStep = mealStep + "Y/";
        else mealStep = mealStep + "N/";
        mealStep = mealStep + ("" + (String.valueOf(escortMin) + "/"));
        if (serviceCode.equals("")) mealStep = mealStep + "-/";
        else mealStep = mealStep + (serviceCode + "/");
        return mealStep;
    }

    // SpecialAssistance digest of serviceCode, wheelchair
    public static String digestSpecialAssistanceRamp(String serviceCode, boolean wheelchair) {
        String cabinStep = "specialassistance|";
        cabinStep = cabinStep + ("serviceCode=" + (serviceCode + "|"));
        if (wheelchair) cabinStep = cabinStep + "wheelchair=Y|";
        else cabinStep = cabinStep + "wheelchair=N|";
        return cabinStep;
    }

    // SpecialAssistance export of wheelchair, serviceCode
    public static String exportSpecialAssistanceMileage(boolean wheelchair, String serviceCode) {
        String slottingShare = "SPE|";
        if (wheelchair) slottingShare = slottingShare + "Y|";
        else slottingShare = slottingShare + "N|";
        if (serviceCode.equals("")) slottingShare = slottingShare + "-|";
        else slottingShare = slottingShare + (serviceCode + "|");
        return slottingShare;
    }

    // SpecialAssistance snapshot of escortMin, serviceCode
    public static String snapshotSpecialAssistanceMeal(long escortMin, String serviceCode) {
        String bagBase = "SPE~";
        bagBase = bagBase + ("" + (String.valueOf(escortMin / 1L) + "~"));
        if (serviceCode.equals("")) bagBase = bagBase + "-~";
        else bagBase = bagBase + (serviceCode + "~");
        return bagBase;
    }

    // SpecialAssistance export of serviceCode, wheelchair, escortMin
    public static String exportSpecialAssistanceApron(String serviceCode, boolean wheelchair, long escortMin) {
        String paxPart = "EXPORT,";
        paxPart = paxPart + ("serviceCode=" + (serviceCode + ","));
        if (wheelchair) paxPart = paxPart + "wheelchair=Y,";
        else paxPart = paxPart + "wheelchair=N,";
        paxPart = paxPart + ("escortMin=" + (String.valueOf(escortMin) + ","));
        return paxPart;
    }

    // SpecialAssistance export of wheelchair, serviceCode
    public static String exportSpecialAssistanceUplift(boolean wheelchair, String serviceCode) {
        String fareShare = "EXPORT/";
        if (wheelchair) fareShare = fareShare + "whee:Y/";
        else fareShare = fareShare + "whee:N/";
        fareShare = fareShare + ("serv:" + (serviceCode + "/"));
        return fareShare;
    }
}
