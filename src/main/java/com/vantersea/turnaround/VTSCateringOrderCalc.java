package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Calc layer of the turnaround package. */
public final class VTSCateringOrderCalc {
    private VTSCateringOrderCalc() {}

    // CateringOrder: trip fuel from burn and taxi rates for cateringorder
    public static double tripFuelKgCateringOrderDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }

    // CateringOrder: turnaround buffer for cateringorder
    public static double turnBufferMinCateringOrderSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CateringOrder: yield per passenger mile for cateringorder
    public static double yieldPerMileCateringOrderTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CateringOrder: load factor percent for cateringorder
    public static double loadFactorPctCateringOrderCrew(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CateringOrder: takeoff mass for cateringorder
    public static double takeoffMassKgCateringOrderPallet(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }

    // CateringOrder: delay compensation for cateringorder
    public static double delayCompensationCateringOrderApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CateringOrder: crew duty hours for cateringorder
    public static double crewDutyHoursCateringOrderCabin(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 883683.0);
    }

    // CateringOrder: trip fuel from burn and taxi rates for cateringorder
    public static double tripFuelKgCateringOrderBlock(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CateringOrder: yield per passenger mile for cateringorder
    public static double yieldPerMileCateringOrderUpgrade(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CateringOrder: de-icing fluid need for cateringorder
    public static double deiceFluidLitresCateringOrderRadar(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 124243.0);
    }

    // CateringOrder: trip fuel from burn and taxi rates for cateringorder
    public static double tripFuelKgCateringOrderPallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CateringOrder: load factor percent for cateringorder
    public static double loadFactorPctCateringOrderMeal(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 262406.0);
    }

    // CateringOrder: crew duty hours for cateringorder
    public static double crewDutyHoursCateringOrderWeather(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CateringOrder: load factor percent for cateringorder
    public static double loadFactorPctCateringOrderBlock(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CateringOrder: load factor percent for cateringorder
    public static double loadFactorPctCateringOrderTail(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CateringOrder: load factor percent for cateringorder
    public static double loadFactorPctCateringOrderTow(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CateringOrder: excess baggage fee for cateringorder
    public static double bagExcessFeeCateringOrderGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 636496.0);
    }
}
