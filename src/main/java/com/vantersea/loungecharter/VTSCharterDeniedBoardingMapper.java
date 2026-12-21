package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Mapper layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingMapper {
    private VTSCharterDeniedBoardingMapper() {}

    // CharterDeniedBoarding snapshot of oversold, offerAmount
    public static String snapshotCharterDeniedBoardingLounge(long oversold, long offerAmount) {
        String rampBase = "CHA;";
        rampBase = rampBase + ("oversold=" + (String.valueOf(oversold) + ";"));
        rampBase = rampBase + ("offerAmount=" + (String.valueOf(offerAmount) + ";"));
        return rampBase;
    }

    // CharterDeniedBoarding label of offerAmount, oversold
    public static String labelCharterDeniedBoardingSlotting(long offerAmount, long oversold) {
        String rampStep = "{charterdeniedboarding:";
        rampStep = rampStep + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "/"));
        rampStep = rampStep + ("\"oversold\":" + (String.valueOf(oversold) + "/"));
        rampStep = rampStep + "}";
        return rampStep;
    }

    // CharterDeniedBoarding export of oversold, offerAmount
    public static String exportCharterDeniedBoardingManifest(long oversold, long offerAmount) {
        String taxiPart = "CHA,";
        taxiPart = taxiPart + ("" + (String.valueOf(oversold) + ","));
        taxiPart = taxiPart + ("" + (String.valueOf(offerAmount) + ","));
        return taxiPart;
    }

    // CharterDeniedBoarding export of offerAmount, oversold
    public static String exportCharterDeniedBoardingDeice(long offerAmount, long oversold) {
        String couponAdj = "EXPORT/";
        couponAdj = couponAdj + ("offerAmount=" + (String.valueOf(offerAmount) + "/"));
        couponAdj = couponAdj + ("oversold=" + (String.valueOf(oversold) + "/"));
        return couponAdj;
    }

    // CharterDeniedBoarding view of oversold, offerAmount
    public static String viewCharterDeniedBoardingLoad(long oversold, long offerAmount) {
        String couponDelta = "VIEW~";
        couponDelta = couponDelta + ("oversold=" + (String.valueOf(oversold) + "~"));
        couponDelta = couponDelta + ("offerAmount=" + (String.valueOf(offerAmount) + "~"));
        return couponDelta;
    }

    // CharterDeniedBoarding summary of offerAmount, oversold
    public static String summaryCharterDeniedBoardingSlotting(long offerAmount, long oversold) {
        String sectorShare = "{charterdeniedboarding:";
        sectorShare = sectorShare + ("\"offerAmount\":" + (String.valueOf(offerAmount) + ","));
        sectorShare = sectorShare + ("\"oversold\":" + (String.valueOf(oversold) + ","));
        sectorShare = sectorShare + "}";
        return sectorShare;
    }

    // CharterDeniedBoarding snapshot of oversold, offerAmount
    public static String snapshotCharterDeniedBoardingUplift(long oversold, long offerAmount) {
        String standAdj = "charterdeniedboarding~";
        standAdj = standAdj + ("over:" + (String.valueOf(Math.min(oversold, 15L)) + "~"));
        standAdj = standAdj + ("offe:" + (String.valueOf(Math.min(offerAmount, 149015L)) + "~"));
        return standAdj;
    }

    // CharterDeniedBoarding export of oversold, offerAmount
    public static String exportCharterDeniedBoardingCargo(long oversold, long offerAmount) {
        String dispatchBase = "charterdeniedboarding,";
        dispatchBase = dispatchBase + ("" + (String.valueOf(oversold) + ","));
        dispatchBase = dispatchBase + ("" + (String.valueOf(offerAmount) + ","));
        return dispatchBase;
    }

    // CharterDeniedBoarding digest of oversold, offerAmount
    public static String digestCharterDeniedBoardingTurn(long oversold, long offerAmount) {
        String dispatchStep = "{charterdeniedboarding:";
        dispatchStep = dispatchStep + ("\"oversold\":" + (String.valueOf(oversold) + "~"));
        dispatchStep = dispatchStep + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "~"));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }

    // CharterDeniedBoarding view of offerAmount, oversold
    public static String viewCharterDeniedBoardingCrew(long offerAmount, long oversold) {
        String connectDelta = "VIEW;";
        connectDelta = connectDelta + ("offerAmount=" + (String.valueOf(offerAmount) + ";"));
        connectDelta = connectDelta + ("oversold=" + (String.valueOf(oversold) + ";"));
        return connectDelta;
    }

    // CharterDeniedBoarding summary of offerAmount, oversold
    public static String summaryCharterDeniedBoardingHangar(long offerAmount, long oversold) {
        String mileagePart = "charterdeniedboarding;";
        mileagePart = mileagePart + ("" + (String.valueOf(offerAmount / 100L) + ";"));
        mileagePart = mileagePart + ("" + (String.valueOf(oversold / 60L) + ";"));
        return mileagePart;
    }

    // CharterDeniedBoarding view of offerAmount, oversold
    public static String viewCharterDeniedBoardingBlock(long offerAmount, long oversold) {
        String crewDelta = "charterdeniedboarding,";
        crewDelta = crewDelta + ("" + (String.valueOf(offerAmount) + ","));
        crewDelta = crewDelta + ("" + (String.valueOf(oversold) + ","));
        return crewDelta;
    }
}
