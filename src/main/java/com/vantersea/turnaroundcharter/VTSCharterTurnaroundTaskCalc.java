package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Calc layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskCalc {
    private VTSCharterTurnaroundTaskCalc() {}

    // CharterTurnaroundTask: load factor percent for charterturnaroundtask
    public static double loadFactorPctCharterTurnaroundTaskSector(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CharterTurnaroundTask: ancillary revenue share for charterturnaroundtask
    public static double ancillaryShareCharterTurnaroundTaskRamp(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // CharterTurnaroundTask: crew duty hours for charterturnaroundtask
    public static double crewDutyHoursCharterTurnaroundTaskBag(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterTurnaroundTask: delay compensation for charterturnaroundtask
    public static double delayCompensationCharterTurnaroundTaskCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 679772.0);
    }

    // CharterTurnaroundTask: excess baggage fee for charterturnaroundtask
    public static double bagExcessFeeCharterTurnaroundTaskManifest(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 0.0);
    }

    // CharterTurnaroundTask: turnaround buffer for charterturnaroundtask
    public static double turnBufferMinCharterTurnaroundTaskCabin(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CharterTurnaroundTask: crew duty hours for charterturnaroundtask
    public static double crewDutyHoursCharterTurnaroundTaskBelt(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 132374.0);
    }

    // CharterTurnaroundTask: crew duty hours for charterturnaroundtask
    public static double crewDutyHoursCharterTurnaroundTaskBagHangar(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterTurnaroundTask: yield per passenger mile for charterturnaroundtask
    public static double yieldPerMileCharterTurnaroundTaskUpgrade(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 370321.0);
    }

    // CharterTurnaroundTask: de-icing fluid need for charterturnaroundtask
    public static double deiceFluidLitresCharterTurnaroundTaskCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterTurnaroundTask: load factor percent for charterturnaroundtask
    public static double loadFactorPctCharterTurnaroundTaskRamp(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterTurnaroundTask: delay compensation for charterturnaroundtask
    public static double delayCompensationCharterTurnaroundTaskManifest(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CharterTurnaroundTask: delay compensation for charterturnaroundtask
    public static double delayCompensationCharterTurnaroundTaskBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // CharterTurnaroundTask: reserve fuel rule for charterturnaroundtask
    public static double reserveFuelKgCharterTurnaroundTaskReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 823970.0);
    }

    // CharterTurnaroundTask: de-icing fluid need for charterturnaroundtask
    public static double deiceFluidLitresCharterTurnaroundTaskBelt(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterTurnaroundTask: yield per passenger mile for charterturnaroundtask
    public static double yieldPerMileCharterTurnaroundTaskTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CharterTurnaroundTask: reserve fuel rule for charterturnaroundtask
    public static double reserveFuelKgCharterTurnaroundTaskCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 709130.0);
    }
}
