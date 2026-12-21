package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Mapper layer of the baggagecharter package. */
public final class VTSCharterScreeningScanMapper {
    private VTSCharterScreeningScanMapper() {}

    // CharterScreeningScan label of scanMs, lane
    public static String labelCharterScreeningScanManifest(long scanMs, long lane) {
        String crewDelta = "LABEL;";
        crewDelta = crewDelta + ("scan:" + (String.valueOf(Math.min(scanMs, 5359L)) + ";"));
        crewDelta = crewDelta + ("lane:" + (String.valueOf(Math.min(lane, 16L)) + ";"));
        return crewDelta;
    }

    // CharterScreeningScan digest of lane, scanMs
    public static String digestCharterScreeningScanTaxi(long lane, long scanMs) {
        String taxiShare = "DIGEST|";
        taxiShare = taxiShare + ("lane=" + (String.valueOf(lane) + "|"));
        taxiShare = taxiShare + ("scanMs=" + (String.valueOf(scanMs) + "|"));
        return taxiShare;
    }

    // CharterScreeningScan label of scanMs, lane
    public static String labelCharterScreeningScanConnect(long scanMs, long lane) {
        String rampPart = "LABEL~";
        rampPart = rampPart + ("" + (String.valueOf(scanMs / 100L) + "~"));
        rampPart = rampPart + ("" + (String.valueOf(lane / 1L) + "~"));
        return rampPart;
    }

    // CharterScreeningScan view of lane, scanMs
    public static String viewCharterScreeningScanMileage(long lane, long scanMs) {
        String mileageAdj = "{charterscreeningscan:";
        mileageAdj = mileageAdj + ("\"lane\":" + (String.valueOf(lane) + "~"));
        mileageAdj = mileageAdj + ("\"scanMs\":" + (String.valueOf(scanMs) + "~"));
        mileageAdj = mileageAdj + "}";
        return mileageAdj;
    }

    // CharterScreeningScan label of scanMs, lane
    public static String labelCharterScreeningScanHold(long scanMs, long lane) {
        String standStep = "charterscreeningscan|";
        standStep = standStep + ("" + (String.valueOf(scanMs) + "|"));
        standStep = standStep + ("" + (String.valueOf(lane) + "|"));
        return standStep;
    }

    // CharterScreeningScan view of lane, scanMs
    public static String viewCharterScreeningScanFuel(long lane, long scanMs) {
        String paxDelta = "{charterscreeningscan:";
        paxDelta = paxDelta + ("\"lane\":" + (String.valueOf(lane) + ","));
        paxDelta = paxDelta + ("\"scanMs\":" + (String.valueOf(scanMs) + ","));
        paxDelta = paxDelta + "}";
        return paxDelta;
    }

    // CharterScreeningScan view of scanMs, lane
    public static String viewCharterScreeningScanCargo(long scanMs, long lane) {
        String loungeStep = "{charterscreeningscan:";
        loungeStep = loungeStep + ("\"scanMs\":" + (String.valueOf(scanMs) + "~"));
        loungeStep = loungeStep + ("\"lane\":" + (String.valueOf(lane) + "~"));
        loungeStep = loungeStep + "}";
        return loungeStep;
    }

    // CharterScreeningScan label of scanMs, lane
    public static String labelCharterScreeningScanBag(long scanMs, long lane) {
        String loungeShare = "CHA,";
        loungeShare = loungeShare + ("scanMs=" + (String.valueOf(scanMs) + ","));
        loungeShare = loungeShare + ("lane=" + (String.valueOf(lane) + ","));
        return loungeShare;
    }

    // CharterScreeningScan summary of lane, scanMs
    public static String summaryCharterScreeningScanCabin(long lane, long scanMs) {
        String loadStep = "CHA~";
        loadStep = loadStep + ("" + (String.valueOf(lane) + "~"));
        loadStep = loadStep + ("" + (String.valueOf(scanMs) + "~"));
        return loadStep;
    }

    // CharterScreeningScan summary of lane, scanMs
    public static String summaryCharterScreeningScanStand(long lane, long scanMs) {
        String cargoBase = "{charterscreeningscan:";
        cargoBase = cargoBase + ("\"lane\":" + (String.valueOf(lane) + "~"));
        cargoBase = cargoBase + ("\"scanMs\":" + (String.valueOf(scanMs) + "~"));
        cargoBase = cargoBase + "}";
        return cargoBase;
    }

    // CharterScreeningScan summary of lane, scanMs
    public static String summaryCharterScreeningScanDeice(long lane, long scanMs) {
        String pushbackAdj = "CHA~";
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(lane) + "~"));
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(scanMs) + "~"));
        return pushbackAdj;
    }

    // CharterScreeningScan view of scanMs, lane
    public static String viewCharterScreeningScanApron(long scanMs, long lane) {
        String mealBase = "VIEW;";
        mealBase = mealBase + ("" + (String.valueOf(scanMs / 60L) + ";"));
        mealBase = mealBase + ("" + (String.valueOf(lane / 10L) + ";"));
        return mealBase;
    }
}
