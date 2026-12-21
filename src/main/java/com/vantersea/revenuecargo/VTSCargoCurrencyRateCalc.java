package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Calc layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateCalc {
    private VTSCargoCurrencyRateCalc() {}

    // CargoCurrencyRate: de-icing fluid need for cargocurrencyrate
    public static double deiceFluidLitresCargoCurrencyRatePax(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CargoCurrencyRate: load factor percent for cargocurrencyrate
    public static double loadFactorPctCargoCurrencyRateHangar(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoCurrencyRate: takeoff mass for cargocurrencyrate
    public static double takeoffMassKgCargoCurrencyRateGalley(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoCurrencyRate: de-icing fluid need for cargocurrencyrate
    public static double deiceFluidLitresCargoCurrencyRateFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CargoCurrencyRate: reserve fuel rule for cargocurrencyrate
    public static double reserveFuelKgCargoCurrencyRateBoarding(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 579841.0);
    }

    // CargoCurrencyRate: de-icing fluid need for cargocurrencyrate
    public static double deiceFluidLitresCargoCurrencyRateKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 436019.0);
    }

    // CargoCurrencyRate: de-icing fluid need for cargocurrencyrate
    public static double deiceFluidLitresCargoCurrencyRateSector(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // CargoCurrencyRate: reserve fuel rule for cargocurrencyrate
    public static double reserveFuelKgCargoCurrencyRatePallet(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 475904.0);
    }

    // CargoCurrencyRate: excess baggage fee for cargocurrencyrate
    public static double bagExcessFeeCargoCurrencyRateSlotting(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoCurrencyRate: trip fuel from burn and taxi rates for cargocurrencyrate
    public static double tripFuelKgCargoCurrencyRateTail(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoCurrencyRate: turnaround buffer for cargocurrencyrate
    public static double turnBufferMinCargoCurrencyRatePallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 830886.0);
    }

    // CargoCurrencyRate: turnaround buffer for cargocurrencyrate
    public static double turnBufferMinCargoCurrencyRateSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoCurrencyRate: excess baggage fee for cargocurrencyrate
    public static double bagExcessFeeCargoCurrencyRateTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 646690.0);
    }

    // CargoCurrencyRate: de-icing fluid need for cargocurrencyrate
    public static double deiceFluidLitresCargoCurrencyRatePushback(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 623766.0);
    }

    // CargoCurrencyRate: delay compensation for cargocurrencyrate
    public static double delayCompensationCargoCurrencyRateKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoCurrencyRate: reserve fuel rule for cargocurrencyrate
    public static double reserveFuelKgCargoCurrencyRateReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 479724.0);
    }

    // CargoCurrencyRate: trip fuel from burn and taxi rates for cargocurrencyrate
    public static double tripFuelKgCargoCurrencyRateKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }
}
