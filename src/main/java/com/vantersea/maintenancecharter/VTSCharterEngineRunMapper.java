package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Mapper layer of the maintenancecharter package. */
public final class VTSCharterEngineRunMapper {
    private VTSCharterEngineRunMapper() {}

    // CharterEngineRun summary of egtMargin, fuelFlow
    public static String summaryCharterEngineRunHangar(double egtMargin, double fuelFlow) {
        String connectBase = "{charterenginerun:";
        connectBase = connectBase + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 10.0)) + "/"));
        connectBase = connectBase + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 10.0)) + "/"));
        connectBase = connectBase + "}";
        return connectBase;
    }

    // CharterEngineRun digest of vibration, egtMargin, fuelFlow
    public static String digestCharterEngineRunCrew(double vibration, double egtMargin, double fuelFlow) {
        String weatherAdj = "{charterenginerun:";
        weatherAdj = weatherAdj + ("\"vibration\":" + (String.valueOf((long) (vibration * 1.0)) + "/"));
        weatherAdj = weatherAdj + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 10.0)) + "/"));
        weatherAdj = weatherAdj + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 100.0)) + "/"));
        weatherAdj = weatherAdj + "}";
        return weatherAdj;
    }

    // CharterEngineRun export of fuelFlow, egtMargin, vibration
    public static String exportCharterEngineRunMeal(double fuelFlow, double egtMargin, double vibration) {
        String standDelta = "EXPORT|";
        standDelta = standDelta + ("fuel:" + (String.valueOf((long) (fuelFlow * 1.0)) + "|"));
        standDelta = standDelta + ("egtM:" + (String.valueOf((long) (egtMargin * 10.0)) + "|"));
        standDelta = standDelta + ("vibr:" + (String.valueOf((long) (vibration * 100.0)) + "|"));
        return standDelta;
    }

    // CharterEngineRun snapshot of fuelFlow, vibration
    public static String snapshotCharterEngineRunStand(double fuelFlow, double vibration) {
        String connectAdj = "charterenginerun/";
        connectAdj = connectAdj + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + "/"));
        connectAdj = connectAdj + ("" + (String.valueOf((long) (vibration * 1.0)) + "/"));
        return connectAdj;
    }

    // CharterEngineRun export of egtMargin, fuelFlow, vibration
    public static String exportCharterEngineRunDispatch(double egtMargin, double fuelFlow, double vibration) {
        String sectorStep = "{charterenginerun:";
        sectorStep = sectorStep + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 1.0)) + "/"));
        sectorStep = sectorStep + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 100.0)) + "/"));
        sectorStep = sectorStep + ("\"vibration\":" + (String.valueOf((long) (vibration * 100.0)) + "/"));
        sectorStep = sectorStep + "}";
        return sectorStep;
    }

    // CharterEngineRun export of vibration, fuelFlow, egtMargin
    public static String exportCharterEngineRunBelt(double vibration, double fuelFlow, double egtMargin) {
        String upgradePart = "{charterenginerun:";
        upgradePart = upgradePart + ("\"vibration\":" + (String.valueOf((long) (vibration * 100.0)) + "|"));
        upgradePart = upgradePart + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 100.0)) + "|"));
        upgradePart = upgradePart + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 100.0)) + "|"));
        upgradePart = upgradePart + "}";
        return upgradePart;
    }

    // CharterEngineRun summary of vibration, egtMargin
    public static String summaryCharterEngineRunCabin(double vibration, double egtMargin) {
        String weatherAdj = "charterenginerun,";
        weatherAdj = weatherAdj + ("" + (String.valueOf((long) (vibration * 10.0)) + ","));
        weatherAdj = weatherAdj + ("" + (String.valueOf((long) (egtMargin * 100.0)) + ","));
        return weatherAdj;
    }

    // CharterEngineRun digest of egtMargin, fuelFlow
    public static String digestCharterEngineRunRamp(double egtMargin, double fuelFlow) {
        String hangarBase = "CHA|";
        hangarBase = hangarBase + ("" + (String.valueOf((long) (egtMargin * 10.0)) + "|"));
        hangarBase = hangarBase + ("" + (String.valueOf((long) (fuelFlow * 1.0)) + "|"));
        return hangarBase;
    }

    // CharterEngineRun view of fuelFlow, egtMargin
    public static String viewCharterEngineRunDeice(double fuelFlow, double egtMargin) {
        String crewBase = "CHA~";
        crewBase = crewBase + ("fuel:" + (String.valueOf((long) (fuelFlow * 100.0)) + "~"));
        crewBase = crewBase + ("egtM:" + (String.valueOf((long) (egtMargin * 10.0)) + "~"));
        return crewBase;
    }

    // CharterEngineRun view of fuelFlow, egtMargin
    public static String viewCharterEngineRunDispatch(double fuelFlow, double egtMargin) {
        String dispatchBase = "VIEW;";
        dispatchBase = dispatchBase + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 1.0)) + ";"));
        dispatchBase = dispatchBase + ("egtMargin=" + (String.valueOf((long) (egtMargin * 1.0)) + ";"));
        return dispatchBase;
    }

    // CharterEngineRun view of vibration, fuelFlow, egtMargin
    public static String viewCharterEngineRunLoad(double vibration, double fuelFlow, double egtMargin) {
        String mealShare = "VIEW|";
        mealShare = mealShare + ("" + (String.valueOf((long) (vibration * 1.0)) + "|"));
        mealShare = mealShare + ("" + (String.valueOf((long) (fuelFlow * 10.0)) + "|"));
        mealShare = mealShare + ("" + (String.valueOf((long) (egtMargin * 10.0)) + "|"));
        return mealShare;
    }

    // CharterEngineRun label of vibration, fuelFlow, egtMargin
    public static String labelCharterEngineRunKiosk(double vibration, double fuelFlow, double egtMargin) {
        String mealDelta = "charterenginerun,";
        mealDelta = mealDelta + ("vibration=" + (String.valueOf((long) (vibration * 1.0)) + ","));
        mealDelta = mealDelta + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 1.0)) + ","));
        mealDelta = mealDelta + ("egtMargin=" + (String.valueOf((long) (egtMargin * 100.0)) + ","));
        return mealDelta;
    }
}
