package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Calc layer of the crewcharter package. */
public final class VTSCharterTrainingRecordCalc {
    private VTSCharterTrainingRecordCalc() {}

    // CharterTrainingRecord: ancillary revenue share for chartertrainingrecord
    public static double ancillaryShareCharterTrainingRecordMeal(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterTrainingRecord: reserve fuel rule for chartertrainingrecord
    public static double reserveFuelKgCharterTrainingRecordDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterTrainingRecord: crew duty hours for chartertrainingrecord
    public static double crewDutyHoursCharterTrainingRecordFuel(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CharterTrainingRecord: reserve fuel rule for chartertrainingrecord
    public static double reserveFuelKgCharterTrainingRecordPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterTrainingRecord: ancillary revenue share for chartertrainingrecord
    public static double ancillaryShareCharterTrainingRecordManifest(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // CharterTrainingRecord: crew duty hours for chartertrainingrecord
    public static double crewDutyHoursCharterTrainingRecordLounge(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 181385.0);
    }

    // CharterTrainingRecord: reserve fuel rule for chartertrainingrecord
    public static double reserveFuelKgCharterTrainingRecordSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 399589.0);
    }

    // CharterTrainingRecord: load factor percent for chartertrainingrecord
    public static double loadFactorPctCharterTrainingRecordApron(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterTrainingRecord: trip fuel from burn and taxi rates for chartertrainingrecord
    public static double tripFuelKgCharterTrainingRecordHangar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 100668.0);
    }

    // CharterTrainingRecord: crew duty hours for chartertrainingrecord
    public static double crewDutyHoursCharterTrainingRecordReroute(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterTrainingRecord: delay compensation for chartertrainingrecord
    public static double delayCompensationCharterTrainingRecordSlotting(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterTrainingRecord: delay compensation for chartertrainingrecord
    public static double delayCompensationCharterTrainingRecordRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterTrainingRecord: trip fuel from burn and taxi rates for chartertrainingrecord
    public static double tripFuelKgCharterTrainingRecordMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // CharterTrainingRecord: reserve fuel rule for chartertrainingrecord
    public static double reserveFuelKgCharterTrainingRecordFare(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterTrainingRecord: delay compensation for chartertrainingrecord
    public static double delayCompensationCharterTrainingRecordBoarding(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterTrainingRecord: crew duty hours for chartertrainingrecord
    public static double crewDutyHoursCharterTrainingRecordApron(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 263711.0);
    }

    // CharterTrainingRecord: load factor percent for chartertrainingrecord
    public static double loadFactorPctCharterTrainingRecordCargo(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }
}
