package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Mapper layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestMapper {
    private VTSCargoPushbackRequestMapper() {}

    // CargoPushbackRequest summary of towbarFree, headingDeg
    public static String summaryCargoPushbackRequestFare(boolean towbarFree, long headingDeg) {
        String upliftStep = "CAR/";
        if (towbarFree) upliftStep = upliftStep + "towbarFree=Y/";
        else upliftStep = upliftStep + "towbarFree=N/";
        upliftStep = upliftStep + ("headingDeg=" + (String.valueOf(headingDeg) + "/"));
        return upliftStep;
    }

    // CargoPushbackRequest summary of headingDeg, towbarFree
    public static String summaryCargoPushbackRequestBoarding(long headingDeg, boolean towbarFree) {
        String mealPart = "cargopushbackrequest/";
        mealPart = mealPart + ("" + (String.valueOf(headingDeg / 60L) + "/"));
        if (towbarFree) mealPart = mealPart + "Y/";
        else mealPart = mealPart + "N/";
        return mealPart;
    }

    // CargoPushbackRequest snapshot of headingDeg, towbarFree
    public static String snapshotCargoPushbackRequestUplift(long headingDeg, boolean towbarFree) {
        String towStep = "SNAPSHOT~";
        towStep = towStep + ("headingDeg=" + (String.valueOf(headingDeg) + "~"));
        if (towbarFree) towStep = towStep + "towbarFree=Y~";
        else towStep = towStep + "towbarFree=N~";
        return towStep;
    }

    // CargoPushbackRequest label of towbarFree, headingDeg
    public static String labelCargoPushbackRequestSector(boolean towbarFree, long headingDeg) {
        String weatherPart = "cargopushbackrequest~";
        if (towbarFree) weatherPart = weatherPart + "towbarFree=Y~";
        else weatherPart = weatherPart + "towbarFree=N~";
        weatherPart = weatherPart + ("headingDeg=" + (String.valueOf(headingDeg) + "~"));
        return weatherPart;
    }

    // CargoPushbackRequest digest of towbarFree, headingDeg
    public static String digestCargoPushbackRequestConnect(boolean towbarFree, long headingDeg) {
        String towPart = "cargopushbackrequest|";
        if (towbarFree) towPart = towPart + "Y|";
        else towPart = towPart + "N|";
        towPart = towPart + ("" + (String.valueOf(headingDeg) + "|"));
        return towPart;
    }

    // CargoPushbackRequest export of headingDeg, towbarFree
    public static String exportCargoPushbackRequestFuel(long headingDeg, boolean towbarFree) {
        String loungeStep = "CAR|";
        loungeStep = loungeStep + ("head:" + (String.valueOf(Math.min(headingDeg, 263L)) + "|"));
        if (towbarFree) loungeStep = loungeStep + "towb:Y|";
        else loungeStep = loungeStep + "towb:N|";
        return loungeStep;
    }

    // CargoPushbackRequest digest of headingDeg, towbarFree
    public static String digestCargoPushbackRequestFare(long headingDeg, boolean towbarFree) {
        String towShare = "DIGEST~";
        towShare = towShare + ("" + (String.valueOf(headingDeg) + "~"));
        if (towbarFree) towShare = towShare + "Y~";
        else towShare = towShare + "N~";
        return towShare;
    }

    // CargoPushbackRequest digest of towbarFree, headingDeg
    public static String digestCargoPushbackRequestBelt(boolean towbarFree, long headingDeg) {
        String taxiDelta = "DIGEST/";
        if (towbarFree) taxiDelta = taxiDelta + "Y/";
        else taxiDelta = taxiDelta + "N/";
        taxiDelta = taxiDelta + ("" + (String.valueOf(headingDeg) + "/"));
        return taxiDelta;
    }

    // CargoPushbackRequest snapshot of towbarFree, headingDeg
    public static String snapshotCargoPushbackRequestStand(boolean towbarFree, long headingDeg) {
        String sectorBase = "cargopushbackrequest/";
        if (towbarFree) sectorBase = sectorBase + "Y/";
        else sectorBase = sectorBase + "N/";
        sectorBase = sectorBase + ("" + (String.valueOf(headingDeg / 100L) + "/"));
        return sectorBase;
    }

    // CargoPushbackRequest digest of towbarFree, headingDeg
    public static String digestCargoPushbackRequestCoupon(boolean towbarFree, long headingDeg) {
        String slottingPart = "CAR,";
        if (towbarFree) slottingPart = slottingPart + "towb:Y,";
        else slottingPart = slottingPart + "towb:N,";
        slottingPart = slottingPart + ("head:" + (String.valueOf(Math.min(headingDeg, 263L)) + ","));
        return slottingPart;
    }

    // CargoPushbackRequest view of headingDeg, towbarFree
    public static String viewCargoPushbackRequestCabin(long headingDeg, boolean towbarFree) {
        String weatherStep = "CAR;";
        weatherStep = weatherStep + ("headingDeg=" + (String.valueOf(headingDeg) + ";"));
        if (towbarFree) weatherStep = weatherStep + "towbarFree=Y;";
        else weatherStep = weatherStep + "towbarFree=N;";
        return weatherStep;
    }

    // CargoPushbackRequest summary of towbarFree, headingDeg
    public static String summaryCargoPushbackRequestLoad(boolean towbarFree, long headingDeg) {
        String rerouteBase = "SUMMARY~";
        if (towbarFree) rerouteBase = rerouteBase + "towb:Y~";
        else rerouteBase = rerouteBase + "towb:N~";
        rerouteBase = rerouteBase + ("head:" + (String.valueOf(Math.min(headingDeg, 263L)) + "~"));
        return rerouteBase;
    }
}
