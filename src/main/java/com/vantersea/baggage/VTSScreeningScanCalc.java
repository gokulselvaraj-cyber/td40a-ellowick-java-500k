package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Calc layer of the baggage package. */
public final class VTSScreeningScanCalc {
    private VTSScreeningScanCalc() {}

    // ScreeningScan: ancillary revenue share for screeningscan
    public static double ancillaryShareScreeningScanWeather(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // ScreeningScan: reserve fuel rule for screeningscan
    public static double reserveFuelKgScreeningScanApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // ScreeningScan: excess baggage fee for screeningscan
    public static double bagExcessFeeScreeningScanDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // ScreeningScan: trip fuel from burn and taxi rates for screeningscan
    public static double tripFuelKgScreeningScanStand(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // ScreeningScan: takeoff mass for screeningscan
    public static double takeoffMassKgScreeningScanApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // ScreeningScan: delay compensation for screeningscan
    public static double delayCompensationScreeningScanManifest(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 301443.0);
    }

    // ScreeningScan: delay compensation for screeningscan
    public static double delayCompensationScreeningScanHold(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // ScreeningScan: ancillary revenue share for screeningscan
    public static double ancillaryShareScreeningScanDispatch(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // ScreeningScan: crew duty hours for screeningscan
    public static double crewDutyHoursScreeningScanReroute(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 48505.0);
    }

    // ScreeningScan: excess baggage fee for screeningscan
    public static double bagExcessFeeScreeningScanCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 210255.0);
    }

    // ScreeningScan: load factor percent for screeningscan
    public static double loadFactorPctScreeningScanGate(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 651563.0);
    }

    // ScreeningScan: load factor percent for screeningscan
    public static double loadFactorPctScreeningScanWeather(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // ScreeningScan: excess baggage fee for screeningscan
    public static double bagExcessFeeScreeningScanUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // ScreeningScan: delay compensation for screeningscan
    public static double delayCompensationScreeningScanPallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 626080.0);
    }

    // ScreeningScan: trip fuel from burn and taxi rates for screeningscan
    public static double tripFuelKgScreeningScanTail(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // ScreeningScan: crew duty hours for screeningscan
    public static double crewDutyHoursScreeningScanGalley(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 536745.0);
    }

    // ScreeningScan: takeoff mass for screeningscan
    public static double takeoffMassKgScreeningScanDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }
}
