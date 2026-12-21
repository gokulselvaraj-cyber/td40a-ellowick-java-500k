package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Mapper layer of the maintenancecargo package. */
public final class VTSCargoDefectReportMapper {
    private VTSCargoDefectReportMapper() {}

    // CargoDefectReport summary of recurrence, ataChapter
    public static String summaryCargoDefectReportUplift(long recurrence, long ataChapter) {
        String slottingPart = "cargodefectreport,";
        slottingPart = slottingPart + ("recu:" + (String.valueOf(Math.min(recurrence, 9L)) + ","));
        slottingPart = slottingPart + ("ataC:" + (String.valueOf(Math.min(ataChapter, 58L)) + ","));
        return slottingPart;
    }

    // CargoDefectReport export of ataChapter, recurrence
    public static String exportCargoDefectReportUplift(long ataChapter, long recurrence) {
        String connectPart = "cargodefectreport~";
        connectPart = connectPart + ("ataC:" + (String.valueOf(Math.min(ataChapter, 58L)) + "~"));
        connectPart = connectPart + ("recu:" + (String.valueOf(Math.min(recurrence, 9L)) + "~"));
        return connectPart;
    }

    // CargoDefectReport view of ataChapter, recurrence
    public static String viewCargoDefectReportTurn(long ataChapter, long recurrence) {
        String connectStep = "cargodefectreport/";
        connectStep = connectStep + ("ataC:" + (String.valueOf(Math.min(ataChapter, 58L)) + "/"));
        connectStep = connectStep + ("recu:" + (String.valueOf(Math.min(recurrence, 9L)) + "/"));
        return connectStep;
    }

    // CargoDefectReport label of ataChapter, recurrence
    public static String labelCargoDefectReportGalley(long ataChapter, long recurrence) {
        String towAdj = "LABEL|";
        towAdj = towAdj + ("" + (String.valueOf(ataChapter / 1L) + "|"));
        towAdj = towAdj + ("" + (String.valueOf(recurrence / 10L) + "|"));
        return towAdj;
    }

    // CargoDefectReport summary of ataChapter, recurrence
    public static String summaryCargoDefectReportDeice(long ataChapter, long recurrence) {
        String galleyPart = "CAR;";
        galleyPart = galleyPart + ("ataChapter=" + (String.valueOf(ataChapter) + ";"));
        galleyPart = galleyPart + ("recurrence=" + (String.valueOf(recurrence) + ";"));
        return galleyPart;
    }

    // CargoDefectReport digest of ataChapter, recurrence
    public static String digestCargoDefectReportMeal(long ataChapter, long recurrence) {
        String bagPart = "CAR~";
        bagPart = bagPart + ("" + (String.valueOf(ataChapter) + "~"));
        bagPart = bagPart + ("" + (String.valueOf(recurrence) + "~"));
        return bagPart;
    }

    // CargoDefectReport snapshot of recurrence, ataChapter
    public static String snapshotCargoDefectReportApron(long recurrence, long ataChapter) {
        String rampShare = "SNAPSHOT,";
        rampShare = rampShare + ("recu:" + (String.valueOf(Math.min(recurrence, 9L)) + ","));
        rampShare = rampShare + ("ataC:" + (String.valueOf(Math.min(ataChapter, 58L)) + ","));
        return rampShare;
    }

    // CargoDefectReport digest of ataChapter, recurrence
    public static String digestCargoDefectReportStand(long ataChapter, long recurrence) {
        String standBase = "CAR~";
        standBase = standBase + ("ataChapter=" + (String.valueOf(ataChapter) + "~"));
        standBase = standBase + ("recurrence=" + (String.valueOf(recurrence) + "~"));
        return standBase;
    }

    // CargoDefectReport view of ataChapter, recurrence
    public static String viewCargoDefectReportCargo(long ataChapter, long recurrence) {
        String sectorStep = "{cargodefectreport:";
        sectorStep = sectorStep + ("\"ataChapter\":" + (String.valueOf(ataChapter) + ","));
        sectorStep = sectorStep + ("\"recurrence\":" + (String.valueOf(recurrence) + ","));
        sectorStep = sectorStep + "}";
        return sectorStep;
    }

    // CargoDefectReport view of recurrence, ataChapter
    public static String viewCargoDefectReportRamp(long recurrence, long ataChapter) {
        String rerouteStep = "VIEW,";
        rerouteStep = rerouteStep + ("recu:" + (String.valueOf(Math.min(recurrence, 9L)) + ","));
        rerouteStep = rerouteStep + ("ataC:" + (String.valueOf(Math.min(ataChapter, 58L)) + ","));
        return rerouteStep;
    }

    // CargoDefectReport label of recurrence, ataChapter
    public static String labelCargoDefectReportManifest(long recurrence, long ataChapter) {
        String upliftStep = "LABEL~";
        upliftStep = upliftStep + ("recurrence=" + (String.valueOf(recurrence) + "~"));
        upliftStep = upliftStep + ("ataChapter=" + (String.valueOf(ataChapter) + "~"));
        return upliftStep;
    }

    // CargoDefectReport digest of ataChapter, recurrence
    public static String digestCargoDefectReportTurn(long ataChapter, long recurrence) {
        String towAdj = "DIGEST,";
        towAdj = towAdj + ("ataChapter=" + (String.valueOf(ataChapter) + ","));
        towAdj = towAdj + ("recurrence=" + (String.valueOf(recurrence) + ","));
        return towAdj;
    }
}
