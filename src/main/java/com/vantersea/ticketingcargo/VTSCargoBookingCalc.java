package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking Calc layer of the ticketingcargo package. */
public final class VTSCargoBookingCalc {
    private VTSCargoBookingCalc() {}

    // CargoBooking: turnaround buffer for cargobooking
    public static double turnBufferMinCargoBookingSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoBooking: crew duty hours for cargobooking
    public static double crewDutyHoursCargoBookingHold(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CargoBooking: excess baggage fee for cargobooking
    public static double bagExcessFeeCargoBookingFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoBooking: reserve fuel rule for cargobooking
    public static double reserveFuelKgCargoBookingMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoBooking: ancillary revenue share for cargobooking
    public static double ancillaryShareCargoBookingBag(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoBooking: excess baggage fee for cargobooking
    public static double bagExcessFeeCargoBookingPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoBooking: load factor percent for cargobooking
    public static double loadFactorPctCargoBookingBlock(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 84779.0);
    }

    // CargoBooking: crew duty hours for cargobooking
    public static double crewDutyHoursCargoBookingBelt(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CargoBooking: reserve fuel rule for cargobooking
    public static double reserveFuelKgCargoBookingRadar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 644798.0);
    }

    // CargoBooking: reserve fuel rule for cargobooking
    public static double reserveFuelKgCargoBookingMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoBooking: load factor percent for cargobooking
    public static double loadFactorPctCargoBookingConnect(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoBooking: reserve fuel rule for cargobooking
    public static double reserveFuelKgCargoBookingRadarRamp(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 0.0);
    }

    // CargoBooking: ancillary revenue share for cargobooking
    public static double ancillaryShareCargoBookingGate(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoBooking: reserve fuel rule for cargobooking
    public static double reserveFuelKgCargoBookingCabin(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CargoBooking: de-icing fluid need for cargobooking
    public static double deiceFluidLitresCargoBookingDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoBooking: ancillary revenue share for cargobooking
    public static double ancillaryShareCargoBookingBoarding(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoBooking: takeoff mass for cargobooking
    public static double takeoffMassKgCargoBookingMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }
}
