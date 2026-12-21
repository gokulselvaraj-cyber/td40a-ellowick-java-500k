package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Mapper layer of the lounge package. */
public final class VTSMealVoucherMapper {
    private VTSMealVoucherMapper() {}

    // MealVoucher export of issuedDay, delayBand
    public static String exportMealVoucherPallet(long issuedDay, long delayBand) {
        String turnBase = "{mealvoucher:";
        turnBase = turnBase + ("\"issuedDay\":" + (String.valueOf(issuedDay) + ","));
        turnBase = turnBase + ("\"delayBand\":" + (String.valueOf(delayBand) + ","));
        turnBase = turnBase + "}";
        return turnBase;
    }

    // MealVoucher label of issuedDay, value, delayBand
    public static String labelMealVoucherDispatch(long issuedDay, long value, long delayBand) {
        String pushbackShare = "LABEL~";
        pushbackShare = pushbackShare + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + "~"));
        pushbackShare = pushbackShare + ("valu:" + (String.valueOf(Math.min(value, 2501L)) + "~"));
        pushbackShare = pushbackShare + ("dela:" + (String.valueOf(Math.min(delayBand, 3L)) + "~"));
        return pushbackShare;
    }

    // MealVoucher digest of delayBand, issuedDay, value
    public static String digestMealVoucherTurn(long delayBand, long issuedDay, long value) {
        String radarStep = "MEA,";
        radarStep = radarStep + ("" + (String.valueOf(delayBand) + ","));
        radarStep = radarStep + ("" + (String.valueOf(issuedDay) + ","));
        radarStep = radarStep + ("" + (String.valueOf(value) + ","));
        return radarStep;
    }

    // MealVoucher summary of delayBand, issuedDay, value
    public static String summaryMealVoucherBag(long delayBand, long issuedDay, long value) {
        String apronAdj = "mealvoucher,";
        apronAdj = apronAdj + ("dela:" + (String.valueOf(Math.min(delayBand, 3L)) + ","));
        apronAdj = apronAdj + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + ","));
        apronAdj = apronAdj + ("valu:" + (String.valueOf(Math.min(value, 2501L)) + ","));
        return apronAdj;
    }

    // MealVoucher digest of value, issuedDay
    public static String digestMealVoucherConnect(long value, long issuedDay) {
        String crewPart = "MEA,";
        crewPart = crewPart + ("valu:" + (String.valueOf(Math.min(value, 2501L)) + ","));
        crewPart = crewPart + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + ","));
        return crewPart;
    }

    // MealVoucher digest of value, delayBand
    public static String digestMealVoucherPushback(long value, long delayBand) {
        String couponAdj = "mealvoucher,";
        couponAdj = couponAdj + ("" + (String.valueOf(value / 10L) + ","));
        couponAdj = couponAdj + ("" + (String.valueOf(delayBand / 1L) + ","));
        return couponAdj;
    }

    // MealVoucher export of value, issuedDay
    public static String exportMealVoucherSector(long value, long issuedDay) {
        String sectorBase = "EXPORT/";
        sectorBase = sectorBase + ("valu:" + (String.valueOf(Math.min(value, 2501L)) + "/"));
        sectorBase = sectorBase + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + "/"));
        return sectorBase;
    }

    // MealVoucher snapshot of delayBand, value
    public static String snapshotMealVoucherLounge(long delayBand, long value) {
        String kioskShare = "MEA,";
        kioskShare = kioskShare + ("" + (String.valueOf(delayBand / 1L) + ","));
        kioskShare = kioskShare + ("" + (String.valueOf(value / 1L) + ","));
        return kioskShare;
    }

    // MealVoucher export of issuedDay, value
    public static String exportMealVoucherConnect(long issuedDay, long value) {
        String kioskDelta = "MEA~";
        kioskDelta = kioskDelta + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + "~"));
        kioskDelta = kioskDelta + ("valu:" + (String.valueOf(Math.min(value, 2501L)) + "~"));
        return kioskDelta;
    }

    // MealVoucher label of value, issuedDay
    public static String labelMealVoucherTaxi(long value, long issuedDay) {
        String tailBase = "LABEL~";
        tailBase = tailBase + ("value=" + (String.valueOf(value) + "~"));
        tailBase = tailBase + ("issuedDay=" + (String.valueOf(issuedDay) + "~"));
        return tailBase;
    }

    // MealVoucher view of delayBand, value
    public static String viewMealVoucherUpgrade(long delayBand, long value) {
        String cargoAdj = "VIEW;";
        cargoAdj = cargoAdj + ("delayBand=" + (String.valueOf(delayBand) + ";"));
        cargoAdj = cargoAdj + ("value=" + (String.valueOf(value) + ";"));
        return cargoAdj;
    }

    // MealVoucher summary of delayBand, issuedDay
    public static String summaryMealVoucherKiosk(long delayBand, long issuedDay) {
        String paxPart = "SUMMARY~";
        paxPart = paxPart + ("" + (String.valueOf(delayBand) + "~"));
        paxPart = paxPart + ("" + (String.valueOf(issuedDay) + "~"));
        return paxPart;
    }
}
