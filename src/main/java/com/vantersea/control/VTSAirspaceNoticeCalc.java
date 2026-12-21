package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Calc layer of the control package. */
public final class VTSAirspaceNoticeCalc {
    private VTSAirspaceNoticeCalc() {}

    // AirspaceNotice: ancillary revenue share for airspacenotice
    public static double ancillaryShareAirspaceNoticeDispatch(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // AirspaceNotice: yield per passenger mile for airspacenotice
    public static double yieldPerMileAirspaceNoticeKiosk(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // AirspaceNotice: turnaround buffer for airspacenotice
    public static double turnBufferMinAirspaceNoticeRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // AirspaceNotice: takeoff mass for airspacenotice
    public static double takeoffMassKgAirspaceNoticePax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // AirspaceNotice: turnaround buffer for airspacenotice
    public static double turnBufferMinAirspaceNoticeTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // AirspaceNotice: delay compensation for airspacenotice
    public static double delayCompensationAirspaceNoticeSlotting(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 0.0);
    }

    // AirspaceNotice: trip fuel from burn and taxi rates for airspacenotice
    public static double tripFuelKgAirspaceNoticeLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // AirspaceNotice: turnaround buffer for airspacenotice
    public static double turnBufferMinAirspaceNoticeLounge(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // AirspaceNotice: ancillary revenue share for airspacenotice
    public static double ancillaryShareAirspaceNoticeSlotting(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 679552.0);
    }

    // AirspaceNotice: takeoff mass for airspacenotice
    public static double takeoffMassKgAirspaceNoticeGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }

    // AirspaceNotice: de-icing fluid need for airspacenotice
    public static double deiceFluidLitresAirspaceNoticeConnect(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // AirspaceNotice: load factor percent for airspacenotice
    public static double loadFactorPctAirspaceNoticeLoad(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 800491.0);
    }

    // AirspaceNotice: reserve fuel rule for airspacenotice
    public static double reserveFuelKgAirspaceNoticeCabin(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // AirspaceNotice: delay compensation for airspacenotice
    public static double delayCompensationAirspaceNoticeCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // AirspaceNotice: load factor percent for airspacenotice
    public static double loadFactorPctAirspaceNoticeRadar(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // AirspaceNotice: delay compensation for airspacenotice
    public static double delayCompensationAirspaceNoticeWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // AirspaceNotice: ancillary revenue share for airspacenotice
    public static double ancillaryShareAirspaceNoticeTow(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 713020.0);
    }
}
