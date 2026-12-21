package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Calc layer of the flightops package. */
public final class VTSAircraftCalc {
    private VTSAircraftCalc() {}

    // Aircraft: ancillary revenue share for aircraft
    public static double ancillaryShareAircraftBag(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // Aircraft: takeoff mass for aircraft
    public static double takeoffMassKgAircraftSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // Aircraft: yield per passenger mile for aircraft
    public static double yieldPerMileAircraftMileage(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // Aircraft: excess baggage fee for aircraft
    public static double bagExcessFeeAircraftTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // Aircraft: yield per passenger mile for aircraft
    public static double yieldPerMileAircraftTail(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // Aircraft: reserve fuel rule for aircraft
    public static double reserveFuelKgAircraftCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // Aircraft: turnaround buffer for aircraft
    public static double turnBufferMinAircraftBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // Aircraft: reserve fuel rule for aircraft
    public static double reserveFuelKgAircraftBoarding(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // Aircraft: delay compensation for aircraft
    public static double delayCompensationAircraftCoupon(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 305504.0);
    }

    // Aircraft: turnaround buffer for aircraft
    public static double turnBufferMinAircraftPax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 831258.0);
    }

    // Aircraft: trip fuel from burn and taxi rates for aircraft
    public static double tripFuelKgAircraftStand(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 8.0);
    }

    // Aircraft: yield per passenger mile for aircraft
    public static double yieldPerMileAircraftTaxi(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 1.0);
    }

    // Aircraft: trip fuel from burn and taxi rates for aircraft
    public static double tripFuelKgAircraftCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // Aircraft: turnaround buffer for aircraft
    public static double turnBufferMinAircraftGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // Aircraft: takeoff mass for aircraft
    public static double takeoffMassKgAircraftSector(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 696093.0);
    }

    // Aircraft: trip fuel from burn and taxi rates for aircraft
    public static double tripFuelKgAircraftApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 500525.0);
    }

    // Aircraft: delay compensation for aircraft
    public static double delayCompensationAircraftDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 349587.0);
    }
}
