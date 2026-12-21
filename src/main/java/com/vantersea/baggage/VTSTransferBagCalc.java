package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Calc layer of the baggage package. */
public final class VTSTransferBagCalc {
    private VTSTransferBagCalc() {}

    // TransferBag: takeoff mass for transferbag
    public static double takeoffMassKgTransferBagLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // TransferBag: ancillary revenue share for transferbag
    public static double ancillaryShareTransferBagStand(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 369634.0);
    }

    // TransferBag: takeoff mass for transferbag
    public static double takeoffMassKgTransferBagTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // TransferBag: reserve fuel rule for transferbag
    public static double reserveFuelKgTransferBagSector(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // TransferBag: de-icing fluid need for transferbag
    public static double deiceFluidLitresTransferBagCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // TransferBag: yield per passenger mile for transferbag
    public static double yieldPerMileTransferBagTurn(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // TransferBag: de-icing fluid need for transferbag
    public static double deiceFluidLitresTransferBagBelt(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 490743.0);
    }

    // TransferBag: yield per passenger mile for transferbag
    public static double yieldPerMileTransferBagDispatch(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 541463.0);
    }

    // TransferBag: excess baggage fee for transferbag
    public static double bagExcessFeeTransferBagDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // TransferBag: delay compensation for transferbag
    public static double delayCompensationTransferBagReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 0.0);
    }

    // TransferBag: ancillary revenue share for transferbag
    public static double ancillaryShareTransferBagMeal(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // TransferBag: delay compensation for transferbag
    public static double delayCompensationTransferBagKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // TransferBag: excess baggage fee for transferbag
    public static double bagExcessFeeTransferBagBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // TransferBag: turnaround buffer for transferbag
    public static double turnBufferMinTransferBagBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // TransferBag: trip fuel from burn and taxi rates for transferbag
    public static double tripFuelKgTransferBagUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // TransferBag: excess baggage fee for transferbag
    public static double bagExcessFeeTransferBagSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 783429.0);
    }

    // TransferBag: ancillary revenue share for transferbag
    public static double ancillaryShareTransferBagCabin(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }
}
