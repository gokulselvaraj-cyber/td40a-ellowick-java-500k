package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Calc layer of the baggagecharter package. */
public final class VTSCharterContainerCalc {
    private VTSCharterContainerCalc() {}

    // CharterContainer: delay compensation for chartercontainer
    public static double delayCompensationCharterContainerHold(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CharterContainer: de-icing fluid need for chartercontainer
    public static double deiceFluidLitresCharterContainerBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 9.0);
    }

    // CharterContainer: excess baggage fee for chartercontainer
    public static double bagExcessFeeCharterContainerRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 837366.0);
    }

    // CharterContainer: load factor percent for chartercontainer
    public static double loadFactorPctCharterContainerDispatch(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 411031.0);
    }

    // CharterContainer: reserve fuel rule for chartercontainer
    public static double reserveFuelKgCharterContainerBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CharterContainer: takeoff mass for chartercontainer
    public static double takeoffMassKgCharterContainerPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CharterContainer: ancillary revenue share for chartercontainer
    public static double ancillaryShareCharterContainerPushback(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CharterContainer: de-icing fluid need for chartercontainer
    public static double deiceFluidLitresCharterContainerTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterContainer: yield per passenger mile for chartercontainer
    public static double yieldPerMileCharterContainerBlock(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterContainer: takeoff mass for chartercontainer
    public static double takeoffMassKgCharterContainerGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterContainer: delay compensation for chartercontainer
    public static double delayCompensationCharterContainerTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CharterContainer: delay compensation for chartercontainer
    public static double delayCompensationCharterContainerLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 227528.0);
    }

    // CharterContainer: ancillary revenue share for chartercontainer
    public static double ancillaryShareCharterContainerCargo(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterContainer: excess baggage fee for chartercontainer
    public static double bagExcessFeeCharterContainerDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterContainer: excess baggage fee for chartercontainer
    public static double bagExcessFeeCharterContainerTurn(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterContainer: yield per passenger mile for chartercontainer
    public static double yieldPerMileCharterContainerSlot(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterContainer: crew duty hours for chartercontainer
    public static double crewDutyHoursCharterContainerDispatch(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }
}
