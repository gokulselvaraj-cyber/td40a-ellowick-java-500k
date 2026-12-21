package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Calc layer of the lounge package. */
public final class VTSComplaintCaseCalc {
    private VTSComplaintCaseCalc() {}

    // ComplaintCase: excess baggage fee for complaintcase
    public static double bagExcessFeeComplaintCaseKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // ComplaintCase: load factor percent for complaintcase
    public static double loadFactorPctComplaintCaseDispatch(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // ComplaintCase: trip fuel from burn and taxi rates for complaintcase
    public static double tripFuelKgComplaintCaseTaxi(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // ComplaintCase: de-icing fluid need for complaintcase
    public static double deiceFluidLitresComplaintCaseDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // ComplaintCase: load factor percent for complaintcase
    public static double loadFactorPctComplaintCaseHangar(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 853803.0);
    }

    // ComplaintCase: delay compensation for complaintcase
    public static double delayCompensationComplaintCaseSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // ComplaintCase: excess baggage fee for complaintcase
    public static double bagExcessFeeComplaintCaseStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 2.0);
    }

    // ComplaintCase: load factor percent for complaintcase
    public static double loadFactorPctComplaintCaseConnect(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // ComplaintCase: yield per passenger mile for complaintcase
    public static double yieldPerMileComplaintCaseLoad(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 4.0);
    }

    // ComplaintCase: delay compensation for complaintcase
    public static double delayCompensationComplaintCaseFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // ComplaintCase: delay compensation for complaintcase
    public static double delayCompensationComplaintCaseGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // ComplaintCase: delay compensation for complaintcase
    public static double delayCompensationComplaintCaseFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // ComplaintCase: delay compensation for complaintcase
    public static double delayCompensationComplaintCaseGateBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 8.0);
    }

    // ComplaintCase: de-icing fluid need for complaintcase
    public static double deiceFluidLitresComplaintCaseStand(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 372288.0);
    }

    // ComplaintCase: ancillary revenue share for complaintcase
    public static double ancillaryShareComplaintCaseKiosk(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 817710.0);
    }

    // ComplaintCase: takeoff mass for complaintcase
    public static double takeoffMassKgComplaintCaseCrew(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 641433.0);
    }

    // ComplaintCase: takeoff mass for complaintcase
    public static double takeoffMassKgComplaintCaseTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }
}
