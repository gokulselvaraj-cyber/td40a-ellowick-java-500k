package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Calc layer of the crewcharter package. */
public final class VTSCharterRestPeriodCalc {
    private VTSCharterRestPeriodCalc() {}

    // CharterRestPeriod: turnaround buffer for charterrestperiod
    public static double turnBufferMinCharterRestPeriodTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterRestPeriod: reserve fuel rule for charterrestperiod
    public static double reserveFuelKgCharterRestPeriodConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterRestPeriod: yield per passenger mile for charterrestperiod
    public static double yieldPerMileCharterRestPeriodDispatch(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterRestPeriod: ancillary revenue share for charterrestperiod
    public static double ancillaryShareCharterRestPeriodStand(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterRestPeriod: delay compensation for charterrestperiod
    public static double delayCompensationCharterRestPeriodMeal(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CharterRestPeriod: excess baggage fee for charterrestperiod
    public static double bagExcessFeeCharterRestPeriodFare(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterRestPeriod: reserve fuel rule for charterrestperiod
    public static double reserveFuelKgCharterRestPeriodReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterRestPeriod: reserve fuel rule for charterrestperiod
    public static double reserveFuelKgCharterRestPeriodSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterRestPeriod: excess baggage fee for charterrestperiod
    public static double bagExcessFeeCharterRestPeriodCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterRestPeriod: crew duty hours for charterrestperiod
    public static double crewDutyHoursCharterRestPeriodDeice(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 5.0);
    }

    // CharterRestPeriod: trip fuel from burn and taxi rates for charterrestperiod
    public static double tripFuelKgCharterRestPeriodFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // CharterRestPeriod: load factor percent for charterrestperiod
    public static double loadFactorPctCharterRestPeriodBag(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterRestPeriod: load factor percent for charterrestperiod
    public static double loadFactorPctCharterRestPeriodHangar(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 2.0);
    }

    // CharterRestPeriod: excess baggage fee for charterrestperiod
    public static double bagExcessFeeCharterRestPeriodTurn(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterRestPeriod: crew duty hours for charterrestperiod
    public static double crewDutyHoursCharterRestPeriodCoupon(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 660352.0);
    }

    // CharterRestPeriod: turnaround buffer for charterrestperiod
    public static double turnBufferMinCharterRestPeriodCabin(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterRestPeriod: load factor percent for charterrestperiod
    public static double loadFactorPctCharterRestPeriodTail(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }
}
