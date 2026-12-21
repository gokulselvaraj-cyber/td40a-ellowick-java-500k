package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Calc layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionCalc {
    private VTSCargoAwardRedemptionCalc() {}

    // CargoAwardRedemption: yield per passenger mile for cargoawardredemption
    public static double yieldPerMileCargoAwardRedemptionCargo(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 322301.0);
    }

    // CargoAwardRedemption: trip fuel from burn and taxi rates for cargoawardredemption
    public static double tripFuelKgCargoAwardRedemptionBag(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }

    // CargoAwardRedemption: excess baggage fee for cargoawardredemption
    public static double bagExcessFeeCargoAwardRedemptionBag(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoAwardRedemption: delay compensation for cargoawardredemption
    public static double delayCompensationCargoAwardRedemptionTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoAwardRedemption: trip fuel from burn and taxi rates for cargoawardredemption
    public static double tripFuelKgCargoAwardRedemptionPallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoAwardRedemption: takeoff mass for cargoawardredemption
    public static double takeoffMassKgCargoAwardRedemptionBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoAwardRedemption: reserve fuel rule for cargoawardredemption
    public static double reserveFuelKgCargoAwardRedemptionBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 7.0);
    }

    // CargoAwardRedemption: turnaround buffer for cargoawardredemption
    public static double turnBufferMinCargoAwardRedemptionSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // CargoAwardRedemption: yield per passenger mile for cargoawardredemption
    public static double yieldPerMileCargoAwardRedemptionStand(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoAwardRedemption: load factor percent for cargoawardredemption
    public static double loadFactorPctCargoAwardRedemptionTail(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 696691.0);
    }

    // CargoAwardRedemption: trip fuel from burn and taxi rates for cargoawardredemption
    public static double tripFuelKgCargoAwardRedemptionMileage(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoAwardRedemption: crew duty hours for cargoawardredemption
    public static double crewDutyHoursCargoAwardRedemptionBag(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoAwardRedemption: ancillary revenue share for cargoawardredemption
    public static double ancillaryShareCargoAwardRedemptionWeather(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoAwardRedemption: turnaround buffer for cargoawardredemption
    public static double turnBufferMinCargoAwardRedemptionHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CargoAwardRedemption: ancillary revenue share for cargoawardredemption
    public static double ancillaryShareCargoAwardRedemptionTail(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoAwardRedemption: takeoff mass for cargoawardredemption
    public static double takeoffMassKgCargoAwardRedemptionTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CargoAwardRedemption: takeoff mass for cargoawardredemption
    public static double takeoffMassKgCargoAwardRedemptionCabin(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }
}
