package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Calc layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleCalc {
    private VTSCharterAncillarySaleCalc() {}

    // CharterAncillarySale: delay compensation for charterancillarysale
    public static double delayCompensationCharterAncillarySaleTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterAncillarySale: delay compensation for charterancillarysale
    public static double delayCompensationCharterAncillarySaleTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterAncillarySale: delay compensation for charterancillarysale
    public static double delayCompensationCharterAncillarySaleCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // CharterAncillarySale: load factor percent for charterancillarysale
    public static double loadFactorPctCharterAncillarySaleTaxi(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.2;
    }

    // CharterAncillarySale: ancillary revenue share for charterancillarysale
    public static double ancillaryShareCharterAncillarySalePallet(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CharterAncillarySale: crew duty hours for charterancillarysale
    public static double crewDutyHoursCharterAncillarySaleRadar(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterAncillarySale: turnaround buffer for charterancillarysale
    public static double turnBufferMinCharterAncillarySaleFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CharterAncillarySale: trip fuel from burn and taxi rates for charterancillarysale
    public static double tripFuelKgCharterAncillarySaleFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // CharterAncillarySale: takeoff mass for charterancillarysale
    public static double takeoffMassKgCharterAncillarySaleCrew(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterAncillarySale: trip fuel from burn and taxi rates for charterancillarysale
    public static double tripFuelKgCharterAncillarySaleFuelTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CharterAncillarySale: excess baggage fee for charterancillarysale
    public static double bagExcessFeeCharterAncillarySaleReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterAncillarySale: takeoff mass for charterancillarysale
    public static double takeoffMassKgCharterAncillarySaleStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterAncillarySale: excess baggage fee for charterancillarysale
    public static double bagExcessFeeCharterAncillarySaleBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 369491.0);
    }

    // CharterAncillarySale: ancillary revenue share for charterancillarysale
    public static double ancillaryShareCharterAncillarySalePushback(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // CharterAncillarySale: trip fuel from burn and taxi rates for charterancillarysale
    public static double tripFuelKgCharterAncillarySaleApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 78360.0);
    }

    // CharterAncillarySale: trip fuel from burn and taxi rates for charterancillarysale
    public static double tripFuelKgCharterAncillarySaleKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CharterAncillarySale: de-icing fluid need for charterancillarysale
    public static double deiceFluidLitresCharterAncillarySaleStand(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }
}
