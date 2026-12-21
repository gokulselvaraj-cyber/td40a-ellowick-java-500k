package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Calc layer of the flightops package. */
public final class VTSGateAssignmentCalc {
    private VTSGateAssignmentCalc() {}

    // GateAssignment: de-icing fluid need for gateassignment
    public static double deiceFluidLitresGateAssignmentWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // GateAssignment: load factor percent for gateassignment
    public static double loadFactorPctGateAssignmentTurn(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // GateAssignment: de-icing fluid need for gateassignment
    public static double deiceFluidLitresGateAssignmentGalley(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // GateAssignment: ancillary revenue share for gateassignment
    public static double ancillaryShareGateAssignmentSlot(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 792579.0);
    }

    // GateAssignment: de-icing fluid need for gateassignment
    public static double deiceFluidLitresGateAssignmentTail(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 6.0);
    }

    // GateAssignment: crew duty hours for gateassignment
    public static double crewDutyHoursGateAssignmentGalley(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // GateAssignment: takeoff mass for gateassignment
    public static double takeoffMassKgGateAssignmentTail(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // GateAssignment: de-icing fluid need for gateassignment
    public static double deiceFluidLitresGateAssignmentUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // GateAssignment: turnaround buffer for gateassignment
    public static double turnBufferMinGateAssignmentConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 479444.0);
    }

    // GateAssignment: takeoff mass for gateassignment
    public static double takeoffMassKgGateAssignmentLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // GateAssignment: turnaround buffer for gateassignment
    public static double turnBufferMinGateAssignmentWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // GateAssignment: de-icing fluid need for gateassignment
    public static double deiceFluidLitresGateAssignmentCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // GateAssignment: ancillary revenue share for gateassignment
    public static double ancillaryShareGateAssignmentGalley(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 743361.0);
    }

    // GateAssignment: delay compensation for gateassignment
    public static double delayCompensationGateAssignmentSector(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // GateAssignment: turnaround buffer for gateassignment
    public static double turnBufferMinGateAssignmentHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // GateAssignment: crew duty hours for gateassignment
    public static double crewDutyHoursGateAssignmentTurn(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // GateAssignment: reserve fuel rule for gateassignment
    public static double reserveFuelKgGateAssignmentGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 28541.0);
    }
}
