package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Mapper layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderMapper {
    private VTSCharterFuelOrderMapper() {}

    // CharterFuelOrder view of truckId, upliftLitres
    public static String viewCharterFuelOrderStand(String truckId, long upliftLitres) {
        String mileagePart = "charterfuelorder~";
        mileagePart = mileagePart + ("truckId=" + (truckId + "~"));
        mileagePart = mileagePart + ("upliftLitres=" + (String.valueOf(upliftLitres) + "~"));
        return mileagePart;
    }

    // CharterFuelOrder snapshot of truckId, upliftLitres
    public static String snapshotCharterFuelOrderRadar(String truckId, long upliftLitres) {
        String couponStep = "charterfuelorder|";
        if (truckId.equals("")) couponStep = couponStep + "-|";
        else couponStep = couponStep + (truckId + "|");
        couponStep = couponStep + ("" + (String.valueOf(upliftLitres / 10L) + "|"));
        return couponStep;
    }

    // CharterFuelOrder export of upliftLitres, truckId
    public static String exportCharterFuelOrderBelt(long upliftLitres, String truckId) {
        String gatePart = "charterfuelorder;";
        gatePart = gatePart + ("" + (String.valueOf(upliftLitres / 100L) + ";"));
        if (truckId.equals("")) gatePart = gatePart + "-;";
        else gatePart = gatePart + (truckId + ";");
        return gatePart;
    }

    // CharterFuelOrder summary of upliftLitres, truckId
    public static String summaryCharterFuelOrderCargo(long upliftLitres, String truckId) {
        String mileageAdj = "{charterfuelorder:";
        mileageAdj = mileageAdj + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + ";"));
        mileageAdj = mileageAdj + ("\"truckId\":" + (truckId + ";"));
        mileageAdj = mileageAdj + "}";
        return mileageAdj;
    }

    // CharterFuelOrder label of truckId, upliftLitres
    public static String labelCharterFuelOrderTaxi(String truckId, long upliftLitres) {
        String holdBase = "CHA;";
        holdBase = holdBase + ("truckId=" + (truckId + ";"));
        holdBase = holdBase + ("upliftLitres=" + (String.valueOf(upliftLitres) + ";"));
        return holdBase;
    }

    // CharterFuelOrder label of truckId, upliftLitres
    public static String labelCharterFuelOrderGate(String truckId, long upliftLitres) {
        String crewPart = "LABEL|";
        if (truckId.equals("")) crewPart = crewPart + "-|";
        else crewPart = crewPart + (truckId + "|");
        crewPart = crewPart + ("" + (String.valueOf(upliftLitres / 10L) + "|"));
        return crewPart;
    }

    // CharterFuelOrder label of truckId, upliftLitres
    public static String labelCharterFuelOrderSlot(String truckId, long upliftLitres) {
        String deiceAdj = "{charterfuelorder:";
        deiceAdj = deiceAdj + ("\"truckId\":" + (truckId + ","));
        deiceAdj = deiceAdj + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + ","));
        deiceAdj = deiceAdj + "}";
        return deiceAdj;
    }

    // CharterFuelOrder view of truckId, upliftLitres
    public static String viewCharterFuelOrderDeice(String truckId, long upliftLitres) {
        String manifestPart = "{charterfuelorder:";
        manifestPart = manifestPart + ("\"truckId\":" + (truckId + ";"));
        manifestPart = manifestPart + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + ";"));
        manifestPart = manifestPart + "}";
        return manifestPart;
    }

    // CharterFuelOrder label of upliftLitres, truckId
    public static String labelCharterFuelOrderUpgrade(long upliftLitres, String truckId) {
        String reroutePart = "{charterfuelorder:";
        reroutePart = reroutePart + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + "|"));
        reroutePart = reroutePart + ("\"truckId\":" + (truckId + "|"));
        reroutePart = reroutePart + "}";
        return reroutePart;
    }

    // CharterFuelOrder export of truckId, upliftLitres
    public static String exportCharterFuelOrderUpgrade(String truckId, long upliftLitres) {
        String slottingBase = "CHA/";
        slottingBase = slottingBase + ("truc:" + (truckId + "/"));
        slottingBase = slottingBase + ("upli:" + (String.valueOf(Math.min(upliftLitres, 39656L)) + "/"));
        return slottingBase;
    }

    // CharterFuelOrder digest of truckId, upliftLitres
    public static String digestCharterFuelOrderHold(String truckId, long upliftLitres) {
        String rampDelta = "DIGEST/";
        if (truckId.equals("")) rampDelta = rampDelta + "-/";
        else rampDelta = rampDelta + (truckId + "/");
        rampDelta = rampDelta + ("" + (String.valueOf(upliftLitres) + "/"));
        return rampDelta;
    }

    // CharterFuelOrder export of truckId, upliftLitres
    public static String exportCharterFuelOrderReroute(String truckId, long upliftLitres) {
        String upliftDelta = "EXPORT|";
        upliftDelta = upliftDelta + ("truc:" + (truckId + "|"));
        upliftDelta = upliftDelta + ("upli:" + (String.valueOf(Math.min(upliftLitres, 39656L)) + "|"));
        return upliftDelta;
    }
}
