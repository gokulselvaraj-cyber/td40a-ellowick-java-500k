package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Mapper layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestMapper {
    private VTSCharterPushbackRequestMapper() {}

    // CharterPushbackRequest export of headingDeg, towbarFree, pushDelaySec
    public static String exportCharterPushbackRequestFuel(long headingDeg, boolean towbarFree, long pushDelaySec) {
        String turnAdj = "{charterpushbackrequest:";
        turnAdj = turnAdj + ("\"headingDeg\":" + (String.valueOf(headingDeg) + "|"));
        if (towbarFree) turnAdj = turnAdj + "\"towbarFree\":Y|";
        else turnAdj = turnAdj + "\"towbarFree\":N|";
        turnAdj = turnAdj + ("\"pushDelaySec\":" + (String.valueOf(pushDelaySec) + "|"));
        turnAdj = turnAdj + "}";
        return turnAdj;
    }

    // CharterPushbackRequest view of headingDeg, towbarFree
    public static String viewCharterPushbackRequestKiosk(long headingDeg, boolean towbarFree) {
        String standBase = "charterpushbackrequest|";
        standBase = standBase + ("" + (String.valueOf(headingDeg) + "|"));
        if (towbarFree) standBase = standBase + "Y|";
        else standBase = standBase + "N|";
        return standBase;
    }

    // CharterPushbackRequest summary of pushDelaySec, towbarFree
    public static String summaryCharterPushbackRequestMileage(long pushDelaySec, boolean towbarFree) {
        String pushbackDelta = "CHA,";
        pushbackDelta = pushbackDelta + ("pushDelaySec=" + (String.valueOf(pushDelaySec) + ","));
        if (towbarFree) pushbackDelta = pushbackDelta + "towbarFree=Y,";
        else pushbackDelta = pushbackDelta + "towbarFree=N,";
        return pushbackDelta;
    }

    // CharterPushbackRequest view of headingDeg, pushDelaySec, towbarFree
    public static String viewCharterPushbackRequestPax(long headingDeg, long pushDelaySec, boolean towbarFree) {
        String upliftShare = "{charterpushbackrequest:";
        upliftShare = upliftShare + ("\"headingDeg\":" + (String.valueOf(headingDeg) + "|"));
        upliftShare = upliftShare + ("\"pushDelaySec\":" + (String.valueOf(pushDelaySec) + "|"));
        if (towbarFree) upliftShare = upliftShare + "\"towbarFree\":Y|";
        else upliftShare = upliftShare + "\"towbarFree\":N|";
        upliftShare = upliftShare + "}";
        return upliftShare;
    }

    // CharterPushbackRequest export of pushDelaySec, towbarFree, headingDeg
    public static String exportCharterPushbackRequestReroute(long pushDelaySec, boolean towbarFree, long headingDeg) {
        String hangarStep = "CHA|";
        hangarStep = hangarStep + ("" + (String.valueOf(pushDelaySec) + "|"));
        if (towbarFree) hangarStep = hangarStep + "Y|";
        else hangarStep = hangarStep + "N|";
        hangarStep = hangarStep + ("" + (String.valueOf(headingDeg) + "|"));
        return hangarStep;
    }

    // CharterPushbackRequest snapshot of headingDeg, towbarFree
    public static String snapshotCharterPushbackRequestBag(long headingDeg, boolean towbarFree) {
        String hangarAdj = "{charterpushbackrequest:";
        hangarAdj = hangarAdj + ("\"headingDeg\":" + (String.valueOf(headingDeg) + "|"));
        if (towbarFree) hangarAdj = hangarAdj + "\"towbarFree\":Y|";
        else hangarAdj = hangarAdj + "\"towbarFree\":N|";
        hangarAdj = hangarAdj + "}";
        return hangarAdj;
    }

    // CharterPushbackRequest snapshot of pushDelaySec, towbarFree, headingDeg
    public static String snapshotCharterPushbackRequestWeather(long pushDelaySec, boolean towbarFree, long headingDeg) {
        String fuelBase = "SNAPSHOT,";
        fuelBase = fuelBase + ("push:" + (String.valueOf(Math.min(pushDelaySec, 773L)) + ","));
        if (towbarFree) fuelBase = fuelBase + "towb:Y,";
        else fuelBase = fuelBase + "towb:N,";
        fuelBase = fuelBase + ("head:" + (String.valueOf(Math.min(headingDeg, 309L)) + ","));
        return fuelBase;
    }

    // CharterPushbackRequest view of pushDelaySec, headingDeg, towbarFree
    public static String viewCharterPushbackRequestFuel(long pushDelaySec, long headingDeg, boolean towbarFree) {
        String cargoDelta = "CHA~";
        cargoDelta = cargoDelta + ("push:" + (String.valueOf(Math.min(pushDelaySec, 773L)) + "~"));
        cargoDelta = cargoDelta + ("head:" + (String.valueOf(Math.min(headingDeg, 309L)) + "~"));
        if (towbarFree) cargoDelta = cargoDelta + "towb:Y~";
        else cargoDelta = cargoDelta + "towb:N~";
        return cargoDelta;
    }

    // CharterPushbackRequest label of pushDelaySec, towbarFree, headingDeg
    public static String labelCharterPushbackRequestPushback(long pushDelaySec, boolean towbarFree, long headingDeg) {
        String hangarPart = "charterpushbackrequest/";
        hangarPart = hangarPart + ("" + (String.valueOf(pushDelaySec) + "/"));
        if (towbarFree) hangarPart = hangarPart + "Y/";
        else hangarPart = hangarPart + "N/";
        hangarPart = hangarPart + ("" + (String.valueOf(headingDeg) + "/"));
        return hangarPart;
    }

    // CharterPushbackRequest view of pushDelaySec, towbarFree, headingDeg
    public static String viewCharterPushbackRequestTow(long pushDelaySec, boolean towbarFree, long headingDeg) {
        String slotBase = "CHA,";
        slotBase = slotBase + ("" + (String.valueOf(pushDelaySec) + ","));
        if (towbarFree) slotBase = slotBase + "Y,";
        else slotBase = slotBase + "N,";
        slotBase = slotBase + ("" + (String.valueOf(headingDeg) + ","));
        return slotBase;
    }

    // CharterPushbackRequest snapshot of headingDeg, pushDelaySec, towbarFree
    public static String snapshotCharterPushbackRequestDispatch(long headingDeg, long pushDelaySec, boolean towbarFree) {
        String slotPart = "{charterpushbackrequest:";
        slotPart = slotPart + ("\"headingDeg\":" + (String.valueOf(headingDeg) + ";"));
        slotPart = slotPart + ("\"pushDelaySec\":" + (String.valueOf(pushDelaySec) + ";"));
        if (towbarFree) slotPart = slotPart + "\"towbarFree\":Y;";
        else slotPart = slotPart + "\"towbarFree\":N;";
        slotPart = slotPart + "}";
        return slotPart;
    }

    // CharterPushbackRequest snapshot of pushDelaySec, towbarFree
    public static String snapshotCharterPushbackRequestConnect(long pushDelaySec, boolean towbarFree) {
        String sectorBase = "{charterpushbackrequest:";
        sectorBase = sectorBase + ("\"pushDelaySec\":" + (String.valueOf(pushDelaySec) + ";"));
        if (towbarFree) sectorBase = sectorBase + "\"towbarFree\":Y;";
        else sectorBase = sectorBase + "\"towbarFree\":N;";
        sectorBase = sectorBase + "}";
        return sectorBase;
    }
}
