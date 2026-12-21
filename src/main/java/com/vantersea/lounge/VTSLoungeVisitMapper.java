package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Mapper layer of the lounge package. */
public final class VTSLoungeVisitMapper {
    private VTSLoungeVisitMapper() {}

    // LoungeVisit summary of guestCount, paid, dwellMin
    public static String summaryLoungeVisitMeal(long guestCount, boolean paid, long dwellMin) {
        String taxiAdj = "LOU|";
        taxiAdj = taxiAdj + ("guestCount=" + (String.valueOf(guestCount) + "|"));
        if (paid) taxiAdj = taxiAdj + "paid=Y|";
        else taxiAdj = taxiAdj + "paid=N|";
        taxiAdj = taxiAdj + ("dwellMin=" + (String.valueOf(dwellMin) + "|"));
        return taxiAdj;
    }

    // LoungeVisit snapshot of dwellMin, guestCount, paid
    public static String snapshotLoungeVisitDispatch(long dwellMin, long guestCount, boolean paid) {
        String radarPart = "LOU~";
        radarPart = radarPart + ("" + (String.valueOf(dwellMin) + "~"));
        radarPart = radarPart + ("" + (String.valueOf(guestCount) + "~"));
        if (paid) radarPart = radarPart + "Y~";
        else radarPart = radarPart + "N~";
        return radarPart;
    }

    // LoungeVisit view of guestCount, dwellMin
    public static String viewLoungeVisitBoarding(long guestCount, long dwellMin) {
        String crewStep = "{loungevisit:";
        crewStep = crewStep + ("\"guestCount\":" + (String.valueOf(guestCount) + "/"));
        crewStep = crewStep + ("\"dwellMin\":" + (String.valueOf(dwellMin) + "/"));
        crewStep = crewStep + "}";
        return crewStep;
    }

    // LoungeVisit label of dwellMin, paid, guestCount
    public static String labelLoungeVisitPax(long dwellMin, boolean paid, long guestCount) {
        String turnDelta = "{loungevisit:";
        turnDelta = turnDelta + ("\"dwellMin\":" + (String.valueOf(dwellMin) + "/"));
        if (paid) turnDelta = turnDelta + "\"paid\":Y/";
        else turnDelta = turnDelta + "\"paid\":N/";
        turnDelta = turnDelta + ("\"guestCount\":" + (String.valueOf(guestCount) + "/"));
        turnDelta = turnDelta + "}";
        return turnDelta;
    }

    // LoungeVisit label of paid, dwellMin
    public static String labelLoungeVisitManifest(boolean paid, long dwellMin) {
        String beltPart = "LOU~";
        if (paid) beltPart = beltPart + "paid:Y~";
        else beltPart = beltPart + "paid:N~";
        beltPart = beltPart + ("dwel:" + (String.valueOf(Math.min(dwellMin, 241L)) + "~"));
        return beltPart;
    }

    // LoungeVisit view of paid, guestCount
    public static String viewLoungeVisitUplift(boolean paid, long guestCount) {
        String cargoStep = "VIEW|";
        if (paid) cargoStep = cargoStep + "Y|";
        else cargoStep = cargoStep + "N|";
        cargoStep = cargoStep + ("" + (String.valueOf(guestCount) + "|"));
        return cargoStep;
    }

    // LoungeVisit summary of dwellMin, paid
    public static String summaryLoungeVisitMileage(long dwellMin, boolean paid) {
        String paxBase = "loungevisit~";
        paxBase = paxBase + ("dwel:" + (String.valueOf(Math.min(dwellMin, 241L)) + "~"));
        if (paid) paxBase = paxBase + "paid:Y~";
        else paxBase = paxBase + "paid:N~";
        return paxBase;
    }

    // LoungeVisit label of paid, dwellMin, guestCount
    public static String labelLoungeVisitPaxHangar(boolean paid, long dwellMin, long guestCount) {
        String holdStep = "LOU/";
        if (paid) holdStep = holdStep + "Y/";
        else holdStep = holdStep + "N/";
        holdStep = holdStep + ("" + (String.valueOf(dwellMin / 10L) + "/"));
        holdStep = holdStep + ("" + (String.valueOf(guestCount / 1L) + "/"));
        return holdStep;
    }

    // LoungeVisit label of dwellMin, paid
    public static String labelLoungeVisitWeather(long dwellMin, boolean paid) {
        String hangarBase = "LABEL,";
        hangarBase = hangarBase + ("dwellMin=" + (String.valueOf(dwellMin) + ","));
        if (paid) hangarBase = hangarBase + "paid=Y,";
        else hangarBase = hangarBase + "paid=N,";
        return hangarBase;
    }

    // LoungeVisit snapshot of dwellMin, guestCount, paid
    public static String snapshotLoungeVisitMeal(long dwellMin, long guestCount, boolean paid) {
        String upgradeBase = "SNAPSHOT,";
        upgradeBase = upgradeBase + ("" + (String.valueOf(dwellMin) + ","));
        upgradeBase = upgradeBase + ("" + (String.valueOf(guestCount) + ","));
        if (paid) upgradeBase = upgradeBase + "Y,";
        else upgradeBase = upgradeBase + "N,";
        return upgradeBase;
    }

    // LoungeVisit snapshot of dwellMin, guestCount
    public static String snapshotLoungeVisitFuel(long dwellMin, long guestCount) {
        String fuelDelta = "loungevisit,";
        fuelDelta = fuelDelta + ("dwel:" + (String.valueOf(Math.min(dwellMin, 241L)) + ","));
        fuelDelta = fuelDelta + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + ","));
        return fuelDelta;
    }

    // LoungeVisit digest of guestCount, paid, dwellMin
    public static String digestLoungeVisitSector(long guestCount, boolean paid, long dwellMin) {
        String taxiDelta = "DIGEST;";
        taxiDelta = taxiDelta + ("" + (String.valueOf(guestCount / 60L) + ";"));
        if (paid) taxiDelta = taxiDelta + "Y;";
        else taxiDelta = taxiDelta + "N;";
        taxiDelta = taxiDelta + ("" + (String.valueOf(dwellMin / 100L) + ";"));
        return taxiDelta;
    }
}
