package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Calc layer of the maintenancecharter package. */
public final class VTSCharterComponentFitCalc {
    private VTSCharterComponentFitCalc() {}

    // CharterComponentFit: takeoff mass for chartercomponentfit
    public static double takeoffMassKgCharterComponentFitBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 276975.0);
    }

    // CharterComponentFit: de-icing fluid need for chartercomponentfit
    public static double deiceFluidLitresCharterComponentFitLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 5.0);
    }

    // CharterComponentFit: ancillary revenue share for chartercomponentfit
    public static double ancillaryShareCharterComponentFitTail(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CharterComponentFit: load factor percent for chartercomponentfit
    public static double loadFactorPctCharterComponentFitUpgrade(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterComponentFit: load factor percent for chartercomponentfit
    public static double loadFactorPctCharterComponentFitUplift(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterComponentFit: delay compensation for chartercomponentfit
    public static double delayCompensationCharterComponentFitBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CharterComponentFit: crew duty hours for chartercomponentfit
    public static double crewDutyHoursCharterComponentFitMeal(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 29714.0);
    }

    // CharterComponentFit: takeoff mass for chartercomponentfit
    public static double takeoffMassKgCharterComponentFitGalley(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterComponentFit: excess baggage fee for chartercomponentfit
    public static double bagExcessFeeCharterComponentFitMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CharterComponentFit: delay compensation for chartercomponentfit
    public static double delayCompensationCharterComponentFitTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CharterComponentFit: ancillary revenue share for chartercomponentfit
    public static double ancillaryShareCharterComponentFitUplift(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 635385.0);
    }

    // CharterComponentFit: takeoff mass for chartercomponentfit
    public static double takeoffMassKgCharterComponentFitLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // CharterComponentFit: trip fuel from burn and taxi rates for chartercomponentfit
    public static double tripFuelKgCharterComponentFitHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 1.0);
    }

    // CharterComponentFit: excess baggage fee for chartercomponentfit
    public static double bagExcessFeeCharterComponentFitConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CharterComponentFit: trip fuel from burn and taxi rates for chartercomponentfit
    public static double tripFuelKgCharterComponentFitSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 643359.0);
    }

    // CharterComponentFit: crew duty hours for chartercomponentfit
    public static double crewDutyHoursCharterComponentFitTurn(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 698401.0);
    }

    // CharterComponentFit: crew duty hours for chartercomponentfit
    public static double crewDutyHoursCharterComponentFitSlot(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }
}
