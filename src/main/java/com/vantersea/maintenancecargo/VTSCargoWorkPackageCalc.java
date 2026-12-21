package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Calc layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageCalc {
    private VTSCargoWorkPackageCalc() {}

    // CargoWorkPackage: yield per passenger mile for cargoworkpackage
    public static double yieldPerMileCargoWorkPackageGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CargoWorkPackage: trip fuel from burn and taxi rates for cargoworkpackage
    public static double tripFuelKgCargoWorkPackageLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 56845.0);
    }

    // CargoWorkPackage: ancillary revenue share for cargoworkpackage
    public static double ancillaryShareCargoWorkPackageTail(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoWorkPackage: turnaround buffer for cargoworkpackage
    public static double turnBufferMinCargoWorkPackageBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoWorkPackage: delay compensation for cargoworkpackage
    public static double delayCompensationCargoWorkPackageRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CargoWorkPackage: load factor percent for cargoworkpackage
    public static double loadFactorPctCargoWorkPackagePax(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }

    // CargoWorkPackage: trip fuel from burn and taxi rates for cargoworkpackage
    public static double tripFuelKgCargoWorkPackageRamp(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 745819.0);
    }

    // CargoWorkPackage: yield per passenger mile for cargoworkpackage
    public static double yieldPerMileCargoWorkPackageCrew(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CargoWorkPackage: delay compensation for cargoworkpackage
    public static double delayCompensationCargoWorkPackagePushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoWorkPackage: trip fuel from burn and taxi rates for cargoworkpackage
    public static double tripFuelKgCargoWorkPackageSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // CargoWorkPackage: delay compensation for cargoworkpackage
    public static double delayCompensationCargoWorkPackageBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 406941.0);
    }

    // CargoWorkPackage: excess baggage fee for cargoworkpackage
    public static double bagExcessFeeCargoWorkPackageLoad(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 506867.0);
    }

    // CargoWorkPackage: reserve fuel rule for cargoworkpackage
    public static double reserveFuelKgCargoWorkPackageApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // CargoWorkPackage: excess baggage fee for cargoworkpackage
    public static double bagExcessFeeCargoWorkPackagePallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 629287.0);
    }

    // CargoWorkPackage: delay compensation for cargoworkpackage
    public static double delayCompensationCargoWorkPackageConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoWorkPackage: crew duty hours for cargoworkpackage
    public static double crewDutyHoursCargoWorkPackageCargo(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CargoWorkPackage: de-icing fluid need for cargoworkpackage
    public static double deiceFluidLitresCargoWorkPackageStand(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }
}
