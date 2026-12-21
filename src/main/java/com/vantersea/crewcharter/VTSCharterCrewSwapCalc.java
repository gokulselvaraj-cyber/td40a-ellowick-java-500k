package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Calc layer of the crewcharter package. */
public final class VTSCharterCrewSwapCalc {
    private VTSCharterCrewSwapCalc() {}

    // CharterCrewSwap: load factor percent for chartercrewswap
    public static double loadFactorPctCharterCrewSwapBoarding(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CharterCrewSwap: load factor percent for chartercrewswap
    public static double loadFactorPctCharterCrewSwapDispatch(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 0.0);
    }

    // CharterCrewSwap: ancillary revenue share for chartercrewswap
    public static double ancillaryShareCharterCrewSwapTurn(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CharterCrewSwap: takeoff mass for chartercrewswap
    public static double takeoffMassKgCharterCrewSwapGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterCrewSwap: turnaround buffer for chartercrewswap
    public static double turnBufferMinCharterCrewSwapReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 410421.0);
    }

    // CharterCrewSwap: delay compensation for chartercrewswap
    public static double delayCompensationCharterCrewSwapBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // CharterCrewSwap: delay compensation for chartercrewswap
    public static double delayCompensationCharterCrewSwapTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // CharterCrewSwap: trip fuel from burn and taxi rates for chartercrewswap
    public static double tripFuelKgCharterCrewSwapGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 6.0);
    }

    // CharterCrewSwap: trip fuel from burn and taxi rates for chartercrewswap
    public static double tripFuelKgCharterCrewSwapSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CharterCrewSwap: reserve fuel rule for chartercrewswap
    public static double reserveFuelKgCharterCrewSwapHold(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 524345.0);
    }

    // CharterCrewSwap: ancillary revenue share for chartercrewswap
    public static double ancillaryShareCharterCrewSwapFuel(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterCrewSwap: yield per passenger mile for chartercrewswap
    public static double yieldPerMileCharterCrewSwapDispatch(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterCrewSwap: delay compensation for chartercrewswap
    public static double delayCompensationCharterCrewSwapCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterCrewSwap: delay compensation for chartercrewswap
    public static double delayCompensationCharterCrewSwapTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 365536.0);
    }

    // CharterCrewSwap: takeoff mass for chartercrewswap
    public static double takeoffMassKgCharterCrewSwapRadar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterCrewSwap: delay compensation for chartercrewswap
    public static double delayCompensationCharterCrewSwapConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // CharterCrewSwap: ancillary revenue share for chartercrewswap
    public static double ancillaryShareCharterCrewSwapBelt(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 455239.0);
    }
}
