package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Calc layer of the flightopscargo package. */
public final class VTSCargoFlightCalc {
    private VTSCargoFlightCalc() {}

    // CargoFlight: load factor percent for cargoflight
    public static double loadFactorPctCargoFlightDispatch(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 845148.0);
    }

    // CargoFlight: yield per passenger mile for cargoflight
    public static double yieldPerMileCargoFlightPushback(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoFlight: crew duty hours for cargoflight
    public static double crewDutyHoursCargoFlightPallet(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // CargoFlight: delay compensation for cargoflight
    public static double delayCompensationCargoFlightBoarding(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoFlight: yield per passenger mile for cargoflight
    public static double yieldPerMileCargoFlightSlotting(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 3.0);
    }

    // CargoFlight: reserve fuel rule for cargoflight
    public static double reserveFuelKgCargoFlightKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 377362.0);
    }

    // CargoFlight: ancillary revenue share for cargoflight
    public static double ancillaryShareCargoFlightConnect(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoFlight: ancillary revenue share for cargoflight
    public static double ancillaryShareCargoFlightSlot(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CargoFlight: crew duty hours for cargoflight
    public static double crewDutyHoursCargoFlightKiosk(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 9.0);
    }

    // CargoFlight: reserve fuel rule for cargoflight
    public static double reserveFuelKgCargoFlightBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // CargoFlight: de-icing fluid need for cargoflight
    public static double deiceFluidLitresCargoFlightDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoFlight: delay compensation for cargoflight
    public static double delayCompensationCargoFlightKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoFlight: trip fuel from burn and taxi rates for cargoflight
    public static double tripFuelKgCargoFlightCrew(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoFlight: ancillary revenue share for cargoflight
    public static double ancillaryShareCargoFlightDispatch(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CargoFlight: load factor percent for cargoflight
    public static double loadFactorPctCargoFlightPallet(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CargoFlight: ancillary revenue share for cargoflight
    public static double ancillaryShareCargoFlightSlotDeice(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoFlight: turnaround buffer for cargoflight
    public static double turnBufferMinCargoFlightDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }
}
