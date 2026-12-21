package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Calc layer of the flightopscargo package. */
public final class VTSCargoRotationCalc {
    private VTSCargoRotationCalc() {}

    // CargoRotation: load factor percent for cargorotation
    public static double loadFactorPctCargoRotationGate(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoRotation: reserve fuel rule for cargorotation
    public static double reserveFuelKgCargoRotationDeice(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoRotation: yield per passenger mile for cargorotation
    public static double yieldPerMileCargoRotationPallet(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoRotation: trip fuel from burn and taxi rates for cargorotation
    public static double tripFuelKgCargoRotationReroute(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoRotation: load factor percent for cargorotation
    public static double loadFactorPctCargoRotationConnect(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 870373.0);
    }

    // CargoRotation: reserve fuel rule for cargorotation
    public static double reserveFuelKgCargoRotationHold(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 331698.0);
    }

    // CargoRotation: turnaround buffer for cargorotation
    public static double turnBufferMinCargoRotationBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoRotation: crew duty hours for cargorotation
    public static double crewDutyHoursCargoRotationCrew(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 769945.0);
    }

    // CargoRotation: takeoff mass for cargorotation
    public static double takeoffMassKgCargoRotationMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoRotation: excess baggage fee for cargorotation
    public static double bagExcessFeeCargoRotationDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoRotation: ancillary revenue share for cargorotation
    public static double ancillaryShareCargoRotationCrew(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CargoRotation: excess baggage fee for cargorotation
    public static double bagExcessFeeCargoRotationPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoRotation: reserve fuel rule for cargorotation
    public static double reserveFuelKgCargoRotationConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoRotation: ancillary revenue share for cargorotation
    public static double ancillaryShareCargoRotationMileage(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoRotation: crew duty hours for cargorotation
    public static double crewDutyHoursCargoRotationCabin(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoRotation: turnaround buffer for cargorotation
    public static double turnBufferMinCargoRotationManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 2.0);
    }

    // CargoRotation: yield per passenger mile for cargorotation
    public static double yieldPerMileCargoRotationBelt(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }
}
