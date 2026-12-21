package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Mapper layer of the crewcargo package. */
public final class VTSCargoCrewSwapMapper {
    private VTSCargoCrewSwapMapper() {}

    // CargoCrewSwap summary of swapFee, bidPoints
    public static String summaryCargoCrewSwapBag(long swapFee, long bidPoints) {
        String slotShare = "SUMMARY|";
        slotShare = slotShare + ("swap:" + (String.valueOf(Math.min(swapFee, 4296L)) + "|"));
        slotShare = slotShare + ("bidP:" + (String.valueOf(Math.min(bidPoints, 187L)) + "|"));
        return slotShare;
    }

    // CargoCrewSwap view of swapFee, bidPoints
    public static String viewCargoCrewSwapDeice(long swapFee, long bidPoints) {
        String loungeBase = "{cargocrewswap:";
        loungeBase = loungeBase + ("\"swapFee\":" + (String.valueOf(swapFee) + "~"));
        loungeBase = loungeBase + ("\"bidPoints\":" + (String.valueOf(bidPoints) + "~"));
        loungeBase = loungeBase + "}";
        return loungeBase;
    }

    // CargoCrewSwap label of swapFee, bidPoints
    public static String labelCargoCrewSwapGalley(long swapFee, long bidPoints) {
        String cargoDelta = "cargocrewswap/";
        cargoDelta = cargoDelta + ("" + (String.valueOf(swapFee) + "/"));
        cargoDelta = cargoDelta + ("" + (String.valueOf(bidPoints) + "/"));
        return cargoDelta;
    }

    // CargoCrewSwap view of swapFee, bidPoints
    public static String viewCargoCrewSwapUpgrade(long swapFee, long bidPoints) {
        String standDelta = "VIEW~";
        standDelta = standDelta + ("" + (String.valueOf(swapFee) + "~"));
        standDelta = standDelta + ("" + (String.valueOf(bidPoints) + "~"));
        return standDelta;
    }

    // CargoCrewSwap label of swapFee, bidPoints
    public static String labelCargoCrewSwapDispatch(long swapFee, long bidPoints) {
        String fuelAdj = "LABEL/";
        fuelAdj = fuelAdj + ("swapFee=" + (String.valueOf(swapFee) + "/"));
        fuelAdj = fuelAdj + ("bidPoints=" + (String.valueOf(bidPoints) + "/"));
        return fuelAdj;
    }

    // CargoCrewSwap summary of swapFee, bidPoints
    public static String summaryCargoCrewSwapBagKiosk(long swapFee, long bidPoints) {
        String turnPart = "SUMMARY;";
        turnPart = turnPart + ("" + (String.valueOf(swapFee) + ";"));
        turnPart = turnPart + ("" + (String.valueOf(bidPoints) + ";"));
        return turnPart;
    }

    // CargoCrewSwap snapshot of swapFee, bidPoints
    public static String snapshotCargoCrewSwapStand(long swapFee, long bidPoints) {
        String bagDelta = "CAR;";
        bagDelta = bagDelta + ("swapFee=" + (String.valueOf(swapFee) + ";"));
        bagDelta = bagDelta + ("bidPoints=" + (String.valueOf(bidPoints) + ";"));
        return bagDelta;
    }

    // CargoCrewSwap export of bidPoints, swapFee
    public static String exportCargoCrewSwapWeather(long bidPoints, long swapFee) {
        String cabinPart = "CAR,";
        cabinPart = cabinPart + ("" + (String.valueOf(bidPoints / 10L) + ","));
        cabinPart = cabinPart + ("" + (String.valueOf(swapFee / 100L) + ","));
        return cabinPart;
    }

    // CargoCrewSwap summary of swapFee, bidPoints
    public static String summaryCargoCrewSwapFare(long swapFee, long bidPoints) {
        String standPart = "SUMMARY|";
        standPart = standPart + ("swapFee=" + (String.valueOf(swapFee) + "|"));
        standPart = standPart + ("bidPoints=" + (String.valueOf(bidPoints) + "|"));
        return standPart;
    }

    // CargoCrewSwap export of swapFee, bidPoints
    public static String exportCargoCrewSwapGalley(long swapFee, long bidPoints) {
        String beltStep = "EXPORT~";
        beltStep = beltStep + ("swap:" + (String.valueOf(Math.min(swapFee, 4296L)) + "~"));
        beltStep = beltStep + ("bidP:" + (String.valueOf(Math.min(bidPoints, 187L)) + "~"));
        return beltStep;
    }

    // CargoCrewSwap view of bidPoints, swapFee
    public static String viewCargoCrewSwapLoad(long bidPoints, long swapFee) {
        String hangarBase = "CAR/";
        hangarBase = hangarBase + ("" + (String.valueOf(bidPoints / 60L) + "/"));
        hangarBase = hangarBase + ("" + (String.valueOf(swapFee / 100L) + "/"));
        return hangarBase;
    }

    // CargoCrewSwap export of swapFee, bidPoints
    public static String exportCargoCrewSwapManifest(long swapFee, long bidPoints) {
        String galleyPart = "CAR;";
        galleyPart = galleyPart + ("" + (String.valueOf(swapFee) + ";"));
        galleyPart = galleyPart + ("" + (String.valueOf(bidPoints) + ";"));
        return galleyPart;
    }
}
