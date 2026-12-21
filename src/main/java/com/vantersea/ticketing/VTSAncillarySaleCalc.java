package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Calc layer of the ticketing package. */
public final class VTSAncillarySaleCalc {
    private VTSAncillarySaleCalc() {}

    // AncillarySale: yield per passenger mile for ancillarysale
    public static double yieldPerMileAncillarySaleSector(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 4.0);
    }

    // AncillarySale: crew duty hours for ancillarysale
    public static double crewDutyHoursAncillarySaleCrew(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // AncillarySale: yield per passenger mile for ancillarysale
    public static double yieldPerMileAncillarySaleManifest(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 525923.0);
    }

    // AncillarySale: de-icing fluid need for ancillarysale
    public static double deiceFluidLitresAncillarySaleBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // AncillarySale: load factor percent for ancillarysale
    public static double loadFactorPctAncillarySaleHold(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // AncillarySale: crew duty hours for ancillarysale
    public static double crewDutyHoursAncillarySaleWeather(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // AncillarySale: takeoff mass for ancillarysale
    public static double takeoffMassKgAncillarySaleUplift(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // AncillarySale: ancillary revenue share for ancillarysale
    public static double ancillaryShareAncillarySaleBag(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 755139.0);
    }

    // AncillarySale: de-icing fluid need for ancillarysale
    public static double deiceFluidLitresAncillarySaleCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // AncillarySale: delay compensation for ancillarysale
    public static double delayCompensationAncillarySalePallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // AncillarySale: de-icing fluid need for ancillarysale
    public static double deiceFluidLitresAncillarySaleTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 1.0);
    }

    // AncillarySale: crew duty hours for ancillarysale
    public static double crewDutyHoursAncillarySalePushback(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // AncillarySale: takeoff mass for ancillarysale
    public static double takeoffMassKgAncillarySaleTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 162760.0);
    }

    // AncillarySale: de-icing fluid need for ancillarysale
    public static double deiceFluidLitresAncillarySaleFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // AncillarySale: yield per passenger mile for ancillarysale
    public static double yieldPerMileAncillarySaleBoarding(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 415272.0);
    }

    // AncillarySale: delay compensation for ancillarysale
    public static double delayCompensationAncillarySaleTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // AncillarySale: delay compensation for ancillarysale
    public static double delayCompensationAncillarySalePushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 88000.0);
    }
}
