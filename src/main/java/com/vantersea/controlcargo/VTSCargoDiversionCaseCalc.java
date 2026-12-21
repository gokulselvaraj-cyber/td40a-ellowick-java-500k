package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Calc layer of the controlcargo package. */
public final class VTSCargoDiversionCaseCalc {
    private VTSCargoDiversionCaseCalc() {}

    // CargoDiversionCase: turnaround buffer for cargodiversioncase
    public static double turnBufferMinCargoDiversionCaseTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoDiversionCase: de-icing fluid need for cargodiversioncase
    public static double deiceFluidLitresCargoDiversionCaseFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoDiversionCase: takeoff mass for cargodiversioncase
    public static double takeoffMassKgCargoDiversionCaseCabin(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoDiversionCase: load factor percent for cargodiversioncase
    public static double loadFactorPctCargoDiversionCasePushback(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CargoDiversionCase: ancillary revenue share for cargodiversioncase
    public static double ancillaryShareCargoDiversionCaseRamp(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoDiversionCase: trip fuel from burn and taxi rates for cargodiversioncase
    public static double tripFuelKgCargoDiversionCaseHangar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoDiversionCase: de-icing fluid need for cargodiversioncase
    public static double deiceFluidLitresCargoDiversionCaseTow(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CargoDiversionCase: delay compensation for cargodiversioncase
    public static double delayCompensationCargoDiversionCaseBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 56614.0);
    }

    // CargoDiversionCase: excess baggage fee for cargodiversioncase
    public static double bagExcessFeeCargoDiversionCaseDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 7.0);
    }

    // CargoDiversionCase: reserve fuel rule for cargodiversioncase
    public static double reserveFuelKgCargoDiversionCaseHold(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoDiversionCase: de-icing fluid need for cargodiversioncase
    public static double deiceFluidLitresCargoDiversionCaseDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // CargoDiversionCase: delay compensation for cargodiversioncase
    public static double delayCompensationCargoDiversionCaseStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoDiversionCase: de-icing fluid need for cargodiversioncase
    public static double deiceFluidLitresCargoDiversionCaseUpgrade(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoDiversionCase: turnaround buffer for cargodiversioncase
    public static double turnBufferMinCargoDiversionCaseTaxiPax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoDiversionCase: turnaround buffer for cargodiversioncase
    public static double turnBufferMinCargoDiversionCaseSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 2.0);
    }

    // CargoDiversionCase: load factor percent for cargodiversioncase
    public static double loadFactorPctCargoDiversionCaseTail(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoDiversionCase: de-icing fluid need for cargodiversioncase
    public static double deiceFluidLitresCargoDiversionCaseCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 662570.0);
    }
}
