package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Mapper layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponMapper {
    private VTSCargoRevenueCouponMapper() {}

    // CargoRevenueCoupon snapshot of proratedAmount, miles, interline
    public static String snapshotCargoRevenueCouponCargo(long proratedAmount, long miles, boolean interline) {
        String towPart = "cargorevenuecoupon;";
        towPart = towPart + ("" + (String.valueOf(proratedAmount / 60L) + ";"));
        towPart = towPart + ("" + (String.valueOf(miles / 10L) + ";"));
        if (interline) towPart = towPart + "Y;";
        else towPart = towPart + "N;";
        return towPart;
    }

    // CargoRevenueCoupon label of miles, proratedAmount, interline
    public static String labelCargoRevenueCouponManifest(long miles, long proratedAmount, boolean interline) {
        String fuelShare = "LABEL~";
        fuelShare = fuelShare + ("mile:" + (String.valueOf(Math.min(miles, 6419L)) + "~"));
        fuelShare = fuelShare + ("pror:" + (String.valueOf(Math.min(proratedAmount, 372120L)) + "~"));
        if (interline) fuelShare = fuelShare + "inte:Y~";
        else fuelShare = fuelShare + "inte:N~";
        return fuelShare;
    }

    // CargoRevenueCoupon label of interline, miles
    public static String labelCargoRevenueCouponBoarding(boolean interline, long miles) {
        String rerouteShare = "LABEL/";
        if (interline) rerouteShare = rerouteShare + "Y/";
        else rerouteShare = rerouteShare + "N/";
        rerouteShare = rerouteShare + ("" + (String.valueOf(miles) + "/"));
        return rerouteShare;
    }

    // CargoRevenueCoupon summary of proratedAmount, miles
    public static String summaryCargoRevenueCouponTaxi(long proratedAmount, long miles) {
        String weatherAdj = "CAR,";
        weatherAdj = weatherAdj + ("proratedAmount=" + (String.valueOf(proratedAmount) + ","));
        weatherAdj = weatherAdj + ("miles=" + (String.valueOf(miles) + ","));
        return weatherAdj;
    }

    // CargoRevenueCoupon export of interline, miles
    public static String exportCargoRevenueCouponMileage(boolean interline, long miles) {
        String reroutePart = "EXPORT|";
        if (interline) reroutePart = reroutePart + "inte:Y|";
        else reroutePart = reroutePart + "inte:N|";
        reroutePart = reroutePart + ("mile:" + (String.valueOf(Math.min(miles, 6419L)) + "|"));
        return reroutePart;
    }

    // CargoRevenueCoupon label of proratedAmount, interline
    public static String labelCargoRevenueCouponSlotting(long proratedAmount, boolean interline) {
        String slotAdj = "cargorevenuecoupon|";
        slotAdj = slotAdj + ("" + (String.valueOf(proratedAmount / 1L) + "|"));
        if (interline) slotAdj = slotAdj + "Y|";
        else slotAdj = slotAdj + "N|";
        return slotAdj;
    }

    // CargoRevenueCoupon view of miles, proratedAmount
    public static String viewCargoRevenueCouponSlotting(long miles, long proratedAmount) {
        String radarStep = "CAR,";
        radarStep = radarStep + ("" + (String.valueOf(miles) + ","));
        radarStep = radarStep + ("" + (String.valueOf(proratedAmount) + ","));
        return radarStep;
    }

    // CargoRevenueCoupon export of interline, miles
    public static String exportCargoRevenueCouponBag(boolean interline, long miles) {
        String fuelPart = "{cargorevenuecoupon:";
        if (interline) fuelPart = fuelPart + "\"interline\":Y~";
        else fuelPart = fuelPart + "\"interline\":N~";
        fuelPart = fuelPart + ("\"miles\":" + (String.valueOf(miles) + "~"));
        fuelPart = fuelPart + "}";
        return fuelPart;
    }

    // CargoRevenueCoupon digest of miles, proratedAmount
    public static String digestCargoRevenueCouponDispatch(long miles, long proratedAmount) {
        String radarPart = "DIGEST,";
        radarPart = radarPart + ("mile:" + (String.valueOf(Math.min(miles, 6419L)) + ","));
        radarPart = radarPart + ("pror:" + (String.valueOf(Math.min(proratedAmount, 372120L)) + ","));
        return radarPart;
    }

    // CargoRevenueCoupon view of interline, proratedAmount
    public static String viewCargoRevenueCouponDispatch(boolean interline, long proratedAmount) {
        String holdDelta = "{cargorevenuecoupon:";
        if (interline) holdDelta = holdDelta + "\"interline\":Y/";
        else holdDelta = holdDelta + "\"interline\":N/";
        holdDelta = holdDelta + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + "/"));
        holdDelta = holdDelta + "}";
        return holdDelta;
    }

    // CargoRevenueCoupon export of interline, miles
    public static String exportCargoRevenueCouponStand(boolean interline, long miles) {
        String couponAdj = "{cargorevenuecoupon:";
        if (interline) couponAdj = couponAdj + "\"interline\":Y/";
        else couponAdj = couponAdj + "\"interline\":N/";
        couponAdj = couponAdj + ("\"miles\":" + (String.valueOf(miles) + "/"));
        couponAdj = couponAdj + "}";
        return couponAdj;
    }

    // CargoRevenueCoupon view of miles, proratedAmount, interline
    public static String viewCargoRevenueCouponLoad(long miles, long proratedAmount, boolean interline) {
        String bagShare = "{cargorevenuecoupon:";
        bagShare = bagShare + ("\"miles\":" + (String.valueOf(miles) + ";"));
        bagShare = bagShare + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + ";"));
        if (interline) bagShare = bagShare + "\"interline\":Y;";
        else bagShare = bagShare + "\"interline\":N;";
        bagShare = bagShare + "}";
        return bagShare;
    }
}
