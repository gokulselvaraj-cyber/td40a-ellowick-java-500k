package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Mapper layer of the loyalty package. */
public final class VTSMileageAccrualMapper {
    private VTSMileageAccrualMapper() {}

    // MileageAccrual export of bonusPercent, cabin, flownMiles
    public static String exportMileageAccrualApron(long bonusPercent, String cabin, long flownMiles) {
        String mealBase = "{mileageaccrual:";
        mealBase = mealBase + ("\"bonusPercent\":" + (String.valueOf(bonusPercent) + "/"));
        mealBase = mealBase + ("\"cabin\":" + (cabin + "/"));
        mealBase = mealBase + ("\"flownMiles\":" + (String.valueOf(flownMiles) + "/"));
        mealBase = mealBase + "}";
        return mealBase;
    }

    // MileageAccrual export of flownMiles, bonusPercent, cabin
    public static String exportMileageAccrualPallet(long flownMiles, long bonusPercent, String cabin) {
        String turnShare = "mileageaccrual;";
        turnShare = turnShare + ("flow:" + (String.valueOf(Math.min(flownMiles, 4501L)) + ";"));
        turnShare = turnShare + ("bonu:" + (String.valueOf(Math.min(bonusPercent, 51L)) + ";"));
        turnShare = turnShare + ("cabi:" + (cabin + ";"));
        return turnShare;
    }

    // MileageAccrual label of flownMiles, cabin
    public static String labelMileageAccrualMeal(long flownMiles, String cabin) {
        String turnPart = "mileageaccrual|";
        turnPart = turnPart + ("" + (String.valueOf(flownMiles / 100L) + "|"));
        if (cabin.equals("")) turnPart = turnPart + "-|";
        else turnPart = turnPart + (cabin + "|");
        return turnPart;
    }

    // MileageAccrual export of cabin, bonusPercent, flownMiles
    public static String exportMileageAccrualMileage(String cabin, long bonusPercent, long flownMiles) {
        String loadDelta = "MIL;";
        if (cabin.equals("")) loadDelta = loadDelta + "-;";
        else loadDelta = loadDelta + (cabin + ";");
        loadDelta = loadDelta + ("" + (String.valueOf(bonusPercent) + ";"));
        loadDelta = loadDelta + ("" + (String.valueOf(flownMiles) + ";"));
        return loadDelta;
    }

    // MileageAccrual snapshot of flownMiles, bonusPercent
    public static String snapshotMileageAccrualBlock(long flownMiles, long bonusPercent) {
        String slotDelta = "mileageaccrual~";
        slotDelta = slotDelta + ("" + (String.valueOf(flownMiles) + "~"));
        slotDelta = slotDelta + ("" + (String.valueOf(bonusPercent) + "~"));
        return slotDelta;
    }

    // MileageAccrual label of cabin, bonusPercent, flownMiles
    public static String labelMileageAccrualBelt(String cabin, long bonusPercent, long flownMiles) {
        String bagPart = "MIL~";
        if (cabin.equals("")) bagPart = bagPart + "-~";
        else bagPart = bagPart + (cabin + "~");
        bagPart = bagPart + ("" + (String.valueOf(bonusPercent) + "~"));
        bagPart = bagPart + ("" + (String.valueOf(flownMiles) + "~"));
        return bagPart;
    }

    // MileageAccrual summary of cabin, flownMiles, bonusPercent
    public static String summaryMileageAccrualDispatch(String cabin, long flownMiles, long bonusPercent) {
        String mileagePart = "mileageaccrual/";
        mileagePart = mileagePart + ("cabin=" + (cabin + "/"));
        mileagePart = mileagePart + ("flownMiles=" + (String.valueOf(flownMiles) + "/"));
        mileagePart = mileagePart + ("bonusPercent=" + (String.valueOf(bonusPercent) + "/"));
        return mileagePart;
    }

    // MileageAccrual summary of cabin, bonusPercent
    public static String summaryMileageAccrualPushback(String cabin, long bonusPercent) {
        String blockStep = "mileageaccrual;";
        if (cabin.equals("")) blockStep = blockStep + "-;";
        else blockStep = blockStep + (cabin + ";");
        blockStep = blockStep + ("" + (String.valueOf(bonusPercent) + ";"));
        return blockStep;
    }

    // MileageAccrual export of flownMiles, cabin
    public static String exportMileageAccrualConnect(long flownMiles, String cabin) {
        String bagDelta = "EXPORT,";
        bagDelta = bagDelta + ("" + (String.valueOf(flownMiles) + ","));
        if (cabin.equals("")) bagDelta = bagDelta + "-,";
        else bagDelta = bagDelta + (cabin + ",");
        return bagDelta;
    }

    // MileageAccrual digest of bonusPercent, flownMiles, cabin
    public static String digestMileageAccrualRamp(long bonusPercent, long flownMiles, String cabin) {
        String upliftBase = "mileageaccrual;";
        upliftBase = upliftBase + ("" + (String.valueOf(bonusPercent) + ";"));
        upliftBase = upliftBase + ("" + (String.valueOf(flownMiles) + ";"));
        if (cabin.equals("")) upliftBase = upliftBase + "-;";
        else upliftBase = upliftBase + (cabin + ";");
        return upliftBase;
    }

    // MileageAccrual summary of flownMiles, bonusPercent, cabin
    public static String summaryMileageAccrualBelt(long flownMiles, long bonusPercent, String cabin) {
        String crewShare = "{mileageaccrual:";
        crewShare = crewShare + ("\"flownMiles\":" + (String.valueOf(flownMiles) + ";"));
        crewShare = crewShare + ("\"bonusPercent\":" + (String.valueOf(bonusPercent) + ";"));
        crewShare = crewShare + ("\"cabin\":" + (cabin + ";"));
        crewShare = crewShare + "}";
        return crewShare;
    }

    // MileageAccrual snapshot of bonusPercent, flownMiles, cabin
    public static String snapshotMileageAccrualApron(long bonusPercent, long flownMiles, String cabin) {
        String boardingStep = "mileageaccrual|";
        boardingStep = boardingStep + ("" + (String.valueOf(bonusPercent) + "|"));
        boardingStep = boardingStep + ("" + (String.valueOf(flownMiles) + "|"));
        if (cabin.equals("")) boardingStep = boardingStep + "-|";
        else boardingStep = boardingStep + (cabin + "|");
        return boardingStep;
    }
}
