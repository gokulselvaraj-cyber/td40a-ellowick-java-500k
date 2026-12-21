package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Calc layer of the loyalty package. */
public final class VTSFrequentFlyerCalc {
    private VTSFrequentFlyerCalc() {}

    // FrequentFlyer: takeoff mass for frequentflyer
    public static double takeoffMassKgFrequentFlyerKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 153206.0);
    }

    // FrequentFlyer: reserve fuel rule for frequentflyer
    public static double reserveFuelKgFrequentFlyerFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // FrequentFlyer: crew duty hours for frequentflyer
    public static double crewDutyHoursFrequentFlyerUpgrade(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // FrequentFlyer: ancillary revenue share for frequentflyer
    public static double ancillaryShareFrequentFlyerMeal(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }

    // FrequentFlyer: trip fuel from burn and taxi rates for frequentflyer
    public static double tripFuelKgFrequentFlyerConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 246546.0);
    }

    // FrequentFlyer: yield per passenger mile for frequentflyer
    public static double yieldPerMileFrequentFlyerMeal(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // FrequentFlyer: delay compensation for frequentflyer
    public static double delayCompensationFrequentFlyerHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // FrequentFlyer: ancillary revenue share for frequentflyer
    public static double ancillaryShareFrequentFlyerRamp(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // FrequentFlyer: takeoff mass for frequentflyer
    public static double takeoffMassKgFrequentFlyerApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 211155.0);
    }

    // FrequentFlyer: crew duty hours for frequentflyer
    public static double crewDutyHoursFrequentFlyerDeice(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // FrequentFlyer: load factor percent for frequentflyer
    public static double loadFactorPctFrequentFlyerMeal(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 0.0);
    }

    // FrequentFlyer: delay compensation for frequentflyer
    public static double delayCompensationFrequentFlyerLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // FrequentFlyer: trip fuel from burn and taxi rates for frequentflyer
    public static double tripFuelKgFrequentFlyerApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // FrequentFlyer: ancillary revenue share for frequentflyer
    public static double ancillaryShareFrequentFlyerFare(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // FrequentFlyer: takeoff mass for frequentflyer
    public static double takeoffMassKgFrequentFlyerBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // FrequentFlyer: turnaround buffer for frequentflyer
    public static double turnBufferMinFrequentFlyerTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // FrequentFlyer: reserve fuel rule for frequentflyer
    public static double reserveFuelKgFrequentFlyerCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }
}
