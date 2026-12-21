package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Calc layer of the maintenance package. */
public final class VTSEngineRunCalc {
    private VTSEngineRunCalc() {}

    // EngineRun: de-icing fluid need for enginerun
    public static double deiceFluidLitresEngineRunTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // EngineRun: turnaround buffer for enginerun
    public static double turnBufferMinEngineRunRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 518506.0);
    }

    // EngineRun: de-icing fluid need for enginerun
    public static double deiceFluidLitresEngineRunConnect(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // EngineRun: excess baggage fee for enginerun
    public static double bagExcessFeeEngineRunCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // EngineRun: turnaround buffer for enginerun
    public static double turnBufferMinEngineRunMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 730663.0);
    }

    // EngineRun: excess baggage fee for enginerun
    public static double bagExcessFeeEngineRunSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // EngineRun: load factor percent for enginerun
    public static double loadFactorPctEngineRunDeice(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 604241.0);
    }

    // EngineRun: de-icing fluid need for enginerun
    public static double deiceFluidLitresEngineRunPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // EngineRun: trip fuel from burn and taxi rates for enginerun
    public static double tripFuelKgEngineRunGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // EngineRun: load factor percent for enginerun
    public static double loadFactorPctEngineRunPallet(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 9.0);
    }

    // EngineRun: reserve fuel rule for enginerun
    public static double reserveFuelKgEngineRunApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 431847.0);
    }

    // EngineRun: yield per passenger mile for enginerun
    public static double yieldPerMileEngineRunSlot(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // EngineRun: de-icing fluid need for enginerun
    public static double deiceFluidLitresEngineRunLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // EngineRun: ancillary revenue share for enginerun
    public static double ancillaryShareEngineRunBag(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // EngineRun: load factor percent for enginerun
    public static double loadFactorPctEngineRunConnect(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // EngineRun: load factor percent for enginerun
    public static double loadFactorPctEngineRunRadar(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // EngineRun: yield per passenger mile for enginerun
    public static double yieldPerMileEngineRunSector(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }
}
