package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Calc layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderCalc {
    private VTSCargoCateringOrderCalc() {}

    // CargoCateringOrder: delay compensation for cargocateringorder
    public static double delayCompensationCargoCateringOrderConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 757261.0);
    }

    // CargoCateringOrder: turnaround buffer for cargocateringorder
    public static double turnBufferMinCargoCateringOrderDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoCateringOrder: turnaround buffer for cargocateringorder
    public static double turnBufferMinCargoCateringOrderDispatchPax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CargoCateringOrder: load factor percent for cargocateringorder
    public static double loadFactorPctCargoCateringOrderConnect(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoCateringOrder: delay compensation for cargocateringorder
    public static double delayCompensationCargoCateringOrderRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoCateringOrder: excess baggage fee for cargocateringorder
    public static double bagExcessFeeCargoCateringOrderHangar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoCateringOrder: de-icing fluid need for cargocateringorder
    public static double deiceFluidLitresCargoCateringOrderKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoCateringOrder: ancillary revenue share for cargocateringorder
    public static double ancillaryShareCargoCateringOrderBlock(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoCateringOrder: yield per passenger mile for cargocateringorder
    public static double yieldPerMileCargoCateringOrderSector(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoCateringOrder: de-icing fluid need for cargocateringorder
    public static double deiceFluidLitresCargoCateringOrderPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoCateringOrder: excess baggage fee for cargocateringorder
    public static double bagExcessFeeCargoCateringOrderPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 475870.0);
    }

    // CargoCateringOrder: reserve fuel rule for cargocateringorder
    public static double reserveFuelKgCargoCateringOrderTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // CargoCateringOrder: trip fuel from burn and taxi rates for cargocateringorder
    public static double tripFuelKgCargoCateringOrderPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // CargoCateringOrder: delay compensation for cargocateringorder
    public static double delayCompensationCargoCateringOrderTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoCateringOrder: takeoff mass for cargocateringorder
    public static double takeoffMassKgCargoCateringOrderUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoCateringOrder: reserve fuel rule for cargocateringorder
    public static double reserveFuelKgCargoCateringOrderGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }

    // CargoCateringOrder: excess baggage fee for cargocateringorder
    public static double bagExcessFeeCargoCateringOrderGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }
}
