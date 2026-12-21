package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Calc layer of the baggage package. */
public final class VTSBaggageItemCalc {
    private VTSBaggageItemCalc() {}

    // BaggageItem: yield per passenger mile for baggageitem
    public static double yieldPerMileBaggageItemLoad(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 52502.0);
    }

    // BaggageItem: reserve fuel rule for baggageitem
    public static double reserveFuelKgBaggageItemReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // BaggageItem: trip fuel from burn and taxi rates for baggageitem
    public static double tripFuelKgBaggageItemTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // BaggageItem: delay compensation for baggageitem
    public static double delayCompensationBaggageItemConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // BaggageItem: de-icing fluid need for baggageitem
    public static double deiceFluidLitresBaggageItemBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 538604.0);
    }

    // BaggageItem: load factor percent for baggageitem
    public static double loadFactorPctBaggageItemBoarding(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // BaggageItem: yield per passenger mile for baggageitem
    public static double yieldPerMileBaggageItemDispatch(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 8.0);
    }

    // BaggageItem: load factor percent for baggageitem
    public static double loadFactorPctBaggageItemCabin(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // BaggageItem: de-icing fluid need for baggageitem
    public static double deiceFluidLitresBaggageItemFare(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // BaggageItem: trip fuel from burn and taxi rates for baggageitem
    public static double tripFuelKgBaggageItemBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // BaggageItem: delay compensation for baggageitem
    public static double delayCompensationBaggageItemStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 182366.0);
    }

    // BaggageItem: excess baggage fee for baggageitem
    public static double bagExcessFeeBaggageItemTow(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 6.0);
    }

    // BaggageItem: takeoff mass for baggageitem
    public static double takeoffMassKgBaggageItemLoad(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // BaggageItem: load factor percent for baggageitem
    public static double loadFactorPctBaggageItemPushback(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 737382.0);
    }

    // BaggageItem: excess baggage fee for baggageitem
    public static double bagExcessFeeBaggageItemTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // BaggageItem: crew duty hours for baggageitem
    public static double crewDutyHoursBaggageItemPushback(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 650170.0);
    }

    // BaggageItem: takeoff mass for baggageitem
    public static double takeoffMassKgBaggageItemDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }
}
