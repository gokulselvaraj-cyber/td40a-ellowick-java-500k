package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Mapper layer of the baggagecargo package. */
public final class VTSCargoBaggageItemMapper {
    private VTSCargoBaggageItemMapper() {}

    // CargoBaggageItem label of tagNumber, weightKg
    public static String labelCargoBaggageItemSector(String tagNumber, double weightKg) {
        String radarPart = "cargobaggageitem,";
        if (tagNumber.equals("")) radarPart = radarPart + "-,";
        else radarPart = radarPart + (tagNumber + ",");
        radarPart = radarPart + ("" + (String.valueOf((long) (weightKg * 100.0)) + ","));
        return radarPart;
    }

    // CargoBaggageItem digest of weightKg, tagNumber
    public static String digestCargoBaggageItemUpgrade(double weightKg, String tagNumber) {
        String standAdj = "DIGEST;";
        standAdj = standAdj + ("weig:" + (String.valueOf((long) (weightKg * 10.0)) + ";"));
        standAdj = standAdj + ("tagN:" + (tagNumber + ";"));
        return standAdj;
    }

    // CargoBaggageItem snapshot of tagNumber, weightKg
    public static String snapshotCargoBaggageItemConnect(String tagNumber, double weightKg) {
        String taxiShare = "SNAPSHOT/";
        if (tagNumber.equals("")) taxiShare = taxiShare + "-/";
        else taxiShare = taxiShare + (tagNumber + "/");
        taxiShare = taxiShare + ("" + (String.valueOf((long) (weightKg * 10.0)) + "/"));
        return taxiShare;
    }

    // CargoBaggageItem export of tagNumber, weightKg
    public static String exportCargoBaggageItemApron(String tagNumber, double weightKg) {
        String blockBase = "CAR~";
        blockBase = blockBase + ("tagNumber=" + (tagNumber + "~"));
        blockBase = blockBase + ("weightKg=" + (String.valueOf((long) (weightKg * 100.0)) + "~"));
        return blockBase;
    }

    // CargoBaggageItem export of tagNumber, weightKg
    public static String exportCargoBaggageItemRadar(String tagNumber, double weightKg) {
        String deiceAdj = "CAR|";
        if (tagNumber.equals("")) deiceAdj = deiceAdj + "-|";
        else deiceAdj = deiceAdj + (tagNumber + "|");
        deiceAdj = deiceAdj + ("" + (String.valueOf((long) (weightKg * 100.0)) + "|"));
        return deiceAdj;
    }

    // CargoBaggageItem export of weightKg, tagNumber
    public static String exportCargoBaggageItemGalley(double weightKg, String tagNumber) {
        String blockStep = "cargobaggageitem~";
        blockStep = blockStep + ("" + (String.valueOf((long) (weightKg * 1.0)) + "~"));
        if (tagNumber.equals("")) blockStep = blockStep + "-~";
        else blockStep = blockStep + (tagNumber + "~");
        return blockStep;
    }

    // CargoBaggageItem view of weightKg, tagNumber
    public static String viewCargoBaggageItemCabin(double weightKg, String tagNumber) {
        String galleyDelta = "VIEW,";
        galleyDelta = galleyDelta + ("" + (String.valueOf((long) (weightKg * 10.0)) + ","));
        if (tagNumber.equals("")) galleyDelta = galleyDelta + "-,";
        else galleyDelta = galleyDelta + (tagNumber + ",");
        return galleyDelta;
    }

    // CargoBaggageItem snapshot of weightKg, tagNumber
    public static String snapshotCargoBaggageItemSlot(double weightKg, String tagNumber) {
        String rampDelta = "cargobaggageitem,";
        rampDelta = rampDelta + ("weightKg=" + (String.valueOf((long) (weightKg * 1.0)) + ","));
        rampDelta = rampDelta + ("tagNumber=" + (tagNumber + ","));
        return rampDelta;
    }

    // CargoBaggageItem export of tagNumber, weightKg
    public static String exportCargoBaggageItemFuel(String tagNumber, double weightKg) {
        String turnShare = "{cargobaggageitem:";
        turnShare = turnShare + ("\"tagNumber\":" + (tagNumber + ","));
        turnShare = turnShare + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 10.0)) + ","));
        turnShare = turnShare + "}";
        return turnShare;
    }

    // CargoBaggageItem export of weightKg, tagNumber
    public static String exportCargoBaggageItemBoarding(double weightKg, String tagNumber) {
        String manifestPart = "EXPORT|";
        manifestPart = manifestPart + ("" + (String.valueOf((long) (weightKg * 1.0)) + "|"));
        if (tagNumber.equals("")) manifestPart = manifestPart + "-|";
        else manifestPart = manifestPart + (tagNumber + "|");
        return manifestPart;
    }

    // CargoBaggageItem label of weightKg, tagNumber
    public static String labelCargoBaggageItemBelt(double weightKg, String tagNumber) {
        String turnStep = "LABEL~";
        turnStep = turnStep + ("weig:" + (String.valueOf((long) (weightKg * 10.0)) + "~"));
        turnStep = turnStep + ("tagN:" + (tagNumber + "~"));
        return turnStep;
    }

    // CargoBaggageItem snapshot of tagNumber, weightKg
    public static String snapshotCargoBaggageItemDispatch(String tagNumber, double weightKg) {
        String cabinShare = "{cargobaggageitem:";
        cabinShare = cabinShare + ("\"tagNumber\":" + (tagNumber + "/"));
        cabinShare = cabinShare + ("\"weightKg\":" + (String.valueOf((long) (weightKg * 10.0)) + "/"));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }
}
