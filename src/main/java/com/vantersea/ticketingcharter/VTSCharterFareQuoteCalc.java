package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Calc layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteCalc {
    private VTSCharterFareQuoteCalc() {}

    // CharterFareQuote: excess baggage fee for charterfarequote
    public static double bagExcessFeeCharterFareQuoteKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CharterFareQuote: excess baggage fee for charterfarequote
    public static double bagExcessFeeCharterFareQuoteRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterFareQuote: reserve fuel rule for charterfarequote
    public static double reserveFuelKgCharterFareQuoteMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterFareQuote: de-icing fluid need for charterfarequote
    public static double deiceFluidLitresCharterFareQuoteTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterFareQuote: ancillary revenue share for charterfarequote
    public static double ancillaryShareCharterFareQuoteTaxi(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CharterFareQuote: excess baggage fee for charterfarequote
    public static double bagExcessFeeCharterFareQuoteCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 9.0);
    }

    // CharterFareQuote: ancillary revenue share for charterfarequote
    public static double ancillaryShareCharterFareQuoteHangar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterFareQuote: excess baggage fee for charterfarequote
    public static double bagExcessFeeCharterFareQuoteBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 857696.0);
    }

    // CharterFareQuote: reserve fuel rule for charterfarequote
    public static double reserveFuelKgCharterFareQuoteDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 7.0);
    }

    // CharterFareQuote: excess baggage fee for charterfarequote
    public static double bagExcessFeeCharterFareQuoteGalley(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 3.0);
    }

    // CharterFareQuote: crew duty hours for charterfarequote
    public static double crewDutyHoursCharterFareQuoteTurn(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterFareQuote: ancillary revenue share for charterfarequote
    public static double ancillaryShareCharterFareQuoteUplift(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 708709.0);
    }

    // CharterFareQuote: takeoff mass for charterfarequote
    public static double takeoffMassKgCharterFareQuotePallet(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 745407.0);
    }

    // CharterFareQuote: reserve fuel rule for charterfarequote
    public static double reserveFuelKgCharterFareQuoteApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CharterFareQuote: yield per passenger mile for charterfarequote
    public static double yieldPerMileCharterFareQuoteCargo(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterFareQuote: load factor percent for charterfarequote
    public static double loadFactorPctCharterFareQuoteSector(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 508591.0);
    }

    // CharterFareQuote: de-icing fluid need for charterfarequote
    public static double deiceFluidLitresCharterFareQuoteMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }
}
