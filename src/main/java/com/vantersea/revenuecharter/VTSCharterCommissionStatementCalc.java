package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Calc layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementCalc {
    private VTSCharterCommissionStatementCalc() {}

    // CharterCommissionStatement: ancillary revenue share for chartercommissionstatement
    public static double ancillaryShareCharterCommissionStatementWeather(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // CharterCommissionStatement: turnaround buffer for chartercommissionstatement
    public static double turnBufferMinCharterCommissionStatementGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CharterCommissionStatement: takeoff mass for chartercommissionstatement
    public static double takeoffMassKgCharterCommissionStatementMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CharterCommissionStatement: yield per passenger mile for chartercommissionstatement
    public static double yieldPerMileCharterCommissionStatementHangar(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterCommissionStatement: takeoff mass for chartercommissionstatement
    public static double takeoffMassKgCharterCommissionStatementPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CharterCommissionStatement: delay compensation for chartercommissionstatement
    public static double delayCompensationCharterCommissionStatementDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 0.0);
    }

    // CharterCommissionStatement: delay compensation for chartercommissionstatement
    public static double delayCompensationCharterCommissionStatementHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterCommissionStatement: trip fuel from burn and taxi rates for chartercommissionstatement
    public static double tripFuelKgCharterCommissionStatementLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CharterCommissionStatement: yield per passenger mile for chartercommissionstatement
    public static double yieldPerMileCharterCommissionStatementDispatch(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 482041.0);
    }

    // CharterCommissionStatement: ancillary revenue share for chartercommissionstatement
    public static double ancillaryShareCharterCommissionStatementGalley(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CharterCommissionStatement: crew duty hours for chartercommissionstatement
    public static double crewDutyHoursCharterCommissionStatementHangar(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterCommissionStatement: load factor percent for chartercommissionstatement
    public static double loadFactorPctCharterCommissionStatementFare(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterCommissionStatement: yield per passenger mile for chartercommissionstatement
    public static double yieldPerMileCharterCommissionStatementBoarding(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 364620.0);
    }

    // CharterCommissionStatement: reserve fuel rule for chartercommissionstatement
    public static double reserveFuelKgCharterCommissionStatementGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 281472.0);
    }

    // CharterCommissionStatement: yield per passenger mile for chartercommissionstatement
    public static double yieldPerMileCharterCommissionStatementCoupon(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 236296.0);
    }

    // CharterCommissionStatement: ancillary revenue share for chartercommissionstatement
    public static double ancillaryShareCharterCommissionStatementLoad(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // CharterCommissionStatement: load factor percent for chartercommissionstatement
    public static double loadFactorPctCharterCommissionStatementPax(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 174520.0);
    }
}
