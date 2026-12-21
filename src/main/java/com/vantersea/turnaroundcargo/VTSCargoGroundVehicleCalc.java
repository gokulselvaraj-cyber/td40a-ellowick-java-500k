package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Calc layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleCalc {
    private VTSCargoGroundVehicleCalc() {}

    // CargoGroundVehicle: takeoff mass for cargogroundvehicle
    public static double takeoffMassKgCargoGroundVehicleLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CargoGroundVehicle: crew duty hours for cargogroundvehicle
    public static double crewDutyHoursCargoGroundVehicleLounge(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CargoGroundVehicle: takeoff mass for cargogroundvehicle
    public static double takeoffMassKgCargoGroundVehicleBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 7.0);
    }

    // CargoGroundVehicle: yield per passenger mile for cargogroundvehicle
    public static double yieldPerMileCargoGroundVehicleCrew(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 431621.0);
    }

    // CargoGroundVehicle: de-icing fluid need for cargogroundvehicle
    public static double deiceFluidLitresCargoGroundVehicleCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CargoGroundVehicle: yield per passenger mile for cargogroundvehicle
    public static double yieldPerMileCargoGroundVehicleCargo(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 221898.0);
    }

    // CargoGroundVehicle: delay compensation for cargogroundvehicle
    public static double delayCompensationCargoGroundVehicleBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 281888.0);
    }

    // CargoGroundVehicle: takeoff mass for cargogroundvehicle
    public static double takeoffMassKgCargoGroundVehicleDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 612610.0);
    }

    // CargoGroundVehicle: excess baggage fee for cargogroundvehicle
    public static double bagExcessFeeCargoGroundVehicleRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CargoGroundVehicle: excess baggage fee for cargogroundvehicle
    public static double bagExcessFeeCargoGroundVehicleGalley(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 3.0);
    }

    // CargoGroundVehicle: ancillary revenue share for cargogroundvehicle
    public static double ancillaryShareCargoGroundVehiclePax(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 491875.0);
    }

    // CargoGroundVehicle: ancillary revenue share for cargogroundvehicle
    public static double ancillaryShareCargoGroundVehicleTurn(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoGroundVehicle: reserve fuel rule for cargogroundvehicle
    public static double reserveFuelKgCargoGroundVehicleWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 6.0);
    }

    // CargoGroundVehicle: reserve fuel rule for cargogroundvehicle
    public static double reserveFuelKgCargoGroundVehicleMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // CargoGroundVehicle: delay compensation for cargogroundvehicle
    public static double delayCompensationCargoGroundVehicleSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // CargoGroundVehicle: turnaround buffer for cargogroundvehicle
    public static double turnBufferMinCargoGroundVehicleRamp(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoGroundVehicle: delay compensation for cargogroundvehicle
    public static double delayCompensationCargoGroundVehiclePallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }
}
