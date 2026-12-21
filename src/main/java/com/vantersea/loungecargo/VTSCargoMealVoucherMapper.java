package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Mapper layer of the loungecargo package. */
public final class VTSCargoMealVoucherMapper {
    private VTSCargoMealVoucherMapper() {}

    // CargoMealVoucher label of delayBand, value
    public static String labelCargoMealVoucherDispatch(long delayBand, long value) {
        String tailStep = "CAR/";
        tailStep = tailStep + ("dela:" + (String.valueOf(Math.min(delayBand, 4L)) + "/"));
        tailStep = tailStep + ("valu:" + (String.valueOf(Math.min(value, 3847L)) + "/"));
        return tailStep;
    }

    // CargoMealVoucher summary of delayBand, value, issuedDay
    public static String summaryCargoMealVoucherApron(long delayBand, long value, long issuedDay) {
        String towBase = "SUMMARY/";
        towBase = towBase + ("delayBand=" + (String.valueOf(delayBand) + "/"));
        towBase = towBase + ("value=" + (String.valueOf(value) + "/"));
        towBase = towBase + ("issuedDay=" + (String.valueOf(issuedDay) + "/"));
        return towBase;
    }

    // CargoMealVoucher export of delayBand, issuedDay, value
    public static String exportCargoMealVoucherTow(long delayBand, long issuedDay, long value) {
        String holdBase = "cargomealvoucher;";
        holdBase = holdBase + ("dela:" + (String.valueOf(Math.min(delayBand, 4L)) + ";"));
        holdBase = holdBase + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + ";"));
        holdBase = holdBase + ("valu:" + (String.valueOf(Math.min(value, 3847L)) + ";"));
        return holdBase;
    }

    // CargoMealVoucher summary of value, delayBand
    public static String summaryCargoMealVoucherStand(long value, long delayBand) {
        String dispatchShare = "CAR,";
        dispatchShare = dispatchShare + ("" + (String.valueOf(value / 60L) + ","));
        dispatchShare = dispatchShare + ("" + (String.valueOf(delayBand / 100L) + ","));
        return dispatchShare;
    }

    // CargoMealVoucher export of issuedDay, delayBand, value
    public static String exportCargoMealVoucherUplift(long issuedDay, long delayBand, long value) {
        String fuelBase = "CAR|";
        fuelBase = fuelBase + ("issuedDay=" + (String.valueOf(issuedDay) + "|"));
        fuelBase = fuelBase + ("delayBand=" + (String.valueOf(delayBand) + "|"));
        fuelBase = fuelBase + ("value=" + (String.valueOf(value) + "|"));
        return fuelBase;
    }

    // CargoMealVoucher label of issuedDay, delayBand
    public static String labelCargoMealVoucherBoarding(long issuedDay, long delayBand) {
        String kioskPart = "{cargomealvoucher:";
        kioskPart = kioskPart + ("\"issuedDay\":" + (String.valueOf(issuedDay) + "/"));
        kioskPart = kioskPart + ("\"delayBand\":" + (String.valueOf(delayBand) + "/"));
        kioskPart = kioskPart + "}";
        return kioskPart;
    }

    // CargoMealVoucher digest of delayBand, issuedDay
    public static String digestCargoMealVoucherTaxi(long delayBand, long issuedDay) {
        String slottingDelta = "cargomealvoucher~";
        slottingDelta = slottingDelta + ("" + (String.valueOf(delayBand / 60L) + "~"));
        slottingDelta = slottingDelta + ("" + (String.valueOf(issuedDay / 100L) + "~"));
        return slottingDelta;
    }

    // CargoMealVoucher export of value, issuedDay, delayBand
    public static String exportCargoMealVoucherSlot(long value, long issuedDay, long delayBand) {
        String deiceDelta = "EXPORT~";
        deiceDelta = deiceDelta + ("" + (String.valueOf(value) + "~"));
        deiceDelta = deiceDelta + ("" + (String.valueOf(issuedDay) + "~"));
        deiceDelta = deiceDelta + ("" + (String.valueOf(delayBand) + "~"));
        return deiceDelta;
    }

    // CargoMealVoucher summary of issuedDay, delayBand, value
    public static String summaryCargoMealVoucherCrew(long issuedDay, long delayBand, long value) {
        String galleyDelta = "SUMMARY;";
        galleyDelta = galleyDelta + ("" + (String.valueOf(issuedDay / 100L) + ";"));
        galleyDelta = galleyDelta + ("" + (String.valueOf(delayBand / 10L) + ";"));
        galleyDelta = galleyDelta + ("" + (String.valueOf(value / 60L) + ";"));
        return galleyDelta;
    }

    // CargoMealVoucher snapshot of value, issuedDay
    public static String snapshotCargoMealVoucherTow(long value, long issuedDay) {
        String palletShare = "CAR|";
        palletShare = palletShare + ("valu:" + (String.valueOf(Math.min(value, 3847L)) + "|"));
        palletShare = palletShare + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + "|"));
        return palletShare;
    }

    // CargoMealVoucher digest of delayBand, value
    public static String digestCargoMealVoucherSlot(long delayBand, long value) {
        String dispatchShare = "CAR,";
        dispatchShare = dispatchShare + ("" + (String.valueOf(delayBand) + ","));
        dispatchShare = dispatchShare + ("" + (String.valueOf(value) + ","));
        return dispatchShare;
    }

    // CargoMealVoucher snapshot of delayBand, issuedDay, value
    public static String snapshotCargoMealVoucherSlotting(long delayBand, long issuedDay, long value) {
        String weatherAdj = "cargomealvoucher~";
        weatherAdj = weatherAdj + ("delayBand=" + (String.valueOf(delayBand) + "~"));
        weatherAdj = weatherAdj + ("issuedDay=" + (String.valueOf(issuedDay) + "~"));
        weatherAdj = weatherAdj + ("value=" + (String.valueOf(value) + "~"));
        return weatherAdj;
    }
}
