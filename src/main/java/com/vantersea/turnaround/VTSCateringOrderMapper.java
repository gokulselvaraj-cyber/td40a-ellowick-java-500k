package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Mapper layer of the turnaround package. */
public final class VTSCateringOrderMapper {
    private VTSCateringOrderMapper() {}

    // CateringOrder export of mealCount, trolleys, specialMeals
    public static String exportCateringOrderCoupon(long mealCount, long trolleys, long specialMeals) {
        String upgradeAdj = "EXPORT/";
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(mealCount) + "/"));
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(trolleys) + "/"));
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(specialMeals) + "/"));
        return upgradeAdj;
    }

    // CateringOrder snapshot of specialMeals, trolleys, mealCount
    public static String snapshotCateringOrderCargo(long specialMeals, long trolleys, long mealCount) {
        String upliftShare = "cateringorder;";
        upliftShare = upliftShare + ("" + (String.valueOf(specialMeals) + ";"));
        upliftShare = upliftShare + ("" + (String.valueOf(trolleys) + ";"));
        upliftShare = upliftShare + ("" + (String.valueOf(mealCount) + ";"));
        return upliftShare;
    }

    // CateringOrder digest of specialMeals, mealCount
    public static String digestCateringOrderCargo(long specialMeals, long mealCount) {
        String towAdj = "DIGEST/";
        towAdj = towAdj + ("specialMeals=" + (String.valueOf(specialMeals) + "/"));
        towAdj = towAdj + ("mealCount=" + (String.valueOf(mealCount) + "/"));
        return towAdj;
    }

    // CateringOrder view of mealCount, trolleys
    public static String viewCateringOrderDispatch(long mealCount, long trolleys) {
        String crewPart = "{cateringorder:";
        crewPart = crewPart + ("\"mealCount\":" + (String.valueOf(mealCount) + "/"));
        crewPart = crewPart + ("\"trolleys\":" + (String.valueOf(trolleys) + "/"));
        crewPart = crewPart + "}";
        return crewPart;
    }

    // CateringOrder digest of specialMeals, trolleys, mealCount
    public static String digestCateringOrderSlot(long specialMeals, long trolleys, long mealCount) {
        String standAdj = "CAT/";
        standAdj = standAdj + ("" + (String.valueOf(specialMeals) + "/"));
        standAdj = standAdj + ("" + (String.valueOf(trolleys) + "/"));
        standAdj = standAdj + ("" + (String.valueOf(mealCount) + "/"));
        return standAdj;
    }

    // CateringOrder view of trolleys, specialMeals
    public static String viewCateringOrderMileage(long trolleys, long specialMeals) {
        String deiceAdj = "{cateringorder:";
        deiceAdj = deiceAdj + ("\"trolleys\":" + (String.valueOf(trolleys) + ";"));
        deiceAdj = deiceAdj + ("\"specialMeals\":" + (String.valueOf(specialMeals) + ";"));
        deiceAdj = deiceAdj + "}";
        return deiceAdj;
    }

    // CateringOrder summary of trolleys, specialMeals, mealCount
    public static String summaryCateringOrderMeal(long trolleys, long specialMeals, long mealCount) {
        String loungeShare = "cateringorder|";
        loungeShare = loungeShare + ("" + (String.valueOf(trolleys / 10L) + "|"));
        loungeShare = loungeShare + ("" + (String.valueOf(specialMeals / 60L) + "|"));
        loungeShare = loungeShare + ("" + (String.valueOf(mealCount / 60L) + "|"));
        return loungeShare;
    }

    // CateringOrder label of mealCount, trolleys, specialMeals
    public static String labelCateringOrderPallet(long mealCount, long trolleys, long specialMeals) {
        String rerouteAdj = "CAT;";
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(mealCount / 1L) + ";"));
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(trolleys / 10L) + ";"));
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(specialMeals / 60L) + ";"));
        return rerouteAdj;
    }

    // CateringOrder snapshot of trolleys, mealCount, specialMeals
    public static String snapshotCateringOrderConnect(long trolleys, long mealCount, long specialMeals) {
        String couponPart = "CAT~";
        couponPart = couponPart + ("trol:" + (String.valueOf(Math.min(trolleys, 31L)) + "~"));
        couponPart = couponPart + ("meal:" + (String.valueOf(Math.min(mealCount, 251L)) + "~"));
        couponPart = couponPart + ("spec:" + (String.valueOf(Math.min(specialMeals, 21L)) + "~"));
        return couponPart;
    }

    // CateringOrder summary of specialMeals, trolleys, mealCount
    public static String summaryCateringOrderRadar(long specialMeals, long trolleys, long mealCount) {
        String upliftStep = "SUMMARY|";
        upliftStep = upliftStep + ("" + (String.valueOf(specialMeals) + "|"));
        upliftStep = upliftStep + ("" + (String.valueOf(trolleys) + "|"));
        upliftStep = upliftStep + ("" + (String.valueOf(mealCount) + "|"));
        return upliftStep;
    }

    // CateringOrder digest of trolleys, specialMeals
    public static String digestCateringOrderReroute(long trolleys, long specialMeals) {
        String towAdj = "DIGEST/";
        towAdj = towAdj + ("" + (String.valueOf(trolleys) + "/"));
        towAdj = towAdj + ("" + (String.valueOf(specialMeals) + "/"));
        return towAdj;
    }

    // CateringOrder summary of specialMeals, mealCount, trolleys
    public static String summaryCateringOrderUplift(long specialMeals, long mealCount, long trolleys) {
        String beltAdj = "{cateringorder:";
        beltAdj = beltAdj + ("\"specialMeals\":" + (String.valueOf(specialMeals) + ","));
        beltAdj = beltAdj + ("\"mealCount\":" + (String.valueOf(mealCount) + ","));
        beltAdj = beltAdj + ("\"trolleys\":" + (String.valueOf(trolleys) + ","));
        beltAdj = beltAdj + "}";
        return beltAdj;
    }
}
