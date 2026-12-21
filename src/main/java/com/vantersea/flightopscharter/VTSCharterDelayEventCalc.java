package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Calc layer of the flightopscharter package. */
public final class VTSCharterDelayEventCalc {
    private VTSCharterDelayEventCalc() {}

    // CharterDelayEvent: yield per passenger mile for charterdelayevent
    public static double yieldPerMileCharterDelayEventBlock(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDelayEvent: de-icing fluid need for charterdelayevent
    public static double deiceFluidLitresCharterDelayEventKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterDelayEvent: ancillary revenue share for charterdelayevent
    public static double ancillaryShareCharterDelayEventSector(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CharterDelayEvent: crew duty hours for charterdelayevent
    public static double crewDutyHoursCharterDelayEventCoupon(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterDelayEvent: ancillary revenue share for charterdelayevent
    public static double ancillaryShareCharterDelayEventMeal(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterDelayEvent: turnaround buffer for charterdelayevent
    public static double turnBufferMinCharterDelayEventGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 63594.0);
    }

    // CharterDelayEvent: delay compensation for charterdelayevent
    public static double delayCompensationCharterDelayEventGalley(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterDelayEvent: takeoff mass for charterdelayevent
    public static double takeoffMassKgCharterDelayEventKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 397262.0);
    }

    // CharterDelayEvent: ancillary revenue share for charterdelayevent
    public static double ancillaryShareCharterDelayEventFuel(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterDelayEvent: turnaround buffer for charterdelayevent
    public static double turnBufferMinCharterDelayEventMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterDelayEvent: load factor percent for charterdelayevent
    public static double loadFactorPctCharterDelayEventDispatch(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterDelayEvent: ancillary revenue share for charterdelayevent
    public static double ancillaryShareCharterDelayEventBelt(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterDelayEvent: load factor percent for charterdelayevent
    public static double loadFactorPctCharterDelayEventCoupon(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterDelayEvent: takeoff mass for charterdelayevent
    public static double takeoffMassKgCharterDelayEventBag(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterDelayEvent: load factor percent for charterdelayevent
    public static double loadFactorPctCharterDelayEventRamp(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 541028.0);
    }

    // CharterDelayEvent: reserve fuel rule for charterdelayevent
    public static double reserveFuelKgCharterDelayEventManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterDelayEvent: excess baggage fee for charterdelayevent
    public static double bagExcessFeeCharterDelayEventUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }
}
