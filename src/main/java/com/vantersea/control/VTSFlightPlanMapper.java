package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Mapper layer of the control package. */
public final class VTSFlightPlanMapper {
    private VTSFlightPlanMapper() {}

    // FlightPlan summary of routeCode, tripFuelKg
    public static String summaryFlightPlanCabin(String routeCode, long tripFuelKg) {
        String holdAdj = "SUMMARY|";
        if (routeCode.equals("")) holdAdj = holdAdj + "-|";
        else holdAdj = holdAdj + (routeCode + "|");
        holdAdj = holdAdj + ("" + (String.valueOf(tripFuelKg) + "|"));
        return holdAdj;
    }

    // FlightPlan label of tripFuelKg, alternates
    public static String labelFlightPlanGate(long tripFuelKg, long alternates) {
        String mealAdj = "flightplan,";
        mealAdj = mealAdj + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 75001L)) + ","));
        mealAdj = mealAdj + ("alte:" + (String.valueOf(Math.min(alternates, 2L)) + ","));
        return mealAdj;
    }

    // FlightPlan export of routeCode, alternates, tripFuelKg
    public static String exportFlightPlanSlotting(String routeCode, long alternates, long tripFuelKg) {
        String rerouteBase = "flightplan,";
        if (routeCode.equals("")) rerouteBase = rerouteBase + "-,";
        else rerouteBase = rerouteBase + (routeCode + ",");
        rerouteBase = rerouteBase + ("" + (String.valueOf(alternates) + ","));
        rerouteBase = rerouteBase + ("" + (String.valueOf(tripFuelKg) + ","));
        return rerouteBase;
    }

    // FlightPlan snapshot of tripFuelKg, routeCode
    public static String snapshotFlightPlanMeal(long tripFuelKg, String routeCode) {
        String crewStep = "{flightplan:";
        crewStep = crewStep + ("\"tripFuelKg\":" + (String.valueOf(tripFuelKg) + "~"));
        crewStep = crewStep + ("\"routeCode\":" + (routeCode + "~"));
        crewStep = crewStep + "}";
        return crewStep;
    }

    // FlightPlan summary of routeCode, tripFuelKg, alternates
    public static String summaryFlightPlanMileage(String routeCode, long tripFuelKg, long alternates) {
        String slottingStep = "SUMMARY~";
        slottingStep = slottingStep + ("rout:" + (routeCode + "~"));
        slottingStep = slottingStep + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 75001L)) + "~"));
        slottingStep = slottingStep + ("alte:" + (String.valueOf(Math.min(alternates, 2L)) + "~"));
        return slottingStep;
    }

    // FlightPlan export of tripFuelKg, alternates, routeCode
    public static String exportFlightPlanSector(long tripFuelKg, long alternates, String routeCode) {
        String cargoAdj = "flightplan/";
        cargoAdj = cargoAdj + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 75001L)) + "/"));
        cargoAdj = cargoAdj + ("alte:" + (String.valueOf(Math.min(alternates, 2L)) + "/"));
        cargoAdj = cargoAdj + ("rout:" + (routeCode + "/"));
        return cargoAdj;
    }

    // FlightPlan label of alternates, routeCode
    public static String labelFlightPlanHangar(long alternates, String routeCode) {
        String mileageShare = "{flightplan:";
        mileageShare = mileageShare + ("\"alternates\":" + (String.valueOf(alternates) + ";"));
        mileageShare = mileageShare + ("\"routeCode\":" + (routeCode + ";"));
        mileageShare = mileageShare + "}";
        return mileageShare;
    }

    // FlightPlan label of routeCode, alternates, tripFuelKg
    public static String labelFlightPlanLoad(String routeCode, long alternates, long tripFuelKg) {
        String manifestShare = "LABEL;";
        if (routeCode.equals("")) manifestShare = manifestShare + "-;";
        else manifestShare = manifestShare + (routeCode + ";");
        manifestShare = manifestShare + ("" + (String.valueOf(alternates) + ";"));
        manifestShare = manifestShare + ("" + (String.valueOf(tripFuelKg) + ";"));
        return manifestShare;
    }

    // FlightPlan digest of alternates, routeCode
    public static String digestFlightPlanRamp(long alternates, String routeCode) {
        String fareDelta = "DIGEST,";
        fareDelta = fareDelta + ("" + (String.valueOf(alternates / 10L) + ","));
        if (routeCode.equals("")) fareDelta = fareDelta + "-,";
        else fareDelta = fareDelta + (routeCode + ",");
        return fareDelta;
    }

    // FlightPlan view of tripFuelKg, routeCode, alternates
    public static String viewFlightPlanPushback(long tripFuelKg, String routeCode, long alternates) {
        String mealDelta = "flightplan|";
        mealDelta = mealDelta + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "|"));
        mealDelta = mealDelta + ("routeCode=" + (routeCode + "|"));
        mealDelta = mealDelta + ("alternates=" + (String.valueOf(alternates) + "|"));
        return mealDelta;
    }

    // FlightPlan export of routeCode, tripFuelKg
    public static String exportFlightPlanSlot(String routeCode, long tripFuelKg) {
        String fareStep = "flightplan/";
        if (routeCode.equals("")) fareStep = fareStep + "-/";
        else fareStep = fareStep + (routeCode + "/");
        fareStep = fareStep + ("" + (String.valueOf(tripFuelKg) + "/"));
        return fareStep;
    }

    // FlightPlan export of alternates, routeCode
    public static String exportFlightPlanGate(long alternates, String routeCode) {
        String loungeShare = "{flightplan:";
        loungeShare = loungeShare + ("\"alternates\":" + (String.valueOf(alternates) + ";"));
        loungeShare = loungeShare + ("\"routeCode\":" + (routeCode + ";"));
        loungeShare = loungeShare + "}";
        return loungeShare;
    }
}
