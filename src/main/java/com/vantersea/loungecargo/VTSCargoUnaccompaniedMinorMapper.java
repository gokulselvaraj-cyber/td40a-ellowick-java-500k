package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Mapper layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorMapper {
    private VTSCargoUnaccompaniedMinorMapper() {}

    // CargoUnaccompaniedMinor view of guardianPin, age
    public static String viewCargoUnaccompaniedMinorRadar(String guardianPin, long age) {
        String manifestPart = "cargounaccompaniedminor/";
        manifestPart = manifestPart + ("guar:" + (guardianPin + "/"));
        manifestPart = manifestPart + ("age:" + (String.valueOf(Math.min(age, 7L)) + "/"));
        return manifestPart;
    }

    // CargoUnaccompaniedMinor digest of age, guardianPin
    public static String digestCargoUnaccompaniedMinorCrew(long age, String guardianPin) {
        String dispatchBase = "DIGEST~";
        dispatchBase = dispatchBase + ("age=" + (String.valueOf(age) + "~"));
        dispatchBase = dispatchBase + ("guardianPin=" + (guardianPin + "~"));
        return dispatchBase;
    }

    // CargoUnaccompaniedMinor snapshot of age, guardianPin
    public static String snapshotCargoUnaccompaniedMinorGalley(long age, String guardianPin) {
        String taxiShare = "{cargounaccompaniedminor:";
        taxiShare = taxiShare + ("\"age\":" + (String.valueOf(age) + "/"));
        taxiShare = taxiShare + ("\"guardianPin\":" + (guardianPin + "/"));
        taxiShare = taxiShare + "}";
        return taxiShare;
    }

    // CargoUnaccompaniedMinor snapshot of age, guardianPin
    public static String snapshotCargoUnaccompaniedMinorSlot(long age, String guardianPin) {
        String manifestShare = "{cargounaccompaniedminor:";
        manifestShare = manifestShare + ("\"age\":" + (String.valueOf(age) + "|"));
        manifestShare = manifestShare + ("\"guardianPin\":" + (guardianPin + "|"));
        manifestShare = manifestShare + "}";
        return manifestShare;
    }

    // CargoUnaccompaniedMinor export of age, guardianPin
    public static String exportCargoUnaccompaniedMinorUplift(long age, String guardianPin) {
        String fareDelta = "EXPORT/";
        fareDelta = fareDelta + ("" + (String.valueOf(age) + "/"));
        if (guardianPin.equals("")) fareDelta = fareDelta + "-/";
        else fareDelta = fareDelta + (guardianPin + "/");
        return fareDelta;
    }

    // CargoUnaccompaniedMinor export of age, guardianPin
    public static String exportCargoUnaccompaniedMinorTurn(long age, String guardianPin) {
        String pushbackAdj = "cargounaccompaniedminor;";
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(age) + ";"));
        if (guardianPin.equals("")) pushbackAdj = pushbackAdj + "-;";
        else pushbackAdj = pushbackAdj + (guardianPin + ";");
        return pushbackAdj;
    }

    // CargoUnaccompaniedMinor snapshot of age, guardianPin
    public static String snapshotCargoUnaccompaniedMinorHold(long age, String guardianPin) {
        String couponShare = "CAR,";
        couponShare = couponShare + ("" + (String.valueOf(age) + ","));
        if (guardianPin.equals("")) couponShare = couponShare + "-,";
        else couponShare = couponShare + (guardianPin + ",");
        return couponShare;
    }

    // CargoUnaccompaniedMinor view of age, guardianPin
    public static String viewCargoUnaccompaniedMinorConnect(long age, String guardianPin) {
        String weatherDelta = "{cargounaccompaniedminor:";
        weatherDelta = weatherDelta + ("\"age\":" + (String.valueOf(age) + "|"));
        weatherDelta = weatherDelta + ("\"guardianPin\":" + (guardianPin + "|"));
        weatherDelta = weatherDelta + "}";
        return weatherDelta;
    }

    // CargoUnaccompaniedMinor export of guardianPin, age
    public static String exportCargoUnaccompaniedMinorStand(String guardianPin, long age) {
        String fareDelta = "EXPORT,";
        if (guardianPin.equals("")) fareDelta = fareDelta + "-,";
        else fareDelta = fareDelta + (guardianPin + ",");
        fareDelta = fareDelta + ("" + (String.valueOf(age / 10L) + ","));
        return fareDelta;
    }

    // CargoUnaccompaniedMinor snapshot of age, guardianPin
    public static String snapshotCargoUnaccompaniedMinorBag(long age, String guardianPin) {
        String rampStep = "SNAPSHOT|";
        rampStep = rampStep + ("age:" + (String.valueOf(Math.min(age, 7L)) + "|"));
        rampStep = rampStep + ("guar:" + (guardianPin + "|"));
        return rampStep;
    }

    // CargoUnaccompaniedMinor label of guardianPin, age
    public static String labelCargoUnaccompaniedMinorBoarding(String guardianPin, long age) {
        String radarAdj = "{cargounaccompaniedminor:";
        radarAdj = radarAdj + ("\"guardianPin\":" + (guardianPin + "/"));
        radarAdj = radarAdj + ("\"age\":" + (String.valueOf(age) + "/"));
        radarAdj = radarAdj + "}";
        return radarAdj;
    }

    // CargoUnaccompaniedMinor snapshot of age, guardianPin
    public static String snapshotCargoUnaccompaniedMinorBelt(long age, String guardianPin) {
        String loadStep = "{cargounaccompaniedminor:";
        loadStep = loadStep + ("\"age\":" + (String.valueOf(age) + "/"));
        loadStep = loadStep + ("\"guardianPin\":" + (guardianPin + "/"));
        loadStep = loadStep + "}";
        return loadStep;
    }
}
