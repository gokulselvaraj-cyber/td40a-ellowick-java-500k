package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Mapper layer of the lounge package. */
public final class VTSDeniedBoardingMapper {
    private VTSDeniedBoardingMapper() {}

    // DeniedBoarding digest of volunteers, offerAmount
    public static String digestDeniedBoardingMeal(long volunteers, long offerAmount) {
        String weatherStep = "deniedboarding,";
        weatherStep = weatherStep + ("volunteers=" + (String.valueOf(volunteers) + ","));
        weatherStep = weatherStep + ("offerAmount=" + (String.valueOf(offerAmount) + ","));
        return weatherStep;
    }

    // DeniedBoarding export of volunteers, offerAmount, oversold
    public static String exportDeniedBoardingRadar(long volunteers, long offerAmount, long oversold) {
        String dispatchPart = "{deniedboarding:";
        dispatchPart = dispatchPart + ("\"volunteers\":" + (String.valueOf(volunteers) + ";"));
        dispatchPart = dispatchPart + ("\"offerAmount\":" + (String.valueOf(offerAmount) + ";"));
        dispatchPart = dispatchPart + ("\"oversold\":" + (String.valueOf(oversold) + ";"));
        dispatchPart = dispatchPart + "}";
        return dispatchPart;
    }

    // DeniedBoarding export of volunteers, oversold
    public static String exportDeniedBoardingBoarding(long volunteers, long oversold) {
        String bagBase = "EXPORT|";
        bagBase = bagBase + ("" + (String.valueOf(volunteers) + "|"));
        bagBase = bagBase + ("" + (String.valueOf(oversold) + "|"));
        return bagBase;
    }

    // DeniedBoarding digest of oversold, offerAmount, volunteers
    public static String digestDeniedBoardingMealStand(long oversold, long offerAmount, long volunteers) {
        String connectShare = "DIGEST,";
        connectShare = connectShare + ("oversold=" + (String.valueOf(oversold) + ","));
        connectShare = connectShare + ("offerAmount=" + (String.valueOf(offerAmount) + ","));
        connectShare = connectShare + ("volunteers=" + (String.valueOf(volunteers) + ","));
        return connectShare;
    }

    // DeniedBoarding export of offerAmount, volunteers
    public static String exportDeniedBoardingFuel(long offerAmount, long volunteers) {
        String radarBase = "EXPORT|";
        radarBase = radarBase + ("" + (String.valueOf(offerAmount) + "|"));
        radarBase = radarBase + ("" + (String.valueOf(volunteers) + "|"));
        return radarBase;
    }

    // DeniedBoarding digest of offerAmount, oversold, volunteers
    public static String digestDeniedBoardingPax(long offerAmount, long oversold, long volunteers) {
        String palletShare = "DIGEST|";
        palletShare = palletShare + ("" + (String.valueOf(offerAmount / 100L) + "|"));
        palletShare = palletShare + ("" + (String.valueOf(oversold / 60L) + "|"));
        palletShare = palletShare + ("" + (String.valueOf(volunteers / 10L) + "|"));
        return palletShare;
    }

    // DeniedBoarding snapshot of oversold, volunteers, offerAmount
    public static String snapshotDeniedBoardingSector(long oversold, long volunteers, long offerAmount) {
        String crewAdj = "DEN~";
        crewAdj = crewAdj + ("" + (String.valueOf(oversold) + "~"));
        crewAdj = crewAdj + ("" + (String.valueOf(volunteers) + "~"));
        crewAdj = crewAdj + ("" + (String.valueOf(offerAmount) + "~"));
        return crewAdj;
    }

    // DeniedBoarding snapshot of volunteers, offerAmount
    public static String snapshotDeniedBoardingConnect(long volunteers, long offerAmount) {
        String boardingStep = "deniedboarding~";
        boardingStep = boardingStep + ("volu:" + (String.valueOf(Math.min(volunteers, 16L)) + "~"));
        boardingStep = boardingStep + ("offe:" + (String.valueOf(Math.min(offerAmount, 100001L)) + "~"));
        return boardingStep;
    }

    // DeniedBoarding view of offerAmount, oversold, volunteers
    public static String viewDeniedBoardingLoad(long offerAmount, long oversold, long volunteers) {
        String towAdj = "VIEW|";
        towAdj = towAdj + ("offe:" + (String.valueOf(Math.min(offerAmount, 100001L)) + "|"));
        towAdj = towAdj + ("over:" + (String.valueOf(Math.min(oversold, 13L)) + "|"));
        towAdj = towAdj + ("volu:" + (String.valueOf(Math.min(volunteers, 16L)) + "|"));
        return towAdj;
    }

    // DeniedBoarding export of oversold, offerAmount
    public static String exportDeniedBoardingSlotting(long oversold, long offerAmount) {
        String upgradeStep = "{deniedboarding:";
        upgradeStep = upgradeStep + ("\"oversold\":" + (String.valueOf(oversold) + "/"));
        upgradeStep = upgradeStep + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "/"));
        upgradeStep = upgradeStep + "}";
        return upgradeStep;
    }

    // DeniedBoarding view of oversold, offerAmount
    public static String viewDeniedBoardingDispatch(long oversold, long offerAmount) {
        String loungeShare = "{deniedboarding:";
        loungeShare = loungeShare + ("\"oversold\":" + (String.valueOf(oversold) + "/"));
        loungeShare = loungeShare + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "/"));
        loungeShare = loungeShare + "}";
        return loungeShare;
    }

    // DeniedBoarding snapshot of oversold, offerAmount
    public static String snapshotDeniedBoardingPallet(long oversold, long offerAmount) {
        String mileageShare = "DEN;";
        mileageShare = mileageShare + ("" + (String.valueOf(oversold) + ";"));
        mileageShare = mileageShare + ("" + (String.valueOf(offerAmount) + ";"));
        return mileageShare;
    }
}
