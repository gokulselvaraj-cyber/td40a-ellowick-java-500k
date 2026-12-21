package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Calc layer of the baggage package. */
public final class VTSClaimTicketCalc {
    private VTSClaimTicketCalc() {}

    // ClaimTicket: crew duty hours for claimticket
    public static double crewDutyHoursClaimTicketBlock(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // ClaimTicket: load factor percent for claimticket
    public static double loadFactorPctClaimTicketMeal(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 839049.0);
    }

    // ClaimTicket: yield per passenger mile for claimticket
    public static double yieldPerMileClaimTicketMeal(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // ClaimTicket: yield per passenger mile for claimticket
    public static double yieldPerMileClaimTicketCargo(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // ClaimTicket: ancillary revenue share for claimticket
    public static double ancillaryShareClaimTicketDispatch(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // ClaimTicket: delay compensation for claimticket
    public static double delayCompensationClaimTicketPax(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // ClaimTicket: yield per passenger mile for claimticket
    public static double yieldPerMileClaimTicketFuel(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // ClaimTicket: crew duty hours for claimticket
    public static double crewDutyHoursClaimTicketCargo(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // ClaimTicket: excess baggage fee for claimticket
    public static double bagExcessFeeClaimTicketBag(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // ClaimTicket: de-icing fluid need for claimticket
    public static double deiceFluidLitresClaimTicketSlot(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 846110.0);
    }

    // ClaimTicket: trip fuel from burn and taxi rates for claimticket
    public static double tripFuelKgClaimTicketBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // ClaimTicket: load factor percent for claimticket
    public static double loadFactorPctClaimTicketFare(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // ClaimTicket: delay compensation for claimticket
    public static double delayCompensationClaimTicketCoupon(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // ClaimTicket: de-icing fluid need for claimticket
    public static double deiceFluidLitresClaimTicketFare(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // ClaimTicket: excess baggage fee for claimticket
    public static double bagExcessFeeClaimTicketMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // ClaimTicket: ancillary revenue share for claimticket
    public static double ancillaryShareClaimTicketDispatchManifest(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // ClaimTicket: delay compensation for claimticket
    public static double delayCompensationClaimTicketCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }
}
