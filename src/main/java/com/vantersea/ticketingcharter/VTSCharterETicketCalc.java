package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Calc layer of the ticketingcharter package. */
public final class VTSCharterETicketCalc {
    private VTSCharterETicketCalc() {}

    // CharterETicket: ancillary revenue share for chartereticket
    public static double ancillaryShareCharterETicketRadar(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 565244.0);
    }

    // CharterETicket: turnaround buffer for chartereticket
    public static double turnBufferMinCharterETicketCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CharterETicket: takeoff mass for chartereticket
    public static double takeoffMassKgCharterETicketFuel(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // CharterETicket: ancillary revenue share for chartereticket
    public static double ancillaryShareCharterETicketLounge(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterETicket: excess baggage fee for chartereticket
    public static double bagExcessFeeCharterETicketSlotting(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterETicket: delay compensation for chartereticket
    public static double delayCompensationCharterETicketUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CharterETicket: takeoff mass for chartereticket
    public static double takeoffMassKgCharterETicketStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 7.0);
    }

    // CharterETicket: turnaround buffer for chartereticket
    public static double turnBufferMinCharterETicketMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterETicket: excess baggage fee for chartereticket
    public static double bagExcessFeeCharterETicketPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterETicket: takeoff mass for chartereticket
    public static double takeoffMassKgCharterETicketDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }

    // CharterETicket: reserve fuel rule for chartereticket
    public static double reserveFuelKgCharterETicketBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterETicket: delay compensation for chartereticket
    public static double delayCompensationCharterETicketFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CharterETicket: yield per passenger mile for chartereticket
    public static double yieldPerMileCharterETicketMileage(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CharterETicket: load factor percent for chartereticket
    public static double loadFactorPctCharterETicketGalley(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterETicket: trip fuel from burn and taxi rates for chartereticket
    public static double tripFuelKgCharterETicketBlock(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CharterETicket: turnaround buffer for chartereticket
    public static double turnBufferMinCharterETicketDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CharterETicket: ancillary revenue share for chartereticket
    public static double ancillaryShareCharterETicketStand(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 16639.0);
    }
}
