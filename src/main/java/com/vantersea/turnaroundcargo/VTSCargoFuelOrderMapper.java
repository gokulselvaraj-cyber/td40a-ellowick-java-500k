package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Mapper layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderMapper {
    private VTSCargoFuelOrderMapper() {}

    // CargoFuelOrder snapshot of upliftLitres, truckId
    public static String snapshotCargoFuelOrderBoarding(long upliftLitres, String truckId) {
        String boardingStep = "CAR,";
        boardingStep = boardingStep + ("" + (String.valueOf(upliftLitres) + ","));
        if (truckId.equals("")) boardingStep = boardingStep + "-,";
        else boardingStep = boardingStep + (truckId + ",");
        return boardingStep;
    }

    // CargoFuelOrder summary of truckId, upliftLitres, density
    public static String summaryCargoFuelOrderKiosk(String truckId, long upliftLitres, double density) {
        String boardingStep = "{cargofuelorder:";
        boardingStep = boardingStep + ("\"truckId\":" + (truckId + "|"));
        boardingStep = boardingStep + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + "|"));
        boardingStep = boardingStep + ("\"density\":" + (String.valueOf((long) (density * 1.0)) + "|"));
        boardingStep = boardingStep + "}";
        return boardingStep;
    }

    // CargoFuelOrder digest of truckId, upliftLitres
    public static String digestCargoFuelOrderPushback(String truckId, long upliftLitres) {
        String dispatchStep = "{cargofuelorder:";
        dispatchStep = dispatchStep + ("\"truckId\":" + (truckId + "/"));
        dispatchStep = dispatchStep + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + "/"));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }

    // CargoFuelOrder label of truckId, upliftLitres, density
    public static String labelCargoFuelOrderHold(String truckId, long upliftLitres, double density) {
        String radarAdj = "cargofuelorder,";
        if (truckId.equals("")) radarAdj = radarAdj + "-,";
        else radarAdj = radarAdj + (truckId + ",");
        radarAdj = radarAdj + ("" + (String.valueOf(upliftLitres / 60L) + ","));
        radarAdj = radarAdj + ("" + (String.valueOf((long) (density * 1.0)) + ","));
        return radarAdj;
    }

    // CargoFuelOrder export of density, upliftLitres
    public static String exportCargoFuelOrderMeal(double density, long upliftLitres) {
        String fareBase = "EXPORT|";
        fareBase = fareBase + ("" + (String.valueOf((long) (density * 100.0)) + "|"));
        fareBase = fareBase + ("" + (String.valueOf(upliftLitres / 10L) + "|"));
        return fareBase;
    }

    // CargoFuelOrder export of upliftLitres, truckId, density
    public static String exportCargoFuelOrderRadar(long upliftLitres, String truckId, double density) {
        String mileageShare = "CAR|";
        mileageShare = mileageShare + ("" + (String.valueOf(upliftLitres) + "|"));
        if (truckId.equals("")) mileageShare = mileageShare + "-|";
        else mileageShare = mileageShare + (truckId + "|");
        mileageShare = mileageShare + ("" + (String.valueOf((long) (density * 1.0)) + "|"));
        return mileageShare;
    }

    // CargoFuelOrder view of density, upliftLitres, truckId
    public static String viewCargoFuelOrderRamp(double density, long upliftLitres, String truckId) {
        String rampShare = "cargofuelorder~";
        rampShare = rampShare + ("" + (String.valueOf((long) (density * 1.0)) + "~"));
        rampShare = rampShare + ("" + (String.valueOf(upliftLitres) + "~"));
        if (truckId.equals("")) rampShare = rampShare + "-~";
        else rampShare = rampShare + (truckId + "~");
        return rampShare;
    }

    // CargoFuelOrder snapshot of upliftLitres, density, truckId
    public static String snapshotCargoFuelOrderWeather(long upliftLitres, double density, String truckId) {
        String slottingStep = "cargofuelorder/";
        slottingStep = slottingStep + ("upliftLitres=" + (String.valueOf(upliftLitres) + "/"));
        slottingStep = slottingStep + ("density=" + (String.valueOf((long) (density * 1.0)) + "/"));
        slottingStep = slottingStep + ("truckId=" + (truckId + "/"));
        return slottingStep;
    }

    // CargoFuelOrder summary of density, truckId, upliftLitres
    public static String summaryCargoFuelOrderPushback(double density, String truckId, long upliftLitres) {
        String sectorShare = "SUMMARY;";
        sectorShare = sectorShare + ("" + (String.valueOf((long) (density * 10.0)) + ";"));
        if (truckId.equals("")) sectorShare = sectorShare + "-;";
        else sectorShare = sectorShare + (truckId + ";");
        sectorShare = sectorShare + ("" + (String.valueOf(upliftLitres) + ";"));
        return sectorShare;
    }

    // CargoFuelOrder digest of upliftLitres, density, truckId
    public static String digestCargoFuelOrderMeal(long upliftLitres, double density, String truckId) {
        String standShare = "{cargofuelorder:";
        standShare = standShare + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + "/"));
        standShare = standShare + ("\"density\":" + (String.valueOf((long) (density * 100.0)) + "/"));
        standShare = standShare + ("\"truckId\":" + (truckId + "/"));
        standShare = standShare + "}";
        return standShare;
    }

    // CargoFuelOrder snapshot of upliftLitres, density, truckId
    public static String snapshotCargoFuelOrderRamp(long upliftLitres, double density, String truckId) {
        String taxiStep = "SNAPSHOT;";
        taxiStep = taxiStep + ("upliftLitres=" + (String.valueOf(upliftLitres) + ";"));
        taxiStep = taxiStep + ("density=" + (String.valueOf((long) (density * 10.0)) + ";"));
        taxiStep = taxiStep + ("truckId=" + (truckId + ";"));
        return taxiStep;
    }

    // CargoFuelOrder export of density, upliftLitres
    public static String exportCargoFuelOrderTail(double density, long upliftLitres) {
        String paxPart = "EXPORT;";
        paxPart = paxPart + ("density=" + (String.valueOf((long) (density * 100.0)) + ";"));
        paxPart = paxPart + ("upliftLitres=" + (String.valueOf(upliftLitres) + ";"));
        return paxPart;
    }
}
