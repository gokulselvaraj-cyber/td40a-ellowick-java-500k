package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Calc layer of the loyalty package. */
public final class VTSMileageAccrualCalc {
    private VTSMileageAccrualCalc() {}

    // MileageAccrual: de-icing fluid need for mileageaccrual
    public static double deiceFluidLitresMileageAccrualCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // MileageAccrual: delay compensation for mileageaccrual
    public static double delayCompensationMileageAccrualTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 755249.0);
    }

    // MileageAccrual: delay compensation for mileageaccrual
    public static double delayCompensationMileageAccrualKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // MileageAccrual: load factor percent for mileageaccrual
    public static double loadFactorPctMileageAccrualCargo(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // MileageAccrual: excess baggage fee for mileageaccrual
    public static double bagExcessFeeMileageAccrualConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // MileageAccrual: takeoff mass for mileageaccrual
    public static double takeoffMassKgMileageAccrualCrew(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // MileageAccrual: crew duty hours for mileageaccrual
    public static double crewDutyHoursMileageAccrualHold(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // MileageAccrual: yield per passenger mile for mileageaccrual
    public static double yieldPerMileMileageAccrualReroute(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // MileageAccrual: de-icing fluid need for mileageaccrual
    public static double deiceFluidLitresMileageAccrualGate(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // MileageAccrual: ancillary revenue share for mileageaccrual
    public static double ancillaryShareMileageAccrualUplift(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // MileageAccrual: reserve fuel rule for mileageaccrual
    public static double reserveFuelKgMileageAccrualRamp(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 640572.0);
    }

    // MileageAccrual: reserve fuel rule for mileageaccrual
    public static double reserveFuelKgMileageAccrualKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // MileageAccrual: yield per passenger mile for mileageaccrual
    public static double yieldPerMileMileageAccrualManifest(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // MileageAccrual: reserve fuel rule for mileageaccrual
    public static double reserveFuelKgMileageAccrualManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 7.0);
    }

    // MileageAccrual: yield per passenger mile for mileageaccrual
    public static double yieldPerMileMileageAccrualTaxi(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // MileageAccrual: takeoff mass for mileageaccrual
    public static double takeoffMassKgMileageAccrualDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // MileageAccrual: crew duty hours for mileageaccrual
    public static double crewDutyHoursMileageAccrualPax(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 708974.0);
    }
}
