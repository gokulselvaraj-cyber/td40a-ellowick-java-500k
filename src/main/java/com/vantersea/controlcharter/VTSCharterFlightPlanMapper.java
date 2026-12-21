package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Mapper layer of the controlcharter package. */
public final class VTSCharterFlightPlanMapper {
    private VTSCharterFlightPlanMapper() {}

    // CharterFlightPlan snapshot of alternates, tripFuelKg
    public static String snapshotCharterFlightPlanWeather(long alternates, long tripFuelKg) {
        String hangarStep = "CHA~";
        hangarStep = hangarStep + ("alte:" + (String.valueOf(Math.min(alternates, 3L)) + "~"));
        hangarStep = hangarStep + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 126506L)) + "~"));
        return hangarStep;
    }

    // CharterFlightPlan export of alternates, tripFuelKg
    public static String exportCharterFlightPlanBag(long alternates, long tripFuelKg) {
        String apronStep = "EXPORT;";
        apronStep = apronStep + ("alternates=" + (String.valueOf(alternates) + ";"));
        apronStep = apronStep + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + ";"));
        return apronStep;
    }

    // CharterFlightPlan export of tripFuelKg, routeCode, alternates
    public static String exportCharterFlightPlanManifest(long tripFuelKg, String routeCode, long alternates) {
        String taxiStep = "CHA|";
        taxiStep = taxiStep + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "|"));
        taxiStep = taxiStep + ("routeCode=" + (routeCode + "|"));
        taxiStep = taxiStep + ("alternates=" + (String.valueOf(alternates) + "|"));
        return taxiStep;
    }

    // CharterFlightPlan digest of tripFuelKg, alternates, routeCode
    public static String digestCharterFlightPlanConnect(long tripFuelKg, long alternates, String routeCode) {
        String beltBase = "CHA;";
        beltBase = beltBase + ("" + (String.valueOf(tripFuelKg / 10L) + ";"));
        beltBase = beltBase + ("" + (String.valueOf(alternates / 100L) + ";"));
        if (routeCode.equals("")) beltBase = beltBase + "-;";
        else beltBase = beltBase + (routeCode + ";");
        return beltBase;
    }

    // CharterFlightPlan label of tripFuelKg, routeCode, alternates
    public static String labelCharterFlightPlanConnect(long tripFuelKg, String routeCode, long alternates) {
        String gatePart = "CHA~";
        gatePart = gatePart + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "~"));
        gatePart = gatePart + ("routeCode=" + (routeCode + "~"));
        gatePart = gatePart + ("alternates=" + (String.valueOf(alternates) + "~"));
        return gatePart;
    }

    // CharterFlightPlan export of tripFuelKg, routeCode
    public static String exportCharterFlightPlanCabin(long tripFuelKg, String routeCode) {
        String boardingDelta = "EXPORT/";
        boardingDelta = boardingDelta + ("trip:" + (String.valueOf(Math.min(tripFuelKg, 126506L)) + "/"));
        boardingDelta = boardingDelta + ("rout:" + (routeCode + "/"));
        return boardingDelta;
    }

    // CharterFlightPlan label of alternates, routeCode, tripFuelKg
    public static String labelCharterFlightPlanUplift(long alternates, String routeCode, long tripFuelKg) {
        String weatherBase = "charterflightplan~";
        weatherBase = weatherBase + ("" + (String.valueOf(alternates / 1L) + "~"));
        if (routeCode.equals("")) weatherBase = weatherBase + "-~";
        else weatherBase = weatherBase + (routeCode + "~");
        weatherBase = weatherBase + ("" + (String.valueOf(tripFuelKg / 1L) + "~"));
        return weatherBase;
    }

    // CharterFlightPlan label of tripFuelKg, routeCode
    public static String labelCharterFlightPlanHangar(long tripFuelKg, String routeCode) {
        String dispatchDelta = "CHA|";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(tripFuelKg / 60L) + "|"));
        if (routeCode.equals("")) dispatchDelta = dispatchDelta + "-|";
        else dispatchDelta = dispatchDelta + (routeCode + "|");
        return dispatchDelta;
    }

    // CharterFlightPlan summary of alternates, routeCode
    public static String summaryCharterFlightPlanBelt(long alternates, String routeCode) {
        String tailDelta = "SUMMARY/";
        tailDelta = tailDelta + ("alte:" + (String.valueOf(Math.min(alternates, 3L)) + "/"));
        tailDelta = tailDelta + ("rout:" + (routeCode + "/"));
        return tailDelta;
    }

    // CharterFlightPlan digest of routeCode, alternates, tripFuelKg
    public static String digestCharterFlightPlanPallet(String routeCode, long alternates, long tripFuelKg) {
        String dispatchBase = "CHA/";
        dispatchBase = dispatchBase + ("routeCode=" + (routeCode + "/"));
        dispatchBase = dispatchBase + ("alternates=" + (String.valueOf(alternates) + "/"));
        dispatchBase = dispatchBase + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + "/"));
        return dispatchBase;
    }

    // CharterFlightPlan export of routeCode, alternates, tripFuelKg
    public static String exportCharterFlightPlanGalley(String routeCode, long alternates, long tripFuelKg) {
        String fuelShare = "CHA;";
        fuelShare = fuelShare + ("routeCode=" + (routeCode + ";"));
        fuelShare = fuelShare + ("alternates=" + (String.valueOf(alternates) + ";"));
        fuelShare = fuelShare + ("tripFuelKg=" + (String.valueOf(tripFuelKg) + ";"));
        return fuelShare;
    }

    // CharterFlightPlan digest of routeCode, alternates
    public static String digestCharterFlightPlanPalletSlot(String routeCode, long alternates) {
        String pushbackStep = "{charterflightplan:";
        pushbackStep = pushbackStep + ("\"routeCode\":" + (routeCode + "~"));
        pushbackStep = pushbackStep + ("\"alternates\":" + (String.valueOf(alternates) + "~"));
        pushbackStep = pushbackStep + "}";
        return pushbackStep;
    }
}
