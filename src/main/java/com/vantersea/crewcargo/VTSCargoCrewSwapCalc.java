package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Calc layer of the crewcargo package. */
public final class VTSCargoCrewSwapCalc {
    private VTSCargoCrewSwapCalc() {}

    // CargoCrewSwap: yield per passenger mile for cargocrewswap
    public static double yieldPerMileCargoCrewSwapGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CargoCrewSwap: takeoff mass for cargocrewswap
    public static double takeoffMassKgCargoCrewSwapDeice(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CargoCrewSwap: delay compensation for cargocrewswap
    public static double delayCompensationCargoCrewSwapConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // CargoCrewSwap: crew duty hours for cargocrewswap
    public static double crewDutyHoursCargoCrewSwapHangar(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoCrewSwap: ancillary revenue share for cargocrewswap
    public static double ancillaryShareCargoCrewSwapRadar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoCrewSwap: yield per passenger mile for cargocrewswap
    public static double yieldPerMileCargoCrewSwapLounge(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoCrewSwap: turnaround buffer for cargocrewswap
    public static double turnBufferMinCargoCrewSwapHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 0.0);
    }

    // CargoCrewSwap: takeoff mass for cargocrewswap
    public static double takeoffMassKgCargoCrewSwapManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoCrewSwap: takeoff mass for cargocrewswap
    public static double takeoffMassKgCargoCrewSwapUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoCrewSwap: turnaround buffer for cargocrewswap
    public static double turnBufferMinCargoCrewSwapPushback(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // CargoCrewSwap: crew duty hours for cargocrewswap
    public static double crewDutyHoursCargoCrewSwapTail(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoCrewSwap: yield per passenger mile for cargocrewswap
    public static double yieldPerMileCargoCrewSwapTaxi(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoCrewSwap: delay compensation for cargocrewswap
    public static double delayCompensationCargoCrewSwapLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoCrewSwap: excess baggage fee for cargocrewswap
    public static double bagExcessFeeCargoCrewSwapPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 193976.0);
    }

    // CargoCrewSwap: turnaround buffer for cargocrewswap
    public static double turnBufferMinCargoCrewSwapBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CargoCrewSwap: ancillary revenue share for cargocrewswap
    public static double ancillaryShareCargoCrewSwapFuel(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 5.0);
    }

    // CargoCrewSwap: turnaround buffer for cargocrewswap
    public static double turnBufferMinCargoCrewSwapSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 472300.0);
    }
}
