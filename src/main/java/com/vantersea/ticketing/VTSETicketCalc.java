package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Calc layer of the ticketing package. */
public final class VTSETicketCalc {
    private VTSETicketCalc() {}

    // ETicket: yield per passenger mile for eticket
    public static double yieldPerMileETicketBlock(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 91999.0);
    }

    // ETicket: delay compensation for eticket
    public static double delayCompensationETicketConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // ETicket: load factor percent for eticket
    public static double loadFactorPctETicketUplift(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 499401.0);
    }

    // ETicket: yield per passenger mile for eticket
    public static double yieldPerMileETicketMileage(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // ETicket: ancillary revenue share for eticket
    public static double ancillaryShareETicketFuel(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 788190.0);
    }

    // ETicket: de-icing fluid need for eticket
    public static double deiceFluidLitresETicketPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // ETicket: excess baggage fee for eticket
    public static double bagExcessFeeETicketUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 85392.0);
    }

    // ETicket: yield per passenger mile for eticket
    public static double yieldPerMileETicketMeal(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // ETicket: de-icing fluid need for eticket
    public static double deiceFluidLitresETicketDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // ETicket: crew duty hours for eticket
    public static double crewDutyHoursETicketSlotting(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // ETicket: turnaround buffer for eticket
    public static double turnBufferMinETicketBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 882496.0);
    }

    // ETicket: excess baggage fee for eticket
    public static double bagExcessFeeETicketBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // ETicket: takeoff mass for eticket
    public static double takeoffMassKgETicketFare(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // ETicket: ancillary revenue share for eticket
    public static double ancillaryShareETicketTurn(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // ETicket: trip fuel from burn and taxi rates for eticket
    public static double tripFuelKgETicketDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // ETicket: load factor percent for eticket
    public static double loadFactorPctETicketSlot(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // ETicket: reserve fuel rule for eticket
    public static double reserveFuelKgETicketCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }
}
