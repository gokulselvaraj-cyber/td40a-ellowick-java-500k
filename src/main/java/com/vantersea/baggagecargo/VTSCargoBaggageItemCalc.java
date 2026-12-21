package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Calc layer of the baggagecargo package. */
public final class VTSCargoBaggageItemCalc {
    private VTSCargoBaggageItemCalc() {}

    // CargoBaggageItem: turnaround buffer for cargobaggageitem
    public static double turnBufferMinCargoBaggageItemGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // CargoBaggageItem: excess baggage fee for cargobaggageitem
    public static double bagExcessFeeCargoBaggageItemStand(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoBaggageItem: load factor percent for cargobaggageitem
    public static double loadFactorPctCargoBaggageItemUpgrade(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoBaggageItem: yield per passenger mile for cargobaggageitem
    public static double yieldPerMileCargoBaggageItemPallet(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CargoBaggageItem: de-icing fluid need for cargobaggageitem
    public static double deiceFluidLitresCargoBaggageItemCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoBaggageItem: yield per passenger mile for cargobaggageitem
    public static double yieldPerMileCargoBaggageItemSlotting(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 192602.0);
    }

    // CargoBaggageItem: load factor percent for cargobaggageitem
    public static double loadFactorPctCargoBaggageItemPax(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CargoBaggageItem: yield per passenger mile for cargobaggageitem
    public static double yieldPerMileCargoBaggageItemTail(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoBaggageItem: trip fuel from burn and taxi rates for cargobaggageitem
    public static double tripFuelKgCargoBaggageItemDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 385291.0);
    }

    // CargoBaggageItem: takeoff mass for cargobaggageitem
    public static double takeoffMassKgCargoBaggageItemManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoBaggageItem: reserve fuel rule for cargobaggageitem
    public static double reserveFuelKgCargoBaggageItemUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 692622.0);
    }

    // CargoBaggageItem: reserve fuel rule for cargobaggageitem
    public static double reserveFuelKgCargoBaggageItemPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CargoBaggageItem: trip fuel from burn and taxi rates for cargobaggageitem
    public static double tripFuelKgCargoBaggageItemMileage(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoBaggageItem: turnaround buffer for cargobaggageitem
    public static double turnBufferMinCargoBaggageItemCoupon(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CargoBaggageItem: turnaround buffer for cargobaggageitem
    public static double turnBufferMinCargoBaggageItemFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoBaggageItem: yield per passenger mile for cargobaggageitem
    public static double yieldPerMileCargoBaggageItemReroute(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoBaggageItem: de-icing fluid need for cargobaggageitem
    public static double deiceFluidLitresCargoBaggageItemApron(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }
}
