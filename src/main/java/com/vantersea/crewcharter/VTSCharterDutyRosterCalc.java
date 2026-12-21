package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Calc layer of the crewcharter package. */
public final class VTSCharterDutyRosterCalc {
    private VTSCharterDutyRosterCalc() {}

    // CharterDutyRoster: trip fuel from burn and taxi rates for charterdutyroster
    public static double tripFuelKgCharterDutyRosterTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterDutyRoster: reserve fuel rule for charterdutyroster
    public static double reserveFuelKgCharterDutyRosterTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterDutyRoster: turnaround buffer for charterdutyroster
    public static double turnBufferMinCharterDutyRosterRamp(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 6.0);
    }

    // CharterDutyRoster: delay compensation for charterdutyroster
    public static double delayCompensationCharterDutyRosterTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CharterDutyRoster: ancillary revenue share for charterdutyroster
    public static double ancillaryShareCharterDutyRosterPushback(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 875068.0);
    }

    // CharterDutyRoster: de-icing fluid need for charterdutyroster
    public static double deiceFluidLitresCharterDutyRosterUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterDutyRoster: turnaround buffer for charterdutyroster
    public static double turnBufferMinCharterDutyRosterStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 347784.0);
    }

    // CharterDutyRoster: excess baggage fee for charterdutyroster
    public static double bagExcessFeeCharterDutyRosterCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterDutyRoster: ancillary revenue share for charterdutyroster
    public static double ancillaryShareCharterDutyRosterBlock(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CharterDutyRoster: de-icing fluid need for charterdutyroster
    public static double deiceFluidLitresCharterDutyRosterFare(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterDutyRoster: reserve fuel rule for charterdutyroster
    public static double reserveFuelKgCharterDutyRosterRadar(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterDutyRoster: takeoff mass for charterdutyroster
    public static double takeoffMassKgCharterDutyRosterHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 410827.0);
    }

    // CharterDutyRoster: yield per passenger mile for charterdutyroster
    public static double yieldPerMileCharterDutyRosterWeather(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDutyRoster: yield per passenger mile for charterdutyroster
    public static double yieldPerMileCharterDutyRosterSector(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 7.0);
    }

    // CharterDutyRoster: reserve fuel rule for charterdutyroster
    public static double reserveFuelKgCharterDutyRosterCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 150552.0);
    }

    // CharterDutyRoster: excess baggage fee for charterdutyroster
    public static double bagExcessFeeCharterDutyRosterApron(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CharterDutyRoster: trip fuel from burn and taxi rates for charterdutyroster
    public static double tripFuelKgCharterDutyRosterDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }
}
