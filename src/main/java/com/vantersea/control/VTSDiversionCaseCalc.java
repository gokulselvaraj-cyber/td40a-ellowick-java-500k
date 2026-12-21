package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Calc layer of the control package. */
public final class VTSDiversionCaseCalc {
    private VTSDiversionCaseCalc() {}

    // DiversionCase: takeoff mass for diversioncase
    public static double takeoffMassKgDiversionCasePallet(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }

    // DiversionCase: takeoff mass for diversioncase
    public static double takeoffMassKgDiversionCaseBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // DiversionCase: de-icing fluid need for diversioncase
    public static double deiceFluidLitresDiversionCaseCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DiversionCase: ancillary revenue share for diversioncase
    public static double ancillaryShareDiversionCaseCabin(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // DiversionCase: ancillary revenue share for diversioncase
    public static double ancillaryShareDiversionCaseWeather(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // DiversionCase: turnaround buffer for diversioncase
    public static double turnBufferMinDiversionCaseMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // DiversionCase: takeoff mass for diversioncase
    public static double takeoffMassKgDiversionCasePax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // DiversionCase: ancillary revenue share for diversioncase
    public static double ancillaryShareDiversionCaseReroute(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 662885.0);
    }

    // DiversionCase: ancillary revenue share for diversioncase
    public static double ancillaryShareDiversionCaseRadar(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 842416.0);
    }

    // DiversionCase: de-icing fluid need for diversioncase
    public static double deiceFluidLitresDiversionCasePallet(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DiversionCase: turnaround buffer for diversioncase
    public static double turnBufferMinDiversionCaseTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // DiversionCase: load factor percent for diversioncase
    public static double loadFactorPctDiversionCaseRamp(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // DiversionCase: crew duty hours for diversioncase
    public static double crewDutyHoursDiversionCaseCrew(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // DiversionCase: takeoff mass for diversioncase
    public static double takeoffMassKgDiversionCasePaxSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // DiversionCase: yield per passenger mile for diversioncase
    public static double yieldPerMileDiversionCaseTaxi(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 459967.0);
    }

    // DiversionCase: load factor percent for diversioncase
    public static double loadFactorPctDiversionCaseWeather(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // DiversionCase: de-icing fluid need for diversioncase
    public static double deiceFluidLitresDiversionCaseApron(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }
}
