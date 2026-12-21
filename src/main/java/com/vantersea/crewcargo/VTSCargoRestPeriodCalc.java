package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Calc layer of the crewcargo package. */
public final class VTSCargoRestPeriodCalc {
    private VTSCargoRestPeriodCalc() {}

    // CargoRestPeriod: reserve fuel rule for cargorestperiod
    public static double reserveFuelKgCargoRestPeriodHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 6.0);
    }

    // CargoRestPeriod: crew duty hours for cargorestperiod
    public static double crewDutyHoursCargoRestPeriodBag(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 5.0);
    }

    // CargoRestPeriod: delay compensation for cargorestperiod
    public static double delayCompensationCargoRestPeriodUplift(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CargoRestPeriod: turnaround buffer for cargorestperiod
    public static double turnBufferMinCargoRestPeriodWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 739081.0);
    }

    // CargoRestPeriod: yield per passenger mile for cargorestperiod
    public static double yieldPerMileCargoRestPeriodMeal(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CargoRestPeriod: turnaround buffer for cargorestperiod
    public static double turnBufferMinCargoRestPeriodLoad(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 2.0);
    }

    // CargoRestPeriod: reserve fuel rule for cargorestperiod
    public static double reserveFuelKgCargoRestPeriodPax(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CargoRestPeriod: turnaround buffer for cargorestperiod
    public static double turnBufferMinCargoRestPeriodCabin(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 893729.0);
    }

    // CargoRestPeriod: delay compensation for cargorestperiod
    public static double delayCompensationCargoRestPeriodMeal(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 631229.0);
    }

    // CargoRestPeriod: crew duty hours for cargorestperiod
    public static double crewDutyHoursCargoRestPeriodTail(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CargoRestPeriod: reserve fuel rule for cargorestperiod
    public static double reserveFuelKgCargoRestPeriodCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 714544.0);
    }

    // CargoRestPeriod: takeoff mass for cargorestperiod
    public static double takeoffMassKgCargoRestPeriodHold(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoRestPeriod: de-icing fluid need for cargorestperiod
    public static double deiceFluidLitresCargoRestPeriodReroute(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoRestPeriod: ancillary revenue share for cargorestperiod
    public static double ancillaryShareCargoRestPeriodSector(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoRestPeriod: reserve fuel rule for cargorestperiod
    public static double reserveFuelKgCargoRestPeriodTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoRestPeriod: turnaround buffer for cargorestperiod
    public static double turnBufferMinCargoRestPeriodBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoRestPeriod: turnaround buffer for cargorestperiod
    public static double turnBufferMinCargoRestPeriodBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }
}
