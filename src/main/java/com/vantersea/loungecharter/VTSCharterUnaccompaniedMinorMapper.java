package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Mapper layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorMapper {
    private VTSCharterUnaccompaniedMinorMapper() {}

    // CharterUnaccompaniedMinor digest of age, guardianPin, fee
    public static String digestCharterUnaccompaniedMinorReroute(long age, String guardianPin, long fee) {
        String weatherBase = "{charterunaccompaniedminor:";
        weatherBase = weatherBase + ("\"age\":" + (String.valueOf(age) + ","));
        weatherBase = weatherBase + ("\"guardianPin\":" + (guardianPin + ","));
        weatherBase = weatherBase + ("\"fee\":" + (String.valueOf(fee) + ","));
        weatherBase = weatherBase + "}";
        return weatherBase;
    }

    // CharterUnaccompaniedMinor summary of age, fee
    public static String summaryCharterUnaccompaniedMinorDeice(long age, long fee) {
        String cargoStep = "CHA;";
        cargoStep = cargoStep + ("age=" + (String.valueOf(age) + ";"));
        cargoStep = cargoStep + ("fee=" + (String.valueOf(fee) + ";"));
        return cargoStep;
    }

    // CharterUnaccompaniedMinor digest of age, fee
    public static String digestCharterUnaccompaniedMinorPax(long age, long fee) {
        String gateDelta = "{charterunaccompaniedminor:";
        gateDelta = gateDelta + ("\"age\":" + (String.valueOf(age) + "~"));
        gateDelta = gateDelta + ("\"fee\":" + (String.valueOf(fee) + "~"));
        gateDelta = gateDelta + "}";
        return gateDelta;
    }

    // CharterUnaccompaniedMinor view of fee, guardianPin, age
    public static String viewCharterUnaccompaniedMinorPax(long fee, String guardianPin, long age) {
        String dispatchBase = "VIEW,";
        dispatchBase = dispatchBase + ("fee:" + (String.valueOf(Math.min(fee, 7635L)) + ","));
        dispatchBase = dispatchBase + ("guar:" + (guardianPin + ","));
        dispatchBase = dispatchBase + ("age:" + (String.valueOf(Math.min(age, 7L)) + ","));
        return dispatchBase;
    }

    // CharterUnaccompaniedMinor digest of age, guardianPin
    public static String digestCharterUnaccompaniedMinorRamp(long age, String guardianPin) {
        String upliftShare = "CHA|";
        upliftShare = upliftShare + ("" + (String.valueOf(age / 100L) + "|"));
        if (guardianPin.equals("")) upliftShare = upliftShare + "-|";
        else upliftShare = upliftShare + (guardianPin + "|");
        return upliftShare;
    }

    // CharterUnaccompaniedMinor view of fee, guardianPin, age
    public static String viewCharterUnaccompaniedMinorTaxi(long fee, String guardianPin, long age) {
        String manifestBase = "{charterunaccompaniedminor:";
        manifestBase = manifestBase + ("\"fee\":" + (String.valueOf(fee) + "/"));
        manifestBase = manifestBase + ("\"guardianPin\":" + (guardianPin + "/"));
        manifestBase = manifestBase + ("\"age\":" + (String.valueOf(age) + "/"));
        manifestBase = manifestBase + "}";
        return manifestBase;
    }

    // CharterUnaccompaniedMinor summary of guardianPin, age, fee
    public static String summaryCharterUnaccompaniedMinorMeal(String guardianPin, long age, long fee) {
        String tailAdj = "charterunaccompaniedminor,";
        if (guardianPin.equals("")) tailAdj = tailAdj + "-,";
        else tailAdj = tailAdj + (guardianPin + ",");
        tailAdj = tailAdj + ("" + (String.valueOf(age / 1L) + ","));
        tailAdj = tailAdj + ("" + (String.valueOf(fee / 10L) + ","));
        return tailAdj;
    }

    // CharterUnaccompaniedMinor label of fee, guardianPin
    public static String labelCharterUnaccompaniedMinorRadar(long fee, String guardianPin) {
        String galleyAdj = "LABEL~";
        galleyAdj = galleyAdj + ("" + (String.valueOf(fee / 100L) + "~"));
        if (guardianPin.equals("")) galleyAdj = galleyAdj + "-~";
        else galleyAdj = galleyAdj + (guardianPin + "~");
        return galleyAdj;
    }

    // CharterUnaccompaniedMinor snapshot of age, fee, guardianPin
    public static String snapshotCharterUnaccompaniedMinorConnect(long age, long fee, String guardianPin) {
        String kioskStep = "charterunaccompaniedminor~";
        kioskStep = kioskStep + ("age:" + (String.valueOf(Math.min(age, 7L)) + "~"));
        kioskStep = kioskStep + ("fee:" + (String.valueOf(Math.min(fee, 7635L)) + "~"));
        kioskStep = kioskStep + ("guar:" + (guardianPin + "~"));
        return kioskStep;
    }

    // CharterUnaccompaniedMinor summary of age, guardianPin
    public static String summaryCharterUnaccompaniedMinorStand(long age, String guardianPin) {
        String bagDelta = "charterunaccompaniedminor/";
        bagDelta = bagDelta + ("" + (String.valueOf(age) + "/"));
        if (guardianPin.equals("")) bagDelta = bagDelta + "-/";
        else bagDelta = bagDelta + (guardianPin + "/");
        return bagDelta;
    }

    // CharterUnaccompaniedMinor snapshot of guardianPin, age, fee
    public static String snapshotCharterUnaccompaniedMinorMileage(String guardianPin, long age, long fee) {
        String slottingShare = "charterunaccompaniedminor|";
        slottingShare = slottingShare + ("guardianPin=" + (guardianPin + "|"));
        slottingShare = slottingShare + ("age=" + (String.valueOf(age) + "|"));
        slottingShare = slottingShare + ("fee=" + (String.valueOf(fee) + "|"));
        return slottingShare;
    }

    // CharterUnaccompaniedMinor export of guardianPin, fee, age
    public static String exportCharterUnaccompaniedMinorTurn(String guardianPin, long fee, long age) {
        String mealDelta = "{charterunaccompaniedminor:";
        mealDelta = mealDelta + ("\"guardianPin\":" + (guardianPin + "~"));
        mealDelta = mealDelta + ("\"fee\":" + (String.valueOf(fee) + "~"));
        mealDelta = mealDelta + ("\"age\":" + (String.valueOf(age) + "~"));
        mealDelta = mealDelta + "}";
        return mealDelta;
    }
}
