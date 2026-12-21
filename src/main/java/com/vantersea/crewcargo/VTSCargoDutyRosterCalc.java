package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Calc layer of the crewcargo package. */
public final class VTSCargoDutyRosterCalc {
    private VTSCargoDutyRosterCalc() {}

    // CargoDutyRoster: delay compensation for cargodutyroster
    public static double delayCompensationCargoDutyRosterRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoDutyRoster: yield per passenger mile for cargodutyroster
    public static double yieldPerMileCargoDutyRosterCrew(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 379355.0);
    }

    // CargoDutyRoster: yield per passenger mile for cargodutyroster
    public static double yieldPerMileCargoDutyRosterCrewMileage(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 132628.0);
    }

    // CargoDutyRoster: takeoff mass for cargodutyroster
    public static double takeoffMassKgCargoDutyRosterStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoDutyRoster: de-icing fluid need for cargodutyroster
    public static double deiceFluidLitresCargoDutyRosterCabin(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoDutyRoster: ancillary revenue share for cargodutyroster
    public static double ancillaryShareCargoDutyRosterApron(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoDutyRoster: takeoff mass for cargodutyroster
    public static double takeoffMassKgCargoDutyRosterCrew(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 6.0);
    }

    // CargoDutyRoster: load factor percent for cargodutyroster
    public static double loadFactorPctCargoDutyRosterPallet(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoDutyRoster: load factor percent for cargodutyroster
    public static double loadFactorPctCargoDutyRosterCoupon(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 153569.0);
    }

    // CargoDutyRoster: turnaround buffer for cargodutyroster
    public static double turnBufferMinCargoDutyRosterDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CargoDutyRoster: reserve fuel rule for cargodutyroster
    public static double reserveFuelKgCargoDutyRosterUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoDutyRoster: turnaround buffer for cargodutyroster
    public static double turnBufferMinCargoDutyRosterKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 450824.0);
    }

    // CargoDutyRoster: takeoff mass for cargodutyroster
    public static double takeoffMassKgCargoDutyRosterTurn(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoDutyRoster: trip fuel from burn and taxi rates for cargodutyroster
    public static double tripFuelKgCargoDutyRosterFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 5.0);
    }

    // CargoDutyRoster: load factor percent for cargodutyroster
    public static double loadFactorPctCargoDutyRosterRadar(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 130982.0);
    }

    // CargoDutyRoster: delay compensation for cargodutyroster
    public static double delayCompensationCargoDutyRosterKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoDutyRoster: takeoff mass for cargodutyroster
    public static double takeoffMassKgCargoDutyRosterBoarding(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
