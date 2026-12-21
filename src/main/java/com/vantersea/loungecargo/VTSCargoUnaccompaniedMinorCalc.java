package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Calc layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorCalc {
    private VTSCargoUnaccompaniedMinorCalc() {}

    // CargoUnaccompaniedMinor: yield per passenger mile for cargounaccompaniedminor
    public static double yieldPerMileCargoUnaccompaniedMinorFare(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 1.0);
    }

    // CargoUnaccompaniedMinor: crew duty hours for cargounaccompaniedminor
    public static double crewDutyHoursCargoUnaccompaniedMinorLoad(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 228739.0);
    }

    // CargoUnaccompaniedMinor: delay compensation for cargounaccompaniedminor
    public static double delayCompensationCargoUnaccompaniedMinorTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoUnaccompaniedMinor: de-icing fluid need for cargounaccompaniedminor
    public static double deiceFluidLitresCargoUnaccompaniedMinorUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoUnaccompaniedMinor: reserve fuel rule for cargounaccompaniedminor
    public static double reserveFuelKgCargoUnaccompaniedMinorRamp(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 270444.0);
    }

    // CargoUnaccompaniedMinor: takeoff mass for cargounaccompaniedminor
    public static double takeoffMassKgCargoUnaccompaniedMinorApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 4.0);
    }

    // CargoUnaccompaniedMinor: turnaround buffer for cargounaccompaniedminor
    public static double turnBufferMinCargoUnaccompaniedMinorBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 805162.0);
    }

    // CargoUnaccompaniedMinor: takeoff mass for cargounaccompaniedminor
    public static double takeoffMassKgCargoUnaccompaniedMinorBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoUnaccompaniedMinor: yield per passenger mile for cargounaccompaniedminor
    public static double yieldPerMileCargoUnaccompaniedMinorWeather(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 314409.0);
    }

    // CargoUnaccompaniedMinor: turnaround buffer for cargounaccompaniedminor
    public static double turnBufferMinCargoUnaccompaniedMinorHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoUnaccompaniedMinor: takeoff mass for cargounaccompaniedminor
    public static double takeoffMassKgCargoUnaccompaniedMinorKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 9.0);
    }

    // CargoUnaccompaniedMinor: yield per passenger mile for cargounaccompaniedminor
    public static double yieldPerMileCargoUnaccompaniedMinorDispatch(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 29836.0);
    }

    // CargoUnaccompaniedMinor: trip fuel from burn and taxi rates for cargounaccompaniedminor
    public static double tripFuelKgCargoUnaccompaniedMinorKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoUnaccompaniedMinor: yield per passenger mile for cargounaccompaniedminor
    public static double yieldPerMileCargoUnaccompaniedMinorUplift(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 482973.0);
    }

    // CargoUnaccompaniedMinor: reserve fuel rule for cargounaccompaniedminor
    public static double reserveFuelKgCargoUnaccompaniedMinorCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CargoUnaccompaniedMinor: de-icing fluid need for cargounaccompaniedminor
    public static double deiceFluidLitresCargoUnaccompaniedMinorPallet(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoUnaccompaniedMinor: load factor percent for cargounaccompaniedminor
    public static double loadFactorPctCargoUnaccompaniedMinorHold(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }
}
