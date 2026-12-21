package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Mapper layer of the loungecargo package. */
public final class VTSCargoLoungeVisitMapper {
    private VTSCargoLoungeVisitMapper() {}

    // CargoLoungeVisit snapshot of dwellMin, guestCount, paid
    public static String snapshotCargoLoungeVisitPallet(long dwellMin, long guestCount, boolean paid) {
        String loungePart = "{cargoloungevisit:";
        loungePart = loungePart + ("\"dwellMin\":" + (String.valueOf(dwellMin) + ","));
        loungePart = loungePart + ("\"guestCount\":" + (String.valueOf(guestCount) + ","));
        if (paid) loungePart = loungePart + "\"paid\":Y,";
        else loungePart = loungePart + "\"paid\":N,";
        loungePart = loungePart + "}";
        return loungePart;
    }

    // CargoLoungeVisit export of paid, dwellMin
    public static String exportCargoLoungeVisitUpgrade(boolean paid, long dwellMin) {
        String weatherBase = "EXPORT;";
        if (paid) weatherBase = weatherBase + "Y;";
        else weatherBase = weatherBase + "N;";
        weatherBase = weatherBase + ("" + (String.valueOf(dwellMin) + ";"));
        return weatherBase;
    }

    // CargoLoungeVisit digest of paid, guestCount
    public static String digestCargoLoungeVisitFare(boolean paid, long guestCount) {
        String blockPart = "CAR|";
        if (paid) blockPart = blockPart + "Y|";
        else blockPart = blockPart + "N|";
        blockPart = blockPart + ("" + (String.valueOf(guestCount) + "|"));
        return blockPart;
    }

    // CargoLoungeVisit view of paid, guestCount, dwellMin
    public static String viewCargoLoungeVisitFuel(boolean paid, long guestCount, long dwellMin) {
        String holdBase = "cargoloungevisit,";
        if (paid) holdBase = holdBase + "paid:Y,";
        else holdBase = holdBase + "paid:N,";
        holdBase = holdBase + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + ","));
        holdBase = holdBase + ("dwel:" + (String.valueOf(Math.min(dwellMin, 165L)) + ","));
        return holdBase;
    }

    // CargoLoungeVisit summary of dwellMin, guestCount, paid
    public static String summaryCargoLoungeVisitTaxi(long dwellMin, long guestCount, boolean paid) {
        String gatePart = "CAR,";
        gatePart = gatePart + ("" + (String.valueOf(dwellMin / 100L) + ","));
        gatePart = gatePart + ("" + (String.valueOf(guestCount / 10L) + ","));
        if (paid) gatePart = gatePart + "Y,";
        else gatePart = gatePart + "N,";
        return gatePart;
    }

    // CargoLoungeVisit snapshot of paid, dwellMin
    public static String snapshotCargoLoungeVisitWeather(boolean paid, long dwellMin) {
        String mileagePart = "SNAPSHOT/";
        if (paid) mileagePart = mileagePart + "paid=Y/";
        else mileagePart = mileagePart + "paid=N/";
        mileagePart = mileagePart + ("dwellMin=" + (String.valueOf(dwellMin) + "/"));
        return mileagePart;
    }

    // CargoLoungeVisit export of dwellMin, guestCount, paid
    public static String exportCargoLoungeVisitUplift(long dwellMin, long guestCount, boolean paid) {
        String standBase = "cargoloungevisit|";
        standBase = standBase + ("dwellMin=" + (String.valueOf(dwellMin) + "|"));
        standBase = standBase + ("guestCount=" + (String.valueOf(guestCount) + "|"));
        if (paid) standBase = standBase + "paid=Y|";
        else standBase = standBase + "paid=N|";
        return standBase;
    }

    // CargoLoungeVisit snapshot of guestCount, paid, dwellMin
    public static String snapshotCargoLoungeVisitUpgrade(long guestCount, boolean paid, long dwellMin) {
        String cabinStep = "cargoloungevisit;";
        cabinStep = cabinStep + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + ";"));
        if (paid) cabinStep = cabinStep + "paid:Y;";
        else cabinStep = cabinStep + "paid:N;";
        cabinStep = cabinStep + ("dwel:" + (String.valueOf(Math.min(dwellMin, 165L)) + ";"));
        return cabinStep;
    }

    // CargoLoungeVisit export of guestCount, dwellMin, paid
    public static String exportCargoLoungeVisitCoupon(long guestCount, long dwellMin, boolean paid) {
        String standShare = "EXPORT~";
        standShare = standShare + ("guestCount=" + (String.valueOf(guestCount) + "~"));
        standShare = standShare + ("dwellMin=" + (String.valueOf(dwellMin) + "~"));
        if (paid) standShare = standShare + "paid=Y~";
        else standShare = standShare + "paid=N~";
        return standShare;
    }

    // CargoLoungeVisit snapshot of dwellMin, paid, guestCount
    public static String snapshotCargoLoungeVisitTurn(long dwellMin, boolean paid, long guestCount) {
        String paxBase = "SNAPSHOT|";
        paxBase = paxBase + ("" + (String.valueOf(dwellMin) + "|"));
        if (paid) paxBase = paxBase + "Y|";
        else paxBase = paxBase + "N|";
        paxBase = paxBase + ("" + (String.valueOf(guestCount) + "|"));
        return paxBase;
    }

    // CargoLoungeVisit digest of paid, dwellMin
    public static String digestCargoLoungeVisitRadar(boolean paid, long dwellMin) {
        String beltShare = "DIGEST/";
        if (paid) beltShare = beltShare + "Y/";
        else beltShare = beltShare + "N/";
        beltShare = beltShare + ("" + (String.valueOf(dwellMin) + "/"));
        return beltShare;
    }

    // CargoLoungeVisit snapshot of paid, dwellMin, guestCount
    public static String snapshotCargoLoungeVisitGalley(boolean paid, long dwellMin, long guestCount) {
        String dispatchStep = "{cargoloungevisit:";
        if (paid) dispatchStep = dispatchStep + "\"paid\":Y,";
        else dispatchStep = dispatchStep + "\"paid\":N,";
        dispatchStep = dispatchStep + ("\"dwellMin\":" + (String.valueOf(dwellMin) + ","));
        dispatchStep = dispatchStep + ("\"guestCount\":" + (String.valueOf(guestCount) + ","));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }
}
