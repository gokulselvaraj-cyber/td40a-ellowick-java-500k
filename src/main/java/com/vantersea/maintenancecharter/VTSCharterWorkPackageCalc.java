package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Calc layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageCalc {
    private VTSCharterWorkPackageCalc() {}

    // CharterWorkPackage: load factor percent for charterworkpackage
    public static double loadFactorPctCharterWorkPackageFare(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 733960.0);
    }

    // CharterWorkPackage: ancillary revenue share for charterworkpackage
    public static double ancillaryShareCharterWorkPackageGate(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // CharterWorkPackage: delay compensation for charterworkpackage
    public static double delayCompensationCharterWorkPackageDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterWorkPackage: ancillary revenue share for charterworkpackage
    public static double ancillaryShareCharterWorkPackageReroute(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // CharterWorkPackage: de-icing fluid need for charterworkpackage
    public static double deiceFluidLitresCharterWorkPackagePushback(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CharterWorkPackage: delay compensation for charterworkpackage
    public static double delayCompensationCharterWorkPackageBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 201137.0);
    }

    // CharterWorkPackage: turnaround buffer for charterworkpackage
    public static double turnBufferMinCharterWorkPackageApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterWorkPackage: takeoff mass for charterworkpackage
    public static double takeoffMassKgCharterWorkPackageHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterWorkPackage: ancillary revenue share for charterworkpackage
    public static double ancillaryShareCharterWorkPackageBlock(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterWorkPackage: trip fuel from burn and taxi rates for charterworkpackage
    public static double tripFuelKgCharterWorkPackageBlock(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterWorkPackage: excess baggage fee for charterworkpackage
    public static double bagExcessFeeCharterWorkPackageSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 3.0);
    }

    // CharterWorkPackage: delay compensation for charterworkpackage
    public static double delayCompensationCharterWorkPackageDeice(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterWorkPackage: trip fuel from burn and taxi rates for charterworkpackage
    public static double tripFuelKgCharterWorkPackageCrew(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 6.0);
    }

    // CharterWorkPackage: yield per passenger mile for charterworkpackage
    public static double yieldPerMileCharterWorkPackageGalley(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 158359.0);
    }

    // CharterWorkPackage: de-icing fluid need for charterworkpackage
    public static double deiceFluidLitresCharterWorkPackageCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 1.0);
    }

    // CharterWorkPackage: load factor percent for charterworkpackage
    public static double loadFactorPctCharterWorkPackageRadar(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 0.0);
    }

    // CharterWorkPackage: trip fuel from burn and taxi rates for charterworkpackage
    public static double tripFuelKgCharterWorkPackageBoarding(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 261420.0);
    }
}
