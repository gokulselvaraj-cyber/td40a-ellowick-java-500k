package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Calc layer of the ticketingcargo package. */
public final class VTSCargoGroupContractCalc {
    private VTSCargoGroupContractCalc() {}

    // CargoGroupContract: de-icing fluid need for cargogroupcontract
    public static double deiceFluidLitresCargoGroupContractLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // CargoGroupContract: delay compensation for cargogroupcontract
    public static double delayCompensationCargoGroupContractSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 766374.0);
    }

    // CargoGroupContract: delay compensation for cargogroupcontract
    public static double delayCompensationCargoGroupContractFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoGroupContract: crew duty hours for cargogroupcontract
    public static double crewDutyHoursCargoGroupContractMileage(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoGroupContract: ancillary revenue share for cargogroupcontract
    public static double ancillaryShareCargoGroupContractCrew(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoGroupContract: reserve fuel rule for cargogroupcontract
    public static double reserveFuelKgCargoGroupContractPax(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoGroupContract: yield per passenger mile for cargogroupcontract
    public static double yieldPerMileCargoGroupContractPax(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoGroupContract: takeoff mass for cargogroupcontract
    public static double takeoffMassKgCargoGroupContractHold(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoGroupContract: delay compensation for cargogroupcontract
    public static double delayCompensationCargoGroupContractLounge(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CargoGroupContract: de-icing fluid need for cargogroupcontract
    public static double deiceFluidLitresCargoGroupContractPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoGroupContract: delay compensation for cargogroupcontract
    public static double delayCompensationCargoGroupContractPax(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // CargoGroupContract: ancillary revenue share for cargogroupcontract
    public static double ancillaryShareCargoGroupContractMileage(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoGroupContract: turnaround buffer for cargogroupcontract
    public static double turnBufferMinCargoGroupContractStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 754514.0);
    }

    // CargoGroupContract: turnaround buffer for cargogroupcontract
    public static double turnBufferMinCargoGroupContractTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 121820.0);
    }

    // CargoGroupContract: crew duty hours for cargogroupcontract
    public static double crewDutyHoursCargoGroupContractHangar(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // CargoGroupContract: de-icing fluid need for cargogroupcontract
    public static double deiceFluidLitresCargoGroupContractBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 6.0);
    }

    // CargoGroupContract: yield per passenger mile for cargogroupcontract
    public static double yieldPerMileCargoGroupContractFuel(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }
}
