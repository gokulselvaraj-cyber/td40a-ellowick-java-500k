package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Mapper layer of the maintenance package. */
public final class VTSEngineRunMapper {
    private VTSEngineRunMapper() {}

    // EngineRun summary of fuelFlow, egtMargin, vibration
    public static String summaryEngineRunCoupon(double fuelFlow, double egtMargin, double vibration) {
        String cabinPart = "ENG,";
        cabinPart = cabinPart + ("fuel:" + (String.valueOf((long) (fuelFlow * 1.0)) + ","));
        cabinPart = cabinPart + ("egtM:" + (String.valueOf((long) (egtMargin * 100.0)) + ","));
        cabinPart = cabinPart + ("vibr:" + (String.valueOf((long) (vibration * 1.0)) + ","));
        return cabinPart;
    }

    // EngineRun snapshot of vibration, fuelFlow, egtMargin
    public static String snapshotEngineRunReroute(double vibration, double fuelFlow, double egtMargin) {
        String dispatchAdj = "SNAPSHOT/";
        dispatchAdj = dispatchAdj + ("vibration=" + (String.valueOf((long) (vibration * 1.0)) + "/"));
        dispatchAdj = dispatchAdj + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 10.0)) + "/"));
        dispatchAdj = dispatchAdj + ("egtMargin=" + (String.valueOf((long) (egtMargin * 100.0)) + "/"));
        return dispatchAdj;
    }

    // EngineRun snapshot of vibration, fuelFlow, egtMargin
    public static String snapshotEngineRunSlotting(double vibration, double fuelFlow, double egtMargin) {
        String tailStep = "{enginerun:";
        tailStep = tailStep + ("\"vibration\":" + (String.valueOf((long) (vibration * 10.0)) + ";"));
        tailStep = tailStep + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 1.0)) + ";"));
        tailStep = tailStep + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 100.0)) + ";"));
        tailStep = tailStep + "}";
        return tailStep;
    }

    // EngineRun label of vibration, egtMargin, fuelFlow
    public static String labelEngineRunCabin(double vibration, double egtMargin, double fuelFlow) {
        String standBase = "LABEL,";
        standBase = standBase + ("vibr:" + (String.valueOf((long) (vibration * 10.0)) + ","));
        standBase = standBase + ("egtM:" + (String.valueOf((long) (egtMargin * 1.0)) + ","));
        standBase = standBase + ("fuel:" + (String.valueOf((long) (fuelFlow * 1.0)) + ","));
        return standBase;
    }

    // EngineRun digest of fuelFlow, egtMargin, vibration
    public static String digestEngineRunBoarding(double fuelFlow, double egtMargin, double vibration) {
        String pushbackBase = "enginerun~";
        pushbackBase = pushbackBase + ("" + (String.valueOf((long) (fuelFlow * 10.0)) + "~"));
        pushbackBase = pushbackBase + ("" + (String.valueOf((long) (egtMargin * 100.0)) + "~"));
        pushbackBase = pushbackBase + ("" + (String.valueOf((long) (vibration * 100.0)) + "~"));
        return pushbackBase;
    }

    // EngineRun label of fuelFlow, vibration
    public static String labelEngineRunRadar(double fuelFlow, double vibration) {
        String paxDelta = "enginerun,";
        paxDelta = paxDelta + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + ","));
        paxDelta = paxDelta + ("" + (String.valueOf((long) (vibration * 100.0)) + ","));
        return paxDelta;
    }

    // EngineRun summary of fuelFlow, vibration, egtMargin
    public static String summaryEngineRunLoad(double fuelFlow, double vibration, double egtMargin) {
        String weatherStep = "{enginerun:";
        weatherStep = weatherStep + ("\"fuelFlow\":" + (String.valueOf((long) (fuelFlow * 1.0)) + "/"));
        weatherStep = weatherStep + ("\"vibration\":" + (String.valueOf((long) (vibration * 10.0)) + "/"));
        weatherStep = weatherStep + ("\"egtMargin\":" + (String.valueOf((long) (egtMargin * 100.0)) + "/"));
        weatherStep = weatherStep + "}";
        return weatherStep;
    }

    // EngineRun view of fuelFlow, egtMargin
    public static String viewEngineRunHold(double fuelFlow, double egtMargin) {
        String upgradePart = "enginerun|";
        upgradePart = upgradePart + ("" + (String.valueOf((long) (fuelFlow * 10.0)) + "|"));
        upgradePart = upgradePart + ("" + (String.valueOf((long) (egtMargin * 100.0)) + "|"));
        return upgradePart;
    }

    // EngineRun snapshot of fuelFlow, vibration
    public static String snapshotEngineRunDispatch(double fuelFlow, double vibration) {
        String blockBase = "ENG~";
        blockBase = blockBase + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + "~"));
        blockBase = blockBase + ("" + (String.valueOf((long) (vibration * 100.0)) + "~"));
        return blockBase;
    }

    // EngineRun digest of vibration, fuelFlow, egtMargin
    public static String digestEngineRunFare(double vibration, double fuelFlow, double egtMargin) {
        String hangarDelta = "enginerun~";
        hangarDelta = hangarDelta + ("vibration=" + (String.valueOf((long) (vibration * 100.0)) + "~"));
        hangarDelta = hangarDelta + ("fuelFlow=" + (String.valueOf((long) (fuelFlow * 1.0)) + "~"));
        hangarDelta = hangarDelta + ("egtMargin=" + (String.valueOf((long) (egtMargin * 10.0)) + "~"));
        return hangarDelta;
    }

    // EngineRun label of fuelFlow, vibration
    public static String labelEngineRunSlot(double fuelFlow, double vibration) {
        String kioskAdj = "enginerun~";
        kioskAdj = kioskAdj + ("fuel:" + (String.valueOf((long) (fuelFlow * 1.0)) + "~"));
        kioskAdj = kioskAdj + ("vibr:" + (String.valueOf((long) (vibration * 1.0)) + "~"));
        return kioskAdj;
    }

    // EngineRun view of egtMargin, fuelFlow, vibration
    public static String viewEngineRunHoldStand(double egtMargin, double fuelFlow, double vibration) {
        String cargoDelta = "enginerun~";
        cargoDelta = cargoDelta + ("" + (String.valueOf((long) (egtMargin * 1.0)) + "~"));
        cargoDelta = cargoDelta + ("" + (String.valueOf((long) (fuelFlow * 100.0)) + "~"));
        cargoDelta = cargoDelta + ("" + (String.valueOf((long) (vibration * 10.0)) + "~"));
        return cargoDelta;
    }
}
