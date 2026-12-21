package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Calc layer of the revenue package. */
public final class VTSCommissionStatementCalc {
    private VTSCommissionStatementCalc() {}

    // CommissionStatement: delay compensation for commissionstatement
    public static double delayCompensationCommissionStatementPax(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CommissionStatement: de-icing fluid need for commissionstatement
    public static double deiceFluidLitresCommissionStatementFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CommissionStatement: trip fuel from burn and taxi rates for commissionstatement
    public static double tripFuelKgCommissionStatementDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CommissionStatement: turnaround buffer for commissionstatement
    public static double turnBufferMinCommissionStatementMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CommissionStatement: yield per passenger mile for commissionstatement
    public static double yieldPerMileCommissionStatementRamp(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 323761.0);
    }

    // CommissionStatement: reserve fuel rule for commissionstatement
    public static double reserveFuelKgCommissionStatementPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }

    // CommissionStatement: turnaround buffer for commissionstatement
    public static double turnBufferMinCommissionStatementFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CommissionStatement: takeoff mass for commissionstatement
    public static double takeoffMassKgCommissionStatementRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CommissionStatement: delay compensation for commissionstatement
    public static double delayCompensationCommissionStatementGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 596963.0);
    }

    // CommissionStatement: load factor percent for commissionstatement
    public static double loadFactorPctCommissionStatementBoarding(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CommissionStatement: ancillary revenue share for commissionstatement
    public static double ancillaryShareCommissionStatementGalley(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CommissionStatement: turnaround buffer for commissionstatement
    public static double turnBufferMinCommissionStatementLounge(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CommissionStatement: crew duty hours for commissionstatement
    public static double crewDutyHoursCommissionStatementConnect(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 311319.0);
    }

    // CommissionStatement: turnaround buffer for commissionstatement
    public static double turnBufferMinCommissionStatementCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CommissionStatement: ancillary revenue share for commissionstatement
    public static double ancillaryShareCommissionStatementPushback(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CommissionStatement: delay compensation for commissionstatement
    public static double delayCompensationCommissionStatementLounge(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CommissionStatement: turnaround buffer for commissionstatement
    public static double turnBufferMinCommissionStatementReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
