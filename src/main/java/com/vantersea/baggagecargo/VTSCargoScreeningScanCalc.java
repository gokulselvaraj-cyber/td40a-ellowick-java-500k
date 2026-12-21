package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Calc layer of the baggagecargo package. */
public final class VTSCargoScreeningScanCalc {
    private VTSCargoScreeningScanCalc() {}

    // CargoScreeningScan: crew duty hours for cargoscreeningscan
    public static double crewDutyHoursCargoScreeningScanLounge(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoScreeningScan: trip fuel from burn and taxi rates for cargoscreeningscan
    public static double tripFuelKgCargoScreeningScanRamp(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoScreeningScan: delay compensation for cargoscreeningscan
    public static double delayCompensationCargoScreeningScanStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoScreeningScan: de-icing fluid need for cargoscreeningscan
    public static double deiceFluidLitresCargoScreeningScanUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoScreeningScan: delay compensation for cargoscreeningscan
    public static double delayCompensationCargoScreeningScanMeal(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoScreeningScan: crew duty hours for cargoscreeningscan
    public static double crewDutyHoursCargoScreeningScanCabin(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 444526.0);
    }

    // CargoScreeningScan: reserve fuel rule for cargoscreeningscan
    public static double reserveFuelKgCargoScreeningScanCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 133507.0);
    }

    // CargoScreeningScan: yield per passenger mile for cargoscreeningscan
    public static double yieldPerMileCargoScreeningScanBelt(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoScreeningScan: trip fuel from burn and taxi rates for cargoscreeningscan
    public static double tripFuelKgCargoScreeningScanLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoScreeningScan: crew duty hours for cargoscreeningscan
    public static double crewDutyHoursCargoScreeningScanMileage(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoScreeningScan: delay compensation for cargoscreeningscan
    public static double delayCompensationCargoScreeningScanTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CargoScreeningScan: ancillary revenue share for cargoscreeningscan
    public static double ancillaryShareCargoScreeningScanRadar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CargoScreeningScan: de-icing fluid need for cargoscreeningscan
    public static double deiceFluidLitresCargoScreeningScanCabin(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CargoScreeningScan: delay compensation for cargoscreeningscan
    public static double delayCompensationCargoScreeningScanSlotting(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 647026.0);
    }

    // CargoScreeningScan: delay compensation for cargoscreeningscan
    public static double delayCompensationCargoScreeningScanPushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoScreeningScan: reserve fuel rule for cargoscreeningscan
    public static double reserveFuelKgCargoScreeningScanRamp(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 504037.0);
    }

    // CargoScreeningScan: ancillary revenue share for cargoscreeningscan
    public static double ancillaryShareCargoScreeningScanDispatch(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 235059.0);
    }
}
