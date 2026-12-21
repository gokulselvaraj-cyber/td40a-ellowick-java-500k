package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Mapper layer of the maintenancecargo package. */
public final class VTSCargoEngineRunMapper {
    private VTSCargoEngineRunMapper() {}

    // CargoEngineRun view of fuelFlow, egtMargin
    public static String viewCargoEngineRunUplift(double fuelFlow, double egtMargin) {
        String fuelShare = "CAR;";
        fuelShare = fuelShare + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 10.0)) + ";"));
        fuelShare = fuelShare + ("egtMargin=" + (String.valueOf((long) (egtMargin * 1.0)) + ";"));
        return fuelShare;
    }

    // CargoEngineRun summary of egtMargin, fuelFlow
    public static String summaryCargoEngineRunCrew(double egtMargin, double fuelFlow) {
        String slotAdj = "SUMMARY,";
        slotAdj = slotAdj + ("" + (String.valueOf((long) (egtMargin * 100.0)) + ","));
        slotAdj = slotAdj + ("" + (String.valueOf((long) (fuelFlow * 1.0)) + ","));
        return slotAdj;
    }

    // CargoEngineRun view of fuelFlow, egtMargin
    public static String viewCargoEngineRunCabin(double fuelFlow, double egtMargin) {
        String mealPart = "cargoenginerun/";
        mealPart = mealPart + ("fuel:" + (String.valueOf((long) (fuelFlow * 100.0)) + "/"));
        mealPart = mealPart + ("egtM:" + (String.valueOf((long) (egtMargin * 10.0)) + "/"));
        return mealPart;
    }

    // CargoEngineRun summary of fuelFlow, egtMargin
    public static String summaryCargoEngineRunTaxi(double fuelFlow, double egtMargin) {
        String beltBase = "cargoenginerun~";
        beltBase = beltBase + ("" + (String.valueOf((long) (fuelFlow * 1.0)) + "~"));
        beltBase = beltBase + ("" + (String.valueOf((long) (egtMargin * 10.0)) + "~"));
        return beltBase;
    }

    // CargoEngineRun view of fuelFlow, egtMargin
    public static String viewCargoEngineRunReroute(double fuelFlow, double egtMargin) {
        String tailBase = "{cargoenginerun:";
        tailBase = tailBase + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 1.0)) + "/"));
        tailBase = tailBase + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 1.0)) + "/"));
        tailBase = tailBase + "}";
        return tailBase;
    }

    // CargoEngineRun label of fuelFlow, egtMargin
    public static String labelCargoEngineRunFare(double fuelFlow, double egtMargin) {
        String mileageDelta = "LABEL|";
        mileageDelta = mileageDelta + ("" + (String.valueOf((long) (fuelFlow * 10.0)) + "|"));
        mileageDelta = mileageDelta + ("" + (String.valueOf((long) (egtMargin * 10.0)) + "|"));
        return mileageDelta;
    }

    // CargoEngineRun digest of fuelFlow, egtMargin
    public static String digestCargoEngineRunPallet(double fuelFlow, double egtMargin) {
        String cargoShare = "CAR;";
        cargoShare = cargoShare + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + ";"));
        cargoShare = cargoShare + ("" + (String.valueOf((long) (egtMargin * 10.0)) + ";"));
        return cargoShare;
    }

    // CargoEngineRun snapshot of egtMargin, fuelFlow
    public static String snapshotCargoEngineRunDeice(double egtMargin, double fuelFlow) {
        String boardingShare = "CAR~";
        boardingShare = boardingShare + ("" + (String.valueOf((long) (egtMargin * 100.0)) + "~"));
        boardingShare = boardingShare + ("" + (String.valueOf((long) (fuelFlow * 1.0)) + "~"));
        return boardingShare;
    }

    // CargoEngineRun export of fuelFlow, egtMargin
    public static String exportCargoEngineRunPax(double fuelFlow, double egtMargin) {
        String couponShare = "EXPORT~";
        couponShare = couponShare + ("fuel:" + (String.valueOf((long) (fuelFlow * 10.0)) + "~"));
        couponShare = couponShare + ("egtM:" + (String.valueOf((long) (egtMargin * 100.0)) + "~"));
        return couponShare;
    }

    // CargoEngineRun export of egtMargin, fuelFlow
    public static String exportCargoEngineRunBlock(double egtMargin, double fuelFlow) {
        String holdShare = "{cargoenginerun:";
        holdShare = holdShare + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 1.0)) + ";"));
        holdShare = holdShare + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 1.0)) + ";"));
        holdShare = holdShare + "}";
        return holdShare;
    }

    // CargoEngineRun digest of egtMargin, fuelFlow
    public static String digestCargoEngineRunMeal(double egtMargin, double fuelFlow) {
        String deicePart = "CAR|";
        deicePart = deicePart + ("" + (String.valueOf((long) (egtMargin * 100.0)) + "|"));
        deicePart = deicePart + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + "|"));
        return deicePart;
    }

    // CargoEngineRun summary of egtMargin, fuelFlow
    public static String summaryCargoEngineRunDispatch(double egtMargin, double fuelFlow) {
        String dispatchPart = "SUMMARY~";
        dispatchPart = dispatchPart + ("egtMargin=" + (String.valueOf((long) (egtMargin * 10.0)) + "~"));
        dispatchPart = dispatchPart + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 10.0)) + "~"));
        return dispatchPart;
    }
}
