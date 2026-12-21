package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Calc layer of the baggagecargo package. */
public final class VTSCargoClaimTicketCalc {
    private VTSCargoClaimTicketCalc() {}

    // CargoClaimTicket: reserve fuel rule for cargoclaimticket
    public static double reserveFuelKgCargoClaimTicketCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CargoClaimTicket: excess baggage fee for cargoclaimticket
    public static double bagExcessFeeCargoClaimTicketCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CargoClaimTicket: de-icing fluid need for cargoclaimticket
    public static double deiceFluidLitresCargoClaimTicketKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 485058.0);
    }

    // CargoClaimTicket: reserve fuel rule for cargoclaimticket
    public static double reserveFuelKgCargoClaimTicketReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // CargoClaimTicket: excess baggage fee for cargoclaimticket
    public static double bagExcessFeeCargoClaimTicketPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CargoClaimTicket: delay compensation for cargoclaimticket
    public static double delayCompensationCargoClaimTicketBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 173338.0);
    }

    // CargoClaimTicket: trip fuel from burn and taxi rates for cargoclaimticket
    public static double tripFuelKgCargoClaimTicketSlot(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoClaimTicket: ancillary revenue share for cargoclaimticket
    public static double ancillaryShareCargoClaimTicketDeice(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CargoClaimTicket: delay compensation for cargoclaimticket
    public static double delayCompensationCargoClaimTicketDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoClaimTicket: takeoff mass for cargoclaimticket
    public static double takeoffMassKgCargoClaimTicketStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // CargoClaimTicket: ancillary revenue share for cargoclaimticket
    public static double ancillaryShareCargoClaimTicketTaxi(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 68443.0);
    }

    // CargoClaimTicket: reserve fuel rule for cargoclaimticket
    public static double reserveFuelKgCargoClaimTicketConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoClaimTicket: de-icing fluid need for cargoclaimticket
    public static double deiceFluidLitresCargoClaimTicketFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoClaimTicket: excess baggage fee for cargoclaimticket
    public static double bagExcessFeeCargoClaimTicketStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoClaimTicket: excess baggage fee for cargoclaimticket
    public static double bagExcessFeeCargoClaimTicketUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 22093.0);
    }

    // CargoClaimTicket: reserve fuel rule for cargoclaimticket
    public static double reserveFuelKgCargoClaimTicketCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoClaimTicket: load factor percent for cargoclaimticket
    public static double loadFactorPctCargoClaimTicketSlotting(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 169791.0);
    }
}
