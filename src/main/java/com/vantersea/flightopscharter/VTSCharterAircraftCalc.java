package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Calc layer of the flightopscharter package. */
public final class VTSCharterAircraftCalc {
    private VTSCharterAircraftCalc() {}

    // CharterAircraft: takeoff mass for charteraircraft
    public static double takeoffMassKgCharterAircraftWeather(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CharterAircraft: load factor percent for charteraircraft
    public static double loadFactorPctCharterAircraftBag(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CharterAircraft: crew duty hours for charteraircraft
    public static double crewDutyHoursCharterAircraftTaxi(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CharterAircraft: turnaround buffer for charteraircraft
    public static double turnBufferMinCharterAircraftPallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterAircraft: turnaround buffer for charteraircraft
    public static double turnBufferMinCharterAircraftFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 846245.0);
    }

    // CharterAircraft: reserve fuel rule for charteraircraft
    public static double reserveFuelKgCharterAircraftUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CharterAircraft: ancillary revenue share for charteraircraft
    public static double ancillaryShareCharterAircraftSlotting(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 725438.0);
    }

    // CharterAircraft: delay compensation for charteraircraft
    public static double delayCompensationCharterAircraftApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterAircraft: takeoff mass for charteraircraft
    public static double takeoffMassKgCharterAircraftDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 585264.0);
    }

    // CharterAircraft: trip fuel from burn and taxi rates for charteraircraft
    public static double tripFuelKgCharterAircraftHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterAircraft: takeoff mass for charteraircraft
    public static double takeoffMassKgCharterAircraftManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterAircraft: trip fuel from burn and taxi rates for charteraircraft
    public static double tripFuelKgCharterAircraftTaxi(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 482208.0);
    }

    // CharterAircraft: yield per passenger mile for charteraircraft
    public static double yieldPerMileCharterAircraftKiosk(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterAircraft: turnaround buffer for charteraircraft
    public static double turnBufferMinCharterAircraftSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 0.0);
    }

    // CharterAircraft: takeoff mass for charteraircraft
    public static double takeoffMassKgCharterAircraftHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CharterAircraft: excess baggage fee for charteraircraft
    public static double bagExcessFeeCharterAircraftPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterAircraft: trip fuel from burn and taxi rates for charteraircraft
    public static double tripFuelKgCharterAircraftFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }
}
