package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Calc layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunCalc {
    private VTSCargoInvoiceRunCalc() {}

    // CargoInvoiceRun: de-icing fluid need for cargoinvoicerun
    public static double deiceFluidLitresCargoInvoiceRunStand(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 771448.0);
    }

    // CargoInvoiceRun: delay compensation for cargoinvoicerun
    public static double delayCompensationCargoInvoiceRunLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoInvoiceRun: crew duty hours for cargoinvoicerun
    public static double crewDutyHoursCargoInvoiceRunCargo(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoInvoiceRun: crew duty hours for cargoinvoicerun
    public static double crewDutyHoursCargoInvoiceRunBag(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoInvoiceRun: load factor percent for cargoinvoicerun
    public static double loadFactorPctCargoInvoiceRunBelt(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoInvoiceRun: turnaround buffer for cargoinvoicerun
    public static double turnBufferMinCargoInvoiceRunHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 9.0);
    }

    // CargoInvoiceRun: yield per passenger mile for cargoinvoicerun
    public static double yieldPerMileCargoInvoiceRunPushback(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CargoInvoiceRun: de-icing fluid need for cargoinvoicerun
    public static double deiceFluidLitresCargoInvoiceRunSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoInvoiceRun: yield per passenger mile for cargoinvoicerun
    public static double yieldPerMileCargoInvoiceRunLounge(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 481752.0);
    }

    // CargoInvoiceRun: delay compensation for cargoinvoicerun
    public static double delayCompensationCargoInvoiceRunTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoInvoiceRun: takeoff mass for cargoinvoicerun
    public static double takeoffMassKgCargoInvoiceRunHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoInvoiceRun: yield per passenger mile for cargoinvoicerun
    public static double yieldPerMileCargoInvoiceRunReroute(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 2.0);
    }

    // CargoInvoiceRun: crew duty hours for cargoinvoicerun
    public static double crewDutyHoursCargoInvoiceRunStand(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoInvoiceRun: load factor percent for cargoinvoicerun
    public static double loadFactorPctCargoInvoiceRunFare(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CargoInvoiceRun: reserve fuel rule for cargoinvoicerun
    public static double reserveFuelKgCargoInvoiceRunHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // CargoInvoiceRun: delay compensation for cargoinvoicerun
    public static double delayCompensationCargoInvoiceRunGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CargoInvoiceRun: takeoff mass for cargoinvoicerun
    public static double takeoffMassKgCargoInvoiceRunGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
