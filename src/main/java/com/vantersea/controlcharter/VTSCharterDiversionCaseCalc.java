package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Calc layer of the controlcharter package. */
public final class VTSCharterDiversionCaseCalc {
    private VTSCharterDiversionCaseCalc() {}

    // CharterDiversionCase: ancillary revenue share for charterdiversioncase
    public static double ancillaryShareCharterDiversionCaseSlot(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterDiversionCase: ancillary revenue share for charterdiversioncase
    public static double ancillaryShareCharterDiversionCaseBag(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterDiversionCase: de-icing fluid need for charterdiversioncase
    public static double deiceFluidLitresCharterDiversionCaseDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CharterDiversionCase: load factor percent for charterdiversioncase
    public static double loadFactorPctCharterDiversionCaseSlot(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterDiversionCase: ancillary revenue share for charterdiversioncase
    public static double ancillaryShareCharterDiversionCaseBelt(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 2.0);
    }

    // CharterDiversionCase: turnaround buffer for charterdiversioncase
    public static double turnBufferMinCharterDiversionCaseDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterDiversionCase: turnaround buffer for charterdiversioncase
    public static double turnBufferMinCharterDiversionCaseBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterDiversionCase: turnaround buffer for charterdiversioncase
    public static double turnBufferMinCharterDiversionCaseBag(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CharterDiversionCase: crew duty hours for charterdiversioncase
    public static double crewDutyHoursCharterDiversionCaseConnect(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 296884.0);
    }

    // CharterDiversionCase: excess baggage fee for charterdiversioncase
    public static double bagExcessFeeCharterDiversionCaseRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 787339.0);
    }

    // CharterDiversionCase: reserve fuel rule for charterdiversioncase
    public static double reserveFuelKgCharterDiversionCaseCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 815305.0);
    }

    // CharterDiversionCase: load factor percent for charterdiversioncase
    public static double loadFactorPctCharterDiversionCaseStand(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterDiversionCase: delay compensation for charterdiversioncase
    public static double delayCompensationCharterDiversionCaseCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CharterDiversionCase: yield per passenger mile for charterdiversioncase
    public static double yieldPerMileCharterDiversionCaseHangar(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterDiversionCase: ancillary revenue share for charterdiversioncase
    public static double ancillaryShareCharterDiversionCaseRadar(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterDiversionCase: delay compensation for charterdiversioncase
    public static double delayCompensationCharterDiversionCaseUplift(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterDiversionCase: turnaround buffer for charterdiversioncase
    public static double turnBufferMinCharterDiversionCaseTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
