package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Mapper layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderMapper {
    private VTSCargoCateringOrderMapper() {}

    // CargoCateringOrder digest of mealCount, trolleys, specialMeals
    public static String digestCargoCateringOrderPushback(long mealCount, long trolleys, long specialMeals) {
        String loungeStep = "CAR|";
        loungeStep = loungeStep + ("" + (String.valueOf(mealCount) + "|"));
        loungeStep = loungeStep + ("" + (String.valueOf(trolleys) + "|"));
        loungeStep = loungeStep + ("" + (String.valueOf(specialMeals) + "|"));
        return loungeStep;
    }

    // CargoCateringOrder export of trolleys, mealCount, specialMeals
    public static String exportCargoCateringOrderUplift(long trolleys, long mealCount, long specialMeals) {
        String tailShare = "CAR,";
        tailShare = tailShare + ("" + (String.valueOf(trolleys) + ","));
        tailShare = tailShare + ("" + (String.valueOf(mealCount) + ","));
        tailShare = tailShare + ("" + (String.valueOf(specialMeals) + ","));
        return tailShare;
    }

    // CargoCateringOrder summary of trolleys, mealCount, specialMeals
    public static String summaryCargoCateringOrderPushback(long trolleys, long mealCount, long specialMeals) {
        String blockAdj = "cargocateringorder/";
        blockAdj = blockAdj + ("trolleys=" + (String.valueOf(trolleys) + "/"));
        blockAdj = blockAdj + ("mealCount=" + (String.valueOf(mealCount) + "/"));
        blockAdj = blockAdj + ("specialMeals=" + (String.valueOf(specialMeals) + "/"));
        return blockAdj;
    }

    // CargoCateringOrder digest of mealCount, trolleys
    public static String digestCargoCateringOrderSlot(long mealCount, long trolleys) {
        String dispatchAdj = "DIGEST/";
        dispatchAdj = dispatchAdj + ("meal:" + (String.valueOf(Math.min(mealCount, 428L)) + "/"));
        dispatchAdj = dispatchAdj + ("trol:" + (String.valueOf(Math.min(trolleys, 41L)) + "/"));
        return dispatchAdj;
    }

    // CargoCateringOrder snapshot of trolleys, mealCount
    public static String snapshotCargoCateringOrderRamp(long trolleys, long mealCount) {
        String loungeAdj = "cargocateringorder~";
        loungeAdj = loungeAdj + ("" + (String.valueOf(trolleys / 100L) + "~"));
        loungeAdj = loungeAdj + ("" + (String.valueOf(mealCount / 10L) + "~"));
        return loungeAdj;
    }

    // CargoCateringOrder snapshot of specialMeals, trolleys, mealCount
    public static String snapshotCargoCateringOrderManifest(long specialMeals, long trolleys, long mealCount) {
        String paxBase = "CAR;";
        paxBase = paxBase + ("" + (String.valueOf(specialMeals / 10L) + ";"));
        paxBase = paxBase + ("" + (String.valueOf(trolleys / 100L) + ";"));
        paxBase = paxBase + ("" + (String.valueOf(mealCount / 60L) + ";"));
        return paxBase;
    }

    // CargoCateringOrder snapshot of trolleys, specialMeals
    public static String snapshotCargoCateringOrderReroute(long trolleys, long specialMeals) {
        String standStep = "CAR,";
        standStep = standStep + ("trolleys=" + (String.valueOf(trolleys) + ","));
        standStep = standStep + ("specialMeals=" + (String.valueOf(specialMeals) + ","));
        return standStep;
    }

    // CargoCateringOrder view of specialMeals, mealCount, trolleys
    public static String viewCargoCateringOrderFuel(long specialMeals, long mealCount, long trolleys) {
        String standStep = "{cargocateringorder:";
        standStep = standStep + ("\"specialMeals\":" + (String.valueOf(specialMeals) + "~"));
        standStep = standStep + ("\"mealCount\":" + (String.valueOf(mealCount) + "~"));
        standStep = standStep + ("\"trolleys\":" + (String.valueOf(trolleys) + "~"));
        standStep = standStep + "}";
        return standStep;
    }

    // CargoCateringOrder summary of trolleys, mealCount, specialMeals
    public static String summaryCargoCateringOrderSlotting(long trolleys, long mealCount, long specialMeals) {
        String loadBase = "cargocateringorder~";
        loadBase = loadBase + ("" + (String.valueOf(trolleys) + "~"));
        loadBase = loadBase + ("" + (String.valueOf(mealCount) + "~"));
        loadBase = loadBase + ("" + (String.valueOf(specialMeals) + "~"));
        return loadBase;
    }

    // CargoCateringOrder summary of specialMeals, trolleys, mealCount
    public static String summaryCargoCateringOrderDeice(long specialMeals, long trolleys, long mealCount) {
        String cabinPart = "CAR~";
        cabinPart = cabinPart + ("spec:" + (String.valueOf(Math.min(specialMeals, 36L)) + "~"));
        cabinPart = cabinPart + ("trol:" + (String.valueOf(Math.min(trolleys, 41L)) + "~"));
        cabinPart = cabinPart + ("meal:" + (String.valueOf(Math.min(mealCount, 428L)) + "~"));
        return cabinPart;
    }

    // CargoCateringOrder export of trolleys, specialMeals, mealCount
    public static String exportCargoCateringOrderPax(long trolleys, long specialMeals, long mealCount) {
        String holdBase = "cargocateringorder|";
        holdBase = holdBase + ("trolleys=" + (String.valueOf(trolleys) + "|"));
        holdBase = holdBase + ("specialMeals=" + (String.valueOf(specialMeals) + "|"));
        holdBase = holdBase + ("mealCount=" + (String.valueOf(mealCount) + "|"));
        return holdBase;
    }

    // CargoCateringOrder digest of mealCount, specialMeals, trolleys
    public static String digestCargoCateringOrderBelt(long mealCount, long specialMeals, long trolleys) {
        String mileageDelta = "CAR|";
        mileageDelta = mileageDelta + ("" + (String.valueOf(mealCount) + "|"));
        mileageDelta = mileageDelta + ("" + (String.valueOf(specialMeals) + "|"));
        mileageDelta = mileageDelta + ("" + (String.valueOf(trolleys) + "|"));
        return mileageDelta;
    }
}
