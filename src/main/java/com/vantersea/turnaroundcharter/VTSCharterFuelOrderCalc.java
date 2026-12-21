package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Calc layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderCalc {
    private VTSCharterFuelOrderCalc() {}

    // CharterFuelOrder: ancillary revenue share for charterfuelorder
    public static double ancillaryShareCharterFuelOrderCrew(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterFuelOrder: reserve fuel rule for charterfuelorder
    public static double reserveFuelKgCharterFuelOrderCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }

    // CharterFuelOrder: crew duty hours for charterfuelorder
    public static double crewDutyHoursCharterFuelOrderDispatch(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 9.0);
    }

    // CharterFuelOrder: load factor percent for charterfuelorder
    public static double loadFactorPctCharterFuelOrderTow(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 502274.0);
    }

    // CharterFuelOrder: crew duty hours for charterfuelorder
    public static double crewDutyHoursCharterFuelOrderSlotting(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterFuelOrder: ancillary revenue share for charterfuelorder
    public static double ancillaryShareCharterFuelOrderCrewReroute(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterFuelOrder: trip fuel from burn and taxi rates for charterfuelorder
    public static double tripFuelKgCharterFuelOrderTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 101837.0);
    }

    // CharterFuelOrder: crew duty hours for charterfuelorder
    public static double crewDutyHoursCharterFuelOrderCoupon(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CharterFuelOrder: de-icing fluid need for charterfuelorder
    public static double deiceFluidLitresCharterFuelOrderRadar(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterFuelOrder: trip fuel from burn and taxi rates for charterfuelorder
    public static double tripFuelKgCharterFuelOrderSlotting(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 233358.0);
    }

    // CharterFuelOrder: crew duty hours for charterfuelorder
    public static double crewDutyHoursCharterFuelOrderMeal(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterFuelOrder: yield per passenger mile for charterfuelorder
    public static double yieldPerMileCharterFuelOrderReroute(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CharterFuelOrder: delay compensation for charterfuelorder
    public static double delayCompensationCharterFuelOrderRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterFuelOrder: excess baggage fee for charterfuelorder
    public static double bagExcessFeeCharterFuelOrderTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterFuelOrder: turnaround buffer for charterfuelorder
    public static double turnBufferMinCharterFuelOrderGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // CharterFuelOrder: takeoff mass for charterfuelorder
    public static double takeoffMassKgCharterFuelOrderBag(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // CharterFuelOrder: trip fuel from burn and taxi rates for charterfuelorder
    public static double tripFuelKgCharterFuelOrderCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 813575.0);
    }
}
