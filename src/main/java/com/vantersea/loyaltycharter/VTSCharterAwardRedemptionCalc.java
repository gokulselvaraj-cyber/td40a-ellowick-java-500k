package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Calc layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionCalc {
    private VTSCharterAwardRedemptionCalc() {}

    // CharterAwardRedemption: excess baggage fee for charterawardredemption
    public static double bagExcessFeeCharterAwardRedemptionTurn(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 2.0);
    }

    // CharterAwardRedemption: ancillary revenue share for charterawardredemption
    public static double ancillaryShareCharterAwardRedemptionGalley(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterAwardRedemption: yield per passenger mile for charterawardredemption
    public static double yieldPerMileCharterAwardRedemptionWeather(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterAwardRedemption: load factor percent for charterawardredemption
    public static double loadFactorPctCharterAwardRedemptionPushback(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 1.0);
    }

    // CharterAwardRedemption: yield per passenger mile for charterawardredemption
    public static double yieldPerMileCharterAwardRedemptionGalley(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 630167.0);
    }

    // CharterAwardRedemption: delay compensation for charterawardredemption
    public static double delayCompensationCharterAwardRedemptionBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterAwardRedemption: turnaround buffer for charterawardredemption
    public static double turnBufferMinCharterAwardRedemptionSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 162000.0);
    }

    // CharterAwardRedemption: load factor percent for charterawardredemption
    public static double loadFactorPctCharterAwardRedemptionWeather(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterAwardRedemption: yield per passenger mile for charterawardredemption
    public static double yieldPerMileCharterAwardRedemptionFare(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterAwardRedemption: yield per passenger mile for charterawardredemption
    public static double yieldPerMileCharterAwardRedemptionDispatch(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CharterAwardRedemption: yield per passenger mile for charterawardredemption
    public static double yieldPerMileCharterAwardRedemptionHangar(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterAwardRedemption: de-icing fluid need for charterawardredemption
    public static double deiceFluidLitresCharterAwardRedemptionCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CharterAwardRedemption: trip fuel from burn and taxi rates for charterawardredemption
    public static double tripFuelKgCharterAwardRedemptionSlot(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterAwardRedemption: turnaround buffer for charterawardredemption
    public static double turnBufferMinCharterAwardRedemptionBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // CharterAwardRedemption: turnaround buffer for charterawardredemption
    public static double turnBufferMinCharterAwardRedemptionTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 96798.0);
    }

    // CharterAwardRedemption: load factor percent for charterawardredemption
    public static double loadFactorPctCharterAwardRedemptionBag(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterAwardRedemption: takeoff mass for charterawardredemption
    public static double takeoffMassKgCharterAwardRedemptionTurn(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }
}
