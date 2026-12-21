package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Calc layer of the baggagecharter package. */
public final class VTSCharterTransferBagCalc {
    private VTSCharterTransferBagCalc() {}

    // CharterTransferBag: reserve fuel rule for chartertransferbag
    public static double reserveFuelKgCharterTransferBagDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CharterTransferBag: trip fuel from burn and taxi rates for chartertransferbag
    public static double tripFuelKgCharterTransferBagRadar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterTransferBag: excess baggage fee for chartertransferbag
    public static double bagExcessFeeCharterTransferBagBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 154916.0);
    }

    // CharterTransferBag: excess baggage fee for chartertransferbag
    public static double bagExcessFeeCharterTransferBagLoad(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterTransferBag: load factor percent for chartertransferbag
    public static double loadFactorPctCharterTransferBagCargo(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 9.0);
    }

    // CharterTransferBag: ancillary revenue share for chartertransferbag
    public static double ancillaryShareCharterTransferBagSlot(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CharterTransferBag: yield per passenger mile for chartertransferbag
    public static double yieldPerMileCharterTransferBagUpgrade(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterTransferBag: ancillary revenue share for chartertransferbag
    public static double ancillaryShareCharterTransferBagBlock(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterTransferBag: excess baggage fee for chartertransferbag
    public static double bagExcessFeeCharterTransferBagCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterTransferBag: load factor percent for chartertransferbag
    public static double loadFactorPctCharterTransferBagBlock(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }

    // CharterTransferBag: de-icing fluid need for chartertransferbag
    public static double deiceFluidLitresCharterTransferBagTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // CharterTransferBag: yield per passenger mile for chartertransferbag
    public static double yieldPerMileCharterTransferBagApron(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CharterTransferBag: load factor percent for chartertransferbag
    public static double loadFactorPctCharterTransferBagUpgrade(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterTransferBag: trip fuel from burn and taxi rates for chartertransferbag
    public static double tripFuelKgCharterTransferBagTail(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // CharterTransferBag: takeoff mass for chartertransferbag
    public static double takeoffMassKgCharterTransferBagCargo(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 203860.0);
    }

    // CharterTransferBag: reserve fuel rule for chartertransferbag
    public static double reserveFuelKgCharterTransferBagMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // CharterTransferBag: delay compensation for chartertransferbag
    public static double delayCompensationCharterTransferBagCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }
}
