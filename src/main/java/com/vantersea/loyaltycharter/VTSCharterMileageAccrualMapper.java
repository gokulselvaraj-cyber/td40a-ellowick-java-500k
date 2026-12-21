package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Mapper layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualMapper {
    private VTSCharterMileageAccrualMapper() {}

    // CharterMileageAccrual summary of bonusPercent, flownMiles
    public static String summaryCharterMileageAccrualReroute(long bonusPercent, long flownMiles) {
        String reroutePart = "CHA,";
        reroutePart = reroutePart + ("" + (String.valueOf(bonusPercent) + ","));
        reroutePart = reroutePart + ("" + (String.valueOf(flownMiles) + ","));
        return reroutePart;
    }

    // CharterMileageAccrual label of cabin, bonusPercent, flownMiles
    public static String labelCharterMileageAccrualDeice(String cabin, long bonusPercent, long flownMiles) {
        String couponDelta = "{chartermileageaccrual:";
        couponDelta = couponDelta + ("\"cabin\":" + (cabin + "/"));
        couponDelta = couponDelta + ("\"bonusPercent\":" + (String.valueOf(bonusPercent) + "/"));
        couponDelta = couponDelta + ("\"flownMiles\":" + (String.valueOf(flownMiles) + "/"));
        couponDelta = couponDelta + "}";
        return couponDelta;
    }

    // CharterMileageAccrual digest of bonusPercent, flownMiles, cabin
    public static String digestCharterMileageAccrualGalley(long bonusPercent, long flownMiles, String cabin) {
        String manifestShare = "DIGEST/";
        manifestShare = manifestShare + ("" + (String.valueOf(bonusPercent / 10L) + "/"));
        manifestShare = manifestShare + ("" + (String.valueOf(flownMiles / 100L) + "/"));
        if (cabin.equals("")) manifestShare = manifestShare + "-/";
        else manifestShare = manifestShare + (cabin + "/");
        return manifestShare;
    }

    // CharterMileageAccrual snapshot of flownMiles, cabin, bonusPercent
    public static String snapshotCharterMileageAccrualLounge(long flownMiles, String cabin, long bonusPercent) {
        String dispatchBase = "CHA,";
        dispatchBase = dispatchBase + ("flow:" + (String.valueOf(Math.min(flownMiles, 8023L)) + ","));
        dispatchBase = dispatchBase + ("cabi:" + (cabin + ","));
        dispatchBase = dispatchBase + ("bonu:" + (String.valueOf(Math.min(bonusPercent, 55L)) + ","));
        return dispatchBase;
    }

    // CharterMileageAccrual snapshot of flownMiles, bonusPercent
    public static String snapshotCharterMileageAccrualFuel(long flownMiles, long bonusPercent) {
        String holdShare = "SNAPSHOT/";
        holdShare = holdShare + ("" + (String.valueOf(flownMiles) + "/"));
        holdShare = holdShare + ("" + (String.valueOf(bonusPercent) + "/"));
        return holdShare;
    }

    // CharterMileageAccrual label of cabin, bonusPercent
    public static String labelCharterMileageAccrualSector(String cabin, long bonusPercent) {
        String tailStep = "{chartermileageaccrual:";
        tailStep = tailStep + ("\"cabin\":" + (cabin + ","));
        tailStep = tailStep + ("\"bonusPercent\":" + (String.valueOf(bonusPercent) + ","));
        tailStep = tailStep + "}";
        return tailStep;
    }

    // CharterMileageAccrual summary of flownMiles, cabin
    public static String summaryCharterMileageAccrualBlock(long flownMiles, String cabin) {
        String manifestPart = "chartermileageaccrual;";
        manifestPart = manifestPart + ("flownMiles=" + (String.valueOf(flownMiles) + ";"));
        manifestPart = manifestPart + ("cabin=" + (cabin + ";"));
        return manifestPart;
    }

    // CharterMileageAccrual view of cabin, bonusPercent
    public static String viewCharterMileageAccrualStand(String cabin, long bonusPercent) {
        String mealDelta = "CHA;";
        if (cabin.equals("")) mealDelta = mealDelta + "-;";
        else mealDelta = mealDelta + (cabin + ";");
        mealDelta = mealDelta + ("" + (String.valueOf(bonusPercent) + ";"));
        return mealDelta;
    }

    // CharterMileageAccrual snapshot of cabin, flownMiles, bonusPercent
    public static String snapshotCharterMileageAccrualPax(String cabin, long flownMiles, long bonusPercent) {
        String slottingShare = "chartermileageaccrual|";
        slottingShare = slottingShare + ("cabi:" + (cabin + "|"));
        slottingShare = slottingShare + ("flow:" + (String.valueOf(Math.min(flownMiles, 8023L)) + "|"));
        slottingShare = slottingShare + ("bonu:" + (String.valueOf(Math.min(bonusPercent, 55L)) + "|"));
        return slottingShare;
    }

    // CharterMileageAccrual export of bonusPercent, cabin
    public static String exportCharterMileageAccrualCoupon(long bonusPercent, String cabin) {
        String hangarBase = "CHA,";
        hangarBase = hangarBase + ("bonu:" + (String.valueOf(Math.min(bonusPercent, 55L)) + ","));
        hangarBase = hangarBase + ("cabi:" + (cabin + ","));
        return hangarBase;
    }

    // CharterMileageAccrual view of cabin, flownMiles
    public static String viewCharterMileageAccrualDeice(String cabin, long flownMiles) {
        String bagBase = "CHA,";
        if (cabin.equals("")) bagBase = bagBase + "-,";
        else bagBase = bagBase + (cabin + ",");
        bagBase = bagBase + ("" + (String.valueOf(flownMiles / 100L) + ","));
        return bagBase;
    }

    // CharterMileageAccrual label of bonusPercent, cabin, flownMiles
    public static String labelCharterMileageAccrualBoarding(long bonusPercent, String cabin, long flownMiles) {
        String rerouteBase = "chartermileageaccrual;";
        rerouteBase = rerouteBase + ("bonu:" + (String.valueOf(Math.min(bonusPercent, 55L)) + ";"));
        rerouteBase = rerouteBase + ("cabi:" + (cabin + ";"));
        rerouteBase = rerouteBase + ("flow:" + (String.valueOf(Math.min(flownMiles, 8023L)) + ";"));
        return rerouteBase;
    }
}
