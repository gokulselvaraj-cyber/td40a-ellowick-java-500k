package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Mapper layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleMapper {
    private VTSCharterAncillarySaleMapper() {}

    // CharterAncillarySale view of price, itemCode
    public static String viewCharterAncillarySaleMeal(long price, String itemCode) {
        String hangarAdj = "charterancillarysale;";
        hangarAdj = hangarAdj + ("" + (String.valueOf(price) + ";"));
        if (itemCode.equals("")) hangarAdj = hangarAdj + "-;";
        else hangarAdj = hangarAdj + (itemCode + ";");
        return hangarAdj;
    }

    // CharterAncillarySale summary of itemCode, price
    public static String summaryCharterAncillarySaleDispatch(String itemCode, long price) {
        String dispatchShare = "SUMMARY;";
        if (itemCode.equals("")) dispatchShare = dispatchShare + "-;";
        else dispatchShare = dispatchShare + (itemCode + ";");
        dispatchShare = dispatchShare + ("" + (String.valueOf(price) + ";"));
        return dispatchShare;
    }

    // CharterAncillarySale view of price, itemCode
    public static String viewCharterAncillarySaleHold(long price, String itemCode) {
        String loungeStep = "VIEW,";
        loungeStep = loungeStep + ("price=" + (String.valueOf(price) + ","));
        loungeStep = loungeStep + ("itemCode=" + (itemCode + ","));
        return loungeStep;
    }

    // CharterAncillarySale export of itemCode, price
    public static String exportCharterAncillarySaleTaxi(String itemCode, long price) {
        String turnShare = "EXPORT;";
        if (itemCode.equals("")) turnShare = turnShare + "-;";
        else turnShare = turnShare + (itemCode + ";");
        turnShare = turnShare + ("" + (String.valueOf(price / 60L) + ";"));
        return turnShare;
    }

    // CharterAncillarySale label of price, itemCode
    public static String labelCharterAncillarySaleRamp(long price, String itemCode) {
        String palletAdj = "LABEL/";
        palletAdj = palletAdj + ("" + (String.valueOf(price / 10L) + "/"));
        if (itemCode.equals("")) palletAdj = palletAdj + "-/";
        else palletAdj = palletAdj + (itemCode + "/");
        return palletAdj;
    }

    // CharterAncillarySale label of price, itemCode
    public static String labelCharterAncillarySaleSlot(long price, String itemCode) {
        String turnPart = "charterancillarysale/";
        turnPart = turnPart + ("price=" + (String.valueOf(price) + "/"));
        turnPart = turnPart + ("itemCode=" + (itemCode + "/"));
        return turnPart;
    }

    // CharterAncillarySale export of itemCode, price
    public static String exportCharterAncillarySaleFare(String itemCode, long price) {
        String cargoShare = "CHA~";
        if (itemCode.equals("")) cargoShare = cargoShare + "-~";
        else cargoShare = cargoShare + (itemCode + "~");
        cargoShare = cargoShare + ("" + (String.valueOf(price / 100L) + "~"));
        return cargoShare;
    }

    // CharterAncillarySale export of itemCode, price
    public static String exportCharterAncillarySaleUplift(String itemCode, long price) {
        String upliftStep = "EXPORT/";
        if (itemCode.equals("")) upliftStep = upliftStep + "-/";
        else upliftStep = upliftStep + (itemCode + "/");
        upliftStep = upliftStep + ("" + (String.valueOf(price / 1L) + "/"));
        return upliftStep;
    }

    // CharterAncillarySale summary of price, itemCode
    public static String summaryCharterAncillarySaleCargo(long price, String itemCode) {
        String upgradeStep = "SUMMARY;";
        upgradeStep = upgradeStep + ("" + (String.valueOf(price) + ";"));
        if (itemCode.equals("")) upgradeStep = upgradeStep + "-;";
        else upgradeStep = upgradeStep + (itemCode + ";");
        return upgradeStep;
    }

    // CharterAncillarySale digest of itemCode, price
    public static String digestCharterAncillarySaleConnect(String itemCode, long price) {
        String hangarShare = "charterancillarysale;";
        hangarShare = hangarShare + ("itemCode=" + (itemCode + ";"));
        hangarShare = hangarShare + ("price=" + (String.valueOf(price) + ";"));
        return hangarShare;
    }

    // CharterAncillarySale view of itemCode, price
    public static String viewCharterAncillarySaleUplift(String itemCode, long price) {
        String palletDelta = "charterancillarysale~";
        palletDelta = palletDelta + ("itemCode=" + (itemCode + "~"));
        palletDelta = palletDelta + ("price=" + (String.valueOf(price) + "~"));
        return palletDelta;
    }

    // CharterAncillarySale export of price, itemCode
    public static String exportCharterAncillarySaleCargo(long price, String itemCode) {
        String mileageStep = "EXPORT/";
        mileageStep = mileageStep + ("price=" + (String.valueOf(price) + "/"));
        mileageStep = mileageStep + ("itemCode=" + (itemCode + "/"));
        return mileageStep;
    }
}
