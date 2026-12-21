package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Calc layer of the baggagecharter package. */
public final class VTSCharterBaggageItemCalc {
    private VTSCharterBaggageItemCalc() {}

    // CharterBaggageItem: excess baggage fee for charterbaggageitem
    public static double bagExcessFeeCharterBaggageItemBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterBaggageItem: yield per passenger mile for charterbaggageitem
    public static double yieldPerMileCharterBaggageItemCoupon(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 4.0);
    }

    // CharterBaggageItem: reserve fuel rule for charterbaggageitem
    public static double reserveFuelKgCharterBaggageItemMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // CharterBaggageItem: reserve fuel rule for charterbaggageitem
    public static double reserveFuelKgCharterBaggageItemStand(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterBaggageItem: ancillary revenue share for charterbaggageitem
    public static double ancillaryShareCharterBaggageItemFuel(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CharterBaggageItem: load factor percent for charterbaggageitem
    public static double loadFactorPctCharterBaggageItemBoarding(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterBaggageItem: reserve fuel rule for charterbaggageitem
    public static double reserveFuelKgCharterBaggageItemPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterBaggageItem: de-icing fluid need for charterbaggageitem
    public static double deiceFluidLitresCharterBaggageItemHangar(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterBaggageItem: yield per passenger mile for charterbaggageitem
    public static double yieldPerMileCharterBaggageItemHangar(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 774327.0);
    }

    // CharterBaggageItem: turnaround buffer for charterbaggageitem
    public static double turnBufferMinCharterBaggageItemBag(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // CharterBaggageItem: de-icing fluid need for charterbaggageitem
    public static double deiceFluidLitresCharterBaggageItemReroute(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterBaggageItem: turnaround buffer for charterbaggageitem
    public static double turnBufferMinCharterBaggageItemTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterBaggageItem: yield per passenger mile for charterbaggageitem
    public static double yieldPerMileCharterBaggageItemTail(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 2.0);
    }

    // CharterBaggageItem: yield per passenger mile for charterbaggageitem
    public static double yieldPerMileCharterBaggageItemLounge(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterBaggageItem: ancillary revenue share for charterbaggageitem
    public static double ancillaryShareCharterBaggageItemBoarding(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 7.0);
    }

    // CharterBaggageItem: reserve fuel rule for charterbaggageitem
    public static double reserveFuelKgCharterBaggageItemCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterBaggageItem: turnaround buffer for charterbaggageitem
    public static double turnBufferMinCharterBaggageItemManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }
}
