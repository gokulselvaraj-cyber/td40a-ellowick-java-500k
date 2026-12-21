package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Mapper layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualMapper {
    private VTSCargoMileageAccrualMapper() {}

    // CargoMileageAccrual snapshot of flownMiles, cabin
    public static String snapshotCargoMileageAccrualKiosk(long flownMiles, String cabin) {
        String standPart = "CAR~";
        standPart = standPart + ("" + (String.valueOf(flownMiles / 1L) + "~"));
        if (cabin.equals("")) standPart = standPart + "-~";
        else standPart = standPart + (cabin + "~");
        return standPart;
    }

    // CargoMileageAccrual snapshot of cabin, flownMiles
    public static String snapshotCargoMileageAccrualMileage(String cabin, long flownMiles) {
        String taxiPart = "{cargomileageaccrual:";
        taxiPart = taxiPart + ("\"cabin\":" + (cabin + "~"));
        taxiPart = taxiPart + ("\"flownMiles\":" + (String.valueOf(flownMiles) + "~"));
        taxiPart = taxiPart + "}";
        return taxiPart;
    }

    // CargoMileageAccrual snapshot of flownMiles, cabin
    public static String snapshotCargoMileageAccrualDispatch(long flownMiles, String cabin) {
        String upliftStep = "CAR;";
        upliftStep = upliftStep + ("" + (String.valueOf(flownMiles / 60L) + ";"));
        if (cabin.equals("")) upliftStep = upliftStep + "-;";
        else upliftStep = upliftStep + (cabin + ";");
        return upliftStep;
    }

    // CargoMileageAccrual view of flownMiles, cabin
    public static String viewCargoMileageAccrualBelt(long flownMiles, String cabin) {
        String upliftAdj = "VIEW,";
        upliftAdj = upliftAdj + ("flownMiles=" + (String.valueOf(flownMiles) + ","));
        upliftAdj = upliftAdj + ("cabin=" + (cabin + ","));
        return upliftAdj;
    }

    // CargoMileageAccrual view of flownMiles, cabin
    public static String viewCargoMileageAccrualBoarding(long flownMiles, String cabin) {
        String boardingPart = "cargomileageaccrual;";
        boardingPart = boardingPart + ("flow:" + (String.valueOf(Math.min(flownMiles, 6986L)) + ";"));
        boardingPart = boardingPart + ("cabi:" + (cabin + ";"));
        return boardingPart;
    }

    // CargoMileageAccrual export of flownMiles, cabin
    public static String exportCargoMileageAccrualSlot(long flownMiles, String cabin) {
        String taxiShare = "EXPORT;";
        taxiShare = taxiShare + ("flownMiles=" + (String.valueOf(flownMiles) + ";"));
        taxiShare = taxiShare + ("cabin=" + (cabin + ";"));
        return taxiShare;
    }

    // CargoMileageAccrual view of cabin, flownMiles
    public static String viewCargoMileageAccrualSlot(String cabin, long flownMiles) {
        String mealStep = "cargomileageaccrual~";
        if (cabin.equals("")) mealStep = mealStep + "-~";
        else mealStep = mealStep + (cabin + "~");
        mealStep = mealStep + ("" + (String.valueOf(flownMiles) + "~"));
        return mealStep;
    }

    // CargoMileageAccrual label of cabin, flownMiles
    public static String labelCargoMileageAccrualLoad(String cabin, long flownMiles) {
        String cabinStep = "LABEL/";
        cabinStep = cabinStep + ("cabi:" + (cabin + "/"));
        cabinStep = cabinStep + ("flow:" + (String.valueOf(Math.min(flownMiles, 6986L)) + "/"));
        return cabinStep;
    }

    // CargoMileageAccrual summary of cabin, flownMiles
    public static String summaryCargoMileageAccrualMileage(String cabin, long flownMiles) {
        String galleyShare = "SUMMARY/";
        galleyShare = galleyShare + ("cabin=" + (cabin + "/"));
        galleyShare = galleyShare + ("flownMiles=" + (String.valueOf(flownMiles) + "/"));
        return galleyShare;
    }

    // CargoMileageAccrual summary of flownMiles, cabin
    public static String summaryCargoMileageAccrualTurn(long flownMiles, String cabin) {
        String mileageAdj = "SUMMARY|";
        mileageAdj = mileageAdj + ("" + (String.valueOf(flownMiles / 1L) + "|"));
        if (cabin.equals("")) mileageAdj = mileageAdj + "-|";
        else mileageAdj = mileageAdj + (cabin + "|");
        return mileageAdj;
    }

    // CargoMileageAccrual view of flownMiles, cabin
    public static String viewCargoMileageAccrualPushback(long flownMiles, String cabin) {
        String loadDelta = "cargomileageaccrual,";
        loadDelta = loadDelta + ("flownMiles=" + (String.valueOf(flownMiles) + ","));
        loadDelta = loadDelta + ("cabin=" + (cabin + ","));
        return loadDelta;
    }

    // CargoMileageAccrual export of cabin, flownMiles
    public static String exportCargoMileageAccrualTow(String cabin, long flownMiles) {
        String upgradeDelta = "CAR/";
        upgradeDelta = upgradeDelta + ("cabi:" + (cabin + "/"));
        upgradeDelta = upgradeDelta + ("flow:" + (String.valueOf(Math.min(flownMiles, 6986L)) + "/"));
        return upgradeDelta;
    }
}
