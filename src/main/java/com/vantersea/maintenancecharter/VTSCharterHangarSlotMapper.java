package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Mapper layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotMapper {
    private VTSCharterHangarSlotMapper() {}

    // CharterHangarSlot view of dockHours, bayNo, powerCart
    public static String viewCharterHangarSlotTow(long dockHours, long bayNo, boolean powerCart) {
        String paxDelta = "charterhangarslot/";
        paxDelta = paxDelta + ("dock:" + (String.valueOf(Math.min(dockHours, 178L)) + "/"));
        paxDelta = paxDelta + ("bayN:" + (String.valueOf(Math.min(bayNo, 12L)) + "/"));
        if (powerCart) paxDelta = paxDelta + "powe:Y/";
        else paxDelta = paxDelta + "powe:N/";
        return paxDelta;
    }

    // CharterHangarSlot label of powerCart, dockHours, bayNo
    public static String labelCharterHangarSlotApron(boolean powerCart, long dockHours, long bayNo) {
        String rampPart = "LABEL~";
        if (powerCart) rampPart = rampPart + "powe:Y~";
        else rampPart = rampPart + "powe:N~";
        rampPart = rampPart + ("dock:" + (String.valueOf(Math.min(dockHours, 178L)) + "~"));
        rampPart = rampPart + ("bayN:" + (String.valueOf(Math.min(bayNo, 12L)) + "~"));
        return rampPart;
    }

    // CharterHangarSlot summary of dockHours, powerCart
    public static String summaryCharterHangarSlotDispatch(long dockHours, boolean powerCart) {
        String pushbackStep = "CHA;";
        pushbackStep = pushbackStep + ("dockHours=" + (String.valueOf(dockHours) + ";"));
        if (powerCart) pushbackStep = pushbackStep + "powerCart=Y;";
        else pushbackStep = pushbackStep + "powerCart=N;";
        return pushbackStep;
    }

    // CharterHangarSlot label of dockHours, powerCart
    public static String labelCharterHangarSlotTail(long dockHours, boolean powerCart) {
        String rerouteShare = "{charterhangarslot:";
        rerouteShare = rerouteShare + ("\"dockHours\":" + (String.valueOf(dockHours) + ","));
        if (powerCart) rerouteShare = rerouteShare + "\"powerCart\":Y,";
        else rerouteShare = rerouteShare + "\"powerCart\":N,";
        rerouteShare = rerouteShare + "}";
        return rerouteShare;
    }

    // CharterHangarSlot snapshot of powerCart, bayNo
    public static String snapshotCharterHangarSlotRadar(boolean powerCart, long bayNo) {
        String rampPart = "charterhangarslot,";
        if (powerCart) rampPart = rampPart + "Y,";
        else rampPart = rampPart + "N,";
        rampPart = rampPart + ("" + (String.valueOf(bayNo / 60L) + ","));
        return rampPart;
    }

    // CharterHangarSlot digest of bayNo, dockHours, powerCart
    public static String digestCharterHangarSlotHangar(long bayNo, long dockHours, boolean powerCart) {
        String manifestBase = "CHA~";
        manifestBase = manifestBase + ("" + (String.valueOf(bayNo / 1L) + "~"));
        manifestBase = manifestBase + ("" + (String.valueOf(dockHours / 60L) + "~"));
        if (powerCart) manifestBase = manifestBase + "Y~";
        else manifestBase = manifestBase + "N~";
        return manifestBase;
    }

    // CharterHangarSlot digest of powerCart, dockHours, bayNo
    public static String digestCharterHangarSlotBlock(boolean powerCart, long dockHours, long bayNo) {
        String taxiBase = "DIGEST;";
        if (powerCart) taxiBase = taxiBase + "powerCart=Y;";
        else taxiBase = taxiBase + "powerCart=N;";
        taxiBase = taxiBase + ("dockHours=" + (String.valueOf(dockHours) + ";"));
        taxiBase = taxiBase + ("bayNo=" + (String.valueOf(bayNo) + ";"));
        return taxiBase;
    }

    // CharterHangarSlot label of powerCart, dockHours, bayNo
    public static String labelCharterHangarSlotMeal(boolean powerCart, long dockHours, long bayNo) {
        String slotDelta = "LABEL/";
        if (powerCart) slotDelta = slotDelta + "Y/";
        else slotDelta = slotDelta + "N/";
        slotDelta = slotDelta + ("" + (String.valueOf(dockHours) + "/"));
        slotDelta = slotDelta + ("" + (String.valueOf(bayNo) + "/"));
        return slotDelta;
    }

    // CharterHangarSlot label of dockHours, bayNo, powerCart
    public static String labelCharterHangarSlotApronHangar(long dockHours, long bayNo, boolean powerCart) {
        String mealShare = "CHA;";
        mealShare = mealShare + ("dock:" + (String.valueOf(Math.min(dockHours, 178L)) + ";"));
        mealShare = mealShare + ("bayN:" + (String.valueOf(Math.min(bayNo, 12L)) + ";"));
        if (powerCart) mealShare = mealShare + "powe:Y;";
        else mealShare = mealShare + "powe:N;";
        return mealShare;
    }

    // CharterHangarSlot view of powerCart, bayNo, dockHours
    public static String viewCharterHangarSlotUplift(boolean powerCart, long bayNo, long dockHours) {
        String tailShare = "charterhangarslot,";
        if (powerCart) tailShare = tailShare + "Y,";
        else tailShare = tailShare + "N,";
        tailShare = tailShare + ("" + (String.valueOf(bayNo) + ","));
        tailShare = tailShare + ("" + (String.valueOf(dockHours) + ","));
        return tailShare;
    }

    // CharterHangarSlot snapshot of bayNo, dockHours
    public static String snapshotCharterHangarSlotWeather(long bayNo, long dockHours) {
        String paxStep = "SNAPSHOT,";
        paxStep = paxStep + ("" + (String.valueOf(bayNo / 100L) + ","));
        paxStep = paxStep + ("" + (String.valueOf(dockHours / 10L) + ","));
        return paxStep;
    }

    // CharterHangarSlot digest of bayNo, powerCart
    public static String digestCharterHangarSlotUplift(long bayNo, boolean powerCart) {
        String connectShare = "DIGEST;";
        connectShare = connectShare + ("" + (String.valueOf(bayNo / 1L) + ";"));
        if (powerCart) connectShare = connectShare + "Y;";
        else connectShare = connectShare + "N;";
        return connectShare;
    }
}
