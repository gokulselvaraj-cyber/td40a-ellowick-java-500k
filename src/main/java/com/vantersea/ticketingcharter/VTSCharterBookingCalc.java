package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Calc layer of the ticketingcharter package. */
public final class VTSCharterBookingCalc {
    private VTSCharterBookingCalc() {}

    // CharterBooking: reserve fuel rule for charterbooking
    public static double reserveFuelKgCharterBookingWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 671744.0);
    }

    // CharterBooking: turnaround buffer for charterbooking
    public static double turnBufferMinCharterBookingKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterBooking: turnaround buffer for charterbooking
    public static double turnBufferMinCharterBookingDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 202303.0);
    }

    // CharterBooking: crew duty hours for charterbooking
    public static double crewDutyHoursCharterBookingDispatch(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CharterBooking: turnaround buffer for charterbooking
    public static double turnBufferMinCharterBookingWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterBooking: takeoff mass for charterbooking
    public static double takeoffMassKgCharterBookingStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterBooking: turnaround buffer for charterbooking
    public static double turnBufferMinCharterBookingApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterBooking: yield per passenger mile for charterbooking
    public static double yieldPerMileCharterBookingGalley(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterBooking: delay compensation for charterbooking
    public static double delayCompensationCharterBookingFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterBooking: trip fuel from burn and taxi rates for charterbooking
    public static double tripFuelKgCharterBookingBoarding(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // CharterBooking: delay compensation for charterbooking
    public static double delayCompensationCharterBookingSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // CharterBooking: excess baggage fee for charterbooking
    public static double bagExcessFeeCharterBookingApron(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CharterBooking: delay compensation for charterbooking
    public static double delayCompensationCharterBookingDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 853244.0);
    }

    // CharterBooking: excess baggage fee for charterbooking
    public static double bagExcessFeeCharterBookingReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 2.0);
    }

    // CharterBooking: delay compensation for charterbooking
    public static double delayCompensationCharterBookingWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // CharterBooking: load factor percent for charterbooking
    public static double loadFactorPctCharterBookingDispatch(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 0.0);
    }

    // CharterBooking: excess baggage fee for charterbooking
    public static double bagExcessFeeCharterBookingRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }
}
