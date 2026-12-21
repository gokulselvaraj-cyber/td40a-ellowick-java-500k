package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Calc layer of the crewcargo package. */
public final class VTSCargoCrewPairingCalc {
    private VTSCargoCrewPairingCalc() {}

    // CargoCrewPairing: load factor percent for cargocrewpairing
    public static double loadFactorPctCargoCrewPairingManifest(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoCrewPairing: load factor percent for cargocrewpairing
    public static double loadFactorPctCargoCrewPairingKiosk(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // CargoCrewPairing: crew duty hours for cargocrewpairing
    public static double crewDutyHoursCargoCrewPairingTurn(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoCrewPairing: turnaround buffer for cargocrewpairing
    public static double turnBufferMinCargoCrewPairingWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 580613.0);
    }

    // CargoCrewPairing: crew duty hours for cargocrewpairing
    public static double crewDutyHoursCargoCrewPairingGate(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoCrewPairing: delay compensation for cargocrewpairing
    public static double delayCompensationCargoCrewPairingCoupon(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 182699.0);
    }

    // CargoCrewPairing: crew duty hours for cargocrewpairing
    public static double crewDutyHoursCargoCrewPairingTaxi(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoCrewPairing: crew duty hours for cargocrewpairing
    public static double crewDutyHoursCargoCrewPairingWeather(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoCrewPairing: delay compensation for cargocrewpairing
    public static double delayCompensationCargoCrewPairingReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoCrewPairing: delay compensation for cargocrewpairing
    public static double delayCompensationCargoCrewPairingPallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoCrewPairing: ancillary revenue share for cargocrewpairing
    public static double ancillaryShareCargoCrewPairingWeather(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 181482.0);
    }

    // CargoCrewPairing: turnaround buffer for cargocrewpairing
    public static double turnBufferMinCargoCrewPairingTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoCrewPairing: excess baggage fee for cargocrewpairing
    public static double bagExcessFeeCargoCrewPairingStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 411255.0);
    }

    // CargoCrewPairing: turnaround buffer for cargocrewpairing
    public static double turnBufferMinCargoCrewPairingBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoCrewPairing: turnaround buffer for cargocrewpairing
    public static double turnBufferMinCargoCrewPairingBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoCrewPairing: excess baggage fee for cargocrewpairing
    public static double bagExcessFeeCargoCrewPairingRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoCrewPairing: excess baggage fee for cargocrewpairing
    public static double bagExcessFeeCargoCrewPairingWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 571059.0);
    }
}
