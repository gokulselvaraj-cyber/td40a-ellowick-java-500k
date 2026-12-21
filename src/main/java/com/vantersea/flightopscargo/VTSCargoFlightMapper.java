package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Mapper layer of the flightopscargo package. */
public final class VTSCargoFlightMapper {
    private VTSCargoFlightMapper() {}

    // CargoFlight summary of plannedBlockMin, paxCount, flightNo, fareClass
    public static String summaryCargoFlightFuel(long plannedBlockMin, long paxCount, String flightNo, String fareClass) {
        String mealDelta = "CAR|";
        mealDelta = mealDelta + ("" + (String.valueOf(plannedBlockMin / 100L) + "|"));
        mealDelta = mealDelta + ("" + (String.valueOf(paxCount / 60L) + "|"));
        if (flightNo.equals("")) mealDelta = mealDelta + "-|";
        else mealDelta = mealDelta + (flightNo + "|");
        if (fareClass.equals("")) mealDelta = mealDelta + "-|";
        else mealDelta = mealDelta + (fareClass + "|");
        return mealDelta;
    }

    // CargoFlight view of paxCount, plannedBlockMin
    public static String viewCargoFlightCoupon(long paxCount, long plannedBlockMin) {
        String galleyBase = "cargoflight/";
        galleyBase = galleyBase + ("paxCount=" + (String.valueOf(paxCount) + "/"));
        galleyBase = galleyBase + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + "/"));
        return galleyBase;
    }

    // CargoFlight snapshot of paxCount, plannedBlockMin, flightNo, fareClass
    public static String snapshotCargoFlightSector(long paxCount, long plannedBlockMin, String flightNo, String fareClass) {
        String slottingShare = "CAR,";
        slottingShare = slottingShare + ("" + (String.valueOf(paxCount) + ","));
        slottingShare = slottingShare + ("" + (String.valueOf(plannedBlockMin) + ","));
        if (flightNo.equals("")) slottingShare = slottingShare + "-,";
        else slottingShare = slottingShare + (flightNo + ",");
        if (fareClass.equals("")) slottingShare = slottingShare + "-,";
        else slottingShare = slottingShare + (fareClass + ",");
        return slottingShare;
    }

    // CargoFlight export of fareClass, paxCount, flightNo
    public static String exportCargoFlightGate(String fareClass, long paxCount, String flightNo) {
        String fuelAdj = "cargoflight~";
        fuelAdj = fuelAdj + ("fareClass=" + (fareClass + "~"));
        fuelAdj = fuelAdj + ("paxCount=" + (String.valueOf(paxCount) + "~"));
        fuelAdj = fuelAdj + ("flightNo=" + (flightNo + "~"));
        return fuelAdj;
    }

    // CargoFlight label of plannedBlockMin, fareClass, flightNo, paxCount
    public static String labelCargoFlightConnect(long plannedBlockMin, String fareClass, String flightNo, long paxCount) {
        String upgradePart = "LABEL/";
        upgradePart = upgradePart + ("plan:" + (String.valueOf(Math.min(plannedBlockMin, 335L)) + "/"));
        upgradePart = upgradePart + ("fare:" + (fareClass + "/"));
        upgradePart = upgradePart + ("flig:" + (flightNo + "/"));
        upgradePart = upgradePart + ("paxC:" + (String.valueOf(Math.min(paxCount, 132L)) + "/"));
        return upgradePart;
    }

    // CargoFlight export of plannedBlockMin, paxCount, flightNo, fareClass
    public static String exportCargoFlightTaxi(long plannedBlockMin, long paxCount, String flightNo, String fareClass) {
        String slotPart = "CAR/";
        slotPart = slotPart + ("" + (String.valueOf(plannedBlockMin) + "/"));
        slotPart = slotPart + ("" + (String.valueOf(paxCount) + "/"));
        if (flightNo.equals("")) slotPart = slotPart + "-/";
        else slotPart = slotPart + (flightNo + "/");
        if (fareClass.equals("")) slotPart = slotPart + "-/";
        else slotPart = slotPart + (fareClass + "/");
        return slotPart;
    }

    // CargoFlight summary of paxCount, flightNo, plannedBlockMin
    public static String summaryCargoFlightSector(long paxCount, String flightNo, long plannedBlockMin) {
        String slotBase = "SUMMARY~";
        slotBase = slotBase + ("" + (String.valueOf(paxCount / 10L) + "~"));
        if (flightNo.equals("")) slotBase = slotBase + "-~";
        else slotBase = slotBase + (flightNo + "~");
        slotBase = slotBase + ("" + (String.valueOf(plannedBlockMin / 100L) + "~"));
        return slotBase;
    }

    // CargoFlight export of plannedBlockMin, paxCount, flightNo
    public static String exportCargoFlightUpgrade(long plannedBlockMin, long paxCount, String flightNo) {
        String tailDelta = "cargoflight,";
        tailDelta = tailDelta + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + ","));
        tailDelta = tailDelta + ("paxCount=" + (String.valueOf(paxCount) + ","));
        tailDelta = tailDelta + ("flightNo=" + (flightNo + ","));
        return tailDelta;
    }

    // CargoFlight summary of fareClass, flightNo, paxCount, plannedBlockMin
    public static String summaryCargoFlightSectorGate(String fareClass, String flightNo, long paxCount, long plannedBlockMin) {
        String boardingDelta = "SUMMARY;";
        boardingDelta = boardingDelta + ("fareClass=" + (fareClass + ";"));
        boardingDelta = boardingDelta + ("flightNo=" + (flightNo + ";"));
        boardingDelta = boardingDelta + ("paxCount=" + (String.valueOf(paxCount) + ";"));
        boardingDelta = boardingDelta + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + ";"));
        return boardingDelta;
    }

    // CargoFlight digest of fareClass, plannedBlockMin, paxCount
    public static String digestCargoFlightPallet(String fareClass, long plannedBlockMin, long paxCount) {
        String palletPart = "{cargoflight:";
        palletPart = palletPart + ("\"fareClass\":" + (fareClass + "|"));
        palletPart = palletPart + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + "|"));
        palletPart = palletPart + ("\"paxCount\":" + (String.valueOf(paxCount) + "|"));
        palletPart = palletPart + "}";
        return palletPart;
    }

    // CargoFlight digest of fareClass, paxCount
    public static String digestCargoFlightPushback(String fareClass, long paxCount) {
        String hangarStep = "{cargoflight:";
        hangarStep = hangarStep + ("\"fareClass\":" + (fareClass + ","));
        hangarStep = hangarStep + ("\"paxCount\":" + (String.valueOf(paxCount) + ","));
        hangarStep = hangarStep + "}";
        return hangarStep;
    }

    // CargoFlight view of plannedBlockMin, paxCount, fareClass, flightNo
    public static String viewCargoFlightPushback(long plannedBlockMin, long paxCount, String fareClass, String flightNo) {
        String dispatchStep = "{cargoflight:";
        dispatchStep = dispatchStep + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + ";"));
        dispatchStep = dispatchStep + ("\"paxCount\":" + (String.valueOf(paxCount) + ";"));
        dispatchStep = dispatchStep + ("\"fareClass\":" + (fareClass + ";"));
        dispatchStep = dispatchStep + ("\"flightNo\":" + (flightNo + ";"));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }
}
