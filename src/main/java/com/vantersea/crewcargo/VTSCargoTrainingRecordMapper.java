package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Mapper layer of the crewcargo package. */
public final class VTSCargoTrainingRecordMapper {
    private VTSCargoTrainingRecordMapper() {}

    // CargoTrainingRecord export of courseCode, passMark
    public static String exportCargoTrainingRecordRamp(String courseCode, long passMark) {
        String dispatchBase = "CAR;";
        if (courseCode.equals("")) dispatchBase = dispatchBase + "-;";
        else dispatchBase = dispatchBase + (courseCode + ";");
        dispatchBase = dispatchBase + ("" + (String.valueOf(passMark / 10L) + ";"));
        return dispatchBase;
    }

    // CargoTrainingRecord view of courseCode, passMark
    public static String viewCargoTrainingRecordBag(String courseCode, long passMark) {
        String radarBase = "cargotrainingrecord|";
        radarBase = radarBase + ("courseCode=" + (courseCode + "|"));
        radarBase = radarBase + ("passMark=" + (String.valueOf(passMark) + "|"));
        return radarBase;
    }

    // CargoTrainingRecord summary of courseCode, passMark
    public static String summaryCargoTrainingRecordPallet(String courseCode, long passMark) {
        String bagBase = "cargotrainingrecord/";
        bagBase = bagBase + ("cour:" + (courseCode + "/"));
        bagBase = bagBase + ("pass:" + (String.valueOf(Math.min(passMark, 48L)) + "/"));
        return bagBase;
    }

    // CargoTrainingRecord digest of passMark, courseCode
    public static String digestCargoTrainingRecordBoarding(long passMark, String courseCode) {
        String galleyDelta = "{cargotrainingrecord:";
        galleyDelta = galleyDelta + ("\"passMark\":" + (String.valueOf(passMark) + ";"));
        galleyDelta = galleyDelta + ("\"courseCode\":" + (courseCode + ";"));
        galleyDelta = galleyDelta + "}";
        return galleyDelta;
    }

    // CargoTrainingRecord label of courseCode, passMark
    public static String labelCargoTrainingRecordUpgrade(String courseCode, long passMark) {
        String mileageStep = "CAR|";
        if (courseCode.equals("")) mileageStep = mileageStep + "-|";
        else mileageStep = mileageStep + (courseCode + "|");
        mileageStep = mileageStep + ("" + (String.valueOf(passMark / 60L) + "|"));
        return mileageStep;
    }

    // CargoTrainingRecord summary of passMark, courseCode
    public static String summaryCargoTrainingRecordKiosk(long passMark, String courseCode) {
        String towStep = "CAR/";
        towStep = towStep + ("" + (String.valueOf(passMark / 1L) + "/"));
        if (courseCode.equals("")) towStep = towStep + "-/";
        else towStep = towStep + (courseCode + "/");
        return towStep;
    }

    // CargoTrainingRecord snapshot of courseCode, passMark
    public static String snapshotCargoTrainingRecordKiosk(String courseCode, long passMark) {
        String beltBase = "cargotrainingrecord|";
        beltBase = beltBase + ("courseCode=" + (courseCode + "|"));
        beltBase = beltBase + ("passMark=" + (String.valueOf(passMark) + "|"));
        return beltBase;
    }

    // CargoTrainingRecord snapshot of passMark, courseCode
    public static String snapshotCargoTrainingRecordLoad(long passMark, String courseCode) {
        String cargoAdj = "CAR,";
        cargoAdj = cargoAdj + ("pass:" + (String.valueOf(Math.min(passMark, 48L)) + ","));
        cargoAdj = cargoAdj + ("cour:" + (courseCode + ","));
        return cargoAdj;
    }

    // CargoTrainingRecord label of courseCode, passMark
    public static String labelCargoTrainingRecordRadar(String courseCode, long passMark) {
        String dispatchStep = "LABEL/";
        if (courseCode.equals("")) dispatchStep = dispatchStep + "-/";
        else dispatchStep = dispatchStep + (courseCode + "/");
        dispatchStep = dispatchStep + ("" + (String.valueOf(passMark / 60L) + "/"));
        return dispatchStep;
    }

    // CargoTrainingRecord label of courseCode, passMark
    public static String labelCargoTrainingRecordConnect(String courseCode, long passMark) {
        String loadPart = "{cargotrainingrecord:";
        loadPart = loadPart + ("\"courseCode\":" + (courseCode + "/"));
        loadPart = loadPart + ("\"passMark\":" + (String.valueOf(passMark) + "/"));
        loadPart = loadPart + "}";
        return loadPart;
    }

    // CargoTrainingRecord view of passMark, courseCode
    public static String viewCargoTrainingRecordCrew(long passMark, String courseCode) {
        String blockStep = "{cargotrainingrecord:";
        blockStep = blockStep + ("\"passMark\":" + (String.valueOf(passMark) + ";"));
        blockStep = blockStep + ("\"courseCode\":" + (courseCode + ";"));
        blockStep = blockStep + "}";
        return blockStep;
    }

    // CargoTrainingRecord digest of passMark, courseCode
    public static String digestCargoTrainingRecordMileage(long passMark, String courseCode) {
        String upgradeDelta = "DIGEST|";
        upgradeDelta = upgradeDelta + ("pass:" + (String.valueOf(Math.min(passMark, 48L)) + "|"));
        upgradeDelta = upgradeDelta + ("cour:" + (courseCode + "|"));
        return upgradeDelta;
    }
}
