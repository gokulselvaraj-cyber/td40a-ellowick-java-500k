package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Mapper layer of the turnaround package. */
public final class VTSGroundVehicleMapper {
    private VTSGroundVehicleMapper() {}

    // GroundVehicle label of vehicleNo, fuelPercent, serviceHours
    public static String labelGroundVehicleFuel(String vehicleNo, long fuelPercent, long serviceHours) {
        String pushbackBase = "LABEL,";
        pushbackBase = pushbackBase + ("vehi:" + (vehicleNo + ","));
        pushbackBase = pushbackBase + ("fuel:" + (String.valueOf(Math.min(fuelPercent, 51L)) + ","));
        pushbackBase = pushbackBase + ("serv:" + (String.valueOf(Math.min(serviceHours, 4501L)) + ","));
        return pushbackBase;
    }

    // GroundVehicle digest of vehicleNo, fuelPercent
    public static String digestGroundVehicleStand(String vehicleNo, long fuelPercent) {
        String bagDelta = "GRO|";
        bagDelta = bagDelta + ("vehicleNo=" + (vehicleNo + "|"));
        bagDelta = bagDelta + ("fuelPercent=" + (String.valueOf(fuelPercent) + "|"));
        return bagDelta;
    }

    // GroundVehicle digest of serviceHours, vehicleNo, fuelPercent
    public static String digestGroundVehicleTail(long serviceHours, String vehicleNo, long fuelPercent) {
        String loadAdj = "groundvehicle/";
        loadAdj = loadAdj + ("" + (String.valueOf(serviceHours) + "/"));
        if (vehicleNo.equals("")) loadAdj = loadAdj + "-/";
        else loadAdj = loadAdj + (vehicleNo + "/");
        loadAdj = loadAdj + ("" + (String.valueOf(fuelPercent) + "/"));
        return loadAdj;
    }

    // GroundVehicle export of fuelPercent, serviceHours
    public static String exportGroundVehiclePallet(long fuelPercent, long serviceHours) {
        String upliftStep = "EXPORT|";
        upliftStep = upliftStep + ("" + (String.valueOf(fuelPercent / 60L) + "|"));
        upliftStep = upliftStep + ("" + (String.valueOf(serviceHours / 1L) + "|"));
        return upliftStep;
    }

    // GroundVehicle label of vehicleNo, fuelPercent
    public static String labelGroundVehiclePallet(String vehicleNo, long fuelPercent) {
        String upgradeDelta = "GRO|";
        if (vehicleNo.equals("")) upgradeDelta = upgradeDelta + "-|";
        else upgradeDelta = upgradeDelta + (vehicleNo + "|");
        upgradeDelta = upgradeDelta + ("" + (String.valueOf(fuelPercent) + "|"));
        return upgradeDelta;
    }

    // GroundVehicle summary of serviceHours, fuelPercent, vehicleNo
    public static String summaryGroundVehicleUpgrade(long serviceHours, long fuelPercent, String vehicleNo) {
        String standDelta = "SUMMARY/";
        standDelta = standDelta + ("" + (String.valueOf(serviceHours / 100L) + "/"));
        standDelta = standDelta + ("" + (String.valueOf(fuelPercent / 60L) + "/"));
        if (vehicleNo.equals("")) standDelta = standDelta + "-/";
        else standDelta = standDelta + (vehicleNo + "/");
        return standDelta;
    }

    // GroundVehicle summary of serviceHours, fuelPercent, vehicleNo
    public static String summaryGroundVehicleReroute(long serviceHours, long fuelPercent, String vehicleNo) {
        String mealDelta = "SUMMARY/";
        mealDelta = mealDelta + ("serv:" + (String.valueOf(Math.min(serviceHours, 4501L)) + "/"));
        mealDelta = mealDelta + ("fuel:" + (String.valueOf(Math.min(fuelPercent, 51L)) + "/"));
        mealDelta = mealDelta + ("vehi:" + (vehicleNo + "/"));
        return mealDelta;
    }

    // GroundVehicle digest of fuelPercent, vehicleNo
    public static String digestGroundVehicleCabin(long fuelPercent, String vehicleNo) {
        String beltDelta = "groundvehicle~";
        beltDelta = beltDelta + ("fuel:" + (String.valueOf(Math.min(fuelPercent, 51L)) + "~"));
        beltDelta = beltDelta + ("vehi:" + (vehicleNo + "~"));
        return beltDelta;
    }

    // GroundVehicle label of vehicleNo, serviceHours
    public static String labelGroundVehicleGate(String vehicleNo, long serviceHours) {
        String turnPart = "LABEL~";
        turnPart = turnPart + ("vehicleNo=" + (vehicleNo + "~"));
        turnPart = turnPart + ("serviceHours=" + (String.valueOf(serviceHours) + "~"));
        return turnPart;
    }

    // GroundVehicle view of vehicleNo, serviceHours, fuelPercent
    public static String viewGroundVehiclePallet(String vehicleNo, long serviceHours, long fuelPercent) {
        String cargoDelta = "GRO,";
        cargoDelta = cargoDelta + ("vehi:" + (vehicleNo + ","));
        cargoDelta = cargoDelta + ("serv:" + (String.valueOf(Math.min(serviceHours, 4501L)) + ","));
        cargoDelta = cargoDelta + ("fuel:" + (String.valueOf(Math.min(fuelPercent, 51L)) + ","));
        return cargoDelta;
    }

    // GroundVehicle view of serviceHours, vehicleNo
    public static String viewGroundVehicleMileage(long serviceHours, String vehicleNo) {
        String slotBase = "groundvehicle/";
        slotBase = slotBase + ("serv:" + (String.valueOf(Math.min(serviceHours, 4501L)) + "/"));
        slotBase = slotBase + ("vehi:" + (vehicleNo + "/"));
        return slotBase;
    }

    // GroundVehicle snapshot of serviceHours, fuelPercent, vehicleNo
    public static String snapshotGroundVehicleBelt(long serviceHours, long fuelPercent, String vehicleNo) {
        String farePart = "GRO,";
        farePart = farePart + ("serviceHours=" + (String.valueOf(serviceHours) + ","));
        farePart = farePart + ("fuelPercent=" + (String.valueOf(fuelPercent) + ","));
        farePart = farePart + ("vehicleNo=" + (vehicleNo + ","));
        return farePart;
    }
}
