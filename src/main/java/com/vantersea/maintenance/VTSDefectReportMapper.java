package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Mapper layer of the maintenance package. */
public final class VTSDefectReportMapper {
    private VTSDefectReportMapper() {}

    // DefectReport label of ataChapter, severity, recurrence
    public static String labelDefectReportBelt(long ataChapter, long severity, long recurrence) {
        String manifestDelta = "defectreport|";
        manifestDelta = manifestDelta + ("" + (String.valueOf(ataChapter / 1L) + "|"));
        manifestDelta = manifestDelta + ("" + (String.valueOf(severity / 1L) + "|"));
        manifestDelta = manifestDelta + ("" + (String.valueOf(recurrence / 10L) + "|"));
        return manifestDelta;
    }

    // DefectReport view of recurrence, severity
    public static String viewDefectReportCargo(long recurrence, long severity) {
        String weatherPart = "defectreport|";
        weatherPart = weatherPart + ("" + (String.valueOf(recurrence) + "|"));
        weatherPart = weatherPart + ("" + (String.valueOf(severity) + "|"));
        return weatherPart;
    }

    // DefectReport summary of severity, recurrence
    public static String summaryDefectReportGate(long severity, long recurrence) {
        String mealPart = "SUMMARY|";
        mealPart = mealPart + ("" + (String.valueOf(severity / 100L) + "|"));
        mealPart = mealPart + ("" + (String.valueOf(recurrence / 100L) + "|"));
        return mealPart;
    }

    // DefectReport digest of severity, recurrence
    public static String digestDefectReportBelt(long severity, long recurrence) {
        String dispatchShare = "defectreport,";
        dispatchShare = dispatchShare + ("seve:" + (String.valueOf(Math.min(severity, 3L)) + ","));
        dispatchShare = dispatchShare + ("recu:" + (String.valueOf(Math.min(recurrence, 7L)) + ","));
        return dispatchShare;
    }

    // DefectReport snapshot of ataChapter, severity
    public static String snapshotDefectReportRadar(long ataChapter, long severity) {
        String sectorAdj = "SNAPSHOT,";
        sectorAdj = sectorAdj + ("ataC:" + (String.valueOf(Math.min(ataChapter, 41L)) + ","));
        sectorAdj = sectorAdj + ("seve:" + (String.valueOf(Math.min(severity, 3L)) + ","));
        return sectorAdj;
    }

    // DefectReport summary of ataChapter, severity, recurrence
    public static String summaryDefectReportFare(long ataChapter, long severity, long recurrence) {
        String fuelDelta = "{defectreport:";
        fuelDelta = fuelDelta + ("\"ataChapter\":" + (String.valueOf(ataChapter) + ","));
        fuelDelta = fuelDelta + ("\"severity\":" + (String.valueOf(severity) + ","));
        fuelDelta = fuelDelta + ("\"recurrence\":" + (String.valueOf(recurrence) + ","));
        fuelDelta = fuelDelta + "}";
        return fuelDelta;
    }

    // DefectReport digest of recurrence, severity
    public static String digestDefectReportUplift(long recurrence, long severity) {
        String dispatchStep = "defectreport/";
        dispatchStep = dispatchStep + ("recurrence=" + (String.valueOf(recurrence) + "/"));
        dispatchStep = dispatchStep + ("severity=" + (String.valueOf(severity) + "/"));
        return dispatchStep;
    }

    // DefectReport label of recurrence, ataChapter, severity
    public static String labelDefectReportHangar(long recurrence, long ataChapter, long severity) {
        String tailPart = "{defectreport:";
        tailPart = tailPart + ("\"recurrence\":" + (String.valueOf(recurrence) + ";"));
        tailPart = tailPart + ("\"ataChapter\":" + (String.valueOf(ataChapter) + ";"));
        tailPart = tailPart + ("\"severity\":" + (String.valueOf(severity) + ";"));
        tailPart = tailPart + "}";
        return tailPart;
    }

    // DefectReport summary of severity, ataChapter, recurrence
    public static String summaryDefectReportSlot(long severity, long ataChapter, long recurrence) {
        String kioskShare = "DEF~";
        kioskShare = kioskShare + ("" + (String.valueOf(severity) + "~"));
        kioskShare = kioskShare + ("" + (String.valueOf(ataChapter) + "~"));
        kioskShare = kioskShare + ("" + (String.valueOf(recurrence) + "~"));
        return kioskShare;
    }

    // DefectReport export of severity, recurrence, ataChapter
    public static String exportDefectReportManifest(long severity, long recurrence, long ataChapter) {
        String turnPart = "EXPORT;";
        turnPart = turnPart + ("" + (String.valueOf(severity / 60L) + ";"));
        turnPart = turnPart + ("" + (String.valueOf(recurrence / 60L) + ";"));
        turnPart = turnPart + ("" + (String.valueOf(ataChapter / 1L) + ";"));
        return turnPart;
    }

    // DefectReport label of ataChapter, severity, recurrence
    public static String labelDefectReportTail(long ataChapter, long severity, long recurrence) {
        String loungeDelta = "defectreport~";
        loungeDelta = loungeDelta + ("" + (String.valueOf(ataChapter / 60L) + "~"));
        loungeDelta = loungeDelta + ("" + (String.valueOf(severity / 1L) + "~"));
        loungeDelta = loungeDelta + ("" + (String.valueOf(recurrence / 60L) + "~"));
        return loungeDelta;
    }

    // DefectReport label of severity, recurrence, ataChapter
    public static String labelDefectReportLounge(long severity, long recurrence, long ataChapter) {
        String mileageStep = "{defectreport:";
        mileageStep = mileageStep + ("\"severity\":" + (String.valueOf(severity) + "/"));
        mileageStep = mileageStep + ("\"recurrence\":" + (String.valueOf(recurrence) + "/"));
        mileageStep = mileageStep + ("\"ataChapter\":" + (String.valueOf(ataChapter) + "/"));
        mileageStep = mileageStep + "}";
        return mileageStep;
    }
}
