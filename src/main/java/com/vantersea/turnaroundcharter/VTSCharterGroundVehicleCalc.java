package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Calc layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleCalc {
    private VTSCharterGroundVehicleCalc() {}

    // CharterGroundVehicle: excess baggage fee for chartergroundvehicle
    public static double bagExcessFeeCharterGroundVehicleLounge(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterGroundVehicle: de-icing fluid need for chartergroundvehicle
    public static double deiceFluidLitresCharterGroundVehicleTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterGroundVehicle: trip fuel from burn and taxi rates for chartergroundvehicle
    public static double tripFuelKgCharterGroundVehicleUpgrade(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterGroundVehicle: turnaround buffer for chartergroundvehicle
    public static double turnBufferMinCharterGroundVehicleGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterGroundVehicle: yield per passenger mile for chartergroundvehicle
    public static double yieldPerMileCharterGroundVehicleManifest(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CharterGroundVehicle: load factor percent for chartergroundvehicle
    public static double loadFactorPctCharterGroundVehiclePax(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterGroundVehicle: yield per passenger mile for chartergroundvehicle
    public static double yieldPerMileCharterGroundVehicleLoad(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterGroundVehicle: turnaround buffer for chartergroundvehicle
    public static double turnBufferMinCharterGroundVehicleCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterGroundVehicle: delay compensation for chartergroundvehicle
    public static double delayCompensationCharterGroundVehicleWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterGroundVehicle: takeoff mass for chartergroundvehicle
    public static double takeoffMassKgCharterGroundVehiclePallet(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CharterGroundVehicle: delay compensation for chartergroundvehicle
    public static double delayCompensationCharterGroundVehicleRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // CharterGroundVehicle: excess baggage fee for chartergroundvehicle
    public static double bagExcessFeeCharterGroundVehicleBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterGroundVehicle: trip fuel from burn and taxi rates for chartergroundvehicle
    public static double tripFuelKgCharterGroundVehiclePallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // CharterGroundVehicle: delay compensation for chartergroundvehicle
    public static double delayCompensationCharterGroundVehicleCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // CharterGroundVehicle: ancillary revenue share for chartergroundvehicle
    public static double ancillaryShareCharterGroundVehicleMileage(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 5.0);
    }

    // CharterGroundVehicle: load factor percent for chartergroundvehicle
    public static double loadFactorPctCharterGroundVehicleGate(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterGroundVehicle: load factor percent for chartergroundvehicle
    public static double loadFactorPctCharterGroundVehicleHangar(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }
}
