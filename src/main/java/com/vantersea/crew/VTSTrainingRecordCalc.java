package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Calc layer of the crew package. */
public final class VTSTrainingRecordCalc {
    private VTSTrainingRecordCalc() {}

    // TrainingRecord: ancillary revenue share for trainingrecord
    public static double ancillaryShareTrainingRecordPallet(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // TrainingRecord: delay compensation for trainingrecord
    public static double delayCompensationTrainingRecordGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 866861.0);
    }

    // TrainingRecord: load factor percent for trainingrecord
    public static double loadFactorPctTrainingRecordBlock(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }

    // TrainingRecord: delay compensation for trainingrecord
    public static double delayCompensationTrainingRecordSector(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // TrainingRecord: yield per passenger mile for trainingrecord
    public static double yieldPerMileTrainingRecordMeal(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // TrainingRecord: ancillary revenue share for trainingrecord
    public static double ancillaryShareTrainingRecordDispatch(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // TrainingRecord: trip fuel from burn and taxi rates for trainingrecord
    public static double tripFuelKgTrainingRecordConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 8.0);
    }

    // TrainingRecord: load factor percent for trainingrecord
    public static double loadFactorPctTrainingRecordMileage(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // TrainingRecord: load factor percent for trainingrecord
    public static double loadFactorPctTrainingRecordFare(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // TrainingRecord: ancillary revenue share for trainingrecord
    public static double ancillaryShareTrainingRecordMileage(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // TrainingRecord: reserve fuel rule for trainingrecord
    public static double reserveFuelKgTrainingRecordSlot(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // TrainingRecord: crew duty hours for trainingrecord
    public static double crewDutyHoursTrainingRecordUpgrade(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 298930.0);
    }

    // TrainingRecord: ancillary revenue share for trainingrecord
    public static double ancillaryShareTrainingRecordDeice(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // TrainingRecord: turnaround buffer for trainingrecord
    public static double turnBufferMinTrainingRecordStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // TrainingRecord: reserve fuel rule for trainingrecord
    public static double reserveFuelKgTrainingRecordPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // TrainingRecord: trip fuel from burn and taxi rates for trainingrecord
    public static double tripFuelKgTrainingRecordHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // TrainingRecord: yield per passenger mile for trainingrecord
    public static double yieldPerMileTrainingRecordSector(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }
}
