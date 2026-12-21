package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Calc layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunCalc {
    private VTSCharterInvoiceRunCalc() {}

    // CharterInvoiceRun: load factor percent for charterinvoicerun
    public static double loadFactorPctCharterInvoiceRunCoupon(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 95893.0);
    }

    // CharterInvoiceRun: reserve fuel rule for charterinvoicerun
    public static double reserveFuelKgCharterInvoiceRunSector(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 776733.0);
    }

    // CharterInvoiceRun: trip fuel from burn and taxi rates for charterinvoicerun
    public static double tripFuelKgCharterInvoiceRunGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterInvoiceRun: delay compensation for charterinvoicerun
    public static double delayCompensationCharterInvoiceRunBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterInvoiceRun: reserve fuel rule for charterinvoicerun
    public static double reserveFuelKgCharterInvoiceRunCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 842086.0);
    }

    // CharterInvoiceRun: trip fuel from burn and taxi rates for charterinvoicerun
    public static double tripFuelKgCharterInvoiceRunSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 5.0);
    }

    // CharterInvoiceRun: ancillary revenue share for charterinvoicerun
    public static double ancillaryShareCharterInvoiceRunSector(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 44817.0);
    }

    // CharterInvoiceRun: yield per passenger mile for charterinvoicerun
    public static double yieldPerMileCharterInvoiceRunDispatch(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 122258.0);
    }

    // CharterInvoiceRun: takeoff mass for charterinvoicerun
    public static double takeoffMassKgCharterInvoiceRunKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterInvoiceRun: yield per passenger mile for charterinvoicerun
    public static double yieldPerMileCharterInvoiceRunMileage(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterInvoiceRun: de-icing fluid need for charterinvoicerun
    public static double deiceFluidLitresCharterInvoiceRunCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterInvoiceRun: reserve fuel rule for charterinvoicerun
    public static double reserveFuelKgCharterInvoiceRunPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterInvoiceRun: de-icing fluid need for charterinvoicerun
    public static double deiceFluidLitresCharterInvoiceRunDeice(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterInvoiceRun: de-icing fluid need for charterinvoicerun
    public static double deiceFluidLitresCharterInvoiceRunTow(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CharterInvoiceRun: de-icing fluid need for charterinvoicerun
    public static double deiceFluidLitresCharterInvoiceRunBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterInvoiceRun: delay compensation for charterinvoicerun
    public static double delayCompensationCharterInvoiceRunWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CharterInvoiceRun: yield per passenger mile for charterinvoicerun
    public static double yieldPerMileCharterInvoiceRunBlock(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }
}
