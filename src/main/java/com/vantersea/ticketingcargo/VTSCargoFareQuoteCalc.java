package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Calc layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteCalc {
    private VTSCargoFareQuoteCalc() {}

    // CargoFareQuote: yield per passenger mile for cargofarequote
    public static double yieldPerMileCargoFareQuoteUplift(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CargoFareQuote: trip fuel from burn and taxi rates for cargofarequote
    public static double tripFuelKgCargoFareQuotePushback(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 661814.0);
    }

    // CargoFareQuote: crew duty hours for cargofarequote
    public static double crewDutyHoursCargoFareQuoteReroute(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 163223.0);
    }

    // CargoFareQuote: ancillary revenue share for cargofarequote
    public static double ancillaryShareCargoFareQuoteDispatch(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoFareQuote: excess baggage fee for cargofarequote
    public static double bagExcessFeeCargoFareQuoteRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoFareQuote: turnaround buffer for cargofarequote
    public static double turnBufferMinCargoFareQuoteMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 87633.0);
    }

    // CargoFareQuote: de-icing fluid need for cargofarequote
    public static double deiceFluidLitresCargoFareQuoteLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoFareQuote: yield per passenger mile for cargofarequote
    public static double yieldPerMileCargoFareQuoteWeather(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 518208.0);
    }

    // CargoFareQuote: takeoff mass for cargofarequote
    public static double takeoffMassKgCargoFareQuoteDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoFareQuote: crew duty hours for cargofarequote
    public static double crewDutyHoursCargoFareQuoteTurn(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoFareQuote: load factor percent for cargofarequote
    public static double loadFactorPctCargoFareQuoteDispatch(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoFareQuote: excess baggage fee for cargofarequote
    public static double bagExcessFeeCargoFareQuoteSlot(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 675963.0);
    }

    // CargoFareQuote: de-icing fluid need for cargofarequote
    public static double deiceFluidLitresCargoFareQuoteGate(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoFareQuote: trip fuel from burn and taxi rates for cargofarequote
    public static double tripFuelKgCargoFareQuoteDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 285957.0);
    }

    // CargoFareQuote: turnaround buffer for cargofarequote
    public static double turnBufferMinCargoFareQuoteGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoFareQuote: load factor percent for cargofarequote
    public static double loadFactorPctCargoFareQuoteGalley(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 5.0);
    }

    // CargoFareQuote: reserve fuel rule for cargofarequote
    public static double reserveFuelKgCargoFareQuotePushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }
}
