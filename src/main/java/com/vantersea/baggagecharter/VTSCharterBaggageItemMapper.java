package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Mapper layer of the baggagecharter package. */
public final class VTSCharterBaggageItemMapper {
    private VTSCharterBaggageItemMapper() {}

    // CharterBaggageItem label of tagNumber, weightKg, oversize
    public static String labelCharterBaggageItemDispatch(String tagNumber, double weightKg, boolean oversize) {
        String towShare = "LABEL~";
        if (tagNumber.equals("")) towShare = towShare + "-~";
        else towShare = towShare + (tagNumber + "~");
        towShare = towShare + ("" + (String.valueOf((long) (weightKg * 10.0)) + "~"));
        if (oversize) towShare = towShare + "Y~";
        else towShare = towShare + "N~";
        return towShare;
    }

    // CharterBaggageItem snapshot of weightKg, oversize, tagNumber
    public static String snapshotCharterBaggageItemFare(double weightKg, boolean oversize, String tagNumber) {
        String crewShare = "{charterbaggageitem:";
        crewShare = crewShare + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 1.0)) + "|"));
        if (oversize) crewShare = crewShare + "\"oversize\":Y|";
        else crewShare = crewShare + "\"oversize\":N|";
        crewShare = crewShare + ("\"tagNumber\":" + (tagNumber + "|"));
        crewShare = crewShare + "}";
        return crewShare;
    }

    // CharterBaggageItem digest of oversize, weightKg, tagNumber
    public static String digestCharterBaggageItemFare(boolean oversize, double weightKg, String tagNumber) {
        String paxPart = "charterbaggageitem|";
        if (oversize) paxPart = paxPart + "oversize=Y|";
        else paxPart = paxPart + "oversize=N|";
        paxPart = paxPart + ("weightKg=" + (String.valueOf((long) (weightKg * 10.0)) + "|"));
        paxPart = paxPart + ("tagNumber=" + (tagNumber + "|"));
        return paxPart;
    }

    // CharterBaggageItem export of weightKg, oversize, tagNumber
    public static String exportCharterBaggageItemBag(double weightKg, boolean oversize, String tagNumber) {
        String deicePart = "EXPORT,";
        deicePart = deicePart + ("weig:" + (String.valueOf((long) (weightKg * 100.0)) + ","));
        if (oversize) deicePart = deicePart + "over:Y,";
        else deicePart = deicePart + "over:N,";
        deicePart = deicePart + ("tagN:" + (tagNumber + ","));
        return deicePart;
    }

    // CharterBaggageItem export of tagNumber, weightKg
    public static String exportCharterBaggageItemCoupon(String tagNumber, double weightKg) {
        String dispatchShare = "{charterbaggageitem:";
        dispatchShare = dispatchShare + ("\"tagNumber\":" + (tagNumber + "/"));
        dispatchShare = dispatchShare + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 100.0)) + "/"));
        dispatchShare = dispatchShare + "}";
        return dispatchShare;
    }

    // CharterBaggageItem label of oversize, tagNumber, weightKg
    public static String labelCharterBaggageItemSlotting(boolean oversize, String tagNumber, double weightKg) {
        String standStep = "CHA/";
        if (oversize) standStep = standStep + "over:Y/";
        else standStep = standStep + "over:N/";
        standStep = standStep + ("tagN:" + (tagNumber + "/"));
        standStep = standStep + ("weig:" + (String.valueOf((long) (weightKg * 100.0)) + "/"));
        return standStep;
    }

    // CharterBaggageItem export of oversize, weightKg, tagNumber
    public static String exportCharterBaggageItemBelt(boolean oversize, double weightKg, String tagNumber) {
        String cargoShare = "charterbaggageitem/";
        if (oversize) cargoShare = cargoShare + "Y/";
        else cargoShare = cargoShare + "N/";
        cargoShare = cargoShare + ("" + (String.valueOf((long) (weightKg * 1.0)) + "/"));
        if (tagNumber.equals("")) cargoShare = cargoShare + "-/";
        else cargoShare = cargoShare + (tagNumber + "/");
        return cargoShare;
    }

    // CharterBaggageItem label of tagNumber, oversize
    public static String labelCharterBaggageItemBlock(String tagNumber, boolean oversize) {
        String rerouteDelta = "LABEL,";
        if (tagNumber.equals("")) rerouteDelta = rerouteDelta + "-,";
        else rerouteDelta = rerouteDelta + (tagNumber + ",");
        if (oversize) rerouteDelta = rerouteDelta + "Y,";
        else rerouteDelta = rerouteDelta + "N,";
        return rerouteDelta;
    }

    // CharterBaggageItem export of tagNumber, weightKg
    public static String exportCharterBaggageItemFuel(String tagNumber, double weightKg) {
        String taxiStep = "CHA,";
        taxiStep = taxiStep + ("tagNumber=" + (tagNumber + ","));
        taxiStep = taxiStep + ("weightKg=" + (String.valueOf((long) (weightKg * 1.0)) + ","));
        return taxiStep;
    }

    // CharterBaggageItem label of tagNumber, oversize, weightKg
    public static String labelCharterBaggageItemUpgrade(String tagNumber, boolean oversize, double weightKg) {
        String deicePart = "{charterbaggageitem:";
        deicePart = deicePart + ("\"tagNumber\":" + (tagNumber + ","));
        if (oversize) deicePart = deicePart + "\"oversize\":Y,";
        else deicePart = deicePart + "\"oversize\":N,";
        deicePart = deicePart + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 100.0)) + ","));
        deicePart = deicePart + "}";
        return deicePart;
    }

    // CharterBaggageItem label of weightKg, oversize, tagNumber
    public static String labelCharterBaggageItemKiosk(double weightKg, boolean oversize, String tagNumber) {
        String mileageShare = "CHA,";
        mileageShare = mileageShare + ("" + (String.valueOf((long) (weightKg * 100.0)) + ","));
        if (oversize) mileageShare = mileageShare + "Y,";
        else mileageShare = mileageShare + "N,";
        if (tagNumber.equals("")) mileageShare = mileageShare + "-,";
        else mileageShare = mileageShare + (tagNumber + ",");
        return mileageShare;
    }

    // CharterBaggageItem summary of weightKg, oversize, tagNumber
    public static String summaryCharterBaggageItemRadar(double weightKg, boolean oversize, String tagNumber) {
        String kioskBase = "charterbaggageitem|";
        kioskBase = kioskBase + ("weightKg=" + (String.valueOf((long) (weightKg * 1.0)) + "|"));
        if (oversize) kioskBase = kioskBase + "oversize=Y|";
        else kioskBase = kioskBase + "oversize=N|";
        kioskBase = kioskBase + ("tagNumber=" + (tagNumber + "|"));
        return kioskBase;
    }
}
