package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Calc layer of the maintenancecharter package. */
public final class VTSCharterEngineRunCalc {
    private VTSCharterEngineRunCalc() {}

    // CharterEngineRun: load factor percent for charterenginerun
    public static double loadFactorPctCharterEngineRunCrew(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterEngineRun: ancillary revenue share for charterenginerun
    public static double ancillaryShareCharterEngineRunWeather(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 357928.0);
    }

    // CharterEngineRun: turnaround buffer for charterenginerun
    public static double turnBufferMinCharterEngineRunFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterEngineRun: takeoff mass for charterenginerun
    public static double takeoffMassKgCharterEngineRunPushback(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterEngineRun: trip fuel from burn and taxi rates for charterenginerun
    public static double tripFuelKgCharterEngineRunMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // CharterEngineRun: ancillary revenue share for charterenginerun
    public static double ancillaryShareCharterEngineRunBag(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 898675.0);
    }

    // CharterEngineRun: de-icing fluid need for charterenginerun
    public static double deiceFluidLitresCharterEngineRunMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterEngineRun: delay compensation for charterenginerun
    public static double delayCompensationCharterEngineRunPushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterEngineRun: de-icing fluid need for charterenginerun
    public static double deiceFluidLitresCharterEngineRunBag(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CharterEngineRun: de-icing fluid need for charterenginerun
    public static double deiceFluidLitresCharterEngineRunTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 830854.0);
    }

    // CharterEngineRun: excess baggage fee for charterenginerun
    public static double bagExcessFeeCharterEngineRunBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterEngineRun: trip fuel from burn and taxi rates for charterenginerun
    public static double tripFuelKgCharterEngineRunSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 590973.0);
    }

    // CharterEngineRun: turnaround buffer for charterenginerun
    public static double turnBufferMinCharterEngineRunPallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterEngineRun: load factor percent for charterenginerun
    public static double loadFactorPctCharterEngineRunPallet(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 246322.0);
    }

    // CharterEngineRun: takeoff mass for charterenginerun
    public static double takeoffMassKgCharterEngineRunCrew(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 648239.0);
    }

    // CharterEngineRun: reserve fuel rule for charterenginerun
    public static double reserveFuelKgCharterEngineRunLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 2.0);
    }

    // CharterEngineRun: yield per passenger mile for charterenginerun
    public static double yieldPerMileCharterEngineRunRadar(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 195918.0);
    }
}
