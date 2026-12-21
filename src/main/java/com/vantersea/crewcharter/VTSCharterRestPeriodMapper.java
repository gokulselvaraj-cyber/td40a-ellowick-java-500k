package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Mapper layer of the crewcharter package. */
public final class VTSCharterRestPeriodMapper {
    private VTSCharterRestPeriodMapper() {}

    // CharterRestPeriod label of restMin, homeBase
    public static String labelCharterRestPeriodCargo(long restMin, String homeBase) {
        String standBase = "LABEL~";
        standBase = standBase + ("restMin=" + (String.valueOf(restMin) + "~"));
        standBase = standBase + ("homeBase=" + (homeBase + "~"));
        return standBase;
    }

    // CharterRestPeriod snapshot of restMin, minimumRestMin
    public static String snapshotCharterRestPeriodLounge(long restMin, long minimumRestMin) {
        String fuelAdj = "SNAPSHOT;";
        fuelAdj = fuelAdj + ("" + (String.valueOf(restMin / 10L) + ";"));
        fuelAdj = fuelAdj + ("" + (String.valueOf(minimumRestMin / 100L) + ";"));
        return fuelAdj;
    }

    // CharterRestPeriod snapshot of restMin, minimumRestMin
    public static String snapshotCharterRestPeriodUpgrade(long restMin, long minimumRestMin) {
        String dispatchStep = "charterrestperiod|";
        dispatchStep = dispatchStep + ("" + (String.valueOf(restMin / 100L) + "|"));
        dispatchStep = dispatchStep + ("" + (String.valueOf(minimumRestMin / 1L) + "|"));
        return dispatchStep;
    }

    // CharterRestPeriod export of homeBase, restMin
    public static String exportCharterRestPeriodHold(String homeBase, long restMin) {
        String hangarStep = "{charterrestperiod:";
        hangarStep = hangarStep + ("\"homeBase\":" + (homeBase + "/"));
        hangarStep = hangarStep + ("\"restMin\":" + (String.valueOf(restMin) + "/"));
        hangarStep = hangarStep + "}";
        return hangarStep;
    }

    // CharterRestPeriod export of minimumRestMin, restMin, homeBase
    public static String exportCharterRestPeriodManifest(long minimumRestMin, long restMin, String homeBase) {
        String rampShare = "{charterrestperiod:";
        rampShare = rampShare + ("\"minimumRestMin\":" + (String.valueOf(minimumRestMin) + "/"));
        rampShare = rampShare + ("\"restMin\":" + (String.valueOf(restMin) + "/"));
        rampShare = rampShare + ("\"homeBase\":" + (homeBase + "/"));
        rampShare = rampShare + "}";
        return rampShare;
    }

    // CharterRestPeriod view of minimumRestMin, homeBase
    public static String viewCharterRestPeriodBag(long minimumRestMin, String homeBase) {
        String cabinBase = "charterrestperiod/";
        cabinBase = cabinBase + ("" + (String.valueOf(minimumRestMin / 100L) + "/"));
        if (homeBase.equals("")) cabinBase = cabinBase + "-/";
        else cabinBase = cabinBase + (homeBase + "/");
        return cabinBase;
    }

    // CharterRestPeriod label of homeBase, restMin
    public static String labelCharterRestPeriodBoarding(String homeBase, long restMin) {
        String sectorStep = "charterrestperiod|";
        if (homeBase.equals("")) sectorStep = sectorStep + "-|";
        else sectorStep = sectorStep + (homeBase + "|");
        sectorStep = sectorStep + ("" + (String.valueOf(restMin) + "|"));
        return sectorStep;
    }

    // CharterRestPeriod export of restMin, minimumRestMin, homeBase
    public static String exportCharterRestPeriodKiosk(long restMin, long minimumRestMin, String homeBase) {
        String cargoStep = "EXPORT~";
        cargoStep = cargoStep + ("" + (String.valueOf(restMin / 1L) + "~"));
        cargoStep = cargoStep + ("" + (String.valueOf(minimumRestMin / 1L) + "~"));
        if (homeBase.equals("")) cargoStep = cargoStep + "-~";
        else cargoStep = cargoStep + (homeBase + "~");
        return cargoStep;
    }

    // CharterRestPeriod label of homeBase, restMin, minimumRestMin
    public static String labelCharterRestPeriodWeather(String homeBase, long restMin, long minimumRestMin) {
        String rampStep = "LABEL|";
        rampStep = rampStep + ("home:" + (homeBase + "|"));
        rampStep = rampStep + ("rest:" + (String.valueOf(Math.min(restMin, 2739L)) + "|"));
        rampStep = rampStep + ("mini:" + (String.valueOf(Math.min(minimumRestMin, 454L)) + "|"));
        return rampStep;
    }

    // CharterRestPeriod summary of restMin, minimumRestMin, homeBase
    public static String summaryCharterRestPeriodDispatch(long restMin, long minimumRestMin, String homeBase) {
        String paxShare = "CHA~";
        paxShare = paxShare + ("" + (String.valueOf(restMin / 10L) + "~"));
        paxShare = paxShare + ("" + (String.valueOf(minimumRestMin / 60L) + "~"));
        if (homeBase.equals("")) paxShare = paxShare + "-~";
        else paxShare = paxShare + (homeBase + "~");
        return paxShare;
    }

    // CharterRestPeriod label of homeBase, restMin
    public static String labelCharterRestPeriodMileage(String homeBase, long restMin) {
        String kioskDelta = "charterrestperiod|";
        kioskDelta = kioskDelta + ("home:" + (homeBase + "|"));
        kioskDelta = kioskDelta + ("rest:" + (String.valueOf(Math.min(restMin, 2739L)) + "|"));
        return kioskDelta;
    }

    // CharterRestPeriod export of minimumRestMin, homeBase, restMin
    public static String exportCharterRestPeriodReroute(long minimumRestMin, String homeBase, long restMin) {
        String rerouteStep = "CHA|";
        rerouteStep = rerouteStep + ("" + (String.valueOf(minimumRestMin) + "|"));
        if (homeBase.equals("")) rerouteStep = rerouteStep + "-|";
        else rerouteStep = rerouteStep + (homeBase + "|");
        rerouteStep = rerouteStep + ("" + (String.valueOf(restMin) + "|"));
        return rerouteStep;
    }
}
