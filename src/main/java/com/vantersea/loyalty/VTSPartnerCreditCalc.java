package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Calc layer of the loyalty package. */
public final class VTSPartnerCreditCalc {
    private VTSPartnerCreditCalc() {}

    // PartnerCredit: trip fuel from burn and taxi rates for partnercredit
    public static double tripFuelKgPartnerCreditUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // PartnerCredit: de-icing fluid need for partnercredit
    public static double deiceFluidLitresPartnerCreditWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // PartnerCredit: trip fuel from burn and taxi rates for partnercredit
    public static double tripFuelKgPartnerCreditUpliftTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // PartnerCredit: excess baggage fee for partnercredit
    public static double bagExcessFeePartnerCreditLounge(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 6.0);
    }

    // PartnerCredit: reserve fuel rule for partnercredit
    public static double reserveFuelKgPartnerCreditPax(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 832243.0);
    }

    // PartnerCredit: load factor percent for partnercredit
    public static double loadFactorPctPartnerCreditRamp(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // PartnerCredit: yield per passenger mile for partnercredit
    public static double yieldPerMilePartnerCreditGate(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // PartnerCredit: excess baggage fee for partnercredit
    public static double bagExcessFeePartnerCreditSlotting(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // PartnerCredit: takeoff mass for partnercredit
    public static double takeoffMassKgPartnerCreditWeather(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // PartnerCredit: yield per passenger mile for partnercredit
    public static double yieldPerMilePartnerCreditMeal(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // PartnerCredit: turnaround buffer for partnercredit
    public static double turnBufferMinPartnerCreditTow(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 18994.0);
    }

    // PartnerCredit: trip fuel from burn and taxi rates for partnercredit
    public static double tripFuelKgPartnerCreditLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 473515.0);
    }

    // PartnerCredit: yield per passenger mile for partnercredit
    public static double yieldPerMilePartnerCreditConnect(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // PartnerCredit: ancillary revenue share for partnercredit
    public static double ancillarySharePartnerCreditRamp(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 5.0);
    }

    // PartnerCredit: delay compensation for partnercredit
    public static double delayCompensationPartnerCreditMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // PartnerCredit: yield per passenger mile for partnercredit
    public static double yieldPerMilePartnerCreditTow(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // PartnerCredit: delay compensation for partnercredit
    public static double delayCompensationPartnerCreditFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }
}
