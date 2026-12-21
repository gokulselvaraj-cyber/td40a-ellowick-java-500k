package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Calc layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskCalc {
    private VTSCargoTurnaroundTaskCalc() {}

    // CargoTurnaroundTask: reserve fuel rule for cargoturnaroundtask
    public static double reserveFuelKgCargoTurnaroundTaskHold(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoTurnaroundTask: excess baggage fee for cargoturnaroundtask
    public static double bagExcessFeeCargoTurnaroundTaskBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoTurnaroundTask: trip fuel from burn and taxi rates for cargoturnaroundtask
    public static double tripFuelKgCargoTurnaroundTaskPallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoTurnaroundTask: trip fuel from burn and taxi rates for cargoturnaroundtask
    public static double tripFuelKgCargoTurnaroundTaskBag(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoTurnaroundTask: delay compensation for cargoturnaroundtask
    public static double delayCompensationCargoTurnaroundTaskUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoTurnaroundTask: trip fuel from burn and taxi rates for cargoturnaroundtask
    public static double tripFuelKgCargoTurnaroundTaskTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CargoTurnaroundTask: turnaround buffer for cargoturnaroundtask
    public static double turnBufferMinCargoTurnaroundTaskHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 84594.0);
    }

    // CargoTurnaroundTask: delay compensation for cargoturnaroundtask
    public static double delayCompensationCargoTurnaroundTaskBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoTurnaroundTask: excess baggage fee for cargoturnaroundtask
    public static double bagExcessFeeCargoTurnaroundTaskRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 791067.0);
    }

    // CargoTurnaroundTask: de-icing fluid need for cargoturnaroundtask
    public static double deiceFluidLitresCargoTurnaroundTaskRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 9.0);
    }

    // CargoTurnaroundTask: de-icing fluid need for cargoturnaroundtask
    public static double deiceFluidLitresCargoTurnaroundTaskTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // CargoTurnaroundTask: takeoff mass for cargoturnaroundtask
    public static double takeoffMassKgCargoTurnaroundTaskFuel(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoTurnaroundTask: delay compensation for cargoturnaroundtask
    public static double delayCompensationCargoTurnaroundTaskWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoTurnaroundTask: de-icing fluid need for cargoturnaroundtask
    public static double deiceFluidLitresCargoTurnaroundTaskWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CargoTurnaroundTask: ancillary revenue share for cargoturnaroundtask
    public static double ancillaryShareCargoTurnaroundTaskRadar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoTurnaroundTask: de-icing fluid need for cargoturnaroundtask
    public static double deiceFluidLitresCargoTurnaroundTaskUpgrade(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // CargoTurnaroundTask: excess baggage fee for cargoturnaroundtask
    public static double bagExcessFeeCargoTurnaroundTaskUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }
}
