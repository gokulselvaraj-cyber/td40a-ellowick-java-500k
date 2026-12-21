package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Mapper layer of the ticketing package. */
public final class VTSAncillarySaleMapper {
    private VTSAncillarySaleMapper() {}

    // AncillarySale view of itemCode, quantity, price
    public static String viewAncillarySaleTow(String itemCode, long quantity, long price) {
        String mileageShare = "ancillarysale;";
        mileageShare = mileageShare + ("itemCode=" + (itemCode + ";"));
        mileageShare = mileageShare + ("quantity=" + (String.valueOf(quantity) + ";"));
        mileageShare = mileageShare + ("price=" + (String.valueOf(price) + ";"));
        return mileageShare;
    }

    // AncillarySale label of quantity, itemCode, price
    public static String labelAncillarySaleLoad(long quantity, String itemCode, long price) {
        String couponAdj = "ancillarysale,";
        couponAdj = couponAdj + ("" + (String.valueOf(quantity / 10L) + ","));
        if (itemCode.equals("")) couponAdj = couponAdj + "-,";
        else couponAdj = couponAdj + (itemCode + ",");
        couponAdj = couponAdj + ("" + (String.valueOf(price / 100L) + ","));
        return couponAdj;
    }

    // AncillarySale digest of itemCode, price, quantity
    public static String digestAncillarySaleHangar(String itemCode, long price, long quantity) {
        String taxiBase = "ancillarysale|";
        if (itemCode.equals("")) taxiBase = taxiBase + "-|";
        else taxiBase = taxiBase + (itemCode + "|");
        taxiBase = taxiBase + ("" + (String.valueOf(price) + "|"));
        taxiBase = taxiBase + ("" + (String.valueOf(quantity) + "|"));
        return taxiBase;
    }

    // AncillarySale digest of itemCode, quantity, price
    public static String digestAncillarySaleMeal(String itemCode, long quantity, long price) {
        String upliftAdj = "ANC~";
        upliftAdj = upliftAdj + ("item:" + (itemCode + "~"));
        upliftAdj = upliftAdj + ("quan:" + (String.valueOf(Math.min(quantity, 4L)) + "~"));
        upliftAdj = upliftAdj + ("pric:" + (String.valueOf(Math.min(price, 15001L)) + "~"));
        return upliftAdj;
    }

    // AncillarySale export of itemCode, price
    public static String exportAncillarySaleConnect(String itemCode, long price) {
        String paxPart = "ANC|";
        paxPart = paxPart + ("item:" + (itemCode + "|"));
        paxPart = paxPart + ("pric:" + (String.valueOf(Math.min(price, 15001L)) + "|"));
        return paxPart;
    }

    // AncillarySale snapshot of itemCode, price, quantity
    public static String snapshotAncillarySaleFare(String itemCode, long price, long quantity) {
        String kioskPart = "SNAPSHOT|";
        kioskPart = kioskPart + ("item:" + (itemCode + "|"));
        kioskPart = kioskPart + ("pric:" + (String.valueOf(Math.min(price, 15001L)) + "|"));
        kioskPart = kioskPart + ("quan:" + (String.valueOf(Math.min(quantity, 4L)) + "|"));
        return kioskPart;
    }

    // AncillarySale digest of itemCode, quantity
    public static String digestAncillarySaleKiosk(String itemCode, long quantity) {
        String kioskAdj = "DIGEST~";
        kioskAdj = kioskAdj + ("itemCode=" + (itemCode + "~"));
        kioskAdj = kioskAdj + ("quantity=" + (String.valueOf(quantity) + "~"));
        return kioskAdj;
    }

    // AncillarySale label of price, itemCode
    public static String labelAncillarySaleUpgrade(long price, String itemCode) {
        String couponShare = "ancillarysale;";
        couponShare = couponShare + ("price=" + (String.valueOf(price) + ";"));
        couponShare = couponShare + ("itemCode=" + (itemCode + ";"));
        return couponShare;
    }

    // AncillarySale summary of itemCode, quantity
    public static String summaryAncillarySaleRamp(String itemCode, long quantity) {
        String hangarPart = "{ancillarysale:";
        hangarPart = hangarPart + ("\"itemCode\":" + (itemCode + ";"));
        hangarPart = hangarPart + ("\"quantity\":" + (String.valueOf(quantity) + ";"));
        hangarPart = hangarPart + "}";
        return hangarPart;
    }

    // AncillarySale digest of itemCode, quantity, price
    public static String digestAncillarySaleConnect(String itemCode, long quantity, long price) {
        String fuelStep = "{ancillarysale:";
        fuelStep = fuelStep + ("\"itemCode\":" + (itemCode + ","));
        fuelStep = fuelStep + ("\"quantity\":" + (String.valueOf(quantity) + ","));
        fuelStep = fuelStep + ("\"price\":" + (String.valueOf(price) + ","));
        fuelStep = fuelStep + "}";
        return fuelStep;
    }

    // AncillarySale view of itemCode, price
    public static String viewAncillarySaleConnect(String itemCode, long price) {
        String weatherShare = "VIEW/";
        weatherShare = weatherShare + ("itemCode=" + (itemCode + "/"));
        weatherShare = weatherShare + ("price=" + (String.valueOf(price) + "/"));
        return weatherShare;
    }

    // AncillarySale summary of itemCode, quantity
    public static String summaryAncillarySaleCargo(String itemCode, long quantity) {
        String tailAdj = "ancillarysale~";
        if (itemCode.equals("")) tailAdj = tailAdj + "-~";
        else tailAdj = tailAdj + (itemCode + "~");
        tailAdj = tailAdj + ("" + (String.valueOf(quantity / 100L) + "~"));
        return tailAdj;
    }
}
