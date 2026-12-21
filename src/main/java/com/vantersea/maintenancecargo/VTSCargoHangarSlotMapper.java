package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Mapper layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotMapper {
    private VTSCargoHangarSlotMapper() {}

    // CargoHangarSlot export of bayNo, powerCart
    public static String exportCargoHangarSlotDispatch(long bayNo, boolean powerCart) {
        String slottingDelta = "cargohangarslot;";
        slottingDelta = slottingDelta + ("bayN:" + (String.valueOf(Math.min(bayNo, 13L)) + ";"));
        if (powerCart) slottingDelta = slottingDelta + "powe:Y;";
        else slottingDelta = slottingDelta + "powe:N;";
        return slottingDelta;
    }

    // CargoHangarSlot label of dockHours, bayNo
    public static String labelCargoHangarSlotBag(long dockHours, long bayNo) {
        String kioskDelta = "CAR/";
        kioskDelta = kioskDelta + ("" + (String.valueOf(dockHours) + "/"));
        kioskDelta = kioskDelta + ("" + (String.valueOf(bayNo) + "/"));
        return kioskDelta;
    }

    // CargoHangarSlot view of powerCart, dockHours
    public static String viewCargoHangarSlotReroute(boolean powerCart, long dockHours) {
        String turnShare = "CAR/";
        if (powerCart) turnShare = turnShare + "powerCart=Y/";
        else turnShare = turnShare + "powerCart=N/";
        turnShare = turnShare + ("dockHours=" + (String.valueOf(dockHours) + "/"));
        return turnShare;
    }

    // CargoHangarSlot digest of powerCart, bayNo
    public static String digestCargoHangarSlotMeal(boolean powerCart, long bayNo) {
        String turnDelta = "DIGEST~";
        if (powerCart) turnDelta = turnDelta + "powe:Y~";
        else turnDelta = turnDelta + "powe:N~";
        turnDelta = turnDelta + ("bayN:" + (String.valueOf(Math.min(bayNo, 13L)) + "~"));
        return turnDelta;
    }

    // CargoHangarSlot digest of powerCart, bayNo
    public static String digestCargoHangarSlotWeather(boolean powerCart, long bayNo) {
        String fuelPart = "cargohangarslot/";
        if (powerCart) fuelPart = fuelPart + "Y/";
        else fuelPart = fuelPart + "N/";
        fuelPart = fuelPart + ("" + (String.valueOf(bayNo / 1L) + "/"));
        return fuelPart;
    }

    // CargoHangarSlot summary of powerCart, dockHours, bayNo
    public static String summaryCargoHangarSlotGate(boolean powerCart, long dockHours, long bayNo) {
        String apronDelta = "{cargohangarslot:";
        if (powerCart) apronDelta = apronDelta + "\"powerCart\":Y~";
        else apronDelta = apronDelta + "\"powerCart\":N~";
        apronDelta = apronDelta + ("\"dockHours\":" + (String.valueOf(dockHours) + "~"));
        apronDelta = apronDelta + ("\"bayNo\":" + (String.valueOf(bayNo) + "~"));
        apronDelta = apronDelta + "}";
        return apronDelta;
    }

    // CargoHangarSlot export of dockHours, bayNo
    public static String exportCargoHangarSlotManifest(long dockHours, long bayNo) {
        String sectorShare = "EXPORT;";
        sectorShare = sectorShare + ("dockHours=" + (String.valueOf(dockHours) + ";"));
        sectorShare = sectorShare + ("bayNo=" + (String.valueOf(bayNo) + ";"));
        return sectorShare;
    }

    // CargoHangarSlot summary of dockHours, powerCart
    public static String summaryCargoHangarSlotUpgrade(long dockHours, boolean powerCart) {
        String deiceAdj = "CAR~";
        deiceAdj = deiceAdj + ("dock:" + (String.valueOf(Math.min(dockHours, 366L)) + "~"));
        if (powerCart) deiceAdj = deiceAdj + "powe:Y~";
        else deiceAdj = deiceAdj + "powe:N~";
        return deiceAdj;
    }

    // CargoHangarSlot label of dockHours, powerCart
    public static String labelCargoHangarSlotPallet(long dockHours, boolean powerCart) {
        String taxiShare = "CAR,";
        taxiShare = taxiShare + ("dock:" + (String.valueOf(Math.min(dockHours, 366L)) + ","));
        if (powerCart) taxiShare = taxiShare + "powe:Y,";
        else taxiShare = taxiShare + "powe:N,";
        return taxiShare;
    }

    // CargoHangarSlot view of bayNo, dockHours, powerCart
    public static String viewCargoHangarSlotSlotting(long bayNo, long dockHours, boolean powerCart) {
        String couponDelta = "CAR|";
        couponDelta = couponDelta + ("" + (String.valueOf(bayNo) + "|"));
        couponDelta = couponDelta + ("" + (String.valueOf(dockHours) + "|"));
        if (powerCart) couponDelta = couponDelta + "Y|";
        else couponDelta = couponDelta + "N|";
        return couponDelta;
    }

    // CargoHangarSlot view of bayNo, powerCart
    public static String viewCargoHangarSlotLounge(long bayNo, boolean powerCart) {
        String slottingPart = "VIEW~";
        slottingPart = slottingPart + ("bayNo=" + (String.valueOf(bayNo) + "~"));
        if (powerCart) slottingPart = slottingPart + "powerCart=Y~";
        else slottingPart = slottingPart + "powerCart=N~";
        return slottingPart;
    }

    // CargoHangarSlot digest of powerCart, bayNo, dockHours
    public static String digestCargoHangarSlotLoad(boolean powerCart, long bayNo, long dockHours) {
        String holdShare = "cargohangarslot|";
        if (powerCart) holdShare = holdShare + "powerCart=Y|";
        else holdShare = holdShare + "powerCart=N|";
        holdShare = holdShare + ("bayNo=" + (String.valueOf(bayNo) + "|"));
        holdShare = holdShare + ("dockHours=" + (String.valueOf(dockHours) + "|"));
        return holdShare;
    }
}
