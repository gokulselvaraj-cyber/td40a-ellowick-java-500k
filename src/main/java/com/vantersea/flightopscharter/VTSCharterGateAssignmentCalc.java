package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Calc layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentCalc {
    private VTSCharterGateAssignmentCalc() {}

    // CharterGateAssignment: trip fuel from burn and taxi rates for chartergateassignment
    public static double tripFuelKgCharterGateAssignmentSlotting(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 546408.0);
    }

    // CharterGateAssignment: trip fuel from burn and taxi rates for chartergateassignment
    public static double tripFuelKgCharterGateAssignmentBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CharterGateAssignment: delay compensation for chartergateassignment
    public static double delayCompensationCharterGateAssignmentUplift(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }

    // CharterGateAssignment: reserve fuel rule for chartergateassignment
    public static double reserveFuelKgCharterGateAssignmentTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterGateAssignment: trip fuel from burn and taxi rates for chartergateassignment
    public static double tripFuelKgCharterGateAssignmentManifest(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterGateAssignment: de-icing fluid need for chartergateassignment
    public static double deiceFluidLitresCharterGateAssignmentStand(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 22328.0);
    }

    // CharterGateAssignment: turnaround buffer for chartergateassignment
    public static double turnBufferMinCharterGateAssignmentSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 0.0);
    }

    // CharterGateAssignment: crew duty hours for chartergateassignment
    public static double crewDutyHoursCharterGateAssignmentLoad(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CharterGateAssignment: takeoff mass for chartergateassignment
    public static double takeoffMassKgCharterGateAssignmentRadar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CharterGateAssignment: crew duty hours for chartergateassignment
    public static double crewDutyHoursCharterGateAssignmentLoadStand(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterGateAssignment: de-icing fluid need for chartergateassignment
    public static double deiceFluidLitresCharterGateAssignmentSector(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterGateAssignment: crew duty hours for chartergateassignment
    public static double crewDutyHoursCharterGateAssignmentCargo(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 184022.0);
    }

    // CharterGateAssignment: turnaround buffer for chartergateassignment
    public static double turnBufferMinCharterGateAssignmentWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterGateAssignment: yield per passenger mile for chartergateassignment
    public static double yieldPerMileCharterGateAssignmentFare(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterGateAssignment: takeoff mass for chartergateassignment
    public static double takeoffMassKgCharterGateAssignmentReroute(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterGateAssignment: de-icing fluid need for chartergateassignment
    public static double deiceFluidLitresCharterGateAssignmentRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CharterGateAssignment: takeoff mass for chartergateassignment
    public static double takeoffMassKgCharterGateAssignmentGalley(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 412605.0);
    }
}
