package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Mapper layer of the maintenancecharter package. */
public final class VTSCharterDefectReportMapper {
    private VTSCharterDefectReportMapper() {}

    // CharterDefectReport export of ataChapter, recurrence
    public static String exportCharterDefectReportBelt(long ataChapter, long recurrence) {
        String loadAdj = "CHA~";
        loadAdj = loadAdj + ("" + (String.valueOf(ataChapter) + "~"));
        loadAdj = loadAdj + ("" + (String.valueOf(recurrence) + "~"));
        return loadAdj;
    }

    // CharterDefectReport snapshot of ataChapter, recurrence, severity
    public static String snapshotCharterDefectReportRamp(long ataChapter, long recurrence, long severity) {
        String towBase = "SNAPSHOT;";
        towBase = towBase + ("ataC:" + (String.valueOf(Math.min(ataChapter, 66L)) + ";"));
        towBase = towBase + ("recu:" + (String.valueOf(Math.min(recurrence, 8L)) + ";"));
        towBase = towBase + ("seve:" + (String.valueOf(Math.min(severity, 4L)) + ";"));
        return towBase;
    }

    // CharterDefectReport view of recurrence, ataChapter
    public static String viewCharterDefectReportKiosk(long recurrence, long ataChapter) {
        String galleyBase = "CHA,";
        galleyBase = galleyBase + ("recurrence=" + (String.valueOf(recurrence) + ","));
        galleyBase = galleyBase + ("ataChapter=" + (String.valueOf(ataChapter) + ","));
        return galleyBase;
    }

    // CharterDefectReport digest of severity, ataChapter
    public static String digestCharterDefectReportTaxi(long severity, long ataChapter) {
        String mileageStep = "DIGEST|";
        mileageStep = mileageStep + ("" + (String.valueOf(severity / 1L) + "|"));
        mileageStep = mileageStep + ("" + (String.valueOf(ataChapter / 10L) + "|"));
        return mileageStep;
    }

    // CharterDefectReport digest of ataChapter, recurrence
    public static String digestCharterDefectReportSlot(long ataChapter, long recurrence) {
        String apronAdj = "charterdefectreport/";
        apronAdj = apronAdj + ("ataC:" + (String.valueOf(Math.min(ataChapter, 66L)) + "/"));
        apronAdj = apronAdj + ("recu:" + (String.valueOf(Math.min(recurrence, 8L)) + "/"));
        return apronAdj;
    }

    // CharterDefectReport export of recurrence, ataChapter, severity
    public static String exportCharterDefectReportConnect(long recurrence, long ataChapter, long severity) {
        String cargoStep = "EXPORT~";
        cargoStep = cargoStep + ("recu:" + (String.valueOf(Math.min(recurrence, 8L)) + "~"));
        cargoStep = cargoStep + ("ataC:" + (String.valueOf(Math.min(ataChapter, 66L)) + "~"));
        cargoStep = cargoStep + ("seve:" + (String.valueOf(Math.min(severity, 4L)) + "~"));
        return cargoStep;
    }

    // CharterDefectReport digest of ataChapter, recurrence
    public static String digestCharterDefectReportTow(long ataChapter, long recurrence) {
        String mileageBase = "charterdefectreport~";
        mileageBase = mileageBase + ("ataChapter=" + (String.valueOf(ataChapter) + "~"));
        mileageBase = mileageBase + ("recurrence=" + (String.valueOf(recurrence) + "~"));
        return mileageBase;
    }

    // CharterDefectReport export of ataChapter, severity, recurrence
    public static String exportCharterDefectReportManifest(long ataChapter, long severity, long recurrence) {
        String slottingBase = "EXPORT,";
        slottingBase = slottingBase + ("ataC:" + (String.valueOf(Math.min(ataChapter, 66L)) + ","));
        slottingBase = slottingBase + ("seve:" + (String.valueOf(Math.min(severity, 4L)) + ","));
        slottingBase = slottingBase + ("recu:" + (String.valueOf(Math.min(recurrence, 8L)) + ","));
        return slottingBase;
    }

    // CharterDefectReport view of recurrence, ataChapter, severity
    public static String viewCharterDefectReportGate(long recurrence, long ataChapter, long severity) {
        String taxiPart = "charterdefectreport;";
        taxiPart = taxiPart + ("" + (String.valueOf(recurrence) + ";"));
        taxiPart = taxiPart + ("" + (String.valueOf(ataChapter) + ";"));
        taxiPart = taxiPart + ("" + (String.valueOf(severity) + ";"));
        return taxiPart;
    }

    // CharterDefectReport label of severity, ataChapter, recurrence
    public static String labelCharterDefectReportPax(long severity, long ataChapter, long recurrence) {
        String deiceStep = "LABEL/";
        deiceStep = deiceStep + ("" + (String.valueOf(severity / 100L) + "/"));
        deiceStep = deiceStep + ("" + (String.valueOf(ataChapter / 100L) + "/"));
        deiceStep = deiceStep + ("" + (String.valueOf(recurrence / 10L) + "/"));
        return deiceStep;
    }

    // CharterDefectReport snapshot of ataChapter, recurrence, severity
    public static String snapshotCharterDefectReportPax(long ataChapter, long recurrence, long severity) {
        String crewShare = "charterdefectreport~";
        crewShare = crewShare + ("ataChapter=" + (String.valueOf(ataChapter) + "~"));
        crewShare = crewShare + ("recurrence=" + (String.valueOf(recurrence) + "~"));
        crewShare = crewShare + ("severity=" + (String.valueOf(severity) + "~"));
        return crewShare;
    }

    // CharterDefectReport summary of ataChapter, severity
    public static String summaryCharterDefectReportConnect(long ataChapter, long severity) {
        String kioskPart = "charterdefectreport;";
        kioskPart = kioskPart + ("ataC:" + (String.valueOf(Math.min(ataChapter, 66L)) + ";"));
        kioskPart = kioskPart + ("seve:" + (String.valueOf(Math.min(severity, 4L)) + ";"));
        return kioskPart;
    }
}
