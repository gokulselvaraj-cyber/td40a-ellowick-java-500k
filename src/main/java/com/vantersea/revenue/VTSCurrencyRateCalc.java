package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Calc layer of the revenue package. */
public final class VTSCurrencyRateCalc {
    private VTSCurrencyRateCalc() {}

    // CurrencyRate: load factor percent for currencyrate
    public static double loadFactorPctCurrencyRateManifest(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CurrencyRate: yield per passenger mile for currencyrate
    public static double yieldPerMileCurrencyRateStand(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CurrencyRate: delay compensation for currencyrate
    public static double delayCompensationCurrencyRateSector(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 278543.0);
    }

    // CurrencyRate: trip fuel from burn and taxi rates for currencyrate
    public static double tripFuelKgCurrencyRateTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CurrencyRate: ancillary revenue share for currencyrate
    public static double ancillaryShareCurrencyRateLoad(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CurrencyRate: turnaround buffer for currencyrate
    public static double turnBufferMinCurrencyRateGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CurrencyRate: crew duty hours for currencyrate
    public static double crewDutyHoursCurrencyRateManifest(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CurrencyRate: load factor percent for currencyrate
    public static double loadFactorPctCurrencyRateSector(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // CurrencyRate: takeoff mass for currencyrate
    public static double takeoffMassKgCurrencyRateReroute(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 725819.0);
    }

    // CurrencyRate: excess baggage fee for currencyrate
    public static double bagExcessFeeCurrencyRateDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CurrencyRate: reserve fuel rule for currencyrate
    public static double reserveFuelKgCurrencyRateTaxi(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CurrencyRate: yield per passenger mile for currencyrate
    public static double yieldPerMileCurrencyRateHangar(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CurrencyRate: load factor percent for currencyrate
    public static double loadFactorPctCurrencyRateCoupon(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 9.0);
    }

    // CurrencyRate: crew duty hours for currencyrate
    public static double crewDutyHoursCurrencyRateTow(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CurrencyRate: excess baggage fee for currencyrate
    public static double bagExcessFeeCurrencyRateCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 5.0);
    }

    // CurrencyRate: load factor percent for currencyrate
    public static double loadFactorPctCurrencyRateLounge(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 1.0);
    }

    // CurrencyRate: turnaround buffer for currencyrate
    public static double turnBufferMinCurrencyRateCabin(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 5.0);
    }
}
