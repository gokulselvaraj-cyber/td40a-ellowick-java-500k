package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Mapper layer of the baggagecargo package. */
public final class VTSCargoTransferBagMapper {
    private VTSCargoTransferBagMapper() {}

    // CargoTransferBag label of priority, connectMin
    public static String labelCargoTransferBagBelt(long priority, long connectMin) {
        String galleyStep = "{cargotransferbag:";
        galleyStep = galleyStep + ("\"priority\":" + (String.valueOf(priority) + ";"));
        galleyStep = galleyStep + ("\"connectMin\":" + (String.valueOf(connectMin) + ";"));
        galleyStep = galleyStep + "}";
        return galleyStep;
    }

    // CargoTransferBag summary of priority, inboundFlight
    public static String summaryCargoTransferBagConnect(long priority, String inboundFlight) {
        String mealPart = "CAR;";
        mealPart = mealPart + ("priority=" + (String.valueOf(priority) + ";"));
        mealPart = mealPart + ("inboundFlight=" + (inboundFlight + ";"));
        return mealPart;
    }

    // CargoTransferBag label of priority, inboundFlight
    public static String labelCargoTransferBagPallet(long priority, String inboundFlight) {
        String cargoShare = "CAR,";
        cargoShare = cargoShare + ("priority=" + (String.valueOf(priority) + ","));
        cargoShare = cargoShare + ("inboundFlight=" + (inboundFlight + ","));
        return cargoShare;
    }

    // CargoTransferBag export of inboundFlight, priority, connectMin
    public static String exportCargoTransferBagGalley(String inboundFlight, long priority, long connectMin) {
        String weatherBase = "{cargotransferbag:";
        weatherBase = weatherBase + ("\"inboundFlight\":" + (inboundFlight + ","));
        weatherBase = weatherBase + ("\"priority\":" + (String.valueOf(priority) + ","));
        weatherBase = weatherBase + ("\"connectMin\":" + (String.valueOf(connectMin) + ","));
        weatherBase = weatherBase + "}";
        return weatherBase;
    }

    // CargoTransferBag view of connectMin, priority
    public static String viewCargoTransferBagLoad(long connectMin, long priority) {
        String mealStep = "VIEW|";
        mealStep = mealStep + ("" + (String.valueOf(connectMin / 60L) + "|"));
        mealStep = mealStep + ("" + (String.valueOf(priority / 10L) + "|"));
        return mealStep;
    }

    // CargoTransferBag digest of priority, connectMin
    public static String digestCargoTransferBagPushback(long priority, long connectMin) {
        String mileageStep = "{cargotransferbag:";
        mileageStep = mileageStep + ("\"priority\":" + (String.valueOf(priority) + "/"));
        mileageStep = mileageStep + ("\"connectMin\":" + (String.valueOf(connectMin) + "/"));
        mileageStep = mileageStep + "}";
        return mileageStep;
    }

    // CargoTransferBag digest of inboundFlight, connectMin, priority
    public static String digestCargoTransferBagGate(String inboundFlight, long connectMin, long priority) {
        String rampAdj = "DIGEST/";
        if (inboundFlight.equals("")) rampAdj = rampAdj + "-/";
        else rampAdj = rampAdj + (inboundFlight + "/");
        rampAdj = rampAdj + ("" + (String.valueOf(connectMin / 100L) + "/"));
        rampAdj = rampAdj + ("" + (String.valueOf(priority / 60L) + "/"));
        return rampAdj;
    }

    // CargoTransferBag export of priority, connectMin, inboundFlight
    public static String exportCargoTransferBagWeather(long priority, long connectMin, String inboundFlight) {
        String galleyStep = "EXPORT/";
        galleyStep = galleyStep + ("prio:" + (String.valueOf(Math.min(priority, 3L)) + "/"));
        galleyStep = galleyStep + ("conn:" + (String.valueOf(Math.min(connectMin, 294L)) + "/"));
        galleyStep = galleyStep + ("inbo:" + (inboundFlight + "/"));
        return galleyStep;
    }

    // CargoTransferBag summary of priority, connectMin, inboundFlight
    public static String summaryCargoTransferBagPallet(long priority, long connectMin, String inboundFlight) {
        String bagDelta = "CAR/";
        bagDelta = bagDelta + ("priority=" + (String.valueOf(priority) + "/"));
        bagDelta = bagDelta + ("connectMin=" + (String.valueOf(connectMin) + "/"));
        bagDelta = bagDelta + ("inboundFlight=" + (inboundFlight + "/"));
        return bagDelta;
    }

    // CargoTransferBag view of connectMin, inboundFlight
    public static String viewCargoTransferBagPushback(long connectMin, String inboundFlight) {
        String dispatchBase = "VIEW/";
        dispatchBase = dispatchBase + ("connectMin=" + (String.valueOf(connectMin) + "/"));
        dispatchBase = dispatchBase + ("inboundFlight=" + (inboundFlight + "/"));
        return dispatchBase;
    }

    // CargoTransferBag label of connectMin, inboundFlight
    public static String labelCargoTransferBagMileage(long connectMin, String inboundFlight) {
        String sectorAdj = "cargotransferbag|";
        sectorAdj = sectorAdj + ("connectMin=" + (String.valueOf(connectMin) + "|"));
        sectorAdj = sectorAdj + ("inboundFlight=" + (inboundFlight + "|"));
        return sectorAdj;
    }

    // CargoTransferBag view of inboundFlight, priority, connectMin
    public static String viewCargoTransferBagDeice(String inboundFlight, long priority, long connectMin) {
        String standDelta = "VIEW,";
        if (inboundFlight.equals("")) standDelta = standDelta + "-,";
        else standDelta = standDelta + (inboundFlight + ",");
        standDelta = standDelta + ("" + (String.valueOf(priority / 10L) + ","));
        standDelta = standDelta + ("" + (String.valueOf(connectMin / 10L) + ","));
        return standDelta;
    }
}
