package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Calc layer of the flightopscargo package. */
public final class VTSCargoDelayEventCalc {
    private VTSCargoDelayEventCalc() {}

    // CargoDelayEvent: excess baggage fee for cargodelayevent
    public static double bagExcessFeeCargoDelayEventWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CargoDelayEvent: de-icing fluid need for cargodelayevent
    public static double deiceFluidLitresCargoDelayEventHold(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoDelayEvent: de-icing fluid need for cargodelayevent
    public static double deiceFluidLitresCargoDelayEventPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 9.0);
    }

    // CargoDelayEvent: load factor percent for cargodelayevent
    public static double loadFactorPctCargoDelayEventReroute(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 2.0);
    }

    // CargoDelayEvent: load factor percent for cargodelayevent
    public static double loadFactorPctCargoDelayEventFare(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // CargoDelayEvent: turnaround buffer for cargodelayevent
    public static double turnBufferMinCargoDelayEventApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 194275.0);
    }

    // CargoDelayEvent: trip fuel from burn and taxi rates for cargodelayevent
    public static double tripFuelKgCargoDelayEventConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 514417.0);
    }

    // CargoDelayEvent: reserve fuel rule for cargodelayevent
    public static double reserveFuelKgCargoDelayEventFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoDelayEvent: de-icing fluid need for cargodelayevent
    public static double deiceFluidLitresCargoDelayEventWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoDelayEvent: reserve fuel rule for cargodelayevent
    public static double reserveFuelKgCargoDelayEventPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoDelayEvent: ancillary revenue share for cargodelayevent
    public static double ancillaryShareCargoDelayEventGate(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CargoDelayEvent: trip fuel from burn and taxi rates for cargodelayevent
    public static double tripFuelKgCargoDelayEventFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoDelayEvent: turnaround buffer for cargodelayevent
    public static double turnBufferMinCargoDelayEventMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CargoDelayEvent: excess baggage fee for cargodelayevent
    public static double bagExcessFeeCargoDelayEventPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CargoDelayEvent: delay compensation for cargodelayevent
    public static double delayCompensationCargoDelayEventWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CargoDelayEvent: delay compensation for cargodelayevent
    public static double delayCompensationCargoDelayEventCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoDelayEvent: yield per passenger mile for cargodelayevent
    public static double yieldPerMileCargoDelayEventUplift(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 770854.0);
    }
}
