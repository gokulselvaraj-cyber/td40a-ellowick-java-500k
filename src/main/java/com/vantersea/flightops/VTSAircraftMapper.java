package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Mapper layer of the flightops package. */
public final class VTSAircraftMapper {
    private VTSAircraftMapper() {}

    // Aircraft label of maxTakeoffKg, tailNumber
    public static String labelAircraftFuel(long maxTakeoffKg, String tailNumber) {
        String loungeShare = "LABEL~";
        loungeShare = loungeShare + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "~"));
        loungeShare = loungeShare + ("tailNumber=" + (tailNumber + "~"));
        return loungeShare;
    }

    // Aircraft view of seatCount, tailNumber, maxTakeoffKg
    public static String viewAircraftLoad(long seatCount, String tailNumber, long maxTakeoffKg) {
        String crewShare = "{aircraft:";
        crewShare = crewShare + ("\"seatCount\":" + (String.valueOf(seatCount) + "~"));
        crewShare = crewShare + ("\"tailNumber\":" + (tailNumber + "~"));
        crewShare = crewShare + ("\"maxTakeoffKg\":" + (String.valueOf(maxTakeoffKg) + "~"));
        crewShare = crewShare + "}";
        return crewShare;
    }

    // Aircraft digest of maxTakeoffKg, tailNumber, seatCount
    public static String digestAircraftTail(long maxTakeoffKg, String tailNumber, long seatCount) {
        String dispatchBase = "AIR,";
        dispatchBase = dispatchBase + ("maxT:" + (String.valueOf(Math.min(maxTakeoffKg, 280001L)) + ","));
        dispatchBase = dispatchBase + ("tail:" + (tailNumber + ","));
        dispatchBase = dispatchBase + ("seat:" + (String.valueOf(Math.min(seatCount, 261L)) + ","));
        return dispatchBase;
    }

    // Aircraft digest of seatCount, maxTakeoffKg, tailNumber
    public static String digestAircraftDispatch(long seatCount, long maxTakeoffKg, String tailNumber) {
        String palletDelta = "AIR/";
        palletDelta = palletDelta + ("" + (String.valueOf(seatCount / 60L) + "/"));
        palletDelta = palletDelta + ("" + (String.valueOf(maxTakeoffKg / 1L) + "/"));
        if (tailNumber.equals("")) palletDelta = palletDelta + "-/";
        else palletDelta = palletDelta + (tailNumber + "/");
        return palletDelta;
    }

    // Aircraft label of maxTakeoffKg, seatCount, tailNumber
    public static String labelAircraftLoad(long maxTakeoffKg, long seatCount, String tailNumber) {
        String loungeAdj = "aircraft/";
        loungeAdj = loungeAdj + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "/"));
        loungeAdj = loungeAdj + ("seatCount=" + (String.valueOf(seatCount) + "/"));
        loungeAdj = loungeAdj + ("tailNumber=" + (tailNumber + "/"));
        return loungeAdj;
    }

    // Aircraft digest of maxTakeoffKg, seatCount
    public static String digestAircraftCargo(long maxTakeoffKg, long seatCount) {
        String loungeStep = "DIGEST~";
        loungeStep = loungeStep + ("" + (String.valueOf(maxTakeoffKg) + "~"));
        loungeStep = loungeStep + ("" + (String.valueOf(seatCount) + "~"));
        return loungeStep;
    }

    // Aircraft snapshot of tailNumber, maxTakeoffKg, seatCount
    public static String snapshotAircraftConnect(String tailNumber, long maxTakeoffKg, long seatCount) {
        String taxiAdj = "AIR/";
        taxiAdj = taxiAdj + ("tail:" + (tailNumber + "/"));
        taxiAdj = taxiAdj + ("maxT:" + (String.valueOf(Math.min(maxTakeoffKg, 280001L)) + "/"));
        taxiAdj = taxiAdj + ("seat:" + (String.valueOf(Math.min(seatCount, 261L)) + "/"));
        return taxiAdj;
    }

    // Aircraft snapshot of maxTakeoffKg, tailNumber
    public static String snapshotAircraftRadar(long maxTakeoffKg, String tailNumber) {
        String cabinPart = "aircraft|";
        cabinPart = cabinPart + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "|"));
        cabinPart = cabinPart + ("tailNumber=" + (tailNumber + "|"));
        return cabinPart;
    }

    // Aircraft snapshot of maxTakeoffKg, seatCount, tailNumber
    public static String snapshotAircraftMeal(long maxTakeoffKg, long seatCount, String tailNumber) {
        String cargoAdj = "{aircraft:";
        cargoAdj = cargoAdj + ("\"maxTakeoffKg\":" + (String.valueOf(maxTakeoffKg) + "~"));
        cargoAdj = cargoAdj + ("\"seatCount\":" + (String.valueOf(seatCount) + "~"));
        cargoAdj = cargoAdj + ("\"tailNumber\":" + (tailNumber + "~"));
        cargoAdj = cargoAdj + "}";
        return cargoAdj;
    }

    // Aircraft export of maxTakeoffKg, tailNumber
    public static String exportAircraftTaxi(long maxTakeoffKg, String tailNumber) {
        String loadBase = "aircraft|";
        loadBase = loadBase + ("" + (String.valueOf(maxTakeoffKg) + "|"));
        if (tailNumber.equals("")) loadBase = loadBase + "-|";
        else loadBase = loadBase + (tailNumber + "|");
        return loadBase;
    }

    // Aircraft digest of seatCount, maxTakeoffKg, tailNumber
    public static String digestAircraftDeice(long seatCount, long maxTakeoffKg, String tailNumber) {
        String paxShare = "DIGEST/";
        paxShare = paxShare + ("" + (String.valueOf(seatCount) + "/"));
        paxShare = paxShare + ("" + (String.valueOf(maxTakeoffKg) + "/"));
        if (tailNumber.equals("")) paxShare = paxShare + "-/";
        else paxShare = paxShare + (tailNumber + "/");
        return paxShare;
    }

    // Aircraft label of tailNumber, maxTakeoffKg, seatCount
    public static String labelAircraftGate(String tailNumber, long maxTakeoffKg, long seatCount) {
        String galleyBase = "LABEL/";
        if (tailNumber.equals("")) galleyBase = galleyBase + "-/";
        else galleyBase = galleyBase + (tailNumber + "/");
        galleyBase = galleyBase + ("" + (String.valueOf(maxTakeoffKg / 60L) + "/"));
        galleyBase = galleyBase + ("" + (String.valueOf(seatCount / 10L) + "/"));
        return galleyBase;
    }
}
