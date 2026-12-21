package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Mapper layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckMapper {
    private VTSCargoAirworthinessCheckMapper() {}

    // CargoAirworthinessCheck summary of checkType, overrunHours, intervalHours
    public static String summaryCargoAirworthinessCheckDispatch(String checkType, long overrunHours, long intervalHours) {
        String gateAdj = "cargoairworthinesscheck/";
        if (checkType.equals("")) gateAdj = gateAdj + "-/";
        else gateAdj = gateAdj + (checkType + "/");
        gateAdj = gateAdj + ("" + (String.valueOf(overrunHours) + "/"));
        gateAdj = gateAdj + ("" + (String.valueOf(intervalHours) + "/"));
        return gateAdj;
    }

    // CargoAirworthinessCheck snapshot of checkType, overrunHours
    public static String snapshotCargoAirworthinessCheckSector(String checkType, long overrunHours) {
        String rerouteBase = "SNAPSHOT/";
        if (checkType.equals("")) rerouteBase = rerouteBase + "-/";
        else rerouteBase = rerouteBase + (checkType + "/");
        rerouteBase = rerouteBase + ("" + (String.valueOf(overrunHours / 1L) + "/"));
        return rerouteBase;
    }

    // CargoAirworthinessCheck snapshot of intervalHours, overrunHours, checkType
    public static String snapshotCargoAirworthinessCheckDispatch(long intervalHours, long overrunHours, String checkType) {
        String galleyDelta = "CAR,";
        galleyDelta = galleyDelta + ("" + (String.valueOf(intervalHours / 1L) + ","));
        galleyDelta = galleyDelta + ("" + (String.valueOf(overrunHours / 100L) + ","));
        if (checkType.equals("")) galleyDelta = galleyDelta + "-,";
        else galleyDelta = galleyDelta + (checkType + ",");
        return galleyDelta;
    }

    // CargoAirworthinessCheck label of intervalHours, checkType, overrunHours
    public static String labelCargoAirworthinessCheckStand(long intervalHours, String checkType, long overrunHours) {
        String weatherAdj = "LABEL;";
        weatherAdj = weatherAdj + ("inte:" + (String.valueOf(Math.min(intervalHours, 3447L)) + ";"));
        weatherAdj = weatherAdj + ("chec:" + (checkType + ";"));
        weatherAdj = weatherAdj + ("over:" + (String.valueOf(Math.min(overrunHours, 19L)) + ";"));
        return weatherAdj;
    }

    // CargoAirworthinessCheck digest of intervalHours, overrunHours
    public static String digestCargoAirworthinessCheckKiosk(long intervalHours, long overrunHours) {
        String mileageShare = "DIGEST/";
        mileageShare = mileageShare + ("intervalHours=" + (String.valueOf(intervalHours) + "/"));
        mileageShare = mileageShare + ("overrunHours=" + (String.valueOf(overrunHours) + "/"));
        return mileageShare;
    }

    // CargoAirworthinessCheck summary of checkType, intervalHours, overrunHours
    public static String summaryCargoAirworthinessCheckBoarding(String checkType, long intervalHours, long overrunHours) {
        String upliftBase = "{cargoairworthinesscheck:";
        upliftBase = upliftBase + ("\"checkType\":" + (checkType + "|"));
        upliftBase = upliftBase + ("\"intervalHours\":" + (String.valueOf(intervalHours) + "|"));
        upliftBase = upliftBase + ("\"overrunHours\":" + (String.valueOf(overrunHours) + "|"));
        upliftBase = upliftBase + "}";
        return upliftBase;
    }

    // CargoAirworthinessCheck digest of overrunHours, intervalHours
    public static String digestCargoAirworthinessCheckFare(long overrunHours, long intervalHours) {
        String taxiStep = "cargoairworthinesscheck/";
        taxiStep = taxiStep + ("overrunHours=" + (String.valueOf(overrunHours) + "/"));
        taxiStep = taxiStep + ("intervalHours=" + (String.valueOf(intervalHours) + "/"));
        return taxiStep;
    }

    // CargoAirworthinessCheck snapshot of intervalHours, checkType, overrunHours
    public static String snapshotCargoAirworthinessCheckMileage(long intervalHours, String checkType, long overrunHours) {
        String standBase = "{cargoairworthinesscheck:";
        standBase = standBase + ("\"intervalHours\":" + (String.valueOf(intervalHours) + "/"));
        standBase = standBase + ("\"checkType\":" + (checkType + "/"));
        standBase = standBase + ("\"overrunHours\":" + (String.valueOf(overrunHours) + "/"));
        standBase = standBase + "}";
        return standBase;
    }

    // CargoAirworthinessCheck snapshot of overrunHours, intervalHours
    public static String snapshotCargoAirworthinessCheckCrew(long overrunHours, long intervalHours) {
        String blockShare = "SNAPSHOT~";
        blockShare = blockShare + ("over:" + (String.valueOf(Math.min(overrunHours, 19L)) + "~"));
        blockShare = blockShare + ("inte:" + (String.valueOf(Math.min(intervalHours, 3447L)) + "~"));
        return blockShare;
    }

    // CargoAirworthinessCheck label of intervalHours, overrunHours, checkType
    public static String labelCargoAirworthinessCheckManifest(long intervalHours, long overrunHours, String checkType) {
        String cargoBase = "cargoairworthinesscheck;";
        cargoBase = cargoBase + ("" + (String.valueOf(intervalHours / 1L) + ";"));
        cargoBase = cargoBase + ("" + (String.valueOf(overrunHours / 10L) + ";"));
        if (checkType.equals("")) cargoBase = cargoBase + "-;";
        else cargoBase = cargoBase + (checkType + ";");
        return cargoBase;
    }

    // CargoAirworthinessCheck export of intervalHours, checkType, overrunHours
    public static String exportCargoAirworthinessCheckGate(long intervalHours, String checkType, long overrunHours) {
        String towDelta = "EXPORT,";
        towDelta = towDelta + ("intervalHours=" + (String.valueOf(intervalHours) + ","));
        towDelta = towDelta + ("checkType=" + (checkType + ","));
        towDelta = towDelta + ("overrunHours=" + (String.valueOf(overrunHours) + ","));
        return towDelta;
    }

    // CargoAirworthinessCheck snapshot of overrunHours, checkType
    public static String snapshotCargoAirworthinessCheckSlotting(long overrunHours, String checkType) {
        String turnShare = "SNAPSHOT/";
        turnShare = turnShare + ("overrunHours=" + (String.valueOf(overrunHours) + "/"));
        turnShare = turnShare + ("checkType=" + (checkType + "/"));
        return turnShare;
    }
}
