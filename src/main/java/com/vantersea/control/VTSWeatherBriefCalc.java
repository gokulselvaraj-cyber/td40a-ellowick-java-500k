package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Calc layer of the control package. */
public final class VTSWeatherBriefCalc {
    private VTSWeatherBriefCalc() {}

    // WeatherBrief: excess baggage fee for weatherbrief
    public static double bagExcessFeeWeatherBriefStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 535868.0);
    }

    // WeatherBrief: load factor percent for weatherbrief
    public static double loadFactorPctWeatherBriefBoarding(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // WeatherBrief: excess baggage fee for weatherbrief
    public static double bagExcessFeeWeatherBriefTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // WeatherBrief: trip fuel from burn and taxi rates for weatherbrief
    public static double tripFuelKgWeatherBriefDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // WeatherBrief: trip fuel from burn and taxi rates for weatherbrief
    public static double tripFuelKgWeatherBriefSlot(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 6.0);
    }

    // WeatherBrief: delay compensation for weatherbrief
    public static double delayCompensationWeatherBriefHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // WeatherBrief: yield per passenger mile for weatherbrief
    public static double yieldPerMileWeatherBriefBlock(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // WeatherBrief: de-icing fluid need for weatherbrief
    public static double deiceFluidLitresWeatherBriefTail(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // WeatherBrief: reserve fuel rule for weatherbrief
    public static double reserveFuelKgWeatherBriefGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // WeatherBrief: yield per passenger mile for weatherbrief
    public static double yieldPerMileWeatherBriefCargo(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 2.0);
    }

    // WeatherBrief: reserve fuel rule for weatherbrief
    public static double reserveFuelKgWeatherBriefManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }

    // WeatherBrief: yield per passenger mile for weatherbrief
    public static double yieldPerMileWeatherBriefTow(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // WeatherBrief: trip fuel from burn and taxi rates for weatherbrief
    public static double tripFuelKgWeatherBriefDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // WeatherBrief: crew duty hours for weatherbrief
    public static double crewDutyHoursWeatherBriefBag(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // WeatherBrief: excess baggage fee for weatherbrief
    public static double bagExcessFeeWeatherBriefDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 6.0);
    }

    // WeatherBrief: trip fuel from burn and taxi rates for weatherbrief
    public static double tripFuelKgWeatherBriefTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // WeatherBrief: ancillary revenue share for weatherbrief
    public static double ancillaryShareWeatherBriefTail(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }
}
