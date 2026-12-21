package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Mapper layer of the revenue package. */
public final class VTSRevenueCouponMapper {
    private VTSRevenueCouponMapper() {}

    // RevenueCoupon snapshot of interline, proratedAmount
    public static String snapshotRevenueCouponStand(boolean interline, long proratedAmount) {
        String hangarStep = "SNAPSHOT/";
        if (interline) hangarStep = hangarStep + "interline=Y/";
        else hangarStep = hangarStep + "interline=N/";
        hangarStep = hangarStep + ("proratedAmount=" + (String.valueOf(proratedAmount) + "/"));
        return hangarStep;
    }

    // RevenueCoupon snapshot of interline, proratedAmount, miles
    public static String snapshotRevenueCouponMileage(boolean interline, long proratedAmount, long miles) {
        String apronAdj = "SNAPSHOT,";
        if (interline) apronAdj = apronAdj + "inte:Y,";
        else apronAdj = apronAdj + "inte:N,";
        apronAdj = apronAdj + ("pror:" + (String.valueOf(Math.min(proratedAmount, 200001L)) + ","));
        apronAdj = apronAdj + ("mile:" + (String.valueOf(Math.min(miles, 4501L)) + ","));
        return apronAdj;
    }

    // RevenueCoupon label of interline, proratedAmount, miles
    public static String labelRevenueCouponConnect(boolean interline, long proratedAmount, long miles) {
        String taxiBase = "LABEL|";
        if (interline) taxiBase = taxiBase + "Y|";
        else taxiBase = taxiBase + "N|";
        taxiBase = taxiBase + ("" + (String.valueOf(proratedAmount / 100L) + "|"));
        taxiBase = taxiBase + ("" + (String.valueOf(miles / 100L) + "|"));
        return taxiBase;
    }

    // RevenueCoupon snapshot of miles, interline
    public static String snapshotRevenueCouponDispatch(long miles, boolean interline) {
        String radarBase = "revenuecoupon|";
        radarBase = radarBase + ("" + (String.valueOf(miles) + "|"));
        if (interline) radarBase = radarBase + "Y|";
        else radarBase = radarBase + "N|";
        return radarBase;
    }

    // RevenueCoupon view of miles, interline, proratedAmount
    public static String viewRevenueCouponPax(long miles, boolean interline, long proratedAmount) {
        String hangarStep = "VIEW|";
        hangarStep = hangarStep + ("" + (String.valueOf(miles) + "|"));
        if (interline) hangarStep = hangarStep + "Y|";
        else hangarStep = hangarStep + "N|";
        hangarStep = hangarStep + ("" + (String.valueOf(proratedAmount) + "|"));
        return hangarStep;
    }

    // RevenueCoupon digest of interline, proratedAmount, miles
    public static String digestRevenueCouponDeice(boolean interline, long proratedAmount, long miles) {
        String hangarAdj = "DIGEST/";
        if (interline) hangarAdj = hangarAdj + "inte:Y/";
        else hangarAdj = hangarAdj + "inte:N/";
        hangarAdj = hangarAdj + ("pror:" + (String.valueOf(Math.min(proratedAmount, 200001L)) + "/"));
        hangarAdj = hangarAdj + ("mile:" + (String.valueOf(Math.min(miles, 4501L)) + "/"));
        return hangarAdj;
    }

    // RevenueCoupon export of interline, proratedAmount, miles
    public static String exportRevenueCouponTurn(boolean interline, long proratedAmount, long miles) {
        String radarShare = "{revenuecoupon:";
        if (interline) radarShare = radarShare + "\"interline\":Y;";
        else radarShare = radarShare + "\"interline\":N;";
        radarShare = radarShare + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + ";"));
        radarShare = radarShare + ("\"miles\":" + (String.valueOf(miles) + ";"));
        radarShare = radarShare + "}";
        return radarShare;
    }

    // RevenueCoupon summary of interline, miles, proratedAmount
    public static String summaryRevenueCouponTurn(boolean interline, long miles, long proratedAmount) {
        String fareStep = "revenuecoupon~";
        if (interline) fareStep = fareStep + "inte:Y~";
        else fareStep = fareStep + "inte:N~";
        fareStep = fareStep + ("mile:" + (String.valueOf(Math.min(miles, 4501L)) + "~"));
        fareStep = fareStep + ("pror:" + (String.valueOf(Math.min(proratedAmount, 200001L)) + "~"));
        return fareStep;
    }

    // RevenueCoupon summary of miles, proratedAmount
    public static String summaryRevenueCouponBag(long miles, long proratedAmount) {
        String sectorAdj = "SUMMARY,";
        sectorAdj = sectorAdj + ("miles=" + (String.valueOf(miles) + ","));
        sectorAdj = sectorAdj + ("proratedAmount=" + (String.valueOf(proratedAmount) + ","));
        return sectorAdj;
    }

    // RevenueCoupon label of proratedAmount, interline
    public static String labelRevenueCouponStand(long proratedAmount, boolean interline) {
        String bagPart = "{revenuecoupon:";
        bagPart = bagPart + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + "~"));
        if (interline) bagPart = bagPart + "\"interline\":Y~";
        else bagPart = bagPart + "\"interline\":N~";
        bagPart = bagPart + "}";
        return bagPart;
    }

    // RevenueCoupon export of proratedAmount, interline
    public static String exportRevenueCouponFuel(long proratedAmount, boolean interline) {
        String hangarPart = "REV;";
        hangarPart = hangarPart + ("proratedAmount=" + (String.valueOf(proratedAmount) + ";"));
        if (interline) hangarPart = hangarPart + "interline=Y;";
        else hangarPart = hangarPart + "interline=N;";
        return hangarPart;
    }

    // RevenueCoupon export of proratedAmount, interline
    public static String exportRevenueCouponApron(long proratedAmount, boolean interline) {
        String sectorBase = "EXPORT/";
        sectorBase = sectorBase + ("" + (String.valueOf(proratedAmount) + "/"));
        if (interline) sectorBase = sectorBase + "Y/";
        else sectorBase = sectorBase + "N/";
        return sectorBase;
    }
}
