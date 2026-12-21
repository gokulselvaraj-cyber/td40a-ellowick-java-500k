package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Calc layer of the ticketingcargo package. */
public final class VTSCargoETicketCalc {
    private VTSCargoETicketCalc() {}

    // CargoETicket: takeoff mass for cargoeticket
    public static double takeoffMassKgCargoETicketTurn(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoETicket: de-icing fluid need for cargoeticket
    public static double deiceFluidLitresCargoETicketDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoETicket: trip fuel from burn and taxi rates for cargoeticket
    public static double tripFuelKgCargoETicketDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoETicket: crew duty hours for cargoeticket
    public static double crewDutyHoursCargoETicketFuel(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoETicket: reserve fuel rule for cargoeticket
    public static double reserveFuelKgCargoETicketTow(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoETicket: reserve fuel rule for cargoeticket
    public static double reserveFuelKgCargoETicketStand(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CargoETicket: delay compensation for cargoeticket
    public static double delayCompensationCargoETicketHold(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // CargoETicket: delay compensation for cargoeticket
    public static double delayCompensationCargoETicketApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 224726.0);
    }

    // CargoETicket: delay compensation for cargoeticket
    public static double delayCompensationCargoETicketBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoETicket: takeoff mass for cargoeticket
    public static double takeoffMassKgCargoETicketStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoETicket: turnaround buffer for cargoeticket
    public static double turnBufferMinCargoETicketHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoETicket: reserve fuel rule for cargoeticket
    public static double reserveFuelKgCargoETicketPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoETicket: turnaround buffer for cargoeticket
    public static double turnBufferMinCargoETicketFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 321117.0);
    }

    // CargoETicket: turnaround buffer for cargoeticket
    public static double turnBufferMinCargoETicketGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CargoETicket: turnaround buffer for cargoeticket
    public static double turnBufferMinCargoETicketHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoETicket: ancillary revenue share for cargoeticket
    public static double ancillaryShareCargoETicketSector(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoETicket: yield per passenger mile for cargoeticket
    public static double yieldPerMileCargoETicketKiosk(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }
}
