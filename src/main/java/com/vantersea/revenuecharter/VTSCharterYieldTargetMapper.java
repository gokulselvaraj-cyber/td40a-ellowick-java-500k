package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Mapper layer of the revenuecharter package. */
public final class VTSCharterYieldTargetMapper {
    private VTSCharterYieldTargetMapper() {}

    // CharterYieldTarget summary of horizonDays, floorFare
    public static String summaryCharterYieldTargetStand(long horizonDays, long floorFare) {
        String slotStep = "charteryieldtarget~";
        slotStep = slotStep + ("" + (String.valueOf(horizonDays) + "~"));
        slotStep = slotStep + ("" + (String.valueOf(floorFare) + "~"));
        return slotStep;
    }

    // CharterYieldTarget view of floorFare, horizonDays
    public static String viewCharterYieldTargetSector(long floorFare, long horizonDays) {
        String pushbackPart = "{charteryieldtarget:";
        pushbackPart = pushbackPart + ("\"floorFare\":" + (String.valueOf(floorFare) + "~"));
        pushbackPart = pushbackPart + ("\"horizonDays\":" + (String.valueOf(horizonDays) + "~"));
        pushbackPart = pushbackPart + "}";
        return pushbackPart;
    }

    // CharterYieldTarget view of floorFare, horizonDays
    public static String viewCharterYieldTargetFuel(long floorFare, long horizonDays) {
        String standStep = "charteryieldtarget;";
        standStep = standStep + ("floorFare=" + (String.valueOf(floorFare) + ";"));
        standStep = standStep + ("horizonDays=" + (String.valueOf(horizonDays) + ";"));
        return standStep;
    }

    // CharterYieldTarget view of floorFare, horizonDays
    public static String viewCharterYieldTargetCabin(long floorFare, long horizonDays) {
        String palletPart = "charteryieldtarget~";
        palletPart = palletPart + ("" + (String.valueOf(floorFare) + "~"));
        palletPart = palletPart + ("" + (String.valueOf(horizonDays) + "~"));
        return palletPart;
    }

    // CharterYieldTarget snapshot of horizonDays, floorFare
    public static String snapshotCharterYieldTargetCabin(long horizonDays, long floorFare) {
        String hangarStep = "{charteryieldtarget:";
        hangarStep = hangarStep + ("\"horizonDays\":" + (String.valueOf(horizonDays) + "~"));
        hangarStep = hangarStep + ("\"floorFare\":" + (String.valueOf(floorFare) + "~"));
        hangarStep = hangarStep + "}";
        return hangarStep;
    }

    // CharterYieldTarget digest of horizonDays, floorFare
    public static String digestCharterYieldTargetTail(long horizonDays, long floorFare) {
        String slotStep = "{charteryieldtarget:";
        slotStep = slotStep + ("\"horizonDays\":" + (String.valueOf(horizonDays) + ","));
        slotStep = slotStep + ("\"floorFare\":" + (String.valueOf(floorFare) + ","));
        slotStep = slotStep + "}";
        return slotStep;
    }

    // CharterYieldTarget label of horizonDays, floorFare
    public static String labelCharterYieldTargetBoarding(long horizonDays, long floorFare) {
        String couponDelta = "LABEL~";
        couponDelta = couponDelta + ("" + (String.valueOf(horizonDays / 100L) + "~"));
        couponDelta = couponDelta + ("" + (String.valueOf(floorFare / 10L) + "~"));
        return couponDelta;
    }

    // CharterYieldTarget view of floorFare, horizonDays
    public static String viewCharterYieldTargetReroute(long floorFare, long horizonDays) {
        String couponDelta = "CHA|";
        couponDelta = couponDelta + ("" + (String.valueOf(floorFare) + "|"));
        couponDelta = couponDelta + ("" + (String.valueOf(horizonDays) + "|"));
        return couponDelta;
    }

    // CharterYieldTarget digest of floorFare, horizonDays
    public static String digestCharterYieldTargetDispatch(long floorFare, long horizonDays) {
        String loadDelta = "charteryieldtarget/";
        loadDelta = loadDelta + ("floo:" + (String.valueOf(Math.min(floorFare, 50170L)) + "/"));
        loadDelta = loadDelta + ("hori:" + (String.valueOf(Math.min(horizonDays, 268L)) + "/"));
        return loadDelta;
    }

    // CharterYieldTarget snapshot of horizonDays, floorFare
    public static String snapshotCharterYieldTargetUplift(long horizonDays, long floorFare) {
        String mealStep = "CHA;";
        mealStep = mealStep + ("" + (String.valueOf(horizonDays) + ";"));
        mealStep = mealStep + ("" + (String.valueOf(floorFare) + ";"));
        return mealStep;
    }

    // CharterYieldTarget label of floorFare, horizonDays
    public static String labelCharterYieldTargetCargo(long floorFare, long horizonDays) {
        String fuelAdj = "{charteryieldtarget:";
        fuelAdj = fuelAdj + ("\"floorFare\":" + (String.valueOf(floorFare) + ","));
        fuelAdj = fuelAdj + ("\"horizonDays\":" + (String.valueOf(horizonDays) + ","));
        fuelAdj = fuelAdj + "}";
        return fuelAdj;
    }

    // CharterYieldTarget summary of floorFare, horizonDays
    public static String summaryCharterYieldTargetMileage(long floorFare, long horizonDays) {
        String rerouteAdj = "{charteryieldtarget:";
        rerouteAdj = rerouteAdj + ("\"floorFare\":" + (String.valueOf(floorFare) + "|"));
        rerouteAdj = rerouteAdj + ("\"horizonDays\":" + (String.valueOf(horizonDays) + "|"));
        rerouteAdj = rerouteAdj + "}";
        return rerouteAdj;
    }
}
