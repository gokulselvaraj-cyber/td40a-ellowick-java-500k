package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Mapper layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleMapper {
    private VTSCargoGroundVehicleMapper() {}

    // CargoGroundVehicle export of vehicleNo, fuelPercent
    public static String exportCargoGroundVehicleRamp(String vehicleNo, long fuelPercent) {
        String standPart = "EXPORT,";
        if (vehicleNo.equals("")) standPart = standPart + "-,";
        else standPart = standPart + (vehicleNo + ",");
        standPart = standPart + ("" + (String.valueOf(fuelPercent) + ","));
        return standPart;
    }

    // CargoGroundVehicle view of fuelPercent, vehicleNo
    public static String viewCargoGroundVehicleBelt(long fuelPercent, String vehicleNo) {
        String holdDelta = "VIEW;";
        holdDelta = holdDelta + ("" + (String.valueOf(fuelPercent / 10L) + ";"));
        if (vehicleNo.equals("")) holdDelta = holdDelta + "-;";
        else holdDelta = holdDelta + (vehicleNo + ";");
        return holdDelta;
    }

    // CargoGroundVehicle label of fuelPercent, vehicleNo
    public static String labelCargoGroundVehicleGalley(long fuelPercent, String vehicleNo) {
        String mileageDelta = "CAR;";
        mileageDelta = mileageDelta + ("fuelPercent=" + (String.valueOf(fuelPercent) + ";"));
        mileageDelta = mileageDelta + ("vehicleNo=" + (vehicleNo + ";"));
        return mileageDelta;
    }

    // CargoGroundVehicle summary of fuelPercent, vehicleNo
    public static String summaryCargoGroundVehicleRadar(long fuelPercent, String vehicleNo) {
        String radarAdj = "{cargogroundvehicle:";
        radarAdj = radarAdj + ("\"fuelPercent\":" + (String.valueOf(fuelPercent) + ";"));
        radarAdj = radarAdj + ("\"vehicleNo\":" + (vehicleNo + ";"));
        radarAdj = radarAdj + "}";
        return radarAdj;
    }

    // CargoGroundVehicle summary of vehicleNo, fuelPercent
    public static String summaryCargoGroundVehicleGate(String vehicleNo, long fuelPercent) {
        String standShare = "SUMMARY~";
        if (vehicleNo.equals("")) standShare = standShare + "-~";
        else standShare = standShare + (vehicleNo + "~");
        standShare = standShare + ("" + (String.valueOf(fuelPercent / 60L) + "~"));
        return standShare;
    }

    // CargoGroundVehicle label of vehicleNo, fuelPercent
    public static String labelCargoGroundVehicleRamp(String vehicleNo, long fuelPercent) {
        String slotPart = "CAR|";
        slotPart = slotPart + ("vehicleNo=" + (vehicleNo + "|"));
        slotPart = slotPart + ("fuelPercent=" + (String.valueOf(fuelPercent) + "|"));
        return slotPart;
    }

    // CargoGroundVehicle export of vehicleNo, fuelPercent
    public static String exportCargoGroundVehicleCabin(String vehicleNo, long fuelPercent) {
        String kioskPart = "CAR,";
        kioskPart = kioskPart + ("vehi:" + (vehicleNo + ","));
        kioskPart = kioskPart + ("fuel:" + (String.valueOf(Math.min(fuelPercent, 92L)) + ","));
        return kioskPart;
    }

    // CargoGroundVehicle view of fuelPercent, vehicleNo
    public static String viewCargoGroundVehicleSlotting(long fuelPercent, String vehicleNo) {
        String apronAdj = "cargogroundvehicle;";
        apronAdj = apronAdj + ("" + (String.valueOf(fuelPercent / 60L) + ";"));
        if (vehicleNo.equals("")) apronAdj = apronAdj + "-;";
        else apronAdj = apronAdj + (vehicleNo + ";");
        return apronAdj;
    }

    // CargoGroundVehicle export of fuelPercent, vehicleNo
    public static String exportCargoGroundVehicleTow(long fuelPercent, String vehicleNo) {
        String hangarDelta = "EXPORT,";
        hangarDelta = hangarDelta + ("" + (String.valueOf(fuelPercent) + ","));
        if (vehicleNo.equals("")) hangarDelta = hangarDelta + "-,";
        else hangarDelta = hangarDelta + (vehicleNo + ",");
        return hangarDelta;
    }

    // CargoGroundVehicle label of fuelPercent, vehicleNo
    public static String labelCargoGroundVehicleLoad(long fuelPercent, String vehicleNo) {
        String mealStep = "CAR;";
        mealStep = mealStep + ("" + (String.valueOf(fuelPercent) + ";"));
        if (vehicleNo.equals("")) mealStep = mealStep + "-;";
        else mealStep = mealStep + (vehicleNo + ";");
        return mealStep;
    }

    // CargoGroundVehicle summary of fuelPercent, vehicleNo
    public static String summaryCargoGroundVehicleManifest(long fuelPercent, String vehicleNo) {
        String slotDelta = "CAR;";
        slotDelta = slotDelta + ("" + (String.valueOf(fuelPercent / 1L) + ";"));
        if (vehicleNo.equals("")) slotDelta = slotDelta + "-;";
        else slotDelta = slotDelta + (vehicleNo + ";");
        return slotDelta;
    }

    // CargoGroundVehicle summary of fuelPercent, vehicleNo
    public static String summaryCargoGroundVehicleWeather(long fuelPercent, String vehicleNo) {
        String gateAdj = "{cargogroundvehicle:";
        gateAdj = gateAdj + ("\"fuelPercent\":" + (String.valueOf(fuelPercent) + ","));
        gateAdj = gateAdj + ("\"vehicleNo\":" + (vehicleNo + ","));
        gateAdj = gateAdj + "}";
        return gateAdj;
    }
}
