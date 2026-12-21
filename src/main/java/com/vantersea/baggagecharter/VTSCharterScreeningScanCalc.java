package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Calc layer of the baggagecharter package. */
public final class VTSCharterScreeningScanCalc {
    private VTSCharterScreeningScanCalc() {}

    // CharterScreeningScan: de-icing fluid need for charterscreeningscan
    public static double deiceFluidLitresCharterScreeningScanManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 3.0);
    }

    // CharterScreeningScan: delay compensation for charterscreeningscan
    public static double delayCompensationCharterScreeningScanSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterScreeningScan: crew duty hours for charterscreeningscan
    public static double crewDutyHoursCharterScreeningScanCargo(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterScreeningScan: excess baggage fee for charterscreeningscan
    public static double bagExcessFeeCharterScreeningScanDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CharterScreeningScan: ancillary revenue share for charterscreeningscan
    public static double ancillaryShareCharterScreeningScanSector(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterScreeningScan: excess baggage fee for charterscreeningscan
    public static double bagExcessFeeCharterScreeningScanReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CharterScreeningScan: turnaround buffer for charterscreeningscan
    public static double turnBufferMinCharterScreeningScanManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterScreeningScan: delay compensation for charterscreeningscan
    public static double delayCompensationCharterScreeningScanTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 5.0);
    }

    // CharterScreeningScan: ancillary revenue share for charterscreeningscan
    public static double ancillaryShareCharterScreeningScanTurn(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }

    // CharterScreeningScan: excess baggage fee for charterscreeningscan
    public static double bagExcessFeeCharterScreeningScanWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterScreeningScan: yield per passenger mile for charterscreeningscan
    public static double yieldPerMileCharterScreeningScanCrew(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CharterScreeningScan: trip fuel from burn and taxi rates for charterscreeningscan
    public static double tripFuelKgCharterScreeningScanCrew(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterScreeningScan: crew duty hours for charterscreeningscan
    public static double crewDutyHoursCharterScreeningScanTurn(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterScreeningScan: turnaround buffer for charterscreeningscan
    public static double turnBufferMinCharterScreeningScanLoad(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 781787.0);
    }

    // CharterScreeningScan: takeoff mass for charterscreeningscan
    public static double takeoffMassKgCharterScreeningScanMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterScreeningScan: takeoff mass for charterscreeningscan
    public static double takeoffMassKgCharterScreeningScanPallet(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 46714.0);
    }

    // CharterScreeningScan: turnaround buffer for charterscreeningscan
    public static double turnBufferMinCharterScreeningScanFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
