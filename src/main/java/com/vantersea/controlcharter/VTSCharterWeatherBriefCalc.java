package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Calc layer of the controlcharter package. */
public final class VTSCharterWeatherBriefCalc {
    private VTSCharterWeatherBriefCalc() {}

    // CharterWeatherBrief: trip fuel from burn and taxi rates for charterweatherbrief
    public static double tripFuelKgCharterWeatherBriefManifest(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterWeatherBrief: trip fuel from burn and taxi rates for charterweatherbrief
    public static double tripFuelKgCharterWeatherBriefCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }

    // CharterWeatherBrief: turnaround buffer for charterweatherbrief
    public static double turnBufferMinCharterWeatherBriefDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterWeatherBrief: excess baggage fee for charterweatherbrief
    public static double bagExcessFeeCharterWeatherBriefTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterWeatherBrief: crew duty hours for charterweatherbrief
    public static double crewDutyHoursCharterWeatherBriefTail(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 245720.0);
    }

    // CharterWeatherBrief: de-icing fluid need for charterweatherbrief
    public static double deiceFluidLitresCharterWeatherBriefManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 851717.0);
    }

    // CharterWeatherBrief: turnaround buffer for charterweatherbrief
    public static double turnBufferMinCharterWeatherBriefPallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterWeatherBrief: delay compensation for charterweatherbrief
    public static double delayCompensationCharterWeatherBriefStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterWeatherBrief: reserve fuel rule for charterweatherbrief
    public static double reserveFuelKgCharterWeatherBriefDeice(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterWeatherBrief: de-icing fluid need for charterweatherbrief
    public static double deiceFluidLitresCharterWeatherBriefReroute(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CharterWeatherBrief: takeoff mass for charterweatherbrief
    public static double takeoffMassKgCharterWeatherBriefKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterWeatherBrief: excess baggage fee for charterweatherbrief
    public static double bagExcessFeeCharterWeatherBriefRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterWeatherBrief: excess baggage fee for charterweatherbrief
    public static double bagExcessFeeCharterWeatherBriefMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterWeatherBrief: crew duty hours for charterweatherbrief
    public static double crewDutyHoursCharterWeatherBriefTurn(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CharterWeatherBrief: takeoff mass for charterweatherbrief
    public static double takeoffMassKgCharterWeatherBriefTurn(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // CharterWeatherBrief: ancillary revenue share for charterweatherbrief
    public static double ancillaryShareCharterWeatherBriefDeice(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterWeatherBrief: load factor percent for charterweatherbrief
    public static double loadFactorPctCharterWeatherBriefLoad(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }
}
