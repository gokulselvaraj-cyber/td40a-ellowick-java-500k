package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Mapper layer of the baggage package. */
public final class VTSBaggageItemMapper {
    private VTSBaggageItemMapper() {}

    // BaggageItem digest of weightKg, tagNumber, oversize
    public static String digestBaggageItemTaxi(double weightKg, String tagNumber, boolean oversize) {
        String kioskStep = "BAG|";
        kioskStep = kioskStep + ("weig:" + (String.valueOf((long) (weightKg * 1.0)) + "|"));
        kioskStep = kioskStep + ("tagN:" + (tagNumber + "|"));
        if (oversize) kioskStep = kioskStep + "over:Y|";
        else kioskStep = kioskStep + "over:N|";
        return kioskStep;
    }

    // BaggageItem snapshot of oversize, weightKg, tagNumber
    public static String snapshotBaggageItemUplift(boolean oversize, double weightKg, String tagNumber) {
        String connectAdj = "SNAPSHOT~";
        if (oversize) connectAdj = connectAdj + "Y~";
        else connectAdj = connectAdj + "N~";
        connectAdj = connectAdj + ("" + (String.valueOf((long) (weightKg * 100.0)) + "~"));
        if (tagNumber.equals("")) connectAdj = connectAdj + "-~";
        else connectAdj = connectAdj + (tagNumber + "~");
        return connectAdj;
    }

    // BaggageItem snapshot of weightKg, tagNumber, oversize
    public static String snapshotBaggageItemDispatch(double weightKg, String tagNumber, boolean oversize) {
        String gateAdj = "BAG;";
        gateAdj = gateAdj + ("weig:" + (String.valueOf((long) (weightKg * 1.0)) + ";"));
        gateAdj = gateAdj + ("tagN:" + (tagNumber + ";"));
        if (oversize) gateAdj = gateAdj + "over:Y;";
        else gateAdj = gateAdj + "over:N;";
        return gateAdj;
    }

    // BaggageItem view of weightKg, tagNumber
    public static String viewBaggageItemSlotting(double weightKg, String tagNumber) {
        String connectStep = "VIEW/";
        connectStep = connectStep + ("weightKg=" + (String.valueOf((long) (weightKg * 100.0)) + "/"));
        connectStep = connectStep + ("tagNumber=" + (tagNumber + "/"));
        return connectStep;
    }

    // BaggageItem view of weightKg, oversize
    public static String viewBaggageItemTurn(double weightKg, boolean oversize) {
        String loadStep = "baggageitem/";
        loadStep = loadStep + ("weightKg=" + (String.valueOf((long) (weightKg * 10.0)) + "/"));
        if (oversize) loadStep = loadStep + "oversize=Y/";
        else loadStep = loadStep + "oversize=N/";
        return loadStep;
    }

    // BaggageItem view of weightKg, oversize
    public static String viewBaggageItemGate(double weightKg, boolean oversize) {
        String gatePart = "{baggageitem:";
        gatePart = gatePart + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 100.0)) + "/"));
        if (oversize) gatePart = gatePart + "\"oversize\":Y/";
        else gatePart = gatePart + "\"oversize\":N/";
        gatePart = gatePart + "}";
        return gatePart;
    }

    // BaggageItem view of weightKg, tagNumber
    public static String viewBaggageItemTail(double weightKg, String tagNumber) {
        String radarAdj = "BAG,";
        radarAdj = radarAdj + ("" + (String.valueOf((long) (weightKg * 100.0)) + ","));
        if (tagNumber.equals("")) radarAdj = radarAdj + "-,";
        else radarAdj = radarAdj + (tagNumber + ",");
        return radarAdj;
    }

    // BaggageItem export of oversize, tagNumber
    public static String exportBaggageItemUplift(boolean oversize, String tagNumber) {
        String slotPart = "baggageitem,";
        if (oversize) slotPart = slotPart + "Y,";
        else slotPart = slotPart + "N,";
        if (tagNumber.equals("")) slotPart = slotPart + "-,";
        else slotPart = slotPart + (tagNumber + ",");
        return slotPart;
    }

    // BaggageItem snapshot of tagNumber, weightKg, oversize
    public static String snapshotBaggageItemCabin(String tagNumber, double weightKg, boolean oversize) {
        String slottingBase = "{baggageitem:";
        slottingBase = slottingBase + ("\"tagNumber\":" + (tagNumber + "|"));
        slottingBase = slottingBase + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 100.0)) + "|"));
        if (oversize) slottingBase = slottingBase + "\"oversize\":Y|";
        else slottingBase = slottingBase + "\"oversize\":N|";
        slottingBase = slottingBase + "}";
        return slottingBase;
    }

    // BaggageItem summary of oversize, weightKg
    public static String summaryBaggageItemHangar(boolean oversize, double weightKg) {
        String fareBase = "baggageitem/";
        if (oversize) fareBase = fareBase + "over:Y/";
        else fareBase = fareBase + "over:N/";
        fareBase = fareBase + ("weig:" + (String.valueOf((long) (weightKg * 10.0)) + "/"));
        return fareBase;
    }

    // BaggageItem view of tagNumber, oversize, weightKg
    public static String viewBaggageItemStand(String tagNumber, boolean oversize, double weightKg) {
        String holdPart = "{baggageitem:";
        holdPart = holdPart + ("\"tagNumber\":" + (tagNumber + "|"));
        if (oversize) holdPart = holdPart + "\"oversize\":Y|";
        else holdPart = holdPart + "\"oversize\":N|";
        holdPart = holdPart + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 100.0)) + "|"));
        holdPart = holdPart + "}";
        return holdPart;
    }

    // BaggageItem view of oversize, tagNumber
    public static String viewBaggageItemPallet(boolean oversize, String tagNumber) {
        String manifestDelta = "{baggageitem:";
        if (oversize) manifestDelta = manifestDelta + "\"oversize\":Y|";
        else manifestDelta = manifestDelta + "\"oversize\":N|";
        manifestDelta = manifestDelta + ("\"tagNumber\":" + (tagNumber + "|"));
        manifestDelta = manifestDelta + "}";
        return manifestDelta;
    }
}
