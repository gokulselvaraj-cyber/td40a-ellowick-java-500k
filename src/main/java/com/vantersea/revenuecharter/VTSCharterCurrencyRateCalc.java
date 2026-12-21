package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Calc layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateCalc {
    private VTSCharterCurrencyRateCalc() {}

    // CharterCurrencyRate: de-icing fluid need for chartercurrencyrate
    public static double deiceFluidLitresCharterCurrencyRateBelt(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CharterCurrencyRate: yield per passenger mile for chartercurrencyrate
    public static double yieldPerMileCharterCurrencyRateDeice(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterCurrencyRate: load factor percent for chartercurrencyrate
    public static double loadFactorPctCharterCurrencyRateRamp(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 244572.0);
    }

    // CharterCurrencyRate: excess baggage fee for chartercurrencyrate
    public static double bagExcessFeeCharterCurrencyRateSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterCurrencyRate: yield per passenger mile for chartercurrencyrate
    public static double yieldPerMileCharterCurrencyRateMeal(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterCurrencyRate: trip fuel from burn and taxi rates for chartercurrencyrate
    public static double tripFuelKgCharterCurrencyRateReroute(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterCurrencyRate: takeoff mass for chartercurrencyrate
    public static double takeoffMassKgCharterCurrencyRateApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CharterCurrencyRate: delay compensation for chartercurrencyrate
    public static double delayCompensationCharterCurrencyRateFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterCurrencyRate: excess baggage fee for chartercurrencyrate
    public static double bagExcessFeeCharterCurrencyRateCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 129520.0);
    }

    // CharterCurrencyRate: yield per passenger mile for chartercurrencyrate
    public static double yieldPerMileCharterCurrencyRatePax(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CharterCurrencyRate: load factor percent for chartercurrencyrate
    public static double loadFactorPctCharterCurrencyRateGalley(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterCurrencyRate: crew duty hours for chartercurrencyrate
    public static double crewDutyHoursCharterCurrencyRateSlotting(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterCurrencyRate: reserve fuel rule for chartercurrencyrate
    public static double reserveFuelKgCharterCurrencyRateMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 786350.0);
    }

    // CharterCurrencyRate: de-icing fluid need for chartercurrencyrate
    public static double deiceFluidLitresCharterCurrencyRateSlot(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 622723.0);
    }

    // CharterCurrencyRate: delay compensation for chartercurrencyrate
    public static double delayCompensationCharterCurrencyRatePushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterCurrencyRate: reserve fuel rule for chartercurrencyrate
    public static double reserveFuelKgCharterCurrencyRateTail(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CharterCurrencyRate: reserve fuel rule for chartercurrencyrate
    public static double reserveFuelKgCharterCurrencyRateBag(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }
}
