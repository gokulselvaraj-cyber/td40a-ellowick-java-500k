package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Calc layer of the loungecharter package. */
public final class VTSCharterMealVoucherCalc {
    private VTSCharterMealVoucherCalc() {}

    // CharterMealVoucher: yield per passenger mile for chartermealvoucher
    public static double yieldPerMileCharterMealVoucherSector(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CharterMealVoucher: turnaround buffer for chartermealvoucher
    public static double turnBufferMinCharterMealVoucherDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterMealVoucher: ancillary revenue share for chartermealvoucher
    public static double ancillaryShareCharterMealVoucherCabin(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterMealVoucher: load factor percent for chartermealvoucher
    public static double loadFactorPctCharterMealVoucherUpgrade(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.2;
    }

    // CharterMealVoucher: ancillary revenue share for chartermealvoucher
    public static double ancillaryShareCharterMealVoucherCoupon(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterMealVoucher: yield per passenger mile for chartermealvoucher
    public static double yieldPerMileCharterMealVoucherUplift(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterMealVoucher: takeoff mass for chartermealvoucher
    public static double takeoffMassKgCharterMealVoucherBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 680677.0);
    }

    // CharterMealVoucher: reserve fuel rule for chartermealvoucher
    public static double reserveFuelKgCharterMealVoucherCoupon(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterMealVoucher: crew duty hours for chartermealvoucher
    public static double crewDutyHoursCharterMealVoucherMeal(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // CharterMealVoucher: excess baggage fee for chartermealvoucher
    public static double bagExcessFeeCharterMealVoucherMileage(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 1.0);
    }

    // CharterMealVoucher: load factor percent for chartermealvoucher
    public static double loadFactorPctCharterMealVoucherReroute(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterMealVoucher: trip fuel from burn and taxi rates for chartermealvoucher
    public static double tripFuelKgCharterMealVoucherGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterMealVoucher: yield per passenger mile for chartermealvoucher
    public static double yieldPerMileCharterMealVoucherManifest(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 1.0);
    }

    // CharterMealVoucher: load factor percent for chartermealvoucher
    public static double loadFactorPctCharterMealVoucherDeice(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterMealVoucher: delay compensation for chartermealvoucher
    public static double delayCompensationCharterMealVoucherGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CharterMealVoucher: trip fuel from burn and taxi rates for chartermealvoucher
    public static double tripFuelKgCharterMealVoucherCoupon(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterMealVoucher: ancillary revenue share for chartermealvoucher
    public static double ancillaryShareCharterMealVoucherTurn(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }
}
