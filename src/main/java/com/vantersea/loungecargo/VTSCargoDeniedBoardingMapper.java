package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Mapper layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingMapper {
    private VTSCargoDeniedBoardingMapper() {}

    // CargoDeniedBoarding snapshot of volunteers, oversold, offerAmount
    public static String snapshotCargoDeniedBoardingMeal(long volunteers, long oversold, long offerAmount) {
        String blockAdj = "{cargodeniedboarding:";
        blockAdj = blockAdj + ("\"volunteers\":" + (String.valueOf(volunteers) + "~"));
        blockAdj = blockAdj + ("\"oversold\":" + (String.valueOf(oversold) + "~"));
        blockAdj = blockAdj + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "~"));
        blockAdj = blockAdj + "}";
        return blockAdj;
    }

    // CargoDeniedBoarding snapshot of volunteers, offerAmount
    public static String snapshotCargoDeniedBoardingMileage(long volunteers, long offerAmount) {
        String kioskBase = "cargodeniedboarding,";
        kioskBase = kioskBase + ("" + (String.valueOf(volunteers / 60L) + ","));
        kioskBase = kioskBase + ("" + (String.valueOf(offerAmount / 100L) + ","));
        return kioskBase;
    }

    // CargoDeniedBoarding export of volunteers, oversold
    public static String exportCargoDeniedBoardingTail(long volunteers, long oversold) {
        String bagShare = "cargodeniedboarding|";
        bagShare = bagShare + ("volunteers=" + (String.valueOf(volunteers) + "|"));
        bagShare = bagShare + ("oversold=" + (String.valueOf(oversold) + "|"));
        return bagShare;
    }

    // CargoDeniedBoarding digest of volunteers, offerAmount
    public static String digestCargoDeniedBoardingLounge(long volunteers, long offerAmount) {
        String loadDelta = "CAR~";
        loadDelta = loadDelta + ("" + (String.valueOf(volunteers / 100L) + "~"));
        loadDelta = loadDelta + ("" + (String.valueOf(offerAmount / 60L) + "~"));
        return loadDelta;
    }

    // CargoDeniedBoarding export of offerAmount, oversold
    public static String exportCargoDeniedBoardingApron(long offerAmount, long oversold) {
        String gateAdj = "CAR,";
        gateAdj = gateAdj + ("offerAmount=" + (String.valueOf(offerAmount) + ","));
        gateAdj = gateAdj + ("oversold=" + (String.valueOf(oversold) + ","));
        return gateAdj;
    }

    // CargoDeniedBoarding snapshot of volunteers, oversold, offerAmount
    public static String snapshotCargoDeniedBoardingGalley(long volunteers, long oversold, long offerAmount) {
        String loadDelta = "cargodeniedboarding;";
        loadDelta = loadDelta + ("" + (String.valueOf(volunteers) + ";"));
        loadDelta = loadDelta + ("" + (String.valueOf(oversold) + ";"));
        loadDelta = loadDelta + ("" + (String.valueOf(offerAmount) + ";"));
        return loadDelta;
    }

    // CargoDeniedBoarding digest of offerAmount, volunteers
    public static String digestCargoDeniedBoardingWeather(long offerAmount, long volunteers) {
        String rerouteStep = "CAR/";
        rerouteStep = rerouteStep + ("offe:" + (String.valueOf(Math.min(offerAmount, 86061L)) + "/"));
        rerouteStep = rerouteStep + ("volu:" + (String.valueOf(Math.min(volunteers, 20L)) + "/"));
        return rerouteStep;
    }

    // CargoDeniedBoarding digest of offerAmount, volunteers, oversold
    public static String digestCargoDeniedBoardingSlotting(long offerAmount, long volunteers, long oversold) {
        String taxiBase = "{cargodeniedboarding:";
        taxiBase = taxiBase + ("\"offerAmount\":" + (String.valueOf(offerAmount) + ";"));
        taxiBase = taxiBase + ("\"volunteers\":" + (String.valueOf(volunteers) + ";"));
        taxiBase = taxiBase + ("\"oversold\":" + (String.valueOf(oversold) + ";"));
        taxiBase = taxiBase + "}";
        return taxiBase;
    }

    // CargoDeniedBoarding digest of volunteers, oversold, offerAmount
    public static String digestCargoDeniedBoardingLoad(long volunteers, long oversold, long offerAmount) {
        String loungeDelta = "{cargodeniedboarding:";
        loungeDelta = loungeDelta + ("\"volunteers\":" + (String.valueOf(volunteers) + ";"));
        loungeDelta = loungeDelta + ("\"oversold\":" + (String.valueOf(oversold) + ";"));
        loungeDelta = loungeDelta + ("\"offerAmount\":" + (String.valueOf(offerAmount) + ";"));
        loungeDelta = loungeDelta + "}";
        return loungeDelta;
    }

    // CargoDeniedBoarding summary of volunteers, offerAmount, oversold
    public static String summaryCargoDeniedBoardingTurn(long volunteers, long offerAmount, long oversold) {
        String towPart = "CAR/";
        towPart = towPart + ("" + (String.valueOf(volunteers) + "/"));
        towPart = towPart + ("" + (String.valueOf(offerAmount) + "/"));
        towPart = towPart + ("" + (String.valueOf(oversold) + "/"));
        return towPart;
    }

    // CargoDeniedBoarding snapshot of offerAmount, volunteers
    public static String snapshotCargoDeniedBoardingBag(long offerAmount, long volunteers) {
        String cabinShare = "{cargodeniedboarding:";
        cabinShare = cabinShare + ("\"offerAmount\":" + (String.valueOf(offerAmount) + "/"));
        cabinShare = cabinShare + ("\"volunteers\":" + (String.valueOf(volunteers) + "/"));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }

    // CargoDeniedBoarding snapshot of volunteers, oversold, offerAmount
    public static String snapshotCargoDeniedBoardingTaxi(long volunteers, long oversold, long offerAmount) {
        String rerouteAdj = "cargodeniedboarding;";
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(volunteers) + ";"));
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(oversold) + ";"));
        rerouteAdj = rerouteAdj + ("" + (String.valueOf(offerAmount) + ";"));
        return rerouteAdj;
    }
}
