package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Calc layer of the controlcharter package. */
public final class VTSCharterDutyLogCalc {
    private VTSCharterDutyLogCalc() {}

    // CharterDutyLog: crew duty hours for charterdutylog
    public static double crewDutyHoursCharterDutyLogMileage(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterDutyLog: delay compensation for charterdutylog
    public static double delayCompensationCharterDutyLogBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterDutyLog: ancillary revenue share for charterdutylog
    public static double ancillaryShareCharterDutyLogLoad(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 7.0);
    }

    // CharterDutyLog: yield per passenger mile for charterdutylog
    public static double yieldPerMileCharterDutyLogSector(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDutyLog: excess baggage fee for charterdutylog
    public static double bagExcessFeeCharterDutyLogPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterDutyLog: trip fuel from burn and taxi rates for charterdutylog
    public static double tripFuelKgCharterDutyLogPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterDutyLog: excess baggage fee for charterdutylog
    public static double bagExcessFeeCharterDutyLogConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterDutyLog: turnaround buffer for charterdutylog
    public static double turnBufferMinCharterDutyLogWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CharterDutyLog: turnaround buffer for charterdutylog
    public static double turnBufferMinCharterDutyLogSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CharterDutyLog: excess baggage fee for charterdutylog
    public static double bagExcessFeeCharterDutyLogBoarding(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterDutyLog: yield per passenger mile for charterdutylog
    public static double yieldPerMileCharterDutyLogTail(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 2.0);
    }

    // CharterDutyLog: load factor percent for charterdutylog
    public static double loadFactorPctCharterDutyLogMileage(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterDutyLog: trip fuel from burn and taxi rates for charterdutylog
    public static double tripFuelKgCharterDutyLogBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }

    // CharterDutyLog: ancillary revenue share for charterdutylog
    public static double ancillaryShareCharterDutyLogRamp(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterDutyLog: delay compensation for charterdutylog
    public static double delayCompensationCharterDutyLogReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CharterDutyLog: yield per passenger mile for charterdutylog
    public static double yieldPerMileCharterDutyLogTaxi(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDutyLog: delay compensation for charterdutylog
    public static double delayCompensationCharterDutyLogLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }
}
