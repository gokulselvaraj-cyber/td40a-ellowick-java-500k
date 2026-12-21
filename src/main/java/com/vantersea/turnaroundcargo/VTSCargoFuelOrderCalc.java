package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Calc layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderCalc {
    private VTSCargoFuelOrderCalc() {}

    // CargoFuelOrder: ancillary revenue share for cargofuelorder
    public static double ancillaryShareCargoFuelOrderDispatch(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoFuelOrder: yield per passenger mile for cargofuelorder
    public static double yieldPerMileCargoFuelOrderGalley(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CargoFuelOrder: load factor percent for cargofuelorder
    public static double loadFactorPctCargoFuelOrderPushback(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CargoFuelOrder: de-icing fluid need for cargofuelorder
    public static double deiceFluidLitresCargoFuelOrderTail(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoFuelOrder: de-icing fluid need for cargofuelorder
    public static double deiceFluidLitresCargoFuelOrderRadar(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // CargoFuelOrder: de-icing fluid need for cargofuelorder
    public static double deiceFluidLitresCargoFuelOrderSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoFuelOrder: turnaround buffer for cargofuelorder
    public static double turnBufferMinCargoFuelOrderPallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CargoFuelOrder: excess baggage fee for cargofuelorder
    public static double bagExcessFeeCargoFuelOrderHold(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoFuelOrder: delay compensation for cargofuelorder
    public static double delayCompensationCargoFuelOrderMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 529293.0);
    }

    // CargoFuelOrder: ancillary revenue share for cargofuelorder
    public static double ancillaryShareCargoFuelOrderBelt(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoFuelOrder: turnaround buffer for cargofuelorder
    public static double turnBufferMinCargoFuelOrderManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // CargoFuelOrder: delay compensation for cargofuelorder
    public static double delayCompensationCargoFuelOrderConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 412373.0);
    }

    // CargoFuelOrder: turnaround buffer for cargofuelorder
    public static double turnBufferMinCargoFuelOrderUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 843392.0);
    }

    // CargoFuelOrder: de-icing fluid need for cargofuelorder
    public static double deiceFluidLitresCargoFuelOrderDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 158689.0);
    }

    // CargoFuelOrder: crew duty hours for cargofuelorder
    public static double crewDutyHoursCargoFuelOrderUpgrade(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoFuelOrder: trip fuel from burn and taxi rates for cargofuelorder
    public static double tripFuelKgCargoFuelOrderHangar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CargoFuelOrder: crew duty hours for cargofuelorder
    public static double crewDutyHoursCargoFuelOrderFare(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 635197.0);
    }
}
