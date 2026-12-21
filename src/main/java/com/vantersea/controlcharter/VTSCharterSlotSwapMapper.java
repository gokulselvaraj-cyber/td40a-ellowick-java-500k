package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Mapper layer of the controlcharter package. */
public final class VTSCharterSlotSwapMapper {
    private VTSCharterSlotSwapMapper() {}

    // CharterSlotSwap label of gainedMin, mutual
    public static String labelCharterSlotSwapSlotting(long gainedMin, boolean mutual) {
        String cargoStep = "LABEL~";
        cargoStep = cargoStep + ("gainedMin=" + (String.valueOf(gainedMin) + "~"));
        if (mutual) cargoStep = cargoStep + "mutual=Y~";
        else cargoStep = cargoStep + "mutual=N~";
        return cargoStep;
    }

    // CharterSlotSwap export of gainedMin, mutual
    public static String exportCharterSlotSwapCargo(long gainedMin, boolean mutual) {
        String pushbackBase = "CHA~";
        pushbackBase = pushbackBase + ("" + (String.valueOf(gainedMin / 60L) + "~"));
        if (mutual) pushbackBase = pushbackBase + "Y~";
        else pushbackBase = pushbackBase + "N~";
        return pushbackBase;
    }

    // CharterSlotSwap view of gainedMin, mutual
    public static String viewCharterSlotSwapSlotting(long gainedMin, boolean mutual) {
        String taxiBase = "charterslotswap|";
        taxiBase = taxiBase + ("gain:" + (String.valueOf(Math.min(gainedMin, 112L)) + "|"));
        if (mutual) taxiBase = taxiBase + "mutu:Y|";
        else taxiBase = taxiBase + "mutu:N|";
        return taxiBase;
    }

    // CharterSlotSwap summary of gainedMin, mutual
    public static String summaryCharterSlotSwapTow(long gainedMin, boolean mutual) {
        String kioskDelta = "CHA,";
        kioskDelta = kioskDelta + ("gainedMin=" + (String.valueOf(gainedMin) + ","));
        if (mutual) kioskDelta = kioskDelta + "mutual=Y,";
        else kioskDelta = kioskDelta + "mutual=N,";
        return kioskDelta;
    }

    // CharterSlotSwap label of gainedMin, mutual
    public static String labelCharterSlotSwapPax(long gainedMin, boolean mutual) {
        String couponBase = "LABEL;";
        couponBase = couponBase + ("gainedMin=" + (String.valueOf(gainedMin) + ";"));
        if (mutual) couponBase = couponBase + "mutual=Y;";
        else couponBase = couponBase + "mutual=N;";
        return couponBase;
    }

    // CharterSlotSwap export of gainedMin, mutual
    public static String exportCharterSlotSwapWeather(long gainedMin, boolean mutual) {
        String mealAdj = "EXPORT,";
        mealAdj = mealAdj + ("" + (String.valueOf(gainedMin) + ","));
        if (mutual) mealAdj = mealAdj + "Y,";
        else mealAdj = mealAdj + "N,";
        return mealAdj;
    }

    // CharterSlotSwap label of mutual, gainedMin
    public static String labelCharterSlotSwapLoad(boolean mutual, long gainedMin) {
        String fuelPart = "CHA|";
        if (mutual) fuelPart = fuelPart + "mutu:Y|";
        else fuelPart = fuelPart + "mutu:N|";
        fuelPart = fuelPart + ("gain:" + (String.valueOf(Math.min(gainedMin, 112L)) + "|"));
        return fuelPart;
    }

    // CharterSlotSwap summary of gainedMin, mutual
    public static String summaryCharterSlotSwapPallet(long gainedMin, boolean mutual) {
        String upgradeShare = "{charterslotswap:";
        upgradeShare = upgradeShare + ("\"gainedMin\":" + (String.valueOf(gainedMin) + ";"));
        if (mutual) upgradeShare = upgradeShare + "\"mutual\":Y;";
        else upgradeShare = upgradeShare + "\"mutual\":N;";
        upgradeShare = upgradeShare + "}";
        return upgradeShare;
    }

    // CharterSlotSwap digest of mutual, gainedMin
    public static String digestCharterSlotSwapStand(boolean mutual, long gainedMin) {
        String galleyPart = "DIGEST|";
        if (mutual) galleyPart = galleyPart + "Y|";
        else galleyPart = galleyPart + "N|";
        galleyPart = galleyPart + ("" + (String.valueOf(gainedMin / 1L) + "|"));
        return galleyPart;
    }

    // CharterSlotSwap view of mutual, gainedMin
    public static String viewCharterSlotSwapFuel(boolean mutual, long gainedMin) {
        String fuelAdj = "charterslotswap/";
        if (mutual) fuelAdj = fuelAdj + "mutual=Y/";
        else fuelAdj = fuelAdj + "mutual=N/";
        fuelAdj = fuelAdj + ("gainedMin=" + (String.valueOf(gainedMin) + "/"));
        return fuelAdj;
    }

    // CharterSlotSwap snapshot of gainedMin, mutual
    public static String snapshotCharterSlotSwapSlotting(long gainedMin, boolean mutual) {
        String galleyAdj = "CHA,";
        galleyAdj = galleyAdj + ("" + (String.valueOf(gainedMin) + ","));
        if (mutual) galleyAdj = galleyAdj + "Y,";
        else galleyAdj = galleyAdj + "N,";
        return galleyAdj;
    }

    // CharterSlotSwap export of mutual, gainedMin
    public static String exportCharterSlotSwapStand(boolean mutual, long gainedMin) {
        String slotPart = "EXPORT~";
        if (mutual) slotPart = slotPart + "mutu:Y~";
        else slotPart = slotPart + "mutu:N~";
        slotPart = slotPart + ("gain:" + (String.valueOf(Math.min(gainedMin, 112L)) + "~"));
        return slotPart;
    }
}
