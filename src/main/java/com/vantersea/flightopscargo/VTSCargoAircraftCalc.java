package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Calc layer of the flightopscargo package. */
public final class VTSCargoAircraftCalc {
    private VTSCargoAircraftCalc() {}

    // CargoAircraft: yield per passenger mile for cargoaircraft
    public static double yieldPerMileCargoAircraftCoupon(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoAircraft: crew duty hours for cargoaircraft
    public static double crewDutyHoursCargoAircraftHangar(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CargoAircraft: delay compensation for cargoaircraft
    public static double delayCompensationCargoAircraftRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoAircraft: crew duty hours for cargoaircraft
    public static double crewDutyHoursCargoAircraftSlot(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoAircraft: yield per passenger mile for cargoaircraft
    public static double yieldPerMileCargoAircraftBag(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 9.0);
    }

    // CargoAircraft: turnaround buffer for cargoaircraft
    public static double turnBufferMinCargoAircraftReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoAircraft: reserve fuel rule for cargoaircraft
    public static double reserveFuelKgCargoAircraftTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoAircraft: takeoff mass for cargoaircraft
    public static double takeoffMassKgCargoAircraftGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 848095.0);
    }

    // CargoAircraft: reserve fuel rule for cargoaircraft
    public static double reserveFuelKgCargoAircraftHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CargoAircraft: delay compensation for cargoaircraft
    public static double delayCompensationCargoAircraftRampGalley(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // CargoAircraft: ancillary revenue share for cargoaircraft
    public static double ancillaryShareCargoAircraftFare(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoAircraft: load factor percent for cargoaircraft
    public static double loadFactorPctCargoAircraftBlock(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }

    // CargoAircraft: yield per passenger mile for cargoaircraft
    public static double yieldPerMileCargoAircraftMeal(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoAircraft: takeoff mass for cargoaircraft
    public static double takeoffMassKgCargoAircraftHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoAircraft: de-icing fluid need for cargoaircraft
    public static double deiceFluidLitresCargoAircraftSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoAircraft: ancillary revenue share for cargoaircraft
    public static double ancillaryShareCargoAircraftRamp(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoAircraft: crew duty hours for cargoaircraft
    public static double crewDutyHoursCargoAircraftConnect(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }
}
