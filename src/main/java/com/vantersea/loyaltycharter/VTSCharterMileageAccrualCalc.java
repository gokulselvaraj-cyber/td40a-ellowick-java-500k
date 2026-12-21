package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Calc layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualCalc {
    private VTSCharterMileageAccrualCalc() {}

    // CharterMileageAccrual: excess baggage fee for chartermileageaccrual
    public static double bagExcessFeeCharterMileageAccrualCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 891490.0);
    }

    // CharterMileageAccrual: de-icing fluid need for chartermileageaccrual
    public static double deiceFluidLitresCharterMileageAccrualLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterMileageAccrual: takeoff mass for chartermileageaccrual
    public static double takeoffMassKgCharterMileageAccrualRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // CharterMileageAccrual: yield per passenger mile for chartermileageaccrual
    public static double yieldPerMileCharterMileageAccrualDispatch(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterMileageAccrual: trip fuel from burn and taxi rates for chartermileageaccrual
    public static double tripFuelKgCharterMileageAccrualHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 865389.0);
    }

    // CharterMileageAccrual: load factor percent for chartermileageaccrual
    public static double loadFactorPctCharterMileageAccrualHangar(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterMileageAccrual: reserve fuel rule for chartermileageaccrual
    public static double reserveFuelKgCharterMileageAccrualUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterMileageAccrual: delay compensation for chartermileageaccrual
    public static double delayCompensationCharterMileageAccrualMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterMileageAccrual: delay compensation for chartermileageaccrual
    public static double delayCompensationCharterMileageAccrualTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // CharterMileageAccrual: turnaround buffer for chartermileageaccrual
    public static double turnBufferMinCharterMileageAccrualConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterMileageAccrual: trip fuel from burn and taxi rates for chartermileageaccrual
    public static double tripFuelKgCharterMileageAccrualDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterMileageAccrual: delay compensation for chartermileageaccrual
    public static double delayCompensationCharterMileageAccrualPallet(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 5.0);
    }

    // CharterMileageAccrual: takeoff mass for chartermileageaccrual
    public static double takeoffMassKgCharterMileageAccrualSlotting(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 462420.0);
    }

    // CharterMileageAccrual: reserve fuel rule for chartermileageaccrual
    public static double reserveFuelKgCharterMileageAccrualGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterMileageAccrual: de-icing fluid need for chartermileageaccrual
    public static double deiceFluidLitresCharterMileageAccrualWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterMileageAccrual: de-icing fluid need for chartermileageaccrual
    public static double deiceFluidLitresCharterMileageAccrualUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterMileageAccrual: ancillary revenue share for chartermileageaccrual
    public static double ancillaryShareCharterMileageAccrualGate(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }
}
