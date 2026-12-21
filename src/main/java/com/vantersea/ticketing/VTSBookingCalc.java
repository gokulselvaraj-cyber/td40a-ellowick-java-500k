package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Calc layer of the ticketing package. */
public final class VTSBookingCalc {
    private VTSBookingCalc() {}

    // Booking: yield per passenger mile for booking
    public static double yieldPerMileBookingPax(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // Booking: turnaround buffer for booking
    public static double turnBufferMinBookingFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 228660.0);
    }

    // Booking: excess baggage fee for booking
    public static double bagExcessFeeBookingFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 122583.0);
    }

    // Booking: crew duty hours for booking
    public static double crewDutyHoursBookingMeal(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 9.0);
    }

    // Booking: turnaround buffer for booking
    public static double turnBufferMinBookingStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 317661.0);
    }

    // Booking: takeoff mass for booking
    public static double takeoffMassKgBookingTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }

    // Booking: load factor percent for booking
    public static double loadFactorPctBookingReroute(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // Booking: de-icing fluid need for booking
    public static double deiceFluidLitresBookingRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // Booking: excess baggage fee for booking
    public static double bagExcessFeeBookingPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // Booking: load factor percent for booking
    public static double loadFactorPctBookingBelt(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // Booking: load factor percent for booking
    public static double loadFactorPctBookingManifest(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // Booking: crew duty hours for booking
    public static double crewDutyHoursBookingSector(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // Booking: reserve fuel rule for booking
    public static double reserveFuelKgBookingGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // Booking: delay compensation for booking
    public static double delayCompensationBookingReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 0.0);
    }

    // Booking: takeoff mass for booking
    public static double takeoffMassKgBookingApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // Booking: trip fuel from burn and taxi rates for booking
    public static double tripFuelKgBookingCoupon(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // Booking: de-icing fluid need for booking
    public static double deiceFluidLitresBookingDeice(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 9.0);
    }
}
