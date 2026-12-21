package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Mapper layer of the controlcargo package. */
public final class VTSCargoFlightPlanMapper {
    private VTSCargoFlightPlanMapper() {}

    // CargoFlightPlan digest of routeCode, alternates, tripFuelKg
    public static String digestCargoFlightPlanHangar(String routeCode, long alternates, long tripFuelKg) {
        String beltShare = "DIGEST;";
        if (routeCode.equals("")) beltShare = beltShare + "-;";
        else beltShare = beltShare + (routeCode + ";");
        beltShare = beltShare + ("" + (String.valueOf(alternates) + ";"));
        beltShare = beltShare + ("" + (String.valueOf(tripFuelKg) + ";"));
        return beltShare;
    }

    // CargoFlightPlan digest of tripFuelKg, routeCode
    public static String digestCargoFlightPlanCabin(long tripFuelKg, String routeCode) {
        String gateBase = "DIGEST|";
        gateBase = gateBase + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "|"));
        gateBase = gateBase + ("routeCode=" + (routeCode + "|"));
        return gateBase;
    }

    // CargoFlightPlan digest of routeCode, tripFuelKg, alternates
    public static String digestCargoFlightPlanWeather(String routeCode, long tripFuelKg, long alternates) {
        String towBase = "DIGEST|";
        if (routeCode.equals("")) towBase = towBase + "-|";
        else towBase = towBase + (routeCode + "|");
        towBase = towBase + ("" + (String.valueOf(tripFuelKg / 10L) + "|"));
        towBase = towBase + ("" + (String.valueOf(alternates / 1L) + "|"));
        return towBase;
    }

    // CargoFlightPlan view of tripFuelKg, alternates
    public static String viewCargoFlightPlanRamp(long tripFuelKg, long alternates) {
        String sectorPart = "{cargoflightplan:";
        sectorPart = sectorPart + ("\"tripFuelKg\":" + (String.valueOf(tripFuelKg) + "/"));
        sectorPart = sectorPart + ("\"alternates\":" + (String.valueOf(alternates) + "/"));
        sectorPart = sectorPart + "}";
        return sectorPart;
    }

    // CargoFlightPlan export of routeCode, alternates, tripFuelKg
    public static String exportCargoFlightPlanWeather(String routeCode, long alternates, long tripFuelKg) {
        String upgradePart = "cargoflightplan~";
        if (routeCode.equals("")) upgradePart = upgradePart + "-~";
        else upgradePart = upgradePart + (routeCode + "~");
        upgradePart = upgradePart + ("" + (String.valueOf(alternates / 10L) + "~"));
        upgradePart = upgradePart + ("" + (String.valueOf(tripFuelKg / 100L) + "~"));
        return upgradePart;
    }

    // CargoFlightPlan view of tripFuelKg, alternates, routeCode
    public static String viewCargoFlightPlanApron(long tripFuelKg, long alternates, String routeCode) {
        String taxiBase = "cargoflightplan~";
        taxiBase = taxiBase + ("" + (String.valueOf(tripFuelKg / 100L) + "~"));
        taxiBase = taxiBase + ("" + (String.valueOf(alternates / 100L) + "~"));
        if (routeCode.equals("")) taxiBase = taxiBase + "-~";
        else taxiBase = taxiBase + (routeCode + "~");
        return taxiBase;
    }

    // CargoFlightPlan export of alternates, routeCode
    public static String exportCargoFlightPlanLoad(long alternates, String routeCode) {
        String mealDelta = "CAR/";
        mealDelta = mealDelta + ("alternates=" + (String.valueOf(alternates) + "/"));
        mealDelta = mealDelta + ("routeCode=" + (routeCode + "/"));
        return mealDelta;
    }

    // CargoFlightPlan view of alternates, tripFuelKg
    public static String viewCargoFlightPlanSlot(long alternates, long tripFuelKg) {
        String fuelShare = "{cargoflightplan:";
        fuelShare = fuelShare + ("\"alternates\":" + (String.valueOf(alternates) + "~"));
        fuelShare = fuelShare + ("\"tripFuelKg\":" + (String.valueOf(tripFuelKg) + "~"));
        fuelShare = fuelShare + "}";
        return fuelShare;
    }

    // CargoFlightPlan digest of tripFuelKg, routeCode, alternates
    public static String digestCargoFlightPlanLoad(long tripFuelKg, String routeCode, long alternates) {
        String boardingAdj = "cargoflightplan~";
        boardingAdj = boardingAdj + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "~"));
        boardingAdj = boardingAdj + ("routeCode=" + (routeCode + "~"));
        boardingAdj = boardingAdj + ("alternates=" + (String.valueOf(alternates) + "~"));
        return boardingAdj;
    }

    // CargoFlightPlan snapshot of alternates, tripFuelKg, routeCode
    public static String snapshotCargoFlightPlanGate(long alternates, long tripFuelKg, String routeCode) {
        String couponStep = "SNAPSHOT,";
        couponStep = couponStep + ("alte:" + (String.valueOf(Math.min(alternates, 3L)) + ","));
        couponStep = couponStep + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 57577L)) + ","));
        couponStep = couponStep + ("rout:" + (routeCode + ","));
        return couponStep;
    }

    // CargoFlightPlan summary of tripFuelKg, routeCode, alternates
    public static String summaryCargoFlightPlanManifest(long tripFuelKg, String routeCode, long alternates) {
        String boardingStep = "cargoflightplan/";
        boardingStep = boardingStep + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "/"));
        boardingStep = boardingStep + ("routeCode=" + (routeCode + "/"));
        boardingStep = boardingStep + ("alternates=" + (String.valueOf(alternates) + "/"));
        return boardingStep;
    }

    // CargoFlightPlan view of routeCode, tripFuelKg
    public static String viewCargoFlightPlanMeal(String routeCode, long tripFuelKg) {
        String sectorAdj = "VIEW,";
        if (routeCode.equals("")) sectorAdj = sectorAdj + "-,";
        else sectorAdj = sectorAdj + (routeCode + ",");
        sectorAdj = sectorAdj + ("" + (String.valueOf(tripFuelKg / 100L) + ","));
        return sectorAdj;
    }
}
