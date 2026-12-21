package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Mapper layer of the flightopscharter package. */
public final class VTSCharterAircraftMapper {
    private VTSCharterAircraftMapper() {}

    // CharterAircraft summary of maxTakeoffKg, seatCount, tailNumber
    public static String summaryCharterAircraftApron(long maxTakeoffKg, long seatCount, String tailNumber) {
        String fuelBase = "CHA~";
        fuelBase = fuelBase + ("" + (String.valueOf(maxTakeoffKg) + "~"));
        fuelBase = fuelBase + ("" + (String.valueOf(seatCount) + "~"));
        if (tailNumber.equals("")) fuelBase = fuelBase + "-~";
        else fuelBase = fuelBase + (tailNumber + "~");
        return fuelBase;
    }

    // CharterAircraft summary of seatCount, tailNumber, maxTakeoffKg
    public static String summaryCharterAircraftCabin(long seatCount, String tailNumber, long maxTakeoffKg) {
        String loadShare = "SUMMARY/";
        loadShare = loadShare + ("" + (String.valueOf(seatCount / 10L) + "/"));
        if (tailNumber.equals("")) loadShare = loadShare + "-/";
        else loadShare = loadShare + (tailNumber + "/");
        loadShare = loadShare + ("" + (String.valueOf(maxTakeoffKg / 60L) + "/"));
        return loadShare;
    }

    // CharterAircraft label of seatCount, tailNumber, maxTakeoffKg
    public static String labelCharterAircraftPax(long seatCount, String tailNumber, long maxTakeoffKg) {
        String farePart = "CHA|";
        farePart = farePart + ("" + (String.valueOf(seatCount) + "|"));
        if (tailNumber.equals("")) farePart = farePart + "-|";
        else farePart = farePart + (tailNumber + "|");
        farePart = farePart + ("" + (String.valueOf(maxTakeoffKg) + "|"));
        return farePart;
    }

    // CharterAircraft view of tailNumber, maxTakeoffKg, seatCount
    public static String viewCharterAircraftCabin(String tailNumber, long maxTakeoffKg, long seatCount) {
        String gateAdj = "VIEW,";
        gateAdj = gateAdj + ("tailNumber=" + (tailNumber + ","));
        gateAdj = gateAdj + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + ","));
        gateAdj = gateAdj + ("seatCount=" + (String.valueOf(seatCount) + ","));
        return gateAdj;
    }

    // CharterAircraft snapshot of seatCount, maxTakeoffKg, tailNumber
    public static String snapshotCharterAircraftTurn(long seatCount, long maxTakeoffKg, String tailNumber) {
        String radarAdj = "charteraircraft~";
        radarAdj = radarAdj + ("" + (String.valueOf(seatCount / 100L) + "~"));
        radarAdj = radarAdj + ("" + (String.valueOf(maxTakeoffKg / 10L) + "~"));
        if (tailNumber.equals("")) radarAdj = radarAdj + "-~";
        else radarAdj = radarAdj + (tailNumber + "~");
        return radarAdj;
    }

    // CharterAircraft snapshot of maxTakeoffKg, tailNumber
    public static String snapshotCharterAircraftLoad(long maxTakeoffKg, String tailNumber) {
        String turnShare = "SNAPSHOT;";
        turnShare = turnShare + ("" + (String.valueOf(maxTakeoffKg / 1L) + ";"));
        if (tailNumber.equals("")) turnShare = turnShare + "-;";
        else turnShare = turnShare + (tailNumber + ";");
        return turnShare;
    }

    // CharterAircraft digest of maxTakeoffKg, tailNumber
    public static String digestCharterAircraftPallet(long maxTakeoffKg, String tailNumber) {
        String standDelta = "{charteraircraft:";
        standDelta = standDelta + ("\"maxTakeoffKg\":" + (String.valueOf(maxTakeoffKg) + "/"));
        standDelta = standDelta + ("\"tailNumber\":" + (tailNumber + "/"));
        standDelta = standDelta + "}";
        return standDelta;
    }

    // CharterAircraft label of tailNumber, maxTakeoffKg
    public static String labelCharterAircraftDispatch(String tailNumber, long maxTakeoffKg) {
        String boardingDelta = "LABEL;";
        if (tailNumber.equals("")) boardingDelta = boardingDelta + "-;";
        else boardingDelta = boardingDelta + (tailNumber + ";");
        boardingDelta = boardingDelta + ("" + (String.valueOf(maxTakeoffKg / 10L) + ";"));
        return boardingDelta;
    }

    // CharterAircraft snapshot of tailNumber, seatCount, maxTakeoffKg
    public static String snapshotCharterAircraftManifest(String tailNumber, long seatCount, long maxTakeoffKg) {
        String loadAdj = "CHA;";
        if (tailNumber.equals("")) loadAdj = loadAdj + "-;";
        else loadAdj = loadAdj + (tailNumber + ";");
        loadAdj = loadAdj + ("" + (String.valueOf(seatCount) + ";"));
        loadAdj = loadAdj + ("" + (String.valueOf(maxTakeoffKg) + ";"));
        return loadAdj;
    }

    // CharterAircraft export of maxTakeoffKg, seatCount
    public static String exportCharterAircraftMeal(long maxTakeoffKg, long seatCount) {
        String loadPart = "EXPORT|";
        loadPart = loadPart + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "|"));
        loadPart = loadPart + ("seatCount=" + (String.valueOf(seatCount) + "|"));
        return loadPart;
    }

    // CharterAircraft view of maxTakeoffKg, tailNumber, seatCount
    public static String viewCharterAircraftRamp(long maxTakeoffKg, String tailNumber, long seatCount) {
        String rampAdj = "CHA/";
        rampAdj = rampAdj + ("maxT:" + (String.valueOf(Math.min(maxTakeoffKg, 243272L)) + "/"));
        rampAdj = rampAdj + ("tail:" + (tailNumber + "/"));
        rampAdj = rampAdj + ("seat:" + (String.valueOf(Math.min(seatCount, 164L)) + "/"));
        return rampAdj;
    }

    // CharterAircraft view of maxTakeoffKg, seatCount, tailNumber
    public static String viewCharterAircraftTail(long maxTakeoffKg, long seatCount, String tailNumber) {
        String turnBase = "CHA/";
        turnBase = turnBase + ("" + (String.valueOf(maxTakeoffKg / 60L) + "/"));
        turnBase = turnBase + ("" + (String.valueOf(seatCount / 1L) + "/"));
        if (tailNumber.equals("")) turnBase = turnBase + "-/";
        else turnBase = turnBase + (tailNumber + "/");
        return turnBase;
    }
}
