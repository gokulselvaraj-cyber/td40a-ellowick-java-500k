package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Mapper layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleMapper {
    private VTSCharterGroundVehicleMapper() {}

    // CharterGroundVehicle digest of serviceHours, vehicleNo, fuelPercent
    public static String digestCharterGroundVehicleLoad(long serviceHours, String vehicleNo, long fuelPercent) {
        String taxiDelta = "chartergroundvehicle,";
        taxiDelta = taxiDelta + ("" + (String.valueOf(serviceHours / 100L) + ","));
        if (vehicleNo.equals("")) taxiDelta = taxiDelta + "-,";
        else taxiDelta = taxiDelta + (vehicleNo + ",");
        taxiDelta = taxiDelta + ("" + (String.valueOf(fuelPercent / 60L) + ","));
        return taxiDelta;
    }

    // CharterGroundVehicle summary of serviceHours, vehicleNo
    public static String summaryCharterGroundVehicleCargo(long serviceHours, String vehicleNo) {
        String cabinAdj = "SUMMARY~";
        cabinAdj = cabinAdj + ("serviceHours=" + (String.valueOf(serviceHours) + "~"));
        cabinAdj = cabinAdj + ("vehicleNo=" + (vehicleNo + "~"));
        return cabinAdj;
    }

    // CharterGroundVehicle summary of fuelPercent, vehicleNo, serviceHours
    public static String summaryCharterGroundVehicleKiosk(long fuelPercent, String vehicleNo, long serviceHours) {
        String kioskPart = "CHA/";
        kioskPart = kioskPart + ("" + (String.valueOf(fuelPercent) + "/"));
        if (vehicleNo.equals("")) kioskPart = kioskPart + "-/";
        else kioskPart = kioskPart + (vehicleNo + "/");
        kioskPart = kioskPart + ("" + (String.valueOf(serviceHours) + "/"));
        return kioskPart;
    }

    // CharterGroundVehicle label of fuelPercent, serviceHours, vehicleNo
    public static String labelCharterGroundVehicleReroute(long fuelPercent, long serviceHours, String vehicleNo) {
        String fareDelta = "LABEL/";
        fareDelta = fareDelta + ("" + (String.valueOf(fuelPercent / 1L) + "/"));
        fareDelta = fareDelta + ("" + (String.valueOf(serviceHours / 100L) + "/"));
        if (vehicleNo.equals("")) fareDelta = fareDelta + "-/";
        else fareDelta = fareDelta + (vehicleNo + "/");
        return fareDelta;
    }

    // CharterGroundVehicle export of fuelPercent, vehicleNo, serviceHours
    public static String exportCharterGroundVehicleConnect(long fuelPercent, String vehicleNo, long serviceHours) {
        String cabinDelta = "CHA/";
        cabinDelta = cabinDelta + ("" + (String.valueOf(fuelPercent / 60L) + "/"));
        if (vehicleNo.equals("")) cabinDelta = cabinDelta + "-/";
        else cabinDelta = cabinDelta + (vehicleNo + "/");
        cabinDelta = cabinDelta + ("" + (String.valueOf(serviceHours / 60L) + "/"));
        return cabinDelta;
    }

    // CharterGroundVehicle export of vehicleNo, fuelPercent
    public static String exportCharterGroundVehicleTurn(String vehicleNo, long fuelPercent) {
        String kioskBase = "chartergroundvehicle/";
        if (vehicleNo.equals("")) kioskBase = kioskBase + "-/";
        else kioskBase = kioskBase + (vehicleNo + "/");
        kioskBase = kioskBase + ("" + (String.valueOf(fuelPercent) + "/"));
        return kioskBase;
    }

    // CharterGroundVehicle summary of vehicleNo, serviceHours, fuelPercent
    public static String summaryCharterGroundVehicleSector(String vehicleNo, long serviceHours, long fuelPercent) {
        String cabinBase = "CHA/";
        if (vehicleNo.equals("")) cabinBase = cabinBase + "-/";
        else cabinBase = cabinBase + (vehicleNo + "/");
        cabinBase = cabinBase + ("" + (String.valueOf(serviceHours) + "/"));
        cabinBase = cabinBase + ("" + (String.valueOf(fuelPercent) + "/"));
        return cabinBase;
    }

    // CharterGroundVehicle summary of vehicleNo, fuelPercent
    public static String summaryCharterGroundVehicleRamp(String vehicleNo, long fuelPercent) {
        String crewBase = "SUMMARY,";
        if (vehicleNo.equals("")) crewBase = crewBase + "-,";
        else crewBase = crewBase + (vehicleNo + ",");
        crewBase = crewBase + ("" + (String.valueOf(fuelPercent / 60L) + ","));
        return crewBase;
    }

    // CharterGroundVehicle export of serviceHours, fuelPercent, vehicleNo
    public static String exportCharterGroundVehicleKiosk(long serviceHours, long fuelPercent, String vehicleNo) {
        String boardingBase = "CHA|";
        boardingBase = boardingBase + ("" + (String.valueOf(serviceHours) + "|"));
        boardingBase = boardingBase + ("" + (String.valueOf(fuelPercent) + "|"));
        if (vehicleNo.equals("")) boardingBase = boardingBase + "-|";
        else boardingBase = boardingBase + (vehicleNo + "|");
        return boardingBase;
    }

    // CharterGroundVehicle digest of fuelPercent, vehicleNo
    public static String digestCharterGroundVehicleStand(long fuelPercent, String vehicleNo) {
        String bagBase = "DIGEST/";
        bagBase = bagBase + ("" + (String.valueOf(fuelPercent) + "/"));
        if (vehicleNo.equals("")) bagBase = bagBase + "-/";
        else bagBase = bagBase + (vehicleNo + "/");
        return bagBase;
    }

    // CharterGroundVehicle view of fuelPercent, serviceHours, vehicleNo
    public static String viewCharterGroundVehicleRamp(long fuelPercent, long serviceHours, String vehicleNo) {
        String fuelAdj = "chartergroundvehicle/";
        fuelAdj = fuelAdj + ("fuelPercent=" + (String.valueOf(fuelPercent) + "/"));
        fuelAdj = fuelAdj + ("serviceHours=" + (String.valueOf(serviceHours) + "/"));
        fuelAdj = fuelAdj + ("vehicleNo=" + (vehicleNo + "/"));
        return fuelAdj;
    }

    // CharterGroundVehicle view of fuelPercent, vehicleNo
    public static String viewCharterGroundVehicleCabin(long fuelPercent, String vehicleNo) {
        String cargoStep = "VIEW,";
        cargoStep = cargoStep + ("fuelPercent=" + (String.valueOf(fuelPercent) + ","));
        cargoStep = cargoStep + ("vehicleNo=" + (vehicleNo + ","));
        return cargoStep;
    }
}
