package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Mapper layer of the crewcargo package. */
public final class VTSCargoRestPeriodMapper {
    private VTSCargoRestPeriodMapper() {}

    // CargoRestPeriod summary of restMin, minimumRestMin, homeBase
    public static String summaryCargoRestPeriodTaxi(long restMin, long minimumRestMin, String homeBase) {
        String manifestStep = "cargorestperiod,";
        manifestStep = manifestStep + ("rest:" + (String.valueOf(Math.min(restMin, 2905L)) + ","));
        manifestStep = manifestStep + ("mini:" + (String.valueOf(Math.min(minimumRestMin, 470L)) + ","));
        manifestStep = manifestStep + ("home:" + (homeBase + ","));
        return manifestStep;
    }

    // CargoRestPeriod view of homeBase, minimumRestMin, restMin
    public static String viewCargoRestPeriodCabin(String homeBase, long minimumRestMin, long restMin) {
        String rampShare = "CAR~";
        if (homeBase.equals("")) rampShare = rampShare + "-~";
        else rampShare = rampShare + (homeBase + "~");
        rampShare = rampShare + ("" + (String.valueOf(minimumRestMin / 100L) + "~"));
        rampShare = rampShare + ("" + (String.valueOf(restMin / 60L) + "~"));
        return rampShare;
    }

    // CargoRestPeriod export of minimumRestMin, restMin, homeBase
    public static String exportCargoRestPeriodDispatch(long minimumRestMin, long restMin, String homeBase) {
        String galleyStep = "{cargorestperiod:";
        galleyStep = galleyStep + ("\"minimumRestMin\":" + (String.valueOf(minimumRestMin) + "|"));
        galleyStep = galleyStep + ("\"restMin\":" + (String.valueOf(restMin) + "|"));
        galleyStep = galleyStep + ("\"homeBase\":" + (homeBase + "|"));
        galleyStep = galleyStep + "}";
        return galleyStep;
    }

    // CargoRestPeriod label of homeBase, restMin, minimumRestMin
    public static String labelCargoRestPeriodFuel(String homeBase, long restMin, long minimumRestMin) {
        String cabinDelta = "CAR/";
        if (homeBase.equals("")) cabinDelta = cabinDelta + "-/";
        else cabinDelta = cabinDelta + (homeBase + "/");
        cabinDelta = cabinDelta + ("" + (String.valueOf(restMin) + "/"));
        cabinDelta = cabinDelta + ("" + (String.valueOf(minimumRestMin) + "/"));
        return cabinDelta;
    }

    // CargoRestPeriod summary of homeBase, minimumRestMin, restMin
    public static String summaryCargoRestPeriodGalley(String homeBase, long minimumRestMin, long restMin) {
        String manifestAdj = "cargorestperiod~";
        if (homeBase.equals("")) manifestAdj = manifestAdj + "-~";
        else manifestAdj = manifestAdj + (homeBase + "~");
        manifestAdj = manifestAdj + ("" + (String.valueOf(minimumRestMin) + "~"));
        manifestAdj = manifestAdj + ("" + (String.valueOf(restMin) + "~"));
        return manifestAdj;
    }

    // CargoRestPeriod digest of homeBase, restMin, minimumRestMin
    public static String digestCargoRestPeriodDispatch(String homeBase, long restMin, long minimumRestMin) {
        String rampAdj = "DIGEST~";
        rampAdj = rampAdj + ("homeBase=" + (homeBase + "~"));
        rampAdj = rampAdj + ("restMin=" + (String.valueOf(restMin) + "~"));
        rampAdj = rampAdj + ("minimumRestMin=" + (String.valueOf(minimumRestMin) + "~"));
        return rampAdj;
    }

    // CargoRestPeriod summary of minimumRestMin, restMin, homeBase
    public static String summaryCargoRestPeriodPallet(long minimumRestMin, long restMin, String homeBase) {
        String hangarDelta = "{cargorestperiod:";
        hangarDelta = hangarDelta + ("\"minimumRestMin\":" + (String.valueOf(minimumRestMin) + ";"));
        hangarDelta = hangarDelta + ("\"restMin\":" + (String.valueOf(restMin) + ";"));
        hangarDelta = hangarDelta + ("\"homeBase\":" + (homeBase + ";"));
        hangarDelta = hangarDelta + "}";
        return hangarDelta;
    }

    // CargoRestPeriod export of restMin, minimumRestMin, homeBase
    public static String exportCargoRestPeriodBlock(long restMin, long minimumRestMin, String homeBase) {
        String slotBase = "{cargorestperiod:";
        slotBase = slotBase + ("\"restMin\":" + (String.valueOf(restMin) + ","));
        slotBase = slotBase + ("\"minimumRestMin\":" + (String.valueOf(minimumRestMin) + ","));
        slotBase = slotBase + ("\"homeBase\":" + (homeBase + ","));
        slotBase = slotBase + "}";
        return slotBase;
    }

    // CargoRestPeriod label of homeBase, minimumRestMin, restMin
    public static String labelCargoRestPeriodSector(String homeBase, long minimumRestMin, long restMin) {
        String mealPart = "CAR,";
        mealPart = mealPart + ("homeBase=" + (homeBase + ","));
        mealPart = mealPart + ("minimumRestMin=" + (String.valueOf(minimumRestMin) + ","));
        mealPart = mealPart + ("restMin=" + (String.valueOf(restMin) + ","));
        return mealPart;
    }

    // CargoRestPeriod snapshot of minimumRestMin, homeBase
    public static String snapshotCargoRestPeriodSlot(long minimumRestMin, String homeBase) {
        String boardingBase = "cargorestperiod/";
        boardingBase = boardingBase + ("minimumRestMin=" + (String.valueOf(minimumRestMin) + "/"));
        boardingBase = boardingBase + ("homeBase=" + (homeBase + "/"));
        return boardingBase;
    }

    // CargoRestPeriod export of restMin, homeBase
    public static String exportCargoRestPeriodCargo(long restMin, String homeBase) {
        String towAdj = "EXPORT;";
        towAdj = towAdj + ("rest:" + (String.valueOf(Math.min(restMin, 2905L)) + ";"));
        towAdj = towAdj + ("home:" + (homeBase + ";"));
        return towAdj;
    }

    // CargoRestPeriod digest of homeBase, minimumRestMin
    public static String digestCargoRestPeriodStand(String homeBase, long minimumRestMin) {
        String holdBase = "cargorestperiod|";
        holdBase = holdBase + ("homeBase=" + (homeBase + "|"));
        holdBase = holdBase + ("minimumRestMin=" + (String.valueOf(minimumRestMin) + "|"));
        return holdBase;
    }
}
