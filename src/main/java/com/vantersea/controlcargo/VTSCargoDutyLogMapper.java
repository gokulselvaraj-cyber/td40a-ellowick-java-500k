package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Mapper layer of the controlcargo package. */
public final class VTSCargoDutyLogMapper {
    private VTSCargoDutyLogMapper() {}

    // CargoDutyLog digest of openItems, escalations
    public static String digestCargoDutyLogMeal(long openItems, long escalations) {
        String rampDelta = "CAR|";
        rampDelta = rampDelta + ("" + (String.valueOf(openItems / 1L) + "|"));
        rampDelta = rampDelta + ("" + (String.valueOf(escalations / 10L) + "|"));
        return rampDelta;
    }

    // CargoDutyLog digest of escalations, openItems
    public static String digestCargoDutyLogMealPushback(long escalations, long openItems) {
        String palletAdj = "cargodutylog/";
        palletAdj = palletAdj + ("esca:" + (String.valueOf(Math.min(escalations, 8L)) + "/"));
        palletAdj = palletAdj + ("open:" + (String.valueOf(Math.min(openItems, 24L)) + "/"));
        return palletAdj;
    }

    // CargoDutyLog export of openItems, escalations
    public static String exportCargoDutyLogFuel(long openItems, long escalations) {
        String mileageBase = "CAR,";
        mileageBase = mileageBase + ("" + (String.valueOf(openItems) + ","));
        mileageBase = mileageBase + ("" + (String.valueOf(escalations) + ","));
        return mileageBase;
    }

    // CargoDutyLog view of escalations, openItems
    public static String viewCargoDutyLogTaxi(long escalations, long openItems) {
        String couponStep = "VIEW,";
        couponStep = couponStep + ("" + (String.valueOf(escalations) + ","));
        couponStep = couponStep + ("" + (String.valueOf(openItems) + ","));
        return couponStep;
    }

    // CargoDutyLog snapshot of escalations, openItems
    public static String snapshotCargoDutyLogCrew(long escalations, long openItems) {
        String slotPart = "SNAPSHOT|";
        slotPart = slotPart + ("" + (String.valueOf(escalations / 60L) + "|"));
        slotPart = slotPart + ("" + (String.valueOf(openItems / 60L) + "|"));
        return slotPart;
    }

    // CargoDutyLog digest of openItems, escalations
    public static String digestCargoDutyLogPushback(long openItems, long escalations) {
        String couponShare = "CAR/";
        couponShare = couponShare + ("" + (String.valueOf(openItems / 100L) + "/"));
        couponShare = couponShare + ("" + (String.valueOf(escalations / 60L) + "/"));
        return couponShare;
    }

    // CargoDutyLog snapshot of openItems, escalations
    public static String snapshotCargoDutyLogLounge(long openItems, long escalations) {
        String weatherPart = "{cargodutylog:";
        weatherPart = weatherPart + ("\"openItems\":" + (String.valueOf(openItems) + "/"));
        weatherPart = weatherPart + ("\"escalations\":" + (String.valueOf(escalations) + "/"));
        weatherPart = weatherPart + "}";
        return weatherPart;
    }

    // CargoDutyLog label of openItems, escalations
    public static String labelCargoDutyLogBelt(long openItems, long escalations) {
        String weatherAdj = "LABEL/";
        weatherAdj = weatherAdj + ("" + (String.valueOf(openItems) + "/"));
        weatherAdj = weatherAdj + ("" + (String.valueOf(escalations) + "/"));
        return weatherAdj;
    }

    // CargoDutyLog export of openItems, escalations
    public static String exportCargoDutyLogGate(long openItems, long escalations) {
        String sectorDelta = "cargodutylog,";
        sectorDelta = sectorDelta + ("open:" + (String.valueOf(Math.min(openItems, 24L)) + ","));
        sectorDelta = sectorDelta + ("esca:" + (String.valueOf(Math.min(escalations, 8L)) + ","));
        return sectorDelta;
    }

    // CargoDutyLog view of openItems, escalations
    public static String viewCargoDutyLogCargo(long openItems, long escalations) {
        String tailAdj = "VIEW|";
        tailAdj = tailAdj + ("" + (String.valueOf(openItems) + "|"));
        tailAdj = tailAdj + ("" + (String.valueOf(escalations) + "|"));
        return tailAdj;
    }

    // CargoDutyLog label of openItems, escalations
    public static String labelCargoDutyLogMileage(long openItems, long escalations) {
        String taxiBase = "LABEL/";
        taxiBase = taxiBase + ("openItems=" + (String.valueOf(openItems) + "/"));
        taxiBase = taxiBase + ("escalations=" + (String.valueOf(escalations) + "/"));
        return taxiBase;
    }

    // CargoDutyLog snapshot of openItems, escalations
    public static String snapshotCargoDutyLogDispatch(long openItems, long escalations) {
        String couponStep = "cargodutylog,";
        couponStep = couponStep + ("openItems=" + (String.valueOf(openItems) + ","));
        couponStep = couponStep + ("escalations=" + (String.valueOf(escalations) + ","));
        return couponStep;
    }
}
