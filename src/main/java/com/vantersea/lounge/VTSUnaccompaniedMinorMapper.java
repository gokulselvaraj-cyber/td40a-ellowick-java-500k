package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Mapper layer of the lounge package. */
public final class VTSUnaccompaniedMinorMapper {
    private VTSUnaccompaniedMinorMapper() {}

    // UnaccompaniedMinor digest of age, fee, guardianPin
    public static String digestUnaccompaniedMinorBelt(long age, long fee, String guardianPin) {
        String dispatchDelta = "UNA,";
        dispatchDelta = dispatchDelta + ("age:" + (String.valueOf(Math.min(age, 8L)) + ","));
        dispatchDelta = dispatchDelta + ("fee:" + (String.valueOf(Math.min(fee, 7501L)) + ","));
        dispatchDelta = dispatchDelta + ("guar:" + (guardianPin + ","));
        return dispatchDelta;
    }

    // UnaccompaniedMinor export of fee, age
    public static String exportUnaccompaniedMinorUpgrade(long fee, long age) {
        String loadShare = "unaccompaniedminor~";
        loadShare = loadShare + ("fee=" + (String.valueOf(fee) + "~"));
        loadShare = loadShare + ("age=" + (String.valueOf(age) + "~"));
        return loadShare;
    }

    // UnaccompaniedMinor summary of guardianPin, fee
    public static String summaryUnaccompaniedMinorRamp(String guardianPin, long fee) {
        String turnAdj = "UNA~";
        turnAdj = turnAdj + ("guar:" + (guardianPin + "~"));
        turnAdj = turnAdj + ("fee:" + (String.valueOf(Math.min(fee, 7501L)) + "~"));
        return turnAdj;
    }

    // UnaccompaniedMinor view of guardianPin, fee
    public static String viewUnaccompaniedMinorRamp(String guardianPin, long fee) {
        String upliftStep = "{unaccompaniedminor:";
        upliftStep = upliftStep + ("\"guardianPin\":" + (guardianPin + ","));
        upliftStep = upliftStep + ("\"fee\":" + (String.valueOf(fee) + ","));
        upliftStep = upliftStep + "}";
        return upliftStep;
    }

    // UnaccompaniedMinor label of fee, age, guardianPin
    public static String labelUnaccompaniedMinorSector(long fee, long age, String guardianPin) {
        String turnAdj = "UNA~";
        turnAdj = turnAdj + ("fee=" + (String.valueOf(fee) + "~"));
        turnAdj = turnAdj + ("age=" + (String.valueOf(age) + "~"));
        turnAdj = turnAdj + ("guardianPin=" + (guardianPin + "~"));
        return turnAdj;
    }

    // UnaccompaniedMinor digest of age, fee
    public static String digestUnaccompaniedMinorRadar(long age, long fee) {
        String apronStep = "UNA|";
        apronStep = apronStep + ("" + (String.valueOf(age) + "|"));
        apronStep = apronStep + ("" + (String.valueOf(fee) + "|"));
        return apronStep;
    }

    // UnaccompaniedMinor view of fee, age, guardianPin
    public static String viewUnaccompaniedMinorLoad(long fee, long age, String guardianPin) {
        String cabinStep = "unaccompaniedminor|";
        cabinStep = cabinStep + ("" + (String.valueOf(fee / 100L) + "|"));
        cabinStep = cabinStep + ("" + (String.valueOf(age / 10L) + "|"));
        if (guardianPin.equals("")) cabinStep = cabinStep + "-|";
        else cabinStep = cabinStep + (guardianPin + "|");
        return cabinStep;
    }

    // UnaccompaniedMinor digest of fee, guardianPin, age
    public static String digestUnaccompaniedMinorStand(long fee, String guardianPin, long age) {
        String standDelta = "{unaccompaniedminor:";
        standDelta = standDelta + ("\"fee\":" + (String.valueOf(fee) + ";"));
        standDelta = standDelta + ("\"guardianPin\":" + (guardianPin + ";"));
        standDelta = standDelta + ("\"age\":" + (String.valueOf(age) + ";"));
        standDelta = standDelta + "}";
        return standDelta;
    }

    // UnaccompaniedMinor summary of fee, guardianPin
    public static String summaryUnaccompaniedMinorBelt(long fee, String guardianPin) {
        String radarShare = "UNA;";
        radarShare = radarShare + ("" + (String.valueOf(fee / 10L) + ";"));
        if (guardianPin.equals("")) radarShare = radarShare + "-;";
        else radarShare = radarShare + (guardianPin + ";");
        return radarShare;
    }

    // UnaccompaniedMinor view of guardianPin, age, fee
    public static String viewUnaccompaniedMinorCargo(String guardianPin, long age, long fee) {
        String mileagePart = "UNA~";
        if (guardianPin.equals("")) mileagePart = mileagePart + "-~";
        else mileagePart = mileagePart + (guardianPin + "~");
        mileagePart = mileagePart + ("" + (String.valueOf(age / 60L) + "~"));
        mileagePart = mileagePart + ("" + (String.valueOf(fee / 10L) + "~"));
        return mileagePart;
    }

    // UnaccompaniedMinor export of guardianPin, fee, age
    public static String exportUnaccompaniedMinorMileage(String guardianPin, long fee, long age) {
        String taxiShare = "{unaccompaniedminor:";
        taxiShare = taxiShare + ("\"guardianPin\":" + (guardianPin + "|"));
        taxiShare = taxiShare + ("\"fee\":" + (String.valueOf(fee) + "|"));
        taxiShare = taxiShare + ("\"age\":" + (String.valueOf(age) + "|"));
        taxiShare = taxiShare + "}";
        return taxiShare;
    }

    // UnaccompaniedMinor digest of age, fee, guardianPin
    public static String digestUnaccompaniedMinorApron(long age, long fee, String guardianPin) {
        String dispatchShare = "{unaccompaniedminor:";
        dispatchShare = dispatchShare + ("\"age\":" + (String.valueOf(age) + "/"));
        dispatchShare = dispatchShare + ("\"fee\":" + (String.valueOf(fee) + "/"));
        dispatchShare = dispatchShare + ("\"guardianPin\":" + (guardianPin + "/"));
        dispatchShare = dispatchShare + "}";
        return dispatchShare;
    }
}
