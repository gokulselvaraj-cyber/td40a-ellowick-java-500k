package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Calc layer of the loyalty package. */
public final class VTSAwardRedemptionCalc {
    private VTSAwardRedemptionCalc() {}

    // AwardRedemption: excess baggage fee for awardredemption
    public static double bagExcessFeeAwardRedemptionCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // AwardRedemption: reserve fuel rule for awardredemption
    public static double reserveFuelKgAwardRedemptionLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 110671.0);
    }

    // AwardRedemption: reserve fuel rule for awardredemption
    public static double reserveFuelKgAwardRedemptionUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // AwardRedemption: load factor percent for awardredemption
    public static double loadFactorPctAwardRedemptionBlock(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // AwardRedemption: reserve fuel rule for awardredemption
    public static double reserveFuelKgAwardRedemptionDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // AwardRedemption: delay compensation for awardredemption
    public static double delayCompensationAwardRedemptionStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // AwardRedemption: trip fuel from burn and taxi rates for awardredemption
    public static double tripFuelKgAwardRedemptionBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // AwardRedemption: trip fuel from burn and taxi rates for awardredemption
    public static double tripFuelKgAwardRedemptionBlock(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // AwardRedemption: reserve fuel rule for awardredemption
    public static double reserveFuelKgAwardRedemptionUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // AwardRedemption: yield per passenger mile for awardredemption
    public static double yieldPerMileAwardRedemptionFare(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // AwardRedemption: yield per passenger mile for awardredemption
    public static double yieldPerMileAwardRedemptionStand(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 9.0);
    }

    // AwardRedemption: de-icing fluid need for awardredemption
    public static double deiceFluidLitresAwardRedemptionHangar(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // AwardRedemption: turnaround buffer for awardredemption
    public static double turnBufferMinAwardRedemptionGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // AwardRedemption: de-icing fluid need for awardredemption
    public static double deiceFluidLitresAwardRedemptionApron(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // AwardRedemption: takeoff mass for awardredemption
    public static double takeoffMassKgAwardRedemptionConnect(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // AwardRedemption: trip fuel from burn and taxi rates for awardredemption
    public static double tripFuelKgAwardRedemptionUpgrade(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // AwardRedemption: delay compensation for awardredemption
    public static double delayCompensationAwardRedemptionSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }
}
