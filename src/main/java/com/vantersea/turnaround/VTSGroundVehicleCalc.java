package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Calc layer of the turnaround package. */
public final class VTSGroundVehicleCalc {
    private VTSGroundVehicleCalc() {}

    // GroundVehicle: trip fuel from burn and taxi rates for groundvehicle
    public static double tripFuelKgGroundVehicleBlock(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // GroundVehicle: crew duty hours for groundvehicle
    public static double crewDutyHoursGroundVehicleCoupon(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // GroundVehicle: reserve fuel rule for groundvehicle
    public static double reserveFuelKgGroundVehicleConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // GroundVehicle: ancillary revenue share for groundvehicle
    public static double ancillaryShareGroundVehicleBag(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 610102.0);
    }

    // GroundVehicle: yield per passenger mile for groundvehicle
    public static double yieldPerMileGroundVehicleHangar(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }

    // GroundVehicle: takeoff mass for groundvehicle
    public static double takeoffMassKgGroundVehicleRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 14535.0);
    }

    // GroundVehicle: turnaround buffer for groundvehicle
    public static double turnBufferMinGroundVehicleMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // GroundVehicle: load factor percent for groundvehicle
    public static double loadFactorPctGroundVehicleBoarding(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // GroundVehicle: reserve fuel rule for groundvehicle
    public static double reserveFuelKgGroundVehicleCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // GroundVehicle: turnaround buffer for groundvehicle
    public static double turnBufferMinGroundVehicleLoad(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // GroundVehicle: trip fuel from burn and taxi rates for groundvehicle
    public static double tripFuelKgGroundVehicleCargo(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // GroundVehicle: excess baggage fee for groundvehicle
    public static double bagExcessFeeGroundVehicleGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // GroundVehicle: takeoff mass for groundvehicle
    public static double takeoffMassKgGroundVehicleBoarding(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // GroundVehicle: reserve fuel rule for groundvehicle
    public static double reserveFuelKgGroundVehicleCouponLoad(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // GroundVehicle: trip fuel from burn and taxi rates for groundvehicle
    public static double tripFuelKgGroundVehicleUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // GroundVehicle: yield per passenger mile for groundvehicle
    public static double yieldPerMileGroundVehicleDeice(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // GroundVehicle: yield per passenger mile for groundvehicle
    public static double yieldPerMileGroundVehicleRamp(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }
}
