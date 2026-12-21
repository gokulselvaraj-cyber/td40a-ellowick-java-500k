package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Calc layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckCalc {
    private VTSCharterAirworthinessCheckCalc() {}

    // CharterAirworthinessCheck: yield per passenger mile for charterairworthinesscheck
    public static double yieldPerMileCharterAirworthinessCheckManifest(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CharterAirworthinessCheck: excess baggage fee for charterairworthinesscheck
    public static double bagExcessFeeCharterAirworthinessCheckWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CharterAirworthinessCheck: delay compensation for charterairworthinesscheck
    public static double delayCompensationCharterAirworthinessCheckRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterAirworthinessCheck: de-icing fluid need for charterairworthinesscheck
    public static double deiceFluidLitresCharterAirworthinessCheckConnect(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // CharterAirworthinessCheck: reserve fuel rule for charterairworthinesscheck
    public static double reserveFuelKgCharterAirworthinessCheckSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterAirworthinessCheck: reserve fuel rule for charterairworthinesscheck
    public static double reserveFuelKgCharterAirworthinessCheckBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 6.0);
    }

    // CharterAirworthinessCheck: yield per passenger mile for charterairworthinesscheck
    public static double yieldPerMileCharterAirworthinessCheckRadar(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 128741.0);
    }

    // CharterAirworthinessCheck: crew duty hours for charterairworthinesscheck
    public static double crewDutyHoursCharterAirworthinessCheckUplift(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CharterAirworthinessCheck: de-icing fluid need for charterairworthinesscheck
    public static double deiceFluidLitresCharterAirworthinessCheckFare(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterAirworthinessCheck: trip fuel from burn and taxi rates for charterairworthinesscheck
    public static double tripFuelKgCharterAirworthinessCheckUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterAirworthinessCheck: load factor percent for charterairworthinesscheck
    public static double loadFactorPctCharterAirworthinessCheckTow(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterAirworthinessCheck: reserve fuel rule for charterairworthinesscheck
    public static double reserveFuelKgCharterAirworthinessCheckLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterAirworthinessCheck: reserve fuel rule for charterairworthinesscheck
    public static double reserveFuelKgCharterAirworthinessCheckWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 808316.0);
    }

    // CharterAirworthinessCheck: ancillary revenue share for charterairworthinesscheck
    public static double ancillaryShareCharterAirworthinessCheckTow(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterAirworthinessCheck: de-icing fluid need for charterairworthinesscheck
    public static double deiceFluidLitresCharterAirworthinessCheckTail(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CharterAirworthinessCheck: ancillary revenue share for charterairworthinesscheck
    public static double ancillaryShareCharterAirworthinessCheckKiosk(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 6.0);
    }

    // CharterAirworthinessCheck: de-icing fluid need for charterairworthinesscheck
    public static double deiceFluidLitresCharterAirworthinessCheckWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }
}
