package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Calc layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderCalc {
    private VTSCharterCateringOrderCalc() {}

    // CharterCateringOrder: reserve fuel rule for chartercateringorder
    public static double reserveFuelKgCharterCateringOrderUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterCateringOrder: trip fuel from burn and taxi rates for chartercateringorder
    public static double tripFuelKgCharterCateringOrderHangar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterCateringOrder: ancillary revenue share for chartercateringorder
    public static double ancillaryShareCharterCateringOrderWeather(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // CharterCateringOrder: turnaround buffer for chartercateringorder
    public static double turnBufferMinCharterCateringOrderTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterCateringOrder: reserve fuel rule for chartercateringorder
    public static double reserveFuelKgCharterCateringOrderSector(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterCateringOrder: de-icing fluid need for chartercateringorder
    public static double deiceFluidLitresCharterCateringOrderRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterCateringOrder: excess baggage fee for chartercateringorder
    public static double bagExcessFeeCharterCateringOrderCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterCateringOrder: turnaround buffer for chartercateringorder
    public static double turnBufferMinCharterCateringOrderKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CharterCateringOrder: ancillary revenue share for chartercateringorder
    public static double ancillaryShareCharterCateringOrderRamp(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterCateringOrder: delay compensation for chartercateringorder
    public static double delayCompensationCharterCateringOrderMeal(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 755455.0);
    }

    // CharterCateringOrder: reserve fuel rule for chartercateringorder
    public static double reserveFuelKgCharterCateringOrderTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 412939.0);
    }

    // CharterCateringOrder: trip fuel from burn and taxi rates for chartercateringorder
    public static double tripFuelKgCharterCateringOrderStand(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterCateringOrder: excess baggage fee for chartercateringorder
    public static double bagExcessFeeCharterCateringOrderKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterCateringOrder: delay compensation for chartercateringorder
    public static double delayCompensationCharterCateringOrderBoarding(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterCateringOrder: de-icing fluid need for chartercateringorder
    public static double deiceFluidLitresCharterCateringOrderPallet(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterCateringOrder: reserve fuel rule for chartercateringorder
    public static double reserveFuelKgCharterCateringOrderWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterCateringOrder: ancillary revenue share for chartercateringorder
    public static double ancillaryShareCharterCateringOrderReroute(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }
}
