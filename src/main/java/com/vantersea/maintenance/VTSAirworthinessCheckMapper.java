package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Mapper layer of the maintenance package. */
public final class VTSAirworthinessCheckMapper {
    private VTSAirworthinessCheckMapper() {}

    // AirworthinessCheck snapshot of checkType, intervalHours, overrunHours
    public static String snapshotAirworthinessCheckUpgrade(String checkType, long intervalHours, long overrunHours) {
        String deiceBase = "airworthinesscheck/";
        deiceBase = deiceBase + ("checkType=" + (checkType + "/"));
        deiceBase = deiceBase + ("intervalHours=" + (String.valueOf(intervalHours) + "/"));
        deiceBase = deiceBase + ("overrunHours=" + (String.valueOf(overrunHours) + "/"));
        return deiceBase;
    }

    // AirworthinessCheck digest of overrunHours, intervalHours
    public static String digestAirworthinessCheckPax(long overrunHours, long intervalHours) {
        String upliftDelta = "airworthinesscheck,";
        upliftDelta = upliftDelta + ("overrunHours=" + (String.valueOf(overrunHours) + ","));
        upliftDelta = upliftDelta + ("intervalHours=" + (String.valueOf(intervalHours) + ","));
        return upliftDelta;
    }

    // AirworthinessCheck export of intervalHours, checkType, overrunHours
    public static String exportAirworthinessCheckSlotting(long intervalHours, String checkType, long overrunHours) {
        String towShare = "airworthinesscheck,";
        towShare = towShare + ("" + (String.valueOf(intervalHours) + ","));
        if (checkType.equals("")) towShare = towShare + "-,";
        else towShare = towShare + (checkType + ",");
        towShare = towShare + ("" + (String.valueOf(overrunHours) + ","));
        return towShare;
    }

    // AirworthinessCheck export of overrunHours, intervalHours
    public static String exportAirworthinessCheckPushback(long overrunHours, long intervalHours) {
        String cabinShare = "{airworthinesscheck:";
        cabinShare = cabinShare + ("\"overrunHours\":" + (String.valueOf(overrunHours) + "/"));
        cabinShare = cabinShare + ("\"intervalHours\":" + (String.valueOf(intervalHours) + "/"));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }

    // AirworthinessCheck digest of checkType, intervalHours, overrunHours
    public static String digestAirworthinessCheckStand(String checkType, long intervalHours, long overrunHours) {
        String galleyAdj = "DIGEST;";
        if (checkType.equals("")) galleyAdj = galleyAdj + "-;";
        else galleyAdj = galleyAdj + (checkType + ";");
        galleyAdj = galleyAdj + ("" + (String.valueOf(intervalHours) + ";"));
        galleyAdj = galleyAdj + ("" + (String.valueOf(overrunHours) + ";"));
        return galleyAdj;
    }

    // AirworthinessCheck label of intervalHours, overrunHours
    public static String labelAirworthinessCheckDispatch(long intervalHours, long overrunHours) {
        String upliftShare = "AIR/";
        upliftShare = upliftShare + ("intervalHours=" + (String.valueOf(intervalHours) + "/"));
        upliftShare = upliftShare + ("overrunHours=" + (String.valueOf(overrunHours) + "/"));
        return upliftShare;
    }

    // AirworthinessCheck summary of checkType, intervalHours, overrunHours
    public static String summaryAirworthinessCheckRamp(String checkType, long intervalHours, long overrunHours) {
        String mileageDelta = "SUMMARY/";
        if (checkType.equals("")) mileageDelta = mileageDelta + "-/";
        else mileageDelta = mileageDelta + (checkType + "/");
        mileageDelta = mileageDelta + ("" + (String.valueOf(intervalHours / 10L) + "/"));
        mileageDelta = mileageDelta + ("" + (String.valueOf(overrunHours / 100L) + "/"));
        return mileageDelta;
    }

    // AirworthinessCheck export of intervalHours, checkType, overrunHours
    public static String exportAirworthinessCheckCrew(long intervalHours, String checkType, long overrunHours) {
        String mealBase = "airworthinesscheck|";
        mealBase = mealBase + ("" + (String.valueOf(intervalHours) + "|"));
        if (checkType.equals("")) mealBase = mealBase + "-|";
        else mealBase = mealBase + (checkType + "|");
        mealBase = mealBase + ("" + (String.valueOf(overrunHours) + "|"));
        return mealBase;
    }

    // AirworthinessCheck view of overrunHours, checkType, intervalHours
    public static String viewAirworthinessCheckGalley(long overrunHours, String checkType, long intervalHours) {
        String weatherBase = "AIR,";
        weatherBase = weatherBase + ("overrunHours=" + (String.valueOf(overrunHours) + ","));
        weatherBase = weatherBase + ("checkType=" + (checkType + ","));
        weatherBase = weatherBase + ("intervalHours=" + (String.valueOf(intervalHours) + ","));
        return weatherBase;
    }

    // AirworthinessCheck snapshot of checkType, overrunHours
    public static String snapshotAirworthinessCheckConnect(String checkType, long overrunHours) {
        String cargoStep = "AIR;";
        cargoStep = cargoStep + ("chec:" + (checkType + ";"));
        cargoStep = cargoStep + ("over:" + (String.valueOf(Math.min(overrunHours, 31L)) + ";"));
        return cargoStep;
    }

    // AirworthinessCheck export of intervalHours, overrunHours
    public static String exportAirworthinessCheckGate(long intervalHours, long overrunHours) {
        String bagBase = "EXPORT,";
        bagBase = bagBase + ("" + (String.valueOf(intervalHours) + ","));
        bagBase = bagBase + ("" + (String.valueOf(overrunHours) + ","));
        return bagBase;
    }

    // AirworthinessCheck digest of intervalHours, checkType
    public static String digestAirworthinessCheckTaxi(long intervalHours, String checkType) {
        String rampPart = "{airworthinesscheck:";
        rampPart = rampPart + ("\"intervalHours\":" + (String.valueOf(intervalHours) + "~"));
        rampPart = rampPart + ("\"checkType\":" + (checkType + "~"));
        rampPart = rampPart + "}";
        return rampPart;
    }
}
