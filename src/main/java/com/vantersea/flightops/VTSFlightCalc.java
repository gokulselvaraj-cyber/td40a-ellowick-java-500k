package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Calc layer of the flightops package. */
public final class VTSFlightCalc {
    private VTSFlightCalc() {}

    // Flight: reserve fuel rule for flight
    public static double reserveFuelKgFlightApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 812425.0);
    }

    // Flight: takeoff mass for flight
    public static double takeoffMassKgFlightGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 136380.0);
    }

    // Flight: load factor percent for flight
    public static double loadFactorPctFlightPallet(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // Flight: yield per passenger mile for flight
    public static double yieldPerMileFlightUplift(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // Flight: takeoff mass for flight
    public static double takeoffMassKgFlightManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 663244.0);
    }

    // Flight: takeoff mass for flight
    public static double takeoffMassKgFlightUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 6.0);
    }

    // Flight: excess baggage fee for flight
    public static double bagExcessFeeFlightBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // Flight: crew duty hours for flight
    public static double crewDutyHoursFlightPushback(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // Flight: load factor percent for flight
    public static double loadFactorPctFlightDeice(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // Flight: trip fuel from burn and taxi rates for flight
    public static double tripFuelKgFlightFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 762099.0);
    }

    // Flight: yield per passenger mile for flight
    public static double yieldPerMileFlightTurn(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // Flight: ancillary revenue share for flight
    public static double ancillaryShareFlightBlock(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // Flight: delay compensation for flight
    public static double delayCompensationFlightMeal(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // Flight: trip fuel from burn and taxi rates for flight
    public static double tripFuelKgFlightApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // Flight: trip fuel from burn and taxi rates for flight
    public static double tripFuelKgFlightCrew(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // Flight: load factor percent for flight
    public static double loadFactorPctFlightLounge(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // Flight: ancillary revenue share for flight
    public static double ancillaryShareFlightPax(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }
}
