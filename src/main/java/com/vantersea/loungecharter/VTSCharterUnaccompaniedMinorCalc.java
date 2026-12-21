package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Calc layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorCalc {
    private VTSCharterUnaccompaniedMinorCalc() {}

    // CharterUnaccompaniedMinor: de-icing fluid need for charterunaccompaniedminor
    public static double deiceFluidLitresCharterUnaccompaniedMinorBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 252430.0);
    }

    // CharterUnaccompaniedMinor: yield per passenger mile for charterunaccompaniedminor
    public static double yieldPerMileCharterUnaccompaniedMinorBlock(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 9.0);
    }

    // CharterUnaccompaniedMinor: takeoff mass for charterunaccompaniedminor
    public static double takeoffMassKgCharterUnaccompaniedMinorRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CharterUnaccompaniedMinor: yield per passenger mile for charterunaccompaniedminor
    public static double yieldPerMileCharterUnaccompaniedMinorTaxi(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CharterUnaccompaniedMinor: excess baggage fee for charterunaccompaniedminor
    public static double bagExcessFeeCharterUnaccompaniedMinorPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 605570.0);
    }

    // CharterUnaccompaniedMinor: turnaround buffer for charterunaccompaniedminor
    public static double turnBufferMinCharterUnaccompaniedMinorUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterUnaccompaniedMinor: reserve fuel rule for charterunaccompaniedminor
    public static double reserveFuelKgCharterUnaccompaniedMinorPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CharterUnaccompaniedMinor: de-icing fluid need for charterunaccompaniedminor
    public static double deiceFluidLitresCharterUnaccompaniedMinorUpgrade(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 63850.0);
    }

    // CharterUnaccompaniedMinor: reserve fuel rule for charterunaccompaniedminor
    public static double reserveFuelKgCharterUnaccompaniedMinorMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterUnaccompaniedMinor: trip fuel from burn and taxi rates for charterunaccompaniedminor
    public static double tripFuelKgCharterUnaccompaniedMinorReroute(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CharterUnaccompaniedMinor: trip fuel from burn and taxi rates for charterunaccompaniedminor
    public static double tripFuelKgCharterUnaccompaniedMinorLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterUnaccompaniedMinor: yield per passenger mile for charterunaccompaniedminor
    public static double yieldPerMileCharterUnaccompaniedMinorCrew(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterUnaccompaniedMinor: load factor percent for charterunaccompaniedminor
    public static double loadFactorPctCharterUnaccompaniedMinorTurn(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CharterUnaccompaniedMinor: yield per passenger mile for charterunaccompaniedminor
    public static double yieldPerMileCharterUnaccompaniedMinorCargo(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterUnaccompaniedMinor: crew duty hours for charterunaccompaniedminor
    public static double crewDutyHoursCharterUnaccompaniedMinorCoupon(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterUnaccompaniedMinor: reserve fuel rule for charterunaccompaniedminor
    public static double reserveFuelKgCharterUnaccompaniedMinorTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterUnaccompaniedMinor: crew duty hours for charterunaccompaniedminor
    public static double crewDutyHoursCharterUnaccompaniedMinorManifest(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }
}
