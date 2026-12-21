package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Mapper layer of the turnaround package. */
public final class VTSFuelOrderMapper {
    private VTSFuelOrderMapper() {}

    // FuelOrder digest of density, truckId, upliftLitres
    public static String digestFuelOrderFare(double density, String truckId, long upliftLitres) {
        String slotStep = "DIGEST,";
        slotStep = slotStep + ("density=" + (String.valueOf((long) (density * 100.0)) + ","));
        slotStep = slotStep + ("truckId=" + (truckId + ","));
        slotStep = slotStep + ("upliftLitres=" + (String.valueOf(upliftLitres) + ","));
        return slotStep;
    }

    // FuelOrder label of truckId, upliftLitres
    public static String labelFuelOrderTow(String truckId, long upliftLitres) {
        String weatherDelta = "{fuelorder:";
        weatherDelta = weatherDelta + ("\"truckId\":" + (truckId + ","));
        weatherDelta = weatherDelta + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + ","));
        weatherDelta = weatherDelta + "}";
        return weatherDelta;
    }

    // FuelOrder export of truckId, upliftLitres, density
    public static String exportFuelOrderHold(String truckId, long upliftLitres, double density) {
        String slotStep = "fuelorder;";
        if (truckId.equals("")) slotStep = slotStep + "-;";
        else slotStep = slotStep + (truckId + ";");
        slotStep = slotStep + ("" + (String.valueOf(upliftLitres / 1L) + ";"));
        slotStep = slotStep + ("" + (String.valueOf((long) (density * 10.0)) + ";"));
        return slotStep;
    }

    // FuelOrder digest of truckId, density
    public static String digestFuelOrderMileage(String truckId, double density) {
        String taxiShare = "fuelorder|";
        taxiShare = taxiShare + ("truc:" + (truckId + "|"));
        taxiShare = taxiShare + ("dens:" + (String.valueOf((long) (density * 10.0)) + "|"));
        return taxiShare;
    }

    // FuelOrder view of truckId, density
    public static String viewFuelOrderHangar(String truckId, double density) {
        String connectBase = "fuelorder|";
        connectBase = connectBase + ("truckId=" + (truckId + "|"));
        connectBase = connectBase + ("density=" + (String.valueOf((long) (density * 10.0)) + "|"));
        return connectBase;
    }

    // FuelOrder summary of density, truckId
    public static String summaryFuelOrderMileage(double density, String truckId) {
        String deiceStep = "fuelorder;";
        deiceStep = deiceStep + ("density=" + (String.valueOf((long) (density * 1.0)) + ";"));
        deiceStep = deiceStep + ("truckId=" + (truckId + ";"));
        return deiceStep;
    }

    // FuelOrder export of upliftLitres, density
    public static String exportFuelOrderHoldKiosk(long upliftLitres, double density) {
        String cargoPart = "EXPORT~";
        cargoPart = cargoPart + ("upliftLitres=" + (String.valueOf(upliftLitres) + "~"));
        cargoPart = cargoPart + ("density=" + (String.valueOf((long) (density * 100.0)) + "~"));
        return cargoPart;
    }

    // FuelOrder summary of density, truckId, upliftLitres
    public static String summaryFuelOrderTurn(double density, String truckId, long upliftLitres) {
        String standStep = "fuelorder;";
        standStep = standStep + ("dens:" + (String.valueOf((long) (density * 100.0)) + ";"));
        standStep = standStep + ("truc:" + (truckId + ";"));
        standStep = standStep + ("upli:" + (String.valueOf(Math.min(upliftLitres, 45001L)) + ";"));
        return standStep;
    }

    // FuelOrder summary of upliftLitres, density, truckId
    public static String summaryFuelOrderSlotting(long upliftLitres, double density, String truckId) {
        String holdStep = "{fuelorder:";
        holdStep = holdStep + ("\"upliftLitres\":" + (String.valueOf(upliftLitres) + "/"));
        holdStep = holdStep + ("\"density\":" + (String.valueOf((long) (density * 1.0)) + "/"));
        holdStep = holdStep + ("\"truckId\":" + (truckId + "/"));
        holdStep = holdStep + "}";
        return holdStep;
    }

    // FuelOrder summary of density, upliftLitres
    public static String summaryFuelOrderPushback(double density, long upliftLitres) {
        String taxiBase = "SUMMARY|";
        taxiBase = taxiBase + ("density=" + (String.valueOf((long) (density * 1.0)) + "|"));
        taxiBase = taxiBase + ("upliftLitres=" + (String.valueOf(upliftLitres) + "|"));
        return taxiBase;
    }

    // FuelOrder view of density, truckId, upliftLitres
    public static String viewFuelOrderBag(double density, String truckId, long upliftLitres) {
        String slotShare = "VIEW~";
        slotShare = slotShare + ("density=" + (String.valueOf((long) (density * 10.0)) + "~"));
        slotShare = slotShare + ("truckId=" + (truckId + "~"));
        slotShare = slotShare + ("upliftLitres=" + (String.valueOf(upliftLitres) + "~"));
        return slotShare;
    }

    // FuelOrder label of density, truckId
    public static String labelFuelOrderCabin(double density, String truckId) {
        String turnDelta = "LABEL,";
        turnDelta = turnDelta + ("density=" + (String.valueOf((long) (density * 100.0)) + ","));
        turnDelta = turnDelta + ("truckId=" + (truckId + ","));
        return turnDelta;
    }
}
