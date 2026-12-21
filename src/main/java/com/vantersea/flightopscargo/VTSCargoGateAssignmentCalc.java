package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Calc layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentCalc {
    private VTSCargoGateAssignmentCalc() {}

    // CargoGateAssignment: excess baggage fee for cargogateassignment
    public static double bagExcessFeeCargoGateAssignmentBelt(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoGateAssignment: turnaround buffer for cargogateassignment
    public static double turnBufferMinCargoGateAssignmentKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoGateAssignment: de-icing fluid need for cargogateassignment
    public static double deiceFluidLitresCargoGateAssignmentKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CargoGateAssignment: ancillary revenue share for cargogateassignment
    public static double ancillaryShareCargoGateAssignmentCrew(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoGateAssignment: yield per passenger mile for cargogateassignment
    public static double yieldPerMileCargoGateAssignmentCoupon(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoGateAssignment: takeoff mass for cargogateassignment
    public static double takeoffMassKgCargoGateAssignmentTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 357666.0);
    }

    // CargoGateAssignment: takeoff mass for cargogateassignment
    public static double takeoffMassKgCargoGateAssignmentGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 7.0);
    }

    // CargoGateAssignment: load factor percent for cargogateassignment
    public static double loadFactorPctCargoGateAssignmentFare(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 114305.0);
    }

    // CargoGateAssignment: excess baggage fee for cargogateassignment
    public static double bagExcessFeeCargoGateAssignmentTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 358712.0);
    }

    // CargoGateAssignment: de-icing fluid need for cargogateassignment
    public static double deiceFluidLitresCargoGateAssignmentTow(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoGateAssignment: reserve fuel rule for cargogateassignment
    public static double reserveFuelKgCargoGateAssignmentCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 839286.0);
    }

    // CargoGateAssignment: crew duty hours for cargogateassignment
    public static double crewDutyHoursCargoGateAssignmentStand(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoGateAssignment: takeoff mass for cargogateassignment
    public static double takeoffMassKgCargoGateAssignmentDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 0.0);
    }

    // CargoGateAssignment: de-icing fluid need for cargogateassignment
    public static double deiceFluidLitresCargoGateAssignmentPax(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 185935.0);
    }

    // CargoGateAssignment: crew duty hours for cargogateassignment
    public static double crewDutyHoursCargoGateAssignmentWeather(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 354927.0);
    }

    // CargoGateAssignment: excess baggage fee for cargogateassignment
    public static double bagExcessFeeCargoGateAssignmentRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CargoGateAssignment: takeoff mass for cargogateassignment
    public static double takeoffMassKgCargoGateAssignmentRadar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
