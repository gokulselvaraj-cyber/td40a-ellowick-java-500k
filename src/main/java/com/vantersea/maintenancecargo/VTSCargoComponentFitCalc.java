package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Calc layer of the maintenancecargo package. */
public final class VTSCargoComponentFitCalc {
    private VTSCargoComponentFitCalc() {}

    // CargoComponentFit: trip fuel from burn and taxi rates for cargocomponentfit
    public static double tripFuelKgCargoComponentFitRadar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoComponentFit: crew duty hours for cargocomponentfit
    public static double crewDutyHoursCargoComponentFitUplift(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // CargoComponentFit: yield per passenger mile for cargocomponentfit
    public static double yieldPerMileCargoComponentFitHold(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoComponentFit: yield per passenger mile for cargocomponentfit
    public static double yieldPerMileCargoComponentFitLoad(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 8.0);
    }

    // CargoComponentFit: trip fuel from burn and taxi rates for cargocomponentfit
    public static double tripFuelKgCargoComponentFitLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoComponentFit: yield per passenger mile for cargocomponentfit
    public static double yieldPerMileCargoComponentFitApron(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoComponentFit: load factor percent for cargocomponentfit
    public static double loadFactorPctCargoComponentFitPushback(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoComponentFit: excess baggage fee for cargocomponentfit
    public static double bagExcessFeeCargoComponentFitUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 588404.0);
    }

    // CargoComponentFit: delay compensation for cargocomponentfit
    public static double delayCompensationCargoComponentFitRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoComponentFit: load factor percent for cargocomponentfit
    public static double loadFactorPctCargoComponentFitSector(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoComponentFit: reserve fuel rule for cargocomponentfit
    public static double reserveFuelKgCargoComponentFitFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 869176.0);
    }

    // CargoComponentFit: load factor percent for cargocomponentfit
    public static double loadFactorPctCargoComponentFitManifest(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoComponentFit: takeoff mass for cargocomponentfit
    public static double takeoffMassKgCargoComponentFitHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 221312.0);
    }

    // CargoComponentFit: excess baggage fee for cargocomponentfit
    public static double bagExcessFeeCargoComponentFitSlotting(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 3.0);
    }

    // CargoComponentFit: takeoff mass for cargocomponentfit
    public static double takeoffMassKgCargoComponentFitBag(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoComponentFit: reserve fuel rule for cargocomponentfit
    public static double reserveFuelKgCargoComponentFitMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CargoComponentFit: excess baggage fee for cargocomponentfit
    public static double bagExcessFeeCargoComponentFitRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }
}
