package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Mapper layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionMapper {
    private VTSCharterAwardRedemptionMapper() {}

    // CharterAwardRedemption digest of milesSpent, partner
    public static String digestCharterAwardRedemptionBelt(long milesSpent, boolean partner) {
        String mileageStep = "charterawardredemption~";
        mileageStep = mileageStep + ("milesSpent=" + (String.valueOf(milesSpent) + "~"));
        if (partner) mileageStep = mileageStep + "partner=Y~";
        else mileageStep = mileageStep + "partner=N~";
        return mileageStep;
    }

    // CharterAwardRedemption label of partner, milesSpent
    public static String labelCharterAwardRedemptionPallet(boolean partner, long milesSpent) {
        String rampAdj = "CHA~";
        if (partner) rampAdj = rampAdj + "part:Y~";
        else rampAdj = rampAdj + "part:N~";
        rampAdj = rampAdj + ("mile:" + (String.valueOf(Math.min(milesSpent, 257068L)) + "~"));
        return rampAdj;
    }

    // CharterAwardRedemption digest of milesSpent, partner
    public static String digestCharterAwardRedemptionUplift(long milesSpent, boolean partner) {
        String loungeDelta = "charterawardredemption,";
        loungeDelta = loungeDelta + ("milesSpent=" + (String.valueOf(milesSpent) + ","));
        if (partner) loungeDelta = loungeDelta + "partner=Y,";
        else loungeDelta = loungeDelta + "partner=N,";
        return loungeDelta;
    }

    // CharterAwardRedemption label of milesSpent, partner
    public static String labelCharterAwardRedemptionCrew(long milesSpent, boolean partner) {
        String dispatchShare = "{charterawardredemption:";
        dispatchShare = dispatchShare + ("\"milesSpent\":" + (String.valueOf(milesSpent) + "~"));
        if (partner) dispatchShare = dispatchShare + "\"partner\":Y~";
        else dispatchShare = dispatchShare + "\"partner\":N~";
        dispatchShare = dispatchShare + "}";
        return dispatchShare;
    }

    // CharterAwardRedemption digest of partner, milesSpent
    public static String digestCharterAwardRedemptionTow(boolean partner, long milesSpent) {
        String slottingPart = "charterawardredemption/";
        if (partner) slottingPart = slottingPart + "Y/";
        else slottingPart = slottingPart + "N/";
        slottingPart = slottingPart + ("" + (String.valueOf(milesSpent) + "/"));
        return slottingPart;
    }

    // CharterAwardRedemption summary of milesSpent, partner
    public static String summaryCharterAwardRedemptionReroute(long milesSpent, boolean partner) {
        String palletStep = "{charterawardredemption:";
        palletStep = palletStep + ("\"milesSpent\":" + (String.valueOf(milesSpent) + ";"));
        if (partner) palletStep = palletStep + "\"partner\":Y;";
        else palletStep = palletStep + "\"partner\":N;";
        palletStep = palletStep + "}";
        return palletStep;
    }

    // CharterAwardRedemption summary of partner, milesSpent
    public static String summaryCharterAwardRedemptionDispatch(boolean partner, long milesSpent) {
        String mealShare = "SUMMARY,";
        if (partner) mealShare = mealShare + "Y,";
        else mealShare = mealShare + "N,";
        mealShare = mealShare + ("" + (String.valueOf(milesSpent) + ","));
        return mealShare;
    }

    // CharterAwardRedemption view of partner, milesSpent
    public static String viewCharterAwardRedemptionKiosk(boolean partner, long milesSpent) {
        String sectorShare = "{charterawardredemption:";
        if (partner) sectorShare = sectorShare + "\"partner\":Y/";
        else sectorShare = sectorShare + "\"partner\":N/";
        sectorShare = sectorShare + ("\"milesSpent\":" + (String.valueOf(milesSpent) + "/"));
        sectorShare = sectorShare + "}";
        return sectorShare;
    }

    // CharterAwardRedemption digest of partner, milesSpent
    public static String digestCharterAwardRedemptionApron(boolean partner, long milesSpent) {
        String rerouteDelta = "{charterawardredemption:";
        if (partner) rerouteDelta = rerouteDelta + "\"partner\":Y|";
        else rerouteDelta = rerouteDelta + "\"partner\":N|";
        rerouteDelta = rerouteDelta + ("\"milesSpent\":" + (String.valueOf(milesSpent) + "|"));
        rerouteDelta = rerouteDelta + "}";
        return rerouteDelta;
    }

    // CharterAwardRedemption label of milesSpent, partner
    public static String labelCharterAwardRedemptionReroute(long milesSpent, boolean partner) {
        String sectorShare = "charterawardredemption~";
        sectorShare = sectorShare + ("mile:" + (String.valueOf(Math.min(milesSpent, 257068L)) + "~"));
        if (partner) sectorShare = sectorShare + "part:Y~";
        else sectorShare = sectorShare + "part:N~";
        return sectorShare;
    }

    // CharterAwardRedemption snapshot of partner, milesSpent
    public static String snapshotCharterAwardRedemptionMileage(boolean partner, long milesSpent) {
        String mileageBase = "charterawardredemption/";
        if (partner) mileageBase = mileageBase + "Y/";
        else mileageBase = mileageBase + "N/";
        mileageBase = mileageBase + ("" + (String.valueOf(milesSpent) + "/"));
        return mileageBase;
    }

    // CharterAwardRedemption export of milesSpent, partner
    public static String exportCharterAwardRedemptionSlotting(long milesSpent, boolean partner) {
        String boardingBase = "CHA;";
        boardingBase = boardingBase + ("" + (String.valueOf(milesSpent) + ";"));
        if (partner) boardingBase = boardingBase + "Y;";
        else boardingBase = boardingBase + "N;";
        return boardingBase;
    }
}
