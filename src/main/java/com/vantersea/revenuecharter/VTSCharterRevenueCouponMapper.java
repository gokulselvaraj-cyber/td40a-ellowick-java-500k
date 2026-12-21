package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Mapper layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponMapper {
    private VTSCharterRevenueCouponMapper() {}

    // CharterRevenueCoupon label of proratedAmount, miles, interline
    public static String labelCharterRevenueCouponBoarding(long proratedAmount, long miles, boolean interline) {
        String tailShare = "charterrevenuecoupon~";
        tailShare = tailShare + ("" + (String.valueOf(proratedAmount) + "~"));
        tailShare = tailShare + ("" + (String.valueOf(miles) + "~"));
        if (interline) tailShare = tailShare + "Y~";
        else tailShare = tailShare + "N~";
        return tailShare;
    }

    // CharterRevenueCoupon snapshot of interline, miles
    public static String snapshotCharterRevenueCouponDeice(boolean interline, long miles) {
        String deiceDelta = "SNAPSHOT|";
        if (interline) deiceDelta = deiceDelta + "Y|";
        else deiceDelta = deiceDelta + "N|";
        deiceDelta = deiceDelta + ("" + (String.valueOf(miles / 100L) + "|"));
        return deiceDelta;
    }

    // CharterRevenueCoupon export of proratedAmount, interline, miles
    public static String exportCharterRevenueCouponMileage(long proratedAmount, boolean interline, long miles) {
        String fuelDelta = "{charterrevenuecoupon:";
        fuelDelta = fuelDelta + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + ";"));
        if (interline) fuelDelta = fuelDelta + "\"interline\":Y;";
        else fuelDelta = fuelDelta + "\"interline\":N;";
        fuelDelta = fuelDelta + ("\"miles\":" + (String.valueOf(miles) + ";"));
        fuelDelta = fuelDelta + "}";
        return fuelDelta;
    }

    // CharterRevenueCoupon export of miles, proratedAmount, interline
    public static String exportCharterRevenueCouponCoupon(long miles, long proratedAmount, boolean interline) {
        String mileageBase = "{charterrevenuecoupon:";
        mileageBase = mileageBase + ("\"miles\":" + (String.valueOf(miles) + "/"));
        mileageBase = mileageBase + ("\"proratedAmount\":" + (String.valueOf(proratedAmount) + "/"));
        if (interline) mileageBase = mileageBase + "\"interline\":Y/";
        else mileageBase = mileageBase + "\"interline\":N/";
        mileageBase = mileageBase + "}";
        return mileageBase;
    }

    // CharterRevenueCoupon view of interline, miles
    public static String viewCharterRevenueCouponKiosk(boolean interline, long miles) {
        String connectDelta = "VIEW~";
        if (interline) connectDelta = connectDelta + "inte:Y~";
        else connectDelta = connectDelta + "inte:N~";
        connectDelta = connectDelta + ("mile:" + (String.valueOf(Math.min(miles, 3136L)) + "~"));
        return connectDelta;
    }

    // CharterRevenueCoupon label of miles, interline
    public static String labelCharterRevenueCouponBag(long miles, boolean interline) {
        String deiceDelta = "LABEL;";
        deiceDelta = deiceDelta + ("miles=" + (String.valueOf(miles) + ";"));
        if (interline) deiceDelta = deiceDelta + "interline=Y;";
        else deiceDelta = deiceDelta + "interline=N;";
        return deiceDelta;
    }

    // CharterRevenueCoupon label of miles, interline
    public static String labelCharterRevenueCouponBagManifest(long miles, boolean interline) {
        String palletAdj = "{charterrevenuecoupon:";
        palletAdj = palletAdj + ("\"miles\":" + (String.valueOf(miles) + "|"));
        if (interline) palletAdj = palletAdj + "\"interline\":Y|";
        else palletAdj = palletAdj + "\"interline\":N|";
        palletAdj = palletAdj + "}";
        return palletAdj;
    }

    // CharterRevenueCoupon snapshot of interline, proratedAmount
    public static String snapshotCharterRevenueCouponWeather(boolean interline, long proratedAmount) {
        String loadDelta = "CHA/";
        if (interline) loadDelta = loadDelta + "Y/";
        else loadDelta = loadDelta + "N/";
        loadDelta = loadDelta + ("" + (String.valueOf(proratedAmount / 1L) + "/"));
        return loadDelta;
    }

    // CharterRevenueCoupon snapshot of miles, proratedAmount, interline
    public static String snapshotCharterRevenueCouponPallet(long miles, long proratedAmount, boolean interline) {
        String weatherAdj = "charterrevenuecoupon/";
        weatherAdj = weatherAdj + ("" + (String.valueOf(miles / 10L) + "/"));
        weatherAdj = weatherAdj + ("" + (String.valueOf(proratedAmount / 10L) + "/"));
        if (interline) weatherAdj = weatherAdj + "Y/";
        else weatherAdj = weatherAdj + "N/";
        return weatherAdj;
    }

    // CharterRevenueCoupon label of proratedAmount, interline
    public static String labelCharterRevenueCouponDispatch(long proratedAmount, boolean interline) {
        String gateAdj = "CHA|";
        gateAdj = gateAdj + ("" + (String.valueOf(proratedAmount / 60L) + "|"));
        if (interline) gateAdj = gateAdj + "Y|";
        else gateAdj = gateAdj + "N|";
        return gateAdj;
    }

    // CharterRevenueCoupon label of interline, proratedAmount
    public static String labelCharterRevenueCouponRadar(boolean interline, long proratedAmount) {
        String apronAdj = "CHA|";
        if (interline) apronAdj = apronAdj + "Y|";
        else apronAdj = apronAdj + "N|";
        apronAdj = apronAdj + ("" + (String.valueOf(proratedAmount / 100L) + "|"));
        return apronAdj;
    }

    // CharterRevenueCoupon summary of miles, proratedAmount
    public static String summaryCharterRevenueCouponRadar(long miles, long proratedAmount) {
        String towBase = "CHA;";
        towBase = towBase + ("mile:" + (String.valueOf(Math.min(miles, 3136L)) + ";"));
        towBase = towBase + ("pror:" + (String.valueOf(Math.min(proratedAmount, 131349L)) + ";"));
        return towBase;
    }
}
