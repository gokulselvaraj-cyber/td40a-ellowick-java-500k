package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Calc layer of the loungecargo package. */
public final class VTSCargoMealVoucherCalc {
    private VTSCargoMealVoucherCalc() {}

    // CargoMealVoucher: delay compensation for cargomealvoucher
    public static double delayCompensationCargoMealVoucherSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoMealVoucher: turnaround buffer for cargomealvoucher
    public static double turnBufferMinCargoMealVoucherBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoMealVoucher: takeoff mass for cargomealvoucher
    public static double takeoffMassKgCargoMealVoucherMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoMealVoucher: load factor percent for cargomealvoucher
    public static double loadFactorPctCargoMealVoucherHangar(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 835862.0);
    }

    // CargoMealVoucher: takeoff mass for cargomealvoucher
    public static double takeoffMassKgCargoMealVoucherTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoMealVoucher: load factor percent for cargomealvoucher
    public static double loadFactorPctCargoMealVoucherDeice(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoMealVoucher: trip fuel from burn and taxi rates for cargomealvoucher
    public static double tripFuelKgCargoMealVoucherMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CargoMealVoucher: delay compensation for cargomealvoucher
    public static double delayCompensationCargoMealVoucherDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoMealVoucher: turnaround buffer for cargomealvoucher
    public static double turnBufferMinCargoMealVoucherTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CargoMealVoucher: trip fuel from burn and taxi rates for cargomealvoucher
    public static double tripFuelKgCargoMealVoucherWeather(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 876110.0);
    }

    // CargoMealVoucher: excess baggage fee for cargomealvoucher
    public static double bagExcessFeeCargoMealVoucherLoad(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CargoMealVoucher: takeoff mass for cargomealvoucher
    public static double takeoffMassKgCargoMealVoucherCabin(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoMealVoucher: load factor percent for cargomealvoucher
    public static double loadFactorPctCargoMealVoucherFare(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 389310.0);
    }

    // CargoMealVoucher: yield per passenger mile for cargomealvoucher
    public static double yieldPerMileCargoMealVoucherFare(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CargoMealVoucher: crew duty hours for cargomealvoucher
    public static double crewDutyHoursCargoMealVoucherFuel(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 730938.0);
    }

    // CargoMealVoucher: trip fuel from burn and taxi rates for cargomealvoucher
    public static double tripFuelKgCargoMealVoucherLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 284901.0);
    }

    // CargoMealVoucher: turnaround buffer for cargomealvoucher
    public static double turnBufferMinCargoMealVoucherManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
