package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Calc layer of the crew package. */
public final class VTSRestPeriodCalc {
    private VTSRestPeriodCalc() {}

    // RestPeriod: turnaround buffer for restperiod
    public static double turnBufferMinRestPeriodSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 9.0);
    }

    // RestPeriod: reserve fuel rule for restperiod
    public static double reserveFuelKgRestPeriodTail(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // RestPeriod: takeoff mass for restperiod
    public static double takeoffMassKgRestPeriodSlotting(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // RestPeriod: de-icing fluid need for restperiod
    public static double deiceFluidLitresRestPeriodMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 5.0);
    }

    // RestPeriod: reserve fuel rule for restperiod
    public static double reserveFuelKgRestPeriodReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // RestPeriod: de-icing fluid need for restperiod
    public static double deiceFluidLitresRestPeriodGate(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // RestPeriod: load factor percent for restperiod
    public static double loadFactorPctRestPeriodMileage(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // RestPeriod: yield per passenger mile for restperiod
    public static double yieldPerMileRestPeriodCrew(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // RestPeriod: delay compensation for restperiod
    public static double delayCompensationRestPeriodSlotting(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // RestPeriod: load factor percent for restperiod
    public static double loadFactorPctRestPeriodHold(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // RestPeriod: load factor percent for restperiod
    public static double loadFactorPctRestPeriodCabin(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // RestPeriod: ancillary revenue share for restperiod
    public static double ancillaryShareRestPeriodManifest(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }

    // RestPeriod: takeoff mass for restperiod
    public static double takeoffMassKgRestPeriodTaxi(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // RestPeriod: load factor percent for restperiod
    public static double loadFactorPctRestPeriodHangar(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 9.0);
    }

    // RestPeriod: crew duty hours for restperiod
    public static double crewDutyHoursRestPeriodFuel(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // RestPeriod: yield per passenger mile for restperiod
    public static double yieldPerMileRestPeriodDispatch(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // RestPeriod: takeoff mass for restperiod
    public static double takeoffMassKgRestPeriodRadar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 715229.0);
    }
}
