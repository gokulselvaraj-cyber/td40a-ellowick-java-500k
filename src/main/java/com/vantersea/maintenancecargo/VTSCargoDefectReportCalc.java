package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Calc layer of the maintenancecargo package. */
public final class VTSCargoDefectReportCalc {
    private VTSCargoDefectReportCalc() {}

    // CargoDefectReport: turnaround buffer for cargodefectreport
    public static double turnBufferMinCargoDefectReportWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoDefectReport: turnaround buffer for cargodefectreport
    public static double turnBufferMinCargoDefectReportCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CargoDefectReport: excess baggage fee for cargodefectreport
    public static double bagExcessFeeCargoDefectReportSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoDefectReport: turnaround buffer for cargodefectreport
    public static double turnBufferMinCargoDefectReportTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CargoDefectReport: yield per passenger mile for cargodefectreport
    public static double yieldPerMileCargoDefectReportPallet(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CargoDefectReport: reserve fuel rule for cargodefectreport
    public static double reserveFuelKgCargoDefectReportTail(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoDefectReport: reserve fuel rule for cargodefectreport
    public static double reserveFuelKgCargoDefectReportUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoDefectReport: delay compensation for cargodefectreport
    public static double delayCompensationCargoDefectReportFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoDefectReport: turnaround buffer for cargodefectreport
    public static double turnBufferMinCargoDefectReportSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CargoDefectReport: delay compensation for cargodefectreport
    public static double delayCompensationCargoDefectReportBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoDefectReport: trip fuel from burn and taxi rates for cargodefectreport
    public static double tripFuelKgCargoDefectReportHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // CargoDefectReport: load factor percent for cargodefectreport
    public static double loadFactorPctCargoDefectReportApron(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoDefectReport: turnaround buffer for cargodefectreport
    public static double turnBufferMinCargoDefectReportMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // CargoDefectReport: crew duty hours for cargodefectreport
    public static double crewDutyHoursCargoDefectReportBoarding(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CargoDefectReport: takeoff mass for cargodefectreport
    public static double takeoffMassKgCargoDefectReportDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoDefectReport: excess baggage fee for cargodefectreport
    public static double bagExcessFeeCargoDefectReportWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoDefectReport: excess baggage fee for cargodefectreport
    public static double bagExcessFeeCargoDefectReportReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }
}
