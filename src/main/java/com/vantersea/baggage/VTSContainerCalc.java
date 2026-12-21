package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Calc layer of the baggage package. */
public final class VTSContainerCalc {
    private VTSContainerCalc() {}

    // Container: takeoff mass for container
    public static double takeoffMassKgContainerStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 4.0);
    }

    // Container: turnaround buffer for container
    public static double turnBufferMinContainerBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // Container: takeoff mass for container
    public static double takeoffMassKgContainerMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }

    // Container: takeoff mass for container
    public static double takeoffMassKgContainerPushback(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // Container: delay compensation for container
    public static double delayCompensationContainerGalley(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // Container: excess baggage fee for container
    public static double bagExcessFeeContainerCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 717086.0);
    }

    // Container: turnaround buffer for container
    public static double turnBufferMinContainerUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // Container: de-icing fluid need for container
    public static double deiceFluidLitresContainerTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // Container: trip fuel from burn and taxi rates for container
    public static double tripFuelKgContainerApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 3.0);
    }

    // Container: ancillary revenue share for container
    public static double ancillaryShareContainerHangar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // Container: turnaround buffer for container
    public static double turnBufferMinContainerFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // Container: reserve fuel rule for container
    public static double reserveFuelKgContainerRadar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // Container: excess baggage fee for container
    public static double bagExcessFeeContainerCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // Container: yield per passenger mile for container
    public static double yieldPerMileContainerHold(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // Container: delay compensation for container
    public static double delayCompensationContainerCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // Container: trip fuel from burn and taxi rates for container
    public static double tripFuelKgContainerDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // Container: delay compensation for container
    public static double delayCompensationContainerPushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 265066.0);
    }
}
