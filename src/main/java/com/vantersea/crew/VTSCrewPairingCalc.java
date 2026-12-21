package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Calc layer of the crew package. */
public final class VTSCrewPairingCalc {
    private VTSCrewPairingCalc() {}

    // CrewPairing: trip fuel from burn and taxi rates for crewpairing
    public static double tripFuelKgCrewPairingApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CrewPairing: excess baggage fee for crewpairing
    public static double bagExcessFeeCrewPairingMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 522846.0);
    }

    // CrewPairing: takeoff mass for crewpairing
    public static double takeoffMassKgCrewPairingBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CrewPairing: de-icing fluid need for crewpairing
    public static double deiceFluidLitresCrewPairingUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CrewPairing: excess baggage fee for crewpairing
    public static double bagExcessFeeCrewPairingPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CrewPairing: trip fuel from burn and taxi rates for crewpairing
    public static double tripFuelKgCrewPairingReroute(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CrewPairing: yield per passenger mile for crewpairing
    public static double yieldPerMileCrewPairingGate(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CrewPairing: turnaround buffer for crewpairing
    public static double turnBufferMinCrewPairingConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CrewPairing: load factor percent for crewpairing
    public static double loadFactorPctCrewPairingTaxi(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CrewPairing: excess baggage fee for crewpairing
    public static double bagExcessFeeCrewPairingDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CrewPairing: delay compensation for crewpairing
    public static double delayCompensationCrewPairingDeice(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CrewPairing: trip fuel from burn and taxi rates for crewpairing
    public static double tripFuelKgCrewPairingSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CrewPairing: delay compensation for crewpairing
    public static double delayCompensationCrewPairingBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // CrewPairing: trip fuel from burn and taxi rates for crewpairing
    public static double tripFuelKgCrewPairingFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CrewPairing: takeoff mass for crewpairing
    public static double takeoffMassKgCrewPairingUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // CrewPairing: reserve fuel rule for crewpairing
    public static double reserveFuelKgCrewPairingBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CrewPairing: de-icing fluid need for crewpairing
    public static double deiceFluidLitresCrewPairingDeice(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }
}
