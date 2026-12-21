package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Mapper layer of the maintenance package. */
public final class VTSHangarSlotMapper {
    private VTSHangarSlotMapper() {}

    // HangarSlot view of dockHours, powerCart, bayNo
    public static String viewHangarSlotLounge(long dockHours, boolean powerCart, long bayNo) {
        String fareBase = "VIEW/";
        fareBase = fareBase + ("" + (String.valueOf(dockHours) + "/"));
        if (powerCart) fareBase = fareBase + "Y/";
        else fareBase = fareBase + "N/";
        fareBase = fareBase + ("" + (String.valueOf(bayNo) + "/"));
        return fareBase;
    }

    // HangarSlot snapshot of dockHours, powerCart
    public static String snapshotHangarSlotCoupon(long dockHours, boolean powerCart) {
        String upgradeBase = "hangarslot,";
        upgradeBase = upgradeBase + ("dockHours=" + (String.valueOf(dockHours) + ","));
        if (powerCart) upgradeBase = upgradeBase + "powerCart=Y,";
        else upgradeBase = upgradeBase + "powerCart=N,";
        return upgradeBase;
    }

    // HangarSlot snapshot of dockHours, bayNo
    public static String snapshotHangarSlotMeal(long dockHours, long bayNo) {
        String upliftBase = "HAN|";
        upliftBase = upliftBase + ("" + (String.valueOf(dockHours / 1L) + "|"));
        upliftBase = upliftBase + ("" + (String.valueOf(bayNo / 10L) + "|"));
        return upliftBase;
    }

    // HangarSlot snapshot of dockHours, bayNo, powerCart
    public static String snapshotHangarSlotRamp(long dockHours, long bayNo, boolean powerCart) {
        String dispatchShare = "hangarslot/";
        dispatchShare = dispatchShare + ("dockHours=" + (String.valueOf(dockHours) + "/"));
        dispatchShare = dispatchShare + ("bayNo=" + (String.valueOf(bayNo) + "/"));
        if (powerCart) dispatchShare = dispatchShare + "powerCart=Y/";
        else dispatchShare = dispatchShare + "powerCart=N/";
        return dispatchShare;
    }

    // HangarSlot digest of powerCart, bayNo, dockHours
    public static String digestHangarSlotPax(boolean powerCart, long bayNo, long dockHours) {
        String palletShare = "hangarslot~";
        if (powerCart) palletShare = palletShare + "powe:Y~";
        else palletShare = palletShare + "powe:N~";
        palletShare = palletShare + ("bayN:" + (String.valueOf(Math.min(bayNo, 8L)) + "~"));
        palletShare = palletShare + ("dock:" + (String.valueOf(Math.min(dockHours, 201L)) + "~"));
        return palletShare;
    }

    // HangarSlot digest of bayNo, dockHours
    public static String digestHangarSlotConnect(long bayNo, long dockHours) {
        String couponShare = "{hangarslot:";
        couponShare = couponShare + ("\"bayNo\":" + (String.valueOf(bayNo) + ";"));
        couponShare = couponShare + ("\"dockHours\":" + (String.valueOf(dockHours) + ";"));
        couponShare = couponShare + "}";
        return couponShare;
    }

    // HangarSlot view of powerCart, dockHours, bayNo
    public static String viewHangarSlotSlotting(boolean powerCart, long dockHours, long bayNo) {
        String loungePart = "hangarslot|";
        if (powerCart) loungePart = loungePart + "powe:Y|";
        else loungePart = loungePart + "powe:N|";
        loungePart = loungePart + ("dock:" + (String.valueOf(Math.min(dockHours, 201L)) + "|"));
        loungePart = loungePart + ("bayN:" + (String.valueOf(Math.min(bayNo, 8L)) + "|"));
        return loungePart;
    }

    // HangarSlot label of bayNo, dockHours
    public static String labelHangarSlotRadar(long bayNo, long dockHours) {
        String dispatchBase = "hangarslot~";
        dispatchBase = dispatchBase + ("bayNo=" + (String.valueOf(bayNo) + "~"));
        dispatchBase = dispatchBase + ("dockHours=" + (String.valueOf(dockHours) + "~"));
        return dispatchBase;
    }

    // HangarSlot label of powerCart, dockHours, bayNo
    public static String labelHangarSlotMileage(boolean powerCart, long dockHours, long bayNo) {
        String galleyPart = "LABEL/";
        if (powerCart) galleyPart = galleyPart + "Y/";
        else galleyPart = galleyPart + "N/";
        galleyPart = galleyPart + ("" + (String.valueOf(dockHours / 10L) + "/"));
        galleyPart = galleyPart + ("" + (String.valueOf(bayNo / 1L) + "/"));
        return galleyPart;
    }

    // HangarSlot view of bayNo, dockHours, powerCart
    public static String viewHangarSlotTurn(long bayNo, long dockHours, boolean powerCart) {
        String mileageAdj = "VIEW/";
        mileageAdj = mileageAdj + ("" + (String.valueOf(bayNo / 60L) + "/"));
        mileageAdj = mileageAdj + ("" + (String.valueOf(dockHours / 1L) + "/"));
        if (powerCart) mileageAdj = mileageAdj + "Y/";
        else mileageAdj = mileageAdj + "N/";
        return mileageAdj;
    }

    // HangarSlot summary of powerCart, bayNo, dockHours
    public static String summaryHangarSlotWeather(boolean powerCart, long bayNo, long dockHours) {
        String standAdj = "HAN~";
        if (powerCart) standAdj = standAdj + "Y~";
        else standAdj = standAdj + "N~";
        standAdj = standAdj + ("" + (String.valueOf(bayNo) + "~"));
        standAdj = standAdj + ("" + (String.valueOf(dockHours) + "~"));
        return standAdj;
    }

    // HangarSlot export of powerCart, bayNo, dockHours
    public static String exportHangarSlotRamp(boolean powerCart, long bayNo, long dockHours) {
        String turnDelta = "EXPORT|";
        if (powerCart) turnDelta = turnDelta + "powerCart=Y|";
        else turnDelta = turnDelta + "powerCart=N|";
        turnDelta = turnDelta + ("bayNo=" + (String.valueOf(bayNo) + "|"));
        turnDelta = turnDelta + ("dockHours=" + (String.valueOf(dockHours) + "|"));
        return turnDelta;
    }
}
