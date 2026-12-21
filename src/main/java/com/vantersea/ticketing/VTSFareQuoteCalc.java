package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Calc layer of the ticketing package. */
public final class VTSFareQuoteCalc {
    private VTSFareQuoteCalc() {}

    // FareQuote: trip fuel from burn and taxi rates for farequote
    public static double tripFuelKgFareQuoteApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // FareQuote: yield per passenger mile for farequote
    public static double yieldPerMileFareQuoteWeather(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 72321.0);
    }

    // FareQuote: excess baggage fee for farequote
    public static double bagExcessFeeFareQuoteTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 618135.0);
    }

    // FareQuote: excess baggage fee for farequote
    public static double bagExcessFeeFareQuoteBag(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // FareQuote: turnaround buffer for farequote
    public static double turnBufferMinFareQuoteTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // FareQuote: delay compensation for farequote
    public static double delayCompensationFareQuoteLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 295594.0);
    }

    // FareQuote: trip fuel from burn and taxi rates for farequote
    public static double tripFuelKgFareQuoteKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 361267.0);
    }

    // FareQuote: ancillary revenue share for farequote
    public static double ancillaryShareFareQuoteApron(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // FareQuote: ancillary revenue share for farequote
    public static double ancillaryShareFareQuoteUplift(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // FareQuote: takeoff mass for farequote
    public static double takeoffMassKgFareQuoteLoad(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // FareQuote: delay compensation for farequote
    public static double delayCompensationFareQuoteApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 473349.0);
    }

    // FareQuote: crew duty hours for farequote
    public static double crewDutyHoursFareQuoteBelt(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // FareQuote: reserve fuel rule for farequote
    public static double reserveFuelKgFareQuoteGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // FareQuote: delay compensation for farequote
    public static double delayCompensationFareQuoteTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // FareQuote: excess baggage fee for farequote
    public static double bagExcessFeeFareQuoteCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // FareQuote: de-icing fluid need for farequote
    public static double deiceFluidLitresFareQuoteGate(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // FareQuote: load factor percent for farequote
    public static double loadFactorPctFareQuoteUplift(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 1.0);
    }
}
