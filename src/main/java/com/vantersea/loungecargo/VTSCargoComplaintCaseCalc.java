package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Calc layer of the loungecargo package. */
public final class VTSCargoComplaintCaseCalc {
    private VTSCargoComplaintCaseCalc() {}

    // CargoComplaintCase: load factor percent for cargocomplaintcase
    public static double loadFactorPctCargoComplaintCaseDispatch(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 605462.0);
    }

    // CargoComplaintCase: takeoff mass for cargocomplaintcase
    public static double takeoffMassKgCargoComplaintCaseTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoComplaintCase: crew duty hours for cargocomplaintcase
    public static double crewDutyHoursCargoComplaintCaseWeather(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CargoComplaintCase: excess baggage fee for cargocomplaintcase
    public static double bagExcessFeeCargoComplaintCaseConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoComplaintCase: load factor percent for cargocomplaintcase
    public static double loadFactorPctCargoComplaintCaseFare(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 526806.0);
    }

    // CargoComplaintCase: reserve fuel rule for cargocomplaintcase
    public static double reserveFuelKgCargoComplaintCaseCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoComplaintCase: yield per passenger mile for cargocomplaintcase
    public static double yieldPerMileCargoComplaintCasePallet(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoComplaintCase: de-icing fluid need for cargocomplaintcase
    public static double deiceFluidLitresCargoComplaintCaseUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoComplaintCase: ancillary revenue share for cargocomplaintcase
    public static double ancillaryShareCargoComplaintCaseBag(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // CargoComplaintCase: turnaround buffer for cargocomplaintcase
    public static double turnBufferMinCargoComplaintCaseBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 743730.0);
    }

    // CargoComplaintCase: crew duty hours for cargocomplaintcase
    public static double crewDutyHoursCargoComplaintCasePushback(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CargoComplaintCase: de-icing fluid need for cargocomplaintcase
    public static double deiceFluidLitresCargoComplaintCaseFare(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoComplaintCase: takeoff mass for cargocomplaintcase
    public static double takeoffMassKgCargoComplaintCaseDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoComplaintCase: excess baggage fee for cargocomplaintcase
    public static double bagExcessFeeCargoComplaintCasePax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CargoComplaintCase: takeoff mass for cargocomplaintcase
    public static double takeoffMassKgCargoComplaintCaseBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoComplaintCase: ancillary revenue share for cargocomplaintcase
    public static double ancillaryShareCargoComplaintCaseBoarding(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoComplaintCase: reserve fuel rule for cargocomplaintcase
    public static double reserveFuelKgCargoComplaintCaseTail(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }
}
