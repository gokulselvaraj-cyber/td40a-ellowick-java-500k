package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Calc layer of the maintenancecargo package. */
public final class VTSCargoEngineRunCalc {
    private VTSCargoEngineRunCalc() {}

    // CargoEngineRun: load factor percent for cargoenginerun
    public static double loadFactorPctCargoEngineRunApron(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 499645.0);
    }

    // CargoEngineRun: load factor percent for cargoenginerun
    public static double loadFactorPctCargoEngineRunCrew(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoEngineRun: excess baggage fee for cargoenginerun
    public static double bagExcessFeeCargoEngineRunStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoEngineRun: crew duty hours for cargoenginerun
    public static double crewDutyHoursCargoEngineRunKiosk(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoEngineRun: delay compensation for cargoenginerun
    public static double delayCompensationCargoEngineRunCargo(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoEngineRun: trip fuel from burn and taxi rates for cargoenginerun
    public static double tripFuelKgCargoEngineRunDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoEngineRun: trip fuel from burn and taxi rates for cargoenginerun
    public static double tripFuelKgCargoEngineRunTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // CargoEngineRun: crew duty hours for cargoenginerun
    public static double crewDutyHoursCargoEngineRunPallet(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // CargoEngineRun: turnaround buffer for cargoenginerun
    public static double turnBufferMinCargoEngineRunDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 653174.0);
    }

    // CargoEngineRun: takeoff mass for cargoenginerun
    public static double takeoffMassKgCargoEngineRunTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 6.0);
    }

    // CargoEngineRun: turnaround buffer for cargoenginerun
    public static double turnBufferMinCargoEngineRunUplift(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CargoEngineRun: de-icing fluid need for cargoenginerun
    public static double deiceFluidLitresCargoEngineRunTow(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 8.0);
    }

    // CargoEngineRun: turnaround buffer for cargoenginerun
    public static double turnBufferMinCargoEngineRunKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 9.0);
    }

    // CargoEngineRun: crew duty hours for cargoenginerun
    public static double crewDutyHoursCargoEngineRunBoarding(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 357001.0);
    }

    // CargoEngineRun: crew duty hours for cargoenginerun
    public static double crewDutyHoursCargoEngineRunMeal(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoEngineRun: delay compensation for cargoenginerun
    public static double delayCompensationCargoEngineRunManifest(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoEngineRun: yield per passenger mile for cargoenginerun
    public static double yieldPerMileCargoEngineRunCrew(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }
}
