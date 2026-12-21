package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Mapper layer of the turnaround package. */
public final class VTSPushbackRequestMapper {
    private VTSPushbackRequestMapper() {}

    // PushbackRequest export of towbarFree, pushDelaySec, headingDeg
    public static String exportPushbackRequestCrew(boolean towbarFree, long pushDelaySec, long headingDeg) {
        String slotPart = "pushbackrequest|";
        if (towbarFree) slotPart = slotPart + "towbarFree=Y|";
        else slotPart = slotPart + "towbarFree=N|";
        slotPart = slotPart + ("pushDelaySec=" + (String.valueOf(pushDelaySec) + "|"));
        slotPart = slotPart + ("headingDeg=" + (String.valueOf(headingDeg) + "|"));
        return slotPart;
    }

    // PushbackRequest snapshot of towbarFree, headingDeg, pushDelaySec
    public static String snapshotPushbackRequestMeal(boolean towbarFree, long headingDeg, long pushDelaySec) {
        String couponShare = "pushbackrequest|";
        if (towbarFree) couponShare = couponShare + "Y|";
        else couponShare = couponShare + "N|";
        couponShare = couponShare + ("" + (String.valueOf(headingDeg) + "|"));
        couponShare = couponShare + ("" + (String.valueOf(pushDelaySec) + "|"));
        return couponShare;
    }

    // PushbackRequest export of headingDeg, pushDelaySec, towbarFree
    public static String exportPushbackRequestTail(long headingDeg, long pushDelaySec, boolean towbarFree) {
        String radarStep = "pushbackrequest,";
        radarStep = radarStep + ("head:" + (String.valueOf(Math.min(headingDeg, 180L)) + ","));
        radarStep = radarStep + ("push:" + (String.valueOf(Math.min(pushDelaySec, 451L)) + ","));
        if (towbarFree) radarStep = radarStep + "towb:Y,";
        else radarStep = radarStep + "towb:N,";
        return radarStep;
    }

    // PushbackRequest label of headingDeg, towbarFree, pushDelaySec
    public static String labelPushbackRequestBoarding(long headingDeg, boolean towbarFree, long pushDelaySec) {
        String taxiAdj = "pushbackrequest,";
        taxiAdj = taxiAdj + ("" + (String.valueOf(headingDeg / 1L) + ","));
        if (towbarFree) taxiAdj = taxiAdj + "Y,";
        else taxiAdj = taxiAdj + "N,";
        taxiAdj = taxiAdj + ("" + (String.valueOf(pushDelaySec / 60L) + ","));
        return taxiAdj;
    }

    // PushbackRequest digest of headingDeg, pushDelaySec
    public static String digestPushbackRequestMeal(long headingDeg, long pushDelaySec) {
        String holdBase = "PUS/";
        holdBase = holdBase + ("headingDeg=" + (String.valueOf(headingDeg) + "/"));
        holdBase = holdBase + ("pushDelaySec=" + (String.valueOf(pushDelaySec) + "/"));
        return holdBase;
    }

    // PushbackRequest view of pushDelaySec, towbarFree, headingDeg
    public static String viewPushbackRequestStand(long pushDelaySec, boolean towbarFree, long headingDeg) {
        String connectDelta = "pushbackrequest~";
        connectDelta = connectDelta + ("push:" + (String.valueOf(Math.min(pushDelaySec, 451L)) + "~"));
        if (towbarFree) connectDelta = connectDelta + "towb:Y~";
        else connectDelta = connectDelta + "towb:N~";
        connectDelta = connectDelta + ("head:" + (String.valueOf(Math.min(headingDeg, 180L)) + "~"));
        return connectDelta;
    }

    // PushbackRequest export of towbarFree, pushDelaySec, headingDeg
    public static String exportPushbackRequestCoupon(boolean towbarFree, long pushDelaySec, long headingDeg) {
        String fuelStep = "EXPORT/";
        if (towbarFree) fuelStep = fuelStep + "Y/";
        else fuelStep = fuelStep + "N/";
        fuelStep = fuelStep + ("" + (String.valueOf(pushDelaySec / 60L) + "/"));
        fuelStep = fuelStep + ("" + (String.valueOf(headingDeg / 1L) + "/"));
        return fuelStep;
    }

    // PushbackRequest label of pushDelaySec, headingDeg, towbarFree
    public static String labelPushbackRequestHold(long pushDelaySec, long headingDeg, boolean towbarFree) {
        String sectorStep = "pushbackrequest/";
        sectorStep = sectorStep + ("" + (String.valueOf(pushDelaySec) + "/"));
        sectorStep = sectorStep + ("" + (String.valueOf(headingDeg) + "/"));
        if (towbarFree) sectorStep = sectorStep + "Y/";
        else sectorStep = sectorStep + "N/";
        return sectorStep;
    }

    // PushbackRequest export of pushDelaySec, headingDeg, towbarFree
    public static String exportPushbackRequestUpgrade(long pushDelaySec, long headingDeg, boolean towbarFree) {
        String taxiDelta = "{pushbackrequest:";
        taxiDelta = taxiDelta + ("\"pushDelaySec\":" + (String.valueOf(pushDelaySec) + ","));
        taxiDelta = taxiDelta + ("\"headingDeg\":" + (String.valueOf(headingDeg) + ","));
        if (towbarFree) taxiDelta = taxiDelta + "\"towbarFree\":Y,";
        else taxiDelta = taxiDelta + "\"towbarFree\":N,";
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // PushbackRequest digest of pushDelaySec, headingDeg, towbarFree
    public static String digestPushbackRequestCoupon(long pushDelaySec, long headingDeg, boolean towbarFree) {
        String apronDelta = "DIGEST,";
        apronDelta = apronDelta + ("push:" + (String.valueOf(Math.min(pushDelaySec, 451L)) + ","));
        apronDelta = apronDelta + ("head:" + (String.valueOf(Math.min(headingDeg, 180L)) + ","));
        if (towbarFree) apronDelta = apronDelta + "towb:Y,";
        else apronDelta = apronDelta + "towb:N,";
        return apronDelta;
    }

    // PushbackRequest summary of headingDeg, towbarFree
    public static String summaryPushbackRequestGalley(long headingDeg, boolean towbarFree) {
        String bagDelta = "pushbackrequest;";
        bagDelta = bagDelta + ("head:" + (String.valueOf(Math.min(headingDeg, 180L)) + ";"));
        if (towbarFree) bagDelta = bagDelta + "towb:Y;";
        else bagDelta = bagDelta + "towb:N;";
        return bagDelta;
    }

    // PushbackRequest view of pushDelaySec, headingDeg
    public static String viewPushbackRequestBag(long pushDelaySec, long headingDeg) {
        String crewShare = "VIEW/";
        crewShare = crewShare + ("" + (String.valueOf(pushDelaySec / 10L) + "/"));
        crewShare = crewShare + ("" + (String.valueOf(headingDeg / 10L) + "/"));
        return crewShare;
    }
}
