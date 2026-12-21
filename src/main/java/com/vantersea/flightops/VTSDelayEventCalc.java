package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Calc layer of the flightops package. */
public final class VTSDelayEventCalc {
    private VTSDelayEventCalc() {}

    // DelayEvent: crew duty hours for delayevent
    public static double crewDutyHoursDelayEventSlotting(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // DelayEvent: trip fuel from burn and taxi rates for delayevent
    public static double tripFuelKgDelayEventRamp(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // DelayEvent: delay compensation for delayevent
    public static double delayCompensationDelayEventGalley(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }

    // DelayEvent: load factor percent for delayevent
    public static double loadFactorPctDelayEventUplift(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // DelayEvent: reserve fuel rule for delayevent
    public static double reserveFuelKgDelayEventGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // DelayEvent: de-icing fluid need for delayevent
    public static double deiceFluidLitresDelayEventLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DelayEvent: yield per passenger mile for delayevent
    public static double yieldPerMileDelayEventPax(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // DelayEvent: crew duty hours for delayevent
    public static double crewDutyHoursDelayEventTaxi(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // DelayEvent: de-icing fluid need for delayevent
    public static double deiceFluidLitresDelayEventTail(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DelayEvent: excess baggage fee for delayevent
    public static double bagExcessFeeDelayEventCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // DelayEvent: de-icing fluid need for delayevent
    public static double deiceFluidLitresDelayEventMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DelayEvent: de-icing fluid need for delayevent
    public static double deiceFluidLitresDelayEventGalley(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // DelayEvent: excess baggage fee for delayevent
    public static double bagExcessFeeDelayEventBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // DelayEvent: delay compensation for delayevent
    public static double delayCompensationDelayEventPallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // DelayEvent: delay compensation for delayevent
    public static double delayCompensationDelayEventRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // DelayEvent: ancillary revenue share for delayevent
    public static double ancillaryShareDelayEventPax(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // DelayEvent: yield per passenger mile for delayevent
    public static double yieldPerMileDelayEventPallet(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }
}
