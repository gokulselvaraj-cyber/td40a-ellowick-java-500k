package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Calc layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeCalc {
    private VTSCharterAirspaceNoticeCalc() {}

    // CharterAirspaceNotice: reserve fuel rule for charterairspacenotice
    public static double reserveFuelKgCharterAirspaceNoticeWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // CharterAirspaceNotice: crew duty hours for charterairspacenotice
    public static double crewDutyHoursCharterAirspaceNoticeTurn(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterAirspaceNotice: turnaround buffer for charterairspacenotice
    public static double turnBufferMinCharterAirspaceNoticeCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterAirspaceNotice: delay compensation for charterairspacenotice
    public static double delayCompensationCharterAirspaceNoticeHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterAirspaceNotice: de-icing fluid need for charterairspacenotice
    public static double deiceFluidLitresCharterAirspaceNoticeMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 274191.0);
    }

    // CharterAirspaceNotice: yield per passenger mile for charterairspacenotice
    public static double yieldPerMileCharterAirspaceNoticeApron(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterAirspaceNotice: reserve fuel rule for charterairspacenotice
    public static double reserveFuelKgCharterAirspaceNoticeBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 191757.0);
    }

    // CharterAirspaceNotice: takeoff mass for charterairspacenotice
    public static double takeoffMassKgCharterAirspaceNoticePax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CharterAirspaceNotice: trip fuel from burn and taxi rates for charterairspacenotice
    public static double tripFuelKgCharterAirspaceNoticeFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterAirspaceNotice: ancillary revenue share for charterairspacenotice
    public static double ancillaryShareCharterAirspaceNoticeDispatch(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterAirspaceNotice: ancillary revenue share for charterairspacenotice
    public static double ancillaryShareCharterAirspaceNoticeWeather(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterAirspaceNotice: de-icing fluid need for charterairspacenotice
    public static double deiceFluidLitresCharterAirspaceNoticeHold(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CharterAirspaceNotice: yield per passenger mile for charterairspacenotice
    public static double yieldPerMileCharterAirspaceNoticeTaxi(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterAirspaceNotice: ancillary revenue share for charterairspacenotice
    public static double ancillaryShareCharterAirspaceNoticeSlotting(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterAirspaceNotice: delay compensation for charterairspacenotice
    public static double delayCompensationCharterAirspaceNoticeTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterAirspaceNotice: load factor percent for charterairspacenotice
    public static double loadFactorPctCharterAirspaceNoticeUplift(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterAirspaceNotice: reserve fuel rule for charterairspacenotice
    public static double reserveFuelKgCharterAirspaceNoticeBoarding(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }
}
