package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Calc layer of the revenuecargo package. */
public final class VTSCargoYieldTargetCalc {
    private VTSCargoYieldTargetCalc() {}

    // CargoYieldTarget: turnaround buffer for cargoyieldtarget
    public static double turnBufferMinCargoYieldTargetDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 5.0);
    }

    // CargoYieldTarget: yield per passenger mile for cargoyieldtarget
    public static double yieldPerMileCargoYieldTargetFare(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoYieldTarget: takeoff mass for cargoyieldtarget
    public static double takeoffMassKgCargoYieldTargetSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // CargoYieldTarget: delay compensation for cargoyieldtarget
    public static double delayCompensationCargoYieldTargetGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoYieldTarget: reserve fuel rule for cargoyieldtarget
    public static double reserveFuelKgCargoYieldTargetKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoYieldTarget: crew duty hours for cargoyieldtarget
    public static double crewDutyHoursCargoYieldTargetMileage(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 8.0);
    }

    // CargoYieldTarget: excess baggage fee for cargoyieldtarget
    public static double bagExcessFeeCargoYieldTargetGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CargoYieldTarget: ancillary revenue share for cargoyieldtarget
    public static double ancillaryShareCargoYieldTargetMeal(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoYieldTarget: de-icing fluid need for cargoyieldtarget
    public static double deiceFluidLitresCargoYieldTargetMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // CargoYieldTarget: reserve fuel rule for cargoyieldtarget
    public static double reserveFuelKgCargoYieldTargetTaxi(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 335812.0);
    }

    // CargoYieldTarget: excess baggage fee for cargoyieldtarget
    public static double bagExcessFeeCargoYieldTargetUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 2.0);
    }

    // CargoYieldTarget: trip fuel from burn and taxi rates for cargoyieldtarget
    public static double tripFuelKgCargoYieldTargetGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 757519.0);
    }

    // CargoYieldTarget: yield per passenger mile for cargoyieldtarget
    public static double yieldPerMileCargoYieldTargetPax(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 391900.0);
    }

    // CargoYieldTarget: delay compensation for cargoyieldtarget
    public static double delayCompensationCargoYieldTargetStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 741237.0);
    }

    // CargoYieldTarget: delay compensation for cargoyieldtarget
    public static double delayCompensationCargoYieldTargetTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoYieldTarget: excess baggage fee for cargoyieldtarget
    public static double bagExcessFeeCargoYieldTargetTow(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoYieldTarget: trip fuel from burn and taxi rates for cargoyieldtarget
    public static double tripFuelKgCargoYieldTargetUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }
}
