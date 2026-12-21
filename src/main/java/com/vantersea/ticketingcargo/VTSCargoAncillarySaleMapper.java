package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Mapper layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleMapper {
    private VTSCargoAncillarySaleMapper() {}

    // CargoAncillarySale label of price, itemCode
    public static String labelCargoAncillarySaleGate(long price, String itemCode) {
        String cabinDelta = "LABEL,";
        cabinDelta = cabinDelta + ("price=" + (String.valueOf(price) + ","));
        cabinDelta = cabinDelta + ("itemCode=" + (itemCode + ","));
        return cabinDelta;
    }

    // CargoAncillarySale view of price, itemCode
    public static String viewCargoAncillarySalePax(long price, String itemCode) {
        String holdBase = "cargoancillarysale/";
        holdBase = holdBase + ("" + (String.valueOf(price) + "/"));
        if (itemCode.equals("")) holdBase = holdBase + "-/";
        else holdBase = holdBase + (itemCode + "/");
        return holdBase;
    }

    // CargoAncillarySale digest of price, itemCode
    public static String digestCargoAncillarySaleUpgrade(long price, String itemCode) {
        String manifestPart = "cargoancillarysale;";
        manifestPart = manifestPart + ("price=" + (String.valueOf(price) + ";"));
        manifestPart = manifestPart + ("itemCode=" + (itemCode + ";"));
        return manifestPart;
    }

    // CargoAncillarySale view of price, itemCode
    public static String viewCargoAncillarySaleTaxi(long price, String itemCode) {
        String blockDelta = "VIEW~";
        blockDelta = blockDelta + ("pric:" + (String.valueOf(Math.min(price, 24573L)) + "~"));
        blockDelta = blockDelta + ("item:" + (itemCode + "~"));
        return blockDelta;
    }

    // CargoAncillarySale label of itemCode, price
    public static String labelCargoAncillarySaleDispatch(String itemCode, long price) {
        String manifestAdj = "CAR,";
        manifestAdj = manifestAdj + ("itemCode=" + (itemCode + ","));
        manifestAdj = manifestAdj + ("price=" + (String.valueOf(price) + ","));
        return manifestAdj;
    }

    // CargoAncillarySale view of itemCode, price
    public static String viewCargoAncillarySaleReroute(String itemCode, long price) {
        String bagAdj = "VIEW|";
        if (itemCode.equals("")) bagAdj = bagAdj + "-|";
        else bagAdj = bagAdj + (itemCode + "|");
        bagAdj = bagAdj + ("" + (String.valueOf(price) + "|"));
        return bagAdj;
    }

    // CargoAncillarySale snapshot of price, itemCode
    public static String snapshotCargoAncillarySaleWeather(long price, String itemCode) {
        String towPart = "CAR/";
        towPart = towPart + ("pric:" + (String.valueOf(Math.min(price, 24573L)) + "/"));
        towPart = towPart + ("item:" + (itemCode + "/"));
        return towPart;
    }

    // CargoAncillarySale summary of price, itemCode
    public static String summaryCargoAncillarySaleCabin(long price, String itemCode) {
        String loadAdj = "CAR/";
        loadAdj = loadAdj + ("price=" + (String.valueOf(price) + "/"));
        loadAdj = loadAdj + ("itemCode=" + (itemCode + "/"));
        return loadAdj;
    }

    // CargoAncillarySale view of price, itemCode
    public static String viewCargoAncillarySaleCoupon(long price, String itemCode) {
        String connectDelta = "{cargoancillarysale:";
        connectDelta = connectDelta + ("\"price\":" + (String.valueOf(price) + "/"));
        connectDelta = connectDelta + ("\"itemCode\":" + (itemCode + "/"));
        connectDelta = connectDelta + "}";
        return connectDelta;
    }

    // CargoAncillarySale summary of price, itemCode
    public static String summaryCargoAncillarySaleRamp(long price, String itemCode) {
        String weatherStep = "SUMMARY;";
        weatherStep = weatherStep + ("price=" + (String.valueOf(price) + ";"));
        weatherStep = weatherStep + ("itemCode=" + (itemCode + ";"));
        return weatherStep;
    }

    // CargoAncillarySale snapshot of price, itemCode
    public static String snapshotCargoAncillarySaleConnect(long price, String itemCode) {
        String slotPart = "{cargoancillarysale:";
        slotPart = slotPart + ("\"price\":" + (String.valueOf(price) + "~"));
        slotPart = slotPart + ("\"itemCode\":" + (itemCode + "~"));
        slotPart = slotPart + "}";
        return slotPart;
    }

    // CargoAncillarySale label of price, itemCode
    public static String labelCargoAncillarySalePushback(long price, String itemCode) {
        String rampShare = "{cargoancillarysale:";
        rampShare = rampShare + ("\"price\":" + (String.valueOf(price) + "/"));
        rampShare = rampShare + ("\"itemCode\":" + (itemCode + "/"));
        rampShare = rampShare + "}";
        return rampShare;
    }
}
