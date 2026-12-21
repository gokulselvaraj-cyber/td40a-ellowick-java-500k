package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Calc layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerCalc {
    private VTSCharterFrequentFlyerCalc() {}

    // CharterFrequentFlyer: yield per passenger mile for charterfrequentflyer
    public static double yieldPerMileCharterFrequentFlyerPax(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 28264.0);
    }

    // CharterFrequentFlyer: excess baggage fee for charterfrequentflyer
    public static double bagExcessFeeCharterFrequentFlyerCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterFrequentFlyer: crew duty hours for charterfrequentflyer
    public static double crewDutyHoursCharterFrequentFlyerRamp(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 13082.0);
    }

    // CharterFrequentFlyer: yield per passenger mile for charterfrequentflyer
    public static double yieldPerMileCharterFrequentFlyerTail(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CharterFrequentFlyer: de-icing fluid need for charterfrequentflyer
    public static double deiceFluidLitresCharterFrequentFlyerTail(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 586070.0);
    }

    // CharterFrequentFlyer: reserve fuel rule for charterfrequentflyer
    public static double reserveFuelKgCharterFrequentFlyerUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterFrequentFlyer: excess baggage fee for charterfrequentflyer
    public static double bagExcessFeeCharterFrequentFlyerMileage(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 7.0);
    }

    // CharterFrequentFlyer: yield per passenger mile for charterfrequentflyer
    public static double yieldPerMileCharterFrequentFlyerSector(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterFrequentFlyer: load factor percent for charterfrequentflyer
    public static double loadFactorPctCharterFrequentFlyerPushback(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 664741.0);
    }

    // CharterFrequentFlyer: reserve fuel rule for charterfrequentflyer
    public static double reserveFuelKgCharterFrequentFlyerManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // CharterFrequentFlyer: turnaround buffer for charterfrequentflyer
    public static double turnBufferMinCharterFrequentFlyerSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterFrequentFlyer: reserve fuel rule for charterfrequentflyer
    public static double reserveFuelKgCharterFrequentFlyerCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CharterFrequentFlyer: turnaround buffer for charterfrequentflyer
    public static double turnBufferMinCharterFrequentFlyerFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // CharterFrequentFlyer: delay compensation for charterfrequentflyer
    public static double delayCompensationCharterFrequentFlyerReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // CharterFrequentFlyer: yield per passenger mile for charterfrequentflyer
    public static double yieldPerMileCharterFrequentFlyerMileage(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterFrequentFlyer: de-icing fluid need for charterfrequentflyer
    public static double deiceFluidLitresCharterFrequentFlyerMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterFrequentFlyer: excess baggage fee for charterfrequentflyer
    public static double bagExcessFeeCharterFrequentFlyerWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }
}
