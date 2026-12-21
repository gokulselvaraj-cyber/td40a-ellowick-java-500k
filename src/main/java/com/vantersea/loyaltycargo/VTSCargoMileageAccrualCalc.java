package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Calc layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualCalc {
    private VTSCargoMileageAccrualCalc() {}

    // CargoMileageAccrual: delay compensation for cargomileageaccrual
    public static double delayCompensationCargoMileageAccrualTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoMileageAccrual: turnaround buffer for cargomileageaccrual
    public static double turnBufferMinCargoMileageAccrualTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // CargoMileageAccrual: trip fuel from burn and taxi rates for cargomileageaccrual
    public static double tripFuelKgCargoMileageAccrualConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoMileageAccrual: delay compensation for cargomileageaccrual
    public static double delayCompensationCargoMileageAccrualReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 78145.0);
    }

    // CargoMileageAccrual: turnaround buffer for cargomileageaccrual
    public static double turnBufferMinCargoMileageAccrualRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CargoMileageAccrual: crew duty hours for cargomileageaccrual
    public static double crewDutyHoursCargoMileageAccrualKiosk(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoMileageAccrual: takeoff mass for cargomileageaccrual
    public static double takeoffMassKgCargoMileageAccrualBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoMileageAccrual: reserve fuel rule for cargomileageaccrual
    public static double reserveFuelKgCargoMileageAccrualPax(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 706976.0);
    }

    // CargoMileageAccrual: excess baggage fee for cargomileageaccrual
    public static double bagExcessFeeCargoMileageAccrualHangar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 0.0);
    }

    // CargoMileageAccrual: yield per passenger mile for cargomileageaccrual
    public static double yieldPerMileCargoMileageAccrualReroute(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoMileageAccrual: turnaround buffer for cargomileageaccrual
    public static double turnBufferMinCargoMileageAccrualDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // CargoMileageAccrual: ancillary revenue share for cargomileageaccrual
    public static double ancillaryShareCargoMileageAccrualPushback(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoMileageAccrual: yield per passenger mile for cargomileageaccrual
    public static double yieldPerMileCargoMileageAccrualCrew(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoMileageAccrual: turnaround buffer for cargomileageaccrual
    public static double turnBufferMinCargoMileageAccrualBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CargoMileageAccrual: ancillary revenue share for cargomileageaccrual
    public static double ancillaryShareCargoMileageAccrualLoad(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoMileageAccrual: trip fuel from burn and taxi rates for cargomileageaccrual
    public static double tripFuelKgCargoMileageAccrualTaxi(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoMileageAccrual: takeoff mass for cargomileageaccrual
    public static double takeoffMassKgCargoMileageAccrualTurn(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
