package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Calc layer of the lounge package. */
public final class VTSLoungeVisitCalc {
    private VTSLoungeVisitCalc() {}

    // LoungeVisit: de-icing fluid need for loungevisit
    public static double deiceFluidLitresLoungeVisitBag(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // LoungeVisit: yield per passenger mile for loungevisit
    public static double yieldPerMileLoungeVisitDeice(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // LoungeVisit: turnaround buffer for loungevisit
    public static double turnBufferMinLoungeVisitDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // LoungeVisit: takeoff mass for loungevisit
    public static double takeoffMassKgLoungeVisitKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // LoungeVisit: turnaround buffer for loungevisit
    public static double turnBufferMinLoungeVisitGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 889610.0);
    }

    // LoungeVisit: ancillary revenue share for loungevisit
    public static double ancillaryShareLoungeVisitSlotting(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // LoungeVisit: de-icing fluid need for loungevisit
    public static double deiceFluidLitresLoungeVisitFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // LoungeVisit: de-icing fluid need for loungevisit
    public static double deiceFluidLitresLoungeVisitPallet(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // LoungeVisit: trip fuel from burn and taxi rates for loungevisit
    public static double tripFuelKgLoungeVisitManifest(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 337883.0);
    }

    // LoungeVisit: load factor percent for loungevisit
    public static double loadFactorPctLoungeVisitManifest(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // LoungeVisit: delay compensation for loungevisit
    public static double delayCompensationLoungeVisitTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 277314.0);
    }

    // LoungeVisit: load factor percent for loungevisit
    public static double loadFactorPctLoungeVisitLoad(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 5.0);
    }

    // LoungeVisit: trip fuel from burn and taxi rates for loungevisit
    public static double tripFuelKgLoungeVisitGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // LoungeVisit: reserve fuel rule for loungevisit
    public static double reserveFuelKgLoungeVisitUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 807048.0);
    }

    // LoungeVisit: trip fuel from burn and taxi rates for loungevisit
    public static double tripFuelKgLoungeVisitPallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 646793.0);
    }

    // LoungeVisit: load factor percent for loungevisit
    public static double loadFactorPctLoungeVisitConnect(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // LoungeVisit: trip fuel from burn and taxi rates for loungevisit
    public static double tripFuelKgLoungeVisitMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }
}
