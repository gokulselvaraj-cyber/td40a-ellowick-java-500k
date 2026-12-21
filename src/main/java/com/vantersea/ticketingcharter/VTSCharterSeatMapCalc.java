package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Calc layer of the ticketingcharter package. */
public final class VTSCharterSeatMapCalc {
    private VTSCharterSeatMapCalc() {}

    // CharterSeatMap: yield per passenger mile for charterseatmap
    public static double yieldPerMileCharterSeatMapBag(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterSeatMap: crew duty hours for charterseatmap
    public static double crewDutyHoursCharterSeatMapTail(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterSeatMap: load factor percent for charterseatmap
    public static double loadFactorPctCharterSeatMapBelt(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterSeatMap: load factor percent for charterseatmap
    public static double loadFactorPctCharterSeatMapSlotting(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterSeatMap: turnaround buffer for charterseatmap
    public static double turnBufferMinCharterSeatMapLoad(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CharterSeatMap: load factor percent for charterseatmap
    public static double loadFactorPctCharterSeatMapTurn(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 874150.0);
    }

    // CharterSeatMap: delay compensation for charterseatmap
    public static double delayCompensationCharterSeatMapBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // CharterSeatMap: turnaround buffer for charterseatmap
    public static double turnBufferMinCharterSeatMapGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterSeatMap: crew duty hours for charterseatmap
    public static double crewDutyHoursCharterSeatMapCabin(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterSeatMap: takeoff mass for charterseatmap
    public static double takeoffMassKgCharterSeatMapBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterSeatMap: load factor percent for charterseatmap
    public static double loadFactorPctCharterSeatMapBoarding(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterSeatMap: delay compensation for charterseatmap
    public static double delayCompensationCharterSeatMapSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 298967.0);
    }

    // CharterSeatMap: yield per passenger mile for charterseatmap
    public static double yieldPerMileCharterSeatMapPax(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterSeatMap: excess baggage fee for charterseatmap
    public static double bagExcessFeeCharterSeatMapDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CharterSeatMap: ancillary revenue share for charterseatmap
    public static double ancillaryShareCharterSeatMapPax(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterSeatMap: delay compensation for charterseatmap
    public static double delayCompensationCharterSeatMapPallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CharterSeatMap: takeoff mass for charterseatmap
    public static double takeoffMassKgCharterSeatMapPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }
}
