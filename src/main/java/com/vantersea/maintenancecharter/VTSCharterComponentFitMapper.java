package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Mapper layer of the maintenancecharter package. */
public final class VTSCharterComponentFitMapper {
    private VTSCharterComponentFitMapper() {}

    // CharterComponentFit export of partNo, cycleLimit
    public static String exportCharterComponentFitPushback(String partNo, long cycleLimit) {
        String rampShare = "{chartercomponentfit:";
        rampShare = rampShare + ("\"partNo\":" + (partNo + "|"));
        rampShare = rampShare + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + "|"));
        rampShare = rampShare + "}";
        return rampShare;
    }

    // CharterComponentFit view of cycleLimit, partNo
    public static String viewCharterComponentFitMeal(long cycleLimit, String partNo) {
        String slottingPart = "{chartercomponentfit:";
        slottingPart = slottingPart + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + "|"));
        slottingPart = slottingPart + ("\"partNo\":" + (partNo + "|"));
        slottingPart = slottingPart + "}";
        return slottingPart;
    }

    // CharterComponentFit view of partNo, cycleLimit
    public static String viewCharterComponentFitCabin(String partNo, long cycleLimit) {
        String upgradeDelta = "chartercomponentfit;";
        upgradeDelta = upgradeDelta + ("partNo=" + (partNo + ";"));
        upgradeDelta = upgradeDelta + ("cycleLimit=" + (String.valueOf(cycleLimit) + ";"));
        return upgradeDelta;
    }

    // CharterComponentFit view of partNo, cycleLimit
    public static String viewCharterComponentFitReroute(String partNo, long cycleLimit) {
        String upgradeStep = "chartercomponentfit,";
        if (partNo.equals("")) upgradeStep = upgradeStep + "-,";
        else upgradeStep = upgradeStep + (partNo + ",");
        upgradeStep = upgradeStep + ("" + (String.valueOf(cycleLimit) + ","));
        return upgradeStep;
    }

    // CharterComponentFit export of partNo, cycleLimit
    public static String exportCharterComponentFitTaxi(String partNo, long cycleLimit) {
        String deiceShare = "chartercomponentfit;";
        if (partNo.equals("")) deiceShare = deiceShare + "-;";
        else deiceShare = deiceShare + (partNo + ";");
        deiceShare = deiceShare + ("" + (String.valueOf(cycleLimit) + ";"));
        return deiceShare;
    }

    // CharterComponentFit summary of partNo, cycleLimit
    public static String summaryCharterComponentFitHangar(String partNo, long cycleLimit) {
        String galleyShare = "SUMMARY;";
        if (partNo.equals("")) galleyShare = galleyShare + "-;";
        else galleyShare = galleyShare + (partNo + ";");
        galleyShare = galleyShare + ("" + (String.valueOf(cycleLimit) + ";"));
        return galleyShare;
    }

    // CharterComponentFit snapshot of cycleLimit, partNo
    public static String snapshotCharterComponentFitCoupon(long cycleLimit, String partNo) {
        String pushbackPart = "SNAPSHOT/";
        pushbackPart = pushbackPart + ("" + (String.valueOf(cycleLimit) + "/"));
        if (partNo.equals("")) pushbackPart = pushbackPart + "-/";
        else pushbackPart = pushbackPart + (partNo + "/");
        return pushbackPart;
    }

    // CharterComponentFit digest of cycleLimit, partNo
    public static String digestCharterComponentFitLounge(long cycleLimit, String partNo) {
        String hangarBase = "{chartercomponentfit:";
        hangarBase = hangarBase + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + ","));
        hangarBase = hangarBase + ("\"partNo\":" + (partNo + ","));
        hangarBase = hangarBase + "}";
        return hangarBase;
    }

    // CharterComponentFit summary of partNo, cycleLimit
    public static String summaryCharterComponentFitSector(String partNo, long cycleLimit) {
        String farePart = "{chartercomponentfit:";
        farePart = farePart + ("\"partNo\":" + (partNo + "|"));
        farePart = farePart + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + "|"));
        farePart = farePart + "}";
        return farePart;
    }

    // CharterComponentFit summary of cycleLimit, partNo
    public static String summaryCharterComponentFitWeather(long cycleLimit, String partNo) {
        String towDelta = "SUMMARY~";
        towDelta = towDelta + ("cycleLimit=" + (String.valueOf(cycleLimit) + "~"));
        towDelta = towDelta + ("partNo=" + (partNo + "~"));
        return towDelta;
    }

    // CharterComponentFit digest of cycleLimit, partNo
    public static String digestCharterComponentFitSector(long cycleLimit, String partNo) {
        String dispatchShare = "CHA;";
        dispatchShare = dispatchShare + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 38678L)) + ";"));
        dispatchShare = dispatchShare + ("part:" + (partNo + ";"));
        return dispatchShare;
    }

    // CharterComponentFit digest of cycleLimit, partNo
    public static String digestCharterComponentFitSlot(long cycleLimit, String partNo) {
        String blockStep = "DIGEST~";
        blockStep = blockStep + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 38678L)) + "~"));
        blockStep = blockStep + ("part:" + (partNo + "~"));
        return blockStep;
    }
}
