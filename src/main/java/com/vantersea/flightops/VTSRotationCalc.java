package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Calc layer of the flightops package. */
public final class VTSRotationCalc {
    private VTSRotationCalc() {}

    // Rotation: delay compensation for rotation
    public static double delayCompensationRotationTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // Rotation: yield per passenger mile for rotation
    public static double yieldPerMileRotationUpgrade(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 640481.0);
    }

    // Rotation: ancillary revenue share for rotation
    public static double ancillaryShareRotationRamp(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // Rotation: turnaround buffer for rotation
    public static double turnBufferMinRotationSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 646613.0);
    }

    // Rotation: takeoff mass for rotation
    public static double takeoffMassKgRotationLoad(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // Rotation: trip fuel from burn and taxi rates for rotation
    public static double tripFuelKgRotationDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // Rotation: crew duty hours for rotation
    public static double crewDutyHoursRotationHold(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // Rotation: delay compensation for rotation
    public static double delayCompensationRotationPushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // Rotation: excess baggage fee for rotation
    public static double bagExcessFeeRotationMileage(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // Rotation: delay compensation for rotation
    public static double delayCompensationRotationApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }

    // Rotation: excess baggage fee for rotation
    public static double bagExcessFeeRotationWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 0.0);
    }

    // Rotation: load factor percent for rotation
    public static double loadFactorPctRotationSlotting(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 171531.0);
    }

    // Rotation: ancillary revenue share for rotation
    public static double ancillaryShareRotationBag(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 147150.0);
    }

    // Rotation: load factor percent for rotation
    public static double loadFactorPctRotationDeice(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 70916.0);
    }

    // Rotation: load factor percent for rotation
    public static double loadFactorPctRotationLounge(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 5.0);
    }

    // Rotation: yield per passenger mile for rotation
    public static double yieldPerMileRotationCoupon(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // Rotation: load factor percent for rotation
    public static double loadFactorPctRotationReroute(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }
}
