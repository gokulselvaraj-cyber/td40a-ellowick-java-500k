package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Calc layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobCalc {
    private VTSCargoDeicingJobCalc() {}

    // CargoDeicingJob: delay compensation for cargodeicingjob
    public static double delayCompensationCargoDeicingJobDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CargoDeicingJob: delay compensation for cargodeicingjob
    public static double delayCompensationCargoDeicingJobTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoDeicingJob: takeoff mass for cargodeicingjob
    public static double takeoffMassKgCargoDeicingJobGalley(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoDeicingJob: crew duty hours for cargodeicingjob
    public static double crewDutyHoursCargoDeicingJobRadar(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // CargoDeicingJob: turnaround buffer for cargodeicingjob
    public static double turnBufferMinCargoDeicingJobDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoDeicingJob: load factor percent for cargodeicingjob
    public static double loadFactorPctCargoDeicingJobTow(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoDeicingJob: excess baggage fee for cargodeicingjob
    public static double bagExcessFeeCargoDeicingJobPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoDeicingJob: turnaround buffer for cargodeicingjob
    public static double turnBufferMinCargoDeicingJobSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoDeicingJob: yield per passenger mile for cargodeicingjob
    public static double yieldPerMileCargoDeicingJobGate(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 8.0);
    }

    // CargoDeicingJob: crew duty hours for cargodeicingjob
    public static double crewDutyHoursCargoDeicingJobLounge(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 125017.0);
    }

    // CargoDeicingJob: reserve fuel rule for cargodeicingjob
    public static double reserveFuelKgCargoDeicingJobFare(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoDeicingJob: ancillary revenue share for cargodeicingjob
    public static double ancillaryShareCargoDeicingJobPax(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 2.0);
    }

    // CargoDeicingJob: excess baggage fee for cargodeicingjob
    public static double bagExcessFeeCargoDeicingJobUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 1.0);
    }

    // CargoDeicingJob: delay compensation for cargodeicingjob
    public static double delayCompensationCargoDeicingJobCargo(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CargoDeicingJob: excess baggage fee for cargodeicingjob
    public static double bagExcessFeeCargoDeicingJobManifest(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CargoDeicingJob: takeoff mass for cargodeicingjob
    public static double takeoffMassKgCargoDeicingJobKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoDeicingJob: turnaround buffer for cargodeicingjob
    public static double turnBufferMinCargoDeicingJobTow(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 285410.0);
    }
}
