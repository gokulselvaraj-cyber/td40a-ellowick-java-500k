package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Calc layer of the controlcargo package. */
public final class VTSCargoFlightPlanCalc {
    private VTSCargoFlightPlanCalc() {}

    // CargoFlightPlan: ancillary revenue share for cargoflightplan
    public static double ancillaryShareCargoFlightPlanGate(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CargoFlightPlan: crew duty hours for cargoflightplan
    public static double crewDutyHoursCargoFlightPlanRamp(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 583255.0);
    }

    // CargoFlightPlan: yield per passenger mile for cargoflightplan
    public static double yieldPerMileCargoFlightPlanApron(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CargoFlightPlan: trip fuel from burn and taxi rates for cargoflightplan
    public static double tripFuelKgCargoFlightPlanMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoFlightPlan: ancillary revenue share for cargoflightplan
    public static double ancillaryShareCargoFlightPlanPushback(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoFlightPlan: de-icing fluid need for cargoflightplan
    public static double deiceFluidLitresCargoFlightPlanSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CargoFlightPlan: load factor percent for cargoflightplan
    public static double loadFactorPctCargoFlightPlanLounge(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoFlightPlan: excess baggage fee for cargoflightplan
    public static double bagExcessFeeCargoFlightPlanCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoFlightPlan: takeoff mass for cargoflightplan
    public static double takeoffMassKgCargoFlightPlanLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CargoFlightPlan: crew duty hours for cargoflightplan
    public static double crewDutyHoursCargoFlightPlanPushback(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoFlightPlan: ancillary revenue share for cargoflightplan
    public static double ancillaryShareCargoFlightPlanConnect(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoFlightPlan: turnaround buffer for cargoflightplan
    public static double turnBufferMinCargoFlightPlanReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoFlightPlan: load factor percent for cargoflightplan
    public static double loadFactorPctCargoFlightPlanDispatch(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 280082.0);
    }

    // CargoFlightPlan: ancillary revenue share for cargoflightplan
    public static double ancillaryShareCargoFlightPlanTaxi(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoFlightPlan: delay compensation for cargoflightplan
    public static double delayCompensationCargoFlightPlanHold(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 808543.0);
    }

    // CargoFlightPlan: crew duty hours for cargoflightplan
    public static double crewDutyHoursCargoFlightPlanUplift(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoFlightPlan: delay compensation for cargoflightplan
    public static double delayCompensationCargoFlightPlanLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }
}
