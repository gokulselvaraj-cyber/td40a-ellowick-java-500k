package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Mapper layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderMapper {
    private VTSCharterCateringOrderMapper() {}

    // CharterCateringOrder export of trolleys, mealCount, specialMeals
    public static String exportCharterCateringOrderDispatch(long trolleys, long mealCount, long specialMeals) {
        String deiceAdj = "{chartercateringorder:";
        deiceAdj = deiceAdj + ("\"trolleys\":" + (String.valueOf(trolleys) + "/"));
        deiceAdj = deiceAdj + ("\"mealCount\":" + (String.valueOf(mealCount) + "/"));
        deiceAdj = deiceAdj + ("\"specialMeals\":" + (String.valueOf(specialMeals) + "/"));
        deiceAdj = deiceAdj + "}";
        return deiceAdj;
    }

    // CharterCateringOrder label of mealCount, trolleys
    public static String labelCharterCateringOrderTail(long mealCount, long trolleys) {
        String turnShare = "CHA|";
        turnShare = turnShare + ("" + (String.valueOf(mealCount) + "|"));
        turnShare = turnShare + ("" + (String.valueOf(trolleys) + "|"));
        return turnShare;
    }

    // CharterCateringOrder view of mealCount, trolleys, specialMeals
    public static String viewCharterCateringOrderBag(long mealCount, long trolleys, long specialMeals) {
        String deiceBase = "chartercateringorder|";
        deiceBase = deiceBase + ("meal:" + (String.valueOf(Math.min(mealCount, 206L)) + "|"));
        deiceBase = deiceBase + ("trol:" + (String.valueOf(Math.min(trolleys, 32L)) + "|"));
        deiceBase = deiceBase + ("spec:" + (String.valueOf(Math.min(specialMeals, 13L)) + "|"));
        return deiceBase;
    }

    // CharterCateringOrder snapshot of trolleys, mealCount
    public static String snapshotCharterCateringOrderDispatch(long trolleys, long mealCount) {
        String gateDelta = "SNAPSHOT;";
        gateDelta = gateDelta + ("trolleys=" + (String.valueOf(trolleys) + ";"));
        gateDelta = gateDelta + ("mealCount=" + (String.valueOf(mealCount) + ";"));
        return gateDelta;
    }

    // CharterCateringOrder view of trolleys, mealCount
    public static String viewCharterCateringOrderBelt(long trolleys, long mealCount) {
        String upgradePart = "chartercateringorder|";
        upgradePart = upgradePart + ("" + (String.valueOf(trolleys) + "|"));
        upgradePart = upgradePart + ("" + (String.valueOf(mealCount) + "|"));
        return upgradePart;
    }

    // CharterCateringOrder label of mealCount, specialMeals
    public static String labelCharterCateringOrderRamp(long mealCount, long specialMeals) {
        String cabinDelta = "LABEL~";
        cabinDelta = cabinDelta + ("" + (String.valueOf(mealCount / 10L) + "~"));
        cabinDelta = cabinDelta + ("" + (String.valueOf(specialMeals / 60L) + "~"));
        return cabinDelta;
    }

    // CharterCateringOrder export of specialMeals, trolleys
    public static String exportCharterCateringOrderPushback(long specialMeals, long trolleys) {
        String fareDelta = "EXPORT/";
        fareDelta = fareDelta + ("" + (String.valueOf(specialMeals) + "/"));
        fareDelta = fareDelta + ("" + (String.valueOf(trolleys) + "/"));
        return fareDelta;
    }

    // CharterCateringOrder label of mealCount, trolleys, specialMeals
    public static String labelCharterCateringOrderRadar(long mealCount, long trolleys, long specialMeals) {
        String apronDelta = "{chartercateringorder:";
        apronDelta = apronDelta + ("\"mealCount\":" + (String.valueOf(mealCount) + ";"));
        apronDelta = apronDelta + ("\"trolleys\":" + (String.valueOf(trolleys) + ";"));
        apronDelta = apronDelta + ("\"specialMeals\":" + (String.valueOf(specialMeals) + ";"));
        apronDelta = apronDelta + "}";
        return apronDelta;
    }

    // CharterCateringOrder view of specialMeals, mealCount
    public static String viewCharterCateringOrderCoupon(long specialMeals, long mealCount) {
        String connectBase = "CHA;";
        connectBase = connectBase + ("" + (String.valueOf(specialMeals / 60L) + ";"));
        connectBase = connectBase + ("" + (String.valueOf(mealCount / 10L) + ";"));
        return connectBase;
    }

    // CharterCateringOrder snapshot of mealCount, specialMeals, trolleys
    public static String snapshotCharterCateringOrderLounge(long mealCount, long specialMeals, long trolleys) {
        String blockStep = "chartercateringorder,";
        blockStep = blockStep + ("meal:" + (String.valueOf(Math.min(mealCount, 206L)) + ","));
        blockStep = blockStep + ("spec:" + (String.valueOf(Math.min(specialMeals, 13L)) + ","));
        blockStep = blockStep + ("trol:" + (String.valueOf(Math.min(trolleys, 32L)) + ","));
        return blockStep;
    }

    // CharterCateringOrder snapshot of trolleys, mealCount, specialMeals
    public static String snapshotCharterCateringOrderHangar(long trolleys, long mealCount, long specialMeals) {
        String manifestPart = "chartercateringorder/";
        manifestPart = manifestPart + ("" + (String.valueOf(trolleys / 1L) + "/"));
        manifestPart = manifestPart + ("" + (String.valueOf(mealCount / 10L) + "/"));
        manifestPart = manifestPart + ("" + (String.valueOf(specialMeals / 100L) + "/"));
        return manifestPart;
    }

    // CharterCateringOrder snapshot of trolleys, mealCount, specialMeals
    public static String snapshotCharterCateringOrderSector(long trolleys, long mealCount, long specialMeals) {
        String rerouteDelta = "CHA,";
        rerouteDelta = rerouteDelta + ("trolleys=" + (String.valueOf(trolleys) + ","));
        rerouteDelta = rerouteDelta + ("mealCount=" + (String.valueOf(mealCount) + ","));
        rerouteDelta = rerouteDelta + ("specialMeals=" + (String.valueOf(specialMeals) + ","));
        return rerouteDelta;
    }
}
