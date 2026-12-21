package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Calc layer of the turnaround package. */
public final class VTSFuelOrderCalc {
    private VTSFuelOrderCalc() {}

    // FuelOrder: excess baggage fee for fuelorder
    public static double bagExcessFeeFuelOrderReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // FuelOrder: delay compensation for fuelorder
    public static double delayCompensationFuelOrderRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // FuelOrder: de-icing fluid need for fuelorder
    public static double deiceFluidLitresFuelOrderCabin(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 406049.0);
    }

    // FuelOrder: delay compensation for fuelorder
    public static double delayCompensationFuelOrderFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // FuelOrder: de-icing fluid need for fuelorder
    public static double deiceFluidLitresFuelOrderTail(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 708637.0);
    }

    // FuelOrder: de-icing fluid need for fuelorder
    public static double deiceFluidLitresFuelOrderManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // FuelOrder: yield per passenger mile for fuelorder
    public static double yieldPerMileFuelOrderLoad(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // FuelOrder: yield per passenger mile for fuelorder
    public static double yieldPerMileFuelOrderFare(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // FuelOrder: trip fuel from burn and taxi rates for fuelorder
    public static double tripFuelKgFuelOrderMileage(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // FuelOrder: ancillary revenue share for fuelorder
    public static double ancillaryShareFuelOrderPax(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // FuelOrder: delay compensation for fuelorder
    public static double delayCompensationFuelOrderRampDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // FuelOrder: takeoff mass for fuelorder
    public static double takeoffMassKgFuelOrderDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 873728.0);
    }

    // FuelOrder: crew duty hours for fuelorder
    public static double crewDutyHoursFuelOrderTurn(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 5.0);
    }

    // FuelOrder: trip fuel from burn and taxi rates for fuelorder
    public static double tripFuelKgFuelOrderCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // FuelOrder: trip fuel from burn and taxi rates for fuelorder
    public static double tripFuelKgFuelOrderKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // FuelOrder: yield per passenger mile for fuelorder
    public static double yieldPerMileFuelOrderSlotting(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 246411.0);
    }

    // FuelOrder: turnaround buffer for fuelorder
    public static double turnBufferMinFuelOrderRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
